package com.seriousandroid.launcher;

import java.io.*;
import java.util.*;
import java.util.zip.*;
import android.content.Context;
import com.seriousandroid.GamePaths;
import com.seriousandroid.GameVariant;

/** Read-only archive audit. GRO is ZIP-compatible; CRC checks never extract files. */
final class ArchiveAudit {
    static void verify(File file) throws IOException {
        try (ZipFile zip = new ZipFile(file)) {
            byte[] buffer = new byte[65536];
            boolean hasFile = false;
            Enumeration<? extends ZipEntry> entries = zip.entries();
            while (entries.hasMoreElements()) {
                ZipEntry entry = entries.nextElement();
                if (entry.isDirectory()) continue;
                hasFile = true;
                CRC32 crc = new CRC32(); long size = 0;
                try (InputStream in = zip.getInputStream(entry)) {
                    int n; while ((n = in.read(buffer)) != -1) { crc.update(buffer, 0, n); size += n; }
                }
                if (size != entry.getSize() || crc.getValue() != entry.getCrc())
                    throw new IOException("CRC/size: " + entry.getName());
            }
            if (!hasFile) throw new IOException("Empty archive");
        }
    }
    private static String sha256(File file) throws IOException {
        try {
            java.security.MessageDigest md = java.security.MessageDigest.getInstance("SHA-256");
            try (InputStream in = new FileInputStream(file)) {
                byte[] b = new byte[65536]; int n;
                while ((n = in.read(b)) != -1) md.update(b, 0, n);
            }
            StringBuilder hex = new StringBuilder();
            for (byte b : md.digest()) hex.append(String.format(Locale.ROOT, "%02x", b & 255));
            return hex.toString();
        } catch (java.security.NoSuchAlgorithmException e) { throw new IOException(e); }
    }

    static String report(Context context, GameVariant game) {
        try (GamePaths.DataLock lock = GamePaths.acquire(context, game)) {
            return reportLocked(context, game);
        } catch (IOException e) { return e.getMessage(); }
    }

    private static String reportLocked(Context context, GameVariant game) {
        StringBuilder out = new StringBuilder(game.title).append('\n');
        File[] files = GamePaths.data(context, game).listFiles();
        if (files == null) return out.append("Storage unavailable").toString();
        Arrays.sort(files, Comparator.comparing(File::getName));
        boolean main = false;
        int principalCount = 0;
        for (File file : files) {
            if (!file.isFile() || !file.getName().toLowerCase(Locale.ROOT).endsWith(".gro")) continue;
            if (game.acceptsMainArchive(file.getName())) principalCount++;
            out.append(file.getName()).append(" ( ").append(file.length()).append(" bytes): ");
            try { verify(file); out.append("OK"); if (game.acceptsMainArchive(file.getName())) main = true; }
            catch (IOException | RuntimeException e) { out.append("ERROR: ").append(e.getMessage()); }
            out.append('\n');
            if (game.acceptsMainArchive(file.getName())) {
                try { out.append("SHA-256: ").append(sha256(file)).append('\n'); }
                catch (IOException e) { out.append("SHA-256 unavailable: ").append(e.getMessage()).append('\n'); }
            }
        }
        if (principalCount > 1) out.append("Warning: multiple main archive variants installed. Avoid mixing editions.\n");
        if (!main) out.append("Missing/invalid: ").append(game.archiveNames()).append('\n');
        out.append("CRC checks installed archives, not completeness of the original PC data.");
        try (InputStream in = context.openFileInput("last-engine-error-"+game.id+".txt")) {
            byte[] b=new byte[8192]; int n=in.read(b);
            if(n>0)out.append("\n\nLast engine error:\n").append(new String(b,0,n,java.nio.charset.StandardCharsets.UTF_8));
        } catch(IOException ignored) {}
        // Native archive errors may be logged without invoking the Java error callback.
        File[] logs = new File(GamePaths.home(context, game), "Logs").listFiles(f -> f.isFile() && f.getName().endsWith(".log"));
        if (logs != null && logs.length > 0) {
            Arrays.sort(logs, Comparator.comparingLong(File::lastModified).reversed());
            try (RandomAccessFile log = new RandomAccessFile(logs[0], "r")) {
                byte[] b = new byte[(int)Math.min(log.length(), 64 * 1024L)];
                log.seek(log.length() - b.length); log.readFully(b);
                out.append("\n\nRecent native log: ").append(logs[0].getName()).append('\n');
                String tail = new String(b, java.nio.charset.StandardCharsets.UTF_8);
                out.append(tail.substring(Math.max(0, tail.length() - 12000)));
            } catch (IOException e) { out.append("\nNative log unavailable: ").append(e.getMessage()); }
        }
        return out.toString();
    }
}

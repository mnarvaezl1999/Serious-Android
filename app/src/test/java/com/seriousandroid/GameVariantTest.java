package com.seriousandroid;

import org.junit.Test;
import static org.junit.Assert.*;

public class GameVariantTest {
    @Test public void gameIdentityIsDistinct() {
        assertEquals("sstfe", GameVariant.TFE.id);
        assertEquals("sstse", GameVariant.TSE.id);
        assertEquals("SeriousSamTFE", GameVariant.TFE.libraryName);
        assertEquals("SeriousSamTSE", GameVariant.TSE.libraryName);
        assertNotEquals(GameVariant.TFE.preferencesName(), GameVariant.TSE.preferencesName());
        assertEquals("1_00c.gro", GameVariant.TFE.mainArchive);
        assertEquals("SE1_00.gro", GameVariant.TSE.mainArchive);
    }
}

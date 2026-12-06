#!/usr/bin/env bash
set -euo pipefail
if [ "$#" -ne 1 ]; then
  echo "Usage: $0 path/to/unified-signed.apk" >&2
  exit 2
fi
adb install -r "$1"

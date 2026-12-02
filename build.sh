#!/usr/bin/env bash
# Termux setup (ek baar):  pkg update && pkg install openjdk-17 apktool apksigner zipalign aapt2 -y
# Chalane ke liye:         bash build.sh
set -e
cd "$(dirname "$0")"
OUT=jarvis_rebuilt
rm -rf $OUT; mkdir -p $OUT
apktool b 2_apktool_rebuildable -o $OUT/unsigned.apk
zipalign -f -p 4 $OUT/unsigned.apk $OUT/aligned.apk 2>/dev/null || cp $OUT/unsigned.apk $OUT/aligned.apk
[ -f my.keystore ] || keytool -genkeypair -keystore my.keystore -storepass jarvis123 -keypass jarvis123 \
  -alias jarvis -keyalg RSA -keysize 2048 -validity 10000 -dname "CN=Jarvis"
apksigner sign --ks my.keystore --ks-pass pass:jarvis123 --key-pass pass:jarvis123 \
  --out $OUT/jarvis_signed.apk $OUT/aligned.apk
echo "DONE -> $OUT/jarvis_signed.apk"

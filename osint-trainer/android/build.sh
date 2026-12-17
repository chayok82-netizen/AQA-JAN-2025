#!/usr/bin/env bash
# Сборка APK без Android SDK: smali -> classes.dex, apktool (встроенный aapt2) -> APK, jarsigner -> подпись v1.
# Нужны: JDK 17+, Maven. Ключ подписи: переменные KEYSTORE, KS_PASS, KS_ALIAS (по умолчанию создаётся новый).
set -euo pipefail
cd "$(dirname "$0")"
# Версия берётся из apktool.yml (versionName) и должна совпадать с версией в шапке trainer.html и metascope.html.
VER=$(sed -n 's/^ *versionName: *//p' apktool.yml | tr -d "'\" ")
for f in ../trainer.html ../metascope.html ../numscope.html; do grep -q "id=\"ver\">v$VER<" "$f" || { echo "Версия v$VER не найдена в шапке $f — обнови её"; exit 1; }; done
OUT=../osint-polygon-v$VER.apk
W=$(mktemp -d); P=$W/proj; mkdir -p $P/assets
cat > $W/pom.xml <<'POM'
<project xmlns="http://maven.apache.org/POM/4.0.0"><modelVersion>4.0.0</modelVersion><groupId>x</groupId><artifactId>x</artifactId><version>1</version>
<dependencies><dependency><groupId>org.apktool</groupId><artifactId>apktool-cli</artifactId><version>2.12.1</version>
<exclusions><exclusion><groupId>com.android.tools.smali</groupId><artifactId>*</artifactId></exclusion></exclusions></dependency>
<dependency><groupId>org.smali</groupId><artifactId>smali</artifactId><version>2.5.2</version></dependency></dependencies></project>
POM
(cd $W && mvn -q dependency:copy-dependencies -DoutputDirectory=lib)
cp -r res AndroidManifest.xml apktool.yml $P/
sed -i "s#<string name=\"app_name\">[^<]*<#<string name=\"app_name\">OSINT Полигон $VER<#" $P/res/values/strings.xml
java -cp "$W/lib/*" org.jf.smali.Main assemble -a 24 -o $P/classes.dex smali
HEAD=$(head -n 8 ../index.html)
{ echo "$HEAD"; sed -e 's#https://claude.ai/artifact/QtZoCAKYFFxkjEmFmDJdxr#metascope.html#g' -e 's#https://claude.ai/artifact/9vy9Q15ZFFViAhq1HWxdTp#numscope.html#g' ../trainer.html; echo '</html>'; } > $P/assets/index.html
{ echo "$HEAD"; cat ../metascope.html; echo '</html>'; } > $P/assets/metascope.html
cp -r ../geo $P/assets/geo
cp -r ../phone $P/assets/phone
{ echo "$HEAD"; cat ../numscope.html; echo '</html>'; } > $P/assets/numscope.html
java -cp "$W/lib/*" brut.apktool.Main b $P -o $W/unsigned.apk
KEYSTORE=${KEYSTORE:-$W/key.jks}; KS_PASS=${KS_PASS:-osintpass}; KS_ALIAS=${KS_ALIAS:-osint}
[ -f "$KEYSTORE" ] || keytool -genkeypair -keystore "$KEYSTORE" -storepass "$KS_PASS" -keypass "$KS_PASS" -alias "$KS_ALIAS" -keyalg RSA -keysize 2048 -validity 10000 -dname "CN=OSINT Polygon"
cp $W/unsigned.apk $OUT
jarsigner -keystore "$KEYSTORE" -storepass "$KS_PASS" -sigalg SHA256withRSA -digestalg SHA-256 $OUT "$KS_ALIAS"
echo "Готово: $(cd .. && pwd)/osint-polygon-v$VER.apk"

set -e
export PATH=/tmp/android-15:$PATH
J=/tmp/android-35/android.jar
D=$(mktemp -d)
aapt package -f -M AndroidManifest.xml -A assets -S res -I $J -J $D -F $D/a.apk
javac -encoding UTF-8 --release 8 -cp $J -d $D Main.java Secret.java Core.java Transfer.java $D/R.java
d8 --min-api 29 --lib $J --output $D $D/app/alphabreeze/browser/*.class
(cd $D; aapt add a.apk classes.dex)
zipalign -f 4 $D/a.apk $D/b.apk
apksigner sign --ks /tmp/key --ks-pass pass:alphatest --out Alpha.apk $D/b.apk
apksigner verify Alpha.apk

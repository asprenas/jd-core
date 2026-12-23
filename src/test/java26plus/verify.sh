#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/../../.."
src=src/test/java26plus
tmp=$(mktemp -d)
trap 'rm -rf "$tmp"' EXIT
cp="$tmp:build/classes/java/main:build/classes/java/test"
"$JAVA_HOME/bin/javac" -cp "$cp" -d "$tmp" "$src/ReadJD.java"
for debug in -g -g:none; do
for n in 26 27 28; do
    var=JDK$n
    bin=${!var}/bin
    dir=$tmp/$n${debug//:/-}
    mkdir -p "$dir"/{before,after}
    "$bin/javac" --release "$n" "$debug" -d "$dir/before" "$src/Plain.java"
    name=Patterns
    driver=Compare
    extra=()
    if [[ $n == 28 ]]; then name=Point; driver=Identity; extra=(Base); fi
    options=(--release "$n" --enable-preview "$debug")
    "$bin/javac" "${options[@]}" -sourcepath "$src" -d "$dir/before" "$src/$name.java" "$src/$driver.java"
    for type in Plain "$name" "${extra[@]}"; do
        "$JAVA_HOME/bin/java" -cp "$cp" ReadJD "$dir/before" "$type" > "$dir/$type.java"
        if grep -q '// Byte code:' "$dir/$type.java"; then cat "$dir/$type.java"; exit 1; fi
    done
    "$bin/javac" --release "$n" -d "$dir/after" "$dir/Plain.java"
    "$bin/javac" "${options[@]}" -sourcepath "$dir" -d "$dir/after" "$dir/$name.java" "$src/$driver.java"
    for stage in before after; do
        "$bin/java" -cp "$dir/$stage" Plain > "$dir/$stage.txt"
        "$bin/java" --enable-preview -cp "$dir/$stage" "$driver" >> "$dir/$stage.txt"
    done
    diff -u "$dir/before.txt" "$dir/after.txt"
    echo "JDK $n $debug passed"
done
done

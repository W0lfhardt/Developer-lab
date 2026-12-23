#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"
mkdir -p build/main build/test
javac --release 21 -d build/main $(find src/main/java -name '*.java')
javac --release 21 -cp build/main -d build/test src/test/java/be/w0lfhardt/dungeon/InventoryTest.java
java -cp build/main:build/test be.w0lfhardt.dungeon.InventoryTest

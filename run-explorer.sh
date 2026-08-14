#!/usr/bin/env bash
set -e
echo "Compiling and launching GalleryExplorer..."
mvn compile exec:java -Dexec.mainClass=com.marmanis.jMatplot.examples.GalleryExplorer -Dexec.args="$*"

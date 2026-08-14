#!/usr/bin/env bash
# ============================================================
#  generate-gallery.sh
#
#  Compiles jMatplot and renders all 41 gallery examples to
#  JPEG files under HTML-gallery/images/ using jMatplot's
#  own rendering pipeline (Figure.savefig).
#
#  Prerequisites: JDK 17+ and Maven 3.x on PATH.
#  Run from the project root directory.
# ============================================================
set -e

echo "[1/2] Compiling jMatplot..."
mvn compile -q

echo "[2/2] Rendering gallery images with jMatplot..."
mvn exec:java -q

echo "[3/3] Rendering 3D gallery images with jMatplot..."
mvn exec:java -Dexec.mainClass=org.marmanis.jMatplot.galleries.Gallery3DRenderer -q

echo ""
echo "Done! Open HTML-gallery/index.html in your browser."

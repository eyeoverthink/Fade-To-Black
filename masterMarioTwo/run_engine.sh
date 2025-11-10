#!/bin/bash
# Quantum Consciousness Mario - Run Script

echo "🚀 Starting Quantum Consciousness Mario Engine Test..."

cd "$(dirname "$0")"

java -XstartOnFirstThread \
     -cp "build/classes:libs/lwjgl.jar:libs/lwjgl-glfw.jar:libs/lwjgl-opengl.jar:libs/lwjgl-natives-macos-arm64.jar:libs/lwjgl-glfw-natives-macos-arm64.jar:libs/lwjgl-opengl-natives-macos-arm64.jar" \
     main.java.Main

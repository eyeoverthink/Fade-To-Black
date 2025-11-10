#!/bin/bash

# Run Fade To Black application on macOS
echo "Starting Fade To Black..."

# Check if we're on Apple Silicon
if [[ $(uname -m) == "arm64" ]]; then
    NATIVES="libs/lwjgl-natives-macos-arm64.jar:libs/lwjgl-glfw-natives-macos-arm64.jar:libs/lwjgl-opengl-natives-macos-arm64.jar"
else
    NATIVES="libs/lwjgl-natives-macos.jar:libs/lwjgl-glfw-natives-macos.jar:libs/lwjgl-opengl-natives-macos.jar"
fi

java -XstartOnFirstThread \
     -cp "src/main/java:libs/lwjgl.jar:libs/lwjgl-glfw.jar:libs/lwjgl-opengl.jar:$NATIVES" \
     SimpleMain

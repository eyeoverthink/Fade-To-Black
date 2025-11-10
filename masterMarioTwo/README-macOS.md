# Fade To Black - macOS Version

This is the macOS-compatible version of the Fade To Black application, converted from Windows.

## What it does
- Opens a fullscreen window (1920x1080)
- Starts with a white background
- Press **SPACEBAR** to trigger a smooth fade-to-black effect
- Press **ESC** to exit

## How to run

### Option 1: Using the run script (Recommended)
```bash
./run.sh
```

### Option 2: Manual Java command
```bash
java -XstartOnFirstThread \
     -cp "src/main/java:libs/lwjgl.jar:libs/lwjgl-glfw.jar:libs/lwjgl-opengl.jar:libs/lwjgl-natives-macos-arm64.jar:libs/lwjgl-glfw-natives-macos-arm64.jar:libs/lwjgl-opengl-natives-macos-arm64.jar" \
     SimpleMain
```

## Key Changes for macOS Compatibility
1. **Apple Silicon Support**: Uses arm64 native libraries instead of x64
2. **GLFW Threading**: Added `-XstartOnFirstThread` JVM argument required for macOS GLFW
3. **Updated LWJGL**: Uses LWJGL 3.3.5 with better macOS support

## Architecture Detection
The run script automatically detects Apple Silicon (arm64) vs Intel Macs and uses the appropriate native libraries.

## Troubleshooting
- If you get library loading errors, ensure you're using the correct native libraries for your Mac architecture
- The `-XstartOnFirstThread` argument is mandatory for macOS GLFW applications

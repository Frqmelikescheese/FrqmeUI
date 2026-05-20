# FrqmeUI Documentation

This document explains how to integrate and use the FrqmeUI library in your Minecraft Fabric 1.21.11 projects.

## Installation

### 1. Add Repository
In your `build.gradle`, add JitPack to your repositories block:

```gradle
repositories {
    maven { url 'https://jitpack.io' }
}
```

### 2. Add Dependency
Add the library to your dependencies block. Replace `v1.0.0` with the latest release tag on GitHub:

```gradle
dependencies {
    modImplementation 'com.github.Frqmelikescheese:FrqmeUI:v1.0.0'
}
```

## Getting Started

### Creating a Screen
Extend `GlassyScreen` for your custom screens. This base class handles dimming, background blur, and overlay management automatically.

```java
public class MyConfigScreen extends GlassyScreen {
    public MyConfigScreen() {
        super(Component.literal("My Mod Config"));
    }

    @Override
    protected void init() {
        // Use scaled dimensions
        int sw = getScaledWidth();
        int sh = getScaledHeight();
        
        // Add components...
    }
}
```

### Theming
FrqmeUI uses a reactive theme system. Modify `FrqmeTheme.current` to update the UI globally at runtime:

```java
FrqmeTheme.current.accentColor = 0xFFFF0000; // Change to Red
FrqmeTheme.current.panelOpacity = 0.5f;     // Change transparency
```

All `Glassy` components automatically query `FrqmeTheme.current` on every frame, so changes take effect immediately without a screen refresh.

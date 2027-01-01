# Building
This document explains how to compile, reobfuscate, and package my Deltaquest mod for Minecraft Alpha 1.1.2_01.
This project has a modified MCP (Mod Coder Pack) development environment to compile it, and includes redistributable Python runtime and custom build scripts.

## Requirements
* Windows operating system. (I haven't checked if Linux works yet)
* Java Development Kit (JDK) 8 (Java 1.8).
* The project repository and its included development environment.
Python does not need to be installed separately. A redistributable Python runtime is bundled with the development environment and is used by the provided build scripts.

## Development Environment
The project includes a modified MCP environment.

The ```.bat``` scripts run the bundled Python executable, instead of using a Python installation.

## Build Instructions
1. Setup the Java environment: Ensure that JDK 8 is installed and accessible through the system PATH.

2. Compile the source code: Open the project directory and execute the ```recompile.bat``` file. This starts the modified MCP compilation process. The compilation process compiles the mod's source code and modified Minecraft classes. Wait for compilation to finish and check for any errors before proceeding.

3. Reobfuscate the compiled classes: After compilation completes successfully, execute the ```reobfuscate.bat``` file. This starts the modified MCP re-obfuscation process using the bundled Python runtime. The process reobfuscates the modified Minecraft classes and remaps Minecraft references in this mods own compiled classes to match the original Minecraft Alpha 1.1.2_01 runtime naming.

4. Locate the re-obfuscated files: After successful re-obfuscation, the resulting class files can be found in ```reobf/``` These files contain the compiled classes with the required runtime-compatible names and references.

## Packaging Instructions
The reobfuscated class files alone do not constitute a complete mod.
Additional resources are required, including custom textures, sounds, edited resources, and other non-code files.

These resources are located in ```jars/bin/COPY INTO FINISHED JAR/```
This directory contains the assets that need to be in the finished mod JAR.

After completing compilation and reobfuscation:

Gather all files from the ```reobf/``` directory.
Gather all files from ```jars/bin/COPY INTO FINISHED JAR/```
Combine the contents of both directories into one directory.
Preserve the original directory structure and file paths.
Package the combined contents into a ZIP archive.
Rename the ```.zip``` extension to ```.jar```.

The resulting JAR should contain both the re-obfuscated class files and all required resources.

**Important: Do not include the parent directories themselves unnecessarily. The contents must be placed at their appropriate paths inside the JAR.**

Also, ensure that duplicate file paths are handled correctly when combining the directories.

## Obfuscation and Compatibility
Minecraft Alpha 1.1.2_01 uses obfuscated class, method, and field names.
The development environment uses readable names to make development against Minecraft's classes possible.

During the re-obfuscation process:
Modified Minecraft classes are re-obfuscated to match the original Minecraft runtime.
References to Minecraft classes, methods, and fields in the mod's own compiled classes are remapped to their corresponding obfuscated names.
The mod's own implementation is not intentionally obfuscated to conceal its functionality.
The reobfuscation process is necessary for the project to function correctly with its intended Minecraft version.

## Source Code Availability
The project's source code, modifications, build scripts, and relevant build configuration are provided in this repository.
The build environment lets the compilation and reobfuscation process to be inspected.
The final mod JAR can be assembled using the instructions provided in this document.

## Reproducibility
To reproduce the compiled output, follow the build instructions in the order presented:

1. Setup the Java environment.
   
2. Run ```recompile.bat```.

3. Run ```reobfuscate.bat```.

4. Combine the contents of ```reobf/``` and ```jars/bin/COPY INTO FINISHED JAR/``` into the final JAR.

The resulting files should correspond to the source code and build configuration provided in this repository.

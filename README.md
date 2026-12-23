# Native C++ app

An Android app whose Kotlin code calls C++ through JNI, all compiled on the
device by the NDK plugin's bundled clang.

- `MainActivity` declares `external fun stringFromJNI()` and loads `libnative-lib.so`.
- `app/src/main/cpp/native-lib.cpp` implements it. The function's name encodes the class and method; the
  editor flags a native method with no C++ function (with a fix that writes one), and a C++ function
  no method matches.
- `app/src/main/cpp/CMakeLists.txt` says what is built: the sources, the language standard and the
  libraries to link. The plugin reads it itself, and Android Studio can use the same file.
- The `[ndk]` table in `app/module.toml` points at that script and holds the rest: ABIs, the minimum
  SDK, the C++ runtime (`stl`), optimization and extra compiler flags.

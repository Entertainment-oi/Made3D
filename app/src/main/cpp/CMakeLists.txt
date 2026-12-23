cmake_minimum_required(VERSION 3.22.1)
project("native-lib" LANGUAGES C CXX)

set(CMAKE_CXX_STANDARD 17)
set(CMAKE_CXX_EXTENSIONS OFF)
set(CMAKE_C_STANDARD 17)
set(CMAKE_C_EXTENSIONS OFF)

# Every C and C++ file in this folder and the ones below it, so a new file is built without being listed.
file(GLOB_RECURSE SOURCES CONFIGURE_DEPENDS
    "${CMAKE_CURRENT_SOURCE_DIR}/*.c"
    "${CMAKE_CURRENT_SOURCE_DIR}/*.cc"
    "${CMAKE_CURRENT_SOURCE_DIR}/*.cpp"
    "${CMAKE_CURRENT_SOURCE_DIR}/*.cxx"
    "${CMAKE_CURRENT_SOURCE_DIR}/*.c++"
)

add_library(native-lib SHARED ${SOURCES})
target_include_directories(native-lib PRIVATE "${CMAKE_CURRENT_SOURCE_DIR}")

target_link_libraries(native-lib PRIVATE
    log
)

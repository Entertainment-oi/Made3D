#include <jni.h>
#include <string>

// The name is how the JVM finds this function: Java_ + the class + _ + the method. Renaming the
// activity or moving it to another package means renaming this too; the editor warns when they differ.
extern "C" JNIEXPORT jstring JNICALL
Java_com_example_made3d_MainActivity_stringFromJNI(JNIEnv* env, jobject /* this */) {
    std::string hello = "Hello from C++";
    return env->NewStringUTF(hello.c_str());
}

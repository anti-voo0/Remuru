package org.webrtc;

import org.apache.log4j.Logger;

/* JADX INFO: loaded from: classes8.dex */
class NativeLibrary {
    private static boolean libraryLoaded;
    private static String TAG = "NativeLibrary";
    private static final Logger logger = Logger.getLogger("NativeLibrary");
    private static Object lock = new Object();

    static class DefaultLoader implements NativeLibraryLoader {
        DefaultLoader() {
        }

        @Override // org.webrtc.NativeLibraryLoader
        public boolean load(String str) {
            com.codebutler.android_websockets.b.a("Loading library: ", str, NativeLibrary.logger);
            try {
                System.loadLibrary(str);
                return true;
            } catch (UnsatisfiedLinkError e10) {
                NativeLibrary.logger.error("Failed to load native library: " + str, e10);
                return false;
            }
        }
    }

    NativeLibrary() {
    }

    static void initialize(NativeLibraryLoader nativeLibraryLoader, String str) {
        synchronized (lock) {
            try {
                if (libraryLoaded) {
                    logger.debug("Native library has already been loaded.");
                    return;
                }
                logger.debug("Loading native library: " + str);
                libraryLoaded = nativeLibraryLoader.load(str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static boolean isLoaded() {
        boolean z10;
        synchronized (lock) {
            z10 = libraryLoaded;
        }
        return z10;
    }
}
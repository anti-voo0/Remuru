package com.google.common.util.concurrent;

/* JADX INFO: compiled from: Platform.java */
/* JADX INFO: loaded from: classes4.dex */
@o0
@com.google.common.annotations.b(emulated = true)
final class f2 {
    private f2() {
    }

    static boolean a(@tb.a Throwable t10, Class<? extends Throwable> expectedClass) {
        return expectedClass.isInstance(t10);
    }

    static void b(Throwable t10) {
        t10.getClass();
        if (t10 instanceof InterruptedException) {
            Thread.currentThread().interrupt();
        }
    }
}
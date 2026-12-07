package androidx.camera.core.impl;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: CameraThreadConfig.java */
/* JADX INFO: loaded from: classes.dex */
@r5.c
public abstract class s0 {
    @androidx.annotation.o0
    public static s0 a(@androidx.annotation.o0 Executor executor, @androidx.annotation.o0 Handler handler) {
        return new c(executor, handler);
    }

    @androidx.annotation.o0
    public abstract Executor b();

    @androidx.annotation.o0
    public abstract Handler c();
}
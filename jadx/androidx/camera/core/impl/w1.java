package androidx.camera.core.impl;

import android.view.Surface;
import androidx.annotation.c1;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ImageReaderProxy.java */
/* JADX INFO: loaded from: classes.dex */
public interface w1 {

    /* JADX INFO: compiled from: ImageReaderProxy.java */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public interface a {
        void a(@androidx.annotation.o0 w1 w1Var);
    }

    int a();

    int b();

    @androidx.annotation.q0
    androidx.camera.core.c2 c();

    void close();

    @androidx.annotation.q0
    androidx.camera.core.c2 e();

    void f();

    void g(@androidx.annotation.o0 a aVar, @androidx.annotation.o0 Executor executor);

    int getHeight();

    @androidx.annotation.q0
    Surface getSurface();

    int getWidth();
}
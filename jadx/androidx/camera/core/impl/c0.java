package androidx.camera.core.impl;

import android.content.Context;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import java.util.Set;

/* JADX INFO: compiled from: CameraFactory.java */
/* JADX INFO: loaded from: classes.dex */
public interface c0 {

    /* JADX INFO: compiled from: CameraFactory.java */
    public interface a {
        @androidx.annotation.o0
        c0 a(@androidx.annotation.o0 Context context, @androidx.annotation.o0 s0 s0Var, @androidx.annotation.q0 androidx.camera.core.x xVar, long j10) throws InitializationException;
    }

    @androidx.annotation.q0
    Object a();

    @androidx.annotation.o0
    i0 b(@androidx.annotation.o0 String str) throws CameraUnavailableException;

    @androidx.annotation.o0
    Set<String> c();

    @androidx.annotation.o0
    o.a d();
}
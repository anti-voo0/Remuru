package androidx.camera.core.impl;

import androidx.camera.core.impl.w0;

/* JADX INFO: compiled from: ImageInputConfig.java */
/* JADX INFO: loaded from: classes.dex */
public interface t1 extends u2 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final w0.a<Integer> f4661j = w0.a.a("camerax.core.imageInput.inputFormat", Integer.TYPE);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final w0.a<androidx.camera.core.m0> f4662k = w0.a.a("camerax.core.imageInput.inputDynamicRange", androidx.camera.core.m0.class);

    /* JADX INFO: compiled from: ImageInputConfig.java */
    public interface a<B> {
        @androidx.annotation.o0
        B s(@androidx.annotation.o0 androidx.camera.core.m0 m0Var);
    }

    @androidx.annotation.o0
    default androidx.camera.core.m0 B() {
        androidx.camera.core.m0 m0Var = (androidx.camera.core.m0) f(f4662k, androidx.camera.core.m0.f5148m);
        m0Var.getClass();
        return m0Var;
    }

    default boolean D() {
        return g(f4662k);
    }

    default int getInputFormat() {
        return ((Integer) c(f4661j)).intValue();
    }
}
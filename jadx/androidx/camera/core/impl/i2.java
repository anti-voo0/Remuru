package androidx.camera.core.impl;

/* JADX INFO: compiled from: MutableStateObservable.java */
/* JADX INFO: loaded from: classes.dex */
public class i2<T> extends e3<T> {
    private i2(@androidx.annotation.q0 Object obj, boolean z10) {
        super(obj, z10);
    }

    @androidx.annotation.o0
    public static <T> i2<T> k(@androidx.annotation.o0 Throwable th) {
        return new i2<>(th, true);
    }

    @androidx.annotation.o0
    public static <T> i2<T> l(@androidx.annotation.q0 T t10) {
        return new i2<>(t10, false);
    }

    public void i(@androidx.annotation.o0 Throwable th) {
        g(th);
    }

    public void j(@androidx.annotation.q0 T t10) {
        f(t10);
    }
}
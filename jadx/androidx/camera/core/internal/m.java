package androidx.camera.core.internal;

import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.camera.core.impl.u2;
import androidx.camera.core.impl.w0;

/* JADX INFO: compiled from: TargetConfig.java */
/* JADX INFO: loaded from: classes.dex */
public interface m<T> extends u2 {

    @c1({c1.a.LIBRARY_GROUP})
    @o0
    public static final w0.a<String> J = w0.a.a("camerax.core.target.name", String.class);

    @c1({c1.a.LIBRARY_GROUP})
    @o0
    public static final w0.a<Class<?>> K = w0.a.a("camerax.core.target.class", Class.class);

    /* JADX INFO: compiled from: TargetConfig.java */
    public interface a<T, B> {
        @o0
        B f(@o0 Class<T> cls);

        @o0
        B m(@o0 String str);
    }

    @q0
    default Class<T> I(@q0 Class<T> cls) {
        return (Class) f(K, cls);
    }

    @o0
    default String K() {
        return (String) c(J);
    }

    @o0
    default Class<T> q() {
        return (Class) c(K);
    }

    @q0
    default String s(@q0 String str) {
        return (String) f(J, str);
    }
}
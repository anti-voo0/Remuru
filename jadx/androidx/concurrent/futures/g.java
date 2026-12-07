package androidx.concurrent.futures;

import androidx.annotation.c1;
import androidx.annotation.q0;
import com.google.common.util.concurrent.t1;

/* JADX INFO: compiled from: ResolvableFuture.java */
/* JADX INFO: loaded from: classes2.dex */
@c1({c1.a.LIBRARY_GROUP_PREFIX})
public final class g<V> extends b<V> {
    private g() {
    }

    public static <V> g<V> u() {
        return new g<>();
    }

    @Override // androidx.concurrent.futures.b
    public boolean p(@q0 V v10) {
        return super.p(v10);
    }

    @Override // androidx.concurrent.futures.b
    public boolean q(Throwable th) {
        return super.q(th);
    }

    @Override // androidx.concurrent.futures.b
    public boolean r(t1<? extends V> t1Var) {
        return super.r(t1Var);
    }
}
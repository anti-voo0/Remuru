package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.c1;
import androidx.datastore.preferences.protobuf.c1.c;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: ExtensionSchema.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class t0<T extends c1.c<T>> {
    t0() {
    }

    abstract int a(Map.Entry<?, ?> entry);

    abstract Object b(s0 s0Var, i2 i2Var, int i10);

    abstract c1<T> c(Object obj);

    abstract c1<T> d(Object obj);

    abstract boolean e(i2 i2Var);

    abstract void f(Object obj);

    abstract <UT, UB> UB g(l3 l3Var, Object obj, s0 s0Var, c1<T> c1Var, UB ub2, m4<UT, UB> m4Var) throws IOException;

    abstract void h(l3 l3Var, Object obj, s0 s0Var, c1<T> c1Var) throws IOException;

    abstract void i(w wVar, Object obj, s0 s0Var, c1<T> c1Var) throws IOException;

    abstract void j(w4 w4Var, Map.Entry<?, ?> entry) throws IOException;

    abstract void k(Object obj, c1<T> c1Var);
}
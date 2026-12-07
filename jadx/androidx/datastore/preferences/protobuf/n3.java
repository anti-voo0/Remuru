package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.l;
import java.io.IOException;

/* JADX INFO: compiled from: Schema.java */
/* JADX INFO: loaded from: classes2.dex */
interface n3<T> {
    void a(T t10, T t11);

    boolean b(T t10);

    void c(T t10);

    int d(T t10);

    T e();

    boolean equals(T t10, T t11);

    void f(T t10, w4 w4Var) throws IOException;

    void g(T t10, l3 l3Var, s0 s0Var) throws IOException;

    void h(T t10, byte[] bArr, int i10, int i11, l.b bVar) throws IOException;

    int hashCode(T t10);
}
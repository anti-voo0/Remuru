package androidx.datastore.preferences.protobuf;

import java.io.IOException;

/* JADX INFO: compiled from: UnknownFieldSchema.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class m4<T, B> {
    m4() {
    }

    abstract void a(B b10, int i10, int i11);

    abstract void b(B b10, int i10, long j10);

    abstract void c(B b10, int i10, T t10);

    abstract void d(B b10, int i10, w wVar);

    abstract void e(B b10, int i10, long j10);

    abstract B f(Object obj);

    abstract T g(Object obj);

    abstract int h(T t10);

    abstract int i(T t10);

    abstract void j(Object obj);

    abstract T k(T t10, T t11);

    final void l(B b10, l3 l3Var) throws IOException {
        while (l3Var.m() != Integer.MAX_VALUE && m(b10, l3Var)) {
        }
    }

    final boolean m(B b10, l3 l3Var) throws IOException {
        int tag = l3Var.getTag();
        int i10 = tag >>> 3;
        int i11 = tag & 7;
        if (i11 == 0) {
            e(b10, i10, l3Var.t());
            return true;
        }
        if (i11 == 1) {
            b(b10, i10, l3Var.u());
            return true;
        }
        if (i11 == 2) {
            d(b10, i10, l3Var.g());
            return true;
        }
        if (i11 != 3) {
            if (i11 == 4) {
                return false;
            }
            if (i11 != 5) {
                throw InvalidProtocolBufferException.e();
            }
            a(b10, i10, l3Var.E());
            return true;
        }
        B bN = n();
        int i12 = (i10 << 3) | 4;
        l(bN, l3Var);
        if (i12 != l3Var.getTag()) {
            throw InvalidProtocolBufferException.b();
        }
        c(b10, i10, r(bN));
        return true;
    }

    abstract B n();

    abstract void o(Object obj, B b10);

    abstract void p(Object obj, T t10);

    abstract boolean q(l3 l3Var);

    abstract T r(B b10);

    abstract void s(T t10, w4 w4Var) throws IOException;

    abstract void t(T t10, w4 w4Var) throws IOException;
}
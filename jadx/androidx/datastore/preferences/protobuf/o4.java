package androidx.datastore.preferences.protobuf;

import java.io.IOException;

/* JADX INFO: compiled from: UnknownFieldSetLiteSchema.java */
/* JADX INFO: loaded from: classes2.dex */
class o4 extends m4<n4, n4> {
    o4() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.m4
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public n4 g(Object obj) {
        return ((i1) obj).unknownFields;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.m4
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public int h(n4 n4Var) {
        return n4Var.f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.m4
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public int i(n4 n4Var) {
        return n4Var.g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.m4
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public n4 k(n4 n4Var, n4 n4Var2) {
        return n4Var2.equals(n4.e()) ? n4Var : n4.o(n4Var, n4Var2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.m4
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public n4 n() {
        return n4.p();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.m4
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public void o(Object obj, n4 n4Var) {
        p(obj, n4Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.m4
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public void p(Object obj, n4 n4Var) {
        ((i1) obj).unknownFields = n4Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.m4
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public n4 r(n4 n4Var) {
        n4Var.j();
        return n4Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.m4
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public void s(n4 n4Var, w4 w4Var) throws IOException {
        n4Var.t(w4Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.m4
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public void t(n4 n4Var, w4 w4Var) throws IOException {
        n4Var.w(w4Var);
    }

    @Override // androidx.datastore.preferences.protobuf.m4
    void j(Object obj) {
        g(obj).j();
    }

    @Override // androidx.datastore.preferences.protobuf.m4
    boolean q(l3 l3Var) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.m4
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void a(n4 n4Var, int i10, int i11) {
        n4Var.r((i10 << 3) | 5, Integer.valueOf(i11));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.m4
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void b(n4 n4Var, int i10, long j10) {
        n4Var.r((i10 << 3) | 1, Long.valueOf(j10));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.m4
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void c(n4 n4Var, int i10, n4 n4Var2) {
        n4Var.r((i10 << 3) | 3, n4Var2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.m4
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void d(n4 n4Var, int i10, w wVar) {
        n4Var.r((i10 << 3) | 2, wVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.m4
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void e(n4 n4Var, int i10, long j10) {
        n4Var.r(i10 << 3, Long.valueOf(j10));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.m4
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public n4 f(Object obj) {
        n4 n4VarG = g(obj);
        if (n4VarG != n4.e()) {
            return n4VarG;
        }
        n4 n4VarP = n4.p();
        p(obj, n4VarP);
        return n4VarP;
    }
}
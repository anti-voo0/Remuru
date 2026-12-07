package androidx.media3.extractor.avi;

import androidx.media3.common.util.s0;

/* JADX INFO: compiled from: AviMainHeaderChunk.java */
/* JADX INFO: loaded from: classes3.dex */
final class c implements a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f55154e = 16;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f55155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f55156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f55157c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f55158d;

    private c(int i10, int i11, int i12, int i13) {
        this.f55155a = i10;
        this.f55156b = i11;
        this.f55157c = i12;
        this.f55158d = i13;
    }

    public static c b(s0 s0Var) {
        int iF = s0Var.F();
        s0Var.l0(8);
        int iF2 = s0Var.F();
        int iF3 = s0Var.F();
        s0Var.l0(4);
        int iF4 = s0Var.F();
        s0Var.l0(12);
        return new c(iF, iF2, iF3, iF4);
    }

    public boolean a() {
        return (this.f55156b & 16) == 16;
    }

    @Override // androidx.media3.extractor.avi.a
    public int getType() {
        return b.f55130x;
    }
}
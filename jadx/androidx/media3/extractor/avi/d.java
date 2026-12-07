package androidx.media3.extractor.avi;

import androidx.media3.common.util.c0;
import androidx.media3.common.util.r1;
import androidx.media3.common.util.s0;

/* JADX INFO: compiled from: AviStreamHeaderChunk.java */
/* JADX INFO: loaded from: classes3.dex */
final class d implements a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f55159h = "AviStreamHeaderChunk";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f55160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f55161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f55162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f55163d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f55164e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f55165f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f55166g;

    private d(int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        this.f55160a = i10;
        this.f55161b = i11;
        this.f55162c = i12;
        this.f55163d = i13;
        this.f55164e = i14;
        this.f55165f = i15;
        this.f55166g = i16;
    }

    public static d d(s0 s0Var) {
        int iF = s0Var.F();
        s0Var.l0(12);
        int iF2 = s0Var.F();
        int iF3 = s0Var.F();
        int iF4 = s0Var.F();
        s0Var.l0(4);
        int iF5 = s0Var.F();
        int iF6 = s0Var.F();
        s0Var.l0(4);
        return new d(iF, iF2, iF3, iF4, iF5, iF6, s0Var.F());
    }

    public long a() {
        return r1.l2(this.f55164e, ((long) this.f55162c) * 1000000, this.f55163d);
    }

    public float b() {
        return this.f55163d / this.f55162c;
    }

    public int c() {
        int i10 = this.f55160a;
        if (i10 == 1935960438) {
            return 2;
        }
        if (i10 == 1935963489) {
            return 1;
        }
        if (i10 == 1937012852) {
            return 3;
        }
        c0.n("AviStreamHeaderChunk", "Found unsupported streamType fourCC: " + Integer.toHexString(this.f55160a));
        return -1;
    }

    @Override // androidx.media3.extractor.avi.a
    public int getType() {
        return b.F;
    }
}
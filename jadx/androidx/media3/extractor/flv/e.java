package androidx.media3.extractor.flv;

import androidx.media3.common.ParserException;
import androidx.media3.common.m0;
import androidx.media3.common.util.s0;
import androidx.media3.container.h;
import androidx.media3.extractor.a1;
import androidx.media3.extractor.flv.TagPayloadReader;

/* JADX INFO: compiled from: VideoTagPayloadReader.java */
/* JADX INFO: loaded from: classes3.dex */
final class e extends TagPayloadReader {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f55457h = 7;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f55458i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f55459j = 5;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f55460k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f55461l = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s0 f55462b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s0 f55463c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f55464d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f55465e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f55466f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f55467g;

    public e(a1 a1Var) {
        super(a1Var);
        this.f55462b = new s0(h.F);
        this.f55463c = new s0(4);
    }

    @Override // androidx.media3.extractor.flv.TagPayloadReader
    protected boolean b(s0 s0Var) throws TagPayloadReader.UnsupportedFormatException {
        int iU = s0Var.U();
        int i10 = (iU >> 4) & 15;
        int i11 = iU & 15;
        if (i11 != 7) {
            throw new TagPayloadReader.UnsupportedFormatException(android.support.v4.media.a.a("Video format not supported: ", i11));
        }
        this.f55467g = i10;
        return i10 != 5;
    }

    @Override // androidx.media3.extractor.flv.TagPayloadReader
    protected boolean c(s0 s0Var, long j10) throws ParserException {
        int iU = s0Var.U();
        long jC = (((long) s0Var.C()) * 1000) + j10;
        if (iU == 0 && !this.f55465e) {
            s0 s0Var2 = new s0(new byte[s0Var.a()]);
            s0Var.w(s0Var2.f(), 0, s0Var.a());
            androidx.media3.extractor.d dVarB = androidx.media3.extractor.d.b(s0Var2);
            this.f55464d = dVarB.f55288b;
            m0.b bVar = new m0.b();
            bVar.X("video/x-flv");
            bVar.A0("video/avc");
            bVar.V(dVarB.f55298l);
            bVar.H0(dVarB.f55289c);
            bVar.i0(dVarB.f55290d);
            bVar.v0(dVarB.f55297k);
            bVar.l0(dVarB.f55287a);
            this.f55407a.e(bVar.Q());
            this.f55465e = true;
            return false;
        }
        if (iU != 1 || !this.f55465e) {
            return false;
        }
        int i10 = this.f55467g == 1 ? 1 : 0;
        if (!this.f55466f && i10 == 0) {
            return false;
        }
        byte[] bArrF = this.f55463c.f();
        bArrF[0] = 0;
        bArrF[1] = 0;
        bArrF[2] = 0;
        int i11 = 4 - this.f55464d;
        int i12 = 0;
        while (s0Var.a() > 0) {
            s0Var.w(this.f55463c.f(), i11, this.f55464d);
            this.f55463c.j0(0);
            int iY = this.f55463c.Y();
            this.f55462b.j0(0);
            this.f55407a.b(this.f55462b, 4);
            this.f55407a.b(s0Var, iY);
            i12 = i12 + 4 + iY;
        }
        this.f55407a.g(jC, i10, i12, 0, null);
        this.f55466f = true;
        return true;
    }

    @Override // androidx.media3.extractor.flv.TagPayloadReader
    public void d() {
        this.f55466f = false;
    }
}
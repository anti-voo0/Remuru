package androidx.media3.extractor.ogg;

import androidx.media3.common.ParserException;
import androidx.media3.common.g1;
import androidx.media3.common.m0;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.d1;
import androidx.media3.extractor.ogg.i;
import com.google.common.collect.k6;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: OpusReader.java */
/* JADX INFO: loaded from: classes3.dex */
final class h extends i {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final byte[] f56414s = {79, 112, 117, 115, 72, 101, 97, 100};

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final byte[] f56415t = {79, 112, 117, 115, 84, 97, 103, 115};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f56416r;

    h() {
    }

    private static boolean n(s0 s0Var, byte[] bArr) {
        if (s0Var.a() < bArr.length) {
            return false;
        }
        int iG = s0Var.g();
        byte[] bArr2 = new byte[bArr.length];
        s0Var.w(bArr2, 0, bArr.length);
        s0Var.j0(iG);
        return Arrays.equals(bArr2, bArr);
    }

    public static boolean o(s0 s0Var) {
        return n(s0Var, f56414s);
    }

    @Override // androidx.media3.extractor.ogg.i
    protected long f(s0 s0Var) {
        return c(androidx.media3.container.j.e(s0Var.f()));
    }

    @Override // androidx.media3.extractor.ogg.i
    @xc.e(expression = {"#3.format"}, result = false)
    protected boolean h(s0 s0Var, long j10, i.b bVar) throws ParserException {
        if (n(s0Var, f56414s)) {
            byte[] bArrCopyOf = Arrays.copyOf(s0Var.f(), s0Var.j());
            int iC = androidx.media3.container.j.c(bArrCopyOf);
            List listA = androidx.media3.container.j.a(bArrCopyOf);
            if (bVar.f56434a != null) {
                return true;
            }
            m0.b bVar2 = new m0.b();
            bVar2.X("audio/ogg");
            bVar2.A0("audio/opus");
            bVar2.U(iC);
            bVar2.B0(48000);
            bVar2.l0(listA);
            bVar.f56434a = bVar2.Q();
            return true;
        }
        byte[] bArr = f56415t;
        if (!n(s0Var, bArr)) {
            bVar.f56434a.getClass();
            return false;
        }
        bVar.f56434a.getClass();
        if (this.f56416r) {
            return true;
        }
        this.f56416r = true;
        s0Var.l0(bArr.length);
        g1 g1VarD = d1.d(k6.E(d1.k(s0Var, false, false).f55302b));
        if (g1VarD == null) {
            return true;
        }
        m0.b bVarB = bVar.f56434a.b();
        bVarB.s0(g1VarD.b(bVar.f56434a.f48324l));
        bVar.f56434a = bVarB.Q();
        return true;
    }

    @Override // androidx.media3.extractor.ogg.i
    protected void l(boolean z10) {
        super.l(z10);
        if (z10) {
            this.f56416r = false;
        }
    }
}
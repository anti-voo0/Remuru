package androidx.media3.extractor;

import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import java.io.IOException;

/* JADX INFO: compiled from: SingleSampleExtractor.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class u0 implements s {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f57745k = 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f57746l = 2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f57747m = 1024;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f57748n = 1024;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f57749d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f57750e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f57751f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f57752g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f57753h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private u f57754i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private a1 f57755j;

    public u0(int i10, int i11, String str) {
        this.f57749d = i10;
        this.f57750e = i11;
        this.f57751f = str;
    }

    @xc.m({"this.extractorOutput"})
    private void g(String str) {
        a1 a1VarB = this.f57754i.b(1024, 4);
        this.f57755j = a1VarB;
        m0.b bVar = new m0.b();
        bVar.X(str);
        bVar.A0(str);
        a1VarB.e(bVar.Q());
        this.f57754i.o();
        this.f57754i.t(new v0(-9223372036854775807L));
        this.f57753h = 1;
    }

    private void h(t tVar) throws IOException {
        a1 a1Var = this.f57755j;
        a1Var.getClass();
        int iF = a1Var.f(tVar, 1024, true);
        if (iF != -1) {
            this.f57752g += iF;
            return;
        }
        this.f57753h = 2;
        this.f57755j.g(0L, 1, this.f57752g, 0, null);
        this.f57752g = 0;
    }

    @Override // androidx.media3.extractor.s
    public void a(long j10, long j11) {
        if (j10 == 0 || this.f57753h == 1) {
            this.f57753h = 1;
            this.f57752g = 0;
        }
    }

    @Override // androidx.media3.extractor.s
    public int d(t tVar, q0 q0Var) throws IOException {
        int i10 = this.f57753h;
        if (i10 == 1) {
            h(tVar);
            return 0;
        }
        if (i10 == 2) {
            return -1;
        }
        throw new IllegalStateException();
    }

    @Override // androidx.media3.extractor.s
    public boolean e(t tVar) throws IOException {
        com.google.common.base.j0.g0((this.f57749d == -1 || this.f57750e == -1) ? false : true);
        androidx.media3.common.util.s0 s0Var = new androidx.media3.common.util.s0(this.f57750e);
        tVar.j(s0Var.f(), 0, this.f57750e);
        return s0Var.c0() == this.f57749d;
    }

    @Override // androidx.media3.extractor.s
    public void f(u uVar) {
        this.f57754i = uVar;
        g(this.f57751f);
    }

    @Override // androidx.media3.extractor.s
    public void release() {
    }
}
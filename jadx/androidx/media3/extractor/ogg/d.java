package androidx.media3.extractor.ogg;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.a1;
import androidx.media3.extractor.q0;
import androidx.media3.extractor.s;
import androidx.media3.extractor.t;
import androidx.media3.extractor.u;
import androidx.media3.extractor.x;
import java.io.IOException;

/* JADX INFO: compiled from: OggExtractor.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public class d implements s {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final x f56387g = new c();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f56388h = 8;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private u f56389d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private i f56390e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f56391f;

    public static s[] g() {
        return new s[]{new d()};
    }

    private static s0 h(s0 s0Var) {
        s0Var.j0(0);
        return s0Var;
    }

    @xc.e(expression = {"streamReader"}, result = true)
    private boolean i(t tVar) throws IOException {
        f fVar = new f();
        if (fVar.a(tVar, true) && (fVar.f56404b & 2) == 2) {
            int iMin = Math.min(fVar.f56411i, 8);
            s0 s0Var = new s0(iMin);
            tVar.j(s0Var.f(), 0, iMin);
            s0Var.j0(0);
            if (b.p(s0Var)) {
                this.f56390e = new b();
            } else {
                s0Var.j0(0);
                if (j.r(s0Var)) {
                    this.f56390e = new j();
                } else {
                    s0Var.j0(0);
                    if (h.o(s0Var)) {
                        this.f56390e = new h();
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // androidx.media3.extractor.s
    public void a(long j10, long j11) {
        i iVar = this.f56390e;
        if (iVar != null) {
            iVar.m(j10, j11);
        }
    }

    @Override // androidx.media3.extractor.s
    public int d(t tVar, q0 q0Var) throws IOException {
        this.f56389d.getClass();
        if (this.f56390e == null) {
            if (!i(tVar)) {
                throw ParserException.a("Failed to determine bitstream type", null);
            }
            tVar.o();
        }
        if (!this.f56391f) {
            a1 a1VarB = this.f56389d.b(0, 1);
            this.f56389d.o();
            this.f56390e.d(this.f56389d, a1VarB);
            this.f56391f = true;
        }
        return this.f56390e.g(tVar, q0Var);
    }

    @Override // androidx.media3.extractor.s
    public boolean e(t tVar) throws IOException {
        try {
            return i(tVar);
        } catch (ParserException unused) {
            return false;
        }
    }

    @Override // androidx.media3.extractor.s
    public void f(u uVar) {
        this.f56389d = uVar;
    }

    @Override // androidx.media3.extractor.s
    public void release() {
    }
}
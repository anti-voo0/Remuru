package androidx.media3.extractor.ts;

import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.a1;
import androidx.media3.extractor.ts.m0;

/* JADX INFO: compiled from: Id3Reader.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class r implements m {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f57604h = "Id3Reader";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f57605a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a1 f57607c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f57608d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f57610f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f57611g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s0 f57606b = new s0(10);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f57609e = -9223372036854775807L;

    public r(String str) {
        this.f57605a = str;
    }

    @Override // androidx.media3.extractor.ts.m
    public void a(s0 s0Var) {
        this.f57607c.getClass();
        if (this.f57608d) {
            int iA = s0Var.a();
            int i10 = this.f57611g;
            if (i10 < 10) {
                int iMin = Math.min(iA, 10 - i10);
                System.arraycopy(s0Var.f(), s0Var.g(), this.f57606b.f(), this.f57611g, iMin);
                if (this.f57611g + iMin == 10) {
                    this.f57606b.j0(0);
                    if (73 != this.f57606b.U() || 68 != this.f57606b.U() || 51 != this.f57606b.U()) {
                        androidx.media3.common.util.c0.n("Id3Reader", "Discarding invalid ID3 tag");
                        this.f57608d = false;
                        return;
                    } else {
                        this.f57606b.l0(3);
                        this.f57610f = this.f57606b.T() + 10;
                    }
                }
            }
            int iMin2 = Math.min(iA, this.f57610f - this.f57611g);
            this.f57607c.b(s0Var, iMin2);
            this.f57611g += iMin2;
        }
    }

    @Override // androidx.media3.extractor.ts.m
    public void b() {
        this.f57608d = false;
        this.f57609e = -9223372036854775807L;
    }

    @Override // androidx.media3.extractor.ts.m
    public void c(androidx.media3.extractor.u uVar, m0.e eVar) {
        eVar.a();
        a1 a1VarB = uVar.b(eVar.c(), 5);
        this.f57607c = a1VarB;
        m0.b bVar = new m0.b();
        bVar.k0(eVar.b());
        bVar.X(this.f57605a);
        bVar.A0("application/id3");
        a1VarB.e(bVar.Q());
    }

    @Override // androidx.media3.extractor.ts.m
    public void d(long j10, int i10) {
        if ((i10 & 4) == 0) {
            return;
        }
        this.f57608d = true;
        this.f57609e = j10;
        this.f57610f = 0;
        this.f57611g = 0;
    }

    @Override // androidx.media3.extractor.ts.m
    public void e(boolean z10) {
        int i10;
        this.f57607c.getClass();
        if (this.f57608d && (i10 = this.f57610f) != 0 && this.f57611g == i10) {
            com.google.common.base.j0.g0(this.f57609e != -9223372036854775807L);
            this.f57607c.g(this.f57609e, 1, this.f57610f, 0, null);
            this.f57608d = false;
        }
    }
}
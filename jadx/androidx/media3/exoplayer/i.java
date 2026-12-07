package androidx.media3.exoplayer;

/* JADX INFO: compiled from: DefaultMediaClock.java */
/* JADX INFO: loaded from: classes3.dex */
final class i implements x3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q5 f52048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f52049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.q0
    private h5 f52050c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.q0
    private x3 f52051d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f52052e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f52053f;

    /* JADX INFO: compiled from: DefaultMediaClock.java */
    public interface a {
        void r(androidx.media3.common.l1 l1Var);
    }

    public i(a aVar, androidx.media3.common.util.k kVar) {
        this.f52049b = aVar;
        this.f52048a = new q5(kVar);
    }

    private boolean f(boolean z10) {
        h5 h5Var = this.f52050c;
        if (h5Var == null || h5Var.b()) {
            return true;
        }
        if (z10 && this.f52050c.getState() != 2) {
            return true;
        }
        if (this.f52050c.isReady()) {
            return false;
        }
        return z10 || this.f52050c.i();
    }

    private void k(boolean z10) {
        if (f(z10)) {
            this.f52052e = true;
            if (this.f52053f) {
                this.f52048a.b();
                return;
            }
            return;
        }
        x3 x3Var = this.f52051d;
        x3Var.getClass();
        long j10 = x3Var.j();
        if (this.f52052e) {
            if (j10 < this.f52048a.j()) {
                this.f52048a.e();
                return;
            } else {
                this.f52052e = false;
                if (this.f52053f) {
                    this.f52048a.b();
                }
            }
        }
        this.f52048a.a(j10);
        androidx.media3.common.l1 l1VarD = x3Var.d();
        if (l1VarD.equals(this.f52048a.d())) {
            return;
        }
        this.f52048a.c(l1VarD);
        this.f52049b.r(l1VarD);
    }

    public void a(h5 h5Var) {
        if (h5Var == this.f52050c) {
            this.f52051d = null;
            this.f52050c = null;
            this.f52052e = true;
        }
    }

    public void b(h5 h5Var) throws ExoPlaybackException {
        x3 x3Var;
        x3 x3VarZ = h5Var.z();
        if (x3VarZ == null || x3VarZ == (x3Var = this.f52051d)) {
            return;
        }
        if (x3Var != null) {
            throw ExoPlaybackException.q(new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
        this.f52051d = x3VarZ;
        this.f52050c = h5Var;
        x3VarZ.c(this.f52048a.d());
    }

    @Override // androidx.media3.exoplayer.x3
    public void c(androidx.media3.common.l1 l1Var) {
        x3 x3Var = this.f52051d;
        if (x3Var != null) {
            x3Var.c(l1Var);
            l1Var = this.f52051d.d();
        }
        this.f52048a.c(l1Var);
    }

    @Override // androidx.media3.exoplayer.x3
    public androidx.media3.common.l1 d() {
        x3 x3Var = this.f52051d;
        return x3Var != null ? x3Var.d() : this.f52048a.d();
    }

    public void e(long j10) {
        this.f52048a.a(j10);
    }

    public void g() {
        this.f52053f = true;
        this.f52048a.b();
    }

    public void h() {
        this.f52053f = false;
        this.f52048a.e();
    }

    public long i(boolean z10) {
        k(z10);
        return j();
    }

    @Override // androidx.media3.exoplayer.x3
    public long j() {
        if (this.f52052e) {
            return this.f52048a.j();
        }
        x3 x3Var = this.f52051d;
        x3Var.getClass();
        return x3Var.j();
    }

    @Override // androidx.media3.exoplayer.x3
    public boolean n() {
        if (this.f52052e) {
            this.f52048a.getClass();
            return false;
        }
        x3 x3Var = this.f52051d;
        x3Var.getClass();
        return x3Var.n();
    }
}
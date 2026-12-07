package androidx.media3.exoplayer.audio;

/* JADX INFO: compiled from: AudioOffloadSupport.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final q f51124d = new b().d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f51125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f51126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f51127c;

    /* JADX INFO: compiled from: AudioOffloadSupport.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f51128a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f51129b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f51130c;

        public b() {
        }

        public q d() {
            if (this.f51128a || !(this.f51129b || this.f51130c)) {
                return new q(this);
            }
            throw new IllegalStateException("Secondary offload attribute fields are true but primary isFormatSupported is false");
        }

        @y5.a
        public b e(boolean z10) {
            this.f51128a = z10;
            return this;
        }

        @y5.a
        public b f(boolean z10) {
            this.f51129b = z10;
            return this;
        }

        @y5.a
        public b g(boolean z10) {
            this.f51130c = z10;
            return this;
        }

        public b(q qVar) {
            this.f51128a = qVar.f51125a;
            this.f51129b = qVar.f51126b;
            this.f51130c = qVar.f51127c;
        }
    }

    public b a() {
        return new b(this);
    }

    public boolean equals(@androidx.annotation.q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && q.class == obj.getClass()) {
            q qVar = (q) obj;
            if (this.f51125a == qVar.f51125a && this.f51126b == qVar.f51126b && this.f51127c == qVar.f51127c) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f51125a ? 1 : 0) << 2) + ((this.f51126b ? 1 : 0) << 1) + (this.f51127c ? 1 : 0);
    }

    private q(b bVar) {
        this.f51125a = bVar.f51128a;
        this.f51126b = bVar.f51129b;
        this.f51127c = bVar.f51130c;
    }
}
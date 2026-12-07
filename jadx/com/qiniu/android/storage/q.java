package com.qiniu.android.storage;

/* JADX INFO: compiled from: UpProgress.java */
/* JADX INFO: loaded from: classes5.dex */
class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f94199a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f94200b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s f94201c;

    /* JADX INFO: compiled from: UpProgress.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f94202a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f94203b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f94204c;

        a(String str, long j10, long j11) {
            this.f94202a = str;
            this.f94203b = j10;
            this.f94204c = j11;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.qiniu.android.utils.q.k("key:" + this.f94202a + " progress uploadBytes:" + this.f94203b + " totalBytes:" + this.f94204c);
            ((r) q.this.f94201c).a(this.f94202a, this.f94203b, this.f94204c);
        }
    }

    /* JADX INFO: compiled from: UpProgress.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f94206a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ double f94207b;

        b(String str, double d10) {
            this.f94206a = str;
            this.f94207b = d10;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.qiniu.android.utils.q.k("key:" + this.f94206a + " progress:" + this.f94207b);
            q.this.f94201c.b(this.f94206a, this.f94207b);
        }
    }

    q(s sVar) {
        this.f94201c = sVar;
    }

    private void b(String str, long j10, long j11) {
        s sVar = this.f94201c;
        if (sVar == null) {
            return;
        }
        if (sVar instanceof r) {
            com.qiniu.android.utils.b.g(new a(str, j10, j11));
        } else {
            if (j11 <= 0) {
                return;
            }
            com.qiniu.android.utils.b.g(new b(str, j10 / j11));
        }
    }

    public void c(String str, long j10) {
        b(str, j10, j10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0030, code lost:
    
        if (r6 > r4.f94199a) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void d(String str, long j10, long j11) throws Throwable {
        if (this.f94201c != null && j10 >= 0 && (j11 <= 0 || j10 <= j11)) {
            if (j11 > 0) {
                synchronized (this) {
                    try {
                        if (this.f94199a < 0) {
                            this.f94199a = (long) (j11 * 0.95d);
                        }
                    } finally {
                    }
                }
            }
            synchronized (this) {
                try {
                    try {
                        if (j10 > this.f94200b) {
                            this.f94200b = j10;
                            b(str, j10, j11);
                        }
                    } catch (Throwable th) {
                        th = th;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        }
    }
}
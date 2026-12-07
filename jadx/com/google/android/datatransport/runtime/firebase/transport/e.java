package com.google.android.datatransport.runtime.firebase.transport;

/* JADX INFO: compiled from: StorageMetrics.java */
/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final e f77522c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f77523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f77524b;

    /* JADX INFO: compiled from: StorageMetrics.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f77525a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f77526b = 0;

        a() {
        }

        public e a() {
            return new e(this.f77525a, this.f77526b);
        }

        public a b(long j10) {
            this.f77525a = j10;
            return this;
        }

        public a c(long j10) {
            this.f77526b = j10;
            return this;
        }
    }

    e(long j10, long j11) {
        this.f77523a = j10;
        this.f77524b = j11;
    }

    public static e b() {
        return f77522c;
    }

    public static a d() {
        return new a();
    }

    @com.google.firebase.encoders.proto.d(tag = 1)
    public long a() {
        return this.f77523a;
    }

    @com.google.firebase.encoders.proto.d(tag = 2)
    public long c() {
        return this.f77524b;
    }
}
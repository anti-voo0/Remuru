package com.google.android.datatransport.runtime.firebase.transport;

/* JADX INFO: compiled from: TimeWindow.java */
/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final f f77527c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f77528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f77529b;

    /* JADX INFO: compiled from: TimeWindow.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f77530a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f77531b = 0;

        a() {
        }

        public f a() {
            return new f(this.f77530a, this.f77531b);
        }

        public a b(long j10) {
            this.f77531b = j10;
            return this;
        }

        public a c(long j10) {
            this.f77530a = j10;
            return this;
        }
    }

    f(long j10, long j11) {
        this.f77528a = j10;
        this.f77529b = j11;
    }

    public static f a() {
        return f77527c;
    }

    public static a d() {
        return new a();
    }

    @com.google.firebase.encoders.proto.d(tag = 2)
    public long b() {
        return this.f77529b;
    }

    @com.google.firebase.encoders.proto.d(tag = 1)
    public long c() {
        return this.f77528a;
    }
}
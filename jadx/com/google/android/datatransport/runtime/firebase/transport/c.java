package com.google.android.datatransport.runtime.firebase.transport;

/* JADX INFO: compiled from: LogEventDropped.java */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c f77512c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f77513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f77514b;

    /* JADX INFO: compiled from: LogEventDropped.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f77515a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private b f77516b = b.REASON_UNKNOWN;

        a() {
        }

        public c a() {
            return new c(this.f77515a, this.f77516b);
        }

        public a b(long j10) {
            this.f77515a = j10;
            return this;
        }

        public a c(b bVar) {
            this.f77516b = bVar;
            return this;
        }
    }

    /* JADX INFO: compiled from: LogEventDropped.java */
    public enum b implements com.google.firebase.encoders.proto.c {
        REASON_UNKNOWN(0),
        MESSAGE_TOO_OLD(1),
        CACHE_FULL(2),
        PAYLOAD_TOO_BIG(3),
        MAX_RETRIES_REACHED(4),
        INVALID_PAYLOD(5),
        SERVER_ERROR(6);

        private final int number_;

        b(int i10) {
            this.number_ = i10;
        }

        @Override // com.google.firebase.encoders.proto.c
        public int getNumber() {
            return this.number_;
        }
    }

    c(long j10, b bVar) {
        this.f77513a = j10;
        this.f77514b = bVar;
    }

    public static c a() {
        return f77512c;
    }

    public static a d() {
        return new a();
    }

    @com.google.firebase.encoders.proto.d(tag = 1)
    public long b() {
        return this.f77513a;
    }

    @com.google.firebase.encoders.proto.d(tag = 3)
    public b c() {
        return this.f77514b;
    }
}
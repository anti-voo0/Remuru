package com.google.firebase.messaging.reporting;

/* JADX INFO: compiled from: MessagingClientEvent.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final a f90019p = new C0966a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f90020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f90021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f90022c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f90023d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f90024e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f90025f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f90026g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f90027h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f90028i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f90029j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f90030k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final b f90031l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f90032m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final long f90033n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final String f90034o;

    /* JADX INFO: renamed from: com.google.firebase.messaging.reporting.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MessagingClientEvent.java */
    public static final class C0966a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f90035a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f90036b = "";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f90037c = "";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private c f90038d = c.UNKNOWN;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private d f90039e = d.UNKNOWN_OS;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f90040f = "";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f90041g = "";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f90042h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f90043i = 0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private String f90044j = "";

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f90045k = 0;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private b f90046l = b.UNKNOWN_EVENT;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private String f90047m = "";

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private long f90048n = 0;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private String f90049o = "";

        C0966a() {
        }

        public a a() {
            return new a(this.f90035a, this.f90036b, this.f90037c, this.f90038d, this.f90039e, this.f90040f, this.f90041g, this.f90042h, this.f90043i, this.f90044j, this.f90045k, this.f90046l, this.f90047m, this.f90048n, this.f90049o);
        }

        public C0966a b(String str) {
            this.f90047m = str;
            return this;
        }

        public C0966a c(long j10) {
            this.f90045k = j10;
            return this;
        }

        public C0966a d(long j10) {
            this.f90048n = j10;
            return this;
        }

        public C0966a e(String str) {
            this.f90041g = str;
            return this;
        }

        public C0966a f(String str) {
            this.f90049o = str;
            return this;
        }

        public C0966a g(b bVar) {
            this.f90046l = bVar;
            return this;
        }

        public C0966a h(String str) {
            this.f90037c = str;
            return this;
        }

        public C0966a i(String str) {
            this.f90036b = str;
            return this;
        }

        public C0966a j(c cVar) {
            this.f90038d = cVar;
            return this;
        }

        public C0966a k(String str) {
            this.f90040f = str;
            return this;
        }

        public C0966a l(int i10) {
            this.f90042h = i10;
            return this;
        }

        public C0966a m(long j10) {
            this.f90035a = j10;
            return this;
        }

        public C0966a n(d dVar) {
            this.f90039e = dVar;
            return this;
        }

        public C0966a o(String str) {
            this.f90044j = str;
            return this;
        }

        public C0966a p(int i10) {
            this.f90043i = i10;
            return this;
        }
    }

    /* JADX INFO: compiled from: MessagingClientEvent.java */
    public enum b implements com.google.firebase.encoders.proto.c {
        UNKNOWN_EVENT(0),
        MESSAGE_DELIVERED(1),
        MESSAGE_OPEN(2);

        private final int number_;

        b(int i10) {
            this.number_ = i10;
        }

        @Override // com.google.firebase.encoders.proto.c
        public int getNumber() {
            return this.number_;
        }
    }

    /* JADX INFO: compiled from: MessagingClientEvent.java */
    public enum c implements com.google.firebase.encoders.proto.c {
        UNKNOWN(0),
        DATA_MESSAGE(1),
        TOPIC(2),
        DISPLAY_NOTIFICATION(3);

        private final int number_;

        c(int i10) {
            this.number_ = i10;
        }

        @Override // com.google.firebase.encoders.proto.c
        public int getNumber() {
            return this.number_;
        }
    }

    /* JADX INFO: compiled from: MessagingClientEvent.java */
    public enum d implements com.google.firebase.encoders.proto.c {
        UNKNOWN_OS(0),
        ANDROID(1),
        IOS(2),
        WEB(3);

        private final int number_;

        d(int i10) {
            this.number_ = i10;
        }

        @Override // com.google.firebase.encoders.proto.c
        public int getNumber() {
            return this.number_;
        }
    }

    a(long j10, String str, String str2, c cVar, d dVar, String str3, String str4, int i10, int i11, String str5, long j11, b bVar, String str6, long j12, String str7) {
        this.f90020a = j10;
        this.f90021b = str;
        this.f90022c = str2;
        this.f90023d = cVar;
        this.f90024e = dVar;
        this.f90025f = str3;
        this.f90026g = str4;
        this.f90027h = i10;
        this.f90028i = i11;
        this.f90029j = str5;
        this.f90030k = j11;
        this.f90031l = bVar;
        this.f90032m = str6;
        this.f90033n = j12;
        this.f90034o = str7;
    }

    public static a f() {
        return f90019p;
    }

    public static C0966a q() {
        return new C0966a();
    }

    @com.google.firebase.encoders.proto.d(tag = 13)
    public String a() {
        return this.f90032m;
    }

    @com.google.firebase.encoders.proto.d(tag = 11)
    public long b() {
        return this.f90030k;
    }

    @com.google.firebase.encoders.proto.d(tag = 14)
    public long c() {
        return this.f90033n;
    }

    @com.google.firebase.encoders.proto.d(tag = 7)
    public String d() {
        return this.f90026g;
    }

    @com.google.firebase.encoders.proto.d(tag = 15)
    public String e() {
        return this.f90034o;
    }

    @com.google.firebase.encoders.proto.d(tag = 12)
    public b g() {
        return this.f90031l;
    }

    @com.google.firebase.encoders.proto.d(tag = 3)
    public String h() {
        return this.f90022c;
    }

    @com.google.firebase.encoders.proto.d(tag = 2)
    public String i() {
        return this.f90021b;
    }

    @com.google.firebase.encoders.proto.d(tag = 4)
    public c j() {
        return this.f90023d;
    }

    @com.google.firebase.encoders.proto.d(tag = 6)
    public String k() {
        return this.f90025f;
    }

    @com.google.firebase.encoders.proto.d(tag = 8)
    public int l() {
        return this.f90027h;
    }

    @com.google.firebase.encoders.proto.d(tag = 1)
    public long m() {
        return this.f90020a;
    }

    @com.google.firebase.encoders.proto.d(tag = 5)
    public d n() {
        return this.f90024e;
    }

    @com.google.firebase.encoders.proto.d(tag = 10)
    public String o() {
        return this.f90029j;
    }

    @com.google.firebase.encoders.proto.d(tag = 9)
    public int p() {
        return this.f90028i;
    }
}
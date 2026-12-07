package org.tensorflow.lite.nnapi;

import org.tensorflow.lite.TensorFlowLite;
import org.tensorflow.lite.c;
import org.tensorflow.lite.h;

/* JADX INFO: compiled from: NnApiDelegate.java */
/* JADX INFO: loaded from: classes7.dex */
public class a implements c, AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private C1294a f118003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f118004b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f118005c;

    /* JADX INFO: renamed from: org.tensorflow.lite.nnapi.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: NnApiDelegate.java */
    public static final class C1294a {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final int f118006i = -1;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final int f118007j = 0;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final int f118008k = 1;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final int f118009l = 2;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f118010a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f118011b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f118012c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f118013d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Integer f118014e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Boolean f118015f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Boolean f118016g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f118017h = 0;

        public String a() {
            return this.f118011b;
        }

        public boolean b() {
            Boolean bool = this.f118016g;
            return bool != null && bool.booleanValue();
        }

        public String c() {
            return this.f118012c;
        }

        public int d() {
            return this.f118010a;
        }

        public int e() {
            Integer num = this.f118014e;
            if (num == null) {
                return -1;
            }
            return num.intValue();
        }

        public String f() {
            return this.f118013d;
        }

        public long g() {
            return this.f118017h;
        }

        public Boolean h() {
            return this.f118015f;
        }

        public C1294a i(String name) {
            this.f118011b = name;
            return this;
        }

        public C1294a j(boolean enable) {
            this.f118016g = Boolean.valueOf(enable);
            return this;
        }

        public C1294a k(String cacheDir) {
            this.f118012c = cacheDir;
            return this;
        }

        public C1294a l(int preference) {
            this.f118010a = preference;
            return this;
        }

        public C1294a m(int limit) {
            this.f118014e = Integer.valueOf(limit);
            return this;
        }

        public C1294a n(String modelToken) {
            this.f118013d = modelToken;
            return this;
        }

        public C1294a o(long handle) {
            this.f118017h = handle;
            return this;
        }

        public C1294a p(boolean enable) {
            this.f118015f = Boolean.valueOf(enable);
            return this;
        }
    }

    /* JADX INFO: compiled from: NnApiDelegate.java */
    public interface b extends c, AutoCloseable {
        int V1();

        @Override // org.tensorflow.lite.c, java.io.Closeable, java.lang.AutoCloseable
        void close();
    }

    public a(C1294a options) {
        TensorFlowLite.d();
        this.f118003a = options;
    }

    private void a() {
        if (this.f118004b == null) {
            throw new IllegalStateException(this.f118005c ? "Should not access delegate after delegate has been closed." : "Should not access delegate before interpreter has been constructed.");
        }
    }

    @Override // org.tensorflow.lite.c
    public long M1() {
        a();
        return this.f118004b.M1();
    }

    public int V1() {
        if (!this.f118005c) {
            return 0;
        }
        a();
        return this.f118004b.V1();
    }

    public boolean b() {
        return V1() != 0;
    }

    public void c(h interpreterFactoryApi) {
        this.f118004b = interpreterFactoryApi.c(this.f118003a);
        this.f118005c = true;
    }

    @Override // org.tensorflow.lite.c, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        b bVar = this.f118004b;
        if (bVar != null) {
            bVar.close();
            this.f118004b = null;
        }
    }

    public a() {
        this(new C1294a());
    }
}
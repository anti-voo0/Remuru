package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.firebase.crashlytics.internal.model.a0;
import com.google.firebase.crashlytics.internal.model.b;
import com.google.firebase.crashlytics.internal.model.b0;
import com.google.firebase.crashlytics.internal.model.d;
import com.google.firebase.crashlytics.internal.model.e;
import com.google.firebase.crashlytics.internal.model.f;
import com.google.firebase.crashlytics.internal.model.g;
import com.google.firebase.crashlytics.internal.model.h;
import com.google.firebase.crashlytics.internal.model.i;
import com.google.firebase.crashlytics.internal.model.j;
import com.google.firebase.crashlytics.internal.model.k;
import com.google.firebase.crashlytics.internal.model.l;
import com.google.firebase.crashlytics.internal.model.m;
import com.google.firebase.crashlytics.internal.model.n;
import com.google.firebase.crashlytics.internal.model.o;
import com.google.firebase.crashlytics.internal.model.p;
import com.google.firebase.crashlytics.internal.model.q;
import com.google.firebase.crashlytics.internal.model.r;
import com.google.firebase.crashlytics.internal.model.s;
import com.google.firebase.crashlytics.internal.model.t;
import com.google.firebase.crashlytics.internal.model.u;
import com.google.firebase.crashlytics.internal.model.v;
import com.google.firebase.crashlytics.internal.model.w;
import com.google.firebase.crashlytics.internal.model.x;
import com.google.firebase.crashlytics.internal.model.y;
import com.google.firebase.crashlytics.internal.model.z;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.charset.Charset;
import java.util.List;
import m6.a;
import r5.c;

/* JADX INFO: compiled from: CrashlyticsReport.java */
/* JADX INFO: loaded from: classes5.dex */
@m6.a
@r5.c
public abstract class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Charset f88991a = Charset.forName("UTF-8");

    /* JADX INFO: compiled from: CrashlyticsReport.java */
    @r5.c
    public static abstract class a {

        /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.g0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CrashlyticsReport.java */
        @r5.c
        public static abstract class AbstractC0939a {

            /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.g0$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: CrashlyticsReport.java */
            @c.a
            public static abstract class AbstractC0940a {
                @o0
                public abstract AbstractC0939a a();

                @o0
                public abstract AbstractC0940a b(@o0 String str);

                @o0
                public abstract AbstractC0940a c(@o0 String str);

                @o0
                public abstract AbstractC0940a d(@o0 String str);
            }

            @o0
            public static AbstractC0940a a() {
                return new e.b();
            }

            @o0
            public abstract String b();

            @o0
            public abstract String c();

            @o0
            public abstract String d();
        }

        /* JADX INFO: compiled from: CrashlyticsReport.java */
        @c.a
        public static abstract class b {
            @o0
            public abstract a a();

            @o0
            public abstract b b(@q0 List<AbstractC0939a> list);

            @o0
            public abstract b c(@o0 int i10);

            @o0
            public abstract b d(@o0 int i10);

            @o0
            public abstract b e(@o0 String str);

            @o0
            public abstract b f(@o0 long j10);

            @o0
            public abstract b g(@o0 int i10);

            @o0
            public abstract b h(@o0 long j10);

            @o0
            public abstract b i(@o0 long j10);

            @o0
            public abstract b j(@q0 String str);
        }

        @o0
        public static b a() {
            return new d.b();
        }

        @q0
        public abstract List<AbstractC0939a> b();

        @o0
        public abstract int c();

        @o0
        public abstract int d();

        @o0
        public abstract String e();

        @o0
        public abstract long f();

        @o0
        public abstract int g();

        @o0
        public abstract long h();

        @o0
        public abstract long i();

        @q0
        public abstract String j();
    }

    /* JADX INFO: compiled from: CrashlyticsReport.java */
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        public static final int f88992e0 = 5;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public static final int f88993f0 = 6;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        public static final int f88994g0 = 9;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        public static final int f88995h0 = 0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        public static final int f88996i0 = 1;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        public static final int f88997j0 = 7;
    }

    /* JADX INFO: compiled from: CrashlyticsReport.java */
    @c.a
    public static abstract class c {
        @o0
        public abstract g0 a();

        @o0
        public abstract c b(a aVar);

        @o0
        public abstract c c(@q0 String str);

        @o0
        public abstract c d(@o0 String str);

        @o0
        public abstract c e(@o0 String str);

        @o0
        public abstract c f(@q0 String str);

        @o0
        public abstract c g(@q0 String str);

        @o0
        public abstract c h(@o0 String str);

        @o0
        public abstract c i(@o0 String str);

        @o0
        public abstract c j(e eVar);

        @o0
        public abstract c k(int i10);

        @o0
        public abstract c l(@o0 String str);

        @o0
        public abstract c m(@o0 f fVar);
    }

    /* JADX INFO: compiled from: CrashlyticsReport.java */
    @r5.c
    public static abstract class d {

        /* JADX INFO: compiled from: CrashlyticsReport.java */
        @c.a
        public static abstract class a {
            @o0
            public abstract d a();

            @o0
            public abstract a b(@o0 String str);

            @o0
            public abstract a c(@o0 String str);
        }

        @o0
        public static a a() {
            return new f.b();
        }

        @o0
        public abstract String b();

        @o0
        public abstract String c();
    }

    /* JADX INFO: compiled from: CrashlyticsReport.java */
    @r5.c
    public static abstract class e {

        /* JADX INFO: compiled from: CrashlyticsReport.java */
        @c.a
        public static abstract class a {
            public abstract e a();

            public abstract a b(List<b> list);

            public abstract a c(String str);
        }

        /* JADX INFO: compiled from: CrashlyticsReport.java */
        @r5.c
        public static abstract class b {

            /* JADX INFO: compiled from: CrashlyticsReport.java */
            @c.a
            public static abstract class a {
                public abstract b a();

                public abstract a b(byte[] bArr);

                public abstract a c(String str);
            }

            @o0
            public static a a() {
                return new h.b();
            }

            @o0
            public abstract byte[] b();

            @o0
            public abstract String c();
        }

        @o0
        public static a a() {
            return new g.b();
        }

        @o0
        public abstract List<b> b();

        @q0
        public abstract String c();

        abstract a d();
    }

    /* JADX INFO: compiled from: CrashlyticsReport.java */
    @r5.c
    public static abstract class f {

        /* JADX INFO: compiled from: CrashlyticsReport.java */
        @r5.c
        public static abstract class a {

            /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.g0$f$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: CrashlyticsReport.java */
            @c.a
            public static abstract class AbstractC0941a {
                @o0
                public abstract a a();

                @o0
                public abstract AbstractC0941a b(@q0 String str);

                @o0
                public abstract AbstractC0941a c(@q0 String str);

                @o0
                public abstract AbstractC0941a d(@o0 String str);

                @o0
                public abstract AbstractC0941a e(@o0 String str);

                @o0
                public abstract AbstractC0941a f(@o0 String str);

                @o0
                public abstract AbstractC0941a g(@o0 b bVar);

                @o0
                public abstract AbstractC0941a h(@o0 String str);
            }

            /* JADX INFO: compiled from: CrashlyticsReport.java */
            @r5.c
            public static abstract class b {

                /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.g0$f$a$b$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: CrashlyticsReport.java */
                @c.a
                public static abstract class AbstractC0942a {
                    @o0
                    public abstract b a();

                    @o0
                    public abstract AbstractC0942a b(@o0 String str);
                }

                @o0
                public static AbstractC0942a a() {
                    return new k.b();
                }

                @o0
                public abstract String b();

                @o0
                protected abstract AbstractC0942a c();
            }

            @o0
            public static AbstractC0941a a() {
                return new j.b();
            }

            @q0
            public abstract String b();

            @q0
            public abstract String c();

            @q0
            public abstract String d();

            @o0
            public abstract String e();

            @q0
            public abstract String f();

            @q0
            public abstract b g();

            @o0
            public abstract String h();

            @o0
            protected abstract AbstractC0941a i();

            @o0
            a j(@o0 String str) {
                b bVarG = g();
                b.AbstractC0942a abstractC0942aC = bVarG != null ? bVarG.c() : new k.b();
                AbstractC0941a abstractC0941aI = i();
                abstractC0942aC.b(str);
                abstractC0941aI.g(abstractC0942aC.a());
                return abstractC0941aI.a();
            }
        }

        /* JADX INFO: compiled from: CrashlyticsReport.java */
        @c.a
        public static abstract class b {
            @o0
            public abstract f a();

            @o0
            public abstract b b(@o0 a aVar);

            @o0
            public abstract b c(@q0 String str);

            @o0
            public abstract b d(boolean z10);

            @o0
            public abstract b e(@o0 c cVar);

            @o0
            public abstract b f(@o0 Long l10);

            @o0
            public abstract b g(@o0 List<d> list);

            @o0
            public abstract b h(@o0 String str);

            @o0
            public abstract b i(int i10);

            @o0
            public abstract b j(@o0 String str);

            @o0
            public b k(@o0 byte[] bArr) {
                return j(new String(bArr, g0.f88991a));
            }

            @o0
            public abstract b l(@o0 e eVar);

            @o0
            public abstract b m(long j10);

            @o0
            public abstract b n(@o0 AbstractC0956f abstractC0956f);
        }

        /* JADX INFO: compiled from: CrashlyticsReport.java */
        @r5.c
        public static abstract class c {

            /* JADX INFO: compiled from: CrashlyticsReport.java */
            @c.a
            public static abstract class a {
                @o0
                public abstract c a();

                @o0
                public abstract a b(int i10);

                @o0
                public abstract a c(int i10);

                @o0
                public abstract a d(long j10);

                @o0
                public abstract a e(@o0 String str);

                @o0
                public abstract a f(@o0 String str);

                @o0
                public abstract a g(@o0 String str);

                @o0
                public abstract a h(long j10);

                @o0
                public abstract a i(boolean z10);

                @o0
                public abstract a j(int i10);
            }

            @o0
            public static a a() {
                return new l.b();
            }

            @o0
            public abstract int b();

            public abstract int c();

            public abstract long d();

            @o0
            public abstract String e();

            @o0
            public abstract String f();

            @o0
            public abstract String g();

            public abstract long h();

            public abstract int i();

            public abstract boolean j();
        }

        /* JADX INFO: compiled from: CrashlyticsReport.java */
        @r5.c
        public static abstract class d {

            /* JADX INFO: compiled from: CrashlyticsReport.java */
            @r5.c
            public static abstract class a {

                /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.g0$f$d$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: CrashlyticsReport.java */
                @c.a
                public static abstract class AbstractC0943a {
                    @o0
                    public abstract a a();

                    @o0
                    public abstract AbstractC0943a b(@q0 List<c> list);

                    @o0
                    public abstract AbstractC0943a c(@q0 Boolean bool);

                    @o0
                    public abstract AbstractC0943a d(@q0 c cVar);

                    @o0
                    public abstract AbstractC0943a e(@o0 List<d> list);

                    @o0
                    public abstract AbstractC0943a f(@o0 b bVar);

                    @o0
                    public abstract AbstractC0943a g(@o0 List<d> list);

                    @o0
                    public abstract AbstractC0943a h(int i10);
                }

                /* JADX INFO: compiled from: CrashlyticsReport.java */
                @r5.c
                public static abstract class b {

                    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.g0$f$d$a$b$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: CrashlyticsReport.java */
                    @r5.c
                    public static abstract class AbstractC0944a {

                        /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.g0$f$d$a$b$a$a, reason: collision with other inner class name */
                        /* JADX INFO: compiled from: CrashlyticsReport.java */
                        @c.a
                        public static abstract class AbstractC0945a {
                            @o0
                            public abstract AbstractC0944a a();

                            @o0
                            public abstract AbstractC0945a b(long j10);

                            @o0
                            public abstract AbstractC0945a c(@o0 String str);

                            @o0
                            public abstract AbstractC0945a d(long j10);

                            @o0
                            public abstract AbstractC0945a e(@q0 String str);

                            @o0
                            public AbstractC0945a f(@o0 byte[] bArr) {
                                return e(new String(bArr, g0.f88991a));
                            }
                        }

                        @o0
                        public static AbstractC0945a a() {
                            return new p.b();
                        }

                        @o0
                        public abstract long b();

                        @o0
                        public abstract String c();

                        public abstract long d();

                        @q0
                        @a.b
                        public abstract String e();

                        @q0
                        @a.InterfaceC1212a(name = "uuid")
                        public byte[] f() {
                            String strE = e();
                            if (strE != null) {
                                return strE.getBytes(g0.f88991a);
                            }
                            return null;
                        }
                    }

                    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.g0$f$d$a$b$b, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: CrashlyticsReport.java */
                    @c.a
                    public static abstract class AbstractC0946b {
                        @o0
                        public abstract b a();

                        @o0
                        public abstract AbstractC0946b b(@o0 a aVar);

                        @o0
                        public abstract AbstractC0946b c(@o0 List<AbstractC0944a> list);

                        @o0
                        public abstract AbstractC0946b d(@o0 c cVar);

                        @o0
                        public abstract AbstractC0946b e(@o0 AbstractC0948d abstractC0948d);

                        @o0
                        public abstract AbstractC0946b f(@o0 List<e> list);
                    }

                    /* JADX INFO: compiled from: CrashlyticsReport.java */
                    @r5.c
                    public static abstract class c {

                        /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.g0$f$d$a$b$c$a, reason: collision with other inner class name */
                        /* JADX INFO: compiled from: CrashlyticsReport.java */
                        @c.a
                        public static abstract class AbstractC0947a {
                            @o0
                            public abstract c a();

                            @o0
                            public abstract AbstractC0947a b(@o0 c cVar);

                            @o0
                            public abstract AbstractC0947a c(@o0 List<e.AbstractC0951b> list);

                            @o0
                            public abstract AbstractC0947a d(int i10);

                            @o0
                            public abstract AbstractC0947a e(@o0 String str);

                            @o0
                            public abstract AbstractC0947a f(@o0 String str);
                        }

                        @o0
                        public static AbstractC0947a a() {
                            return new q.b();
                        }

                        @q0
                        public abstract c b();

                        @o0
                        public abstract List<e.AbstractC0951b> c();

                        public abstract int d();

                        @q0
                        public abstract String e();

                        @o0
                        public abstract String f();
                    }

                    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.g0$f$d$a$b$d, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: CrashlyticsReport.java */
                    @r5.c
                    public static abstract class AbstractC0948d {

                        /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.g0$f$d$a$b$d$a, reason: collision with other inner class name */
                        /* JADX INFO: compiled from: CrashlyticsReport.java */
                        @c.a
                        public static abstract class AbstractC0949a {
                            @o0
                            public abstract AbstractC0948d a();

                            @o0
                            public abstract AbstractC0949a b(long j10);

                            @o0
                            public abstract AbstractC0949a c(@o0 String str);

                            @o0
                            public abstract AbstractC0949a d(@o0 String str);
                        }

                        @o0
                        public static AbstractC0949a a() {
                            return new r.b();
                        }

                        @o0
                        public abstract long b();

                        @o0
                        public abstract String c();

                        @o0
                        public abstract String d();
                    }

                    /* JADX INFO: compiled from: CrashlyticsReport.java */
                    @r5.c
                    public static abstract class e {

                        /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.g0$f$d$a$b$e$a, reason: collision with other inner class name */
                        /* JADX INFO: compiled from: CrashlyticsReport.java */
                        @c.a
                        public static abstract class AbstractC0950a {
                            @o0
                            public abstract e a();

                            @o0
                            public abstract AbstractC0950a b(@o0 List<AbstractC0951b> list);

                            @o0
                            public abstract AbstractC0950a c(int i10);

                            @o0
                            public abstract AbstractC0950a d(@o0 String str);
                        }

                        /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.g0$f$d$a$b$e$b, reason: collision with other inner class name */
                        /* JADX INFO: compiled from: CrashlyticsReport.java */
                        @r5.c
                        public static abstract class AbstractC0951b {

                            /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.g0$f$d$a$b$e$b$a, reason: collision with other inner class name */
                            /* JADX INFO: compiled from: CrashlyticsReport.java */
                            @c.a
                            public static abstract class AbstractC0952a {
                                @o0
                                public abstract AbstractC0951b a();

                                @o0
                                public abstract AbstractC0952a b(@o0 String str);

                                @o0
                                public abstract AbstractC0952a c(int i10);

                                @o0
                                public abstract AbstractC0952a d(long j10);

                                @o0
                                public abstract AbstractC0952a e(long j10);

                                @o0
                                public abstract AbstractC0952a f(@o0 String str);
                            }

                            @o0
                            public static AbstractC0952a a() {
                                return new t.b();
                            }

                            @q0
                            public abstract String b();

                            public abstract int c();

                            public abstract long d();

                            public abstract long e();

                            @o0
                            public abstract String f();
                        }

                        @o0
                        public static AbstractC0950a a() {
                            return new s.b();
                        }

                        @o0
                        public abstract List<AbstractC0951b> b();

                        public abstract int c();

                        @o0
                        public abstract String d();
                    }

                    @o0
                    public static AbstractC0946b a() {
                        return new o.b();
                    }

                    @q0
                    public abstract a b();

                    @o0
                    public abstract List<AbstractC0944a> c();

                    @q0
                    public abstract c d();

                    @o0
                    public abstract AbstractC0948d e();

                    @q0
                    public abstract List<e> f();
                }

                /* JADX INFO: compiled from: CrashlyticsReport.java */
                @r5.c
                public static abstract class c {

                    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.g0$f$d$a$c$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: CrashlyticsReport.java */
                    @c.a
                    public static abstract class AbstractC0953a {
                        @o0
                        public abstract c a();

                        @o0
                        public abstract AbstractC0953a b(boolean z10);

                        @o0
                        public abstract AbstractC0953a c(int i10);

                        @o0
                        public abstract AbstractC0953a d(int i10);

                        @o0
                        public abstract AbstractC0953a e(@o0 String str);
                    }

                    @o0
                    public static AbstractC0953a a() {
                        return new u.b();
                    }

                    public abstract int b();

                    public abstract int c();

                    @o0
                    public abstract String d();

                    public abstract boolean e();
                }

                @o0
                public static AbstractC0943a a() {
                    return new n.b();
                }

                @q0
                public abstract List<c> b();

                @q0
                public abstract Boolean c();

                @q0
                public abstract c d();

                @q0
                public abstract List<d> e();

                @o0
                public abstract b f();

                @q0
                public abstract List<d> g();

                public abstract int h();

                @o0
                public abstract AbstractC0943a i();
            }

            /* JADX INFO: compiled from: CrashlyticsReport.java */
            @c.a
            public static abstract class b {
                @o0
                public abstract d a();

                @o0
                public abstract b b(@o0 a aVar);

                @o0
                public abstract b c(@o0 c cVar);

                @o0
                public abstract b d(@o0 AbstractC0954d abstractC0954d);

                @o0
                public abstract b e(@o0 AbstractC0955f abstractC0955f);

                @o0
                public abstract b f(long j10);

                @o0
                public abstract b g(@o0 String str);
            }

            /* JADX INFO: compiled from: CrashlyticsReport.java */
            @r5.c
            public static abstract class c {

                /* JADX INFO: compiled from: CrashlyticsReport.java */
                @c.a
                public static abstract class a {
                    @o0
                    public abstract c a();

                    @o0
                    public abstract a b(Double d10);

                    @o0
                    public abstract a c(int i10);

                    @o0
                    public abstract a d(long j10);

                    @o0
                    public abstract a e(int i10);

                    @o0
                    public abstract a f(boolean z10);

                    @o0
                    public abstract a g(long j10);
                }

                @o0
                public static a a() {
                    return new v.b();
                }

                @q0
                public abstract Double b();

                public abstract int c();

                public abstract long d();

                public abstract int e();

                public abstract long f();

                public abstract boolean g();
            }

            /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.g0$f$d$d, reason: collision with other inner class name */
            /* JADX INFO: compiled from: CrashlyticsReport.java */
            @r5.c
            public static abstract class AbstractC0954d {

                /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.g0$f$d$d$a */
                /* JADX INFO: compiled from: CrashlyticsReport.java */
                @c.a
                public static abstract class a {
                    @o0
                    public abstract AbstractC0954d a();

                    @o0
                    public abstract a b(@o0 String str);
                }

                @o0
                public static a a() {
                    return new w.b();
                }

                @o0
                public abstract String b();
            }

            /* JADX INFO: compiled from: CrashlyticsReport.java */
            @r5.c
            public static abstract class e {

                /* JADX INFO: compiled from: CrashlyticsReport.java */
                @c.a
                public static abstract class a {
                    @o0
                    public abstract e a();

                    @o0
                    public abstract a b(@o0 String str);

                    @o0
                    public abstract a c(@o0 String str);

                    @o0
                    public abstract a d(@o0 b bVar);

                    @o0
                    public abstract a e(@o0 long j10);
                }

                /* JADX INFO: compiled from: CrashlyticsReport.java */
                @r5.c
                public static abstract class b {

                    /* JADX INFO: compiled from: CrashlyticsReport.java */
                    @c.a
                    public static abstract class a {
                        @o0
                        public abstract b a();

                        @o0
                        public abstract a b(@o0 String str);

                        @o0
                        public abstract a c(@o0 String str);
                    }

                    public static a a() {
                        return new y.b();
                    }

                    @o0
                    public abstract String b();

                    @o0
                    public abstract String c();
                }

                @o0
                public static a a() {
                    return new x.b();
                }

                @o0
                public abstract String b();

                @o0
                public abstract String c();

                @o0
                public abstract b d();

                @o0
                public abstract long e();
            }

            /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.g0$f$d$f, reason: collision with other inner class name */
            /* JADX INFO: compiled from: CrashlyticsReport.java */
            @r5.c
            public static abstract class AbstractC0955f {

                /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.g0$f$d$f$a */
                /* JADX INFO: compiled from: CrashlyticsReport.java */
                @c.a
                public static abstract class a {
                    @o0
                    public abstract AbstractC0955f a();

                    @o0
                    public abstract a b(@o0 List<e> list);
                }

                @o0
                public static a a() {
                    return new z.b();
                }

                @o0
                @a.InterfaceC1212a(name = "assignments")
                public abstract List<e> b();
            }

            @o0
            public static b a() {
                return new m.b();
            }

            @o0
            public abstract a b();

            @o0
            public abstract c c();

            @q0
            public abstract AbstractC0954d d();

            @q0
            public abstract AbstractC0955f e();

            public abstract long f();

            @o0
            public abstract String g();

            @o0
            public abstract b h();
        }

        /* JADX INFO: compiled from: CrashlyticsReport.java */
        @r5.c
        public static abstract class e {

            /* JADX INFO: compiled from: CrashlyticsReport.java */
            @c.a
            public static abstract class a {
                @o0
                public abstract e a();

                @o0
                public abstract a b(@o0 String str);

                @o0
                public abstract a c(boolean z10);

                @o0
                public abstract a d(int i10);

                @o0
                public abstract a e(@o0 String str);
            }

            @o0
            public static a a() {
                return new a0.b();
            }

            @o0
            public abstract String b();

            public abstract int c();

            @o0
            public abstract String d();

            public abstract boolean e();
        }

        /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.g0$f$f, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CrashlyticsReport.java */
        @r5.c
        public static abstract class AbstractC0956f {

            /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.g0$f$f$a */
            /* JADX INFO: compiled from: CrashlyticsReport.java */
            @c.a
            public static abstract class a {
                @o0
                public abstract AbstractC0956f a();

                @o0
                public abstract a b(@o0 String str);
            }

            @o0
            public static a a() {
                return new b0.b();
            }

            @o0
            public abstract String b();
        }

        @o0
        public static b a() {
            i.b bVar = new i.b();
            bVar.d(false);
            return bVar;
        }

        @o0
        public abstract a b();

        @q0
        public abstract String c();

        @q0
        public abstract c d();

        @q0
        public abstract Long e();

        @q0
        public abstract List<d> f();

        @o0
        public abstract String g();

        public abstract int h();

        @o0
        @a.b
        public abstract String i();

        @o0
        @a.InterfaceC1212a(name = "identifier")
        public byte[] j() {
            return i().getBytes(g0.f88991a);
        }

        @q0
        public abstract e k();

        public abstract long l();

        @q0
        public abstract AbstractC0956f m();

        public abstract boolean n();

        @o0
        public abstract b o();

        @o0
        f p(@q0 String str) {
            b bVarO = o();
            bVarO.c(str);
            return bVarO.a();
        }

        @o0
        f q(@o0 List<d> list) {
            b bVarO = o();
            bVarO.g(list);
            return bVarO.a();
        }

        @o0
        f r(@o0 String str) {
            a aVarJ = b().j(str);
            b bVarO = o();
            bVarO.b(aVarJ);
            return bVarO.a();
        }

        @o0
        f s(long j10, boolean z10, @q0 String str) {
            b bVarO = o();
            bVarO.f(Long.valueOf(j10));
            bVarO.d(z10);
            if (str != null) {
                b0.b bVar = new b0.b();
                bVar.b(str);
                bVarO.n(bVar.a());
            }
            return bVarO.a();
        }
    }

    /* JADX INFO: compiled from: CrashlyticsReport.java */
    public enum g {
        INCOMPLETE,
        JAVA,
        NATIVE
    }

    @o0
    public static c b() {
        return new b.C0938b();
    }

    @q0
    public abstract a c();

    @q0
    public abstract String d();

    @o0
    public abstract String e();

    @o0
    public abstract String f();

    @q0
    public abstract String g();

    @q0
    public abstract String h();

    @o0
    public abstract String i();

    @o0
    public abstract String j();

    @q0
    public abstract e k();

    public abstract int l();

    @o0
    public abstract String m();

    @q0
    public abstract f n();

    @a.b
    public g o() {
        return n() != null ? g.JAVA : k() != null ? g.NATIVE : g.INCOMPLETE;
    }

    @o0
    protected abstract c p();

    @o0
    public g0 q(@q0 String str) {
        c cVarP = p();
        cVarP.c(str);
        if (n() != null) {
            cVarP.m(n().p(str));
        }
        return cVarP.a();
    }

    @o0
    public g0 r(a aVar) {
        if (aVar == null) {
            return this;
        }
        c cVarP = p();
        cVarP.b(aVar);
        return cVarP.a();
    }

    @o0
    public g0 s(@o0 List<f.d> list) {
        if (n() == null) {
            throw new IllegalStateException("Reports without sessions cannot have events added to them.");
        }
        c cVarP = p();
        cVarP.m(n().q(list));
        return cVarP.a();
    }

    @o0
    public g0 t(@q0 String str) {
        c cVarP = p();
        cVarP.f(str);
        return cVarP.a();
    }

    @o0
    public g0 u(@q0 String str) {
        c cVarP = p();
        cVarP.g(str);
        return cVarP.a();
    }

    @o0
    public g0 v(@o0 e eVar) {
        c cVarP = p();
        cVarP.m(null);
        cVarP.j(eVar);
        return cVarP.a();
    }

    @o0
    public g0 w(@o0 String str) {
        c cVarP = p();
        e eVarK = k();
        if (eVarK != null) {
            e.a aVarD = eVarK.d();
            aVarD.c(str);
            cVarP.j(aVarD.a());
        }
        f fVarN = n();
        if (fVarN != null) {
            cVarP.m(fVarN.r(str));
        }
        return cVarP.a();
    }

    @o0
    public g0 x(long j10, boolean z10, @q0 String str) {
        c cVarP = p();
        if (n() != null) {
            cVarP.m(n().s(j10, z10, str));
        }
        return cVarP.a();
    }
}
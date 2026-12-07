package com.amap.api.col.s;

import android.content.Context;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Random;

/* JADX INFO: compiled from: StatisticsManager.java */
/* JADX INFO: loaded from: classes3.dex */
public class j2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static boolean f71181a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static int f71182b = 20;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f71183c = 20;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static WeakReference<e2> f71184d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static int f71185e;

    public static void b(Context context) {
        i1.n().submit(new a(context, a.f71188g));
    }

    static void c(Context context, byte[] bArr) throws IOException {
        e2 e2VarA = k2.a(f71184d);
        k2.c(context, e2VarA, g1.f71072h, 1000, 307200, "2");
        if (e2VarA.f71024e == null) {
            e2VarA.f71024e = new m1();
        }
        try {
            f2.c(Integer.toString(new Random().nextInt(100)) + Long.toString(System.nanoTime()), bArr, e2VarA);
        } catch (Throwable th) {
            i1.o(th, "stm", "wts");
        }
    }

    public static synchronized void d(i2 i2Var, Context context) {
        i1.n().submit(new a(context, a.f71186e, i2Var));
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0009, code lost:
    
        if (r4.size() == 0) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized void e(List<i2> list, Context context) {
        if (list != null) {
        }
        return;
        i1.n().submit(new a(context, a.f71187f, list));
    }

    /* JADX INFO: compiled from: StatisticsManager.java */
    static class a implements Runnable {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static int f71186e = 1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static int f71187f = 2;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        static int f71188g = 3;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f71189a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private i2 f71190b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f71191c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private List<i2> f71192d;

        a(Context context, int i10) {
            this.f71189a = context;
            this.f71191c = i10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            i2 i2Var;
            int i10 = this.f71191c;
            if (i10 == 1) {
                try {
                    if (this.f71189a != null && this.f71190b != null) {
                        synchronized (j2.class) {
                            try {
                                Context context = this.f71189a;
                                if (context != null && (i2Var = this.f71190b) != null) {
                                    j2.c(context, i2Var.b());
                                    return;
                                }
                                return;
                            } finally {
                            }
                        }
                    }
                    return;
                } catch (Throwable th) {
                    i1.o(th, "stm", "as");
                    return;
                }
            }
            if (i10 != 2) {
                if (i10 == 3) {
                    try {
                        if (this.f71189a == null) {
                            return;
                        }
                        e2 e2VarA = k2.a(j2.f71184d);
                        k2.c(this.f71189a, e2VarA, g1.f71072h, 1000, 307200, "2");
                        if (e2VarA.f71026g == null) {
                            e2VarA.f71026g = new l2(new p2(this.f71189a, new m2(new q2(new s2()))));
                        }
                        e2VarA.f71027h = 3600000;
                        if (TextUtils.isEmpty(e2VarA.f71028i)) {
                            e2VarA.f71028i = "cKey";
                        }
                        if (e2VarA.f71025f == null) {
                            Context context2 = this.f71189a;
                            e2VarA.f71025f = new w2(context2, e2VarA.f71027h, e2VarA.f71028i, new t2(e2VarA.f71020a, new u2(context2, j2.f71181a, j2.f71183c * 1024, j2.f71182b * 1024, "staticUpdate", j2.f71185e * 1024)));
                        }
                        f2.a(e2VarA);
                        return;
                    } catch (Throwable th2) {
                        i1.o(th2, "stm", "usd");
                        return;
                    }
                }
                return;
            }
            try {
                synchronized (j2.class) {
                    if (this.f71192d != null && this.f71189a != null) {
                        byte[] byteArray = new byte[0];
                        ByteArrayOutputStream byteArrayOutputStream = null;
                        try {
                            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                            try {
                                for (i2 i2Var2 : this.f71192d) {
                                    if (i2Var2 != null) {
                                        byteArrayOutputStream2.write(i2Var2.b());
                                    }
                                }
                                byteArray = byteArrayOutputStream2.toByteArray();
                                try {
                                    byteArrayOutputStream2.close();
                                } catch (Throwable th3) {
                                    th = th3;
                                    th.printStackTrace();
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                byteArrayOutputStream = byteArrayOutputStream2;
                                try {
                                    i1.o(th, "stm", "aStB");
                                    if (byteArrayOutputStream != null) {
                                        try {
                                            byteArrayOutputStream.close();
                                        } catch (Throwable th5) {
                                            th = th5;
                                            th.printStackTrace();
                                        }
                                    }
                                } finally {
                                }
                            }
                        } catch (Throwable th6) {
                            th = th6;
                        }
                        j2.c(this.f71189a, byteArray);
                    }
                }
            } catch (Throwable th7) {
                i1.o(th7, "stm", "apb");
            }
        }

        a(Context context, int i10, List<i2> list) {
            this(context, i10);
            this.f71192d = list;
        }

        a(Context context, int i10, i2 i2Var) {
            this(context, i10);
            this.f71190b = i2Var;
        }
    }
}
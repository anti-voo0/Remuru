package com.amap.api.col.s;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: OfflineLocManager.java */
/* JADX INFO: loaded from: classes3.dex */
public class h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static int f71119a = 1000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static boolean f71120b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static WeakReference<e2> f71121c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static int f71122d = 20;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static int f71123e = 10;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static int f71124f;

    /* JADX INFO: compiled from: OfflineLocManager.java */
    static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f71125a = 2;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Context f71126b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private g2 f71127c;

        a(Context context) {
            this.f71126b = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i10 = this.f71125a;
            if (i10 == 1) {
                try {
                    synchronized (h2.class) {
                        try {
                            String string = Long.toString(System.currentTimeMillis());
                            e2 e2VarA = k2.a(h2.f71121c);
                            k2.c(this.f71126b, e2VarA, g1.f71073i, h2.f71119a, 2097152, "6");
                            if (e2VarA.f71024e == null) {
                                e2VarA.f71024e = new o1(new q1(new r1(new q1())));
                            }
                            f2.c(string, this.f71127c.b(), e2VarA);
                        } finally {
                        }
                    }
                    return;
                } catch (Throwable th) {
                    i1.o(th, "ofm", "aple");
                    return;
                }
            }
            if (i10 == 2) {
                try {
                    e2 e2VarA2 = k2.a(h2.f71121c);
                    k2.c(this.f71126b, e2VarA2, g1.f71073i, h2.f71119a, 2097152, "6");
                    e2VarA2.f71027h = 14400000;
                    if (e2VarA2.f71026g == null) {
                        e2VarA2.f71026g = new o2(new n2(this.f71126b, new s2(), new o1(new q1(new r1())), new String(e1.c(10)), k0.i(this.f71126b), o0.V(this.f71126b), o0.O(this.f71126b), o0.J(this.f71126b), o0.o(), Build.MANUFACTURER, Build.DEVICE, o0.X(this.f71126b), k0.f(this.f71126b), Build.MODEL, k0.g(this.f71126b), k0.d(this.f71126b)));
                    }
                    if (TextUtils.isEmpty(e2VarA2.f71028i)) {
                        e2VarA2.f71028i = "fKey";
                    }
                    Context context = this.f71126b;
                    e2VarA2.f71025f = new w2(context, e2VarA2.f71027h, e2VarA2.f71028i, new u2(context, h2.f71120b, h2.f71123e * 1024, h2.f71122d * 1024, "offLocKey", h2.f71124f * 1024));
                    f2.a(e2VarA2);
                } catch (Throwable th2) {
                    i1.o(th2, "ofm", "uold");
                }
            }
        }
    }

    public static void b(Context context) {
        i1.n().submit(new a(context));
    }
}
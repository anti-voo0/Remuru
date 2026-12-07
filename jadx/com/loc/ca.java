package com.loc;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: OfflineLocManager.java */
/* JADX INFO: loaded from: classes5.dex */
public class ca {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static int f91835a = 1000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static boolean f91836b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static int f91837c = 20;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static int f91838d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static WeakReference<bx> f91839e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static int f91840f = 10;

    /* JADX INFO: compiled from: OfflineLocManager.java */
    static class a extends cu {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f91841a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Context f91842b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private bz f91843c;

        a(Context context, int i10) {
            this.f91842b = context;
            this.f91841a = i10;
        }

        @Override // com.loc.cu
        public final void a() {
            int i10 = this.f91841a;
            if (i10 == 1) {
                try {
                    synchronized (ca.class) {
                        try {
                            String string = Long.toString(System.currentTimeMillis());
                            bx bxVarA = cd.a(ca.f91839e);
                            cd.a(this.f91842b, bxVarA, au.f91599i, ca.f91835a, 2097152, "6");
                            if (bxVarA.f91826e == null) {
                                bxVarA.f91826e = new bh(new bj(new bk(new bj())));
                            }
                            by.a(string, this.f91843c.a(), bxVarA);
                        } finally {
                        }
                    }
                    return;
                } catch (Throwable th) {
                    aw.b(th, "ofm", "aple");
                    return;
                }
            }
            if (i10 == 2) {
                try {
                    bx bxVarA2 = cd.a(ca.f91839e);
                    cd.a(this.f91842b, bxVarA2, au.f91599i, ca.f91835a, 2097152, "6");
                    bxVarA2.f91829h = 14400000;
                    if (bxVarA2.f91828g == null) {
                        bxVarA2.f91828g = new ch(new cg(this.f91842b, new cl(), new bh(new bj(new bk())), new String(ah.a()), m.f(this.f91842b), p.k(), p.h(), p.f(this.f91842b), p.a(), Build.MANUFACTURER, Build.DEVICE, p.n(), m.c(this.f91842b), Build.MODEL, m.d(this.f91842b), m.b(this.f91842b), p.e(this.f91842b), p.a(this.f91842b), String.valueOf(Build.VERSION.SDK_INT), ad.a(this.f91842b).a()));
                    }
                    if (TextUtils.isEmpty(bxVarA2.f91830i)) {
                        bxVarA2.f91830i = "fKey";
                    }
                    Context context = this.f91842b;
                    bxVarA2.f91827f = new cp(context, bxVarA2.f91829h, bxVarA2.f91830i, new cn(context, ca.f91836b, ca.f91840f * 1024, ca.f91837c * 1024, "offLocKey", ca.f91838d * 1024));
                    by.a(bxVarA2);
                } catch (Throwable th2) {
                    aw.b(th2, "ofm", "uold");
                }
            }
        }

        a(Context context, bz bzVar) {
            this(context, 1);
            this.f91843c = bzVar;
        }
    }

    public static synchronized void a(int i10, boolean z10, int i11, int i12) {
        try {
            f91835a = i10;
            f91836b = z10;
            if (i11 < 10 || i11 > 100) {
                i11 = 20;
            }
            f91837c = i11;
            if (i11 / 5 > f91840f) {
                f91840f = i11 / 5;
            }
            f91838d = i12;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static void a(Context context) {
        ct.a().b(new a(context, 2));
    }

    public static synchronized void a(bz bzVar, Context context) {
        ct.a().b(new a(context, bzVar));
    }
}
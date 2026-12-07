package com.airbnb.lottie;

import android.content.Context;
import androidx.annotation.c1;
import java.io.File;

/* JADX INFO: compiled from: L.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.annotation.c1({c1.a.LIBRARY})
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f70263a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f70264b = "LOTTIE";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f70265c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f70266d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f70267e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static com.airbnb.lottie.network.f f70268f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static com.airbnb.lottie.network.e f70269g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile com.airbnb.lottie.network.h f70270h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile com.airbnb.lottie.network.g f70271i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static ThreadLocal<com.airbnb.lottie.utils.f> f70272j;

    private f() {
    }

    public static /* synthetic */ File a(Context context) {
        return new File(context.getCacheDir(), "lottie_network_cache");
    }

    public static void b(String str) {
        if (f70265c) {
            e().a(str);
        }
    }

    public static float c(String str) {
        if (f70265c) {
            return e().b(str);
        }
        return 0.0f;
    }

    public static boolean d() {
        return f70267e;
    }

    private static com.airbnb.lottie.utils.f e() {
        com.airbnb.lottie.utils.f fVar = f70272j.get();
        if (fVar != null) {
            return fVar;
        }
        com.airbnb.lottie.utils.f fVar2 = new com.airbnb.lottie.utils.f();
        f70272j.set(fVar2);
        return fVar2;
    }

    @androidx.annotation.q0
    public static com.airbnb.lottie.network.g f(@androidx.annotation.o0 Context context) {
        com.airbnb.lottie.network.g gVar;
        if (!f70266d) {
            return null;
        }
        final Context applicationContext = context.getApplicationContext();
        com.airbnb.lottie.network.g gVar2 = f70271i;
        if (gVar2 != null) {
            return gVar2;
        }
        synchronized (com.airbnb.lottie.network.g.class) {
            try {
                gVar = f70271i;
                if (gVar == null) {
                    com.airbnb.lottie.network.e eVar = f70269g;
                    if (eVar == null) {
                        eVar = new com.airbnb.lottie.network.e() { // from class: com.airbnb.lottie.e
                            @Override // com.airbnb.lottie.network.e
                            public final File a() {
                                return f.a(applicationContext);
                            }
                        };
                    }
                    gVar = new com.airbnb.lottie.network.g(eVar);
                    f70271i = gVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return gVar;
    }

    @androidx.annotation.o0
    public static com.airbnb.lottie.network.h g(@androidx.annotation.o0 Context context) {
        com.airbnb.lottie.network.h hVar;
        com.airbnb.lottie.network.h hVar2 = f70270h;
        if (hVar2 != null) {
            return hVar2;
        }
        synchronized (com.airbnb.lottie.network.h.class) {
            try {
                hVar = f70270h;
                if (hVar == null) {
                    com.airbnb.lottie.network.g gVarF = f(context);
                    com.airbnb.lottie.network.f bVar = f70268f;
                    if (bVar == null) {
                        bVar = new com.airbnb.lottie.network.b();
                    }
                    hVar = new com.airbnb.lottie.network.h(gVarF, bVar);
                    f70270h = hVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return hVar;
    }

    public static void h(com.airbnb.lottie.network.e eVar) {
        com.airbnb.lottie.network.e eVar2 = f70269g;
        if (eVar2 == null && eVar == null) {
            return;
        }
        if (eVar2 == null || !eVar2.equals(eVar)) {
            f70269g = eVar;
            f70271i = null;
        }
    }

    public static void i(boolean z10) {
        f70267e = z10;
    }

    public static void j(com.airbnb.lottie.network.f fVar) {
        com.airbnb.lottie.network.f fVar2 = f70268f;
        if (fVar2 == null && fVar == null) {
            return;
        }
        if (fVar2 == null || !fVar2.equals(fVar)) {
            f70268f = fVar;
            f70270h = null;
        }
    }

    public static void k(boolean z10) {
        f70266d = z10;
    }

    public static void l(boolean z10) {
        if (f70265c == z10) {
            return;
        }
        f70265c = z10;
        if (z10 && f70272j == null) {
            f70272j = new ThreadLocal<>();
        }
    }
}
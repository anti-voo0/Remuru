package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Trace;
import androidx.annotation.c1;
import androidx.annotation.m1;
import androidx.annotation.x0;
import androidx.camera.core.b1;
import androidx.collection.k1;
import androidx.core.content.res.f;
import androidx.core.content.res.i;
import androidx.core.provider.h;
import java.util.List;

/* JADX INFO: compiled from: TypefaceCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @c1({c1.a.LIBRARY})
    public static final boolean f42881a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @c1({c1.a.LIBRARY})
    public static final boolean f42882b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final g0 f42883c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final k1<String, Typeface> f42884d;

    /* JADX INFO: compiled from: TypefaceCompat.java */
    @c1({c1.a.LIBRARY})
    public static class a extends h.d {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private i.f f42885j;

        public a(i.f fVar) {
            this.f42885j = fVar;
        }

        @Override // androidx.core.provider.h.d
        public void a(int i10) {
            i.f fVar = this.f42885j;
            if (fVar != null) {
                fVar.f(i10);
            }
        }

        @Override // androidx.core.provider.h.d
        public void b(Typeface typeface) {
            i.f fVar = this.f42885j;
            if (fVar != null) {
                fVar.g(typeface);
            }
        }
    }

    static {
        androidx.tracing.b.c("TypefaceCompat static init");
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            f42883c = new f0();
        } else if (i10 >= 28) {
            f42883c = new e0();
        } else {
            f42883c = new d0();
        }
        f42884d = new k1<>(16);
        Trace.endSection();
    }

    private a0() {
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @m1
    public static void a() {
        f42884d.evictAll();
    }

    public static Typeface b(Context context, Typeface typeface, int i10) {
        if (context != null) {
            return Typeface.create(typeface, i10);
        }
        throw new IllegalArgumentException("Context cannot be null");
    }

    public static Typeface c(Context context, Typeface typeface, @androidx.annotation.g0(from = 1, to = 1000) int i10, boolean z10) {
        if (context == null) {
            throw new IllegalArgumentException("Context cannot be null");
        }
        androidx.core.util.t.g(i10, 1, 1000, "weight");
        if (typeface == null) {
            typeface = Typeface.DEFAULT;
        }
        return f42883c.h(context, typeface, i10, z10);
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static Typeface d(Context context, CancellationSignal cancellationSignal, h.c[] cVarArr, int i10) {
        androidx.tracing.b.c("TypefaceCompat.createFromFontInfo");
        try {
            return f42883c.d(context, cancellationSignal, cVarArr, i10);
        } finally {
            Trace.endSection();
        }
    }

    @c1({c1.a.LIBRARY})
    @x0(29)
    public static Typeface e(Context context, CancellationSignal cancellationSignal, List<h.c[]> list, int i10) {
        androidx.tracing.b.c("TypefaceCompat.createFromFontInfoWithFallback");
        try {
            return f42883c.e(context, cancellationSignal, list, i10);
        } finally {
            Trace.endSection();
        }
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @Deprecated
    public static Typeface f(Context context, f.b bVar, Resources resources, int i10, int i11, i.f fVar, Handler handler, boolean z10) {
        return g(context, bVar, resources, i10, null, 0, i11, fVar, handler, z10);
    }

    @c1({c1.a.LIBRARY})
    public static Typeface g(Context context, f.b bVar, Resources resources, int i10, String str, int i11, int i12, i.f fVar, Handler handler, boolean z10) {
        Typeface typefaceB;
        if (bVar instanceof f.C0338f) {
            f.C0338f c0338f = (f.C0338f) bVar;
            Typeface typefaceN = n(c0338f.d());
            if (typefaceN != null) {
                if (fVar != null) {
                    fVar.d(typefaceN, handler);
                }
                return typefaceN;
            }
            typefaceB = androidx.core.provider.h.g(context, c0338f.a() != null ? b1.a(new Object[]{c0338f.c(), c0338f.a()}) : b1.a(new Object[]{c0338f.c()}), i12, !z10 ? fVar != null : c0338f.b() != 0, z10 ? c0338f.e() : -1, i.f.e(handler), new a(fVar));
        } else {
            typefaceB = f42883c.b(context, (f.d) bVar, resources, i12);
            if (fVar != null) {
                if (typefaceB != null) {
                    fVar.d(typefaceB, handler);
                } else {
                    fVar.c(-3, handler);
                }
            }
        }
        if (typefaceB != null) {
            f42884d.put(j(resources, i10, str, i11, i12), typefaceB);
        }
        return typefaceB;
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @Deprecated
    public static Typeface h(Context context, Resources resources, int i10, String str, int i11) {
        return i(context, resources, i10, str, 0, i11);
    }

    @c1({c1.a.LIBRARY})
    public static Typeface i(Context context, Resources resources, int i10, String str, int i11, int i12) {
        Typeface typefaceG = f42883c.g(context, resources, i10, str, i12);
        if (typefaceG != null) {
            f42884d.put(j(resources, i10, str, i11, i12), typefaceG);
        }
        return typefaceG;
    }

    private static String j(Resources resources, int i10, String str, int i11, int i12) {
        return resources.getResourcePackageName(i10) + org.objectweb.asm.signature.b.f117578c + str + org.objectweb.asm.signature.b.f117578c + i11 + org.objectweb.asm.signature.b.f117578c + i10 + org.objectweb.asm.signature.b.f117578c + i12;
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @Deprecated
    public static Typeface k(Resources resources, int i10, int i11) {
        return l(resources, i10, null, 0, i11);
    }

    @c1({c1.a.LIBRARY})
    public static Typeface l(Resources resources, int i10, String str, int i11, int i12) {
        return f42884d.get(j(resources, i10, str, i11, i12));
    }

    private static Typeface m(Context context, Typeface typeface, int i10) {
        g0 g0Var = f42883c;
        f.d dVarN = g0Var.n(typeface);
        if (dVarN == null) {
            return null;
        }
        return g0Var.b(context, dVarN, context.getResources(), i10);
    }

    private static Typeface n(String str) {
        if (str != null && !str.isEmpty()) {
            Typeface typefaceCreate = Typeface.create(str, 0);
            Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
            if (typefaceCreate != null && !typefaceCreate.equals(typefaceCreate2)) {
                return typefaceCreate;
            }
        }
        return null;
    }
}
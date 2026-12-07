package androidx.core.graphics;

import android.annotation.SuppressLint;
import android.graphics.Typeface;
import android.util.SparseArray;
import androidx.annotation.c1;
import androidx.annotation.x0;
import androidx.collection.i1;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: WeightTypefaceApi21.java */
/* JADX INFO: loaded from: classes2.dex */
@c1({c1.a.LIBRARY})
@SuppressLint({"SoonBlockedPrivateApi"})
@x0(21)
final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f42999a = "WeightTypeface";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f43000b = "native_instance";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f43001c = "nativeCreateFromTypeface";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f43002d = "nativeCreateWeightAlias";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Field f43003e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Method f43004f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Method f43005g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Constructor<Typeface> f43006h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.b0("sWeightCacheLock")
    private static final i1<SparseArray<Typeface>> f43007i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Object f43008j;

    static {
        Field declaredField;
        Constructor<Typeface> declaredConstructor;
        Method declaredMethod;
        Method declaredMethod2;
        try {
            declaredField = Typeface.class.getDeclaredField("native_instance");
            Class cls = Long.TYPE;
            Class cls2 = Integer.TYPE;
            declaredMethod = Typeface.class.getDeclaredMethod("nativeCreateFromTypeface", cls, cls2);
            declaredMethod.setAccessible(true);
            declaredMethod2 = Typeface.class.getDeclaredMethod("nativeCreateWeightAlias", cls, cls2);
            declaredMethod2.setAccessible(true);
            declaredConstructor = Typeface.class.getDeclaredConstructor(cls);
            declaredConstructor.setAccessible(true);
        } catch (NoSuchFieldException | NoSuchMethodException unused) {
            declaredField = null;
            declaredConstructor = null;
            declaredMethod = null;
            declaredMethod2 = null;
        }
        f43003e = declaredField;
        f43004f = declaredMethod;
        f43005g = declaredMethod2;
        f43006h = declaredConstructor;
        f43007i = new i1<>(3);
        f43008j = new Object();
    }

    private j0() {
    }

    private static Typeface a(long j10) {
        try {
            return f43006h.newInstance(Long.valueOf(j10));
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    static Typeface b(Typeface typeface, int i10, boolean z10) {
        if (!d()) {
            return null;
        }
        int i11 = (i10 << 1) | (z10 ? 1 : 0);
        synchronized (f43008j) {
            try {
                long jC = c(typeface);
                i1<SparseArray<Typeface>> i1Var = f43007i;
                SparseArray sparseArray = (SparseArray) i1Var.g(jC);
                if (sparseArray == null) {
                    sparseArray = new SparseArray(4);
                    i1Var.m(jC, sparseArray);
                } else {
                    Typeface typeface2 = (Typeface) sparseArray.get(i11);
                    if (typeface2 != null) {
                        return typeface2;
                    }
                }
                Typeface typefaceA = z10 == typeface.isItalic() ? a(f(jC, i10)) : a(e(jC, i10, z10));
                sparseArray.put(i11, typefaceA);
                return typefaceA;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static long c(Typeface typeface) {
        try {
            return f43003e.getLong(typeface);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(e10);
        }
    }

    private static boolean d() {
        return f43003e != null;
    }

    @SuppressLint({"BanUncheckedReflection"})
    private static long e(long j10, int i10, boolean z10) {
        try {
            Long l10 = (Long) f43004f.invoke(null, Long.valueOf(j10), Integer.valueOf(z10 ? 2 : 0));
            l10.longValue();
            return ((Long) f43005g.invoke(null, l10, Integer.valueOf(i10))).longValue();
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(e10);
        } catch (InvocationTargetException e11) {
            throw new RuntimeException(e11);
        }
    }

    @SuppressLint({"BanUncheckedReflection"})
    private static long f(long j10, int i10) {
        try {
            return ((Long) f43005g.invoke(null, Long.valueOf(j10), Integer.valueOf(i10))).longValue();
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(e10);
        } catch (InvocationTargetException e11) {
            throw new RuntimeException(e11);
        }
    }
}
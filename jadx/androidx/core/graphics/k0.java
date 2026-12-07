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

/* JADX INFO: compiled from: WeightTypefaceApi26.java */
/* JADX INFO: loaded from: classes2.dex */
@c1({c1.a.LIBRARY})
@SuppressLint({"SoonBlockedPrivateApi"})
@x0(26)
final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f43009a = "WeightTypeface";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f43010b = "native_instance";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f43011c = "nativeCreateFromTypefaceWithExactStyle";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Field f43012d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Method f43013e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Constructor<Typeface> f43014f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.b0("sWeightCacheLock")
    private static final i1<SparseArray<Typeface>> f43015g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Object f43016h;

    static {
        Field declaredField;
        Constructor<Typeface> declaredConstructor;
        Method declaredMethod;
        try {
            declaredField = Typeface.class.getDeclaredField("native_instance");
            Class cls = Long.TYPE;
            declaredMethod = Typeface.class.getDeclaredMethod("nativeCreateFromTypefaceWithExactStyle", cls, Integer.TYPE, Boolean.TYPE);
            declaredMethod.setAccessible(true);
            declaredConstructor = Typeface.class.getDeclaredConstructor(cls);
            declaredConstructor.setAccessible(true);
        } catch (NoSuchFieldException | NoSuchMethodException unused) {
            declaredField = null;
            declaredConstructor = null;
            declaredMethod = null;
        }
        f43012d = declaredField;
        f43013e = declaredMethod;
        f43014f = declaredConstructor;
        f43015g = new i1<>(3);
        f43016h = new Object();
    }

    private k0() {
    }

    private static Typeface a(long j10) {
        try {
            return f43014f.newInstance(Long.valueOf(j10));
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    static Typeface b(Typeface typeface, int i10, boolean z10) {
        if (!d()) {
            return null;
        }
        int i11 = (i10 << 1) | (z10 ? 1 : 0);
        synchronized (f43016h) {
            try {
                long jC = c(typeface);
                i1<SparseArray<Typeface>> i1Var = f43015g;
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
                Typeface typefaceA = a(e(jC, i10, z10));
                sparseArray.put(i11, typefaceA);
                return typefaceA;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static long c(Typeface typeface) {
        try {
            return f43012d.getLong(typeface);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(e10);
        }
    }

    private static boolean d() {
        return f43012d != null;
    }

    @SuppressLint({"BanUncheckedReflection"})
    private static long e(long j10, int i10, boolean z10) {
        try {
            return ((Long) f43013e.invoke(null, Long.valueOf(j10), Integer.valueOf(i10), Boolean.valueOf(z10))).longValue();
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(e10);
        } catch (InvocationTargetException e11) {
            throw new RuntimeException(e11);
        }
    }
}
package androidx.core.graphics;

import android.content.Context;
import android.graphics.Typeface;
import android.util.SparseArray;
import androidx.annotation.c1;
import androidx.collection.i1;
import androidx.core.content.res.f;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: WeightTypefaceApi14.java */
/* JADX INFO: loaded from: classes2.dex */
@c1({c1.a.LIBRARY})
final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f42994a = "WeightTypeface";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f42995b = "native_instance";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Field f42996c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.b0("sWeightCacheLock")
    private static final i1<SparseArray<Typeface>> f42997d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Object f42998e;

    static {
        Field declaredField;
        try {
            declaredField = Typeface.class.getDeclaredField("native_instance");
            declaredField.setAccessible(true);
        } catch (Exception unused) {
            declaredField = null;
        }
        f42996c = declaredField;
        f42997d = new i1<>(3);
        f42998e = new Object();
    }

    private i0() {
    }

    static Typeface a(g0 g0Var, Context context, Typeface typeface, int i10, boolean z10) {
        if (!d()) {
            return null;
        }
        int i11 = (i10 << 1) | (z10 ? 1 : 0);
        synchronized (f42998e) {
            try {
                long jC = c(typeface);
                i1<SparseArray<Typeface>> i1Var = f42997d;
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
                Typeface typefaceB = b(g0Var, context, typeface, i10, z10);
                if (typefaceB == null) {
                    typefaceB = e(typeface, i10, z10);
                }
                sparseArray.put(i11, typefaceB);
                return typefaceB;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static Typeface b(g0 g0Var, Context context, Typeface typeface, int i10, boolean z10) {
        f.d dVarN = g0Var.n(typeface);
        if (dVarN == null) {
            return null;
        }
        return g0Var.c(context, dVarN, context.getResources(), i10, z10);
    }

    private static long c(Typeface typeface) {
        try {
            return ((Number) f42996c.get(typeface)).longValue();
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(e10);
        }
    }

    private static boolean d() {
        return f42996c != null;
    }

    private static Typeface e(Typeface typeface, int i10, boolean z10) {
        boolean z11 = i10 >= 600;
        return Typeface.create(typeface, (z11 || z10) ? !z11 ? 2 : !z10 ? 1 : 3 : 0);
    }
}
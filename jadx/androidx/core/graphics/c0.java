package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import androidx.annotation.c1;
import androidx.annotation.x0;
import androidx.collection.o3;
import androidx.core.content.res.f;
import androidx.core.provider.h;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: TypefaceCompatApi24Impl.java */
/* JADX INFO: loaded from: classes2.dex */
@c1({c1.a.LIBRARY_GROUP_PREFIX})
@x0(24)
class c0 extends g0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f42895d = "TypefaceCompatApi24Impl";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f42896e = "android.graphics.FontFamily";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f42897f = "addFontWeightStyle";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f42898g = "createFromFamiliesWithDefault";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Class<?> f42899h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Constructor<?> f42900i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Method f42901j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Method f42902k;

    static {
        Class<?> cls;
        Method method;
        Method method2;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            Class cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            cls = null;
            method = null;
            method2 = null;
        }
        f42900i = constructor;
        f42899h = cls;
        f42901j = method2;
        f42902k = method;
    }

    c0() {
    }

    private static boolean p(Object obj, ByteBuffer byteBuffer, int i10, int i11, boolean z10) {
        try {
            return ((Boolean) f42901j.invoke(obj, byteBuffer, Integer.valueOf(i10), null, Integer.valueOf(i11), Boolean.valueOf(z10))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    private static Typeface q(Object obj) {
        try {
            Object objNewInstance = Array.newInstance(f42899h, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) f42902k.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public static boolean r() {
        return f42901j != null;
    }

    private static Object s() {
        try {
            return f42900i.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // androidx.core.graphics.g0
    public Typeface b(Context context, f.d dVar, Resources resources, int i10) {
        Object objS = s();
        if (objS == null) {
            return null;
        }
        for (f.e eVar : dVar.a()) {
            ByteBuffer byteBufferB = h0.b(context, resources, eVar.b());
            if (byteBufferB == null || !p(objS, byteBufferB, eVar.c(), eVar.e(), eVar.f())) {
                return null;
            }
        }
        return q(objS);
    }

    @Override // androidx.core.graphics.g0
    public Typeface d(Context context, CancellationSignal cancellationSignal, h.c[] cVarArr, int i10) {
        Object objS = s();
        if (objS == null) {
            return null;
        }
        o3 o3Var = new o3();
        for (h.c cVar : cVarArr) {
            Uri uriD = cVar.d();
            ByteBuffer byteBufferF = (ByteBuffer) o3Var.get(uriD);
            if (byteBufferF == null) {
                byteBufferF = h0.f(context, cancellationSignal, uriD);
                o3Var.put(uriD, byteBufferF);
            }
            if (byteBufferF == null || !p(objS, byteBufferF, cVar.c(), cVar.e(), cVar.f())) {
                return null;
            }
        }
        Typeface typefaceQ = q(objS);
        if (typefaceQ == null) {
            return null;
        }
        return Typeface.create(typefaceQ, i10);
    }

    @Override // androidx.core.graphics.g0
    Typeface h(Context context, Typeface typeface, int i10, boolean z10) {
        Typeface typefaceB;
        try {
            typefaceB = j0.b(typeface, i10, z10);
        } catch (RuntimeException unused) {
            typefaceB = null;
        }
        return typefaceB == null ? super.h(context, typeface, i10, z10) : typefaceB;
    }
}
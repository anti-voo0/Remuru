package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import androidx.annotation.c1;
import androidx.annotation.x0;
import androidx.core.content.res.f;
import androidx.core.provider.h;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: TypefaceCompatApi21Impl.java */
/* JADX INFO: loaded from: classes2.dex */
@c1({c1.a.LIBRARY_GROUP_PREFIX})
@x0(21)
class b0 extends g0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f42886d = "TypefaceCompatApi21Impl";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f42887e = "android.graphics.FontFamily";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f42888f = "addFontWeightStyle";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f42889g = "createFromFamiliesWithDefault";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static Class<?> f42890h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static Constructor<?> f42891i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static Method f42892j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static Method f42893k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static boolean f42894l;

    b0() {
    }

    private static boolean p(Object obj, String str, int i10, boolean z10) throws NoSuchMethodException {
        s();
        try {
            return ((Boolean) f42892j.invoke(obj, str, Integer.valueOf(i10), Boolean.valueOf(z10))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e10) {
            throw new RuntimeException(e10);
        }
    }

    private static Typeface q(Object obj) throws NoSuchMethodException {
        s();
        try {
            Object objNewInstance = Array.newInstance(f42890h, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) f42893k.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException e10) {
            throw new RuntimeException(e10);
        }
    }

    private File r(ParcelFileDescriptor parcelFileDescriptor) {
        try {
            String str = Os.readlink("/proc/self/fd/" + parcelFileDescriptor.getFd());
            if (OsConstants.S_ISREG(Os.stat(str).st_mode)) {
                return new File(str);
            }
        } catch (ErrnoException unused) {
        }
        return null;
    }

    private static void s() throws NoSuchMethodException {
        Method method;
        Class<?> cls;
        Method method2;
        if (f42894l) {
            return;
        }
        f42894l = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            method = null;
            cls = null;
            method2 = null;
        }
        f42891i = constructor;
        f42890h = cls;
        f42892j = method2;
        f42893k = method;
    }

    private static Object t() throws NoSuchMethodException {
        s();
        try {
            return f42891i.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e10) {
            throw new RuntimeException(e10);
        }
    }

    @Override // androidx.core.graphics.g0
    public Typeface b(Context context, f.d dVar, Resources resources, int i10) throws NoSuchMethodException {
        Object objT = t();
        for (f.e eVar : dVar.a()) {
            File fileE = h0.e(context);
            if (fileE == null) {
                return null;
            }
            try {
                if (!h0.c(fileE, resources, eVar.b())) {
                    return null;
                }
                if (!p(objT, fileE.getPath(), eVar.e(), eVar.f())) {
                    return null;
                }
                fileE.delete();
            } catch (RuntimeException unused) {
                return null;
            } finally {
                fileE.delete();
            }
        }
        return q(objT);
    }

    @Override // androidx.core.graphics.g0
    public Typeface d(Context context, CancellationSignal cancellationSignal, h.c[] cVarArr, int i10) {
        Typeface typefaceF;
        if (cVarArr.length >= 1) {
            h.c cVarM = m(cVarArr, i10);
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(cVarM.d(), "r", cancellationSignal);
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    try {
                        File fileR = r(parcelFileDescriptorOpenFileDescriptor);
                        if (fileR == null || !fileR.canRead()) {
                            FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                            try {
                                typefaceF = super.f(context, fileInputStream);
                                fileInputStream.close();
                            } finally {
                            }
                        } else {
                            typefaceF = Typeface.createFromFile(fileR);
                        }
                        parcelFileDescriptorOpenFileDescriptor.close();
                        return typefaceF;
                    } finally {
                    }
                }
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return null;
                }
            } catch (IOException unused) {
            }
        }
        return null;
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
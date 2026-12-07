package androidx.core.graphics;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import androidx.annotation.c1;
import androidx.annotation.x0;
import androidx.core.content.res.f;
import androidx.core.provider.h;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: TypefaceCompatApi26Impl.java */
/* JADX INFO: loaded from: classes2.dex */
@c1({c1.a.LIBRARY_GROUP_PREFIX})
@x0(26)
public class d0 extends b0 {
    private static final int A = -1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f42903t = "TypefaceCompatApi26Impl";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f42904u = "android.graphics.FontFamily";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f42905v = "addFontFromAssetManager";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f42906w = "addFontFromBuffer";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f42907x = "createFromFamiliesWithDefault";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f42908y = "freeze";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final String f42909z = "abortCreation";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected final Class<?> f42910m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected final Constructor<?> f42911n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected final Method f42912o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected final Method f42913p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected final Method f42914q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected final Method f42915r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected final Method f42916s;

    public d0() {
        Class<?> clsD;
        Constructor<?> constructorE;
        Method methodA;
        Method methodB;
        Method methodF;
        Method methodZ;
        Method methodC;
        try {
            clsD = D();
            constructorE = E(clsD);
            methodA = A(clsD);
            methodB = B(clsD);
            methodF = F(clsD);
            methodZ = z(clsD);
            methodC = C(clsD);
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            clsD = null;
            constructorE = null;
            methodA = null;
            methodB = null;
            methodF = null;
            methodZ = null;
            methodC = null;
        }
        this.f42910m = clsD;
        this.f42911n = constructorE;
        this.f42912o = methodA;
        this.f42913p = methodB;
        this.f42914q = methodF;
        this.f42915r = methodZ;
        this.f42916s = methodC;
    }

    private Object t() {
        try {
            return this.f42911n.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    private void u(Object obj) {
        try {
            this.f42915r.invoke(obj, null);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    private boolean v(Context context, Object obj, String str, int i10, int i11, int i12, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f42912o.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    private boolean w(Object obj, ByteBuffer byteBuffer, int i10, int i11, int i12) {
        try {
            return ((Boolean) this.f42913p.invoke(obj, byteBuffer, Integer.valueOf(i10), null, Integer.valueOf(i11), Integer.valueOf(i12))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    private boolean x(Object obj) {
        try {
            return ((Boolean) this.f42914q.invoke(obj, null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    private boolean y() {
        return this.f42912o != null;
    }

    protected Method A(Class<?> cls) throws NoSuchMethodException {
        Class cls2 = Boolean.TYPE;
        Class cls3 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls3, cls2, cls3, cls3, cls3, FontVariationAxis[].class);
    }

    protected Method B(Class<?> cls) throws NoSuchMethodException {
        Class cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromBuffer", ByteBuffer.class, cls2, FontVariationAxis[].class, cls2, cls2);
    }

    protected Method C(Class<?> cls) throws NoSuchMethodException {
        Class<?> cls2 = Array.newInstance(cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    protected Class<?> D() throws ClassNotFoundException {
        return Class.forName("android.graphics.FontFamily");
    }

    protected Constructor<?> E(Class<?> cls) throws NoSuchMethodException {
        return cls.getConstructor(null);
    }

    protected Method F(Class<?> cls) throws NoSuchMethodException {
        return cls.getMethod("freeze", null);
    }

    @Override // androidx.core.graphics.b0, androidx.core.graphics.g0
    public Typeface b(Context context, f.d dVar, Resources resources, int i10) {
        if (!y()) {
            return super.b(context, dVar, resources, i10);
        }
        Object objT = t();
        if (objT == null) {
            return null;
        }
        f.e[] eVarArrA = dVar.a();
        int length = eVarArrA.length;
        int i11 = 0;
        while (i11 < length) {
            f.e eVar = eVarArrA[i11];
            Context context2 = context;
            if (!v(context2, objT, eVar.a(), eVar.c(), eVar.e(), eVar.f() ? 1 : 0, FontVariationAxis.fromFontVariationSettings(eVar.d()))) {
                u(objT);
                return null;
            }
            i11++;
            context = context2;
        }
        if (x(objT)) {
            return q(objT);
        }
        return null;
    }

    @Override // androidx.core.graphics.b0, androidx.core.graphics.g0
    public Typeface d(Context context, CancellationSignal cancellationSignal, h.c[] cVarArr, int i10) {
        Typeface typefaceQ;
        Object obj;
        if (cVarArr.length >= 1) {
            if (y()) {
                Map<Uri, ByteBuffer> mapH = h0.h(context, cVarArr, cancellationSignal);
                Object objT = t();
                if (objT != null) {
                    int length = cVarArr.length;
                    int i11 = 0;
                    boolean z10 = false;
                    while (i11 < length) {
                        h.c cVar = cVarArr[i11];
                        ByteBuffer byteBuffer = mapH.get(cVar.d());
                        if (byteBuffer == null) {
                            obj = objT;
                        } else {
                            boolean zW = w(objT, byteBuffer, cVar.c(), cVar.e(), cVar.f() ? 1 : 0);
                            obj = objT;
                            if (!zW) {
                                u(obj);
                                return null;
                            }
                            z10 = true;
                        }
                        i11++;
                        objT = obj;
                        z10 = z10;
                    }
                    Object obj2 = objT;
                    if (!z10) {
                        u(obj2);
                        return null;
                    }
                    if (x(obj2) && (typefaceQ = q(obj2)) != null) {
                        return Typeface.create(typefaceQ, i10);
                    }
                }
            } else {
                h.c cVarM = m(cVarArr, i10);
                try {
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(cVarM.d(), "r", cancellationSignal);
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        try {
                            Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(cVarM.e()).setItalic(cVarM.f()).build();
                            parcelFileDescriptorOpenFileDescriptor.close();
                            return typefaceBuild;
                        } finally {
                        }
                    } else if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                        return null;
                    }
                } catch (IOException unused) {
                }
            }
        }
        return null;
    }

    @Override // androidx.core.graphics.g0
    @x0(29)
    public /* bridge */ /* synthetic */ Typeface e(Context context, CancellationSignal cancellationSignal, List list, int i10) {
        super.e(context, cancellationSignal, list, i10);
        throw null;
    }

    @Override // androidx.core.graphics.g0
    public Typeface g(Context context, Resources resources, int i10, String str, int i11) {
        if (!y()) {
            return super.g(context, resources, i10, str, i11);
        }
        Object objT = t();
        if (objT == null) {
            return null;
        }
        if (!v(context, objT, str, 0, -1, -1, null)) {
            u(objT);
            return null;
        }
        if (x(objT)) {
            return q(objT);
        }
        return null;
    }

    @Override // androidx.core.graphics.b0, androidx.core.graphics.g0
    Typeface h(Context context, Typeface typeface, int i10, boolean z10) {
        Typeface typefaceB;
        try {
            typefaceB = k0.b(typeface, i10, z10);
        } catch (RuntimeException unused) {
            typefaceB = null;
        }
        return typefaceB == null ? super.h(context, typeface, i10, z10) : typefaceB;
    }

    protected Typeface q(Object obj) {
        try {
            Object objNewInstance = Array.newInstance(this.f42910m, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.f42916s.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    protected Method z(Class<?> cls) throws NoSuchMethodException {
        return cls.getMethod("abortCreation", null);
    }
}
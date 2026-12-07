package androidx.core.content.res;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import android.util.TypedValue;
import androidx.annotation.b0;
import androidx.annotation.c1;
import androidx.annotation.q;
import androidx.annotation.v;
import androidx.annotation.x0;
import androidx.annotation.y;
import androidx.core.content.res.f;
import androidx.core.graphics.a0;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Objects;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: ResourcesCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f42848a = "ResourcesCompat";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ThreadLocal<TypedValue> f42849b = new ThreadLocal<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @b0("sColorStateCacheLock")
    private static final WeakHashMap<e, SparseArray<d>> f42850c = new WeakHashMap<>(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object f42851d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.c
    public static final int f42852e = 0;

    /* JADX INFO: compiled from: ResourcesCompat.java */
    @x0(21)
    static class a {
        private a() {
        }

        static Drawable a(Resources resources, int i10, Resources.Theme theme) {
            return resources.getDrawable(i10, theme);
        }

        static Drawable b(Resources resources, int i10, int i11, Resources.Theme theme) {
            return resources.getDrawableForDensity(i10, i11, theme);
        }
    }

    /* JADX INFO: compiled from: ResourcesCompat.java */
    @x0(23)
    static class b {
        private b() {
        }

        static int a(Resources resources, int i10, Resources.Theme theme) {
            return resources.getColor(i10, theme);
        }

        static ColorStateList b(Resources resources, @androidx.annotation.n int i10, Resources.Theme theme) {
            return resources.getColorStateList(i10, theme);
        }
    }

    /* JADX INFO: compiled from: ResourcesCompat.java */
    @x0(29)
    static class c {
        private c() {
        }

        static float a(Resources resources, @q int i10) {
            return resources.getFloat(i10);
        }
    }

    /* JADX INFO: compiled from: ResourcesCompat.java */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ColorStateList f42853a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Configuration f42854b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f42855c;

        d(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
            this.f42853a = colorStateList;
            this.f42854b = configuration;
            this.f42855c = theme == null ? 0 : theme.hashCode();
        }
    }

    /* JADX INFO: compiled from: ResourcesCompat.java */
    private static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Resources f42856a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Resources.Theme f42857b;

        e(Resources resources, Resources.Theme theme) {
            this.f42856a = resources;
            this.f42857b = theme;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && e.class == obj.getClass()) {
                e eVar = (e) obj;
                if (this.f42856a.equals(eVar.f42856a) && Objects.equals(this.f42857b, eVar.f42857b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(this.f42856a, this.f42857b);
        }
    }

    /* JADX INFO: compiled from: ResourcesCompat.java */
    public static abstract class f {
        @c1({c1.a.LIBRARY})
        public static Handler e(Handler handler) {
            return handler == null ? new Handler(Looper.getMainLooper()) : handler;
        }

        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        public final void c(final int i10, Handler handler) {
            e(handler).post(new Runnable() { // from class: androidx.core.content.res.k
                @Override // java.lang.Runnable
                public final void run() {
                    this.f42863a.f(i10);
                }
            });
        }

        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        public final void d(final Typeface typeface, Handler handler) {
            e(handler).post(new Runnable() { // from class: androidx.core.content.res.j
                @Override // java.lang.Runnable
                public final void run() {
                    this.f42861a.g(typeface);
                }
            });
        }

        public abstract void f(int i10);

        public abstract void g(Typeface typeface);
    }

    /* JADX INFO: compiled from: ResourcesCompat.java */
    public static final class g {

        /* JADX INFO: compiled from: ResourcesCompat.java */
        @x0(23)
        static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private static final Object f42858a = new Object();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static Method f42859b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private static boolean f42860c;

            private a() {
            }

            @SuppressLint({"BanUncheckedReflection"})
            static void a(Resources.Theme theme) {
                synchronized (f42858a) {
                    if (!f42860c) {
                        try {
                            Method declaredMethod = Resources.Theme.class.getDeclaredMethod("rebase", null);
                            f42859b = declaredMethod;
                            declaredMethod.setAccessible(true);
                        } catch (NoSuchMethodException unused) {
                        }
                        f42860c = true;
                    }
                    Method method = f42859b;
                    if (method != null) {
                        try {
                            method.invoke(theme, null);
                        } catch (IllegalAccessException | InvocationTargetException unused2) {
                            f42859b = null;
                        }
                    }
                }
            }
        }

        /* JADX INFO: compiled from: ResourcesCompat.java */
        @x0(29)
        static class b {
            private b() {
            }

            static void a(Resources.Theme theme) {
                theme.rebase();
            }
        }

        private g() {
        }

        public static void a(Resources.Theme theme) {
            if (Build.VERSION.SDK_INT >= 29) {
                b.a(theme);
            } else {
                a.a(theme);
            }
        }
    }

    private i() {
    }

    private static void a(e eVar, @androidx.annotation.n int i10, ColorStateList colorStateList, Resources.Theme theme) {
        synchronized (f42851d) {
            try {
                WeakHashMap<e, SparseArray<d>> weakHashMap = f42850c;
                SparseArray<d> sparseArray = weakHashMap.get(eVar);
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                    weakHashMap.put(eVar, sparseArray);
                }
                sparseArray.append(i10, new d(colorStateList, eVar.f42856a.getConfiguration(), theme));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void b(Resources.Theme theme) {
        synchronized (f42851d) {
            try {
                Iterator<e> it = f42850c.keySet().iterator();
                while (it.hasNext()) {
                    e next = it.next();
                    if (next != null && theme.equals(next.f42857b)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x003c, code lost:
    
        if (r2.f42855c == r5.hashCode()) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static ColorStateList c(e eVar, @androidx.annotation.n int i10) {
        d dVar;
        synchronized (f42851d) {
            try {
                SparseArray<d> sparseArray = f42850c.get(eVar);
                if (sparseArray != null && sparseArray.size() > 0 && (dVar = sparseArray.get(i10)) != null) {
                    if (dVar.f42854b.equals(eVar.f42856a.getConfiguration())) {
                        Resources.Theme theme = eVar.f42857b;
                        if (theme != null || dVar.f42855c != 0) {
                            if (theme != null) {
                            }
                        }
                        return dVar.f42853a;
                    }
                    sparseArray.remove(i10);
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static Typeface d(Context context, @y int i10) throws Resources.NotFoundException {
        if (context.isRestricted()) {
            return null;
        }
        return p(context, i10, new TypedValue(), 0, null, null, false, true);
    }

    @androidx.annotation.l
    public static int e(Resources resources, @androidx.annotation.n int i10, Resources.Theme theme) throws Resources.NotFoundException {
        return resources.getColor(i10, theme);
    }

    public static ColorStateList f(Resources resources, @androidx.annotation.n int i10, Resources.Theme theme) throws Resources.NotFoundException {
        e eVar = new e(resources, theme);
        ColorStateList colorStateListC = c(eVar, i10);
        if (colorStateListC != null) {
            return colorStateListC;
        }
        ColorStateList colorStateListN = n(resources, i10, theme);
        if (colorStateListN == null) {
            return resources.getColorStateList(i10, theme);
        }
        a(eVar, i10, colorStateListN, theme);
        return colorStateListN;
    }

    public static Drawable g(Resources resources, @v int i10, Resources.Theme theme) throws Resources.NotFoundException {
        return resources.getDrawable(i10, theme);
    }

    public static Drawable h(Resources resources, @v int i10, int i11, Resources.Theme theme) throws Resources.NotFoundException {
        return resources.getDrawableForDensity(i10, i11, theme);
    }

    public static float i(Resources resources, @q int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            return c.a(resources, i10);
        }
        TypedValue typedValueM = m();
        resources.getValue(i10, typedValueM, true);
        if (typedValueM.type == 4) {
            return typedValueM.getFloat();
        }
        throw new Resources.NotFoundException("Resource ID #0x" + Integer.toHexString(i10) + " type #0x" + Integer.toHexString(typedValueM.type) + " is not valid");
    }

    public static Typeface j(Context context, @y int i10) throws Resources.NotFoundException {
        if (context.isRestricted()) {
            return null;
        }
        return p(context, i10, new TypedValue(), 0, null, null, false, false);
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static Typeface k(Context context, @y int i10, TypedValue typedValue, int i11, f fVar) throws Resources.NotFoundException {
        if (context.isRestricted()) {
            return null;
        }
        return p(context, i10, typedValue, i11, fVar, null, true, false);
    }

    public static void l(Context context, @y int i10, f fVar, Handler handler) throws Resources.NotFoundException {
        fVar.getClass();
        if (context.isRestricted()) {
            fVar.c(-4, handler);
        } else {
            p(context, i10, new TypedValue(), 0, fVar, handler, false, false);
        }
    }

    private static TypedValue m() {
        ThreadLocal<TypedValue> threadLocal = f42849b;
        TypedValue typedValue = threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    private static ColorStateList n(Resources resources, int i10, Resources.Theme theme) {
        if (o(resources, i10)) {
            return null;
        }
        try {
            return androidx.core.content.res.c.a(resources, resources.getXml(i10), theme);
        } catch (Exception unused) {
            return null;
        }
    }

    private static boolean o(Resources resources, @androidx.annotation.n int i10) {
        TypedValue typedValueM = m();
        resources.getValue(i10, typedValueM, true);
        int i11 = typedValueM.type;
        return i11 >= 28 && i11 <= 31;
    }

    private static Typeface p(Context context, int i10, TypedValue typedValue, int i11, f fVar, Handler handler, boolean z10, boolean z11) {
        Resources resources = context.getResources();
        resources.getValue(i10, typedValue, true);
        Typeface typefaceQ = q(context, resources, typedValue, i10, i11, fVar, handler, z10, z11);
        if (typefaceQ != null || fVar != null || z11) {
            return typefaceQ;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i10) + " could not be retrieved.");
    }

    private static Typeface q(Context context, Resources resources, TypedValue typedValue, int i10, int i11, f fVar, Handler handler, boolean z10, boolean z11) {
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i10) + "\" (" + Integer.toHexString(i10) + ") is not a Font: " + typedValue);
        }
        String string = charSequence.toString();
        if (!string.startsWith("res/")) {
            if (fVar != null) {
                fVar.c(-3, handler);
            }
            return null;
        }
        Typeface typefaceL = a0.l(resources, i10, string, typedValue.assetCookie, i11);
        if (typefaceL != null) {
            if (fVar != null) {
                fVar.d(typefaceL, handler);
            }
            return typefaceL;
        }
        if (z11) {
            return null;
        }
        try {
            if (string.toLowerCase().endsWith(".xml")) {
                f.b bVarB = androidx.core.content.res.f.b(resources.getXml(i10), resources);
                if (bVarB != null) {
                    return a0.g(context, bVarB, resources, i10, string, typedValue.assetCookie, i11, fVar, handler, z10);
                }
                if (fVar != null) {
                    fVar.c(-3, handler);
                }
                return null;
            }
            Typeface typefaceI = a0.i(context, resources, i10, string, typedValue.assetCookie, i11);
            if (fVar != null) {
                if (typefaceI != null) {
                    fVar.d(typefaceI, handler);
                    return typefaceI;
                }
                fVar.c(-3, handler);
            }
            return typefaceI;
        } catch (IOException | XmlPullParserException unused) {
            if (fVar != null) {
                fVar.c(-3, handler);
            }
            return null;
        }
    }
}
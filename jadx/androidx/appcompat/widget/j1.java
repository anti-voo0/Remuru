package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import androidx.annotation.c1;
import androidx.collection.o3;
import androidx.collection.q3;
import f.a;
import f.b;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: ResourceManagerInternal.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
public final class j1 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final boolean f2885i = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static j1 f2889m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WeakHashMap<Context, q3<ColorStateList>> f2891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private o3<String, e> f2892b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private q3<String> f2893c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final WeakHashMap<Context, androidx.collection.i1<WeakReference<Drawable.ConstantState>>> f2894d = new WeakHashMap<>(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TypedValue f2895e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f2896f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private f f2897g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f2884h = "ResourceManagerInternal";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f2887k = "appcompat_skip_skip";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f2888l = "android.graphics.drawable.VectorDrawable";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final PorterDuff.Mode f2886j = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final c f2890n = new c(6);

    /* JADX INFO: compiled from: ResourceManagerInternal.java */
    static class a implements e {
        a() {
        }

        @Override // androidx.appcompat.widget.j1.e
        public Drawable a(@androidx.annotation.o0 Context context, @androidx.annotation.o0 XmlPullParser xmlPullParser, @androidx.annotation.o0 AttributeSet attributeSet, @androidx.annotation.q0 Resources.Theme theme) {
            try {
                return androidx.appcompat.graphics.drawable.a.C(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception unused) {
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: ResourceManagerInternal.java */
    private static class b implements e {
        b() {
        }

        @Override // androidx.appcompat.widget.j1.e
        public Drawable a(@androidx.annotation.o0 Context context, @androidx.annotation.o0 XmlPullParser xmlPullParser, @androidx.annotation.o0 AttributeSet attributeSet, @androidx.annotation.q0 Resources.Theme theme) {
            try {
                return androidx.vectordrawable.graphics.drawable.c.f(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception unused) {
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: ResourceManagerInternal.java */
    private static class c extends androidx.collection.k1<Integer, PorterDuffColorFilter> {
        public c(int i10) {
            super(i10);
        }

        private static int a(int i10, PorterDuff.Mode mode) {
            return mode.hashCode() + ((i10 + 31) * 31);
        }

        PorterDuffColorFilter b(int i10, PorterDuff.Mode mode) {
            return get(Integer.valueOf(a(i10, mode)));
        }

        PorterDuffColorFilter c(int i10, PorterDuff.Mode mode, PorterDuffColorFilter porterDuffColorFilter) {
            return put(Integer.valueOf(a(i10, mode)), porterDuffColorFilter);
        }
    }

    /* JADX INFO: compiled from: ResourceManagerInternal.java */
    static class d implements e {
        d() {
        }

        @Override // androidx.appcompat.widget.j1.e
        public Drawable a(@androidx.annotation.o0 Context context, @androidx.annotation.o0 XmlPullParser xmlPullParser, @androidx.annotation.o0 AttributeSet attributeSet, @androidx.annotation.q0 Resources.Theme theme) {
            String classAttribute = attributeSet.getClassAttribute();
            if (classAttribute != null) {
                try {
                    Drawable drawable = (Drawable) d.class.getClassLoader().loadClass(classAttribute).asSubclass(Drawable.class).getDeclaredConstructor(null).newInstance(null);
                    a.C1049a.c(drawable, context.getResources(), xmlPullParser, attributeSet, theme);
                    return drawable;
                } catch (Exception unused) {
                }
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: ResourceManagerInternal.java */
    private interface e {
        Drawable a(@androidx.annotation.o0 Context context, @androidx.annotation.o0 XmlPullParser xmlPullParser, @androidx.annotation.o0 AttributeSet attributeSet, @androidx.annotation.q0 Resources.Theme theme);
    }

    /* JADX INFO: compiled from: ResourceManagerInternal.java */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public interface f {
        @androidx.annotation.q0
        Drawable a(@androidx.annotation.o0 j1 j1Var, @androidx.annotation.o0 Context context, @androidx.annotation.v int i10);

        @androidx.annotation.q0
        ColorStateList b(@androidx.annotation.o0 Context context, @androidx.annotation.v int i10);

        @androidx.annotation.q0
        PorterDuff.Mode c(int i10);

        boolean d(@androidx.annotation.o0 Context context, @androidx.annotation.v int i10, @androidx.annotation.o0 Drawable drawable);

        boolean e(@androidx.annotation.o0 Context context, @androidx.annotation.v int i10, @androidx.annotation.o0 Drawable drawable);
    }

    /* JADX INFO: compiled from: ResourceManagerInternal.java */
    private static class g implements e {
        g() {
        }

        @Override // androidx.appcompat.widget.j1.e
        public Drawable a(@androidx.annotation.o0 Context context, @androidx.annotation.o0 XmlPullParser xmlPullParser, @androidx.annotation.o0 AttributeSet attributeSet, @androidx.annotation.q0 Resources.Theme theme) {
            try {
                return androidx.vectordrawable.graphics.drawable.i.f(context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception unused) {
                return null;
            }
        }
    }

    private void a(@androidx.annotation.o0 String str, @androidx.annotation.o0 e eVar) {
        if (this.f2892b == null) {
            this.f2892b = new o3<>();
        }
        this.f2892b.put(str, eVar);
    }

    private synchronized boolean b(@androidx.annotation.o0 Context context, long j10, @androidx.annotation.o0 Drawable drawable) {
        try {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState == null) {
                return false;
            }
            androidx.collection.i1<WeakReference<Drawable.ConstantState>> i1Var = this.f2894d.get(context);
            if (i1Var == null) {
                i1Var = new androidx.collection.i1<>();
                this.f2894d.put(context, i1Var);
            }
            i1Var.m(j10, new WeakReference<>(constantState));
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    private void c(@androidx.annotation.o0 Context context, @androidx.annotation.v int i10, @androidx.annotation.o0 ColorStateList colorStateList) {
        if (this.f2891a == null) {
            this.f2891a = new WeakHashMap<>();
        }
        q3<ColorStateList> q3Var = this.f2891a.get(context);
        if (q3Var == null) {
            q3Var = new q3<>();
            this.f2891a.put(context, q3Var);
        }
        q3Var.a(i10, colorStateList);
    }

    private void d(@androidx.annotation.o0 Context context) {
        if (this.f2896f) {
            return;
        }
        this.f2896f = true;
        Drawable drawableJ = j(context, b.a.f96563a);
        if (drawableJ == null || !q(drawableJ)) {
            this.f2896f = false;
            throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
        }
    }

    private static long e(TypedValue typedValue) {
        return (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
    }

    private Drawable f(@androidx.annotation.o0 Context context, @androidx.annotation.v int i10) {
        if (this.f2895e == null) {
            this.f2895e = new TypedValue();
        }
        TypedValue typedValue = this.f2895e;
        context.getResources().getValue(i10, typedValue, true);
        long jE = e(typedValue);
        Drawable drawableI = i(context, jE);
        if (drawableI != null) {
            return drawableI;
        }
        f fVar = this.f2897g;
        Drawable drawableA = fVar == null ? null : fVar.a(this, context, i10);
        if (drawableA != null) {
            drawableA.setChangingConfigurations(typedValue.changingConfigurations);
            b(context, jE, drawableA);
        }
        return drawableA;
    }

    private static PorterDuffColorFilter g(ColorStateList colorStateList, PorterDuff.Mode mode, int[] iArr) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return l(colorStateList.getColorForState(iArr, 0), mode);
    }

    public static synchronized j1 h() {
        try {
            if (f2889m == null) {
                f2889m = new j1();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f2889m;
    }

    private synchronized Drawable i(@androidx.annotation.o0 Context context, long j10) {
        androidx.collection.i1<WeakReference<Drawable.ConstantState>> i1Var = this.f2894d.get(context);
        if (i1Var == null) {
            return null;
        }
        WeakReference<Drawable.ConstantState> weakReferenceG = i1Var.g(j10);
        if (weakReferenceG != null) {
            Drawable.ConstantState constantState = weakReferenceG.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            i1Var.p(j10);
        }
        return null;
    }

    public static synchronized PorterDuffColorFilter l(int i10, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterB;
        c cVar = f2890n;
        porterDuffColorFilterB = cVar.b(i10, mode);
        if (porterDuffColorFilterB == null) {
            porterDuffColorFilterB = new PorterDuffColorFilter(i10, mode);
            cVar.c(i10, mode, porterDuffColorFilterB);
        }
        return porterDuffColorFilterB;
    }

    private ColorStateList n(@androidx.annotation.o0 Context context, @androidx.annotation.v int i10) {
        q3<ColorStateList> q3Var;
        WeakHashMap<Context, q3<ColorStateList>> weakHashMap = this.f2891a;
        if (weakHashMap == null || (q3Var = weakHashMap.get(context)) == null) {
            return null;
        }
        return q3Var.g(i10);
    }

    private static void p(@androidx.annotation.o0 j1 j1Var) {
    }

    private static boolean q(@androidx.annotation.o0 Drawable drawable) {
        return (drawable instanceof androidx.vectordrawable.graphics.drawable.i) || "android.graphics.drawable.VectorDrawable".equals(drawable.getClass().getName());
    }

    private Drawable r(@androidx.annotation.o0 Context context, @androidx.annotation.v int i10) {
        int next;
        o3<String, e> o3Var = this.f2892b;
        if (o3Var == null || o3Var.isEmpty()) {
            return null;
        }
        q3<String> q3Var = this.f2893c;
        if (q3Var != null) {
            String strG = q3Var.g(i10);
            if ("appcompat_skip_skip".equals(strG)) {
                return null;
            }
            if (strG != null && this.f2892b.get(strG) == null) {
                return null;
            }
        } else {
            this.f2893c = new q3<>();
        }
        if (this.f2895e == null) {
            this.f2895e = new TypedValue();
        }
        TypedValue typedValue = this.f2895e;
        Resources resources = context.getResources();
        resources.getValue(i10, typedValue, true);
        long jE = e(typedValue);
        Drawable drawableI = i(context, jE);
        if (drawableI != null) {
            return drawableI;
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence != null && charSequence.toString().endsWith(".xml")) {
            try {
                XmlResourceParser xml = resources.getXml(i10);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                String name = xml.getName();
                this.f2893c.a(i10, name);
                e eVar = this.f2892b.get(name);
                if (eVar != null) {
                    drawableI = eVar.a(context, xml, attributeSetAsAttributeSet, context.getTheme());
                }
                if (drawableI != null) {
                    drawableI.setChangingConfigurations(typedValue.changingConfigurations);
                    b(context, jE, drawableI);
                }
            } catch (Exception unused) {
            }
        }
        if (drawableI == null) {
            this.f2893c.a(i10, "appcompat_skip_skip");
        }
        return drawableI;
    }

    private Drawable v(@androidx.annotation.o0 Context context, @androidx.annotation.v int i10, boolean z10, @androidx.annotation.o0 Drawable drawable) {
        ColorStateList colorStateListM = m(context, i10);
        if (colorStateListM != null) {
            Drawable drawableMutate = drawable.mutate();
            drawableMutate.setTintList(colorStateListM);
            PorterDuff.Mode modeO = o(i10);
            if (modeO != null) {
                drawableMutate.setTintMode(modeO);
            }
            return drawableMutate;
        }
        f fVar = this.f2897g;
        if ((fVar == null || !fVar.d(context, i10, drawable)) && !x(context, i10, drawable) && z10) {
            return null;
        }
        return drawable;
    }

    static void w(Drawable drawable, u1 u1Var, int[] iArr) {
        int[] state = drawable.getState();
        if (drawable.mutate() == drawable) {
            if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
                drawable.setState(new int[0]);
                drawable.setState(state);
            }
            boolean z10 = u1Var.f3072d;
            if (z10 || u1Var.f3071c) {
                drawable.setColorFilter(g(z10 ? u1Var.f3069a : null, u1Var.f3071c ? u1Var.f3070b : f2886j, iArr));
            } else {
                drawable.clearColorFilter();
            }
        }
    }

    public synchronized Drawable j(@androidx.annotation.o0 Context context, @androidx.annotation.v int i10) {
        return k(context, i10, false);
    }

    synchronized Drawable k(@androidx.annotation.o0 Context context, @androidx.annotation.v int i10, boolean z10) {
        Drawable drawableR;
        try {
            d(context);
            drawableR = r(context, i10);
            if (drawableR == null) {
                drawableR = f(context, i10);
            }
            if (drawableR == null) {
                drawableR = androidx.core.content.e.getDrawable(context, i10);
            }
            if (drawableR != null) {
                drawableR = v(context, i10, z10, drawableR);
            }
            if (drawableR != null) {
                t0.b(drawableR);
            }
        } catch (Throwable th) {
            throw th;
        }
        return drawableR;
    }

    synchronized ColorStateList m(@androidx.annotation.o0 Context context, @androidx.annotation.v int i10) {
        ColorStateList colorStateListN;
        colorStateListN = n(context, i10);
        if (colorStateListN == null) {
            f fVar = this.f2897g;
            colorStateListN = fVar == null ? null : fVar.b(context, i10);
            if (colorStateListN != null) {
                c(context, i10, colorStateListN);
            }
        }
        return colorStateListN;
    }

    PorterDuff.Mode o(int i10) {
        f fVar = this.f2897g;
        if (fVar == null) {
            return null;
        }
        return fVar.c(i10);
    }

    public synchronized void s(@androidx.annotation.o0 Context context) {
        androidx.collection.i1<WeakReference<Drawable.ConstantState>> i1Var = this.f2894d.get(context);
        if (i1Var != null) {
            i1Var.b();
        }
    }

    synchronized Drawable t(@androidx.annotation.o0 Context context, @androidx.annotation.o0 j2 j2Var, @androidx.annotation.v int i10) {
        try {
            Drawable drawableR = r(context, i10);
            if (drawableR == null) {
                drawableR = j2Var.a(i10);
            }
            if (drawableR == null) {
                return null;
            }
            return v(context, i10, false, drawableR);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void u(f fVar) {
        this.f2897g = fVar;
    }

    boolean x(@androidx.annotation.o0 Context context, @androidx.annotation.v int i10, @androidx.annotation.o0 Drawable drawable) {
        f fVar = this.f2897g;
        return fVar != null && fVar.e(context, i10, drawable);
    }
}
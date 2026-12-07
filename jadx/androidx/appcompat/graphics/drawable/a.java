package androidx.appcompat.graphics.drawable;

import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.Xml;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.v;
import androidx.appcompat.graphics.drawable.b;
import androidx.appcompat.graphics.drawable.f;
import androidx.appcompat.widget.j1;
import androidx.collection.i1;
import androidx.collection.q3;
import androidx.core.content.res.n;
import androidx.core.graphics.drawable.i;
import f.a;
import f.b;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: AnimatedStateListDrawableCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends androidx.appcompat.graphics.drawable.f implements i {
    private static final String A = "item";
    private static final String B = ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable";
    private static final String C = ": <transition> tag requires 'fromId' & 'toId' attributes";
    private static final String D = ": <item> tag requires a 'drawable' attribute or child tag defining a drawable";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f1845y = "a";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final String f1846z = "transition";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private c f1847t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private g f1848u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f1849v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f1850w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f1851x;

    /* JADX INFO: compiled from: AnimatedStateListDrawableCompat.java */
    private static class b extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Animatable f1852a;

        b(Animatable animatable) {
            this.f1852a = animatable;
        }

        @Override // androidx.appcompat.graphics.drawable.a.g
        public void c() {
            this.f1852a.start();
        }

        @Override // androidx.appcompat.graphics.drawable.a.g
        public void d() {
            this.f1852a.stop();
        }
    }

    /* JADX INFO: compiled from: AnimatedStateListDrawableCompat.java */
    static class c extends f.a {
        private static final long M = 4294967296L;
        private static final long N = 8589934592L;
        i1<Long> K;
        q3<Integer> L;

        c(@q0 c cVar, @o0 a aVar, @q0 Resources resources) {
            super(cVar, aVar, resources);
            if (cVar != null) {
                this.K = cVar.K;
                this.L = cVar.L;
            } else {
                this.K = new i1<>();
                this.L = new q3<>();
            }
        }

        private static long H(int i10, int i11) {
            return ((long) i11) | (((long) i10) << 32);
        }

        int F(@o0 int[] iArr, @o0 Drawable drawable, int i10) {
            int iD = super.D(iArr, drawable);
            this.L.n(iD, Integer.valueOf(i10));
            return iD;
        }

        int G(int i10, int i11, @o0 Drawable drawable, boolean z10) {
            int iA = a(drawable);
            long jH = H(i10, i11);
            long j10 = z10 ? N : 0L;
            long j11 = iA;
            this.K.a(jH, Long.valueOf(j11 | j10));
            if (z10) {
                this.K.a(H(i11, i10), Long.valueOf(M | j11 | j10));
            }
            return iA;
        }

        int I(int i10) {
            if (i10 < 0) {
                return 0;
            }
            return this.L.h(i10, 0).intValue();
        }

        int J(@o0 int[] iArr) {
            int iE = super.E(iArr);
            return iE >= 0 ? iE : super.E(StateSet.WILD_CARD);
        }

        int K(int i10, int i11) {
            return (int) this.K.h(H(i10, i11), -1L).longValue();
        }

        boolean L(int i10, int i11) {
            return (this.K.h(H(i10, i11), -1L).longValue() & M) != 0;
        }

        boolean M(int i10, int i11) {
            return (this.K.h(H(i10, i11), -1L).longValue() & N) != 0;
        }

        @Override // androidx.appcompat.graphics.drawable.f.a, android.graphics.drawable.Drawable.ConstantState
        @o0
        public Drawable newDrawable() {
            return new a(this, null);
        }

        @Override // androidx.appcompat.graphics.drawable.f.a, androidx.appcompat.graphics.drawable.b.d
        void v() {
            this.K = this.K.clone();
            this.L = this.L.clone();
        }

        @Override // androidx.appcompat.graphics.drawable.f.a, android.graphics.drawable.Drawable.ConstantState
        @o0
        public Drawable newDrawable(Resources resources) {
            return new a(this, resources);
        }
    }

    /* JADX INFO: compiled from: AnimatedStateListDrawableCompat.java */
    private static class d extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.vectordrawable.graphics.drawable.c f1853a;

        d(androidx.vectordrawable.graphics.drawable.c cVar) {
            this.f1853a = cVar;
        }

        @Override // androidx.appcompat.graphics.drawable.a.g
        public void c() {
            this.f1853a.start();
        }

        @Override // androidx.appcompat.graphics.drawable.a.g
        public void d() {
            this.f1853a.stop();
        }
    }

    /* JADX INFO: compiled from: AnimatedStateListDrawableCompat.java */
    private static class e extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ObjectAnimator f1854a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f1855b;

        e(AnimationDrawable animationDrawable, boolean z10, boolean z11) {
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            int i10 = z10 ? numberOfFrames - 1 : 0;
            int i11 = z10 ? 0 : numberOfFrames - 1;
            f fVar = new f();
            fVar.b(animationDrawable, z10);
            ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i10, i11);
            objectAnimatorOfInt.setAutoCancel(true);
            objectAnimatorOfInt.setDuration(fVar.a());
            objectAnimatorOfInt.setInterpolator(fVar);
            this.f1855b = z11;
            this.f1854a = objectAnimatorOfInt;
        }

        @Override // androidx.appcompat.graphics.drawable.a.g
        public boolean a() {
            return this.f1855b;
        }

        @Override // androidx.appcompat.graphics.drawable.a.g
        public void b() {
            this.f1854a.reverse();
        }

        @Override // androidx.appcompat.graphics.drawable.a.g
        public void c() {
            this.f1854a.start();
        }

        @Override // androidx.appcompat.graphics.drawable.a.g
        public void d() {
            this.f1854a.cancel();
        }
    }

    /* JADX INFO: compiled from: AnimatedStateListDrawableCompat.java */
    private static class f implements TimeInterpolator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int[] f1856a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f1857b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f1858c;

        f(AnimationDrawable animationDrawable, boolean z10) {
            b(animationDrawable, z10);
        }

        int a() {
            return this.f1858c;
        }

        int b(AnimationDrawable animationDrawable, boolean z10) {
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            this.f1857b = numberOfFrames;
            int[] iArr = this.f1856a;
            if (iArr == null || iArr.length < numberOfFrames) {
                this.f1856a = new int[numberOfFrames];
            }
            int[] iArr2 = this.f1856a;
            int i10 = 0;
            for (int i11 = 0; i11 < numberOfFrames; i11++) {
                int duration = animationDrawable.getDuration(z10 ? (numberOfFrames - i11) - 1 : i11);
                iArr2[i11] = duration;
                i10 += duration;
            }
            this.f1858c = i10;
            return i10;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            int i10 = (int) ((f10 * this.f1858c) + 0.5f);
            int i11 = this.f1857b;
            int[] iArr = this.f1856a;
            int i12 = 0;
            while (i12 < i11) {
                int i13 = iArr[i12];
                if (i10 < i13) {
                    break;
                }
                i10 -= i13;
                i12++;
            }
            return (i12 / i11) + (i12 < i11 ? i10 / this.f1858c : 0.0f);
        }
    }

    /* JADX INFO: compiled from: AnimatedStateListDrawableCompat.java */
    private static abstract class g {
        private g() {
        }

        public boolean a() {
            return false;
        }

        public void b() {
        }

        public abstract void c();

        public abstract void d();

        g(C0006a c0006a) {
        }
    }

    public a() {
        this(null, null);
    }

    @q0
    public static a B(@o0 Context context, @v int i10, @q0 Resources.Theme theme) {
        int next;
        try {
            Resources resources = context.getResources();
            XmlResourceParser xml = resources.getXml(i10);
            AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    break;
                }
            } while (next != 1);
            if (next == 2) {
                return C(context, resources, xml, attributeSetAsAttributeSet, theme);
            }
            throw new XmlPullParserException("No start tag found");
        } catch (IOException | XmlPullParserException unused) {
            return null;
        }
    }

    @o0
    public static a C(@o0 Context context, @o0 Resources resources, @o0 XmlPullParser xmlPullParser, @o0 AttributeSet attributeSet, @q0 Resources.Theme theme) throws XmlPullParserException, IOException {
        String name = xmlPullParser.getName();
        if (name.equals("animated-selector")) {
            a aVar = new a();
            aVar.v(context, resources, xmlPullParser, attributeSet, theme);
            return aVar;
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid animated-selector tag " + name);
    }

    private void D() {
        onStateChange(getState());
    }

    private int E(@o0 Context context, @o0 Resources resources, @o0 XmlPullParser xmlPullParser, @o0 AttributeSet attributeSet, @q0 Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        TypedArray typedArrayS = n.s(resources, theme, attributeSet, b.C1050b.f96571h);
        int resourceId = typedArrayS.getResourceId(b.C1050b.f96572i, 0);
        int resourceId2 = typedArrayS.getResourceId(b.C1050b.f96573j, -1);
        Drawable drawableJ = resourceId2 > 0 ? j1.h().j(context, resourceId2) : null;
        typedArrayS.recycle();
        int[] iArrP = p(attributeSet);
        if (drawableJ == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
            }
            drawableJ = xmlPullParser.getName().equals("vector") ? androidx.vectordrawable.graphics.drawable.i.f(resources, xmlPullParser, attributeSet, theme) : a.C1049a.a(resources, xmlPullParser, attributeSet, theme);
        }
        if (drawableJ != null) {
            return this.f1847t.F(iArrP, drawableJ, resourceId);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
    }

    private int F(@o0 Context context, @o0 Resources resources, @o0 XmlPullParser xmlPullParser, @o0 AttributeSet attributeSet, @q0 Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        TypedArray typedArrayS = n.s(resources, theme, attributeSet, b.C1050b.f96574k);
        int resourceId = typedArrayS.getResourceId(b.C1050b.f96577n, -1);
        int resourceId2 = typedArrayS.getResourceId(b.C1050b.f96576m, -1);
        int resourceId3 = typedArrayS.getResourceId(b.C1050b.f96575l, -1);
        Drawable drawableJ = resourceId3 > 0 ? j1.h().j(context, resourceId3) : null;
        boolean z10 = typedArrayS.getBoolean(b.C1050b.f96578o, false);
        typedArrayS.recycle();
        if (drawableJ == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
            }
            drawableJ = xmlPullParser.getName().equals("animated-vector") ? androidx.vectordrawable.graphics.drawable.c.f(context, resources, xmlPullParser, attributeSet, theme) : a.C1049a.a(resources, xmlPullParser, attributeSet, theme);
        }
        if (drawableJ == null) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
        }
        if (resourceId != -1 && resourceId2 != -1) {
            return this.f1847t.G(resourceId, resourceId2, drawableJ, z10);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires 'fromId' & 'toId' attributes");
    }

    private boolean G(int i10) {
        int iD;
        int iK;
        g bVar;
        g gVar = this.f1848u;
        if (gVar == null) {
            iD = d();
        } else {
            if (i10 == this.f1849v) {
                return true;
            }
            if (i10 == this.f1850w && gVar.a()) {
                gVar.b();
                this.f1849v = this.f1850w;
                this.f1850w = i10;
                return true;
            }
            iD = this.f1849v;
            gVar.d();
        }
        this.f1848u = null;
        this.f1850w = -1;
        this.f1849v = -1;
        c cVar = this.f1847t;
        int I = cVar.I(iD);
        int I2 = cVar.I(i10);
        if (I2 == 0 || I == 0 || (iK = cVar.K(I, I2)) < 0) {
            return false;
        }
        boolean zM = cVar.M(I, I2);
        h(iK);
        Object current = getCurrent();
        if (current instanceof AnimationDrawable) {
            bVar = new e((AnimationDrawable) current, cVar.L(I, I2), zM);
        } else if (current instanceof androidx.vectordrawable.graphics.drawable.c) {
            bVar = new d((androidx.vectordrawable.graphics.drawable.c) current);
        } else {
            if (!(current instanceof Animatable)) {
                return false;
            }
            bVar = new b((Animatable) current);
        }
        bVar.c();
        this.f1848u = bVar;
        this.f1850w = iD;
        this.f1849v = i10;
        return true;
    }

    private void w(@o0 Context context, @o0 Resources resources, @o0 XmlPullParser xmlPullParser, @o0 AttributeSet attributeSet, @q0 Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1) {
                return;
            }
            int depth2 = xmlPullParser.getDepth();
            if (depth2 < depth && next == 3) {
                return;
            }
            if (next == 2 && depth2 <= depth) {
                if (xmlPullParser.getName().equals("item")) {
                    E(context, resources, xmlPullParser, attributeSet, theme);
                } else if (xmlPullParser.getName().equals("transition")) {
                    F(context, resources, xmlPullParser, attributeSet, theme);
                }
            }
        }
    }

    private void x(TypedArray typedArray) {
        c cVar = this.f1847t;
        cVar.f1879d |= a.C1049a.b(typedArray);
        cVar.f1884i = typedArray.getBoolean(b.C1050b.f96567d, cVar.f1884i);
        cVar.f1887l = typedArray.getBoolean(b.C1050b.f96568e, cVar.f1887l);
        cVar.A = typedArray.getInt(b.C1050b.f96569f, cVar.A);
        cVar.B = typedArray.getInt(b.C1050b.f96570g, cVar.B);
        setDither(typedArray.getBoolean(b.C1050b.f96565b, cVar.f1899x));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.appcompat.graphics.drawable.f
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public c c() {
        return new c(this.f1847t, this, null);
    }

    @Override // androidx.appcompat.graphics.drawable.f, androidx.appcompat.graphics.drawable.b
    void b() {
        super.b();
        this.f1851x = false;
    }

    @Override // androidx.appcompat.graphics.drawable.f, androidx.appcompat.graphics.drawable.b
    void i(@o0 b.d dVar) {
        super.i(dVar);
        if (dVar instanceof c) {
            this.f1847t = (c) dVar;
        }
    }

    @Override // androidx.appcompat.graphics.drawable.b, android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        super.jumpToCurrentState();
        g gVar = this.f1848u;
        if (gVar != null) {
            gVar.d();
            this.f1848u = null;
            h(this.f1849v);
            this.f1849v = -1;
            this.f1850w = -1;
        }
    }

    @Override // androidx.appcompat.graphics.drawable.f, androidx.appcompat.graphics.drawable.b, android.graphics.drawable.Drawable
    @o0
    public Drawable mutate() {
        if (!this.f1851x) {
            super.mutate();
            this.f1847t.v();
            this.f1851x = true;
        }
        return this;
    }

    @Override // androidx.appcompat.graphics.drawable.f, androidx.appcompat.graphics.drawable.b, android.graphics.drawable.Drawable
    protected boolean onStateChange(@o0 int[] iArr) {
        int iJ = this.f1847t.J(iArr);
        boolean z10 = iJ != d() && (G(iJ) || h(iJ));
        Drawable current = getCurrent();
        return current != null ? current.setState(iArr) | z10 : z10;
    }

    @Override // androidx.appcompat.graphics.drawable.b, android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        boolean visible = super.setVisible(z10, z11);
        g gVar = this.f1848u;
        if (gVar != null && (visible || z11)) {
            if (z10) {
                gVar.c();
                return visible;
            }
            jumpToCurrentState();
        }
        return visible;
    }

    @Override // androidx.appcompat.graphics.drawable.f
    public void v(@o0 Context context, @o0 Resources resources, @o0 XmlPullParser xmlPullParser, @o0 AttributeSet attributeSet, @q0 Resources.Theme theme) throws XmlPullParserException, IOException {
        TypedArray typedArrayS = n.s(resources, theme, attributeSet, b.C1050b.f96564a);
        setVisible(typedArrayS.getBoolean(b.C1050b.f96566c, true), true);
        x(typedArrayS);
        m(resources);
        typedArrayS.recycle();
        w(context, resources, xmlPullParser, attributeSet, theme);
        D();
    }

    public void y(@o0 int[] iArr, @o0 Drawable drawable, int i10) {
        drawable.getClass();
        this.f1847t.F(iArr, drawable, i10);
        onStateChange(getState());
    }

    public <T extends Drawable & Animatable> void z(int i10, int i11, @o0 T t10, boolean z10) {
        t10.getClass();
        this.f1847t.G(i10, i11, t10, z10);
    }

    a(@q0 c cVar, @q0 Resources resources) {
        this.f1849v = -1;
        this.f1850w = -1;
        i(new c(cVar, this, resources));
        onStateChange(getState());
        jumpToCurrentState();
    }
}
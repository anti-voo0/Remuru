package androidx.appcompat.graphics.drawable;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.StateSet;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x0;
import androidx.appcompat.graphics.drawable.b;
import androidx.appcompat.widget.j1;
import androidx.core.content.res.n;
import f.a;
import f.b;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: StateListDrawableCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class f extends b {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f1920r = "StateListDrawableCompat";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final boolean f1921s = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private a f1922p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f1923q;

    /* JADX INFO: compiled from: StateListDrawableCompat.java */
    static class a extends b.d {
        int[][] J;

        a(a aVar, f fVar, Resources resources) {
            super(aVar, fVar, resources);
            if (aVar != null) {
                this.J = aVar.J;
            } else {
                this.J = new int[this.f1882g.length][];
            }
        }

        int D(int[] iArr, Drawable drawable) {
            int iA = a(drawable);
            this.J[iA] = iArr;
            return iA;
        }

        int E(int[] iArr) {
            int[][] iArr2 = this.J;
            int i10 = this.f1883h;
            for (int i11 = 0; i11 < i10; i11++) {
                if (StateSet.stateSetMatches(iArr2[i11], iArr)) {
                    return i11;
                }
            }
            return -1;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @o0
        public Drawable newDrawable() {
            return new f(this, null);
        }

        @Override // androidx.appcompat.graphics.drawable.b.d
        public void r(int i10, int i11) {
            super.r(i10, i11);
            int[][] iArr = new int[i11][];
            System.arraycopy(this.J, 0, iArr, 0, i10);
            this.J = iArr;
        }

        @Override // androidx.appcompat.graphics.drawable.b.d
        void v() {
            int[][] iArr = this.J;
            int[][] iArr2 = new int[iArr.length][];
            for (int length = iArr.length - 1; length >= 0; length--) {
                int[] iArr3 = this.J[length];
                iArr2[length] = iArr3 != null ? (int[]) iArr3.clone() : null;
            }
            this.J = iArr2;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @o0
        public Drawable newDrawable(Resources resources) {
            return new f(this, resources);
        }
    }

    public f() {
        this(null, null);
    }

    private void w(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        a aVar = this.f1922p;
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            int next2 = xmlPullParser.next();
            if (next2 == 1) {
                return;
            }
            int depth2 = xmlPullParser.getDepth();
            if (depth2 < depth && next2 == 3) {
                return;
            }
            if (next2 == 2 && depth2 <= depth && xmlPullParser.getName().equals("item")) {
                TypedArray typedArrayS = n.s(resources, theme, attributeSet, b.C1050b.f96586w);
                int resourceId = typedArrayS.getResourceId(b.C1050b.f96587x, -1);
                Drawable drawableJ = resourceId > 0 ? j1.h().j(context, resourceId) : null;
                typedArrayS.recycle();
                int[] iArrP = p(attributeSet);
                if (drawableJ == null) {
                    do {
                        next = xmlPullParser.next();
                    } while (next == 4);
                    if (next != 2) {
                        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
                    }
                    drawableJ = a.C1049a.a(resources, xmlPullParser, attributeSet, theme);
                }
                aVar.D(iArrP, drawableJ);
            }
        }
    }

    private void x(TypedArray typedArray) {
        a aVar = this.f1922p;
        aVar.f1879d |= a.C1049a.b(typedArray);
        aVar.f1884i = typedArray.getBoolean(b.C1050b.f96582s, aVar.f1884i);
        aVar.f1887l = typedArray.getBoolean(b.C1050b.f96583t, aVar.f1887l);
        aVar.A = typedArray.getInt(b.C1050b.f96584u, aVar.A);
        aVar.B = typedArray.getInt(b.C1050b.f96585v, aVar.B);
        aVar.f1899x = typedArray.getBoolean(b.C1050b.f96580q, aVar.f1899x);
    }

    @Override // androidx.appcompat.graphics.drawable.b, android.graphics.drawable.Drawable
    @x0(21)
    public void applyTheme(@o0 Resources.Theme theme) {
        super.applyTheme(theme);
        onStateChange(getState());
    }

    @Override // androidx.appcompat.graphics.drawable.b
    void b() {
        super.b();
        this.f1923q = false;
    }

    @Override // androidx.appcompat.graphics.drawable.b
    void i(@o0 b.d dVar) {
        super.i(dVar);
        if (dVar instanceof a) {
            this.f1922p = (a) dVar;
        }
    }

    @Override // androidx.appcompat.graphics.drawable.b, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // androidx.appcompat.graphics.drawable.b, android.graphics.drawable.Drawable
    @o0
    public Drawable mutate() {
        if (!this.f1923q) {
            super.mutate();
            this.f1922p.v();
            this.f1923q = true;
        }
        return this;
    }

    public void n(int[] iArr, Drawable drawable) {
        if (drawable != null) {
            this.f1922p.D(iArr, drawable);
            onStateChange(getState());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.appcompat.graphics.drawable.b
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public a c() {
        return new a(this.f1922p, this, null);
    }

    @Override // androidx.appcompat.graphics.drawable.b, android.graphics.drawable.Drawable
    protected boolean onStateChange(@o0 int[] iArr) {
        boolean zOnStateChange = super.onStateChange(iArr);
        int iE = this.f1922p.E(iArr);
        if (iE < 0) {
            iE = this.f1922p.E(StateSet.WILD_CARD);
        }
        return h(iE) || zOnStateChange;
    }

    int[] p(AttributeSet attributeSet) {
        int attributeCount = attributeSet.getAttributeCount();
        int[] iArr = new int[attributeCount];
        int i10 = 0;
        for (int i11 = 0; i11 < attributeCount; i11++) {
            int attributeNameResource = attributeSet.getAttributeNameResource(i11);
            if (attributeNameResource != 0 && attributeNameResource != 16842960 && attributeNameResource != 16843161) {
                int i12 = i10 + 1;
                if (!attributeSet.getAttributeBooleanValue(i11, false)) {
                    attributeNameResource = -attributeNameResource;
                }
                iArr[i10] = attributeNameResource;
                i10 = i12;
            }
        }
        return StateSet.trimStateSet(iArr, i10);
    }

    int q() {
        return this.f1922p.f1883h;
    }

    Drawable r(int i10) {
        return this.f1922p.h(i10);
    }

    int s(int[] iArr) {
        return this.f1922p.E(iArr);
    }

    a t() {
        return this.f1922p;
    }

    int[] u(int i10) {
        return this.f1922p.J[i10];
    }

    public void v(@o0 Context context, @o0 Resources resources, @o0 XmlPullParser xmlPullParser, @o0 AttributeSet attributeSet, @q0 Resources.Theme theme) throws XmlPullParserException, IOException {
        TypedArray typedArrayS = n.s(resources, theme, attributeSet, b.C1050b.f96579p);
        setVisible(typedArrayS.getBoolean(b.C1050b.f96581r, true), true);
        x(typedArrayS);
        m(resources);
        typedArrayS.recycle();
        w(context, resources, xmlPullParser, attributeSet, theme);
        onStateChange(getState());
    }

    f(a aVar, Resources resources) {
        i(new a(aVar, this, resources));
        onStateChange(getState());
    }

    f(@q0 a aVar) {
        if (aVar != null) {
            i(aVar);
        }
    }
}
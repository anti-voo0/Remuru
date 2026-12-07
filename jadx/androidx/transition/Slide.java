package androidx.transition;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.c1;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes3.dex */
public class Slide extends Visibility {
    private g M2;
    private int N2;
    private static final String Q2 = "android:slide:screenPosition";
    private static final TimeInterpolator O2 = new DecelerateInterpolator();
    private static final TimeInterpolator P2 = new AccelerateInterpolator();
    private static final g R2 = new a();
    private static final g S2 = new b();
    private static final g T2 = new c();
    private static final g U2 = new d();
    private static final g V2 = new e();
    private static final g W2 = new f();

    class a extends h {
        a() {
        }

        @Override // androidx.transition.Slide.g
        public float b(ViewGroup viewGroup, View view) {
            return view.getTranslationX() - viewGroup.getWidth();
        }
    }

    class b extends h {
        b() {
        }

        @Override // androidx.transition.Slide.g
        public float b(ViewGroup viewGroup, View view) {
            return viewGroup.getLayoutDirection() == 1 ? view.getTranslationX() + viewGroup.getWidth() : view.getTranslationX() - viewGroup.getWidth();
        }
    }

    class c extends i {
        c() {
        }

        @Override // androidx.transition.Slide.g
        public float a(ViewGroup viewGroup, View view) {
            return view.getTranslationY() - viewGroup.getHeight();
        }
    }

    class d extends h {
        d() {
        }

        @Override // androidx.transition.Slide.g
        public float b(ViewGroup viewGroup, View view) {
            return view.getTranslationX() + viewGroup.getWidth();
        }
    }

    class e extends h {
        e() {
        }

        @Override // androidx.transition.Slide.g
        public float b(ViewGroup viewGroup, View view) {
            return viewGroup.getLayoutDirection() == 1 ? view.getTranslationX() - viewGroup.getWidth() : view.getTranslationX() + viewGroup.getWidth();
        }
    }

    class f extends i {
        f() {
        }

        @Override // androidx.transition.Slide.g
        public float a(ViewGroup viewGroup, View view) {
            return view.getTranslationY() + viewGroup.getHeight();
        }
    }

    private interface g {
        float a(ViewGroup viewGroup, View view);

        float b(ViewGroup viewGroup, View view);
    }

    private static abstract class h implements g {
        private h() {
        }

        @Override // androidx.transition.Slide.g
        public float a(ViewGroup viewGroup, View view) {
            return view.getTranslationY();
        }

        h(a aVar) {
        }
    }

    private static abstract class i implements g {
        private i() {
        }

        @Override // androidx.transition.Slide.g
        public float b(ViewGroup viewGroup, View view) {
            return view.getTranslationX();
        }

        i(a aVar) {
        }
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface j {
    }

    public Slide() {
        this.M2 = W2;
        this.N2 = 80;
        Z0(80);
    }

    private void O0(g0 g0Var) {
        int[] iArr = new int[2];
        g0Var.f63595b.getLocationOnScreen(iArr);
        g0Var.f63594a.put("android:slide:screenPosition", iArr);
    }

    @Override // androidx.transition.Visibility
    public Animator S0(ViewGroup viewGroup, View view, g0 g0Var, g0 g0Var2) {
        if (g0Var2 == null) {
            return null;
        }
        int[] iArr = (int[]) g0Var2.f63594a.get("android:slide:screenPosition");
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        return i0.a(view, g0Var2, iArr[0], iArr[1], this.M2.b(viewGroup, view), this.M2.a(viewGroup, view), translationX, translationY, O2, this);
    }

    @Override // androidx.transition.Visibility
    public Animator U0(ViewGroup viewGroup, View view, g0 g0Var, g0 g0Var2) {
        if (g0Var == null) {
            return null;
        }
        int[] iArr = (int[]) g0Var.f63594a.get("android:slide:screenPosition");
        return i0.a(view, g0Var, iArr[0], iArr[1], view.getTranslationX(), view.getTranslationY(), this.M2.b(viewGroup, view), this.M2.a(viewGroup, view), P2, this);
    }

    public int Y0() {
        return this.N2;
    }

    public void Z0(int i10) {
        if (i10 == 3) {
            this.M2 = R2;
        } else if (i10 == 5) {
            this.M2 = U2;
        } else if (i10 == 48) {
            this.M2 = T2;
        } else if (i10 == 80) {
            this.M2 = W2;
        } else if (i10 == 8388611) {
            this.M2 = S2;
        } else {
            if (i10 != 8388613) {
                throw new IllegalArgumentException("Invalid slide direction");
            }
            this.M2 = V2;
        }
        this.N2 = i10;
        s sVar = new s();
        sVar.k(i10);
        K0(sVar);
    }

    @Override // androidx.transition.Transition
    public boolean e0() {
        return true;
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    public void l(g0 g0Var) {
        super.l(g0Var);
        O0(g0Var);
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    public void o(g0 g0Var) {
        super.o(g0Var);
        O0(g0Var);
    }

    public Slide(int i10) {
        this.M2 = W2;
        this.N2 = 80;
        Z0(i10);
    }

    public Slide(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.M2 = W2;
        this.N2 = 80;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t.f63687h);
        int iK = androidx.core.content.res.n.k(typedArrayObtainStyledAttributes, (XmlPullParser) attributeSet, "slideEdge", 0, 80);
        typedArrayObtainStyledAttributes.recycle();
        Z0(iK);
    }
}
package com.airbnb.lottie;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.airbnb.lottie.i1;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public class LottieAnimationView extends AppCompatImageView {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f69717r = "LottieAnimationView";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final y0<Throwable> f69718s = new i();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final y0<k> f69719d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final y0<Throwable> f69720e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.q0
    private y0<Throwable> f69721f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.v
    private int f69722g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final w0 f69723h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f69724i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @androidx.annotation.v0
    private int f69725j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f69726k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f69727l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f69728m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Set<b> f69729n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Set<a1> f69730o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @androidx.annotation.q0
    private e1<k> f69731p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @androidx.annotation.q0
    private k f69732q;

    private static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f69733a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f69734b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f69735c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f69736d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        String f69737e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f69738f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f69739g;

        class a implements Parcelable.Creator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        /* synthetic */ SavedState(Parcel parcel, a aVar) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.f69733a);
            parcel.writeFloat(this.f69735c);
            parcel.writeInt(this.f69736d ? 1 : 0);
            parcel.writeString(this.f69737e);
            parcel.writeInt(this.f69738f);
            parcel.writeInt(this.f69739g);
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.f69733a = parcel.readString();
            this.f69735c = parcel.readFloat();
            this.f69736d = parcel.readInt() == 1;
            this.f69737e = parcel.readString();
            this.f69738f = parcel.readInt();
            this.f69739g = parcel.readInt();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class a<T> extends com.airbnb.lottie.value.j<T> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.airbnb.lottie.value.l f69740d;

        a(com.airbnb.lottie.value.l lVar) {
            this.f69740d = lVar;
        }

        @Override // com.airbnb.lottie.value.j
        public T a(com.airbnb.lottie.value.b<T> bVar) {
            return (T) this.f69740d.a(bVar);
        }
    }

    private enum b {
        SET_ANIMATION,
        SET_PROGRESS,
        SET_REPEAT_MODE,
        SET_REPEAT_COUNT,
        SET_IMAGE_ASSETS,
        PLAY_OPTION
    }

    private static class c implements y0<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<LottieAnimationView> f69742a;

        public c(LottieAnimationView lottieAnimationView) {
            this.f69742a = new WeakReference<>(lottieAnimationView);
        }

        @Override // com.airbnb.lottie.y0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResult(Throwable th) {
            LottieAnimationView lottieAnimationView = this.f69742a.get();
            if (lottieAnimationView == null) {
                return;
            }
            if (lottieAnimationView.f69722g != 0) {
                lottieAnimationView.setImageResource(lottieAnimationView.f69722g);
            }
            (lottieAnimationView.f69721f == null ? LottieAnimationView.f69718s : lottieAnimationView.f69721f).onResult(th);
        }
    }

    private static class d implements y0<k> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<LottieAnimationView> f69743a;

        public d(LottieAnimationView lottieAnimationView) {
            this.f69743a = new WeakReference<>(lottieAnimationView);
        }

        @Override // com.airbnb.lottie.y0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResult(k kVar) {
            LottieAnimationView lottieAnimationView = this.f69743a.get();
            if (lottieAnimationView == null) {
                return;
            }
            lottieAnimationView.y0(kVar);
        }
    }

    public LottieAnimationView(Context context) {
        super(context, null);
        this.f69719d = new d(this);
        this.f69720e = new c(this);
        this.f69722g = 0;
        this.f69723h = new w0();
        this.f69726k = false;
        this.f69727l = false;
        this.f69728m = true;
        this.f69729n = new HashSet();
        this.f69730o = new HashSet();
        X(null, i1.a.f70290a);
    }

    private void A() {
        this.f69732q = null;
        this.f69723h.C();
    }

    private e1<k> D(final String str) {
        return isInEditMode() ? new e1<>(new Callable() { // from class: com.airbnb.lottie.h
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return LottieAnimationView.a(this.f70277a, str);
            }
        }, true) : this.f69728m ? d0.v(getContext(), str) : d0.w(getContext(), str, null);
    }

    private e1<k> E(@androidx.annotation.v0 final int i10) {
        return isInEditMode() ? new e1<>(new Callable() { // from class: com.airbnb.lottie.j
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return LottieAnimationView.i(this.f70340a, i10);
            }
        }, true) : this.f69728m ? d0.K(getContext(), i10) : d0.L(getContext(), i10, null);
    }

    private void J0() {
        boolean zY = Y();
        setImageDrawable(null);
        setImageDrawable(this.f69723h);
        if (zY) {
            this.f69723h.D0();
        }
    }

    private void X(@androidx.annotation.q0 AttributeSet attributeSet, @androidx.annotation.f int i10) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, i1.c.f70319a, i10, 0);
        this.f69728m = typedArrayObtainStyledAttributes.getBoolean(i1.c.f70322d, true);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(i1.c.f70333o);
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(i1.c.f70328j);
        boolean zHasValue3 = typedArrayObtainStyledAttributes.hasValue(i1.c.f70338t);
        if (zHasValue && zHasValue2) {
            throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
        }
        if (zHasValue) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(i1.c.f70333o, 0);
            if (resourceId != 0) {
                n0(resourceId);
            }
        } else if (zHasValue2) {
            String string2 = typedArrayObtainStyledAttributes.getString(i1.c.f70328j);
            if (string2 != null) {
                p0(string2);
            }
        } else if (zHasValue3 && (string = typedArrayObtainStyledAttributes.getString(i1.c.f70338t)) != null) {
            s0(string);
        }
        C0(typedArrayObtainStyledAttributes.getResourceId(i1.c.f70327i, 0));
        if (typedArrayObtainStyledAttributes.getBoolean(i1.c.f70321c, false)) {
            this.f69727l = true;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(i1.c.f70331m, false)) {
            this.f69723h.g1(-1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(i1.c.f70336r)) {
            b1(typedArrayObtainStyledAttributes.getInt(i1.c.f70336r, 1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(i1.c.f70335q)) {
            a1(typedArrayObtainStyledAttributes.getInt(i1.c.f70335q, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(i1.c.f70337s)) {
            d1(typedArrayObtainStyledAttributes.getFloat(i1.c.f70337s, 1.0f));
        }
        if (typedArrayObtainStyledAttributes.hasValue(i1.c.f70323e)) {
            x0(typedArrayObtainStyledAttributes.getBoolean(i1.c.f70323e, true));
        }
        if (typedArrayObtainStyledAttributes.hasValue(i1.c.f70325g)) {
            A0(typedArrayObtainStyledAttributes.getString(i1.c.f70325g));
        }
        I0(typedArrayObtainStyledAttributes.getString(i1.c.f70330l));
        Y0(typedArrayObtainStyledAttributes.getFloat(i1.c.f70332n, 0.0f), typedArrayObtainStyledAttributes.hasValue(i1.c.f70332n));
        C(typedArrayObtainStyledAttributes.getBoolean(i1.c.f70326h, false));
        if (typedArrayObtainStyledAttributes.hasValue(i1.c.f70324f)) {
            w(new com.airbnb.lottie.model.e("**"), b1.K, new com.airbnb.lottie.value.j(new k1(androidx.core.content.e.getColorStateList(getContext(), typedArrayObtainStyledAttributes.getResourceId(i1.c.f70324f, -1)).getDefaultColor())));
        }
        if (typedArrayObtainStyledAttributes.hasValue(i1.c.f70334p)) {
            int i11 = i1.c.f70334p;
            j1 j1Var = j1.AUTOMATIC;
            int iOrdinal = typedArrayObtainStyledAttributes.getInt(i11, j1Var.ordinal());
            if (iOrdinal >= j1.values().length) {
                iOrdinal = j1Var.ordinal();
            }
            Z0(j1.values()[iOrdinal]);
        }
        if (typedArrayObtainStyledAttributes.hasValue(i1.c.f70320b)) {
            int i12 = i1.c.f70320b;
            com.airbnb.lottie.a aVar = com.airbnb.lottie.a.AUTOMATIC;
            int iOrdinal2 = typedArrayObtainStyledAttributes.getInt(i12, aVar.ordinal());
            if (iOrdinal2 >= j1.values().length) {
                iOrdinal2 = aVar.ordinal();
            }
            v0(com.airbnb.lottie.a.values()[iOrdinal2]);
        }
        G0(typedArrayObtainStyledAttributes.getBoolean(i1.c.f70329k, false));
        if (typedArrayObtainStyledAttributes.hasValue(i1.c.f70339u)) {
            f1(typedArrayObtainStyledAttributes.getBoolean(i1.c.f70339u, false));
        }
        typedArrayObtainStyledAttributes.recycle();
        this.f69723h.k1(Boolean.valueOf(com.airbnb.lottie.utils.j.f(getContext()) != 0.0f));
    }

    private void Y0(@androidx.annotation.x(from = 0.0d, to = 1.0d) float f10, boolean z10) {
        if (z10) {
            this.f69729n.add(b.SET_PROGRESS);
        }
        this.f69723h.e1(f10);
    }

    public static /* synthetic */ c1 a(LottieAnimationView lottieAnimationView, String str) {
        return lottieAnimationView.f69728m ? d0.x(lottieAnimationView.getContext(), str) : d0.y(lottieAnimationView.getContext(), str, null);
    }

    public static /* synthetic */ void b(Throwable th) {
        if (!com.airbnb.lottie.utils.j.k(th)) {
            throw new IllegalStateException("Unable to parse composition", th);
        }
        com.airbnb.lottie.utils.d.f("Unable to load composition.", th);
    }

    public static /* synthetic */ c1 i(LottieAnimationView lottieAnimationView, int i10) {
        return lottieAnimationView.f69728m ? d0.M(lottieAnimationView.getContext(), i10) : d0.N(lottieAnimationView.getContext(), i10, null);
    }

    private void z() {
        e1<k> e1Var = this.f69731p;
        if (e1Var != null) {
            e1Var.i(this.f69719d);
            this.f69731p.h(this.f69720e);
        }
    }

    private void z0(e1<k> e1Var) {
        this.f69729n.add(b.SET_ANIMATION);
        A();
        z();
        this.f69731p = e1Var.d(this.f69719d).c(this.f69720e);
    }

    public void A0(String str) {
        this.f69723h.K0(str);
    }

    @Deprecated
    public void B() {
        this.f69723h.getClass();
    }

    public void B0(@androidx.annotation.q0 y0<Throwable> y0Var) {
        this.f69721f = y0Var;
    }

    public void C(boolean z10) {
        this.f69723h.J(z10);
    }

    public void C0(@androidx.annotation.v int i10) {
        this.f69722g = i10;
    }

    public void D0(com.airbnb.lottie.c cVar) {
        this.f69723h.L0(cVar);
    }

    public void E0(@androidx.annotation.q0 Map<String, Typeface> map) {
        this.f69723h.M0(map);
    }

    public com.airbnb.lottie.a F() {
        return this.f69723h.O();
    }

    public void F0(int i10) {
        this.f69723h.N0(i10);
    }

    public boolean G() {
        return this.f69723h.P();
    }

    public void G0(boolean z10) {
        this.f69723h.O0(z10);
    }

    public boolean H() {
        return this.f69723h.R();
    }

    public void H0(com.airbnb.lottie.d dVar) {
        this.f69723h.P0(dVar);
    }

    @androidx.annotation.q0
    public k I() {
        return this.f69732q;
    }

    public void I0(String str) {
        this.f69723h.Q0(str);
    }

    public long J() {
        k kVar = this.f69732q;
        if (kVar != null) {
            return (long) kVar.d();
        }
        return 0L;
    }

    public int K() {
        return this.f69723h.V();
    }

    public void K0(boolean z10) {
        this.f69723h.R0(z10);
    }

    @androidx.annotation.q0
    public String L() {
        return this.f69723h.Y();
    }

    public void L0(int i10) {
        this.f69723h.S0(i10);
    }

    public boolean M() {
        return this.f69723h.a0();
    }

    public void M0(String str) {
        this.f69723h.T0(str);
    }

    public float N() {
        return this.f69723h.b0();
    }

    public void N0(@androidx.annotation.x(from = 0.0d, to = 1.0d) float f10) {
        this.f69723h.U0(f10);
    }

    public float O() {
        return this.f69723h.c0();
    }

    public void O0(int i10, int i11) {
        this.f69723h.V0(i10, i11);
    }

    @androidx.annotation.q0
    public h1 P() {
        return this.f69723h.d0();
    }

    public void P0(String str) {
        this.f69723h.W0(str);
    }

    @androidx.annotation.x(from = 0.0d, to = 1.0d)
    public float Q() {
        return this.f69723h.e0();
    }

    public void Q0(String str, String str2, boolean z10) {
        this.f69723h.X0(str, str2, z10);
    }

    public j1 R() {
        return this.f69723h.f0();
    }

    public void R0(@androidx.annotation.x(from = 0.0d, to = 1.0d) float f10, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f11) {
        this.f69723h.Y0(f10, f11);
    }

    public int S() {
        return this.f69723h.g0();
    }

    public void S0(int i10) {
        this.f69723h.Z0(i10);
    }

    public int T() {
        return this.f69723h.h0();
    }

    public void T0(String str) {
        this.f69723h.a1(str);
    }

    public float U() {
        return this.f69723h.i0();
    }

    public void U0(float f10) {
        this.f69723h.b1(f10);
    }

    public boolean V() {
        return this.f69723h.l0();
    }

    public void V0(boolean z10) {
        this.f69723h.c1(z10);
    }

    public boolean W() {
        return this.f69723h.m0();
    }

    public void W0(boolean z10) {
        this.f69723h.d1(z10);
    }

    public void X0(@androidx.annotation.x(from = 0.0d, to = 1.0d) float f10) {
        Y0(f10, true);
    }

    public boolean Y() {
        return this.f69723h.o0();
    }

    public boolean Z() {
        return this.f69723h.s0();
    }

    public void Z0(j1 j1Var) {
        this.f69723h.f1(j1Var);
    }

    @Deprecated
    public void a0(boolean z10) {
        this.f69723h.g1(z10 ? -1 : 0);
    }

    public void a1(int i10) {
        this.f69729n.add(b.SET_REPEAT_COUNT);
        this.f69723h.g1(i10);
    }

    @androidx.annotation.l0
    public void b0() {
        this.f69727l = false;
        this.f69723h.u0();
    }

    public void b1(int i10) {
        this.f69729n.add(b.SET_REPEAT_MODE);
        this.f69723h.h1(i10);
    }

    @androidx.annotation.l0
    public void c0() {
        this.f69729n.add(b.PLAY_OPTION);
        this.f69723h.v0();
    }

    public void c1(boolean z10) {
        this.f69723h.i1(z10);
    }

    public void d0() {
        this.f69723h.w0();
    }

    public void d1(float f10) {
        this.f69723h.j1(f10);
    }

    public void e0() {
        this.f69730o.clear();
    }

    public void e1(l1 l1Var) {
        this.f69723h.l1(l1Var);
    }

    public void f0() {
        this.f69723h.x0();
    }

    public void f1(boolean z10) {
        this.f69723h.m1(z10);
    }

    public void g0(Animator.AnimatorListener animatorListener) {
        this.f69723h.y0(animatorListener);
    }

    @androidx.annotation.q0
    public Bitmap g1(String str, @androidx.annotation.q0 Bitmap bitmap) {
        return this.f69723h.o1(str, bitmap);
    }

    @androidx.annotation.x0(api = 19)
    public void h0(Animator.AnimatorPauseListener animatorPauseListener) {
        this.f69723h.z0(animatorPauseListener);
    }

    public boolean i0(@androidx.annotation.o0 a1 a1Var) {
        return this.f69730o.remove(a1Var);
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if ((drawable instanceof w0) && ((w0) drawable).f0() == j1.SOFTWARE) {
            this.f69723h.invalidateSelf();
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@androidx.annotation.o0 Drawable drawable) {
        Drawable drawable2 = getDrawable();
        w0 w0Var = this.f69723h;
        if (drawable2 == w0Var) {
            super.invalidateDrawable(w0Var);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    public void j0(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f69723h.A0(animatorUpdateListener);
    }

    public List<com.airbnb.lottie.model.e> k0(com.airbnb.lottie.model.e eVar) {
        return this.f69723h.C0(eVar);
    }

    @androidx.annotation.l0
    public void l0() {
        this.f69729n.add(b.PLAY_OPTION);
        this.f69723h.D0();
    }

    public void m0() {
        this.f69723h.E0();
    }

    public void n0(@androidx.annotation.v0 int i10) {
        this.f69725j = i10;
        this.f69724i = null;
        z0(E(i10));
    }

    public void o0(InputStream inputStream, @androidx.annotation.q0 String str) {
        z0(d0.A(inputStream, str));
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode() || !this.f69727l) {
            return;
        }
        this.f69723h.v0();
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        int i10;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f69724i = savedState.f69733a;
        Set<b> set = this.f69729n;
        b bVar = b.SET_ANIMATION;
        if (!set.contains(bVar) && !TextUtils.isEmpty(this.f69724i)) {
            p0(this.f69724i);
        }
        this.f69725j = savedState.f69734b;
        if (!this.f69729n.contains(bVar) && (i10 = this.f69725j) != 0) {
            n0(i10);
        }
        if (!this.f69729n.contains(b.SET_PROGRESS)) {
            Y0(savedState.f69735c, false);
        }
        if (!this.f69729n.contains(b.PLAY_OPTION) && savedState.f69736d) {
            c0();
        }
        if (!this.f69729n.contains(b.SET_IMAGE_ASSETS)) {
            I0(savedState.f69737e);
        }
        if (!this.f69729n.contains(b.SET_REPEAT_MODE)) {
            b1(savedState.f69738f);
        }
        if (this.f69729n.contains(b.SET_REPEAT_COUNT)) {
            return;
        }
        a1(savedState.f69739g);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f69733a = this.f69724i;
        savedState.f69734b = this.f69725j;
        savedState.f69735c = this.f69723h.e0();
        savedState.f69736d = this.f69723h.p0();
        savedState.f69737e = this.f69723h.Y();
        savedState.f69738f = this.f69723h.h0();
        savedState.f69739g = this.f69723h.g0();
        return savedState;
    }

    public void p0(String str) {
        this.f69724i = str;
        this.f69725j = 0;
        z0(D(str));
    }

    @Deprecated
    public void q0(String str) {
        r0(str, null);
    }

    public void r(Animator.AnimatorListener animatorListener) {
        this.f69723h.u(animatorListener);
    }

    public void r0(String str, @androidx.annotation.q0 String str2) {
        o0(new ByteArrayInputStream(str.getBytes()), str2);
    }

    @androidx.annotation.x0(api = 19)
    public void s(Animator.AnimatorPauseListener animatorPauseListener) {
        this.f69723h.v(animatorPauseListener);
    }

    public void s0(String str) {
        z0(this.f69728m ? d0.O(getContext(), str) : d0.P(getContext(), str, null));
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        z();
        super.setImageBitmap(bitmap);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        z();
        super.setImageDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i10) {
        z();
        super.setImageResource(i10);
    }

    public void t0(String str, @androidx.annotation.q0 String str2) {
        z0(d0.P(getContext(), str, str2));
    }

    public void u(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f69723h.w(animatorUpdateListener);
    }

    public void u0(boolean z10) {
        this.f69723h.G0(z10);
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable drawable) {
        w0 w0Var;
        if (!this.f69726k && drawable == (w0Var = this.f69723h) && w0Var.o0()) {
            b0();
        } else if (!this.f69726k && (drawable instanceof w0)) {
            w0 w0Var2 = (w0) drawable;
            if (w0Var2.o0()) {
                w0Var2.u0();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    public boolean v(@androidx.annotation.o0 a1 a1Var) {
        k kVar = this.f69732q;
        if (kVar != null) {
            a1Var.a(kVar);
        }
        return this.f69730o.add(a1Var);
    }

    public void v0(com.airbnb.lottie.a aVar) {
        this.f69723h.H0(aVar);
    }

    public <T> void w(com.airbnb.lottie.model.e eVar, T t10, com.airbnb.lottie.value.j<T> jVar) {
        this.f69723h.x(eVar, t10, jVar);
    }

    public void w0(boolean z10) {
        this.f69728m = z10;
    }

    public <T> void x(com.airbnb.lottie.model.e eVar, T t10, com.airbnb.lottie.value.l<T> lVar) {
        this.f69723h.x(eVar, t10, new a(lVar));
    }

    public void x0(boolean z10) {
        this.f69723h.I0(z10);
    }

    @androidx.annotation.l0
    public void y() {
        this.f69729n.add(b.PLAY_OPTION);
        this.f69723h.B();
    }

    public void y0(@androidx.annotation.o0 k kVar) {
        if (f.f70263a) {
            Objects.toString(kVar);
        }
        this.f69723h.setCallback(this);
        this.f69732q = kVar;
        this.f69726k = true;
        boolean zJ0 = this.f69723h.J0(kVar);
        this.f69726k = false;
        if (getDrawable() != this.f69723h || zJ0) {
            if (!zJ0) {
                J0();
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator<a1> it = this.f69730o.iterator();
            while (it.hasNext()) {
                it.next().a(kVar);
            }
        }
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f69719d = new d(this);
        this.f69720e = new c(this);
        this.f69722g = 0;
        this.f69723h = new w0();
        this.f69726k = false;
        this.f69727l = false;
        this.f69728m = true;
        this.f69729n = new HashSet();
        this.f69730o = new HashSet();
        X(attributeSet, i1.a.f70290a);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f69719d = new d(this);
        this.f69720e = new c(this);
        this.f69722g = 0;
        this.f69723h = new w0();
        this.f69726k = false;
        this.f69727l = false;
        this.f69728m = true;
        this.f69729n = new HashSet();
        this.f69730o = new HashSet();
        X(attributeSet, i10);
    }
}
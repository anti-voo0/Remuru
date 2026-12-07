package com.google.android.material.slider;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.SeekBar;
import androidx.annotation.g0;
import androidx.annotation.n;
import androidx.annotation.o0;
import androidx.annotation.q;
import androidx.annotation.q0;
import androidx.annotation.r;
import androidx.annotation.u0;
import androidx.annotation.v;
import com.google.android.material.internal.c0;
import java.util.ArrayList;
import java.util.List;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
public class RangeSlider extends BaseSlider<RangeSlider, b, c> {

    /* JADX INFO: renamed from: s4, reason: collision with root package name */
    private float f80867s4;

    /* JADX INFO: renamed from: t4, reason: collision with root package name */
    private int f80868t4;

    static class RangeSliderState extends AbsSavedState {
        public static final Parcelable.Creator<RangeSliderState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private float f80869a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f80870b;

        class a implements Parcelable.Creator<RangeSliderState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public RangeSliderState createFromParcel(Parcel parcel) {
                return new RangeSliderState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public RangeSliderState[] newArray(int i10) {
                return new RangeSliderState[i10];
            }
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeFloat(this.f80869a);
            parcel.writeInt(this.f80870b);
        }

        RangeSliderState(Parcelable parcelable) {
            super(parcelable);
        }

        private RangeSliderState(Parcel parcel) {
            super(parcel.readParcelable(RangeSliderState.class.getClassLoader()));
            this.f80869a = parcel.readFloat();
            this.f80870b = parcel.readInt();
        }
    }

    public interface b extends com.google.android.material.slider.a<RangeSlider> {
        @Override // com.google.android.material.slider.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        void a(@o0 RangeSlider rangeSlider, float f10, boolean z10);
    }

    public interface c extends com.google.android.material.slider.b<RangeSlider> {
        @Override // com.google.android.material.slider.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        void b(@o0 RangeSlider rangeSlider);

        @Override // com.google.android.material.slider.b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        void a(@o0 RangeSlider rangeSlider);
    }

    public RangeSlider(@o0 Context context) {
        this(context, null);
    }

    private static List<Float> D3(TypedArray typedArray) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < typedArray.length(); i10++) {
            arrayList.add(Float.valueOf(typedArray.getFloat(i10, -1.0f)));
        }
        return arrayList;
    }

    @Override // com.google.android.material.slider.BaseSlider
    @u0
    public /* bridge */ /* synthetic */ int A0() {
        return super.A0();
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void A2(@o0 ColorStateList colorStateList) {
        super.A2(colorStateList);
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void B() {
        super.B();
    }

    @Override // com.google.android.material.slider.BaseSlider
    @o0
    public /* bridge */ /* synthetic */ ColorStateList B0() {
        return super.B0();
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void B2(@u0 int i10) {
        super.B2(i10);
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void C() {
        super.C();
    }

    @Override // com.google.android.material.slider.BaseSlider
    @u0
    public /* bridge */ /* synthetic */ int C0() {
        return super.C0();
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void C2(@u0 @g0(from = 0) int i10) {
        super.C2(i10);
    }

    @Override // com.google.android.material.slider.BaseSlider
    @o0
    public /* bridge */ /* synthetic */ ColorStateList D0() {
        return super.D0();
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void D2(@q0 ColorStateList colorStateList) {
        super.D2(colorStateList);
    }

    @Override // com.google.android.material.slider.BaseSlider
    @o0
    public /* bridge */ /* synthetic */ ColorStateList E0() {
        return super.E0();
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void E2(@v int i10) {
        super.E2(i10);
    }

    public void E3(@r float f10) {
        this.f80867s4 = f10;
        this.f80868t4 = 0;
        c2(0);
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ int F0() {
        return super.F0();
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void F2(@q0 Drawable drawable) {
        super.F2(drawable);
    }

    public void F3(float f10) {
        this.f80867s4 = f10;
        this.f80868t4 = 1;
        c2(1);
    }

    @Override // com.google.android.material.slider.BaseSlider
    @o0
    public /* bridge */ /* synthetic */ ColorStateList G0() {
        return super.G0();
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void G2(@v int i10) {
        super.G2(i10);
    }

    @Override // com.google.android.material.slider.BaseSlider
    @u0
    public /* bridge */ /* synthetic */ int H0() {
        return super.H0();
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void H2(@q0 Drawable drawable) {
        super.H2(drawable);
    }

    @Override // com.google.android.material.slider.BaseSlider
    @u0
    public /* bridge */ /* synthetic */ int I0() {
        return super.I0();
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void I2(@q0 ColorStateList colorStateList) {
        super.I2(colorStateList);
    }

    @Override // com.google.android.material.slider.BaseSlider
    @q0
    public /* bridge */ /* synthetic */ ColorStateList J0() {
        return super.J0();
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void J1(@o0 com.google.android.material.slider.a aVar) {
        super.J1(aVar);
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void J2(@v int i10) {
        super.J2(i10);
    }

    @Override // com.google.android.material.slider.BaseSlider
    @q0
    public /* bridge */ /* synthetic */ Drawable K0() {
        return super.K0();
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void K1(@o0 com.google.android.material.slider.b bVar) {
        super.K1(bVar);
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void K2(@q0 Drawable drawable) {
        super.K2(drawable);
    }

    @Override // com.google.android.material.slider.BaseSlider
    @q0
    public /* bridge */ /* synthetic */ Drawable L0() {
        return super.L0();
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void L2(@v int i10) {
        super.L2(i10);
    }

    @Override // com.google.android.material.slider.BaseSlider
    @q0
    public /* bridge */ /* synthetic */ ColorStateList M0() {
        return super.M0();
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void M2(@q0 Drawable drawable) {
        super.M2(drawable);
    }

    @Override // com.google.android.material.slider.BaseSlider
    @q0
    public /* bridge */ /* synthetic */ Drawable N0() {
        return super.N0();
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void N1() {
        super.N1();
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void N2(@u0 int i10) {
        super.N2(i10);
    }

    @Override // com.google.android.material.slider.BaseSlider
    @q0
    public /* bridge */ /* synthetic */ Drawable O0() {
        return super.O0();
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void O2(@o0 ColorStateList colorStateList) {
        super.O2(colorStateList);
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ int P0() {
        return super.P0();
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void P1(boolean z10) {
        super.P1(z10);
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void P2(@u0 int i10) {
        super.P2(i10);
    }

    @Override // com.google.android.material.slider.BaseSlider
    @o0
    public /* bridge */ /* synthetic */ ColorStateList Q0() {
        return super.Q0();
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void Q1(int i10) {
        super.Q1(i10);
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void Q2(@u0 int i10) {
        super.Q2(i10);
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ int R0() {
        return super.R0();
    }

    @Override // com.google.android.material.slider.BaseSlider
    public void R1(@v int i10) {
        super.R1(i10);
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void R2(@o0 ColorStateList colorStateList) {
        super.R2(colorStateList);
    }

    @Override // com.google.android.material.slider.BaseSlider
    @u0
    public /* bridge */ /* synthetic */ int S0() {
        return super.S0();
    }

    @Override // com.google.android.material.slider.BaseSlider
    public void S1(@o0 Drawable drawable) {
        super.S1(drawable);
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ int T0() {
        return super.T0();
    }

    @Override // com.google.android.material.slider.BaseSlider
    public void T1(@o0 @v int... iArr) {
        super.T1(iArr);
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void T2(float f10) {
        super.T2(f10);
    }

    @Override // com.google.android.material.slider.BaseSlider
    @o0
    public /* bridge */ /* synthetic */ ColorStateList U0() {
        return super.U0();
    }

    @Override // com.google.android.material.slider.BaseSlider
    public void U1(@o0 Drawable... drawableArr) {
        super.U1(drawableArr);
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void U2(float f10) {
        super.U2(f10);
    }

    @Override // com.google.android.material.slider.BaseSlider
    @u0
    public /* bridge */ /* synthetic */ int V0() {
        return super.V0();
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void V1(int i10) {
        super.V1(i10);
    }

    @Override // com.google.android.material.slider.BaseSlider
    public void V2(@o0 List<Float> list) {
        super.V2(list);
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ float W0() {
        return super.W0();
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void W1(@u0 @g0(from = 0) int i10) {
        super.W1(i10);
    }

    @Override // com.google.android.material.slider.BaseSlider
    public void W2(@o0 Float... fArr) {
        super.W2(fArr);
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void X1(@q int i10) {
        super.X1(i10);
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void Y1(@o0 ColorStateList colorStateList) {
        super.Y1(colorStateList);
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ float Z0() {
        return super.Z0();
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void Z1(int i10) {
        super.Z1(i10);
    }

    @Override // com.google.android.material.slider.BaseSlider
    @o0
    public List<Float> a1() {
        return super.a1();
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void a2(@q0 i iVar) {
        super.a2(iVar);
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ int b0() {
        return super.b0();
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void b2(int i10) {
        super.b2(i10);
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ boolean c1() {
        return super.c1();
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void d2(float f10) {
        super.d2(f10);
    }

    @Override // com.google.android.material.slider.BaseSlider, android.view.View
    public /* bridge */ /* synthetic */ boolean dispatchHoverEvent(@o0 MotionEvent motionEvent) {
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // com.google.android.material.slider.BaseSlider, android.view.View
    public /* bridge */ /* synthetic */ boolean dispatchKeyEvent(@o0 KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void e2(float f10) {
        super.e2(f10);
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void f2(@q int i10) {
        super.f2(i10);
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ boolean g1() {
        return super.g1();
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void g2(@u0 @g0(from = 0) int i10) {
        super.g2(i10);
    }

    @Override // com.google.android.material.slider.BaseSlider, android.view.View
    @o0
    public CharSequence getAccessibilityClassName() {
        return SeekBar.class.getName();
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ int h0() {
        return super.h0();
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void h2(@q int i10) {
        super.h2(i10);
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void i2(@u0 @g0(from = 0) int i10) {
        super.i2(i10);
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void j2(@q int i10) {
        super.j2(i10);
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ int l0() {
        return super.l0();
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void l2(@q0 ColorStateList colorStateList) {
        super.l2(colorStateList);
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void m(@o0 com.google.android.material.slider.a aVar) {
        super.m(aVar);
    }

    @Override // com.google.android.material.slider.BaseSlider
    @u0
    public /* bridge */ /* synthetic */ int m0() {
        return super.m0();
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void m2(@n int i10) {
        super.m2(i10);
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void n(@o0 com.google.android.material.slider.b bVar) {
        super.n(bVar);
    }

    @Override // com.google.android.material.slider.BaseSlider
    @o0
    public /* bridge */ /* synthetic */ ColorStateList n0() {
        return super.n0();
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void n2(float f10) {
        super.n2(f10);
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ int o0() {
        return super.o0();
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void o2(@q int i10) {
        super.o2(i10);
    }

    @Override // com.google.android.material.slider.BaseSlider, android.view.View
    public /* bridge */ /* synthetic */ void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
    }

    @Override // com.google.android.material.slider.BaseSlider, android.view.View, android.view.KeyEvent.Callback
    public /* bridge */ /* synthetic */ boolean onKeyDown(int i10, @o0 KeyEvent keyEvent) {
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // com.google.android.material.slider.BaseSlider, android.view.View, android.view.KeyEvent.Callback
    public /* bridge */ /* synthetic */ boolean onKeyUp(int i10, @o0 KeyEvent keyEvent) {
        return super.onKeyUp(i10, keyEvent);
    }

    @Override // com.google.android.material.slider.BaseSlider, android.view.View
    protected void onRestoreInstanceState(@q0 Parcelable parcelable) {
        RangeSliderState rangeSliderState = (RangeSliderState) parcelable;
        super.onRestoreInstanceState(rangeSliderState.getSuperState());
        this.f80867s4 = rangeSliderState.f80869a;
        int i10 = rangeSliderState.f80870b;
        this.f80868t4 = i10;
        c2(i10);
    }

    @Override // com.google.android.material.slider.BaseSlider, android.view.View
    @o0
    public Parcelable onSaveInstanceState() {
        RangeSliderState rangeSliderState = new RangeSliderState(super.onSaveInstanceState());
        rangeSliderState.f80869a = this.f80867s4;
        rangeSliderState.f80870b = this.f80868t4;
        return rangeSliderState;
    }

    @Override // com.google.android.material.slider.BaseSlider, android.view.View
    public /* bridge */ /* synthetic */ boolean onTouchEvent(@o0 MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.google.android.material.slider.BaseSlider, android.view.View
    public /* bridge */ /* synthetic */ void onVisibilityAggregated(boolean z10) {
        super.onVisibilityAggregated(z10);
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void p2(@o0 ColorStateList colorStateList) {
        super.p2(colorStateList);
    }

    @Override // com.google.android.material.slider.BaseSlider
    public float q0() {
        return this.f80867s4;
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void q2(@u0 int i10) {
        super.q2(i10);
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ float r0() {
        return super.r0();
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void r2(@u0 @g0(from = 0) int i10) {
        super.r2(i10);
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ float s0() {
        return super.s0();
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void s2(@q int i10) {
        super.s2(i10);
    }

    @Override // com.google.android.material.slider.BaseSlider, android.view.View
    public /* bridge */ /* synthetic */ void setEnabled(boolean z10) {
        super.setEnabled(z10);
    }

    @Override // com.google.android.material.slider.BaseSlider
    @u0
    public /* bridge */ /* synthetic */ int t0() {
        return super.t0();
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ boolean t1() {
        return super.t1();
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void t2(@u0 @g0(from = 0) int i10) {
        super.t2(i10);
    }

    @Override // com.google.android.material.slider.BaseSlider
    @u0
    public /* bridge */ /* synthetic */ int u0() {
        return super.u0();
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ boolean u1() {
        return super.u1();
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void u2(@o0 ColorStateList colorStateList) {
        super.u2(colorStateList);
    }

    @Override // com.google.android.material.slider.BaseSlider
    @q0
    public /* bridge */ /* synthetic */ ColorStateList v0() {
        return super.v0();
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void v2(@u0 @g0(from = 0) int i10) {
        super.v2(i10);
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ float w0() {
        return super.w0();
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void w2(@o0 ColorStateList colorStateList) {
        super.w2(colorStateList);
    }

    @Override // com.google.android.material.slider.BaseSlider
    @o0
    public /* bridge */ /* synthetic */ ColorStateList x0() {
        return super.x0();
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void x2(@o0 ColorStateList colorStateList) {
        super.x2(colorStateList);
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ int y0() {
        return super.y0();
    }

    @Override // com.google.android.material.slider.BaseSlider
    public /* bridge */ /* synthetic */ void y2(int i10) {
        super.y2(i10);
    }

    @Override // com.google.android.material.slider.BaseSlider
    @u0
    public /* bridge */ /* synthetic */ int z0() {
        return super.z0();
    }

    @Override // com.google.android.material.slider.BaseSlider
    @Deprecated
    public /* bridge */ /* synthetic */ void z2(boolean z10) {
        super.z2(z10);
    }

    public RangeSlider(@o0 Context context, @q0 AttributeSet attributeSet) {
        this(context, attributeSet, a.c.Rb);
    }

    public RangeSlider(@o0 Context context, @q0 AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        TypedArray typedArrayK = c0.k(context, attributeSet, a.o.f106702ya, i10, BaseSlider.f80783d4, new int[0]);
        if (typedArrayK.hasValue(a.o.Aa)) {
            V2(D3(typedArrayK.getResources().obtainTypedArray(typedArrayK.getResourceId(a.o.Aa, 0))));
        }
        this.f80867s4 = typedArrayK.getDimension(a.o.f106716za, 0.0f);
        typedArrayK.recycle();
    }
}
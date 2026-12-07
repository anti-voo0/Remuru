package com.google.android.material.carousel;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.c1;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.camera.camera2.internal.i1;
import androidx.core.util.t;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.s;
import com.google.android.material.carousel.g;
import com.google.android.material.carousel.k;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import k5.a;
import m3.a;

/* JADX INFO: loaded from: classes4.dex */
public class CarouselLayoutManager extends RecyclerView.LayoutManager implements com.google.android.material.carousel.b, RecyclerView.z.b {
    private static final String H = "CarouselLayoutManager";
    public static final int I = 0;
    public static final int J = 1;
    public static final int K = 0;
    public static final int L = 1;
    private int A;

    @q0
    private Map<Integer, k> B;
    private com.google.android.material.carousel.e C;
    private final View.OnLayoutChangeListener D;
    private int E;
    private int F;
    private int G;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @m1
    int f78430s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @m1
    int f78431t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @m1
    int f78432u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f78433v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final c f78434w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @o0
    private g f78435x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @q0
    private l f78436y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @q0
    private k f78437z;

    class a extends s {
        a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.z
        @q0
        public PointF a(int i10) {
            return CarouselLayoutManager.this.c(i10);
        }

        @Override // androidx.recyclerview.widget.s
        public int u(View view, int i10) {
            if (CarouselLayoutManager.this.f78436y == null || !CarouselLayoutManager.this.i()) {
                return 0;
            }
            CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
            return carouselLayoutManager.E2(carouselLayoutManager.w0(view));
        }

        @Override // androidx.recyclerview.widget.s
        public int v(View view, int i10) {
            if (CarouselLayoutManager.this.f78436y == null || CarouselLayoutManager.this.i()) {
                return 0;
            }
            CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
            return carouselLayoutManager.E2(carouselLayoutManager.w0(view));
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final View f78439a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final float f78440b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final float f78441c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final d f78442d;

        b(View view, float f10, float f11, d dVar) {
            this.f78439a = view;
            this.f78440b = f10;
            this.f78441c = f11;
            this.f78442d = dVar;
        }
    }

    private static class c extends RecyclerView.o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Paint f78443a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<k.c> f78444b;

        c() {
            Paint paint = new Paint();
            this.f78443a = paint;
            this.f78444b = Collections.unmodifiableList(new ArrayList());
            paint.setStrokeWidth(5.0f);
            paint.setColor(-65281);
        }

        void f(List<k.c> list) {
            this.f78444b = Collections.unmodifiableList(list);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.o
        public void onDrawOver(@o0 Canvas canvas, @o0 RecyclerView recyclerView, @o0 RecyclerView.a0 a0Var) {
            super.onDrawOver(canvas, recyclerView, a0Var);
            this.f78443a.setStrokeWidth(recyclerView.getResources().getDimension(a.f.G1));
            for (k.c cVar : this.f78444b) {
                this.f78443a.setColor(androidx.core.graphics.h.j(-65281, -16776961, cVar.f78504c));
                if (((CarouselLayoutManager) recyclerView.M0()).i()) {
                    canvas.drawLine(cVar.f78503b, CarouselLayoutManager.r2((CarouselLayoutManager) recyclerView.M0()), cVar.f78503b, CarouselLayoutManager.s2((CarouselLayoutManager) recyclerView.M0()), this.f78443a);
                } else {
                    canvas.drawLine(CarouselLayoutManager.t2((CarouselLayoutManager) recyclerView.M0()), cVar.f78503b, CarouselLayoutManager.u2((CarouselLayoutManager) recyclerView.M0()), cVar.f78503b, this.f78443a);
                }
            }
        }
    }

    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final k.c f78445a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final k.c f78446b;

        d(k.c cVar, k.c cVar2) {
            t.a(cVar.f78502a <= cVar2.f78502a);
            this.f78445a = cVar;
            this.f78446b = cVar2;
        }
    }

    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final int f78447a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f78448b = 1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int f78449c = Integer.MIN_VALUE;

        private e() {
        }
    }

    public CarouselLayoutManager() {
        this(new p(), 0);
    }

    private void A2(RecyclerView.v vVar, int i10) {
        float fC2 = C2(i10);
        while (i10 >= 0) {
            float fW2 = w2(fC2, this.f78437z.g() / 2.0f);
            d dVarD3 = d3(this.f78437z.h(), fW2, false);
            float fB2 = B2(fW2, dVarD3);
            if (g3(fB2, dVarD3)) {
                return;
            }
            fC2 = x2(fC2, this.f78437z.g());
            if (!f3(fB2, dVarD3)) {
                View viewP = vVar.p(i10);
                v2(viewP, 0, new b(viewP, fW2, fB2, dVarD3));
            }
            i10--;
        }
    }

    private float B2(float f10, d dVar) {
        k.c cVar = dVar.f78445a;
        float f11 = cVar.f78503b;
        k.c cVar2 = dVar.f78446b;
        float fB = com.google.android.material.animation.c.b(f11, cVar2.f78503b, cVar.f78502a, cVar2.f78502a, f10);
        if (dVar.f78446b != this.f78437z.d() && dVar.f78445a != this.f78437z.k()) {
            return fB;
        }
        k.c cVar3 = dVar.f78446b;
        return androidx.appcompat.graphics.drawable.d.a(1.0f, cVar3.f78504c, f10 - cVar3.f78502a, fB);
    }

    private float C2(int i10) {
        return w2(this.C.l() - this.f78430s, this.f78437z.g() * i10);
    }

    private int D2(RecyclerView.a0 a0Var, l lVar) {
        boolean zE3 = e3();
        k kVarL = zE3 ? lVar.l() : lVar.h();
        k.c cVarB = zE3 ? kVarL.b() : kVarL.i();
        int iD = (int) ((((zE3 ? -1 : 1) * cVarB.f78505d) / 2.0f) + ((((a0Var.d() - 1) * kVarL.g()) * (zE3 ? -1.0f : 1.0f)) - (cVarB.f78502a - this.C.l())));
        return zE3 ? Math.min(0, iD) : Math.max(0, iD);
    }

    private static int F2(int i10, int i11, int i12, int i13) {
        int i14 = i11 + i10;
        return i14 < i12 ? i12 - i11 : i14 > i13 ? i13 - i11 : i10;
    }

    private int G2(@o0 l lVar) {
        boolean zE3 = e3();
        k kVarH = zE3 ? lVar.h() : lVar.l();
        return (int) (this.C.l() - x2((zE3 ? kVarH.i() : kVarH.b()).f78502a, kVarH.g() / 2.0f));
    }

    private int H2(int i10) {
        int iU2 = U2();
        if (i10 == 1) {
            return -1;
        }
        if (i10 == 2) {
            return 1;
        }
        if (i10 == 17) {
            if (iU2 == 0) {
                return e3() ? 1 : -1;
            }
            return Integer.MIN_VALUE;
        }
        if (i10 == 33) {
            return iU2 == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i10 != 66) {
            return (i10 == 130 && iU2 == 1) ? 1 : Integer.MIN_VALUE;
        }
        if (iU2 == 0) {
            return e3() ? -1 : 1;
        }
        return Integer.MIN_VALUE;
    }

    private void I2(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        n3(vVar);
        if (V() == 0) {
            A2(vVar, this.A - 1);
            z2(vVar, a0Var, this.A);
        } else {
            int iW0 = w0(U(0));
            int iW02 = w0(U(V() - 1));
            A2(vVar, iW0 - 1);
            z2(vVar, a0Var, iW02 + 1);
        }
        y3();
    }

    private View J2() {
        return U(e3() ? 0 : V() - 1);
    }

    private View K2() {
        return U(e3() ? V() - 1 : 0);
    }

    private int L2() {
        return i() ? d() : b();
    }

    private float M2(View view) {
        super.c0(view, new Rect());
        return i() ? r0.centerX() : r0.centerY();
    }

    private int N2() {
        int i10;
        int i11;
        if (V() <= 0) {
            return 0;
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) U(0).getLayoutParams();
        if (this.C.f78471a == 0) {
            i10 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
            i11 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        } else {
            i10 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
            i11 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        }
        return i10 + i11;
    }

    private k O2(l lVar) {
        return e3() ? lVar.h() : lVar.l();
    }

    private k P2(int i10) {
        k kVar;
        Map<Integer, k> map = this.B;
        return (map == null || (kVar = map.get(Integer.valueOf(o1.a.e(i10, 0, Math.max(0, a() + (-1)))))) == null) ? this.f78436y.g() : kVar;
    }

    private int Q2() {
        if (Z()) {
            return 0;
        }
        return U2() == 1 ? v0() : s0();
    }

    private float R2(float f10, d dVar) {
        k.c cVar = dVar.f78445a;
        float f11 = cVar.f78505d;
        k.c cVar2 = dVar.f78446b;
        return com.google.android.material.animation.c.b(f11, cVar2.f78505d, cVar.f78503b, cVar2.f78503b, f10);
    }

    private int V2() {
        return this.C.h();
    }

    private int W2() {
        return this.C.j();
    }

    private int X2() {
        return this.C.k();
    }

    private int Y2() {
        return this.C.l();
    }

    private int Z2() {
        return this.C.m();
    }

    private int a3() {
        if (Z()) {
            return 0;
        }
        return U2() == 1 ? q0() : t0();
    }

    private int b3(int i10, k kVar) {
        if (e3()) {
            return (int) (((L2() - kVar.i().f78502a) - (i10 * kVar.g())) - (kVar.g() / 2.0f));
        }
        return (int) ((kVar.g() / 2.0f) + ((i10 * kVar.g()) - kVar.b().f78502a));
    }

    private int c3(int i10, @o0 k kVar) {
        int i11 = Integer.MAX_VALUE;
        for (k.c cVar : kVar.f()) {
            float fG = (kVar.g() / 2.0f) + (i10 * kVar.g());
            int iL2 = (e3() ? (int) ((L2() - cVar.f78502a) - fG) : (int) (fG - cVar.f78502a)) - this.f78430s;
            if (Math.abs(i11) > Math.abs(iL2)) {
                i11 = iL2;
            }
        }
        return i11;
    }

    private static d d3(List<k.c> list, float f10, boolean z10) {
        float f11 = Float.MAX_VALUE;
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        float f12 = -3.4028235E38f;
        float f13 = Float.MAX_VALUE;
        float f14 = Float.MAX_VALUE;
        for (int i14 = 0; i14 < list.size(); i14++) {
            k.c cVar = list.get(i14);
            float f15 = z10 ? cVar.f78503b : cVar.f78502a;
            float fAbs = Math.abs(f15 - f10);
            if (f15 <= f10 && fAbs <= f11) {
                i10 = i14;
                f11 = fAbs;
            }
            if (f15 > f10 && fAbs <= f13) {
                i12 = i14;
                f13 = fAbs;
            }
            if (f15 <= f14) {
                i11 = i14;
                f14 = f15;
            }
            if (f15 > f12) {
                i13 = i14;
                f12 = f15;
            }
        }
        if (i10 == -1) {
            i10 = i11;
        }
        if (i12 == -1) {
            i12 = i13;
        }
        return new d(list.get(i10), list.get(i12));
    }

    private boolean f3(float f10, d dVar) {
        float fX2 = x2(f10, R2(f10, dVar) / 2.0f);
        return e3() ? fX2 < 0.0f : fX2 > ((float) L2());
    }

    private boolean g3(float f10, d dVar) {
        float fW2 = w2(f10, R2(f10, dVar) / 2.0f);
        return e3() ? fW2 > ((float) L2()) : fW2 < 0.0f;
    }

    private void h3() {
        if (this.f78433v && Log.isLoggable("CarouselLayoutManager", 3)) {
            for (int i10 = 0; i10 < V(); i10++) {
                View viewU = U(i10);
                M2(viewU);
                w0(viewU);
            }
        }
    }

    private b i3(RecyclerView.v vVar, float f10, int i10) {
        View viewP = vVar.p(i10);
        V0(viewP, 0, 0);
        float fW2 = w2(f10, this.f78437z.g() / 2.0f);
        d dVarD3 = d3(this.f78437z.h(), fW2, false);
        return new b(viewP, fW2, B2(fW2, dVarD3), dVarD3);
    }

    private float k3(View view, float f10, float f11, Rect rect) {
        float fW2 = w2(f10, f11);
        d dVarD3 = d3(this.f78437z.h(), fW2, false);
        float fB2 = B2(fW2, dVarD3);
        super.c0(view, rect);
        v3(view, fW2, dVarD3);
        this.C.p(view, rect, f11, fB2);
        return fB2;
    }

    private void l3(RecyclerView.v vVar) {
        View viewP = vVar.p(0);
        V0(viewP, 0, 0);
        k kVarG = this.f78435x.g(this, viewP);
        if (e3()) {
            kVarG = k.p(kVarG, L2());
        }
        this.f78436y = l.f(this, kVarG, N2(), Q2(), a3(), this.f78435x.e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m3() {
        this.f78436y = null;
        R1();
    }

    private void n3(RecyclerView.v vVar) {
        while (V() > 0) {
            View viewU = U(0);
            float fM2 = M2(viewU);
            if (!g3(fM2, d3(this.f78437z.h(), fM2, true))) {
                break;
            } else {
                J1(viewU, vVar);
            }
        }
        while (V() - 1 >= 0) {
            View viewU2 = U(V() - 1);
            float fM22 = M2(viewU2);
            if (!f3(fM22, d3(this.f78437z.h(), fM22, true))) {
                return;
            } else {
                J1(viewU2, vVar);
            }
        }
    }

    private int o3(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (V() != 0 && i10 != 0) {
            if (this.f78436y == null) {
                l3(vVar);
            }
            if (a() > O2(this.f78436y).n()) {
                int iF2 = F2(i10, this.f78430s, this.f78431t, this.f78432u);
                this.f78430s += iF2;
                w3(this.f78436y);
                float fG = this.f78437z.g() / 2.0f;
                float fC2 = C2(w0(U(0)));
                Rect rect = new Rect();
                float f10 = e3() ? this.f78437z.i().f78503b : this.f78437z.b().f78503b;
                float f11 = Float.MAX_VALUE;
                for (int i11 = 0; i11 < V(); i11++) {
                    View viewU = U(i11);
                    float fAbs = Math.abs(f10 - k3(viewU, fC2, fG, rect));
                    if (fAbs < f11) {
                        this.F = w0(viewU);
                        f11 = fAbs;
                    }
                    fC2 = w2(fC2, this.f78437z.g());
                }
                I2(vVar, a0Var);
                return iF2;
            }
        }
        return 0;
    }

    public static /* synthetic */ void p2(final CarouselLayoutManager carouselLayoutManager, View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        carouselLayoutManager.getClass();
        if (i12 - i10 == i16 - i14 && i13 - i11 == i17 - i15) {
            return;
        }
        view.post(new Runnable() { // from class: com.google.android.material.carousel.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f78469a.m3();
            }
        });
    }

    private void p3(RecyclerView recyclerView, int i10) {
        if (i()) {
            recyclerView.scrollBy(i10, 0);
        } else {
            recyclerView.scrollBy(0, i10);
        }
    }

    static int r2(CarouselLayoutManager carouselLayoutManager) {
        return carouselLayoutManager.C.m();
    }

    private void r3(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.o.f106559p1);
            q3(typedArrayObtainStyledAttributes.getInt(a.o.f106574q1, 0));
            u3(typedArrayObtainStyledAttributes.getInt(a.d.f111255b, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    static int s2(CarouselLayoutManager carouselLayoutManager) {
        return carouselLayoutManager.C.h();
    }

    static int t2(CarouselLayoutManager carouselLayoutManager) {
        return carouselLayoutManager.C.j();
    }

    static int u2(CarouselLayoutManager carouselLayoutManager) {
        return carouselLayoutManager.C.k();
    }

    private void v2(View view, int i10, b bVar) {
        float fG = this.f78437z.g() / 2.0f;
        k(view, i10);
        V0(view, 0, 0);
        float f10 = bVar.f78441c;
        this.C.n(view, (int) (f10 - fG), (int) (f10 + fG));
        v3(view, bVar.f78440b, bVar.f78442d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void v3(View view, float f10, d dVar) {
        if (view instanceof m) {
            k.c cVar = dVar.f78445a;
            float f11 = cVar.f78504c;
            k.c cVar2 = dVar.f78446b;
            float fB = com.google.android.material.animation.c.b(f11, cVar2.f78504c, cVar.f78502a, cVar2.f78502a, f10);
            float height = view.getHeight();
            float width = view.getWidth();
            RectF rectFG = this.C.g(height, width, com.google.android.material.animation.c.b(0.0f, height / 2.0f, 0.0f, 1.0f, fB), com.google.android.material.animation.c.b(0.0f, width / 2.0f, 0.0f, 1.0f, fB));
            float fB2 = B2(f10, dVar);
            RectF rectF = new RectF(fB2 - (rectFG.width() / 2.0f), fB2 - (rectFG.height() / 2.0f), (rectFG.width() / 2.0f) + fB2, (rectFG.height() / 2.0f) + fB2);
            RectF rectF2 = new RectF(this.C.j(), this.C.m(), this.C.k(), this.C.h());
            if (this.f78435x.e() == g.a.CONTAINED) {
                this.C.a(rectFG, rectF, rectF2);
            }
            this.C.o(rectFG, rectF, rectF2);
            ((m) view).d(rectFG);
        }
    }

    private float w2(float f10, float f11) {
        return e3() ? f10 - f11 : f10 + f11;
    }

    private void w3(@o0 l lVar) {
        int i10 = this.f78432u;
        int i11 = this.f78431t;
        if (i10 <= i11) {
            this.f78437z = O2(lVar);
        } else {
            this.f78437z = lVar.j(this.f78430s, i11, i10);
        }
        this.f78434w.f(this.f78437z.h());
    }

    private float x2(float f10, float f11) {
        return e3() ? f10 + f11 : f10 - f11;
    }

    private void x3() {
        int iA = a();
        int i10 = this.E;
        if (iA == i10 || this.f78436y == null) {
            return;
        }
        if (this.f78435x.j(this, i10)) {
            m3();
        }
        this.E = iA;
    }

    private void y2(@o0 RecyclerView.v vVar, int i10, int i11) {
        if (i10 < 0 || i10 >= a()) {
            return;
        }
        b bVarI3 = i3(vVar, C2(i10), i10);
        v2(bVarI3.f78439a, i11, bVarI3);
    }

    private void y3() {
        if (!this.f78433v || V() < 1) {
            return;
        }
        int i10 = 0;
        while (i10 < V() - 1) {
            int iW0 = w0(U(i10));
            int i11 = i10 + 1;
            int iW02 = w0(U(i11));
            if (iW0 > iW02) {
                h3();
                StringBuilder sbA = i1.a("Detected invalid child order. Child at index [", i10, "] had adapter position [", iW0, "] and child at index [");
                sbA.append(i11);
                sbA.append("] had adapter position [");
                sbA.append(iW02);
                sbA.append("].");
                throw new IllegalStateException(sbA.toString());
            }
            i10 = i11;
        }
    }

    private void z2(RecyclerView.v vVar, RecyclerView.a0 a0Var, int i10) {
        float fC2 = C2(i10);
        while (i10 < a0Var.d()) {
            float fW2 = w2(fC2, this.f78437z.g() / 2.0f);
            d dVarD3 = d3(this.f78437z.h(), fW2, false);
            float fB2 = B2(fW2, dVarD3);
            if (f3(fB2, dVarD3)) {
                return;
            }
            fC2 = w2(fC2, this.f78437z.g());
            if (!g3(fB2, dVarD3)) {
                View viewP = vVar.p(i10);
                v2(viewP, -1, new b(viewP, fW2, fB2, dVarD3));
            }
            i10++;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int A(@o0 RecyclerView.a0 a0Var) {
        return this.f78432u - this.f78431t;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int B(@o0 RecyclerView.a0 a0Var) {
        if (V() == 0 || this.f78436y == null || a() <= 1) {
            return 0;
        }
        return (int) (j0() * (this.f78436y.g().g() / D(a0Var)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int C(@o0 RecyclerView.a0 a0Var) {
        return this.f78430s;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int D(@o0 RecyclerView.a0 a0Var) {
        return this.f78432u - this.f78431t;
    }

    int E2(int i10) {
        return (int) (this.f78430s - b3(i10, P2(i10)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean J0() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams P() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean Q1(@o0 RecyclerView recyclerView, @o0 View view, @o0 Rect rect, boolean z10, boolean z11) {
        int iC3;
        if (this.f78436y == null || (iC3 = c3(w0(view), P2(w0(view)))) == 0) {
            return false;
        }
        p3(recyclerView, c3(w0(view), this.f78436y.j(this.f78430s + F2(iC3, this.f78430s, this.f78431t, this.f78432u), this.f78431t, this.f78432u)));
        return true;
    }

    int S2(int i10, @o0 k kVar) {
        return b3(i10, kVar) - this.f78430s;
    }

    int T2(int i10, boolean z10) {
        int iS2 = S2(i10, this.f78436y.k(this.f78430s, this.f78431t, this.f78432u, true));
        int iS22 = this.B != null ? S2(i10, P2(i10)) : iS2;
        return (!z10 || Math.abs(iS22) >= Math.abs(iS2)) ? iS2 : iS22;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int U1(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (s()) {
            return o3(i10, vVar, a0Var);
        }
        return 0;
    }

    public int U2() {
        return this.C.f78471a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void V0(@o0 View view, int i10, int i11) {
        if (!(view instanceof m)) {
            throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        Rect rect = new Rect();
        r(view, rect);
        int i12 = rect.left + rect.right + i10;
        int i13 = rect.top + rect.bottom + i11;
        l lVar = this.f78436y;
        float fG = (lVar == null || this.C.f78471a != 0) ? ((ViewGroup.MarginLayoutParams) layoutParams).width : lVar.g().g();
        l lVar2 = this.f78436y;
        view.measure(RecyclerView.LayoutManager.W(D0(), E0(), t0() + s0() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + i12, (int) fG, s()), RecyclerView.LayoutManager.W(j0(), k0(), q0() + v0() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + i13, (int) ((lVar2 == null || this.C.f78471a != 1) ? ((ViewGroup.MarginLayoutParams) layoutParams).height : lVar2.g().g()), t()));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void V1(int i10) {
        this.F = i10;
        if (this.f78436y == null) {
            return;
        }
        this.f78430s = b3(i10, P2(i10));
        this.A = o1.a.e(i10, 0, Math.max(0, a() - 1));
        w3(this.f78436y);
        R1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int W1(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (t()) {
            return o3(i10, vVar, a0Var);
        }
        return 0;
    }

    @Override // com.google.android.material.carousel.b
    public int b() {
        return j0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void b1(RecyclerView recyclerView) {
        this.f78435x.f(recyclerView.getContext());
        m3();
        recyclerView.addOnLayoutChangeListener(this.D);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.z.b
    @q0
    public PointF c(int i10) {
        if (this.f78436y == null) {
            return null;
        }
        int iS2 = S2(i10, P2(i10));
        return i() ? new PointF(iS2, 0.0f) : new PointF(0.0f, iS2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void c0(@o0 View view, @o0 Rect rect) {
        super.c0(view, rect);
        float fCenterY = rect.centerY();
        if (i()) {
            fCenterY = rect.centerX();
        }
        float fR2 = R2(fCenterY, d3(this.f78437z.h(), fCenterY, true));
        float fWidth = i() ? (rect.width() - fR2) / 2.0f : 0.0f;
        float fHeight = i() ? 0.0f : (rect.height() - fR2) / 2.0f;
        rect.set((int) (rect.left + fWidth), (int) (rect.top + fHeight), (int) (rect.right - fWidth), (int) (rect.bottom - fHeight));
    }

    @Override // com.google.android.material.carousel.b
    public int d() {
        return D0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void d1(RecyclerView recyclerView, RecyclerView.v vVar) {
        recyclerView.removeOnLayoutChangeListener(this.D);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @q0
    public View e1(@o0 View view, int i10, @o0 RecyclerView.v vVar, @o0 RecyclerView.a0 a0Var) {
        int iH2;
        if (V() == 0 || (iH2 = H2(i10)) == Integer.MIN_VALUE) {
            return null;
        }
        if (iH2 == -1) {
            if (w0(view) == 0) {
                return null;
            }
            y2(vVar, w0(U(0)) - 1, 0);
            return K2();
        }
        if (w0(view) == a() - 1) {
            return null;
        }
        y2(vVar, w0(U(V() - 1)) + 1, -1);
        return J2();
    }

    boolean e3() {
        return i() && m0() == 1;
    }

    @Override // com.google.android.material.carousel.b
    public int f() {
        return this.G;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void f1(@o0 AccessibilityEvent accessibilityEvent) {
        super.f1(accessibilityEvent);
        if (V() > 0) {
            accessibilityEvent.setFromIndex(w0(U(0)));
            accessibilityEvent.setToIndex(w0(U(V() - 1)));
        }
    }

    @Override // com.google.android.material.carousel.b
    public boolean i() {
        return this.C.f78471a == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void j2(RecyclerView recyclerView, RecyclerView.a0 a0Var, int i10) {
        a aVar = new a(recyclerView.getContext());
        aVar.q(i10);
        k2(aVar);
    }

    public void j3() {
        m3();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void m1(@o0 RecyclerView recyclerView, int i10, int i11) {
        x3();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void n1(@o0 RecyclerView recyclerView) {
        x3();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void p1(@o0 RecyclerView recyclerView, int i10, int i11) {
        x3();
    }

    public void q3(int i10) {
        this.G = i10;
        m3();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean s() {
        return i();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void s1(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (a0Var.d() <= 0 || L2() <= 0.0f) {
            H1(vVar);
            this.A = 0;
            return;
        }
        boolean zE3 = e3();
        l lVar = this.f78436y;
        boolean z10 = lVar == null;
        if (z10 || lVar.g().a() != L2()) {
            l3(vVar);
        }
        int iG2 = G2(this.f78436y);
        int iD2 = D2(a0Var, this.f78436y);
        this.f78431t = zE3 ? iD2 : iG2;
        if (zE3) {
            iD2 = iG2;
        }
        this.f78432u = iD2;
        if (z10) {
            this.f78430s = iG2;
            this.B = this.f78436y.i(a(), this.f78431t, this.f78432u, e3());
            int i10 = this.F;
            if (i10 != -1) {
                this.f78430s = b3(i10, P2(i10));
            }
        }
        int i11 = this.f78430s;
        this.f78430s = i11 + F2(0, i11, this.f78431t, this.f78432u);
        this.A = o1.a.e(this.A, 0, a0Var.d());
        w3(this.f78436y);
        E(vVar);
        I2(vVar, a0Var);
        this.E = a();
    }

    public void s3(@o0 g gVar) {
        this.f78435x = gVar;
        m3();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean t() {
        return !i();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void t1(RecyclerView.a0 a0Var) {
        if (V() == 0) {
            this.A = 0;
        } else {
            this.A = w0(U(0));
        }
        y3();
    }

    @c1({c1.a.LIBRARY_GROUP})
    public void t3(@o0 RecyclerView recyclerView, boolean z10) {
        this.f78433v = z10;
        recyclerView.P1(this.f78434w);
        if (z10) {
            recyclerView.q(this.f78434w);
        }
        recyclerView.f1();
    }

    public void u3(int i10) {
        if (i10 != 0 && i10 != 1) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("invalid orientation:", i10));
        }
        n(null);
        com.google.android.material.carousel.e eVar = this.C;
        if (eVar == null || i10 != eVar.f78471a) {
            this.C = com.google.android.material.carousel.e.c(this, i10);
            m3();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int y(@o0 RecyclerView.a0 a0Var) {
        if (V() == 0 || this.f78436y == null || a() <= 1) {
            return 0;
        }
        return (int) (D0() * (this.f78436y.g().g() / A(a0Var)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int z(@o0 RecyclerView.a0 a0Var) {
        return this.f78430s;
    }

    public CarouselLayoutManager(@o0 g gVar) {
        this(gVar, 0);
    }

    public CarouselLayoutManager(@o0 g gVar, int i10) {
        this.f78433v = false;
        this.f78434w = new c();
        this.A = 0;
        this.D = new View.OnLayoutChangeListener() { // from class: com.google.android.material.carousel.d
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
                CarouselLayoutManager.p2(this.f78470a, view, i11, i12, i13, i14, i15, i16, i17, i18);
            }
        };
        this.F = -1;
        this.G = 0;
        s3(gVar);
        u3(i10);
    }

    @SuppressLint({"UnknownNullness"})
    public CarouselLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f78433v = false;
        this.f78434w = new c();
        this.A = 0;
        this.D = new View.OnLayoutChangeListener() { // from class: com.google.android.material.carousel.d
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i112, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
                CarouselLayoutManager.p2(this.f78470a, view, i112, i12, i13, i14, i15, i16, i17, i18);
            }
        };
        this.F = -1;
        this.G = 0;
        s3(new p());
        r3(context, attributeSet);
    }
}
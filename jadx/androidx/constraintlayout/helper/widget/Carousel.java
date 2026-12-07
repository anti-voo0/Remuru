package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionHelper;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.motion.widget.s;
import androidx.constraintlayout.widget.e;
import androidx.constraintlayout.widget.h;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class Carousel extends MotionHelper {
    private static final boolean I = false;
    private static final String L = "Carousel";
    public static final int M = 1;
    public static final int Q = 2;
    private int A;
    private int B;
    private int C;
    private float D;
    private int E;
    private int F;
    int G;
    Runnable H;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private b f40126o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final ArrayList<View> f40127p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f40128q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f40129r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private MotionLayout f40130s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f40131t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f40132u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f40133v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f40134w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f40135x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f40136y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f40137z;

    class a implements Runnable {

        /* JADX INFO: renamed from: androidx.constraintlayout.helper.widget.Carousel$a$a, reason: collision with other inner class name */
        class RunnableC0317a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ float f40139a;

            RunnableC0317a(float f10) {
                this.f40139a = f10;
            }

            @Override // java.lang.Runnable
            public void run() {
                Carousel.this.f40130s.W1(5, 1.0f, this.f40139a);
            }
        }

        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Carousel.this.f40130s.J1(0.0f);
            Carousel.this.m0();
            Carousel.this.f40126o.a(Carousel.this.f40129r);
            float fL1 = Carousel.this.f40130s.l1();
            if (Carousel.this.C != 2 || fL1 <= Carousel.this.D || Carousel.this.f40129r >= Carousel.this.f40126o.count() - 1) {
                return;
            }
            float f10 = fL1 * Carousel.this.f40137z;
            if (Carousel.this.f40129r != 0 || Carousel.this.f40128q <= Carousel.this.f40129r) {
                if (Carousel.this.f40129r != Carousel.this.f40126o.count() - 1 || Carousel.this.f40128q >= Carousel.this.f40129r) {
                    Carousel.this.f40130s.post(new RunnableC0317a(f10));
                }
            }
        }
    }

    public interface b {
        void a(int i10);

        void b(View view, int i10);

        int count();
    }

    public Carousel(Context context) {
        super(context);
        this.f40126o = null;
        this.f40127p = new ArrayList<>();
        this.f40128q = 0;
        this.f40129r = 0;
        this.f40131t = -1;
        this.f40132u = false;
        this.f40133v = -1;
        this.f40134w = -1;
        this.f40135x = -1;
        this.f40136y = -1;
        this.f40137z = 0.9f;
        this.A = 0;
        this.B = 4;
        this.C = 1;
        this.D = 2.0f;
        this.E = -1;
        this.F = 200;
        this.G = -1;
        this.H = new a();
    }

    public static /* synthetic */ void S(Carousel carousel) {
        carousel.f40130s.R1(carousel.F);
        if (carousel.E < carousel.f40129r) {
            carousel.f40130s.d2(carousel.f40135x, carousel.F);
        } else {
            carousel.f40130s.d2(carousel.f40136y, carousel.F);
        }
    }

    private void b0(boolean z10) {
        ArrayList<s.b> arrayListY0 = this.f40130s.Y0();
        int size = arrayListY0.size();
        int i10 = 0;
        while (i10 < size) {
            s.b bVar = arrayListY0.get(i10);
            i10++;
            bVar.P(z10);
        }
    }

    private boolean c0(int i10, boolean z10) {
        MotionLayout motionLayout;
        s.b bVarI1;
        if (i10 == -1 || (motionLayout = this.f40130s) == null || (bVarI1 = motionLayout.i1(i10)) == null || z10 == bVarI1.K()) {
            return false;
        }
        bVarI1.P(z10);
        return true;
    }

    private void f0(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.c.f41585a);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == h.c.f41646e) {
                    this.f40131t = typedArrayObtainStyledAttributes.getResourceId(index, this.f40131t);
                } else if (index == h.c.f41615c) {
                    this.f40133v = typedArrayObtainStyledAttributes.getResourceId(index, this.f40133v);
                } else if (index == h.c.f41661f) {
                    this.f40134w = typedArrayObtainStyledAttributes.getResourceId(index, this.f40134w);
                } else if (index == h.c.f41630d) {
                    this.B = typedArrayObtainStyledAttributes.getInt(index, this.B);
                } else if (index == h.c.f41706i) {
                    this.f40135x = typedArrayObtainStyledAttributes.getResourceId(index, this.f40135x);
                } else if (index == h.c.f41691h) {
                    this.f40136y = typedArrayObtainStyledAttributes.getResourceId(index, this.f40136y);
                } else if (index == h.c.f41736k) {
                    this.f40137z = typedArrayObtainStyledAttributes.getFloat(index, this.f40137z);
                } else if (index == h.c.f41721j) {
                    this.C = typedArrayObtainStyledAttributes.getInt(index, this.C);
                } else if (index == h.c.f41751l) {
                    this.D = typedArrayObtainStyledAttributes.getFloat(index, this.D);
                } else if (index == h.c.f41676g) {
                    this.f40132u = typedArrayObtainStyledAttributes.getBoolean(index, this.f40132u);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m0() {
        b bVar = this.f40126o;
        if (bVar == null || this.f40130s == null || bVar.count() == 0) {
            return;
        }
        int size = this.f40127p.size();
        for (int i10 = 0; i10 < size; i10++) {
            View view = this.f40127p.get(i10);
            int iCount = (this.f40129r + i10) - this.A;
            if (this.f40132u) {
                if (iCount < 0) {
                    int i11 = this.B;
                    if (i11 != 4) {
                        o0(view, i11);
                    } else {
                        o0(view, 0);
                    }
                    if (iCount % this.f40126o.count() == 0) {
                        this.f40126o.b(view, 0);
                    } else {
                        b bVar2 = this.f40126o;
                        bVar2.b(view, (iCount % this.f40126o.count()) + bVar2.count());
                    }
                } else if (iCount >= this.f40126o.count()) {
                    if (iCount == this.f40126o.count()) {
                        iCount = 0;
                    } else if (iCount > this.f40126o.count()) {
                        iCount %= this.f40126o.count();
                    }
                    int i12 = this.B;
                    if (i12 != 4) {
                        o0(view, i12);
                    } else {
                        o0(view, 0);
                    }
                    this.f40126o.b(view, iCount);
                } else {
                    o0(view, 0);
                    this.f40126o.b(view, iCount);
                }
            } else if (iCount < 0) {
                o0(view, this.B);
            } else if (iCount >= this.f40126o.count()) {
                o0(view, this.B);
            } else {
                o0(view, 0);
                this.f40126o.b(view, iCount);
            }
        }
        int i13 = this.E;
        if (i13 != -1 && i13 != this.f40129r) {
            this.f40130s.post(new Runnable() { // from class: androidx.constraintlayout.helper.widget.a
                @Override // java.lang.Runnable
                public final void run() {
                    Carousel.S(this.f40212a);
                }
            });
        } else if (i13 == this.f40129r) {
            this.E = -1;
        }
        if (this.f40133v == -1 || this.f40134w == -1 || this.f40132u) {
            return;
        }
        int iCount2 = this.f40126o.count();
        if (this.f40129r == 0) {
            c0(this.f40133v, false);
        } else {
            c0(this.f40133v, true);
            this.f40130s.O1(this.f40133v);
        }
        if (this.f40129r == iCount2 - 1) {
            c0(this.f40134w, false);
        } else {
            c0(this.f40134w, true);
            this.f40130s.O1(this.f40134w);
        }
    }

    private boolean n0(int i10, View view, int i11) {
        e.a aVarK0;
        e eVarU0 = this.f40130s.U0(i10);
        if (eVarU0 == null || (aVarK0 = eVarU0.k0(view.getId())) == null) {
            return false;
        }
        aVarK0.f41175c.f41303c = 1;
        view.setVisibility(i11);
        return true;
    }

    private boolean o0(View view, int i10) {
        MotionLayout motionLayout = this.f40130s;
        if (motionLayout == null) {
            return false;
        }
        boolean zN0 = false;
        for (int i11 : motionLayout.V0()) {
            zN0 |= n0(i11, view, i10);
        }
        return zN0;
    }

    public int d0() {
        b bVar = this.f40126o;
        if (bVar != null) {
            return bVar.count();
        }
        return 0;
    }

    public int e0() {
        return this.f40129r;
    }

    public boolean g0() {
        return this.f40132u;
    }

    @Override // androidx.constraintlayout.motion.widget.MotionHelper, androidx.constraintlayout.motion.widget.MotionLayout.k
    public void h(MotionLayout motionLayout, int i10, int i11, float f10) {
        this.G = i10;
    }

    public void h0(int i10) {
        this.f40129r = Math.max(0, Math.min(d0() - 1, i10));
        i0();
    }

    public void i0() {
        int size = this.f40127p.size();
        for (int i10 = 0; i10 < size; i10++) {
            View view = this.f40127p.get(i10);
            if (this.f40126o.count() == 0) {
                o0(view, this.B);
            } else {
                o0(view, 0);
            }
        }
        this.f40130s.z1();
        m0();
    }

    public void j0(b bVar) {
        this.f40126o = bVar;
    }

    @Override // androidx.constraintlayout.motion.widget.MotionHelper, androidx.constraintlayout.motion.widget.MotionLayout.k
    public void k(MotionLayout motionLayout, int i10) {
        int i11 = this.f40129r;
        this.f40128q = i11;
        if (i10 == this.f40136y) {
            this.f40129r = i11 + 1;
        } else if (i10 == this.f40135x) {
            this.f40129r = i11 - 1;
        }
        if (this.f40132u) {
            if (this.f40129r >= this.f40126o.count()) {
                this.f40129r = 0;
            }
            if (this.f40129r < 0) {
                this.f40129r = this.f40126o.count() - 1;
            }
        } else {
            if (this.f40129r >= this.f40126o.count()) {
                this.f40129r = this.f40126o.count() - 1;
            }
            if (this.f40129r < 0) {
                this.f40129r = 0;
            }
        }
        if (this.f40128q != this.f40129r) {
            this.f40130s.post(this.H);
        }
    }

    public void k0(boolean z10) {
        this.f40132u = z10;
    }

    public void l0(int i10, int i11) {
        this.E = Math.max(0, Math.min(d0() - 1, i10));
        int iMax = Math.max(0, i11);
        this.F = iMax;
        this.f40130s.R1(iMax);
        if (i10 < this.f40129r) {
            this.f40130s.d2(this.f40135x, this.F);
        } else {
            this.f40130s.d2(this.f40136y, this.F);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getParent() instanceof MotionLayout) {
            MotionLayout motionLayout = (MotionLayout) getParent();
            this.f40127p.clear();
            for (int i10 = 0; i10 < this.f40886b; i10++) {
                int i11 = this.f40885a[i10];
                View viewE = motionLayout.E(i11);
                if (this.f40131t == i11) {
                    this.A = i10;
                }
                this.f40127p.add(viewE);
            }
            this.f40130s = motionLayout;
            if (this.C == 2) {
                s.b bVarI1 = motionLayout.i1(this.f40134w);
                if (bVarI1 != null) {
                    bVarI1.T(5);
                }
                s.b bVarI12 = this.f40130s.i1(this.f40133v);
                if (bVarI12 != null) {
                    bVarI12.T(5);
                }
            }
            m0();
        }
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f40127p.clear();
    }

    public Carousel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f40126o = null;
        this.f40127p = new ArrayList<>();
        this.f40128q = 0;
        this.f40129r = 0;
        this.f40131t = -1;
        this.f40132u = false;
        this.f40133v = -1;
        this.f40134w = -1;
        this.f40135x = -1;
        this.f40136y = -1;
        this.f40137z = 0.9f;
        this.A = 0;
        this.B = 4;
        this.C = 1;
        this.D = 2.0f;
        this.E = -1;
        this.F = 200;
        this.G = -1;
        this.H = new a();
        f0(context, attributeSet);
    }

    public Carousel(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f40126o = null;
        this.f40127p = new ArrayList<>();
        this.f40128q = 0;
        this.f40129r = 0;
        this.f40131t = -1;
        this.f40132u = false;
        this.f40133v = -1;
        this.f40134w = -1;
        this.f40135x = -1;
        this.f40136y = -1;
        this.f40137z = 0.9f;
        this.A = 0;
        this.B = 4;
        this.C = 1;
        this.D = 2.0f;
        this.E = -1;
        this.F = 200;
        this.G = -1;
        this.H = new a();
        f0(context, attributeSet);
    }
}
package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.h;
import androidx.core.widget.NestedScrollView;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: TouchResponse.java */
/* JADX INFO: loaded from: classes2.dex */
class u {
    private static final boolean H = false;
    private static final int I = 1000;
    private static final float J = 1.0E-7f;
    private static final int M = 0;
    private static final int N = 1;
    private static final int O = 2;
    private static final int P = 3;
    private static final int Q = 4;
    private static final int R = 5;
    private static final int S = 0;
    private static final int T = 1;
    private static final int U = 2;
    private static final int V = 3;
    private static final int W = 4;
    private static final int X = 5;
    private static final int Y = 6;
    static final int Z = 1;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    static final int f40682a0 = 2;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    static final int f40683b0 = 4;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final int f40684c0 = 0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final int f40685d0 = 1;
    private float A;
    private float B;
    private float C;
    private float D;
    private int E;
    private int F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f40686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f40687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f40688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f40689d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f40690e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f40691f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f40692g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f40693h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float f40694i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    float f40695j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f40696k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    boolean f40697l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f40698m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f40699n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f40700o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float[] f40701p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int[] f40702q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f40703r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f40704s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final MotionLayout f40705t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f40706u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f40707v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f40708w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f40709x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f40710y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f40711z;
    private static final String G = "TouchResponse";
    private static final float[][] K = {new float[]{0.5f, 0.0f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}, new float[]{0.5f, 1.0f}, new float[]{0.5f, 0.5f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}};
    private static final float[][] L = {new float[]{0.0f, -1.0f}, new float[]{0.0f, 1.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}};

    /* JADX INFO: compiled from: TouchResponse.java */
    class a implements View.OnTouchListener {
        a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return false;
        }
    }

    /* JADX INFO: compiled from: TouchResponse.java */
    class b implements NestedScrollView.e {
        b() {
        }

        @Override // androidx.core.widget.NestedScrollView.e
        public void a(NestedScrollView nestedScrollView, int i10, int i11, int i12, int i13) {
        }
    }

    u(Context context, MotionLayout motionLayout, XmlPullParser xmlPullParser) {
        this.f40686a = 0;
        this.f40687b = 0;
        this.f40688c = 0;
        this.f40689d = -1;
        this.f40690e = -1;
        this.f40691f = -1;
        this.f40692g = 0.5f;
        this.f40693h = 0.5f;
        this.f40694i = 0.5f;
        this.f40695j = 0.5f;
        this.f40696k = -1;
        this.f40697l = false;
        this.f40698m = 0.0f;
        this.f40699n = 1.0f;
        this.f40700o = false;
        this.f40701p = new float[2];
        this.f40702q = new int[2];
        this.f40706u = 4.0f;
        this.f40707v = 1.2f;
        this.f40708w = true;
        this.f40709x = 1.0f;
        this.f40710y = 0;
        this.f40711z = 10.0f;
        this.A = 10.0f;
        this.B = 1.0f;
        this.C = Float.NaN;
        this.D = Float.NaN;
        this.E = 0;
        this.F = 0;
        this.f40705t = motionLayout;
        c(context, Xml.asAttributeSet(xmlPullParser));
    }

    private void b(TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArray.getIndex(i10);
            if (index == h.c.oe) {
                this.f40689d = typedArray.getResourceId(index, this.f40689d);
            } else if (index == h.c.pe) {
                int i11 = typedArray.getInt(index, this.f40686a);
                this.f40686a = i11;
                float[] fArr = K[i11];
                this.f40693h = fArr[0];
                this.f40692g = fArr[1];
            } else if (index == h.c.Zd) {
                int i12 = typedArray.getInt(index, this.f40687b);
                this.f40687b = i12;
                float[][] fArr2 = L;
                if (i12 < fArr2.length) {
                    float[] fArr3 = fArr2[i12];
                    this.f40698m = fArr3[0];
                    this.f40699n = fArr3[1];
                } else {
                    this.f40699n = Float.NaN;
                    this.f40698m = Float.NaN;
                    this.f40697l = true;
                }
            } else if (index == h.c.ee) {
                this.f40706u = typedArray.getFloat(index, this.f40706u);
            } else if (index == h.c.f41645de) {
                this.f40707v = typedArray.getFloat(index, this.f40707v);
            } else if (index == h.c.fe) {
                this.f40708w = typedArray.getBoolean(index, this.f40708w);
            } else if (index == h.c.ae) {
                this.f40709x = typedArray.getFloat(index, this.f40709x);
            } else if (index == h.c.be) {
                this.f40711z = typedArray.getFloat(index, this.f40711z);
            } else if (index == h.c.qe) {
                this.f40690e = typedArray.getResourceId(index, this.f40690e);
            } else if (index == h.c.he) {
                this.f40688c = typedArray.getInt(index, this.f40688c);
            } else if (index == h.c.ge) {
                this.f40710y = typedArray.getInteger(index, 0);
            } else if (index == h.c.ce) {
                this.f40691f = typedArray.getResourceId(index, 0);
            } else if (index == h.c.ie) {
                this.f40696k = typedArray.getResourceId(index, this.f40696k);
            } else if (index == h.c.ke) {
                this.A = typedArray.getFloat(index, this.A);
            } else if (index == h.c.le) {
                this.B = typedArray.getFloat(index, this.B);
            } else if (index == h.c.me) {
                this.C = typedArray.getFloat(index, this.C);
            } else if (index == h.c.ne) {
                this.D = typedArray.getFloat(index, this.D);
            } else if (index == h.c.je) {
                this.E = typedArray.getInt(index, this.E);
            } else if (index == h.c.Yd) {
                this.F = typedArray.getInt(index, this.F);
            }
        }
    }

    private void c(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.c.Xd);
        b(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
    }

    void A(float f10, float f11) {
        this.f40703r = f10;
        this.f40704s = f11;
    }

    public void B(float f10) {
        this.f40707v = f10;
    }

    public void C(float f10) {
        this.f40706u = f10;
    }

    public void D(boolean z10) {
        if (z10) {
            float[][] fArr = L;
            fArr[4] = fArr[3];
            fArr[5] = fArr[2];
            float[][] fArr2 = K;
            fArr2[5] = fArr2[2];
            fArr2[6] = fArr2[1];
        } else {
            float[][] fArr3 = L;
            fArr3[4] = fArr3[2];
            fArr3[5] = fArr3[3];
            float[][] fArr4 = K;
            fArr4[5] = fArr4[1];
            fArr4[6] = fArr4[2];
        }
        float[] fArr5 = K[this.f40686a];
        this.f40693h = fArr5[0];
        this.f40692g = fArr5[1];
        int i10 = this.f40687b;
        float[][] fArr6 = L;
        if (i10 >= fArr6.length) {
            return;
        }
        float[] fArr7 = fArr6[i10];
        this.f40698m = fArr7[0];
        this.f40699n = fArr7[1];
    }

    public void E(float f10, float f11) {
        this.f40693h = f10;
        this.f40692g = f11;
    }

    public void F(int i10) {
        this.f40688c = i10;
    }

    void G(float f10, float f11) {
        this.f40703r = f10;
        this.f40704s = f11;
        this.f40700o = false;
    }

    void H() {
        View viewFindViewById;
        int i10 = this.f40689d;
        if (i10 != -1) {
            viewFindViewById = this.f40705t.findViewById(i10);
            if (viewFindViewById == null) {
                c.i(this.f40705t.getContext(), this.f40689d);
            }
        } else {
            viewFindViewById = null;
        }
        if (viewFindViewById instanceof NestedScrollView) {
            NestedScrollView nestedScrollView = (NestedScrollView) viewFindViewById;
            nestedScrollView.setOnTouchListener(new a());
            nestedScrollView.d0(new b());
        }
    }

    float a(float f10, float f11) {
        return (f11 * this.f40699n) + (f10 * this.f40698m);
    }

    public int d() {
        return this.f40689d;
    }

    public int e() {
        return this.F;
    }

    public int f() {
        return this.f40710y;
    }

    RectF g(ViewGroup viewGroup, RectF rectF) {
        View viewFindViewById;
        int i10 = this.f40691f;
        if (i10 == -1 || (viewFindViewById = viewGroup.findViewById(i10)) == null) {
            return null;
        }
        rectF.set(viewFindViewById.getLeft(), viewFindViewById.getTop(), viewFindViewById.getRight(), viewFindViewById.getBottom());
        return rectF;
    }

    int h() {
        return this.f40691f;
    }

    float i() {
        return this.f40707v;
    }

    public float j() {
        return this.f40706u;
    }

    boolean k() {
        return this.f40708w;
    }

    float l(float f10, float f11) {
        this.f40705t.T0(this.f40689d, this.f40705t.e1(), this.f40693h, this.f40692g, this.f40701p);
        float f12 = this.f40698m;
        if (f12 != 0.0f) {
            float[] fArr = this.f40701p;
            if (fArr[0] == 0.0f) {
                fArr[0] = 1.0E-7f;
            }
            return (f10 * f12) / fArr[0];
        }
        float[] fArr2 = this.f40701p;
        if (fArr2[1] == 0.0f) {
            fArr2[1] = 1.0E-7f;
        }
        return (f11 * this.f40699n) / fArr2[1];
    }

    public int m() {
        return this.E;
    }

    public float n() {
        return this.A;
    }

    public float o() {
        return this.B;
    }

    public float p() {
        return this.C;
    }

    public float q() {
        return this.D;
    }

    RectF r(ViewGroup viewGroup, RectF rectF) {
        View viewFindViewById;
        int i10 = this.f40690e;
        if (i10 == -1 || (viewFindViewById = viewGroup.findViewById(i10)) == null) {
            return null;
        }
        rectF.set(viewFindViewById.getLeft(), viewFindViewById.getTop(), viewFindViewById.getRight(), viewFindViewById.getBottom());
        return rectF;
    }

    int s() {
        return this.f40690e;
    }

    boolean t() {
        return this.f40700o;
    }

    public String toString() {
        if (Float.isNaN(this.f40698m)) {
            return "rotation";
        }
        return this.f40698m + " , " + this.f40699n;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    void u(MotionEvent motionEvent, MotionLayout.h hVar, int i10, s sVar) {
        char c10;
        int i11;
        char c11;
        float f10;
        char c12;
        if (this.f40697l) {
            v(motionEvent, hVar, i10, sVar);
            return;
        }
        hVar.c(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f40703r = motionEvent.getRawX();
            this.f40704s = motionEvent.getRawY();
            this.f40700o = false;
            return;
        }
        if (action == 1) {
            this.f40700o = false;
            hVar.f(1000);
            float fG = hVar.g();
            float fD = hVar.d();
            float fE1 = this.f40705t.e1();
            int i12 = this.f40689d;
            if (i12 != -1) {
                this.f40705t.T0(i12, fE1, this.f40693h, this.f40692g, this.f40701p);
                c10 = 0;
            } else {
                float fMin = Math.min(this.f40705t.getWidth(), this.f40705t.getHeight());
                float[] fArr = this.f40701p;
                fArr[1] = this.f40699n * fMin;
                c10 = 0;
                fArr[0] = fMin * this.f40698m;
            }
            float f11 = this.f40698m;
            float[] fArr2 = this.f40701p;
            float fAbs = f11 != 0.0f ? fG / fArr2[c10] : fD / fArr2[1];
            float f12 = !Float.isNaN(fAbs) ? (fAbs / 3.0f) + fE1 : fE1;
            if (f12 == 0.0f || f12 == 1.0f || (i11 = this.f40688c) == 3) {
                if (0.0f >= f12 || 1.0f <= f12) {
                    this.f40705t.N1(MotionLayout.l.FINISHED);
                    return;
                }
                return;
            }
            float f13 = ((double) f12) < 0.5d ? 0.0f : 1.0f;
            if (i11 == 6) {
                if (fE1 + fAbs < 0.0f) {
                    fAbs = Math.abs(fAbs);
                }
                f13 = 1.0f;
            }
            if (this.f40688c == 7) {
                if (fE1 + fAbs > 1.0f) {
                    fAbs = -Math.abs(fAbs);
                }
                f13 = 0.0f;
            }
            this.f40705t.W1(this.f40688c, f13, fAbs);
            if (0.0f >= fE1 || 1.0f <= fE1) {
                this.f40705t.N1(MotionLayout.l.FINISHED);
                return;
            }
            return;
        }
        if (action != 2) {
            return;
        }
        float rawY = motionEvent.getRawY() - this.f40704s;
        float rawX = motionEvent.getRawX() - this.f40703r;
        if (Math.abs((this.f40699n * rawY) + (this.f40698m * rawX)) > this.f40711z || this.f40700o) {
            float fE12 = this.f40705t.e1();
            if (!this.f40700o) {
                this.f40700o = true;
                this.f40705t.J1(fE12);
            }
            int i13 = this.f40689d;
            if (i13 != -1) {
                c11 = 1;
                c12 = 0;
                f10 = fE12;
                this.f40705t.T0(i13, f10, this.f40693h, this.f40692g, this.f40701p);
            } else {
                c11 = 1;
                f10 = fE12;
                c12 = 0;
                float fMin2 = Math.min(this.f40705t.getWidth(), this.f40705t.getHeight());
                float[] fArr3 = this.f40701p;
                fArr3[1] = this.f40699n * fMin2;
                fArr3[0] = fMin2 * this.f40698m;
            }
            float f14 = this.f40698m;
            float[] fArr4 = this.f40701p;
            if (Math.abs(((this.f40699n * fArr4[c11]) + (f14 * fArr4[c12])) * this.f40709x) < 0.01d) {
                float[] fArr5 = this.f40701p;
                fArr5[c12] = 0.01f;
                fArr5[c11] = 0.01f;
            }
            float fMax = Math.max(Math.min(f10 + (this.f40698m != 0.0f ? rawX / this.f40701p[c12] : rawY / this.f40701p[c11]), 1.0f), 0.0f);
            if (this.f40688c == 6) {
                fMax = Math.max(fMax, 0.01f);
            }
            if (this.f40688c == 7) {
                fMax = Math.min(fMax, 0.99f);
            }
            float fE13 = this.f40705t.e1();
            if (fMax != fE13) {
                if (fE13 == 0.0f || fE13 == 1.0f) {
                    this.f40705t.M0(fE13 == 0.0f ? c11 : c12);
                }
                this.f40705t.J1(fMax);
                hVar.f(1000);
                this.f40705t.M = this.f40698m != 0.0f ? hVar.g() / this.f40701p[c12] : hVar.d() / this.f40701p[c11];
            } else {
                this.f40705t.M = 0.0f;
            }
            this.f40703r = motionEvent.getRawX();
            this.f40704s = motionEvent.getRawY();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x02b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void v(MotionEvent motionEvent, MotionLayout.h hVar, int i10, s sVar) {
        float right;
        float f10;
        int top;
        int bottom;
        int i11;
        float f11;
        int i12;
        float f12;
        hVar.c(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f40703r = motionEvent.getRawX();
            this.f40704s = motionEvent.getRawY();
            this.f40700o = false;
            return;
        }
        if (action != 1) {
            if (action != 2) {
                return;
            }
            motionEvent.getRawY();
            motionEvent.getRawX();
            float width = this.f40705t.getWidth() / 2.0f;
            float height = this.f40705t.getHeight() / 2.0f;
            int i13 = this.f40696k;
            if (i13 != -1) {
                View viewFindViewById = this.f40705t.findViewById(i13);
                this.f40705t.getLocationOnScreen(this.f40702q);
                height = ((viewFindViewById.getBottom() + viewFindViewById.getTop()) / 2.0f) + this.f40702q[1];
                width = this.f40702q[0] + ((viewFindViewById.getRight() + viewFindViewById.getLeft()) / 2.0f);
            } else {
                int i14 = this.f40689d;
                if (i14 != -1) {
                    if (this.f40705t.findViewById(this.f40705t.c1(i14).k()) != null) {
                        this.f40705t.getLocationOnScreen(this.f40702q);
                        width = this.f40702q[0] + ((r12.getRight() + r12.getLeft()) / 2.0f);
                        height = this.f40702q[1] + ((r12.getBottom() + r12.getTop()) / 2.0f);
                    }
                }
            }
            float rawX = motionEvent.getRawX() - width;
            float rawY = motionEvent.getRawY() - height;
            float fAtan2 = (float) (((Math.atan2(motionEvent.getRawY() - height, motionEvent.getRawX() - width) - Math.atan2(this.f40704s - height, this.f40703r - width)) * 180.0d) / 3.141592653589793d);
            if (fAtan2 > 330.0f) {
                fAtan2 -= 360.0f;
            } else if (fAtan2 < -330.0f) {
                fAtan2 += 360.0f;
            }
            if (Math.abs(fAtan2) > 0.01d || this.f40700o) {
                float fE1 = this.f40705t.e1();
                if (!this.f40700o) {
                    this.f40700o = true;
                    this.f40705t.J1(fE1);
                }
                int i15 = this.f40689d;
                if (i15 != -1) {
                    f12 = fE1;
                    this.f40705t.T0(i15, f12, this.f40693h, this.f40692g, this.f40701p);
                    this.f40701p[1] = (float) Math.toDegrees(r3[1]);
                } else {
                    f12 = fE1;
                    this.f40701p[1] = 360.0f;
                }
                float fMax = Math.max(Math.min(((fAtan2 * this.f40709x) / this.f40701p[1]) + f12, 1.0f), 0.0f);
                float fE12 = this.f40705t.e1();
                if (fMax != fE12) {
                    if (fE12 == 0.0f || fE12 == 1.0f) {
                        this.f40705t.M0(fE12 == 0.0f);
                    }
                    this.f40705t.J1(fMax);
                    hVar.f(1000);
                    float fG = hVar.g();
                    double d10 = hVar.d();
                    double d11 = fG;
                    this.f40705t.M = (float) Math.toDegrees((float) ((Math.sin(Math.atan2(d10, d11) - r4) * Math.hypot(d10, d11)) / Math.hypot(rawX, rawY)));
                } else {
                    this.f40705t.M = 0.0f;
                }
                this.f40703r = motionEvent.getRawX();
                this.f40704s = motionEvent.getRawY();
                return;
            }
            return;
        }
        this.f40700o = false;
        hVar.f(16);
        float fG2 = hVar.g();
        float fD = hVar.d();
        float fE13 = this.f40705t.e1();
        float width2 = this.f40705t.getWidth() / 2.0f;
        float height2 = this.f40705t.getHeight() / 2.0f;
        int i16 = this.f40696k;
        if (i16 == -1) {
            int i17 = this.f40689d;
            if (i17 != -1) {
                View viewFindViewById2 = this.f40705t.findViewById(this.f40705t.c1(i17).k());
                this.f40705t.getLocationOnScreen(this.f40702q);
                right = this.f40702q[0] + ((viewFindViewById2.getRight() + viewFindViewById2.getLeft()) / 2.0f);
                f10 = this.f40702q[1];
                top = viewFindViewById2.getTop();
                bottom = viewFindViewById2.getBottom();
            }
            float rawX2 = motionEvent.getRawX() - width2;
            double degrees = Math.toDegrees(Math.atan2(motionEvent.getRawY() - height2, rawX2));
            i11 = this.f40689d;
            if (i11 == -1) {
                this.f40705t.T0(i11, fE13, this.f40693h, this.f40692g, this.f40701p);
                this.f40701p[1] = (float) Math.toDegrees(r5[1]);
            } else {
                this.f40701p[1] = 360.0f;
            }
            float degrees2 = ((float) (Math.toDegrees(Math.atan2(fD + r2, fG2 + rawX2)) - degrees)) * 62.5f;
            f11 = Float.isNaN(degrees2) ? (((degrees2 * 3.0f) * this.f40709x) / this.f40701p[1]) + fE13 : fE13;
            if (f11 != 0.0f || f11 == 1.0f || (i12 = this.f40688c) == 3) {
                if (0.0f < f11 || 1.0f <= f11) {
                    this.f40705t.N1(MotionLayout.l.FINISHED);
                }
                return;
            }
            float fAbs = (degrees2 * this.f40709x) / this.f40701p[1];
            float f13 = ((double) f11) < 0.5d ? 0.0f : 1.0f;
            if (i12 == 6) {
                if (fE13 + fAbs < 0.0f) {
                    fAbs = Math.abs(fAbs);
                }
                f13 = 1.0f;
            }
            if (this.f40688c == 7) {
                if (fE13 + fAbs > 1.0f) {
                    fAbs = -Math.abs(fAbs);
                }
                f13 = 0.0f;
            }
            this.f40705t.W1(this.f40688c, f13, fAbs * 3.0f);
            if (0.0f >= fE13 || 1.0f <= fE13) {
                this.f40705t.N1(MotionLayout.l.FINISHED);
                return;
            }
            return;
        }
        View viewFindViewById3 = this.f40705t.findViewById(i16);
        this.f40705t.getLocationOnScreen(this.f40702q);
        right = this.f40702q[0] + ((viewFindViewById3.getRight() + viewFindViewById3.getLeft()) / 2.0f);
        f10 = this.f40702q[1];
        top = viewFindViewById3.getTop();
        bottom = viewFindViewById3.getBottom();
        float f14 = right;
        height2 = ((bottom + top) / 2.0f) + f10;
        width2 = f14;
        float rawX22 = motionEvent.getRawX() - width2;
        double degrees3 = Math.toDegrees(Math.atan2(motionEvent.getRawY() - height2, rawX22));
        i11 = this.f40689d;
        if (i11 == -1) {
        }
        float degrees22 = ((float) (Math.toDegrees(Math.atan2(fD + r2, fG2 + rawX22)) - degrees3)) * 62.5f;
        if (Float.isNaN(degrees22)) {
        }
        if (f11 != 0.0f) {
        }
        if (0.0f < f11) {
        }
        this.f40705t.N1(MotionLayout.l.FINISHED);
    }

    void w(float f10, float f11) {
        float fE1 = this.f40705t.e1();
        if (!this.f40700o) {
            this.f40700o = true;
            this.f40705t.J1(fE1);
        }
        this.f40705t.T0(this.f40689d, fE1, this.f40693h, this.f40692g, this.f40701p);
        float f12 = this.f40698m;
        float[] fArr = this.f40701p;
        if (Math.abs((this.f40699n * fArr[1]) + (f12 * fArr[0])) < 0.01d) {
            float[] fArr2 = this.f40701p;
            fArr2[0] = 0.01f;
            fArr2[1] = 0.01f;
        }
        float f13 = this.f40698m;
        float fMax = Math.max(Math.min(fE1 + (f13 != 0.0f ? (f10 * f13) / this.f40701p[0] : (f11 * this.f40699n) / this.f40701p[1]), 1.0f), 0.0f);
        if (fMax != this.f40705t.e1()) {
            this.f40705t.J1(fMax);
        }
    }

    void x(float f10, float f11) {
        int i10;
        this.f40700o = false;
        float fE1 = this.f40705t.e1();
        this.f40705t.T0(this.f40689d, fE1, this.f40693h, this.f40692g, this.f40701p);
        float f12 = this.f40698m;
        float[] fArr = this.f40701p;
        float f13 = f12 != 0.0f ? (f10 * f12) / fArr[0] : (f11 * this.f40699n) / fArr[1];
        if (!Float.isNaN(f13)) {
            fE1 += f13 / 3.0f;
        }
        if (fE1 == 0.0f || fE1 == 1.0f || (i10 = this.f40688c) == 3) {
            return;
        }
        this.f40705t.W1(i10, ((double) fE1) >= 0.5d ? 1.0f : 0.0f, f13);
    }

    public void y(int i10) {
        this.f40689d = i10;
    }

    void z(int i10) {
        this.F = i10;
    }

    u(MotionLayout motionLayout, t tVar) {
        this.f40686a = 0;
        this.f40687b = 0;
        this.f40688c = 0;
        this.f40689d = -1;
        this.f40690e = -1;
        this.f40691f = -1;
        this.f40692g = 0.5f;
        this.f40693h = 0.5f;
        this.f40694i = 0.5f;
        this.f40695j = 0.5f;
        this.f40696k = -1;
        this.f40697l = false;
        this.f40698m = 0.0f;
        this.f40699n = 1.0f;
        this.f40700o = false;
        this.f40701p = new float[2];
        this.f40702q = new int[2];
        this.f40706u = 4.0f;
        this.f40707v = 1.2f;
        this.f40708w = true;
        this.f40709x = 1.0f;
        this.f40710y = 0;
        this.f40711z = 10.0f;
        this.A = 10.0f;
        this.B = 1.0f;
        this.C = Float.NaN;
        this.D = Float.NaN;
        this.E = 0;
        this.F = 0;
        this.f40705t = motionLayout;
        this.f40689d = tVar.q();
        int iR = tVar.r();
        this.f40686a = iR;
        if (iR != -1) {
            float[] fArr = K[iR];
            this.f40693h = fArr[0];
            this.f40692g = fArr[1];
        }
        int iB = tVar.b();
        this.f40687b = iB;
        float[][] fArr2 = L;
        if (iB < fArr2.length) {
            float[] fArr3 = fArr2[iB];
            this.f40698m = fArr3[0];
            this.f40699n = fArr3[1];
        } else {
            this.f40699n = Float.NaN;
            this.f40698m = Float.NaN;
            this.f40697l = true;
        }
        this.f40706u = tVar.g();
        this.f40707v = tVar.f();
        this.f40708w = tVar.h();
        this.f40709x = tVar.c();
        this.f40711z = tVar.d();
        this.f40690e = tVar.s();
        this.f40688c = tVar.j();
        this.f40710y = tVar.i();
        this.f40691f = tVar.e();
        this.f40696k = tVar.k();
        this.E = tVar.l();
        this.A = tVar.m();
        this.B = tVar.n();
        this.C = tVar.o();
        this.D = tVar.p();
        this.F = tVar.a();
    }
}
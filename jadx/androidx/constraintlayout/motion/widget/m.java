package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.h;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;

/* JADX INFO: compiled from: KeyTrigger.java */
/* JADX INFO: loaded from: classes2.dex */
public class m extends f {

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final int f40484k0 = 5;
    float D = 0.1f;
    int E;
    int F;
    int G;
    RectF H;
    RectF I;
    HashMap<String, Method> J;
    private int K;
    private String L;
    private int M;
    private String N;
    private String O;
    private int P;
    private int Q;
    private View R;
    private boolean S;
    private boolean T;
    private boolean U;
    private float V;
    private float W;
    private boolean X;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private static final String f40486m0 = "KeyTrigger";

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    static final String f40485l0 = "KeyTrigger";

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final String f40483j0 = "CROSS";

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final String f40482i0 = "triggerReceiver";

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final String f40481h0 = "negativeCross";

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final String f40480g0 = "positiveCross";

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final String f40479f0 = "triggerID";

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final String f40478e0 = "triggerCollisionId";

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final String f40477d0 = "triggerCollisionView";

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final String f40476c0 = "triggerSlack";

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final String f40475b0 = "postLayout";

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final String f40474a0 = "viewTransitionOnNegativeCross";
    public static final String Y = "viewTransitionOnCross";
    public static final String Z = "viewTransitionOnPositiveCross";

    /* JADX INFO: compiled from: KeyTrigger.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final int f40487a = 1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f40488b = 2;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int f40489c = 4;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final int f40490d = 5;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final int f40491e = 6;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final int f40492f = 7;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final int f40493g = 8;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final int f40494h = 9;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final int f40495i = 10;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final int f40496j = 11;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final int f40497k = 12;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final int f40498l = 13;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final int f40499m = 14;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static SparseIntArray f40500n;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f40500n = sparseIntArray;
            sparseIntArray.append(h.c.Qa, 8);
            f40500n.append(h.c.Ua, 4);
            f40500n.append(h.c.Va, 1);
            f40500n.append(h.c.Wa, 2);
            f40500n.append(h.c.Ra, 7);
            f40500n.append(h.c.Xa, 6);
            f40500n.append(h.c.Za, 5);
            f40500n.append(h.c.Ta, 9);
            f40500n.append(h.c.Sa, 10);
            f40500n.append(h.c.Ya, 11);
            f40500n.append(h.c.f41597ab, 12);
            f40500n.append(h.c.f41612bb, 13);
            f40500n.append(h.c.f41627cb, 14);
        }

        private a() {
        }

        public static void a(m mVar, TypedArray typedArray, Context context) {
            int indexCount = typedArray.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArray.getIndex(i10);
                switch (f40500n.get(index)) {
                    case 1:
                        mVar.N = typedArray.getString(index);
                        break;
                    case 2:
                        mVar.O = typedArray.getString(index);
                        break;
                    case 3:
                    default:
                        Integer.toHexString(index);
                        f40500n.get(index);
                        break;
                    case 4:
                        mVar.L = typedArray.getString(index);
                        break;
                    case 5:
                        mVar.D = typedArray.getFloat(index, mVar.D);
                        break;
                    case 6:
                        mVar.P = typedArray.getResourceId(index, mVar.P);
                        break;
                    case 7:
                        if (MotionLayout.Y3) {
                            int resourceId = typedArray.getResourceId(index, mVar.f40366b);
                            mVar.f40366b = resourceId;
                            if (resourceId == -1) {
                                mVar.f40367c = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            mVar.f40367c = typedArray.getString(index);
                        } else {
                            mVar.f40366b = typedArray.getResourceId(index, mVar.f40366b);
                        }
                        break;
                    case 8:
                        int integer = typedArray.getInteger(index, mVar.f40365a);
                        mVar.f40365a = integer;
                        mVar.V = (integer + 0.5f) / 100.0f;
                        break;
                    case 9:
                        mVar.Q = typedArray.getResourceId(index, mVar.Q);
                        break;
                    case 10:
                        mVar.X = typedArray.getBoolean(index, mVar.X);
                        break;
                    case 11:
                        mVar.M = typedArray.getResourceId(index, mVar.M);
                        break;
                    case 12:
                        mVar.G = typedArray.getResourceId(index, mVar.G);
                        break;
                    case 13:
                        mVar.E = typedArray.getResourceId(index, mVar.E);
                        break;
                    case 14:
                        mVar.F = typedArray.getResourceId(index, mVar.F);
                        break;
                }
            }
        }
    }

    public m() {
        int i10 = f.f40344f;
        this.E = i10;
        this.F = i10;
        this.G = i10;
        this.H = new RectF();
        this.I = new RectF();
        this.J = new HashMap<>();
        this.K = -1;
        this.L = null;
        int i11 = f.f40344f;
        this.M = i11;
        this.N = null;
        this.O = null;
        this.P = i11;
        this.Q = i11;
        this.R = null;
        this.S = true;
        this.T = true;
        this.U = true;
        this.V = Float.NaN;
        this.X = false;
        this.f40368d = 5;
        this.f40369e = new HashMap();
    }

    private void B(String str, View view) {
        Method method;
        if (str == null) {
            return;
        }
        if (str.startsWith(".")) {
            C(str, view);
            return;
        }
        if (this.J.containsKey(str)) {
            method = this.J.get(str);
            if (method == null) {
                return;
            }
        } else {
            method = null;
        }
        if (method == null) {
            try {
                method = view.getClass().getMethod(str, null);
                this.J.put(str, method);
            } catch (NoSuchMethodException unused) {
                this.J.put(str, null);
                view.getClass();
                c.k(view);
                return;
            }
        }
        try {
            method.invoke(view, null);
        } catch (Exception unused2) {
            view.getClass();
            c.k(view);
        }
    }

    private void C(String str, View view) {
        boolean z10 = str.length() == 1;
        if (!z10) {
            str = str.substring(1).toLowerCase(Locale.ROOT);
        }
        for (String str2 : this.f40369e.keySet()) {
            String lowerCase = str2.toLowerCase(Locale.ROOT);
            if (z10 || lowerCase.matches(str)) {
                androidx.constraintlayout.widget.a aVar = (androidx.constraintlayout.widget.a) this.f40369e.get(str2);
                if (aVar != null) {
                    aVar.a(view);
                }
            }
        }
    }

    private void E(RectF rectF, View view, boolean z10) {
        rectF.top = view.getTop();
        rectF.bottom = view.getBottom();
        rectF.left = view.getLeft();
        rectF.right = view.getRight();
        if (z10) {
            view.getMatrix().mapRect(rectF);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A(float f10, View view) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14 = true;
        boolean z15 = false;
        if (this.Q != f.f40344f) {
            if (this.R == null) {
                this.R = ((ViewGroup) view.getParent()).findViewById(this.Q);
            }
            E(this.H, this.R, this.X);
            E(this.I, view, this.X);
            if (this.H.intersect(this.I)) {
                if (this.S) {
                    this.S = false;
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (this.U) {
                    this.U = false;
                    z12 = true;
                } else {
                    z12 = false;
                }
                this.T = true;
            } else {
                if (this.S) {
                    z10 = false;
                } else {
                    this.S = true;
                    z10 = true;
                }
                if (this.T) {
                    this.T = false;
                    z13 = true;
                } else {
                    z13 = false;
                }
                this.U = true;
                z15 = z13;
                z12 = false;
            }
        } else {
            if (this.S) {
                float f11 = this.V;
                if ((this.W - f11) * (f10 - f11) < 0.0f) {
                    this.S = false;
                    z10 = true;
                }
                if (!this.T) {
                    float f12 = this.V;
                    float f13 = f10 - f12;
                    if ((this.W - f12) * f13 < 0.0f && f13 < 0.0f) {
                        this.T = false;
                        z11 = true;
                    }
                    if (this.U) {
                        float f14 = this.V;
                        float f15 = f10 - f14;
                        if ((this.W - f14) * f15 >= 0.0f || f15 <= 0.0f) {
                            z14 = false;
                        } else {
                            this.U = false;
                        }
                        z12 = z14;
                    } else {
                        if (Math.abs(f10 - this.V) > this.D) {
                            this.U = true;
                        }
                        z12 = false;
                    }
                    z15 = z11;
                } else if (Math.abs(f10 - this.V) > this.D) {
                    this.T = true;
                }
                z11 = false;
                if (this.U) {
                }
                z15 = z11;
            } else if (Math.abs(f10 - this.V) > this.D) {
                this.S = true;
            }
            z10 = false;
            if (!this.T) {
            }
            z11 = false;
            if (this.U) {
            }
            z15 = z11;
        }
        this.W = f10;
        if (z15 || z10 || z12) {
            ((MotionLayout) view.getParent()).S0(this.P, z12, f10);
        }
        View viewFindViewById = this.M == f.f40344f ? view : ((MotionLayout) view.getParent()).findViewById(this.M);
        if (z15) {
            String str = this.N;
            if (str != null) {
                B(str, viewFindViewById);
            }
            if (this.E != f.f40344f) {
                ((MotionLayout) view.getParent()).j2(this.E, viewFindViewById);
            }
        }
        if (z12) {
            String str2 = this.O;
            if (str2 != null) {
                B(str2, viewFindViewById);
            }
            if (this.F != f.f40344f) {
                ((MotionLayout) view.getParent()).j2(this.F, viewFindViewById);
            }
        }
        if (z10) {
            String str3 = this.L;
            if (str3 != null) {
                B(str3, viewFindViewById);
            }
            if (this.G != f.f40344f) {
                ((MotionLayout) view.getParent()).j2(this.G, viewFindViewById);
            }
        }
    }

    int D() {
        return this.K;
    }

    @Override // androidx.constraintlayout.motion.widget.f
    public void a(HashMap<String, androidx.constraintlayout.motion.utils.d> map) {
    }

    @Override // androidx.constraintlayout.motion.widget.f
    /* JADX INFO: renamed from: b */
    public f clone() {
        m mVar = new m();
        mVar.c(this);
        return mVar;
    }

    @Override // androidx.constraintlayout.motion.widget.f
    public f c(f fVar) {
        super.c(fVar);
        m mVar = (m) fVar;
        this.K = mVar.K;
        this.L = mVar.L;
        this.M = mVar.M;
        this.N = mVar.N;
        this.O = mVar.O;
        this.P = mVar.P;
        this.Q = mVar.Q;
        this.R = mVar.R;
        this.D = mVar.D;
        this.S = mVar.S;
        this.T = mVar.T;
        this.U = mVar.U;
        this.V = mVar.V;
        this.W = mVar.W;
        this.X = mVar.X;
        this.H = mVar.H;
        this.I = mVar.I;
        this.J = mVar.J;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.f
    public void d(HashSet<String> hashSet) {
    }

    @Override // androidx.constraintlayout.motion.widget.f
    public void f(Context context, AttributeSet attributeSet) {
        a.a(this, context.obtainStyledAttributes(attributeSet, h.c.Pa), context);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.constraintlayout.motion.widget.f
    public void j(String str, Object obj) {
        str.getClass();
        byte b10 = -1;
        switch (str.hashCode()) {
            case -1594793529:
                if (str.equals("positiveCross")) {
                    b10 = 0;
                }
                break;
            case -966421266:
                if (str.equals("viewTransitionOnPositiveCross")) {
                    b10 = 1;
                }
                break;
            case -786670827:
                if (str.equals("triggerCollisionId")) {
                    b10 = 2;
                }
                break;
            case -648752941:
                if (str.equals("triggerID")) {
                    b10 = 3;
                }
                break;
            case -638126837:
                if (str.equals("negativeCross")) {
                    b10 = 4;
                }
                break;
            case -76025313:
                if (str.equals("triggerCollisionView")) {
                    b10 = 5;
                }
                break;
            case -9754574:
                if (str.equals("viewTransitionOnNegativeCross")) {
                    b10 = 6;
                }
                break;
            case 64397344:
                if (str.equals("CROSS")) {
                    b10 = 7;
                }
                break;
            case 364489912:
                if (str.equals("triggerSlack")) {
                    b10 = 8;
                }
                break;
            case 1301930599:
                if (str.equals("viewTransitionOnCross")) {
                    b10 = 9;
                }
                break;
            case 1401391082:
                if (str.equals("postLayout")) {
                    b10 = 10;
                }
                break;
            case 1535404999:
                if (str.equals("triggerReceiver")) {
                    b10 = com.google.common.base.c.f81822m;
                }
                break;
        }
        switch (b10) {
            case 0:
                this.O = obj.toString();
                break;
            case 1:
                this.F = n(obj);
                break;
            case 2:
                this.Q = n(obj);
                break;
            case 3:
                this.P = n(obj);
                break;
            case 4:
                this.N = obj.toString();
                break;
            case 5:
                this.R = (View) obj;
                break;
            case 6:
                this.E = n(obj);
                break;
            case 7:
                this.L = obj.toString();
                break;
            case 8:
                this.D = m(obj);
                break;
            case 9:
                this.G = n(obj);
                break;
            case 10:
                this.X = l(obj);
                break;
            case 11:
                this.M = n(obj);
                break;
        }
    }
}
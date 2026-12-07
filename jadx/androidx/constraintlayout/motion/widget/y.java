package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.Xml;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.motion.widget.s;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.e;
import androidx.constraintlayout.widget.h;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: ViewTransition.java */
/* JADX INFO: loaded from: classes2.dex */
public class y {
    private static final int D = -1;
    public static final int E = 1;
    public static final int F = 2;
    public static final int G = 3;
    public static final int H = 4;
    public static final int I = 5;
    static final int J = 0;
    static final int K = 1;
    static final int L = 2;
    private static final int M = -1;
    private static final int N = -2;
    static final int O = 0;
    static final int P = 1;
    static final int Q = 2;
    static final int R = 3;
    static final int S = 4;
    static final int T = 5;
    static final int U = 6;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    androidx.constraintlayout.widget.e f40720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f40721b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f40725f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    i f40726g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    e.a f40727h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f40730k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f40731l;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    Context f40735p;
    public static final String A = "ConstraintOverride";
    public static final String B = "CustomAttribute";
    public static final String C = "CustomMethod";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f40717x = "ViewTransition";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final String f40718y = "ViewTransition";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final String f40719z = "KeyFrameSet";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f40722c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f40723d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f40724e = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f40728i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f40729j = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f40732m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f40733n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f40734o = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f40736q = -1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f40737r = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f40738s = -1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f40739t = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f40740u = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f40741v = -1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f40742w = -1;

    /* JADX INFO: compiled from: ViewTransition.java */
    class a implements Interpolator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.constraintlayout.core.motion.utils.d f40743a;

        a(androidx.constraintlayout.core.motion.utils.d dVar) {
            this.f40743a = dVar;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            return (float) this.f40743a.a(f10);
        }
    }

    /* JADX INFO: compiled from: ViewTransition.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f40745a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f40746b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f40747c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        o f40748d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f40749e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f40750f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        z f40752h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Interpolator f40753i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float f40755k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        float f40756l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        long f40757m;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f40759o;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        androidx.constraintlayout.core.motion.utils.g f40751g = new androidx.constraintlayout.core.motion.utils.g();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f40754j = false;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        Rect f40758n = new Rect();

        b(z zVar, o oVar, int i10, int i11, int i12, Interpolator interpolator, int i13, int i14) {
            this.f40759o = false;
            this.f40752h = zVar;
            this.f40748d = oVar;
            this.f40749e = i10;
            this.f40750f = i11;
            long jNanoTime = System.nanoTime();
            this.f40747c = jNanoTime;
            this.f40757m = jNanoTime;
            this.f40752h.c(this);
            this.f40753i = interpolator;
            this.f40745a = i13;
            this.f40746b = i14;
            if (i12 == 3) {
                this.f40759o = true;
            }
            this.f40756l = i10 == 0 ? Float.MAX_VALUE : 1.0f / i10;
            a();
        }

        void a() {
            if (this.f40754j) {
                c();
            } else {
                b();
            }
        }

        void b() {
            long jNanoTime = System.nanoTime();
            long j10 = jNanoTime - this.f40757m;
            this.f40757m = jNanoTime;
            float f10 = (((float) (j10 * 1.0E-6d)) * this.f40756l) + this.f40755k;
            this.f40755k = f10;
            if (f10 >= 1.0f) {
                this.f40755k = 1.0f;
            }
            Interpolator interpolator = this.f40753i;
            float interpolation = interpolator == null ? this.f40755k : interpolator.getInterpolation(this.f40755k);
            o oVar = this.f40748d;
            boolean zL = oVar.L(oVar.f40542b, interpolation, jNanoTime, this.f40751g);
            if (this.f40755k >= 1.0f) {
                if (this.f40745a != -1) {
                    this.f40748d.J().setTag(this.f40745a, Long.valueOf(System.nanoTime()));
                }
                if (this.f40746b != -1) {
                    this.f40748d.J().setTag(this.f40746b, null);
                }
                if (!this.f40759o) {
                    this.f40752h.k(this);
                }
            }
            if (this.f40755k < 1.0f || zL) {
                this.f40752h.g();
            }
        }

        void c() {
            long jNanoTime = System.nanoTime();
            long j10 = jNanoTime - this.f40757m;
            this.f40757m = jNanoTime;
            float f10 = this.f40755k - (((float) (j10 * 1.0E-6d)) * this.f40756l);
            this.f40755k = f10;
            if (f10 < 0.0f) {
                this.f40755k = 0.0f;
            }
            Interpolator interpolator = this.f40753i;
            float interpolation = interpolator == null ? this.f40755k : interpolator.getInterpolation(this.f40755k);
            o oVar = this.f40748d;
            boolean zL = oVar.L(oVar.f40542b, interpolation, jNanoTime, this.f40751g);
            if (this.f40755k <= 0.0f) {
                if (this.f40745a != -1) {
                    this.f40748d.J().setTag(this.f40745a, Long.valueOf(System.nanoTime()));
                }
                if (this.f40746b != -1) {
                    this.f40748d.J().setTag(this.f40746b, null);
                }
                this.f40752h.k(this);
            }
            if (this.f40755k > 0.0f || zL) {
                this.f40752h.g();
            }
        }

        public void d(int i10, float f10, float f11) {
            if (i10 == 1) {
                if (this.f40754j) {
                    return;
                }
                e(true);
            } else {
                if (i10 != 2) {
                    return;
                }
                this.f40748d.J().getHitRect(this.f40758n);
                if (this.f40758n.contains((int) f10, (int) f11) || this.f40754j) {
                    return;
                }
                e(true);
            }
        }

        void e(boolean z10) {
            int i10;
            this.f40754j = z10;
            if (z10 && (i10 = this.f40750f) != -1) {
                this.f40756l = i10 == 0 ? Float.MAX_VALUE : 1.0f / i10;
            }
            this.f40752h.g();
            this.f40757m = System.nanoTime();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    y(Context context, XmlPullParser xmlPullParser) {
        byte b10;
        this.f40735p = context;
        try {
            int eventType = xmlPullParser.getEventType();
            while (eventType != 1) {
                if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    switch (name.hashCode()) {
                        case -1962203927:
                            b10 = !name.equals("ConstraintOverride") ? (byte) -1 : (byte) 2;
                            break;
                        case -1239391468:
                            if (name.equals("KeyFrameSet")) {
                                b10 = 1;
                                break;
                            }
                            break;
                        case 61998586:
                            if (name.equals("ViewTransition")) {
                                b10 = 0;
                                break;
                            }
                            break;
                        case 366511058:
                            if (name.equals("CustomMethod")) {
                                b10 = 4;
                                break;
                            }
                            break;
                        case 1791837707:
                            if (name.equals("CustomAttribute")) {
                                b10 = 3;
                                break;
                            }
                            break;
                        default:
                            break;
                    }
                    if (b10 == 0) {
                        m(context, xmlPullParser);
                    } else if (b10 == 1) {
                        this.f40726g = new i(context, xmlPullParser);
                    } else if (b10 == 2) {
                        this.f40727h = androidx.constraintlayout.widget.e.w(context, xmlPullParser);
                    } else if (b10 == 3 || b10 == 4) {
                        androidx.constraintlayout.widget.a.q(context, xmlPullParser, this.f40727h.f41179g);
                    } else {
                        c.f();
                        xmlPullParser.getLineNumber();
                    }
                } else if (eventType != 3) {
                    continue;
                } else if ("ViewTransition".equals(xmlPullParser.getName())) {
                    return;
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException | XmlPullParserException unused) {
        }
    }

    public static /* synthetic */ void a(y yVar, View[] viewArr) {
        if (yVar.f40736q != -1) {
            for (View view : viewArr) {
                view.setTag(yVar.f40736q, Long.valueOf(System.nanoTime()));
            }
        }
        if (yVar.f40737r != -1) {
            for (View view2 : viewArr) {
                view2.setTag(yVar.f40737r, null);
            }
        }
    }

    private void m(Context context, XmlPullParser xmlPullParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), h.c.wf);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            if (index == h.c.xf) {
                this.f40721b = typedArrayObtainStyledAttributes.getResourceId(index, this.f40721b);
            } else if (index == h.c.Ff) {
                if (MotionLayout.Y3) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f40730k);
                    this.f40730k = resourceId;
                    if (resourceId == -1) {
                        this.f40731l = typedArrayObtainStyledAttributes.getString(index);
                    }
                } else if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                    this.f40731l = typedArrayObtainStyledAttributes.getString(index);
                } else {
                    this.f40730k = typedArrayObtainStyledAttributes.getResourceId(index, this.f40730k);
                }
            } else if (index == h.c.Gf) {
                this.f40722c = typedArrayObtainStyledAttributes.getInt(index, this.f40722c);
            } else if (index == h.c.Jf) {
                this.f40723d = typedArrayObtainStyledAttributes.getBoolean(index, this.f40723d);
            } else if (index == h.c.Hf) {
                this.f40724e = typedArrayObtainStyledAttributes.getInt(index, this.f40724e);
            } else if (index == h.c.Bf) {
                this.f40728i = typedArrayObtainStyledAttributes.getInt(index, this.f40728i);
            } else if (index == h.c.Kf) {
                this.f40729j = typedArrayObtainStyledAttributes.getInt(index, this.f40729j);
            } else if (index == h.c.Lf) {
                this.f40725f = typedArrayObtainStyledAttributes.getInt(index, this.f40725f);
            } else if (index == h.c.Ef) {
                int i11 = typedArrayObtainStyledAttributes.peekValue(index).type;
                if (i11 == 1) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    this.f40734o = resourceId2;
                    if (resourceId2 != -1) {
                        this.f40732m = -2;
                    }
                } else if (i11 == 3) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f40733n = string;
                    if (string == null || string.indexOf("/") <= 0) {
                        this.f40732m = -1;
                    } else {
                        this.f40734o = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                        this.f40732m = -2;
                    }
                } else {
                    this.f40732m = typedArrayObtainStyledAttributes.getInteger(index, this.f40732m);
                }
            } else if (index == h.c.If) {
                this.f40736q = typedArrayObtainStyledAttributes.getResourceId(index, this.f40736q);
            } else if (index == h.c.Af) {
                this.f40737r = typedArrayObtainStyledAttributes.getResourceId(index, this.f40737r);
            } else if (index == h.c.Df) {
                this.f40738s = typedArrayObtainStyledAttributes.getResourceId(index, this.f40738s);
            } else if (index == h.c.Cf) {
                this.f40739t = typedArrayObtainStyledAttributes.getResourceId(index, this.f40739t);
            } else if (index == h.c.zf) {
                this.f40741v = typedArrayObtainStyledAttributes.getResourceId(index, this.f40741v);
            } else if (index == h.c.yf) {
                this.f40740u = typedArrayObtainStyledAttributes.getInteger(index, this.f40740u);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void u(s.b bVar, View view) {
        int i10 = this.f40728i;
        if (i10 != -1) {
            bVar.O(i10);
        }
        bVar.U(this.f40724e);
        bVar.Q(this.f40732m, this.f40733n, this.f40734o);
        int id2 = view.getId();
        i iVar = this.f40726g;
        if (iVar != null) {
            ArrayList arrayListD = iVar.d(-1);
            i iVar2 = new i();
            int size = arrayListD.size();
            int i11 = 0;
            while (i11 < size) {
                Object obj = arrayListD.get(i11);
                i11++;
                iVar2.c(((f) obj).clone().k(id2));
            }
            bVar.t(iVar2);
        }
    }

    void b(z zVar, MotionLayout motionLayout, View view) {
        o oVar = new o(view);
        oVar.R(view);
        this.f40726g.a(oVar);
        oVar.a0(motionLayout.getWidth(), motionLayout.getHeight(), this.f40728i, System.nanoTime());
        new b(zVar, oVar, this.f40728i, this.f40729j, this.f40722c, f(motionLayout.getContext()), this.f40736q, this.f40737r);
    }

    void c(z zVar, MotionLayout motionLayout, int i10, androidx.constraintlayout.widget.e eVar, final View... viewArr) {
        if (this.f40723d) {
            return;
        }
        int i11 = this.f40725f;
        if (i11 == 2) {
            b(zVar, motionLayout, viewArr[0]);
            return;
        }
        if (i11 == 1) {
            for (int i12 : motionLayout.V0()) {
                if (i12 != i10) {
                    androidx.constraintlayout.widget.e eVarU0 = motionLayout.U0(i12);
                    for (View view : viewArr) {
                        e.a aVarK0 = eVarU0.k0(view.getId());
                        e.a aVar = this.f40727h;
                        if (aVar != null) {
                            aVar.h(aVarK0);
                            aVarK0.f41179g.putAll(this.f40727h.f41179g);
                        }
                    }
                }
            }
        }
        androidx.constraintlayout.widget.e eVar2 = new androidx.constraintlayout.widget.e();
        eVar2.I(eVar);
        for (View view2 : viewArr) {
            e.a aVarK02 = eVar2.k0(view2.getId());
            e.a aVar2 = this.f40727h;
            if (aVar2 != null) {
                aVar2.h(aVarK02);
                aVarK02.f41179g.putAll(this.f40727h.f41179g);
            }
        }
        motionLayout.h2(i10, eVar2);
        motionLayout.h2(h.b.f41545j1, eVar);
        motionLayout.Y(h.b.f41545j1, -1, -1);
        s.b bVar = new s.b(-1, motionLayout.H, h.b.f41545j1, i10);
        for (View view3 : viewArr) {
            u(bVar, view3);
        }
        motionLayout.Q1(bVar);
        motionLayout.Z1(new Runnable() { // from class: androidx.constraintlayout.motion.widget.x
            @Override // java.lang.Runnable
            public final void run() {
                y.a(this.f40715a, viewArr);
            }
        });
    }

    boolean d(View view) {
        int i10 = this.f40738s;
        boolean z10 = i10 == -1 || view.getTag(i10) != null;
        int i11 = this.f40739t;
        return z10 && (i11 == -1 || view.getTag(i11) == null);
    }

    int e() {
        return this.f40721b;
    }

    Interpolator f(Context context) {
        int i10 = this.f40732m;
        if (i10 == -2) {
            return AnimationUtils.loadInterpolator(context, this.f40734o);
        }
        if (i10 == -1) {
            return new a(androidx.constraintlayout.core.motion.utils.d.c(this.f40733n));
        }
        if (i10 == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (i10 == 1) {
            return new AccelerateInterpolator();
        }
        if (i10 == 2) {
            return new DecelerateInterpolator();
        }
        if (i10 == 4) {
            return new BounceInterpolator();
        }
        if (i10 == 5) {
            return new OvershootInterpolator();
        }
        if (i10 != 6) {
            return null;
        }
        return new AnticipateInterpolator();
    }

    public int g() {
        return this.f40740u;
    }

    public int h() {
        return this.f40742w;
    }

    public int i() {
        return this.f40741v;
    }

    public int j() {
        return this.f40722c;
    }

    boolean k() {
        return !this.f40723d;
    }

    boolean l(View view) {
        String str;
        if (view == null) {
            return false;
        }
        if ((this.f40730k == -1 && this.f40731l == null) || !d(view)) {
            return false;
        }
        if (view.getId() == this.f40730k) {
            return true;
        }
        return this.f40731l != null && (view.getLayoutParams() instanceof ConstraintLayout.LayoutParams) && (str = ((ConstraintLayout.LayoutParams) view.getLayoutParams()).f40928c0) != null && str.matches(this.f40731l);
    }

    void n(boolean z10) {
        this.f40723d = !z10;
    }

    void o(int i10) {
        this.f40721b = i10;
    }

    public void p(int i10) {
        this.f40740u = i10;
    }

    public void q(int i10) {
        this.f40742w = i10;
    }

    public void r(int i10) {
        this.f40741v = i10;
    }

    public void s(int i10) {
        this.f40722c = i10;
    }

    boolean t(int i10) {
        int i11 = this.f40722c;
        return i11 == 1 ? i10 == 0 : i11 == 2 ? i10 == 1 : i11 == 3 && i10 == 0;
    }

    public String toString() {
        return "ViewTransition(" + c.i(this.f40735p, this.f40721b) + ")";
    }
}
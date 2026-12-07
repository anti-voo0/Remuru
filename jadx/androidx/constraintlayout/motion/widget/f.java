package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.util.AttributeSet;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: compiled from: Key.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f40344f = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f40365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f40366b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f40367c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f40368d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    HashMap<String, androidx.constraintlayout.widget.a> f40369e;
    public static final String A = "motionProgress";
    public static final String B = "transitionEasing";
    public static final String C = "visibility";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f40345g = "alpha";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f40346h = "elevation";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f40347i = "rotation";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f40348j = "rotationX";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f40349k = "rotationY";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f40350l = "transformPivotX";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f40351m = "transformPivotY";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String f40352n = "transitionPathRotate";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f40353o = "scaleX";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f40354p = "scaleY";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f40355q = "wavePeriod";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f40356r = "waveOffset";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String f40357s = "wavePhase";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final String f40358t = "waveVariesBy";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final String f40359u = "translationX";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String f40360v = "translationY";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final String f40361w = "translationZ";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final String f40362x = "progress";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final String f40363y = "CUSTOM";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final String f40364z = "curveFit";

    public f() {
        int i10 = f40344f;
        this.f40365a = i10;
        this.f40366b = i10;
        this.f40367c = null;
    }

    public abstract void a(HashMap<String, androidx.constraintlayout.motion.utils.d> map);

    @Override // 
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public abstract f clone();

    public f c(f fVar) {
        this.f40365a = fVar.f40365a;
        this.f40366b = fVar.f40366b;
        this.f40367c = fVar.f40367c;
        this.f40368d = fVar.f40368d;
        this.f40369e = fVar.f40369e;
        return this;
    }

    abstract void d(HashSet<String> hashSet);

    public int e() {
        return this.f40365a;
    }

    abstract void f(Context context, AttributeSet attributeSet);

    boolean g(String str) {
        String str2 = this.f40367c;
        if (str2 == null || str == null) {
            return false;
        }
        return str.matches(str2);
    }

    public void h(int i10) {
        this.f40365a = i10;
    }

    public void i(HashMap<String, Integer> map) {
    }

    public abstract void j(String str, Object obj);

    public f k(int i10) {
        this.f40366b = i10;
        return this;
    }

    boolean l(Object obj) {
        return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : Boolean.parseBoolean(obj.toString());
    }

    float m(Object obj) {
        return obj instanceof Float ? ((Float) obj).floatValue() : Float.parseFloat(obj.toString());
    }

    int n(Object obj) {
        return obj instanceof Integer ? ((Integer) obj).intValue() : Integer.parseInt(obj.toString());
    }
}
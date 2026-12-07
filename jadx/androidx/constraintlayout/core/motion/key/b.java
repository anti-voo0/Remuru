package androidx.constraintlayout.core.motion.key;

import androidx.constraintlayout.core.motion.utils.o;
import androidx.constraintlayout.core.motion.utils.v;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: compiled from: MotionKey.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b implements v {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static int f39038m = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f39050h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f39051i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    String f39052j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f39053k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public HashMap<String, androidx.constraintlayout.core.motion.b> f39054l;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f39041p = "rotationZ";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f39042q = "rotationX";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f39043r = "transitionPathRotate";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String f39044s = "scaleX";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final String f39045t = "scaleY";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final String f39046u = "translationX";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String f39047v = "translationY";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final String f39048w = "CUSTOM";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final String f39049x = "visibility";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String f39039n = "alpha";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f39040o = "elevation";

    public b() {
        int i10 = f39038m;
        this.f39050h = i10;
        this.f39051i = i10;
        this.f39052j = null;
    }

    @Override // androidx.constraintlayout.core.motion.utils.v
    public boolean b(int i10, int i11) {
        if (i10 != 100) {
            return false;
        }
        this.f39050h = i11;
        return true;
    }

    @Override // androidx.constraintlayout.core.motion.utils.v
    public boolean c(int i10, float f10) {
        return false;
    }

    @Override // androidx.constraintlayout.core.motion.utils.v
    public boolean d(int i10, boolean z10) {
        return false;
    }

    @Override // androidx.constraintlayout.core.motion.utils.v
    public boolean e(int i10, String str) {
        if (i10 != 101) {
            return false;
        }
        this.f39052j = str;
        return true;
    }

    public abstract void f(HashMap<String, o> map);

    @Override // 
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public abstract b clone();

    public b h(b bVar) {
        this.f39050h = bVar.f39050h;
        this.f39051i = bVar.f39051i;
        this.f39052j = bVar.f39052j;
        this.f39053k = bVar.f39053k;
        return this;
    }

    public abstract void i(HashSet<String> hashSet);

    public int j() {
        return this.f39050h;
    }

    boolean k(String str) {
        String str2 = this.f39052j;
        if (str2 == null || str == null) {
            return false;
        }
        return str.matches(str2);
    }

    public void l(String str, int i10, float f10) {
        this.f39054l.put(str, new androidx.constraintlayout.core.motion.b(str, i10, f10));
    }

    public void m(String str, int i10, int i11) {
        this.f39054l.put(str, new androidx.constraintlayout.core.motion.b(str, i10, i11));
    }

    public void n(String str, int i10, String str2) {
        this.f39054l.put(str, new androidx.constraintlayout.core.motion.b(str, i10, str2));
    }

    public void o(String str, int i10, boolean z10) {
        this.f39054l.put(str, new androidx.constraintlayout.core.motion.b(str, i10, z10));
    }

    public void p(int i10) {
        this.f39050h = i10;
    }

    public void q(HashMap<String, Integer> map) {
    }

    public b r(int i10) {
        this.f39051i = i10;
        return this;
    }

    boolean s(Object obj) {
        return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : Boolean.parseBoolean(obj.toString());
    }

    float t(Object obj) {
        return obj instanceof Float ? ((Float) obj).floatValue() : Float.parseFloat(obj.toString());
    }

    int u(Object obj) {
        return obj instanceof Integer ? ((Integer) obj).intValue() : Integer.parseInt(obj.toString());
    }
}
package androidx.constraintlayout.motion.widget;

import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: compiled from: DesignTool.java */
/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final HashMap<Pair<Integer, Integer>, String> f40333g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final HashMap<String, String> f40334h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final boolean f40335i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final boolean f40336j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f40337k = "DesignTool";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MotionLayout f40338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private s f40339b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f40340c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f40341d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f40342e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f40343f = -1;

    static {
        HashMap<Pair<Integer, Integer>, String> map = new HashMap<>();
        f40333g = map;
        HashMap<String, String> map2 = new HashMap<>();
        f40334h = map2;
        map.put(Pair.create(4, 4), "layout_constraintBottom_toBottomOf");
        map.put(Pair.create(4, 3), "layout_constraintBottom_toTopOf");
        map.put(Pair.create(3, 4), "layout_constraintTop_toBottomOf");
        map.put(Pair.create(3, 3), "layout_constraintTop_toTopOf");
        map.put(Pair.create(6, 6), "layout_constraintStart_toStartOf");
        map.put(Pair.create(6, 7), "layout_constraintStart_toEndOf");
        map.put(Pair.create(7, 6), "layout_constraintEnd_toStartOf");
        map.put(Pair.create(7, 7), "layout_constraintEnd_toEndOf");
        map.put(Pair.create(1, 1), "layout_constraintLeft_toLeftOf");
        map.put(Pair.create(1, 2), "layout_constraintLeft_toRightOf");
        map.put(Pair.create(2, 2), "layout_constraintRight_toRightOf");
        map.put(Pair.create(2, 1), "layout_constraintRight_toLeftOf");
        map.put(Pair.create(5, 5), "layout_constraintBaseline_toBaselineOf");
        map2.put("layout_constraintBottom_toBottomOf", "layout_marginBottom");
        map2.put("layout_constraintBottom_toTopOf", "layout_marginBottom");
        map2.put("layout_constraintTop_toBottomOf", "layout_marginTop");
        map2.put("layout_constraintTop_toTopOf", "layout_marginTop");
        map2.put("layout_constraintStart_toStartOf", "layout_marginStart");
        map2.put("layout_constraintStart_toEndOf", "layout_marginStart");
        map2.put("layout_constraintEnd_toStartOf", "layout_marginEnd");
        map2.put("layout_constraintEnd_toEndOf", "layout_marginEnd");
        map2.put("layout_constraintLeft_toLeftOf", "layout_marginLeft");
        map2.put("layout_constraintLeft_toRightOf", "layout_marginLeft");
        map2.put("layout_constraintRight_toRightOf", "layout_marginRight");
        map2.put("layout_constraintRight_toLeftOf", "layout_marginRight");
    }

    public d(MotionLayout motionLayout) {
        this.f40338a = motionLayout;
    }

    private static void a(int i10, androidx.constraintlayout.widget.e eVar, View view, HashMap<String, String> map, int i11, int i12) {
        String str = f40333g.get(Pair.create(Integer.valueOf(i11), Integer.valueOf(i12)));
        String str2 = map.get(str);
        if (str2 != null) {
            String str3 = f40334h.get(str);
            eVar.L(view.getId(), i11, Integer.parseInt(str2), i12, str3 != null ? q(i10, map.get(str3)) : 0);
        }
    }

    private static int q(int i10, String str) {
        int iIndexOf;
        if (str == null || (iIndexOf = str.indexOf(100)) == -1) {
            return 0;
        }
        return (int) ((Integer.valueOf(str.substring(0, iIndexOf)).intValue() * i10) / 160.0f);
    }

    private static void v(int i10, androidx.constraintlayout.widget.e eVar, View view, HashMap<String, String> map) {
        String str = map.get("layout_editor_absoluteX");
        if (str != null) {
            eVar.Z0(view.getId(), q(i10, str));
        }
        String str2 = map.get("layout_editor_absoluteY");
        if (str2 != null) {
            eVar.a1(view.getId(), q(i10, str2));
        }
    }

    private static void x(androidx.constraintlayout.widget.e eVar, View view, HashMap<String, String> map, int i10) {
        String str = map.get(i10 == 1 ? "layout_constraintVertical_bias" : "layout_constraintHorizontal_bias");
        if (str != null) {
            if (i10 == 0) {
                eVar.i1(view.getId(), Float.parseFloat(str));
            } else if (i10 == 1) {
                eVar.F1(view.getId(), Float.parseFloat(str));
            }
        }
    }

    private static void y(int i10, androidx.constraintlayout.widget.e eVar, View view, HashMap<String, String> map, int i11) {
        String str = map.get(i11 == 1 ? "layout_height" : "layout_width");
        if (str != null) {
            int iQ = !str.equalsIgnoreCase("wrap_content") ? q(i10, str) : -2;
            if (i11 == 0) {
                eVar.W(view.getId(), iQ);
            } else {
                eVar.P(view.getId(), iQ);
            }
        }
    }

    public boolean A(Object obj, int i10, int i11, float f10, float f11) {
        if (!(obj instanceof View)) {
            return false;
        }
        MotionLayout motionLayout = this.f40338a;
        if (motionLayout.H != null) {
            o oVar = motionLayout.f40278x2.get(obj);
            MotionLayout motionLayout2 = this.f40338a;
            int i12 = (int) (motionLayout2.A2 * 100.0f);
            if (oVar != null) {
                View view = (View) obj;
                if (motionLayout2.H.T(view, i12)) {
                    float fY = oVar.y(2, f10, f11);
                    float fY2 = oVar.y(5, f10, f11);
                    this.f40338a.H.m0(view, i12, "motion:percentX", Float.valueOf(fY));
                    this.f40338a.H.m0(view, i12, "motion:percentY", Float.valueOf(fY2));
                    this.f40338a.z1();
                    this.f40338a.N0(true);
                    this.f40338a.invalidate();
                    return true;
                }
            }
        }
        return false;
    }

    public void B(Object obj, String str, Object obj2) {
        if (obj instanceof f) {
            ((f) obj).j(str, obj2);
            this.f40338a.z1();
            this.f40338a.F2 = true;
        }
    }

    public void C(String str) {
        if (str == null) {
            str = "motion_base";
        }
        if (Objects.equals(this.f40340c, str)) {
            return;
        }
        this.f40340c = str;
        this.f40341d = null;
        MotionLayout motionLayout = this.f40338a;
        if (motionLayout.H == null) {
            motionLayout.H = this.f40339b;
        }
        int iU1 = motionLayout.u1(str);
        this.f40342e = iU1;
        if (iU1 != 0) {
            if (iU1 == this.f40338a.g1()) {
                this.f40338a.J1(0.0f);
            } else if (iU1 == this.f40338a.a1()) {
                this.f40338a.J1(1.0f);
            } else {
                this.f40338a.c2(iU1);
                this.f40338a.J1(1.0f);
            }
        }
        this.f40338a.requestLayout();
    }

    public void D(float f10) {
        MotionLayout motionLayout = this.f40338a;
        if (motionLayout.H == null) {
            motionLayout.H = this.f40339b;
        }
        motionLayout.J1(f10);
        this.f40338a.N0(true);
        this.f40338a.requestLayout();
        this.f40338a.invalidate();
    }

    public void E(String str, String str2) {
        MotionLayout motionLayout = this.f40338a;
        if (motionLayout.H == null) {
            motionLayout.H = this.f40339b;
        }
        int iU1 = motionLayout.u1(str);
        int iU12 = this.f40338a.u1(str2);
        this.f40338a.P1(iU1, iU12);
        this.f40342e = iU1;
        this.f40343f = iU12;
        this.f40340c = str;
        this.f40341d = str2;
    }

    public void F(Object obj, int i10) {
        o oVar;
        if ((obj instanceof View) && (oVar = this.f40338a.f40278x2.get(obj)) != null) {
            oVar.S(i10);
            this.f40338a.invalidate();
        }
    }

    public int b(int i10, String str, Object obj, float[] fArr, int i11, float[] fArr2, int i12) {
        o oVar;
        View view = (View) obj;
        if (i10 != 0) {
            MotionLayout motionLayout = this.f40338a;
            if (motionLayout.H == null || view == null || (oVar = motionLayout.f40278x2.get(view)) == null) {
                return -1;
            }
        } else {
            oVar = null;
        }
        if (i10 == 0) {
            return 1;
        }
        if (i10 == 1) {
            int iT = this.f40338a.H.t() / 16;
            oVar.f(fArr2, iT);
            return iT;
        }
        if (i10 == 2) {
            int iT2 = this.f40338a.H.t() / 16;
            oVar.e(fArr2, null);
            return iT2;
        }
        if (i10 != 3) {
            return -1;
        }
        this.f40338a.H.t();
        return oVar.l(str, fArr2, i12);
    }

    public void c(boolean z10) {
        this.f40338a.J0(z10);
    }

    public void d(String str) {
        MotionLayout motionLayout = this.f40338a;
        if (motionLayout.H == null) {
            motionLayout.H = this.f40339b;
        }
        int iU1 = motionLayout.u1(str);
        System.out.println(" dumping  " + str + " (" + iU1 + ")");
        try {
            this.f40338a.H.o(iU1).g0(this.f40338a.H, new int[0]);
        } catch (Exception unused) {
        }
    }

    public int e(Object obj, float[] fArr) {
        s sVar = this.f40338a.H;
        if (sVar == null) {
            return -1;
        }
        int iT = sVar.t() / 16;
        o oVar = this.f40338a.f40278x2.get(obj);
        if (oVar == null) {
            return 0;
        }
        oVar.e(fArr, null);
        return iT;
    }

    public int f(Object obj, float[] fArr, int i10) {
        MotionLayout motionLayout = this.f40338a;
        if (motionLayout.H == null) {
            return -1;
        }
        o oVar = motionLayout.f40278x2.get(obj);
        if (oVar == null) {
            return 0;
        }
        oVar.f(fArr, i10);
        return i10;
    }

    public void g(Object obj, float[] fArr) {
        s sVar = this.f40338a.H;
        if (sVar == null) {
            return;
        }
        int iT = sVar.t() / 16;
        o oVar = this.f40338a.f40278x2.get(obj);
        if (oVar == null) {
            return;
        }
        oVar.h(fArr, iT);
    }

    public String h() {
        int iA1 = this.f40338a.a1();
        if (this.f40343f == iA1) {
            return this.f40341d;
        }
        String strW0 = this.f40338a.W0(iA1);
        if (strW0 != null) {
            this.f40341d = strW0;
            this.f40343f = iA1;
        }
        return strW0;
    }

    public int i(Object obj, int i10, int[] iArr) {
        o oVar = this.f40338a.f40278x2.get((View) obj);
        if (oVar == null) {
            return 0;
        }
        return oVar.x(i10, iArr);
    }

    public float j(Object obj, int i10, float f10, float f11) {
        o oVar;
        if ((obj instanceof View) && (oVar = this.f40338a.f40278x2.get((View) obj)) != null) {
            return oVar.y(i10, f10, f11);
        }
        return 0.0f;
    }

    public int k(Object obj, int[] iArr, float[] fArr) {
        o oVar = this.f40338a.f40278x2.get((View) obj);
        if (oVar == null) {
            return 0;
        }
        return oVar.z(iArr, fArr);
    }

    public Object l(int i10, int i11, int i12) {
        MotionLayout motionLayout = this.f40338a;
        s sVar = motionLayout.H;
        if (sVar == null) {
            return null;
        }
        return sVar.y(motionLayout.getContext(), i10, i11, i12);
    }

    public Object m(Object obj, int i10, int i11) {
        if (this.f40338a.H == null) {
            return null;
        }
        int id2 = ((View) obj).getId();
        MotionLayout motionLayout = this.f40338a;
        return motionLayout.H.y(motionLayout.getContext(), i10, id2, i11);
    }

    public Object n(Object obj, float f10, float f11) {
        o oVar;
        View view = (View) obj;
        MotionLayout motionLayout = this.f40338a;
        if (motionLayout.H == null) {
            return -1;
        }
        if (view == null || (oVar = motionLayout.f40278x2.get(view)) == null) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        return oVar.B(viewGroup.getWidth(), viewGroup.getHeight(), f10, f11);
    }

    public Boolean o(Object obj, Object obj2, float f10, float f11, String[] strArr, float[] fArr) {
        if (!(obj instanceof k)) {
            return Boolean.FALSE;
        }
        View view = (View) obj2;
        this.f40338a.f40278x2.get(view).N(view, (k) obj, f10, f11, strArr, fArr);
        this.f40338a.z1();
        this.f40338a.F2 = true;
        return Boolean.TRUE;
    }

    public float p() {
        return this.f40338a.e1();
    }

    public String r() {
        int iG1 = this.f40338a.g1();
        if (this.f40342e == iG1) {
            return this.f40340c;
        }
        String strW0 = this.f40338a.W0(iG1);
        if (strW0 != null) {
            this.f40340c = strW0;
            this.f40342e = iG1;
        }
        return this.f40338a.W0(iG1);
    }

    public String s() {
        if (this.f40340c != null && this.f40341d != null) {
            float fP = p();
            if (fP <= 0.01f) {
                return this.f40340c;
            }
            if (fP >= 0.99f) {
                return this.f40341d;
            }
        }
        return this.f40340c;
    }

    public long t() {
        return this.f40338a.k1();
    }

    public boolean u() {
        return (this.f40340c == null || this.f40341d == null) ? false : true;
    }

    public void w(int i10, String str, Object obj, Object obj2) {
        View view = (View) obj;
        HashMap map = obj2 instanceof HashMap ? (HashMap) obj2 : new HashMap();
        int iU1 = this.f40338a.u1(str);
        androidx.constraintlayout.widget.e eVarO = this.f40338a.H.o(iU1);
        if (eVarO == null) {
            return;
        }
        eVarO.E(view.getId());
        y(i10, eVarO, view, map, 0);
        y(i10, eVarO, view, map, 1);
        a(i10, eVarO, view, map, 6, 6);
        a(i10, eVarO, view, map, 6, 7);
        a(i10, eVarO, view, map, 7, 7);
        a(i10, eVarO, view, map, 7, 6);
        a(i10, eVarO, view, map, 1, 1);
        a(i10, eVarO, view, map, 1, 2);
        a(i10, eVarO, view, map, 2, 2);
        a(i10, eVarO, view, map, 2, 1);
        a(i10, eVarO, view, map, 3, 3);
        a(i10, eVarO, view, map, 3, 4);
        a(i10, eVarO, view, map, 4, 3);
        a(i10, eVarO, view, map, 4, 4);
        a(i10, eVarO, view, map, 5, 5);
        x(eVarO, view, map, 0);
        x(eVarO, view, map, 1);
        v(i10, eVarO, view, map);
        this.f40338a.h2(iU1, eVarO);
        this.f40338a.requestLayout();
    }

    public void z(Object obj, int i10, String str, Object obj2) {
        s sVar = this.f40338a.H;
        if (sVar != null) {
            sVar.m0((View) obj, i10, str, obj2);
            MotionLayout motionLayout = this.f40338a;
            motionLayout.D2 = i10 / 100.0f;
            motionLayout.B2 = 0.0f;
            motionLayout.z1();
            this.f40338a.N0(true);
        }
    }
}
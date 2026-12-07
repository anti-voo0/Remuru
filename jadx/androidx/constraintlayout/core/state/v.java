package androidx.constraintlayout.core.state;

import androidx.annotation.o0;
import androidx.compose.material3.ob;
import androidx.constraintlayout.core.motion.utils.v;
import androidx.constraintlayout.core.parser.CLParsingException;
import androidx.constraintlayout.core.state.t;
import androidx.constraintlayout.core.widgets.d;
import java.io.PrintStream;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: compiled from: WidgetFrame.java */
/* JADX INFO: loaded from: classes2.dex */
public class v {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static float f39775v = Float.NaN;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.constraintlayout.core.widgets.e f39776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f39777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f39778c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f39779d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f39780e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f39781f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f39782g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f39783h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f39784i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f39785j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f39786k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f39787l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f39788m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f39789n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f39790o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f39791p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f39792q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f39793r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final HashMap<String, androidx.constraintlayout.core.motion.b> f39794s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f39795t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    androidx.constraintlayout.core.motion.utils.u f39796u;

    public v() {
        this.f39776a = null;
        this.f39777b = 0;
        this.f39778c = 0;
        this.f39779d = 0;
        this.f39780e = 0;
        this.f39781f = Float.NaN;
        this.f39782g = Float.NaN;
        this.f39783h = Float.NaN;
        this.f39784i = Float.NaN;
        this.f39785j = Float.NaN;
        this.f39786k = Float.NaN;
        this.f39787l = Float.NaN;
        this.f39788m = Float.NaN;
        this.f39789n = Float.NaN;
        this.f39790o = Float.NaN;
        this.f39791p = Float.NaN;
        this.f39792q = Float.NaN;
        this.f39793r = 0;
        this.f39794s = new HashMap<>();
        this.f39795t = null;
    }

    private static void a(StringBuilder sb2, String str, float f10) {
        if (Float.isNaN(f10)) {
            return;
        }
        sb2.append(str);
        sb2.append(": ");
        sb2.append(f10);
        sb2.append(",\n");
    }

    private static void b(StringBuilder sb2, String str, int i10) {
        androidx.compose.runtime.composer.gapbuffer.changelist.l.a(sb2, str, ": ", i10, ",\n");
    }

    private static float o(float f10, float f11, float f12, float f13) {
        boolean zIsNaN = Float.isNaN(f10);
        boolean zIsNaN2 = Float.isNaN(f11);
        if (zIsNaN && zIsNaN2) {
            return Float.NaN;
        }
        if (zIsNaN) {
            f10 = f12;
        }
        if (zIsNaN2) {
            f11 = f12;
        }
        return androidx.appcompat.graphics.drawable.d.a(f11, f10, f13, f10);
    }

    public static void p(int i10, int i11, v vVar, v vVar2, v vVar3, t tVar, float f10) {
        int i12;
        int i13;
        int i14;
        float f11;
        int i15;
        float f12;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        float f13 = 100.0f * f10;
        int i21 = (int) f13;
        int i22 = vVar2.f39777b;
        int i23 = vVar2.f39778c;
        int i24 = vVar3.f39777b;
        int i25 = vVar3.f39778c;
        int i26 = vVar2.f39779d - i22;
        int i27 = vVar2.f39780e - i23;
        int i28 = vVar3.f39779d - i24;
        int i29 = vVar3.f39780e - i25;
        int i30 = i22;
        float f14 = vVar2.f39791p;
        float f15 = vVar3.f39791p;
        if (vVar2.f39793r == 8) {
            int i31 = i30 - ((int) (i28 / 2.0f));
            i14 = i23 - ((int) (i29 / 2.0f));
            if (Float.isNaN(f14)) {
                i12 = i29;
                i30 = i31;
                i13 = i28;
                f11 = 0.0f;
            } else {
                i30 = i31;
                i13 = i28;
                f11 = f14;
                i12 = i29;
            }
        } else {
            i12 = i29;
            i29 = i27;
            i13 = i26;
            i14 = i23;
            f11 = f14;
        }
        if (vVar3.f39793r == 8) {
            i24 -= (int) (i13 / 2.0f);
            i25 -= (int) (i29 / 2.0f);
            if (Float.isNaN(f15)) {
                i15 = i29;
                i28 = i13;
                f15 = 0.0f;
            } else {
                i15 = i29;
                i28 = i13;
            }
        } else {
            i15 = i12;
        }
        if (Float.isNaN(f11) && !Float.isNaN(f15)) {
            f11 = 1.0f;
        }
        if (!Float.isNaN(f11) && Float.isNaN(f15)) {
            f15 = 1.0f;
        }
        int i32 = i24;
        float f16 = vVar2.f39793r == 4 ? 0.0f : f11;
        int i33 = i25;
        float f17 = vVar3.f39793r == 4 ? 0.0f : f15;
        if (vVar.f39776a == null || !tVar.W()) {
            f12 = f10;
            i16 = i32;
            i17 = i33;
            i18 = i14;
        } else {
            t.a aVarC = tVar.C(vVar.f39776a.f40023o, i21);
            int i34 = i14;
            t.a aVarB = tVar.B(vVar.f39776a.f40023o, i21);
            if (aVarC == aVarB) {
                aVarB = null;
            }
            if (aVarC != null) {
                i30 = (int) (aVarC.f39732d * i10);
                i18 = (int) (aVarC.f39733e * i11);
                i19 = aVarC.f39729a;
            } else {
                i19 = 0;
                i18 = i34;
            }
            if (aVarB != null) {
                i16 = (int) (aVarB.f39732d * i10);
                i17 = (int) (aVarB.f39733e * i11);
                i20 = aVarB.f39729a;
            } else {
                i20 = 100;
                i16 = i32;
                i17 = i33;
            }
            f12 = (f13 - i19) / (i20 - i19);
        }
        int i35 = i30;
        vVar.f39776a = vVar2.f39776a;
        int i36 = (int) (((i16 - i35) * f12) + i35);
        vVar.f39777b = i36;
        int i37 = (int) ((f12 * (i17 - i18)) + i18);
        vVar.f39778c = i37;
        float f18 = 1.0f - f10;
        vVar.f39779d = i36 + ((int) ((i28 * f10) + (i13 * f18)));
        vVar.f39780e = i37 + ((int) ((i15 * f10) + (f18 * i29)));
        vVar.f39781f = o(vVar2.f39781f, vVar3.f39781f, 0.5f, f10);
        vVar.f39782g = o(vVar2.f39782g, vVar3.f39782g, 0.5f, f10);
        vVar.f39783h = o(vVar2.f39783h, vVar3.f39783h, 0.0f, f10);
        vVar.f39784i = o(vVar2.f39784i, vVar3.f39784i, 0.0f, f10);
        vVar.f39785j = o(vVar2.f39785j, vVar3.f39785j, 0.0f, f10);
        vVar.f39789n = o(vVar2.f39789n, vVar3.f39789n, 1.0f, f10);
        vVar.f39790o = o(vVar2.f39790o, vVar3.f39790o, 1.0f, f10);
        vVar.f39786k = o(vVar2.f39786k, vVar3.f39786k, 0.0f, f10);
        vVar.f39787l = o(vVar2.f39787l, vVar3.f39787l, 0.0f, f10);
        vVar.f39788m = o(vVar2.f39788m, vVar3.f39788m, 0.0f, f10);
        vVar.f39791p = o(f16, f17, 1.0f, f10);
        Set<String> setKeySet = vVar3.f39794s.keySet();
        vVar.f39794s.clear();
        for (String str : setKeySet) {
            if (vVar2.f39794s.containsKey(str)) {
                androidx.constraintlayout.core.motion.b bVar = vVar2.f39794s.get(str);
                androidx.constraintlayout.core.motion.b bVar2 = vVar3.f39794s.get(str);
                androidx.constraintlayout.core.motion.b bVar3 = new androidx.constraintlayout.core.motion.b(bVar);
                vVar.f39794s.put(str, bVar3);
                if (bVar.r() == 1) {
                    bVar3.y(Float.valueOf(o(bVar.n(), bVar2.n(), 0.0f, f10)));
                } else {
                    int iR = bVar.r();
                    float[] fArr = new float[iR];
                    float[] fArr2 = new float[iR];
                    bVar.o(fArr);
                    bVar2.o(fArr2);
                    for (int i38 = 0; i38 < iR; i38++) {
                        fArr[i38] = o(fArr[i38], fArr2[i38], 0.0f, f10);
                        bVar3.z(fArr);
                    }
                }
            }
        }
    }

    private void w(StringBuilder sb2, d.a aVar) {
        androidx.constraintlayout.core.widgets.d dVarR = this.f39776a.r(aVar);
        if (dVarR == null || dVarR.f39965f == null) {
            return;
        }
        sb2.append("Anchor");
        sb2.append(aVar.name());
        sb2.append(": ['");
        String str = dVarR.f39965f.i().f40023o;
        if (str == null) {
            str = "#PARENT";
        }
        sb2.append(str);
        sb2.append("', '");
        sb2.append(dVarR.f39965f.l().name());
        sb2.append("', '");
        sb2.append(dVarR.f39966g);
        sb2.append("'],\n");
    }

    public void A(String str, int i10, boolean z10) {
        if (this.f39794s.containsKey(str)) {
            this.f39794s.get(str).t(z10);
        } else {
            this.f39794s.put(str, new androidx.constraintlayout.core.motion.b(str, i10, z10));
        }
    }

    public void B(androidx.constraintlayout.core.motion.a aVar, float[] fArr) {
    }

    void C(androidx.constraintlayout.core.motion.utils.u uVar) {
        this.f39796u = uVar;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public boolean D(String str, androidx.constraintlayout.core.parser.e eVar) throws CLParsingException {
        str.getClass();
        byte b10 = -1;
        switch (str.hashCode()) {
            case -1881940865:
                if (str.equals("phone_orientation")) {
                    b10 = 0;
                }
                break;
            case -1383228885:
                if (str.equals("bottom")) {
                    b10 = 1;
                }
                break;
            case -1349088399:
                if (str.equals("custom")) {
                    b10 = 2;
                }
                break;
            case -1249320806:
                if (str.equals("rotationX")) {
                    b10 = 3;
                }
                break;
            case -1249320805:
                if (str.equals("rotationY")) {
                    b10 = 4;
                }
                break;
            case -1249320804:
                if (str.equals("rotationZ")) {
                    b10 = 5;
                }
                break;
            case -1225497657:
                if (str.equals("translationX")) {
                    b10 = 6;
                }
                break;
            case -1225497656:
                if (str.equals("translationY")) {
                    b10 = 7;
                }
                break;
            case -1225497655:
                if (str.equals("translationZ")) {
                    b10 = 8;
                }
                break;
            case -987906986:
                if (str.equals("pivotX")) {
                    b10 = 9;
                }
                break;
            case -987906985:
                if (str.equals("pivotY")) {
                    b10 = 10;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    b10 = com.google.common.base.c.f81822m;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    b10 = com.google.common.base.c.f81823n;
                }
                break;
            case 115029:
                if (str.equals("top")) {
                    b10 = 13;
                }
                break;
            case 3317767:
                if (str.equals("left")) {
                    b10 = com.google.common.base.c.f81825p;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    b10 = com.google.common.base.c.f81826q;
                }
                break;
            case 108511772:
                if (str.equals("right")) {
                    b10 = com.google.common.base.c.f81827r;
                }
                break;
            case 642850769:
                if (str.equals("interpolatedPos")) {
                    b10 = 17;
                }
                break;
        }
        switch (b10) {
            case 0:
                f39775v = eVar.l();
                return true;
            case 1:
                this.f39780e = eVar.m();
                return true;
            case 2:
                s(eVar);
                return true;
            case 3:
                this.f39783h = eVar.l();
                return true;
            case 4:
                this.f39784i = eVar.l();
                return true;
            case 5:
                this.f39785j = eVar.l();
                return true;
            case 6:
                this.f39786k = eVar.l();
                return true;
            case 7:
                this.f39787l = eVar.l();
                return true;
            case 8:
                this.f39788m = eVar.l();
                return true;
            case 9:
                this.f39781f = eVar.l();
                return true;
            case 10:
                this.f39782g = eVar.l();
                return true;
            case 11:
                this.f39789n = eVar.l();
                return true;
            case 12:
                this.f39790o = eVar.l();
                return true;
            case 13:
                this.f39778c = eVar.m();
                return true;
            case 14:
                this.f39777b = eVar.m();
                return true;
            case 15:
                this.f39791p = eVar.l();
                return true;
            case 16:
                this.f39779d = eVar.m();
                return true;
            case 17:
                this.f39792q = eVar.l();
                return true;
            default:
                return false;
        }
    }

    public v E() {
        androidx.constraintlayout.core.widgets.e eVar = this.f39776a;
        if (eVar != null) {
            this.f39777b = eVar.L();
            this.f39778c = this.f39776a.e0();
            this.f39779d = this.f39776a.X();
            this.f39780e = this.f39776a.v();
            G(this.f39776a.f40021n);
        }
        return this;
    }

    public v F(androidx.constraintlayout.core.widgets.e eVar) {
        if (eVar == null) {
            return this;
        }
        this.f39776a = eVar;
        E();
        return this;
    }

    public void G(v vVar) {
        if (vVar == null) {
            return;
        }
        this.f39781f = vVar.f39781f;
        this.f39782g = vVar.f39782g;
        this.f39783h = vVar.f39783h;
        this.f39784i = vVar.f39784i;
        this.f39785j = vVar.f39785j;
        this.f39786k = vVar.f39786k;
        this.f39787l = vVar.f39787l;
        this.f39788m = vVar.f39788m;
        this.f39789n = vVar.f39789n;
        this.f39790o = vVar.f39790o;
        this.f39791p = vVar.f39791p;
        this.f39793r = vVar.f39793r;
        C(vVar.f39796u);
        this.f39794s.clear();
        for (androidx.constraintlayout.core.motion.b bVar : vVar.f39794s.values()) {
            this.f39794s.put(bVar.k(), bVar.d());
        }
    }

    public int H() {
        return Math.max(0, this.f39779d - this.f39777b);
    }

    public void c(String str, int i10) {
        y(str, v.b.f39385l, i10);
    }

    public void d(String str, float f10) {
        x(str, v.b.f39384k, f10);
    }

    public float e() {
        return ((this.f39779d - r0) / 2.0f) + this.f39777b;
    }

    public float f() {
        return ((this.f39780e - r0) / 2.0f) + this.f39778c;
    }

    public boolean g(@o0 String str) {
        return this.f39794s.containsKey(str);
    }

    public androidx.constraintlayout.core.motion.b h(String str) {
        return this.f39794s.get(str);
    }

    public Set<String> i() {
        return this.f39794s.keySet();
    }

    public int j(String str) {
        if (this.f39794s.containsKey(str)) {
            return this.f39794s.get(str).g();
        }
        return -21880;
    }

    public float k(String str) {
        if (this.f39794s.containsKey(str)) {
            return this.f39794s.get(str).h();
        }
        return Float.NaN;
    }

    public String l() {
        androidx.constraintlayout.core.widgets.e eVar = this.f39776a;
        return eVar == null ? "unknown" : eVar.f40023o;
    }

    public androidx.constraintlayout.core.motion.utils.u m() {
        return this.f39796u;
    }

    public int n() {
        return Math.max(0, this.f39780e - this.f39778c);
    }

    public boolean q() {
        return Float.isNaN(this.f39783h) && Float.isNaN(this.f39784i) && Float.isNaN(this.f39785j) && Float.isNaN(this.f39786k) && Float.isNaN(this.f39787l) && Float.isNaN(this.f39788m) && Float.isNaN(this.f39789n) && Float.isNaN(this.f39790o) && Float.isNaN(this.f39791p);
    }

    void r(String str) {
        String strA;
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        StringBuilder sbA = androidx.camera.core.processing.util.e.a(".(" + stackTraceElement.getFileName() + ":" + stackTraceElement.getLineNumber() + ") " + stackTraceElement.getMethodName(), " ");
        sbA.append(hashCode() % 1000);
        String string = sbA.toString();
        if (this.f39776a != null) {
            StringBuilder sbA2 = androidx.camera.core.processing.util.e.a(string, "/");
            sbA2.append(this.f39776a.hashCode() % 1000);
            strA = sbA2.toString();
        } else {
            strA = androidx.camera.core.k.a(string, "/NULL");
        }
        System.out.println(strA + " " + str);
    }

    void s(androidx.constraintlayout.core.parser.e eVar) throws CLParsingException {
        androidx.constraintlayout.core.parser.h hVar = (androidx.constraintlayout.core.parser.h) eVar;
        int size = hVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            androidx.constraintlayout.core.parser.e eVarD0 = ((androidx.constraintlayout.core.parser.f) hVar.U(i10)).D0();
            String strE = eVarD0.e();
            if (strE.matches("#[0-9a-fA-F]+")) {
                y(this.f39795t, v.b.f39385l, Integer.parseInt(strE.substring(1), 16));
            } else if (eVarD0 instanceof androidx.constraintlayout.core.parser.g) {
                x(this.f39795t, v.b.f39384k, eVarD0.l());
            } else {
                z(this.f39795t, v.b.f39386m, strE);
            }
        }
    }

    void t() {
        String strA;
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        StringBuilder sbA = androidx.camera.core.processing.util.e.a(".(" + stackTraceElement.getFileName() + ":" + stackTraceElement.getLineNumber() + ") " + stackTraceElement.getMethodName(), " ");
        sbA.append(hashCode() % 1000);
        String string = sbA.toString();
        if (this.f39776a != null) {
            StringBuilder sbA2 = androidx.camera.core.processing.util.e.a(string, "/");
            sbA2.append(this.f39776a.hashCode() % 1000);
            sbA2.append(" ");
            strA = sbA2.toString();
        } else {
            strA = androidx.camera.core.k.a(string, "/NULL ");
        }
        HashMap<String, androidx.constraintlayout.core.motion.b> map = this.f39794s;
        if (map != null) {
            for (String str : map.keySet()) {
                PrintStream printStream = System.out;
                StringBuilder sbA3 = ob.a(strA);
                sbA3.append(this.f39794s.get(str).toString());
                printStream.println(sbA3.toString());
            }
        }
    }

    public StringBuilder u(StringBuilder sb2) {
        return v(sb2, false);
    }

    public StringBuilder v(StringBuilder sb2, boolean z10) {
        sb2.append("{\n");
        b(sb2, "left", this.f39777b);
        b(sb2, "top", this.f39778c);
        b(sb2, "right", this.f39779d);
        b(sb2, "bottom", this.f39780e);
        a(sb2, "pivotX", this.f39781f);
        a(sb2, "pivotY", this.f39782g);
        a(sb2, "rotationX", this.f39783h);
        a(sb2, "rotationY", this.f39784i);
        a(sb2, "rotationZ", this.f39785j);
        a(sb2, "translationX", this.f39786k);
        a(sb2, "translationY", this.f39787l);
        a(sb2, "translationZ", this.f39788m);
        a(sb2, "scaleX", this.f39789n);
        a(sb2, "scaleY", this.f39790o);
        a(sb2, "alpha", this.f39791p);
        b(sb2, "visibility", this.f39793r);
        a(sb2, "interpolatedPos", this.f39792q);
        if (this.f39776a != null) {
            for (d.a aVar : d.a.values()) {
                w(sb2, aVar);
            }
        }
        if (z10) {
            a(sb2, "phone_orientation", f39775v);
        }
        if (z10) {
            a(sb2, "phone_orientation", f39775v);
        }
        if (this.f39794s.size() != 0) {
            sb2.append("custom : {\n");
            for (String str : this.f39794s.keySet()) {
                androidx.constraintlayout.core.motion.b bVar = this.f39794s.get(str);
                sb2.append(str);
                sb2.append(": ");
                switch (bVar.m()) {
                    case 900:
                        sb2.append(bVar.i());
                        sb2.append(",\n");
                        break;
                    case v.b.f39384k /* 901 */:
                    case v.b.f39388o /* 905 */:
                        sb2.append(bVar.h());
                        sb2.append(",\n");
                        break;
                    case v.b.f39385l /* 902 */:
                        sb2.append("'");
                        sb2.append(androidx.constraintlayout.core.motion.b.c(bVar.i()));
                        sb2.append("',\n");
                        break;
                    case v.b.f39386m /* 903 */:
                        sb2.append("'");
                        sb2.append(bVar.l());
                        sb2.append("',\n");
                        break;
                    case v.b.f39387n /* 904 */:
                        sb2.append("'");
                        sb2.append(bVar.f());
                        sb2.append("',\n");
                        break;
                }
            }
            sb2.append("}\n");
        }
        sb2.append("}\n");
        return sb2;
    }

    public void x(String str, int i10, float f10) {
        if (this.f39794s.containsKey(str)) {
            this.f39794s.get(str).u(f10);
        } else {
            this.f39794s.put(str, new androidx.constraintlayout.core.motion.b(str, i10, f10));
        }
    }

    public void y(String str, int i10, int i11) {
        if (this.f39794s.containsKey(str)) {
            this.f39794s.get(str).v(i11);
        } else {
            this.f39794s.put(str, new androidx.constraintlayout.core.motion.b(str, i10, i11));
        }
    }

    public void z(String str, int i10, String str2) {
        if (this.f39794s.containsKey(str)) {
            this.f39794s.get(str).x(str2);
        } else {
            this.f39794s.put(str, new androidx.constraintlayout.core.motion.b(str, i10, str2));
        }
    }

    public v(androidx.constraintlayout.core.widgets.e eVar) {
        this.f39776a = null;
        this.f39777b = 0;
        this.f39778c = 0;
        this.f39779d = 0;
        this.f39780e = 0;
        this.f39781f = Float.NaN;
        this.f39782g = Float.NaN;
        this.f39783h = Float.NaN;
        this.f39784i = Float.NaN;
        this.f39785j = Float.NaN;
        this.f39786k = Float.NaN;
        this.f39787l = Float.NaN;
        this.f39788m = Float.NaN;
        this.f39789n = Float.NaN;
        this.f39790o = Float.NaN;
        this.f39791p = Float.NaN;
        this.f39792q = Float.NaN;
        this.f39793r = 0;
        this.f39794s = new HashMap<>();
        this.f39795t = null;
        this.f39776a = eVar;
    }

    public v(v vVar) {
        this.f39776a = null;
        this.f39777b = 0;
        this.f39778c = 0;
        this.f39779d = 0;
        this.f39780e = 0;
        this.f39781f = Float.NaN;
        this.f39782g = Float.NaN;
        this.f39783h = Float.NaN;
        this.f39784i = Float.NaN;
        this.f39785j = Float.NaN;
        this.f39786k = Float.NaN;
        this.f39787l = Float.NaN;
        this.f39788m = Float.NaN;
        this.f39789n = Float.NaN;
        this.f39790o = Float.NaN;
        this.f39791p = Float.NaN;
        this.f39792q = Float.NaN;
        this.f39793r = 0;
        this.f39794s = new HashMap<>();
        this.f39795t = null;
        this.f39776a = vVar.f39776a;
        this.f39777b = vVar.f39777b;
        this.f39778c = vVar.f39778c;
        this.f39779d = vVar.f39779d;
        this.f39780e = vVar.f39780e;
        G(vVar);
    }
}
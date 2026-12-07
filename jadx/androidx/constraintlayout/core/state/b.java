package androidx.constraintlayout.core.state;

import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.constraintlayout.core.motion.utils.v;
import androidx.constraintlayout.core.parser.CLParsingException;
import androidx.constraintlayout.core.state.k;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: ConstraintSetParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f39611a = false;

    /* JADX INFO: compiled from: ConstraintSetParser.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f39612a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f39613b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        HashMap<String, String> f39614c;

        a(String str, String str2, HashMap<String, String> map) {
            this.f39612a = str;
            this.f39613b = str2;
            this.f39614c = map;
        }

        public String a() {
            return this.f39612a;
        }

        public HashMap<String, String> b() {
            return this.f39614c;
        }

        public String c() {
            return this.f39613b;
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.core.state.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ConstraintSetParser.java */
    static class C0315b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f39615a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f39616b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f39617c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        String f39619e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        String f39620f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        float f39622h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        float f39623i;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f39618d = false;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        float f39621g = 0.0f;

        C0315b(float f10, float f11, float f12, String str, String str2) {
            this.f39615a = f10;
            this.f39616b = f11;
            this.f39617c = f12;
            this.f39619e = str == null ? "" : str;
            this.f39620f = str2 == null ? "" : str2;
            this.f39623i = f11;
            this.f39622h = f10;
        }

        public ArrayList<String> a() {
            ArrayList<String> arrayList = new ArrayList<>();
            int i10 = (int) this.f39622h;
            int i11 = (int) this.f39623i;
            int i12 = i10;
            while (i10 <= i11) {
                arrayList.add(this.f39619e + i12 + this.f39620f);
                i12 += (int) this.f39617c;
                i10++;
            }
            return arrayList;
        }

        @Override // androidx.constraintlayout.core.state.b.c
        public float value() {
            float f10 = this.f39621g;
            if (f10 >= this.f39623i) {
                this.f39618d = true;
            }
            if (!this.f39618d) {
                this.f39621g = f10 + this.f39617c;
            }
            return this.f39621g;
        }
    }

    /* JADX INFO: compiled from: ConstraintSetParser.java */
    interface c {
        float value();
    }

    /* JADX INFO: compiled from: ConstraintSetParser.java */
    static class d implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f39624a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f39625b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f39626c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f39627d = false;

        d(float f10, float f11) {
            this.f39624a = f10;
            this.f39625b = f11;
            this.f39626c = f10;
        }

        @Override // androidx.constraintlayout.core.state.b.c
        public float value() {
            if (!this.f39627d) {
                this.f39626c += this.f39625b;
            }
            return this.f39626c;
        }
    }

    /* JADX INFO: compiled from: ConstraintSetParser.java */
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        HashMap<String, Integer> f39628a = new HashMap<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        HashMap<String, c> f39629b = new HashMap<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        HashMap<String, ArrayList<String>> f39630c = new HashMap<>();

        float a(Object obj) {
            if (!(obj instanceof androidx.constraintlayout.core.parser.j)) {
                if (obj instanceof androidx.constraintlayout.core.parser.g) {
                    return ((androidx.constraintlayout.core.parser.g) obj).l();
                }
                return 0.0f;
            }
            String strE = ((androidx.constraintlayout.core.parser.j) obj).e();
            if (this.f39629b.containsKey(strE)) {
                return this.f39629b.get(strE).value();
            }
            if (this.f39628a.containsKey(strE)) {
                return this.f39628a.get(strE).floatValue();
            }
            return 0.0f;
        }

        ArrayList<String> b(String str) {
            if (this.f39630c.containsKey(str)) {
                return this.f39630c.get(str);
            }
            return null;
        }

        void c(String str, float f10, float f11) {
            if (this.f39629b.containsKey(str) && (this.f39629b.get(str) instanceof g)) {
                return;
            }
            this.f39629b.put(str, new d(f10, f11));
        }

        void d(String str, float f10, float f11, float f12, String str2, String str3) {
            if (this.f39629b.containsKey(str) && (this.f39629b.get(str) instanceof g)) {
                return;
            }
            C0315b c0315b = new C0315b(f10, f11, f12, str2, str3);
            this.f39629b.put(str, c0315b);
            this.f39630c.put(str, c0315b.a());
        }

        void e(String str, int i10) {
            this.f39628a.put(str, Integer.valueOf(i10));
        }

        void f(String str, ArrayList<String> arrayList) {
            this.f39630c.put(str, arrayList);
        }

        public void g(String str, float f10) {
            this.f39629b.put(str, new g(f10));
        }
    }

    /* JADX INFO: compiled from: ConstraintSetParser.java */
    public enum f {
        NONE,
        SHOW_ALL,
        UNKNOWN
    }

    /* JADX INFO: compiled from: ConstraintSetParser.java */
    static class g implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f39631a;

        g(float f10) {
            this.f39631a = f10;
        }

        @Override // androidx.constraintlayout.core.state.b.c
        public float value() {
            return this.f39631a;
        }
    }

    private static void A(k kVar, e eVar, androidx.constraintlayout.core.parser.h hVar) throws CLParsingException {
        ArrayList<String> arrayListW0 = hVar.w0();
        int size = arrayListW0.size();
        int i10 = 0;
        while (i10 < size) {
            String str = arrayListW0.get(i10);
            i10++;
            String str2 = str;
            androidx.constraintlayout.core.parser.e eVarX = hVar.X(str2);
            if (eVarX instanceof androidx.constraintlayout.core.parser.g) {
                eVar.e(str2, eVarX.m());
            } else if (eVarX instanceof androidx.constraintlayout.core.parser.h) {
                androidx.constraintlayout.core.parser.h hVar2 = (androidx.constraintlayout.core.parser.h) eVarX;
                if (hVar2.v0("from") && hVar2.v0("to")) {
                    eVar.d(str2, eVar.a(hVar2.X("from")), eVar.a(hVar2.X("to")), 1.0f, hVar2.u0("prefix"), hVar2.u0("postfix"));
                } else if (hVar2.v0("from") && hVar2.v0("step")) {
                    eVar.c(str2, eVar.a(hVar2.X("from")), eVar.a(hVar2.X("step")));
                } else if (hVar2.v0("ids")) {
                    androidx.constraintlayout.core.parser.a aVarA0 = hVar2.a0("ids");
                    ArrayList<String> arrayList = new ArrayList<>();
                    for (int i11 = 0; i11 < aVarA0.size(); i11++) {
                        arrayList.add(aVarA0.q0(i11));
                    }
                    eVar.f(str2, arrayList);
                } else if (hVar2.v0("tag")) {
                    eVar.f(str2, kVar.p(hVar2.r0("tag")));
                }
            }
        }
    }

    static void B(k kVar, e eVar, androidx.constraintlayout.core.state.a aVar, androidx.constraintlayout.core.parser.h hVar) throws CLParsingException {
        if (aVar.Y() == null) {
            aVar.A0(androidx.constraintlayout.core.state.e.s());
        }
        if (aVar.G() == null) {
            aVar.t0(androidx.constraintlayout.core.state.e.s());
        }
        ArrayList<String> arrayListW0 = hVar.w0();
        int size = arrayListW0.size();
        int i10 = 0;
        while (i10 < size) {
            String str = arrayListW0.get(i10);
            i10++;
            a(kVar, eVar, aVar, hVar, str);
        }
    }

    static void C(k kVar, e eVar, String str, androidx.constraintlayout.core.parser.h hVar) throws CLParsingException {
        B(kVar, eVar, kVar.f(str), hVar);
    }

    @c1({c1.a.LIBRARY_GROUP})
    public static void D(@o0 androidx.constraintlayout.core.parser.h hVar, @o0 k kVar, @o0 e eVar) throws CLParsingException {
        String str;
        androidx.constraintlayout.core.parser.e eVarX;
        ArrayList<String> arrayListW0 = hVar.w0();
        int size = arrayListW0.size();
        int i10 = 0;
        while (i10 < size) {
            String str2 = arrayListW0.get(i10);
            i10++;
            str = str2;
            eVarX = hVar.X(str);
            str.getClass();
            switch (str) {
                case "Helpers":
                    if (eVarX instanceof androidx.constraintlayout.core.parser.a) {
                        u(kVar, eVar, (androidx.constraintlayout.core.parser.a) eVarX);
                        break;
                    } else {
                        break;
                    }
                    break;
                case "Generate":
                    if (eVarX instanceof androidx.constraintlayout.core.parser.h) {
                        p(kVar, eVar, (androidx.constraintlayout.core.parser.h) eVarX);
                        break;
                    } else {
                        break;
                    }
                    break;
                case "Variables":
                    if (eVarX instanceof androidx.constraintlayout.core.parser.h) {
                        A(kVar, eVar, (androidx.constraintlayout.core.parser.h) eVarX);
                        break;
                    } else {
                        break;
                    }
                    break;
                default:
                    if (eVarX instanceof androidx.constraintlayout.core.parser.h) {
                        androidx.constraintlayout.core.parser.h hVar2 = (androidx.constraintlayout.core.parser.h) eVarX;
                        String strC = c(hVar2);
                        if (strC != null) {
                            switch (strC) {
                                case "vGuideline":
                                    s(1, kVar, str, hVar2);
                                    break;
                                case "column":
                                case "row":
                                case "grid":
                                    q(strC, kVar, str, eVar, hVar2);
                                    break;
                                case "hChain":
                                case "vChain":
                                    g(strC, kVar, str, eVar, hVar2);
                                    break;
                                case "barrier":
                                    e(kVar, str, hVar2);
                                    break;
                                case "hFlow":
                                case "vFlow":
                                    o(strC, kVar, str, eVar, hVar2);
                                    break;
                                case "hGuideline":
                                    s(0, kVar, str, hVar2);
                                    break;
                            }
                        } else {
                            C(kVar, eVar, str, hVar2);
                            break;
                        }
                    } else {
                        if (eVarX instanceof androidx.constraintlayout.core.parser.g) {
                            eVar.e(str, eVarX.m());
                        }
                        break;
                    }
                    break;
            }
        }
    }

    private static float E(k kVar, float f10) {
        return kVar.k().a(f10);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    static void a(k kVar, e eVar, androidx.constraintlayout.core.state.a aVar, androidx.constraintlayout.core.parser.h hVar, String str) throws CLParsingException {
        byte b10;
        str.getClass();
        switch (str.hashCode()) {
            case -1448775240:
                b10 = !str.equals("centerVertically") ? (byte) -1 : (byte) 0;
                break;
            case -1364013995:
                b10 = !str.equals("center") ? (byte) -1 : (byte) 1;
                break;
            case -1349088399:
                b10 = !str.equals("custom") ? (byte) -1 : (byte) 2;
                break;
            case -1249320806:
                b10 = !str.equals("rotationX") ? (byte) -1 : (byte) 3;
                break;
            case -1249320805:
                b10 = !str.equals("rotationY") ? (byte) -1 : (byte) 4;
                break;
            case -1249320804:
                b10 = !str.equals("rotationZ") ? (byte) -1 : (byte) 5;
                break;
            case -1225497657:
                b10 = !str.equals("translationX") ? (byte) -1 : (byte) 6;
                break;
            case -1225497656:
                b10 = !str.equals("translationY") ? (byte) -1 : (byte) 7;
                break;
            case -1225497655:
                b10 = !str.equals("translationZ") ? (byte) -1 : (byte) 8;
                break;
            case -1221029593:
                b10 = !str.equals("height") ? (byte) -1 : (byte) 9;
                break;
            case -1068318794:
                b10 = !str.equals("motion") ? (byte) -1 : (byte) 10;
                break;
            case -987906986:
                b10 = !str.equals("pivotX") ? (byte) -1 : com.google.common.base.c.f81822m;
                break;
            case -987906985:
                b10 = !str.equals("pivotY") ? (byte) -1 : com.google.common.base.c.f81823n;
                break;
            case -908189618:
                b10 = !str.equals("scaleX") ? (byte) -1 : (byte) 13;
                break;
            case -908189617:
                b10 = !str.equals("scaleY") ? (byte) -1 : com.google.common.base.c.f81825p;
                break;
            case -247669061:
                b10 = !str.equals("hRtlBias") ? (byte) -1 : com.google.common.base.c.f81826q;
                break;
            case -61505906:
                b10 = !str.equals("vWeight") ? (byte) -1 : com.google.common.base.c.f81827r;
                break;
            case 92909918:
                b10 = !str.equals("alpha") ? (byte) -1 : (byte) 17;
                break;
            case 98116417:
                b10 = !str.equals("hBias") ? (byte) -1 : com.google.common.base.c.f81830u;
                break;
            case 111045711:
                b10 = !str.equals("vBias") ? (byte) -1 : (byte) 19;
                break;
            case 113126854:
                b10 = !str.equals("width") ? (byte) -1 : com.google.common.base.c.f81833x;
                break;
            case 398344448:
                b10 = !str.equals("hWeight") ? (byte) -1 : com.google.common.base.c.f81834y;
                break;
            case 1404070310:
                b10 = !str.equals("centerHorizontally") ? (byte) -1 : com.google.common.base.c.f81835z;
                break;
            case 1941332754:
                b10 = !str.equals("visibility") ? (byte) -1 : com.google.common.base.c.A;
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
                String strR0 = hVar.r0(str);
                boolean zEquals = strR0.equals("parent");
                Object obj = strR0;
                if (zEquals) {
                    obj = k.f39698o;
                }
                androidx.constraintlayout.core.state.a aVarF = kVar.f(obj);
                aVar.H0(aVarF);
                aVar.q(aVarF);
                break;
            case 1:
                String strR02 = hVar.r0(str);
                androidx.constraintlayout.core.state.a aVarF2 = strR02.equals("parent") ? kVar.f(k.f39698o) : kVar.f(strR02);
                aVar.D0(aVarF2);
                aVar.C(aVarF2);
                aVar.H0(aVarF2);
                aVar.q(aVarF2);
                break;
            case 2:
                k(hVar, aVar, str);
                break;
            case 3:
                aVar.n0(eVar.a(hVar.X(str)));
                break;
            case 4:
                aVar.o0(eVar.a(hVar.X(str)));
                break;
            case 5:
                aVar.p0(eVar.a(hVar.X(str)));
                break;
            case 6:
                aVar.I0(E(kVar, eVar.a(hVar.X(str))));
                break;
            case 7:
                aVar.J0(E(kVar, eVar.a(hVar.X(str))));
                break;
            case 8:
                aVar.K0(E(kVar, eVar.a(hVar.X(str))));
                break;
            case 9:
                aVar.t0(m(hVar, str, kVar, kVar.k()));
                break;
            case 10:
                x(hVar.X(str), aVar);
                break;
            case 11:
                aVar.i0(eVar.a(hVar.X(str)));
                break;
            case 12:
                aVar.j0(eVar.a(hVar.X(str)));
                break;
            case 13:
                aVar.q0(eVar.a(hVar.X(str)));
                break;
            case 14:
                aVar.r0(eVar.a(hVar.X(str)));
                break;
            case 15:
                float fA = eVar.a(hVar.X(str));
                if (kVar.A()) {
                    fA = 1.0f - fA;
                }
                aVar.a0(fA);
                break;
            case 16:
                aVar.y0(eVar.a(hVar.X(str)));
                break;
            case 17:
                aVar.g(eVar.a(hVar.X(str)));
                break;
            case 18:
                aVar.a0(eVar.a(hVar.X(str)));
                break;
            case 19:
                aVar.M0(eVar.a(hVar.X(str)));
                break;
            case 20:
                aVar.A0(m(hVar, str, kVar, kVar.k()));
                break;
            case 21:
                aVar.v0(eVar.a(hVar.X(str)));
                break;
            case 22:
                String strR03 = hVar.r0(str);
                boolean zEquals2 = strR03.equals("parent");
                Object obj2 = strR03;
                if (zEquals2) {
                    obj2 = k.f39698o;
                }
                androidx.constraintlayout.core.state.a aVarF3 = kVar.f(obj2);
                aVar.D0(aVarF3);
                aVar.C(aVarF3);
                break;
            case 23:
                String strR04 = hVar.r0(str);
                strR04.getClass();
                switch (strR04) {
                    case "invisible":
                        aVar.N0(4);
                        aVar.g(0.0f);
                        break;
                    case "gone":
                        aVar.N0(8);
                        break;
                    case "visible":
                        aVar.N0(0);
                        break;
                }
                break;
            default:
                i(kVar, eVar, hVar, aVar, str);
                break;
        }
    }

    private static int b(String str, String... strArr) {
        for (int i10 = 0; i10 < strArr.length; i10++) {
            if (strArr[i10].equals(str)) {
                return i10;
            }
        }
        return -1;
    }

    static String c(androidx.constraintlayout.core.parser.h hVar) throws CLParsingException {
        ArrayList<String> arrayListW0 = hVar.w0();
        int size = arrayListW0.size();
        int i10 = 0;
        while (i10 < size) {
            String str = arrayListW0.get(i10);
            i10++;
            if (str.equals("type")) {
                return hVar.r0("type");
            }
        }
        return null;
    }

    static void d(androidx.constraintlayout.core.parser.h hVar, String str, androidx.constraintlayout.core.parser.h hVar2) throws CLParsingException {
        if (!hVar.v0(str)) {
            hVar.x0(str, hVar2);
            return;
        }
        androidx.constraintlayout.core.parser.h hVarM0 = hVar.m0(str);
        ArrayList<String> arrayListW0 = hVar2.w0();
        int size = arrayListW0.size();
        int i10 = 0;
        while (i10 < size) {
            String str2 = arrayListW0.get(i10);
            i10++;
            String str3 = str2;
            if (str3.equals("clear")) {
                androidx.constraintlayout.core.parser.a aVarA0 = hVar2.a0("clear");
                for (int i11 = 0; i11 < aVarA0.size(); i11++) {
                    String strS0 = aVarA0.s0(i11);
                    if (strS0 != null) {
                        switch (strS0) {
                            case "transforms":
                                hVarM0.A0("visibility");
                                hVarM0.A0("alpha");
                                hVarM0.A0("pivotX");
                                hVarM0.A0("pivotY");
                                hVarM0.A0("rotationX");
                                hVarM0.A0("rotationY");
                                hVarM0.A0("rotationZ");
                                hVarM0.A0("scaleX");
                                hVarM0.A0("scaleY");
                                hVarM0.A0("translationX");
                                hVarM0.A0("translationY");
                                break;
                            case "constraints":
                                hVarM0.A0("start");
                                hVarM0.A0("end");
                                hVarM0.A0("top");
                                hVarM0.A0("bottom");
                                hVarM0.A0("baseline");
                                hVarM0.A0("center");
                                hVarM0.A0("centerHorizontally");
                                hVarM0.A0("centerVertically");
                                break;
                            case "dimensions":
                                hVarM0.A0("width");
                                hVarM0.A0("height");
                                break;
                            default:
                                hVarM0.A0(strS0);
                                break;
                        }
                    }
                }
            } else {
                hVarM0.x0(str3, hVar2.X(str3));
            }
        }
    }

    static void e(k kVar, String str, androidx.constraintlayout.core.parser.h hVar) throws CLParsingException {
        String str2;
        boolean zA = kVar.A();
        androidx.constraintlayout.core.state.helpers.c cVarB = kVar.b(str, k.c.END);
        ArrayList<String> arrayListW0 = hVar.w0();
        int size = arrayListW0.size();
        int i10 = 0;
        while (i10 < size) {
            String str3 = arrayListW0.get(i10);
            i10++;
            str2 = str3;
            str2.getClass();
            switch (str2) {
                case "margin":
                    float fI0 = hVar.i0(str2);
                    if (Float.isNaN(fI0)) {
                        break;
                    } else {
                        cVarB.f0(Float.valueOf(kVar.k().a(fI0)));
                        break;
                    }
                    break;
                case "direction":
                    String strR0 = hVar.r0(str2);
                    strR0.getClass();
                    switch (strR0) {
                        case "bottom":
                            cVarB.U0(k.c.BOTTOM);
                            break;
                        case "end":
                            if (zA) {
                                cVarB.U0(k.c.LEFT);
                                break;
                            } else {
                                cVarB.U0(k.c.RIGHT);
                                break;
                            }
                            break;
                        case "top":
                            cVarB.U0(k.c.TOP);
                            break;
                        case "left":
                            cVarB.U0(k.c.LEFT);
                            break;
                        case "right":
                            cVarB.U0(k.c.RIGHT);
                            break;
                        case "start":
                            if (zA) {
                                cVarB.U0(k.c.RIGHT);
                                break;
                            } else {
                                cVarB.U0(k.c.LEFT);
                                break;
                            }
                            break;
                    }
                    break;
                case "contains":
                    androidx.constraintlayout.core.parser.a aVarE0 = hVar.e0(str2);
                    if (aVarE0 != null) {
                        for (int i11 = 0; i11 < aVarE0.size(); i11++) {
                            cVarB.P0(kVar.f(aVarE0.U(i11).e()));
                        }
                        break;
                    } else {
                        break;
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static void f(int i10, k kVar, e eVar, androidx.constraintlayout.core.parser.a aVar) throws CLParsingException {
        String strE;
        androidx.constraintlayout.core.state.helpers.d dVarV = i10 == 0 ? kVar.v() : kVar.M();
        androidx.constraintlayout.core.parser.e eVarU = aVar.U(1);
        if (eVarU instanceof androidx.constraintlayout.core.parser.a) {
            androidx.constraintlayout.core.parser.a aVar2 = (androidx.constraintlayout.core.parser.a) eVarU;
            if (aVar2.size() < 1) {
                return;
            }
            for (int i11 = 0; i11 < aVar2.size(); i11++) {
                dVarV.P0(aVar2.q0(i11));
            }
            if (aVar.size() > 2) {
                androidx.constraintlayout.core.parser.e eVarU2 = aVar.U(2);
                if (eVarU2 instanceof androidx.constraintlayout.core.parser.h) {
                    androidx.constraintlayout.core.parser.h hVar = (androidx.constraintlayout.core.parser.h) eVarU2;
                    ArrayList<String> arrayListW0 = hVar.w0();
                    int size = arrayListW0.size();
                    int i12 = 0;
                    while (i12 < size) {
                        String str = arrayListW0.get(i12);
                        i12++;
                        String str2 = str;
                        str2.getClass();
                        if (str2.equals("style")) {
                            androidx.constraintlayout.core.parser.e eVarX = hVar.X(str2);
                            if (eVarX instanceof androidx.constraintlayout.core.parser.a) {
                                androidx.constraintlayout.core.parser.a aVar3 = (androidx.constraintlayout.core.parser.a) eVarX;
                                if (aVar3.size() > 1) {
                                    strE = aVar3.q0(0);
                                    dVarV.n(aVar3.getFloat(1));
                                } else {
                                    strE = eVarX.e();
                                }
                                strE.getClass();
                                if (strE.equals("packed")) {
                                    dVarV.e1(k.a.PACKED);
                                } else if (strE.equals("spread_inside")) {
                                    dVarV.e1(k.a.SPREAD_INSIDE);
                                } else {
                                    dVarV.e1(k.a.SPREAD);
                                }
                            }
                        } else {
                            i(kVar, eVar, hVar, dVarV, str2);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01fb  */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Unknown Source)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:390)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:23)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:370)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:85)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:33)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:23)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void g(java.lang.String r19, androidx.constraintlayout.core.state.k r20, java.lang.String r21, androidx.constraintlayout.core.state.b.e r22, androidx.constraintlayout.core.parser.h r23) throws androidx.constraintlayout.core.parser.CLParsingException {
        /*
            Method dump skipped, instruction units count: 576
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.state.b.g(java.lang.String, androidx.constraintlayout.core.state.k, java.lang.String, androidx.constraintlayout.core.state.b$e, androidx.constraintlayout.core.parser.h):void");
    }

    static long h(String str) {
        if (!str.startsWith("#")) {
            return -1L;
        }
        String strSubstring = str.substring(1);
        if (strSubstring.length() == 6) {
            strSubstring = "FF".concat(strSubstring);
        }
        return Long.parseLong(strSubstring, 16);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:53:0x00d4. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0133  */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static void i(k kVar, e eVar, androidx.constraintlayout.core.parser.h hVar, androidx.constraintlayout.core.state.a aVar, String str) throws CLParsingException {
        androidx.constraintlayout.core.state.a aVarF;
        String strS0;
        androidx.constraintlayout.core.state.a aVarF2;
        boolean z10;
        char c10;
        boolean z11;
        boolean z12;
        ?? r13;
        boolean zA = kVar.A();
        boolean z13 = !zA;
        androidx.constraintlayout.core.parser.a aVarE0 = hVar.e0(str);
        if (aVarE0 == null || aVarE0.size() <= 1) {
            String strU0 = hVar.u0(str);
            if (strU0 != null) {
                aVarF = strU0.equals("parent") ? kVar.f(k.f39698o) : kVar.f(strU0);
                str.getClass();
                switch (str) {
                    case "baseline":
                        kVar.c(aVar.getKey());
                        kVar.c(aVarF.getKey());
                        aVar.k(aVarF);
                        break;
                    case "bottom":
                        aVar.q(aVarF);
                        break;
                    case "end":
                        if (zA) {
                            aVar.c0(aVarF);
                            break;
                        } else {
                            aVar.m0(aVarF);
                            break;
                        }
                        break;
                    case "top":
                        aVar.H0(aVarF);
                        break;
                    case "start":
                        if (zA) {
                            aVar.m0(aVarF);
                            break;
                        } else {
                            aVar.c0(aVarF);
                            break;
                        }
                        break;
                }
            }
            return;
        }
        String strQ0 = aVarE0.q0(0);
        strS0 = aVarE0.s0(1);
        float fA = aVarE0.size() > 2 ? kVar.k().a(eVar.a(aVarE0.o0(2))) : 0.0f;
        float fA2 = aVarE0.size() > 3 ? kVar.k().a(eVar.a(aVarE0.o0(3))) : 0.0f;
        aVarF2 = strQ0.equals("parent") ? kVar.f(k.f39698o) : kVar.f(strQ0);
        str.getClass();
        switch (str) {
            case "baseline":
                z10 = true;
                c10 = 2;
                strS0.getClass();
                switch (strS0) {
                    case "baseline":
                        kVar.c(aVar.getKey());
                        kVar.c(aVarF2.getKey());
                        aVar.k(aVarF2);
                        break;
                    case "bottom":
                        kVar.c(aVar.getKey());
                        aVar.l(aVarF2);
                        break;
                    case "top":
                        kVar.c(aVar.getKey());
                        aVar.m(aVarF2);
                        break;
                }
                z11 = z10;
                z12 = false;
                break;
            case "circular":
                z10 = true;
                aVar.u(aVarF2, eVar.a(aVarE0.U(1)), aVarE0.size() > 2 ? kVar.k().a(eVar.a(aVarE0.o0(2))) : 0.0f);
                c10 = 2;
                z11 = z10;
                z12 = false;
                break;
            case "bottom":
                strS0.getClass();
                switch (strS0) {
                    case "baseline":
                        kVar.c(aVarF2.getKey());
                        aVar.p(aVarF2);
                        break;
                    case "bottom":
                        aVar.q(aVarF2);
                        break;
                    case "top":
                        aVar.r(aVarF2);
                        break;
                }
                z10 = true;
                c10 = 2;
                z11 = z10;
                z12 = false;
                break;
            case "end":
                z11 = zA;
                z10 = true;
                c10 = 2;
                z12 = true;
                break;
            case "top":
                strS0.getClass();
                switch (strS0) {
                    case "baseline":
                        kVar.c(aVarF2.getKey());
                        aVar.F0(aVarF2);
                        break;
                    case "bottom":
                        aVar.G0(aVarF2);
                        break;
                    case "top":
                        aVar.H0(aVarF2);
                        break;
                }
                z10 = true;
                c10 = 2;
                z11 = z10;
                z12 = false;
                break;
            case "left":
                z11 = true;
                z10 = true;
                c10 = 2;
                z12 = true;
                break;
            case "right":
                z11 = false;
                z10 = true;
                c10 = 2;
                z12 = true;
                break;
            case "start":
                z11 = z13;
                z10 = true;
                c10 = 2;
                z12 = true;
                break;
            default:
                z10 = true;
                c10 = 2;
                z11 = z10;
                z12 = false;
                break;
        }
        if (z12) {
            strS0.getClass();
            switch (strS0.hashCode()) {
                case 100571:
                    r13 = !strS0.equals("end") ? -1 : 0;
                    break;
                case 108511772:
                    if (strS0.equals("right")) {
                        r13 = z10;
                        break;
                    }
                    break;
                case 109757538:
                    if (strS0.equals("start")) {
                        r13 = c10;
                        break;
                    }
                    break;
            }
            switch (r13) {
                case 0:
                    z10 = zA;
                    break;
                case 1:
                    z10 = false;
                    break;
                case 2:
                    z10 = z13;
                    break;
            }
            if (z11) {
                if (z10) {
                    aVar.c0(aVarF2);
                } else {
                    aVar.d0(aVarF2);
                }
            } else if (z10) {
                aVar.l0(aVarF2);
            } else {
                aVar.m0(aVarF2);
            }
        }
        aVar.f0(Float.valueOf(fA)).h0(Float.valueOf(fA2));
    }

    static void j(androidx.constraintlayout.core.state.c cVar, androidx.constraintlayout.core.parser.h hVar) throws CLParsingException {
        ArrayList<String> arrayListW0 = hVar.w0();
        int size = arrayListW0.size();
        int i10 = 0;
        while (i10 < size) {
            String str = arrayListW0.get(i10);
            i10++;
            String str2 = str;
            androidx.constraintlayout.core.parser.h hVarM0 = hVar.m0(str2);
            String strU0 = hVarM0.u0("Extends");
            if (strU0 == null || strU0.isEmpty()) {
                cVar.i(str2, hVarM0.O());
            } else {
                String strX = cVar.x(strU0);
                if (strX != null) {
                    androidx.constraintlayout.core.parser.h hVarD = androidx.constraintlayout.core.parser.i.d(strX);
                    ArrayList<String> arrayListW02 = hVarM0.w0();
                    int size2 = arrayListW02.size();
                    int i11 = 0;
                    while (i11 < size2) {
                        String str3 = arrayListW02.get(i11);
                        i11++;
                        String str4 = str3;
                        androidx.constraintlayout.core.parser.e eVarX = hVarM0.X(str4);
                        if (eVarX instanceof androidx.constraintlayout.core.parser.h) {
                            d(hVarD, str4, (androidx.constraintlayout.core.parser.h) eVarX);
                        }
                    }
                    cVar.i(str2, hVarD.O());
                }
            }
        }
    }

    static void k(androidx.constraintlayout.core.parser.h hVar, androidx.constraintlayout.core.state.a aVar, String str) throws CLParsingException {
        androidx.constraintlayout.core.parser.h hVarN0 = hVar.n0(str);
        if (hVarN0 == null) {
            return;
        }
        ArrayList<String> arrayListW0 = hVarN0.w0();
        int size = arrayListW0.size();
        int i10 = 0;
        while (i10 < size) {
            String str2 = arrayListW0.get(i10);
            i10++;
            String str3 = str2;
            androidx.constraintlayout.core.parser.e eVarX = hVarN0.X(str3);
            if (eVarX instanceof androidx.constraintlayout.core.parser.g) {
                aVar.f(str3, eVarX.l());
            } else if (eVarX instanceof androidx.constraintlayout.core.parser.j) {
                long jH = h(eVarX.e());
                if (jH != -1) {
                    aVar.e(str3, (int) jH);
                }
            }
        }
    }

    public static void l(String str, ArrayList<a> arrayList) throws CLParsingException {
        androidx.constraintlayout.core.parser.h hVarD = androidx.constraintlayout.core.parser.i.d(str);
        ArrayList<String> arrayListW0 = hVarD.w0();
        if (arrayListW0.size() > 0) {
            String str2 = arrayListW0.get(0);
            androidx.constraintlayout.core.parser.e eVarX = hVarD.X(str2);
            str2.getClass();
            if (str2.equals("Design") && (eVarX instanceof androidx.constraintlayout.core.parser.h)) {
                androidx.constraintlayout.core.parser.h hVar = (androidx.constraintlayout.core.parser.h) eVarX;
                ArrayList<String> arrayListW02 = hVar.w0();
                for (int i10 = 0; i10 < arrayListW02.size(); i10++) {
                    String str3 = arrayListW02.get(i10);
                    androidx.constraintlayout.core.parser.h hVar2 = (androidx.constraintlayout.core.parser.h) hVar.X(str3);
                    System.out.printf(android.support.v4.media.d.a("element found ", str3, ""), new Object[0]);
                    String strU0 = hVar2.u0("type");
                    if (strU0 != null) {
                        HashMap map = new HashMap();
                        int size = hVar2.size();
                        for (int i11 = 0; i11 < size; i11++) {
                            androidx.constraintlayout.core.parser.f fVar = (androidx.constraintlayout.core.parser.f) hVar2.U(i10);
                            String strE = fVar.e();
                            String strE2 = fVar.D0().e();
                            if (strE2 != null) {
                                map.put(strE, strE2);
                            }
                        }
                        arrayList.add(new a(str2, strU0, map));
                    }
                }
            }
        }
    }

    static androidx.constraintlayout.core.state.e m(androidx.constraintlayout.core.parser.h hVar, String str, k kVar, androidx.constraintlayout.core.state.d dVar) throws CLParsingException {
        androidx.constraintlayout.core.parser.e eVarX = hVar.X(str);
        androidx.constraintlayout.core.state.e eVarK = androidx.constraintlayout.core.state.e.k(0);
        if (eVarX instanceof androidx.constraintlayout.core.parser.j) {
            return n(eVarX.e());
        }
        if (eVarX instanceof androidx.constraintlayout.core.parser.g) {
            return androidx.constraintlayout.core.state.e.k(kVar.g(Float.valueOf(dVar.a(hVar.h0(str)))));
        }
        if (eVarX instanceof androidx.constraintlayout.core.parser.h) {
            androidx.constraintlayout.core.parser.h hVar2 = (androidx.constraintlayout.core.parser.h) eVarX;
            String strU0 = hVar2.u0("value");
            if (strU0 != null) {
                eVarK = n(strU0);
            }
            androidx.constraintlayout.core.parser.e eVarP0 = hVar2.p0("min");
            if (eVarP0 != null) {
                if (eVarP0 instanceof androidx.constraintlayout.core.parser.g) {
                    eVarK.z(kVar.g(Float.valueOf(dVar.a(((androidx.constraintlayout.core.parser.g) eVarP0).l()))));
                } else if (eVarP0 instanceof androidx.constraintlayout.core.parser.j) {
                    eVarK.A(androidx.constraintlayout.core.state.e.f39633j);
                }
            }
            androidx.constraintlayout.core.parser.e eVarP02 = hVar2.p0("max");
            if (eVarP02 != null) {
                if (eVarP02 instanceof androidx.constraintlayout.core.parser.g) {
                    eVarK.x(kVar.g(Float.valueOf(dVar.a(((androidx.constraintlayout.core.parser.g) eVarP02).l()))));
                    return eVarK;
                }
                if (eVarP02 instanceof androidx.constraintlayout.core.parser.j) {
                    eVarK.y(androidx.constraintlayout.core.state.e.f39633j);
                }
            }
        }
        return eVarK;
    }

    static androidx.constraintlayout.core.state.e n(String str) {
        androidx.constraintlayout.core.state.e eVarK;
        eVarK = androidx.constraintlayout.core.state.e.k(0);
        str.getClass();
        switch (str) {
            case "preferWrap":
                return androidx.constraintlayout.core.state.e.r(androidx.constraintlayout.core.state.e.f39633j);
            case "parent":
                return androidx.constraintlayout.core.state.e.m();
            case "spread":
                return androidx.constraintlayout.core.state.e.r(androidx.constraintlayout.core.state.e.f39634k);
            case "wrap":
                return androidx.constraintlayout.core.state.e.s();
            default:
                if (str.endsWith("%")) {
                    androidx.constraintlayout.core.state.e eVarN = androidx.constraintlayout.core.state.e.n(0, Float.parseFloat(str.substring(0, str.indexOf(37))) / 100.0f);
                    eVarN.E(0);
                    return eVarN;
                }
                if (!str.contains(":")) {
                    return eVarK;
                }
                androidx.constraintlayout.core.state.e eVarO = androidx.constraintlayout.core.state.e.o(str);
                eVarO.f39644g = androidx.constraintlayout.core.state.e.f39634k;
                eVarO.f39645h = true;
                return eVarO;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Can't wrap try/catch for region: R(12:101|(11:103|(2:105|(1:107))|214|110|(1:112)|113|(1:115)|116|117|221|209)(1:108)|109|214|110|(0)|113|(0)|116|117|221|209) */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:10:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0258 A[Catch: NumberFormatException -> 0x026e, TryCatch #1 {NumberFormatException -> 0x026e, blocks: (B:110:0x0249, B:112:0x0258, B:113:0x025f, B:115:0x0267, B:177:0x03d6, B:179:0x03e5, B:180:0x03ec, B:182:0x03f4), top: B:214:0x0249 }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0267 A[Catch: NumberFormatException -> 0x026e, TRY_LEAVE, TryCatch #1 {NumberFormatException -> 0x026e, blocks: (B:110:0x0249, B:112:0x0258, B:113:0x025f, B:115:0x0267, B:177:0x03d6, B:179:0x03e5, B:180:0x03ec, B:182:0x03f4), top: B:214:0x0249 }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0425  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void o(String str, k kVar, String str2, e eVar, androidx.constraintlayout.core.parser.h hVar) throws CLParsingException {
        int i10;
        int i11;
        int i12;
        String strE;
        String strQ0;
        String strQ02;
        Float fValueOf;
        String strE2;
        String strQ03;
        String strQ04;
        float fM;
        float f10;
        float f11;
        float f12;
        float f13;
        Float fValueOf2;
        float f14;
        float fA;
        float fA2;
        int i13 = 4;
        int i14 = 0;
        int i15 = 1;
        androidx.constraintlayout.core.state.helpers.f fVarL = kVar.l(str2, str.charAt(0) == 'v');
        ArrayList<String> arrayListW0 = hVar.w0();
        int size = arrayListW0.size();
        int i16 = 0;
        while (i16 < size) {
            String str3 = arrayListW0.get(i16);
            i16 += i15;
            String str4 = str3;
            str4.getClass();
            switch (str4.hashCode()) {
                case -1254185091:
                    i10 = !str4.equals("hAlign") ? -1 : i14;
                    break;
                case -1237307863:
                    if (str4.equals("hStyle")) {
                        i10 = i15;
                        break;
                    }
                    break;
                case -1198076529:
                    if (str4.equals("hFlowBias")) {
                        i10 = 2;
                        break;
                    }
                    break;
                case -853376977:
                    if (str4.equals("vAlign")) {
                        i10 = 3;
                        break;
                    }
                    break;
                case -836499749:
                    if (str4.equals("vStyle")) {
                        i10 = i13;
                        break;
                    }
                    break;
                case -806339567:
                    if (str4.equals("padding")) {
                        i10 = 5;
                        break;
                    }
                    break;
                case -732635235:
                    if (str4.equals("vFlowBias")) {
                        i10 = 6;
                        break;
                    }
                    break;
                case -567445985:
                    if (str4.equals("contains")) {
                        i10 = 7;
                        break;
                    }
                    break;
                case -488900360:
                    if (str4.equals("maxElement")) {
                        i10 = 8;
                        break;
                    }
                    break;
                case 3169614:
                    if (str4.equals("hGap")) {
                        i10 = 9;
                        break;
                    }
                    break;
                case 3575610:
                    if (str4.equals("type")) {
                        i10 = 10;
                        break;
                    }
                    break;
                case 3586688:
                    if (str4.equals("vGap")) {
                        i10 = 11;
                        break;
                    }
                    break;
                case 3657802:
                    if (str4.equals("wrap")) {
                        i10 = 12;
                        break;
                    }
                    break;
            }
            switch (i10) {
                case 0:
                    String strE3 = hVar.X(str4).e();
                    strE3.getClass();
                    if (strE3.equals("end")) {
                        i11 = 0;
                        i12 = 1;
                        fVarL.z1(1);
                        i14 = i11;
                        i15 = i12;
                        i13 = 4;
                    } else if (!strE3.equals("start")) {
                        fVarL.z1(2);
                        i11 = 0;
                        i12 = 1;
                        i14 = i11;
                        i15 = i12;
                        i13 = 4;
                    } else {
                        i11 = 0;
                        fVarL.z1(0);
                        i12 = 1;
                        i14 = i11;
                        i15 = i12;
                        i13 = 4;
                    }
                    break;
                case 1:
                    androidx.constraintlayout.core.parser.e eVarX = hVar.X(str4);
                    if (eVarX instanceof androidx.constraintlayout.core.parser.a) {
                        androidx.constraintlayout.core.parser.a aVar = (androidx.constraintlayout.core.parser.a) eVarX;
                        if (aVar.size() > 1) {
                            strQ0 = aVar.q0(0);
                            strE = aVar.q0(1);
                            strQ02 = aVar.size() > 2 ? aVar.q0(2) : "";
                        } else {
                            strE = eVarX.e();
                            strQ0 = "";
                            strQ02 = strQ0;
                        }
                        if (!strE.equals("")) {
                            fVarL.B1(k.a.c(strE));
                        }
                        if (!strQ0.equals("")) {
                            fVarL.w1(k.a.c(strQ0));
                        }
                        if (!strQ02.equals("")) {
                            fVarL.D1(k.a.c(strQ02));
                        }
                        i11 = 0;
                        i12 = 1;
                    }
                    i14 = i11;
                    i15 = i12;
                    i13 = 4;
                    break;
                case 2:
                    androidx.constraintlayout.core.parser.e eVarX2 = hVar.X(str4);
                    Float fValueOf3 = Float.valueOf(0.5f);
                    Float fValueOf4 = Float.valueOf(0.5f);
                    if (eVarX2 instanceof androidx.constraintlayout.core.parser.a) {
                        androidx.constraintlayout.core.parser.a aVar2 = (androidx.constraintlayout.core.parser.a) eVarX2;
                        if (aVar2.size() > 1) {
                            fValueOf3 = Float.valueOf(aVar2.getFloat(0));
                            fValueOf = Float.valueOf(aVar2.getFloat(1));
                            if (aVar2.size() > 2) {
                                fValueOf4 = Float.valueOf(aVar2.getFloat(2));
                            }
                        } else {
                            fValueOf = Float.valueOf(eVarX2.l());
                        }
                        fVarL.a0(fValueOf.floatValue());
                        if (fValueOf3.floatValue() != 0.5f) {
                            fVarL.v1(fValueOf3.floatValue());
                        }
                        if (fValueOf4.floatValue() != 0.5f) {
                            fVarL.C1(fValueOf4.floatValue());
                        }
                        i11 = 0;
                        i12 = 1;
                    }
                    i14 = i11;
                    i15 = i12;
                    i13 = 4;
                    break;
                case 3:
                    String strE4 = hVar.X(str4).e();
                    strE4.getClass();
                    switch (strE4) {
                        case "baseline":
                            fVarL.M1(3);
                            break;
                        case "bottom":
                            fVarL.M1(1);
                            break;
                        case "top":
                            fVarL.M1(0);
                            break;
                        default:
                            fVarL.M1(2);
                            break;
                    }
                    i11 = 0;
                    i12 = 1;
                    i14 = i11;
                    i15 = i12;
                    i13 = 4;
                    break;
                case 4:
                    androidx.constraintlayout.core.parser.e eVarX3 = hVar.X(str4);
                    if (eVarX3 instanceof androidx.constraintlayout.core.parser.a) {
                        androidx.constraintlayout.core.parser.a aVar3 = (androidx.constraintlayout.core.parser.a) eVarX3;
                        if (aVar3.size() > 1) {
                            strQ03 = aVar3.q0(0);
                            strE2 = aVar3.q0(1);
                            strQ04 = aVar3.size() > 2 ? aVar3.q0(2) : "";
                        } else {
                            strE2 = eVarX3.e();
                            strQ03 = "";
                            strQ04 = strQ03;
                        }
                        if (!strE2.equals("")) {
                            fVarL.O1(k.a.c(strE2));
                        }
                        if (!strQ03.equals("")) {
                            fVarL.y1(k.a.c(strQ03));
                        }
                        if (!strQ04.equals("")) {
                            fVarL.F1(k.a.c(strQ04));
                        }
                        i11 = 0;
                        i12 = 1;
                    }
                    i14 = i11;
                    i15 = i12;
                    i13 = 4;
                    break;
                case 5:
                    androidx.constraintlayout.core.parser.e eVarX4 = hVar.X(str4);
                    if (eVarX4 instanceof androidx.constraintlayout.core.parser.a) {
                        androidx.constraintlayout.core.parser.a aVar4 = (androidx.constraintlayout.core.parser.a) eVarX4;
                        if (aVar4.size() > 1) {
                            fM = aVar4.getInt(0);
                            f12 = aVar4.getInt(1);
                            if (aVar4.size() > 2) {
                                f11 = aVar4.getInt(2);
                                try {
                                    f10 = ((androidx.constraintlayout.core.parser.a) eVarX4).getInt(3);
                                } catch (ArrayIndexOutOfBoundsException unused) {
                                    f10 = 0.0f;
                                }
                            } else {
                                f11 = fM;
                                f10 = f12;
                            }
                        } else {
                            fM = eVarX4.m();
                            f10 = fM;
                            f11 = f10;
                            f12 = f11;
                        }
                        fVarL.J1(Math.round(kVar.k().a(fM)));
                        fVarL.L1(Math.round(kVar.k().a(f12)));
                        fVarL.K1(Math.round(kVar.k().a(f11)));
                        fVarL.I1(Math.round(kVar.k().a(f10)));
                        i11 = 0;
                        i12 = 1;
                    }
                    i14 = i11;
                    i15 = i12;
                    i13 = 4;
                    break;
                case 6:
                    androidx.constraintlayout.core.parser.e eVarX5 = hVar.X(str4);
                    Float fValueOf5 = Float.valueOf(0.5f);
                    Float fValueOf6 = Float.valueOf(0.5f);
                    if (eVarX5 instanceof androidx.constraintlayout.core.parser.a) {
                        androidx.constraintlayout.core.parser.a aVar5 = (androidx.constraintlayout.core.parser.a) eVarX5;
                        f13 = 0.5f;
                        if (aVar5.size() > 1) {
                            fValueOf5 = Float.valueOf(aVar5.getFloat(0));
                            fValueOf2 = Float.valueOf(aVar5.getFloat(1));
                            if (aVar5.size() > 2) {
                                fValueOf6 = Float.valueOf(aVar5.getFloat(2));
                            }
                        }
                        fVarL.M0(fValueOf2.floatValue());
                        if (fValueOf5.floatValue() != f13) {
                            fVarL.x1(fValueOf5.floatValue());
                        }
                        if (fValueOf6.floatValue() != f13) {
                            fVarL.E1(fValueOf6.floatValue());
                        }
                        i11 = 0;
                        i12 = 1;
                        i14 = i11;
                        i15 = i12;
                        i13 = 4;
                    } else {
                        f13 = 0.5f;
                    }
                    fValueOf2 = Float.valueOf(eVarX5.l());
                    fVarL.M0(fValueOf2.floatValue());
                    if (fValueOf5.floatValue() != f13) {
                    }
                    if (fValueOf6.floatValue() != f13) {
                    }
                    i11 = 0;
                    i12 = 1;
                    i14 = i11;
                    i15 = i12;
                    i13 = 4;
                    break;
                case 7:
                    androidx.constraintlayout.core.parser.e eVarX6 = hVar.X(str4);
                    if (eVarX6 instanceof androidx.constraintlayout.core.parser.a) {
                        androidx.constraintlayout.core.parser.a aVar6 = (androidx.constraintlayout.core.parser.a) eVarX6;
                        if (aVar6.size() >= i15) {
                            int i17 = i14;
                            while (i17 < aVar6.size()) {
                                androidx.constraintlayout.core.parser.e eVarU = aVar6.U(i17);
                                if (eVarU instanceof androidx.constraintlayout.core.parser.a) {
                                    androidx.constraintlayout.core.parser.a aVar7 = (androidx.constraintlayout.core.parser.a) eVarU;
                                    if (aVar7.size() > 0) {
                                        String strE5 = aVar7.U(i14).e();
                                        int size2 = aVar7.size();
                                        if (size2 == 2) {
                                            f14 = aVar7.getFloat(1);
                                            fA = Float.NaN;
                                            fA2 = Float.NaN;
                                        } else if (size2 == 3) {
                                            float f15 = aVar7.getFloat(1);
                                            fA2 = kVar.k().a(aVar7.getFloat(2));
                                            fA = fA2;
                                            f14 = f15;
                                        } else if (size2 != i13) {
                                            f14 = Float.NaN;
                                            fA = Float.NaN;
                                            fA2 = Float.NaN;
                                        } else {
                                            float f16 = aVar7.getFloat(1);
                                            float fA3 = kVar.k().a(aVar7.getFloat(2));
                                            fA = kVar.k().a(aVar7.getFloat(3));
                                            fA2 = fA3;
                                            f14 = f16;
                                        }
                                        fVarL.U0(strE5, f14, fA2, fA);
                                    }
                                } else {
                                    fVarL.P0(eVarU.e());
                                }
                                i17++;
                                i13 = 4;
                                i14 = 0;
                                i15 = 1;
                            }
                            i11 = i14;
                            i12 = i15;
                            i14 = i11;
                            i15 = i12;
                            i13 = 4;
                            break;
                        }
                    }
                    PrintStream printStream = System.err;
                    StringBuilder sbA = androidx.camera.core.processing.util.e.a(str2, " contains should be an array \"");
                    sbA.append(eVarX6.e());
                    sbA.append("\"");
                    printStream.println(sbA.toString());
                    break;
                case 8:
                    fVarL.G1(hVar.X(str4).m());
                    i11 = i14;
                    i12 = i15;
                    i14 = i11;
                    i15 = i12;
                    i13 = 4;
                    break;
                case 9:
                    fVarL.A1(hVar.X(str4).m());
                    i11 = i14;
                    i12 = i15;
                    i14 = i11;
                    i15 = i12;
                    i13 = 4;
                    break;
                case 10:
                    if (hVar.X(str4).e().equals("hFlow")) {
                        fVarL.H1(i14);
                    } else {
                        fVarL.H1(i15);
                    }
                    i11 = i14;
                    i12 = i15;
                    i14 = i11;
                    i15 = i12;
                    i13 = 4;
                    break;
                case 11:
                    fVarL.N1(hVar.X(str4).m());
                    i11 = i14;
                    i12 = i15;
                    i14 = i11;
                    i15 = i12;
                    i13 = 4;
                    break;
                case 12:
                    fVarL.P1(k.e.c(hVar.X(str4).e()));
                    i11 = i14;
                    i12 = i15;
                    i14 = i11;
                    i15 = i12;
                    i13 = 4;
                    break;
                default:
                    a(kVar, eVar, kVar.f(str2), hVar, str4);
                    i11 = i14;
                    i12 = i15;
                    i14 = i11;
                    i15 = i12;
                    i13 = 4;
                    break;
            }
            return;
        }
    }

    static void p(k kVar, e eVar, androidx.constraintlayout.core.parser.h hVar) throws CLParsingException {
        ArrayList<String> arrayListW0 = hVar.w0();
        int size = arrayListW0.size();
        int i10 = 0;
        while (i10 < size) {
            String str = arrayListW0.get(i10);
            i10++;
            String str2 = str;
            androidx.constraintlayout.core.parser.e eVarX = hVar.X(str2);
            ArrayList<String> arrayListB = eVar.b(str2);
            if (arrayListB != null && (eVarX instanceof androidx.constraintlayout.core.parser.h)) {
                int size2 = arrayListB.size();
                int i11 = 0;
                while (i11 < size2) {
                    String str3 = arrayListB.get(i11);
                    i11++;
                    C(kVar, eVar, str3, (androidx.constraintlayout.core.parser.h) eVarX);
                }
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0172  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void q(String str, k kVar, String str2, e eVar, androidx.constraintlayout.core.parser.h hVar) throws CLParsingException {
        float fM;
        float f10;
        float f11;
        float f12;
        int iM;
        androidx.constraintlayout.core.parser.e eVarX;
        int i10 = 2;
        androidx.constraintlayout.core.state.helpers.g gVarM = kVar.m(str2, str);
        ArrayList<String> arrayListW0 = hVar.w0();
        int size = arrayListW0.size();
        int i11 = 0;
        while (i11 < size) {
            int i12 = i11 + 1;
            String str3 = arrayListW0.get(i11);
            str3.getClass();
            int i13 = -1;
            switch (str3.hashCode()) {
                case -1439500848:
                    if (str3.equals("orientation")) {
                        i13 = 0;
                    }
                    break;
                case -806339567:
                    if (str3.equals("padding")) {
                        i13 = 1;
                    }
                    break;
                case -567445985:
                    if (str3.equals("contains")) {
                        i13 = i10;
                    }
                    break;
                case 3169614:
                    if (str3.equals("hGap")) {
                        i13 = 3;
                    }
                    break;
                case 3506649:
                    if (str3.equals("rows")) {
                        i13 = 4;
                    }
                    break;
                case 3586688:
                    if (str3.equals("vGap")) {
                        i13 = 5;
                    }
                    break;
                case 97513095:
                    if (str3.equals("flags")) {
                        i13 = 6;
                    }
                    break;
                case 109497044:
                    if (str3.equals("skips")) {
                        i13 = 7;
                    }
                    break;
                case 109638249:
                    if (str3.equals("spans")) {
                        i13 = 8;
                    }
                    break;
                case 144441793:
                    if (str3.equals("rowWeights")) {
                        i13 = 9;
                    }
                    break;
                case 949721053:
                    if (str3.equals("columns")) {
                        i13 = 10;
                    }
                    break;
                case 2033353925:
                    if (str3.equals("columnWeights")) {
                        i13 = 11;
                    }
                    break;
            }
            switch (i13) {
                case 0:
                    gVarM.n1(hVar.X(str3).m());
                    continue;
                    i11 = i12;
                    i10 = 2;
                    break;
                case 1:
                    androidx.constraintlayout.core.parser.e eVarX2 = hVar.X(str3);
                    if (eVarX2 instanceof androidx.constraintlayout.core.parser.a) {
                        androidx.constraintlayout.core.parser.a aVar = (androidx.constraintlayout.core.parser.a) eVarX2;
                        if (aVar.size() > 1) {
                            fM = aVar.getInt(0);
                            f12 = aVar.getInt(1);
                            if (aVar.size() > i10) {
                                f11 = aVar.getInt(i10);
                                try {
                                    f10 = ((androidx.constraintlayout.core.parser.a) eVarX2).getInt(3);
                                } catch (ArrayIndexOutOfBoundsException unused) {
                                    f10 = 0.0f;
                                }
                            } else {
                                f11 = fM;
                                f10 = f12;
                            }
                        } else {
                            fM = eVarX2.m();
                            f10 = fM;
                            f11 = f10;
                            f12 = f11;
                        }
                        gVarM.q1(Math.round(kVar.k().a(fM)));
                        gVarM.r1(Math.round(kVar.k().a(f12)));
                        gVarM.p1(Math.round(kVar.k().a(f11)));
                        gVarM.o1(Math.round(kVar.k().a(f10)));
                        continue;
                    }
                    i11 = i12;
                    i10 = 2;
                    break;
                case 2:
                    androidx.constraintlayout.core.parser.a aVarE0 = hVar.e0(str3);
                    if (aVarE0 != null) {
                        for (int i14 = 0; i14 < aVarE0.size(); i14++) {
                            gVarM.P0(kVar.f(aVarE0.U(i14).e()));
                        }
                    }
                    break;
                case 3:
                    gVarM.m1(kVar.k().a(hVar.X(str3).l()));
                    break;
                case 4:
                    int iM2 = hVar.X(str3).m();
                    if (iM2 > 0) {
                        gVarM.t1(iM2);
                    }
                    break;
                case 5:
                    gVarM.w1(kVar.k().a(hVar.X(str3).l()));
                    break;
                case 6:
                    String strE = "";
                    try {
                        eVarX = hVar.X(str3);
                    } catch (Exception e10) {
                        System.err.println("Error parsing grid flags " + e10);
                    }
                    if (eVarX instanceof androidx.constraintlayout.core.parser.g) {
                        iM = eVarX.m();
                        if (strE != null || strE.isEmpty()) {
                            gVarM.k1(iM);
                        } else {
                            gVarM.l1(strE);
                        }
                    } else {
                        strE = eVarX.e();
                        iM = 0;
                        if (strE != null) {
                            gVarM.k1(iM);
                            break;
                        }
                        i11 = i12;
                        i10 = 2;
                    }
                    break;
                case 7:
                    String strE2 = hVar.X(str3).e();
                    if (strE2 != null && strE2.contains(":")) {
                        gVarM.u1(strE2);
                    }
                    break;
                case 8:
                    String strE3 = hVar.X(str3).e();
                    if (strE3 != null && strE3.contains(":")) {
                        gVarM.v1(strE3);
                    }
                    break;
                case 9:
                    String strE4 = hVar.X(str3).e();
                    if (strE4 != null && strE4.contains(",")) {
                        gVarM.s1(strE4);
                    }
                    break;
                case 10:
                    int iM3 = hVar.X(str3).m();
                    if (iM3 > 0) {
                        gVarM.j1(iM3);
                    }
                    break;
                case 11:
                    String strE5 = hVar.X(str3).e();
                    if (strE5 != null && strE5.contains(",")) {
                        gVarM.i1(strE5);
                    }
                    break;
                default:
                    a(kVar, eVar, kVar.f(str2), hVar, str3);
                    break;
            }
            i11 = i12;
            i10 = 2;
        }
    }

    static void r(int i10, k kVar, androidx.constraintlayout.core.parser.a aVar) throws CLParsingException {
        androidx.constraintlayout.core.parser.h hVar;
        String strU0;
        androidx.constraintlayout.core.parser.e eVarU = aVar.U(1);
        if ((eVarU instanceof androidx.constraintlayout.core.parser.h) && (strU0 = (hVar = (androidx.constraintlayout.core.parser.h) eVarU).u0("id")) != null) {
            s(i10, kVar, strU0, hVar);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:38:0x0080. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:70:0x0110. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static void s(int i10, k kVar, String str, androidx.constraintlayout.core.parser.h hVar) throws CLParsingException {
        String str2;
        float f10;
        ArrayList<String> arrayListW0 = hVar.w0();
        androidx.constraintlayout.core.state.a aVarF = kVar.f(str);
        if (i10 == 0) {
            kVar.x(str);
        } else {
            kVar.O(str);
        }
        boolean z10 = !kVar.A() || i10 == 0;
        androidx.constraintlayout.core.state.helpers.h hVar2 = (androidx.constraintlayout.core.state.helpers.h) aVarF.d();
        int size = arrayListW0.size();
        float fH0 = 0.0f;
        int i11 = 0;
        boolean z11 = false;
        while (true) {
            boolean z12 = true;
            while (i11 < size) {
                String str3 = arrayListW0.get(i11);
                i11++;
                str2 = str3;
                str2.getClass();
                switch (str2) {
                    case "percent":
                        androidx.constraintlayout.core.parser.a aVarE0 = hVar.e0(str2);
                        if (aVarE0 != null) {
                            if (aVarE0.size() > 1) {
                                String strQ0 = aVarE0.q0(0);
                                f10 = aVarE0.getFloat(1);
                                strQ0.getClass();
                                switch (strQ0) {
                                    case "end":
                                        z12 = !z10;
                                        fH0 = f10;
                                        break;
                                    case "left":
                                        fH0 = f10;
                                        break;
                                    case "right":
                                        fH0 = f10;
                                        z12 = false;
                                        break;
                                    case "start":
                                        fH0 = f10;
                                        z11 = true;
                                        z12 = z10;
                                        break;
                                    default:
                                        fH0 = f10;
                                        break;
                                }
                                break;
                            }
                            z11 = true;
                            break;
                        } else {
                            fH0 = hVar.h0(str2);
                        }
                        z11 = true;
                        z12 = true;
                        break;
                    case "end":
                        z12 = !z10;
                        fH0 = kVar.k().a(hVar.h0(str2));
                        break;
                    case "right":
                        fH0 = kVar.k().a(hVar.h0(str2));
                        z12 = false;
                        break;
                    case "start":
                        fH0 = kVar.k().a(hVar.h0(str2));
                        z12 = z10;
                        break;
                }
                while (i11 < size) {
                }
            }
            if (z11) {
                if (z12) {
                    hVar2.g(fH0);
                    return;
                } else {
                    hVar2.g(1.0f - fH0);
                    return;
                }
            }
            if (z12) {
                hVar2.i(Float.valueOf(fH0));
                return;
            } else {
                hVar2.e(Float.valueOf(fH0));
                return;
            }
            fH0 = kVar.k().a(hVar.h0(str2));
        }
    }

    static void t(androidx.constraintlayout.core.state.c cVar, androidx.constraintlayout.core.parser.h hVar) {
        String strU0 = hVar.u0("export");
        if (strU0 != null) {
            cVar.B(strU0);
        }
    }

    static void u(k kVar, e eVar, androidx.constraintlayout.core.parser.a aVar) throws CLParsingException {
        for (int i10 = 0; i10 < aVar.size(); i10++) {
            androidx.constraintlayout.core.parser.e eVarU = aVar.U(i10);
            if (eVarU instanceof androidx.constraintlayout.core.parser.a) {
                androidx.constraintlayout.core.parser.a aVar2 = (androidx.constraintlayout.core.parser.a) eVarU;
                if (aVar2.size() > 1) {
                    String strQ0 = aVar2.q0(0);
                    strQ0.getClass();
                    switch (strQ0) {
                        case "vGuideline":
                            r(1, kVar, aVar2);
                            break;
                        case "hChain":
                            f(0, kVar, eVar, aVar2);
                            break;
                        case "vChain":
                            f(1, kVar, eVar, aVar2);
                            break;
                        case "hGuideline":
                            r(0, kVar, aVar2);
                            break;
                    }
                }
            }
        }
    }

    public static void v(String str, k kVar, e eVar) throws CLParsingException {
        try {
            D(androidx.constraintlayout.core.parser.i.d(str), kVar, eVar);
        } catch (CLParsingException e10) {
            System.err.println("Error parsing JSON " + e10);
        }
    }

    public static void w(String str, t tVar, int i10) {
        androidx.constraintlayout.core.parser.h hVarN0;
        try {
            androidx.constraintlayout.core.parser.h hVarD = androidx.constraintlayout.core.parser.i.d(str);
            ArrayList<String> arrayListW0 = hVarD.w0();
            int size = arrayListW0.size();
            int i11 = 0;
            while (i11 < size) {
                String str2 = arrayListW0.get(i11);
                i11++;
                String str3 = str2;
                androidx.constraintlayout.core.parser.e eVarX = hVarD.X(str3);
                if ((eVarX instanceof androidx.constraintlayout.core.parser.h) && (hVarN0 = ((androidx.constraintlayout.core.parser.h) eVarX).n0("custom")) != null) {
                    ArrayList<String> arrayListW02 = hVarN0.w0();
                    int size2 = arrayListW02.size();
                    int i12 = 0;
                    while (i12 < size2) {
                        String str4 = arrayListW02.get(i12);
                        i12++;
                        String str5 = str4;
                        androidx.constraintlayout.core.parser.e eVarX2 = hVarN0.X(str5);
                        if (eVarX2 instanceof androidx.constraintlayout.core.parser.g) {
                            tVar.o(i10, str3, str5, eVarX2.l());
                        } else if (eVarX2 instanceof androidx.constraintlayout.core.parser.j) {
                            long jH = h(eVarX2.e());
                            if (jH != -1) {
                                tVar.n(i10, str3, str5, (int) jH);
                            }
                        }
                    }
                }
            }
        } catch (CLParsingException e10) {
            System.err.println("Error parsing JSON " + e10);
        }
    }

    private static void x(androidx.constraintlayout.core.parser.e eVar, androidx.constraintlayout.core.state.a aVar) throws CLParsingException {
        String str;
        if (eVar instanceof androidx.constraintlayout.core.parser.h) {
            androidx.constraintlayout.core.parser.h hVar = (androidx.constraintlayout.core.parser.h) eVar;
            androidx.constraintlayout.core.motion.utils.u uVar = new androidx.constraintlayout.core.motion.utils.u();
            ArrayList<String> arrayListW0 = hVar.w0();
            int size = arrayListW0.size();
            int i10 = 0;
            while (i10 < size) {
                String str2 = arrayListW0.get(i10);
                i10++;
                str = str2;
                str.getClass();
                switch (str) {
                    case "stagger":
                        uVar.a(600, hVar.h0(str));
                        break;
                    case "easing":
                        uVar.c(v.e.f39440s, hVar.r0(str));
                        break;
                    case "quantize":
                        androidx.constraintlayout.core.parser.e eVarX = hVar.X(str);
                        if (eVarX instanceof androidx.constraintlayout.core.parser.a) {
                            androidx.constraintlayout.core.parser.a aVar2 = (androidx.constraintlayout.core.parser.a) eVarX;
                            int size2 = aVar2.size();
                            if (size2 > 0) {
                                uVar.b(v.e.f39447z, aVar2.getInt(0));
                                if (size2 > 1) {
                                    uVar.c(v.e.A, aVar2.q0(1));
                                    if (size2 > 2) {
                                        uVar.a(v.e.f39439r, aVar2.getFloat(2));
                                    }
                                }
                            }
                            break;
                        } else {
                            uVar.b(v.e.f39447z, hVar.j0(str));
                            break;
                        }
                        break;
                    case "pathArc":
                        String strR0 = hVar.r0(str);
                        int iB = b(strR0, "none", "startVertical", "startHorizontal", "flip", "below", "above");
                        if (iB == -1) {
                            System.err.println(hVar.n() + " pathArc = '" + strR0 + "'");
                            break;
                        } else {
                            uVar.b(v.e.f39444w, iB);
                            break;
                        }
                        break;
                    case "relativeTo":
                        uVar.c(v.e.f39442u, hVar.r0(str));
                        break;
                }
            }
            aVar.f39594l0 = uVar;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0066 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0059 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void y(androidx.constraintlayout.core.state.c cVar, String str) {
        byte b10;
        try {
            androidx.constraintlayout.core.parser.h hVarD = androidx.constraintlayout.core.parser.i.d(str);
            ArrayList<String> arrayListW0 = hVarD.w0();
            int size = arrayListW0.size();
            int i10 = 0;
            while (i10 < size) {
                String str2 = arrayListW0.get(i10);
                i10++;
                String str3 = str2;
                androidx.constraintlayout.core.parser.e eVarX = hVarD.X(str3);
                if (eVarX instanceof androidx.constraintlayout.core.parser.h) {
                    androidx.constraintlayout.core.parser.h hVar = (androidx.constraintlayout.core.parser.h) eVarX;
                    int iHashCode = str3.hashCode();
                    if (iHashCode == -2137403731) {
                        if (str3.equals("Header")) {
                            b10 = 2;
                        }
                        if (b10 == 0) {
                        }
                    } else if (iHashCode != -241441378) {
                        b10 = (iHashCode == 1101852654 && str3.equals("ConstraintSets")) ? (byte) 0 : (byte) -1;
                        if (b10 == 0) {
                            j(cVar, hVar);
                        } else if (b10 == 1) {
                            z(cVar, hVar);
                        } else if (b10 == 2) {
                            t(cVar, hVar);
                        }
                    } else {
                        if (str3.equals("Transitions")) {
                            b10 = 1;
                        }
                        if (b10 == 0) {
                        }
                    }
                }
            }
        } catch (CLParsingException e10) {
            System.err.println("Error parsing JSON " + e10);
        }
    }

    static void z(androidx.constraintlayout.core.state.c cVar, androidx.constraintlayout.core.parser.h hVar) throws CLParsingException {
        ArrayList<String> arrayListW0 = hVar.w0();
        int size = arrayListW0.size();
        int i10 = 0;
        while (i10 < size) {
            String str = arrayListW0.get(i10);
            i10++;
            String str2 = str;
            cVar.h(str2, hVar.m0(str2).O());
        }
    }
}
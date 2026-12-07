package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: compiled from: TypedValues.java */
/* JADX INFO: loaded from: classes2.dex */
public interface v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f39341a = "CUSTOM";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f39342b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f39343c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f39344d = 4;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f39345e = 8;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f39346f = 100;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f39347g = 101;

    /* JADX INFO: compiled from: TypedValues.java */
    public interface a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f39349b = 301;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f39350c = 302;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f39351d = 303;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f39352e = 304;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f39353f = 305;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final int f39354g = 306;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final int f39355h = 307;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final int f39356i = 308;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final int f39357j = 309;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final int f39358k = 310;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final int f39359l = 311;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final int f39360m = 312;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final int f39361n = 313;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final int f39362o = 314;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final int f39363p = 315;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final int f39364q = 316;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final int f39365r = 317;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final int f39366s = 318;
        public static final String A = "rotationX";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final String f39348a = "KeyAttributes";
        public static final String B = "rotationY";
        public static final String C = "rotationZ";
        public static final String D = "scaleX";
        public static final String E = "scaleY";
        public static final String F = "pivotX";
        public static final String G = "pivotY";
        public static final String H = "progress";
        public static final String I = "pathRotate";
        public static final String J = "easing";
        public static final String K = "CUSTOM";
        public static final String L = "frame";
        public static final String M = "target";
        public static final String N = "pivotTarget";

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static final String f39367t = "curveFit";

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public static final String f39368u = "visibility";

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public static final String f39369v = "alpha";

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final String f39370w = "translationX";

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static final String f39371x = "translationY";

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final String f39372y = "translationZ";

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final String f39373z = "elevation";
        public static final String[] O = {"curveFit", "visibility", "alpha", "translationX", "translationY", "translationZ", "elevation", "rotationX", "rotationY", "rotationZ", "scaleX", "scaleY", "pivotX", "pivotY", "progress", "pathRotate", "easing", "CUSTOM", "frame", "target", "pivotTarget"};

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        static int a(String str) {
            byte b10;
            str.getClass();
            switch (str.hashCode()) {
                case -1310311125:
                    b10 = !str.equals("easing") ? (byte) -1 : (byte) 0;
                    break;
                case -1249320806:
                    b10 = !str.equals("rotationX") ? (byte) -1 : (byte) 1;
                    break;
                case -1249320805:
                    b10 = !str.equals("rotationY") ? (byte) -1 : (byte) 2;
                    break;
                case -1249320804:
                    b10 = !str.equals("rotationZ") ? (byte) -1 : (byte) 3;
                    break;
                case -1225497657:
                    b10 = !str.equals("translationX") ? (byte) -1 : (byte) 4;
                    break;
                case -1225497656:
                    b10 = !str.equals("translationY") ? (byte) -1 : (byte) 5;
                    break;
                case -1225497655:
                    b10 = !str.equals("translationZ") ? (byte) -1 : (byte) 6;
                    break;
                case -1001078227:
                    b10 = !str.equals("progress") ? (byte) -1 : (byte) 7;
                    break;
                case -987906986:
                    b10 = !str.equals("pivotX") ? (byte) -1 : (byte) 8;
                    break;
                case -987906985:
                    b10 = !str.equals("pivotY") ? (byte) -1 : (byte) 9;
                    break;
                case -908189618:
                    b10 = !str.equals("scaleX") ? (byte) -1 : (byte) 10;
                    break;
                case -908189617:
                    b10 = !str.equals("scaleY") ? (byte) -1 : com.google.common.base.c.f81822m;
                    break;
                case -880905839:
                    b10 = !str.equals("target") ? (byte) -1 : com.google.common.base.c.f81823n;
                    break;
                case -4379043:
                    b10 = !str.equals("elevation") ? (byte) -1 : (byte) 13;
                    break;
                case 92909918:
                    b10 = !str.equals("alpha") ? (byte) -1 : com.google.common.base.c.f81825p;
                    break;
                case 97692013:
                    b10 = !str.equals("frame") ? (byte) -1 : com.google.common.base.c.f81826q;
                    break;
                case 579057826:
                    b10 = !str.equals("curveFit") ? (byte) -1 : com.google.common.base.c.f81827r;
                    break;
                case 803192288:
                    b10 = !str.equals("pathRotate") ? (byte) -1 : (byte) 17;
                    break;
                case 1167159411:
                    b10 = !str.equals("pivotTarget") ? (byte) -1 : com.google.common.base.c.f81830u;
                    break;
                case 1941332754:
                    b10 = !str.equals("visibility") ? (byte) -1 : (byte) 19;
                    break;
                default:
                    b10 = -1;
                    break;
            }
            switch (b10) {
                case 0:
                    return f39365r;
                case 1:
                    return 308;
                case 2:
                    return 309;
                case 3:
                    return 310;
                case 4:
                    return 304;
                case 5:
                    return 305;
                case 6:
                    return 306;
                case 7:
                    return 315;
                case 8:
                    return 313;
                case 9:
                    return 314;
                case 10:
                    return 311;
                case 11:
                    return 312;
                case 12:
                    return 101;
                case 13:
                    return 307;
                case 14:
                    return 303;
                case 15:
                    return 100;
                case 16:
                    return 301;
                case 17:
                    return f39364q;
                case 18:
                    return f39366s;
                case 19:
                    return 302;
                default:
                    return -1;
            }
        }

        static int getType(int i10) {
            if (i10 == 100) {
                return 2;
            }
            if (i10 == 101) {
                return 8;
            }
            switch (i10) {
                case 301:
                case 302:
                    return 2;
                case 303:
                case 304:
                case 305:
                case 306:
                case 307:
                case 308:
                case 309:
                case 310:
                case 311:
                case 312:
                case 313:
                case 314:
                case 315:
                case f39364q /* 316 */:
                    return 4;
                case f39365r /* 317 */:
                case f39366s /* 318 */:
                    return 8;
                default:
                    return -1;
            }
        }
    }

    /* JADX INFO: compiled from: TypedValues.java */
    public interface b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final String f39374a = "Custom";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final String f39375b = "integer";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final String f39376c = "float";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final String f39377d = "color";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final String f39378e = "string";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final String f39379f = "boolean";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final String f39380g = "dimension";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final String f39381h = "reference";

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final String[] f39382i = {"float", "color", "string", "boolean", "dimension", "reference"};

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final int f39383j = 900;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final int f39384k = 901;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final int f39385l = 902;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final int f39386m = 903;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final int f39387n = 904;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final int f39388o = 905;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final int f39389p = 906;

        static int a(String str) {
            str.getClass();
            switch (str) {
                case "dimension":
                    return f39388o;
                case "reference":
                    return f39389p;
                case "string":
                    return f39386m;
                case "boolean":
                    return f39387n;
                case "color":
                    return f39385l;
                case "float":
                    return f39384k;
                case "integer":
                    return 900;
                default:
                    return -1;
            }
        }
    }

    /* JADX INFO: compiled from: TypedValues.java */
    public interface c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f39391b = 401;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f39392c = 402;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f39393d = 403;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f39394e = 304;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f39395f = 305;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final int f39396g = 306;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final int f39397h = 307;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final int f39398i = 308;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final int f39399j = 309;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final int f39400k = 310;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final int f39401l = 311;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final int f39402m = 312;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final int f39403n = 313;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final int f39404o = 314;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final int f39405p = 315;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final int f39406q = 416;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final int f39407r = 420;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final int f39408s = 421;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static final int f39409t = 422;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public static final int f39410u = 423;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public static final int f39411v = 424;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final int f39412w = 425;
        public static final String A = "translationX";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final String f39390a = "KeyCycle";
        public static final String B = "translationY";
        public static final String C = "translationZ";
        public static final String D = "elevation";
        public static final String E = "rotationX";
        public static final String F = "rotationY";
        public static final String G = "rotationZ";
        public static final String H = "scaleX";
        public static final String I = "scaleY";
        public static final String J = "pivotX";
        public static final String K = "pivotY";
        public static final String L = "progress";
        public static final String M = "pathRotate";
        public static final String N = "easing";
        public static final String O = "waveShape";
        public static final String P = "customWave";
        public static final String Q = "period";
        public static final String R = "offset";
        public static final String S = "phase";

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static final String f39413x = "curveFit";

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final String f39414y = "visibility";

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final String f39415z = "alpha";
        public static final String[] T = {"curveFit", "visibility", "alpha", "translationX", "translationY", "translationZ", "elevation", "rotationX", "rotationY", "rotationZ", "scaleX", "scaleY", "pivotX", "pivotY", "progress", "pathRotate", "easing", "waveShape", "customWave", "period", "offset", "phase"};

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        static int a(String str) {
            byte b10;
            str.getClass();
            switch (str.hashCode()) {
                case -1310311125:
                    b10 = !str.equals("easing") ? (byte) -1 : (byte) 0;
                    break;
                case -1249320806:
                    b10 = !str.equals("rotationX") ? (byte) -1 : (byte) 1;
                    break;
                case -1249320805:
                    b10 = !str.equals("rotationY") ? (byte) -1 : (byte) 2;
                    break;
                case -1249320804:
                    b10 = !str.equals("rotationZ") ? (byte) -1 : (byte) 3;
                    break;
                case -1225497657:
                    b10 = !str.equals("translationX") ? (byte) -1 : (byte) 4;
                    break;
                case -1225497656:
                    b10 = !str.equals("translationY") ? (byte) -1 : (byte) 5;
                    break;
                case -1225497655:
                    b10 = !str.equals("translationZ") ? (byte) -1 : (byte) 6;
                    break;
                case -1001078227:
                    b10 = !str.equals("progress") ? (byte) -1 : (byte) 7;
                    break;
                case -987906986:
                    b10 = !str.equals("pivotX") ? (byte) -1 : (byte) 8;
                    break;
                case -987906985:
                    b10 = !str.equals("pivotY") ? (byte) -1 : (byte) 9;
                    break;
                case -908189618:
                    b10 = !str.equals("scaleX") ? (byte) -1 : (byte) 10;
                    break;
                case -908189617:
                    b10 = !str.equals("scaleY") ? (byte) -1 : com.google.common.base.c.f81822m;
                    break;
                case 92909918:
                    b10 = !str.equals("alpha") ? (byte) -1 : com.google.common.base.c.f81823n;
                    break;
                case 579057826:
                    b10 = !str.equals("curveFit") ? (byte) -1 : (byte) 13;
                    break;
                case 803192288:
                    b10 = !str.equals("pathRotate") ? (byte) -1 : com.google.common.base.c.f81825p;
                    break;
                case 1941332754:
                    b10 = !str.equals("visibility") ? (byte) -1 : com.google.common.base.c.f81826q;
                    break;
                default:
                    b10 = -1;
                    break;
            }
            switch (b10) {
                case 0:
                    return 420;
                case 1:
                    return 308;
                case 2:
                    return 309;
                case 3:
                    return 310;
                case 4:
                    return 304;
                case 5:
                    return 305;
                case 6:
                    return 306;
                case 7:
                    return 315;
                case 8:
                    return 313;
                case 9:
                    return 314;
                case 10:
                    return 311;
                case 11:
                    return 312;
                case 12:
                    return 403;
                case 13:
                    return 401;
                case 14:
                    return 416;
                case 15:
                    return 402;
                default:
                    return -1;
            }
        }

        static int getType(int i10) {
            if (i10 == 100) {
                return 2;
            }
            if (i10 == 101) {
                return 8;
            }
            if (i10 == 416) {
                return 4;
            }
            if (i10 == 420 || i10 == 421) {
                return 8;
            }
            switch (i10) {
                case 304:
                case 305:
                case 306:
                case 307:
                case 308:
                case 309:
                case 310:
                case 311:
                case 312:
                case 313:
                case 314:
                case 315:
                    return 4;
                default:
                    switch (i10) {
                        case 401:
                        case 402:
                            return 2;
                        case 403:
                            return 4;
                        default:
                            switch (i10) {
                                case 423:
                                case 424:
                                case f39412w /* 425 */:
                                    return 4;
                                default:
                                    return -1;
                            }
                    }
            }
        }
    }

    /* JADX INFO: compiled from: TypedValues.java */
    public interface d {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f39419d = 600;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f39420e = 601;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final String f39416a = "MotionScene";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final String f39417b = "defaultDuration";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final String f39418c = "layoutDuringTransition";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final String[] f39421f = {"defaultDuration", "layoutDuringTransition"};

        static int a(String str) {
            str.getClass();
            if (str.equals("defaultDuration")) {
                return 600;
            }
            return !str.equals("layoutDuringTransition") ? -1 : 601;
        }

        static int getType(int i10) {
            if (i10 != 600) {
                return i10 != 601 ? -1 : 1;
            }
            return 2;
        }
    }

    /* JADX INFO: compiled from: TypedValues.java */
    public interface e {
        public static final int A = 611;
        public static final int B = 612;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final String f39422a = "Motion";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final String f39423b = "Stagger";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final String f39424c = "PathRotate";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final String f39425d = "QuantizeMotionPhase";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final String f39426e = "TransitionEasing";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final String f39427f = "QuantizeInterpolator";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final String f39428g = "AnimateRelativeTo";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final String f39429h = "AnimateCircleAngleTo";

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final String f39430i = "PathMotionArc";

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final String f39431j = "DrawPath";

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final String f39432k = "PolarRelativeTo";

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final String f39433l = "QuantizeMotionSteps";

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final String f39434m = "QuantizeInterpolatorType";

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final String f39435n = "QuantizeInterpolatorID";

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final String[] f39436o = {"Stagger", "PathRotate", "QuantizeMotionPhase", "TransitionEasing", "QuantizeInterpolator", "AnimateRelativeTo", "AnimateCircleAngleTo", "PathMotionArc", "DrawPath", "PolarRelativeTo", "QuantizeMotionSteps", "QuantizeInterpolatorType", "QuantizeInterpolatorID"};

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final int f39437p = 600;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final int f39438q = 601;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final int f39439r = 602;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final int f39440s = 603;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static final int f39441t = 604;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public static final int f39442u = 605;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public static final int f39443v = 606;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final int f39444w = 607;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static final int f39445x = 608;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final int f39446y = 609;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final int f39447z = 610;

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        static int a(String str) {
            byte b10;
            str.getClass();
            switch (str.hashCode()) {
                case -2033446275:
                    b10 = !str.equals("AnimateCircleAngleTo") ? (byte) -1 : (byte) 0;
                    break;
                case -1532277420:
                    b10 = !str.equals("QuantizeMotionPhase") ? (byte) -1 : (byte) 1;
                    break;
                case -1529145600:
                    b10 = !str.equals("QuantizeMotionSteps") ? (byte) -1 : (byte) 2;
                    break;
                case -1498310144:
                    b10 = !str.equals("PathRotate") ? (byte) -1 : (byte) 3;
                    break;
                case -1030753096:
                    b10 = !str.equals("QuantizeInterpolator") ? (byte) -1 : (byte) 4;
                    break;
                case -762370135:
                    b10 = !str.equals("DrawPath") ? (byte) -1 : (byte) 5;
                    break;
                case -232872051:
                    b10 = !str.equals("Stagger") ? (byte) -1 : (byte) 6;
                    break;
                case 1138491429:
                    b10 = !str.equals("PolarRelativeTo") ? (byte) -1 : (byte) 7;
                    break;
                case 1539234834:
                    b10 = !str.equals("QuantizeInterpolatorType") ? (byte) -1 : (byte) 8;
                    break;
                case 1583722451:
                    b10 = !str.equals("QuantizeInterpolatorID") ? (byte) -1 : (byte) 9;
                    break;
                case 1639368448:
                    b10 = !str.equals("TransitionEasing") ? (byte) -1 : (byte) 10;
                    break;
                case 1900899336:
                    b10 = !str.equals("AnimateRelativeTo") ? (byte) -1 : com.google.common.base.c.f81822m;
                    break;
                case 2109694967:
                    b10 = !str.equals("PathMotionArc") ? (byte) -1 : com.google.common.base.c.f81823n;
                    break;
                default:
                    b10 = -1;
                    break;
            }
            switch (b10) {
                case 0:
                    return f39443v;
                case 1:
                    return f39439r;
                case 2:
                    return f39447z;
                case 3:
                    return 601;
                case 4:
                    return f39441t;
                case 5:
                    return f39445x;
                case 6:
                    return 600;
                case 7:
                    return f39446y;
                case 8:
                    return A;
                case 9:
                    return B;
                case 10:
                    return f39440s;
                case 11:
                    return f39442u;
                case 12:
                    return f39444w;
                default:
                    return -1;
            }
        }
    }

    /* JADX INFO: compiled from: TypedValues.java */
    public interface f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final String f39448a = "dragscale";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final String f39449b = "dragthreshold";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final String f39450c = "maxvelocity";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final String f39451d = "maxacceleration";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final String f39452e = "springmass";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final String f39453f = "springstiffness";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final String f39454g = "springdamping";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final String f39455h = "springstopthreshold";

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final String f39456i = "dragdirection";

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final String f39457j = "touchanchorid";

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final String f39458k = "touchanchorside";

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final String f39459l = "rotationcenterid";

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final String f39460m = "touchregionid";

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final String f39461n = "limitboundsto";

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final String f39462o = "movewhenscrollattop";

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final String f39463p = "ontouchup";

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final String f39465r = "springboundary";

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static final String f39467t = "autocompletemode";

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public static final String f39469v = "nestedscrollflags";

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final String[] f39464q = {"autoComplete", "autoCompleteToStart", "autoCompleteToEnd", "stop", "decelerate", "decelerateAndComplete", "neverCompleteToStart", "neverCompleteToEnd"};

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final String[] f39466s = {"overshoot", "bounceStart", "bounceEnd", "bounceBoth"};

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public static final String[] f39468u = {"continuousVelocity", "spring"};

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final String[] f39470w = {"none", "disablePostScroll", "disableScroll", "supportScrollUp"};
    }

    /* JADX INFO: compiled from: TypedValues.java */
    public interface g {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final int f39479i = 501;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final int f39480j = 502;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final int f39481k = 503;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final int f39482l = 504;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final int f39483m = 505;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final int f39484n = 506;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final int f39485o = 507;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final int f39486p = 508;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final int f39487q = 509;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final int f39488r = 510;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final String f39471a = "KeyPosition";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final String f39472b = "transitionEasing";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final String f39473c = "drawPath";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final String f39474d = "percentWidth";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final String f39475e = "percentHeight";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final String f39476f = "sizePercent";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final String f39477g = "percentX";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final String f39478h = "percentY";

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final String[] f39489s = {"transitionEasing", "drawPath", "percentWidth", "percentHeight", "sizePercent", "percentX", "percentY"};

        static int a(String str) {
            str.getClass();
            switch (str) {
                case "transitionEasing":
                    return 501;
                case "percentWidth":
                    return 503;
                case "percentHeight":
                    return 504;
                case "drawPath":
                    return 502;
                case "sizePercent":
                    return 505;
                case "percentX":
                    return f39484n;
                case "percentY":
                    return 507;
                default:
                    return -1;
            }
        }

        static int getType(int i10) {
            if (i10 == 100) {
                return 2;
            }
            if (i10 == 101) {
                return 8;
            }
            switch (i10) {
                case 501:
                case 502:
                    return 8;
                case 503:
                case 504:
                case 505:
                case f39484n /* 506 */:
                case 507:
                    return 4;
                case f39486p /* 508 */:
                    return 2;
                default:
                    return -1;
            }
        }
    }

    /* JADX INFO: compiled from: TypedValues.java */
    public interface h {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final int f39499j = 700;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final int f39500k = 701;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final int f39501l = 702;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final int f39502m = 509;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final int f39503n = 704;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final int f39504o = 705;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final int f39505p = 706;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final int f39506q = 707;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final String f39490a = "Transitions";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final String f39491b = "duration";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final String f39492c = "from";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final String f39493d = "to";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final String f39494e = "pathMotionArc";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final String f39495f = "autoTransition";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final String f39496g = "motionInterpolator";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final String f39497h = "staggered";

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final String f39498i = "transitionFlags";

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final String[] f39507r = {"duration", "from", "to", "pathMotionArc", "autoTransition", "motionInterpolator", "staggered", "from", "transitionFlags"};

        static int a(String str) {
            str.getClass();
            switch (str) {
                case "transitionFlags":
                    return f39506q;
                case "duration":
                    return 700;
                case "motionInterpolator":
                    return f39504o;
                case "autoTransition":
                    return f39503n;
                case "to":
                    return f39501l;
                case "from":
                    return f39500k;
                case "pathMotionArc":
                    return 509;
                case "staggered":
                    return f39505p;
                default:
                    return -1;
            }
        }

        static int getType(int i10) {
            if (i10 == 509) {
                return 2;
            }
            switch (i10) {
                case 700:
                    return 2;
                case f39500k /* 701 */:
                case f39501l /* 702 */:
                    return 8;
                default:
                    switch (i10) {
                        case f39504o /* 705 */:
                        case f39506q /* 707 */:
                            return 8;
                        case f39505p /* 706 */:
                            return 4;
                        default:
                            return -1;
                    }
            }
        }
    }

    /* JADX INFO: compiled from: TypedValues.java */
    public interface i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final String f39508a = "KeyTrigger";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final String f39509b = "viewTransitionOnCross";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final String f39510c = "viewTransitionOnPositiveCross";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final String f39511d = "viewTransitionOnNegativeCross";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final String f39512e = "postLayout";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final String f39513f = "triggerSlack";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final String f39514g = "triggerCollisionView";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final String f39515h = "triggerCollisionId";

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final String f39516i = "triggerID";

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final String f39517j = "positiveCross";

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final String f39518k = "negativeCross";

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final String f39519l = "triggerReceiver";

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final String f39520m = "CROSS";

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final String[] f39521n = {"viewTransitionOnCross", "viewTransitionOnPositiveCross", "viewTransitionOnNegativeCross", "postLayout", "triggerSlack", "triggerCollisionView", "triggerCollisionId", "triggerID", "positiveCross", "negativeCross", "triggerReceiver", "CROSS"};

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final int f39522o = 301;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final int f39523p = 302;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final int f39524q = 303;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final int f39525r = 304;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final int f39526s = 305;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static final int f39527t = 306;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public static final int f39528u = 307;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public static final int f39529v = 308;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final int f39530w = 309;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static final int f39531x = 310;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final int f39532y = 311;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final int f39533z = 312;

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        static int a(String str) {
            byte b10;
            str.getClass();
            switch (str.hashCode()) {
                case -1594793529:
                    b10 = !str.equals("positiveCross") ? (byte) -1 : (byte) 0;
                    break;
                case -966421266:
                    b10 = !str.equals("viewTransitionOnPositiveCross") ? (byte) -1 : (byte) 1;
                    break;
                case -786670827:
                    b10 = !str.equals("triggerCollisionId") ? (byte) -1 : (byte) 2;
                    break;
                case -648752941:
                    b10 = !str.equals("triggerID") ? (byte) -1 : (byte) 3;
                    break;
                case -638126837:
                    b10 = !str.equals("negativeCross") ? (byte) -1 : (byte) 4;
                    break;
                case -76025313:
                    b10 = !str.equals("triggerCollisionView") ? (byte) -1 : (byte) 5;
                    break;
                case -9754574:
                    b10 = !str.equals("viewTransitionOnNegativeCross") ? (byte) -1 : (byte) 6;
                    break;
                case 64397344:
                    b10 = !str.equals("CROSS") ? (byte) -1 : (byte) 7;
                    break;
                case 364489912:
                    b10 = !str.equals("triggerSlack") ? (byte) -1 : (byte) 8;
                    break;
                case 1301930599:
                    b10 = !str.equals("viewTransitionOnCross") ? (byte) -1 : (byte) 9;
                    break;
                case 1401391082:
                    b10 = !str.equals("postLayout") ? (byte) -1 : (byte) 10;
                    break;
                case 1535404999:
                    b10 = !str.equals("triggerReceiver") ? (byte) -1 : com.google.common.base.c.f81822m;
                    break;
                default:
                    b10 = -1;
                    break;
            }
            switch (b10) {
                case 0:
                    return 309;
                case 1:
                    return 302;
                case 2:
                    return 307;
                case 3:
                    return 308;
                case 4:
                    return 310;
                case 5:
                    return 306;
                case 6:
                    return 303;
                case 7:
                    return 312;
                case 8:
                    return 305;
                case 9:
                    return 301;
                case 10:
                    return 304;
                case 11:
                    return 311;
                default:
                    return -1;
            }
        }
    }

    int a(String str);

    boolean b(int i10, int i11);

    boolean c(int i10, float f10);

    boolean d(int i10, boolean z10);

    boolean e(int i10, String str);
}
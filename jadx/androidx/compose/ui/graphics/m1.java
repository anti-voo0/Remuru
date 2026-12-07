package androidx.compose.ui.graphics;

import androidx.annotation.c1;
import androidx.compose.ui.graphics.o4;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Bezier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0017\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u001c\n\u0002\u0010\u0002\n\u0002\b%\u001a\u001f\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0005\u001a'\u0010\t\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\n\u001a/\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a7\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a'\u0010\u0013\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0013\u0010\n\u001a\u001f\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0015\u0010\u0005\u001a \u0010\u0016\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0082\b¢\u0006\u0004\b\u0016\u0010\u0017\u001a'\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0018\u0010\n\u001a/\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0019\u0010\u000f\u001a2\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0082\b¢\u0006\u0004\b\u001e\u0010\u001f\u001a9\u0010 \u001a\u00020\u001c2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b \u0010!\u001a/\u0010$\u001a\u00020\u001c2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b$\u0010%\u001a)\u0010'\u001a\u00020&2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b'\u0010(\u001a)\u0010)\u001a\u00020&2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0000¢\u0006\u0004\b)\u0010(\u001aA\u0010,\u001a\u00020&2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b,\u0010-\u001a\u001c\u00100\u001a\u00020\"*\u00020.2\u0006\u0010/\u001a\u00020.H\u0080\b¢\u0006\u0004\b0\u00101\u001a\u001c\u00102\u001a\u00020\"*\u00020\u00022\u0006\u0010/\u001a\u00020\u0002H\u0080\b¢\u0006\u0004\b2\u00103\u001a\u0018\u0010/\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0082\b¢\u0006\u0004\b/\u00104\u001a'\u00105\u001a\u00020\u001c2\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b5\u00106\u001a'\u00108\u001a\u00020\u001c2\u0006\u00107\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0002H\u0000¢\u0006\u0004\b8\u00109\u001a'\u0010=\u001a\u00020\"2\u0006\u0010:\u001a\u00020\u00022\u0006\u0010;\u001a\u00020\u00022\u0006\u0010<\u001a\u00020\u0002H\u0002¢\u0006\u0004\b=\u0010>\u001a7\u0010A\u001a\u00020\u001c2\u0006\u00107\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010?\u001a\u00020\u001a2\u0006\u0010@\u001a\u00020\u001aH\u0000¢\u0006\u0004\bA\u0010B\u001a7\u0010D\u001a\u00020\u001c2\u0006\u00107\u001a\u00020\u001a2\u0006\u0010C\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010@\u001a\u00020\u001aH\u0002¢\u0006\u0004\bD\u0010E\u001a\u001f\u0010H\u001a\u00020\u001c2\u0006\u0010F\u001a\u00020\u001a2\u0006\u0010G\u001a\u00020\u001aH\u0002¢\u0006\u0004\bH\u0010I\u001a'\u0010L\u001a\u00020K2\u0006\u0010J\u001a\u00020\u001a2\u0006\u0010G\u001a\u00020\u001a2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\bL\u0010M\u001a\u001f\u0010N\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0002H\u0002¢\u0006\u0004\bN\u0010\u0017\u001a7\u0010P\u001a\u00020\u001c2\u0006\u00107\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010O\u001a\u00020\u001a2\u0006\u0010@\u001a\u00020\u001aH\u0000¢\u0006\u0004\bP\u0010B\u001a/\u0010Q\u001a\u00020\u001c2\u0006\u00107\u001a\u00020\u001a2\u0006\u0010C\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0002H\u0002¢\u0006\u0004\bQ\u0010R\u001a'\u0010U\u001a\u00020\u001c2\u0006\u0010S\u001a\u00020\u001a2\u0006\u0010G\u001a\u00020\u001a2\u0006\u0010T\u001a\u00020\u001aH\u0002¢\u0006\u0004\bU\u0010V\u001a\u001f\u0010\u0003\u001a\u00020\u001c2\u0006\u0010S\u001a\u00020\u001a2\u0006\u0010W\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u0003\u0010I\u001a7\u0010Z\u001a\u00020K2\u0006\u0010J\u001a\u00020\u001a2\u0006\u0010X\u001a\u00020\u001c2\u0006\u0010G\u001a\u00020\u001a2\u0006\u0010Y\u001a\u00020\u001c2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\bZ\u0010[\u001aO\u0010a\u001a\u00020\u00022\u0006\u0010\\\u001a\u00020\u00022\u0006\u0010:\u001a\u00020\u00022\u0006\u0010]\u001a\u00020\u00022\u0006\u0010;\u001a\u00020\u00022\u0006\u0010^\u001a\u00020\u00022\u0006\u0010<\u001a\u00020\u00022\u0006\u0010_\u001a\u00020\u00022\u0006\u0010`\u001a\u00020\u0002H\u0000¢\u0006\u0004\ba\u0010b\"\u0014\u0010e\u001a\u00020.8\u0002X\u0082T¢\u0006\u0006\n\u0004\bc\u0010d\"\u0014\u0010f\u001a\u00020.8\u0002X\u0082T¢\u0006\u0006\n\u0004\b/\u0010d\"\u0014\u0010h\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b0\u0010g\"\u0019\u0010j\u001a\u00020\u0002*\u00020\u00008Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\bg\u0010i\"\u0018\u0010k\u001a\u00020\u0002*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bd\u0010i\"\u0019\u0010m\u001a\u00020\u0002*\u00020\u00008Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\bl\u0010i\"\u0018\u0010o\u001a\u00020\u0002*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bn\u0010i¨\u0006p"}, d2 = {"Landroidx/compose/ui/graphics/o4;", "segment", "", "t", "r", "(Landroidx/compose/ui/graphics/o4;F)F", "s", "p0y", "p1y", "p", "(FFF)F", "p0", "p1", "p2", "q", "(FFFF)F", "p3", "o", "(FFFFF)F", "n", "fraction", "y", "w", "(FF)F", "x", "v", "", "roots", "", "index", "z", "(FF[FI)I", "B", "(FFF[FI)I", "", "horizontal", "u", "(Landroidx/compose/ui/graphics/o4;Z[FI)I", "Landroidx/collection/t;", "g", "(Landroidx/compose/ui/graphics/o4;[FI)J", "i", "p2y", "p3y", "e", "(FFFF[FI)J", "", "b", "c", "(DD)Z", "d", "(FF)Z", "(F)F", "Q", "(F[FI)I", "points", "I", "([FFF)I", "y0", "y1", "y2", "H", "(FFF)Z", "tmpQuadratics", "tmpRoots", "M", "([FFF[F[F)I", "offset", "K", "([FIFF[F)I", "quadratic", "dst", "L", "([F[F)I", "src", "", "O", "([F[FF)V", "P", "tmpCubics", "m", "J", "([FIFF)I", "cubic", "tmpRoot", "l", "([F[F[F)I", "dstRoots", "srcOffset", "dstOffset", "N", "([FI[FIF)V", "x0", "x1", "x2", "x3", "y3", "k", "(FFFFFFFF)F", "a", "D", "Tau", "Epsilon", "F", "FloatEpsilon", "(Landroidx/compose/ui/graphics/o4;)F", "startX", "endX", "G", "startY", "E", "endY", "ui-graphics"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBezier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Bezier.kt\nandroidx/compose/ui/graphics/BezierKt\n+ 2 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n*L\n1#1,1001:1\n151#1:1002\n469#1:1003\n470#1:1014\n469#1:1015\n470#1:1026\n469#1:1027\n470#1:1038\n469#1:1039\n470#1:1050\n469#1:1051\n470#1:1062\n451#1:1063\n451#1:1064\n451#1:1065\n469#1:1066\n470#1:1077\n469#1:1078\n470#1:1089\n469#1:1090\n470#1:1101\n469#1:1112\n470#1:1123\n469#1:1124\n470#1:1135\n469#1:1136\n470#1:1147\n469#1:1148\n470#1:1159\n469#1:1160\n470#1:1171\n469#1:1172\n470#1:1183\n270#1:1184\n270#1:1185\n975#1:1186\n975#1:1187\n989#1:1188\n989#1:1189\n270#1:1190\n469#1:1201\n470#1:1212\n453#1:1213\n453#1:1216\n65#2,10:1004\n65#2,10:1016\n65#2,10:1028\n65#2,10:1040\n65#2,10:1052\n65#2,10:1067\n65#2,10:1079\n65#2,10:1091\n83#2,10:1102\n65#2,10:1113\n65#2,10:1125\n65#2,10:1137\n65#2,10:1149\n65#2,10:1161\n65#2,10:1173\n65#2,10:1191\n65#2,10:1202\n46#2:1214\n56#2:1215\n65#2,10:1217\n*S KotlinDebug\n*F\n+ 1 Bezier.kt\nandroidx/compose/ui/graphics/BezierKt\n*L\n131#1:1002\n131#1:1003\n131#1:1014\n151#1:1015\n151#1:1026\n171#1:1027\n171#1:1038\n174#1:1039\n174#1:1050\n176#1:1051\n176#1:1062\n205#1:1063\n207#1:1064\n209#1:1065\n212#1:1066\n212#1:1077\n217#1:1078\n217#1:1089\n220#1:1090\n220#1:1101\n241#1:1112\n241#1:1123\n244#1:1124\n244#1:1135\n247#1:1136\n247#1:1147\n251#1:1148\n251#1:1159\n254#1:1160\n254#1:1171\n261#1:1172\n261#1:1183\n344#1:1184\n359#1:1185\n378#1:1186\n379#1:1187\n403#1:1188\n404#1:1189\n436#1:1190\n480#1:1201\n480#1:1212\n615#1:1213\n796#1:1216\n131#1:1004,10\n151#1:1016,10\n171#1:1028,10\n174#1:1040,10\n176#1:1052,10\n212#1:1067,10\n217#1:1079,10\n220#1:1091,10\n237#1:1102,10\n241#1:1113,10\n244#1:1125,10\n247#1:1137,10\n251#1:1149,10\n254#1:1161,10\n261#1:1173,10\n469#1:1191,10\n480#1:1202,10\n780#1:1214\n783#1:1215\n836#1:1217,10\n*E\n"})
public final class m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final double f32746a = 6.283185307179586d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final double f32747b = 1.0E-7d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f32748c = 1.05E-6f;

    /* JADX INFO: compiled from: Bezier.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32749a;

        static {
            int[] iArr = new int[o4.a.values().length];
            try {
                iArr[o4.a.Move.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[o4.a.Line.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[o4.a.Quadratic.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[o4.a.Cubic.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[o4.a.Conic.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[o4.a.Close.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[o4.a.Done.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f32749a = iArr;
        }
    }

    static /* synthetic */ int A(float f10, float f11, float[] fArr, int i10, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            i10 = 0;
        }
        return Q((-f10) / (f11 - f10), fArr, i10);
    }

    private static final int B(float f10, float f11, float f12, float[] fArr, int i10) {
        double d10 = f10;
        double d11 = f11;
        double d12 = f12;
        double d13 = d11 * 2.0d;
        double d14 = (d10 - d13) + d12;
        if (d14 == 0.0d) {
            if (d11 == d12) {
                return 0;
            }
            return Q((float) ((d13 - d12) / (d13 - (d12 * 2.0d))), fArr, i10);
        }
        double d15 = -Math.sqrt((d11 * d11) - (d12 * d10));
        double d16 = (-d10) + d11;
        int iQ = Q((float) ((-(d15 + d16)) / d14), fArr, i10);
        int iQ2 = iQ + Q((float) ((d15 - d16) / d14), fArr, i10 + iQ);
        if (iQ2 <= 1) {
            return iQ2;
        }
        float f13 = fArr[i10];
        int i11 = i10 + 1;
        float f14 = fArr[i11];
        if (f13 <= f14) {
            return f13 == f14 ? iQ2 - 1 : iQ2;
        }
        fArr[i10] = f14;
        fArr[i11] = f13;
        return iQ2;
    }

    static /* synthetic */ int C(float f10, float f11, float f12, float[] fArr, int i10, int i11, Object obj) {
        if ((i11 & 16) != 0) {
            i10 = 0;
        }
        return B(f10, f11, f12, fArr, i10);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final float D(o4 o4Var) {
        float[] fArrA = o4Var.a();
        int i10 = a.f32749a[o4Var.b().ordinal()];
        char c10 = 2;
        if (i10 != 2) {
            if (i10 == 3) {
                c10 = 4;
            } else if (i10 == 4) {
                c10 = 6;
            } else if (i10 != 5) {
                c10 = 0;
            }
        }
        return fArrA[c10];
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final float E(o4 o4Var) {
        float[] fArrA = o4Var.a();
        int i10 = a.f32749a[o4Var.b().ordinal()];
        char c10 = 3;
        if (i10 != 2) {
            if (i10 == 3) {
                c10 = 5;
            } else if (i10 == 4) {
                c10 = 7;
            } else if (i10 != 5) {
                c10 = 0;
            }
        }
        return fArrA[c10];
    }

    private static final float F(o4 o4Var) {
        return o4Var.a()[0];
    }

    private static final float G(o4 o4Var) {
        return o4Var.a()[1];
    }

    private static final boolean H(float f10, float f11, float f12) {
        return !(Math.signum(f11 - f12) + Math.signum(f10 - f11) == 0.0f);
    }

    public static final int I(@qd.l float[] fArr, float f10, float f11) {
        int i10;
        float f12;
        if (fArr.length < 4) {
            return 0;
        }
        float f13 = fArr[0];
        float f14 = fArr[1];
        float f15 = fArr[2];
        float f16 = fArr[3];
        float f17 = f16 - f14;
        if (f14 > f16) {
            i10 = -1;
            f12 = f14;
        } else {
            i10 = 1;
            f12 = f16;
            f16 = f14;
        }
        if (f11 < f16 || f11 >= f12) {
            return 0;
        }
        float f18 = ((f11 - f14) * (f15 - f13)) - ((f10 - f13) * f17);
        if (f18 == 0.0f || ((int) Math.signum(f18)) == i10) {
            return 0;
        }
        return i10;
    }

    private static final int J(float[] fArr, int i10, float f10, float f11) {
        int i11;
        int i12 = i10 + 1;
        float f12 = fArr[i12];
        int i13 = i10 + 7;
        float f13 = fArr[i13];
        if (f12 > f13) {
            i11 = -1;
            f13 = f12;
            f12 = f13;
        } else {
            i11 = 1;
        }
        if (f11 >= f12 && f11 < f13) {
            float f14 = fArr[i10];
            float f15 = fArr[i10 + 2];
            float f16 = fArr[i10 + 4];
            float f17 = fArr[i10 + 6];
            if (f10 < Math.min(f14, Math.min(f15, Math.min(f16, f17)))) {
                return 0;
            }
            if (f10 <= Math.max(f14, Math.max(f15, Math.max(f16, f17)))) {
                float f18 = fArr[i12];
                float f19 = fArr[i10 + 3];
                float f20 = fArr[i10 + 5];
                float f21 = fArr[i13];
                float fV = v(f18 - f11, f19 - f11, f20 - f11, f21 - f11);
                if (Float.isNaN(fV)) {
                    return 0;
                }
                float fO = o(f14, f15, f16, f17, fV);
                if ((Math.abs(fO - f10) >= f32748c || (f10 == f17 && f11 == f21)) && fO < f10) {
                }
            }
            return i11;
        }
        return 0;
    }

    private static final int K(float[] fArr, int i10, float f10, float f11, float[] fArr2) {
        int i11;
        float f12;
        float f13;
        float f14 = fArr[i10 + 1];
        float f15 = fArr[i10 + 5];
        if (f14 > f15) {
            i11 = -1;
            f13 = f14;
            f12 = f15;
        } else {
            i11 = 1;
            f12 = f14;
            f13 = f15;
        }
        if (f11 >= f12 && f11 < f13) {
            float f16 = fArr[i10 + 3];
            float fQ = C((f14 - (f16 * 2.0f)) + f15, (f16 - f14) * 2.0f, f14 - f11, fArr2, 0, 16, null) == 0 ? fArr[(1 - i11) * 2] : q(fArr[0], fArr[2], fArr[4], fArr2[0]);
            if ((Math.abs(fQ - f10) >= f32748c || (f10 == fArr[4] && f11 == f15)) && fQ < f10) {
                return i11;
            }
        }
        return 0;
    }

    private static final int L(float[] fArr, float[] fArr2) {
        if (fArr.length < 6 || fArr2.length < 6) {
            return 0;
        }
        float f10 = fArr[1];
        float f11 = fArr[3];
        float f12 = fArr[5];
        if (!H(f10, f11, f12)) {
            float f13 = f10 - f11;
            float fP = P(f13, (f13 - f11) + f12);
            if (!Float.isNaN(fP)) {
                O(fArr, fArr2, fP);
                return 1;
            }
            if (Math.abs(f13) >= Math.abs(f11 - f12)) {
                f10 = f12;
            }
            f11 = f10;
        }
        ArraysKt.y0(fArr, fArr2, 0, 0, 6);
        fArr2[3] = f11;
        return 0;
    }

    public static final int M(@qd.l float[] fArr, float f10, float f11, @qd.l float[] fArr2, @qd.l float[] fArr3) {
        if (H(fArr[1], fArr[3], fArr[5])) {
            return K(fArr, 0, f10, f11, fArr3);
        }
        int iL = L(fArr, fArr2);
        int iK = K(fArr2, 0, f10, f11, fArr3);
        return iL > 0 ? iK + K(fArr2, 4, f10, f11, fArr3) : iK;
    }

    private static final void N(float[] fArr, int i10, float[] fArr2, int i11, float f10) {
        if (fArr.length >= i10 + 8 && fArr2.length >= i11 + 14) {
            if (f10 >= 1.0f) {
                ArraysKt.y0(fArr, fArr2, i11, i10, 8);
                float f11 = fArr[i10 + 6];
                float f12 = fArr[i10 + 7];
                fArr2[i11 + 8] = f11;
                fArr2[i11 + 9] = f12;
                fArr2[i11 + 10] = f11;
                fArr2[i11 + 11] = f12;
                fArr2[i11 + 12] = f11;
                fArr2[i11 + 13] = f12;
                return;
            }
            float f13 = fArr[i10];
            float f14 = fArr[i10 + 1];
            fArr2[i11] = f13;
            fArr2[i11 + 1] = f14;
            float f15 = fArr[i10 + 2];
            float f16 = fArr[i10 + 3];
            float fR = androidx.compose.ui.util.f.r(f13, f15, f10);
            float fR2 = androidx.compose.ui.util.f.r(f14, f16, f10);
            fArr2[i11 + 2] = fR;
            fArr2[i11 + 3] = fR2;
            float f17 = fArr[i10 + 4];
            float f18 = fArr[i10 + 5];
            float fR3 = androidx.compose.ui.util.f.r(f15, f17, f10);
            float fR4 = androidx.compose.ui.util.f.r(f16, f18, f10);
            float fR5 = androidx.compose.ui.util.f.r(fR, fR3, f10);
            float fR6 = androidx.compose.ui.util.f.r(fR2, fR4, f10);
            fArr2[i11 + 4] = fR5;
            fArr2[i11 + 5] = fR6;
            float f19 = fArr[i10 + 6];
            float f20 = fArr[i10 + 7];
            float fR7 = androidx.compose.ui.util.f.r(f17, f19, f10);
            float fR8 = androidx.compose.ui.util.f.r(f18, f20, f10);
            float fR9 = androidx.compose.ui.util.f.r(fR3, fR7, f10);
            float fR10 = androidx.compose.ui.util.f.r(fR4, fR8, f10);
            float fR11 = androidx.compose.ui.util.f.r(fR5, fR9, f10);
            float fR12 = androidx.compose.ui.util.f.r(fR6, fR10, f10);
            fArr2[i11 + 6] = fR11;
            fArr2[i11 + 7] = fR12;
            fArr2[i11 + 8] = fR9;
            fArr2[i11 + 9] = fR10;
            fArr2[i11 + 10] = fR7;
            fArr2[i11 + 11] = fR8;
            fArr2[i11 + 12] = f19;
            fArr2[i11 + 13] = f20;
        }
    }

    private static final void O(float[] fArr, float[] fArr2, float f10) {
        if (fArr.length >= 6 && fArr2.length >= 10) {
            float f11 = fArr[0];
            float f12 = fArr[1];
            float f13 = fArr[2];
            float f14 = fArr[3];
            float f15 = fArr[4];
            float f16 = fArr[5];
            float fR = androidx.compose.ui.util.f.r(f11, f13, f10);
            float fR2 = androidx.compose.ui.util.f.r(f12, f14, f10);
            fArr2[0] = f11;
            fArr2[1] = f12;
            fArr2[2] = fR;
            fArr2[3] = fR2;
            float fR3 = androidx.compose.ui.util.f.r(f13, f15, f10);
            float fR4 = androidx.compose.ui.util.f.r(f14, f16, f10);
            float fR5 = androidx.compose.ui.util.f.r(fR, fR3, f10);
            float fR6 = androidx.compose.ui.util.f.r(fR2, fR4, f10);
            fArr2[4] = fR5;
            fArr2[5] = fR6;
            fArr2[6] = fR3;
            fArr2[7] = fR4;
            fArr2[8] = f15;
            fArr2[9] = f16;
        }
    }

    private static final float P(float f10, float f11) {
        if (f10 < 0.0f) {
            f10 = -f10;
            f11 = -f11;
        }
        if (f11 == 0.0f || f10 == 0.0f || f10 >= f11) {
            return Float.NaN;
        }
        float f12 = f10 / f11;
        if (f12 == 0.0f) {
            return Float.NaN;
        }
        return f12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int Q(float f10, float[] fArr, int i10) {
        float f11 = f10 >= 0.0f ? f10 : 0.0f;
        if (f11 > 1.0f) {
            f11 = 1.0f;
        }
        if (Math.abs(f11 - f10) > f32748c) {
            f11 = Float.NaN;
        }
        fArr[i10] = f11;
        return !Float.isNaN(f11) ? 1 : 0;
    }

    private static final float b(float f10) {
        float f11 = f10 >= 0.0f ? f10 : 0.0f;
        if (f11 > 1.0f) {
            f11 = 1.0f;
        }
        if (Math.abs(f11 - f10) > f32748c) {
            return Float.NaN;
        }
        return f11;
    }

    public static final boolean c(double d10, double d11) {
        return Math.abs(d10 - d11) < f32747b;
    }

    public static final boolean d(float f10, float f11) {
        return Math.abs(f10 - f11) < f32748c;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static final long e(float f10, float f11, float f12, float f13, @qd.l float[] fArr, int i10) {
        float f14 = (f11 - f10) * 3.0f;
        float f15 = (f12 - f11) * 3.0f;
        float f16 = (f13 - f12) * 3.0f;
        int iB = B(f14, f15, f16, fArr, i10);
        float f17 = (f15 - f14) * 2.0f;
        int iQ = iB + Q((-f17) / (((f16 - f15) * 2.0f) - f17), fArr, i10 + iB);
        float fMin = Math.min(f10, f13);
        float fMax = Math.max(f10, f13);
        for (int i11 = 0; i11 < iQ; i11++) {
            float fO = o(f10, f11, f12, f13, fArr[i11]);
            fMin = Math.min(fMin, fO);
            fMax = Math.max(fMax, fO);
        }
        return androidx.collection.t.d(fMin, fMax);
    }

    public static /* synthetic */ long f(float f10, float f11, float f12, float f13, float[] fArr, int i10, int i11, Object obj) {
        if ((i11 & 32) != 0) {
            i10 = 0;
        }
        return e(f10, f11, f12, f13, fArr, i10);
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static final long g(@qd.l o4 o4Var, @qd.l float[] fArr, int i10) {
        int iU = u(o4Var, true, fArr, i10);
        float fMin = Math.min(o4Var.a()[0], D(o4Var));
        float fMax = Math.max(o4Var.a()[0], D(o4Var));
        for (int i11 = 0; i11 < iU; i11++) {
            float fR = r(o4Var, fArr[i11]);
            fMin = Math.min(fMin, fR);
            fMax = Math.max(fMax, fR);
        }
        return androidx.collection.t.d(fMin, fMax);
    }

    public static /* synthetic */ long h(o4 o4Var, float[] fArr, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return g(o4Var, fArr, i10);
    }

    public static final long i(@qd.l o4 o4Var, @qd.l float[] fArr, int i10) {
        int iU = u(o4Var, false, fArr, i10);
        float fMin = Math.min(o4Var.a()[1], E(o4Var));
        float fMax = Math.max(o4Var.a()[1], E(o4Var));
        for (int i11 = 0; i11 < iU; i11++) {
            float fS = s(o4Var, fArr[i11]);
            fMin = Math.min(fMin, fS);
            fMax = Math.max(fMax, fS);
        }
        return androidx.collection.t.d(fMin, fMax);
    }

    public static /* synthetic */ long j(o4 o4Var, float[] fArr, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return i(o4Var, fArr, i10);
    }

    public static final float k(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        return ((((((f10 / 3.0f) + f14) * f17) + (androidx.appcompat.graphics.drawable.d.a(f10, f14, f13, ((f12 + f14) * (f17 - f11)) - ((f13 + f15) * (f16 - f10))) - ((f11 - f15) * f12))) - (((f11 / 3.0f) + f15) * f16)) * 3.0f) / 20.0f;
    }

    private static final int l(float[] fArr, float[] fArr2, float[] fArr3) {
        int iT = t(fArr, fArr3);
        int i10 = 0;
        if (iT == 0) {
            if (fArr2.length < 8) {
                return 0;
            }
            ArraysKt.y0(fArr, fArr2, 0, 0, 8);
            return iT;
        }
        int i11 = 0;
        float f10 = 0.0f;
        while (i10 < iT) {
            float f11 = (fArr3[i10] - f10) / (1.0f - f10);
            if (f11 < 0.0f) {
                f11 = 0.0f;
            }
            f10 = f11 > 1.0f ? 1.0f : f11;
            N(fArr, i11, fArr2, i11, f10);
            i11 += 6;
            i10++;
            fArr = fArr2;
        }
        return iT;
    }

    public static final int m(@qd.l float[] fArr, float f10, float f11, @qd.l float[] fArr2, @qd.l float[] fArr3) {
        int iL = l(fArr, fArr2, fArr3);
        int iJ = 0;
        if (iL >= 0) {
            int i10 = 0;
            while (true) {
                iJ += J(fArr2, i10 * 6, f10, f11);
                if (i10 == iL) {
                    break;
                }
                i10++;
            }
        }
        return iJ;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static final float n(float f10, float f11, float f12) {
        return ((((((f10 - f11) + 0.33333334f) * f12) + (f11 - (2.0f * f10))) * f12) + f10) * 3.0f * f12;
    }

    private static final float o(float f10, float f11, float f12, float f13, float f14) {
        float f15 = (((f11 - f12) * 3.0f) + f13) - f10;
        return (((((f15 * f14) + (((f12 - (2.0f * f11)) + f10) * 3.0f)) * f14) + ((f11 - f10) * 3.0f)) * f14) + f10;
    }

    private static final float p(float f10, float f11, float f12) {
        return androidx.appcompat.graphics.drawable.d.a(f11, f10, f12, f10);
    }

    private static final float q(float f10, float f11, float f12, float f13) {
        return (((((f12 - (f11 * 2.0f)) + f10) * f13) + ((f11 - f10) * 2.0f)) * f13) + f10;
    }

    private static final float r(o4 o4Var, float f10) {
        float[] fArrA = o4Var.a();
        int i10 = a.f32749a[o4Var.b().ordinal()];
        if (i10 == 1) {
            return fArrA[0];
        }
        if (i10 == 2) {
            return p(fArrA[0], fArrA[2], f10);
        }
        if (i10 == 3) {
            return q(fArrA[0], fArrA[2], fArrA[4], f10);
        }
        if (i10 != 4) {
            return Float.NaN;
        }
        return o(fArrA[0], fArrA[2], fArrA[4], fArrA[6], f10);
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static final float s(@qd.l o4 o4Var, float f10) {
        float[] fArrA = o4Var.a();
        int i10 = a.f32749a[o4Var.b().ordinal()];
        if (i10 == 1) {
            return fArrA[1];
        }
        if (i10 == 2) {
            return p(fArrA[1], fArrA[3], f10);
        }
        if (i10 == 3) {
            return q(fArrA[1], fArrA[3], fArrA[5], f10);
        }
        if (i10 != 4) {
            return Float.NaN;
        }
        return o(fArrA[1], fArrA[3], fArrA[5], fArrA[7], f10);
    }

    private static final int t(float[] fArr, float[] fArr2) {
        float f10 = fArr[1];
        float f11 = fArr[3];
        float f12 = fArr[5];
        return B(androidx.appcompat.graphics.drawable.d.a(f11, f12, 3.0f, fArr[7] - f10), (((f10 - f11) - f11) - f12) * 2.0f, f11 - f10, fArr2, 0);
    }

    private static final int u(o4 o4Var, boolean z10, float[] fArr, int i10) {
        int i11 = !z10 ? 1 : 0;
        float[] fArrA = o4Var.a();
        int i12 = a.f32749a[o4Var.b().ordinal()];
        if (i12 == 3) {
            float f10 = 2;
            float f11 = fArrA[i11 + 2];
            float f12 = (f11 - fArrA[i11]) * f10;
            return Q((-f12) / (((fArrA[i11 + 4] - f11) * f10) - f12), fArr, i10);
        }
        if (i12 != 4) {
            return 0;
        }
        float f13 = fArrA[i11 + 2];
        float f14 = (f13 - fArrA[i11]) * 3.0f;
        float f15 = fArrA[i11 + 4];
        float f16 = (f15 - f13) * 3.0f;
        float f17 = (fArrA[i11 + 6] - f15) * 3.0f;
        int iB = B(f14, f16, f17, fArr, i10);
        float f18 = (f16 - f14) * 2.0f;
        return iB + Q((-f18) / (((f17 - f16) * 2.0f) - f18), fArr, i10 + iB);
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static final float v(float f10, float f11, float f12, float f13) {
        float f14;
        float f15;
        double d10 = f10;
        double d11 = ((d10 - (((double) f11) * 2.0d)) + ((double) f12)) * 3.0d;
        double d12 = ((double) (f11 - f10)) * 3.0d;
        double d13 = (((double) (f11 - f12)) * 3.0d) + ((double) (-f10)) + ((double) f13);
        if (Math.abs(d13 - 0.0d) < f32747b) {
            if (Math.abs(d11 - 0.0d) < f32747b) {
                if (Math.abs(d12 - 0.0d) < f32747b) {
                    return Float.NaN;
                }
                float f16 = (float) ((-d10) / d12);
                f14 = f16 >= 0.0f ? f16 : 0.0f;
                f15 = f14 <= 1.0f ? f14 : 1.0f;
                if (Math.abs(f15 - f16) > f32748c) {
                    return Float.NaN;
                }
                return f15;
            }
            double dSqrt = Math.sqrt((d12 * d12) - ((4.0d * d11) * d10));
            double d14 = d11 * 2.0d;
            float f17 = (float) ((dSqrt - d12) / d14);
            float f18 = f17 < 0.0f ? 0.0f : f17;
            if (f18 > 1.0f) {
                f18 = 1.0f;
            }
            if (Math.abs(f18 - f17) > f32748c) {
                f18 = Float.NaN;
            }
            if (!Float.isNaN(f18)) {
                return f18;
            }
            float f19 = (float) (((-d12) - dSqrt) / d14);
            f14 = f19 >= 0.0f ? f19 : 0.0f;
            f15 = f14 <= 1.0f ? f14 : 1.0f;
            if (Math.abs(f15 - f19) > f32748c) {
                return Float.NaN;
            }
            return f15;
        }
        double d15 = d11 / d13;
        double d16 = d12 / d13;
        double d17 = d10 / d13;
        double dA = androidx.compose.animation.core.o2.a(d15, d15, d16 * 3.0d, 9.0d);
        double d18 = ((d17 * 27.0d) + ((((d15 * 2.0d) * d15) * d15) - ((d15 * 9.0d) * d16))) / 54.0d;
        double d19 = dA * dA * dA;
        double d20 = (d18 * d18) + d19;
        double d21 = d15 / 3.0d;
        if (d20 >= 0.0d) {
            if (d20 != 0.0d) {
                double dSqrt2 = Math.sqrt(d20);
                float fA = (float) (((double) (androidx.compose.ui.util.f.a((float) ((-d18) + dSqrt2)) - androidx.compose.ui.util.f.a((float) (d18 + dSqrt2)))) - d21);
                f14 = fA >= 0.0f ? fA : 0.0f;
                f15 = f14 <= 1.0f ? f14 : 1.0f;
                if (Math.abs(f15 - fA) > f32748c) {
                    return Float.NaN;
                }
                return f15;
            }
            float f20 = -androidx.compose.ui.util.f.a((float) d18);
            float f21 = (float) d21;
            float f22 = (2.0f * f20) - f21;
            float f23 = f22 < 0.0f ? 0.0f : f22;
            if (f23 > 1.0f) {
                f23 = 1.0f;
            }
            if (Math.abs(f23 - f22) > f32748c) {
                f23 = Float.NaN;
            }
            if (!Float.isNaN(f23)) {
                return f23;
            }
            float f24 = (-f20) - f21;
            f14 = f24 >= 0.0f ? f24 : 0.0f;
            f15 = f14 <= 1.0f ? f14 : 1.0f;
            if (Math.abs(f15 - f24) > f32748c) {
                return Float.NaN;
            }
            return f15;
        }
        double dSqrt3 = Math.sqrt(-d19);
        double d22 = (-d18) / dSqrt3;
        if (d22 < -1.0d) {
            d22 = -1.0d;
        }
        if (d22 > 1.0d) {
            d22 = 1.0d;
        }
        double dAcos = Math.acos(d22);
        double dA2 = androidx.compose.ui.util.f.a((float) dSqrt3) * 2.0f;
        float fCos = (float) ((Math.cos(dAcos / 3.0d) * dA2) - d21);
        float f25 = fCos < 0.0f ? 0.0f : fCos;
        if (f25 > 1.0f) {
            f25 = 1.0f;
        }
        if (Math.abs(f25 - fCos) > f32748c) {
            f25 = Float.NaN;
        }
        if (!Float.isNaN(f25)) {
            return f25;
        }
        float fCos2 = (float) ((Math.cos((f32746a + dAcos) / 3.0d) * dA2) - d21);
        float f26 = fCos2 < 0.0f ? 0.0f : fCos2;
        if (f26 > 1.0f) {
            f26 = 1.0f;
        }
        if (Math.abs(f26 - fCos2) > f32748c) {
            f26 = Float.NaN;
        }
        if (!Float.isNaN(f26)) {
            return f26;
        }
        float fCos3 = (float) ((Math.cos((dAcos + 12.566370614359172d) / 3.0d) * dA2) - d21);
        f14 = fCos3 >= 0.0f ? fCos3 : 0.0f;
        f15 = f14 <= 1.0f ? f14 : 1.0f;
        if (Math.abs(f15 - fCos3) > f32748c) {
            return Float.NaN;
        }
        return f15;
    }

    private static final float w(float f10, float f11) {
        float f12 = (-f10) / (f11 - f10);
        float f13 = f12 >= 0.0f ? f12 : 0.0f;
        if (f13 > 1.0f) {
            f13 = 1.0f;
        }
        if (Math.abs(f13 - f12) > f32748c) {
            return Float.NaN;
        }
        return f13;
    }

    private static final float x(float f10, float f11, float f12) {
        float f13;
        float f14;
        double d10 = f10;
        double d11 = f11;
        double d12 = f12;
        double d13 = d11 * 2.0d;
        double d14 = (d10 - d13) + d12;
        if (d14 == 0.0d) {
            if (d11 == d12) {
                return Float.NaN;
            }
            float f15 = (float) ((d13 - d12) / (d13 - (d12 * 2.0d)));
            f13 = f15 >= 0.0f ? f15 : 0.0f;
            f14 = f13 <= 1.0f ? f13 : 1.0f;
            if (Math.abs(f14 - f15) > f32748c) {
                return Float.NaN;
            }
            return f14;
        }
        double d15 = -Math.sqrt((d11 * d11) - (d12 * d10));
        double d16 = (-d10) + d11;
        float f16 = (float) ((-(d15 + d16)) / d14);
        float f17 = f16 < 0.0f ? 0.0f : f16;
        if (f17 > 1.0f) {
            f17 = 1.0f;
        }
        if (Math.abs(f17 - f16) > f32748c) {
            f17 = Float.NaN;
        }
        if (!Float.isNaN(f17)) {
            return f17;
        }
        float f18 = (float) ((d15 - d16) / d14);
        f13 = f18 >= 0.0f ? f18 : 0.0f;
        f14 = f13 <= 1.0f ? f13 : 1.0f;
        if (Math.abs(f14 - f18) > f32748c) {
            return Float.NaN;
        }
        return f14;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static final float y(@qd.l o4 o4Var, float f10) {
        float[] fArrA = o4Var.a();
        switch (a.f32749a[o4Var.b().ordinal()]) {
            case 1:
                return Float.NaN;
            case 2:
                float f11 = fArrA[0] - f10;
                float f12 = (-f11) / ((fArrA[2] - f10) - f11);
                float f13 = f12 >= 0.0f ? f12 : 0.0f;
                if (f13 > 1.0f) {
                    f13 = 1.0f;
                }
                if (Math.abs(f13 - f12) > f32748c) {
                    return Float.NaN;
                }
                return f13;
            case 3:
                return x(fArrA[0] - f10, fArrA[2] - f10, fArrA[4] - f10);
            case 4:
                return v(fArrA[0] - f10, fArrA[2] - f10, fArrA[4] - f10, fArrA[6] - f10);
            case 5:
            case 6:
            case 7:
                return Float.NaN;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private static final int z(float f10, float f11, float[] fArr, int i10) {
        return Q((-f10) / (f11 - f10), fArr, i10);
    }
}
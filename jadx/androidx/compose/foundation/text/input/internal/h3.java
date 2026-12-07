package androidx.compose.foundation.text.input.internal;

import android.graphics.PointF;
import androidx.compose.foundation.text.r8;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: HandwritingGesture.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\t\u001a\u00020\u0006*\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\b\u001a\u0013\u0010\n\u001a\u00020\u0006*\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\b\u001a\u0013\u0010\u000b\u001a\u00020\u0006*\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\b\u001a\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a+\u0010\u0017\u001a\u00020\u0000*\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a3\u0010\u001b\u001a\u00020\u0000*\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a+\u0010\u001e\u001a\u00020\u0000*\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a3\u0010 \u001a\u00020\u0000*\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b \u0010!\u001a\u001b\u0010#\u001a\u00020\u0000*\u00020\u00012\u0006\u0010\"\u001a\u00020\u0005H\u0002¢\u0006\u0004\b#\u0010$\u001a%\u0010(\u001a\u00020\u0005*\u00020\u00102\u0006\u0010%\u001a\u00020\r2\b\u0010'\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\b(\u0010)\u001a#\u0010*\u001a\u00020\u0005*\u00020\u001d2\u0006\u0010%\u001a\u00020\r2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b*\u0010+\u001a\u001b\u0010-\u001a\u00020\u0006*\u00020,2\u0006\u0010\"\u001a\u00020\u0005H\u0002¢\u0006\u0004\b-\u0010.\u001a7\u00102\u001a\u00020\u0000*\u0004\u0018\u00010/2\u0006\u0010\u0012\u001a\u00020\u00112\b\u00101\u001a\u0004\u0018\u0001002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b2\u00103\u001a/\u00104\u001a\u00020\u0005*\u00020/2\u0006\u0010%\u001a\u00020\r2\b\u00101\u001a\u0004\u0018\u0001002\b\u0010'\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\b4\u00105\u001a9\u00108\u001a\u00020\u0000*\u0004\u0018\u00010,2\u0006\u00106\u001a\u00020\r2\u0006\u00107\u001a\u00020\r2\b\u00101\u001a\u0004\u0018\u0001002\b\u0010'\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\b8\u00109\u001a%\u0010;\u001a\u00020\u0005*\u00020/2\u0006\u0010:\u001a\u00020\r2\b\u0010'\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\b;\u0010<\u001a#\u0010@\u001a\u00020>2\u0012\u0010?\u001a\n\u0012\u0006\b\u0001\u0012\u00020>0=\"\u00020>H\u0002¢\u0006\u0004\b@\u0010A\u001a\u001f\u0010D\u001a\u00020\u00002\u0006\u0010B\u001a\u00020\u00002\u0006\u0010C\u001a\u00020\u0000H\u0002¢\u0006\u0004\bD\u0010E\"\u0014\u0010G\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\bB\u0010F\"\u0014\u0010H\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\bC\u0010F¨\u0006I"}, d2 = {"Landroidx/compose/ui/text/t4;", "", "text", "m", "(JLjava/lang/CharSequence;)J", "", "", "A", "(I)Z", "C", "D", "B", "Landroid/graphics/PointF;", "Lo0/g;", "F", "(Landroid/graphics/PointF;)J", "Landroidx/compose/foundation/text/input/internal/d7;", "Lo0/j;", "rectInScreen", "Landroidx/compose/ui/text/f4;", "granularity", "Landroidx/compose/ui/text/j4;", "inclusionStrategy", "w", "(Landroidx/compose/foundation/text/input/internal/d7;Lo0/j;ILandroidx/compose/ui/text/j4;)J", "startRectInScreen", "endRectInScreen", "y", "(Landroidx/compose/foundation/text/input/internal/d7;Lo0/j;Lo0/j;ILandroidx/compose/ui/text/j4;)J", "Landroidx/compose/foundation/text/s5;", "v", "(Landroidx/compose/foundation/text/s5;Lo0/j;ILandroidx/compose/ui/text/j4;)J", "x", "(Landroidx/compose/foundation/text/s5;Lo0/j;Lo0/j;ILandroidx/compose/ui/text/j4;)J", "offset", "E", "(Ljava/lang/CharSequence;I)J", "pointInScreen", "Landroidx/compose/ui/platform/l5;", "viewConfiguration", "r", "(Landroidx/compose/foundation/text/input/internal/d7;JLandroidx/compose/ui/platform/l5;)I", "q", "(Landroidx/compose/foundation/text/s5;JLandroidx/compose/ui/platform/l5;)I", "Landroidx/compose/ui/text/m4;", "z", "(Landroidx/compose/ui/text/m4;I)Z", "Landroidx/compose/ui/text/g0;", "Landroidx/compose/ui/layout/j0;", "layoutCoordinates", "u", "(Landroidx/compose/ui/text/g0;Lo0/j;Landroidx/compose/ui/layout/j0;ILandroidx/compose/ui/text/j4;)J", "s", "(Landroidx/compose/ui/text/g0;JLandroidx/compose/ui/layout/j0;Landroidx/compose/ui/platform/l5;)I", "startPointInScreen", "endPointerInScreen", "t", "(Landroidx/compose/ui/text/m4;JJLandroidx/compose/ui/layout/j0;Landroidx/compose/ui/platform/l5;)J", "localPoint", "p", "(Landroidx/compose/ui/text/g0;JLandroidx/compose/ui/platform/l5;)I", "", "Landroidx/compose/ui/text/input/j;", "editCommands", "n", "([Landroidx/compose/ui/text/input/j;)Landroidx/compose/ui/text/input/j;", "a", "b", "o", "(JJ)J", "I", "LINE_FEED_CODE_POINT", "NBSP_CODE_POINT", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHandwritingGesture.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HandwritingGesture.android.kt\nandroidx/compose/foundation/text/input/internal/HandwritingGesture_androidKt\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,1099:1\n30#2:1100\n53#3,3:1101\n60#3:1105\n60#3:1108\n70#3:1111\n70#3:1114\n70#3:1117\n60#3:1120\n65#4:1104\n65#4:1107\n69#4:1110\n69#4:1113\n69#4:1116\n65#4:1119\n23#5:1106\n23#5:1109\n23#5:1112\n23#5:1115\n23#5:1118\n23#5:1121\n*S KotlinDebug\n*F\n+ 1 HandwritingGesture.android.kt\nandroidx/compose/foundation/text/input/internal/HandwritingGesture_androidKt\n*L\n865#1:1100\n865#1:1101,3\n1051#1:1105\n1053#1:1108\n1069#1:1111\n1072#1:1114\n1073#1:1117\n1078#1:1120\n1051#1:1104\n1053#1:1107\n1069#1:1110\n1072#1:1113\n1073#1:1116\n1078#1:1119\n1051#1:1106\n1053#1:1109\n1069#1:1112\n1072#1:1115\n1073#1:1118\n1078#1:1121\n*E\n"})
public final class h3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f13975a = 10;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f13976b = 160;

    /* JADX INFO: compiled from: HandwritingGesture.android.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"androidx/compose/foundation/text/input/internal/h3$a", "Landroidx/compose/ui/text/input/j;", "Landroidx/compose/ui/text/input/n;", "buffer", "", "a", "(Landroidx/compose/ui/text/input/n;)V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements androidx.compose.ui.text.input.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.text.input.j[] f13977a;

        a(androidx.compose.ui.text.input.j[] jVarArr) {
            this.f13977a = jVarArr;
        }

        @Override // androidx.compose.ui.text.input.j
        public void a(androidx.compose.ui.text.input.n nVar) {
            for (androidx.compose.ui.text.input.j jVar : this.f13977a) {
                jVar.a(nVar);
            }
        }
    }

    private static final boolean A(int i10) {
        int type = Character.getType(i10);
        return type == 14 || type == 13 || i10 == 10;
    }

    private static final boolean B(int i10) {
        int type = Character.getType(i10);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }

    private static final boolean C(int i10) {
        return Character.isWhitespace(i10) || i10 == 160;
    }

    private static final boolean D(int i10) {
        return C(i10) && !A(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long E(CharSequence charSequence, int i10) {
        int iCharCount = i10;
        while (iCharCount > 0) {
            int iCodePointBefore = Character.codePointBefore(charSequence, iCharCount);
            if (!C(iCodePointBefore)) {
                break;
            }
            iCharCount -= Character.charCount(iCodePointBefore);
        }
        while (i10 < charSequence.length()) {
            int iCodePointAt = Character.codePointAt(charSequence, i10);
            if (!C(iCodePointAt)) {
                break;
            }
            i10 += Character.charCount(iCodePointAt);
        }
        return androidx.compose.ui.text.u4.b(iCharCount, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long F(PointF pointF) {
        float f10 = pointF.x;
        float f11 = pointF.y;
        return (((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L);
    }

    public static final androidx.compose.ui.text.input.j b(androidx.compose.ui.text.input.j... jVarArr) {
        return new a(jVarArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long m(long j10, CharSequence charSequence) {
        int iN = androidx.compose.ui.text.t4.n(j10);
        int iCharCount = (int) (4294967295L & j10);
        int iCodePointBefore = iN > 0 ? Character.codePointBefore(charSequence, iN) : 10;
        int iCodePointAt = iCharCount < charSequence.length() ? Character.codePointAt(charSequence, iCharCount) : 10;
        if (D(iCodePointBefore) && (C(iCodePointAt) || B(iCodePointAt))) {
            do {
                iN -= Character.charCount(iCodePointBefore);
                if (iN == 0) {
                    break;
                }
                iCodePointBefore = Character.codePointBefore(charSequence, iN);
            } while (D(iCodePointBefore));
            return androidx.compose.ui.text.u4.b(iN, iCharCount);
        }
        if (!D(iCodePointAt)) {
            return j10;
        }
        if (!C(iCodePointBefore) && !B(iCodePointBefore)) {
            return j10;
        }
        do {
            iCharCount += Character.charCount(iCodePointAt);
            if (iCharCount == charSequence.length()) {
                break;
            }
            iCodePointAt = Character.codePointAt(charSequence, iCharCount);
        } while (D(iCodePointAt));
        return androidx.compose.ui.text.u4.b(iN, iCharCount);
    }

    private static final androidx.compose.ui.text.input.j n(androidx.compose.ui.text.input.j... jVarArr) {
        return new a(jVarArr);
    }

    private static final long o(long j10, long j11) {
        int i10 = (int) (j11 & 4294967295L);
        return androidx.compose.ui.text.u4.b(Math.min(androidx.compose.ui.text.t4.n(j10), (int) (j10 >> 32)), Math.max(i10, i10));
    }

    private static final int p(androidx.compose.ui.text.g0 g0Var, long j10, androidx.compose.ui.platform.l5 l5Var) {
        float fH = l5Var != null ? l5Var.h() : 0.0f;
        int i10 = (int) (4294967295L & j10);
        int iU = g0Var.u(Float.intBitsToFloat(i10));
        if (Float.intBitsToFloat(i10) >= g0Var.z(iU) - fH && Float.intBitsToFloat(i10) <= g0Var.p(iU) + fH) {
            int i11 = (int) (j10 >> 32);
            if (Float.intBitsToFloat(i11) >= (-fH) && Float.intBitsToFloat(i11) <= g0Var.L() + fH) {
                return iU;
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int q(androidx.compose.foundation.text.s5 s5Var, long j10, androidx.compose.ui.platform.l5 l5Var) {
        androidx.compose.ui.text.m4 m4VarI;
        androidx.compose.ui.text.g0 g0VarX;
        r8 r8VarN = s5Var.n();
        if (r8VarN == null || (m4VarI = r8VarN.i()) == null || (g0VarX = m4VarI.x()) == null) {
            return -1;
        }
        return s(g0VarX, j10, s5Var.m(), l5Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int r(d7 d7Var, long j10, androidx.compose.ui.platform.l5 l5Var) {
        androidx.compose.ui.text.g0 g0VarX;
        androidx.compose.ui.text.m4 m4VarF = d7Var.f();
        if (m4VarF == null || (g0VarX = m4VarF.x()) == null) {
            return -1;
        }
        return s(g0VarX, j10, d7Var.k(), l5Var);
    }

    private static final int s(androidx.compose.ui.text.g0 g0Var, long j10, androidx.compose.ui.layout.j0 j0Var, androidx.compose.ui.platform.l5 l5Var) {
        long jO;
        int iP;
        if (j0Var == null || (iP = p(g0Var, (jO = j0Var.o(j10)), l5Var)) == -1) {
            return -1;
        }
        return g0Var.E(o0.g.i(jO, 0.0f, (g0Var.p(iP) + g0Var.z(iP)) / 2.0f, 1, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long t(androidx.compose.ui.text.m4 m4Var, long j10, long j11, androidx.compose.ui.layout.j0 j0Var, androidx.compose.ui.platform.l5 l5Var) {
        if (m4Var == null || j0Var == null) {
            androidx.compose.ui.text.t4.f37106b.getClass();
            return androidx.compose.ui.text.t4.f37107c;
        }
        long jO = j0Var.o(j10);
        long jO2 = j0Var.o(j11);
        int iP = p(m4Var.x(), jO, l5Var);
        int iP2 = p(m4Var.x(), jO2, l5Var);
        if (iP != -1) {
            if (iP2 != -1) {
                iP = Math.min(iP, iP2);
            }
            iP2 = iP;
        } else if (iP2 == -1) {
            androidx.compose.ui.text.t4.f37106b.getClass();
            return androidx.compose.ui.text.t4.f37107c;
        }
        float fN = (m4Var.n(iP2) + m4Var.w(iP2)) / 2;
        int i10 = (int) (jO >> 32);
        int i11 = (int) (jO2 >> 32);
        o0.j jVar = new o0.j(Math.min(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11)), fN - 0.1f, Math.max(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11)), fN + 0.1f);
        androidx.compose.ui.text.g0 g0VarX = m4Var.x();
        androidx.compose.ui.text.f4.f36363b.getClass();
        return g0VarX.K(jVar, androidx.compose.ui.text.f4.f36364c, androidx.compose.ui.text.j4.f36805a.g());
    }

    private static final long u(androidx.compose.ui.text.g0 g0Var, o0.j jVar, androidx.compose.ui.layout.j0 j0Var, int i10, androidx.compose.ui.text.j4 j4Var) {
        if (g0Var == null || j0Var == null) {
            androidx.compose.ui.text.t4.f37106b.getClass();
            return androidx.compose.ui.text.t4.f37107c;
        }
        o0.g.f114490b.getClass();
        return g0Var.K(jVar.T(j0Var.o(o0.g.f114491c)), i10, j4Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long v(androidx.compose.foundation.text.s5 s5Var, o0.j jVar, int i10, androidx.compose.ui.text.j4 j4Var) {
        androidx.compose.ui.text.m4 m4VarI;
        r8 r8VarN = s5Var.n();
        return u((r8VarN == null || (m4VarI = r8VarN.i()) == null) ? null : m4VarI.x(), jVar, s5Var.m(), i10, j4Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long w(d7 d7Var, o0.j jVar, int i10, androidx.compose.ui.text.j4 j4Var) {
        androidx.compose.ui.text.m4 m4VarF = d7Var.f();
        return u(m4VarF != null ? m4VarF.x() : null, jVar, d7Var.k(), i10, j4Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long x(androidx.compose.foundation.text.s5 s5Var, o0.j jVar, o0.j jVar2, int i10, androidx.compose.ui.text.j4 j4Var) {
        long jV = v(s5Var, jVar, i10, j4Var);
        if (androidx.compose.ui.text.t4.h(jV)) {
            androidx.compose.ui.text.t4.f37106b.getClass();
            return androidx.compose.ui.text.t4.f37107c;
        }
        long jV2 = v(s5Var, jVar2, i10, j4Var);
        if (!androidx.compose.ui.text.t4.h(jV2)) {
            return o(jV, jV2);
        }
        androidx.compose.ui.text.t4.f37106b.getClass();
        return androidx.compose.ui.text.t4.f37107c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long y(d7 d7Var, o0.j jVar, o0.j jVar2, int i10, androidx.compose.ui.text.j4 j4Var) {
        long jW = w(d7Var, jVar, i10, j4Var);
        if (androidx.compose.ui.text.t4.h(jW)) {
            androidx.compose.ui.text.t4.f37106b.getClass();
            return androidx.compose.ui.text.t4.f37107c;
        }
        long jW2 = w(d7Var, jVar2, i10, j4Var);
        if (!androidx.compose.ui.text.t4.h(jW2)) {
            return o(jW, jW2);
        }
        androidx.compose.ui.text.t4.f37106b.getClass();
        return androidx.compose.ui.text.t4.f37107c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean z(androidx.compose.ui.text.m4 m4Var, int i10) {
        int iR = m4Var.r(i10);
        return (i10 == m4Var.v(iR) || i10 == androidx.compose.ui.text.m4.q(m4Var, iR, false, 2, null)) ? m4Var.z(i10) != m4Var.c(i10) : m4Var.c(i10) != m4Var.c(i10 - 1);
    }
}
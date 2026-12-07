package androidx.compose.ui.graphics.vector;

import androidx.compose.runtime.tooling.f0;
import androidx.compose.ui.graphics.vector.h;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PathNode.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0010\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\bA\u001a;\u0010\n\u001a\u00020\t*\u00020\u00002\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001ap\u0010\u0014\u001a\u00020\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000728\b\u0004\u0010\u0013\u001a2\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00020\u000eH\u0082\b¢\u0006\u0004\b\u0014\u0010\u0015\u001a-\u0010\u0016\u001a\u00020\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a-\u0010\u0018\u001a\u00020\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0017\"\u0014\u0010\u001a\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0019\"\u0014\u0010\u001b\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0019\"\u0014\u0010\u001c\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0019\"\u0014\u0010\u001d\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019\"\u0014\u0010\u001f\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0019\"\u0014\u0010!\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010\u0019\"\u0014\u0010#\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010\u0019\"\u0014\u0010%\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010\u0019\"\u0014\u0010'\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010\u0019\"\u0014\u0010)\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010\u0019\"\u0014\u0010+\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b*\u0010\u0019\"\u0014\u0010-\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b,\u0010\u0019\"\u0014\u0010/\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b.\u0010\u0019\"\u0014\u00101\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b0\u0010\u0019\"\u0014\u00103\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b2\u0010\u0019\"\u0014\u00105\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b4\u0010\u0019\"\u0014\u00107\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b6\u0010\u0019\"\u0014\u00109\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b8\u0010\u0019\"\u0014\u0010;\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b:\u0010\u0019\"\u0014\u0010=\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b<\u0010\u0019\"\u0014\u0010@\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b>\u0010?\"\u0014\u0010B\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\bA\u0010?\"\u0014\u0010D\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\bC\u0010?\"\u0014\u0010F\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\bE\u0010?\"\u0014\u0010H\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\bG\u0010?\"\u0014\u0010J\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\bI\u0010?\"\u0014\u0010L\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\bK\u0010?\"\u0014\u0010N\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\bM\u0010?\"\u0014\u0010O\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010?¨\u0006P"}, d2 = {"", "Ljava/util/ArrayList;", "Landroidx/compose/ui/graphics/vector/h;", "Lkotlin/collections/ArrayList;", "nodes", "", "args", "", "count", "", "a", "(CLjava/util/ArrayList;[FI)V", "", "numArgs", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "subArray", "start", "nodeFor", "c", "(Ljava/util/List;[FIILkotlin/jvm/functions/Function2;)V", "b", "(Ljava/util/List;[FI)V", "d", "C", "RelativeCloseKey", "CloseKey", "RelativeMoveToKey", "MoveToKey", "e", "RelativeLineToKey", "f", "LineToKey", "g", "RelativeHorizontalToKey", "h", "HorizontalToKey", "i", "RelativeVerticalToKey", "j", "VerticalToKey", "k", "RelativeCurveToKey", "l", "CurveToKey", "m", "RelativeReflectiveCurveToKey", "n", "ReflectiveCurveToKey", "o", "RelativeQuadToKey", "p", "QuadToKey", "q", "RelativeReflectiveQuadToKey", "r", "ReflectiveQuadToKey", "s", "RelativeArcToKey", "t", "ArcToKey", "u", "I", "NUM_MOVE_TO_ARGS", "v", "NUM_LINE_TO_ARGS", "w", "NUM_HORIZONTAL_TO_ARGS", "x", "NUM_VERTICAL_TO_ARGS", "y", "NUM_CURVE_TO_ARGS", "z", "NUM_REFLECTIVE_CURVE_TO_ARGS", "A", "NUM_QUAD_TO_ARGS", "B", "NUM_REFLECTIVE_QUAD_TO_ARGS", "NUM_ARC_TO_ARGS", "ui-graphics"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPathNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathNode.kt\nandroidx/compose/ui/graphics/vector/PathNodeKt\n*L\n1#1,511:1\n436#1,7:512\n436#1,7:519\n436#1,7:526\n436#1,7:533\n436#1,7:540\n436#1,7:547\n436#1,7:554\n436#1,7:561\n436#1,7:568\n436#1,7:575\n436#1,7:582\n436#1,7:589\n436#1,7:596\n436#1,7:603\n436#1,7:610\n436#1,7:617\n*S KotlinDebug\n*F\n+ 1 PathNode.kt\nandroidx/compose/ui/graphics/vector/PathNodeKt\n*L\n312#1:512,7\n316#1:519,7\n320#1:526,7\n324#1:533,7\n328#1:540,7\n332#1:547,7\n336#1:554,7\n347#1:561,7\n358#1:568,7\n367#1:575,7\n376#1:582,7\n385#1:589,7\n394#1:596,7\n398#1:603,7\n402#1:610,7\n414#1:617,7\n*E\n"})
public final class i {
    private static final int A = 4;
    private static final int B = 2;
    private static final int C = 7;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char f33240a = 'z';

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final char f33241b = 'Z';

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final char f33242c = 'm';

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final char f33243d = 'M';

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final char f33244e = 'l';

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final char f33245f = 'L';

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final char f33246g = 'h';

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final char f33247h = 'H';

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final char f33248i = 'v';

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final char f33249j = 'V';

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final char f33250k = 'c';

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final char f33251l = 'C';

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final char f33252m = 's';

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final char f33253n = 'S';

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final char f33254o = 'q';

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final char f33255p = 'Q';

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final char f33256q = 't';

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final char f33257r = 'T';

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final char f33258s = 'a';

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final char f33259t = 'A';

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f33260u = 2;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f33261v = 2;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f33262w = 1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int f33263x = 1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f33264y = 6;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f33265z = 4;

    public static final void a(char c10, @qd.l ArrayList<h> arrayList, @qd.l float[] fArr, int i10) {
        int i11 = 0;
        switch (c10) {
            case 'A':
                int i12 = i10 - 7;
                for (int i13 = 0; i13 <= i12; i13 += 7) {
                    arrayList.add(new h.a(fArr[i13], fArr[i13 + 1], fArr[i13 + 2], Float.compare(fArr[i13 + 3], 0.0f) != 0, Float.compare(fArr[i13 + 4], 0.0f) != 0, fArr[i13 + 5], fArr[i13 + 6]));
                }
                return;
            case 'C':
                int i14 = i10 - 6;
                while (i11 <= i14) {
                    arrayList.add(new h.c(fArr[i11], fArr[i11 + 1], fArr[i11 + 2], fArr[i11 + 3], fArr[i11 + 4], fArr[i11 + 5]));
                    i11 += 6;
                }
                return;
            case 'H':
                int i15 = i10 - 1;
                while (i11 <= i15) {
                    arrayList.add(new h.d(fArr[i11]));
                    i11++;
                }
                return;
            case 'L':
                int i16 = i10 - 2;
                while (i11 <= i16) {
                    arrayList.add(new h.e(fArr[i11], fArr[i11 + 1]));
                    i11 += 2;
                }
                return;
            case 'M':
                b(arrayList, fArr, i10);
                return;
            case org.objectweb.asm.w.f117734t1 /* 81 */:
                int i17 = i10 - 4;
                while (i11 <= i17) {
                    arrayList.add(new h.g(fArr[i11], fArr[i11 + 1], fArr[i11 + 2], fArr[i11 + 3]));
                    i11 += 4;
                }
                return;
            case org.objectweb.asm.w.f117744v1 /* 83 */:
                int i18 = i10 - 4;
                while (i11 <= i18) {
                    arrayList.add(new h.C0240h(fArr[i11], fArr[i11 + 1], fArr[i11 + 2], fArr[i11 + 3]));
                    i11 += 4;
                }
                return;
            case org.objectweb.asm.w.f117749w1 /* 84 */:
                int i19 = i10 - 2;
                while (i11 <= i19) {
                    arrayList.add(new h.i(fArr[i11], fArr[i11 + 1]));
                    i11 += 2;
                }
                return;
            case org.objectweb.asm.w.f117759y1 /* 86 */:
                int i20 = i10 - 1;
                while (i11 <= i20) {
                    arrayList.add(new h.s(fArr[i11]));
                    i11++;
                }
                return;
            case 'Z':
            case 'z':
                arrayList.add(h.b.f33170d);
                return;
            case org.objectweb.asm.w.J1 /* 97 */:
                int i21 = i10 - 7;
                for (int i22 = 0; i22 <= i21; i22 += 7) {
                    arrayList.add(new h.j(fArr[i22], fArr[i22 + 1], fArr[i22 + 2], Float.compare(fArr[i22 + 3], 0.0f) != 0, Float.compare(fArr[i22 + 4], 0.0f) != 0, fArr[i22 + 5], fArr[i22 + 6]));
                }
                return;
            case org.objectweb.asm.w.L1 /* 99 */:
                int i23 = i10 - 6;
                while (i11 <= i23) {
                    arrayList.add(new h.k(fArr[i11], fArr[i11 + 1], fArr[i11 + 2], fArr[i11 + 3], fArr[i11 + 4], fArr[i11 + 5]));
                    i11 += 6;
                }
                return;
            case 'h':
                int i24 = i10 - 1;
                while (i11 <= i24) {
                    arrayList.add(new h.l(fArr[i11]));
                    i11++;
                }
                return;
            case 'l':
                int i25 = i10 - 2;
                while (i11 <= i25) {
                    arrayList.add(new h.m(fArr[i11], fArr[i11 + 1]));
                    i11 += 2;
                }
                return;
            case 'm':
                d(arrayList, fArr, i10);
                return;
            case org.objectweb.asm.w.Z1 /* 113 */:
                int i26 = i10 - 4;
                while (i11 <= i26) {
                    arrayList.add(new h.o(fArr[i11], fArr[i11 + 1], fArr[i11 + 2], fArr[i11 + 3]));
                    i11 += 4;
                }
                return;
            case org.objectweb.asm.w.f117645b2 /* 115 */:
                int i27 = i10 - 4;
                while (i11 <= i27) {
                    arrayList.add(new h.p(fArr[i11], fArr[i11 + 1], fArr[i11 + 2], fArr[i11 + 3]));
                    i11 += 4;
                }
                return;
            case 't':
                int i28 = i10 - 2;
                while (i11 <= i28) {
                    arrayList.add(new h.q(fArr[i11], fArr[i11 + 1]));
                    i11 += 2;
                }
                return;
            case org.objectweb.asm.w.f117660e2 /* 118 */:
                int i29 = i10 - 1;
                while (i11 <= i29) {
                    arrayList.add(new h.r(fArr[i11]));
                    i11++;
                }
                return;
            default:
                throw new IllegalArgumentException(f0.a("Unknown command for: ", c10));
        }
    }

    private static final void b(List<h> list, float[] fArr, int i10) {
        int i11 = i10 - 2;
        if (i11 >= 0) {
            list.add(new h.f(fArr[0], fArr[1]));
            for (int i12 = 2; i12 <= i11; i12 += 2) {
                list.add(new h.e(fArr[i12], fArr[i12 + 1]));
            }
        }
    }

    private static final void c(List<h> list, float[] fArr, int i10, int i11, Function2<? super float[], ? super Integer, ? extends h> function2) {
        int i12 = i10 - i11;
        int i13 = 0;
        while (i13 <= i12) {
            list.add(function2.invoke(fArr, Integer.valueOf(i13)));
            i13 += i11;
        }
    }

    private static final void d(List<h> list, float[] fArr, int i10) {
        int i11 = i10 - 2;
        if (i11 >= 0) {
            list.add(new h.n(fArr[0], fArr[1]));
            for (int i12 = 2; i12 <= i11; i12 += 2) {
                list.add(new h.m(fArr[i12], fArr[i12 + 1]));
            }
        }
    }
}
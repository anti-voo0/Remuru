package androidx.compose.foundation.layout;

import androidx.compose.ui.node.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Grid.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u001aS\u0010\n\u001a\u00020\u00022\u0019\b\b\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u001c\u0010\t\u001a\u0018\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\b¢\u0006\u0002\b\u0003H\u0087\b¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\u000f\u001a\u00020\u0002*\u00020\u00012\u0012\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\r0\f\"\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a'\u0010\u0011\u001a\u00020\u0002*\u00020\u00012\u0012\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\r0\f\"\u00020\rH\u0007¢\u0006\u0004\b\u0011\u0010\u0010\u001a5\u0010\u001b\u001a\u00020\u001a2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001f\u0010 \u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001dH\u0002¢\u0006\u0004\b \u0010!\u001a]\u0010/\u001a\u00020.2\u0006\u0010#\u001a\u00020\"2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010'\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020\u001d2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020+H\u0002¢\u0006\u0004\b/\u00100\u001ak\u00107\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\"2\u0006\u00101\u001a\u00020\u00152\u0006\u00102\u001a\u00020\u001d2\u0006\u00103\u001a\u00020\u001d2\u0006\u00105\u001a\u0002042\u0014\u00106\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020%\u0018\u00010$0\f2\u0006\u0010*\u001a\u00020)2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010,\u001a\u00020\u001dH\u0002¢\u0006\u0004\b7\u00108\u001as\u0010;\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\"2\u0006\u00101\u001a\u00020\u00152\u0006\u00102\u001a\u00020\u001d2\u0006\u00103\u001a\u00020\u001d2\u0006\u00105\u001a\u0002042\u0014\u00109\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020%\u0018\u00010$0\f2\u0006\u0010*\u001a\u00020)2\u0006\u0010:\u001a\u0002042\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010-\u001a\u00020\u001dH\u0002¢\u0006\u0004\b;\u0010<\u001a7\u0010@\u001a\u00020\u001d2\u0006\u00105\u001a\u0002042\u0006\u0010=\u001a\u00020\u001d2\u0006\u0010?\u001a\u00020>2\u0006\u00102\u001a\u00020\u001d2\u0006\u00101\u001a\u00020\u0015H\u0002¢\u0006\u0004\b@\u0010A\u001a\u001f\u0010C\u001a\u00020\u001d2\u000e\u0010B\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010$H\u0002¢\u0006\u0004\bC\u0010D\u001a\u001f\u0010E\u001a\u00020\u001d2\u000e\u0010B\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010$H\u0002¢\u0006\u0004\bE\u0010D\u001a/\u0010G\u001a\u00020\u001d2\u000e\u0010B\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010$2\u0006\u0010:\u001a\u0002042\u0006\u0010F\u001a\u00020\u001dH\u0002¢\u0006\u0004\bG\u0010H\u001a/\u0010I\u001a\u00020\u001d2\u000e\u0010B\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010$2\u0006\u0010:\u001a\u0002042\u0006\u0010F\u001a\u00020\u001dH\u0002¢\u0006\u0004\bI\u0010H\u001a\u001f\u0010K\u001a\u00020J2\u000e\u0010B\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010$H\u0002¢\u0006\u0004\bK\u0010L\u001a/\u0010M\u001a\u00020J2\u000e\u0010B\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010$2\u0006\u0010:\u001a\u0002042\u0006\u0010F\u001a\u00020\u001dH\u0002¢\u0006\u0004\bM\u0010N\u001aO\u0010T\u001a\u00020\u00022\u0006\u00101\u001a\u00020\u00152\u0006\u0010O\u001a\u0002042\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010Q\u001a\u00020P2\u0006\u0010*\u001a\u00020)2\b\u0010R\u001a\u0004\u0018\u0001042\u0006\u0010S\u001a\u00020\u001dH\u0002¢\u0006\u0004\bT\u0010U\u001a/\u0010Y\u001a\u00020\u00022\u0006\u0010W\u001a\u00020V2\u0006\u00105\u001a\u0002042\u0006\u0010X\u001a\u0002042\u0006\u00103\u001a\u00020\u001dH\u0002¢\u0006\u0004\bY\u0010Z\u001a-\u0010^\u001a\u00020\u00022\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010[\u001a\u00020.2\u0006\u0010]\u001a\u00020\\H\u0002¢\u0006\u0004\b^\u0010_\u001a\u001f\u0010a\u001a\u0002042\u0006\u0010O\u001a\u0002042\u0006\u0010`\u001a\u00020\u001dH\u0002¢\u0006\u0004\ba\u0010b\u001a$\u0010f\u001a\u00028\u0000\"\u0004\b\u0000\u0010c2\f\u0010e\u001a\b\u0012\u0004\u0012\u00028\u00000dH\u0082\b¢\u0006\u0004\bf\u0010g\"\u001a\u0010l\u001a\u00020h8\u0000X\u0081T¢\u0006\f\n\u0004\b\n\u0010i\u0012\u0004\bj\u0010k¨\u0006m"}, d2 = {"Lkotlin/Function1;", "Landroidx/compose/foundation/layout/v5;", "", "Lkotlin/ExtensionFunctionType;", "config", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/foundation/layout/e6;", "Landroidx/compose/runtime/q;", "content", "a", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "", "Landroidx/compose/foundation/layout/i6;", "specs", "p", "(Landroidx/compose/foundation/layout/v5;[Landroidx/compose/foundation/layout/i6;)V", "A", "", "Landroidx/compose/ui/layout/e1;", "measurables", "Landroidx/collection/z0;", "columnSpecs", "rowSpecs", "Landroidx/compose/foundation/layout/x5;", "flow", "Landroidx/compose/foundation/layout/x8;", "v", "(Ljava/util/List;Landroidx/collection/z0;Landroidx/collection/z0;I)Landroidx/compose/foundation/layout/x8;", "", "index", "maxCount", "z", "(II)I", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/collection/n2;", "Landroidx/compose/foundation/layout/y5;", "gridItems", "totalColCount", "totalRowCount", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/unit/i;", "columnGap", "rowGap", "Landroidx/compose/foundation/layout/h6;", "g", "(Landroidx/compose/ui/unit/e;Landroidx/collection/n2;Landroidx/collection/z0;Landroidx/collection/z0;IIJFF)Landroidx/compose/foundation/layout/h6;", "explicitSpecs", "totalCount", "availableSpace", "", "outSizes", "itemsByColumn", "f", "(Landroidx/compose/ui/unit/e;Landroidx/collection/z0;II[I[Landroidx/collection/n2;JLandroidx/collection/n2;I)I", "itemsByRow", "columnWidths", "n", "(Landroidx/compose/ui/unit/e;Landroidx/collection/z0;II[I[Landroidx/collection/n2;J[ILandroidx/collection/n2;I)I", "availableTrackSpace", "", "totalFlex", "q", "([IIFILandroidx/collection/z0;)I", "items", "i", "(Landroidx/collection/n2;)I", "k", "fallbackWidth", "h", "(Landroidx/collection/n2;[II)I", "j", "", "m", "(Landroidx/collection/n2;)J", "l", "(Landroidx/collection/n2;[II)J", "sizes", "", "isRowAxis", "crossAxisSizes", "gap", "r", "(Landroidx/collection/z0;[ILandroidx/collection/n2;ZJ[II)V", "Landroidx/collection/y1;", "autoTrackIndices", "maxSizes", "s", "(Landroidx/collection/y1;[I[II)V", "trackSizes", "Landroidx/compose/ui/unit/x;", "layoutDirection", "u", "(Landroidx/collection/n2;Landroidx/compose/foundation/layout/h6;Landroidx/compose/ui/unit/x;)V", "gapPx", "o", "([II)[I", "T", "Lkotlin/Function0;", "block", "B", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "", "Ljava/lang/String;", "t", "()V", "SubcomposeLayoutIntrinsicErrorMessage", "foundation-layout"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGrid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Grid.kt\nandroidx/compose/foundation/layout/GridKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 LongList.kt\nandroidx/collection/LongList\n+ 6 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 7 Grid.kt\nandroidx/compose/foundation/layout/GridFlow$Companion\n+ 8 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 9 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 10 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 11 ObjectList.kt\nandroidx/collection/ObjectList\n+ 12 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 13 IntList.kt\nandroidx/collection/IntList\n*L\n1#1,2182:1\n2165#1,7:2247\n2165#1,7:2259\n2165#1,7:2271\n2165#1,7:2283\n2165#1,7:2295\n2165#1,7:2302\n2165#1,7:2314\n2165#1,7:2321\n2165#1,7:2334\n2165#1,7:2341\n1047#2,6:2183\n81#3,6:2189\n88#3,6:2204\n96#3:2213\n402#4,9:2195\n411#4,3:2210\n65#5:2214\n65#5:2215\n65#5:2234\n65#5:2238\n65#5:2242\n65#5:2333\n65#5:2348\n35#6,3:2216\n39#6:2224\n428#7:2219\n433#7:2220\n428#7:2221\n428#7:2222\n428#7:2223\n30#8:2225\n30#8:2364\n30#8:2366\n80#9:2226\n80#9:2365\n80#9:2367\n1#10:2227\n287#11,6:2228\n287#11,4:2243\n292#11:2254\n287#11,4:2255\n292#11:2266\n287#11,4:2267\n292#11:2278\n287#11,4:2279\n292#11:2290\n287#11,4:2291\n292#11:2309\n287#11,4:2310\n292#11:2328\n287#11,4:2329\n292#11:2349\n287#11,4:2360\n292#11:2368\n128#12:2235\n128#12:2236\n128#12:2239\n128#12:2240\n366#13:2237\n366#13:2241\n363#13:2350\n65#13:2351\n251#13,6:2352\n74#13:2358\n74#13:2359\n*S KotlinDebug\n*F\n+ 1 Grid.kt\nandroidx/compose/foundation/layout/GridKt\n*L\n1728#1:2247,7\n1742#1:2259,7\n1762#1:2271,7\n1780#1:2283,7\n1802#1:2295,7\n1805#1:2302,7\n1839#1:2314,7\n1840#1:2321,7\n1936#1:2334,7\n1941#1:2341,7\n105#1:2183,6\n107#1:2189,6\n107#1:2204,6\n107#1:2213\n107#1:2195,9\n107#1:2210,3\n953#1:2214\n954#1:2215\n1368#1:2234\n1538#1:2238\n1696#1:2242\n1904#1:2333\n1955#1:2348\n993#1:2216,3\n993#1:2224\n1021#1:2219\n1038#1:2220\n1058#1:2221\n1087#1:2222\n1131#1:2223\n1141#1:2225\n2116#1:2364\n2117#1:2366\n1141#1:2226\n2116#1:2365\n2117#1:2367\n1228#1:2228,6\n1726#1:2243,4\n1726#1:2254\n1740#1:2255,4\n1740#1:2266\n1758#1:2267,4\n1758#1:2278\n1776#1:2279,4\n1776#1:2290\n1800#1:2291,4\n1800#1:2309\n1835#1:2310,4\n1835#1:2328\n1884#1:2329,4\n1884#1:2349\n2082#1:2360,4\n2082#1:2368\n1374#1:2235\n1420#1:2236\n1544#1:2239\n1620#1:2240\n1444#1:2237\n1649#1:2241\n2010#1:2350\n2023#1:2351\n2026#1:2352,6\n2040#1:2358\n2048#1:2359\n*E\n"})
public final class b6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final String f9786a = "Grid intrinsic measurement failed because a SubcomposeLayout (e.g., LazyColumn or LazyRow) was placed inside a track that queries its intrinsic measurements (like `Auto` or `Flex`).\n\nTo fix this, change the track definition to `GridTrackSize.MinMax(min = 0.dp, max = 1.fr)` (or your desired flex weight for max) to explicitly set a minimum base size and bypass the intrinsic measurement pass.";

    @n2
    public static final void A(@qd.l v5 v5Var, @qd.l i6... i6VarArr) {
        for (i6 i6Var : i6VarArr) {
            if (i6Var instanceof g6) {
                v5Var.Y6(((g6) i6Var).n());
            }
        }
    }

    private static final <T> T B(Function0<? extends T> function0) {
        try {
            return function0.invoke();
        } catch (IllegalStateException e10) {
            String message = e10.getMessage();
            if (message == null || !StringsKt.n3(message, "SubcomposeLayout", false, 2, null)) {
                throw e10;
            }
            throw new IllegalStateException("Grid intrinsic measurement failed because a SubcomposeLayout (e.g., LazyColumn or LazyRow) was placed inside a track that queries its intrinsic measurements (like `Auto` or `Flex`).\n\nTo fix this, change the track definition to `GridTrackSize.MinMax(min = 0.dp, max = 1.fr)` (or your desired flex weight for max) to explicitly set a minimum base size and bypass the intrinsic measurement pass.", e10);
        }
    }

    @androidx.compose.runtime.internal.k0(endOffset = 4878, key = 1588403050, startOffset = 4060)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    @n2
    public static final void a(@qd.l Function1<? super v5, Unit> function1, @qd.m androidx.compose.ui.g0 g0Var, @qd.l Function3<? super e6, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 2) != 0) {
            g0Var = androidx.compose.ui.g0.O;
        }
        androidx.compose.runtime.d9 d9VarW = androidx.compose.runtime.t8.w(function1, h0Var, i10 & 14);
        Object objR0 = h0Var.r0();
        if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new d6(d9VarW);
            h0Var.h0(objR0);
        }
        d6 d6Var = (d6) objR0;
        int iHashCode = Long.hashCode(androidx.compose.runtime.a0.l(h0Var, 0));
        androidx.compose.runtime.z0 z0VarU = h0Var.u();
        androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0Var);
        g.a aVar = androidx.compose.ui.node.g.S;
        Function0<androidx.compose.ui.node.g> function0B = aVar.b();
        if (h0Var.b0() == null) {
            androidx.compose.runtime.a0.r();
            throw null;
        }
        h0Var.A();
        if (h0Var.Y()) {
            h0Var.z0(function0B);
        } else {
            h0Var.v();
        }
        androidx.compose.runtime.q9.o(h0Var, d6Var, aVar.f());
        androidx.compose.runtime.q9.o(h0Var, z0VarU, aVar.h());
        androidx.compose.runtime.q9.o(h0Var, g0VarN, androidx.compose.foundation.q0.a(aVar, h0Var, Integer.valueOf(iHashCode), h0Var));
        function3.r(f6.f9935d, h0Var, Integer.valueOf(((i10 >> 3) & org.objectweb.asm.w.Y1) | 6));
        h0Var.y();
    }

    private static final int f(androidx.compose.ui.unit.e eVar, androidx.collection.z0 z0Var, int i10, int i11, int[] iArr, androidx.collection.n2<y5>[] n2VarArr, long j10, androidx.collection.n2<y5> n2Var, int i12) {
        int i13;
        long jW;
        int iF8;
        float fK;
        int iK;
        if (i10 == 0) {
            return 0;
        }
        int i14 = (i10 - 1) * i12;
        if (i14 < 0) {
            i14 = 0;
        }
        if (i11 == Integer.MAX_VALUE) {
            i13 = Integer.MAX_VALUE;
        } else {
            int i15 = i11 - i14;
            if (i15 < 0) {
                i15 = 0;
            }
            i13 = i15;
        }
        androidx.collection.y1 y1Var = new androidx.collection.y1(0, 1, null);
        int[] iArr2 = new int[i10];
        float f10 = 0.0f;
        for (int i16 = 0; i16 < i10; i16++) {
            if (i16 < z0Var.f6295b) {
                jW = z0Var.w(i16);
            } else {
                g6.f9979b.getClass();
                jW = g6.f9989l;
            }
            g6.e(jW);
            switch ((int) (jW >>> 60)) {
                case 1:
                    iF8 = eVar.f8(g6.k(jW));
                    break;
                case 2:
                    iF8 = i13 != Integer.MAX_VALUE ? MathKt.L0(g6.k(jW) * i13) : i(n2VarArr[i16]);
                    break;
                case 3:
                    fK = g6.k(jW) + f10;
                    iK = k(n2VarArr[i16]);
                    f10 = fK;
                    iF8 = iK;
                    break;
                case 4:
                    iF8 = k(n2VarArr[i16]);
                    break;
                case 5:
                    iF8 = i(n2VarArr[i16]);
                    break;
                case 6:
                    if (i13 == Integer.MAX_VALUE) {
                        iF8 = i(n2VarArr[i16]);
                    } else {
                        long jM = m(n2VarArr[i16]);
                        int i17 = (int) (jM >>> 32);
                        iK = (int) (jM & 4294967295L);
                        y1Var.b0(i16);
                        iArr2[i16] = i17;
                        iF8 = iK;
                    }
                    break;
                case 7:
                    fK = g6.h(jW) + f10;
                    iK = eVar.f8(g6.i(jW));
                    f10 = fK;
                    iF8 = iK;
                    break;
                default:
                    iF8 = i(n2VarArr[i16]);
                    break;
            }
            iArr[i16] = iF8;
        }
        r(z0Var, iArr, n2Var, false, j10, null, i12);
        if (i13 != Integer.MAX_VALUE && y1Var.f6066b != 0) {
            s(y1Var, iArr, iArr2, i13);
        }
        return q(iArr, i13, f10, i10, z0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h6 g(androidx.compose.ui.unit.e eVar, androidx.collection.n2<y5> n2Var, androidx.collection.z0 z0Var, androidx.collection.z0 z0Var2, int i10, int i11, long j10, float f10, float f11) {
        int iF8 = eVar.f8(f10);
        int iF82 = eVar.f8(f11);
        androidx.collection.n2[] n2VarArr = new androidx.collection.n2[i10];
        androidx.collection.n2[] n2VarArr2 = new androidx.collection.n2[i11];
        Object[] objArr = n2Var.f6297a;
        int i12 = n2Var.f6298b;
        for (int i13 = 0; i13 < i12; i13++) {
            y5 y5Var = (y5) objArr[i13];
            if (y5Var.b() < i10) {
                androidx.collection.n2 n2Var2 = n2VarArr[y5Var.b()];
                if (n2Var2 == null) {
                    n2Var2 = new androidx.collection.n2(0, 1, null);
                    n2VarArr[y5Var.b()] = n2Var2;
                }
                n2Var2.a0(y5Var);
            }
            if (y5Var.h() < i11) {
                androidx.collection.n2 n2Var3 = n2VarArr2[y5Var.h()];
                if (n2Var3 == null) {
                    n2Var3 = new androidx.collection.n2(0, 1, null);
                    n2VarArr2[y5Var.h()] = n2Var3;
                }
                n2Var3.a0(y5Var);
            }
        }
        int[] iArr = new int[i10];
        int iF = f(eVar, z0Var, i10, androidx.compose.ui.unit.c.p(j10), iArr, n2VarArr, j10, n2Var, iF8);
        int[] iArr2 = new int[i11];
        return new h6(iArr, iArr2, iF + (Math.max(0, i10 - 1) * iF8), n(eVar, z0Var2, i11, androidx.compose.ui.unit.c.o(j10), iArr2, n2VarArr2, j10, iArr, n2Var, iF82) + (Math.max(0, i11 - 1) * iF82), iF8, iF82);
    }

    private static final int h(androidx.collection.n2<y5> n2Var, int[] iArr, int i10) {
        if (n2Var == null) {
            return 0;
        }
        Object[] objArr = n2Var.f6297a;
        int i11 = n2Var.f6298b;
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            y5 y5Var = (y5) objArr[i13];
            if (y5Var.i() == 1) {
                int iB = y5Var.b();
                try {
                    int iR0 = y5Var.d().r0(iB < iArr.length ? iArr[iB] : i10);
                    if (iR0 > i12) {
                        i12 = iR0;
                    }
                } catch (IllegalStateException e10) {
                    String message = e10.getMessage();
                    if (message == null || !StringsKt.n3(message, "SubcomposeLayout", false, 2, null)) {
                        throw e10;
                    }
                    throw new IllegalStateException("Grid intrinsic measurement failed because a SubcomposeLayout (e.g., LazyColumn or LazyRow) was placed inside a track that queries its intrinsic measurements (like `Auto` or `Flex`).\n\nTo fix this, change the track definition to `GridTrackSize.MinMax(min = 0.dp, max = 1.fr)` (or your desired flex weight for max) to explicitly set a minimum base size and bypass the intrinsic measurement pass.", e10);
                }
            }
        }
        return i12;
    }

    private static final int i(androidx.collection.n2<y5> n2Var) {
        if (n2Var == null) {
            return 0;
        }
        Object[] objArr = n2Var.f6297a;
        int i10 = n2Var.f6298b;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            y5 y5Var = (y5) objArr[i12];
            if (y5Var.c() == 1) {
                try {
                    int iY0 = y5Var.d().Y0(Integer.MAX_VALUE);
                    if (iY0 > i11) {
                        i11 = iY0;
                    }
                } catch (IllegalStateException e10) {
                    String message = e10.getMessage();
                    if (message == null || !StringsKt.n3(message, "SubcomposeLayout", false, 2, null)) {
                        throw e10;
                    }
                    throw new IllegalStateException("Grid intrinsic measurement failed because a SubcomposeLayout (e.g., LazyColumn or LazyRow) was placed inside a track that queries its intrinsic measurements (like `Auto` or `Flex`).\n\nTo fix this, change the track definition to `GridTrackSize.MinMax(min = 0.dp, max = 1.fr)` (or your desired flex weight for max) to explicitly set a minimum base size and bypass the intrinsic measurement pass.", e10);
                }
            }
        }
        return i11;
    }

    private static final int j(androidx.collection.n2<y5> n2Var, int[] iArr, int i10) {
        if (n2Var == null) {
            return 0;
        }
        Object[] objArr = n2Var.f6297a;
        int i11 = n2Var.f6298b;
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            y5 y5Var = (y5) objArr[i13];
            if (y5Var.i() == 1) {
                int iB = y5Var.b();
                try {
                    int iK0 = y5Var.d().K0(iB < iArr.length ? iArr[iB] : i10);
                    if (iK0 > i12) {
                        i12 = iK0;
                    }
                } catch (IllegalStateException e10) {
                    String message = e10.getMessage();
                    if (message == null || !StringsKt.n3(message, "SubcomposeLayout", false, 2, null)) {
                        throw e10;
                    }
                    throw new IllegalStateException("Grid intrinsic measurement failed because a SubcomposeLayout (e.g., LazyColumn or LazyRow) was placed inside a track that queries its intrinsic measurements (like `Auto` or `Flex`).\n\nTo fix this, change the track definition to `GridTrackSize.MinMax(min = 0.dp, max = 1.fr)` (or your desired flex weight for max) to explicitly set a minimum base size and bypass the intrinsic measurement pass.", e10);
                }
            }
        }
        return i12;
    }

    private static final int k(androidx.collection.n2<y5> n2Var) {
        if (n2Var == null) {
            return 0;
        }
        Object[] objArr = n2Var.f6297a;
        int i10 = n2Var.f6298b;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            y5 y5Var = (y5) objArr[i12];
            if (y5Var.c() == 1) {
                try {
                    int iU0 = y5Var.d().U0(Integer.MAX_VALUE);
                    if (iU0 > i11) {
                        i11 = iU0;
                    }
                } catch (IllegalStateException e10) {
                    String message = e10.getMessage();
                    if (message == null || !StringsKt.n3(message, "SubcomposeLayout", false, 2, null)) {
                        throw e10;
                    }
                    throw new IllegalStateException("Grid intrinsic measurement failed because a SubcomposeLayout (e.g., LazyColumn or LazyRow) was placed inside a track that queries its intrinsic measurements (like `Auto` or `Flex`).\n\nTo fix this, change the track definition to `GridTrackSize.MinMax(min = 0.dp, max = 1.fr)` (or your desired flex weight for max) to explicitly set a minimum base size and bypass the intrinsic measurement pass.", e10);
                }
            }
        }
        return i11;
    }

    private static final long l(androidx.collection.n2<y5> n2Var, int[] iArr, int i10) {
        if (n2Var == null) {
            return 0L;
        }
        Object[] objArr = n2Var.f6297a;
        int i11 = n2Var.f6298b;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < i11; i14++) {
            y5 y5Var = (y5) objArr[i14];
            if (y5Var.i() == 1) {
                int iB = y5Var.b();
                int i15 = iB < iArr.length ? iArr[iB] : i10;
                try {
                    int iK0 = y5Var.d().K0(i15);
                    try {
                        int iR0 = y5Var.d().r0(i15);
                        if (iK0 > i13) {
                            i13 = iK0;
                        }
                        if (iR0 > i12) {
                            i12 = iR0;
                        }
                    } catch (IllegalStateException e10) {
                        String message = e10.getMessage();
                        if (message == null || !StringsKt.n3(message, "SubcomposeLayout", false, 2, null)) {
                            throw e10;
                        }
                        throw new IllegalStateException("Grid intrinsic measurement failed because a SubcomposeLayout (e.g., LazyColumn or LazyRow) was placed inside a track that queries its intrinsic measurements (like `Auto` or `Flex`).\n\nTo fix this, change the track definition to `GridTrackSize.MinMax(min = 0.dp, max = 1.fr)` (or your desired flex weight for max) to explicitly set a minimum base size and bypass the intrinsic measurement pass.", e10);
                    }
                } catch (IllegalStateException e11) {
                    String message2 = e11.getMessage();
                    if (message2 == null || !StringsKt.n3(message2, "SubcomposeLayout", false, 2, null)) {
                        throw e11;
                    }
                    throw new IllegalStateException("Grid intrinsic measurement failed because a SubcomposeLayout (e.g., LazyColumn or LazyRow) was placed inside a track that queries its intrinsic measurements (like `Auto` or `Flex`).\n\nTo fix this, change the track definition to `GridTrackSize.MinMax(min = 0.dp, max = 1.fr)` (or your desired flex weight for max) to explicitly set a minimum base size and bypass the intrinsic measurement pass.", e11);
                }
            }
        }
        return (((long) i12) << 32) | (((long) i13) & 4294967295L);
    }

    private static final long m(androidx.collection.n2<y5> n2Var) {
        if (n2Var == null) {
            return 0L;
        }
        Object[] objArr = n2Var.f6297a;
        int i10 = n2Var.f6298b;
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < i10; i13++) {
            y5 y5Var = (y5) objArr[i13];
            if (y5Var.c() == 1) {
                try {
                    int iU0 = y5Var.d().U0(Integer.MAX_VALUE);
                    try {
                        int iY0 = y5Var.d().Y0(Integer.MAX_VALUE);
                        if (iU0 > i12) {
                            i12 = iU0;
                        }
                        if (iY0 > i11) {
                            i11 = iY0;
                        }
                    } catch (IllegalStateException e10) {
                        String message = e10.getMessage();
                        if (message == null || !StringsKt.n3(message, "SubcomposeLayout", false, 2, null)) {
                            throw e10;
                        }
                        throw new IllegalStateException("Grid intrinsic measurement failed because a SubcomposeLayout (e.g., LazyColumn or LazyRow) was placed inside a track that queries its intrinsic measurements (like `Auto` or `Flex`).\n\nTo fix this, change the track definition to `GridTrackSize.MinMax(min = 0.dp, max = 1.fr)` (or your desired flex weight for max) to explicitly set a minimum base size and bypass the intrinsic measurement pass.", e10);
                    }
                } catch (IllegalStateException e11) {
                    String message2 = e11.getMessage();
                    if (message2 == null || !StringsKt.n3(message2, "SubcomposeLayout", false, 2, null)) {
                        throw e11;
                    }
                    throw new IllegalStateException("Grid intrinsic measurement failed because a SubcomposeLayout (e.g., LazyColumn or LazyRow) was placed inside a track that queries its intrinsic measurements (like `Auto` or `Flex`).\n\nTo fix this, change the track definition to `GridTrackSize.MinMax(min = 0.dp, max = 1.fr)` (or your desired flex weight for max) to explicitly set a minimum base size and bypass the intrinsic measurement pass.", e11);
                }
            }
        }
        return (((long) i11) << 32) | (((long) i12) & 4294967295L);
    }

    private static final int n(androidx.compose.ui.unit.e eVar, androidx.collection.z0 z0Var, int i10, int i11, int[] iArr, androidx.collection.n2<y5>[] n2VarArr, long j10, int[] iArr2, androidx.collection.n2<y5> n2Var, int i12) {
        int i13;
        long jW;
        int iF8;
        float fK;
        int iJ;
        if (i10 == 0) {
            return 0;
        }
        int i14 = (i10 - 1) * i12;
        if (i14 < 0) {
            i14 = 0;
        }
        if (i11 == Integer.MAX_VALUE) {
            i13 = Integer.MAX_VALUE;
        } else {
            int i15 = i11 - i14;
            if (i15 < 0) {
                i15 = 0;
            }
            i13 = i15;
        }
        androidx.collection.y1 y1Var = new androidx.collection.y1(0, 1, null);
        int[] iArr3 = new int[i10];
        float f10 = 0.0f;
        for (int i16 = 0; i16 < i10; i16++) {
            if (i16 < z0Var.f6295b) {
                jW = z0Var.w(i16);
            } else {
                g6.f9979b.getClass();
                jW = g6.f9989l;
            }
            g6.e(jW);
            switch ((int) (jW >>> 60)) {
                case 1:
                    iF8 = eVar.f8(g6.k(jW));
                    break;
                case 2:
                    iF8 = i13 != Integer.MAX_VALUE ? MathKt.L0(g6.k(jW) * i13) : h(n2VarArr[i16], iArr2, androidx.compose.ui.unit.c.p(j10));
                    break;
                case 3:
                    fK = g6.k(jW) + f10;
                    iJ = j(n2VarArr[i16], iArr2, androidx.compose.ui.unit.c.p(j10));
                    f10 = fK;
                    iF8 = iJ;
                    break;
                case 4:
                    iF8 = j(n2VarArr[i16], iArr2, androidx.compose.ui.unit.c.p(j10));
                    break;
                case 5:
                    iF8 = h(n2VarArr[i16], iArr2, androidx.compose.ui.unit.c.p(j10));
                    break;
                case 6:
                    if (i13 == Integer.MAX_VALUE) {
                        iF8 = h(n2VarArr[i16], iArr2, androidx.compose.ui.unit.c.p(j10));
                    } else {
                        long jL = l(n2VarArr[i16], iArr2, androidx.compose.ui.unit.c.p(j10));
                        int i17 = (int) (jL >>> 32);
                        iJ = (int) (jL & 4294967295L);
                        y1Var.b0(i16);
                        iArr3[i16] = i17;
                        iF8 = iJ;
                    }
                    break;
                case 7:
                    fK = g6.h(jW) + f10;
                    iJ = eVar.f8(g6.i(jW));
                    f10 = fK;
                    iF8 = iJ;
                    break;
                default:
                    iF8 = h(n2VarArr[i16], iArr2, androidx.compose.ui.unit.c.p(j10));
                    break;
            }
            iArr[i16] = iF8;
        }
        r(z0Var, iArr, n2Var, true, j10, iArr2, i12);
        if (i13 != Integer.MAX_VALUE && y1Var.f6066b != 0) {
            s(y1Var, iArr, iArr3, i13);
        }
        return q(iArr, i13, f10, i10, z0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int[] o(int[] iArr, int i10) {
        int[] iArr2 = new int[iArr.length];
        int length = iArr.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            iArr2[i12] = i11;
            i11 += iArr[i12] + i10;
        }
        return iArr2;
    }

    @n2
    public static final void p(@qd.l v5 v5Var, @qd.l i6... i6VarArr) {
        for (i6 i6Var : i6VarArr) {
            if (i6Var instanceof g6) {
                v5Var.b9(((g6) i6Var).n());
            }
        }
    }

    private static final int q(int[] iArr, int i10, float f10, int i11, androidx.collection.z0 z0Var) {
        long jW;
        int i12 = 0;
        int i13 = 0;
        for (int i14 : iArr) {
            i13 += i14;
        }
        int iMax = i10 == Integer.MAX_VALUE ? 0 : Math.max(0, i10 - i13);
        if (f10 > 0.0f && iMax > 0) {
            float f11 = 0.0f;
            int i15 = 0;
            int i16 = 0;
            for (int i17 = 0; i17 < i11; i17++) {
                if (i17 < z0Var.f6295b) {
                    jW = z0Var.w(i17);
                } else {
                    g6.f9979b.getClass();
                    jW = g6.f9989l;
                }
                g6.e(jW);
                int i18 = (int) (jW >>> 60);
                float fH = i18 != 3 ? i18 != 7 ? 0.0f : g6.h(jW) : g6.k(jW);
                if (fH > 0.0f) {
                    f11 += fH;
                    int iMax2 = Math.max(0, MathKt.L0((f11 / f10) * iMax) - i16);
                    iArr[i17] = iArr[i17] + iMax2;
                    i15 = iMax2 + i16;
                    i16 = i15;
                }
            }
            i12 = i15;
        }
        return i13 + i12;
    }

    private static final void r(androidx.collection.z0 z0Var, int[] iArr, androidx.collection.n2<y5> n2Var, boolean z10, long j10, int[] iArr2, int i10) {
        int i11;
        int iY0;
        long jW;
        boolean z11;
        int iP;
        long jW2;
        Object[] objArr = n2Var.f6297a;
        int i12 = n2Var.f6298b;
        int i13 = 0;
        while (i13 < i12) {
            y5 y5Var = (y5) objArr[i13];
            int iH = z10 ? y5Var.h() : y5Var.b();
            int i14 = z10 ? y5Var.i() : y5Var.c();
            if (i14 > 1) {
                int i15 = i14 + iH;
                int length = iArr.length;
                if (i15 > length) {
                    i15 = length;
                }
                int i16 = iH;
                int i17 = 0;
                int i18 = 0;
                while (i16 < i15) {
                    i17 += iArr[i16];
                    if (i16 < z0Var.f6295b) {
                        jW2 = z0Var.w(i16);
                    } else {
                        g6.f9979b.getClass();
                        jW2 = g6.f9989l;
                    }
                    g6.e(jW2);
                    int i19 = i13;
                    int i20 = (int) (jW2 >>> 60);
                    if (i20 != 1 && i20 != 2) {
                        i18++;
                    }
                    i16++;
                    i13 = i19;
                }
                i11 = i13;
                if (z10) {
                    if (iArr2 != null) {
                        int iB = y5Var.b();
                        int iC = iB + y5Var.c();
                        z11 = true;
                        int length2 = iArr2.length;
                        if (iC > length2) {
                            iC = length2;
                        }
                        int i21 = 0;
                        for (int i22 = iB; i22 < iC; i22++) {
                            i21 += iArr2[i22];
                        }
                        iP = (Math.max(0, y5Var.c() - 1) * i10) + i21;
                    } else {
                        z11 = true;
                        iP = androidx.compose.ui.unit.c.p(j10);
                    }
                    try {
                        iY0 = y5Var.d().r0(iP);
                    } catch (IllegalStateException e10) {
                        String message = e10.getMessage();
                        if (message != null && StringsKt.n3(message, "SubcomposeLayout", false, 2, null) == z11) {
                            throw new IllegalStateException("Grid intrinsic measurement failed because a SubcomposeLayout (e.g., LazyColumn or LazyRow) was placed inside a track that queries its intrinsic measurements (like `Auto` or `Flex`).\n\nTo fix this, change the track definition to `GridTrackSize.MinMax(min = 0.dp, max = 1.fr)` (or your desired flex weight for max) to explicitly set a minimum base size and bypass the intrinsic measurement pass.", e10);
                        }
                        throw e10;
                    }
                } else {
                    try {
                        iY0 = y5Var.d().Y0(Integer.MAX_VALUE);
                    } catch (IllegalStateException e11) {
                        String message2 = e11.getMessage();
                        if (message2 != null && StringsKt.n3(message2, "SubcomposeLayout", false, 2, null)) {
                            throw new IllegalStateException("Grid intrinsic measurement failed because a SubcomposeLayout (e.g., LazyColumn or LazyRow) was placed inside a track that queries its intrinsic measurements (like `Auto` or `Flex`).\n\nTo fix this, change the track definition to `GridTrackSize.MinMax(min = 0.dp, max = 1.fr)` (or your desired flex weight for max) to explicitly set a minimum base size and bypass the intrinsic measurement pass.", e11);
                        }
                        throw e11;
                    }
                }
                int i23 = iY0 - i17;
                if (i23 > 0 && i18 > 0) {
                    int i24 = i23 / i18;
                    int i25 = i23 % i18;
                    while (iH < i15) {
                        if (iH < z0Var.f6295b) {
                            jW = z0Var.w(iH);
                        } else {
                            g6.f9979b.getClass();
                            jW = g6.f9989l;
                        }
                        g6.e(jW);
                        int i26 = (int) (jW >>> 60);
                        if (i26 != 1 && i26 != 2) {
                            iArr[iH] = iArr[iH] + i24 + (i25 > 0 ? 1 : 0);
                            if (i25 > 0) {
                                i25--;
                            }
                        }
                        iH++;
                    }
                }
            } else {
                i11 = i13;
            }
            i13 = i11 + 1;
        }
    }

    private static final void s(androidx.collection.y1 y1Var, int[] iArr, int[] iArr2, int i10) {
        if (y1Var.f6066b == 0) {
            return;
        }
        int i11 = 0;
        for (int i12 : iArr) {
            i11 += i12;
        }
        int i13 = i10 - i11;
        if (i13 <= 0) {
            return;
        }
        int i14 = y1Var.f6066b;
        int[] iArr3 = new int[i14];
        int[] iArr4 = y1Var.f6065a;
        int i15 = 0;
        for (int i16 = 0; i16 < i14; i16++) {
            int i17 = iArr4[i16];
            int iMax = Math.max(0, iArr2[i17] - iArr[i17]);
            iArr3[i16] = iMax;
            i15 += iMax;
        }
        if (i15 == 0) {
            return;
        }
        if (i13 >= i15) {
            IntRange intRangeW1 = RangesKt.W1(0, y1Var.f6066b);
            int iJ = intRangeW1.j();
            int iL = intRangeW1.l();
            if (iJ > iL) {
                return;
            }
            while (true) {
                int iW = y1Var.w(iJ);
                iArr[iW] = iArr[iW] + iArr3[iJ];
                if (iJ == iL) {
                    return;
                } else {
                    iJ++;
                }
            }
        } else {
            IntRange intRangeW12 = RangesKt.W1(0, y1Var.f6066b);
            int iJ2 = intRangeW12.j();
            int iL2 = intRangeW12.l();
            if (iJ2 > iL2) {
                return;
            }
            while (true) {
                int iW2 = y1Var.w(iJ2);
                iArr[iW2] = iArr[iW2] + MathKt.L0((iArr3[iJ2] / i15) * i13);
                if (iJ2 == iL2) {
                    return;
                } else {
                    iJ2++;
                }
            }
        }
    }

    @n2
    public static /* synthetic */ void t() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(androidx.collection.n2<y5> n2Var, h6 h6Var, androidx.compose.ui.unit.x xVar) {
        int length = h6Var.d().length;
        int length2 = h6Var.b().length;
        Object[] objArr = n2Var.f6297a;
        int i10 = n2Var.f6298b;
        for (int i11 = 0; i11 < i10; i11++) {
            y5 y5Var = (y5) objArr[i11];
            int iH = y5Var.h();
            int iB = y5Var.b();
            if (iH < length && iB < length2) {
                int iC = y5Var.c() + iB;
                if (iC > length2) {
                    iC = length2;
                }
                int iA = 0;
                for (int i12 = iB; i12 < iC; i12++) {
                    iA += h6Var.b()[i12];
                }
                int i13 = iC - iB;
                if (i13 > 1) {
                    iA += (i13 - 1) * h6Var.a();
                }
                int i14 = iA;
                int i15 = y5Var.i() + iH;
                if (i15 > length) {
                    i15 = length;
                }
                int iC2 = 0;
                for (int i16 = iH; i16 < i15; i16++) {
                    iC2 += h6Var.d()[i16];
                }
                int i17 = i15 - iH;
                if (i17 > 1) {
                    iC2 += (i17 - 1) * h6Var.c();
                }
                int i18 = iC2;
                androidx.compose.ui.layout.t2 t2VarZ0 = y5Var.d().Z0(androidx.compose.ui.unit.d.b(0, i14, 0, i18, 5, null));
                long jA = y5Var.a().a((((long) t2VarZ0.w1()) << 32) | (((long) t2VarZ0.t1()) & 4294967295L), (((long) i14) << 32) | (((long) i18) & 4294967295L), xVar);
                y5Var.n(t2VarZ0);
                y5Var.l((int) (jA >> 32));
                y5Var.m((int) (jA & 4294967295L));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0078 A[EDGE_INSN: B:112:0x0078->B:25:0x0078 BREAK  A[LOOP:3: B:52:0x00b7->B:118:0x00b7], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0147  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final x8 v(List<? extends androidx.compose.ui.layout.e1> list, androidx.collection.z0 z0Var, androidx.collection.z0 z0Var2, int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        androidx.compose.ui.e eVarC;
        List<? extends androidx.compose.ui.layout.e1> list2 = list;
        int i15 = i10;
        androidx.collection.n2 n2Var = new androidx.collection.n2(list2.size(), null);
        int i16 = 1;
        androidx.collection.b2 b2Var = new androidx.collection.b2(0, 1, null);
        int i17 = z0Var.f6295b;
        int i18 = z0Var2.f6295b;
        int size = list2.size();
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        int iMax = i17;
        int iMax2 = i18;
        while (i19 < size) {
            androidx.compose.ui.layout.e1 e1Var = list2.get(i19);
            Object objI = e1Var.i();
            a6 a6Var = objI instanceof a6 ? (a6) objI : null;
            int iKc = a6Var != null ? a6Var.kc() : i16;
            int iIc = a6Var != null ? a6Var.ic() : i16;
            int iZ = z(a6Var != null ? a6Var.jc() : 0, i18);
            int iZ2 = z(a6Var != null ? a6Var.hc() : 0, i17);
            int i22 = size;
            if (iZ == -1 || iZ2 == -1) {
                i11 = i19;
                int i23 = 1000;
                if (iZ != -1) {
                    for (int i24 = (i15 == 0 && iZ == i20) ? i21 : 0; i24 < 1000; i24++) {
                        if (!w(b2Var, iZ, i24, iKc, iIc)) {
                            i13 = i24;
                            i14 = 0;
                            i12 = iZ;
                            break;
                        }
                    }
                    i12 = iZ;
                    i13 = -1;
                } else {
                    if (iZ2 != -1) {
                        i12 = (i15 == 1 && iZ2 == i21) ? i20 : 0;
                        while (i12 < 1000) {
                            if (!w(b2Var, i12, iZ2, iKc, iIc)) {
                                i13 = iZ2;
                                break;
                            }
                            i12++;
                        }
                        i13 = iZ2;
                        i12 = -1;
                    } else {
                        i12 = i20;
                        i13 = i21;
                        while (i12 < i23 && i13 < i23) {
                            if (i10 == 0) {
                                if (i17 > 0 && i13 + iIc > i17 && i13 > 0) {
                                    i12++;
                                    i13 = 0;
                                    i23 = 1000;
                                } else {
                                    if (w(b2Var, i12, i13, iKc, iIc)) {
                                        break;
                                    }
                                    if (i10 == 0) {
                                        i13++;
                                        i23 = 1000;
                                        if (i13 > 1000) {
                                            i12++;
                                            i13 = 0;
                                        }
                                    } else {
                                        i23 = 1000;
                                        i12++;
                                        if (i12 > 1000) {
                                            i13++;
                                            i12 = 0;
                                        }
                                    }
                                }
                            } else if (i18 > 0 && i12 + iKc > i18 && i12 > 0) {
                                i13++;
                                i12 = 0;
                                i23 = 1000;
                            } else if (w(b2Var, i12, i13, iKc, iIc)) {
                            }
                        }
                        i13 = -1;
                        i12 = -1;
                    }
                    int iMax3 = Math.max(i14, i12);
                    int iMax4 = Math.max(i14, i13);
                    x(b2Var, iMax3, iMax4, iKc, iIc);
                    if (a6Var != null || (eVarC = a6Var.gc()) == null) {
                        eVarC = androidx.compose.ui.e.f31990a.C();
                    }
                    int i25 = iKc;
                    int i26 = iIc;
                    n2Var.a0(new y5(e1Var, iMax3, iMax4, i25, i26, eVarC, null, 0, 0, 448, null));
                    int i27 = iMax3 + i25;
                    iMax2 = Math.max(iMax2, i27);
                    int i28 = iMax4 + i26;
                    iMax = Math.max(iMax, i28);
                    if (iZ != -1 || iZ2 == -1) {
                        if (i10 != 0) {
                            i21 = i28;
                            i20 = iMax3;
                        } else {
                            i20 = i27;
                            i21 = iMax4;
                        }
                    }
                    size = i22;
                    i15 = i10;
                    i16 = 1;
                    i19 = i11 + 1;
                    list2 = list;
                }
            } else {
                i13 = iZ2;
                i12 = iZ;
                i11 = i19;
            }
            i14 = 0;
            int iMax32 = Math.max(i14, i12);
            int iMax42 = Math.max(i14, i13);
            x(b2Var, iMax32, iMax42, iKc, iIc);
            if (a6Var != null) {
                eVarC = androidx.compose.ui.e.f31990a.C();
            }
            int i252 = iKc;
            int i262 = iIc;
            n2Var.a0(new y5(e1Var, iMax32, iMax42, i252, i262, eVarC, null, 0, 0, 448, null));
            int i272 = iMax32 + i252;
            iMax2 = Math.max(iMax2, i272);
            int i282 = iMax42 + i262;
            iMax = Math.max(iMax, i282);
            if (iZ != -1) {
                if (i10 != 0) {
                }
            }
            size = i22;
            i15 = i10;
            i16 = 1;
            i19 = i11 + 1;
            list2 = list;
        }
        return new x8(n2Var, (((long) iMax) << 32) | (((long) iMax2) & 4294967295L), null);
    }

    private static final boolean w(androidx.collection.b2 b2Var, int i10, int i11, int i12, int i13) {
        int i14;
        int i15 = i12 + i10;
        if (i15 > 1000 || (i14 = i13 + i11) > 1000) {
            return true;
        }
        while (i10 < i15) {
            for (int i16 = i11; i16 < i14; i16++) {
                if (b2Var.d(y(i10, i16))) {
                    return true;
                }
            }
            i10++;
        }
        return false;
    }

    private static final void x(androidx.collection.b2 b2Var, int i10, int i11, int i12, int i13) {
        int i14 = i12 + i10;
        while (i10 < i14) {
            int i15 = i11 + i13;
            for (int i16 = i11; i16 < i15; i16++) {
                b2Var.G(y(i10, i16));
            }
            i10++;
        }
    }

    private static final int y(int i10, int i11) {
        return (i10 << 16) | (i11 & 65535);
    }

    private static final int z(int i10, int i11) {
        if (i10 == 0) {
            return -1;
        }
        if (i10 > 0) {
            return i10 - 1;
        }
        int i12 = i11 + i10;
        if (i12 >= 0) {
            return i12;
        }
        return -1;
    }
}
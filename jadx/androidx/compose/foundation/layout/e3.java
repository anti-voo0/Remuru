package androidx.compose.foundation.layout;

import androidx.compose.ui.node.g;
import java.util.ArrayList;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FlexBox.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aB\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u001c\u0010\t\u001a\u0018\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007¢\u0006\u0002\b\bH\u0087\b¢\u0006\u0004\b\n\u0010\u000b\u001a\u001d\u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\fH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001aM\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0017\u001a\u00020\u00162\u001d\u0010\u0019\u001a\u0019\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u0018¢\u0006\u0002\b\bH\u0082\b¢\u0006\u0004\b\u001a\u0010\u001b\u001al\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u001c\u001a\u00020\u00162\u001d\u0010\u0019\u001a\u0019\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u0018¢\u0006\u0002\b\b2\u001d\u0010\u001d\u001a\u0019\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u0018¢\u0006\u0002\b\bH\u0082\b¢\u0006\u0004\b\u001e\u0010\u001f\u001aY\u0010&\u001a\u00020\u0006\"\u0004\b\u0000\u0010 *\u0012\u0012\u0004\u0012\u00028\u00000!j\b\u0012\u0004\u0012\u00028\u0000`\"2\u0006\u0010#\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\u00162\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0004H\u0082\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0003¢\u0006\u0004\b&\u0010'\u001aY\u0010)\u001a\u00020\u0016\"\u0004\b\u0000\u0010 *\u0012\u0012\u0004\u0012\u00028\u00000!j\b\u0012\u0004\u0012\u00028\u0000`\"2\u0006\u0010#\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\u00162\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00160\u0004H\u0082\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0003¢\u0006\u0004\b)\u0010*\"\u001a\u0010/\u001a\u00020+8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010,\u001a\u0004\b-\u0010.¨\u00060"}, d2 = {"Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/foundation/layout/c3;", "config", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/i3;", "", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "content", "a", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/c3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/runtime/d9;", "flexBoxConfigState", "Landroidx/compose/ui/layout/f1;", "d", "(Landroidx/compose/runtime/d9;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/layout/f1;", "Landroidx/compose/foundation/layout/u8;", "flexBoxConfig", "", "Landroidx/compose/ui/layout/a0;", "measurables", "", "crossAxisAvailable", "Lkotlin/Function2;", "mainAxisSize", "g", "(Landroidx/compose/foundation/layout/u8;Ljava/util/List;ILkotlin/jvm/functions/Function2;)I", "mainAxisAvailable", "crossAxisSize", "f", "(Landroidx/compose/foundation/layout/u8;Ljava/util/List;ILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)I", "T", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "fromIndex", "toIndex", "action", "b", "(Ljava/util/ArrayList;IILkotlin/jvm/functions/Function1;)V", "selector", "c", "(Ljava/util/ArrayList;IILkotlin/jvm/functions/Function1;)I", "Landroidx/compose/ui/unit/e;", "Landroidx/compose/ui/unit/e;", "e", "()Landroidx/compose/ui/unit/e;", "DefaultDensity", "foundation-layout"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFlexBox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlexBox.kt\nandroidx/compose/foundation/layout/FlexBoxKt\n+ 2 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 FlexBox.kt\nandroidx/compose/foundation/layout/ResolvedFlexBoxConfig\n+ 6 FlexBox.kt\nandroidx/compose/foundation/layout/FlexWrap$Companion\n+ 7 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,2499:1\n2474#1,12:2570\n81#2,6:2500\n88#2,6:2515\n96#2:2524\n402#3,9:2506\n411#3,3:2521\n1047#4,6:2525\n2053#5:2531\n2053#5:2558\n1367#6,10:2532\n1367#6,10:2559\n134#7,2:2542\n35#7,5:2544\n136#7:2549\n35#7,5:2550\n35#7,3:2555\n39#7:2569\n*S KotlinDebug\n*F\n+ 1 FlexBox.kt\nandroidx/compose/foundation/layout/FlexBoxKt\n*L\n2496#1:2570,12\n140#1:2500,6\n140#1:2515,6\n140#1:2524\n140#1:2506,9\n140#1:2521,3\n158#1:2525,6\n1146#1:2531\n1177#1:2558\n1146#1:2532,10\n1177#1:2559,10\n1147#1:2542,2\n1147#1:2544,5\n1147#1:2549\n1151#1:2550,5\n1172#1:2555,3\n1172#1:2569\n*E\n"})
public final class e3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.ui.unit.e f9902a = new a();

    /* JADX INFO: compiled from: FlexBox.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001a\u0010\t\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0005¨\u0006\n"}, d2 = {"androidx/compose/foundation/layout/e3$a", "Landroidx/compose/ui/unit/e;", "", "a", "F", "()F", "density", "b", "s0", "fontScale", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements androidx.compose.ui.unit.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f9903a = 1.0f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float f9904b = 1.0f;

        a() {
        }

        @Override // androidx.compose.ui.unit.e
        public float a() {
            return this.f9903a;
        }

        @Override // androidx.compose.ui.unit.o
        public float s0() {
            return this.f9904b;
        }
    }

    /* JADX INFO: compiled from: FlexBox.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class b implements k3, FunctionAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ Function1 f9905a;

        b(Function1 function1) {
            this.f9905a = function1;
        }

        @Override // androidx.compose.foundation.layout.k3
        public final /* synthetic */ void a(l3 l3Var) {
            this.f9905a.invoke(l3Var);
        }

        public final boolean equals(@qd.m Object obj) {
            if ((obj instanceof k3) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.g(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @qd.l
        public final Function<?> getFunctionDelegate() {
            return this.f9905a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    @androidx.compose.runtime.internal.k0(endOffset = 7826, key = -2044607503, startOffset = 7435)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @m2
    @androidx.compose.runtime.q
    public static final void a(@qd.m androidx.compose.ui.g0 g0Var, @qd.m c3 c3Var, @qd.l Function3<? super i3, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            g0Var = androidx.compose.ui.g0.O;
        }
        if ((i11 & 2) != 0) {
            c3Var = c3.f9809a;
        }
        int i12 = i10 >> 3;
        androidx.compose.ui.layout.f1 f1VarD = d(androidx.compose.runtime.t8.w(c3Var, h0Var, i12 & 14), h0Var, 0);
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
        androidx.compose.animation.h0.a(aVar, h0Var, f1VarD, h0Var, z0VarU);
        androidx.compose.runtime.q9.o(h0Var, g0VarN, androidx.compose.foundation.q0.a(aVar, h0Var, Integer.valueOf(iHashCode), h0Var));
        function3.r(j3.f10084a, h0Var, Integer.valueOf((i12 & org.objectweb.asm.w.Y1) | 6));
        h0Var.y();
    }

    private static final <T> void b(ArrayList<T> arrayList, int i10, int i11, Function1<? super T, Unit> function1) {
        if (i10 < 0 || i10 > arrayList.size()) {
            StringBuilder sbA = androidx.camera.camera2.internal.o3.a("fromIndex (", i10, ") is out of bounds [0, ");
            sbA.append(arrayList.size());
            sbA.append(']');
            throw new IndexOutOfBoundsException(sbA.toString());
        }
        if (i11 < 0 || i11 > arrayList.size()) {
            StringBuilder sbA2 = androidx.camera.camera2.internal.o3.a("toIndex (", i11, ") is out of bounds [0, ");
            sbA2.append(arrayList.size());
            sbA2.append(']');
            throw new IndexOutOfBoundsException(sbA2.toString());
        }
        while (i10 < i11) {
            function1.invoke(arrayList.get(i10));
            i10++;
        }
    }

    private static final <T> int c(ArrayList<T> arrayList, int i10, int i11, Function1<? super T, Integer> function1) {
        if (i10 < 0 || i10 > arrayList.size()) {
            StringBuilder sbA = androidx.camera.camera2.internal.o3.a("fromIndex (", i10, ") is out of bounds [0, ");
            sbA.append(arrayList.size());
            sbA.append(']');
            throw new IndexOutOfBoundsException(sbA.toString());
        }
        if (i11 < 0 || i11 > arrayList.size()) {
            StringBuilder sbA2 = androidx.camera.camera2.internal.o3.a("toIndex (", i11, ") is out of bounds [0, ");
            sbA2.append(arrayList.size());
            sbA2.append(']');
            throw new IndexOutOfBoundsException(sbA2.toString());
        }
        int iIntValue = 0;
        while (i10 < i11) {
            iIntValue += function1.invoke(arrayList.get(i10)).intValue();
            i10++;
        }
        return iIntValue;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 8257, key = 958632450, startOffset = 8039)
    @qd.l
    @m2
    @androidx.compose.runtime.q
    @PublishedApi
    public static final androidx.compose.ui.layout.f1 d(@qd.l androidx.compose.runtime.d9<? extends c3> d9Var, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(958632450, i10, -1, "androidx.compose.foundation.layout.flexMultiContentMeasurePolicy (FlexBox.kt:156)");
        }
        boolean z10 = (((i10 & 14) ^ 6) > 4 && h0Var.M(d9Var)) || (i10 & 6) == 4;
        Object objR0 = h0Var.r0();
        if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new h3(d9Var);
            h0Var.h0(objR0);
        }
        h3 h3Var = (h3) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return h3Var;
    }

    @qd.l
    public static final androidx.compose.ui.unit.e e() {
        return f9902a;
    }

    private static final int f(u8 u8Var, List<? extends androidx.compose.ui.layout.a0> list, int i10, Function2<? super androidx.compose.ui.layout.a0, ? super Integer, Integer> function2, Function2<? super androidx.compose.ui.layout.a0, ? super Integer, Integer> function22) {
        int i11;
        if (list.isEmpty()) {
            return 0;
        }
        int iH0 = u8Var.h0();
        int iW = u8Var.w();
        int size = list.size();
        int i12 = 0;
        int iMax = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < size; i14++) {
            androidx.compose.ui.layout.a0 a0Var = list.get(i14);
            int iIntValue = function2.invoke(a0Var, Integer.MAX_VALUE).intValue();
            int iIntValue2 = function22.invoke(a0Var, Integer.valueOf(iIntValue)).intValue();
            if (!(u8Var.Z() == 1 || u8Var.Z() == 2) || i13 == 0 || i13 + iIntValue <= i10) {
                i11 = iIntValue + iH0 + i13;
                iMax = Math.max(iMax, iIntValue2);
            } else {
                i11 = iIntValue + iH0;
                i12 = iMax + iW + i12;
                iMax = iIntValue2;
            }
            i13 = i11;
        }
        return i12 + iMax;
    }

    private static final int g(u8 u8Var, List<? extends androidx.compose.ui.layout.a0> list, int i10, Function2<? super androidx.compose.ui.layout.a0, ? super Integer, Integer> function2) {
        if (list.isEmpty()) {
            return 0;
        }
        int iH0 = u8Var.h0();
        if (u8Var.Z() == 1 || u8Var.Z() == 2) {
            int size = list.size();
            int iMax = 0;
            while (i < size) {
                iMax = Math.max(iMax, function2.invoke(list.get(i), Integer.valueOf(i10)).intValue());
                i++;
            }
            return iMax;
        }
        int size2 = list.size();
        int iIntValue = 0;
        for (int i11 = 0; i11 < size2; i11++) {
            iIntValue += function2.invoke(list.get(i11), Integer.valueOf(i10)).intValue();
        }
        int size3 = list.size() - 1;
        return ((size3 >= 0 ? size3 : 0) * iH0) + iIntValue;
    }
}
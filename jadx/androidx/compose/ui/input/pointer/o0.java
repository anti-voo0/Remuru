package androidx.compose.ui.input.pointer;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PointerInputTestUtil.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\b\u0007\u001aG\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a/\u0010\f\u001a\u00020\t*\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\f\u0010\r\u001a/\u0010\u0010\u001a\u00020\t*\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0010\u0010\r\u001a\u001b\u0010\u0011\u001a\u00020\t*\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001aA\u0010\u001b\u001a\u00020\u0017*\u001e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0013j\u0002`\u00182\u0006\u0010\u0019\u001a\u00020\u00142\b\b\u0002\u0010\u001a\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001aI\u0010\u001e\u001a\u00020\u0017*\u001e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0013j\u0002`\u00182\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u00152\b\b\u0002\u0010\u001a\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001aU\u0010\"\u001a\u00020\u0017*\u001e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0013j\u0002`\u00182\u0006\u0010\u0019\u001a\u00020\u00142\u0012\u0010!\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00150 \"\u00020\u00152\b\b\u0002\u0010\u001a\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\"\u0010#\u001aO\u0010$\u001a\u00020\u0017*\u001e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0013j\u0002`\u00182\u0006\u0010\u0019\u001a\u00020\u00142\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00150\u00062\b\b\u0002\u0010\u001a\u001a\u00020\u0016H\u0000¢\u0006\u0004\b$\u0010%*<\b\u0000\u0010&\"\u001a\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00132\u001a\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0013¨\u0006'"}, d2 = {"", "id", "durationMillis", "", "x", "y", "", "Landroidx/compose/ui/input/pointer/e;", "historicalData", "Landroidx/compose/ui/input/pointer/f0;", "a", "(JJFFLjava/util/List;)Landroidx/compose/ui/input/pointer/f0;", "m", "(Landroidx/compose/ui/input/pointer/f0;JFF)Landroidx/compose/ui/input/pointer/f0;", "dx", "dy", "k", "o", "(Landroidx/compose/ui/input/pointer/f0;J)Landroidx/compose/ui/input/pointer/f0;", "Lkotlin/Function3;", "Landroidx/compose/ui/input/pointer/s;", "Landroidx/compose/ui/input/pointer/u;", "Landroidx/compose/ui/unit/v;", "", "Landroidx/compose/ui/input/pointer/PointerInputHandler;", "pointerEvent", "size", "c", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/input/pointer/s;J)V", "pointerEventPass", "e", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V", "", "pointerEventPasses", "h", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/input/pointer/s;[Landroidx/compose/ui/input/pointer/u;J)V", "g", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/input/pointer/s;Ljava/util/List;J)V", "PointerInputHandler", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPointerInputTestUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PointerInputTestUtil.kt\nandroidx/compose/ui/input/pointer/PointerInputTestUtilKt\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 8 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,147:1\n30#2:148\n30#2:152\n30#2:156\n30#2:165\n53#3,3:149\n53#3,3:153\n53#3,3:157\n60#3:161\n70#3:164\n53#3,3:166\n80#3:170\n80#3:172\n80#3:174\n80#3:182\n65#4:160\n69#4:163\n23#5:162\n30#6:169\n30#6:171\n30#6:173\n30#6:181\n1#7:175\n35#8,5:176\n*S KotlinDebug\n*F\n+ 1 PointerInputTestUtil.kt\nandroidx/compose/ui/input/pointer/PointerInputTestUtilKt\n*L\n38#1:148\n42#1:152\n63#1:156\n76#1:165\n38#1:149,3\n42#1:153,3\n63#1:157,3\n76#1:161\n76#1:164\n76#1:166,3\n102#1:170\n119#1:172\n130#1:174\n141#1:182\n76#1:160\n76#1:163\n76#1:162\n102#1:169\n119#1:171\n130#1:173\n141#1:181\n145#1:176,5\n*E\n"})
public final class o0 {
    @qd.l
    public static final f0 a(long j10, long j11, float f10, float f11, @qd.m List<e> list) {
        f0 f0Var = new f0(j10, j11, (((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L), true, 1.0f, j11, (((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L), false, false, 0, 0L, 0.0f, 0L, 7680, (DefaultConstructorMarker) null);
        List<e> list2 = list;
        return (list2 == null || list2.isEmpty()) ? f0Var : f0.i(f0Var, 0L, 0L, 0L, false, 0L, 0L, false, 0, list, 0L, 767, null);
    }

    public static /* synthetic */ f0 b(long j10, long j11, float f10, float f11, List list, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j11 = 0;
        }
        long j12 = j11;
        float f12 = (i10 & 4) != 0 ? 0.0f : f10;
        float f13 = (i10 & 8) != 0 ? 0.0f : f11;
        if ((i10 & 16) != 0) {
            list = null;
        }
        return a(j10, j12, f12, f13, list);
    }

    public static final void c(@qd.l Function3<? super s, ? super u, ? super androidx.compose.ui.unit.v, Unit> function3, @qd.l s sVar, long j10) {
        g(function3, sVar, CollectionsKt.Q(u.Initial, u.Main, u.Final), j10);
    }

    public static void d(Function3 function3, s sVar, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            long j11 = Integer.MAX_VALUE;
            j10 = (j11 & 4294967295L) | (j11 << 32);
        }
        c(function3, sVar, j10);
    }

    public static final void e(@qd.l Function3<? super s, ? super u, ? super androidx.compose.ui.unit.v, Unit> function3, @qd.l s sVar, @qd.l u uVar, long j10) {
        g(function3, sVar, CollectionsKt.l(uVar), j10);
    }

    public static void f(Function3 function3, s sVar, u uVar, long j10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            long j11 = Integer.MAX_VALUE;
            j10 = (j11 & 4294967295L) | (j11 << 32);
        }
        e(function3, sVar, uVar, j10);
    }

    public static final void g(@qd.l Function3<? super s, ? super u, ? super androidx.compose.ui.unit.v, Unit> function3, @qd.l s sVar, @qd.l List<? extends u> list, long j10) {
        if (sVar.e().isEmpty()) {
            throw new IllegalArgumentException("invokeOverPasses called with no changes");
        }
        List<? extends u> list2 = list;
        if (list2.isEmpty()) {
            throw new IllegalArgumentException("invokeOverPasses called with no passes");
        }
        int size = list2.size();
        for (int i10 = 0; i10 < size; i10++) {
            function3.r(sVar, list.get(i10), androidx.compose.ui.unit.v.b(j10));
        }
    }

    public static final void h(@qd.l Function3<? super s, ? super u, ? super androidx.compose.ui.unit.v, Unit> function3, @qd.l s sVar, @qd.l u[] uVarArr, long j10) {
        g(function3, sVar, ArraysKt.cz(uVarArr), j10);
    }

    public static void i(Function3 function3, s sVar, List list, long j10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            long j11 = Integer.MAX_VALUE;
            j10 = (j11 & 4294967295L) | (j11 << 32);
        }
        g(function3, sVar, list, j10);
    }

    public static void j(Function3 function3, s sVar, u[] uVarArr, long j10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            long j11 = Integer.MAX_VALUE;
            j10 = (j11 & 4294967295L) | (j11 << 32);
        }
        h(function3, sVar, uVarArr, j10);
    }

    @qd.l
    public static final f0 k(@qd.l f0 f0Var, long j10, float f10, float f11) {
        long jU = f0Var.u();
        long jH = f0Var.H();
        boolean z10 = f0Var.z();
        long jX = f0Var.x();
        long jH2 = f0Var.H() + j10;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (f0Var.x() >> 32)) + f10;
        return new f0(jU, jH2, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (f0Var.x() & 4294967295L)) + f11)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32), true, 1.0f, jH, jX, z10, false, 0, 0L, 0.0f, 0L, 7680, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ f0 l(f0 f0Var, long j10, float f10, float f11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f10 = 0.0f;
        }
        if ((i10 & 4) != 0) {
            f11 = 0.0f;
        }
        return k(f0Var, j10, f10, f11);
    }

    @qd.l
    public static final f0 m(@qd.l f0 f0Var, long j10, float f10, float f11) {
        long jU = f0Var.u();
        long jH = f0Var.H();
        boolean z10 = f0Var.z();
        return new f0(jU, j10, (((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32), true, 1.0f, jH, f0Var.x(), z10, false, 0, 0L, 0.0f, 0L, 7680, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ f0 n(f0 f0Var, long j10, float f10, float f11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f10 = 0.0f;
        }
        if ((i10 & 4) != 0) {
            f11 = 0.0f;
        }
        return m(f0Var, j10, f10, f11);
    }

    @qd.l
    public static final f0 o(@qd.l f0 f0Var, long j10) {
        long jU = f0Var.u();
        long jH = f0Var.H();
        boolean z10 = f0Var.z();
        return new f0(jU, j10, f0Var.x(), false, 1.0f, jH, f0Var.x(), z10, false, 0, 0L, 0.0f, 0L, 7680, (DefaultConstructorMarker) null);
    }
}
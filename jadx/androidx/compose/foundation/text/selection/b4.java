package androidx.compose.foundation.text.selection;

import androidx.compose.runtime.y8;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.g;

/* JADX INFO: compiled from: SelectionRegistrarImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0001\u0018\u0000 t2\u00020\u0001:\u0001\u0016B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0005J/\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010 \u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b \u0010!J?\u0010%\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u00182\u0006\u0010$\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u000bH\u0016¢\u0006\u0004\b'\u0010\u0006J\u0017\u0010(\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b(\u0010\u0005R\"\u0010.\u001a\u00020\u001c8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b%\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020\u00070/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u00100R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u0007028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u00103R\u001a\u00109\u001a\u000605j\u0002`68\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R0\u0010@\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b\u0018\u00010:8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b(\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?RB\u0010G\u001a\"\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u000b\u0018\u00010A8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\t\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR6\u0010N\u001a\u0016\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b\u0018\u00010H8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MRN\u0010U\u001a.\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001c\u0018\u00010O8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b \u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR*\u0010]\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010V8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R0\u0010a\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b\u0018\u00010:8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b^\u0010;\u001a\u0004\b_\u0010=\"\u0004\b`\u0010?R0\u0010e\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b\u0018\u00010:8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bb\u0010;\u001a\u0004\bc\u0010=\"\u0004\bd\u0010?R7\u0010n\u001a\b\u0012\u0004\u0012\u00020g0f2\f\u0010h\u001a\b\u0012\u0004\u0012\u00020g0f8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\b7\u0010k\"\u0004\bl\u0010mR\u001a\u0010q\u001a\b\u0012\u0004\u0012\u00020\u00070\u00128@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bo\u0010pR\u001a\u0010s\u001a\b\u0012\u0004\u0012\u00020\u00070f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\br\u0010k¨\u0006u"}, d2 = {"Landroidx/compose/foundation/text/selection/b4;", "Landroidx/compose/foundation/text/selection/w3;", "", "initialIncrementId", "<init>", "(J)V", "()V", "Landroidx/compose/foundation/text/selection/t0;", "selectable", "h", "(Landroidx/compose/foundation/text/selection/t0;)Landroidx/compose/foundation/text/selection/t0;", "", "b", "(Landroidx/compose/foundation/text/selection/t0;)V", "e", "()J", "Landroidx/compose/ui/layout/j0;", "containerLayoutCoordinates", "", "K", "(Landroidx/compose/ui/layout/j0;)Ljava/util/List;", "selectableId", "a", "layoutCoordinates", "Lo0/g;", "startPosition", "Landroidx/compose/foundation/text/selection/c1;", "adjustment", "", "isInTouchMode", "i", "(Landroidx/compose/ui/layout/j0;JLandroidx/compose/foundation/text/selection/c1;Z)V", "j", "(JZ)V", "newPosition", "previousPosition", "isStartHandle", "c", "(Landroidx/compose/ui/layout/j0;JJZLandroidx/compose/foundation/text/selection/c1;Z)Z", "d", "g", "Z", "A", "()Z", "I", "(Z)V", "sorted", "", "Ljava/util/List;", "_selectables", "Landroidx/collection/h2;", "Landroidx/collection/h2;", "_selectableMap", "Ljava/util/concurrent/atomic/AtomicLong;", "Landroidx/compose/foundation/AtomicLong;", "f", "Ljava/util/concurrent/atomic/AtomicLong;", "incrementId", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "s", "()Lkotlin/jvm/functions/Function1;", "C", "(Lkotlin/jvm/functions/Function1;)V", "onPositionChangeCallback", "Lkotlin/Function4;", "Lkotlin/jvm/functions/Function4;", "x", "()Lkotlin/jvm/functions/Function4;", "H", "(Lkotlin/jvm/functions/Function4;)V", "onSelectionUpdateStartCallback", "Lkotlin/Function2;", "Lkotlin/jvm/functions/Function2;", "w", "()Lkotlin/jvm/functions/Function2;", "G", "(Lkotlin/jvm/functions/Function2;)V", "onSelectionUpdateSelectAll", "Lkotlin/Function6;", "Lkotlin/jvm/functions/Function6;", "u", "()Lkotlin/jvm/functions/Function6;", "E", "(Lkotlin/jvm/functions/Function6;)V", "onSelectionUpdateCallback", "Lkotlin/Function0;", "k", "Lkotlin/jvm/functions/Function0;", "v", "()Lkotlin/jvm/functions/Function0;", "F", "(Lkotlin/jvm/functions/Function0;)V", "onSelectionUpdateEndCallback", "l", "t", "D", "onSelectableChangeCallback", "m", "r", "B", "afterSelectableUnsubscribe", "Landroidx/collection/e1;", "Landroidx/compose/foundation/text/selection/w0;", "<set-?>", "n", "Landroidx/compose/runtime/e5;", "()Landroidx/collection/e1;", "J", "(Landroidx/collection/e1;)V", "subselections", "z", "()Ljava/util/List;", "selectables", "y", "selectableMap", "o", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSelectionRegistrarImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionRegistrarImpl.kt\nandroidx/compose/foundation/text/selection/SelectionRegistrarImpl\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 8 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,300:1\n85#2:301\n117#2,2:302\n97#3,4:304\n97#3,4:308\n65#4:312\n69#4:317\n65#4:326\n69#4:331\n65#4:340\n69#4:343\n60#5:313\n85#5:316\n70#5:318\n90#5:321\n53#5,3:323\n60#5:327\n85#5:330\n70#5:332\n90#5:335\n53#5,3:337\n60#5:341\n70#5:344\n23#6:314\n23#6:319\n23#6:328\n23#6:333\n23#6:342\n23#6:345\n54#7:315\n59#7:320\n54#7:329\n59#7:334\n30#8:322\n30#8:336\n*S KotlinDebug\n*F\n+ 1 SelectionRegistrarImpl.kt\nandroidx/compose/foundation/text/selection/SelectionRegistrarImpl\n*L\n102#1:301\n102#1:302,2\n105#1:304,4\n108#1:308,4\n154#1:312\n155#1:317\n167#1:326\n168#1:331\n195#1:340\n197#1:343\n154#1:313\n154#1:316\n155#1:318\n155#1:321\n153#1:323,3\n167#1:327\n167#1:330\n168#1:332\n168#1:335\n166#1:337,3\n195#1:341\n197#1:344\n154#1:314\n155#1:319\n167#1:328\n168#1:333\n195#1:342\n197#1:345\n154#1:315\n155#1:320\n167#1:329\n168#1:334\n153#1:322\n166#1:336\n*E\n"})
public final class b4 implements w3 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f15296p = 8;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f15298c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final List<t0> f15299d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.collection.h2<t0> f15300e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private AtomicLong f15301f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private Function1<? super Long, Unit> f15302g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private Function4<? super Boolean, ? super androidx.compose.ui.layout.j0, ? super o0.g, ? super c1, Unit> f15303h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private Function2<? super Boolean, ? super Long, Unit> f15304i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.m
    private Function6<? super Boolean, ? super androidx.compose.ui.layout.j0, ? super o0.g, ? super o0.g, ? super Boolean, ? super c1, Boolean> f15305j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.m
    private Function0<Unit> f15306k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.m
    private Function1<? super Long, Unit> f15307l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.m
    private Function1<? super Long, Unit> f15308m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f15309n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    public static final a f15295o = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.saveable.d0<b4, Long> f15297q = androidx.compose.runtime.saveable.g0.e(new x3(), new y3());

    /* JADX INFO: compiled from: SelectionRegistrarImpl.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/foundation/text/selection/b4$a;", "", "<init>", "()V", "Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/foundation/text/selection/b4;", "", "Saver", "Landroidx/compose/runtime/saveable/d0;", "a", "()Landroidx/compose/runtime/saveable/d0;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final androidx.compose.runtime.saveable.d0<b4, Long> a() {
            return b4.f15297q;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    private b4(long j10) {
        this.f15299d = new ArrayList();
        this.f15300e = androidx.collection.f1.j();
        this.f15301f = new AtomicLong(j10);
        this.f15309n = y8.g(androidx.collection.f1.c(), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int L(androidx.compose.ui.layout.j0 j0Var, t0 t0Var, t0 t0Var2) {
        long jW0;
        long jFloatToRawIntBits;
        long jFloatToRawIntBits2;
        long j10;
        androidx.compose.ui.layout.j0 j0VarO = t0Var.O();
        androidx.compose.ui.layout.j0 j0VarO2 = t0Var2.O();
        if (j0VarO != null) {
            o0.g.f114490b.getClass();
            jW0 = j0Var.w0(j0VarO, o0.g.f114491c);
            jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jW0 & 4294967295L)) + ((int) (j0VarO.b() & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jW0 >> 32)) + ((int) (j0VarO.b() >> 32)))) << 32);
        } else {
            g.a aVar = o0.g.f114490b;
            aVar.getClass();
            jW0 = o0.g.f114491c;
            aVar.getClass();
            jFloatToRawIntBits = o0.g.f114491c;
        }
        long j11 = jW0;
        long j12 = jFloatToRawIntBits;
        if (j0VarO2 != null) {
            o0.g.f114490b.getClass();
            long jW02 = j0Var.w0(j0VarO2, o0.g.f114491c);
            jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jW02 & 4294967295L)) + ((int) (j0VarO2.b() & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jW02 >> 32)) + ((int) (j0VarO2.b() >> 32)))) << 32);
            j10 = jW02;
        } else {
            g.a aVar2 = o0.g.f114490b;
            aVar2.getClass();
            long j13 = o0.g.f114491c;
            aVar2.getClass();
            jFloatToRawIntBits2 = o0.g.f114491c;
            j10 = j13;
        }
        long j14 = j10;
        return c4.a(j11, j12, j10, jFloatToRawIntBits2) ? ComparisonsKt.l(Float.valueOf(Float.intBitsToFloat((int) (j11 >> 32))), Float.valueOf(Float.intBitsToFloat((int) (j14 >> 32)))) : ComparisonsKt.l(Float.valueOf(Float.intBitsToFloat((int) (j11 & 4294967295L))), Float.valueOf(Float.intBitsToFloat((int) (j14 & 4294967295L))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int M(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    public static b4 m(long j10) {
        return new b4(j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Long o(androidx.compose.runtime.saveable.h0 h0Var, b4 b4Var) {
        return Long.valueOf(b4Var.f15301f.get());
    }

    private static final b4 p(long j10) {
        return new b4(j10);
    }

    public final boolean A() {
        return this.f15298c;
    }

    public final void B(@qd.m Function1<? super Long, Unit> function1) {
        this.f15308m = function1;
    }

    public final void C(@qd.m Function1<? super Long, Unit> function1) {
        this.f15302g = function1;
    }

    public final void D(@qd.m Function1<? super Long, Unit> function1) {
        this.f15307l = function1;
    }

    public final void E(@qd.m Function6<? super Boolean, ? super androidx.compose.ui.layout.j0, ? super o0.g, ? super o0.g, ? super Boolean, ? super c1, Boolean> function6) {
        this.f15305j = function6;
    }

    public final void F(@qd.m Function0<Unit> function0) {
        this.f15306k = function0;
    }

    public final void G(@qd.m Function2<? super Boolean, ? super Long, Unit> function2) {
        this.f15304i = function2;
    }

    public final void H(@qd.m Function4<? super Boolean, ? super androidx.compose.ui.layout.j0, ? super o0.g, ? super c1, Unit> function4) {
        this.f15303h = function4;
    }

    public final void I(boolean z10) {
        this.f15298c = z10;
    }

    public void J(@qd.l androidx.collection.e1<w0> e1Var) {
        this.f15309n.setValue(e1Var);
    }

    @qd.l
    public final List<t0> K(@qd.l final androidx.compose.ui.layout.j0 j0Var) {
        if (!this.f15298c) {
            List<t0> list = this.f15299d;
            final Function2 function2 = new Function2() { // from class: androidx.compose.foundation.text.selection.z3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Integer.valueOf(b4.L(j0Var, (t0) obj, (t0) obj2));
                }
            };
            CollectionsKt.r0(list, new Comparator() { // from class: androidx.compose.foundation.text.selection.a4
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return b4.M(function2, obj, obj2);
                }
            });
            this.f15298c = true;
        }
        return this.f15299d;
    }

    @Override // androidx.compose.foundation.text.selection.w3
    public void a(long j10) {
        this.f15298c = false;
        Function1<? super Long, Unit> function1 = this.f15302g;
        if (function1 != null) {
            function1.invoke(Long.valueOf(j10));
        }
    }

    @Override // androidx.compose.foundation.text.selection.w3
    public void b(@qd.l t0 t0Var) {
        if (this.f15300e.e(t0Var.k())) {
            this.f15299d.remove(t0Var);
            this.f15300e.e0(t0Var.k());
            Function1<? super Long, Unit> function1 = this.f15308m;
            if (function1 != null) {
                function1.invoke(Long.valueOf(t0Var.k()));
            }
        }
    }

    @Override // androidx.compose.foundation.text.selection.w3
    public boolean c(@qd.l androidx.compose.ui.layout.j0 j0Var, long j10, long j11, boolean z10, @qd.l c1 c1Var, boolean z11) {
        Function6<? super Boolean, ? super androidx.compose.ui.layout.j0, ? super o0.g, ? super o0.g, ? super Boolean, ? super c1, Boolean> function6 = this.f15305j;
        if (function6 != null) {
            return function6.K(Boolean.valueOf(z11), j0Var, o0.g.d(j10), o0.g.d(j11), Boolean.valueOf(z10), c1Var).booleanValue();
        }
        return true;
    }

    @Override // androidx.compose.foundation.text.selection.w3
    public void d() {
        Function0<Unit> function0 = this.f15306k;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // androidx.compose.foundation.text.selection.w3
    public long e() {
        long andIncrement = this.f15301f.getAndIncrement();
        while (andIncrement == 0) {
            andIncrement = this.f15301f.getAndIncrement();
        }
        return andIncrement;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.foundation.text.selection.w3
    @qd.l
    public androidx.collection.e1<w0> f() {
        return (androidx.collection.e1) this.f15309n.getValue();
    }

    @Override // androidx.compose.foundation.text.selection.w3
    public void g(long j10) {
        Function1<? super Long, Unit> function1 = this.f15307l;
        if (function1 != null) {
            function1.invoke(Long.valueOf(j10));
        }
    }

    @Override // androidx.compose.foundation.text.selection.w3
    @qd.l
    public t0 h(@qd.l t0 t0Var) {
        if (t0Var.k() == 0) {
            androidx.compose.foundation.internal.g.g("The selectable contains an invalid id: " + t0Var.k());
        }
        if (this.f15300e.e(t0Var.k())) {
            androidx.compose.foundation.internal.g.g("Another selectable with the id: " + t0Var + ".selectableId has already subscribed.");
        }
        this.f15300e.j0(t0Var.k(), t0Var);
        this.f15299d.add(t0Var);
        this.f15298c = false;
        return t0Var;
    }

    @Override // androidx.compose.foundation.text.selection.w3
    public void i(@qd.l androidx.compose.ui.layout.j0 j0Var, long j10, @qd.l c1 c1Var, boolean z10) {
        Function4<? super Boolean, ? super androidx.compose.ui.layout.j0, ? super o0.g, ? super c1, Unit> function4 = this.f15303h;
        if (function4 != null) {
            function4.H(Boolean.valueOf(z10), j0Var, o0.g.d(j10), c1Var);
        }
    }

    @Override // androidx.compose.foundation.text.selection.w3
    public void j(long j10, boolean z10) {
        Function2<? super Boolean, ? super Long, Unit> function2 = this.f15304i;
        if (function2 != null) {
            function2.invoke(Boolean.valueOf(z10), Long.valueOf(j10));
        }
    }

    @qd.m
    public final Function1<Long, Unit> r() {
        return this.f15308m;
    }

    @qd.m
    public final Function1<Long, Unit> s() {
        return this.f15302g;
    }

    @qd.m
    public final Function1<Long, Unit> t() {
        return this.f15307l;
    }

    @qd.m
    public final Function6<Boolean, androidx.compose.ui.layout.j0, o0.g, o0.g, Boolean, c1, Boolean> u() {
        return this.f15305j;
    }

    @qd.m
    public final Function0<Unit> v() {
        return this.f15306k;
    }

    @qd.m
    public final Function2<Boolean, Long, Unit> w() {
        return this.f15304i;
    }

    @qd.m
    public final Function4<Boolean, androidx.compose.ui.layout.j0, o0.g, c1, Unit> x() {
        return this.f15303h;
    }

    @qd.l
    public final androidx.collection.e1<t0> y() {
        return this.f15300e;
    }

    @qd.l
    public final List<t0> z() {
        return this.f15299d;
    }

    public b4() {
        this(1L);
    }
}
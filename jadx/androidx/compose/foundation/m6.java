package androidx.compose.foundation;

import androidx.compose.runtime.a9;
import androidx.compose.runtime.b8;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.snapshots.m;
import androidx.compose.runtime.t8;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Scroll.kt */
/* JADX INFO: loaded from: classes.dex */
@a9
@Metadata(d1 = {"\u0000q\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004*\u00016\b\u0007\u0018\u0000 K2\u00020\u0001:\u0001\u001dB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JA\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062'\u0010\u000e\u001a#\b\u0001\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\b¢\u0006\u0002\b\rH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J(\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00022\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00110\u0016H\u0086@¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u001a\u0010\u001bR+\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u00028G@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\u0005R+\u0010$\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u00028F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\u001e\u001a\u0004\b\"\u0010 \"\u0004\b#\u0010\u0005R+\u0010'\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u00028@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u001e\u001a\u0004\b%\u0010 \"\u0004\b&\u0010\u0005R\u001a\u0010-\u001a\u00020(8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0016\u00100\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010\u001eR\u0016\u00102\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010\"R\u0014\u00105\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00109\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u001b\u0010>\u001a\u00020:8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b3\u0010=R\u001b\u0010A\u001a\u00020:8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b?\u0010<\u001a\u0004\b@\u0010=R$\u0010E\u001a\u00020\u00022\u0006\u0010B\u001a\u00020\u00028F@@X\u0086\u000e¢\u0006\f\u001a\u0004\bC\u0010 \"\u0004\bD\u0010\u0005R\u0011\u0010I\u001a\u00020F8F¢\u0006\u0006\u001a\u0004\bG\u0010HR\u0014\u0010J\u001a\u00020:8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010=R\u0014\u0010L\u001a\u00020:8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bK\u0010=R\u0014\u0010M\u001a\u00020:8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b7\u0010=R\u0016\u0010Q\u001a\u0004\u0018\u00010N8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bO\u0010P¨\u0006R"}, d2 = {"Landroidx/compose/foundation/m6;", "Landroidx/compose/foundation/gestures/b5;", "", "initial", "<init>", "(I)V", "Landroidx/compose/foundation/z4;", "scrollPriority", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/d4;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "c", "(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "delta", "b", "(F)F", "value", "Landroidx/compose/animation/core/n;", "animationSpec", "w", "(ILandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "G", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<set-?>", "a", "Landroidx/compose/runtime/c5;", "E", "()I", "K", "F", "L", "viewportSize", "A", "I", "contentSize", "Landroidx/compose/foundation/interaction/j;", "d", "Landroidx/compose/foundation/interaction/j;", "C", "()Landroidx/compose/foundation/interaction/j;", "internalInteractionSource", "Landroidx/compose/runtime/c5;", "e", "_maxValueState", "f", "accumulator", "g", "Landroidx/compose/foundation/gestures/b5;", "scrollableState", "androidx/compose/foundation/m6$b", "h", "Landroidx/compose/foundation/m6$b;", "_scrollIndicatorState", "", "i", "Landroidx/compose/runtime/d9;", "()Z", "canScrollForward", "j", "l", "canScrollBackward", "newMax", "D", "J", "maxValue", "Landroidx/compose/foundation/interaction/h;", "B", "()Landroidx/compose/foundation/interaction/h;", "interactionSource", "isScrollInProgress", "k", "lastScrolledForward", "lastScrolledBackward", "Landroidx/compose/foundation/z5;", "n", "()Landroidx/compose/foundation/z5;", "scrollIndicatorState", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScroll.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scroll.kt\nandroidx/compose/foundation/ScrollState\n+ 2 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 3 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,521:1\n78#2:522\n111#2,2:523\n78#2:532\n111#2,2:533\n78#2:535\n111#2,2:536\n614#3,7:525\n85#4:538\n85#4:539\n27#5:540\n*S KotlinDebug\n*F\n+ 1 Scroll.kt\nandroidx/compose/foundation/ScrollState\n*L\n93#1:522\n93#1:523,2\n112#1:532\n112#1:533,2\n127#1:535\n127#1:536,2\n101#1:525,7\n174#1:538\n176#1:539\n144#1:540\n*E\n"})
public final class m6 implements androidx.compose.foundation.gestures.b5 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f12221l = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.c5 f12223a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f12228f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    public static final a f12220k = new a();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.saveable.d0<m6, ?> f12222m = androidx.compose.runtime.saveable.g0.e(new k6(), new l6());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.c5 f12224b = b8.b(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.c5 f12225c = b8.b(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.interaction.j f12226d = androidx.compose.foundation.interaction.i.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private androidx.compose.runtime.c5 f12227e = b8.b(Integer.MAX_VALUE);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.gestures.b5 f12229g = androidx.compose.foundation.gestures.d5.b(new Function1() { // from class: androidx.compose.foundation.h6
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return Float.valueOf(m6.H(this.f9551a, ((Float) obj).floatValue()));
        }
    });

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final b f12230h = new b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final d9 f12231i = t8.e(new Function0() { // from class: androidx.compose.foundation.i6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(m6.z(this.f9583a));
        }
    });

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final d9 f12232j = t8.e(new Function0() { // from class: androidx.compose.foundation.j6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(m6.y(this.f9681a));
        }
    });

    /* JADX INFO: compiled from: Scroll.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\u0006\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/foundation/m6$a;", "", "<init>", "()V", "Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/foundation/m6;", "Saver", "Landroidx/compose/runtime/saveable/d0;", "a", "()Landroidx/compose/runtime/saveable/d0;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final androidx.compose.runtime.saveable.d0<m6, ?> a() {
            return m6.f12222m;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: Scroll.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0004¨\u0006\n"}, d2 = {"androidx/compose/foundation/m6$b", "Landroidx/compose/foundation/z5;", "", "b", "()I", "scrollOffset", "d", "contentSize", "c", "viewportSize", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements z5 {
        b() {
        }

        @Override // androidx.compose.foundation.z5
        public int b() {
            return m6.this.E();
        }

        @Override // androidx.compose.foundation.z5
        public int c() {
            return m6.this.F();
        }

        @Override // androidx.compose.foundation.z5
        public int d() {
            return m6.this.A();
        }
    }

    public m6(int i10) {
        this.f12223a = b8.b(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float H(m6 m6Var, float f10) {
        float fH = m6Var.f12223a.h() + f10 + m6Var.f12228f;
        float fH2 = RangesKt.H(fH, 0.0f, m6Var.f12227e.h());
        boolean z10 = fH == fH2;
        float fH3 = fH2 - m6Var.f12223a.h();
        int iRound = Math.round(fH3);
        m6Var.K(m6Var.f12223a.h() + iRound);
        m6Var.f12228f = fH3 - iRound;
        return !z10 ? fH3 : f10;
    }

    private final void K(int i10) {
        this.f12223a.o(i10);
    }

    public static m6 r(int i10) {
        return new m6(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer t(androidx.compose.runtime.saveable.h0 h0Var, m6 m6Var) {
        return Integer.valueOf(m6Var.f12223a.h());
    }

    private static final m6 u(int i10) {
        return new m6(i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object x(m6 m6Var, int i10, androidx.compose.animation.core.n nVar, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            nVar = new androidx.compose.animation.core.s2(0.0f, 0.0f, null, 7, null);
        }
        return m6Var.w(i10, nVar, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean y(m6 m6Var) {
        return m6Var.f12223a.h() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean z(m6 m6Var) {
        return m6Var.f12223a.h() < m6Var.f12227e.h();
    }

    public final int A() {
        return this.f12225c.h();
    }

    @qd.l
    public final androidx.compose.foundation.interaction.h B() {
        return this.f12226d;
    }

    @qd.l
    public final androidx.compose.foundation.interaction.j C() {
        return this.f12226d;
    }

    public final int D() {
        return this.f12227e.h();
    }

    @d0.b
    public final int E() {
        return this.f12223a.h();
    }

    public final int F() {
        return this.f12224b.h();
    }

    @qd.m
    public final Object G(int i10, @qd.l Continuation<? super Float> continuation) {
        return androidx.compose.foundation.gestures.z3.e(this, i10 - this.f12223a.h(), continuation);
    }

    public final void I(int i10) {
        this.f12225c.o(i10);
    }

    public final void J(int i10) {
        this.f12227e.o(i10);
        m.a aVar = androidx.compose.runtime.snapshots.m.f31262e;
        androidx.compose.runtime.snapshots.m mVarG = aVar.g();
        Function1<Object, Unit> function1L = mVarG != null ? mVarG.l() : null;
        androidx.compose.runtime.snapshots.m mVarM = aVar.m(mVarG);
        try {
            if (this.f12223a.h() > i10) {
                K(i10);
            }
            Unit unit = Unit.f107790a;
            aVar.z(mVarG, mVarM, function1L);
        } catch (Throwable th) {
            aVar.z(mVarG, mVarM, function1L);
            throw th;
        }
    }

    public final void L(int i10) {
        this.f12224b.o(i10);
    }

    @Override // androidx.compose.foundation.gestures.b5
    public boolean a() {
        return this.f12229g.a();
    }

    @Override // androidx.compose.foundation.gestures.b5
    public float b(float f10) {
        return this.f12229g.b(f10);
    }

    @Override // androidx.compose.foundation.gestures.b5
    @qd.m
    public Object c(@qd.l z4 z4Var, @qd.l Function2<? super androidx.compose.foundation.gestures.d4, ? super Continuation<? super Unit>, ? extends Object> function2, @qd.l Continuation<? super Unit> continuation) {
        Object objC = this.f12229g.c(z4Var, function2, continuation);
        return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : Unit.f107790a;
    }

    @Override // androidx.compose.foundation.gestures.b5
    public boolean g() {
        return ((Boolean) this.f12231i.getValue()).booleanValue();
    }

    @Override // androidx.compose.foundation.gestures.b5
    public boolean h() {
        return this.f12229g.h();
    }

    @Override // androidx.compose.foundation.gestures.b5
    public boolean k() {
        return this.f12229g.k();
    }

    @Override // androidx.compose.foundation.gestures.b5
    public boolean l() {
        return ((Boolean) this.f12232j.getValue()).booleanValue();
    }

    @Override // androidx.compose.foundation.gestures.b5
    @qd.m
    public z5 n() {
        return this.f12230h;
    }

    @qd.m
    public final Object w(int i10, @qd.l androidx.compose.animation.core.n<Float> nVar, @qd.l Continuation<? super Unit> continuation) {
        Object objA = androidx.compose.foundation.gestures.z3.a(this, i10 - this.f12223a.h(), nVar, continuation);
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : Unit.f107790a;
    }
}
package androidx.compose.ui.node;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: OwnerSnapshotObserver.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0001\u0018\u00002\u00020\u0001B0\u0012'\u0010\b\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\t\u0010\nJ(\u0010\u000e\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u000e\b\b\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0080\b¢\u0006\u0004\b\u000e\u0010\u000fJ(\u0010\u0010\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u000e\b\b\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0080\b¢\u0006\u0004\b\u0010\u0010\u000fJ(\u0010\u0011\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u000e\b\b\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0080\b¢\u0006\u0004\b\u0011\u0010\u000fJ(\u0010\u0012\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u000e\b\b\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0080\b¢\u0006\u0004\b\u0012\u0010\u000fJ(\u0010\u0013\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u000e\b\b\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0080\b¢\u0006\u0004\b\u0013\u0010\u000fJ(\u0010\u0014\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u000e\b\b\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0080\b¢\u0006\u0004\b\u0014\u0010\u000fJ(\u0010\u0015\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u000e\b\b\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0080\b¢\u0006\u0004\b\u0015\u0010\u000fJH\u0010\u001a\u001a\u00020\u0004\"\b\b\u0000\u0010\u0017*\u00020\u00162\u0006\u0010\u0018\u001a\u00028\u00002\u0014\b\b\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u00022\u000e\b\b\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0080\b¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0004H\u0000¢\u0006\u0004\b \u0010\u001dJ\u000f\u0010!\u001a\u00020\u0004H\u0000¢\u0006\u0004\b!\u0010\u001dR\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R \u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R \u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010'R \u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010'R \u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010'R \u00100\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010'R \u00102\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010'R \u00104\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010'¨\u00065"}, d2 = {"Landroidx/compose/ui/node/b2;", "", "Lkotlin/Function1;", "Lkotlin/Function0;", "", "Lkotlin/ParameterName;", "name", "callback", "onChangedExecutor", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/node/l0;", "node", "block", "m", "(Landroidx/compose/ui/node/l0;Lkotlin/jvm/functions/Function0;)V", "n", "k", "l", "o", "p", "r", "Landroidx/compose/ui/node/a2;", "T", "target", "onChanged", "q", "(Landroidx/compose/ui/node/a2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "j", "()V", "i", "(Ljava/lang/Object;)V", "s", "t", "Landroidx/compose/runtime/snapshots/q0;", "a", "Landroidx/compose/runtime/snapshots/q0;", "observer", "b", "Lkotlin/jvm/functions/Function1;", "onCommitAffectingLookaheadMeasure", "c", "onCommitAffectingMeasure", "d", "onCommitAffectingSemantics", "e", "onCommitAffectingLayout", "f", "onCommitAffectingLayoutModifier", "g", "onCommitAffectingLayoutModifierInLookahead", "h", "onCommitAffectingLookahead", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nOwnerSnapshotObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OwnerSnapshotObserver.kt\nandroidx/compose/ui/node/OwnerSnapshotObserver\n*L\n1#1,158:1\n138#1,2:159\n138#1,2:161\n138#1,2:163\n138#1,2:165\n138#1,2:167\n138#1,2:169\n138#1,2:171\n*S KotlinDebug\n*F\n+ 1 OwnerSnapshotObserver.kt\nandroidx/compose/ui/node/OwnerSnapshotObserver\n*L\n78#1:159,2\n87#1:161,2\n96#1:163,2\n105#1:165,2\n111#1:167,2\n120#1:169,2\n125#1:171,2\n*E\n"})
public final class b2 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f34525i = androidx.compose.runtime.snapshots.q0.f31280l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.snapshots.q0 f34526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function1<l0, Unit> f34527b = f.f34539b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Function1<l0, Unit> f34528c = g.f34540b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Function1<l0, Unit> f34529d = h.f34541b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final Function1<l0, Unit> f34530e = b.f34535b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final Function1<l0, Unit> f34531f = c.f34536b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final Function1<l0, Unit> f34532g = d.f34537b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final Function1<l0, Unit> f34533h = e.f34538b;

    /* JADX INFO: compiled from: OwnerSnapshotObserver.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "d", "(Ljava/lang/Object;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function1<Object, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f34534b = new a(1);

        a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            Intrinsics.n(obj, "null cannot be cast to non-null type androidx.compose.ui.node.OwnerScope");
            return Boolean.valueOf(!((a2) obj).E3());
        }
    }

    /* JADX INFO: compiled from: OwnerSnapshotObserver.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/node/l0;", "layoutNode", "", "d", "(Landroidx/compose/ui/node/l0;)V"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function1<l0, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f34535b = new b(1);

        b() {
            super(1);
        }

        public final void d(l0 l0Var) {
            if (l0Var.z()) {
                l0.X1(l0Var, false, 1, null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(l0 l0Var) {
            d(l0Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: OwnerSnapshotObserver.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/node/l0;", "layoutNode", "", "d", "(Landroidx/compose/ui/node/l0;)V"}, k = 3, mv = {2, 1, 0})
    static final class c extends Lambda implements Function1<l0, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f34536b = new c(1);

        c() {
            super(1);
        }

        public final void d(l0 l0Var) {
            if (l0Var.z()) {
                l0.X1(l0Var, false, 1, null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(l0 l0Var) {
            d(l0Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: OwnerSnapshotObserver.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/node/l0;", "layoutNode", "", "d", "(Landroidx/compose/ui/node/l0;)V"}, k = 3, mv = {2, 1, 0})
    static final class d extends Lambda implements Function1<l0, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f34537b = new d(1);

        d() {
            super(1);
        }

        public final void d(l0 l0Var) {
            if (l0Var.z()) {
                l0.T1(l0Var, false, 1, null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(l0 l0Var) {
            d(l0Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: OwnerSnapshotObserver.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/node/l0;", "layoutNode", "", "d", "(Landroidx/compose/ui/node/l0;)V"}, k = 3, mv = {2, 1, 0})
    static final class e extends Lambda implements Function1<l0, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final e f34538b = new e(1);

        e() {
            super(1);
        }

        public final void d(l0 l0Var) {
            if (l0Var.z()) {
                l0.T1(l0Var, false, 1, null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(l0 l0Var) {
            d(l0Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: OwnerSnapshotObserver.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/node/l0;", "layoutNode", "", "d", "(Landroidx/compose/ui/node/l0;)V"}, k = 3, mv = {2, 1, 0})
    static final class f extends Lambda implements Function1<l0, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final f f34539b = new f(1);

        f() {
            super(1);
        }

        public final void d(l0 l0Var) {
            if (l0Var.z()) {
                l0.V1(l0Var, false, false, false, 7, null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(l0 l0Var) {
            d(l0Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: OwnerSnapshotObserver.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/node/l0;", "layoutNode", "", "d", "(Landroidx/compose/ui/node/l0;)V"}, k = 3, mv = {2, 1, 0})
    static final class g extends Lambda implements Function1<l0, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final g f34540b = new g(1);

        g() {
            super(1);
        }

        public final void d(l0 l0Var) {
            if (l0Var.z()) {
                l0.Z1(l0Var, false, false, false, 7, null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(l0 l0Var) {
            d(l0Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: OwnerSnapshotObserver.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/node/l0;", "layoutNode", "", "d", "(Landroidx/compose/ui/node/l0;)V"}, k = 3, mv = {2, 1, 0})
    static final class h extends Lambda implements Function1<l0, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final h f34541b = new h(1);

        h() {
            super(1);
        }

        public final void d(l0 l0Var) throws Throwable {
            if (l0Var.z()) {
                l0Var.i1();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(l0 l0Var) throws Throwable {
            d(l0Var);
            return Unit.f107790a;
        }
    }

    public b2(@qd.l Function1<? super Function0<Unit>, Unit> function1) {
        this.f34526a = new androidx.compose.runtime.snapshots.q0(function1);
    }

    public final void i(@qd.l Object obj) {
        this.f34526a.g(obj);
    }

    public final void j() {
        this.f34526a.h(a.f34534b);
    }

    public final void k(@qd.l l0 l0Var, @qd.l Function0<Unit> function0) throws Throwable {
        this.f34526a.m(l0Var, this.f34531f, function0);
    }

    public final void l(@qd.l l0 l0Var, @qd.l Function0<Unit> function0) throws Throwable {
        this.f34526a.m(l0Var, this.f34532g, function0);
    }

    public final void m(@qd.l l0 l0Var, @qd.l Function0<Unit> function0) throws Throwable {
        this.f34526a.m(l0Var, this.f34530e, function0);
    }

    public final void n(@qd.l l0 l0Var, @qd.l Function0<Unit> function0) throws Throwable {
        this.f34526a.m(l0Var, this.f34533h, function0);
    }

    public final void o(@qd.l l0 l0Var, @qd.l Function0<Unit> function0) throws Throwable {
        this.f34526a.m(l0Var, this.f34528c, function0);
    }

    public final void p(@qd.l l0 l0Var, @qd.l Function0<Unit> function0) throws Throwable {
        this.f34526a.m(l0Var, this.f34527b, function0);
    }

    public final <T extends a2> void q(@qd.l T t10, @qd.l Function1<? super T, Unit> function1, @qd.l Function0<Unit> function0) throws Throwable {
        this.f34526a.m(t10, function1, function0);
    }

    public final void r(@qd.l l0 l0Var, @qd.l Function0<Unit> function0) throws Throwable {
        this.f34526a.m(l0Var, this.f34529d, function0);
    }

    public final void s() {
        this.f34526a.t();
    }

    public final void t() {
        this.f34526a.u();
        this.f34526a.f();
    }
}
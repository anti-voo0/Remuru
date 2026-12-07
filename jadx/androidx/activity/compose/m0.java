package androidx.activity.compose;

import androidx.activity.x0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ReportDrawn.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\t\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0001H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R&\u0010\u0019\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0004\u0012\u00020\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Landroidx/activity/compose/m0;", "Lkotlin/Function0;", "", "Landroidx/activity/x0;", "fullyDrawnReporter", "", "predicate", "<init>", "(Landroidx/activity/x0;Lkotlin/jvm/functions/Function0;)V", "j", "(Lkotlin/jvm/functions/Function0;)V", "i", "()V", "n", "a", "Landroidx/activity/x0;", "b", "Lkotlin/jvm/functions/Function0;", "Landroidx/compose/runtime/snapshots/q0;", "c", "Landroidx/compose/runtime/snapshots/q0;", "snapshotStateObserver", "Lkotlin/Function1;", "d", "Lkotlin/jvm/functions/Function1;", "checkReporter", "activity-compose"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nReportDrawn.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReportDrawn.kt\nandroidx/activity/compose/ReportDrawnComposition\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,153:1\n1#2:154\n*E\n"})
final class m0 implements Function0<Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final x0 f1311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function0<Boolean> f1312b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.snapshots.q0 f1313c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Function1<Function0<Boolean>, Unit> f1314d;

    /* JADX INFO: compiled from: ReportDrawn.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class a extends FunctionReferenceImpl implements Function1<Function0<? extends Boolean>, Unit> {
        a(Object obj) {
            super(1, obj, m0.class, "observeReporter", "observeReporter(Lkotlin/jvm/functions/Function0;)V", 0);
        }

        public final void i(Function0<Boolean> function0) throws Throwable {
            ((m0) this.receiver).j(function0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Function0<? extends Boolean> function0) throws Throwable {
            i(function0);
            return Unit.f107790a;
        }
    }

    public m0(@qd.l x0 x0Var, @qd.l Function0<Boolean> function0) throws Throwable {
        this.f1311a = x0Var;
        this.f1312b = function0;
        androidx.compose.runtime.snapshots.q0 q0Var = new androidx.compose.runtime.snapshots.q0(new k0());
        q0Var.t();
        this.f1313c = q0Var;
        this.f1314d = new a(this);
        x0Var.b(this);
        if (x0Var.e()) {
            return;
        }
        x0Var.c();
        j(function0);
    }

    public static Unit d(Function0 function0) {
        function0.invoke();
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j(final Function0<Boolean> function0) throws Throwable {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        this.f1313c.m(function0, this.f1314d, new Function0() { // from class: androidx.activity.compose.l0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return m0.l(booleanRef, function0);
            }
        });
        if (booleanRef.f108329a) {
            n();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(Ref.BooleanRef booleanRef, Function0 function0) {
        booleanRef.f108329a = ((Boolean) function0.invoke()).booleanValue();
        return Unit.f107790a;
    }

    private static final Unit o(Function0 function0) {
        function0.invoke();
        return Unit.f107790a;
    }

    public void i() {
        this.f1313c.f();
        this.f1313c.u();
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        i();
        return Unit.f107790a;
    }

    public final void n() {
        this.f1313c.g(this.f1312b);
        if (!this.f1311a.e()) {
            this.f1311a.h();
        }
        i();
    }
}
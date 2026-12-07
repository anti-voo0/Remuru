package androidx.constraintlayout.compose;

import android.os.Handler;
import android.os.Looper;
import androidx.compose.runtime.f7;
import androidx.constraintlayout.core.parser.CLParsingException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ConstraintLayout.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0010\u001a\u00020\u000f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\r\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\"\u0010'\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R \u0010*\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010)R\u001c\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010,0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u00060"}, d2 = {"Landroidx/constraintlayout/compose/b0;", "Landroidx/constraintlayout/compose/a0;", "Landroidx/compose/runtime/f7;", "Landroidx/constraintlayout/compose/w;", "scope", "<init>", "(Landroidx/constraintlayout/compose/w;)V", "Landroidx/constraintlayout/compose/x2;", "state", "", "Landroidx/compose/ui/layout/e1;", "measurables", "", "a", "(Landroidx/constraintlayout/compose/x2;Ljava/util/List;)V", "", "m", "(Ljava/util/List;)Z", "j", "()V", "w", "q", "Landroidx/constraintlayout/compose/w;", "h", "()Landroidx/constraintlayout/compose/w;", "Landroid/os/Handler;", "b", "Landroid/os/Handler;", "handler", "Landroidx/compose/runtime/snapshots/q0;", "c", "Landroidx/compose/runtime/snapshots/q0;", "observer", "d", "Z", "e", "()Z", "i", "(Z)V", "knownDirty", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "onCommitAffectingConstrainLambdas", "", "Landroidx/constraintlayout/compose/v;", "f", "Ljava/util/List;", "previousDatas", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@PublishedApi
@SourceDebugExtension({"SMAP\nConstraintLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConstraintLayout.kt\nandroidx/constraintlayout/compose/ConstraintSetForInlineDsl\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,2303:1\n69#2,6:2304\n*S KotlinDebug\n*F\n+ 1 ConstraintLayout.kt\nandroidx/constraintlayout/compose/ConstraintSetForInlineDsl\n*L\n544#1:2304,6\n*E\n"})
public final class b0 implements a0, f7 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f37622g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final w f37623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private Handler f37624b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.snapshots.q0 f37625c = new androidx.compose.runtime.snapshots.q0(new b());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f37626d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final Function1<Unit, Unit> f37627e = new c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final List<v> f37628f = new ArrayList();

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {1, 8, 0})
    @SourceDebugExtension({"SMAP\nConstraintLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConstraintLayout.kt\nandroidx/constraintlayout/compose/ConstraintSetForInlineDsl$applyTo$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2303:1\n33#2,4:2304\n38#2:2309\n1#3:2308\n*S KotlinDebug\n*F\n+ 1 ConstraintLayout.kt\nandroidx/constraintlayout/compose/ConstraintSetForInlineDsl$applyTo$1\n*L\n521#1:2304,4\n521#1:2309\n*E\n"})
    static final class a extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List<androidx.compose.ui.layout.e1> f37629b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b0 f37630c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ x2 f37631d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(List<? extends androidx.compose.ui.layout.e1> list, b0 b0Var, x2 x2Var) {
            super(0);
            this.f37629b = list;
            this.f37630c = b0Var;
            this.f37631d = x2Var;
        }

        public final void d() throws CLParsingException {
            List<androidx.compose.ui.layout.e1> list = this.f37629b;
            b0 b0Var = this.f37630c;
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                Object objI = list.get(i10).i();
                v vVar = objI instanceof v ? (v) objI : null;
                if (vVar != null) {
                    q qVarB = vVar.b();
                    vVar.a().invoke(new p(qVarB.c(), b0Var.h().b(qVarB)));
                }
                b0Var.f37628f.add(vVar);
            }
            this.f37630c.h().a(this.f37631d);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() throws CLParsingException {
            d();
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/Function0;", "", "it", "e", "(Lkotlin/jvm/functions/Function0;)V"}, k = 3, mv = {1, 8, 0})
    @SourceDebugExtension({"SMAP\nConstraintLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConstraintLayout.kt\nandroidx/constraintlayout/compose/ConstraintSetForInlineDsl$observer$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2303:1\n1#2:2304\n*E\n"})
    static final class b extends Lambda implements Function1<Function0<? extends Unit>, Unit> {
        b() {
            super(1);
        }

        public static void d(Function0 function0) {
            function0.invoke();
        }

        private static final void h(Function0 function0) {
            function0.invoke();
        }

        public final void e(final Function0<Unit> function0) {
            if (Intrinsics.g(Looper.myLooper(), Looper.getMainLooper())) {
                function0.invoke();
                return;
            }
            Handler handler = b0.this.f37624b;
            if (handler == null) {
                handler = new Handler(Looper.getMainLooper());
                b0.this.f37624b = handler;
            }
            handler.post(new Runnable() { // from class: androidx.constraintlayout.compose.c0
                @Override // java.lang.Runnable
                public final void run() {
                    function0.invoke();
                }
            });
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Function0<? extends Unit> function0) {
            e(function0);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "<anonymous parameter 0>", "d", "(Lkotlin/Unit;)V"}, k = 3, mv = {1, 8, 0})
    static final class c extends Lambda implements Function1<Unit, Unit> {
        c() {
            super(1);
        }

        public final void d(Unit unit) {
            b0.this.i(true);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Unit unit) {
            d(unit);
            return Unit.f107790a;
        }
    }

    public b0(@qd.l w wVar) {
        this.f37623a = wVar;
    }

    @Override // androidx.constraintlayout.compose.a0
    public void a(@qd.l x2 x2Var, @qd.l List<? extends androidx.compose.ui.layout.e1> list) {
        this.f37628f.clear();
        this.f37625c.m(Unit.f107790a, this.f37627e, new a(list, this, x2Var));
        this.f37626d = false;
    }

    public final boolean e() {
        return this.f37626d;
    }

    @qd.l
    public final w h() {
        return this.f37623a;
    }

    public final void i(boolean z10) {
        this.f37626d = z10;
    }

    @Override // androidx.compose.runtime.f7
    public void j() {
        this.f37625c.t();
    }

    @Override // androidx.constraintlayout.compose.a0
    public boolean m(@qd.l List<? extends androidx.compose.ui.layout.e1> list) {
        if (this.f37626d || list.size() != this.f37628f.size()) {
            return true;
        }
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object objI = list.get(i10).i();
            if (!Intrinsics.g(objI instanceof v ? (v) objI : null, this.f37628f.get(i10))) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.compose.runtime.f7
    public void q() {
    }

    @Override // androidx.compose.runtime.f7
    public void w() {
        this.f37625c.u();
        this.f37625c.f();
    }
}
package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.gestures.u3;
import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyLayoutSemantics.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B5\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J;\u0010\u0012\u001a\u00020\u000f2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u000eJ\u0013\u0010\u0014\u001a\u00020\u000f*\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\f\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R \u0010(\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R$\u0010*\u001a\u0010\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\n\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010'R\u0014\u0010-\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0014\u00101\u001a\u00020.8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R\u0014\u00103\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u0010,¨\u00064"}, d2 = {"Landroidx/compose/foundation/lazy/layout/j2;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/node/k2;", "Lkotlin/Function0;", "Landroidx/compose/foundation/lazy/layout/t0;", "itemProviderLambda", "Landroidx/compose/foundation/lazy/layout/b2;", "state", "Landroidx/compose/foundation/gestures/u3;", "orientation", "", "userScrollEnabled", "reverseScrolling", "<init>", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/lazy/layout/b2;Landroidx/compose/foundation/gestures/u3;ZZ)V", "", "rc", "()V", "qc", "Landroidx/compose/ui/semantics/k0;", "w0", "(Landroidx/compose/ui/semantics/k0;)V", "p", "Lkotlin/jvm/functions/Function0;", "q", "Landroidx/compose/foundation/lazy/layout/b2;", "r", "Landroidx/compose/foundation/gestures/u3;", "s", "Z", "t", "Landroidx/compose/ui/semantics/p;", "u", "Landroidx/compose/ui/semantics/p;", "scrollAxisRange", "Lkotlin/Function1;", "", "", "v", "Lkotlin/jvm/functions/Function1;", "indexForKeyMapping", "w", "scrollToIndexAction", "pc", "()Z", "isVertical", "Landroidx/compose/ui/semantics/d;", "nc", "()Landroidx/compose/ui/semantics/d;", "collectionInfo", "Ib", "shouldAutoInvalidate", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyLayoutSemantics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutSemantics.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutSemanticsModifierNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,269:1\n1#2:270\n97#3,4:271\n*S KotlinDebug\n*F\n+ 1 LazyLayoutSemantics.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutSemanticsModifierNode\n*L\n209#1:271,4\n*E\n"})
final class j2 extends g0.d implements androidx.compose.ui.node.k2 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private Function0<? extends t0> f11506p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private b2 f11507q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private u3 f11508r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f11509s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f11510t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private androidx.compose.ui.semantics.p f11511u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private final Function1<Object, Integer> f11512v = new Function1() { // from class: androidx.compose.foundation.lazy.layout.e2
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return Integer.valueOf(j2.oc(this.f11412a, obj));
        }
    };

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.m
    private Function1<? super Integer, Boolean> f11513w;

    /* JADX INFO: compiled from: LazyLayoutSemantics.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsModifierNode$updateCachedSemanticsValues$3$2", f = "LazyLayoutSemantics.kt", i = {}, l = {213}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11514a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f11516c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(int i10, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f11516c = i10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return j2.this.new a(this.f11516c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f11514a;
            if (i10 == 0) {
                ResultKt.n(obj);
                b2 b2Var = j2.this.f11507q;
                int i11 = this.f11516c;
                this.f11514a = 1;
                if (b2Var.c(i11, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public j2(@qd.l Function0<? extends t0> function0, @qd.l b2 b2Var, @qd.l u3 u3Var, boolean z10, boolean z11) {
        this.f11506p = function0;
        this.f11507q = b2Var;
        this.f11508r = u3Var;
        this.f11509s = z10;
        this.f11510t = z11;
        rc();
    }

    public static /* synthetic */ boolean gc(j2 j2Var, int i10) {
        uc(j2Var, i10);
        return true;
    }

    public static float ic(j2 j2Var) {
        return j2Var.f11507q.d();
    }

    public static float jc(j2 j2Var) {
        return j2Var.f11507q.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Float mc(j2 j2Var) {
        return Float.valueOf(j2Var.f11507q.f() - j2Var.f11507q.a());
    }

    private final androidx.compose.ui.semantics.d nc() {
        return this.f11507q.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int oc(j2 j2Var, Object obj) {
        t0 t0VarInvoke = j2Var.f11506p.invoke();
        int iA = t0VarInvoke.a();
        for (int i10 = 0; i10 < iA; i10++) {
            if (t0VarInvoke.g0(i10).equals(obj)) {
                return i10;
            }
        }
        return -1;
    }

    private final boolean pc() {
        return this.f11508r == u3.Vertical;
    }

    private final void rc() {
        this.f11511u = new androidx.compose.ui.semantics.p(new Function0() { // from class: androidx.compose.foundation.lazy.layout.f2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Float.valueOf(j2.jc(this.f11464a));
            }
        }, new Function0() { // from class: androidx.compose.foundation.lazy.layout.g2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Float.valueOf(j2.ic(this.f11469a));
            }
        }, this.f11510t);
        this.f11513w = this.f11509s ? new Function1() { // from class: androidx.compose.foundation.lazy.layout.h2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                j2.gc(this.f11474a, ((Integer) obj).intValue());
                return Boolean.TRUE;
            }
        } : null;
    }

    private static final float sc(j2 j2Var) {
        return j2Var.f11507q.b();
    }

    private static final float tc(j2 j2Var) {
        return j2Var.f11507q.d();
    }

    private static final boolean uc(j2 j2Var, int i10) {
        t0 t0VarInvoke = j2Var.f11506p.invoke();
        if (!(i10 >= 0 && i10 < t0VarInvoke.a())) {
            StringBuilder sbA = androidx.camera.camera2.internal.o3.a("Can't scroll to index ", i10, ", it is out of bounds [0, ");
            sbA.append(t0VarInvoke.a());
            sbA.append(')');
            androidx.compose.foundation.internal.g.g(sbA.toString());
        }
        kotlinx.coroutines.k.f(j2Var.Bb(), null, null, j2Var.new a(i10, null), 3, null);
        return true;
    }

    @Override // androidx.compose.ui.g0.d
    public boolean Ib() {
        return false;
    }

    public final void qc(@qd.l Function0<? extends t0> function0, @qd.l b2 b2Var, @qd.l u3 u3Var, boolean z10, boolean z11) {
        this.f11506p = function0;
        this.f11507q = b2Var;
        if (this.f11508r != u3Var) {
            this.f11508r = u3Var;
            androidx.compose.ui.node.k.z(this).i1();
        }
        if (this.f11509s == z10 && this.f11510t == z11) {
            return;
        }
        this.f11509s = z10;
        this.f11510t = z11;
        rc();
        androidx.compose.ui.node.k.z(this).i1();
    }

    @Override // androidx.compose.ui.node.k2
    public void w0(@qd.l androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.m2(k0Var, true);
        androidx.compose.ui.semantics.h0.E0(k0Var, this.f11512v);
        if (pc()) {
            androidx.compose.ui.semantics.p pVar = this.f11511u;
            if (pVar == null) {
                Intrinsics.S("scrollAxisRange");
                throw null;
            }
            androidx.compose.ui.semantics.h0.o2(k0Var, pVar);
        } else {
            androidx.compose.ui.semantics.p pVar2 = this.f11511u;
            if (pVar2 == null) {
                Intrinsics.S("scrollAxisRange");
                throw null;
            }
            androidx.compose.ui.semantics.h0.K1(k0Var, pVar2);
        }
        Function1<? super Integer, Boolean> function1 = this.f11513w;
        if (function1 != null) {
            androidx.compose.ui.semantics.h0.x1(k0Var, null, function1, 1, null);
        }
        androidx.compose.ui.semantics.h0.e0(k0Var, null, new Function0() { // from class: androidx.compose.foundation.lazy.layout.i2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return j2.mc(this.f11499a);
            }
        }, 1, null);
        androidx.compose.ui.semantics.h0.z1(k0Var, this.f11507q.e());
    }
}
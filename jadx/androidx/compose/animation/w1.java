package androidx.compose.animation;

import androidx.compose.animation.core.l5;
import androidx.compose.animation.core.v4;
import androidx.compose.animation.g2;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.y8;
import androidx.compose.ui.layout.t2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.g;

/* JADX INFO: compiled from: SharedElement.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\fJ\u000f\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\fJ\u001d\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u0018¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u0018¢\u0006\u0004\b\u001f\u0010\u001eR\u0017\u0010\u0002\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R7\u00103\u001a\b\u0012\u0004\u0012\u00020\u00180,2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00180,8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u001d\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R7\u00107\u001a\b\u0012\u0004\u0012\u00020\u00180,2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00180,8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b4\u0010.\u001a\u0004\b5\u00100\"\u0004\b6\u00102R \u0010=\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020:088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010@\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u001d\u0010F\u001a\b\u0012\u0004\u0012\u0002090A8\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER \u0010H\u001a\b\u0012\u0004\u0012\u00020\n0A8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\"\u0010C\u001a\u0004\bG\u0010ER\u0014\u0010\u0019\u001a\u00020I8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010KR\u0017\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00180,8F¢\u0006\u0006\u001a\u0004\b>\u00100R\u0017\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00180,8F¢\u0006\u0006\u001a\u0004\b4\u00100R\u0011\u0010N\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bB\u0010\tR\u0011\u0010O\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b;\u0010\t¨\u0006P"}, d2 = {"Landroidx/compose/animation/w1;", "", "key", "Landroidx/compose/animation/c2;", "scope", "<init>", "(Ljava/lang/Object;Landroidx/compose/animation/c2;)V", "", "q", "()Z", "", "y", "()V", "Landroidx/compose/ui/unit/d0;", "velocity", "x", "(J)V", "p", "Lo0/j;", "w", "()Lo0/j;", "s", "Landroidx/compose/ui/layout/t2$a;", "placementScope", "Landroidx/compose/animation/x1;", "state", "r", "(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/animation/x1;)V", "sharedElementState", "d", "(Landroidx/compose/animation/x1;)V", "t", "a", "Ljava/lang/Object;", "i", "()Ljava/lang/Object;", "b", "Landroidx/compose/animation/c2;", "l", "()Landroidx/compose/animation/c2;", "Landroidx/compose/animation/g2;", "c", "Landroidx/compose/animation/g2;", "stateMachine", "", "<set-?>", "Landroidx/compose/runtime/e5;", "n", "()Ljava/util/List;", "u", "(Ljava/util/List;)V", "_allEntries", "e", "o", "v", "_enabledEntries", "Landroidx/compose/animation/core/c;", "Lo0/g;", "Landroidx/compose/animation/core/s;", "f", "Landroidx/compose/animation/core/c;", "momentumAnimation", "g", "Z", "animationSpecFinalized", "Lkotlin/Function0;", "h", "Lkotlin/jvm/functions/Function0;", "j", "()Lkotlin/jvm/functions/Function0;", "momentumAnimationOffset", "k", "observingVisibilityChange", "Landroidx/compose/animation/g2$a;", "m", "()Landroidx/compose/animation/g2$a;", "enabledEntries", "allEntries", "foundMatch", "boundsTransformIsActive", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSharedElement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedElement.kt\nandroidx/compose/animation/SharedElement\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,203:1\n85#2:204\n117#2,2:205\n85#2:207\n117#2,2:208\n103#3:210\n35#3,5:211\n104#3:216\n35#3,5:217\n*S KotlinDebug\n*F\n+ 1 SharedElement.kt\nandroidx/compose/animation/SharedElement\n*L\n53#1:204\n53#1:205,2\n54#1:207\n54#1:208,2\n64#1:210\n64#1:211,5\n64#1:216\n73#1:217,5\n*E\n"})
public final class w1 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f7662j = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Object f7663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final c2 f7664b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final g2 f7665c = new g2(this);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final e5 f7666d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final e5 f7667e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final androidx.compose.animation.core.c<o0.g, androidx.compose.animation.core.s> f7668f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f7669g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final Function0<o0.g> f7670h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final Function0<Unit> f7671i;

    /* JADX INFO: compiled from: SharedElement.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lo0/g;", "d", "()J"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nSharedElement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedElement.kt\nandroidx/compose/animation/SharedElement$momentumAnimationOffset$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,203:1\n118#2:204\n35#2,5:205\n119#2:210\n*S KotlinDebug\n*F\n+ 1 SharedElement.kt\nandroidx/compose/animation/SharedElement$momentumAnimationOffset$1\n*L\n106#1:204\n106#1:205,5\n106#1:210\n*E\n"})
    static final class a extends Lambda implements Function0<o0.g> {

        /* JADX INFO: renamed from: androidx.compose.animation.w1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SharedElement.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.animation.SharedElement$momentumAnimationOffset$1$2$1", f = "SharedElement.kt", i = {}, l = {org.objectweb.asm.w.f117665f2}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0046a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f7673a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ w1 f7674b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ androidx.compose.animation.core.s2<o0.g> f7675c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0046a(w1 w1Var, androidx.compose.animation.core.s2<o0.g> s2Var, Continuation<? super C0046a> continuation) {
                super(2, continuation);
                this.f7674b = w1Var;
                this.f7675c = s2Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0046a(this.f7674b, this.f7675c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f7673a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    androidx.compose.animation.core.c cVar = this.f7674b.f7668f;
                    o0.g.f114490b.getClass();
                    o0.g gVarD = o0.g.d(o0.g.f114491c);
                    androidx.compose.animation.core.s2<o0.g> s2Var = this.f7675c;
                    this.f7673a = 1;
                    if (androidx.compose.animation.core.c.i(cVar, gVarD, s2Var, null, null, this, 12, null) == coroutineSingletons) {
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
                return ((C0046a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        a() {
            super(0);
        }

        public final long d() {
            x1 x1Var;
            if (!w1.this.f7669g && w1.this.l().o() && w1.this.f7668f.y()) {
                List<x1> listG = w1.this.g();
                int size = listG.size();
                int i10 = 0;
                while (true) {
                    if (i10 >= size) {
                        x1Var = null;
                        break;
                    }
                    x1Var = listG.get(i10);
                    if (x1Var.r()) {
                        break;
                    }
                    i10++;
                }
                x1 x1Var2 = x1Var;
                if (x1Var2 != null) {
                    w1 w1Var = w1.this;
                    androidx.compose.animation.core.z0<o0.j> z0VarD = x1Var2.d().d();
                    if (z0VarD instanceof androidx.compose.animation.core.s2) {
                        androidx.compose.animation.core.s2 s2Var = (androidx.compose.animation.core.s2) z0VarD;
                        kotlinx.coroutines.k.f(w1Var.l().g(), null, null, new C0046a(w1Var, new androidx.compose.animation.core.s2(s2Var.h(), s2Var.i(), o0.g.d(l5.f(o0.g.f114490b))), null), 3, null);
                    }
                    w1Var.f7669g = true;
                }
            }
            return ((o0.g) w1.this.f7668f.v()).B();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ o0.g invoke() {
            return o0.g.d(d());
        }
    }

    /* JADX INFO: compiled from: SharedElement.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nSharedElement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedElement.kt\nandroidx/compose/animation/SharedElement$observingVisibilityChange$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,203:1\n103#2:204\n35#2,5:205\n104#2:210\n*S KotlinDebug\n*F\n+ 1 SharedElement.kt\nandroidx/compose/animation/SharedElement$observingVisibilityChange$1\n*L\n180#1:204\n180#1:205,5\n180#1:210\n*E\n"})
    static final class b extends Lambda implements Function0<Unit> {
        b() {
            super(0);
        }

        public final void d() {
            List<x1> listE = w1.this.e();
            int size = listE.size();
            for (int i10 = 0; i10 < size; i10++) {
                x1 x1Var = listE.get(i10);
                if (x1Var.r() && x1Var.u()) {
                    return;
                }
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: SharedElement.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.animation.SharedElement$updateExitVelocity$1", f = "SharedElement.kt", i = {}, l = {org.objectweb.asm.w.G1}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f7677a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f7679c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(long j10, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f7679c = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return w1.this.new c(this.f7679c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            c cVar;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f7677a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.animation.core.c cVar2 = w1.this.f7668f;
                o0.g.f114490b.getClass();
                o0.g gVarD = o0.g.d(o0.g.f114491c);
                androidx.compose.animation.core.s2 s2Var = y1.f7702a;
                o0.g gVarD2 = o0.g.d(y1.d(this.f7679c));
                this.f7677a = 1;
                cVar = this;
                if (androidx.compose.animation.core.c.i(cVar2, gVarD, s2Var, gVarD2, null, cVar, 8, null) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                cVar = this;
            }
            w1.this.f7669g = true;
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public w1(@qd.l Object obj, @qd.l c2 c2Var) {
        this.f7663a = obj;
        this.f7664b = c2Var;
        EmptyList emptyList = EmptyList.f107855a;
        this.f7666d = y8.g(emptyList, null, 2, null);
        this.f7667e = y8.g(emptyList, null, 2, null);
        g.a aVar = o0.g.f114490b;
        aVar.getClass();
        this.f7668f = new androidx.compose.animation.core.c<>(o0.g.d(o0.g.f114491c), v4.R(aVar), null, null, 12, null);
        this.f7670h = new a();
        this.f7671i = new b();
    }

    private final List<x1> n() {
        return (List) this.f7666d.getValue();
    }

    private final List<x1> o() {
        return (List) this.f7667e.getValue();
    }

    private final void u(List<x1> list) {
        this.f7666d.setValue(list);
    }

    private final void v(List<x1> list) {
        this.f7667e.setValue(list);
    }

    public final void d(@qd.l x1 x1Var) {
        u(CollectionsKt.J4(n(), x1Var));
        y();
    }

    @qd.l
    public final List<x1> e() {
        return n();
    }

    public final boolean f() {
        return this.f7665c.i().d();
    }

    @qd.l
    public final List<x1> g() {
        return o();
    }

    public final boolean h() {
        return this.f7665c.i().b() || this.f7665c.i().d() || this.f7665c.d();
    }

    @qd.l
    public final Object i() {
        return this.f7663a;
    }

    @qd.l
    public final Function0<o0.g> j() {
        return this.f7670h;
    }

    @qd.l
    public final Function0<Unit> k() {
        return this.f7671i;
    }

    @qd.l
    public final c2 l() {
        return this.f7664b;
    }

    @qd.l
    public final g2.a m() {
        return this.f7665c.i();
    }

    public final void p() {
        this.f7665c.k();
    }

    public final boolean q() {
        List<x1> listO = o();
        int size = listO.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (listO.get(i10).d().l()) {
                return true;
            }
        }
        return false;
    }

    public final void r(@qd.l t2.a aVar, @qd.l x1 x1Var) {
        androidx.compose.ui.layout.j0 j0VarX;
        this.f7665c.l();
        if (Intrinsics.g(this.f7665c.i(), j1.f7263b) || !x1Var.u()) {
            return;
        }
        g2.a aVarI = this.f7665c.i();
        if (x1Var.d().h() && aVarI.b() && (j0VarX = aVar.X()) != null) {
            long jH = androidx.compose.ui.unit.w.h(j0VarX.b());
            long jY = androidx.compose.ui.layout.b1.Y(x1Var.m().f7664b, x1Var.m().f7664b.k(), j0VarX, 0L, false, 6, null);
            c2 c2Var = x1Var.m().f7664b;
            this.f7665c.b(jH, jY, androidx.compose.ui.layout.j0.F0(x1Var.m().f7664b.k(), j0VarX, 0L, false, 2, null));
        }
    }

    public final void s() {
        if (o().size() <= 1 || !y1.c(o())) {
            this.f7665c.m();
        }
    }

    public final void t(@qd.l x1 x1Var) {
        u(CollectionsKt.v4(n(), x1Var));
        v(CollectionsKt.v4(o(), x1Var));
        y();
    }

    @qd.m
    public final o0.j w() {
        return this.f7665c.q();
    }

    public final void x(long j10) {
        kotlinx.coroutines.k.f(this.f7664b.g(), null, null, new c(j10, null), 3, null);
    }

    public final void y() {
        Function0<Unit> function0Q = this.f7664b.q();
        if (function0Q != null) {
            function0Q.invoke();
        }
        List<x1> listN = n();
        ArrayList arrayList = new ArrayList();
        int size = listN.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            x1 x1Var = listN.get(i10);
            if (x1Var.u()) {
                arrayList.add(x1Var);
                if (x1Var.d().h()) {
                    z10 = true;
                }
            }
        }
        v(arrayList);
        this.f7665c.a(z10);
    }
}
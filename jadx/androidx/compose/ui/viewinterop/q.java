package androidx.compose.ui.viewinterop;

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
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.r0;

/* JADX INFO: compiled from: AndroidViewHolder.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0002\u0018\u00002\u00020\u0001B5\u0012,\u0010\u0007\u001a(\u0012\u001a\u0012\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002j\u0004\u0018\u0001`\u0005\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\u000bJ;\u0010\r\u001a\u00020\u00042,\u0010\u0007\u001a(\u0012\u001a\u0012\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002j\u0004\u0018\u0001`\u0005\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u0006¢\u0006\u0004\b\r\u0010\tRH\u0010\u0007\u001a(\u0012\u001a\u0012\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002j\u0004\u0018\u0001`\u0005\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\tR)\u0010\u0015\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00058\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/viewinterop/q;", "Landroidx/compose/ui/g0$d;", "Lkotlin/Function1;", "Lo0/j;", "", "Landroidx/compose/ui/viewinterop/BringIntoViewRequester;", "Landroidx/compose/ui/viewinterop/OnRequesterReady;", "onRequesterReady", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Pb", "()V", "Qb", "jc", "p", "Lkotlin/jvm/functions/Function1;", "gc", "()Lkotlin/jvm/functions/Function1;", "ic", "q", "hc", "requester", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class q extends g0.d {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private Function1<? super Function1<? super o0.j, Unit>, Unit> f37390p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private final Function1<o0.j, Unit> f37391q = new a();

    /* JADX INFO: compiled from: AndroidViewHolder.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lo0/j;", "rect", "", "d", "(Lo0/j;)V"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function1<o0.j, Unit> {

        /* JADX INFO: renamed from: androidx.compose.ui.viewinterop.q$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AndroidViewHolder.android.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.ui.viewinterop.BringIntoViewNode$requester$1$1", f = "AndroidViewHolder.android.kt", i = {}, l = {764}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0288a extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f37393a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ q f37394b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ o0.j f37395c;

            /* JADX INFO: renamed from: androidx.compose.ui.viewinterop.q$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AndroidViewHolder.android.kt */
            @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lo0/j;", "d", "()Lo0/j;"}, k = 3, mv = {2, 1, 0})
            static final class C0289a extends Lambda implements Function0<o0.j> {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ o0.j f37396b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0289a(o0.j jVar) {
                    super(0);
                    this.f37396b = jVar;
                }

                public final o0.j d() {
                    return this.f37396b;
                }

                @Override // kotlin.jvm.functions.Function0
                public o0.j invoke() {
                    return this.f37396b;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0288a(q qVar, o0.j jVar, Continuation<? super C0288a> continuation) {
                super(2, continuation);
                this.f37394b = qVar;
                this.f37395c = jVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0288a(this.f37394b, this.f37395c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f37393a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    q qVar = this.f37394b;
                    C0289a c0289a = new C0289a(this.f37395c);
                    this.f37393a = 1;
                    if (androidx.compose.ui.relocation.b.a(qVar, c0289a, this) == coroutineSingletons) {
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
            public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
                return ((C0288a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        a() {
            super(1);
        }

        public final void d(o0.j jVar) {
            if (q.this.Lb()) {
                kotlinx.coroutines.k.f(q.this.Bb(), null, null, new C0288a(q.this, jVar, null), 3, null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(o0.j jVar) {
            d(jVar);
            return Unit.f107790a;
        }
    }

    public q(@qd.l Function1<? super Function1<? super o0.j, Unit>, Unit> function1) {
        this.f37390p = function1;
    }

    @Override // androidx.compose.ui.g0.d
    public void Pb() {
        this.f37390p.invoke(this.f37391q);
    }

    @Override // androidx.compose.ui.g0.d
    public void Qb() {
        this.f37390p.invoke(null);
    }

    @qd.l
    public final Function1<Function1<? super o0.j, Unit>, Unit> gc() {
        return this.f37390p;
    }

    @qd.l
    public final Function1<o0.j, Unit> hc() {
        return this.f37391q;
    }

    public final void ic(@qd.l Function1<? super Function1<? super o0.j, Unit>, Unit> function1) {
        this.f37390p = function1;
    }

    public final void jc(@qd.l Function1<? super Function1<? super o0.j, Unit>, Unit> function1) {
        this.f37390p = function1;
        if (Lb()) {
            function1.invoke(this.f37391q);
        }
    }
}
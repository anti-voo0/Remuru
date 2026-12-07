package kotlinx.coroutines.channels;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: Actor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002BL\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012-\u0010\r\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0007¢\u0006\u0002\b\f¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0013\u001a\u00020\n2\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00028\u0000H\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\n0\u001c2\u0006\u0010\u0012\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010!\u001a\u00020\u00192\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b!\u0010\"R\u001c\u0010%\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R,\u0010+\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000'0&8VX\u0096\u0004¢\u0006\f\u0012\u0004\b*\u0010\u0016\u001a\u0004\b(\u0010)¨\u0006,"}, d2 = {"Lkotlinx/coroutines/channels/e0;", "E", "Lkotlinx/coroutines/channels/a;", "Lkotlin/coroutines/CoroutineContext;", "parentContext", "Lkotlinx/coroutines/channels/p;", "channel", "Lkotlin/Function2;", "Lkotlinx/coroutines/channels/c;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/channels/p;Lkotlin/jvm/functions/Function2;)V", "Lkotlinx/coroutines/selects/m;", "select", "element", "i2", "(Lkotlinx/coroutines/selects/m;Ljava/lang/Object;)V", "H1", "()V", "r0", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "offer", "(Ljava/lang/Object;)Z", "Lkotlinx/coroutines/channels/t;", "n", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "cause", "i0", "(Ljava/lang/Throwable;)Z", "e", "Lkotlin/coroutines/Continuation;", "continuation", "Lkotlinx/coroutines/selects/i;", "Lkotlinx/coroutines/channels/m0;", "j", "()Lkotlinx/coroutines/selects/i;", "h2", "onSend", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class e0<E> extends kotlinx.coroutines.channels.a<E> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private Continuation<? super Unit> f109171e;

    /* JADX INFO: compiled from: Actor.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class a extends FunctionReferenceImpl implements Function3<e0<?>, kotlinx.coroutines.selects.m<?>, Object, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f109172a = new a();

        a() {
            super(3, e0.class, "onSendRegFunction", "onSendRegFunction(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
        }

        public final void i(e0<?> e0Var, kotlinx.coroutines.selects.m<?> mVar, Object obj) {
            e0Var.i2(mVar, obj);
        }

        @Override // kotlin.jvm.functions.Function3
        public Unit r(e0<?> e0Var, kotlinx.coroutines.selects.m<?> mVar, Object obj) {
            e0Var.i2(mVar, obj);
            return Unit.f107790a;
        }
    }

    public e0(@qd.l CoroutineContext coroutineContext, @qd.l p<E> pVar, @qd.l Function2<? super c<E>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        super(coroutineContext, pVar, false);
        this.f109171e = IntrinsicsKt.c(function2, this, this);
    }

    public static /* synthetic */ void h2() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i2(kotlinx.coroutines.selects.m<?> mVar, Object obj) {
        H1();
        super.j().c().r(this, mVar, obj);
    }

    @Override // kotlinx.coroutines.s2
    protected void H1() {
        zb.a.c(this.f109171e, this);
    }

    @Override // kotlinx.coroutines.channels.q, kotlinx.coroutines.channels.m0
    public boolean i0(@qd.m Throwable th) {
        boolean zI0 = super.i0(th);
        start();
        return zI0;
    }

    @Override // kotlinx.coroutines.channels.q, kotlinx.coroutines.channels.m0
    @qd.l
    public kotlinx.coroutines.selects.i<E, m0<E>> j() {
        a aVar = a.f109172a;
        Intrinsics.n(aVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        TypeIntrinsics.q(aVar, 3);
        return new kotlinx.coroutines.selects.j(this, aVar, super.j().b(), null, 8, null);
    }

    @Override // kotlinx.coroutines.channels.q, kotlinx.coroutines.channels.m0
    @qd.l
    public Object n(E e10) {
        start();
        return super.n(e10);
    }

    @Override // kotlinx.coroutines.channels.q, kotlinx.coroutines.channels.m0
    @Deprecated(level = DeprecationLevel.ERROR, message = "Deprecated in the favour of 'trySend' method", replaceWith = @ReplaceWith(expression = "trySend(element).isSuccess", imports = {}))
    public boolean offer(E e10) {
        start();
        return super.offer(e10);
    }

    @Override // kotlinx.coroutines.channels.q, kotlinx.coroutines.channels.m0
    @qd.m
    public Object r0(E e10, @qd.l Continuation<? super Unit> continuation) {
        start();
        Object objR0 = super.r0(e10, continuation);
        return objR0 == CoroutineSingletons.COROUTINE_SUSPENDED ? objR0 : Unit.f107790a;
    }
}
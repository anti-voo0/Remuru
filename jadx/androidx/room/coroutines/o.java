package androidx.room.coroutines;

import androidx.room.v2;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.r0;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: PassthroughConnectionPool.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0018B[\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012B\b\u0002\u0010\u000b\u001a<\b\u0001\u0012\u0018\u0012\u0016\b\u0001\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0006j\b\u0012\u0002\b\u0003\u0018\u0001`\n¢\u0006\u0004\b\f\u0010\rJB\u0010\u0013\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\"\u0010\u0012\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006H\u0096@¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bRN\u0010\u000b\u001a<\b\u0001\u0012\u0018\u0012\u0016\b\u0001\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0006j\b\u0012\u0002\b\u0003\u0018\u0001`\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, d2 = {"Landroidx/room/coroutines/o;", "Landroidx/room/coroutines/c;", "Lu3/d;", "driver", "", "fileName", "Lkotlin/Function2;", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "Landroidx/room/coroutines/TransactionWrapper;", "transactionWrapper", "<init>", "(Lu3/d;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "R", "", "isReadOnly", "Landroidx/room/v2;", "block", "Q2", "(ZLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "close", "()V", "a", "Lu3/d;", "b", "Ljava/lang/String;", "c", "Lkotlin/jvm/functions/Function2;", "Lkotlin/Lazy;", "Lu3/c;", "d", "Lkotlin/Lazy;", "connection", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class o implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final u3.d f62120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final String f62121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final Function2<Function1<? super Continuation<Object>, ? extends Object>, Continuation<Object>, Object> f62122c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Lazy<u3.c> f62123d;

    /* JADX INFO: compiled from: PassthroughConnectionPool.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u0000 \u000e2\u00020\u0001:\u0001\u0006B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00000\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Landroidx/room/coroutines/o$a;", "Lkotlin/coroutines/CoroutineContext$Element;", "Landroidx/room/coroutines/m;", "connectionWrapper", "<init>", "(Landroidx/room/coroutines/m;)V", "a", "Landroidx/room/coroutines/m;", "c", "()Landroidx/room/coroutines/m;", "Lkotlin/coroutines/CoroutineContext$Key;", "getKey", "()Lkotlin/coroutines/CoroutineContext$Key;", "key", "b", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class a implements CoroutineContext.Element {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        public static final C0579a f62124b = new C0579a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final m f62125a;

        /* JADX INFO: renamed from: androidx.room.coroutines.o$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PassthroughConnectionPool.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/room/coroutines/o$a$a;", "Lkotlin/coroutines/CoroutineContext$Key;", "Landroidx/room/coroutines/o$a;", "<init>", "()V", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0579a implements CoroutineContext.Key<a> {
            private C0579a() {
            }

            public C0579a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        public a(@qd.l m connectionWrapper) {
            Intrinsics.p(connectionWrapper, "connectionWrapper");
            this.f62125a = connectionWrapper;
        }

        @Override // kotlin.coroutines.CoroutineContext
        @qd.l
        public CoroutineContext P(@qd.l CoroutineContext coroutineContext) {
            return CoroutineContext.Element.DefaultImpls.d(this, coroutineContext);
        }

        @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
        @qd.l
        public CoroutineContext a(@qd.l CoroutineContext.Key<?> key) {
            return CoroutineContext.Element.DefaultImpls.c(this, key);
        }

        @qd.l
        public final m c() {
            return this.f62125a;
        }

        @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
        @qd.m
        public <E extends CoroutineContext.Element> E e(@qd.l CoroutineContext.Key<E> key) {
            return (E) CoroutineContext.Element.DefaultImpls.b(this, key);
        }

        @Override // kotlin.coroutines.CoroutineContext.Element
        @qd.l
        public CoroutineContext.Key<a> getKey() {
            return f62124b;
        }

        @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
        public <R> R k(R r10, @qd.l Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
            return (R) CoroutineContext.Element.DefaultImpls.a(this, r10, function2);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: PassthroughConnectionPool.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "Lkotlinx/coroutines/r0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.coroutines.PassthroughConnectionPool$useConnection$2", f = "PassthroughConnectionPool.kt", i = {}, l = {w.f117752x}, m = "invokeSuspend", n = {}, s = {})
    static final class b<R> extends SuspendLambda implements Function2<r0, Continuation<? super R>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f62126a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<v2, Continuation<? super R>, Object> f62127b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ m f62128c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(Function2<? super v2, ? super Continuation<? super R>, ? extends Object> function2, m mVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f62127b = function2;
            this.f62128c = mVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f62127b, this.f62128c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f62126a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return obj;
            }
            ResultKt.n(obj);
            Function2<v2, Continuation<? super R>, Object> function2 = this.f62127b;
            m mVar = this.f62128c;
            this.f62126a = 1;
            Object objInvoke = function2.invoke(mVar, this);
            return objInvoke == coroutineSingletons ? coroutineSingletons : objInvoke;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super R> continuation) {
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public o(@qd.l u3.d driver, @qd.l String fileName, @qd.m Function2<? super Function1<? super Continuation<Object>, ? extends Object>, ? super Continuation<Object>, ? extends Object> function2) {
        Intrinsics.p(driver, "driver");
        Intrinsics.p(fileName, "fileName");
        this.f62120a = driver;
        this.f62121b = fileName;
        this.f62122c = function2;
        this.f62123d = LazyKt.c(new Function0() { // from class: androidx.room.coroutines.n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return o.b(this.f62119a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u3.c b(o oVar) {
        return oVar.f62120a.a(oVar.f62121b);
    }

    @Override // androidx.room.coroutines.c
    @qd.m
    public <R> Object Q2(boolean z10, @qd.l Function2<? super v2, ? super Continuation<? super R>, ? extends Object> function2, @qd.l Continuation<? super R> continuation) {
        a aVar = (a) continuation.getContext().e(a.f62124b);
        m mVarC = aVar != null ? aVar.c() : null;
        if (mVarC != null) {
            return function2.invoke(mVarC, continuation);
        }
        m mVar = new m(this.f62122c, this.f62123d.getValue());
        return kotlinx.coroutines.i.h(new a(mVar), new b(function2, mVar, null), continuation);
    }

    @Override // androidx.room.coroutines.c, java.lang.AutoCloseable
    public void close() {
        if (this.f62123d.b0()) {
            this.f62123d.getValue().close();
        }
    }

    public /* synthetic */ o(u3.d dVar, String str, Function2 function2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(dVar, str, (i10 & 4) != 0 ? null : function2);
    }
}
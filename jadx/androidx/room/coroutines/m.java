package androidx.room.coroutines;

import android.database.SQLException;
import androidx.room.coroutines.c;
import androidx.room.u2;
import androidx.room.v2;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: PassthroughConnectionPool.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u001eBQ\u0012@\u0010\b\u001a<\b\u0001\u0012\u0018\u0012\u0016\b\u0001\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0003j\b\u0012\u0002\b\u0003\u0018\u0001`\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJM\u0010\u0013\u001a\u00028\u0000\"\u0004\b\u0000\u0010\r2\u0006\u0010\u000f\u001a\u00020\u000e2-\u0010\u0012\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003¢\u0006\u0002\b\u0011H\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J2\u0010\u0018\u001a\u00028\u0000\"\u0004\b\u0000\u0010\r2\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@¢\u0006\u0004\b\u0018\u0010\u0019JM\u0010\u001a\u001a\u00028\u0000\"\u0004\b\u0000\u0010\r2\u0006\u0010\u000f\u001a\u00020\u000e2-\u0010\u0012\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003¢\u0006\u0002\b\u0011H\u0096@¢\u0006\u0004\b\u001a\u0010\u0014J\u0010\u0010\u001c\u001a\u00020\u001bH\u0096@¢\u0006\u0004\b\u001c\u0010\u001dRQ\u0010\b\u001a<\b\u0001\u0012\u0018\u0012\u0016\b\u0001\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0003j\b\u0012\u0002\b\u0003\u0018\u0001`\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010)\u001a\u00060&j\u0002`'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010(R\u0018\u0010+\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010*R\u0014\u0010,\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010%¨\u0006-"}, d2 = {"Landroidx/room/coroutines/m;", "Landroidx/room/v2;", "Landroidx/room/coroutines/s;", "Lkotlin/Function2;", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "Landroidx/room/coroutines/TransactionWrapper;", "transactionWrapper", "Lu3/c;", "delegate", "<init>", "(Lkotlin/jvm/functions/Function2;Lu3/c;)V", "R", "Landroidx/room/v2$a;", "type", "Landroidx/room/u2;", "Lkotlin/ExtensionFunctionType;", "block", "k", "(Landroidx/room/v2$a;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "sql", "Lu3/f;", "c", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lkotlin/jvm/functions/Function2;", "j", "()Lkotlin/jvm/functions/Function2;", "b", "Lu3/c;", "i", "()Lu3/c;", "Ljava/util/concurrent/atomic/AtomicInteger;", "Landroidx/room/concurrent/AtomicInt;", "Ljava/util/concurrent/atomic/AtomicInteger;", "nestedTransactionCount", "Landroidx/room/v2$a;", "currentTransactionType", "rawConnection", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPassthroughConnectionPool.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PassthroughConnectionPool.kt\nandroidx/room/coroutines/PassthroughConnection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,177:1\n1#2:178\n*E\n"})
final class m implements v2, s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private final Function2<Function1<? super Continuation<Object>, ? extends Object>, Continuation<Object>, Object> f62096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final u3.c f62097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private AtomicInteger f62098c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private v2.a f62099d;

    /* JADX INFO: compiled from: PassthroughConnectionPool.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J2\u0010\f\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00062\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00010\tH\u0096@¢\u0006\u0004\b\f\u0010\rJ@\u0010\u0011\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00062(\u0010\u000b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000eH\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Landroidx/room/coroutines/m$a;", "T", "Landroidx/room/u2;", "Landroidx/room/coroutines/s;", "<init>", "(Landroidx/room/coroutines/m;)V", "R", "", "sql", "Lkotlin/Function1;", "Lu3/f;", "block", "c", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "f", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "result", "", "a", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lu3/c;", "b", "()Lu3/c;", "rawConnection", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private final class a<T> implements u2<T>, s {
        public a() {
        }

        @Override // androidx.room.u2
        @qd.m
        public Object a(T t10, @qd.l Continuation<?> continuation) throws c.a {
            throw new c.a(t10);
        }

        @Override // androidx.room.coroutines.s
        @qd.l
        public u3.c b() {
            return m.this.b();
        }

        @Override // androidx.room.b1
        @qd.m
        public <R> Object c(@qd.l String str, @qd.l Function1<? super u3.f, ? extends R> function1, @qd.l Continuation<? super R> continuation) {
            return m.this.c(str, function1, continuation);
        }

        @Override // androidx.room.u2
        @qd.m
        public <R> Object f(@qd.l Function2<? super u2<R>, ? super Continuation<? super R>, ? extends Object> function2, @qd.l Continuation<? super R> continuation) {
            m mVar = m.this;
            v2.a aVar = mVar.f62099d;
            if (aVar != null) {
                return mVar.k(aVar, function2, continuation);
            }
            throw new IllegalStateException("Required value was null.");
        }
    }

    /* JADX INFO: compiled from: PassthroughConnectionPool.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f62101a;

        static {
            int[] iArr = new int[v2.a.values().length];
            try {
                iArr[v2.a.DEFERRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[v2.a.IMMEDIATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[v2.a.EXCLUSIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f62101a = iArr;
        }
    }

    /* JADX INFO: compiled from: PassthroughConnectionPool.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.coroutines.PassthroughConnection", f = "PassthroughConnectionPool.kt", i = {0}, l = {127}, m = "transaction", n = {"success"}, s = {"I$0"})
    static final class c<R> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f62102a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f62103b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f62105d;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f62103b = obj;
            this.f62105d |= Integer.MIN_VALUE;
            return m.this.k(null, null, this);
        }
    }

    /* JADX INFO: compiled from: PassthroughConnectionPool.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.coroutines.PassthroughConnection", f = "PassthroughConnectionPool.kt", i = {0, 0}, l = {89, w.D1}, m = "usePrepared", n = {"sql", "block"}, s = {"L$0", "L$1"})
    static final class d<R> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f62106a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f62107b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f62108c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f62110e;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f62108c = obj;
            this.f62110e |= Integer.MIN_VALUE;
            return m.this.c(null, null, this);
        }
    }

    /* JADX INFO: compiled from: PassthroughConnectionPool.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.coroutines.PassthroughConnection$usePrepared$2", f = "PassthroughConnectionPool.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nPassthroughConnectionPool.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PassthroughConnectionPool.kt\nandroidx/room/coroutines/PassthroughConnection$usePrepared$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,177:1\n1#2:178\n*E\n"})
    static final class e extends SuspendLambda implements Function1<Continuation<? super Object>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f62111a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f62113c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function1<u3.f, R> f62114d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(String str, Function1<? super u3.f, ? extends R> function1, Continuation<? super e> continuation) {
            super(1, continuation);
            this.f62113c = str;
            this.f62114d = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return m.this.new e(this.f62113c, this.f62114d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f62111a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            u3.f fVarF2 = m.this.i().F2(this.f62113c);
            try {
                Object objInvoke = this.f62114d.invoke(fVarF2);
                AutoCloseableKt.c(fVarF2, null);
                return objInvoke;
            } finally {
            }
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<Object> continuation) {
            return ((e) create(continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: PassthroughConnectionPool.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.coroutines.PassthroughConnection$withTransaction$2", f = "PassthroughConnectionPool.kt", i = {}, l = {w.P1}, m = "invokeSuspend", n = {}, s = {})
    static final class f extends SuspendLambda implements Function1<Continuation<? super Object>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f62115a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ v2.a f62117c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<u2<R>, Continuation<? super R>, Object> f62118d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        f(v2.a aVar, Function2<? super u2<R>, ? super Continuation<? super R>, ? extends Object> function2, Continuation<? super f> continuation) {
            super(1, continuation);
            this.f62117c = aVar;
            this.f62118d = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return m.this.new f(this.f62117c, this.f62118d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f62115a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return obj;
            }
            ResultKt.n(obj);
            m mVar = m.this;
            v2.a aVar = this.f62117c;
            Function2<u2<R>, Continuation<? super R>, Object> function2 = this.f62118d;
            this.f62115a = 1;
            Object objK = mVar.k(aVar, function2, this);
            return objK == coroutineSingletons ? coroutineSingletons : objK;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<Object> continuation) {
            return ((f) create(continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public m(@qd.m Function2<? super Function1<? super Continuation<Object>, ? extends Object>, ? super Continuation<Object>, ? extends Object> function2, @qd.l u3.c delegate) {
        Intrinsics.p(delegate, "delegate");
        this.f62096a = function2;
        this.f62097b = delegate;
        this.f62098c = new AtomicInteger(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c4 A[Catch: SQLException -> 0x00c7, TryCatch #0 {SQLException -> 0x00c7, blocks: (B:56:0x00bc, B:58:0x00c4, B:61:0x00c9), top: B:67:0x00bc }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final <R> Object k(v2.a aVar, Function2<? super u2<R>, ? super Continuation<? super R>, ? extends Object> function2, Continuation<? super R> continuation) throws Throwable {
        c cVar;
        c.a aVar2;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i10 = cVar.f62105d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f62105d = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        }
        Object objInvoke = cVar.f62103b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = cVar.f62105d;
        int i12 = 1;
        try {
            if (i11 == 0) {
                ResultKt.n(objInvoke);
                int i13 = b.f62101a[aVar.ordinal()];
                if (i13 == 1) {
                    u3.b.a(this.f62097b, "BEGIN DEFERRED TRANSACTION");
                } else if (i13 == 2) {
                    u3.b.a(this.f62097b, "BEGIN IMMEDIATE TRANSACTION");
                } else {
                    if (i13 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    u3.b.a(this.f62097b, "BEGIN EXCLUSIVE TRANSACTION");
                }
                if (this.f62098c.incrementAndGet() > 0) {
                    this.f62099d = aVar;
                }
                a aVar3 = new a();
                cVar.f62102a = 1;
                cVar.f62105d = 1;
                objInvoke = function2.invoke(aVar3, cVar);
                if (objInvoke == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i12 = cVar.f62102a;
                ResultKt.n(objInvoke);
            }
            if (this.f62098c.decrementAndGet() == 0) {
                this.f62099d = null;
            }
            if (i12 != 0) {
                u3.b.a(this.f62097b, "END TRANSACTION");
                return objInvoke;
            }
            u3.b.a(this.f62097b, "ROLLBACK TRANSACTION");
            return objInvoke;
        } catch (Throwable th) {
            try {
                if (th instanceof c.a) {
                    Object objA = th.a();
                    if (this.f62098c.decrementAndGet() == 0) {
                        this.f62099d = null;
                    }
                    u3.b.a(this.f62097b, "ROLLBACK TRANSACTION");
                    return objA;
                }
                try {
                    throw th;
                } catch (Throwable th2) {
                    aVar2 = th;
                    th = th2;
                    if (this.f62098c.decrementAndGet() == 0) {
                        this.f62099d = null;
                    }
                    u3.b.a(this.f62097b, "ROLLBACK TRANSACTION");
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                aVar2 = null;
            }
            try {
                if (this.f62098c.decrementAndGet() == 0) {
                }
                u3.b.a(this.f62097b, "ROLLBACK TRANSACTION");
                throw th;
            } catch (SQLException e10) {
                if (aVar2 == null) {
                    throw e10;
                }
                ExceptionsKt.a(aVar2, e10);
                throw th;
            }
        }
    }

    @Override // androidx.room.coroutines.s
    @qd.l
    public u3.c b() {
        return this.f62097b;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.room.b1
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <R> Object c(@qd.l String str, @qd.l Function1<? super u3.f, ? extends R> function1, @qd.l Continuation<? super R> continuation) {
        d dVar;
        Function2<Function1<? super Continuation<Object>, ? extends Object>, Continuation<Object>, Object> function2;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i10 = dVar.f62110e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f62110e = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        }
        Object objE = dVar.f62108c;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = dVar.f62110e;
        if (i11 == 0) {
            ResultKt.n(objE);
            dVar.f62106a = str;
            dVar.f62107b = function1;
            dVar.f62110e = 1;
            objE = e(dVar);
            if (objE != obj) {
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(objE);
            return objE;
        }
        function1 = (Function1) dVar.f62107b;
        str = (String) dVar.f62106a;
        ResultKt.n(objE);
        if (((Boolean) objE).booleanValue() && (function2 = this.f62096a) != null) {
            e eVar = new e(str, function1, null);
            dVar.f62106a = null;
            dVar.f62107b = null;
            dVar.f62110e = 2;
            Object objInvoke = function2.invoke(eVar, dVar);
            return objInvoke == obj ? obj : objInvoke;
        }
        u3.f fVarF2 = this.f62097b.F2(str);
        try {
            R rInvoke = function1.invoke(fVarF2);
            AutoCloseableKt.c(fVarF2, null);
            return rInvoke;
        } finally {
        }
    }

    @Override // androidx.room.v2
    @qd.m
    public <R> Object d(@qd.l v2.a aVar, @qd.l Function2<? super u2<R>, ? super Continuation<? super R>, ? extends Object> function2, @qd.l Continuation<? super R> continuation) {
        Function2<Function1<? super Continuation<Object>, ? extends Object>, Continuation<Object>, Object> function22 = this.f62096a;
        if (function22 == null) {
            return k(aVar, function2, continuation);
        }
        Object objInvoke = function22.invoke(new f(aVar, function2, null), continuation);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objInvoke;
    }

    @Override // androidx.room.v2
    @qd.m
    public Object e(@qd.l Continuation<? super Boolean> continuation) {
        return Boolean.valueOf(this.f62099d != null || this.f62097b.h0());
    }

    @qd.l
    public final u3.c i() {
        return this.f62097b;
    }

    @qd.m
    public final Function2<Function1<? super Continuation<Object>, ? extends Object>, Continuation<Object>, Object> j() {
        return this.f62096a;
    }
}
package androidx.room.coroutines;

import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.AbstractMutableList;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.w3;

/* JADX INFO: compiled from: ConnectionPoolImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ&\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u0004H\u0086@¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\fJ\u0019\u0010\u001c\u001a\u00020\n2\n\u0010\u001b\u001a\u00060\u0019j\u0002`\u001a¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001e\u001a\u0004\b$\u0010 R\u0018\u0010(\u001a\u00060%j\u0002`&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010'R\u0016\u0010)\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u0016\u0010,\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010+R\u001c\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010.R\u0014\u00102\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u00101R\u001a\u00105\u001a\b\u0012\u0004\u0012\u00020\u0010038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00104¨\u00066"}, d2 = {"Landroidx/room/coroutines/q;", "", "", "capacity", "Lkotlin/Function0;", "Lu3/c;", "connectionFactory", "preparedStatementCacheSize", "<init>", "(ILkotlin/jvm/functions/Function0;I)V", "", "i", "()V", "Lkotlin/time/Duration;", "timeout", "onTimeout", "Landroidx/room/coroutines/k;", "b", "(JLkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "connection", "h", "(Landroidx/room/coroutines/k;)V", "c", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "builder", "d", "(Ljava/lang/StringBuilder;)V", "I", "e", "()I", "Lkotlin/jvm/functions/Function0;", "f", "()Lkotlin/jvm/functions/Function0;", "g", "Ljava/util/concurrent/locks/ReentrantLock;", "Landroidx/room/concurrent/ReentrantLock;", "Ljava/util/concurrent/locks/ReentrantLock;", "lock", "size", "", "Z", "isClosed", "", "[Landroidx/room/coroutines/k;", "connections", "Lkotlinx/coroutines/sync/h;", "Lkotlinx/coroutines/sync/h;", "connectionPermits", "Lkotlin/collections/ArrayDeque;", "Lkotlin/collections/ArrayDeque;", "availableConnections", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConnectionPoolImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConnectionPoolImpl.kt\nandroidx/room/coroutines/Pool\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ReentrantLock.kt\nandroidx/room/concurrent/ReentrantLockKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,624:1\n1#2:625\n28#3,5:626\n28#3,5:631\n28#3,3:636\n32#3:641\n28#3,3:642\n32#3:648\n13472#4,2:639\n13537#4,3:645\n*S KotlinDebug\n*F\n+ 1 ConnectionPoolImpl.kt\nandroidx/room/coroutines/Pool\n*L\n255#1:626,5\n285#1:631,5\n290#1:636,3\n290#1:641\n298#1:642,3\n298#1:648\n292#1:639,2\n309#1:645,3\n*E\n"})
final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f62129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function0<u3.c> f62130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f62131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final ReentrantLock f62132d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f62133e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f62134f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final k[] f62135g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.sync.h f62136h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final ArrayDeque<k> f62137i;

    /* JADX INFO: compiled from: ConnectionPoolImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.coroutines.Pool", f = "ConnectionPoolImpl.kt", i = {}, l = {253}, m = "acquire", n = {}, s = {})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f62138a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f62140c;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f62138a = obj;
            this.f62140c |= Integer.MIN_VALUE;
            return q.this.a(this);
        }
    }

    /* JADX INFO: compiled from: ConnectionPoolImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.coroutines.Pool", f = "ConnectionPoolImpl.kt", i = {0, 0, 0}, l = {231}, m = "acquireWithTimeout-KLykuaI", n = {"onTimeout", "connection", "timeout"}, s = {"L$0", "L$1", "J$0"})
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f62141a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f62142b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f62143c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f62144d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f62146f;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f62144d = obj;
            this.f62146f |= Integer.MIN_VALUE;
            return q.this.b(0L, null, this);
        }
    }

    /* JADX INFO: compiled from: ConnectionPoolImpl.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.coroutines.Pool$acquireWithTimeout$2", f = "ConnectionPoolImpl.kt", i = {}, l = {231}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f62147a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f62148b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<k> f62149c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ q f62150d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Ref.ObjectRef<k> objectRef, q qVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f62149c = objectRef;
            this.f62150d = qVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f62149c, this.f62150d, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Ref.ObjectRef<k> objectRef;
            T t10;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f62148b;
            if (i10 == 0) {
                ResultKt.n(obj);
                Ref.ObjectRef<k> objectRef2 = this.f62149c;
                q qVar = this.f62150d;
                this.f62147a = objectRef2;
                this.f62148b = 1;
                Object objA = qVar.a(this);
                if (objA == coroutineSingletons) {
                    return coroutineSingletons;
                }
                objectRef = objectRef2;
                t10 = objA;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                objectRef = (Ref.ObjectRef) this.f62147a;
                ResultKt.n(obj);
                t10 = obj;
            }
            objectRef.f108336a = t10;
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
            return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public q(int i10, @qd.l Function0<? extends u3.c> connectionFactory, int i11) {
        Intrinsics.p(connectionFactory, "connectionFactory");
        this.f62129a = i10;
        this.f62130b = connectionFactory;
        this.f62131c = i11;
        this.f62132d = new ReentrantLock();
        this.f62135g = new k[i10];
        this.f62136h = kotlinx.coroutines.sync.l.b(i10, 0, 2, null);
        this.f62137i = new ArrayDeque<>(i10);
    }

    private final void i() {
        if (this.f62133e >= this.f62129a) {
            return;
        }
        k kVar = new k(this.f62130b.invoke(), null, this.f62131c, 2, null);
        k[] kVarArr = this.f62135g;
        int i10 = this.f62133e;
        this.f62133e = i10 + 1;
        kVarArr[i10] = kVar;
        this.f62137i.addLast(kVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(@qd.l Continuation<? super k> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f62140c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f62140c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object obj = aVar.f62138a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f62140c;
        if (i11 == 0) {
            ResultKt.n(obj);
            kotlinx.coroutines.sync.h hVar = this.f62136h;
            aVar.f62140c = 1;
            if (hVar.g(aVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
        }
        try {
            ReentrantLock reentrantLock = this.f62132d;
            reentrantLock.lock();
            try {
                if (this.f62134f) {
                    u3.b.b(21, "Connection pool is closed");
                    throw null;
                }
                if (this.f62137i.isEmpty()) {
                    i();
                }
                k kVarRemoveLast = this.f62137i.removeLast();
                reentrantLock.unlock();
                return kVarRemoveLast;
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        } catch (Throwable th2) {
            this.f62136h.release();
            throw th2;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:11|45|12|24|43|28|(1:(1:38)(2:34|(1:36)))(1:30)|37|19|47|20|(1:22)(10:23|24|43|28|(0)(0)|37|19|47|20|(0)(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005f, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0064, code lost:
    
        r11 = r11;
        r10 = r10;
        r2 = r0;
        r0 = r2;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0057 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006d A[Catch: all -> 0x0071, TryCatch #0 {all -> 0x0071, blocks: (B:28:0x0069, B:30:0x006d, B:34:0x0075, B:38:0x007c), top: B:43:0x0069 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0058 -> B:24:0x005a). Please report as a decompilation issue!!! */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(long j10, @qd.l Function0<Unit> function0, @qd.l Continuation<? super k> continuation) {
        b bVar;
        Ref.ObjectRef objectRef;
        b bVar2;
        Throwable th;
        c cVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f62146f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f62146f = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        }
        Object obj = bVar.f62144d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = bVar.f62146f;
        if (i11 == 0) {
            ResultKt.n(obj);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            cVar = new c(objectRef2, this, null);
            bVar.f62142b = function0;
            bVar.f62143c = objectRef2;
            bVar.f62141a = j10;
            bVar.f62146f = 1;
            if (w3.d(j10, cVar, bVar) != coroutineSingletons) {
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j10 = bVar.f62141a;
            Ref.ObjectRef objectRef3 = (Ref.ObjectRef) bVar.f62143c;
            Function0<Unit> function02 = (Function0) bVar.f62142b;
            try {
                try {
                    ResultKt.n(obj);
                } catch (Throwable th2) {
                    objectRef = objectRef3;
                    function0 = function02;
                    bVar2 = bVar;
                    th = th2;
                    if (th instanceof TimeoutCancellationException) {
                    }
                    bVar = bVar2;
                    Ref.ObjectRef objectRef22 = new Ref.ObjectRef();
                    cVar = new c(objectRef22, this, null);
                    bVar.f62142b = function0;
                    bVar.f62143c = objectRef22;
                    bVar.f62141a = j10;
                    bVar.f62146f = 1;
                    if (w3.d(j10, cVar, bVar) != coroutineSingletons) {
                    }
                }
                if (th instanceof TimeoutCancellationException) {
                    function0.invoke();
                } else {
                    if (th != null) {
                        throw th;
                    }
                    T t10 = objectRef.f108336a;
                    if (t10 != 0) {
                        return t10;
                    }
                }
                bVar = bVar2;
                Ref.ObjectRef objectRef222 = new Ref.ObjectRef();
                cVar = new c(objectRef222, this, null);
                bVar.f62142b = function0;
                bVar.f62143c = objectRef222;
                bVar.f62141a = j10;
                bVar.f62146f = 1;
                if (w3.d(j10, cVar, bVar) != coroutineSingletons) {
                    return coroutineSingletons;
                }
                function02 = function0;
                objectRef3 = objectRef222;
                objectRef = objectRef3;
                function0 = function02;
                bVar2 = bVar;
                th = null;
                if (th instanceof TimeoutCancellationException) {
                }
                bVar = bVar2;
                Ref.ObjectRef objectRef2222 = new Ref.ObjectRef();
                cVar = new c(objectRef2222, this, null);
                bVar.f62142b = function0;
                bVar.f62143c = objectRef2222;
                bVar.f62141a = j10;
                bVar.f62146f = 1;
                if (w3.d(j10, cVar, bVar) != coroutineSingletons) {
                }
            } catch (Throwable th3) {
                k kVar = (k) objectRef.f108336a;
                if (kVar != null) {
                    h(kVar);
                }
                throw th3;
            }
            objectRef = objectRef3;
            function0 = function02;
            bVar2 = bVar;
            th = null;
        }
    }

    public final void c() {
        ReentrantLock reentrantLock = this.f62132d;
        reentrantLock.lock();
        try {
            this.f62134f = true;
            for (k kVar : this.f62135g) {
                if (kVar != null) {
                    kVar.close();
                }
            }
            Unit unit = Unit.f107790a;
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void d(@qd.l StringBuilder builder) {
        Intrinsics.p(builder, "builder");
        ReentrantLock reentrantLock = this.f62132d;
        reentrantLock.lock();
        try {
            List listJ = CollectionsKt.j();
            int iB = this.f62137i.b();
            for (int i10 = 0; i10 < iB; i10++) {
                ((ListBuilder) listJ).add(this.f62137i.get(i10));
            }
            List listB = CollectionsKt.b(listJ);
            builder.append('\t' + toString() + " (");
            builder.append("capacity=" + this.f62129a + ", ");
            builder.append("permits=" + this.f62136h.f() + ", ");
            builder.append("queue=(size=" + ((AbstractMutableList) listB).b() + ")[" + CollectionsKt.r3(listB, null, null, null, 0, null, null, 63, null) + ']');
            builder.append(")");
            builder.append('\n');
            k[] kVarArr = this.f62135g;
            int length = kVarArr.length;
            int i11 = 0;
            for (int i12 = 0; i12 < length; i12++) {
                k kVar = kVarArr[i12];
                i11++;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("\t\t[");
                sb2.append(i11);
                sb2.append("] - ");
                sb2.append(kVar != null ? kVar.toString() : null);
                builder.append(sb2.toString());
                builder.append('\n');
                if (kVar != null) {
                    kVar.f(builder);
                }
            }
            Unit unit = Unit.f107790a;
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final int e() {
        return this.f62129a;
    }

    @qd.l
    public final Function0<u3.c> f() {
        return this.f62130b;
    }

    public final int g() {
        return this.f62131c;
    }

    public final void h(@qd.l k connection) {
        Intrinsics.p(connection, "connection");
        ReentrantLock reentrantLock = this.f62132d;
        reentrantLock.lock();
        try {
            this.f62137i.addLast(connection);
            Unit unit = Unit.f107790a;
            reentrantLock.unlock();
            this.f62136h.release();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
package androidx.room.support;

import android.os.SystemClock;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.c1;
import kotlinx.coroutines.m2;
import kotlinx.coroutines.r0;

/* JADX INFO: compiled from: AutoCloser.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\b\u0000\u0018\u0000 \u001b2\u00020\u0001:\u0002%#B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0019\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00152\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00028\u00000\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\n¢\u0006\u0004\b\u001d\u0010\fJ\r\u0010\u001e\u001a\u00020\n¢\u0006\u0004\b\u001e\u0010\fJ\u001b\u0010!\u001a\u00020\n2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\n0\u001f¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\u001e\u0010+\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010-\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010,R\u0014\u0010/\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010.R\u0014\u00102\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u00101R\u0016\u00105\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u00104R$\u0010;\u001a\u0004\u0018\u00010\u00178\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u0010\u001c\"\u0004\b9\u0010:R\u0016\u0010>\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010=R\u0018\u0010B\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0011\u0010E\u001a\u00020<8F¢\u0006\u0006\u001a\u0004\bC\u0010DR\u001c\u0010G\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u001f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b6\u0010FR\u0014\u0010J\u001a\u00020H8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b@\u0010I¨\u0006K"}, d2 = {"Landroidx/room/support/b;", "", "", "timeoutAmount", "Ljava/util/concurrent/TimeUnit;", "timeUnit", "Landroidx/room/support/b$b;", "watch", "<init>", "(JLjava/util/concurrent/TimeUnit;Landroidx/room/support/b$b;)V", "", "e", "()V", "Lv3/e;", "delegateOpenHelper", "n", "(Lv3/e;)V", "Lkotlinx/coroutines/r0;", "coroutineScope", "m", "(Lkotlinx/coroutines/r0;)V", "V", "Lkotlin/Function1;", "Lv3/d;", "block", "h", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "l", "()Lv3/d;", "g", "f", "Lkotlin/Function0;", "onAutoClose", "p", "(Lkotlin/jvm/functions/Function0;)V", "a", "Landroidx/room/support/b$b;", "b", "Lv3/e;", "c", "Lkotlinx/coroutines/r0;", "d", "Lkotlin/jvm/functions/Function0;", "onAutoCloseCallback", "Ljava/lang/Object;", "lock", "J", "autoCloseTimeoutInMs", "Ljava/util/concurrent/atomic/AtomicInteger;", "Ljava/util/concurrent/atomic/AtomicInteger;", "referenceCount", "Ljava/util/concurrent/atomic/AtomicLong;", "Ljava/util/concurrent/atomic/AtomicLong;", "lastDecrementRefCountTimeStamp", "i", "Lv3/d;", "j", "q", "(Lv3/d;)V", "delegateDatabase", "", "Z", "manuallyClosed", "Lkotlinx/coroutines/m2;", "k", "Lkotlinx/coroutines/m2;", "autoCloseJob", "o", "()Z", "isActive", "()Lkotlin/jvm/functions/Function0;", "autoCloseCallbackForTest", "", "()I", "refCountForTest", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAutoCloser.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutoCloser.android.kt\nandroidx/room/support/AutoCloser\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,221:1\n1#2:222\n*E\n"})
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final InterfaceC0587b f62623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private v3.e f62624b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private r0 f62625c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private Function0<Unit> f62626d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final Object f62627e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f62628f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final AtomicInteger f62629g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private AtomicLong f62630h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    @androidx.annotation.b0("lock")
    private v3.d f62631i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f62632j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.m
    private m2 f62633k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    public static final String f62622m = "https://issuetracker.google.com/issues/new?component=413107&template=1096568";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    public static final a f62621l = new a();

    /* JADX INFO: compiled from: AutoCloser.android.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/room/support/b$a;", "", "<init>", "()V", "", "BUG_LINK", "Ljava/lang/String;", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: renamed from: androidx.room.support.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoCloser.android.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, d2 = {"Landroidx/room/support/b$b;", "", "", "a", "()J", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface InterfaceC0587b {
        long a();
    }

    /* JADX INFO: compiled from: AutoCloser.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.support.AutoCloser$decrementCountAndScheduleClose$2", f = "AutoCloser.android.kt", i = {}, l = {org.objectweb.asm.w.f117646b3}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f62634a;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new c(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f62634a;
            if (i10 == 0) {
                ResultKt.n(obj);
                long j10 = b.this.f62628f;
                this.f62634a = 1;
                if (c1.b(j10, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            b.this.e();
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
            return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public b(long j10, @qd.l TimeUnit timeUnit, @qd.l InterfaceC0587b watch) {
        Intrinsics.p(timeUnit, "timeUnit");
        Intrinsics.p(watch, "watch");
        this.f62623a = watch;
        this.f62627e = new Object();
        this.f62628f = timeUnit.toMillis(j10);
        this.f62629g = new AtomicInteger(0);
        this.f62630h = new AtomicLong(watch.a());
    }

    public static long a() {
        return SystemClock.uptimeMillis();
    }

    private static final long b() {
        return SystemClock.uptimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        synchronized (this.f62627e) {
            try {
                if (this.f62623a.a() - this.f62630h.get() < this.f62628f) {
                    return;
                }
                if (this.f62629g.get() != 0) {
                    return;
                }
                Function0<Unit> function0 = this.f62626d;
                if (function0 == null) {
                    throw new IllegalStateException("onAutoCloseCallback is null but it should  have been set before use. Please file a bug against Room at: https://issuetracker.google.com/issues/new?component=413107&template=1096568");
                }
                function0.invoke();
                v3.d dVar = this.f62631i;
                if (dVar != null && dVar.isOpen()) {
                    dVar.close();
                }
                this.f62631i = null;
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f() {
        synchronized (this.f62627e) {
            try {
                this.f62632j = true;
                m2 m2Var = this.f62633k;
                if (m2Var != null) {
                    m2.a.b(m2Var, null, 1, null);
                }
                this.f62633k = null;
                v3.d dVar = this.f62631i;
                if (dVar != null) {
                    dVar.close();
                }
                this.f62631i = null;
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g() {
        int iDecrementAndGet = this.f62629g.decrementAndGet();
        if (iDecrementAndGet < 0) {
            throw new IllegalStateException("Unbalanced reference count.");
        }
        this.f62630h.set(this.f62623a.a());
        if (iDecrementAndGet == 0) {
            r0 r0Var = this.f62625c;
            if (r0Var != null) {
                this.f62633k = kotlinx.coroutines.k.f(r0Var, null, null, new c(null), 3, null);
            } else {
                Intrinsics.S("coroutineScope");
                throw null;
            }
        }
    }

    public final <V> V h(@qd.l Function1<? super v3.d, ? extends V> block) {
        Intrinsics.p(block, "block");
        try {
            return block.invoke(l());
        } finally {
            g();
        }
    }

    @qd.m
    public final Function0<Unit> i() {
        return this.f62626d;
    }

    @qd.m
    public final v3.d j() {
        return this.f62631i;
    }

    public final int k() {
        return this.f62629g.get();
    }

    @qd.l
    public final v3.d l() {
        m2 m2Var = this.f62633k;
        if (m2Var != null) {
            m2.a.b(m2Var, null, 1, null);
        }
        this.f62633k = null;
        this.f62629g.incrementAndGet();
        if (this.f62632j) {
            throw new IllegalStateException("Attempting to open already closed database.");
        }
        synchronized (this.f62627e) {
            v3.d dVar = this.f62631i;
            if (dVar != null && dVar.isOpen()) {
                return dVar;
            }
            v3.e eVar = this.f62624b;
            if (eVar == null) {
                Intrinsics.S("delegateOpenHelper");
                throw null;
            }
            v3.d writableDatabase = eVar.getWritableDatabase();
            this.f62631i = writableDatabase;
            return writableDatabase;
        }
    }

    public final void m(@qd.l r0 coroutineScope) {
        Intrinsics.p(coroutineScope, "coroutineScope");
        this.f62625c = coroutineScope;
    }

    public final void n(@qd.l v3.e delegateOpenHelper) {
        Intrinsics.p(delegateOpenHelper, "delegateOpenHelper");
        if (delegateOpenHelper instanceof p) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this.f62624b = delegateOpenHelper;
    }

    public final boolean o() {
        return !this.f62632j;
    }

    public final void p(@qd.l Function0<Unit> onAutoClose) {
        Intrinsics.p(onAutoClose, "onAutoClose");
        this.f62626d = onAutoClose;
    }

    public final void q(@qd.m v3.d dVar) {
        this.f62631i = dVar;
    }

    public /* synthetic */ b(long j10, TimeUnit timeUnit, InterfaceC0587b interfaceC0587b, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, timeUnit, (i10 & 4) != 0 ? new androidx.room.support.a() : interfaceC0587b);
    }
}
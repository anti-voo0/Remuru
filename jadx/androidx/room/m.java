package androidx.room;

import android.os.CancellationSignal;
import androidx.annotation.c1;
import androidx.room.m;
import java.util.concurrent.Callable;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.m2;

/* JADX INFO: compiled from: CoroutinesRoom.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Landroidx/room/m;", "", "<init>", "()V", "a", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f62421a = new a();

    /* JADX INFO: compiled from: CoroutinesRoom.android.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0087@¢\u0006\u0004\b\u000b\u0010\fJ>\u0010\u000f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0087@¢\u0006\u0004\b\u000f\u0010\u0010JL\u0010\u0016\u001a\r\u0012\t\u0012\u00078\u0000¢\u0006\u0002\b\u00150\u0014\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0007¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Landroidx/room/m$a;", "", "<init>", "()V", "R", "Landroidx/room/u1;", "db", "", "inTransaction", "Ljava/util/concurrent/Callable;", "callable", "e", "(Landroidx/room/u1;ZLjava/util/concurrent/Callable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/os/CancellationSignal;", "cancellationSignal", "d", "(Landroidx/room/u1;ZLandroid/os/CancellationSignal;Ljava/util/concurrent/Callable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "", "tableNames", "Lkotlinx/coroutines/flow/i;", "Lkotlin/jvm/JvmSuppressWildcards;", "b", "(Landroidx/room/u1;Z[Ljava/lang/String;Ljava/util/concurrent/Callable;)Lkotlinx/coroutines/flow/i;", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCoroutinesRoom.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutinesRoom.android.kt\nandroidx/room/CoroutinesRoom$Companion\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,93:1\n318#2,11:94\n*S KotlinDebug\n*F\n+ 1 CoroutinesRoom.android.kt\nandroidx/room/CoroutinesRoom$Companion\n*L\n65#1:94,11\n*E\n"})
    public static final class a {

        /* JADX INFO: renamed from: androidx.room.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CoroutinesRoom.android.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "androidx.room.CoroutinesRoom$Companion", f = "CoroutinesRoom.android.kt", i = {0}, l = {48, 49}, m = "execute", n = {"callable"}, s = {"L$0"})
        static final class C0582a<R> extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f62422a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f62423b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f62425d;

            C0582a(Continuation<? super C0582a> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @qd.m
            public final Object invokeSuspend(@qd.l Object obj) {
                this.f62423b = obj;
                this.f62425d |= Integer.MIN_VALUE;
                return a.this.e(null, false, null, this);
            }
        }

        /* JADX INFO: Add missing generic type declarations: [R] */
        /* JADX INFO: compiled from: CoroutinesRoom.android.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00018\u00008\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "Lkotlinx/coroutines/r0;", "kotlin.jvm.PlatformType", "<anonymous>"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.room.CoroutinesRoom$Companion$execute$2", f = "CoroutinesRoom.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class b<R> extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super R>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f62426a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Callable<R> f62427b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(Callable<R> callable, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f62427b = callable;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f62427b, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.f62426a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return this.f62427b.call();
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super R> continuation) {
                return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: compiled from: CoroutinesRoom.android.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "androidx.room.CoroutinesRoom$Companion", f = "CoroutinesRoom.android.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {64, org.objectweb.asm.w.G1}, m = "execute", n = {"db", "cancellationSignal", "callable", "db", "cancellationSignal", "callable", "context"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"})
        static final class c<R> extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f62428a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f62429b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            Object f62430c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            Object f62431d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            /* synthetic */ Object f62432e;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            int f62434g;

            c(Continuation<? super c> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @qd.m
            public final Object invokeSuspend(@qd.l Object obj) {
                this.f62432e = obj;
                this.f62434g |= Integer.MIN_VALUE;
                return a.this.d(null, false, null, null, this);
            }
        }

        /* JADX INFO: compiled from: CoroutinesRoom.android.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class d implements Function1<Throwable, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ CancellationSignal f62435a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.m2 f62436b;

            d(CancellationSignal cancellationSignal, kotlinx.coroutines.m2 m2Var) {
                this.f62435a = cancellationSignal;
                this.f62436b = m2Var;
            }

            public final void d(Throwable th) {
                CancellationSignal cancellationSignal = this.f62435a;
                if (cancellationSignal != null) {
                    cancellationSignal.cancel();
                }
                m2.a.b(this.f62436b, null, 1, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                d(th);
                return Unit.f107790a;
            }
        }

        /* JADX INFO: compiled from: CoroutinesRoom.android.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.room.CoroutinesRoom$Companion$execute$4$job$1", f = "CoroutinesRoom.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class e extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f62437a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Callable<R> f62438b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.n<R> f62439c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            e(Callable<R> callable, kotlinx.coroutines.n<? super R> nVar, Continuation<? super e> continuation) {
                super(2, continuation);
                this.f62438b = callable;
                this.f62439c = nVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new e(this.f62438b, this.f62439c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.f62437a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                try {
                    Object objCall = this.f62438b.call();
                    Continuation continuation = this.f62439c;
                    Result.Companion companion = Result.f107742b;
                    continuation.resumeWith(objCall);
                } catch (Throwable th) {
                    Continuation continuation2 = this.f62439c;
                    Result.Companion companion2 = Result.f107742b;
                    continuation2.resumeWith(ResultKt.a(th));
                }
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((e) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object c(Callable callable, u3.c it) {
            Intrinsics.p(it, "it");
            return callable.call();
        }

        @Deprecated(message = "No longer called by generated implementation")
        @JvmStatic
        @qd.l
        public final <R> kotlinx.coroutines.flow.i<R> b(@qd.l u1 db2, boolean z10, @qd.l String[] tableNames, @qd.l final Callable<R> callable) {
            Intrinsics.p(db2, "db");
            Intrinsics.p(tableNames, "tableNames");
            Intrinsics.p(callable, "callable");
            return androidx.room.coroutines.l.a(db2, z10, tableNames, new Function1() { // from class: androidx.room.l
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return m.a.c(callable, (u3.c) obj);
                }
            });
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
        @Deprecated(message = "No longer called by generated implementation")
        @JvmStatic
        @qd.m
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final <R> Object d(@qd.l u1 u1Var, boolean z10, @qd.m CancellationSignal cancellationSignal, @qd.l Callable<R> callable, @qd.l Continuation<? super R> continuation) {
            c cVar;
            CancellationSignal cancellationSignal2;
            Callable<R> callable2;
            Object objF;
            u1 u1Var2 = u1Var;
            if (continuation instanceof c) {
                cVar = (c) continuation;
                int i10 = cVar.f62434g;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    cVar.f62434g = i10 - Integer.MIN_VALUE;
                } else {
                    cVar = new c(continuation);
                }
            }
            Object obj = cVar.f62432e;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = cVar.f62434g;
            if (i11 == 0) {
                ResultKt.n(obj);
                if (u1Var2.Z() && u1Var2.R()) {
                    return callable.call();
                }
                cVar.f62428a = u1Var2;
                cancellationSignal2 = cancellationSignal;
                cVar.f62429b = cancellationSignal2;
                callable2 = callable;
                cVar.f62430c = callable2;
                cVar.f62434g = 1;
                objF = androidx.room.util.c.f(u1Var2, z10, cVar);
                if (objF != coroutineSingletons) {
                }
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return obj;
            }
            Callable<R> callable3 = (Callable) cVar.f62430c;
            CancellationSignal cancellationSignal3 = (CancellationSignal) cVar.f62429b;
            u1 u1Var3 = (u1) cVar.f62428a;
            ResultKt.n(obj);
            callable2 = callable3;
            u1Var2 = u1Var3;
            objF = obj;
            cancellationSignal2 = cancellationSignal3;
            CoroutineContext coroutineContext = (CoroutineContext) objF;
            cVar.f62428a = u1Var2;
            cVar.f62429b = cancellationSignal2;
            cVar.f62430c = callable2;
            cVar.f62431d = coroutineContext;
            cVar.f62434g = 2;
            kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(cVar), 1);
            pVar.j0();
            pVar.Y(new d(cancellationSignal2, kotlinx.coroutines.k.f(u1Var2.w(), coroutineContext, null, new e(callable2, pVar, null), 2, null)));
            Object objX = pVar.x();
            return objX == coroutineSingletons ? coroutineSingletons : objX;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Deprecated(message = "No longer called by generated implementation")
        @JvmStatic
        @qd.m
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final <R> Object e(@qd.l u1 u1Var, boolean z10, @qd.l Callable<R> callable, @qd.l Continuation<? super R> continuation) {
            C0582a c0582a;
            if (continuation instanceof C0582a) {
                c0582a = (C0582a) continuation;
                int i10 = c0582a.f62425d;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c0582a.f62425d = i10 - Integer.MIN_VALUE;
                } else {
                    c0582a = new C0582a(continuation);
                }
            }
            Object objF = c0582a.f62423b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = c0582a.f62425d;
            if (i11 == 0) {
                ResultKt.n(objF);
                if (u1Var.Z() && u1Var.R()) {
                    return callable.call();
                }
                c0582a.f62422a = callable;
                c0582a.f62425d = 1;
                objF = androidx.room.util.c.f(u1Var, z10, c0582a);
                if (objF != coroutineSingletons) {
                }
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(objF);
                return objF;
            }
            callable = (Callable) c0582a.f62422a;
            ResultKt.n(objF);
            b bVar = new b(callable, null);
            c0582a.f62422a = null;
            c0582a.f62425d = 2;
            Object objH = kotlinx.coroutines.i.h((CoroutineContext) objF, bVar, c0582a);
            return objH == coroutineSingletons ? coroutineSingletons : objH;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    private m() {
    }

    @Deprecated(message = "No longer called by generated implementation")
    @JvmStatic
    @qd.l
    public static final <R> kotlinx.coroutines.flow.i<R> a(@qd.l u1 u1Var, boolean z10, @qd.l String[] strArr, @qd.l Callable<R> callable) {
        return f62421a.b(u1Var, z10, strArr, callable);
    }

    @Deprecated(message = "No longer called by generated implementation")
    @JvmStatic
    @qd.m
    public static final <R> Object b(@qd.l u1 u1Var, boolean z10, @qd.m CancellationSignal cancellationSignal, @qd.l Callable<R> callable, @qd.l Continuation<? super R> continuation) {
        return f62421a.d(u1Var, z10, cancellationSignal, callable, continuation);
    }

    @Deprecated(message = "No longer called by generated implementation")
    @JvmStatic
    @qd.m
    public static final <R> Object c(@qd.l u1 u1Var, boolean z10, @qd.l Callable<R> callable, @qd.l Continuation<? super R> continuation) {
        return f62421a.e(u1Var, z10, callable, continuation);
    }
}
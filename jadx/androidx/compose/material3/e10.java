package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SnackbarHost.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.a9
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0018\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J8\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R/\u0010\u001d\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00168F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Landroidx/compose/material3/e10;", "", "<init>", "()V", "", "message", "actionLabel", "", "withDismissAction", "Landroidx/compose/material3/v00;", "duration", "Landroidx/compose/material3/n10;", "e", "(Ljava/lang/String;Ljava/lang/String;ZLandroidx/compose/material3/v00;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/material3/o10;", "visuals", "d", "(Landroidx/compose/material3/o10;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/sync/a;", "a", "Lkotlinx/coroutines/sync/a;", "mutex", "Landroidx/compose/material3/t00;", "<set-?>", "b", "Landroidx/compose/runtime/e5;", "()Landroidx/compose/material3/t00;", "c", "(Landroidx/compose/material3/t00;)V", "currentSnackbarData", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnackbarHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnackbarHost.kt\nandroidx/compose/material3/SnackbarHostState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 4 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,423:1\n85#2:424\n117#2,2:425\n116#3,7:427\n124#3:445\n318#4,11:434\n*S KotlinDebug\n*F\n+ 1 SnackbarHost.kt\nandroidx/compose/material3/SnackbarHostState\n*L\n72#1:424\n72#1:425,2\n126#1:427,7\n126#1:445\n128#1:434,11\n*E\n"})
public final class e10 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f21544c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.sync.a f21545a = kotlinx.coroutines.sync.g.b(false, 1, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f21546b = androidx.compose.runtime.y8.g(null, null, 2, null);

    /* JADX INFO: compiled from: SnackbarHost.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Landroidx/compose/material3/e10$a;", "Landroidx/compose/material3/t00;", "Landroidx/compose/material3/o10;", "visuals", "Lkotlinx/coroutines/n;", "Landroidx/compose/material3/n10;", "continuation", "<init>", "(Landroidx/compose/material3/o10;Lkotlinx/coroutines/n;)V", "", "c", "()V", "dismiss", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Landroidx/compose/material3/o10;", "()Landroidx/compose/material3/o10;", "b", "Lkotlinx/coroutines/n;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class a implements t00 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final o10 f21547a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final kotlinx.coroutines.n<n10> f21548b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@qd.l o10 o10Var, @qd.l kotlinx.coroutines.n<? super n10> nVar) {
            this.f21547a = o10Var;
            this.f21548b = nVar;
        }

        @Override // androidx.compose.material3.t00
        @qd.l
        public o10 a() {
            return this.f21547a;
        }

        @Override // androidx.compose.material3.t00
        public void c() {
            if (this.f21548b.isActive()) {
                kotlinx.coroutines.n<n10> nVar = this.f21548b;
                Result.Companion companion = Result.f107742b;
                nVar.resumeWith(n10.ActionPerformed);
            }
        }

        @Override // androidx.compose.material3.t00
        public void dismiss() {
            if (this.f21548b.isActive()) {
                kotlinx.coroutines.n<n10> nVar = this.f21548b;
                Result.Companion companion = Result.f107742b;
                nVar.resumeWith(n10.Dismissed);
            }
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.g(this.f21547a, aVar.f21547a) && Intrinsics.g(this.f21548b, aVar.f21548b);
        }

        public int hashCode() {
            return this.f21548b.hashCode() + (this.f21547a.hashCode() * 31);
        }
    }

    /* JADX INFO: compiled from: SnackbarHost.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u001a\u001a\u0004\b\u0015\u0010\u001b¨\u0006\u001c"}, d2 = {"Landroidx/compose/material3/e10$b;", "Landroidx/compose/material3/o10;", "", "message", "actionLabel", "", "withDismissAction", "Landroidx/compose/material3/v00;", "duration", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLandroidx/compose/material3/v00;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "b", "d", "c", "Z", "()Z", "Landroidx/compose/material3/v00;", "()Landroidx/compose/material3/v00;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class b implements o10 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final String f21549a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.m
        private final String f21550b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f21551c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private final v00 f21552d;

        public b(@qd.l String str, @qd.m String str2, boolean z10, @qd.l v00 v00Var) {
            this.f21549a = str;
            this.f21550b = str2;
            this.f21551c = z10;
            this.f21552d = v00Var;
        }

        @Override // androidx.compose.material3.o10
        @qd.l
        public String a() {
            return this.f21549a;
        }

        @Override // androidx.compose.material3.o10
        @qd.l
        public v00 b() {
            return this.f21552d;
        }

        @Override // androidx.compose.material3.o10
        public boolean c() {
            return this.f21551c;
        }

        @Override // androidx.compose.material3.o10
        @qd.m
        public String d() {
            return this.f21550b;
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.g(this.f21549a, bVar.f21549a) && Intrinsics.g(this.f21550b, bVar.f21550b) && this.f21551c == bVar.f21551c && this.f21552d == bVar.f21552d;
        }

        public int hashCode() {
            int iHashCode = this.f21549a.hashCode() * 31;
            String str = this.f21550b;
            return this.f21552d.hashCode() + androidx.compose.animation.y2.a(this.f21551c, (iHashCode + (str != null ? str.hashCode() : 0)) * 31, 31);
        }
    }

    /* JADX INFO: compiled from: SnackbarHost.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material3.SnackbarHostState", f = "SnackbarHost.kt", i = {0, 0, 1, 1, 1}, l = {428, 431}, m = "showSnackbar", n = {"visuals", "$this$withLock_u24default$iv", "visuals", "$this$withLock_u24default$iv", "$completion$iv"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"})
    static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f21553a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f21554b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f21555c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f21556d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f21558f;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f21556d = obj;
            this.f21558f |= Integer.MIN_VALUE;
            return e10.this.d(null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(t00 t00Var) {
        this.f21546b.setValue(t00Var);
    }

    public static /* synthetic */ Object f(e10 e10Var, String str, String str2, boolean z10, v00 v00Var, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        String str3 = str2;
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        boolean z11 = z10;
        if ((i10 & 8) != 0) {
            v00Var = str3 == null ? v00.Short : v00.Indefinite;
        }
        return e10Var.e(str, str3, z11, v00Var, continuation);
    }

    @qd.m
    public final t00 b() {
        return (t00) this.f21546b.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(@qd.l o10 o10Var, @qd.l Continuation<? super n10> continuation) {
        c cVar;
        kotlinx.coroutines.sync.a aVar;
        o10 o10Var2;
        Throwable th;
        kotlinx.coroutines.sync.a aVar2;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i10 = cVar.f21558f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f21558f = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        }
        Object obj = cVar.f21556d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = cVar.f21558f;
        try {
            try {
                if (i11 == 0) {
                    ResultKt.n(obj);
                    aVar = this.f21545a;
                    cVar.f21553a = o10Var;
                    cVar.f21554b = aVar;
                    cVar.f21558f = 1;
                    o10Var2 = o10Var;
                    if (aVar.h(null, cVar) != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                }
                if (i11 != 1) {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aVar2 = (kotlinx.coroutines.sync.a) cVar.f21554b;
                    try {
                        ResultKt.n(obj);
                        c(null);
                        aVar2.i(null);
                        return obj;
                    } catch (Throwable th2) {
                        th = th2;
                        c(null);
                        throw th;
                    }
                }
                kotlinx.coroutines.sync.a aVar3 = (kotlinx.coroutines.sync.a) cVar.f21554b;
                o10 o10Var3 = (o10) cVar.f21553a;
                ResultKt.n(obj);
                aVar = aVar3;
                o10Var2 = o10Var3;
                cVar.f21553a = o10Var2;
                cVar.f21554b = aVar;
                cVar.f21555c = cVar;
                cVar.f21558f = 2;
                kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(cVar), 1);
                pVar.j0();
                c(new a(o10Var2, pVar));
                Object objX = pVar.x();
                if (objX != coroutineSingletons) {
                    kotlinx.coroutines.sync.a aVar4 = aVar;
                    obj = objX;
                    aVar2 = aVar4;
                    c(null);
                    aVar2.i(null);
                    return obj;
                }
                return coroutineSingletons;
            } catch (Throwable th3) {
                th = th3;
                c(null);
                throw th;
            }
        } catch (Throwable th4) {
            o10Var.i(null);
            throw th4;
        }
    }

    @qd.m
    public final Object e(@qd.l String str, @qd.m String str2, boolean z10, @qd.l v00 v00Var, @qd.l Continuation<? super n10> continuation) {
        return d(new b(str, str2, z10, v00Var), continuation);
    }
}
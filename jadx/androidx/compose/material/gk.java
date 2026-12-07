package androidx.compose.material;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SnackbarHost.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.a9
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR/\u0010\u0017\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00108F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Landroidx/compose/material/gk;", "", "<init>", "()V", "", "message", "actionLabel", "Landroidx/compose/material/vj;", "duration", "Landroidx/compose/material/wk;", "d", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/material/vj;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/sync/a;", "a", "Lkotlinx/coroutines/sync/a;", "mutex", "Landroidx/compose/material/tj;", "<set-?>", "b", "Landroidx/compose/runtime/e5;", "()Landroidx/compose/material/tj;", "c", "(Landroidx/compose/material/tj;)V", "currentSnackbarData", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnackbarHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnackbarHost.kt\nandroidx/compose/material/SnackbarHostState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 4 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,362:1\n85#2:363\n117#2,2:364\n116#3,8:366\n125#3:385\n351#4,11:374\n*S KotlinDebug\n*F\n+ 1 SnackbarHost.kt\nandroidx/compose/material/SnackbarHostState\n*L\n73#1:363\n73#1:364,2\n103#1:366,8\n103#1:385\n105#1:374,11\n*E\n"})
public final class gk {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f17323c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.sync.a f17324a = kotlinx.coroutines.sync.g.b(false, 1, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f17325b = androidx.compose.runtime.y8.g(null, null, 2, null);

    /* JADX INFO: compiled from: SnackbarHost.kt */
    @androidx.compose.runtime.a9
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\b\u0003\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0011\u001a\u0004\b\u0014\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u0015\u001a\u0004\b\u0013\u0010\u0016R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0017¨\u0006\u0018"}, d2 = {"Landroidx/compose/material/gk$a;", "Landroidx/compose/material/tj;", "", "message", "actionLabel", "Landroidx/compose/material/vj;", "duration", "Lkotlinx/coroutines/n;", "Landroidx/compose/material/wk;", "continuation", "<init>", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/material/vj;Lkotlinx/coroutines/n;)V", "", "c", "()V", "dismiss", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "b", "d", "Landroidx/compose/material/vj;", "()Landroidx/compose/material/vj;", "Lkotlinx/coroutines/n;", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class a implements tj {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final String f17326a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.m
        private final String f17327b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private final vj f17328c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private final kotlinx.coroutines.n<wk> f17329d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@qd.l String str, @qd.m String str2, @qd.l vj vjVar, @qd.l kotlinx.coroutines.n<? super wk> nVar) {
            this.f17326a = str;
            this.f17327b = str2;
            this.f17328c = vjVar;
            this.f17329d = nVar;
        }

        @Override // androidx.compose.material.tj
        @qd.l
        public String a() {
            return this.f17326a;
        }

        @Override // androidx.compose.material.tj
        @qd.l
        public vj b() {
            return this.f17328c;
        }

        @Override // androidx.compose.material.tj
        public void c() {
            if (this.f17329d.isActive()) {
                kotlinx.coroutines.n<wk> nVar = this.f17329d;
                Result.Companion companion = Result.f107742b;
                nVar.resumeWith(wk.ActionPerformed);
            }
        }

        @Override // androidx.compose.material.tj
        @qd.m
        public String d() {
            return this.f17327b;
        }

        @Override // androidx.compose.material.tj
        public void dismiss() {
            if (this.f17329d.isActive()) {
                kotlinx.coroutines.n<wk> nVar = this.f17329d;
                Result.Companion companion = Result.f107742b;
                nVar.resumeWith(wk.Dismissed);
            }
        }
    }

    /* JADX INFO: compiled from: SnackbarHost.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material.SnackbarHostState", f = "SnackbarHost.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {368, 371}, m = "showSnackbar", n = {"message", "actionLabel", "duration", "$this$withLock_u24default$iv", "message", "actionLabel", "duration", "$this$withLock_u24default$iv", "$completion$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4"}, v = 1)
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f17330a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f17331b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f17332c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f17333d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f17334e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        /* synthetic */ Object f17335f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f17337h;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f17335f = obj;
            this.f17337h |= Integer.MIN_VALUE;
            return gk.this.d(null, null, null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(tj tjVar) {
        this.f17325b.setValue(tjVar);
    }

    public static /* synthetic */ Object e(gk gkVar, String str, String str2, vj vjVar, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        if ((i10 & 4) != 0) {
            vjVar = vj.Short;
        }
        return gkVar.d(str, str2, vjVar, continuation);
    }

    @qd.m
    public final tj b() {
        return (tj) this.f17325b.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(@qd.l String str, @qd.m String str2, @qd.l vj vjVar, @qd.l Continuation<? super wk> continuation) {
        b bVar;
        kotlinx.coroutines.sync.a aVar;
        String str3;
        kotlinx.coroutines.sync.a aVar2;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f17337h;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f17337h = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        }
        Object obj = bVar.f17335f;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = bVar.f17337h;
        try {
            try {
                if (i11 == 0) {
                    ResultKt.n(obj);
                    aVar = this.f17324a;
                    bVar.f17330a = str;
                    bVar.f17331b = str2;
                    bVar.f17332c = vjVar;
                    bVar.f17333d = aVar;
                    bVar.f17337h = 1;
                    str3 = str;
                    if (aVar.h(null, bVar) != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                }
                if (i11 != 1) {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aVar2 = (kotlinx.coroutines.sync.a) bVar.f17333d;
                    try {
                        ResultKt.n(obj);
                        c(null);
                        aVar2.i(null);
                        return obj;
                    } catch (Throwable th) {
                        th = th;
                        c(null);
                        throw th;
                    }
                }
                kotlinx.coroutines.sync.a aVar3 = (kotlinx.coroutines.sync.a) bVar.f17333d;
                vjVar = (vj) bVar.f17332c;
                str2 = (String) bVar.f17331b;
                String str4 = (String) bVar.f17330a;
                ResultKt.n(obj);
                aVar = aVar3;
                str3 = str4;
                bVar.f17330a = str3;
                bVar.f17331b = str2;
                bVar.f17332c = vjVar;
                bVar.f17333d = aVar;
                bVar.f17334e = bVar;
                bVar.f17337h = 2;
                kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(bVar), 1);
                pVar.j0();
                c(new a(str3, str2, vjVar, pVar));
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
            } catch (Throwable th2) {
                th = th2;
                c(null);
                throw th;
            }
        } catch (Throwable th3) {
            str.i(null);
            throw th3;
        }
    }
}
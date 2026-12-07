package androidx.compose.ui.input.nestedscroll;

import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.unit.d0;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.r0;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: NestedScrollModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\rH\u0086@¢\u0006\u0004\b\u000e\u0010\u000fJ \u0010\u0010\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\rH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0018\u001a\u0004\u0018\u00010\u00128\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u001b\u001a\u0004\u0018\u00010\u00128\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R*\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u001c8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010)\u001a\u0004\u0018\u00010\u001d8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\b\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0011\u0010+\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b*\u0010&R\u0016\u0010/\u001a\u0004\u0018\u00010,8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00060"}, d2 = {"Landroidx/compose/ui/input/nestedscroll/b;", "", "<init>", "()V", "Lo0/g;", "available", "Landroidx/compose/ui/input/nestedscroll/g;", "source", "d", "(JI)J", "consumed", "b", "(JJI)J", "Landroidx/compose/ui/unit/d0;", "c", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/input/nestedscroll/e;", "Landroidx/compose/ui/input/nestedscroll/e;", "h", "()Landroidx/compose/ui/input/nestedscroll/e;", "m", "(Landroidx/compose/ui/input/nestedscroll/e;)V", "nestedScrollNode", "g", "l", "lastKnownParentNode", "Lkotlin/Function0;", "Lkotlinx/coroutines/r0;", "Lkotlin/jvm/functions/Function0;", "e", "()Lkotlin/jvm/functions/Function0;", "k", "(Lkotlin/jvm/functions/Function0;)V", "calculateNestedScrollScope", "Lkotlinx/coroutines/r0;", "j", "()Lkotlinx/coroutines/r0;", "n", "(Lkotlinx/coroutines/r0;)V", "scope", "f", "coroutineScope", "Landroidx/compose/ui/input/nestedscroll/a;", "i", "()Landroidx/compose/ui/input/nestedscroll/a;", "parent", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f33729e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @m
    private e f33730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @m
    private e f33731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private Function0<? extends r0> f33732c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @m
    private r0 f33733d;

    /* JADX INFO: compiled from: NestedScrollModifier.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlinx/coroutines/r0;", "d", "()Lkotlinx/coroutines/r0;"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function0<r0> {
        a() {
            super(0);
        }

        public final r0 d() {
            return b.this.j();
        }

        @Override // kotlin.jvm.functions.Function0
        public r0 invoke() {
            return b.this.j();
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.input.nestedscroll.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: NestedScrollModifier.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher", f = "NestedScrollModifier.kt", i = {}, l = {222, 224}, m = "dispatchPostFling-RZ2iAVY", n = {}, s = {}, v = 1)
    static final class C0243b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f33735a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f33737c;

        C0243b(Continuation<? super C0243b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @m
        public final Object invokeSuspend(@l Object obj) {
            this.f33735a = obj;
            this.f33737c |= Integer.MIN_VALUE;
            return b.this.a(0L, 0L, this);
        }
    }

    /* JADX INFO: compiled from: NestedScrollModifier.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher", f = "NestedScrollModifier.kt", i = {}, l = {199}, m = "dispatchPreFling-QWom1Mo", n = {}, s = {}, v = 1)
    static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f33738a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f33740c;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @m
        public final Object invokeSuspend(@l Object obj) {
            this.f33738a = obj;
            this.f33740c |= Integer.MIN_VALUE;
            return b.this.c(0L, this);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x004d, code lost:
    
        if (r12 == r0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0072, code lost:
    
        if (r12 == r0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0074, code lost:
    
        return r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(long j10, long j11, @l Continuation<? super d0> continuation) {
        C0243b c0243b;
        long jV;
        if (continuation instanceof C0243b) {
            c0243b = (C0243b) continuation;
            int i10 = c0243b.f33737c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0243b.f33737c = i10 - Integer.MIN_VALUE;
            } else {
                c0243b = new C0243b(continuation);
            }
        }
        C0243b c0243b2 = c0243b;
        Object objM0 = c0243b2.f33735a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = c0243b2.f33737c;
        if (i11 == 0) {
            ResultKt.n(objM0);
            if (i() == null) {
                e eVar = this.f33731b;
                if (eVar != null) {
                    c0243b2.f33737c = 1;
                    objM0 = eVar.M0(j10, j11, c0243b2);
                } else {
                    d0.f37227b.getClass();
                    jV = d0.f37228c;
                }
            } else {
                androidx.compose.ui.input.nestedscroll.a aVarI = i();
                if (aVarI != null) {
                    c0243b2.f33737c = 2;
                    objM0 = ((e) aVarI).M0(j10, j11, c0243b2);
                } else {
                    d0.f37227b.getClass();
                    jV = d0.f37228c;
                }
            }
        } else if (i11 == 1) {
            ResultKt.n(objM0);
            jV = ((d0) objM0).v();
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(objM0);
            jV = ((d0) objM0).v();
        }
        return d0.b(jV);
    }

    public final long b(long j10, long j11, int i10) {
        androidx.compose.ui.input.nestedscroll.a aVarI = i();
        if (aVarI != null) {
            return ((e) aVarI).L2(j10, j11, i10);
        }
        o0.g.f114490b.getClass();
        return o0.g.f114491c;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(long j10, @l Continuation<? super d0> continuation) {
        c cVar;
        long jV;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i10 = cVar.f33740c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f33740c = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        }
        Object objK5 = cVar.f33738a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = cVar.f33740c;
        if (i11 == 0) {
            ResultKt.n(objK5);
            androidx.compose.ui.input.nestedscroll.a aVarI = i();
            if (aVarI == null) {
                d0.f37227b.getClass();
                jV = d0.f37228c;
                return d0.b(jV);
            }
            cVar.f33740c = 1;
            objK5 = ((e) aVarI).k5(j10, cVar);
            if (objK5 == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(objK5);
        }
        jV = ((d0) objK5).v();
        return d0.b(jV);
    }

    public final long d(long j10, int i10) {
        androidx.compose.ui.input.nestedscroll.a aVarI = i();
        if (aVarI != null) {
            return ((e) aVarI).ja(j10, i10);
        }
        o0.g.f114490b.getClass();
        return o0.g.f114491c;
    }

    @l
    public final Function0<r0> e() {
        return this.f33732c;
    }

    @l
    public final r0 f() {
        r0 r0VarInvoke = this.f33732c.invoke();
        if (r0VarInvoke != null) {
            return r0VarInvoke;
        }
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }

    @m
    public final e g() {
        return this.f33731b;
    }

    @m
    public final e h() {
        return this.f33730a;
    }

    @m
    public final androidx.compose.ui.input.nestedscroll.a i() {
        e eVar = this.f33730a;
        if (eVar != null) {
            return eVar.mc();
        }
        return null;
    }

    @m
    public final r0 j() {
        return this.f33733d;
    }

    public final void k(@l Function0<? extends r0> function0) {
        this.f33732c = function0;
    }

    public final void l(@m e eVar) {
        this.f33731b = eVar;
    }

    public final void m(@m e eVar) {
        this.f33730a = eVar;
    }

    public final void n(@m r0 r0Var) {
        this.f33733d = r0Var;
    }
}
package androidx.compose.ui.input.nestedscroll;

import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.g0;
import androidx.compose.ui.node.r2;
import androidx.compose.ui.node.s2;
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
import kotlinx.coroutines.s0;
import org.objectweb.asm.w;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: NestedScrollNode.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u001f\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u0019H\u0096@¢\u0006\u0004\b\u001a\u0010\u001bJ \u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u0019H\u0096@¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001e\u0010\u000eJ\u000f\u0010\u001f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001f\u0010\u000eJ!\u0010 \u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\b \u0010\bR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0016\u0010)\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R$\u00100\u001a\u0004\u0018\u00010\u00008\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001a\u00106\u001a\u0002018\u0016X\u0096\u0004¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0016\u00108\u001a\u0004\u0018\u00010\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b7\u0010$R\u001a\u0010=\u001a\u0002098BX\u0082\u0004¢\u0006\f\u0012\u0004\b<\u0010\u000e\u001a\u0004\b:\u0010;R\u0016\u0010?\u001a\u0004\u0018\u00010\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b>\u0010-¨\u0006@"}, d2 = {"Landroidx/compose/ui/input/nestedscroll/e;", "Landroidx/compose/ui/node/r2;", "Landroidx/compose/ui/input/nestedscroll/a;", "Landroidx/compose/ui/g0$d;", "connection", "Landroidx/compose/ui/input/nestedscroll/b;", "dispatcher", "<init>", "(Landroidx/compose/ui/input/nestedscroll/a;Landroidx/compose/ui/input/nestedscroll/b;)V", "newDispatcher", "", "qc", "(Landroidx/compose/ui/input/nestedscroll/b;)V", "rc", "()V", "nc", "Lo0/g;", "available", "Landroidx/compose/ui/input/nestedscroll/g;", "source", "ja", "(JI)J", "consumed", "L2", "(JJI)J", "Landroidx/compose/ui/unit/d0;", "k5", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "M0", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Pb", "Qb", "sc", "p", "Landroidx/compose/ui/input/nestedscroll/a;", "hc", "()Landroidx/compose/ui/input/nestedscroll/a;", "oc", "(Landroidx/compose/ui/input/nestedscroll/a;)V", "q", "Landroidx/compose/ui/input/nestedscroll/b;", "resolvedDispatcher", "r", "Landroidx/compose/ui/input/nestedscroll/e;", "ic", "()Landroidx/compose/ui/input/nestedscroll/e;", "pc", "(Landroidx/compose/ui/input/nestedscroll/e;)V", "lastKnownParentNode", "", "s", "Ljava/lang/Object;", "v6", "()Ljava/lang/Object;", "traverseKey", "lc", "parentConnection", "Lkotlinx/coroutines/r0;", "jc", "()Lkotlinx/coroutines/r0;", "kc", "nestedCoroutineScope", "mc", "parentNestedScrollNode", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class e extends g0.d implements r2, androidx.compose.ui.input.nestedscroll.a {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f33743t = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @l
    private androidx.compose.ui.input.nestedscroll.a f33744p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @l
    private androidx.compose.ui.input.nestedscroll.b f33745q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @m
    private e f33746r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @l
    private final Object f33747s;

    /* JADX INFO: compiled from: NestedScrollNode.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.ui.input.nestedscroll.NestedScrollNode", f = "NestedScrollNode.kt", i = {0, 0, 1}, l = {w.Z1, w.f117660e2}, m = "onPostFling-RZ2iAVY", n = {"consumed", "available", "selfConsumed"}, s = {"J$0", "J$1", "J$0"}, v = 1)
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f33748a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f33749b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f33750c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f33752e;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @m
        public final Object invokeSuspend(@l Object obj) {
            this.f33750c = obj;
            this.f33752e |= Integer.MIN_VALUE;
            return e.this.M0(0L, 0L, this);
        }
    }

    /* JADX INFO: compiled from: NestedScrollNode.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.ui.input.nestedscroll.NestedScrollNode", f = "NestedScrollNode.kt", i = {0, 1}, l = {w.S1, w.T1}, m = "onPreFling-QWom1Mo", n = {"available", "parentPreConsumed"}, s = {"J$0", "J$0"}, v = 1)
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f33753a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f33754b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f33756d;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @m
        public final Object invokeSuspend(@l Object obj) {
            this.f33754b = obj;
            this.f33756d |= Integer.MIN_VALUE;
            return e.this.k5(0L, this);
        }
    }

    /* JADX INFO: compiled from: NestedScrollNode.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlinx/coroutines/r0;", "d", "()Lkotlinx/coroutines/r0;"}, k = 3, mv = {2, 1, 0})
    static final class c extends Lambda implements Function0<r0> {
        c() {
            super(0);
        }

        public final r0 d() {
            return e.this.jc();
        }

        @Override // kotlin.jvm.functions.Function0
        public r0 invoke() {
            return e.this.jc();
        }
    }

    public e(@l androidx.compose.ui.input.nestedscroll.a aVar, @m androidx.compose.ui.input.nestedscroll.b bVar) {
        this.f33744p = aVar;
        this.f33745q = bVar == null ? new androidx.compose.ui.input.nestedscroll.b() : bVar;
        this.f33747s = "androidx.compose.ui.input.nestedscroll.NestedScrollNode";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final r0 jc() {
        e eVarMc = mc();
        r0 r0VarJc = eVarMc != null ? eVarMc.jc() : null;
        if (r0VarJc != null && s0.k(r0VarJc)) {
            return r0VarJc;
        }
        r0 r0VarJ = this.f33745q.j();
        if (r0VarJ != null) {
            return r0VarJ;
        }
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }

    private static /* synthetic */ void kc() {
    }

    private final androidx.compose.ui.input.nestedscroll.a lc() {
        if (Lb()) {
            return mc();
        }
        return null;
    }

    private final void nc() {
        if (this.f33745q.h() == this) {
            this.f33745q.m(null);
        }
    }

    private final void qc(androidx.compose.ui.input.nestedscroll.b bVar) {
        nc();
        if (bVar == null) {
            this.f33745q = new androidx.compose.ui.input.nestedscroll.b();
        } else if (!bVar.equals(this.f33745q)) {
            this.f33745q = bVar;
        }
        if (Lb()) {
            rc();
        }
    }

    private final void rc() {
        this.f33745q.m(this);
        this.f33745q.l(null);
        this.f33746r = null;
        this.f33745q.k(new c());
        this.f33745q.n(Bb());
    }

    @Override // androidx.compose.ui.input.nestedscroll.a
    public long L2(long j10, long j11, int i10) {
        long jL2;
        long jL22 = this.f33744p.L2(j10, j11, i10);
        androidx.compose.ui.input.nestedscroll.a aVarLc = lc();
        if (aVarLc != null) {
            jL2 = ((e) aVarLc).L2(o0.g.w(j10, jL22), o0.g.v(j11, jL22), i10);
        } else {
            o0.g.f114490b.getClass();
            jL2 = o0.g.f114491c;
        }
        return o0.g.w(jL22, jL2);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // androidx.compose.ui.input.nestedscroll.a
    @m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object M0(long j10, long j11, @l Continuation<? super d0> continuation) {
        a aVar;
        long j12;
        long j13;
        long jV;
        long jV2;
        long j14;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f33752e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f33752e = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        a aVar2 = aVar;
        Object objM0 = aVar2.f33750c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar2.f33752e;
        if (i11 == 0) {
            ResultKt.n(objM0);
            androidx.compose.ui.input.nestedscroll.a aVar3 = this.f33744p;
            aVar2.f33748a = j10;
            aVar2.f33749b = j11;
            aVar2.f33752e = 1;
            objM0 = aVar3.M0(j10, j11, aVar2);
            if (objM0 != coroutineSingletons) {
                j12 = j10;
                j13 = j11;
            }
            return coroutineSingletons;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j14 = aVar2.f33748a;
            ResultKt.n(objM0);
            jV2 = ((d0) objM0).v();
            jV = j14;
            return d0.b(d0.q(jV, jV2));
        }
        j13 = aVar2.f33749b;
        j12 = aVar2.f33748a;
        ResultKt.n(objM0);
        jV = ((d0) objM0).v();
        androidx.compose.ui.input.nestedscroll.a aVarLc = Lb() ? lc() : this.f33746r;
        if (aVarLc == null) {
            d0.f37227b.getClass();
            jV2 = d0.f37228c;
            return d0.b(d0.q(jV, jV2));
        }
        long jQ = d0.q(j12, jV);
        long jP = d0.p(j13, jV);
        aVar2.f33748a = jV;
        aVar2.f33752e = 2;
        objM0 = aVarLc.M0(jQ, jP, aVar2);
        if (objM0 != coroutineSingletons) {
            j14 = jV;
            jV2 = ((d0) objM0).v();
            jV = j14;
            return d0.b(d0.q(jV, jV2));
        }
        return coroutineSingletons;
    }

    @Override // androidx.compose.ui.g0.d
    public void Pb() {
        rc();
    }

    @Override // androidx.compose.ui.g0.d
    public void Qb() {
        e eVar = (e) f.b(this);
        this.f33746r = eVar;
        this.f33745q.l(eVar);
        nc();
    }

    @l
    public final androidx.compose.ui.input.nestedscroll.a hc() {
        return this.f33744p;
    }

    @m
    public final e ic() {
        return this.f33746r;
    }

    @Override // androidx.compose.ui.input.nestedscroll.a
    public long ja(long j10, int i10) {
        long jJa;
        androidx.compose.ui.input.nestedscroll.a aVarLc = lc();
        if (aVarLc != null) {
            jJa = ((e) aVarLc).ja(j10, i10);
        } else {
            o0.g.f114490b.getClass();
            jJa = o0.g.f114491c;
        }
        return o0.g.w(jJa, this.f33744p.ja(o0.g.v(j10, jJa), i10));
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004d, code lost:
    
        if (r11 == r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0072, code lost:
    
        if (r11 != r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0074, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.compose.ui.input.nestedscroll.a
    @m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object k5(long j10, @l Continuation<? super d0> continuation) {
        b bVar;
        long jV;
        long j11;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f33756d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f33756d = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        }
        Object objK5 = bVar.f33754b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = bVar.f33756d;
        if (i11 == 0) {
            ResultKt.n(objK5);
            androidx.compose.ui.input.nestedscroll.a aVarLc = lc();
            if (aVarLc != null) {
                bVar.f33753a = j10;
                bVar.f33756d = 1;
                objK5 = ((e) aVarLc).k5(j10, bVar);
            } else {
                d0.f37227b.getClass();
                jV = d0.f37228c;
                long j12 = jV;
                long j13 = j10;
                j11 = j12;
                androidx.compose.ui.input.nestedscroll.a aVar = this.f33744p;
                long jP = d0.p(j13, j11);
                bVar.f33753a = j11;
                bVar.f33756d = 2;
                objK5 = aVar.k5(jP, bVar);
            }
        } else {
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j11 = bVar.f33753a;
                ResultKt.n(objK5);
                return d0.b(d0.q(j11, ((d0) objK5).v()));
            }
            j10 = bVar.f33753a;
            ResultKt.n(objK5);
        }
        jV = ((d0) objK5).v();
        long j122 = jV;
        long j132 = j10;
        j11 = j122;
        androidx.compose.ui.input.nestedscroll.a aVar2 = this.f33744p;
        long jP2 = d0.p(j132, j11);
        bVar.f33753a = j11;
        bVar.f33756d = 2;
        objK5 = aVar2.k5(jP2, bVar);
    }

    @m
    public final e mc() {
        if (Lb()) {
            return (e) s2.b(this);
        }
        return null;
    }

    public final void oc(@l androidx.compose.ui.input.nestedscroll.a aVar) {
        this.f33744p = aVar;
    }

    public final void pc(@m e eVar) {
        this.f33746r = eVar;
    }

    public final void sc(@l androidx.compose.ui.input.nestedscroll.a aVar, @m androidx.compose.ui.input.nestedscroll.b bVar) {
        this.f33744p = aVar;
        qc(bVar);
    }

    @Override // androidx.compose.ui.node.r2
    @l
    public Object v6() {
        return this.f33747s;
    }
}
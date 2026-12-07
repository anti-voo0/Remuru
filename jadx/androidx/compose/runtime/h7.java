package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n0;

/* JADX INFO: compiled from: Effects.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u0000 \u001a2\u00020\u00012\u00020\u0002:\u0001\u000eB\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0018\u0010\u0015\u001a\u00060\u0011j\u0002`\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u000fR\u0014\u0010\u0019\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Landroidx/compose/runtime/h7;", "Lkotlinx/coroutines/r0;", "Landroidx/compose/runtime/f7;", "Lkotlin/coroutines/CoroutineContext;", "parentContext", "overlayContext", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;)V", "", "d", "()V", "j", "w", "q", "a", "Lkotlin/coroutines/CoroutineContext;", "b", "", "Landroidx/compose/runtime/platform/SynchronizedObject;", "c", "Ljava/lang/Object;", "lock", "_coroutineContext", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "e", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/RememberedCoroutineScope\n+ 2 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 3 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,629:1\n26#2:630\n33#2:635\n33#2:636\n46#3,4:631\n*S KotlinDebug\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/RememberedCoroutineScope\n*L\n464#1:630\n502#1:635\n536#1:636\n484#1:631,4\n*E\n"})
public final class h7 implements kotlinx.coroutines.r0, f7 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f30463f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final CoroutineContext f30465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final CoroutineContext f30466b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Object f30467c = this;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private volatile CoroutineContext f30468d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    public static final a f30462e = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final CoroutineContext f30464g = new n();

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/runtime/h7$a;", "", "<init>", "()V", "Lkotlin/coroutines/CoroutineContext;", "CancelledCoroutineContext", "Lkotlin/coroutines/CoroutineContext;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: CoroutineExceptionHandler.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/o0$a", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/n0;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "L", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 Effects.kt\nandroidx/compose/runtime/RememberedCoroutineScope\n*L\n1#1,48:1\n485#2,7:49\n*E\n"})
    public static final class b extends AbstractCoroutineContextElement implements kotlinx.coroutines.n0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.tooling.n f30469b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ h7 f30470c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(n0.b bVar, androidx.compose.runtime.tooling.n nVar, h7 h7Var) {
            super(bVar);
            this.f30469b = nVar;
            this.f30470c = h7Var;
        }

        @Override // kotlinx.coroutines.n0
        public void L(CoroutineContext coroutineContext, Throwable th) throws Throwable {
            this.f30469b.j(th, this.f30470c);
            CoroutineContext coroutineContext2 = this.f30470c.f30466b;
            n0.b bVar = kotlinx.coroutines.n0.Y1;
            kotlinx.coroutines.n0 n0Var = (kotlinx.coroutines.n0) coroutineContext2.e(bVar);
            if (n0Var != null) {
                n0Var.L(coroutineContext, th);
                return;
            }
            kotlinx.coroutines.n0 n0Var2 = (kotlinx.coroutines.n0) this.f30470c.f30465a.e(bVar);
            if (n0Var2 == null) {
                throw th;
            }
            n0Var2.L(coroutineContext, th);
        }
    }

    public h7(@qd.l CoroutineContext coroutineContext, @qd.l CoroutineContext coroutineContext2) {
        this.f30465a = coroutineContext;
        this.f30466b = coroutineContext2;
    }

    public final void d() {
        synchronized (this.f30467c) {
            try {
                CoroutineContext coroutineContext = this.f30468d;
                if (coroutineContext == null) {
                    this.f30468d = f30464g;
                } else {
                    kotlinx.coroutines.o2.f(coroutineContext, new e2());
                }
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // kotlinx.coroutines.r0
    @qd.l
    public CoroutineContext getCoroutineContext() {
        CoroutineContext coroutineContextP;
        CoroutineContext coroutineContext = this.f30468d;
        if (coroutineContext == null || coroutineContext == f30464g) {
            androidx.compose.runtime.tooling.n nVar = (androidx.compose.runtime.tooling.n) this.f30465a.e(androidx.compose.runtime.tooling.n.f31414b);
            CoroutineContext bVar = nVar != null ? new b(kotlinx.coroutines.n0.Y1, nVar, this) : EmptyCoroutineContext.f108033a;
            synchronized (this.f30467c) {
                try {
                    coroutineContextP = this.f30468d;
                    if (coroutineContextP == null) {
                        CoroutineContext coroutineContext2 = this.f30465a;
                        coroutineContextP = coroutineContext2.P(new kotlinx.coroutines.n2((kotlinx.coroutines.m2) coroutineContext2.e(kotlinx.coroutines.m2.Z1))).P(this.f30466b).P(bVar);
                    } else if (coroutineContextP == f30464g) {
                        CoroutineContext coroutineContext3 = this.f30465a;
                        kotlinx.coroutines.n2 n2Var = new kotlinx.coroutines.n2((kotlinx.coroutines.m2) coroutineContext3.e(kotlinx.coroutines.m2.Z1));
                        n2Var.d(new e2());
                        coroutineContextP = coroutineContext3.P(n2Var).P(this.f30466b).P(bVar);
                        if (androidx.compose.runtime.tooling.h.f31399b) {
                            coroutineContextP = coroutineContextP.P(i7.f30486d);
                        }
                    }
                    this.f30468d = coroutineContextP;
                    Unit unit = Unit.f107790a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            coroutineContext = coroutineContextP;
        }
        Intrinsics.m(coroutineContext);
        return coroutineContext;
    }

    @Override // androidx.compose.runtime.f7
    public void j() {
    }

    @Override // androidx.compose.runtime.f7
    public void q() {
        d();
    }

    @Override // androidx.compose.runtime.f7
    public void w() {
        d();
    }
}
package androidx.compose.runtime;

import android.os.Trace;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PausableComposition.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B`\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0002\b\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\n\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u0011\u0012\n\u0010\u0015\u001a\u00060\u0013j\u0002`\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001a\u0010\u0019J \u0010\u001e\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001bH\u0082\b¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\fH\u0016¢\u0006\u0004\b$\u0010\u0019J\u000f\u0010%\u001a\u00020\fH\u0016¢\u0006\u0004\b%\u0010\u0019J\u000f\u0010&\u001a\u00020\fH\u0000¢\u0006\u0004\b&\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010.\u001a\u0004\b/\u00100R\"\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0002\b\r8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u001b\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u00118\u0006¢\u0006\f\n\u0004\b/\u00109\u001a\u0004\b5\u0010:R\u001b\u0010\u0015\u001a\u00060\u0013j\u0002`\u00148\u0006¢\u0006\f\n\u0004\b(\u0010;\u001a\u0004\b<\u0010=R&\u0010A\u001a\u0012\u0012\u0004\u0012\u00020\u001b0>j\b\u0012\u0004\u0012\u00020\u001b`?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010@R\u0016\u0010D\u001a\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010CR\u001c\u0010H\u001a\b\u0012\u0004\u0012\u00020F0E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010GR\u001a\u0010N\u001a\u00020I8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR\"\u0010R\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130O8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bL\u0010P\u001a\u0004\bJ\u0010QR\u0014\u0010T\u001a\u00020\u000f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bS\u00108R\u0014\u0010U\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u00108R\u0014\u0010V\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u00108R\u0014\u0010W\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bW\u00108¨\u0006X"}, d2 = {"Landroidx/compose/runtime/w5;", "Landroidx/compose/runtime/v5;", "Landroidx/compose/runtime/p0;", "composition", "Landroidx/compose/runtime/m0;", "context", "Landroidx/compose/runtime/e3;", "composer", "", "Landroidx/compose/runtime/f7;", "abandonSet", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "content", "", "reusable", "Landroidx/compose/runtime/h;", "applier", "", "Landroidx/compose/runtime/platform/SynchronizedObject;", "lock", "<init>", "(Landroidx/compose/runtime/p0;Landroidx/compose/runtime/m0;Landroidx/compose/runtime/e3;Ljava/util/Set;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/runtime/h;Ljava/lang/Object;)V", "o", "()V", "a", "Landroidx/compose/runtime/x5;", "from", "to", "q", "(Landroidx/compose/runtime/x5;Landroidx/compose/runtime/x5;)V", "Landroidx/compose/runtime/p7;", "shouldPause", "c", "(Landroidx/compose/runtime/p7;)Z", "apply", "cancel", "p", "Landroidx/compose/runtime/p0;", "g", "()Landroidx/compose/runtime/p0;", "b", "Landroidx/compose/runtime/m0;", "i", "()Landroidx/compose/runtime/m0;", "Landroidx/compose/runtime/e3;", "f", "()Landroidx/compose/runtime/e3;", "d", "Lkotlin/jvm/functions/Function2;", "h", "()Lkotlin/jvm/functions/Function2;", "e", "Z", "m", "()Z", "Landroidx/compose/runtime/h;", "()Landroidx/compose/runtime/h;", "Ljava/lang/Object;", "j", "()Ljava/lang/Object;", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/runtime/internal/AtomicReference;", "Ljava/util/concurrent/atomic/AtomicReference;", "state", "", "J", "owningThread", "Landroidx/collection/j3;", "Landroidx/compose/runtime/m6;", "Landroidx/collection/j3;", "invalidScopes", "Landroidx/compose/runtime/internal/v0;", "k", "Landroidx/compose/runtime/internal/v0;", "l", "()Landroidx/compose/runtime/internal/v0;", "rememberManager", "Landroidx/compose/runtime/d7;", "Landroidx/compose/runtime/d7;", "()Landroidx/compose/runtime/d7;", "pausableApplier", "n", "isRecomposing", "isComplete", "isApplied", "isCancelled", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nPausableComposition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PausableComposition.kt\nandroidx/compose/runtime/PausedCompositionImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 4 Trace.kt\nandroidx/compose/runtime/internal/TraceKt\n+ 5 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n*L\n1#1,592:1\n351#1:594\n352#1:597\n354#1:599\n351#1:600\n352#1:603\n354#1:605\n351#1:606\n352#1:609\n354#1:611\n351#1:612\n352#1:615\n354#1:617\n351#1:618\n352#1:621\n354#1:623\n351#1:624\n352#1:627\n354#1:629\n1#2:593\n49#3,2:595\n52#3:598\n49#3,2:601\n52#3:604\n49#3,2:607\n52#3:610\n49#3,2:613\n52#3:616\n49#3,2:619\n52#3:622\n49#3,2:625\n52#3:628\n49#3,4:635\n45#4,3:630\n49#4:634\n33#5:633\n*S KotlinDebug\n*F\n+ 1 PausableComposition.kt\nandroidx/compose/runtime/PausedCompositionImpl\n*L\n245#1:594\n245#1:597\n245#1:599\n252#1:600\n252#1:603\n252#1:605\n263#1:606\n263#1:609\n263#1:611\n263#1:612\n263#1:615\n263#1:617\n297#1:618\n297#1:621\n297#1:623\n330#1:624\n330#1:627\n330#1:629\n245#1:595,2\n245#1:598\n252#1:601,2\n252#1:604\n263#1:607,2\n263#1:610\n263#1:613,2\n263#1:616\n297#1:619,2\n297#1:622\n330#1:625,2\n330#1:628\n351#1:635,4\n334#1:630,3\n334#1:634\n335#1:633\n*E\n"})
public final class w5 implements v5 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f31525m = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final p0 f31526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final m0 f31527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final e3 f31528c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Function2<h0, Integer, Unit> f31529d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f31530e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final h<?> f31531f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final Object f31532g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private AtomicReference<x5> f31533h = new AtomicReference<>(x5.InitialPending);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f31534i = androidx.compose.runtime.internal.c1.a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private androidx.collection.j3<m6> f31535j = androidx.collection.k3.a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.internal.v0 f31536k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final d7<Object> f31537l;

    /* JADX INFO: compiled from: PausableComposition.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f31538a;

        static {
            int[] iArr = new int[x5.values().length];
            try {
                iArr[x5.InitialPending.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[x5.RecomposePending.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[x5.Recomposing.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[x5.ApplyPending.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[x5.Applied.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[x5.Cancelled.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[x5.Invalid.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f31538a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public w5(@qd.l p0 p0Var, @qd.l m0 m0Var, @qd.l e3 e3Var, @qd.l Set<f7> set, @qd.l Function2<? super h0, ? super Integer, Unit> function2, boolean z10, @qd.l h<?> hVar, @qd.l Object obj) {
        this.f31526a = p0Var;
        this.f31527b = m0Var;
        this.f31528c = e3Var;
        this.f31529d = function2;
        this.f31530e = z10;
        this.f31531f = hVar;
        this.f31532g = obj;
        androidx.compose.runtime.internal.v0 v0Var = new androidx.compose.runtime.internal.v0();
        v0Var.r(set, e3Var.I0());
        this.f31536k = v0Var;
        this.f31537l = new d7<>(hVar.a());
    }

    private final void a() {
        androidx.compose.runtime.internal.d1 d1Var = androidx.compose.runtime.internal.d1.f30517a;
        d1Var.getClass();
        Trace.beginSection("PausedComposition:applyChanges");
        try {
            synchronized (this.f31532g) {
                try {
                    d7<Object> d7Var = this.f31537l;
                    h<?> hVar = this.f31531f;
                    Intrinsics.n(hVar, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
                    d7Var.q(hVar, this.f31536k);
                    this.f31536k.m();
                    this.f31536k.n();
                    this.f31536k.j();
                    this.f31526a.Z(null);
                    Unit unit = Unit.f107790a;
                } catch (Throwable th) {
                    this.f31536k.j();
                    this.f31526a.Z(null);
                    throw th;
                }
            }
            d1Var.getClass();
            Trace.endSection();
        } catch (Throwable th2) {
            androidx.compose.runtime.internal.d1.f30517a.getClass();
            Trace.endSection();
            throw th2;
        }
    }

    private final void o() {
        x5 x5Var = x5.RecomposePending;
        x5 x5Var2 = x5.ApplyPending;
        if (androidx.compose.animation.core.a2.a(this.f31533h, x5Var, x5Var2)) {
            return;
        }
        z5.e("Unexpected state change from: " + x5Var + " to: " + x5Var2 + org.apache.commons.io.j.f116242a);
    }

    private final void q(x5 x5Var, x5 x5Var2) {
        if (androidx.compose.animation.core.a2.a(this.f31533h, x5Var, x5Var2)) {
            return;
        }
        z5.e("Unexpected state change from: " + x5Var + " to: " + x5Var2 + org.apache.commons.io.j.f116242a);
    }

    @Override // androidx.compose.runtime.v5
    public void apply() throws Exception {
        try {
            switch (a.f31538a[this.f31533h.get().ordinal()]) {
                case 1:
                case 2:
                case 3:
                    throw new IllegalStateException("The paused composition has not completed yet");
                case 4:
                    a();
                    x5 x5Var = x5.ApplyPending;
                    x5 x5Var2 = x5.Applied;
                    if (androidx.compose.animation.core.a2.a(this.f31533h, x5Var, x5Var2)) {
                        return;
                    }
                    z5.e("Unexpected state change from: " + x5Var + " to: " + x5Var2 + org.apache.commons.io.j.f116242a);
                    return;
                case 5:
                    throw new IllegalStateException("The paused composition has already been applied");
                case 6:
                    throw new IllegalStateException("The paused composition has been cancelled");
                case 7:
                    throw new IllegalStateException("The paused composition is invalid because of a previous exception");
                default:
                    throw new NoWhenBranchMatchedException();
            }
        } catch (Exception e10) {
            this.f31533h.set(x5.Invalid);
            throw e10;
        }
    }

    @Override // androidx.compose.runtime.v5
    public boolean b() {
        return this.f31533h.get().compareTo(x5.ApplyPending) >= 0;
    }

    @Override // androidx.compose.runtime.v5
    public boolean c(@qd.l p7 p7Var) throws Exception {
        try {
            switch (a.f31538a[this.f31533h.get().ordinal()]) {
                case 1:
                    if (this.f31530e) {
                        this.f31528c.S0();
                    }
                    try {
                        this.f31535j = this.f31527b.b(this.f31526a, p7Var, this.f31529d);
                        x5 x5Var = x5.InitialPending;
                        x5 x5Var2 = x5.RecomposePending;
                        if (!androidx.compose.animation.core.a2.a(this.f31533h, x5Var, x5Var2)) {
                            z5.e("Unexpected state change from: " + x5Var + " to: " + x5Var2 + org.apache.commons.io.j.f116242a);
                        }
                        if (this.f31535j.r()) {
                            o();
                        }
                        return b();
                    } finally {
                        if (this.f31530e) {
                            this.f31528c.e();
                        }
                    }
                case 2:
                    x5 x5Var3 = x5.RecomposePending;
                    x5 x5Var4 = x5.Recomposing;
                    if (!androidx.compose.animation.core.a2.a(this.f31533h, x5Var3, x5Var4)) {
                        z5.e("Unexpected state change from: " + x5Var3 + " to: " + x5Var4 + org.apache.commons.io.j.f116242a);
                    }
                    long j10 = this.f31534i;
                    try {
                        this.f31534i = androidx.compose.runtime.internal.c1.a();
                        this.f31535j = this.f31527b.s(this.f31526a, p7Var, this.f31535j);
                        this.f31534i = j10;
                        if (!androidx.compose.animation.core.a2.a(this.f31533h, x5Var4, x5Var3)) {
                            z5.e("Unexpected state change from: " + x5Var4 + " to: " + x5Var3 + org.apache.commons.io.j.f116242a);
                        }
                        if (this.f31535j.r()) {
                            o();
                        }
                        return b();
                    } catch (Throwable th) {
                        this.f31534i = j10;
                        x5 x5Var5 = x5.Recomposing;
                        x5 x5Var6 = x5.RecomposePending;
                        if (!androidx.compose.animation.core.a2.a(this.f31533h, x5Var5, x5Var6)) {
                            z5.e("Unexpected state change from: " + x5Var5 + " to: " + x5Var6 + org.apache.commons.io.j.f116242a);
                        }
                        throw th;
                    }
                case 3:
                    j0.e("Recursive call to resume()");
                    throw new KotlinNothingValueException();
                case 4:
                    throw new IllegalStateException("Pausable composition is complete and apply() should be applied");
                case 5:
                    throw new IllegalStateException("The paused composition has been applied");
                case 6:
                    throw new IllegalStateException("The paused composition has been cancelled");
                case 7:
                    throw new IllegalStateException("The paused composition is invalid because of a previous exception");
                default:
                    throw new NoWhenBranchMatchedException();
            }
        } catch (Exception e10) {
            this.f31533h.set(x5.Invalid);
            throw e10;
        }
    }

    @Override // androidx.compose.runtime.v5
    public void cancel() {
        this.f31533h.set(x5.Cancelled);
        androidx.collection.j3<g7> j3VarO = this.f31536k.o();
        this.f31536k.j();
        this.f31526a.Z(j3VarO);
    }

    @Override // androidx.compose.runtime.v5
    public boolean d() {
        return this.f31533h.get() == x5.Applied;
    }

    @qd.l
    public final h<?> e() {
        return this.f31531f;
    }

    @qd.l
    public final e3 f() {
        return this.f31528c;
    }

    @qd.l
    public final p0 g() {
        return this.f31526a;
    }

    @qd.l
    public final Function2<h0, Integer, Unit> h() {
        return this.f31529d;
    }

    @qd.l
    public final m0 i() {
        return this.f31527b;
    }

    @Override // androidx.compose.runtime.v5
    public boolean isCancelled() {
        return this.f31533h.get() == x5.Cancelled;
    }

    @qd.l
    public final Object j() {
        return this.f31532g;
    }

    @qd.l
    public final d7<Object> k() {
        return this.f31537l;
    }

    @qd.l
    public final androidx.compose.runtime.internal.v0 l() {
        return this.f31536k;
    }

    public final boolean m() {
        return this.f31530e;
    }

    public final boolean n() {
        return this.f31533h.get() == x5.Recomposing && this.f31534i == androidx.compose.runtime.internal.c1.a();
    }

    public final void p() {
        androidx.compose.animation.core.a2.a(this.f31533h, x5.ApplyPending, x5.RecomposePending);
    }
}
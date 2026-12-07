package androidx.lifecycle;

import androidx.lifecycle.d0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LifecycleRegistry.jvm.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000 K2\u00020\u0001:\u0002&LB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\rJ\u0017\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0017\u0010\bJ\u0017\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0018\u0010\bJ\u000f\u0010\u0019\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\u0013J\u0017\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\tH\u0017¢\u0006\u0004\b\u001e\u0010\rJ\u0017\u0010!\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0017¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0017¢\u0006\u0004\b%\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\"\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020)0(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010*R\u0016\u0010\u0014\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00105\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010'R\u0016\u00107\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010'R&\u0010;\u001a\u0012\u0012\u0004\u0012\u00020\t08j\b\u0012\u0004\u0012\u00020\t`98\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010:R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\t0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010=R\u0014\u0010A\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@R$\u0010D\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b,\u0010B\"\u0004\bC\u0010\rR\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020\t0E8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u0010FR\u0014\u0010J\u001a\u0002018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bH\u0010I¨\u0006M"}, d2 = {"Landroidx/lifecycle/q0;", "Landroidx/lifecycle/d0;", "Landroidx/lifecycle/o0;", "provider", "", "enforceMainThread", "<init>", "(Landroidx/lifecycle/o0;Z)V", "(Landroidx/lifecycle/o0;)V", "Landroidx/lifecycle/d0$b;", "next", "", "s", "(Landroidx/lifecycle/d0$b;)V", "Landroidx/lifecycle/n0;", "observer", "j", "(Landroidx/lifecycle/n0;)Landroidx/lifecycle/d0$b;", "t", "()V", "state", "u", "lifecycleOwner", "m", "i", "w", "", "methodName", "l", "(Ljava/lang/String;)V", "q", "Landroidx/lifecycle/d0$a;", "event", "o", "(Landroidx/lifecycle/d0$a;)V", "c", "(Landroidx/lifecycle/n0;)V", "g", "b", "Z", "Landroidx/arch/core/internal/a;", "Landroidx/lifecycle/q0$b;", "Landroidx/arch/core/internal/a;", "observerMap", "d", "Landroidx/lifecycle/d0$b;", "Ljava/lang/ref/WeakReference;", "e", "Ljava/lang/ref/WeakReference;", "", "f", "I", "addingObserverCounter", "handlingEvent", "h", "newEventOccurred", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "parentStates", "Lkotlinx/coroutines/flow/i0;", "Lkotlinx/coroutines/flow/i0;", "_currentStateFlow", "p", "()Z", "isSynced", "()Landroidx/lifecycle/d0$b;", "v", "currentState", "Lkotlinx/coroutines/flow/x0;", "()Lkotlinx/coroutines/flow/x0;", "currentStateFlow", "n", "()I", "observerCount", "k", "a", "lifecycle-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLifecycleRegistry.jvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LifecycleRegistry.jvm.kt\nandroidx/lifecycle/LifecycleRegistry\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,343:1\n1#2:344\n*E\n"})
public class q0 extends d0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    public static final a f46900k = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f46901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private androidx.arch.core.internal.a<n0, b> f46902c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private d0.b f46903d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final WeakReference<o0> f46904e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f46905f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f46906g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f46907h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private ArrayList<d0.b> f46908i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.flow.i0<d0.b> f46909j;

    /* JADX INFO: compiled from: LifecycleRegistry.jvm.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\tH\u0001¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/lifecycle/q0$a;", "", "<init>", "()V", "Landroidx/lifecycle/o0;", "owner", "Landroidx/lifecycle/q0;", "a", "(Landroidx/lifecycle/o0;)Landroidx/lifecycle/q0;", "Landroidx/lifecycle/d0$b;", "state1", "state2", "b", "(Landroidx/lifecycle/d0$b;Landroidx/lifecycle/d0$b;)Landroidx/lifecycle/d0$b;", "lifecycle-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @JvmStatic
        @qd.l
        @androidx.annotation.m1
        public final q0 a(@qd.l o0 owner) {
            Intrinsics.p(owner, "owner");
            return new q0(owner, false, null);
        }

        @JvmStatic
        @qd.l
        public final d0.b b(@qd.l d0.b state1, @qd.m d0.b bVar) {
            Intrinsics.p(state1, "state1");
            return (bVar == null || bVar.compareTo(state1) >= 0) ? state1 : bVar;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: LifecycleRegistry.jvm.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0014\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u001b\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Landroidx/lifecycle/q0$b;", "", "Landroidx/lifecycle/n0;", "observer", "Landroidx/lifecycle/d0$b;", "initialState", "<init>", "(Landroidx/lifecycle/n0;Landroidx/lifecycle/d0$b;)V", "Landroidx/lifecycle/o0;", "owner", "Landroidx/lifecycle/d0$a;", "event", "", "a", "(Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;)V", "Landroidx/lifecycle/d0$b;", "c", "()Landroidx/lifecycle/d0$b;", "e", "(Landroidx/lifecycle/d0$b;)V", "state", "Landroidx/lifecycle/j0;", "b", "Landroidx/lifecycle/j0;", "()Landroidx/lifecycle/j0;", "d", "(Landroidx/lifecycle/j0;)V", "lifecycleObserver", "lifecycle-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private d0.b f46910a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private j0 f46911b;

        public b(@qd.m n0 n0Var, @qd.l d0.b initialState) {
            Intrinsics.p(initialState, "initialState");
            Intrinsics.m(n0Var);
            this.f46911b = u0.f(n0Var);
            this.f46910a = initialState;
        }

        public final void a(@qd.m o0 o0Var, @qd.l d0.a event) {
            Intrinsics.p(event, "event");
            d0.b bVarE = event.e();
            this.f46910a = q0.f46900k.b(this.f46910a, bVarE);
            j0 j0Var = this.f46911b;
            Intrinsics.m(o0Var);
            j0Var.k(o0Var, event);
            this.f46910a = bVarE;
        }

        @qd.l
        public final j0 b() {
            return this.f46911b;
        }

        @qd.l
        public final d0.b c() {
            return this.f46910a;
        }

        public final void d(@qd.l j0 j0Var) {
            Intrinsics.p(j0Var, "<set-?>");
            this.f46911b = j0Var;
        }

        public final void e(@qd.l d0.b bVar) {
            Intrinsics.p(bVar, "<set-?>");
            this.f46910a = bVar;
        }
    }

    public /* synthetic */ q0(o0 o0Var, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(o0Var, z10);
    }

    private final void i(o0 o0Var) {
        Iterator<Map.Entry<n0, b>> itDescendingIterator = this.f46902c.descendingIterator();
        while (itDescendingIterator.hasNext() && !this.f46907h) {
            Map.Entry<n0, b> next = itDescendingIterator.next();
            Intrinsics.m(next);
            n0 key = next.getKey();
            b value = next.getValue();
            while (value.c().compareTo(this.f46903d) > 0 && !this.f46907h && this.f46902c.contains(key)) {
                d0.a aVarA = d0.a.Companion.a(value.c());
                if (aVarA == null) {
                    throw new IllegalStateException("no event down from " + value.c());
                }
                u(aVarA.e());
                value.a(o0Var, aVarA);
                t();
            }
        }
    }

    private final d0.b j(n0 n0Var) {
        b value;
        Map.Entry<n0, b> entryM = this.f46902c.m(n0Var);
        d0.b bVarC = (entryM == null || (value = entryM.getValue()) == null) ? null : value.c();
        d0.b bVar = this.f46908i.isEmpty() ? null : (d0.b) androidx.compose.runtime.l2.a(this.f46908i, 1);
        a aVar = f46900k;
        return aVar.b(aVar.b(this.f46903d, bVarC), bVar);
    }

    @JvmStatic
    @qd.l
    @androidx.annotation.m1
    public static final q0 k(@qd.l o0 o0Var) {
        return f46900k.a(o0Var);
    }

    private final void l(String str) {
        if (this.f46901b && !t0.a()) {
            throw new IllegalStateException(android.support.v4.media.d.a("Method ", str, " must be called on the main thread").toString());
        }
    }

    private final void m(o0 o0Var) {
        androidx.arch.core.internal.b<n0, b>.d dVarE = this.f46902c.e();
        while (dVarE.hasNext() && !this.f46907h) {
            Map.Entry<n0, b> entryB = dVarE.next();
            n0 key = entryB.getKey();
            b value = entryB.getValue();
            while (value.c().compareTo(this.f46903d) < 0 && !this.f46907h && this.f46902c.contains(key)) {
                u(value.c());
                d0.a aVarC = d0.a.Companion.c(value.c());
                if (aVarC == null) {
                    throw new IllegalStateException("no event up from " + value.c());
                }
                value.a(o0Var, aVarC);
                t();
            }
        }
    }

    private final boolean p() {
        if (this.f46902c.size() == 0) {
            return true;
        }
        Map.Entry<n0, b> entryB = this.f46902c.b();
        Intrinsics.m(entryB);
        d0.b bVarC = entryB.getValue().c();
        Map.Entry<n0, b> entryF = this.f46902c.f();
        Intrinsics.m(entryF);
        d0.b bVarC2 = entryF.getValue().c();
        return bVarC == bVarC2 && this.f46903d == bVarC2;
    }

    @JvmStatic
    @qd.l
    public static final d0.b r(@qd.l d0.b bVar, @qd.m d0.b bVar2) {
        return f46900k.b(bVar, bVar2);
    }

    private final void s(d0.b bVar) {
        if (this.f46903d == bVar) {
            return;
        }
        r0.a(this.f46904e.get(), this.f46903d, bVar);
        this.f46903d = bVar;
        if (this.f46906g || this.f46905f != 0) {
            this.f46907h = true;
            return;
        }
        this.f46906g = true;
        w();
        this.f46906g = false;
        if (this.f46903d == d0.b.DESTROYED) {
            this.f46902c = new androidx.arch.core.internal.a<>();
        }
    }

    private final void t() {
        this.f46908i.remove(r0.size() - 1);
    }

    private final void u(d0.b bVar) {
        this.f46908i.add(bVar);
    }

    private final void w() {
        o0 o0Var = this.f46904e.get();
        if (o0Var == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (!p()) {
            this.f46907h = false;
            d0.b bVar = this.f46903d;
            Map.Entry<n0, b> entryB = this.f46902c.b();
            Intrinsics.m(entryB);
            if (bVar.compareTo(entryB.getValue().c()) < 0) {
                i(o0Var);
            }
            Map.Entry<n0, b> entryF = this.f46902c.f();
            if (!this.f46907h && entryF != null && this.f46903d.compareTo(entryF.getValue().c()) > 0) {
                m(o0Var);
            }
        }
        this.f46907h = false;
        this.f46909j.setValue(d());
    }

    @Override // androidx.lifecycle.d0
    @androidx.annotation.l0
    public void c(@qd.l n0 observer) {
        o0 o0Var;
        Intrinsics.p(observer, "observer");
        l("addObserver");
        d0.b bVar = this.f46903d;
        d0.b bVar2 = d0.b.DESTROYED;
        if (bVar != bVar2) {
            bVar2 = d0.b.INITIALIZED;
        }
        b bVar3 = new b(observer, bVar2);
        if (this.f46902c.j(observer, bVar3) == null && (o0Var = this.f46904e.get()) != null) {
            boolean z10 = this.f46905f != 0 || this.f46906g;
            d0.b bVarJ = j(observer);
            this.f46905f++;
            while (bVar3.c().compareTo(bVarJ) < 0 && this.f46902c.contains(observer)) {
                u(bVar3.c());
                d0.a aVarC = d0.a.Companion.c(bVar3.c());
                if (aVarC == null) {
                    throw new IllegalStateException("no event up from " + bVar3.c());
                }
                bVar3.a(o0Var, aVarC);
                t();
                bVarJ = j(observer);
            }
            if (!z10) {
                w();
            }
            this.f46905f--;
        }
    }

    @Override // androidx.lifecycle.d0
    @qd.l
    public d0.b d() {
        return this.f46903d;
    }

    @Override // androidx.lifecycle.d0
    @qd.l
    public kotlinx.coroutines.flow.x0<d0.b> e() {
        return kotlinx.coroutines.flow.k.l(this.f46909j);
    }

    @Override // androidx.lifecycle.d0
    @androidx.annotation.l0
    public void g(@qd.l n0 observer) {
        Intrinsics.p(observer, "observer");
        l("removeObserver");
        this.f46902c.l(observer);
    }

    public int n() {
        l("getObserverCount");
        return this.f46902c.size();
    }

    public void o(@qd.l d0.a event) {
        Intrinsics.p(event, "event");
        l("handleLifecycleEvent");
        s(event.e());
    }

    @Deprecated(message = "Override [currentState].")
    @androidx.annotation.l0
    public void q(@qd.l d0.b state) {
        Intrinsics.p(state, "state");
        l("markState");
        v(state);
    }

    public void v(@qd.l d0.b state) {
        Intrinsics.p(state, "state");
        l("setCurrentState");
        s(state);
    }

    private q0(o0 o0Var, boolean z10) {
        this.f46901b = z10;
        this.f46902c = new androidx.arch.core.internal.a<>();
        d0.b bVar = d0.b.INITIALIZED;
        this.f46903d = bVar;
        this.f46908i = new ArrayList<>();
        this.f46904e = new WeakReference<>(o0Var);
        this.f46909j = kotlinx.coroutines.flow.z0.a(bVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public q0(@qd.l o0 provider) {
        this(provider, true);
        Intrinsics.p(provider, "provider");
    }
}
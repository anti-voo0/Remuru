package androidx.paging;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MutableCombinedLoadStateCollection.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\u000b\u001a\u00020\n2#\u0010\t\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001d\u001a\u00020\n2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\u0004¢\u0006\u0004\b\u001d\u0010\fJ!\u0010\u001e\u001a\u00020\n2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\u0004¢\u0006\u0004\b\u001e\u0010\fR&\u0010\"\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\u00040\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001c\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001f\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050'8\u0006¢\u0006\f\n\u0004\b\u001d\u0010(\u001a\u0004\b)\u0010*¨\u0006,"}, d2 = {"Landroidx/paging/x1;", "", "<init>", "()V", "Lkotlin/Function1;", "Landroidx/paging/t;", "Lkotlin/ParameterName;", "name", "currState", "computeNewState", "", "d", "(Lkotlin/jvm/functions/Function1;)V", "Landroidx/paging/q1;", "sourceLoadStates", "remoteLoadStates", "h", "(Landroidx/paging/q1;Landroidx/paging/q1;)V", "Landroidx/paging/r1;", "type", "", "remote", "Landroidx/paging/o1;", "state", "i", "(Landroidx/paging/r1;ZLandroidx/paging/o1;)V", "e", "(Landroidx/paging/r1;Z)Landroidx/paging/o1;", "listener", "c", "g", "Lh3/c;", "a", "Lh3/c;", "listeners", "Lkotlinx/coroutines/flow/i0;", "b", "Lkotlinx/coroutines/flow/i0;", "_stateFlow", "Lkotlinx/coroutines/flow/x0;", "Lkotlinx/coroutines/flow/x0;", "f", "()Lkotlinx/coroutines/flow/x0;", "stateFlow", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMutableCombinedLoadStateCollection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MutableCombinedLoadStateCollection.kt\nandroidx/paging/MutableCombinedLoadStateCollection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,171:1\n1#2:172\n230#3,5:173\n1869#4,2:178\n*S KotlinDebug\n*F\n+ 1 MutableCombinedLoadStateCollection.kt\nandroidx/paging/MutableCombinedLoadStateCollection\n*L\n97#1:173,5\n107#1:178,2\n*E\n"})
public final class x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final h3.c<Function1<t, Unit>> f60845a = new h3.c<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.flow.i0<t> f60846b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.flow.x0<t> f60847c;

    public x1() {
        kotlinx.coroutines.flow.i0<t> i0VarA = kotlinx.coroutines.flow.z0.a(null);
        this.f60846b = i0VarA;
        this.f60847c = kotlinx.coroutines.flow.k.l(i0VarA);
    }

    public static t a(q1 q1Var, q1 q1Var2, t tVar) {
        return y1.b(tVar, q1Var, q1Var2);
    }

    private final void d(Function1<? super t, t> function1) {
        t value;
        t tVarInvoke;
        kotlinx.coroutines.flow.i0<t> i0Var = this.f60846b;
        do {
            value = i0Var.getValue();
            t tVar = value;
            tVarInvoke = function1.invoke(tVar);
            if (Intrinsics.g(tVar, tVarInvoke)) {
                return;
            }
        } while (!i0Var.compareAndSet(value, tVarInvoke));
        if (tVarInvoke != null) {
            Iterator<Function1<t, Unit>> it = this.f60845a.iterator();
            while (it.hasNext()) {
                it.next().invoke(tVarInvoke);
            }
        }
    }

    private static final t j(q1 q1Var, q1 q1Var2, t tVar) {
        return y1.b(tVar, q1Var, q1Var2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t k(boolean z10, r1 r1Var, o1 o1Var, t tVar) {
        q1 q1VarN;
        if (tVar == null || (q1VarN = tVar.f()) == null) {
            q1.f60588f.getClass();
            q1VarN = q1.f60589g;
        }
        q1 q1VarC = tVar != null ? tVar.c() : null;
        if (z10) {
            q1.f60588f.getClass();
            q1VarC = q1.f60589g.n(r1Var, o1Var);
        } else {
            q1VarN = q1VarN.n(r1Var, o1Var);
        }
        return y1.b(tVar, q1VarN, q1VarC);
    }

    public final void c(@qd.l Function1<? super t, Unit> listener) {
        Intrinsics.p(listener, "listener");
        this.f60845a.add(listener);
        t value = this.f60846b.getValue();
        if (value != null) {
            listener.invoke(value);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0017  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final o1 e(@qd.l r1 type, boolean z10) {
        q1 q1VarF;
        Intrinsics.p(type, "type");
        t value = this.f60846b.getValue();
        if (z10) {
            q1VarF = value != null ? value.c() : null;
        } else if (value != null) {
            q1VarF = value.f();
        }
        if (q1VarF != null) {
            return q1VarF.h(type);
        }
        return null;
    }

    @qd.l
    public final kotlinx.coroutines.flow.x0<t> f() {
        return this.f60847c;
    }

    public final void g(@qd.l Function1<? super t, Unit> listener) {
        Intrinsics.p(listener, "listener");
        this.f60845a.remove(listener);
    }

    public final void h(@qd.l final q1 sourceLoadStates, @qd.m final q1 q1Var) {
        Intrinsics.p(sourceLoadStates, "sourceLoadStates");
        d(new Function1() { // from class: androidx.paging.w1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return y1.b((t) obj, sourceLoadStates, q1Var);
            }
        });
    }

    public final void i(@qd.l final r1 type, final boolean z10, @qd.l final o1 state) {
        Intrinsics.p(type, "type");
        Intrinsics.p(state, "state");
        d(new Function1() { // from class: androidx.paging.v1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return x1.k(z10, type, state, (t) obj);
            }
        });
    }
}
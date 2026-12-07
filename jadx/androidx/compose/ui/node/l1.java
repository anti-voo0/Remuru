package androidx.compose.ui.node;

import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: NodeChain.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a+\u0010\u000b\u001a\u00020\n\"\b\b\u0000\u0010\u0007*\u00020\u0006*\b\u0012\u0004\u0012\u00028\u00000\b2\u0006\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a5\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00000\u000e*\u00020\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00000\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\"\u0014\u0010\u0015\u001a\u00020\u00038\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014\"\u0014\u0010\u0017\u001a\u00020\u00038\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014\"\u0014\u0010\u0018\u001a\u00020\u00038\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0004\u0010\u0014¨\u0006\u0019"}, d2 = {"Landroidx/compose/ui/g0$c;", "prev", "next", "", "c", "(Landroidx/compose/ui/g0$c;Landroidx/compose/ui/g0$c;)I", "Landroidx/compose/ui/g0$d;", "T", "Landroidx/compose/ui/node/g1;", "node", "", "e", "(Landroidx/compose/ui/node/g1;Landroidx/compose/ui/g0$d;)V", "Landroidx/compose/ui/g0;", "Landroidx/compose/runtime/collection/d;", "result", "stack", "d", "(Landroidx/compose/ui/g0;Landroidx/compose/runtime/collection/d;Landroidx/compose/runtime/collection/d;)Landroidx/compose/runtime/collection/d;", "a", "I", "ActionReplace", "b", "ActionUpdate", "ActionReuse", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNodeChain.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodeChain.kt\nandroidx/compose/ui/node/NodeChainKt\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,778:1\n519#2:779\n1#3:780\n*S KotlinDebug\n*F\n+ 1 NodeChain.kt\nandroidx/compose/ui/node/NodeChainKt\n*L\n755#1:779\n*E\n"})
public final class l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f34678a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f34679b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f34680c = 2;

    /* JADX INFO: compiled from: NodeChain.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/g0$c;", "element", "", "d", "(Landroidx/compose/ui/g0$c;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function1<g0.c, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.collection.d<g0.c> f34681b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(androidx.compose.runtime.collection.d<g0.c> dVar) {
            super(1);
            this.f34681b = dVar;
        }

        public final Boolean d(g0.c cVar) {
            this.f34681b.add(cVar);
            return Boolean.TRUE;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(g0.c cVar) {
            d(cVar);
            return Boolean.TRUE;
        }
    }

    public static final /* synthetic */ androidx.compose.runtime.collection.d a(androidx.compose.ui.g0 g0Var, androidx.compose.runtime.collection.d dVar, androidx.compose.runtime.collection.d dVar2) {
        d(g0Var, dVar, dVar2);
        return dVar;
    }

    public static final int c(@qd.l g0.c cVar, @qd.l g0.c cVar2) {
        if (Intrinsics.g(cVar, cVar2)) {
            return 2;
        }
        return androidx.compose.ui.d.a(cVar, cVar2) ? 1 : 0;
    }

    private static final androidx.compose.runtime.collection.d<g0.c> d(androidx.compose.ui.g0 g0Var, androidx.compose.runtime.collection.d<g0.c> dVar, androidx.compose.runtime.collection.d<androidx.compose.ui.g0> dVar2) {
        dVar2.add(g0Var);
        a aVar = null;
        while (dVar2.J() != 0) {
            androidx.compose.ui.g0 g0Var2 = (androidx.compose.ui.g0) androidx.compose.foundation.gestures.i0.a(dVar2, 1);
            if (g0Var2 instanceof androidx.compose.ui.k) {
                androidx.compose.ui.k kVar = (androidx.compose.ui.k) g0Var2;
                dVar2.add(kVar.a());
                dVar2.add(kVar.b());
            } else if (g0Var2 instanceof g0.c) {
                dVar.add(g0Var2);
            } else {
                if (aVar == null) {
                    aVar = new a(dVar);
                }
                g0Var2.P(aVar);
                aVar = aVar;
            }
        }
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T extends g0.d> void e(g1<T> g1Var, g0.d dVar) {
        Intrinsics.n(dVar, "null cannot be cast to non-null type T of androidx.compose.ui.node.NodeChainKt.updateUnsafe");
        g1Var.d(dVar);
    }
}
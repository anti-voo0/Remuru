package androidx.compose.ui.node;

import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: BackwardsCompatNode.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006\" \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b\" \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000b¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/node/c;", "", "e", "(Landroidx/compose/ui/node/c;)Z", "androidx/compose/ui/node/d$a", "a", "Landroidx/compose/ui/node/d$a;", "DetachedModifierLocalReadScope", "Lkotlin/Function1;", "", "b", "Lkotlin/jvm/functions/Function1;", "onDrawCacheReadsChanged", "c", "updateModifierLocalConsumer", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final a f34556a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final Function1<androidx.compose.ui.node.c, Unit> f34557b = b.f34559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final Function1<androidx.compose.ui.node.c, Unit> f34558c = c.f34560b;

    /* JADX INFO: compiled from: BackwardsCompatNode.kt */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R$\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"androidx/compose/ui/node/d$a", "Landroidx/compose/ui/modifier/n;", "T", "Landroidx/compose/ui/modifier/c;", "L", "(Landroidx/compose/ui/modifier/c;)Ljava/lang/Object;", "current", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements androidx.compose.ui.modifier.n {
        a() {
        }

        @Override // androidx.compose.ui.modifier.n
        public <T> T L(androidx.compose.ui.modifier.c<T> cVar) {
            return (T) cVar.a().invoke();
        }
    }

    /* JADX INFO: compiled from: BackwardsCompatNode.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/node/c;", "it", "", "d", "(Landroidx/compose/ui/node/c;)V"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function1<androidx.compose.ui.node.c, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f34559b = new b(1);

        b() {
            super(1);
        }

        public final void d(androidx.compose.ui.node.c cVar) {
            cVar.kc();
        }

        @Override // kotlin.jvm.functions.Function1
        public Unit invoke(androidx.compose.ui.node.c cVar) {
            cVar.kc();
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: BackwardsCompatNode.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/node/c;", "it", "", "d", "(Landroidx/compose/ui/node/c;)V"}, k = 3, mv = {2, 1, 0})
    static final class c extends Lambda implements Function1<androidx.compose.ui.node.c, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f34560b = new c(1);

        c() {
            super(1);
        }

        public final void d(androidx.compose.ui.node.c cVar) {
            cVar.pc();
        }

        @Override // kotlin.jvm.functions.Function1
        public Unit invoke(androidx.compose.ui.node.c cVar) {
            cVar.pc();
            return Unit.f107790a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e(androidx.compose.ui.node.c cVar) {
        g0.d dVarQ = k.z(cVar).D0().q();
        Intrinsics.n(dVarQ, "null cannot be cast to non-null type androidx.compose.ui.node.TailModifierNode");
        return ((o2) dVarQ).gc();
    }
}
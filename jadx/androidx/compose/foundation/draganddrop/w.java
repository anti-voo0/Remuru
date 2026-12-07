package androidx.compose.foundation.draganddrop;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DragAndDropTarget.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B2\u0012!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ8\u0010\u0011\u001a\u00020\r2!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u00022\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\fJ\u000f\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u000fR1\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Landroidx/compose/foundation/draganddrop/w;", "Landroidx/compose/ui/node/m;", "Lkotlin/Function1;", "Landroidx/compose/ui/draganddrop/c;", "Lkotlin/ParameterName;", "name", "event", "", "shouldStartDragAndDrop", "Landroidx/compose/ui/draganddrop/j;", "target", "<init>", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/draganddrop/j;)V", "", "sc", "()V", "Pb", "uc", "Qb", "s", "Lkotlin/jvm/functions/Function1;", "t", "Landroidx/compose/ui/draganddrop/j;", "Landroidx/compose/ui/draganddrop/k;", "u", "Landroidx/compose/ui/draganddrop/k;", "dragAndDropNode", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDragAndDropTarget.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragAndDropTarget.kt\nandroidx/compose/foundation/draganddrop/DragAndDropTargetNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,118:1\n1#2:119\n*E\n"})
final class w extends androidx.compose.ui.node.m {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private Function1<? super androidx.compose.ui.draganddrop.c, Boolean> f8131s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.draganddrop.j f8132t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.draganddrop.k f8133u;

    public w(@qd.l Function1<? super androidx.compose.ui.draganddrop.c, Boolean> function1, @qd.l androidx.compose.ui.draganddrop.j jVar) {
        this.f8131s = function1;
        this.f8132t = jVar;
    }

    private final void sc() {
        androidx.compose.ui.draganddrop.k kVarD = androidx.compose.ui.draganddrop.g.d(new Function1() { // from class: androidx.compose.foundation.draganddrop.v
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(w.tc(this.f8130a, (androidx.compose.ui.draganddrop.c) obj));
            }
        }, this.f8132t);
        gc(kVarD);
        this.f8133u = kVarD;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean tc(w wVar, androidx.compose.ui.draganddrop.c cVar) {
        return wVar.f8131s.invoke(cVar).booleanValue();
    }

    @Override // androidx.compose.ui.g0.d
    public void Pb() {
        sc();
    }

    @Override // androidx.compose.ui.g0.d
    public void Qb() {
        androidx.compose.ui.draganddrop.k kVar = this.f8133u;
        Intrinsics.m(kVar);
        nc(kVar);
    }

    public final void uc(@qd.l Function1<? super androidx.compose.ui.draganddrop.c, Boolean> function1, @qd.l androidx.compose.ui.draganddrop.j jVar) {
        this.f8131s = function1;
        if (Intrinsics.g(jVar, this.f8132t)) {
            return;
        }
        androidx.compose.ui.draganddrop.k kVar = this.f8133u;
        if (kVar != null) {
            nc(kVar);
        }
        this.f8132t = jVar;
        sc();
    }
}
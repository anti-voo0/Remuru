package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: WindowInsetsPadding.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000b\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u000b\u0010\u0007R\"\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/compose/foundation/layout/x0;", "Landroidx/compose/foundation/layout/n6;", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/qa;", "", "block", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "ancestorConsumedInsets", "ic", "(Landroidx/compose/foundation/layout/qa;)Landroidx/compose/foundation/layout/qa;", "qc", "s", "Lkotlin/jvm/functions/Function1;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class x0 extends n6 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private Function1<? super qa, Unit> f10648s;

    public x0(@qd.l Function1<? super qa, Unit> function1) {
        this.f10648s = function1;
    }

    @Override // androidx.compose.foundation.layout.n6
    @qd.l
    public qa ic(@qd.l qa qaVar) {
        this.f10648s.invoke(qaVar);
        return qaVar;
    }

    public final void qc(@qd.l Function1<? super qa, Unit> function1) {
        if (function1 != this.f10648s) {
            this.f10648s = function1;
        }
    }
}
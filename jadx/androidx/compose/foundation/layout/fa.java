package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WindowInsetsPadding.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u0005R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/foundation/layout/fa;", "Landroidx/compose/foundation/layout/n6;", "Landroidx/compose/foundation/layout/qa;", "insets", "<init>", "(Landroidx/compose/foundation/layout/qa;)V", "ancestorConsumedInsets", "ic", "(Landroidx/compose/foundation/layout/qa;)Landroidx/compose/foundation/layout/qa;", "", "qc", "s", "Landroidx/compose/foundation/layout/qa;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class fa extends n6 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private qa f9942s;

    public fa(@qd.l qa qaVar) {
        this.f9942s = qaVar;
    }

    @Override // androidx.compose.foundation.layout.n6
    @qd.l
    public qa ic(@qd.l qa qaVar) {
        return new da(qaVar, this.f9942s);
    }

    public final void qc(@qd.l qa qaVar) {
        if (Intrinsics.g(qaVar, this.f9942s)) {
            return;
        }
        this.f9942s = qaVar;
        lc();
    }
}
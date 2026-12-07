package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WindowInsetsPadding.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0017\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/compose/foundation/layout/i8;", "Landroidx/compose/foundation/layout/n6;", "Landroidx/compose/foundation/layout/g8;", "paddingValues", "<init>", "(Landroidx/compose/foundation/layout/g8;)V", "", "qc", "Landroidx/compose/foundation/layout/qa;", "ancestorConsumedInsets", "ic", "(Landroidx/compose/foundation/layout/qa;)Landroidx/compose/foundation/layout/qa;", "s", "Landroidx/compose/foundation/layout/g8;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class i8 extends n6 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private g8 f10064s;

    public i8(@qd.l g8 g8Var) {
        this.f10064s = g8Var;
    }

    @Override // androidx.compose.foundation.layout.n6
    @qd.l
    public qa ic(@qd.l qa qaVar) {
        return new a(qaVar, new l8(this.f10064s));
    }

    public final void qc(@qd.l g8 g8Var) {
        if (Intrinsics.g(g8Var, this.f10064s)) {
            return;
        }
        this.f10064s = g8Var;
        lc();
    }
}
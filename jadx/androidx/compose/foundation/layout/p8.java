package androidx.compose.foundation.layout;

import androidx.compose.ui.g0;
import kotlin.Metadata;

/* JADX INFO: compiled from: WindowInsetsPadding.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0014\u001a\u00020\u0010*\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Landroidx/compose/foundation/layout/p8;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/foundation/layout/s8;", "<init>", "()V", "e", "()Landroidx/compose/foundation/layout/s8;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "node", "", "f", "(Landroidx/compose/foundation/layout/s8;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class p8 extends androidx.compose.ui.node.g1<s8> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final p8 f10331c = new p8();

    private p8() {
    }

    @Override // androidx.compose.ui.node.g1
    public g0.d a() {
        return new s8();
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
        n2Var.d("recalculateWindowInsets");
    }

    @Override // androidx.compose.ui.node.g1
    public /* bridge */ /* synthetic */ void d(g0.d dVar) {
    }

    @qd.l
    public s8 e() {
        return new s8();
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        return obj == this;
    }

    public void f(@qd.l s8 s8Var) {
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return 0;
    }
}
package androidx.compose.ui.platform;

import androidx.compose.ui.g0;
import kotlin.Metadata;

/* JADX INFO: compiled from: TestTag.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\t\u001a\u00020\b*\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0006¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/platform/a5;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/node/k2;", "", "tag", "<init>", "(Ljava/lang/String;)V", "Landroidx/compose/ui/semantics/k0;", "", "w0", "(Landroidx/compose/ui/semantics/k0;)V", "p", "Ljava/lang/String;", "gc", "()Ljava/lang/String;", "hc", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class a5 extends g0.d implements androidx.compose.ui.node.k2 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private String f35114p;

    public a5(@qd.l String str) {
        this.f35114p = str;
    }

    @qd.l
    public final String gc() {
        return this.f35114p;
    }

    public final void hc(@qd.l String str) {
        this.f35114p = str;
    }

    @Override // androidx.compose.ui.node.k2
    public void w0(@qd.l androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.c2(k0Var, this.f35114p);
    }
}
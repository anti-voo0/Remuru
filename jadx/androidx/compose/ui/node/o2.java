package androidx.compose.ui.node;

import androidx.compose.ui.g0;
import kotlin.Metadata;

/* JADX INFO: compiled from: InnerNodeCoordinator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\u0003R\"\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/node/o2;", "Landroidx/compose/ui/g0$d;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "Pb", "Qb", "", "p", "Z", "gc", "()Z", "hc", "(Z)V", "attachHasBeenRun", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class o2 extends g0.d {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f34740q = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f34741p;

    public o2() {
        Vb(0);
    }

    @Override // androidx.compose.ui.g0.d
    public void Pb() {
        this.f34741p = true;
    }

    @Override // androidx.compose.ui.g0.d
    public void Qb() {
        this.f34741p = false;
    }

    public final boolean gc() {
        return this.f34741p;
    }

    public final void hc(boolean z10) {
        this.f34741p = z10;
    }

    @qd.l
    public String toString() {
        return "<tail>";
    }
}
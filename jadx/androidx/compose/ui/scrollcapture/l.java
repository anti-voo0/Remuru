package androidx.compose.ui.scrollcapture;

import androidx.compose.ui.layout.j0;
import androidx.compose.ui.semantics.z;
import androidx.compose.ui.unit.t;
import kotlin.Metadata;

/* JADX INFO: compiled from: ScrollCapture.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u000f\u0010\u001a¨\u0006\u001b"}, d2 = {"Landroidx/compose/ui/scrollcapture/l;", "", "Landroidx/compose/ui/semantics/z;", "node", "", "depth", "Landroidx/compose/ui/unit/t;", "viewportBoundsInWindow", "Landroidx/compose/ui/layout/j0;", "coordinates", "<init>", "(Landroidx/compose/ui/semantics/z;ILandroidx/compose/ui/unit/t;Landroidx/compose/ui/layout/j0;)V", "", "toString", "()Ljava/lang/String;", "a", "Landroidx/compose/ui/semantics/z;", "c", "()Landroidx/compose/ui/semantics/z;", "b", "I", "()I", "Landroidx/compose/ui/unit/t;", "d", "()Landroidx/compose/ui/unit/t;", "Landroidx/compose/ui/layout/j0;", "()Landroidx/compose/ui/layout/j0;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final z f35878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f35879b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final t f35880c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final j0 f35881d;

    public l(@qd.l z zVar, int i10, @qd.l t tVar, @qd.l j0 j0Var) {
        this.f35878a = zVar;
        this.f35879b = i10;
        this.f35880c = tVar;
        this.f35881d = j0Var;
    }

    @qd.l
    public final j0 a() {
        return this.f35881d;
    }

    public final int b() {
        return this.f35879b;
    }

    @qd.l
    public final z c() {
        return this.f35878a;
    }

    @qd.l
    public final t d() {
        return this.f35880c;
    }

    @qd.l
    public String toString() {
        return "ScrollCaptureCandidate(node=" + this.f35878a + ", depth=" + this.f35879b + ", viewportBoundsInWindow=" + this.f35880c + ", coordinates=" + this.f35881d + ')';
    }
}
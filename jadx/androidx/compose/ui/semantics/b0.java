package androidx.compose.ui.semantics;

import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;

/* JADX INFO: compiled from: SemanticsOwner.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/compose/ui/semantics/b0;", "", "Landroidx/compose/ui/semantics/z;", "semanticsNode", "Landroidx/compose/ui/unit/t;", "adjustedBounds", "<init>", "(Landroidx/compose/ui/semantics/z;Landroidx/compose/ui/unit/t;)V", "a", "Landroidx/compose/ui/semantics/z;", "b", "()Landroidx/compose/ui/semantics/z;", "Landroidx/compose/ui/unit/t;", "()Landroidx/compose/ui/unit/t;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class b0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f35888c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final z f35889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.unit.t f35890b;

    public b0(@qd.l z zVar, @qd.l androidx.compose.ui.unit.t tVar) {
        this.f35889a = zVar;
        this.f35890b = tVar;
    }

    @qd.l
    public final androidx.compose.ui.unit.t a() {
        return this.f35890b;
    }

    @qd.l
    public final z b() {
        return this.f35889a;
    }
}
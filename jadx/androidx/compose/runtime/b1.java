package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Composition.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0001\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\f\u001a\u0004\b\r\u0010\u000b\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, d2 = {"Landroidx/compose/runtime/b1;", "", "Landroidx/compose/runtime/tooling/s;", "observer", "", "root", "Landroidx/compose/runtime/m0;", "parent", "<init>", "(Landroidx/compose/runtime/tooling/s;ZLandroidx/compose/runtime/m0;)V", "a", "()Landroidx/compose/runtime/tooling/s;", "Landroidx/compose/runtime/tooling/s;", "b", "d", "(Landroidx/compose/runtime/tooling/s;)V", "Z", "c", "()Z", "e", "(Z)V", "Landroidx/compose/runtime/m0;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class b1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f29559d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private androidx.compose.runtime.tooling.s f29560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f29561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final m0 f29562c;

    public b1(@qd.m androidx.compose.runtime.tooling.s sVar, boolean z10, @qd.l m0 m0Var) {
        this.f29560a = sVar;
        this.f29561b = z10;
        this.f29562c = m0Var;
    }

    @qd.m
    public final androidx.compose.runtime.tooling.s a() {
        if (this.f29561b) {
            return this.f29560a;
        }
        b1 b1VarL = this.f29562c.l();
        androidx.compose.runtime.tooling.s sVar = b1VarL != null ? b1VarL.f29560a : null;
        if (!Intrinsics.g(sVar, this.f29560a)) {
            this.f29560a = sVar;
        }
        return sVar;
    }

    @qd.m
    public final androidx.compose.runtime.tooling.s b() {
        return this.f29560a;
    }

    public final boolean c() {
        return this.f29561b;
    }

    public final void d(@qd.m androidx.compose.runtime.tooling.s sVar) {
        this.f29560a = sVar;
    }

    public final void e(boolean z10) {
        this.f29561b = z10;
    }

    public /* synthetic */ b1(androidx.compose.runtime.tooling.s sVar, boolean z10, m0 m0Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : sVar, (i10 & 2) != 0 ? false : z10, m0Var);
    }
}
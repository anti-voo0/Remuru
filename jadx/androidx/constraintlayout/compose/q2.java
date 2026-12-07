package androidx.constraintlayout.compose;

import androidx.constraintlayout.core.parser.CLParsingException;
import androidx.constraintlayout.core.state.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConstraintSet.kt */
/* JADX INFO: loaded from: classes2.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Landroidx/constraintlayout/compose/q2;", "Landroidx/constraintlayout/compose/a0;", "Landroidx/constraintlayout/core/parser/h;", "clObject", "<init>", "(Landroidx/constraintlayout/core/parser/h;)V", "Landroidx/constraintlayout/compose/x2;", "state", "", "Landroidx/compose/ui/layout/e1;", "measurables", "", "a", "(Landroidx/constraintlayout/compose/x2;Ljava/util/List;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroidx/constraintlayout/core/parser/h;", "Landroidx/constraintlayout/core/state/b$e;", "b", "Landroidx/constraintlayout/core/state/b$e;", "layoutVariables", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@PublishedApi
public final class q2 implements a0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f38278c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.constraintlayout.core.parser.h f38279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final b.e f38280b = new b.e();

    public q2(@qd.l androidx.constraintlayout.core.parser.h hVar) {
        this.f38279a = hVar;
    }

    @Override // androidx.constraintlayout.compose.a0
    public void a(@qd.l x2 x2Var, @qd.l List<? extends androidx.compose.ui.layout.e1> list) throws CLParsingException {
        androidx.constraintlayout.core.state.b.D(this.f38279a, x2Var, this.f38280b);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!q2.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.n(obj, "null cannot be cast to non-null type androidx.constraintlayout.compose.RawConstraintSet");
        return Intrinsics.g(this.f38279a, ((q2) obj).f38279a);
    }

    public int hashCode() {
        return this.f38279a.hashCode();
    }
}
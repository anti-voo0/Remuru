package androidx.constraintlayout.compose;

import androidx.constraintlayout.compose.t;
import kotlin.Metadata;

/* JADX INFO: compiled from: ConstraintScopeCommon.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b \u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0015"}, d2 = {"Landroidx/constraintlayout/compose/h;", "Landroidx/constraintlayout/compose/k3;", "Landroidx/constraintlayout/core/parser/h;", "containerObject", "", "index", "<init>", "(Landroidx/constraintlayout/core/parser/h;I)V", "Landroidx/constraintlayout/compose/t$c;", "anchor", "Landroidx/compose/ui/unit/i;", "margin", "goneMargin", "", "a", "(Landroidx/constraintlayout/compose/t$c;FF)V", "Landroidx/constraintlayout/core/parser/h;", "", "b", "Ljava/lang/String;", "anchorName", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public abstract class h implements k3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f38022c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.constraintlayout.core.parser.h f38023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final String f38024b;

    public h(@qd.l androidx.constraintlayout.core.parser.h hVar, int i10) {
        this.f38023a = hVar;
        this.f38024b = a.f37604a.b(i10);
    }

    @Override // androidx.constraintlayout.compose.k3
    public final void a(@qd.l t.c cVar, float f10, float f11) {
        String strB = a.f37604a.b(cVar.g());
        androidx.constraintlayout.core.parser.a aVar = new androidx.constraintlayout.core.parser.a(new char[0]);
        aVar.Q(androidx.constraintlayout.core.parser.j.S(cVar.f().toString()));
        aVar.Q(androidx.constraintlayout.core.parser.j.S(strB));
        aVar.Q(new androidx.constraintlayout.core.parser.g(f10));
        aVar.Q(new androidx.constraintlayout.core.parser.g(f11));
        this.f38023a.x0(this.f38024b, aVar);
    }
}
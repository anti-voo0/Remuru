package androidx.constraintlayout.compose;

import androidx.constraintlayout.compose.t;
import kotlin.Metadata;

/* JADX INFO: compiled from: ConstrainScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J*\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ*\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0011\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0012"}, d2 = {"Landroidx/constraintlayout/compose/r;", "Landroidx/constraintlayout/compose/i;", "Landroidx/constraintlayout/core/parser/h;", "containerObject", "<init>", "(Landroidx/constraintlayout/core/parser/h;)V", "Landroidx/constraintlayout/compose/t$a;", "anchor", "Landroidx/compose/ui/unit/i;", "margin", "goneMargin", "", "a", "(Landroidx/constraintlayout/compose/t$a;FF)V", "Landroidx/constraintlayout/compose/t$b;", "b", "(Landroidx/constraintlayout/compose/t$b;FF)V", "Landroidx/constraintlayout/core/parser/h;", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class r implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.constraintlayout.core.parser.h f38281a;

    public r(@qd.l androidx.constraintlayout.core.parser.h hVar) {
        this.f38281a = hVar;
    }

    @Override // androidx.constraintlayout.compose.i
    public void a(@qd.l t.a aVar, float f10, float f11) {
        androidx.constraintlayout.core.parser.a aVar2 = new androidx.constraintlayout.core.parser.a(new char[0]);
        aVar2.Q(androidx.constraintlayout.core.parser.j.S(aVar.e().toString()));
        aVar2.Q(androidx.constraintlayout.core.parser.j.S("baseline"));
        aVar2.Q(new androidx.constraintlayout.core.parser.g(f10));
        aVar2.Q(new androidx.constraintlayout.core.parser.g(f11));
        this.f38281a.x0("baseline", aVar2);
    }

    @Override // androidx.constraintlayout.compose.i
    public void b(@qd.l t.b bVar, float f10, float f11) {
        String strA = a.f37604a.a(bVar.g());
        androidx.constraintlayout.core.parser.a aVar = new androidx.constraintlayout.core.parser.a(new char[0]);
        aVar.Q(androidx.constraintlayout.core.parser.j.S(bVar.f().toString()));
        aVar.Q(androidx.constraintlayout.core.parser.j.S(strA));
        aVar.Q(new androidx.constraintlayout.core.parser.g(f10));
        aVar.Q(new androidx.constraintlayout.core.parser.g(f11));
        this.f38281a.x0("baseline", aVar);
    }
}
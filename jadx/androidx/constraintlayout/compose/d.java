package androidx.constraintlayout.compose;

import androidx.constraintlayout.compose.t;
import kotlin.Metadata;

/* JADX INFO: compiled from: ConstraintScopeCommon.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b \u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ(\u0010\u0011\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0017"}, d2 = {"Landroidx/constraintlayout/compose/d;", "Landroidx/constraintlayout/compose/z0;", "Landroidx/constraintlayout/core/parser/h;", "containerObject", "", "index", "<init>", "(Landroidx/constraintlayout/core/parser/h;I)V", "Landroidx/constraintlayout/compose/t$b;", "anchor", "Landroidx/compose/ui/unit/i;", "margin", "goneMargin", "", "b", "(Landroidx/constraintlayout/compose/t$b;FF)V", "Landroidx/constraintlayout/compose/t$a;", "a", "(Landroidx/constraintlayout/compose/t$a;FF)V", "Landroidx/constraintlayout/core/parser/h;", "", "Ljava/lang/String;", "anchorName", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public abstract class d implements z0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f37814c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.constraintlayout.core.parser.h f37815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final String f37816b;

    public d(@qd.l androidx.constraintlayout.core.parser.h hVar, int i10) {
        this.f37815a = hVar;
        this.f37816b = a.f37604a.a(i10);
    }

    @Override // androidx.constraintlayout.compose.z0
    public final void a(@qd.l t.a aVar, float f10, float f11) {
        androidx.constraintlayout.core.parser.a aVar2 = new androidx.constraintlayout.core.parser.a(new char[0]);
        aVar2.Q(androidx.constraintlayout.core.parser.j.S(aVar.e().toString()));
        aVar2.Q(androidx.constraintlayout.core.parser.j.S("baseline"));
        aVar2.Q(new androidx.constraintlayout.core.parser.g(f10));
        aVar2.Q(new androidx.constraintlayout.core.parser.g(f11));
        this.f37815a.x0(this.f37816b, aVar2);
    }

    @Override // androidx.constraintlayout.compose.z0
    public final void b(@qd.l t.b bVar, float f10, float f11) {
        String strA = a.f37604a.a(bVar.g());
        androidx.constraintlayout.core.parser.a aVar = new androidx.constraintlayout.core.parser.a(new char[0]);
        aVar.Q(androidx.constraintlayout.core.parser.j.S(bVar.f().toString()));
        aVar.Q(androidx.constraintlayout.core.parser.j.S(strA));
        aVar.Q(new androidx.constraintlayout.core.parser.g(f10));
        aVar.Q(new androidx.constraintlayout.core.parser.g(f11));
        this.f37815a.x0(this.f37816b, aVar);
    }
}
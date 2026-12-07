package androidx.paging;

import androidx.paging.o1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MutableCombinedLoadStateCollection.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a'\u0010\u0004\u001a\u00020\u0000*\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a1\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/paging/t;", "Landroidx/paging/q1;", "newSource", "newRemote", "b", "(Landroidx/paging/t;Landroidx/paging/q1;Landroidx/paging/q1;)Landroidx/paging/t;", "Landroidx/paging/o1;", "previousState", "sourceRefreshState", "sourceState", "remoteState", "a", "(Landroidx/paging/o1;Landroidx/paging/o1;Landroidx/paging/o1;Landroidx/paging/o1;)Landroidx/paging/o1;", "paging-common"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class y1 {
    private static final o1 a(o1 o1Var, o1 o1Var2, o1 o1Var3, o1 o1Var4) {
        return o1Var4 == null ? o1Var3 : o1Var instanceof o1.b ? (((o1Var2 instanceof o1.c) && (o1Var4 instanceof o1.c)) || (o1Var4 instanceof o1.a)) ? o1Var4 : o1Var : o1Var4;
    }

    @qd.l
    public static final t b(@qd.m t tVar, @qd.l q1 newSource, @qd.m q1 q1Var) {
        o1 o1VarE;
        o1 o1VarD;
        o1 o1VarB;
        Intrinsics.p(newSource, "newSource");
        if (tVar == null || (o1VarE = tVar.e()) == null) {
            o1.c.f60530b.getClass();
            o1VarE = o1.c.f60532d;
        }
        o1 o1VarA = a(o1VarE, newSource.k(), newSource.k(), q1Var != null ? q1Var.k() : null);
        if (tVar == null || (o1VarD = tVar.d()) == null) {
            o1.c.f60530b.getClass();
            o1VarD = o1.c.f60532d;
        }
        o1 o1VarA2 = a(o1VarD, newSource.k(), newSource.j(), q1Var != null ? q1Var.j() : null);
        if (tVar == null || (o1VarB = tVar.b()) == null) {
            o1.c.f60530b.getClass();
            o1VarB = o1.c.f60532d;
        }
        return new t(o1VarA, o1VarA2, a(o1VarB, newSource.k(), newSource.i(), q1Var != null ? q1Var.i() : null), newSource, q1Var);
    }
}
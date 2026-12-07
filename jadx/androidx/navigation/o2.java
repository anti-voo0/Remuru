package androidx.navigation;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavGraph.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u001e\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001H\u0086\n¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001e\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/navigation/g2;", "", "id", "Landroidx/navigation/a2;", "b", "(Landroidx/navigation/g2;I)Landroidx/navigation/a2;", "", "a", "(Landroidx/navigation/g2;I)Z", "navigation-common_release"}, k = 5, mv = {2, 0, 0}, xi = 48, xs = "androidx/navigation/NavGraphKt")
final /* synthetic */ class o2 {
    public static final boolean a(@qd.l g2 g2Var, @androidx.annotation.d0 int i10) {
        Intrinsics.p(g2Var, "<this>");
        return g2Var.A0(i10) != null;
    }

    @qd.l
    public static final a2 b(@qd.l g2 g2Var, @androidx.annotation.d0 int i10) {
        Intrinsics.p(g2Var, "<this>");
        a2 a2VarA0 = g2Var.A0(i10);
        if (a2VarA0 != null) {
            return a2VarA0;
        }
        throw new IllegalArgumentException("No destination for " + i10 + " was found in " + g2Var);
    }
}
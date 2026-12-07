package androidx.navigation;

import android.os.Bundle;
import androidx.annotation.c1;
import androidx.navigation.t3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NoOpNavigator.kt */
/* JADX INFO: loaded from: classes3.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J;\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u000e\u0010\n\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroidx/navigation/z3;", "Landroidx/navigation/t3;", "Landroidx/navigation/a2;", "<init>", "()V", "c", "()Landroidx/navigation/a2;", "destination", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "args", "Landroidx/navigation/y2;", "navOptions", "Landroidx/navigation/t3$a;", "navigatorExtras", "g", "(Landroidx/navigation/a2;Landroid/os/Bundle;Landroidx/navigation/y2;Landroidx/navigation/t3$a;)Landroidx/navigation/a2;", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@t3.b("NoOp")
public final class z3 extends t3<a2> {
    public z3() {
        super("NoOp");
    }

    @Override // androidx.navigation.t3
    @qd.l
    public a2 c() {
        return new a2(this);
    }

    @Override // androidx.navigation.t3
    @qd.l
    public a2 g(@qd.l a2 destination, @qd.m Bundle bundle, @qd.m y2 y2Var, @qd.m t3.a aVar) {
        Intrinsics.p(destination, "destination");
        return destination;
    }
}
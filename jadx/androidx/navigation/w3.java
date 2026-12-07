package androidx.navigation;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavigatorProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a.\u0010\u0006\u001a\u00028\u0000\"\u0010\b\u0000\u0010\u0002*\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0000*\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0004H\u0086\n¢\u0006\u0004\b\u0006\u0010\u0007\u001a6\u0010\t\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0001\u0018\u00010\u0000*\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0000H\u0086\n¢\u0006\u0004\b\t\u0010\n\u001a$\u0010\f\u001a\u00020\u000b*\u00020\u00032\u000e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0000H\u0086\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/navigation/t3;", "Landroidx/navigation/a2;", "T", "Landroidx/navigation/u3;", "", "name", "a", "(Landroidx/navigation/u3;Ljava/lang/String;)Landroidx/navigation/t3;", "navigator", "c", "(Landroidx/navigation/u3;Ljava/lang/String;Landroidx/navigation/t3;)Landroidx/navigation/t3;", "", "b", "(Landroidx/navigation/u3;Landroidx/navigation/t3;)V", "navigation-common_release"}, k = 5, mv = {2, 0, 0}, xi = 48, xs = "androidx/navigation/NavigatorProviderKt")
final /* synthetic */ class w3 {
    @qd.l
    public static final <T extends t3<? extends a2>> T a(@qd.l u3 u3Var, @qd.l String name) {
        Intrinsics.p(u3Var, "<this>");
        Intrinsics.p(name, "name");
        return (T) u3Var.f(name);
    }

    public static final void b(@qd.l u3 u3Var, @qd.l t3<? extends a2> navigator) {
        Intrinsics.p(u3Var, "<this>");
        Intrinsics.p(navigator, "navigator");
        u3Var.b(navigator);
    }

    @qd.m
    public static final t3<? extends a2> c(@qd.l u3 u3Var, @qd.l String name, @qd.l t3<? extends a2> navigator) {
        Intrinsics.p(u3Var, "<this>");
        Intrinsics.p(name, "name");
        Intrinsics.p(navigator, "navigator");
        return u3Var.c(name, navigator);
    }
}
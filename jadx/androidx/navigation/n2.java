package androidx.navigation;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: NavGraph.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0007\u001a\u001c\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086\n¢\u0006\u0004\b\u0004\u0010\u0005\u001a.\u0010\t\u001a\u00020\u0003\"\n\b\u0000\u0010\u0007\u0018\u0001*\u00020\u0006*\u00020\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0086\n¢\u0006\u0004\b\t\u0010\n\u001a&\u0010\u000b\u001a\u00020\u0003\"\b\b\u0000\u0010\u0007*\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00028\u0000H\u0086\n¢\u0006\u0004\b\u000b\u0010\f\u001a\u001c\u0010\u000e\u001a\u00020\r*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a.\u0010\u0010\u001a\u00020\r\"\n\b\u0000\u0010\u0007\u0018\u0001*\u00020\u0006*\u00020\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0086\n¢\u0006\u0004\b\u0010\u0010\u0011\u001a&\u0010\u0012\u001a\u00020\r\"\b\b\u0000\u0010\u0007*\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001c\u0010\u0016\u001a\u00020\u0015*\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0003H\u0086\n¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001c\u0010\u0019\u001a\u00020\u0015*\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0000H\u0086\n¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001c\u0010\u001b\u001a\u00020\u0015*\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0003H\u0086\n¢\u0006\u0004\b\u001b\u0010\u0017¨\u0006\u001c"}, d2 = {"Landroidx/navigation/g2;", "", "route", "Landroidx/navigation/a2;", "e", "(Landroidx/navigation/g2;Ljava/lang/String;)Landroidx/navigation/a2;", "", "T", "Lkotlin/reflect/KClass;", "f", "(Landroidx/navigation/g2;Lkotlin/reflect/KClass;)Landroidx/navigation/a2;", "d", "(Landroidx/navigation/g2;Ljava/lang/Object;)Landroidx/navigation/a2;", "", "b", "(Landroidx/navigation/g2;Ljava/lang/String;)Z", "c", "(Landroidx/navigation/g2;Lkotlin/reflect/KClass;)Z", "a", "(Landroidx/navigation/g2;Ljava/lang/Object;)Z", "node", "", "h", "(Landroidx/navigation/g2;Landroidx/navigation/a2;)V", "other", "i", "(Landroidx/navigation/g2;Landroidx/navigation/g2;)V", "g", "navigation-common_release"}, k = 5, mv = {2, 0, 0}, xi = 48, xs = "androidx/navigation/NavGraphKt")
@SourceDebugExtension({"SMAP\nNavGraph.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavGraph.kt\nandroidx/navigation/NavGraphKt__NavGraphKt\n+ 2 NavGraph.android.kt\nandroidx/navigation/NavGraph\n*L\n1#1,342:1\n136#2:343\n136#2:344\n*S KotlinDebug\n*F\n+ 1 NavGraph.kt\nandroidx/navigation/NavGraphKt__NavGraphKt\n*L\n289#1:343\n307#1:344\n*E\n"})
final /* synthetic */ class n2 {
    public static final <T> boolean a(@qd.l g2 g2Var, @qd.l T route) {
        Intrinsics.p(g2Var, "<this>");
        Intrinsics.p(route, "route");
        return g2Var.B0(route) != null;
    }

    public static final boolean b(@qd.l g2 g2Var, @qd.l String route) {
        Intrinsics.p(g2Var, "<this>");
        Intrinsics.p(route, "route");
        return g2Var.C0(route) != null;
    }

    public static final <T> boolean c(g2 g2Var, KClass<T> route) {
        Intrinsics.p(g2Var, "<this>");
        Intrinsics.p(route, "route");
        Intrinsics.P();
        throw null;
    }

    @qd.l
    public static final <T> a2 d(@qd.l g2 g2Var, @qd.l T route) {
        Intrinsics.p(g2Var, "<this>");
        Intrinsics.p(route, "route");
        a2 a2VarB0 = g2Var.B0(route);
        if (a2VarB0 != null) {
            return a2VarB0;
        }
        throw new IllegalArgumentException("No destination for " + route + " was found in " + g2Var);
    }

    @qd.l
    public static final a2 e(@qd.l g2 g2Var, @qd.l String route) {
        Intrinsics.p(g2Var, "<this>");
        Intrinsics.p(route, "route");
        a2 a2VarC0 = g2Var.C0(route);
        if (a2VarC0 != null) {
            return a2VarC0;
        }
        throw new IllegalArgumentException("No destination for " + route + " was found in " + g2Var);
    }

    public static final <T> a2 f(g2 g2Var, KClass<T> route) {
        Intrinsics.p(g2Var, "<this>");
        Intrinsics.p(route, "route");
        Intrinsics.P();
        throw null;
    }

    public static final void g(@qd.l g2 g2Var, @qd.l a2 node) {
        Intrinsics.p(g2Var, "<this>");
        Intrinsics.p(node, "node");
        g2Var.X0(node);
    }

    public static final void h(@qd.l g2 g2Var, @qd.l a2 node) {
        Intrinsics.p(g2Var, "<this>");
        Intrinsics.p(node, "node");
        g2Var.w0(node);
    }

    public static final void i(@qd.l g2 g2Var, @qd.l g2 other) {
        Intrinsics.p(g2Var, "<this>");
        Intrinsics.p(other, "other");
        g2Var.v0(other);
    }
}
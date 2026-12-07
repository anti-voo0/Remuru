package androidx.navigation;

import android.os.Bundle;
import androidx.navigation.a2;
import androidx.navigation.t3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: NavGraphNavigator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u0000 \u001c2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001dB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J+\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J1\u0010\u0014\u001a\u00020\r2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u00122\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001d\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00120\u00188F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, d2 = {"Landroidx/navigation/q2;", "Landroidx/navigation/t3;", "Landroidx/navigation/g2;", "Landroidx/navigation/u3;", "navigatorProvider", "<init>", "(Landroidx/navigation/u3;)V", "Landroidx/navigation/p0;", "entry", "Landroidx/navigation/y2;", "navOptions", "Landroidx/navigation/t3$a;", "navigatorExtras", "", "t", "(Landroidx/navigation/p0;Landroidx/navigation/y2;Landroidx/navigation/t3$a;)V", "r", "()Landroidx/navigation/g2;", "", "entries", "h", "(Ljava/util/List;Landroidx/navigation/y2;Landroidx/navigation/t3$a;)V", "d", "Landroidx/navigation/u3;", "Lkotlinx/coroutines/flow/x0;", "s", "()Lkotlinx/coroutines/flow/x0;", "backStack", "e", "a", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@t3.b("navigation")
@SourceDebugExtension({"SMAP\nNavGraphNavigator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavGraphNavigator.kt\nandroidx/navigation/NavGraphNavigator\n+ 2 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 3 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,134:1\n90#2:135\n106#2:156\n90#2:158\n27#3:136\n46#3:137\n32#3,4:138\n31#3,7:148\n126#4:142\n153#4,3:143\n37#5,2:146\n1#6:155\n1#6:157\n*S KotlinDebug\n*F\n+ 1 NavGraphNavigator.kt\nandroidx/navigation/NavGraphNavigator\n*L\n93#1:135\n94#1:156\n107#1:158\n94#1:136\n94#1:137\n94#1:138,4\n94#1:148,7\n94#1:142\n94#1:143,3\n94#1:146,2\n94#1:155\n*E\n"})
public class q2 extends t3<g2> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final u3 f59282d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    public static final String f59281f = "navigation";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    public static final a f59280e = new a();

    /* JADX INFO: compiled from: NavGraphNavigator.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/navigation/q2$a;", "", "<init>", "()V", "", "NAME", "Ljava/lang/String;", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(@qd.l u3 navigatorProvider) {
        super("navigation");
        Intrinsics.p(navigatorProvider, "navigatorProvider");
        this.f59282d = navigatorProvider;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11, types: [T, android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r6v1, types: [T, android.os.Bundle] */
    private final void t(p0 p0Var, y2 y2Var, t3.a aVar) {
        a2 a2VarF = p0Var.f();
        Intrinsics.n(a2VarF, "null cannot be cast to non-null type androidx.navigation.NavGraph");
        g2 g2Var = (g2) a2VarF;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f108336a = p0Var.b();
        int iP0 = g2Var.P0();
        String strS0 = g2Var.S0();
        if (iP0 == 0 && strS0 == null) {
            throw new IllegalStateException("no start destination defined via app:startDestination for ".concat(g2Var.x()).toString());
        }
        a2 a2VarD0 = strS0 != null ? g2Var.D0(strS0, false) : (a2) g2Var.J0().g(iP0);
        if (a2VarD0 == null) {
            throw new IllegalArgumentException(android.support.v4.media.d.a("navigation destination ", g2Var.M0(), " is not a direct child of this NavGraph"));
        }
        if (strS0 != null) {
            if (!strS0.equals(a2VarD0.O())) {
                a2.c cVarC0 = a2VarD0.c0(strS0);
                Bundle bundleC = cVarC0 != null ? cVarC0.c() : null;
                if (bundleC != null && !bundleC.isEmpty()) {
                    MapsKt.z();
                    ?? B = androidx.core.os.e.b((Pair[]) Arrays.copyOf(new Pair[0], 0));
                    B.putAll(bundleC);
                    Bundle bundle = (Bundle) objectRef.f108336a;
                    if (bundle != null) {
                        B.putAll(bundle);
                    }
                    objectRef.f108336a = B;
                }
            }
            if (!a2VarD0.s().isEmpty()) {
                List<String> listA = m0.a(a2VarD0.s(), new Function1() { // from class: androidx.navigation.p2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(q2.u(objectRef, (String) obj));
                    }
                });
                if (!((ArrayList) listA).isEmpty()) {
                    throw new IllegalArgumentException(("Cannot navigate to startDestination " + a2VarD0 + ". Missing required arguments [" + listA + ']').toString());
                }
            }
        }
        this.f59282d.f(a2VarD0.J()).h(CollectionsKt.l(e().b(a2VarD0, a2VarD0.j((Bundle) objectRef.f108336a))), y2Var, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean u(Ref.ObjectRef objectRef, String key) {
        Intrinsics.p(key, "key");
        T t10 = objectRef.f108336a;
        if (t10 == 0) {
            return true;
        }
        Bundle source = (Bundle) t10;
        Intrinsics.p(source, "source");
        return !source.containsKey(key);
    }

    @Override // androidx.navigation.t3
    public void h(@qd.l List<p0> entries, @qd.m y2 y2Var, @qd.m t3.a aVar) {
        Intrinsics.p(entries, "entries");
        Iterator<p0> it = entries.iterator();
        while (it.hasNext()) {
            t(it.next(), y2Var, aVar);
        }
    }

    @Override // androidx.navigation.t3
    @qd.l
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public g2 c() {
        return new g2(this);
    }

    @qd.l
    public final kotlinx.coroutines.flow.x0<List<p0>> s() {
        return e().c();
    }
}
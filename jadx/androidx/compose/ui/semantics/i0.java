package androidx.compose.ui.semantics;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: SemanticsProperties.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\u001aI\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u001e\b\u0002\u0010\u0005\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0004¢\u0006\u0004\b\u0007\u0010\b\"/\u0010\u0012\u001a\u00020\n*\u00020\t2\u0006\u0010\u000b\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f*\u0004\b\u0010\u0010\u0011\"/\u0010\u0018\u001a\u00020\u0001*\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00018F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016*\u0004\b\u0017\u0010\u0011¨\u0006\u0019"}, d2 = {"T", "", "name", "accessibilityExtraKey", "Lkotlin/Function2;", "mergePolicy", "Landroidx/compose/ui/semantics/j0;", "a", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/semantics/j0;", "Landroidx/compose/ui/semantics/k0;", "", "<set-?>", "e", "(Landroidx/compose/ui/semantics/k0;)Z", "h", "(Landroidx/compose/ui/semantics/k0;Z)V", "getTestTagsAsResourceId$delegate", "(Landroidx/compose/ui/semantics/k0;)Ljava/lang/Object;", "testTagsAsResourceId", "c", "(Landroidx/compose/ui/semantics/k0;)Ljava/lang/String;", "g", "(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;)V", "getAccessibilityClassName$delegate", "accessibilityClassName", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty<Object>[] f35967a = {new MutablePropertyReference1Impl(i0.class, "testTagsAsResourceId", "getTestTagsAsResourceId(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1), new MutablePropertyReference1Impl(i0.class, "accessibilityClassName", "getAccessibilityClassName(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1)};

    /* JADX INFO: compiled from: SemanticsProperties.android.kt */
    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0006\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\u0004\b\u0000\u0010\u00012\b\u0010\u0002\u001a\u0004\u0018\u0001H\u00012\u0006\u0010\u0003\u001a\u0002H\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "T", "parentValue", "<unused var>", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    static final class a extends Lambda implements Function2<Object, Object, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f35968b = new a(2);

        a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return obj;
        }
    }

    static {
        g0 g0Var = g0.f35955a;
        g0Var.getClass();
        g0Var.getClass();
    }

    @qd.l
    public static final <T> j0<T> a(@qd.l String str, @qd.l String str2, @qd.l Function2<? super T, ? super T, ? extends T> function2) {
        return new j0<>(str, false, (Function2) function2, str2);
    }

    public static /* synthetic */ j0 b(String str, String str2, Function2 function2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            function2 = a.f35968b;
        }
        return a(str, str2, function2);
    }

    @qd.l
    public static final String c(@qd.l k0 k0Var) {
        j0 j0VarA = g0.f35955a.a();
        KProperty<Object> kProperty = f35967a[1];
        j0VarA.getClass();
        h0.d();
        throw null;
    }

    private static Object d(k0 k0Var) {
        return g0.f35955a.a();
    }

    public static final boolean e(@qd.l k0 k0Var) {
        j0 j0VarB = g0.f35955a.b();
        KProperty<Object> kProperty = f35967a[0];
        j0VarB.getClass();
        h0.d();
        throw null;
    }

    private static Object f(k0 k0Var) {
        return g0.f35955a.b();
    }

    public static final void g(@qd.l k0 k0Var, @qd.l String str) {
        j0 j0VarA = g0.f35955a.a();
        KProperty<Object> kProperty = f35967a[1];
        j0VarA.getClass();
        k0Var.b(j0VarA, str);
    }

    public static final void h(@qd.l k0 k0Var, boolean z10) {
        j0 j0VarB = g0.f35955a.b();
        KProperty<Object> kProperty = f35967a[0];
        Boolean boolValueOf = Boolean.valueOf(z10);
        j0VarB.getClass();
        k0Var.b(j0VarB, boolValueOf);
    }
}
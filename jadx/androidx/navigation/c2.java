package androidx.navigation;

import androidx.navigation.a2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;

/* JADX INFO: compiled from: NavDestinationBuilder.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@d2
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0010%\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\u00020\u0003B-\b\u0000\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bB#\b\u0017\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\fB#\b\u0016\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\rBD\b\u0016\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0004\u0012\f\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000e\u0012\u001b\u0010\u0013\u001a\u0017\u0012\u0004\u0012\u00020\u0010\u0012\r\u0012\u000b\u0012\u0002\b\u00030\u0011¢\u0006\u0002\b\u00120\u000f¢\u0006\u0004\b\n\u0010\u0014J.\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\b2\u0017\u0010\u001a\u001a\u0013\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u0016¢\u0006\u0002\b\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\u00020\u00182\u0006\u0010!\u001a\u00020\b¢\u0006\u0004\b\"\u0010#J$\u0010&\u001a\u00020\u0018\"\n\b\u0001\u0010$\u0018\u0001*\u00020\u00032\u0006\u0010%\u001a\u00020\bH\u0087\b¢\u0006\u0004\b&\u0010#J&\u0010)\u001a\u00020\u00182\u0017\u0010(\u001a\u0013\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u00180\u0016¢\u0006\u0002\b\u0019¢\u0006\u0004\b)\u0010*JB\u0010+\u001a\u00020\u0018\"\n\b\u0001\u0010$\u0018\u0001*\u00020\u00032\u0006\u0010%\u001a\u00020\b2\u0019\b\b\u0010(\u001a\u0013\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u00180\u0016¢\u0006\u0002\b\u0019H\u0086\bø\u0001\u0000¢\u0006\u0004\b+\u0010\u001cJF\u0010,\u001a\u00020\u0018\"\b\b\u0001\u0010$*\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\u000e2\u0006\u0010%\u001a\u00020\b2\u0017\u0010(\u001a\u0013\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u00180\u0016¢\u0006\u0002\b\u0019¢\u0006\u0004\b,\u0010-J\u0015\u0010/\u001a\u00020\u00182\u0006\u0010(\u001a\u00020.¢\u0006\u0004\b/\u00100J0\u00104\u001a\u00020\u00182\u0006\u00101\u001a\u00020\u00062\u0017\u00103\u001a\u0013\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020\u00180\u0016¢\u0006\u0002\b\u0019H\u0007¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00028\u0000H\u0014¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00028\u0000H\u0016¢\u0006\u0004\b8\u00107R\"\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b4\u00109\u001a\u0004\b:\u0010;R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010<\u001a\u0004\b=\u0010>R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010?\u001a\u0004\b@\u0010AR&\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u0010\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00110\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u0010BR$\u0010I\u001a\u0004\u0018\u00010C8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010K\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001d0J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010BR\u001c\u0010N\u001a\b\u0012\u0004\u0012\u00020.0L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010MR\"\u0010P\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020O0J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010B\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006Q"}, d2 = {"Landroidx/navigation/c2;", "Landroidx/navigation/a2;", "D", "", "Landroidx/navigation/t3;", "navigator", "", "id", "", "route", "<init>", "(Landroidx/navigation/t3;ILjava/lang/String;)V", "(Landroidx/navigation/t3;I)V", "(Landroidx/navigation/t3;Ljava/lang/String;)V", "Lkotlin/reflect/KClass;", "", "Lkotlin/reflect/KType;", "Landroidx/navigation/g3;", "Lkotlin/jvm/JvmSuppressWildcards;", "typeMap", "(Landroidx/navigation/t3;Lkotlin/reflect/KClass;Ljava/util/Map;)V", "name", "Lkotlin/Function1;", "Landroidx/navigation/l0;", "", "Lkotlin/ExtensionFunctionType;", "argumentBuilder", "c", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Landroidx/navigation/k0;", "argument", "b", "(Ljava/lang/String;Landroidx/navigation/k0;)V", "uriPattern", "f", "(Ljava/lang/String;)V", "T", "basePath", "j", "Landroidx/navigation/v1;", "navDeepLink", "h", "(Lkotlin/jvm/functions/Function1;)V", "g", "i", "(Lkotlin/reflect/KClass;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Landroidx/navigation/q1;", "e", "(Landroidx/navigation/q1;)V", "actionId", "Landroidx/navigation/g0;", "actionBuilder", "a", "(ILkotlin/jvm/functions/Function1;)V", "o", "()Landroidx/navigation/a2;", "d", "Landroidx/navigation/t3;", "m", "()Landroidx/navigation/t3;", "I", "k", "()I", "Ljava/lang/String;", "n", "()Ljava/lang/String;", "Ljava/util/Map;", "", "Ljava/lang/CharSequence;", "l", "()Ljava/lang/CharSequence;", "p", "(Ljava/lang/CharSequence;)V", "label", "", "arguments", "", "Ljava/util/List;", "deepLinks", "Landroidx/navigation/f0;", "actions", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavDestinationBuilder.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavDestinationBuilder.android.kt\nandroidx/navigation/NavDestinationBuilder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,221:1\n1863#2,2:222\n1863#2,2:224\n1863#2,2:228\n216#3,2:226\n216#3,2:230\n*S KotlinDebug\n*F\n+ 1 NavDestinationBuilder.android.kt\nandroidx/navigation/NavDestinationBuilder\n*L\n70#1:222,2\n143#1:224,2\n179#1:228,2\n178#1:226,2\n180#1:230,2\n*E\n"})
public class c2<D extends a2> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final t3<? extends D> f58682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f58683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final String f58684c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map<KType, ? extends g3<?>> f58685d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private CharSequence f58686e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private Map<String, k0> f58687f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private List<q1> f58688g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private Map<Integer, f0> f58689h;

    /* JADX INFO: compiled from: NavDestinationBuilder.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class a implements Function1<v1, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f58690a = new a();

        public final void d(v1 deepLink) {
            Intrinsics.p(deepLink, "$this$deepLink");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(v1 v1Var) {
            d(v1Var);
            return Unit.f107790a;
        }
    }

    public c2(@qd.l t3<? extends D> navigator, @androidx.annotation.d0 int i10, @qd.m String str) {
        Intrinsics.p(navigator, "navigator");
        this.f58682a = navigator;
        this.f58683b = i10;
        this.f58684c = str;
        this.f58687f = new LinkedHashMap();
        this.f58688g = new ArrayList();
        this.f58689h = new LinkedHashMap();
    }

    @Deprecated(message = "Building NavDestinations using IDs with the Kotlin DSL has been deprecated in favor of using routes. When using routes there is no need for actions.")
    public final void a(int i10, @qd.l Function1<? super g0, Unit> actionBuilder) {
        Intrinsics.p(actionBuilder, "actionBuilder");
        Map<Integer, f0> map = this.f58689h;
        Integer numValueOf = Integer.valueOf(i10);
        g0 g0Var = new g0();
        actionBuilder.invoke(g0Var);
        map.put(numValueOf, g0Var.a());
    }

    public final void b(@qd.l String name, @qd.l k0 argument) {
        Intrinsics.p(name, "name");
        Intrinsics.p(argument, "argument");
        this.f58687f.put(name, argument);
    }

    public final void c(@qd.l String name, @qd.l Function1<? super l0, Unit> argumentBuilder) {
        Intrinsics.p(name, "name");
        Intrinsics.p(argumentBuilder, "argumentBuilder");
        Map<String, k0> map = this.f58687f;
        l0 l0Var = new l0();
        argumentBuilder.invoke(l0Var);
        map.put(name, l0Var.a());
    }

    @qd.l
    public D d() {
        D d10 = (D) o();
        d10.q0(this.f58686e);
        for (Map.Entry<String, k0> entry : this.f58687f.entrySet()) {
            d10.c(entry.getKey(), entry.getValue());
        }
        Iterator<T> it = this.f58688g.iterator();
        while (it.hasNext()) {
            d10.e((q1) it.next());
        }
        for (Map.Entry<Integer, f0> entry2 : this.f58689h.entrySet()) {
            d10.l0(entry2.getKey().intValue(), entry2.getValue());
        }
        String str = this.f58684c;
        if (str != null) {
            d10.s0(str);
        }
        int i10 = this.f58683b;
        if (i10 != -1) {
            d10.o0(i10);
        }
        return d10;
    }

    public final void e(@qd.l q1 navDeepLink) {
        Intrinsics.p(navDeepLink, "navDeepLink");
        this.f58688g.add(navDeepLink);
    }

    public final void f(@qd.l String uriPattern) {
        Intrinsics.p(uriPattern, "uriPattern");
        this.f58688g.add(new q1(uriPattern));
    }

    public final <T> void g(String basePath, Function1<? super v1, Unit> navDeepLink) {
        Intrinsics.p(basePath, "basePath");
        Intrinsics.p(navDeepLink, "navDeepLink");
        Intrinsics.P();
        throw null;
    }

    public final void h(@qd.l Function1<? super v1, Unit> navDeepLink) {
        Intrinsics.p(navDeepLink, "navDeepLink");
        List<q1> list = this.f58688g;
        v1 v1Var = new v1();
        navDeepLink.invoke(v1Var);
        list.add(v1Var.a());
    }

    public final <T> void i(@qd.l KClass<T> route, @qd.l String basePath, @qd.l Function1<? super v1, Unit> navDeepLink) {
        Intrinsics.p(route, "route");
        Intrinsics.p(basePath, "basePath");
        Intrinsics.p(navDeepLink, "navDeepLink");
        if (this.f58685d == null) {
            throw new IllegalStateException(("Cannot add deeplink from KClass [" + route + "]. Use the NavDestinationBuilder constructor that takes a KClass with the same arguments.").toString());
        }
        kotlinx.serialization.j jVarI = kotlinx.serialization.k0.i(route);
        Map<KType, ? extends g3<?>> map = this.f58685d;
        if (map == null) {
            Intrinsics.S("typeMap");
            throw null;
        }
        for (c0 c0Var : androidx.navigation.serialization.p.l(jVarI, map)) {
            k0 k0Var = this.f58687f.get(c0Var.d());
            if (k0Var == null || !Intrinsics.g(k0Var.b(), c0Var.c().b())) {
                throw new IllegalArgumentException(("Cannot add deeplink from KClass [" + route + "]. DeepLink contains unknown argument [" + c0Var.d() + "]. Ensure deeplink arguments matches the destination's route from KClass").toString());
            }
        }
        Map<KType, ? extends g3<?>> map2 = this.f58685d;
        if (map2 == null) {
            Intrinsics.S("typeMap");
            throw null;
        }
        e(x1.c(route, basePath, map2, navDeepLink));
    }

    @JvmName(name = "deepLinkSafeArgs")
    public final <T> void j(String basePath) {
        Intrinsics.p(basePath, "basePath");
        Intrinsics.P();
        throw null;
    }

    public final int k() {
        return this.f58683b;
    }

    @qd.m
    public final CharSequence l() {
        return this.f58686e;
    }

    @qd.l
    protected final t3<? extends D> m() {
        return this.f58682a;
    }

    @qd.m
    public final String n() {
        return this.f58684c;
    }

    @qd.l
    protected D o() {
        return (D) this.f58682a.c();
    }

    public final void p(@qd.m CharSequence charSequence) {
        this.f58686e = charSequence;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Use routes to build your NavDestination instead", replaceWith = @ReplaceWith(expression = "NavDestinationBuilder(navigator, route = id.toString())", imports = {}))
    public c2(@qd.l t3<? extends D> navigator, @androidx.annotation.d0 int i10) {
        this(navigator, i10, (String) null);
        Intrinsics.p(navigator, "navigator");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c2(@qd.l t3<? extends D> navigator, @qd.m String str) {
        this(navigator, -1, str);
        Intrinsics.p(navigator, "navigator");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c2(@qd.l t3<? extends D> navigator, @qd.m KClass<?> kClass, @qd.l Map<KType, g3<?>> typeMap) {
        this(navigator, kClass != null ? androidx.navigation.serialization.p.k(kotlinx.serialization.k0.i(kClass)) : -1, kClass != null ? androidx.navigation.serialization.p.q(kotlinx.serialization.k0.i(kClass), typeMap, null, 2, null) : null);
        Intrinsics.p(navigator, "navigator");
        Intrinsics.p(typeMap, "typeMap");
        if (kClass != null) {
            for (c0 c0Var : androidx.navigation.serialization.p.l(kotlinx.serialization.k0.i(kClass), typeMap)) {
                this.f58687f.put(c0Var.d(), c0Var.c());
            }
        }
        this.f58685d = typeMap;
    }
}
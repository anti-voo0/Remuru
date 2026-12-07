package androidx.navigation.internal;

import android.net.Uri;
import android.os.Bundle;
import androidx.navigation.a2;
import androidx.navigation.i3;
import androidx.navigation.k0;
import androidx.navigation.m0;
import androidx.navigation.q1;
import androidx.navigation.y1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: NavDestinationImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J;\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0016\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001b\u001a\u00020\u001aH\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010 \u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\f2\u000e\u0010\u000e\u001a\n\u0018\u00010\u001ej\u0004\u0018\u0001`\u001fH\u0000¢\u0006\u0004\b \u0010!J\u001f\u0010$\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\rH\u0000¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\fH\u0000¢\u0006\u0004\b&\u0010'J'\u0010)\u001a\n\u0018\u00010\u001ej\u0004\u0018\u0001`\u001f2\u000e\u0010(\u001a\n\u0018\u00010\u001ej\u0004\u0018\u0001`\u001fH\u0000¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R$\u00104\u001a\u0004\u0018\u00010\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u0010'R \u0010:\u001a\b\u0012\u0004\u0012\u00020\u0006058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R.\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0;8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR*\u0010C\u001a\u00020B2\u0006\u0010C\u001a\u00020B8\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR.\u0010\u0016\u001a\u0004\u0018\u00010\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\f8\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\bJ\u00100\u001a\u0004\bK\u00102\"\u0004\bL\u0010'R\u001e\u0010O\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010N¨\u0006P"}, d2 = {"Landroidx/navigation/internal/c0;", "", "Landroidx/navigation/a2;", "destination", "<init>", "(Landroidx/navigation/a2;)V", "Landroidx/navigation/q1;", "deepLink", "Landroid/net/Uri;", "Landroidx/navigation/NavUri;", "uri", "", "", "Landroidx/navigation/k0;", "arguments", "", "q", "(Landroidx/navigation/q1;Landroid/net/Uri;Ljava/util/Map;)Z", "navDeepLink", "", "i", "(Landroidx/navigation/q1;)V", "route", "Landroidx/navigation/a2$c;", "u", "(Ljava/lang/String;)Landroidx/navigation/a2$c;", "Landroidx/navigation/y1;", "navDeepLinkRequest", "t", "(Landroidx/navigation/y1;)Landroidx/navigation/a2$c;", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "s", "(Ljava/lang/String;Landroid/os/Bundle;)Z", "argumentName", "argument", "g", "(Ljava/lang/String;Landroidx/navigation/k0;)V", "v", "(Ljava/lang/String;)V", "args", "j", "(Landroid/os/Bundle;)Landroid/os/Bundle;", "a", "Landroidx/navigation/a2;", "m", "()Landroidx/navigation/a2;", "b", "Ljava/lang/String;", "o", "()Ljava/lang/String;", "y", "idName", "", "c", "Ljava/util/List;", "l", "()Ljava/util/List;", "deepLinks", "", "d", "Ljava/util/Map;", "k", "()Ljava/util/Map;", "w", "(Ljava/util/Map;)V", "", "id", "e", "I", "n", "()I", "x", "(I)V", "f", "p", "z", "Lkotlin/Lazy;", "Lkotlin/Lazy;", "routeDeepLink", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavDestinationImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavDestinationImpl.kt\nandroidx/navigation/internal/NavDestinationImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 6 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 7 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt$savedState$1\n*L\n1#1,213:1\n1#2:214\n1#2:234\n27#3:215\n46#3:216\n32#3,4:217\n31#3,7:227\n126#4:221\n153#4,3:222\n37#5,2:225\n106#6:235\n106#6:237\n90#6:238\n46#7:236\n*S KotlinDebug\n*F\n+ 1 NavDestinationImpl.kt\nandroidx/navigation/internal/NavDestinationImpl\n*L\n193#1:234\n193#1:215\n193#1:216\n193#1:217,4\n193#1:227,7\n193#1:221\n193#1:222,3\n193#1:225,2\n193#1:235\n198#1:237\n161#1:238\n193#1:236\n*E\n"})
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final a2 f59114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private String f59115b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final List<q1> f59116c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private Map<String, k0> f59117d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f59118e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private String f59119f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private Lazy<q1> f59120g;

    public c0(@qd.l a2 destination) {
        Intrinsics.p(destination, "destination");
        this.f59114a = destination;
        this.f59116c = new ArrayList();
        this.f59117d = new LinkedHashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e(q1 q1Var, String key) {
        Intrinsics.p(key, "key");
        return !((ArrayList) q1Var.q()).contains(key);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q1 f(String str) {
        q1.a aVar = new q1.a();
        aVar.g(str);
        return aVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(q1 q1Var, String key) {
        Intrinsics.p(key, "key");
        return !((ArrayList) q1Var.q()).contains(key);
    }

    private final boolean q(q1 q1Var, Uri uri, Map<String, k0> map) {
        final Bundle bundleX = q1Var.x(uri, map);
        return ((ArrayList) m0.a(map, new Function1() { // from class: androidx.navigation.internal.b0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(c0.r(bundleX, (String) obj));
            }
        })).isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean r(Bundle source, String key) {
        Intrinsics.p(key, "key");
        Intrinsics.p(source, "source");
        return !source.containsKey(key);
    }

    public final void g(@qd.l String argumentName, @qd.l k0 argument) {
        Intrinsics.p(argumentName, "argumentName");
        Intrinsics.p(argument, "argument");
        this.f59117d.put(argumentName, argument);
    }

    public final void i(@qd.l final q1 navDeepLink) {
        Intrinsics.p(navDeepLink, "navDeepLink");
        List<String> listA = m0.a(this.f59117d, new Function1() { // from class: androidx.navigation.internal.y
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(c0.h(navDeepLink, (String) obj));
            }
        });
        if (((ArrayList) listA).isEmpty()) {
            this.f59116c.add(navDeepLink);
            return;
        }
        throw new IllegalArgumentException(("Deep link " + navDeepLink.G() + " can't be used to open destination " + this.f59114a + ".\nFollowing required arguments are missing: " + listA).toString());
    }

    @qd.m
    public final Bundle j(@qd.m Bundle bundle) {
        if (bundle == null && this.f59117d.isEmpty()) {
            return null;
        }
        MapsKt.z();
        Pair[] pairArr = new Pair[0];
        Bundle bundleB = androidx.core.os.e.b((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        for (Map.Entry<String, k0> entry : this.f59117d.entrySet()) {
            entry.getValue().f(entry.getKey(), bundleB);
        }
        if (bundle != null) {
            bundleB.putAll(bundle);
            for (Map.Entry<String, k0> entry2 : this.f59117d.entrySet()) {
                String key = entry2.getKey();
                k0 value = entry2.getValue();
                if (!value.d() && !value.g(key, bundleB)) {
                    StringBuilder sbA = androidx.appcompat.view.g.a("Wrong argument type for '", key, "' in argument savedState. ");
                    sbA.append(value.b().c());
                    sbA.append(" expected.");
                    throw new IllegalArgumentException(sbA.toString().toString());
                }
            }
        }
        return bundleB;
    }

    @qd.l
    public final Map<String, k0> k() {
        return this.f59117d;
    }

    @qd.l
    public final List<q1> l() {
        return this.f59116c;
    }

    @qd.l
    public final a2 m() {
        return this.f59114a;
    }

    public final int n() {
        return this.f59118e;
    }

    @qd.m
    public final String o() {
        return this.f59115b;
    }

    @qd.m
    public final String p() {
        return this.f59119f;
    }

    public final boolean s(@qd.l String route, @qd.m Bundle bundle) {
        Intrinsics.p(route, "route");
        if (Intrinsics.g(this.f59119f, route)) {
            return true;
        }
        a2.c cVarU = u(route);
        if (Intrinsics.g(this.f59114a, cVarU != null ? cVarU.b() : null)) {
            return cVarU.d(bundle);
        }
        return false;
    }

    @qd.m
    public final a2.c t(@qd.l y1 navDeepLinkRequest) {
        Intrinsics.p(navDeepLinkRequest, "navDeepLinkRequest");
        if (this.f59116c.isEmpty()) {
            return null;
        }
        a2.c cVar = null;
        for (q1 q1Var : this.f59116c) {
            Uri uriC = navDeepLinkRequest.c();
            if (q1Var.O(navDeepLinkRequest)) {
                Bundle bundleV = uriC != null ? q1Var.v(uriC, this.f59117d) : null;
                int iK = q1Var.k(uriC);
                String strA = navDeepLinkRequest.a();
                boolean z10 = strA != null && strA.equals(q1Var.p());
                String strB = navDeepLinkRequest.b();
                int iC = strB != null ? q1Var.C(strB) : -1;
                if (bundleV == null) {
                    if (z10 || iC > -1) {
                        if (q(q1Var, uriC, this.f59117d)) {
                        }
                    }
                }
                a2.c cVar2 = new a2.c(this.f59114a, bundleV, q1Var.H(), iK, z10, iC);
                if (cVar == null || cVar2.compareTo(cVar) > 0) {
                    cVar = cVar2;
                }
            }
        }
        return cVar;
    }

    @qd.m
    public final a2.c u(@qd.l String route) {
        q1 value;
        Intrinsics.p(route, "route");
        Lazy<q1> lazy = this.f59120g;
        if (lazy == null || (value = lazy.getValue()) == null) {
            return null;
        }
        a2.f58648f.getClass();
        Uri uriA = i3.a("android-app://androidx.navigation/".concat(route));
        Bundle bundleV = value.v(uriA, this.f59117d);
        if (bundleV == null) {
            return null;
        }
        return new a2.c(this.f59114a, bundleV, value.H(), value.k(uriA), false, -1);
    }

    public final void v(@qd.l String argumentName) {
        Intrinsics.p(argumentName, "argumentName");
        this.f59117d.remove(argumentName);
    }

    public final void w(@qd.l Map<String, k0> map) {
        Intrinsics.p(map, "<set-?>");
        this.f59117d = map;
    }

    public final void x(int i10) {
        this.f59118e = i10;
        this.f59115b = null;
    }

    public final void y(@qd.m String str) {
        this.f59115b = str;
    }

    public final void z(@qd.m String str) {
        if (str == null) {
            x(0);
        } else {
            if (StringsKt.O3(str)) {
                throw new IllegalArgumentException("Cannot have an empty route");
            }
            a2.f58648f.getClass();
            final String strConcat = "android-app://androidx.navigation/".concat(str);
            q1.a aVar = new q1.a();
            aVar.g(strConcat);
            final q1 q1VarA = aVar.a();
            List<String> listA = m0.a(this.f59117d, new Function1() { // from class: androidx.navigation.internal.z
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(c0.e(q1VarA, (String) obj));
                }
            });
            if (!((ArrayList) listA).isEmpty()) {
                StringBuilder sbA = androidx.appcompat.view.g.a("Cannot set route \"", str, "\" for destination ");
                sbA.append(this.f59114a);
                sbA.append(". Following required arguments are missing: ");
                sbA.append(listA);
                throw new IllegalArgumentException(sbA.toString().toString());
            }
            this.f59120g = LazyKt.c(new Function0() { // from class: androidx.navigation.internal.a0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return c0.f(strConcat);
                }
            });
            x(strConcat.hashCode());
        }
        this.f59119f = str;
    }
}
package androidx.navigation;

import android.app.Application;
import android.os.Bundle;
import androidx.annotation.c1;
import androidx.lifecycle.d0;
import androidx.lifecycle.k2;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: NavBackStackEntry.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 l2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001,B_\b\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\n¢\u0006\u0004\b\u0013\u0010\u0014B#\b\u0017\u0012\u0006\u0010\u0015\u001a\u00020\u0000\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\n¢\u0006\u0004\b\u0013\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u001b\u0010 \u001a\u00020\u001a2\n\u0010\u001f\u001a\u00060\tj\u0002`\nH\u0007¢\u0006\u0004\b \u0010!J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0096\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0010H\u0016¢\u0006\u0004\b*\u0010+R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R*\u0010\b\u001a\u00020\u00072\u0006\u00100\u001a\u00020\u00078\u0006@GX\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010\u000b\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\"\u0010\r\u001a\u00020\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b.\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b3\u0010D\u001a\u0004\bE\u0010+R\"\u0010\u0012\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b<\u00108\u001a\u0004\bF\u0010:R\u0014\u0010I\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010HR\u001b\u0010N\u001a\u00020J8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b9\u0010K\u001a\u0004\bL\u0010MR#\u0010\u0016\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\n8FX\u0086\u0084\u0002¢\u0006\f\u001a\u0004\b1\u0010:*\u0004\bO\u0010PR\u001b\u0010U\u001a\u00020Q8VX\u0096\u0084\u0002¢\u0006\f\u001a\u0004\bR\u0010S*\u0004\bT\u0010PR$\u0010X\u001a\u00020\f2\u0006\u00100\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bV\u0010=\"\u0004\bW\u0010?R\u001b\u0010]\u001a\u00020Y8VX\u0096\u0084\u0002¢\u0006\f\u001a\u0004\bZ\u0010[*\u0004\b\\\u0010PR\u001b\u0010b\u001a\u00020^8VX\u0096\u0084\u0002¢\u0006\f\u001a\u0004\b_\u0010`*\u0004\ba\u0010PR\u0014\u0010f\u001a\u00020c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bd\u0010eR\u001b\u0010k\u001a\u00020g8VX\u0096\u0084\u0002¢\u0006\f\u001a\u0004\bh\u0010i*\u0004\bj\u0010P¨\u0006m"}, d2 = {"Landroidx/navigation/p0;", "Landroidx/lifecycle/o0;", "Landroidx/lifecycle/o2;", "Landroidx/lifecycle/a0;", "Landroidx/savedstate/m;", "Landroidx/navigation/internal/h;", "context", "Landroidx/navigation/a2;", "destination", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "immutableArgs", "Landroidx/lifecycle/d0$b;", "hostLifecycleState", "Landroidx/navigation/l3;", "viewModelStoreProvider", "", "id", "savedState", "<init>", "(Landroidx/navigation/internal/h;Landroidx/navigation/a2;Landroid/os/Bundle;Landroidx/lifecycle/d0$b;Landroidx/navigation/l3;Ljava/lang/String;Landroid/os/Bundle;)V", "entry", "arguments", "(Landroidx/navigation/p0;Landroid/os/Bundle;)V", "Landroidx/lifecycle/d0$a;", "event", "", "q", "(Landroidx/lifecycle/d0$a;)V", "w", "()V", "outBundle", "r", "(Landroid/os/Bundle;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "Landroidx/navigation/internal/h;", "d", "()Landroidx/navigation/internal/h;", "value", "b", "Landroidx/navigation/a2;", "f", "()Landroidx/navigation/a2;", "t", "(Landroidx/navigation/a2;)V", "c", "Landroid/os/Bundle;", "i", "()Landroid/os/Bundle;", "Landroidx/lifecycle/d0$b;", "g", "()Landroidx/lifecycle/d0$b;", "u", "(Landroidx/lifecycle/d0$b;)V", "e", "Landroidx/navigation/l3;", "p", "()Landroidx/navigation/l3;", "Ljava/lang/String;", "h", "l", "Landroidx/navigation/internal/f;", "Landroidx/navigation/internal/f;", "impl", "Landroidx/lifecycle/m1;", "Lkotlin/Lazy;", "m", "()Landroidx/lifecycle/m1;", "savedStateHandle", "getArguments$delegate", "(Landroidx/navigation/p0;)Ljava/lang/Object;", "Landroidx/lifecycle/d0;", "getLifecycle", "()Landroidx/lifecycle/d0;", "getLifecycle$delegate", "lifecycle", "k", "v", "maxLifecycle", "Landroidx/lifecycle/n2;", "getViewModelStore", "()Landroidx/lifecycle/n2;", "getViewModelStore$delegate", "viewModelStore", "Landroidx/lifecycle/k2$c;", "getDefaultViewModelProviderFactory", "()Landroidx/lifecycle/k2$c;", "getDefaultViewModelProviderFactory$delegate", "defaultViewModelProviderFactory", "Lx2/a;", "getDefaultViewModelCreationExtras", "()Lx2/a;", "defaultViewModelCreationExtras", "Landroidx/savedstate/j;", "getSavedStateRegistry", "()Landroidx/savedstate/j;", "getSavedStateRegistry$delegate", "savedStateRegistry", "j", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavBackStackEntry.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavBackStackEntry.android.kt\nandroidx/navigation/NavBackStackEntry\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,172:1\n1734#2,3:173\n1863#2,2:176\n*S KotlinDebug\n*F\n+ 1 NavBackStackEntry.android.kt\nandroidx/navigation/NavBackStackEntry\n*L\n153#1:173,3\n162#1:176,2\n*E\n"})
public final class p0 implements androidx.lifecycle.o0, androidx.lifecycle.o2, androidx.lifecycle.a0, androidx.savedstate.m {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    public static final a f59236j = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private final androidx.navigation.internal.h f59237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private a2 f59238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final Bundle f59239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private d0.b f59240d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final l3 f59241e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final String f59242f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private final Bundle f59243g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final androidx.navigation.internal.f f59244h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final Lazy f59245i;

    /* JADX INFO: compiled from: NavBackStackEntry.android.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Je\u0010\u0013\u001a\u00020\u00122\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0010\b\u0002\u0010\n\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u0010\b\u0002\u0010\u0011\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\tH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Landroidx/navigation/p0$a;", "", "<init>", "()V", "Landroidx/navigation/internal/h;", "context", "Landroidx/navigation/a2;", "destination", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "arguments", "Landroidx/lifecycle/d0$b;", "hostLifecycleState", "Landroidx/navigation/l3;", "viewModelStoreProvider", "", "id", "savedState", "Landroidx/navigation/p0;", "a", "(Landroidx/navigation/internal/h;Landroidx/navigation/a2;Landroid/os/Bundle;Landroidx/lifecycle/d0$b;Landroidx/navigation/l3;Ljava/lang/String;Landroid/os/Bundle;)Landroidx/navigation/p0;", "c", "()Ljava/lang/String;", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public static /* synthetic */ p0 b(a aVar, androidx.navigation.internal.h hVar, a2 a2Var, Bundle bundle, d0.b bVar, l3 l3Var, String str, Bundle bundle2, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                bundle = null;
            }
            if ((i10 & 8) != 0) {
                bVar = d0.b.CREATED;
            }
            if ((i10 & 16) != 0) {
                l3Var = null;
            }
            if ((i10 & 32) != 0) {
                str = aVar.c();
            }
            if ((i10 & 64) != 0) {
                bundle2 = null;
            }
            return aVar.a(hVar, a2Var, bundle, bVar, l3Var, str, bundle2);
        }

        @qd.l
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        public final p0 a(@qd.m androidx.navigation.internal.h hVar, @qd.l a2 destination, @qd.m Bundle bundle, @qd.l d0.b hostLifecycleState, @qd.m l3 l3Var, @qd.l String id2, @qd.m Bundle bundle2) {
            Intrinsics.p(destination, "destination");
            Intrinsics.p(hostLifecycleState, "hostLifecycleState");
            Intrinsics.p(id2, "id");
            return new p0(hVar, destination, bundle, hostLifecycleState, l3Var, id2, bundle2, null);
        }

        @qd.l
        public final String c() {
            return o0.a("toString(...)");
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public /* synthetic */ p0(androidx.navigation.internal.h hVar, a2 a2Var, Bundle bundle, d0.b bVar, l3 l3Var, String str, Bundle bundle2, DefaultConstructorMarker defaultConstructorMarker) {
        this(hVar, a2Var, bundle, bVar, l3Var, str, bundle2);
    }

    public static androidx.lifecycle.m1 a(p0 p0Var) {
        return p0Var.f59244h.s();
    }

    private static Object c(p0 p0Var) {
        return Reflection.t(new PropertyReference0Impl(p0Var.f59244h, androidx.navigation.internal.f.class, "arguments", "getArguments$navigation_common_release()Landroid/os/Bundle;", 0));
    }

    private static Object e(p0 p0Var) {
        return Reflection.t(new PropertyReference0Impl(p0Var.f59244h, androidx.navigation.internal.f.class, "defaultViewModelProviderFactory", "getDefaultViewModelProviderFactory$navigation_common_release()Landroidx/lifecycle/ViewModelProvider$Factory;", 0));
    }

    private static Object j(p0 p0Var) {
        return Reflection.t(new PropertyReference0Impl(p0Var.f59244h, androidx.navigation.internal.f.class, "lifecycle", "getLifecycle$navigation_common_release()Landroidx/lifecycle/LifecycleRegistry;", 0));
    }

    private static Object n(p0 p0Var) {
        return Reflection.t(new PropertyReference0Impl(p0Var.f59244h, androidx.navigation.internal.f.class, "savedStateRegistry", "getSavedStateRegistry$navigation_common_release()Landroidx/savedstate/SavedStateRegistry;", 0));
    }

    private static Object o(p0 p0Var) {
        return Reflection.t(new PropertyReference0Impl(p0Var.f59244h, androidx.navigation.internal.f.class, "viewModelStore", "getViewModelStore$navigation_common_release()Landroidx/lifecycle/ViewModelStore;", 0));
    }

    private static final androidx.lifecycle.m1 s(p0 p0Var) {
        return p0Var.f59244h.s();
    }

    @qd.m
    public final Bundle b() {
        return this.f59244h.e();
    }

    @qd.m
    public final androidx.navigation.internal.h d() {
        return this.f59237a;
    }

    public boolean equals(@qd.m Object obj) {
        Set<String> setKeySet;
        if (obj != null && (obj instanceof p0)) {
            p0 p0Var = (p0) obj;
            if (Intrinsics.g(this.f59242f, p0Var.f59242f) && Intrinsics.g(this.f59238b, p0Var.f59238b) && Intrinsics.g(this.f59244h.o(), p0Var.f59244h.o()) && Intrinsics.g(this.f59244h.t(), p0Var.f59244h.t())) {
                if (Intrinsics.g(this.f59239c, p0Var.f59239c)) {
                    return true;
                }
                Bundle bundle = this.f59239c;
                if (bundle != null && (setKeySet = bundle.keySet()) != null) {
                    Set<String> set = setKeySet;
                    if ((set instanceof Collection) && set.isEmpty()) {
                        return true;
                    }
                    for (String str : set) {
                        Object obj2 = this.f59239c.get(str);
                        Bundle bundle2 = p0Var.f59239c;
                        if (!Intrinsics.g(obj2, bundle2 != null ? bundle2.get(str) : null)) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @qd.l
    public final a2 f() {
        return this.f59238b;
    }

    @qd.l
    public final d0.b g() {
        return this.f59240d;
    }

    @Override // androidx.lifecycle.a0
    @qd.l
    public x2.a getDefaultViewModelCreationExtras() {
        x2.f fVarH = this.f59244h.h();
        androidx.navigation.internal.h hVar = this.f59237a;
        Object objA = hVar != null ? hVar.a() : null;
        Application application = objA instanceof Application ? (Application) objA : null;
        if (application != null) {
            fVarH.c(k2.a.f46854h, application);
        }
        return fVarH;
    }

    @Override // androidx.lifecycle.a0
    @qd.l
    public k2.c getDefaultViewModelProviderFactory() {
        return this.f59244h.i();
    }

    @Override // androidx.lifecycle.o0
    @qd.l
    public androidx.lifecycle.d0 getLifecycle() {
        return this.f59244h.o();
    }

    @Override // androidx.savedstate.m
    @qd.l
    public androidx.savedstate.j getSavedStateRegistry() {
        return this.f59244h.t();
    }

    @Override // androidx.lifecycle.o2
    @qd.l
    public androidx.lifecycle.n2 getViewModelStore() {
        return this.f59244h.w();
    }

    @qd.l
    public final String h() {
        return this.f59242f;
    }

    public int hashCode() {
        Set<String> setKeySet;
        int iHashCode = this.f59238b.hashCode() + (this.f59242f.hashCode() * 31);
        Bundle bundle = this.f59239c;
        if (bundle != null && (setKeySet = bundle.keySet()) != null) {
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                int i10 = iHashCode * 31;
                Object obj = this.f59239c.get((String) it.next());
                iHashCode = i10 + (obj != null ? obj.hashCode() : 0);
            }
        }
        return this.f59244h.t().hashCode() + ((this.f59244h.o().hashCode() + (iHashCode * 31)) * 31);
    }

    @qd.m
    public final Bundle i() {
        return this.f59239c;
    }

    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final d0.b k() {
        return this.f59244h.p();
    }

    @qd.m
    public final Bundle l() {
        return this.f59243g;
    }

    @qd.l
    @androidx.annotation.l0
    public final androidx.lifecycle.m1 m() {
        return (androidx.lifecycle.m1) this.f59245i.getValue();
    }

    @qd.m
    public final l3 p() {
        return this.f59241e;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final void q(@qd.l d0.a event) {
        Intrinsics.p(event, "event");
        this.f59244h.y(event);
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final void r(@qd.l Bundle outBundle) {
        Intrinsics.p(outBundle, "outBundle");
        this.f59244h.B(outBundle);
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final void t(@qd.l a2 a2Var) {
        Intrinsics.p(a2Var, "<set-?>");
        this.f59238b = a2Var;
    }

    @qd.l
    public String toString() {
        return this.f59244h.toString();
    }

    public final void u(@qd.l d0.b bVar) {
        Intrinsics.p(bVar, "<set-?>");
        this.f59240d = bVar;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final void v(@qd.l d0.b value) {
        Intrinsics.p(value, "value");
        this.f59244h.E(value);
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final void w() {
        this.f59244h.G();
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    private p0(androidx.navigation.internal.h hVar, a2 a2Var, Bundle bundle, d0.b bVar, l3 l3Var, String str, Bundle bundle2) {
        this.f59237a = hVar;
        this.f59238b = a2Var;
        this.f59239c = bundle;
        this.f59240d = bVar;
        this.f59241e = l3Var;
        this.f59242f = str;
        this.f59243g = bundle2;
        this.f59244h = new androidx.navigation.internal.f(this);
        this.f59245i = LazyKt.c(new Function0() { // from class: androidx.navigation.n0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return p0.a(this.f59231a);
            }
        });
    }

    /* synthetic */ p0(androidx.navigation.internal.h hVar, a2 a2Var, Bundle bundle, d0.b bVar, l3 l3Var, String str, Bundle bundle2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(hVar, a2Var, (i10 & 4) != 0 ? null : bundle, (i10 & 8) != 0 ? d0.b.CREATED : bVar, (i10 & 16) != 0 ? null : l3Var, (i10 & 32) != 0 ? f59236j.c() : str, (i10 & 64) != 0 ? null : bundle2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public p0(@qd.l p0 entry, @qd.m Bundle bundle) {
        this(entry.f59237a, entry.f59238b, bundle, entry.f59240d, entry.f59241e, entry.f59242f, entry.f59243g);
        Intrinsics.p(entry, "entry");
        this.f59244h.D(entry.f59240d);
        this.f59244h.E(entry.f59244h.p());
    }

    public p0(p0 p0Var, Bundle bundle, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(p0Var, (i10 & 2) != 0 ? p0Var.f59244h.e() : bundle);
    }
}
package androidx.navigation.internal;

import android.os.Bundle;
import androidx.annotation.c1;
import androidx.lifecycle.d0;
import androidx.lifecycle.g2;
import androidx.lifecycle.k2;
import androidx.lifecycle.m1;
import androidx.lifecycle.n2;
import androidx.lifecycle.p1;
import androidx.lifecycle.q0;
import androidx.lifecycle.u1;
import androidx.navigation.a2;
import androidx.navigation.l3;
import androidx.navigation.p0;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: NavBackStackEntryImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0015B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0010\u001a\u00020\b2\n\u0010\u000f\u001a\u00060\rj\u0002`\u000eH\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u00198\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\"\u0010&\u001a\u00020\u001f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010+\u001a\n\u0018\u00010\rj\u0004\u0018\u0001`\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\"\u00103\u001a\u00020,8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001c\u00108\u001a\u0004\u0018\u0001048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u00105\u001a\u0004\b6\u00107R\u001a\u0010<\u001a\u00020\u00128\u0000X\u0080\u0004¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010\u0014R\"\u0010?\u001a\n\u0018\u00010\rj\u0004\u0018\u0001`\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b=\u0010(\u001a\u0004\b>\u0010*R\u001a\u0010E\u001a\u00020@8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\"\u0010L\u001a\u00020F8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\"\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u001b\u0010P\u001a\u00020M8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010N\u001a\u0004\b9\u0010OR\u001a\u0010U\u001a\u00020Q8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b/\u0010R\u001a\u0004\bS\u0010TR*\u0010Y\u001a\u00020,2\u0006\u0010V\u001a\u00020,8\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\b;\u0010.\u001a\u0004\bW\u00100\"\u0004\bX\u00102R\u001a\u0010]\u001a\u00020Z8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b)\u0010[\u001a\u0004\bA\u0010\\R\u001b\u0010_\u001a\u00020Z8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bS\u0010N\u001a\u0004\b^\u0010\\R\u001c\u0010`\u001a\n\u0018\u00010\rj\u0004\u0018\u0001`\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b-\u0010*R\u0014\u0010d\u001a\u00020a8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bb\u0010cR\u0014\u0010h\u001a\u00020e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bf\u0010gR\u0014\u0010k\u001a\u00020i8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b=\u0010jR\u0014\u0010o\u001a\u00020l8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bm\u0010n¨\u0006p"}, d2 = {"Landroidx/navigation/internal/f;", "", "Landroidx/navigation/p0;", "entry", "<init>", "(Landroidx/navigation/p0;)V", "Landroidx/lifecycle/d0$a;", "event", "", "y", "(Landroidx/lifecycle/d0$a;)V", "G", "()V", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "outBundle", "B", "(Landroid/os/Bundle;)V", "", "toString", "()Ljava/lang/String;", "a", "Landroidx/navigation/p0;", "k", "()Landroidx/navigation/p0;", "Landroidx/navigation/internal/h;", "b", "Landroidx/navigation/internal/h;", "f", "()Landroidx/navigation/internal/h;", "context", "Landroidx/navigation/a2;", "c", "Landroidx/navigation/a2;", "j", "()Landroidx/navigation/a2;", "C", "(Landroidx/navigation/a2;)V", "destination", "d", "Landroid/os/Bundle;", "n", "()Landroid/os/Bundle;", "immutableArgs", "Landroidx/lifecycle/d0$b;", "e", "Landroidx/lifecycle/d0$b;", "l", "()Landroidx/lifecycle/d0$b;", "D", "(Landroidx/lifecycle/d0$b;)V", "hostLifecycleState", "Landroidx/navigation/l3;", "Landroidx/navigation/l3;", "x", "()Landroidx/navigation/l3;", "viewModelStoreProvider", "g", "Ljava/lang/String;", "m", "id", "h", "r", "savedState", "Landroidx/savedstate/l;", "i", "Landroidx/savedstate/l;", "v", "()Landroidx/savedstate/l;", "savedStateRegistryController", "", "Z", "u", "()Z", "F", "(Z)V", "savedStateRegistryAttached", "Landroidx/lifecycle/u1;", "Lkotlin/Lazy;", "()Landroidx/lifecycle/u1;", "defaultFactory", "Landroidx/lifecycle/q0;", "Landroidx/lifecycle/q0;", "o", "()Landroidx/lifecycle/q0;", "lifecycle", "maxState", "p", "E", "maxLifecycle", "Landroidx/lifecycle/k2$c;", "Landroidx/lifecycle/k2$c;", "()Landroidx/lifecycle/k2$c;", "defaultViewModelProviderFactory", "q", "navResultSavedStateFactory", "arguments", "Landroidx/lifecycle/m1;", "s", "()Landroidx/lifecycle/m1;", "savedStateHandle", "Landroidx/lifecycle/n2;", "w", "()Landroidx/lifecycle/n2;", "viewModelStore", "Lx2/f;", "()Lx2/f;", "defaultViewModelCreationExtras", "Landroidx/savedstate/j;", "t", "()Landroidx/savedstate/j;", "savedStateRegistry", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavBackStackEntryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavBackStackEntryImpl.kt\nandroidx/navigation/internal/NavBackStackEntryImpl\n+ 2 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 7 InitializerViewModelFactory.kt\nandroidx/lifecycle/viewmodel/InitializerViewModelFactoryKt\n*L\n1#1,166:1\n27#2:167\n46#2:168\n32#2,4:169\n31#2,7:179\n126#3:173\n153#3,3:174\n37#4,2:177\n1#5:186\n1#5:188\n106#6:187\n32#7:189\n69#7,2:190\n*S KotlinDebug\n*F\n+ 1 NavBackStackEntryImpl.kt\nandroidx/navigation/internal/NavBackStackEntryImpl\n*L\n62#1:167\n62#1:168\n62#1:169,4\n62#1:179,7\n62#1:173\n62#1:174,3\n62#1:177,2\n62#1:186\n62#1:187\n161#1:189\n161#1:190,2\n*E\n"})
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final p0 f59122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final h f59123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private a2 f59124c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final Bundle f59125d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private d0.b f59126e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private final l3 f59127f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final String f59128g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private final Bundle f59129h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final androidx.savedstate.l f59130i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f59131j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final Lazy f59132k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final q0 f59133l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private d0.b f59134m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private final k2.c f59135n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private final Lazy f59136o;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: NavBackStackEntryImpl.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/navigation/internal/f$a;", "Landroidx/lifecycle/g2;", "Landroidx/lifecycle/m1;", "handle", "<init>", "(Landroidx/lifecycle/m1;)V", "a", "Landroidx/lifecycle/m1;", "b", "()Landroidx/lifecycle/m1;", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class a extends g2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final m1 f59137a;

        public a(@qd.l m1 handle) {
            Intrinsics.p(handle, "handle");
            this.f59137a = handle;
        }

        @qd.l
        public final m1 b() {
            return this.f59137a;
        }
    }

    public f(@qd.l p0 entry) {
        Intrinsics.p(entry, "entry");
        this.f59122a = entry;
        this.f59123b = entry.d();
        this.f59124c = entry.f();
        this.f59125d = entry.i();
        this.f59126e = entry.g();
        this.f59127f = entry.p();
        this.f59128g = entry.h();
        this.f59129h = entry.l();
        this.f59130i = androidx.savedstate.l.f63059c.b(entry);
        this.f59132k = LazyKt.c(new d());
        this.f59133l = new q0(entry);
        this.f59134m = d0.b.INITIALIZED;
        this.f59135n = g();
        this.f59136o = LazyKt.c(new e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a A(x2.a initializer) {
        Intrinsics.p(initializer, "$this$initializer");
        return new a(p1.b(initializer));
    }

    public static u1 c() {
        return new u1();
    }

    private static final u1 d() {
        return new u1();
    }

    private final k2.c q() {
        return (k2.c) this.f59136o.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k2.c z() {
        x2.d dVar = new x2.d();
        dVar.a(Reflection.d(a.class), new c());
        return dVar.b();
    }

    @c1({c1.a.LIBRARY_GROUP})
    public final void B(@qd.l Bundle outBundle) {
        Intrinsics.p(outBundle, "outBundle");
        this.f59130i.e(outBundle);
    }

    public final void C(@qd.l a2 a2Var) {
        Intrinsics.p(a2Var, "<set-?>");
        this.f59124c = a2Var;
    }

    public final void D(@qd.l d0.b bVar) {
        Intrinsics.p(bVar, "<set-?>");
        this.f59126e = bVar;
    }

    public final void E(@qd.l d0.b maxState) {
        Intrinsics.p(maxState, "maxState");
        this.f59134m = maxState;
        G();
    }

    public final void F(boolean z10) {
        this.f59131j = z10;
    }

    public final void G() {
        if (!this.f59131j) {
            this.f59130i.c();
            this.f59131j = true;
            if (this.f59127f != null) {
                p1.c(this.f59122a);
            }
            this.f59130i.d(this.f59129h);
        }
        if (this.f59126e.ordinal() < this.f59134m.ordinal()) {
            this.f59133l.v(this.f59126e);
        } else {
            this.f59133l.v(this.f59134m);
        }
    }

    @qd.m
    public final Bundle e() {
        if (this.f59125d == null) {
            return null;
        }
        MapsKt.z();
        Pair[] pairArr = new Pair[0];
        Bundle bundleB = androidx.core.os.e.b((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        androidx.savedstate.n.g(bundleB, this.f59125d);
        return bundleB;
    }

    @qd.m
    public final h f() {
        return this.f59123b;
    }

    @qd.l
    public final u1 g() {
        return (u1) this.f59132k.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    public final x2.f h() {
        x2.f fVar = new x2.f(null, 1, 0 == true ? 1 : 0);
        fVar.c(p1.f46894c, this.f59122a);
        fVar.c(p1.f46895d, this.f59122a);
        Bundle bundleE = e();
        if (bundleE != null) {
            fVar.c(p1.f46896e, bundleE);
        }
        return fVar;
    }

    @qd.l
    public final k2.c i() {
        return this.f59135n;
    }

    @qd.l
    public final a2 j() {
        return this.f59124c;
    }

    @qd.l
    public final p0 k() {
        return this.f59122a;
    }

    @qd.l
    public final d0.b l() {
        return this.f59126e;
    }

    @qd.l
    public final String m() {
        return this.f59128g;
    }

    @qd.m
    public final Bundle n() {
        return this.f59125d;
    }

    @qd.l
    public final q0 o() {
        return this.f59133l;
    }

    @qd.l
    public final d0.b p() {
        return this.f59134m;
    }

    @qd.m
    public final Bundle r() {
        return this.f59129h;
    }

    @qd.l
    public final m1 s() {
        if (!this.f59131j) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's SavedStateHandle until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).");
        }
        if (this.f59133l.d() != d0.b.DESTROYED) {
            return ((a) k2.b.d(k2.f46849b, this.f59122a, q(), null, 4, null).f(Reflection.d(a.class))).b();
        }
        throw new IllegalStateException("You cannot access the NavBackStackEntry's SavedStateHandle after the NavBackStackEntry is destroyed.");
    }

    @qd.l
    public final androidx.savedstate.j t() {
        return this.f59130i.b();
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(((ClassReference) Reflection.d(this.f59122a.getClass())).V());
        sb2.append("(" + this.f59128g + ')');
        sb2.append(" destination=");
        sb2.append(this.f59124c);
        String string = sb2.toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    public final boolean u() {
        return this.f59131j;
    }

    @qd.l
    public final androidx.savedstate.l v() {
        return this.f59130i;
    }

    @qd.l
    public final n2 w() {
        if (!this.f59131j) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's ViewModels until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).");
        }
        if (this.f59133l.d() == d0.b.DESTROYED) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's ViewModels after the NavBackStackEntry is destroyed.");
        }
        l3 l3Var = this.f59127f;
        if (l3Var != null) {
            return l3Var.a(this.f59128g);
        }
        throw new IllegalStateException("You must call setViewModelStore() on your NavHostController before accessing the ViewModelStore of a navigation graph.");
    }

    @qd.m
    public final l3 x() {
        return this.f59127f;
    }

    public final void y(@qd.l d0.a event) {
        Intrinsics.p(event, "event");
        this.f59122a.u(event.e());
        this.f59126e = event.e();
        G();
    }
}
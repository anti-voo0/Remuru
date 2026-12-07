package androidx.savedstate.internal;

import android.os.Bundle;
import androidx.annotation.l0;
import androidx.lifecycle.d0;
import androidx.lifecycle.j0;
import androidx.lifecycle.o0;
import androidx.savedstate.j;
import androidx.savedstate.m;
import androidx.savedstate.n;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;

/* JADX INFO: compiled from: SavedStateRegistryImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0000\u0018\u0000 22\u00020\u0001:\u0001\u001eB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\f2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u00052\u000e\u0010\u0019\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\fH\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001d\u001a\u00020\u00052\n\u0010\u001c\u001a\u00060\u000bj\u0002`\fH\u0001¢\u0006\u0004\b\u001d\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R \u0010+\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000f0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010.\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010-R\u001e\u00100\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010/R$\u00104\u001a\u00020,2\u0006\u00101\u001a\u00020,8G@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0013\u0010-\u001a\u0004\b2\u00103R\"\u00108\u001a\u00020,8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b5\u0010-\u001a\u0004\b5\u00103\"\u0004\b6\u00107¨\u00069"}, d2 = {"Landroidx/savedstate/internal/d;", "", "Landroidx/savedstate/m;", "owner", "Lkotlin/Function0;", "", "onAttach", "<init>", "(Landroidx/savedstate/m;Lkotlin/jvm/functions/Function0;)V", "", "key", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "e", "(Ljava/lang/String;)Landroid/os/Bundle;", "Landroidx/savedstate/j$b;", "provider", "n", "(Ljava/lang/String;Landroidx/savedstate/j$b;)V", "g", "(Ljava/lang/String;)Landroidx/savedstate/j$b;", "p", "(Ljava/lang/String;)V", "j", "()V", "savedState", "l", "(Landroid/os/Bundle;)V", "outBundle", "m", "a", "Landroidx/savedstate/m;", "b", "Lkotlin/jvm/functions/Function0;", "f", "()Lkotlin/jvm/functions/Function0;", "Landroidx/savedstate/internal/e;", "c", "Landroidx/savedstate/internal/e;", "lock", "", "d", "Ljava/util/Map;", "keyToProviders", "", "Z", "attached", "Landroid/os/Bundle;", "restoredState", "value", "i", "()Z", "isRestored", "h", "o", "(Z)V", "isAllowingSavingState", "savedstate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSavedStateRegistryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedStateRegistryImpl.kt\nandroidx/savedstate/internal/SavedStateRegistryImpl\n+ 2 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 3 SynchronizedObject.kt\nandroidx/savedstate/internal/SynchronizedObjectKt\n+ 4 SynchronizedObject.jvm.kt\nandroidx/savedstate/internal/SynchronizedObject_jvmKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt\n+ 7 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 8 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,154:1\n90#2:155\n106#2:156\n90#2:157\n90#2:165\n106#2:186\n90#2:189\n106#2:190\n41#3:158\n41#3:160\n41#3:162\n41#3:187\n23#4:159\n23#4:161\n23#4:163\n23#4:188\n1#5:164\n1#5:185\n27#6:166\n46#6:167\n32#6,4:168\n31#6,7:178\n126#7:172\n153#7,3:173\n37#8,2:176\n*S KotlinDebug\n*F\n+ 1 SavedStateRegistryImpl.kt\nandroidx/savedstate/internal/SavedStateRegistryImpl\n*L\n55#1:155\n56#1:156\n57#1:157\n121#1:165\n135#1:186\n144#1:189\n145#1:190\n66#1:158\n75#1:160\n84#1:162\n137#1:187\n66#1:159\n75#1:161\n84#1:163\n137#1:188\n135#1:185\n135#1:166\n135#1:167\n135#1:168,4\n135#1:178,7\n135#1:172\n135#1:173,3\n135#1:176,2\n*E\n"})
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final m f63048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final Function0<Unit> f63049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final e f63050c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final Map<String, j.b> f63051d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f63052e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private Bundle f63053f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f63054g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f63055h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @l
    private static final String f63047j = "androidx.lifecycle.BundlableSavedStateRegistry.key";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @l
    private static final a f63046i = new a();

    /* JADX INFO: compiled from: SavedStateRegistryImpl.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/savedstate/internal/d$a;", "", "<init>", "()V", "", "SAVED_COMPONENTS_KEY", "Ljava/lang/String;", "savedstate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public d(@l m owner, @l Function0<Unit> onAttach) {
        Intrinsics.p(owner, "owner");
        Intrinsics.p(onAttach, "onAttach");
        this.f63048a = owner;
        this.f63049b = onAttach;
        this.f63050c = new e();
        this.f63051d = new LinkedHashMap();
        this.f63055h = true;
    }

    public static Unit b() {
        return Unit.f107790a;
    }

    private static final Unit c() {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(d dVar, o0 o0Var, d0.a event) {
        Intrinsics.p(o0Var, "<unused var>");
        Intrinsics.p(event, "event");
        if (event == d0.a.ON_START) {
            dVar.f63055h = true;
        } else if (event == d0.a.ON_STOP) {
            dVar.f63055h = false;
        }
    }

    @qd.m
    @l0
    public final Bundle e(@l String key) {
        Intrinsics.p(key, "key");
        if (!this.f63054g) {
            throw new IllegalStateException("You can 'consumeRestoredStateForKey' only after the corresponding component has moved to the 'CREATED' state");
        }
        Bundle bundle = this.f63053f;
        if (bundle == null) {
            return null;
        }
        Bundle bundleG0 = bundle.containsKey(key) ? androidx.savedstate.f.g0(bundle, key) : null;
        bundle.remove(key);
        if (bundle.isEmpty()) {
            this.f63053f = null;
        }
        return bundleG0;
    }

    @l
    public final Function0<Unit> f() {
        return this.f63049b;
    }

    @qd.m
    public final j.b g(@l String key) {
        j.b bVar;
        Intrinsics.p(key, "key");
        synchronized (this.f63050c) {
            Iterator<Map.Entry<String, j.b>> it = this.f63051d.entrySet().iterator();
            do {
                bVar = null;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<String, j.b> next = it.next();
                String key2 = next.getKey();
                j.b value = next.getValue();
                if (Intrinsics.g(key2, key)) {
                    bVar = value;
                }
            } while (bVar == null);
        }
        return bVar;
    }

    public final boolean h() {
        return this.f63055h;
    }

    @l0
    public final boolean i() {
        return this.f63054g;
    }

    @l0
    public final void j() {
        if (this.f63048a.getLifecycle().d() != d0.b.INITIALIZED) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        if (this.f63052e) {
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        this.f63049b.invoke();
        this.f63048a.getLifecycle().c(new j0() { // from class: androidx.savedstate.internal.b
            @Override // androidx.lifecycle.j0
            public final void k(o0 o0Var, d0.a aVar) {
                d.k(this.f63045a, o0Var, aVar);
            }
        });
        this.f63052e = true;
    }

    @l0
    public final void l(@qd.m Bundle bundle) {
        if (!this.f63052e) {
            j();
        }
        if (this.f63048a.getLifecycle().d().c(d0.b.STARTED)) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + this.f63048a.getLifecycle().d()).toString());
        }
        if (this.f63054g) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        Bundle bundleG0 = null;
        if (bundle != null && bundle.containsKey("androidx.lifecycle.BundlableSavedStateRegistry.key")) {
            bundleG0 = androidx.savedstate.f.g0(bundle, "androidx.lifecycle.BundlableSavedStateRegistry.key");
        }
        this.f63053f = bundleG0;
        this.f63054g = true;
    }

    @l0
    public final void m(@l Bundle outBundle) {
        Intrinsics.p(outBundle, "outBundle");
        MapsKt.z();
        Bundle bundleB = androidx.core.os.e.b((Pair[]) Arrays.copyOf(new Pair[0], 0));
        Bundle bundle = this.f63053f;
        if (bundle != null) {
            bundleB.putAll(bundle);
        }
        synchronized (this.f63050c) {
            try {
                for (Map.Entry<String, j.b> entry : this.f63051d.entrySet()) {
                    n.D(bundleB, entry.getKey(), entry.getValue().saveState());
                }
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (bundleB.isEmpty()) {
            return;
        }
        n.D(outBundle, "androidx.lifecycle.BundlableSavedStateRegistry.key", bundleB);
    }

    @l0
    public final void n(@l String key, @l j.b provider) {
        Intrinsics.p(key, "key");
        Intrinsics.p(provider, "provider");
        synchronized (this.f63050c) {
            if (this.f63051d.containsKey(key)) {
                throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
            }
            this.f63051d.put(key, provider);
            Unit unit = Unit.f107790a;
        }
    }

    public final void o(boolean z10) {
        this.f63055h = z10;
    }

    @l0
    public final void p(@l String key) {
        Intrinsics.p(key, "key");
        synchronized (this.f63050c) {
            this.f63051d.remove(key);
        }
    }

    public /* synthetic */ d(m mVar, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(mVar, (i10 & 2) != 0 ? new c() : function0);
    }
}
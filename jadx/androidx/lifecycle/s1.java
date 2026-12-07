package androidx.lifecycle;

import android.os.Bundle;
import androidx.savedstate.j;
import java.util.Arrays;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SavedStateHandleSupport.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001a\u00060\bj\u0002`\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0016R\u001e\u0010\u001a\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001e\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u001c\u001a\u0004\b\u0018\u0010\u001d¨\u0006\u001f"}, d2 = {"Landroidx/lifecycle/s1;", "Landroidx/savedstate/j$b;", "Landroidx/savedstate/j;", "savedStateRegistry", "Landroidx/lifecycle/o2;", "viewModelStoreOwner", "<init>", "(Landroidx/savedstate/j;Landroidx/lifecycle/o2;)V", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "saveState", "()Landroid/os/Bundle;", "", "d", "()V", "", "key", "b", "(Ljava/lang/String;)Landroid/os/Bundle;", "a", "Landroidx/savedstate/j;", "", "Z", "restored", "c", "Landroid/os/Bundle;", "restoredState", "Landroidx/lifecycle/t1;", "Lkotlin/Lazy;", "()Landroidx/lifecycle/t1;", "viewModel", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSavedStateHandleSupport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedStateHandleSupport.kt\nandroidx/lifecycle/SavedStateHandlesProvider\n+ 2 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 7 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt$savedState$1\n*L\n1#1,240:1\n27#2:241\n46#2:242\n32#2,4:243\n31#2,7:253\n27#2:266\n46#2:267\n32#2,4:268\n31#2,7:278\n27#2:290\n46#2:291\n32#2,4:292\n31#2,7:302\n126#3:247\n153#3,3:248\n216#3:263\n217#3:265\n126#3:272\n153#3,3:273\n126#3:296\n153#3,3:297\n37#4,2:251\n37#4,2:276\n37#4,2:300\n1#5:260\n1#5:262\n1#5:285\n1#5:287\n1#5:309\n106#6:261\n90#6:264\n106#6:286\n90#6:288\n90#6:289\n106#6:310\n106#6:312\n90#6:313\n46#7:311\n*S KotlinDebug\n*F\n+ 1 SavedStateHandleSupport.kt\nandroidx/lifecycle/SavedStateHandlesProvider\n*L\n159#1:241\n159#1:242\n159#1:243,4\n159#1:253,7\n182#1:266\n182#1:267\n182#1:268,4\n182#1:278,7\n200#1:290\n200#1:291\n200#1:292,4\n200#1:302,7\n159#1:247\n159#1:248,3\n166#1:263\n166#1:265\n182#1:272\n182#1:273,3\n200#1:296\n200#1:297,3\n159#1:251,2\n182#1:276,2\n200#1:300,2\n159#1:260\n182#1:285\n200#1:309\n159#1:261\n168#1:264\n182#1:286\n198#1:288\n200#1:289\n200#1:310\n201#1:312\n202#1:313\n200#1:311\n*E\n"})
public final class s1 implements j.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.savedstate.j f46919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f46920b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private Bundle f46921c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Lazy f46922d;

    public s1(@qd.l androidx.savedstate.j savedStateRegistry, @qd.l final o2 viewModelStoreOwner) {
        Intrinsics.p(savedStateRegistry, "savedStateRegistry");
        Intrinsics.p(viewModelStoreOwner, "viewModelStoreOwner");
        this.f46919a = savedStateRegistry;
        this.f46922d = LazyKt.c(new Function0() { // from class: androidx.lifecycle.r1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return p1.e(viewModelStoreOwner);
            }
        });
    }

    public static t1 a(o2 o2Var) {
        return p1.e(o2Var);
    }

    private final t1 c() {
        return (t1) this.f46922d.getValue();
    }

    private static final t1 e(o2 o2Var) {
        return p1.e(o2Var);
    }

    @qd.m
    public final Bundle b(@qd.l String key) {
        Intrinsics.p(key, "key");
        d();
        Bundle bundle = this.f46921c;
        if (bundle == null || !bundle.containsKey(key)) {
            return null;
        }
        Bundle bundle2 = bundle.getBundle(key);
        if (bundle2 == null) {
            MapsKt.z();
            Pair[] pairArr = new Pair[0];
            bundle2 = androidx.core.os.e.b((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        }
        bundle.remove(key);
        if (bundle.isEmpty()) {
            this.f46921c = null;
        }
        return bundle2;
    }

    public final void d() {
        if (this.f46920b) {
            return;
        }
        Bundle bundleA = this.f46919a.a("androidx.lifecycle.internal.SavedStateHandlesProvider");
        MapsKt.z();
        Pair[] pairArr = new Pair[0];
        Bundle bundleB = androidx.core.os.e.b((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        Bundle bundle = this.f46921c;
        if (bundle != null) {
            bundleB.putAll(bundle);
        }
        if (bundleA != null) {
            bundleB.putAll(bundleA);
        }
        this.f46921c = bundleB;
        this.f46920b = true;
        c();
    }

    @Override // androidx.savedstate.j.b
    @qd.l
    public Bundle saveState() {
        MapsKt.z();
        Bundle bundleB = androidx.core.os.e.b((Pair[]) Arrays.copyOf(new Pair[0], 0));
        Bundle bundle = this.f46921c;
        if (bundle != null) {
            bundleB.putAll(bundle);
        }
        for (Map.Entry<String, m1> entry : c().b().entrySet()) {
            String key = entry.getKey();
            Bundle source = entry.getValue().m().saveState();
            Intrinsics.p(source, "source");
            if (!source.isEmpty()) {
                androidx.savedstate.n.D(bundleB, key, source);
            }
        }
        this.f46920b = false;
        return bundleB;
    }
}
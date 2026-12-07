package androidx.navigation.internal;

import android.os.Bundle;
import androidx.lifecycle.d0;
import androidx.navigation.a2;
import androidx.navigation.e1;
import androidx.navigation.p0;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: NavBackStackEntryStateImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\b\u0000\u0018\u0000 \u00172\u00020\u0001:\u0001\u001aB\u0019\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0015\b\u0010\u0012\n\u0010\n\u001a\u00060\bj\u0002`\t¢\u0006\u0004\b\u0006\u0010\u000bJ\u0013\u0010\f\u001a\u00060\bj\u0002`\tH\u0000¢\u0006\u0004\b\f\u0010\rJ?\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u000e\u0010\u0012\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001e\u001a\u00020\u00198\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\"\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\"\u0010\u0012\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010#\u001a\u0004\b\u001a\u0010\rR\u001e\u0010%\u001a\u00060\bj\u0002`\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b$\u0010#\u001a\u0004\b$\u0010\r¨\u0006&"}, d2 = {"Landroidx/navigation/internal/g;", "", "Landroidx/navigation/p0;", "entry", "", "destId", "<init>", "(Landroidx/navigation/p0;I)V", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "state", "(Landroid/os/Bundle;)V", "f", "()Landroid/os/Bundle;", "Landroidx/navigation/internal/h;", "context", "Landroidx/navigation/a2;", "destination", "args", "Landroidx/lifecycle/d0$b;", "hostLifecycleState", "Landroidx/navigation/e1;", "viewModel", "e", "(Landroidx/navigation/internal/h;Landroidx/navigation/a2;Landroid/os/Bundle;Landroidx/lifecycle/d0$b;Landroidx/navigation/e1;)Landroidx/navigation/p0;", "", "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "id", "b", "I", "()I", "destinationId", "Landroid/os/Bundle;", "d", "savedState", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavBackStackEntryStateImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavBackStackEntryStateImpl.kt\nandroidx/navigation/internal/NavBackStackEntryStateImpl\n+ 2 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 7 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt$savedState$1\n*L\n1#1,82:1\n27#2:83\n46#2:84\n32#2,4:85\n31#2,7:95\n27#2:109\n46#2:110\n32#2,4:111\n31#2,7:121\n27#2:130\n46#2:131\n32#2,4:132\n31#2,7:142\n126#3:89\n153#3,3:90\n126#3:115\n153#3,3:116\n126#3:136\n153#3,3:137\n37#4,2:93\n37#4,2:119\n37#4,2:140\n1#5:102\n1#5:128\n1#5:149\n106#6:103\n90#6:105\n90#6:106\n90#6:107\n90#6:108\n106#6:129\n106#6:150\n46#7:104\n46#7:151\n*S KotlinDebug\n*F\n+ 1 NavBackStackEntryStateImpl.kt\nandroidx/navigation/internal/NavBackStackEntryStateImpl\n*L\n37#1:83\n37#1:84\n37#1:85,4\n37#1:95,7\n49#1:109\n49#1:110\n49#1:111,4\n49#1:121,7\n52#1:130\n52#1:131\n52#1:132,4\n52#1:142,7\n37#1:89\n37#1:90,3\n49#1:115\n49#1:116,3\n52#1:136\n52#1:137,3\n37#1:93,2\n49#1:119,2\n52#1:140,2\n37#1:102\n49#1:128\n52#1:149\n37#1:103\n42#1:105\n43#1:106\n44#1:107\n45#1:108\n49#1:129\n52#1:150\n37#1:104\n52#1:151\n*E\n"})
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f59151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f59152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final Bundle f59153c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Bundle f59154d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    public static final String f59147f = "nav-entry-state:id";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    public static final String f59148g = "nav-entry-state:destination-id";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    public static final String f59149h = "nav-entry-state:args";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    public static final String f59150i = "nav-entry-state:saved-state";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    public static final a f59146e = new a();

    /* JADX INFO: compiled from: NavBackStackEntryStateImpl.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"Landroidx/navigation/internal/g$a;", "", "<init>", "()V", "", "KEY_ID", "Ljava/lang/String;", "KEY_DESTINATION_ID", "KEY_ARGS", "KEY_SAVED_STATE", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public g(@qd.l p0 entry, int i10) {
        Intrinsics.p(entry, "entry");
        this.f59151a = entry.h();
        this.f59152b = i10;
        this.f59153c = entry.b();
        MapsKt.z();
        Pair[] pairArr = new Pair[0];
        Bundle bundleB = androidx.core.os.e.b((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        this.f59154d = bundleB;
        entry.r(bundleB);
    }

    @qd.m
    public final Bundle a() {
        return this.f59153c;
    }

    public final int b() {
        return this.f59152b;
    }

    @qd.l
    public final String c() {
        return this.f59151a;
    }

    @qd.l
    public final Bundle d() {
        return this.f59154d;
    }

    @qd.l
    public final p0 e(@qd.l h context, @qd.l a2 destination, @qd.m Bundle bundle, @qd.l d0.b hostLifecycleState, @qd.m e1 e1Var) {
        Intrinsics.p(context, "context");
        Intrinsics.p(destination, "destination");
        Intrinsics.p(hostLifecycleState, "hostLifecycleState");
        return p0.f59236j.a(context, destination, bundle, hostLifecycleState, e1Var, this.f59151a, this.f59154d);
    }

    @qd.l
    public final Bundle f() {
        MapsKt.z();
        Pair[] pairArr = new Pair[0];
        Bundle bundleB = androidx.core.os.e.b((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        androidx.savedstate.n.J(bundleB, "nav-entry-state:id", this.f59151a);
        bundleB.putInt("nav-entry-state:destination-id", this.f59152b);
        Bundle bundleB2 = this.f59153c;
        if (bundleB2 == null) {
            MapsKt.z();
            Pair[] pairArr2 = new Pair[0];
            bundleB2 = androidx.core.os.e.b((Pair[]) Arrays.copyOf(pairArr2, pairArr2.length));
        }
        androidx.savedstate.n.D(bundleB, "nav-entry-state:args", bundleB2);
        androidx.savedstate.n.D(bundleB, "nav-entry-state:saved-state", this.f59154d);
        return bundleB;
    }

    public g(@qd.l Bundle state) {
        Intrinsics.p(state, "state");
        this.f59151a = androidx.savedstate.f.u0(state, "nav-entry-state:id");
        this.f59152b = androidx.savedstate.f.G(state, "nav-entry-state:destination-id");
        this.f59153c = androidx.savedstate.f.g0(state, "nav-entry-state:args");
        this.f59154d = androidx.savedstate.f.g0(state, "nav-entry-state:saved-state");
    }
}
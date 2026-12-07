package androidx.savedstate;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SavedState.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aJ\u0010\u000b\u001a\u00060\tj\u0002`\n2\u0016\b\u0002\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00002\u0019\b\u0002\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a>\u0010\r\u001a\u00060\tj\u0002`\n2\n\u0010\u0003\u001a\u00060\tj\u0002`\n2\u0019\b\u0002\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007H\u0086\bø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e*\n\u0010\u000f\"\u00020\t2\u00020\t\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0010"}, d2 = {"", "", "", "initialState", "Lkotlin/Function1;", "Landroidx/savedstate/n;", "", "Lkotlin/ExtensionFunctionType;", "builderAction", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "b", "(Ljava/util/Map;Lkotlin/jvm/functions/Function1;)Landroid/os/Bundle;", "a", "(Landroid/os/Bundle;Lkotlin/jvm/functions/Function1;)Landroid/os/Bundle;", "SavedState", "savedstate_release"}, k = 5, mv = {2, 0, 0}, xi = 48, xs = "androidx/savedstate/SavedStateKt")
@SourceDebugExtension({"SMAP\nSavedState.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n*L\n1#1,46:1\n126#2:47\n153#2,3:48\n37#3,2:51\n1#4:53\n106#5:54\n106#5:55\n*S KotlinDebug\n*F\n+ 1 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt\n*L\n35#1:47\n35#1:48,3\n35#1:51,2\n37#1:54\n44#1:55\n*E\n"})
final /* synthetic */ class e {

    /* JADX INFO: compiled from: SavedState.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class a implements Function1<n, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f63042a = new a();

        public final void d(Bundle bundle) {
            Intrinsics.p(bundle, "<this>");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(n nVar) {
            d(nVar.O());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: SavedState.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class b implements Function1<n, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f63043a = new b();

        public final void d(Bundle bundle) {
            Intrinsics.p(bundle, "<this>");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(n nVar) {
            d(nVar.O());
            return Unit.f107790a;
        }
    }

    @qd.l
    public static final Bundle a(@qd.l Bundle initialState, @qd.l Function1<? super n, Unit> builderAction) {
        Intrinsics.p(initialState, "initialState");
        Intrinsics.p(builderAction, "builderAction");
        Bundle bundle = new Bundle(initialState);
        builderAction.invoke(n.a(bundle));
        return bundle;
    }

    @qd.l
    public static final Bundle b(@qd.l Map<String, ? extends Object> initialState, @qd.l Function1<? super n, Unit> builderAction) {
        Pair[] pairArr;
        Intrinsics.p(initialState, "initialState");
        Intrinsics.p(builderAction, "builderAction");
        if (initialState.isEmpty()) {
            pairArr = new Pair[0];
        } else {
            ArrayList arrayList = new ArrayList(initialState.size());
            for (Map.Entry<String, ? extends Object> entry : initialState.entrySet()) {
                arrayList.add(new Pair(entry.getKey(), entry.getValue()));
            }
            pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        }
        Bundle bundleB = androidx.core.os.e.b((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        builderAction.invoke(n.a(bundleB));
        return bundleB;
    }

    public static Bundle c(Bundle initialState, Function1 builderAction, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            builderAction = b.f63043a;
        }
        Intrinsics.p(initialState, "initialState");
        Intrinsics.p(builderAction, "builderAction");
        Bundle bundle = new Bundle(initialState);
        builderAction.invoke(n.a(bundle));
        return bundle;
    }

    public static Bundle d(Map initialState, Function1 builderAction, int i10, Object obj) {
        Pair[] pairArr;
        if ((i10 & 1) != 0) {
            initialState = MapsKt.z();
        }
        if ((i10 & 2) != 0) {
            builderAction = a.f63042a;
        }
        Intrinsics.p(initialState, "initialState");
        Intrinsics.p(builderAction, "builderAction");
        if (initialState.isEmpty()) {
            pairArr = new Pair[0];
        } else {
            ArrayList arrayList = new ArrayList(initialState.size());
            for (Map.Entry entry : initialState.entrySet()) {
                arrayList.add(new Pair((String) entry.getKey(), entry.getValue()));
            }
            pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        }
        Bundle bundleB = androidx.core.os.e.b((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        builderAction.invoke(n.a(bundleB));
        return bundleB;
    }
}
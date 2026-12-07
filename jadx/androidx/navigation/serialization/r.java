package androidx.navigation.serialization;

import android.os.Bundle;
import androidx.lifecycle.m1;
import androidx.navigation.g3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RouteDecoder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R$\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0012¨\u0006\u0013"}, d2 = {"Landroidx/navigation/serialization/r;", "Landroidx/navigation/serialization/a;", "Landroidx/lifecycle/m1;", "handle", "", "", "Landroidx/navigation/g3;", "typeMap", "<init>", "(Landroidx/lifecycle/m1;Ljava/util/Map;)V", "key", "", "b", "(Ljava/lang/String;)Ljava/lang/Object;", "", "a", "(Ljava/lang/String;)Z", "Landroidx/lifecycle/m1;", "Ljava/util/Map;", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRouteDecoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RouteDecoder.kt\nandroidx/navigation/serialization/SavedStateHandleArgStore\n+ 2 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 7 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt$savedState$1\n*L\n1#1,186:1\n27#2:187\n46#2:188\n32#2,4:189\n31#2,7:199\n126#3:193\n153#3,3:194\n37#4,2:197\n1#5:206\n1#5:209\n106#6:207\n46#7:208\n*S KotlinDebug\n*F\n+ 1 RouteDecoder.kt\nandroidx/navigation/serialization/SavedStateHandleArgStore\n*L\n165#1:187\n165#1:188\n165#1:189,4\n165#1:199,7\n165#1:193\n165#1:194,3\n165#1:197,2\n165#1:206\n165#1:207\n165#1:208\n*E\n"})
final class r extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final m1 f59352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Map<String, g3<?>> f59353b;

    /* JADX WARN: Multi-variable type inference failed */
    public r(@qd.l m1 handle, @qd.l Map<String, ? extends g3<?>> typeMap) {
        Intrinsics.p(handle, "handle");
        Intrinsics.p(typeMap, "typeMap");
        this.f59352a = handle;
        this.f59353b = typeMap;
    }

    @Override // androidx.navigation.serialization.a
    public boolean a(@qd.l String key) {
        Intrinsics.p(key, "key");
        return this.f59352a.c(key);
    }

    @Override // androidx.navigation.serialization.a
    @qd.m
    public Object b(@qd.l String key) {
        Pair[] pairArr;
        Intrinsics.p(key, "key");
        Map mapK = MapsKt.k(new Pair(key, this.f59352a.e(key)));
        if (mapK.isEmpty()) {
            pairArr = new Pair[0];
        } else {
            ArrayList arrayList = new ArrayList(mapK.size());
            for (Map.Entry entry : mapK.entrySet()) {
                arrayList.add(new Pair((String) entry.getKey(), entry.getValue()));
            }
            pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        }
        Bundle bundleB = androidx.core.os.e.b((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        g3<?> g3Var = this.f59353b.get(key);
        if (g3Var != null) {
            return g3Var.b(bundleB, key);
        }
        StringBuilder sbA = androidx.appcompat.view.g.a("Failed to find type for ", key, " when decoding ");
        sbA.append(this.f59352a);
        throw new IllegalStateException(sbA.toString().toString());
    }
}
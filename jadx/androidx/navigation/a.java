package androidx.navigation;

import android.os.Bundle;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ActionOnlyNavDirections.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\fJ\u001a\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0013\u001a\u0004\b\u0014\u0010\fR\u001e\u0010\u001a\u001a\u00060\u0015j\u0002`\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Landroidx/navigation/a;", "Landroidx/navigation/e2;", "", "actionId", "<init>", "(I)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "b", "(I)Landroidx/navigation/a;", "I", "f", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "Landroid/os/Bundle;", "e", "()Landroid/os/Bundle;", "arguments", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nActionOnlyNavDirections.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActionOnlyNavDirections.android.kt\nandroidx/navigation/ActionOnlyNavDirections\n+ 2 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 7 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt$savedState$1\n*L\n1#1,52:1\n27#2:53\n46#2:54\n32#2,4:55\n31#2,7:65\n126#3:59\n153#3,3:60\n37#4,2:63\n1#5:72\n106#6:73\n46#7:74\n*S KotlinDebug\n*F\n+ 1 ActionOnlyNavDirections.android.kt\nandroidx/navigation/ActionOnlyNavDirections\n*L\n29#1:53\n29#1:54\n29#1:55,4\n29#1:65,7\n29#1:59\n29#1:60,3\n29#1:63,2\n29#1:72\n29#1:73\n29#1:74\n*E\n"})
public final class a implements e2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f58643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Bundle f58644b;

    public a(int i10) {
        this.f58643a = i10;
        MapsKt.z();
        Pair[] pairArr = new Pair[0];
        this.f58644b = androidx.core.os.e.b((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
    }

    public static a c(a aVar, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = aVar.f58643a;
        }
        aVar.getClass();
        return new a(i10);
    }

    public final int a() {
        return this.f58643a;
    }

    @qd.l
    public final a b(int i10) {
        return new a(i10);
    }

    @Override // androidx.navigation.e2
    @qd.l
    public Bundle e() {
        return this.f58644b;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && a.class.equals(obj.getClass()) && this.f58643a == ((a) obj).f58643a;
    }

    @Override // androidx.navigation.e2
    public int f() {
        return this.f58643a;
    }

    public int hashCode() {
        return 31 + this.f58643a;
    }

    @qd.l
    public String toString() {
        return androidx.collection.j0.a(new StringBuilder("ActionOnlyNavDirections(actionId="), this.f58643a, ')');
    }
}
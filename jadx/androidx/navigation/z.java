package androidx.navigation;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: NavType.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\b\b\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\f\u001a\u00020\u000b2\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ&\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u00062\u0006\u0010\t\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0013\u001a\u0004\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0017\u001a\u00020\u00162\b\u0010\n\u001a\u0004\u0018\u00010\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u00192\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Landroidx/navigation/z;", "Landroidx/navigation/r;", "", "<init>", "()V", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "bundle", "", "key", "value", "", "t", "(Landroid/os/Bundle;Ljava/lang/String;[J)V", "q", "(Landroid/os/Bundle;Ljava/lang/String;)[J", "r", "(Ljava/lang/String;)[J", "previousValue", "s", "(Ljava/lang/String;[J)[J", "other", "", "v", "([J[J)Z", "", "u", "([J)Ljava/util/List;", "p", "()[J", "c", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavType.kt\nandroidx/navigation/LongArrayNavType\n+ 2 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,897:1\n106#2:898\n90#2:899\n1557#3:900\n1628#3,3:901\n*S KotlinDebug\n*F\n+ 1 NavType.kt\nandroidx/navigation/LongArrayNavType\n*L\n522#1:898\n527#1:899\n545#1:900\n545#1:901,3\n*E\n"})
public final class z extends r<long[]> {
    public z() {
        super(true);
    }

    @Override // androidx.navigation.g3
    @qd.l
    public String c() {
        return "long[]";
    }

    @Override // androidx.navigation.r
    public long[] n() {
        return new long[0];
    }

    @qd.l
    public long[] p() {
        return new long[0];
    }

    @Override // androidx.navigation.g3
    @qd.m
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public long[] b(@qd.l Bundle bundle, @qd.l String str) {
        if (!n.a(bundle, "bundle", str, "key", str) || androidx.savedstate.f.C0(bundle, str)) {
            return null;
        }
        return androidx.savedstate.f.R(bundle, str);
    }

    @Override // androidx.navigation.g3
    @qd.l
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public long[] o(@qd.l String value) {
        Intrinsics.p(value, "value");
        return new long[]{g3.f59074h.o(value).longValue()};
    }

    @Override // androidx.navigation.g3
    @qd.m
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public long[] j(@qd.l String value, @qd.m long[] jArr) {
        Intrinsics.p(value, "value");
        long[] jArrO = o(value);
        return jArr != null ? ArraysKt.v3(jArr, jArrO) : jArrO;
    }

    @Override // androidx.navigation.g3
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void k(@qd.l Bundle bundle, @qd.l String key, @qd.m long[] jArr) {
        Intrinsics.p(bundle, "bundle");
        Intrinsics.p(key, "key");
        if (jArr != null) {
            androidx.savedstate.n.y(bundle, key, jArr);
        } else {
            androidx.savedstate.n.z(bundle, key);
        }
    }

    @Override // androidx.navigation.r
    @qd.l
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public List<String> o(@qd.m long[] jArr) {
        List<Long> listBz;
        if (jArr == null || (listBz = ArraysKt.bz(jArr)) == null) {
            return EmptyList.f107855a;
        }
        List<Long> list = listBz;
        ArrayList arrayList = new ArrayList(CollectionsKt.d0(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).longValue()));
        }
        return arrayList;
    }

    @Override // androidx.navigation.g3
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public boolean m(@qd.m long[] jArr, @qd.m long[] jArr2) {
        return ArraysKt.g(jArr != null ? ArraysKt.S4(jArr) : null, jArr2 != null ? ArraysKt.S4(jArr2) : null);
    }
}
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
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0018\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\b\b\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\f\u001a\u00020\u000b2\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ&\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u00062\u0006\u0010\t\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0013\u001a\u0004\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0017\u001a\u00020\u00162\b\u0010\n\u001a\u0004\u0018\u00010\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u00192\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Landroidx/navigation/o;", "Landroidx/navigation/r;", "", "<init>", "()V", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "bundle", "", "key", "value", "", "t", "(Landroid/os/Bundle;Ljava/lang/String;[Z)V", "q", "(Landroid/os/Bundle;Ljava/lang/String;)[Z", "r", "(Ljava/lang/String;)[Z", "previousValue", "s", "(Ljava/lang/String;[Z)[Z", "other", "", "v", "([Z[Z)Z", "", "u", "([Z)Ljava/util/List;", "p", "()[Z", "c", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavType.kt\nandroidx/navigation/BoolArrayNavType\n+ 2 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,897:1\n106#2:898\n90#2:899\n1557#3:900\n1628#3,3:901\n*S KotlinDebug\n*F\n+ 1 NavType.kt\nandroidx/navigation/BoolArrayNavType\n*L\n704#1:898\n709#1:899\n727#1:900\n727#1:901,3\n*E\n"})
public final class o extends r<boolean[]> {
    public o() {
        super(true);
    }

    @Override // androidx.navigation.g3
    @qd.l
    public String c() {
        return "boolean[]";
    }

    @Override // androidx.navigation.r
    public boolean[] n() {
        return new boolean[0];
    }

    @qd.l
    public boolean[] p() {
        return new boolean[0];
    }

    @Override // androidx.navigation.g3
    @qd.m
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public boolean[] b(@qd.l Bundle bundle, @qd.l String str) {
        if (!n.a(bundle, "bundle", str, "key", str) || androidx.savedstate.f.C0(bundle, str)) {
            return null;
        }
        return androidx.savedstate.f.l(bundle, str);
    }

    @Override // androidx.navigation.g3
    @qd.l
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public boolean[] o(@qd.l String value) {
        Intrinsics.p(value, "value");
        return new boolean[]{g3.f59080n.o(value).booleanValue()};
    }

    @Override // androidx.navigation.g3
    @qd.m
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public boolean[] j(@qd.l String value, @qd.m boolean[] zArr) {
        Intrinsics.p(value, "value");
        boolean[] zArrO = o(value);
        return zArr != null ? ArraysKt.E3(zArr, zArrO) : zArrO;
    }

    @Override // androidx.navigation.g3
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void k(@qd.l Bundle bundle, @qd.l String key, @qd.m boolean[] zArr) {
        Intrinsics.p(bundle, "bundle");
        Intrinsics.p(key, "key");
        if (zArr != null) {
            androidx.savedstate.n.j(bundle, key, zArr);
        } else {
            androidx.savedstate.n.z(bundle, key);
        }
    }

    @Override // androidx.navigation.r
    @qd.l
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public List<String> o(@qd.m boolean[] zArr) {
        List<Boolean> listEz;
        if (zArr == null || (listEz = ArraysKt.ez(zArr)) == null) {
            return EmptyList.f107855a;
        }
        List<Boolean> list = listEz;
        ArrayList arrayList = new ArrayList(CollectionsKt.d0(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Boolean) it.next()).booleanValue()));
        }
        return arrayList;
    }

    @Override // androidx.navigation.g3
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public boolean m(@qd.m boolean[] zArr, @qd.m boolean[] zArr2) {
        return ArraysKt.g(zArr != null ? ArraysKt.M4(zArr) : null, zArr2 != null ? ArraysKt.M4(zArr2) : null);
    }
}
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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\n\b\u0000\u0018\u00002\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J3\u0010\f\u001a\u00020\u000b2\n\u0010\b\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010\t\u001a\u00020\u00032\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ,\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\u0010\b\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010\t\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\u00032\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u0017\u001a\u00020\u00162\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Landroidx/navigation/f4;", "Landroidx/navigation/r;", "", "", "<init>", "()V", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "bundle", "key", "value", "", "t", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/util/List;)V", "q", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/util/List;", "r", "(Ljava/lang/String;)Ljava/util/List;", "previousValue", "s", "(Ljava/lang/String;Ljava/util/List;)Ljava/util/List;", "other", "", "v", "(Ljava/util/List;Ljava/util/List;)Z", "u", "(Ljava/util/List;)Ljava/util/List;", "p", "()Ljava/util/List;", "c", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavType.kt\nandroidx/navigation/StringListNavType\n+ 2 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,897:1\n106#2:898\n90#2:901\n37#3,2:899\n37#3,2:902\n37#3,2:904\n1557#4:906\n1628#4,3:907\n*S KotlinDebug\n*F\n+ 1 NavType.kt\nandroidx/navigation/StringListNavType\n*L\n843#1:898\n850#1:901\n844#1:899,2\n864#1:902,2\n865#1:904,2\n870#1:906\n870#1:907,3\n*E\n"})
public final class f4 extends r<List<? extends String>> {
    public f4() {
        super(true);
    }

    @Override // androidx.navigation.g3
    @qd.l
    public String c() {
        return "List<String>";
    }

    @Override // androidx.navigation.r
    public List<? extends String> n() {
        return EmptyList.f107855a;
    }

    @qd.l
    public List<String> p() {
        return EmptyList.f107855a;
    }

    @Override // androidx.navigation.g3
    @qd.m
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public List<String> b(@qd.l Bundle bundle, @qd.l String str) {
        if (!n.a(bundle, "bundle", str, "key", str) || androidx.savedstate.f.C0(bundle, str)) {
            return null;
        }
        return ArraysKt.cz(androidx.savedstate.f.v0(bundle, str));
    }

    @Override // androidx.navigation.g3
    @qd.l
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public List<String> o(@qd.l String value) {
        Intrinsics.p(value, "value");
        return CollectionsKt.l(value);
    }

    @Override // androidx.navigation.g3
    @qd.m
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public List<String> j(@qd.l String value, @qd.m List<String> list) {
        Intrinsics.p(value, "value");
        return list != null ? CollectionsKt.I4(list, CollectionsKt.l(value)) : CollectionsKt.l(value);
    }

    @Override // androidx.navigation.g3
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void k(@qd.l Bundle bundle, @qd.l String key, @qd.m List<String> list) {
        Intrinsics.p(bundle, "bundle");
        Intrinsics.p(key, "key");
        if (list != null) {
            androidx.savedstate.n.K(bundle, key, (String[]) list.toArray(new String[0]));
        } else {
            androidx.savedstate.n.z(bundle, key);
        }
    }

    @Override // androidx.navigation.r
    @qd.l
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public List<String> o(@qd.m List<String> list) {
        if (list == null) {
            return EmptyList.f107855a;
        }
        List<String> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.d0(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(j3.c(j3.f59207a, (String) it.next(), null, 2, null));
        }
        return arrayList;
    }

    @Override // androidx.navigation.g3
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public boolean m(@qd.m List<String> list, @qd.m List<String> list2) {
        return ArraysKt.g(list != null ? (String[]) list.toArray(new String[0]) : null, list2 != null ? (String[]) list2.toArray(new String[0]) : null);
    }
}
package androidx.navigation;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: NavType.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\b\b\u0000\u0018\u00002\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J3\u0010\f\u001a\u00020\u000b2\n\u0010\b\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010\t\u001a\u00020\u00032\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ,\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\u0010\b\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010\t\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\u00032\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u0017\u001a\u00020\u00162\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u00192\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Landroidx/navigation/e4;", "Landroidx/navigation/r;", "", "", "<init>", "()V", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "bundle", "key", "value", "", "t", "(Landroid/os/Bundle;Ljava/lang/String;[Ljava/lang/String;)V", "q", "(Landroid/os/Bundle;Ljava/lang/String;)[Ljava/lang/String;", "r", "(Ljava/lang/String;)[Ljava/lang/String;", "previousValue", "s", "(Ljava/lang/String;[Ljava/lang/String;)[Ljava/lang/String;", "other", "", "v", "([Ljava/lang/String;[Ljava/lang/String;)Z", "", "u", "([Ljava/lang/String;)Ljava/util/List;", "p", "()[Ljava/lang/String;", "c", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavType.kt\nandroidx/navigation/StringArrayNavType\n+ 2 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,897:1\n106#2:898\n90#2:899\n11165#3:900\n11500#3,3:901\n*S KotlinDebug\n*F\n+ 1 NavType.kt\nandroidx/navigation/StringArrayNavType\n*L\n812#1:898\n817#1:899\n833#1:900\n833#1:901,3\n*E\n"})
public final class e4 extends r<String[]> {
    public e4() {
        super(true);
    }

    @Override // androidx.navigation.g3
    @qd.l
    public String c() {
        return "string[]";
    }

    @Override // androidx.navigation.g3
    public boolean m(Object obj, Object obj2) {
        return ArraysKt.g((String[]) obj, (String[]) obj2);
    }

    @Override // androidx.navigation.r
    public String[] n() {
        return new String[0];
    }

    @qd.l
    public String[] p() {
        return new String[0];
    }

    @Override // androidx.navigation.g3
    @qd.m
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public String[] b(@qd.l Bundle bundle, @qd.l String str) {
        if (!n.a(bundle, "bundle", str, "key", str) || androidx.savedstate.f.C0(bundle, str)) {
            return null;
        }
        return androidx.savedstate.f.v0(bundle, str);
    }

    @Override // androidx.navigation.g3
    @qd.l
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public String[] o(@qd.l String value) {
        Intrinsics.p(value, "value");
        return new String[]{value};
    }

    @Override // androidx.navigation.g3
    @qd.m
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public String[] j(@qd.l String value, @qd.m String[] strArr) {
        Intrinsics.p(value, "value");
        return strArr != null ? (String[]) ArraysKt.y3(strArr, new String[]{value}) : new String[]{value};
    }

    @Override // androidx.navigation.g3
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void k(@qd.l Bundle bundle, @qd.l String key, @qd.m String[] strArr) {
        Intrinsics.p(bundle, "bundle");
        Intrinsics.p(key, "key");
        if (strArr != null) {
            androidx.savedstate.n.K(bundle, key, strArr);
        } else {
            androidx.savedstate.n.z(bundle, key);
        }
    }

    @Override // androidx.navigation.r
    @qd.l
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public List<String> o(@qd.m String[] strArr) {
        if (strArr == null) {
            return EmptyList.f107855a;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(j3.c(j3.f59207a, str, null, 2, null));
        }
        return arrayList;
    }

    public boolean v(@qd.m String[] strArr, @qd.m String[] strArr2) {
        return ArraysKt.g(strArr, strArr2);
    }
}
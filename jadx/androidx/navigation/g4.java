package androidx.navigation;

import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: NavType.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\u000b\u001a\u00020\n2\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u00062\u0006\u0010\b\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ&\u0010\r\u001a\u0004\u0018\u00010\u00022\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Landroidx/navigation/g4;", "Landroidx/navigation/g3;", "", "<init>", "()V", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "bundle", "key", "value", "", "p", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;)V", "n", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/String;", "o", "(Ljava/lang/String;)Ljava/lang/String;", "q", "c", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavType.kt\nandroidx/navigation/StringNavType\n+ 2 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,897:1\n106#2:898\n90#2:899\n1#3:900\n*S KotlinDebug\n*F\n+ 1 NavType.kt\nandroidx/navigation/StringNavType\n*L\n774#1:898\n783#1:899\n*E\n"})
public final class g4 extends g3<String> {
    public g4() {
        super(true);
    }

    @Override // androidx.navigation.g3
    @qd.l
    public String c() {
        return "string";
    }

    @Override // androidx.navigation.g3
    @qd.m
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public String b(@qd.l Bundle bundle, @qd.l String str) {
        if (!n.a(bundle, "bundle", str, "key", str) || androidx.savedstate.f.C0(bundle, str)) {
            return null;
        }
        return androidx.savedstate.f.u0(bundle, str);
    }

    @Override // androidx.navigation.g3
    @qd.m
    public String o(@qd.l String value) {
        Intrinsics.p(value, "value");
        if (value.equals("null")) {
            return null;
        }
        return value;
    }

    @Override // androidx.navigation.g3
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void k(@qd.l Bundle bundle, @qd.l String key, @qd.m String str) {
        Intrinsics.p(bundle, "bundle");
        Intrinsics.p(key, "key");
        if (str != null) {
            androidx.savedstate.n.J(bundle, key, str);
        } else {
            androidx.savedstate.n.z(bundle, key);
        }
    }

    @Override // androidx.navigation.g3
    @qd.l
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public String l(@qd.m String str) {
        return str != null ? j3.c(j3.f59207a, str, null, 2, null) : "null";
    }
}
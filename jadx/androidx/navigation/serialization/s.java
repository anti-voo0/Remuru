package androidx.navigation.serialization;

import android.os.Bundle;
import androidx.navigation.g3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavTypeConverter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\bÀ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\u000b\u001a\u00020\n2\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u00062\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ&\u0010\r\u001a\u0004\u0018\u00010\u00022\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Landroidx/navigation/serialization/s;", "Landroidx/navigation/g3;", "", "<init>", "()V", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "bundle", "key", "value", "", "p", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;)V", "n", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/String;", "o", "(Ljava/lang/String;)Ljava/lang/String;", "c", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class s extends g3<String> {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    public static final s f59354t = new s(false);

    private s() {
        super(false);
    }

    @Override // androidx.navigation.g3
    public /* bridge */ /* synthetic */ String b(Bundle bundle, String str) {
        n(bundle, str);
        return null;
    }

    @Override // androidx.navigation.g3
    @qd.l
    public String c() {
        return "unknown";
    }

    @Override // androidx.navigation.g3
    /* JADX INFO: renamed from: i */
    public /* bridge */ /* synthetic */ String o(String str) {
        o(str);
        return "null";
    }

    @qd.m
    public String n(@qd.l Bundle bundle, @qd.l String key) {
        Intrinsics.p(bundle, "bundle");
        Intrinsics.p(key, "key");
        return null;
    }

    @qd.l
    public String o(@qd.l String value) {
        Intrinsics.p(value, "value");
        return "null";
    }

    @Override // androidx.navigation.g3
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void k(@qd.l Bundle bundle, @qd.l String key, @qd.l String value) {
        Intrinsics.p(bundle, "bundle");
        Intrinsics.p(key, "key");
        Intrinsics.p(value, "value");
    }
}
package androidx.navigation;

import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: NavType.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\f\u001a\u00020\u000b2\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ$\u0010\u000e\u001a\u00020\u00022\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u00062\u0006\u0010\t\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Landroidx/navigation/b0;", "Landroidx/navigation/g3;", "", "<init>", "()V", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "bundle", "", "key", "value", "", "p", "(Landroid/os/Bundle;Ljava/lang/String;J)V", "n", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Long;", "o", "(Ljava/lang/String;)Ljava/lang/Long;", "c", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavType.kt\nandroidx/navigation/LongNavType\n+ 2 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n*L\n1#1,897:1\n106#2:898\n90#2:899\n*S KotlinDebug\n*F\n+ 1 NavType.kt\nandroidx/navigation/LongNavType\n*L\n493#1:898\n498#1:899\n*E\n"})
public final class b0 extends g3<Long> {
    public b0() {
        super(false);
    }

    @Override // androidx.navigation.g3
    @qd.l
    public String c() {
        return "long";
    }

    @Override // androidx.navigation.g3
    public /* bridge */ /* synthetic */ void k(Bundle bundle, String str, Long l10) {
        p(bundle, str, l10.longValue());
    }

    @Override // androidx.navigation.g3
    @qd.l
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public Long b(@qd.l Bundle bundle, @qd.l String key) {
        Intrinsics.p(bundle, "bundle");
        Intrinsics.p(key, "key");
        return Long.valueOf(androidx.savedstate.f.Q(bundle, key));
    }

    @Override // androidx.navigation.g3
    @qd.l
    public Long o(@qd.l String value) {
        String strSubstring;
        long j10;
        Intrinsics.p(value, "value");
        if (StringsKt.b2(value, "L", false, 2, null)) {
            strSubstring = value.substring(0, value.length() - 1);
            Intrinsics.o(strSubstring, "substring(...)");
        } else {
            strSubstring = value;
        }
        if (StringsKt.J2(value, "0x", false, 2, null)) {
            String strSubstring2 = strSubstring.substring(2);
            Intrinsics.o(strSubstring2, "substring(...)");
            CharsKt.a(16);
            j10 = Long.parseLong(strSubstring2, 16);
        } else {
            j10 = Long.parseLong(strSubstring);
        }
        return Long.valueOf(j10);
    }

    public void p(@qd.l Bundle bundle, @qd.l String key, long j10) {
        Intrinsics.p(bundle, "bundle");
        Intrinsics.p(key, "key");
        bundle.putLong(key, j10);
    }
}
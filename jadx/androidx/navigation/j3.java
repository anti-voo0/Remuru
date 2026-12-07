package androidx.navigation;

import android.net.Uri;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavUri.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/navigation/j3;", "", "<init>", "()V", "", "s", "allow", "b", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "a", "(Ljava/lang/String;)Ljava/lang/String;", "uriString", "Landroid/net/Uri;", "d", "(Ljava/lang/String;)Landroid/net/Uri;", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class j3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final j3 f59207a = new j3();

    private j3() {
    }

    public static /* synthetic */ String c(j3 j3Var, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        return j3Var.b(str, str2);
    }

    @qd.l
    public final String a(@qd.l String s10) {
        Intrinsics.p(s10, "s");
        String strDecode = Uri.decode(s10);
        Intrinsics.o(strDecode, "decode(...)");
        return strDecode;
    }

    @qd.l
    public final String b(@qd.l String s10, @qd.m String str) {
        Intrinsics.p(s10, "s");
        String strEncode = Uri.encode(s10, str);
        Intrinsics.o(strEncode, "encode(...)");
        return strEncode;
    }

    @qd.l
    public final Uri d(@qd.l String uriString) {
        Intrinsics.p(uriString, "uriString");
        Uri uri = Uri.parse(uriString);
        Intrinsics.o(uri, "parse(...)");
        return uri;
    }
}
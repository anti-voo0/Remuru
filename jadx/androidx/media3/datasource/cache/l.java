package androidx.media3.datasource.cache;

import android.net.Uri;
import androidx.annotation.q0;
import androidx.media3.common.util.h1;

/* JADX INFO: compiled from: ContentMetadata.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public interface l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f50018a = "custom_";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f50019b = "exo_redir";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f50020c = "exo_len";

    @q0
    static Uri c(l lVar) {
        String strB = lVar.b("exo_redir", null);
        if (strB == null) {
            return null;
        }
        return Uri.parse(strB);
    }

    static long e(l lVar) {
        return lVar.a("exo_len", -1L);
    }

    long a(String str, long j10);

    @q0
    String b(String str, @q0 String str2);

    boolean contains(String str);

    @q0
    byte[] d(String str, @q0 byte[] bArr);
}
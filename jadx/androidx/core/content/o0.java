package androidx.core.content;

import android.content.UriMatcher;
import android.net.Uri;

/* JADX INFO: compiled from: UriMatcherCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public class o0 {
    private o0() {
    }

    public static /* synthetic */ boolean a(UriMatcher uriMatcher, Uri uri) {
        return uriMatcher.match(uri) != -1;
    }

    public static androidx.core.util.z<Uri> b(final UriMatcher uriMatcher) {
        return new androidx.core.util.z() { // from class: androidx.core.content.n0
            @Override // androidx.core.util.z
            public final boolean test(Object obj) {
                return o0.a(uriMatcher, (Uri) obj);
            }
        };
    }
}
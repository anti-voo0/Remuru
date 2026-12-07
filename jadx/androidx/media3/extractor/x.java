package androidx.media3.extractor;

import android.net.Uri;
import androidx.media3.common.util.h1;
import androidx.media3.extractor.text.q;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ExtractorsFactory.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public interface x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f57818a = new w();

    static /* synthetic */ s[] f() {
        return new s[0];
    }

    default x a(q.a aVar) {
        return this;
    }

    @androidx.media3.common.util.u
    @y5.a
    default x b(int i10) {
        return this;
    }

    @androidx.media3.common.util.u
    @Deprecated
    @y5.a
    default x c(boolean z10) {
        return this;
    }

    default s[] d(Uri uri, Map<String, List<String>> map) {
        return e();
    }

    s[] e();
}
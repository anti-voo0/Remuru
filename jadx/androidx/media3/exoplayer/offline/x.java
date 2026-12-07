package androidx.media3.exoplayer.offline;

import android.net.Uri;
import androidx.annotation.q0;
import androidx.media3.common.StreamKey;
import androidx.media3.common.util.h1;
import androidx.media3.exoplayer.offline.w;
import androidx.media3.exoplayer.upstream.p;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: compiled from: FilteringManifestParser.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class x<T extends w<T>> implements p.a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p.a<? extends T> f52680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @q0
    private final List<StreamKey> f52681b;

    public x(p.a<? extends T> aVar, @q0 List<StreamKey> list) {
        this.f52680a = aVar;
        this.f52681b = list;
    }

    @Override // androidx.media3.exoplayer.upstream.p.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public T a(Uri uri, InputStream inputStream) throws IOException {
        T tA = this.f52680a.a(uri, inputStream);
        List<StreamKey> list = this.f52681b;
        return (list == null || list.isEmpty()) ? tA : (T) tA.a(this.f52681b);
    }
}
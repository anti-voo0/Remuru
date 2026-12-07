package androidx.media3.extractor;

import android.net.Uri;
import androidx.media3.common.util.h1;
import androidx.media3.extractor.text.q;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ForwardingExtractorsFactory.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public class f0 implements x {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x f55358b;

    public f0(x xVar) {
        this.f55358b = xVar;
    }

    @Override // androidx.media3.extractor.x
    public x a(q.a aVar) {
        return this.f55358b.a(aVar);
    }

    @Override // androidx.media3.extractor.x
    public x b(int i10) {
        return this.f55358b.b(i10);
    }

    @Override // androidx.media3.extractor.x
    public x c(boolean z10) {
        return this.f55358b.c(z10);
    }

    @Override // androidx.media3.extractor.x
    public s[] d(Uri uri, Map<String, List<String>> map) {
        return this.f55358b.d(uri, map);
    }

    @Override // androidx.media3.extractor.x
    public s[] e() {
        return this.f55358b.e();
    }
}
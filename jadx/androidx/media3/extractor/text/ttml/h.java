package androidx.media3.extractor.text.ttml;

import androidx.annotation.m1;
import androidx.media3.common.util.r1;
import androidx.media3.extractor.text.j;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: TtmlSubtitle.java */
/* JADX INFO: loaded from: classes3.dex */
final class h implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f56976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f56977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, g> f56978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<String, e> f56979d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<String, String> f56980e;

    public h(c cVar, Map<String, g> map, Map<String, e> map2, Map<String, String> map3) {
        this.f56976a = cVar;
        this.f56979d = map2;
        this.f56980e = map3;
        this.f56978c = map != null ? Collections.unmodifiableMap(map) : Collections.EMPTY_MAP;
        this.f56977b = cVar.j();
    }

    @Override // androidx.media3.extractor.text.j
    public long a(int i10) {
        return this.f56977b[i10];
    }

    @Override // androidx.media3.extractor.text.j
    public int b() {
        return this.f56977b.length;
    }

    @Override // androidx.media3.extractor.text.j
    public int c(long j10) {
        int iJ = r1.j(this.f56977b, j10, false, false);
        if (iJ < this.f56977b.length) {
            return iJ;
        }
        return -1;
    }

    @Override // androidx.media3.extractor.text.j
    public List<androidx.media3.common.text.a> d(long j10) {
        return this.f56976a.h(j10, this.f56978c, this.f56979d, this.f56980e);
    }

    @m1
    Map<String, g> e() {
        return this.f56978c;
    }

    @m1
    c f() {
        return this.f56976a;
    }
}
package androidx.media3.exoplayer.text;

import androidx.media3.extractor.text.q;

/* JADX INFO: compiled from: DelegatingSubtitleDecoder.java */
/* JADX INFO: loaded from: classes3.dex */
final class b extends androidx.media3.extractor.text.i {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final q f53868p;

    public b(String str, q qVar) {
        super(str);
        this.f53868p = qVar;
    }

    @Override // androidx.media3.extractor.text.i
    protected androidx.media3.extractor.text.j B(byte[] bArr, int i10, boolean z10) {
        if (z10) {
            this.f53868p.reset();
        }
        return this.f53868p.d(bArr, 0, i10);
    }
}
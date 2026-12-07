package androidx.media3.extractor.text;

import androidx.media3.common.util.h1;
import androidx.media3.extractor.q0;
import androidx.media3.extractor.text.q;
import java.io.IOException;

/* JADX INFO: compiled from: SubtitleTranscodingExtractor.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
@Deprecated
public class r implements androidx.media3.extractor.s {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.media3.extractor.s f56759d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final q.a f56760e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private s f56761f;

    public r(androidx.media3.extractor.s sVar, q.a aVar) {
        this.f56759d = sVar;
        this.f56760e = aVar;
    }

    @Override // androidx.media3.extractor.s
    public void a(long j10, long j11) {
        s sVar = this.f56761f;
        if (sVar != null) {
            sVar.a();
        }
        this.f56759d.a(j10, j11);
    }

    @Override // androidx.media3.extractor.s
    public androidx.media3.extractor.s b() {
        return this.f56759d;
    }

    @Override // androidx.media3.extractor.s
    public int d(androidx.media3.extractor.t tVar, q0 q0Var) throws IOException {
        return this.f56759d.d(tVar, q0Var);
    }

    @Override // androidx.media3.extractor.s
    public boolean e(androidx.media3.extractor.t tVar) throws IOException {
        return this.f56759d.e(tVar);
    }

    @Override // androidx.media3.extractor.s
    public void f(androidx.media3.extractor.u uVar) {
        s sVar = new s(uVar, this.f56760e);
        this.f56761f = sVar;
        this.f56759d.f(sVar);
    }

    @Override // androidx.media3.extractor.s
    public void release() {
        this.f56759d.release();
    }
}
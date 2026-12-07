package androidx.media3.extractor.text;

import android.util.SparseArray;
import androidx.media3.common.util.h1;
import androidx.media3.extractor.a1;
import androidx.media3.extractor.s0;
import androidx.media3.extractor.text.q;

/* JADX INFO: compiled from: SubtitleTranscodingExtractorOutput.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class s implements androidx.media3.extractor.u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.media3.extractor.u f56762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q.a f56763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SparseArray<u> f56764c = new SparseArray<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f56765d;

    public s(androidx.media3.extractor.u uVar, q.a aVar) {
        this.f56762a = uVar;
        this.f56763b = aVar;
    }

    public void a() {
        for (int i10 = 0; i10 < this.f56764c.size(); i10++) {
            this.f56764c.valueAt(i10).k();
        }
    }

    @Override // androidx.media3.extractor.u
    public a1 b(int i10, int i11) {
        if (i11 != 3 && i11 != 5) {
            this.f56765d = true;
        }
        if (i11 != 3) {
            return this.f56762a.b(i10, i11);
        }
        u uVar = this.f56764c.get(i10);
        if (uVar != null) {
            return uVar;
        }
        u uVar2 = new u(this.f56762a.b(i10, i11), this.f56763b);
        this.f56764c.put(i10, uVar2);
        return uVar2;
    }

    @Override // androidx.media3.extractor.u
    public void o() {
        this.f56762a.o();
        if (this.f56765d) {
            for (int i10 = 0; i10 < this.f56764c.size(); i10++) {
                this.f56764c.valueAt(i10).l(true);
            }
        }
    }

    @Override // androidx.media3.extractor.u
    public void t(s0 s0Var) {
        this.f56762a.t(s0Var);
    }
}
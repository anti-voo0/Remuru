package androidx.media3.extractor.text;

import androidx.annotation.q0;
import androidx.media3.common.util.h1;
import java.util.List;

/* JADX INFO: compiled from: SubtitleOutputBuffer.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public abstract class o extends androidx.media3.decoder.e implements j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @q0
    private j f56734e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f56735f;

    @Override // androidx.media3.extractor.text.j
    public long a(int i10) {
        j jVar = this.f56734e;
        jVar.getClass();
        return jVar.a(i10) + this.f56735f;
    }

    @Override // androidx.media3.extractor.text.j
    public int b() {
        j jVar = this.f56734e;
        jVar.getClass();
        return jVar.b();
    }

    @Override // androidx.media3.extractor.text.j
    public int c(long j10) {
        j jVar = this.f56734e;
        jVar.getClass();
        return jVar.c(j10 - this.f56735f);
    }

    @Override // androidx.media3.extractor.text.j
    public List<androidx.media3.common.text.a> d(long j10) {
        j jVar = this.f56734e;
        jVar.getClass();
        return jVar.d(j10 - this.f56735f);
    }

    @Override // androidx.media3.decoder.e, androidx.media3.decoder.a
    public void f() {
        super.f();
        this.f56734e = null;
    }

    public void q(long j10, j jVar, long j11) {
        this.f50233b = j10;
        this.f56734e = jVar;
        if (j11 != Long.MAX_VALUE) {
            j10 = j11;
        }
        this.f56735f = j10;
    }
}
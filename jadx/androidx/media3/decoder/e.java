package androidx.media3.decoder;

import androidx.media3.common.util.h1;

/* JADX INFO: compiled from: DecoderOutputBuffer.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public abstract class e extends androidx.media3.decoder.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f50233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f50234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f50235d;

    /* JADX INFO: compiled from: DecoderOutputBuffer.java */
    public interface a<S extends e> {
        void a(S s10);
    }

    @Override // androidx.media3.decoder.a
    @androidx.annotation.i
    public void f() {
        super.f();
        this.f50233b = 0L;
        this.f50234c = 0;
        this.f50235d = false;
    }

    public abstract void p();
}
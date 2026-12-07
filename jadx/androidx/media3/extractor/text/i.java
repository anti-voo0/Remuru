package androidx.media3.extractor.text;

import androidx.annotation.q0;
import androidx.media3.common.util.h1;
import androidx.media3.decoder.DecoderInputBuffer;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: SimpleSubtitleDecoder.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public abstract class i extends androidx.media3.decoder.g<n, o, SubtitleDecoderException> implements k {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final String f56709o;

    /* JADX INFO: compiled from: SimpleSubtitleDecoder.java */
    class a extends o {
        a() {
        }

        @Override // androidx.media3.decoder.e
        public void p() {
            i.this.t(this);
        }
    }

    protected i(String str) {
        super(new n[2], new o[2]);
        this.f56709o = str;
        w(1024);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.decoder.g
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public final SubtitleDecoderException k(Throwable th) {
        return new SubtitleDecoderException("Unexpected decode error", th);
    }

    protected abstract j B(byte[] bArr, int i10, boolean z10) throws SubtitleDecoderException;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.decoder.g
    @q0
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public final SubtitleDecoderException l(n nVar, o oVar, boolean z10) {
        try {
            ByteBuffer byteBuffer = nVar.f50212d;
            byteBuffer.getClass();
            oVar.q(nVar.f50214f, B(byteBuffer.array(), byteBuffer.limit(), z10), nVar.f56733m);
            oVar.f50235d = false;
            return null;
        } catch (SubtitleDecoderException e10) {
            return e10;
        }
    }

    @Override // androidx.media3.extractor.text.k
    public void f(long j10) {
    }

    @Override // androidx.media3.decoder.d
    public final String getName() {
        return this.f56709o;
    }

    @Override // androidx.media3.decoder.g
    protected DecoderInputBuffer i() {
        return new n();
    }

    @Override // androidx.media3.decoder.g
    protected androidx.media3.decoder.e j() {
        return new a();
    }

    protected final n y() {
        return new n();
    }

    protected final o z() {
        return new a();
    }
}
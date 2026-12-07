package androidx.media3.decoder;

import androidx.annotation.q0;
import androidx.media3.common.util.h1;
import androidx.media3.decoder.e;
import com.google.common.base.j0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: SimpleDecoderOutputBuffer.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public class h extends e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e.a<h> f50251e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @q0
    public ByteBuffer f50252f;

    public h(e.a<h> aVar) {
        this.f50251e = aVar;
    }

    @Override // androidx.media3.decoder.e, androidx.media3.decoder.a
    public void f() {
        super.f();
        ByteBuffer byteBuffer = this.f50252f;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }

    @Override // androidx.media3.decoder.e
    public void p() {
        this.f50251e.a(this);
    }

    public ByteBuffer q(int i10) {
        ByteBuffer byteBuffer = this.f50252f;
        byteBuffer.getClass();
        j0.d(i10 >= byteBuffer.limit());
        ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(i10).order(ByteOrder.nativeOrder());
        int iPosition = byteBuffer.position();
        byteBuffer.position(0);
        byteBufferOrder.put(byteBuffer);
        byteBufferOrder.position(iPosition);
        byteBufferOrder.limit(i10);
        this.f50252f = byteBufferOrder;
        return byteBufferOrder;
    }

    public ByteBuffer r(long j10, int i10) {
        this.f50233b = j10;
        ByteBuffer byteBuffer = this.f50252f;
        if (byteBuffer == null || byteBuffer.capacity() < i10) {
            this.f50252f = ByteBuffer.allocateDirect(i10).order(ByteOrder.nativeOrder());
        }
        this.f50252f.position(0);
        this.f50252f.limit(i10);
        return this.f50252f;
    }
}
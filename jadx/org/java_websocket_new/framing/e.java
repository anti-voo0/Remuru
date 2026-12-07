package org.java_websocket_new.framing;

import java.nio.ByteBuffer;
import java.util.Arrays;
import org.java_websocket_new.exceptions.InvalidDataException;
import org.java_websocket_new.exceptions.InvalidFrameException;
import org.java_websocket_new.framing.d;

/* JADX INFO: compiled from: FramedataImpl1.java */
/* JADX INFO: loaded from: classes7.dex */
public class e implements c {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected static byte[] f116623t = new byte[0];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected boolean f116624p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected d.a f116625q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ByteBuffer f116626r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected boolean f116627s;

    public e() {
    }

    @Override // org.java_websocket_new.framing.d
    public boolean b() {
        return this.f116627s;
    }

    @Override // org.java_websocket_new.framing.c
    public void c(d.a aVar) {
        this.f116625q = aVar;
    }

    @Override // org.java_websocket_new.framing.c
    public void d(boolean z10) {
        this.f116624p = z10;
    }

    @Override // org.java_websocket_new.framing.c
    public void e(boolean z10) {
        this.f116627s = z10;
    }

    @Override // org.java_websocket_new.framing.d
    public ByteBuffer g() {
        return this.f116626r;
    }

    @Override // org.java_websocket_new.framing.c
    public void h(ByteBuffer byteBuffer) throws InvalidDataException {
        this.f116626r = byteBuffer;
    }

    @Override // org.java_websocket_new.framing.d
    public void i(d dVar) throws InvalidFrameException {
        ByteBuffer byteBufferG = dVar.g();
        if (this.f116626r == null) {
            this.f116626r = ByteBuffer.allocate(byteBufferG.remaining());
            byteBufferG.mark();
            this.f116626r.put(byteBufferG);
            byteBufferG.reset();
        } else {
            byteBufferG.mark();
            ByteBuffer byteBuffer = this.f116626r;
            byteBuffer.position(byteBuffer.limit());
            ByteBuffer byteBuffer2 = this.f116626r;
            byteBuffer2.limit(byteBuffer2.capacity());
            if (byteBufferG.remaining() > this.f116626r.remaining()) {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(this.f116626r.capacity() + byteBufferG.remaining());
                this.f116626r.flip();
                byteBufferAllocate.put(this.f116626r);
                byteBufferAllocate.put(byteBufferG);
                this.f116626r = byteBufferAllocate;
            } else {
                this.f116626r.put(byteBufferG);
            }
            this.f116626r.rewind();
            byteBufferG.reset();
        }
        this.f116624p = dVar.k();
    }

    @Override // org.java_websocket_new.framing.d
    public d.a j() {
        return this.f116625q;
    }

    @Override // org.java_websocket_new.framing.d
    public boolean k() {
        return this.f116624p;
    }

    public String toString() {
        return "Framedata{ optcode:" + j() + ", fin:" + k() + ", payloadlength:[pos:" + this.f116626r.position() + ", len:" + this.f116626r.remaining() + "], payload:" + Arrays.toString(org.java_websocket_new.util.b.g(new String(this.f116626r.array()))) + "}";
    }

    public e(d.a aVar) {
        this.f116625q = aVar;
        this.f116626r = ByteBuffer.wrap(f116623t);
    }

    public e(d dVar) {
        this.f116624p = dVar.k();
        this.f116625q = dVar.j();
        this.f116626r = dVar.g();
        this.f116627s = dVar.b();
    }
}
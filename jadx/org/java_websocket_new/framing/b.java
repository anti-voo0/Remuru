package org.java_websocket_new.framing;

import java.nio.ByteBuffer;
import org.java_websocket_new.exceptions.InvalidDataException;
import org.java_websocket_new.exceptions.InvalidFrameException;
import org.java_websocket_new.framing.d;

/* JADX INFO: compiled from: CloseFrameBuilder.java */
/* JADX INFO: loaded from: classes7.dex */
public class b extends e implements a {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final ByteBuffer f116620w = ByteBuffer.allocate(0);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f116621u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f116622v;

    public b() {
        super(d.a.CLOSING);
        d(true);
    }

    private void l() throws InvalidFrameException {
        this.f116621u = 1005;
        ByteBuffer byteBufferG = super.g();
        byteBufferG.mark();
        if (byteBufferG.remaining() >= 2) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            byteBufferAllocate.position(2);
            byteBufferAllocate.putShort(byteBufferG.getShort());
            byteBufferAllocate.position(0);
            int i10 = byteBufferAllocate.getInt();
            this.f116621u = i10;
            if (i10 == 1006 || i10 == 1015 || i10 == 1005 || i10 > 4999 || i10 < 1000 || i10 == 1004) {
                throw new InvalidFrameException("closecode must not be sent over the wire: " + this.f116621u);
            }
        }
        byteBufferG.reset();
    }

    private void m() throws InvalidDataException {
        if (this.f116621u == 1005) {
            this.f116622v = org.java_websocket_new.util.b.e(super.g());
            return;
        }
        ByteBuffer byteBufferG = super.g();
        int iPosition = byteBufferG.position();
        try {
            try {
                byteBufferG.position(byteBufferG.position() + 2);
                this.f116622v = org.java_websocket_new.util.b.e(byteBufferG);
            } catch (IllegalArgumentException e10) {
                throw new InvalidFrameException(e10);
            }
        } finally {
            byteBufferG.position(iPosition);
        }
    }

    private void n(int i10, String str) throws InvalidDataException {
        String str2 = "";
        if (str == null) {
            str = "";
        }
        if (i10 == 1015) {
            i10 = 1005;
        } else {
            str2 = str;
        }
        if (i10 == 1005) {
            if (str2.length() > 0) {
                throw new InvalidDataException(1002, "A close frame must have a closecode if it has a reason");
            }
            return;
        }
        byte[] bArrG = org.java_websocket_new.util.b.g(str2);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.putInt(i10);
        byteBufferAllocate.position(2);
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(bArrG.length + 2);
        byteBufferAllocate2.put(byteBufferAllocate);
        byteBufferAllocate2.put(bArrG);
        byteBufferAllocate2.rewind();
        h(byteBufferAllocate2);
    }

    @Override // org.java_websocket_new.framing.a
    public String a() {
        return this.f116622v;
    }

    @Override // org.java_websocket_new.framing.a
    public int f() {
        return this.f116621u;
    }

    @Override // org.java_websocket_new.framing.e, org.java_websocket_new.framing.d
    public ByteBuffer g() {
        return this.f116621u == 1005 ? f116620w : super.g();
    }

    @Override // org.java_websocket_new.framing.e, org.java_websocket_new.framing.c
    public void h(ByteBuffer byteBuffer) throws InvalidDataException {
        super.h(byteBuffer);
        l();
        m();
    }

    @Override // org.java_websocket_new.framing.e
    public String toString() {
        return String.valueOf(super.toString()) + "code: " + this.f116621u;
    }

    public b(int i10) throws InvalidDataException {
        super(d.a.CLOSING);
        d(true);
        n(i10, "");
    }

    public b(int i10, String str) throws InvalidDataException {
        super(d.a.CLOSING);
        d(true);
        n(i10, str);
    }
}
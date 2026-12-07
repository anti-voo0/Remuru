package org.java_websocket_new.drafts;

import androidx.collection.n3;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import org.java_websocket_new.d;
import org.java_websocket_new.drafts.a;
import org.java_websocket_new.exceptions.InvalidDataException;
import org.java_websocket_new.exceptions.InvalidFrameException;
import org.java_websocket_new.exceptions.InvalidHandshakeException;
import org.java_websocket_new.exceptions.LimitExedeedException;
import org.java_websocket_new.exceptions.NotSendableException;
import org.java_websocket_new.framing.d;
import pd.f;
import pd.h;
import pd.i;

/* JADX INFO: compiled from: Draft_10.java */
/* JADX INFO: loaded from: classes7.dex */
public class b extends org.java_websocket_new.drafts.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final /* synthetic */ boolean f116579i = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ByteBuffer f116580f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private org.java_websocket_new.framing.d f116581g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Random f116582h = new Random();

    /* JADX INFO: compiled from: Draft_10.java */
    private class a extends Throwable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f116583c = 7330519489840500997L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f116584a;

        public a(int i10) {
            this.f116584a = i10;
        }

        public int a() {
            return this.f116584a;
        }
    }

    private d.a A(byte b10) throws InvalidFrameException {
        if (b10 == 0) {
            return d.a.CONTINUOUS;
        }
        if (b10 == 1) {
            return d.a.TEXT;
        }
        if (b10 == 2) {
            return d.a.BINARY;
        }
        switch (b10) {
            case 8:
                return d.a.CLOSING;
            case 9:
                return d.a.PING;
            case 10:
                return d.a.PONG;
            default:
                throw new InvalidFrameException("unknow optcode " + ((int) b10));
        }
    }

    private byte w(d.a aVar) {
        if (aVar == d.a.CONTINUOUS) {
            return (byte) 0;
        }
        if (aVar == d.a.TEXT) {
            return (byte) 1;
        }
        if (aVar == d.a.BINARY) {
            return (byte) 2;
        }
        if (aVar == d.a.CLOSING) {
            return (byte) 8;
        }
        if (aVar == d.a.PING) {
            return (byte) 9;
        }
        if (aVar == d.a.PONG) {
            return (byte) 10;
        }
        throw new RuntimeException("Don't know how to handle " + aVar.toString());
    }

    private String x(String str) {
        String strConcat = String.valueOf(str.trim()).concat("258EAFA5-E914-47DA-95CA-C5AB0DC85B11");
        try {
            return org.java_websocket_new.util.a.s(MessageDigest.getInstance("SHA1").digest(strConcat.getBytes()));
        } catch (NoSuchAlgorithmException e10) {
            throw new RuntimeException(e10);
        }
    }

    public static int y(f fVar) {
        String strG = fVar.g("Sec-WebSocket-Version");
        if (strG.length() <= 0) {
            return -1;
        }
        try {
            return new Integer(strG.trim()).intValue();
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    private byte[] z(long j10, int i10) {
        byte[] bArr = new byte[i10];
        int i11 = (i10 * 8) - 8;
        for (int i12 = 0; i12 < i10; i12++) {
            bArr[i12] = (byte) (j10 >>> (i11 - (i12 * 8)));
        }
        return bArr;
    }

    public org.java_websocket_new.framing.d B(ByteBuffer byteBuffer) throws a, InvalidDataException {
        org.java_websocket_new.framing.c eVar;
        int iRemaining = byteBuffer.remaining();
        int i10 = 2;
        if (iRemaining < 2) {
            throw new a(2);
        }
        byte b10 = byteBuffer.get();
        boolean z10 = (b10 >> 8) != 0;
        byte b11 = (byte) ((b10 & 127) >> 4);
        if (b11 != 0) {
            throw new InvalidFrameException(android.support.v4.media.a.a("bad rsv ", b11));
        }
        byte b12 = byteBuffer.get();
        boolean z11 = (b12 & (-128)) != 0;
        int iIntValue = (byte) (b12 & 127);
        d.a aVarA = A((byte) (b10 & com.google.common.base.c.f81826q));
        if (!z10 && (aVarA == d.a.PING || aVarA == d.a.PONG || aVarA == d.a.CLOSING)) {
            throw new InvalidFrameException("control frames may no be fragmented");
        }
        if (iIntValue < 0 || iIntValue > 125) {
            if (aVarA == d.a.PING || aVarA == d.a.PONG || aVarA == d.a.CLOSING) {
                throw new InvalidFrameException("more than 125 octets");
            }
            if (iIntValue != 126) {
                i10 = 10;
                if (iRemaining < 10) {
                    throw new a(10);
                }
                byte[] bArr = new byte[8];
                for (int i11 = 0; i11 < 8; i11++) {
                    bArr[i11] = byteBuffer.get();
                }
                long jLongValue = new BigInteger(bArr).longValue();
                if (jLongValue > n3.f6103c) {
                    throw new LimitExedeedException("Payloadsize is to big...");
                }
                iIntValue = (int) jLongValue;
            } else {
                if (iRemaining < 4) {
                    throw new a(4);
                }
                iIntValue = new BigInteger(new byte[]{0, byteBuffer.get(), byteBuffer.get()}).intValue();
                i10 = 4;
            }
        }
        int i12 = i10 + (z11 ? 4 : 0) + iIntValue;
        if (iRemaining < i12) {
            throw new a(i12);
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(d(iIntValue));
        if (z11) {
            byte[] bArr2 = new byte[4];
            byteBuffer.get(bArr2);
            for (int i13 = 0; i13 < iIntValue; i13++) {
                byteBufferAllocate.put((byte) (byteBuffer.get() ^ bArr2[i13 % 4]));
            }
        } else {
            byteBufferAllocate.put(byteBuffer.array(), byteBuffer.position(), byteBufferAllocate.limit());
            byteBuffer.position(byteBufferAllocate.limit() + byteBuffer.position());
        }
        if (aVarA == d.a.CLOSING) {
            eVar = new org.java_websocket_new.framing.b();
        } else {
            eVar = new org.java_websocket_new.framing.e();
            eVar.d(z10);
            eVar.c(aVarA);
        }
        byteBufferAllocate.flip();
        eVar.h(byteBufferAllocate);
        return eVar;
    }

    @Override // org.java_websocket_new.drafts.a
    public a.b a(pd.a aVar, h hVar) throws InvalidHandshakeException {
        if (aVar.i("Sec-WebSocket-Key") && hVar.i("Sec-WebSocket-Accept")) {
            return x(aVar.g("Sec-WebSocket-Key")).equals(hVar.g("Sec-WebSocket-Accept")) ? a.b.MATCHED : a.b.NOT_MATCHED;
        }
        return a.b.NOT_MATCHED;
    }

    @Override // org.java_websocket_new.drafts.a
    public a.b b(pd.a aVar) throws InvalidHandshakeException {
        int iY = y(aVar);
        return (iY == 7 || iY == 8) ? c(aVar) ? a.b.MATCHED : a.b.NOT_MATCHED : a.b.NOT_MATCHED;
    }

    @Override // org.java_websocket_new.drafts.a
    public org.java_websocket_new.drafts.a f() {
        return new b();
    }

    @Override // org.java_websocket_new.drafts.a
    public ByteBuffer g(org.java_websocket_new.framing.d dVar) {
        ByteBuffer byteBufferG = dVar.g();
        int i10 = 0;
        boolean z10 = this.f116577a == d.b.CLIENT;
        int i11 = byteBufferG.remaining() <= 125 ? 1 : byteBufferG.remaining() <= 65535 ? 2 : 8;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBufferG.remaining() + (i11 > 1 ? i11 + 1 : i11) + 1 + (z10 ? 4 : 0));
        byteBufferAllocate.put((byte) (((byte) (dVar.k() ? -128 : 0)) | w(dVar.j())));
        byte[] bArrZ = z(byteBufferG.remaining(), i11);
        if (i11 == 1) {
            byteBufferAllocate.put((byte) (bArrZ[0] | (z10 ? (byte) -128 : (byte) 0)));
        } else if (i11 == 2) {
            byteBufferAllocate.put((byte) ((z10 ? (byte) -128 : (byte) 0) | 126));
            byteBufferAllocate.put(bArrZ);
        } else {
            if (i11 != 8) {
                throw new RuntimeException("Size representation not supported/specified");
            }
            byteBufferAllocate.put((byte) ((z10 ? (byte) -128 : (byte) 0) | 127));
            byteBufferAllocate.put(bArrZ);
        }
        if (z10) {
            ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(4);
            byteBufferAllocate2.putInt(this.f116582h.nextInt());
            byteBufferAllocate.put(byteBufferAllocate2.array());
            while (byteBufferG.hasRemaining()) {
                byteBufferAllocate.put((byte) (byteBufferG.get() ^ byteBufferAllocate2.get(i10 % 4)));
                i10++;
            }
        } else {
            byteBufferAllocate.put(byteBufferG);
        }
        byteBufferAllocate.flip();
        return byteBufferAllocate;
    }

    @Override // org.java_websocket_new.drafts.a
    public List<org.java_websocket_new.framing.d> h(String str, boolean z10) {
        org.java_websocket_new.framing.e eVar = new org.java_websocket_new.framing.e();
        try {
            eVar.h(ByteBuffer.wrap(org.java_websocket_new.util.b.g(str)));
            eVar.d(true);
            eVar.c(d.a.TEXT);
            eVar.e(z10);
            return Collections.singletonList(eVar);
        } catch (InvalidDataException e10) {
            throw new NotSendableException(e10);
        }
    }

    @Override // org.java_websocket_new.drafts.a
    public List<org.java_websocket_new.framing.d> i(ByteBuffer byteBuffer, boolean z10) {
        org.java_websocket_new.framing.e eVar = new org.java_websocket_new.framing.e();
        try {
            eVar.h(byteBuffer);
            eVar.d(true);
            eVar.c(d.a.BINARY);
            eVar.e(z10);
            return Collections.singletonList(eVar);
        } catch (InvalidDataException e10) {
            throw new NotSendableException(e10);
        }
    }

    @Override // org.java_websocket_new.drafts.a
    public a.EnumC1278a l() {
        return a.EnumC1278a.TWOWAY;
    }

    @Override // org.java_websocket_new.drafts.a
    public pd.b n(pd.b bVar) {
        bVar.a("Upgrade", "websocket");
        bVar.a("Connection", "Upgrade");
        bVar.a("Sec-WebSocket-Version", "8");
        byte[] bArr = new byte[16];
        this.f116582h.nextBytes(bArr);
        bVar.a("Sec-WebSocket-Key", org.java_websocket_new.util.a.s(bArr));
        return bVar;
    }

    @Override // org.java_websocket_new.drafts.a
    public pd.c o(pd.a aVar, i iVar) throws InvalidHandshakeException {
        iVar.a("Upgrade", "websocket");
        iVar.a("Connection", aVar.g("Connection"));
        iVar.e("Switching Protocols");
        iVar.a("Sec-WebSocket-Accept", x(aVar.g("Sec-WebSocket-Key")));
        return iVar;
    }

    @Override // org.java_websocket_new.drafts.a
    public void r() {
        this.f116580f = null;
    }

    @Override // org.java_websocket_new.drafts.a
    public List<org.java_websocket_new.framing.d> t(ByteBuffer byteBuffer) throws InvalidDataException {
        LinkedList linkedList = new LinkedList();
        if (this.f116580f != null) {
            try {
                byteBuffer.mark();
                int iRemaining = byteBuffer.remaining();
                int iRemaining2 = this.f116580f.remaining();
                if (iRemaining2 > iRemaining) {
                    this.f116580f.put(byteBuffer.array(), byteBuffer.position(), iRemaining);
                    byteBuffer.position(byteBuffer.position() + iRemaining);
                    return Collections.EMPTY_LIST;
                }
                this.f116580f.put(byteBuffer.array(), byteBuffer.position(), iRemaining2);
                byteBuffer.position(byteBuffer.position() + iRemaining2);
                linkedList.add(B((ByteBuffer) this.f116580f.duplicate().position(0)));
                this.f116580f = null;
            } catch (a e10) {
                this.f116580f.limit();
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(d(e10.a()));
                this.f116580f.rewind();
                byteBufferAllocate.put(this.f116580f);
                this.f116580f = byteBufferAllocate;
                return t(byteBuffer);
            }
        }
        while (byteBuffer.hasRemaining()) {
            byteBuffer.mark();
            try {
                linkedList.add(B(byteBuffer));
            } catch (a e11) {
                byteBuffer.reset();
                ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(d(e11.a()));
                this.f116580f = byteBufferAllocate2;
                byteBufferAllocate2.put(byteBuffer);
            }
        }
        return linkedList;
    }
}
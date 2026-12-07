package org.java_websocket_new.drafts;

import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import org.java_websocket_new.d;
import org.java_websocket_new.drafts.a;
import org.java_websocket_new.exceptions.IncompleteHandshakeException;
import org.java_websocket_new.exceptions.InvalidDataException;
import org.java_websocket_new.exceptions.InvalidFrameException;
import org.java_websocket_new.exceptions.InvalidHandshakeException;
import org.java_websocket_new.framing.d;
import pd.f;
import pd.h;
import pd.i;

/* JADX INFO: compiled from: Draft_76.java */
/* JADX INFO: loaded from: classes7.dex */
public class e extends d {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final byte[] f116594p = {-1, 0};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f116595n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Random f116596o = new Random();

    private static String A() {
        Random random = new Random();
        long jNextInt = random.nextInt(12) + 1;
        String string = Long.toString(((long) (random.nextInt(Math.abs(new Long(4294967295L / jNextInt).intValue())) + 1)) * jNextInt);
        int iNextInt = random.nextInt(12) + 1;
        for (int i10 = 0; i10 < iNextInt; i10++) {
            int iAbs = Math.abs(random.nextInt(string.length()));
            char cNextInt = (char) (random.nextInt(95) + 33);
            if (cNextInt >= '0' && cNextInt <= '9') {
                cNextInt = (char) (cNextInt - 15);
            }
            string = new StringBuilder(string).insert(iAbs, cNextInt).toString();
        }
        for (int i11 = 0; i11 < jNextInt; i11++) {
            string = new StringBuilder(string).insert(Math.abs(random.nextInt(string.length() - 1) + 1), " ").toString();
        }
        return string;
    }

    private static byte[] B(String str) throws InvalidHandshakeException {
        try {
            long j10 = Long.parseLong(str.replaceAll("[^0-9]", ""));
            long length = str.split(" ").length - 1;
            if (length == 0) {
                throw new InvalidHandshakeException("invalid Sec-WebSocket-Key (/key2/)");
            }
            long jLongValue = new Long(j10 / length).longValue();
            return new byte[]{(byte) (jLongValue >> 24), (byte) ((jLongValue << 8) >> 24), (byte) ((jLongValue << 16) >> 24), (byte) ((jLongValue << 24) >> 24)};
        } catch (NumberFormatException unused) {
            throw new InvalidHandshakeException("invalid Sec-WebSocket-Key (/key1/ or /key2/)");
        }
    }

    public static byte[] z(String str, String str2, byte[] bArr) throws InvalidHandshakeException {
        byte[] bArrB = B(str);
        byte[] bArrB2 = B(str2);
        try {
            return MessageDigest.getInstance("MD5").digest(new byte[]{bArrB[0], bArrB[1], bArrB[2], bArrB[3], bArrB2[0], bArrB2[1], bArrB2[2], bArrB2[3], bArr[0], bArr[1], bArr[2], bArr[3], bArr[4], bArr[5], bArr[6], bArr[7]});
        } catch (NoSuchAlgorithmException e10) {
            throw new RuntimeException(e10);
        }
    }

    @Override // org.java_websocket_new.drafts.d, org.java_websocket_new.drafts.a
    public a.b a(pd.a aVar, h hVar) {
        if (this.f116595n) {
            return a.b.NOT_MATCHED;
        }
        try {
            if (hVar.g("Sec-WebSocket-Origin").equals(aVar.g("Origin")) && c(hVar)) {
                byte[] content = hVar.getContent();
                if (content == null || content.length == 0) {
                    throw new IncompleteHandshakeException();
                }
                return Arrays.equals(content, z(aVar.g("Sec-WebSocket-Key1"), aVar.g("Sec-WebSocket-Key2"), aVar.getContent())) ? a.b.MATCHED : a.b.NOT_MATCHED;
            }
            return a.b.NOT_MATCHED;
        } catch (InvalidHandshakeException e10) {
            throw new RuntimeException("bad handshakerequest", e10);
        }
    }

    @Override // org.java_websocket_new.drafts.d, org.java_websocket_new.drafts.a
    public a.b b(pd.a aVar) {
        return (aVar.g("Upgrade").equals("WebSocket") && aVar.g("Connection").contains("Upgrade") && aVar.g("Sec-WebSocket-Key1").length() > 0 && !aVar.g("Sec-WebSocket-Key2").isEmpty() && aVar.i("Origin")) ? a.b.MATCHED : a.b.NOT_MATCHED;
    }

    @Override // org.java_websocket_new.drafts.d, org.java_websocket_new.drafts.a
    public a f() {
        return new e();
    }

    @Override // org.java_websocket_new.drafts.d, org.java_websocket_new.drafts.a
    public ByteBuffer g(org.java_websocket_new.framing.d dVar) {
        return dVar.j() == d.a.CLOSING ? ByteBuffer.wrap(f116594p) : super.g(dVar);
    }

    @Override // org.java_websocket_new.drafts.d, org.java_websocket_new.drafts.a
    public a.EnumC1278a l() {
        return a.EnumC1278a.ONEWAY;
    }

    @Override // org.java_websocket_new.drafts.d, org.java_websocket_new.drafts.a
    public pd.b n(pd.b bVar) {
        bVar.a("Upgrade", "WebSocket");
        bVar.a("Connection", "Upgrade");
        bVar.a("Sec-WebSocket-Key1", A());
        bVar.a("Sec-WebSocket-Key2", A());
        if (!bVar.i("Origin")) {
            bVar.a("Origin", "random" + this.f116596o.nextInt());
        }
        byte[] bArr = new byte[8];
        this.f116596o.nextBytes(bArr);
        bVar.f(bArr);
        return bVar;
    }

    @Override // org.java_websocket_new.drafts.d, org.java_websocket_new.drafts.a
    public pd.c o(pd.a aVar, i iVar) throws InvalidHandshakeException {
        iVar.e("WebSocket Protocol Handshake");
        iVar.a("Upgrade", "WebSocket");
        iVar.a("Connection", aVar.g("Connection"));
        iVar.a("Sec-WebSocket-Origin", aVar.g("Origin"));
        iVar.a("Sec-WebSocket-Location", "ws://" + aVar.g("Host") + aVar.d());
        String strG = aVar.g("Sec-WebSocket-Key1");
        String strG2 = aVar.g("Sec-WebSocket-Key2");
        byte[] content = aVar.getContent();
        if (content == null || content.length != 8) {
            throw new InvalidHandshakeException("Bad keys");
        }
        iVar.f(z(strG, strG2, content));
        return iVar;
    }

    @Override // org.java_websocket_new.drafts.d, org.java_websocket_new.drafts.a
    public List<org.java_websocket_new.framing.d> t(ByteBuffer byteBuffer) throws InvalidDataException {
        byteBuffer.mark();
        List<org.java_websocket_new.framing.d> listY = super.y(byteBuffer);
        if (listY != null) {
            return listY;
        }
        byteBuffer.reset();
        List<org.java_websocket_new.framing.d> list = this.f116591g;
        this.f116590f = true;
        if (this.f116592h != null) {
            throw new InvalidFrameException();
        }
        this.f116592h = ByteBuffer.allocate(2);
        if (byteBuffer.remaining() > this.f116592h.remaining()) {
            throw new InvalidFrameException();
        }
        this.f116592h.put(byteBuffer);
        if (this.f116592h.hasRemaining()) {
            this.f116591g = new LinkedList();
            return list;
        }
        if (!Arrays.equals(this.f116592h.array(), f116594p)) {
            throw new InvalidFrameException();
        }
        list.add(new org.java_websocket_new.framing.b(1000));
        return list;
    }

    @Override // org.java_websocket_new.drafts.a
    public f u(ByteBuffer byteBuffer) throws InvalidHandshakeException {
        pd.c cVarV = a.v(byteBuffer, this.f116577a);
        if ((!cVarV.i("Sec-WebSocket-Key1") && this.f116577a != d.b.CLIENT) || cVarV.i("Sec-WebSocket-Version")) {
            return cVarV;
        }
        byte[] bArr = new byte[this.f116577a == d.b.SERVER ? 8 : 16];
        try {
            byteBuffer.get(bArr);
            cVarV.f(bArr);
            return cVarV;
        } catch (BufferUnderflowException unused) {
            throw new IncompleteHandshakeException(byteBuffer.capacity() + 16);
        }
    }
}
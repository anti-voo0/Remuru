package org.java_websocket_new.drafts;

import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import org.java_websocket_new.drafts.a;
import org.java_websocket_new.exceptions.InvalidDataException;
import org.java_websocket_new.exceptions.InvalidFrameException;
import org.java_websocket_new.exceptions.InvalidHandshakeException;
import org.java_websocket_new.exceptions.NotSendableException;
import org.java_websocket_new.framing.d;
import pd.h;
import pd.i;

/* JADX INFO: compiled from: Draft_75.java */
/* JADX INFO: loaded from: classes7.dex */
public class d extends a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final byte f116586j = 13;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final byte f116587k = 10;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final byte f116588l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final byte f116589m = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected ByteBuffer f116592h;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected boolean f116590f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected List<org.java_websocket_new.framing.d> f116591g = new LinkedList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Random f116593i = new Random();

    @Override // org.java_websocket_new.drafts.a
    public a.b a(pd.a aVar, h hVar) {
        return (aVar.g("WebSocket-Origin").equals(hVar.g("Origin")) && c(hVar)) ? a.b.MATCHED : a.b.NOT_MATCHED;
    }

    @Override // org.java_websocket_new.drafts.a
    public a.b b(pd.a aVar) {
        return (aVar.i("Origin") && c(aVar)) ? a.b.MATCHED : a.b.NOT_MATCHED;
    }

    @Override // org.java_websocket_new.drafts.a
    public a f() {
        return new d();
    }

    @Override // org.java_websocket_new.drafts.a
    public ByteBuffer g(org.java_websocket_new.framing.d dVar) {
        if (dVar.j() != d.a.TEXT) {
            throw new RuntimeException("only text frames supported");
        }
        ByteBuffer byteBufferG = dVar.g();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBufferG.remaining() + 2);
        byteBufferAllocate.put((byte) 0);
        byteBufferG.mark();
        byteBufferAllocate.put(byteBufferG);
        byteBufferG.reset();
        byteBufferAllocate.put((byte) -1);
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
        throw new RuntimeException("not yet implemented");
    }

    @Override // org.java_websocket_new.drafts.a
    public a.EnumC1278a l() {
        return a.EnumC1278a.NONE;
    }

    @Override // org.java_websocket_new.drafts.a
    public pd.b n(pd.b bVar) throws InvalidHandshakeException {
        bVar.a("Upgrade", "WebSocket");
        bVar.a("Connection", "Upgrade");
        if (!bVar.i("Origin")) {
            bVar.a("Origin", "random" + this.f116593i.nextInt());
        }
        return bVar;
    }

    @Override // org.java_websocket_new.drafts.a
    public pd.c o(pd.a aVar, i iVar) throws InvalidHandshakeException {
        iVar.e("Web Socket Protocol Handshake");
        iVar.a("Upgrade", "WebSocket");
        iVar.a("Connection", aVar.g("Connection"));
        iVar.a("WebSocket-Origin", aVar.g("Origin"));
        iVar.a("WebSocket-Location", "ws://" + aVar.g("Host") + aVar.d());
        return iVar;
    }

    @Override // org.java_websocket_new.drafts.a
    public void r() {
        this.f116590f = false;
        this.f116592h = null;
    }

    @Override // org.java_websocket_new.drafts.a
    public List<org.java_websocket_new.framing.d> t(ByteBuffer byteBuffer) throws InvalidDataException {
        List<org.java_websocket_new.framing.d> listY = y(byteBuffer);
        if (listY != null) {
            return listY;
        }
        throw new InvalidDataException(1002);
    }

    public ByteBuffer w() {
        return ByteBuffer.allocate(a.f116575d);
    }

    public ByteBuffer x(ByteBuffer byteBuffer) throws InvalidDataException {
        byteBuffer.flip();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(d(byteBuffer.capacity() * 2));
        byteBufferAllocate.put(byteBuffer);
        return byteBufferAllocate;
    }

    protected List<org.java_websocket_new.framing.d> y(ByteBuffer byteBuffer) throws InvalidDataException {
        while (byteBuffer.hasRemaining()) {
            byte b10 = byteBuffer.get();
            if (b10 == 0) {
                if (this.f116590f) {
                    throw new InvalidFrameException("unexpected START_OF_FRAME");
                }
                this.f116590f = true;
            } else if (b10 == -1) {
                if (!this.f116590f) {
                    throw new InvalidFrameException("unexpected END_OF_FRAME");
                }
                ByteBuffer byteBuffer2 = this.f116592h;
                if (byteBuffer2 != null) {
                    byteBuffer2.flip();
                    org.java_websocket_new.framing.e eVar = new org.java_websocket_new.framing.e();
                    eVar.h(this.f116592h);
                    eVar.d(true);
                    eVar.c(d.a.TEXT);
                    this.f116591g.add(eVar);
                    this.f116592h = null;
                    byteBuffer.mark();
                }
                this.f116590f = false;
            } else {
                if (!this.f116590f) {
                    return null;
                }
                ByteBuffer byteBuffer3 = this.f116592h;
                if (byteBuffer3 == null) {
                    this.f116592h = w();
                } else if (!byteBuffer3.hasRemaining()) {
                    this.f116592h = x(this.f116592h);
                }
                this.f116592h.put(b10);
            }
        }
        List<org.java_websocket_new.framing.d> list = this.f116591g;
        this.f116591g = new LinkedList();
        return list;
    }
}
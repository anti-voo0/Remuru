package com.hivemq.client.internal.shaded.io.netty.handler.codec.http.websocketx;

import com.google.common.base.c;
import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf;
import com.hivemq.client.internal.shaded.io.netty.util.ByteProcessor;
import okio.h1;

/* JADX INFO: loaded from: classes5.dex */
final class Utf8Validator implements ByteProcessor {
    private static final int UTF8_ACCEPT = 0;
    private static final int UTF8_REJECT = 12;
    private boolean checking;
    private int codep;
    private int state = 0;
    private static final byte[] TYPES = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 10, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 3, 3, c.f81822m, 6, 6, 6, 5, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8};
    private static final byte[] STATES = {0, c.f81823n, c.B, 36, 60, 96, 84, c.f81823n, c.f81823n, c.f81823n, 48, 72, c.f81823n, c.f81823n, c.f81823n, c.f81823n, c.f81823n, c.f81823n, c.f81823n, c.f81823n, c.f81823n, c.f81823n, c.f81823n, c.f81823n, c.f81823n, 0, c.f81823n, c.f81823n, c.f81823n, c.f81823n, c.f81823n, 0, c.f81823n, 0, c.f81823n, c.f81823n, c.f81823n, c.B, c.f81823n, c.f81823n, c.f81823n, c.f81823n, c.f81823n, c.B, c.f81823n, c.B, c.f81823n, c.f81823n, c.f81823n, c.f81823n, c.f81823n, c.f81823n, c.f81823n, c.f81823n, c.f81823n, c.B, c.f81823n, c.f81823n, c.f81823n, c.f81823n, c.f81823n, c.B, c.f81823n, c.f81823n, c.f81823n, c.f81823n, c.f81823n, c.f81823n, c.f81823n, c.B, c.f81823n, c.f81823n, c.f81823n, c.f81823n, c.f81823n, c.f81823n, c.f81823n, c.f81823n, c.f81823n, 36, c.f81823n, 36, c.f81823n, c.f81823n, c.f81823n, 36, c.f81823n, c.f81823n, c.f81823n, c.f81823n, c.f81823n, 36, c.f81823n, 36, c.f81823n, c.f81823n, c.f81823n, 36, c.f81823n, c.f81823n, c.f81823n, c.f81823n, c.f81823n, c.f81823n, c.f81823n, c.f81823n, c.f81823n, c.f81823n};

    Utf8Validator() {
    }

    public void check(ByteBuf byteBuf) {
        this.checking = true;
        byteBuf.forEachByte(this);
    }

    public void finish() {
        this.checking = false;
        this.codep = 0;
        if (this.state == 0) {
            return;
        }
        this.state = 0;
        throw new CorruptedWebSocketFrameException(WebSocketCloseStatus.INVALID_PAYLOAD_DATA, "bytes are not UTF-8");
    }

    public boolean isChecking() {
        return this.checking;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.ByteProcessor
    public boolean process(byte b10) throws Exception {
        byte b11 = TYPES[b10 & 255];
        int i10 = this.state;
        this.codep = i10 != 0 ? (b10 & h1.f115764a) | (this.codep << 6) : b10 & (255 >> b11);
        byte b12 = STATES[i10 + b11];
        this.state = b12;
        if (b12 != 12) {
            return true;
        }
        this.checking = false;
        throw new CorruptedWebSocketFrameException(WebSocketCloseStatus.INVALID_PAYLOAD_DATA, "bytes are not UTF-8");
    }

    void check(ByteBuf byteBuf, int i10, int i11) {
        this.checking = true;
        byteBuf.forEachByte(i10, i11, this);
    }
}
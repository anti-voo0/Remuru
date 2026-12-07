package com.hivemq.client.internal.shaded.io.netty.channel.unix;

import com.hivemq.client.internal.shaded.io.netty.util.internal.ObjectUtil;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class RawUnixChannelOption extends GenericUnixChannelOption<ByteBuffer> {
    private final int length;

    public RawUnixChannelOption(String str, int i10, int i11, int i12) {
        super(str, i10, i11);
        this.length = ObjectUtil.checkPositive(i12, "length");
    }

    public int length() {
        return this.length;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelOption
    public void validate(ByteBuffer byteBuffer) {
        super.validate((Object) byteBuffer);
        if (byteBuffer.remaining() == this.length) {
            return;
        }
        throw new IllegalArgumentException("Length of value does not match. Expected " + this.length + ", but got " + byteBuffer.remaining());
    }
}
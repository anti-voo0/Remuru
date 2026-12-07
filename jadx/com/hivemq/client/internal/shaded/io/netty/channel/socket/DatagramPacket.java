package com.hivemq.client.internal.shaded.io.netty.channel.socket;

import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf;
import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder;
import com.hivemq.client.internal.shaded.io.netty.channel.DefaultAddressedEnvelope;
import java.net.InetSocketAddress;

/* JADX INFO: loaded from: classes5.dex */
public class DatagramPacket extends DefaultAddressedEnvelope<ByteBuf, InetSocketAddress> implements ByteBufHolder {
    public DatagramPacket(ByteBuf byteBuf, InetSocketAddress inetSocketAddress) {
        super(byteBuf, inetSocketAddress);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.DefaultAddressedEnvelope, com.hivemq.client.internal.shaded.io.netty.channel.AddressedEnvelope
    public /* bridge */ /* synthetic */ ByteBuf content() {
        return (ByteBuf) super.content();
    }

    public DatagramPacket(ByteBuf byteBuf, InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2) {
        super(byteBuf, inetSocketAddress, inetSocketAddress2);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    public DatagramPacket copy() {
        return replace(((ByteBuf) content()).copy());
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    public DatagramPacket duplicate() {
        return replace(((ByteBuf) content()).duplicate());
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    public DatagramPacket replace(ByteBuf byteBuf) {
        return new DatagramPacket(byteBuf, (InetSocketAddress) recipient(), (InetSocketAddress) sender());
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    public DatagramPacket retainedDuplicate() {
        return replace(((ByteBuf) content()).retainedDuplicate());
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.DefaultAddressedEnvelope, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public DatagramPacket retain() {
        super.retain();
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.DefaultAddressedEnvelope, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public DatagramPacket touch() {
        super.touch();
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.DefaultAddressedEnvelope, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public DatagramPacket retain(int i10) {
        super.retain(i10);
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.DefaultAddressedEnvelope, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public DatagramPacket touch(Object obj) {
        super.touch(obj);
        return this;
    }
}
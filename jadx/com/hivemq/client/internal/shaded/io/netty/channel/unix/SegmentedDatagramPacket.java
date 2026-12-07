package com.hivemq.client.internal.shaded.io.netty.channel.unix;

import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf;
import com.hivemq.client.internal.shaded.io.netty.channel.socket.DatagramPacket;
import com.hivemq.client.internal.shaded.io.netty.util.internal.ObjectUtil;
import java.net.InetSocketAddress;

/* JADX INFO: loaded from: classes5.dex */
public class SegmentedDatagramPacket extends DatagramPacket {
    private final int segmentSize;

    public SegmentedDatagramPacket(ByteBuf byteBuf, int i10, InetSocketAddress inetSocketAddress) {
        super(byteBuf, inetSocketAddress);
        this.segmentSize = ObjectUtil.checkPositive(i10, "segmentSize");
    }

    public int segmentSize() {
        return this.segmentSize;
    }

    public SegmentedDatagramPacket(ByteBuf byteBuf, int i10, InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2) {
        super(byteBuf, inetSocketAddress, inetSocketAddress2);
        this.segmentSize = ObjectUtil.checkPositive(i10, "segmentSize");
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.socket.DatagramPacket, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    public SegmentedDatagramPacket copy() {
        return new SegmentedDatagramPacket(((ByteBuf) content()).copy(), this.segmentSize, (InetSocketAddress) recipient(), (InetSocketAddress) sender());
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.socket.DatagramPacket, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    public SegmentedDatagramPacket duplicate() {
        return new SegmentedDatagramPacket(((ByteBuf) content()).duplicate(), this.segmentSize, (InetSocketAddress) recipient(), (InetSocketAddress) sender());
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.socket.DatagramPacket, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    public SegmentedDatagramPacket replace(ByteBuf byteBuf) {
        return new SegmentedDatagramPacket(byteBuf, this.segmentSize, (InetSocketAddress) recipient(), (InetSocketAddress) sender());
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.socket.DatagramPacket, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    public SegmentedDatagramPacket retainedDuplicate() {
        return new SegmentedDatagramPacket(((ByteBuf) content()).retainedDuplicate(), this.segmentSize, (InetSocketAddress) recipient(), (InetSocketAddress) sender());
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.socket.DatagramPacket, com.hivemq.client.internal.shaded.io.netty.channel.DefaultAddressedEnvelope, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public SegmentedDatagramPacket retain() {
        super.retain();
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.socket.DatagramPacket, com.hivemq.client.internal.shaded.io.netty.channel.DefaultAddressedEnvelope, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public SegmentedDatagramPacket touch() {
        super.touch();
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.socket.DatagramPacket, com.hivemq.client.internal.shaded.io.netty.channel.DefaultAddressedEnvelope, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public SegmentedDatagramPacket retain(int i10) {
        super.retain(i10);
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.socket.DatagramPacket, com.hivemq.client.internal.shaded.io.netty.channel.DefaultAddressedEnvelope, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public SegmentedDatagramPacket touch(Object obj) {
        super.touch(obj);
        return this;
    }
}
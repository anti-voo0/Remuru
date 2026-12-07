package com.hivemq.client.internal.shaded.io.netty.channel.epoll;

import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelOutboundBuffer;
import com.hivemq.client.internal.shaded.io.netty.channel.socket.DatagramPacket;
import com.hivemq.client.internal.shaded.io.netty.channel.unix.IovArray;
import com.hivemq.client.internal.shaded.io.netty.channel.unix.Limits;
import com.hivemq.client.internal.shaded.io.netty.channel.unix.NativeInetAddress;
import com.hivemq.client.internal.shaded.io.netty.channel.unix.SegmentedDatagramPacket;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: classes5.dex */
final class NativeDatagramPacketArray {
    private int count;
    private final NativeDatagramPacket[] packets = new NativeDatagramPacket[Limits.UIO_MAX_IOV];
    private final IovArray iovArray = new IovArray();
    private final byte[] ipv4Bytes = new byte[4];
    private final MyMessageProcessor processor = new MyMessageProcessor();

    private final class MyMessageProcessor implements ChannelOutboundBuffer.MessageProcessor {
        private boolean connected;
        private int maxMessagesPerWrite;

        private MyMessageProcessor() {
        }

        @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelOutboundBuffer.MessageProcessor
        public boolean processMessage(Object obj) {
            boolean zAdd0;
            int iSegmentSize;
            if (obj instanceof DatagramPacket) {
                DatagramPacket datagramPacket = (DatagramPacket) obj;
                ByteBuf byteBuf = (ByteBuf) datagramPacket.content();
                zAdd0 = NativeDatagramPacketArray.this.add0(byteBuf, byteBuf.readerIndex(), byteBuf.readableBytes(), (!(datagramPacket instanceof SegmentedDatagramPacket) || byteBuf.readableBytes() <= (iSegmentSize = ((SegmentedDatagramPacket) datagramPacket).segmentSize())) ? 0 : iSegmentSize, (InetSocketAddress) datagramPacket.recipient());
            } else if ((obj instanceof ByteBuf) && this.connected) {
                ByteBuf byteBuf2 = (ByteBuf) obj;
                zAdd0 = NativeDatagramPacketArray.this.add0(byteBuf2, byteBuf2.readerIndex(), byteBuf2.readableBytes(), 0, null);
            } else {
                zAdd0 = false;
            }
            if (zAdd0) {
                int i10 = this.maxMessagesPerWrite - 1;
                this.maxMessagesPerWrite = i10;
                if (i10 > 0) {
                    return true;
                }
            }
            return false;
        }
    }

    public final class NativeDatagramPacket {
        private int count;
        private long memoryAddress;
        private int recipientAddrLen;
        private int recipientPort;
        private int recipientScopeId;
        private int segmentSize;
        private int senderAddrLen;
        private int senderPort;
        private int senderScopeId;
        private final byte[] senderAddr = new byte[16];
        private final byte[] recipientAddr = new byte[16];

        public NativeDatagramPacket() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void init(long j10, int i10, int i11, InetSocketAddress inetSocketAddress) {
            this.memoryAddress = j10;
            this.count = i10;
            this.segmentSize = i11;
            this.senderScopeId = 0;
            this.senderPort = 0;
            this.senderAddrLen = 0;
            if (inetSocketAddress == null) {
                this.recipientScopeId = 0;
                this.recipientPort = 0;
                this.recipientAddrLen = 0;
                return;
            }
            InetAddress address = inetSocketAddress.getAddress();
            if (address instanceof Inet6Address) {
                byte[] address2 = address.getAddress();
                byte[] bArr = this.recipientAddr;
                System.arraycopy(address2, 0, bArr, 0, bArr.length);
                this.recipientScopeId = ((Inet6Address) address).getScopeId();
            } else {
                NativeInetAddress.copyIpv4MappedIpv6Address(address.getAddress(), this.recipientAddr);
                this.recipientScopeId = 0;
            }
            this.recipientAddrLen = this.recipientAddr.length;
            this.recipientPort = inetSocketAddress.getPort();
        }

        boolean hasSender() {
            return this.senderPort > 0;
        }

        DatagramPacket newDatagramPacket(ByteBuf byteBuf, InetSocketAddress inetSocketAddress) throws UnknownHostException {
            InetSocketAddress inetSocketAddressNewAddress = NativeDatagramPacketArray.newAddress(this.senderAddr, this.senderAddrLen, this.senderPort, this.senderScopeId, NativeDatagramPacketArray.this.ipv4Bytes);
            int i10 = this.recipientAddrLen;
            if (i10 != 0) {
                inetSocketAddress = NativeDatagramPacketArray.newAddress(this.recipientAddr, i10, this.recipientPort, this.recipientScopeId, NativeDatagramPacketArray.this.ipv4Bytes);
            }
            ByteBuf byteBufRetainedSlice = byteBuf.retainedSlice(byteBuf.readerIndex(), this.count);
            int i11 = this.segmentSize;
            return i11 > 0 ? new SegmentedDatagramPacket(byteBufRetainedSlice, i11, inetSocketAddress, inetSocketAddressNewAddress) : new DatagramPacket(byteBufRetainedSlice, inetSocketAddress, inetSocketAddressNewAddress);
        }
    }

    NativeDatagramPacketArray() {
        int i10 = 0;
        while (true) {
            NativeDatagramPacket[] nativeDatagramPacketArr = this.packets;
            if (i10 >= nativeDatagramPacketArr.length) {
                return;
            }
            nativeDatagramPacketArr[i10] = new NativeDatagramPacket();
            i10++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean add0(ByteBuf byteBuf, int i10, int i11, int i12, InetSocketAddress inetSocketAddress) {
        if (this.count == this.packets.length) {
            return false;
        }
        if (i11 == 0) {
            return true;
        }
        int iCount = this.iovArray.count();
        if (iCount == Limits.IOV_MAX || !this.iovArray.add(byteBuf, i10, i11)) {
            return false;
        }
        this.packets[this.count].init(this.iovArray.memoryAddress(iCount), this.iovArray.count() - iCount, i12, inetSocketAddress);
        this.count++;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static InetSocketAddress newAddress(byte[] bArr, int i10, int i11, int i12, byte[] bArr2) throws UnknownHostException {
        InetAddress byAddress;
        if (i10 == bArr2.length) {
            System.arraycopy(bArr, 0, bArr2, 0, i10);
            byAddress = InetAddress.getByAddress(bArr2);
        } else {
            byAddress = Inet6Address.getByAddress((String) null, bArr, i12);
        }
        return new InetSocketAddress(byAddress, i11);
    }

    void add(ChannelOutboundBuffer channelOutboundBuffer, boolean z10, int i10) throws Exception {
        this.processor.connected = z10;
        this.processor.maxMessagesPerWrite = i10;
        channelOutboundBuffer.forEachFlushedMessage(this.processor);
    }

    boolean addWritable(ByteBuf byteBuf, int i10, int i11) {
        return add0(byteBuf, i10, i11, 0, null);
    }

    void clear() {
        this.count = 0;
        this.iovArray.clear();
    }

    int count() {
        return this.count;
    }

    NativeDatagramPacket[] packets() {
        return this.packets;
    }

    void release() {
        this.iovArray.release();
    }
}
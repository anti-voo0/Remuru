package com.hivemq.client.internal.shaded.io.netty.handler.codec.compression;

import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf;
import com.hivemq.client.internal.shaded.io.netty.buffer.Unpooled;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelFuture;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelFutureListener;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandlerContext;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelPromise;
import com.hivemq.client.internal.shaded.io.netty.util.concurrent.EventExecutor;
import com.hivemq.client.internal.shaded.io.netty.util.concurrent.GenericFutureListener;
import com.hivemq.client.internal.shaded.io.netty.util.concurrent.PromiseNotifier;
import com.hivemq.client.internal.shaded.io.netty.util.concurrent.ScheduledFuture;
import com.hivemq.client.internal.shaded.io.netty.util.internal.EmptyArrays;
import com.hivemq.client.internal.shaded.io.netty.util.internal.ObjectUtil;
import com.jcraft.jzlib.Deflater;
import com.jcraft.jzlib.JZlib;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class JZlibEncoder extends ZlibEncoder {
    private static final int THREAD_POOL_DELAY_SECONDS = 10;
    private volatile ChannelHandlerContext ctx;
    private volatile boolean finished;
    private final int wrapperOverhead;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Deflater f91425z;

    public JZlibEncoder() {
        this(6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ChannelHandlerContext ctx() {
        ChannelHandlerContext channelHandlerContext = this.ctx;
        if (channelHandlerContext != null) {
            return channelHandlerContext;
        }
        throw new IllegalStateException("not added to a pipeline");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ChannelFuture finishEncode(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) {
        if (this.finished) {
            channelPromise.setSuccess();
            return channelPromise;
        }
        this.finished = true;
        try {
            this.f91425z.next_in = EmptyArrays.EMPTY_BYTES;
            this.f91425z.next_in_index = 0;
            this.f91425z.avail_in = 0;
            byte[] bArr = new byte[32];
            this.f91425z.next_out = bArr;
            this.f91425z.next_out_index = 0;
            this.f91425z.avail_out = 32;
            int iDeflate = this.f91425z.deflate(4);
            if (iDeflate != 0 && iDeflate != 1) {
                channelPromise.setFailure((Throwable) ZlibUtil.deflaterException(this.f91425z, "compression failure", iDeflate));
                return channelPromise;
            }
            ByteBuf byteBufWrappedBuffer = this.f91425z.next_out_index != 0 ? Unpooled.wrappedBuffer(bArr, 0, this.f91425z.next_out_index) : Unpooled.EMPTY_BUFFER;
            this.f91425z.deflateEnd();
            this.f91425z.next_in = null;
            this.f91425z.next_out = null;
            return channelHandlerContext.writeAndFlush(byteBufWrappedBuffer, channelPromise);
        } finally {
            this.f91425z.deflateEnd();
            this.f91425z.next_in = null;
            this.f91425z.next_out = null;
        }
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.compression.ZlibEncoder
    public ChannelFuture close() {
        return close(ctx().channel().newPromise());
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandlerAdapter, com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandler
    public void handlerAdded(ChannelHandlerContext channelHandlerContext) throws Exception {
        this.ctx = channelHandlerContext;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.compression.ZlibEncoder
    public boolean isClosed() {
        return this.finished;
    }

    public JZlibEncoder(int i10) {
        this(ZlibWrapper.ZLIB, i10);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.compression.ZlibEncoder
    public ChannelFuture close(final ChannelPromise channelPromise) {
        ChannelHandlerContext channelHandlerContextCtx = ctx();
        EventExecutor eventExecutorExecutor = channelHandlerContextCtx.executor();
        if (eventExecutorExecutor.inEventLoop()) {
            return finishEncode(channelHandlerContextCtx, channelPromise);
        }
        final ChannelPromise channelPromiseNewPromise = channelHandlerContextCtx.newPromise();
        eventExecutorExecutor.execute(new Runnable() { // from class: com.hivemq.client.internal.shaded.io.netty.handler.codec.compression.JZlibEncoder.1
            @Override // java.lang.Runnable
            public void run() {
                JZlibEncoder jZlibEncoder = JZlibEncoder.this;
                PromiseNotifier.cascade(jZlibEncoder.finishEncode(jZlibEncoder.ctx(), channelPromiseNewPromise), channelPromise);
            }
        });
        return channelPromiseNewPromise;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.MessageToByteEncoder
    public void encode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, ByteBuf byteBuf2) throws Exception {
        if (this.finished) {
            byteBuf2.writeBytes(byteBuf);
            return;
        }
        int i10 = byteBuf.readableBytes();
        if (i10 == 0) {
            return;
        }
        try {
            boolean zHasArray = byteBuf.hasArray();
            this.f91425z.avail_in = i10;
            if (zHasArray) {
                this.f91425z.next_in = byteBuf.array();
                this.f91425z.next_in_index = byteBuf.arrayOffset() + byteBuf.readerIndex();
            } else {
                byte[] bArr = new byte[i10];
                byteBuf.getBytes(byteBuf.readerIndex(), bArr);
                this.f91425z.next_in = bArr;
                this.f91425z.next_in_index = 0;
            }
            int i11 = this.f91425z.next_in_index;
            int iCeil = ((int) Math.ceil(((double) i10) * 1.001d)) + 12 + this.wrapperOverhead;
            byteBuf2.ensureWritable(iCeil);
            this.f91425z.avail_out = iCeil;
            this.f91425z.next_out = byteBuf2.array();
            this.f91425z.next_out_index = byteBuf2.arrayOffset() + byteBuf2.writerIndex();
            int i12 = this.f91425z.next_out_index;
            try {
                int iDeflate = this.f91425z.deflate(2);
                if (iDeflate != 0) {
                    ZlibUtil.fail(this.f91425z, "compression failure", iDeflate);
                }
                int i13 = this.f91425z.next_out_index - i12;
                if (i13 > 0) {
                    byteBuf2.writerIndex(byteBuf2.writerIndex() + i13);
                }
                this.f91425z.next_in = null;
                this.f91425z.next_out = null;
            } finally {
                byteBuf.skipBytes(this.f91425z.next_in_index - i11);
            }
        } catch (Throwable th) {
            this.f91425z.next_in = null;
            this.f91425z.next_out = null;
            throw th;
        }
    }

    public JZlibEncoder(ZlibWrapper zlibWrapper) {
        this(zlibWrapper, 6);
    }

    public JZlibEncoder(ZlibWrapper zlibWrapper, int i10) {
        this(zlibWrapper, i10, 15, 8);
    }

    public JZlibEncoder(ZlibWrapper zlibWrapper, int i10, int i11, int i12) {
        Deflater deflater = new Deflater();
        this.f91425z = deflater;
        ObjectUtil.checkInRange(i10, 0, 9, "compressionLevel");
        ObjectUtil.checkInRange(i11, 9, 15, "windowBits");
        ObjectUtil.checkInRange(i12, 1, 9, "memLevel");
        ObjectUtil.checkNotNull(zlibWrapper, "wrapper");
        ZlibWrapper zlibWrapper2 = ZlibWrapper.ZLIB_OR_NONE;
        if (zlibWrapper != zlibWrapper2) {
            int iInit = deflater.init(i10, i11, i12, ZlibUtil.convertWrapperType(zlibWrapper));
            if (iInit != 0) {
                ZlibUtil.fail(deflater, "initialization failure", iInit);
            }
            this.wrapperOverhead = ZlibUtil.wrapperOverhead(zlibWrapper);
            return;
        }
        throw new IllegalArgumentException("wrapper '" + zlibWrapper2 + "' is not allowed for compression.");
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelOutboundHandlerAdapter, com.hivemq.client.internal.shaded.io.netty.channel.ChannelOutboundHandler
    public void close(final ChannelHandlerContext channelHandlerContext, final ChannelPromise channelPromise) {
        ChannelFuture channelFutureFinishEncode = finishEncode(channelHandlerContext, channelHandlerContext.newPromise());
        if (!channelFutureFinishEncode.isDone()) {
            final ScheduledFuture<?> scheduledFutureSchedule = channelHandlerContext.executor().schedule(new Runnable() { // from class: com.hivemq.client.internal.shaded.io.netty.handler.codec.compression.JZlibEncoder.2
                @Override // java.lang.Runnable
                public void run() {
                    if (channelPromise.isDone()) {
                        return;
                    }
                    channelHandlerContext.close(channelPromise);
                }
            }, 10L, TimeUnit.SECONDS);
            channelFutureFinishEncode.addListener((GenericFutureListener) new ChannelFutureListener() { // from class: com.hivemq.client.internal.shaded.io.netty.handler.codec.compression.JZlibEncoder.3
                @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.GenericFutureListener
                public void operationComplete(ChannelFuture channelFuture) {
                    scheduledFutureSchedule.cancel(true);
                    if (channelPromise.isDone()) {
                        return;
                    }
                    channelHandlerContext.close(channelPromise);
                }
            });
        } else {
            channelHandlerContext.close(channelPromise);
        }
    }

    public JZlibEncoder(byte[] bArr) {
        this(6, bArr);
    }

    public JZlibEncoder(int i10, byte[] bArr) {
        this(i10, 15, 8, bArr);
    }

    public JZlibEncoder(int i10, int i11, int i12, byte[] bArr) {
        Deflater deflater = new Deflater();
        this.f91425z = deflater;
        ObjectUtil.checkInRange(i10, 0, 9, "compressionLevel");
        ObjectUtil.checkInRange(i11, 9, 15, "windowBits");
        ObjectUtil.checkInRange(i12, 1, 9, "memLevel");
        ObjectUtil.checkNotNull(bArr, "dictionary");
        int iDeflateInit = deflater.deflateInit(i10, i11, i12, JZlib.W_ZLIB);
        if (iDeflateInit != 0) {
            ZlibUtil.fail(deflater, "initialization failure", iDeflateInit);
        } else {
            int iDeflateSetDictionary = deflater.deflateSetDictionary(bArr, bArr.length);
            if (iDeflateSetDictionary != 0) {
                ZlibUtil.fail(deflater, "failed to set the dictionary", iDeflateSetDictionary);
            }
        }
        this.wrapperOverhead = ZlibUtil.wrapperOverhead(ZlibWrapper.ZLIB);
    }
}
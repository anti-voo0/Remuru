package com.hivemq.client.internal.shaded.io.netty.channel.epoll;

import android.support.v4.media.session.PlaybackStateCompat;
import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf;
import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufAllocator;
import com.hivemq.client.internal.shaded.io.netty.channel.AbstractChannel;
import com.hivemq.client.internal.shaded.io.netty.channel.Channel;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelFuture;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelFutureListener;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelMetadata;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelOutboundBuffer;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelPipeline;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelPromise;
import com.hivemq.client.internal.shaded.io.netty.channel.DefaultFileRegion;
import com.hivemq.client.internal.shaded.io.netty.channel.EventLoop;
import com.hivemq.client.internal.shaded.io.netty.channel.FileRegion;
import com.hivemq.client.internal.shaded.io.netty.channel.RecvByteBufAllocator;
import com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollChannel;
import com.hivemq.client.internal.shaded.io.netty.channel.socket.DuplexChannel;
import com.hivemq.client.internal.shaded.io.netty.channel.unix.FileDescriptor;
import com.hivemq.client.internal.shaded.io.netty.channel.unix.IovArray;
import com.hivemq.client.internal.shaded.io.netty.channel.unix.SocketWritableByteChannel;
import com.hivemq.client.internal.shaded.io.netty.channel.unix.UnixChannelUtil;
import com.hivemq.client.internal.shaded.io.netty.util.concurrent.GenericFutureListener;
import com.hivemq.client.internal.shaded.io.netty.util.internal.ObjectUtil;
import com.hivemq.client.internal.shaded.io.netty.util.internal.PlatformDependent;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import com.hivemq.client.internal.shaded.io.netty.util.internal.logging.InternalLogger;
import com.hivemq.client.internal.shaded.io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.IOException;
import java.net.SocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.WritableByteChannel;
import java.util.Queue;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractEpollStreamChannel extends AbstractEpollChannel implements DuplexChannel {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private WritableByteChannel byteChannel;
    private final Runnable flushTask;
    private FileDescriptor pipeIn;
    private FileDescriptor pipeOut;
    private volatile Queue<SpliceInTask> spliceQueue;
    private static final ChannelMetadata METADATA = new ChannelMetadata(false, 16);
    private static final String EXPECTED_TYPES = " (expected: " + StringUtil.simpleClassName((Class<?>) ByteBuf.class) + ", " + StringUtil.simpleClassName((Class<?>) DefaultFileRegion.class) + ')';
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) AbstractEpollStreamChannel.class);

    private final class EpollSocketWritableByteChannel extends SocketWritableByteChannel {
        static final /* synthetic */ boolean $assertionsDisabled = false;

        EpollSocketWritableByteChannel() {
            super(AbstractEpollStreamChannel.this.socket);
        }

        @Override // com.hivemq.client.internal.shaded.io.netty.channel.unix.SocketWritableByteChannel
        protected ByteBufAllocator alloc() {
            return AbstractEpollStreamChannel.this.alloc();
        }

        @Override // com.hivemq.client.internal.shaded.io.netty.channel.unix.SocketWritableByteChannel
        protected int write(ByteBuffer byteBuffer, int i10, int i11) throws IOException {
            return AbstractEpollStreamChannel.this.socket.send(byteBuffer, i10, i11);
        }
    }

    class EpollStreamUnsafe extends AbstractEpollChannel.AbstractEpollUnsafe {
        EpollStreamUnsafe() {
            super();
        }

        private void handleReadException(ChannelPipeline channelPipeline, ByteBuf byteBuf, Throwable th, boolean z10, EpollRecvByteAllocatorHandle epollRecvByteAllocatorHandle) {
            if (byteBuf != null) {
                if (byteBuf.isReadable()) {
                    this.readPending = false;
                    channelPipeline.fireChannelRead((Object) byteBuf);
                } else {
                    byteBuf.release();
                }
            }
            epollRecvByteAllocatorHandle.readComplete();
            channelPipeline.fireChannelReadComplete();
            channelPipeline.fireExceptionCaught(th);
            if (z10 || (th instanceof OutOfMemoryError) || (th instanceof IOException)) {
                shutdownInput(false);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x004f A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:9:0x0037, B:25:0x006c, B:29:0x0082, B:41:0x00a3, B:44:0x00ac, B:15:0x0047, B:17:0x004f, B:19:0x0059, B:21:0x005e, B:23:0x0066), top: B:72:0x0037 }] */
        /* JADX WARN: Removed duplicated region for block: B:40:0x009b A[Catch: all -> 0x0094, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0094, blocks: (B:26:0x0070, B:28:0x007f, B:40:0x009b), top: B:74:0x0070 }] */
        /* JADX WARN: Removed duplicated region for block: B:49:0x00bb A[Catch: all -> 0x008f, TRY_LEAVE, TryCatch #3 {all -> 0x008f, blocks: (B:34:0x008c, B:47:0x00b3, B:49:0x00bb), top: B:78:0x008c }] */
        /* JADX WARN: Removed duplicated region for block: B:51:0x00c0  */
        /* JADX WARN: Removed duplicated region for block: B:53:0x00c4  */
        /* JADX WARN: Removed duplicated region for block: B:60:0x00d7  */
        /* JADX WARN: Removed duplicated region for block: B:61:0x00db  */
        /* JADX WARN: Removed duplicated region for block: B:83:0x007f A[SYNTHETIC] */
        @Override // com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollChannel.AbstractEpollUnsafe
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        void epollInReady() {
            Throwable th;
            Queue queue;
            ByteBuf byteBufAllocate;
            ByteBuf byteBuf;
            EpollStreamUnsafe epollStreamUnsafe;
            boolean z10;
            SpliceInTask spliceInTask;
            EpollChannelConfig epollChannelConfigConfig = AbstractEpollStreamChannel.this.config();
            if (AbstractEpollStreamChannel.this.shouldBreakEpollInReady(epollChannelConfigConfig)) {
                clearEpollIn0();
                return;
            }
            EpollRecvByteAllocatorHandle epollRecvByteAllocatorHandleRecvBufAllocHandle = recvBufAllocHandle();
            epollRecvByteAllocatorHandleRecvBufAllocHandle.edgeTriggered(AbstractEpollStreamChannel.this.isFlagSet(Native.EPOLLET));
            ChannelPipeline channelPipelinePipeline = AbstractEpollStreamChannel.this.pipeline();
            ByteBufAllocator allocator = epollChannelConfigConfig.getAllocator();
            epollRecvByteAllocatorHandleRecvBufAllocHandle.reset(epollChannelConfigConfig);
            epollInBefore();
            Queue queue2 = null;
            do {
                boolean z11 = false;
                if (queue2 == null) {
                    try {
                        queue2 = AbstractEpollStreamChannel.this.spliceQueue;
                    } catch (Throwable th2) {
                        th = th2;
                        queue = queue2;
                        byteBuf = null;
                        epollStreamUnsafe = this;
                        try {
                            epollStreamUnsafe.handleReadException(channelPipelinePipeline, byteBuf, th, z11, epollRecvByteAllocatorHandleRecvBufAllocHandle);
                            if (queue == null) {
                                epollInFinally(epollChannelConfigConfig);
                                return;
                            } else {
                                if (epollChannelConfigConfig.isAutoRead()) {
                                    return;
                                }
                                AbstractEpollStreamChannel.this.clearEpollIn();
                                return;
                            }
                        } catch (Throwable th3) {
                            if (queue == null) {
                                epollInFinally(epollChannelConfigConfig);
                            } else if (!epollChannelConfigConfig.isAutoRead()) {
                                AbstractEpollStreamChannel.this.clearEpollIn();
                            }
                            throw th3;
                        }
                    }
                    try {
                        if (queue2 != null) {
                            spliceInTask = (SpliceInTask) queue2.peek();
                            if (spliceInTask == null) {
                                boolean zSpliceIn = spliceInTask.spliceIn(epollRecvByteAllocatorHandleRecvBufAllocHandle);
                                if (epollRecvByteAllocatorHandleRecvBufAllocHandle.isReceivedRdHup()) {
                                    shutdownInput(true);
                                }
                                if (!zSpliceIn) {
                                    break;
                                } else if (AbstractEpollStreamChannel.this.isActive()) {
                                    queue2.remove();
                                }
                            }
                        }
                        epollRecvByteAllocatorHandleRecvBufAllocHandle.lastBytesRead(AbstractEpollStreamChannel.this.doReadBytes(byteBufAllocate));
                        if (epollRecvByteAllocatorHandleRecvBufAllocHandle.lastBytesRead() > 0) {
                            byteBufAllocate.release();
                            z10 = epollRecvByteAllocatorHandleRecvBufAllocHandle.lastBytesRead() < 0;
                            if (z10) {
                                try {
                                    this.readPending = false;
                                } catch (Throwable th4) {
                                    queue = queue2;
                                    z11 = z10;
                                    th = th4;
                                    byteBuf = null;
                                    epollStreamUnsafe = this;
                                    epollStreamUnsafe.handleReadException(channelPipelinePipeline, byteBuf, th, z11, epollRecvByteAllocatorHandleRecvBufAllocHandle);
                                    if (queue == null) {
                                    }
                                }
                            }
                        } else {
                            epollRecvByteAllocatorHandleRecvBufAllocHandle.incMessagesRead(1);
                            this.readPending = false;
                            channelPipelinePipeline.fireChannelRead((Object) byteBufAllocate);
                            if (AbstractEpollStreamChannel.this.shouldBreakEpollInReady(epollChannelConfigConfig)) {
                                break;
                            }
                        }
                    } catch (Throwable th5) {
                        queue = queue2;
                        byteBuf = byteBufAllocate;
                        epollStreamUnsafe = this;
                        th = th5;
                        epollStreamUnsafe.handleReadException(channelPipelinePipeline, byteBuf, th, z11, epollRecvByteAllocatorHandleRecvBufAllocHandle);
                        if (queue == null) {
                        }
                    }
                    byteBufAllocate = epollRecvByteAllocatorHandleRecvBufAllocHandle.allocate(allocator);
                } else {
                    spliceInTask = (SpliceInTask) queue2.peek();
                    if (spliceInTask == null) {
                        byteBufAllocate = epollRecvByteAllocatorHandleRecvBufAllocHandle.allocate(allocator);
                        epollRecvByteAllocatorHandleRecvBufAllocHandle.lastBytesRead(AbstractEpollStreamChannel.this.doReadBytes(byteBufAllocate));
                        if (epollRecvByteAllocatorHandleRecvBufAllocHandle.lastBytesRead() > 0) {
                        }
                    }
                }
                epollRecvByteAllocatorHandleRecvBufAllocHandle.readComplete();
                channelPipelinePipeline.fireChannelReadComplete();
                if (z10) {
                    shutdownInput(false);
                }
                if (queue2 != null) {
                    epollInFinally(epollChannelConfigConfig);
                    return;
                } else {
                    if (epollChannelConfigConfig.isAutoRead()) {
                        return;
                    }
                    AbstractEpollStreamChannel.this.clearEpollIn();
                    return;
                }
            } while (epollRecvByteAllocatorHandleRecvBufAllocHandle.continueReading());
            z10 = false;
            epollRecvByteAllocatorHandleRecvBufAllocHandle.readComplete();
            channelPipelinePipeline.fireChannelReadComplete();
            if (z10) {
            }
            if (queue2 != null) {
            }
        }

        @Override // com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollChannel.AbstractEpollUnsafe
        EpollRecvByteAllocatorHandle newEpollHandle(RecvByteBufAllocator.ExtendedHandle extendedHandle) {
            return new EpollRecvByteAllocatorStreamingHandle(extendedHandle);
        }

        @Override // com.hivemq.client.internal.shaded.io.netty.channel.AbstractChannel.AbstractUnsafe
        protected Executor prepareToClose() {
            return super.prepareToClose();
        }
    }

    private final class SpliceFdTask extends SpliceInTask {
        static final /* synthetic */ boolean $assertionsDisabled = false;

        /* JADX INFO: renamed from: fd, reason: collision with root package name */
        private final FileDescriptor f91419fd;
        private int offset;
        private final ChannelPromise promise;

        SpliceFdTask(FileDescriptor fileDescriptor, int i10, int i11, ChannelPromise channelPromise) {
            super(i11, channelPromise);
            this.f91419fd = fileDescriptor;
            this.promise = channelPromise;
            this.offset = i10;
        }

        @Override // com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollStreamChannel.SpliceInTask
        public boolean spliceIn(RecvByteBufAllocator.Handle handle) {
            if (this.len == 0) {
                this.promise.setSuccess();
                return true;
            }
            try {
                FileDescriptor[] fileDescriptorArrPipe = FileDescriptor.pipe();
                FileDescriptor fileDescriptor = fileDescriptorArrPipe[0];
                FileDescriptor fileDescriptor2 = fileDescriptorArrPipe[1];
                try {
                    int iSpliceIn = spliceIn(fileDescriptor2, handle);
                    if (iSpliceIn > 0) {
                        int i10 = this.len;
                        if (i10 != Integer.MAX_VALUE) {
                            this.len = i10 - iSpliceIn;
                        }
                        do {
                            int iSplice = Native.splice(fileDescriptor.intValue(), -1L, this.f91419fd.intValue(), this.offset, iSpliceIn);
                            this.offset += iSplice;
                            iSpliceIn -= iSplice;
                        } while (iSpliceIn > 0);
                        if (this.len == 0) {
                            this.promise.setSuccess();
                            AbstractEpollStreamChannel.safeClosePipe(fileDescriptor);
                            AbstractEpollStreamChannel.safeClosePipe(fileDescriptor2);
                            return true;
                        }
                    }
                    AbstractEpollStreamChannel.safeClosePipe(fileDescriptor);
                    AbstractEpollStreamChannel.safeClosePipe(fileDescriptor2);
                    return false;
                } catch (Throwable th) {
                    AbstractEpollStreamChannel.safeClosePipe(fileDescriptor);
                    AbstractEpollStreamChannel.safeClosePipe(fileDescriptor2);
                    throw th;
                }
            } catch (Throwable th2) {
                this.promise.setFailure(th2);
                return true;
            }
        }
    }

    private final class SpliceInChannelTask extends SpliceInTask implements ChannelFutureListener {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final AbstractEpollStreamChannel ch;

        SpliceInChannelTask(AbstractEpollStreamChannel abstractEpollStreamChannel, int i10, ChannelPromise channelPromise) {
            super(i10, channelPromise);
            this.ch = abstractEpollStreamChannel;
        }

        @Override // com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollStreamChannel.SpliceInTask
        public boolean spliceIn(RecvByteBufAllocator.Handle handle) {
            if (this.len == 0) {
                this.promise.setSuccess();
                return true;
            }
            try {
                FileDescriptor fileDescriptor = this.ch.pipeOut;
                if (fileDescriptor == null) {
                    FileDescriptor[] fileDescriptorArrPipe = FileDescriptor.pipe();
                    this.ch.pipeIn = fileDescriptorArrPipe[0];
                    fileDescriptor = this.ch.pipeOut = fileDescriptorArrPipe[1];
                }
                int iSpliceIn = spliceIn(fileDescriptor, handle);
                if (iSpliceIn > 0) {
                    int i10 = this.len;
                    if (i10 != Integer.MAX_VALUE) {
                        this.len = i10 - iSpliceIn;
                    }
                    ChannelPromise channelPromiseAddListener = this.len == 0 ? this.promise : this.ch.newPromise().addListener((GenericFutureListener) this);
                    boolean zIsAutoRead = AbstractEpollStreamChannel.this.config().isAutoRead();
                    this.ch.unsafe().write(AbstractEpollStreamChannel.this.new SpliceOutTask(this.ch, iSpliceIn, zIsAutoRead), channelPromiseAddListener);
                    this.ch.unsafe().flush();
                    if (zIsAutoRead && !channelPromiseAddListener.isDone()) {
                        AbstractEpollStreamChannel.this.config().setAutoRead(false);
                    }
                }
                return this.len == 0;
            } catch (Throwable th) {
                this.promise.setFailure(th);
                return true;
            }
        }

        @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.GenericFutureListener
        public void operationComplete(ChannelFuture channelFuture) throws Exception {
            if (channelFuture.isSuccess()) {
                return;
            }
            this.promise.setFailure(channelFuture.cause());
        }
    }

    protected abstract class SpliceInTask {
        int len;
        final ChannelPromise promise;

        protected SpliceInTask(int i10, ChannelPromise channelPromise) {
            this.promise = channelPromise;
            this.len = i10;
        }

        protected final int spliceIn(FileDescriptor fileDescriptor, RecvByteBufAllocator.Handle handle) throws IOException {
            int iMin = Math.min(handle.guess(), this.len);
            int i10 = 0;
            while (true) {
                int iSplice = Native.splice(AbstractEpollStreamChannel.this.socket.intValue(), -1L, fileDescriptor.intValue(), -1L, iMin);
                handle.lastBytesRead(iSplice);
                if (iSplice == 0) {
                    return i10;
                }
                i10 += iSplice;
                iMin -= iSplice;
            }
        }

        abstract boolean spliceIn(RecvByteBufAllocator.Handle handle);
    }

    private final class SpliceOutTask {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final boolean autoRead;
        private final AbstractEpollStreamChannel ch;
        private int len;

        SpliceOutTask(AbstractEpollStreamChannel abstractEpollStreamChannel, int i10, boolean z10) {
            this.ch = abstractEpollStreamChannel;
            this.len = i10;
            this.autoRead = z10;
        }

        public boolean spliceOut() throws Exception {
            try {
                int iSplice = this.len - Native.splice(this.ch.pipeIn.intValue(), -1L, this.ch.socket.intValue(), -1L, this.len);
                this.len = iSplice;
                if (iSplice != 0) {
                    return false;
                }
                if (this.autoRead) {
                    AbstractEpollStreamChannel.this.config().setAutoRead(true);
                }
                return true;
            } catch (IOException e10) {
                if (this.autoRead) {
                    AbstractEpollStreamChannel.this.config().setAutoRead(true);
                }
                throw e10;
            }
        }
    }

    protected AbstractEpollStreamChannel(Channel channel, int i10) {
        this(channel, new LinuxSocket(i10));
    }

    private void addToSpliceQueue(SpliceInTask spliceInTask) {
        Queue<SpliceInTask> queueNewMpscQueue = this.spliceQueue;
        if (queueNewMpscQueue == null) {
            synchronized (this) {
                try {
                    queueNewMpscQueue = this.spliceQueue;
                    if (queueNewMpscQueue == null) {
                        queueNewMpscQueue = PlatformDependent.newMpscQueue();
                        this.spliceQueue = queueNewMpscQueue;
                    }
                } finally {
                }
            }
        }
        queueNewMpscQueue.add(spliceInTask);
    }

    private void adjustMaxBytesPerGatheringWrite(long j10, long j11, long j12) {
        if (j10 == j11) {
            long j13 = j10 << 1;
            if (j13 > j12) {
                config().setMaxBytesPerGatheringWrite(j13);
                return;
            }
            return;
        }
        if (j10 > PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            long j14 = j10 >>> 1;
            if (j11 < j14) {
                config().setMaxBytesPerGatheringWrite(j14);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSpliceQueue() {
        Queue<SpliceInTask> queue = this.spliceQueue;
        if (queue == null) {
            return;
        }
        ClosedChannelException closedChannelException = null;
        while (true) {
            SpliceInTask spliceInTaskPoll = queue.poll();
            if (spliceInTaskPoll == null) {
                return;
            }
            if (closedChannelException == null) {
                closedChannelException = new ClosedChannelException();
            }
            spliceInTaskPoll.promise.tryFailure(closedChannelException);
        }
    }

    private int doWriteMultiple(ChannelOutboundBuffer channelOutboundBuffer) throws Exception {
        long maxBytesPerGatheringWrite = config().getMaxBytesPerGatheringWrite();
        IovArray iovArrayCleanIovArray = ((EpollEventLoop) eventLoop()).cleanIovArray();
        iovArrayCleanIovArray.maxBytes(maxBytesPerGatheringWrite);
        channelOutboundBuffer.forEachFlushedMessage(iovArrayCleanIovArray);
        if (iovArrayCleanIovArray.count() >= 1) {
            return writeBytesMultiple(channelOutboundBuffer, iovArrayCleanIovArray);
        }
        channelOutboundBuffer.removeBytes(0L);
        return 0;
    }

    private void failSpliceIfClosed(ChannelPromise channelPromise) {
        if (isOpen() || !channelPromise.tryFailure(new ClosedChannelException())) {
            return;
        }
        eventLoop().execute(new Runnable() { // from class: com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollStreamChannel.2
            @Override // java.lang.Runnable
            public void run() {
                AbstractEpollStreamChannel.this.clearSpliceQueue();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void safeClosePipe(FileDescriptor fileDescriptor) {
        if (fileDescriptor != null) {
            try {
                fileDescriptor.close();
            } catch (IOException e10) {
                logger.warn("Error while closing a pipe", (Throwable) e10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void shutdownDone(ChannelFuture channelFuture, ChannelFuture channelFuture2, ChannelPromise channelPromise) {
        Throwable thCause = channelFuture.cause();
        Throwable thCause2 = channelFuture2.cause();
        if (thCause != null) {
            if (thCause2 != null) {
                logger.debug("Exception suppressed because a previous exception occurred.", thCause2);
            }
            channelPromise.setFailure(thCause);
        } else if (thCause2 != null) {
            channelPromise.setFailure(thCause2);
        } else {
            channelPromise.setSuccess();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void shutdownInput0(ChannelPromise channelPromise) {
        try {
            this.socket.shutdown(true, false);
            channelPromise.setSuccess();
        } catch (Throwable th) {
            channelPromise.setFailure(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void shutdownOutputDone(final ChannelFuture channelFuture, final ChannelPromise channelPromise) {
        ChannelFuture channelFutureShutdownInput = shutdownInput();
        if (channelFutureShutdownInput.isDone()) {
            shutdownDone(channelFuture, channelFutureShutdownInput, channelPromise);
        } else {
            channelFutureShutdownInput.addListener((GenericFutureListener) new ChannelFutureListener() { // from class: com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollStreamChannel.7
                @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.GenericFutureListener
                public void operationComplete(ChannelFuture channelFuture2) throws Exception {
                    AbstractEpollStreamChannel.shutdownDone(channelFuture, channelFuture2, channelPromise);
                }
            });
        }
    }

    private int writeBytes(ChannelOutboundBuffer channelOutboundBuffer, ByteBuf byteBuf) throws Exception {
        int i10 = byteBuf.readableBytes();
        if (i10 == 0) {
            channelOutboundBuffer.remove();
            return 0;
        }
        if (byteBuf.hasMemoryAddress() || byteBuf.nioBufferCount() == 1) {
            return doWriteBytes(channelOutboundBuffer, byteBuf);
        }
        ByteBuffer[] byteBufferArrNioBuffers = byteBuf.nioBuffers();
        return writeBytesMultiple(channelOutboundBuffer, byteBufferArrNioBuffers, byteBufferArrNioBuffers.length, i10, config().getMaxBytesPerGatheringWrite());
    }

    private int writeBytesMultiple(ChannelOutboundBuffer channelOutboundBuffer, IovArray iovArray) throws IOException {
        long size = iovArray.size();
        long jWritevAddresses = this.socket.writevAddresses(iovArray.memoryAddress(0), iovArray.count());
        if (jWritevAddresses <= 0) {
            return Integer.MAX_VALUE;
        }
        adjustMaxBytesPerGatheringWrite(size, jWritevAddresses, iovArray.maxBytes());
        channelOutboundBuffer.removeBytes(jWritevAddresses);
        return 1;
    }

    private int writeDefaultFileRegion(ChannelOutboundBuffer channelOutboundBuffer, DefaultFileRegion defaultFileRegion) throws Exception {
        long jTransferred = defaultFileRegion.transferred();
        long jCount = defaultFileRegion.count();
        if (jTransferred >= jCount) {
            channelOutboundBuffer.remove();
            return 0;
        }
        long jSendFile = this.socket.sendFile(defaultFileRegion, defaultFileRegion.position(), jTransferred, jCount - jTransferred);
        if (jSendFile <= 0) {
            if (jSendFile != 0) {
                return Integer.MAX_VALUE;
            }
            validateFileRegion(defaultFileRegion, jTransferred);
            return Integer.MAX_VALUE;
        }
        channelOutboundBuffer.progress(jSendFile);
        if (defaultFileRegion.transferred() < jCount) {
            return 1;
        }
        channelOutboundBuffer.remove();
        return 1;
    }

    private int writeFileRegion(ChannelOutboundBuffer channelOutboundBuffer, FileRegion fileRegion) throws Exception {
        if (fileRegion.transferred() >= fileRegion.count()) {
            channelOutboundBuffer.remove();
            return 0;
        }
        if (this.byteChannel == null) {
            this.byteChannel = new EpollSocketWritableByteChannel();
        }
        long jTransferTo = fileRegion.transferTo(this.byteChannel, fileRegion.transferred());
        if (jTransferTo <= 0) {
            return Integer.MAX_VALUE;
        }
        channelOutboundBuffer.progress(jTransferTo);
        if (fileRegion.transferred() < fileRegion.count()) {
            return 1;
        }
        channelOutboundBuffer.remove();
        return 1;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollChannel, com.hivemq.client.internal.shaded.io.netty.channel.AbstractChannel
    protected void doClose() throws Exception {
        try {
            super.doClose();
        } finally {
            safeClosePipe(this.pipeIn);
            safeClosePipe(this.pipeOut);
            clearSpliceQueue();
        }
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.AbstractChannel
    protected final void doShutdownOutput() throws Exception {
        this.socket.shutdown(false, true);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.AbstractChannel
    protected void doWrite(ChannelOutboundBuffer channelOutboundBuffer) throws Exception {
        int iDoWriteSingle;
        int writeSpinCount = config().getWriteSpinCount();
        do {
            int size = channelOutboundBuffer.size();
            if (size > 1 && (channelOutboundBuffer.current() instanceof ByteBuf)) {
                iDoWriteSingle = doWriteMultiple(channelOutboundBuffer);
            } else {
                if (size == 0) {
                    clearFlag(Native.EPOLLOUT);
                    return;
                }
                iDoWriteSingle = doWriteSingle(channelOutboundBuffer);
            }
            writeSpinCount -= iDoWriteSingle;
        } while (writeSpinCount > 0);
        if (writeSpinCount != 0) {
            setFlag(Native.EPOLLOUT);
        } else {
            clearFlag(Native.EPOLLOUT);
            eventLoop().execute(this.flushTask);
        }
    }

    protected int doWriteSingle(ChannelOutboundBuffer channelOutboundBuffer) throws Exception {
        Object objCurrent = channelOutboundBuffer.current();
        if (objCurrent instanceof ByteBuf) {
            return writeBytes(channelOutboundBuffer, (ByteBuf) objCurrent);
        }
        if (objCurrent instanceof DefaultFileRegion) {
            return writeDefaultFileRegion(channelOutboundBuffer, (DefaultFileRegion) objCurrent);
        }
        if (objCurrent instanceof FileRegion) {
            return writeFileRegion(channelOutboundBuffer, (FileRegion) objCurrent);
        }
        if (!(objCurrent instanceof SpliceOutTask)) {
            throw new Error();
        }
        if (!((SpliceOutTask) objCurrent).spliceOut()) {
            return Integer.MAX_VALUE;
        }
        channelOutboundBuffer.remove();
        return 1;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.AbstractChannel
    protected Object filterOutboundMessage(Object obj) {
        if (obj instanceof ByteBuf) {
            ByteBuf byteBuf = (ByteBuf) obj;
            return UnixChannelUtil.isBufferCopyNeededForWrite(byteBuf) ? newDirectBuffer(byteBuf) : byteBuf;
        }
        if ((obj instanceof FileRegion) || (obj instanceof SpliceOutTask)) {
            return obj;
        }
        throw new UnsupportedOperationException("unsupported message type: " + StringUtil.simpleClassName(obj) + EXPECTED_TYPES);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollChannel, com.hivemq.client.internal.shaded.io.netty.channel.Channel
    public /* bridge */ /* synthetic */ boolean isActive() {
        return super.isActive();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.socket.DuplexChannel
    public boolean isInputShutdown() {
        return this.socket.isInputShutdown();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollChannel, com.hivemq.client.internal.shaded.io.netty.channel.Channel
    public /* bridge */ /* synthetic */ boolean isOpen() {
        return super.isOpen();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.socket.DuplexChannel
    public boolean isOutputShutdown() {
        return this.socket.isOutputShutdown();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.socket.DuplexChannel
    public boolean isShutdown() {
        return this.socket.isShutdown();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollChannel, com.hivemq.client.internal.shaded.io.netty.channel.Channel
    public ChannelMetadata metadata() {
        return METADATA;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.socket.DuplexChannel
    public ChannelFuture shutdown() {
        return shutdown(newPromise());
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.socket.DuplexChannel
    public ChannelFuture shutdownInput() {
        return shutdownInput(newPromise());
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.socket.DuplexChannel
    public ChannelFuture shutdownOutput() {
        return shutdownOutput(newPromise());
    }

    public final ChannelFuture spliceTo(AbstractEpollStreamChannel abstractEpollStreamChannel, int i10) {
        return spliceTo(abstractEpollStreamChannel, i10, newPromise());
    }

    protected AbstractEpollStreamChannel(int i10) {
        this(new LinuxSocket(i10));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollChannel, com.hivemq.client.internal.shaded.io.netty.channel.AbstractChannel
    public AbstractEpollChannel.AbstractEpollUnsafe newUnsafe() {
        return new EpollStreamUnsafe();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.socket.DuplexChannel
    public ChannelFuture shutdown(final ChannelPromise channelPromise) {
        ChannelFuture channelFutureShutdownOutput = shutdownOutput();
        if (channelFutureShutdownOutput.isDone()) {
            shutdownOutputDone(channelFutureShutdownOutput, channelPromise);
            return channelPromise;
        }
        channelFutureShutdownOutput.addListener((GenericFutureListener) new ChannelFutureListener() { // from class: com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollStreamChannel.6
            @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.GenericFutureListener
            public void operationComplete(ChannelFuture channelFuture) throws Exception {
                AbstractEpollStreamChannel.this.shutdownOutputDone(channelFuture, channelPromise);
            }
        });
        return channelPromise;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.socket.DuplexChannel
    public ChannelFuture shutdownInput(final ChannelPromise channelPromise) {
        Executor executorPrepareToClose = ((EpollStreamUnsafe) unsafe()).prepareToClose();
        if (executorPrepareToClose != null) {
            executorPrepareToClose.execute(new Runnable() { // from class: com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollStreamChannel.4
                @Override // java.lang.Runnable
                public void run() {
                    AbstractEpollStreamChannel.this.shutdownInput0(channelPromise);
                }
            });
            return channelPromise;
        }
        EventLoop eventLoop = eventLoop();
        if (eventLoop.inEventLoop()) {
            shutdownInput0(channelPromise);
            return channelPromise;
        }
        eventLoop.execute(new Runnable() { // from class: com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollStreamChannel.5
            @Override // java.lang.Runnable
            public void run() {
                AbstractEpollStreamChannel.this.shutdownInput0(channelPromise);
            }
        });
        return channelPromise;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.socket.DuplexChannel
    public ChannelFuture shutdownOutput(final ChannelPromise channelPromise) {
        EventLoop eventLoop = eventLoop();
        if (eventLoop.inEventLoop()) {
            ((AbstractChannel.AbstractUnsafe) unsafe()).shutdownOutput(channelPromise);
            return channelPromise;
        }
        eventLoop.execute(new Runnable() { // from class: com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollStreamChannel.3
            @Override // java.lang.Runnable
            public void run() {
                ((AbstractChannel.AbstractUnsafe) AbstractEpollStreamChannel.this.unsafe()).shutdownOutput(channelPromise);
            }
        });
        return channelPromise;
    }

    public final ChannelFuture spliceTo(AbstractEpollStreamChannel abstractEpollStreamChannel, int i10, ChannelPromise channelPromise) {
        if (abstractEpollStreamChannel.eventLoop() != eventLoop()) {
            throw new IllegalArgumentException("EventLoops are not the same.");
        }
        ObjectUtil.checkPositiveOrZero(i10, "len");
        EpollMode epollMode = abstractEpollStreamChannel.config().getEpollMode();
        EpollMode epollMode2 = EpollMode.LEVEL_TRIGGERED;
        if (epollMode != epollMode2 || config().getEpollMode() != epollMode2) {
            throw new IllegalStateException("spliceTo() supported only when using " + epollMode2);
        }
        ObjectUtil.checkNotNull(channelPromise, "promise");
        if (!isOpen()) {
            channelPromise.tryFailure(new ClosedChannelException());
            return channelPromise;
        }
        addToSpliceQueue(new SpliceInChannelTask(abstractEpollStreamChannel, i10, channelPromise));
        failSpliceIfClosed(channelPromise);
        return channelPromise;
    }

    AbstractEpollStreamChannel(LinuxSocket linuxSocket) {
        this(linuxSocket, AbstractEpollChannel.isSoErrorZero(linuxSocket));
    }

    AbstractEpollStreamChannel(Channel channel, LinuxSocket linuxSocket) {
        super(channel, linuxSocket, true);
        this.flushTask = new Runnable() { // from class: com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollStreamChannel.1
            @Override // java.lang.Runnable
            public void run() {
                ((AbstractEpollChannel.AbstractEpollUnsafe) AbstractEpollStreamChannel.this.unsafe()).flush0();
            }
        };
        this.flags |= Native.EPOLLRDHUP;
    }

    private int writeBytesMultiple(ChannelOutboundBuffer channelOutboundBuffer, ByteBuffer[] byteBufferArr, int i10, long j10, long j11) throws IOException {
        long j12 = j10 > j11 ? j11 : j10;
        long jWritev = this.socket.writev(byteBufferArr, 0, i10, j12);
        if (jWritev <= 0) {
            return Integer.MAX_VALUE;
        }
        adjustMaxBytesPerGatheringWrite(j12, jWritev, j11);
        channelOutboundBuffer.removeBytes(jWritev);
        return 1;
    }

    protected AbstractEpollStreamChannel(Channel channel, LinuxSocket linuxSocket, SocketAddress socketAddress) {
        super(channel, linuxSocket, socketAddress);
        this.flushTask = new Runnable() { // from class: com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollStreamChannel.1
            @Override // java.lang.Runnable
            public void run() {
                ((AbstractEpollChannel.AbstractEpollUnsafe) AbstractEpollStreamChannel.this.unsafe()).flush0();
            }
        };
        this.flags |= Native.EPOLLRDHUP;
    }

    protected AbstractEpollStreamChannel(LinuxSocket linuxSocket, boolean z10) {
        super((Channel) null, linuxSocket, z10);
        this.flushTask = new Runnable() { // from class: com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollStreamChannel.1
            @Override // java.lang.Runnable
            public void run() {
                ((AbstractEpollChannel.AbstractEpollUnsafe) AbstractEpollStreamChannel.this.unsafe()).flush0();
            }
        };
        this.flags |= Native.EPOLLRDHUP;
    }

    public final ChannelFuture spliceTo(FileDescriptor fileDescriptor, int i10, int i11) {
        return spliceTo(fileDescriptor, i10, i11, newPromise());
    }

    public final ChannelFuture spliceTo(FileDescriptor fileDescriptor, int i10, int i11, ChannelPromise channelPromise) {
        ObjectUtil.checkPositiveOrZero(i11, "len");
        ObjectUtil.checkPositiveOrZero(i10, "offset");
        EpollMode epollMode = config().getEpollMode();
        EpollMode epollMode2 = EpollMode.LEVEL_TRIGGERED;
        if (epollMode == epollMode2) {
            ObjectUtil.checkNotNull(channelPromise, "promise");
            if (!isOpen()) {
                channelPromise.tryFailure(new ClosedChannelException());
                return channelPromise;
            }
            addToSpliceQueue(new SpliceFdTask(fileDescriptor, i10, i11, channelPromise));
            failSpliceIfClosed(channelPromise);
            return channelPromise;
        }
        throw new IllegalStateException("spliceTo() supported only when using " + epollMode2);
    }
}
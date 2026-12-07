package com.hivemq.client.internal.shaded.io.netty.channel.epoll;

import androidx.camera.camera2.internal.y4;
import androidx.collection.n3;
import androidx.media3.common.z;
import com.hivemq.client.internal.shaded.io.netty.channel.Channel;
import com.hivemq.client.internal.shaded.io.netty.channel.EventLoopGroup;
import com.hivemq.client.internal.shaded.io.netty.channel.EventLoopTaskQueueFactory;
import com.hivemq.client.internal.shaded.io.netty.channel.SelectStrategy;
import com.hivemq.client.internal.shaded.io.netty.channel.SingleThreadEventLoop;
import com.hivemq.client.internal.shaded.io.netty.channel.epoll.AbstractEpollChannel;
import com.hivemq.client.internal.shaded.io.netty.channel.unix.FileDescriptor;
import com.hivemq.client.internal.shaded.io.netty.channel.unix.IovArray;
import com.hivemq.client.internal.shaded.io.netty.util.IntSupplier;
import com.hivemq.client.internal.shaded.io.netty.util.collection.IntObjectHashMap;
import com.hivemq.client.internal.shaded.io.netty.util.collection.IntObjectMap;
import com.hivemq.client.internal.shaded.io.netty.util.concurrent.AbstractScheduledEventExecutor;
import com.hivemq.client.internal.shaded.io.netty.util.concurrent.RejectedExecutionHandler;
import com.hivemq.client.internal.shaded.io.netty.util.internal.ObjectUtil;
import com.hivemq.client.internal.shaded.io.netty.util.internal.PlatformDependent;
import com.hivemq.client.internal.shaded.io.netty.util.internal.SystemPropertyUtil;
import com.hivemq.client.internal.shaded.io.netty.util.internal.logging.InternalLogger;
import com.hivemq.client.internal.shaded.io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.IOException;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes5.dex */
public class EpollEventLoop extends SingleThreadEventLoop {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final long AWAKE = -1;
    private static final long MAX_SCHEDULED_TIMERFD_NS = 999999999;
    private static final long NONE = Long.MAX_VALUE;
    private final boolean allowGrowing;
    private final IntObjectMap<AbstractEpollChannel> channels;
    private NativeDatagramPacketArray datagramPacketArray;
    private FileDescriptor epollFd;
    private FileDescriptor eventFd;
    private final EpollEventArray events;
    private volatile int ioRatio;
    private IovArray iovArray;
    private final AtomicLong nextWakeupNanos;
    private boolean pendingWakeup;
    private final IntSupplier selectNowSupplier;
    private final SelectStrategy selectStrategy;
    private FileDescriptor timerFd;
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) EpollEventLoop.class);
    private static final long EPOLL_WAIT_MILLIS_THRESHOLD = SystemPropertyUtil.getLong("com.hivemq.client.internal.shaded.io.netty.channel.epoll.epollWaitThreshold", 10);

    static {
        Epoll.ensureAvailability();
    }

    EpollEventLoop(EventLoopGroup eventLoopGroup, Executor executor, int i10, SelectStrategy selectStrategy, RejectedExecutionHandler rejectedExecutionHandler, EventLoopTaskQueueFactory eventLoopTaskQueueFactory, EventLoopTaskQueueFactory eventLoopTaskQueueFactory2) throws Throwable {
        super(eventLoopGroup, executor, false, newTaskQueue(eventLoopTaskQueueFactory), newTaskQueue(eventLoopTaskQueueFactory2), rejectedExecutionHandler);
        this.channels = new IntObjectHashMap(4096);
        this.selectNowSupplier = new IntSupplier() { // from class: com.hivemq.client.internal.shaded.io.netty.channel.epoll.EpollEventLoop.1
            @Override // com.hivemq.client.internal.shaded.io.netty.util.IntSupplier
            public int get() throws Exception {
                return EpollEventLoop.this.epollWaitNow();
            }
        };
        this.nextWakeupNanos = new AtomicLong(-1L);
        this.ioRatio = 50;
        this.selectStrategy = (SelectStrategy) ObjectUtil.checkNotNull(selectStrategy, "strategy");
        if (i10 == 0) {
            this.allowGrowing = true;
            this.events = new EpollEventArray(4096);
        } else {
            this.allowGrowing = false;
            this.events = new EpollEventArray(i10);
        }
        openFileDescriptors();
    }

    private void closeAll() {
        for (AbstractEpollChannel abstractEpollChannel : (AbstractEpollChannel[]) this.channels.values().toArray(new AbstractEpollChannel[0])) {
            abstractEpollChannel.unsafe().close(abstractEpollChannel.unsafe().voidPromise());
        }
    }

    private int epollBusyWait() throws IOException {
        return Native.epollBusyWait(this.epollFd, this.events);
    }

    private long epollWait(long j10) throws IOException {
        if (j10 == Long.MAX_VALUE) {
            return Native.epollWait(this.epollFd, this.events, this.timerFd, Integer.MAX_VALUE, 0, EPOLL_WAIT_MILLIS_THRESHOLD);
        }
        long jDeadlineToDelayNanos = AbstractScheduledEventExecutor.deadlineToDelayNanos(j10);
        int iMin = (int) Math.min(jDeadlineToDelayNanos / z.f49248k, n3.f6103c);
        return Native.epollWait(this.epollFd, this.events, this.timerFd, iMin, (int) Math.min(jDeadlineToDelayNanos - (((long) iMin) * z.f49248k), MAX_SCHEDULED_TIMERFD_NS), EPOLL_WAIT_MILLIS_THRESHOLD);
    }

    private int epollWaitNoTimerChange() throws IOException {
        return Native.epollWait(this.epollFd, this.events, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int epollWaitNow() throws IOException {
        return Native.epollWait(this.epollFd, this.events, true);
    }

    private int epollWaitTimeboxed() throws IOException {
        return Native.epollWait(this.epollFd, this.events, 1000);
    }

    private static Queue<Runnable> newTaskQueue(EventLoopTaskQueueFactory eventLoopTaskQueueFactory) {
        return eventLoopTaskQueueFactory == null ? newTaskQueue0(SingleThreadEventLoop.DEFAULT_MAX_PENDING_TASKS) : eventLoopTaskQueueFactory.newTaskQueue(SingleThreadEventLoop.DEFAULT_MAX_PENDING_TASKS);
    }

    private static Queue<Runnable> newTaskQueue0(int i10) {
        return i10 == Integer.MAX_VALUE ? PlatformDependent.newMpscQueue() : PlatformDependent.newMpscQueue(i10);
    }

    private boolean processReady(EpollEventArray epollEventArray, int i10) {
        boolean z10 = false;
        for (int i11 = 0; i11 < i10; i11++) {
            int iFd = epollEventArray.fd(i11);
            if (iFd == this.eventFd.intValue()) {
                this.pendingWakeup = false;
            } else if (iFd == this.timerFd.intValue()) {
                z10 = true;
            } else {
                long jEvents = epollEventArray.events(i11);
                AbstractEpollChannel abstractEpollChannel = this.channels.get(iFd);
                if (abstractEpollChannel != null) {
                    AbstractEpollChannel.AbstractEpollUnsafe abstractEpollUnsafe = (AbstractEpollChannel.AbstractEpollUnsafe) abstractEpollChannel.unsafe();
                    int i12 = Native.EPOLLERR;
                    if ((((long) (Native.EPOLLOUT | i12)) & jEvents) != 0) {
                        abstractEpollUnsafe.epollOutReady();
                    }
                    if ((((long) (i12 | Native.EPOLLIN)) & jEvents) != 0) {
                        abstractEpollUnsafe.epollInReady();
                    }
                    if ((jEvents & ((long) Native.EPOLLRDHUP)) != 0) {
                        abstractEpollUnsafe.epollRdHupReady();
                    }
                } else {
                    try {
                        Native.epollCtlDel(this.epollFd.intValue(), iFd);
                    } catch (IOException unused) {
                    }
                }
            }
        }
        return z10;
    }

    void add(AbstractEpollChannel abstractEpollChannel) throws IOException {
        int iIntValue = abstractEpollChannel.socket.intValue();
        Native.epollCtlAdd(this.epollFd.intValue(), iIntValue, abstractEpollChannel.flags);
        this.channels.put(iIntValue, abstractEpollChannel);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.AbstractScheduledEventExecutor
    protected boolean afterScheduledTaskSubmitted(long j10) {
        return j10 < this.nextWakeupNanos.get();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.AbstractScheduledEventExecutor
    protected boolean beforeScheduledTaskSubmitted(long j10) {
        return j10 < this.nextWakeupNanos.get();
    }

    NativeDatagramPacketArray cleanDatagramPacketArray() {
        NativeDatagramPacketArray nativeDatagramPacketArray = this.datagramPacketArray;
        if (nativeDatagramPacketArray == null) {
            this.datagramPacketArray = new NativeDatagramPacketArray();
        } else {
            nativeDatagramPacketArray.clear();
        }
        return this.datagramPacketArray;
    }

    IovArray cleanIovArray() {
        IovArray iovArray = this.iovArray;
        if (iovArray == null) {
            this.iovArray = new IovArray();
        } else {
            iovArray.clear();
        }
        return this.iovArray;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.SingleThreadEventExecutor
    protected void cleanup() {
        try {
            closeFileDescriptors();
            IovArray iovArray = this.iovArray;
            if (iovArray != null) {
                iovArray.release();
                this.iovArray = null;
            }
            NativeDatagramPacketArray nativeDatagramPacketArray = this.datagramPacketArray;
            if (nativeDatagramPacketArray != null) {
                nativeDatagramPacketArray.release();
                this.datagramPacketArray = null;
            }
            this.events.free();
        } catch (Throwable th) {
            if (this.iovArray != null) {
                this.iovArray.release();
                this.iovArray = null;
            }
            NativeDatagramPacketArray nativeDatagramPacketArray2 = this.datagramPacketArray;
            if (nativeDatagramPacketArray2 != null) {
                nativeDatagramPacketArray2.release();
                this.datagramPacketArray = null;
            }
            this.events.free();
            throw th;
        }
    }

    public void closeFileDescriptors() {
        int iEpollWaitTimeboxed;
        while (this.pendingWakeup) {
            try {
                iEpollWaitTimeboxed = epollWaitTimeboxed();
            } catch (IOException unused) {
            }
            if (iEpollWaitTimeboxed == 0) {
                break;
            }
            int i10 = 0;
            while (true) {
                if (i10 >= iEpollWaitTimeboxed) {
                    break;
                }
                if (this.events.fd(i10) == this.eventFd.intValue()) {
                    this.pendingWakeup = false;
                    break;
                }
                i10++;
            }
        }
        try {
            this.eventFd.close();
        } catch (IOException e10) {
            logger.warn("Failed to close the event fd.", (Throwable) e10);
        }
        try {
            this.timerFd.close();
        } catch (IOException e11) {
            logger.warn("Failed to close the timer fd.", (Throwable) e11);
        }
        try {
            this.epollFd.close();
        } catch (IOException e12) {
            logger.warn("Failed to close the epoll fd.", (Throwable) e12);
        }
    }

    public int getIoRatio() {
        return this.ioRatio;
    }

    void handleLoopException(Throwable th) {
        logger.warn("Unexpected exception in the selector loop.", th);
        try {
            Thread.sleep(1000L);
        } catch (InterruptedException unused) {
        }
    }

    void modify(AbstractEpollChannel abstractEpollChannel) throws IOException {
        Native.epollCtlMod(this.epollFd.intValue(), abstractEpollChannel.socket.intValue(), abstractEpollChannel.flags);
    }

    public void openFileDescriptors() throws Throwable {
        FileDescriptor fileDescriptor;
        FileDescriptor fileDescriptorNewEventFd;
        FileDescriptor fileDescriptorNewTimerFd = null;
        try {
            FileDescriptor fileDescriptorNewEpollCreate = Native.newEpollCreate();
            try {
                this.epollFd = fileDescriptorNewEpollCreate;
                fileDescriptorNewEventFd = Native.newEventFd();
                try {
                    this.eventFd = fileDescriptorNewEventFd;
                    try {
                        int iIntValue = fileDescriptorNewEpollCreate.intValue();
                        int iIntValue2 = fileDescriptorNewEventFd.intValue();
                        int i10 = Native.EPOLLIN;
                        int i11 = Native.EPOLLET;
                        Native.epollCtlAdd(iIntValue, iIntValue2, i10 | i11);
                        fileDescriptorNewTimerFd = Native.newTimerFd();
                        this.timerFd = fileDescriptorNewTimerFd;
                        try {
                            Native.epollCtlAdd(fileDescriptorNewEpollCreate.intValue(), fileDescriptorNewTimerFd.intValue(), i10 | i11);
                        } catch (IOException e10) {
                            throw new IllegalStateException("Unable to add timerFd filedescriptor to epoll", e10);
                        }
                    } catch (IOException e11) {
                        throw new IllegalStateException("Unable to add eventFd filedescriptor to epoll", e11);
                    }
                } catch (Throwable th) {
                    th = th;
                    fileDescriptor = fileDescriptorNewTimerFd;
                    fileDescriptorNewTimerFd = fileDescriptorNewEpollCreate;
                    if (fileDescriptorNewTimerFd != null) {
                        try {
                            fileDescriptorNewTimerFd.close();
                        } catch (Exception unused) {
                        }
                    }
                    if (fileDescriptorNewEventFd != null) {
                        try {
                            fileDescriptorNewEventFd.close();
                        } catch (Exception unused2) {
                        }
                    }
                    if (fileDescriptor == null) {
                        throw th;
                    }
                    try {
                        fileDescriptor.close();
                        throw th;
                    } catch (Exception unused3) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                fileDescriptorNewEventFd = null;
                fileDescriptorNewTimerFd = fileDescriptorNewEpollCreate;
                fileDescriptor = null;
            }
        } catch (Throwable th3) {
            th = th3;
            fileDescriptor = null;
            fileDescriptorNewEventFd = null;
        }
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.SingleThreadEventLoop
    public int registeredChannels() {
        return this.channels.size();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.SingleThreadEventLoop
    public Iterator<Channel> registeredChannelsIterator() {
        IntObjectMap<AbstractEpollChannel> intObjectMap = this.channels;
        return intObjectMap.isEmpty() ? SingleThreadEventLoop.ChannelsReadOnlyIterator.empty() : new SingleThreadEventLoop.ChannelsReadOnlyIterator(intObjectMap.values());
    }

    void remove(AbstractEpollChannel abstractEpollChannel) throws IOException {
        int iIntValue = abstractEpollChannel.socket.intValue();
        AbstractEpollChannel abstractEpollChannelRemove = this.channels.remove(iIntValue);
        if (abstractEpollChannelRemove != null && abstractEpollChannelRemove != abstractEpollChannel) {
            this.channels.put(iIntValue, abstractEpollChannelRemove);
        } else if (abstractEpollChannel.isOpen()) {
            Native.epollCtlDel(this.epollFd.intValue(), iIntValue);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:(2:131|3)|(2:5|(3:139|7|(3:10|(9:22|(1:24)|25|26|119|27|(2:29|(1:31)(2:34|(1:36)(1:37)))|38|(1:42))(2:12|(1:14)(2:15|(1:17)(0)))|143)(1:9))(4:129|49|(3:137|51|(2:140|152)(1:145))(1:144)|143))(2:138|60)|61|62|(2:(3:121|65|(1:67))|71)(1:(5:73|125|74|(1:76)|77)(1:81))|82|(1:86)|117|87|136|(3:134|89|(2:135|151)(1:147))(1:146)|143) */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00b3, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00b7, code lost:
    
        handleLoopException(r4);
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0041 A[Catch: all -> 0x003b, Error -> 0x003e, PHI: r4
      0x0041: PHI (r4v13 int) = (r4v4 int), (r4v19 int) binds: [B:11:0x001f, B:16:0x0037] A[DONT_GENERATE, DONT_INLINE], TryCatch #12 {Error -> 0x003e, all -> 0x003b, blocks: (B:3:0x0006, B:61:0x00c1, B:71:0x00d8, B:82:0x010f, B:84:0x0113, B:86:0x011b, B:69:0x00d4, B:70:0x00d7, B:73:0x00de, B:77:0x00eb, B:79:0x00fb, B:80:0x0109, B:81:0x010a, B:10:0x001d, B:12:0x0021, B:15:0x0029, B:22:0x0041, B:25:0x004c, B:38:0x0074, B:40:0x007e, B:42:0x0088, B:43:0x008b, B:45:0x0095, B:48:0x00a1, B:47:0x009f, B:60:0x00bd), top: B:131:0x0006 }] */
    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.SingleThreadEventExecutor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void run() {
        int iCalculateStrategy;
        long j10 = Long.MAX_VALUE;
        while (true) {
            try {
                iCalculateStrategy = this.selectStrategy.calculateStrategy(this.selectNowSupplier, hasTasks());
            } catch (Error e10) {
                throw e10;
            } catch (Throwable th) {
                try {
                    handleLoopException(th);
                    try {
                        if (isShuttingDown()) {
                            closeAll();
                            if (confirmShutdown()) {
                                return;
                            }
                        } else {
                            continue;
                        }
                    } catch (Error e11) {
                        throw e11;
                    }
                } catch (Throwable th2) {
                    try {
                        if (isShuttingDown()) {
                            closeAll();
                            if (confirmShutdown()) {
                                return;
                            }
                        }
                    } catch (Error e12) {
                        throw e12;
                    } catch (Throwable th3) {
                        handleLoopException(th3);
                    }
                    throw th2;
                }
            }
            try {
                if (iCalculateStrategy == -3) {
                    iCalculateStrategy = epollBusyWait();
                } else if (iCalculateStrategy == -2) {
                    try {
                        if (isShuttingDown()) {
                            closeAll();
                            if (confirmShutdown()) {
                                return;
                            }
                        } else {
                            continue;
                        }
                    } catch (Error e13) {
                        throw e13;
                    }
                } else if (iCalculateStrategy == -1) {
                    if (this.pendingWakeup) {
                        iCalculateStrategy = epollWaitTimeboxed();
                        if (iCalculateStrategy == 0) {
                            logger.warn("Missed eventfd write (not seen after > 1 second)");
                            this.pendingWakeup = false;
                            if (hasTasks()) {
                            }
                        }
                    } else {
                        long jNextScheduledTaskDeadlineNanos = nextScheduledTaskDeadlineNanos();
                        if (jNextScheduledTaskDeadlineNanos == -1) {
                            jNextScheduledTaskDeadlineNanos = Long.MAX_VALUE;
                        }
                        this.nextWakeupNanos.set(jNextScheduledTaskDeadlineNanos);
                        try {
                            if (!hasTasks()) {
                                if (jNextScheduledTaskDeadlineNanos == j10) {
                                    iCalculateStrategy = epollWaitNoTimerChange();
                                } else {
                                    long jEpollWait = epollWait(jNextScheduledTaskDeadlineNanos);
                                    iCalculateStrategy = Native.epollReady(jEpollWait);
                                    j10 = Native.epollTimerWasUsed(jEpollWait) ? jNextScheduledTaskDeadlineNanos : Long.MAX_VALUE;
                                }
                            }
                            if (this.nextWakeupNanos.get() == -1 || this.nextWakeupNanos.getAndSet(-1L) == -1) {
                                this.pendingWakeup = true;
                            }
                        } catch (Throwable th4) {
                            if (this.nextWakeupNanos.get() == -1 || this.nextWakeupNanos.getAndSet(-1L) == -1) {
                                this.pendingWakeup = true;
                            }
                            throw th4;
                        }
                    }
                }
                if (isShuttingDown()) {
                    closeAll();
                    if (confirmShutdown()) {
                        return;
                    }
                } else {
                    continue;
                }
            } catch (Error e14) {
                throw e14;
            }
            int i10 = this.ioRatio;
            if (i10 == 100) {
                if (iCalculateStrategy > 0) {
                    try {
                        if (processReady(this.events, iCalculateStrategy)) {
                            j10 = Long.MAX_VALUE;
                        }
                    } catch (Throwable th5) {
                        runAllTasks();
                        throw th5;
                    }
                }
                runAllTasks();
            } else if (iCalculateStrategy > 0) {
                long jNanoTime = System.nanoTime();
                try {
                    if (processReady(this.events, iCalculateStrategy)) {
                        j10 = Long.MAX_VALUE;
                    }
                    runAllTasks(((System.nanoTime() - jNanoTime) * ((long) (100 - i10))) / ((long) i10));
                } catch (Throwable th6) {
                    runAllTasks(((System.nanoTime() - jNanoTime) * ((long) (100 - i10))) / ((long) i10));
                    throw th6;
                }
            } else {
                runAllTasks(0L);
            }
            if (this.allowGrowing && iCalculateStrategy == this.events.length()) {
                this.events.increase();
            }
        }
    }

    public void setIoRatio(int i10) {
        if (i10 <= 0 || i10 > 100) {
            throw new IllegalArgumentException(y4.a("ioRatio: ", i10, " (expected: 0 < ioRatio <= 100)"));
        }
        this.ioRatio = i10;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.SingleThreadEventExecutor
    protected void wakeup(boolean z10) {
        if (z10 || this.nextWakeupNanos.getAndSet(-1L) == -1) {
            return;
        }
        Native.eventFdWrite(this.eventFd.intValue(), 1L);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.SingleThreadEventExecutor
    protected Queue<Runnable> newTaskQueue(int i10) {
        return newTaskQueue0(i10);
    }
}
.class public final Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;
.super Ljava/lang/Object;
.source "Native.java"


# static fields
.field public static final EPOLLERR:I

.field public static final EPOLLET:I

.field public static final EPOLLIN:I

.field public static final EPOLLOUT:I

.field public static final EPOLLRDHUP:I

.field static final IS_SUPPORTING_RECVMMSG:Z

.field public static final IS_SUPPORTING_SENDMMSG:Z

.field public static final IS_SUPPORTING_TCP_FASTOPEN:Z
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field static final IS_SUPPORTING_TCP_FASTOPEN_CLIENT:Z

.field static final IS_SUPPORTING_TCP_FASTOPEN_SERVER:Z

.field static final IS_SUPPORTING_UDP_SEGMENT:Z

.field public static final KERNEL_VERSION:Ljava/lang/String;

.field private static final TCP_FASTOPEN_MODE:I

.field public static final TCP_MD5SIG_MAXKEYLEN:I

.field private static final TFO_ENABLED_CLIENT_MASK:I = 0x1

.field private static final TFO_ENABLED_SERVER_MASK:I = 0x2

.field private static final logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .prologue
    .line 1
    const-class v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;->getInstance(Ljava/lang/Class;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 6
    move-result-object v1

    .line 7
    sput-object v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 9
    :try_start_0
    invoke-static {}, Ljava/nio/channels/Selector;->open()Ljava/nio/channels/Selector;

    .line 12
    move-result-object v1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    goto :goto_0

    .line 14
    :catch_0
    const/4 v1, 0x0

    .line 15
    :goto_0
    const-class v2, Ljava/io/FileDescriptor;

    .line 17
    const-class v3, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray$NativeDatagramPacket;

    .line 19
    const-class v4, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/PeerCredentials;

    .line 21
    const-class v5, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultFileRegion;

    .line 23
    const-class v6, Ljava/nio/channels/FileChannel;

    .line 25
    filled-new-array {v4, v5, v6, v2, v3}, [Ljava/lang/Class;

    .line 28
    move-result-object v2

    .line 29
    invoke-static {v0, v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ClassInitializerUtil;->tryLoadClasses(Ljava/lang/Class;[Ljava/lang/Class;)V

    .line 32
    :try_start_1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->offsetofEpollData()I
    :try_end_1
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 35
    if-eqz v1, :cond_0

    .line 37
    :goto_1
    :try_start_2
    invoke-virtual {v1}, Ljava/nio/channels/Selector;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2

    .line 40
    goto :goto_2

    .line 41
    :catchall_0
    move-exception v0

    .line 42
    goto/16 :goto_5

    .line 44
    :catch_1
    :try_start_3
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->loadNativeLibrary()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 47
    if-eqz v1, :cond_0

    .line 49
    goto :goto_1

    .line 50
    :catch_2
    :cond_0
    :goto_2
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native$1;

    .line 52
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native$1;-><init>()V

    .line 55
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Unix;->registerInternal(Ljava/lang/Runnable;)V

    .line 58
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeStaticallyReferencedJniMethods;->epollin()I

    .line 61
    move-result v0

    .line 62
    sput v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->EPOLLIN:I

    .line 64
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeStaticallyReferencedJniMethods;->epollout()I

    .line 67
    move-result v0

    .line 68
    sput v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->EPOLLOUT:I

    .line 70
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeStaticallyReferencedJniMethods;->epollrdhup()I

    .line 73
    move-result v0

    .line 74
    sput v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->EPOLLRDHUP:I

    .line 76
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeStaticallyReferencedJniMethods;->epollet()I

    .line 79
    move-result v0

    .line 80
    sput v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->EPOLLET:I

    .line 82
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeStaticallyReferencedJniMethods;->epollerr()I

    .line 85
    move-result v0

    .line 86
    sput v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->EPOLLERR:I

    .line 88
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeStaticallyReferencedJniMethods;->isSupportingSendmmsg()Z

    .line 91
    move-result v0

    .line 92
    sput-boolean v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->IS_SUPPORTING_SENDMMSG:Z

    .line 94
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeStaticallyReferencedJniMethods;->isSupportingRecvmmsg()Z

    .line 97
    move-result v0

    .line 98
    sput-boolean v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->IS_SUPPORTING_RECVMMSG:Z

    .line 100
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->isSupportingUdpSegment()Z

    .line 103
    move-result v0

    .line 104
    sput-boolean v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->IS_SUPPORTING_UDP_SEGMENT:Z

    .line 106
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeStaticallyReferencedJniMethods;->tcpFastopenMode()I

    .line 109
    move-result v0

    .line 110
    sput v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->TCP_FASTOPEN_MODE:I

    .line 112
    and-int/lit8 v1, v0, 0x1

    .line 114
    const/4 v2, 0x0

    .line 115
    const/4 v3, 0x1

    .line 116
    if-ne v1, v3, :cond_1

    .line 118
    move v1, v3

    .line 119
    goto :goto_3

    .line 120
    :cond_1
    move v1, v2

    .line 121
    :goto_3
    sput-boolean v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->IS_SUPPORTING_TCP_FASTOPEN_CLIENT:Z

    .line 123
    const/4 v4, 0x2

    .line 124
    and-int/2addr v0, v4

    .line 125
    if-ne v0, v4, :cond_2

    .line 127
    move v0, v3

    .line 128
    goto :goto_4

    .line 129
    :cond_2
    move v0, v2

    .line 130
    :goto_4
    sput-boolean v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->IS_SUPPORTING_TCP_FASTOPEN_SERVER:Z

    .line 132
    if-nez v1, :cond_3

    .line 134
    if-eqz v0, :cond_4

    .line 136
    :cond_3
    move v2, v3

    .line 137
    :cond_4
    sput-boolean v2, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->IS_SUPPORTING_TCP_FASTOPEN:Z

    .line 139
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeStaticallyReferencedJniMethods;->tcpMd5SigMaxKeyLen()I

    .line 142
    move-result v0

    .line 143
    sput v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->TCP_MD5SIG_MAXKEYLEN:I

    .line 145
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeStaticallyReferencedJniMethods;->kernelVersion()Ljava/lang/String;

    .line 148
    move-result-object v0

    .line 149
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->KERNEL_VERSION:Ljava/lang/String;

    .line 151
    return-void

    .line 152
    :goto_5
    if-eqz v1, :cond_5

    .line 154
    :try_start_4
    invoke-virtual {v1}, Ljava/nio/channels/Selector;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_3

    .line 157
    :catch_3
    :cond_5
    throw v0
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method static synthetic access$000()I
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->registerUnix()I

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public static epollBusyWait(Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    .line 4
    move-result p0

    .line 5
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;->memoryAddress()J

    .line 8
    move-result-wide v0

    .line 9
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;->length()I

    .line 12
    move-result p1

    .line 13
    invoke-static {p0, v0, v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->epollBusyWait0(IJI)I

    .line 16
    move-result p0

    .line 17
    if-ltz p0, :cond_0

    .line 19
    return p0

    .line 20
    :cond_0
    const-string p1, "epoll_wait"

    .line 22
    invoke-static {p1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Errors;->newIOException(Ljava/lang/String;I)Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Errors$NativeIoException;

    .line 25
    move-result-object p0

    .line 26
    throw p0
.end method

.method private static native epollBusyWait0(IJI)I
.end method

.method private static native epollCreate()I
.end method

.method public static epollCtlAdd(III)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->epollCtlAdd0(III)I

    .line 4
    move-result p0

    .line 5
    if-ltz p0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    const-string p1, "epoll_ctl"

    .line 10
    invoke-static {p1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Errors;->newIOException(Ljava/lang/String;I)Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Errors$NativeIoException;

    .line 13
    move-result-object p0

    .line 14
    throw p0
.end method

.method private static native epollCtlAdd0(III)I
.end method

.method public static epollCtlDel(II)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->epollCtlDel0(II)I

    .line 4
    move-result p0

    .line 5
    if-ltz p0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    const-string p1, "epoll_ctl"

    .line 10
    invoke-static {p1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Errors;->newIOException(Ljava/lang/String;I)Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Errors$NativeIoException;

    .line 13
    move-result-object p0

    .line 14
    throw p0
.end method

.method private static native epollCtlDel0(II)I
.end method

.method public static epollCtlMod(III)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->epollCtlMod0(III)I

    .line 4
    move-result p0

    .line 5
    if-ltz p0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    const-string p1, "epoll_ctl"

    .line 10
    invoke-static {p1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Errors;->newIOException(Ljava/lang/String;I)Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Errors$NativeIoException;

    .line 13
    move-result-object p0

    .line 14
    throw p0
.end method

.method private static native epollCtlMod0(III)I
.end method

.method static epollReady(J)I
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x20

    .line 3
    shr-long/2addr p0, v0

    .line 4
    long-to-int p0, p0

    .line 5
    return p0
.end method

.method static epollTimerWasUsed(J)Z
    .locals 2

    .prologue
    .line 1
    const-wide/16 v0, 0xff

    .line 3
    and-long/2addr p0, v0

    .line 4
    const-wide/16 v0, 0x0

    .line 6
    cmp-long p0, p0, v0

    .line 8
    if-eqz p0, :cond_0

    .line 10
    const/4 p0, 0x1

    .line 11
    return p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return p0
.end method

.method private static native epollWait(IJII)I
.end method

.method static epollWait(Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;I)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 8
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    move-result p0

    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;->memoryAddress()J

    move-result-wide v0

    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;->length()I

    move-result p1

    invoke-static {p0, v0, v1, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->epollWait(IJII)I

    move-result p0

    if-ltz p0, :cond_0

    return p0

    .line 9
    :cond_0
    const-string p1, "epoll_wait"

    invoke-static {p1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Errors;->newIOException(Ljava/lang/String;I)Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Errors$NativeIoException;

    move-result-object p0

    throw p0
.end method

.method public static epollWait(Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;II)I
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    const-wide/16 v5, -0x1

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    move v4, p4

    .line 1
    invoke-static/range {v0 .. v6}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->epollWait(Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;IIJ)J

    move-result-wide p0

    .line 2
    invoke-static {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->epollReady(J)I

    move-result p0

    return p0
.end method

.method static epollWait(Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;Z)I
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    if-eqz p2, :cond_0

    const/4 p2, 0x0

    goto :goto_0

    :cond_0
    const/4 p2, -0x1

    .line 7
    :goto_0
    invoke-static {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->epollWait(Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;I)I

    move-result p0

    return p0
.end method

.method static epollWait(Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;IIJ)J
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    const/4 v0, 0x0

    if-nez p3, :cond_0

    if-nez p4, :cond_0

    .line 3
    invoke-static {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->epollWait(Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;I)I

    move-result p0

    int-to-long p0, p0

    const/16 p2, 0x20

    shl-long/2addr p0, p2

    return-wide p0

    :cond_0
    const v1, 0x7fffffff

    if-ne p3, v1, :cond_1

    move v7, v0

    move v8, v7

    goto :goto_0

    :cond_1
    move v7, p3

    move v8, p4

    .line 4
    :goto_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    move-result v2

    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;->memoryAddress()J

    move-result-wide v3

    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;->length()I

    move-result v5

    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    move-result v6

    move-wide/from16 v9, p5

    invoke-static/range {v2 .. v10}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->epollWait0(IJIIIIJ)J

    move-result-wide p0

    .line 5
    invoke-static {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->epollReady(J)I

    move-result p2

    if-ltz p2, :cond_2

    return-wide p0

    .line 6
    :cond_2
    const-string p0, "epoll_wait"

    invoke-static {p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Errors;->newIOException(Ljava/lang/String;I)Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Errors$NativeIoException;

    move-result-object p0

    throw p0
.end method

.method private static native epollWait0(IJIIIIJ)J
.end method

.method private static native eventFd()I
.end method

.method public static native eventFdRead(I)V
.end method

.method public static native eventFdWrite(IJ)V
.end method

.method private static native isSupportingUdpSegment()Z
.end method

.method private static loadNativeLibrary()V
    .locals 4

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->normalizedOs()Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    const-string v1, "linux"

    .line 7
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    const-string v0, "netty_transport_native_epoll"

    .line 15
    new-instance v1, Ljava/lang/StringBuilder;

    .line 17
    const-string v2, "netty_transport_native_epoll_"

    .line 19
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 22
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->normalizedArch()Ljava/lang/String;

    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    move-result-object v1

    .line 33
    const-class v2, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;

    .line 35
    invoke-static {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->getClassLoader(Ljava/lang/Class;)Ljava/lang/ClassLoader;

    .line 38
    move-result-object v2

    .line 39
    :try_start_0
    invoke-static {v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/NativeLibraryLoader;->load(Ljava/lang/String;Ljava/lang/ClassLoader;)V
    :try_end_0
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_0 .. :try_end_0} :catch_0

    .line 42
    return-void

    .line 43
    :catch_0
    move-exception v3

    .line 44
    :try_start_1
    invoke-static {v0, v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/NativeLibraryLoader;->load(Ljava/lang/String;Ljava/lang/ClassLoader;)V

    .line 47
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 49
    const-string v2, "Failed to load {}"

    .line 51
    invoke-interface {v0, v2, v1, v3}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_1 .. :try_end_1} :catch_1

    .line 54
    return-void

    .line 55
    :catch_1
    move-exception v0

    .line 56
    invoke-static {v3, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ThrowableUtil;->addSuppressed(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 59
    throw v3

    .line 60
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 62
    const-string v1, "Only supported on Linux"

    .line 64
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 67
    throw v0
.end method

.method public static newEpollCreate()Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;

    .line 3
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->epollCreate()I

    .line 6
    move-result v1

    .line 7
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;-><init>(I)V

    .line 10
    return-object v0
.end method

.method public static newEventFd()Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;

    .line 3
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->eventFd()I

    .line 6
    move-result v1

    .line 7
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;-><init>(I)V

    .line 10
    return-object v0
.end method

.method public static newTimerFd()Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;

    .line 3
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->timerFd()I

    .line 6
    move-result v1

    .line 7
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;-><init>(I)V

    .line 10
    return-object v0
.end method

.method public static native offsetofEpollData()I
.end method

.method static recvmmsg(IZ[Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray$NativeDatagramPacket;II)I
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->recvmmsg0(IZ[Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray$NativeDatagramPacket;II)I

    .line 4
    move-result p0

    .line 5
    if-ltz p0, :cond_0

    .line 7
    return p0

    .line 8
    :cond_0
    const-string p1, "recvmmsg"

    .line 10
    invoke-static {p1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Errors;->ioResult(Ljava/lang/String;I)I

    .line 13
    move-result p0

    .line 14
    return p0
.end method

.method private static native recvmmsg0(IZ[Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray$NativeDatagramPacket;II)I
.end method

.method static recvmsg(IZLcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray$NativeDatagramPacket;)I
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->recvmsg0(IZLcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray$NativeDatagramPacket;)I

    .line 4
    move-result p0

    .line 5
    if-ltz p0, :cond_0

    .line 7
    return p0

    .line 8
    :cond_0
    const-string p1, "recvmsg"

    .line 10
    invoke-static {p1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Errors;->ioResult(Ljava/lang/String;I)I

    .line 13
    move-result p0

    .line 14
    return p0
.end method

.method private static native recvmsg0(IZLcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray$NativeDatagramPacket;)I
.end method

.method private static native registerUnix()I
.end method

.method static sendmmsg(IZ[Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray$NativeDatagramPacket;II)I
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 2
    invoke-static {p0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->sendmmsg0(IZ[Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray$NativeDatagramPacket;II)I

    move-result p0

    if-ltz p0, :cond_0

    return p0

    .line 3
    :cond_0
    const-string p1, "sendmmsg"

    invoke-static {p1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Errors;->ioResult(Ljava/lang/String;I)I

    move-result p0

    return p0
.end method

.method public static sendmmsg(I[Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray$NativeDatagramPacket;II)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->isIPv6Preferred()Z

    move-result v0

    invoke-static {p0, v0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->sendmmsg(IZ[Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray$NativeDatagramPacket;II)I

    move-result p0

    return p0
.end method

.method private static native sendmmsg0(IZ[Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray$NativeDatagramPacket;II)I
.end method

.method public static native sizeofEpollEvent()I
.end method

.method public static splice(IJIJJ)I
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static/range {p0 .. p7}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->splice0(IJIJJ)I

    .line 4
    move-result p0

    .line 5
    if-ltz p0, :cond_0

    .line 7
    return p0

    .line 8
    :cond_0
    const-string p1, "splice"

    .line 10
    invoke-static {p1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Errors;->ioResult(Ljava/lang/String;I)I

    .line 13
    move-result p0

    .line 14
    return p0
.end method

.method private static native splice0(IJIJJ)I
.end method

.method private static native timerFd()I
.end method

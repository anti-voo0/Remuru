.class public Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;
.super Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;
.source "SslHandler.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandler;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$LazyChannelPromise;,
        Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslHandlerCoalescingBufferQueue;,
        Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;,
        Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$AsyncTaskCompletionHandler;,
        Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;
    }
.end annotation


# static fields
.field static final synthetic $assertionsDisabled:Z = false

.field private static final IGNORABLE_CLASS_IN_STACK:Ljava/util/regex/Pattern;

.field private static final IGNORABLE_ERROR_MESSAGE:Ljava/util/regex/Pattern;

.field private static final MAX_PLAINTEXT_LENGTH:I = 0x4000

.field private static final STATE_CLOSE_NOTIFY:I = 0x40

.field private static final STATE_FIRE_CHANNEL_READ:I = 0x100

.field private static final STATE_FLUSHED_BEFORE_HANDSHAKE:I = 0x2

.field private static final STATE_HANDSHAKE_STARTED:I = 0x8

.field private static final STATE_NEEDS_FLUSH:I = 0x10

.field private static final STATE_OUTBOUND_CLOSED:I = 0x20

.field private static final STATE_PROCESS_TASK:I = 0x80

.field private static final STATE_READ_DURING_HANDSHAKE:I = 0x4

.field private static final STATE_SENT_FIRST_MESSAGE:I = 0x1

.field private static final STATE_UNWRAP_REENTRY:I = 0x200

.field private static final logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;


# instance fields
.field private volatile closeNotifyFlushTimeoutMillis:J

.field private volatile closeNotifyReadTimeoutMillis:J

.field private volatile ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

.field private final delegatedTaskExecutor:Ljava/util/concurrent/Executor;

.field private final engine:Ljavax/net/ssl/SSLEngine;

.field private final engineType:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;

.field private handshakePromise:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise<",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;",
            ">;"
        }
    .end annotation
.end field

.field private volatile handshakeTimeoutMillis:J

.field private final jdkCompatibilityMode:Z

.field private packetLength:I

.field private pendingUnencryptedWrites:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslHandlerCoalescingBufferQueue;

.field private final singleBuffer:[Ljava/nio/ByteBuffer;

.field private final sslClosePromise:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$LazyChannelPromise;

.field private final sslTaskRunner:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;

.field private final sslTaskRunnerForUnwrap:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;

.field private final startTls:Z

.field private state:S

.field volatile wrapDataSize:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    const-class v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;->getInstance(Ljava/lang/Class;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 9
    const-string v0, "^.*(?:Socket|Datagram|Sctp|Udt)Channel.*$"

    .line 11
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->IGNORABLE_CLASS_IN_STACK:Ljava/util/regex/Pattern;

    .line 17
    const-string v0, "^.*(?:connection.*(?:reset|closed|abort|broken)|broken.*pipe).*$"

    .line 19
    const/4 v1, 0x2

    .line 20
    invoke-static {v0, v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    .line 23
    move-result-object v0

    .line 24
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->IGNORABLE_ERROR_MESSAGE:Ljava/util/regex/Pattern;

    .line 26
    return-void
.end method

.method public constructor <init>(Ljavax/net/ssl/SSLEngine;)V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;-><init>(Ljavax/net/ssl/SSLEngine;Z)V

    return-void
.end method

.method public constructor <init>(Ljavax/net/ssl/SSLEngine;Ljava/util/concurrent/Executor;)V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 3
    invoke-direct {p0, p1, v0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;-><init>(Ljavax/net/ssl/SSLEngine;ZLjava/util/concurrent/Executor;)V

    return-void
.end method

.method public constructor <init>(Ljavax/net/ssl/SSLEngine;Z)V
    .locals 1

    .prologue
    .line 2
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ImmediateExecutor;->INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ImmediateExecutor;

    invoke-direct {p0, p1, p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;-><init>(Ljavax/net/ssl/SSLEngine;ZLjava/util/concurrent/Executor;)V

    return-void
.end method

.method public constructor <init>(Ljavax/net/ssl/SSLEngine;ZLjava/util/concurrent/Executor;)V
    .locals 2

    .prologue
    .line 4
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;-><init>()V

    const/4 v0, 0x1

    .line 5
    new-array v1, v0, [Ljava/nio/ByteBuffer;

    iput-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->singleBuffer:[Ljava/nio/ByteBuffer;

    .line 6
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;

    invoke-direct {v1, p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Z)V

    iput-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->sslTaskRunnerForUnwrap:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;

    .line 7
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Z)V

    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->sslTaskRunner:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;

    .line 8
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$LazyChannelPromise;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$LazyChannelPromise;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$1;)V

    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->handshakePromise:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 9
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$LazyChannelPromise;

    invoke-direct {v0, p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$LazyChannelPromise;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$1;)V

    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->sslClosePromise:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$LazyChannelPromise;

    const-wide/16 v0, 0x2710

    .line 10
    iput-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->handshakeTimeoutMillis:J

    const-wide/16 v0, 0xbb8

    .line 11
    iput-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->closeNotifyFlushTimeoutMillis:J

    const/16 v0, 0x4000

    .line 12
    iput v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->wrapDataSize:I

    .line 13
    const-string v0, "engine"

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljavax/net/ssl/SSLEngine;

    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->engine:Ljavax/net/ssl/SSLEngine;

    .line 14
    const-string v0, "delegatedTaskExecutor"

    invoke-static {p3, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/util/concurrent/Executor;

    iput-object p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->delegatedTaskExecutor:Ljava/util/concurrent/Executor;

    .line 15
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;->forEngine(Ljavax/net/ssl/SSLEngine;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;

    move-result-object p3

    iput-object p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->engineType:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;

    .line 16
    iput-boolean p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->startTls:Z

    .line 17
    invoke-virtual {p3, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;->jdkCompatibilityMode(Ljavax/net/ssl/SSLEngine;)Z

    move-result p1

    iput-boolean p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->jdkCompatibilityMode:Z

    .line 18
    iget-object p1, p3, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;->cumulator:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder$Cumulator;

    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->setCumulator(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder$Cumulator;)V

    return-void
.end method

.method static synthetic access$100(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;)Ljavax/net/ssl/SSLEngine;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->engine:Ljavax/net/ssl/SSLEngine;

    .line 3
    return-object p0
.end method

.method static synthetic access$1000(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->handleUnwrapThrowable(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;)V

    .line 4
    return-void
.end method

.method static synthetic access$1100(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->setHandshakeFailure(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;)V

    .line 4
    return-void
.end method

.method static synthetic access$1200(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->forceFlush(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 4
    return-void
.end method

.method static synthetic access$1300(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->channelReadComplete0(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 4
    return-void
.end method

.method static synthetic access$1400(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->clearState(I)V

    .line 4
    return-void
.end method

.method static synthetic access$1500(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->executeDelegatedTask(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;)V

    .line 4
    return-void
.end method

.method static synthetic access$1600(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->setHandshakeSuccess()Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method static synthetic access$1700(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/net/ssl/SSLException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->wrap(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Z)V

    .line 4
    return-void
.end method

.method static synthetic access$1800(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)I
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/net/ssl/SSLException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->unwrapNonAppData(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method static synthetic access$1900(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Z)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/net/ssl/SSLException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->wrapNonAppData(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Z)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method static synthetic access$200(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;)[Ljava/nio/ByteBuffer;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->singleBuffer:[Ljava/nio/ByteBuffer;

    .line 3
    return-object p0
.end method

.method static synthetic access$2200(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->renegotiateOnEventLoop(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;)V

    .line 4
    return-void
.end method

.method static synthetic access$2300(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->releaseAndFailAll(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;)V

    .line 4
    return-void
.end method

.method static synthetic access$2400()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 3
    return-object v0
.end method

.method static synthetic access$2500(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->addCloseListener(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 4
    return-void
.end method

.method static synthetic access$2600(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;)J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->closeNotifyReadTimeoutMillis:J

    .line 3
    return-wide v0
.end method

.method static synthetic access$2700(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$LazyChannelPromise;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->sslClosePromise:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$LazyChannelPromise;

    .line 3
    return-object p0
.end method

.method static synthetic access$2800(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->attemptCopyToCumulation(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method static synthetic access$2900(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->engineType:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;

    .line 3
    return-object p0
.end method

.method static synthetic access$300(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Ljava/nio/ByteBuffer;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->toByteBuffer(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Ljava/nio/ByteBuffer;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic access$500(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->closeOutbound0(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 4
    return-void
.end method

.method static synthetic access$600(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->setHandshakeFailureTransportFailure(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;)V

    .line 4
    return-void
.end method

.method static synthetic access$700(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Ljava/lang/Throwable;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->notifyClosePromise(Ljava/lang/Throwable;)V

    .line 4
    return-void
.end method

.method static synthetic access$800(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Z)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->getTaskRunner(Z)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic access$900(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 3
    return-object p0
.end method

.method private static addCloseListener(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseNotifier;->cascade(ZLcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    .line 5
    return-void
.end method

.method private allocate(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->alloc()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->engineType:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;

    .line 7
    iget-boolean v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;->wantsDirectBuffer:Z

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-interface {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;->directBuffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :cond_0
    invoke-interface {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;->buffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method private allocateOutNetBuf(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->engineType:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;

    .line 3
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->alloc()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {v0, p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;->allocateWrapBuffer(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method private applyHandshakeTimeout()V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->handshakePromise:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 3
    iget-wide v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->handshakeTimeoutMillis:J

    .line 5
    const-wide/16 v3, 0x0

    .line 7
    cmp-long v3, v1, v3

    .line 9
    if-lez v3, :cond_1

    .line 11
    invoke-interface {v0}, Ljava/util/concurrent/Future;->isDone()Z

    .line 14
    move-result v3

    .line 15
    if-eqz v3, :cond_0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 20
    invoke-interface {v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 23
    move-result-object v3

    .line 24
    new-instance v4, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$7;

    .line 26
    invoke-direct {v4, p0, v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$7;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;J)V

    .line 29
    sget-object v5, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 31
    invoke-interface {v3, v4, v1, v2, v5}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;->schedule(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ScheduledFuture;

    .line 34
    move-result-object v1

    .line 35
    new-instance v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$8;

    .line 37
    invoke-direct {v2, p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$8;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;)V

    .line 40
    invoke-interface {v0, v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;->addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 43
    :cond_1
    :goto_0
    return-void
.end method

.method private static attemptCopyToCumulation(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Z
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->capacity()I

    .line 8
    move-result v1

    .line 9
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 12
    move-result v2

    .line 13
    sub-int v2, p2, v2

    .line 15
    const/4 v3, 0x0

    .line 16
    if-lt v2, v0, :cond_2

    .line 18
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->isWritable(I)Z

    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_0

    .line 24
    if-ge v1, p2, :cond_1

    .line 26
    :cond_0
    if-ge v1, p2, :cond_2

    .line 28
    invoke-virtual {p0, v0, v3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->ensureWritable(IZ)I

    .line 31
    move-result p2

    .line 32
    invoke-static {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufUtil;->ensureWritableSuccess(I)Z

    .line 35
    move-result p2

    .line 36
    if-eqz p2, :cond_2

    .line 38
    :cond_1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 41
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    .line 44
    const/4 p0, 0x1

    .line 45
    return p0

    .line 46
    :cond_2
    return v3
.end method

.method private channelReadComplete0(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->discardSomeReadBytes()V

    .line 4
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->flushIfNeeded(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 7
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->readIfNeeded(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 10
    const/16 v0, 0x100

    .line 12
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->clearState(I)V

    .line 15
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireChannelReadComplete()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 18
    return-void
.end method

.method private clearState(I)V
    .locals 1

    .prologue
    .line 1
    iget-short v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->state:S

    .line 3
    not-int p1, p1

    .line 4
    and-int/2addr p1, v0

    .line 5
    int-to-short p1, p1

    .line 6
    iput-short p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->state:S

    .line 8
    return-void
.end method

.method private closeOutbound0(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 3

    .prologue
    .line 1
    const/16 v0, 0x20

    .line 3
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->setState(I)V

    .line 6
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->engine:Ljavax/net/ssl/SSLEngine;

    .line 8
    invoke-virtual {v0}, Ljavax/net/ssl/SSLEngine;->closeOutbound()V

    .line 11
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 13
    invoke-direct {p0, v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->flush(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    return-void

    .line 17
    :catch_0
    move-exception v0

    .line 18
    invoke-interface {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;->tryFailure(Ljava/lang/Throwable;)Z

    .line 21
    move-result p1

    .line 22
    if-nez p1, :cond_0

    .line 24
    sget-object p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 26
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 28
    invoke-interface {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 31
    move-result-object v1

    .line 32
    const-string v2, "{} flush() raised a masked exception."

    .line 34
    invoke-interface {p1, v2, v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 37
    :cond_0
    return-void
.end method

.method private closeOutboundAndChannel(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Z)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x20

    .line 3
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->setState(I)V

    .line 6
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->engine:Ljavax/net/ssl/SSLEngine;

    .line 8
    invoke-virtual {v0}, Ljavax/net/ssl/SSLEngine;->closeOutbound()V

    .line 11
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->isActive()Z

    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_1

    .line 21
    if-eqz p3, :cond_0

    .line 23
    invoke-interface {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->disconnect(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 26
    return-void

    .line 27
    :cond_0
    invoke-interface {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 30
    return-void

    .line 31
    :cond_1
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->newPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 34
    move-result-object p3

    .line 35
    const/4 v0, 0x0

    .line 36
    const/16 v1, 0x40

    .line 38
    :try_start_0
    invoke-direct {p0, p1, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->flush(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    invoke-direct {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->isStateSet(I)Z

    .line 44
    move-result v2

    .line 45
    if-nez v2, :cond_2

    .line 47
    invoke-direct {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->setState(I)V

    .line 50
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->newPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 53
    move-result-object v1

    .line 54
    invoke-static {v0, v1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseNotifier;->cascade(ZLcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    .line 57
    move-result-object p2

    .line 58
    check-cast p2, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 60
    invoke-direct {p0, p1, p3, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->safeClose(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 63
    return-void

    .line 64
    :cond_2
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->sslClosePromise:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$LazyChannelPromise;

    .line 66
    new-instance p3, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$5;

    .line 68
    invoke-direct {p3, p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$5;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 71
    invoke-virtual {p1, p3}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise;->addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 74
    return-void

    .line 75
    :catchall_0
    move-exception v2

    .line 76
    invoke-direct {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->isStateSet(I)Z

    .line 79
    move-result v3

    .line 80
    if-nez v3, :cond_3

    .line 82
    invoke-direct {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->setState(I)V

    .line 85
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->newPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 88
    move-result-object v1

    .line 89
    invoke-static {v0, v1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseNotifier;->cascade(ZLcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    .line 92
    move-result-object p2

    .line 93
    check-cast p2, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 95
    invoke-direct {p0, p1, p3, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->safeClose(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 98
    goto :goto_0

    .line 99
    :cond_3
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->sslClosePromise:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$LazyChannelPromise;

    .line 101
    new-instance p3, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$5;

    .line 103
    invoke-direct {p3, p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$5;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 106
    invoke-virtual {p1, p3}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise;->addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 109
    :goto_0
    throw v2
.end method

.method private decodeJdkCompatible(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/NotSslRecordException;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->packetLength:I

    .line 3
    if-lez v0, :cond_0

    .line 5
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 8
    move-result v1

    .line 9
    if-ge v1, v0, :cond_3

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 15
    move-result v0

    .line 16
    const/4 v1, 0x5

    .line 17
    if-ge v0, v1, :cond_1

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex()I

    .line 23
    move-result v1

    .line 24
    invoke-static {p2, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslUtils;->getEncryptedPacketLength(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)I

    .line 27
    move-result v1

    .line 28
    const/4 v2, -0x2

    .line 29
    if-eq v1, v2, :cond_4

    .line 31
    if-le v1, v0, :cond_2

    .line 33
    iput v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->packetLength:I

    .line 35
    return-void

    .line 36
    :cond_2
    move v0, v1

    .line 37
    :cond_3
    const/4 v1, 0x0

    .line 38
    iput v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->packetLength:I

    .line 40
    :try_start_0
    invoke-direct {p0, p1, p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->unwrap(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    return-void

    .line 44
    :catchall_0
    move-exception p2

    .line 45
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->handleUnwrapThrowable(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;)V

    .line 48
    :goto_0
    return-void

    .line 49
    :cond_4
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/NotSslRecordException;

    .line 51
    new-instance v1, Ljava/lang/StringBuilder;

    .line 53
    const-string v2, "not an SSL/TLS record: "

    .line 55
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 58
    invoke-static {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufUtil;->hexDump(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Ljava/lang/String;

    .line 61
    move-result-object v2

    .line 62
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    move-result-object v1

    .line 69
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/NotSslRecordException;-><init>(Ljava/lang/String;)V

    .line 72
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 75
    move-result v1

    .line 76
    invoke-virtual {p2, v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->skipBytes(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 79
    invoke-direct {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->setHandshakeFailure(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;)V

    .line 82
    throw v0
.end method

.method private decodeNonJdkCompatible(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V
    .locals 1

    .prologue
    .line 1
    :try_start_0
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 4
    move-result v0

    .line 5
    invoke-direct {p0, p1, p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->unwrap(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    return-void

    .line 9
    :catchall_0
    move-exception p2

    .line 10
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->handleUnwrapThrowable(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;)V

    .line 13
    return-void
.end method

.method private executeChannelRead(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V
    .locals 2

    .prologue
    .line 1
    :try_start_0
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$4;

    .line 7
    invoke-direct {v1, p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$4;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 10
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    return-void

    .line 14
    :catch_0
    move-exception p1

    .line 15
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    .line 18
    throw p1
.end method

.method private executeDelegatedTask(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;)V
    .locals 2

    .prologue
    const/16 v0, 0x80

    .line 2
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->setState(I)V

    .line 3
    :try_start_0
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->delegatedTaskExecutor:Ljava/util/concurrent/Executor;

    invoke-interface {v1, p1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    .line 4
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->clearState(I)V

    .line 5
    throw p1
.end method

.method private executeDelegatedTask(Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->getTaskRunner(Z)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->executeDelegatedTask(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;)V

    return-void
.end method

.method private executeNotifyClosePromise(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 1

    .prologue
    .line 1
    :try_start_0
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$3;

    .line 7
    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$3;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;)V

    .line 10
    invoke-interface {p1, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    return-void

    .line 14
    :catch_0
    move-exception p1

    .line 15
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->notifyClosePromise(Ljava/lang/Throwable;)V

    .line 18
    return-void
.end method

.method private flush(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 10
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->pendingUnencryptedWrites:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslHandlerCoalescingBufferQueue;

    if-eqz v0, :cond_0

    .line 11
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/Unpooled;->EMPTY_BUFFER:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    invoke-virtual {v0, v1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractCoalescingBufferQueue;->add(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    goto :goto_0

    .line 12
    :cond_0
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->newPendingWritesNullException()Ljava/lang/IllegalStateException;

    move-result-object v0

    invoke-interface {p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;->setFailure(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 13
    :goto_0
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->flush(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    return-void
.end method

.method private flushIfNeeded(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x10

    .line 3
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->isStateSet(I)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->forceFlush(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 12
    :cond_0
    return-void
.end method

.method private forceFlush(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x10

    .line 3
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->clearState(I)V

    .line 6
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->flush()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 9
    return-void
.end method

.method private getTaskRunner(Z)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;
    .locals 0

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->sslTaskRunnerForUnwrap:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;

    .line 5
    return-object p1

    .line 6
    :cond_0
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->sslTaskRunner:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;

    .line 8
    return-object p1
.end method

.method private handleUnwrapThrowable(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;)V
    .locals 13

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->handshakePromise:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 3
    invoke-interface {v0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;->tryFailure(Ljava/lang/Throwable;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandshakeCompletionEvent;

    .line 11
    invoke-direct {v0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandshakeCompletionEvent;-><init>(Ljava/lang/Throwable;)V

    .line 14
    invoke-interface {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireUserEventTriggered(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 17
    goto :goto_0

    .line 18
    :catchall_0
    move-exception v0

    .line 19
    move-object v8, p1

    .line 20
    move-object v9, p2

    .line 21
    goto :goto_3

    .line 22
    :catch_0
    move-exception v0

    .line 23
    move-object v8, p1

    .line 24
    move-object v9, p2

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->pendingUnencryptedWrites:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslHandlerCoalescingBufferQueue;

    .line 28
    if-eqz v0, :cond_1

    .line 30
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->wrapAndFlush(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    :try_end_0
    .catch Ljavax/net/ssl/SSLException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    :cond_1
    const/4 v5, 0x0

    .line 34
    const/4 v6, 0x1

    .line 35
    const/4 v4, 0x1

    .line 36
    move-object v1, p0

    .line 37
    move-object v2, p1

    .line 38
    move-object v3, p2

    .line 39
    invoke-direct/range {v1 .. v6}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->setHandshakeFailure(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;ZZZ)V

    .line 42
    move-object v9, v3

    .line 43
    goto :goto_2

    .line 44
    :goto_1
    :try_start_1
    sget-object p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 46
    const-string p2, "SSLException during trying to call SSLEngine.wrap(...) because of an previous SSLException, ignoring..."

    .line 48
    invoke-interface {p1, p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 51
    const/4 v11, 0x0

    .line 52
    const/4 v12, 0x1

    .line 53
    const/4 v10, 0x1

    .line 54
    move-object v7, p0

    .line 55
    invoke-direct/range {v7 .. v12}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->setHandshakeFailure(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;ZZZ)V

    .line 58
    :goto_2
    invoke-static {v9}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->throwException(Ljava/lang/Throwable;)V

    .line 61
    return-void

    .line 62
    :catchall_1
    move-exception v0

    .line 63
    :goto_3
    const/4 v11, 0x0

    .line 64
    const/4 v12, 0x1

    .line 65
    const/4 v10, 0x1

    .line 66
    move-object v7, p0

    .line 67
    invoke-direct/range {v7 .. v12}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->setHandshakeFailure(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;ZZZ)V

    .line 70
    throw v0
.end method

.method private handshake(Z)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->engine:Ljavax/net/ssl/SSLEngine;

    .line 3
    invoke-virtual {v0}, Ljavax/net/ssl/SSLEngine;->getHandshakeStatus()Ljavax/net/ssl/SSLEngineResult$HandshakeStatus;

    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Ljavax/net/ssl/SSLEngineResult$HandshakeStatus;->NOT_HANDSHAKING:Ljavax/net/ssl/SSLEngineResult$HandshakeStatus;

    .line 9
    if-eq v0, v1, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->handshakePromise:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 14
    invoke-interface {v0}, Ljava/util/concurrent/Future;->isDone()Z

    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 23
    :try_start_0
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->engine:Ljavax/net/ssl/SSLEngine;

    .line 25
    invoke-virtual {v1}, Ljavax/net/ssl/SSLEngine;->beginHandshake()V

    .line 28
    const/4 v1, 0x0

    .line 29
    invoke-direct {p0, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->wrapNonAppData(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Z)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    if-eqz p1, :cond_2

    .line 34
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->forceFlush(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 37
    return-void

    .line 38
    :catchall_0
    move-exception v1

    .line 39
    :try_start_1
    invoke-direct {p0, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->setHandshakeFailure(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 42
    if-eqz p1, :cond_2

    .line 44
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->forceFlush(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 47
    :cond_2
    :goto_0
    return-void

    .line 48
    :catchall_1
    move-exception v1

    .line 49
    if-eqz p1, :cond_3

    .line 51
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->forceFlush(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 54
    :cond_3
    throw v1
.end method

.method private ignoreException(Ljava/lang/Throwable;)Z
    .locals 8

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    instance-of v1, p1, Ljavax/net/ssl/SSLException;

    .line 4
    const/4 v2, 0x0

    .line 5
    if-nez v1, :cond_7

    .line 7
    instance-of v1, p1, Ljava/io/IOException;

    .line 9
    if-eqz v1, :cond_7

    .line 11
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->sslClosePromise:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$LazyChannelPromise;

    .line 13
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise;->isDone()Z

    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_7

    .line 19
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 22
    move-result-object v1

    .line 23
    if-eqz v1, :cond_0

    .line 25
    sget-object v3, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->IGNORABLE_ERROR_MESSAGE:Ljava/util/regex/Pattern;

    .line 27
    invoke-virtual {v3, v1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v1}, Ljava/util/regex/Matcher;->matches()Z

    .line 34
    move-result v1

    .line 35
    if-eqz v1, :cond_0

    .line 37
    return v0

    .line 38
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    .line 41
    move-result-object p1

    .line 42
    array-length v1, p1

    .line 43
    move v3, v2

    .line 44
    :goto_0
    if-ge v3, v1, :cond_7

    .line 46
    aget-object v4, p1, v3

    .line 48
    invoke-virtual {v4}, Ljava/lang/StackTraceElement;->getClassName()Ljava/lang/String;

    .line 51
    move-result-object v5

    .line 52
    invoke-virtual {v4}, Ljava/lang/StackTraceElement;->getMethodName()Ljava/lang/String;

    .line 55
    move-result-object v4

    .line 56
    const-string v6, "com.hivemq.client.internal.shaded.io.netty."

    .line 58
    invoke-virtual {v5, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 61
    move-result v6

    .line 62
    if-eqz v6, :cond_1

    .line 64
    goto :goto_3

    .line 65
    :cond_1
    const-string v6, "read"

    .line 67
    invoke-virtual {v6, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 70
    move-result v4

    .line 71
    if-nez v4, :cond_2

    .line 73
    goto :goto_3

    .line 74
    :cond_2
    sget-object v4, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->IGNORABLE_CLASS_IN_STACK:Ljava/util/regex/Pattern;

    .line 76
    invoke-virtual {v4, v5}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 79
    move-result-object v4

    .line 80
    invoke-virtual {v4}, Ljava/util/regex/Matcher;->matches()Z

    .line 83
    move-result v4

    .line 84
    if-eqz v4, :cond_3

    .line 86
    return v0

    .line 87
    :cond_3
    :try_start_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 90
    move-result-object v4

    .line 91
    invoke-static {v4}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->getClassLoader(Ljava/lang/Class;)Ljava/lang/ClassLoader;

    .line 94
    move-result-object v4

    .line 95
    invoke-virtual {v4, v5}, Ljava/lang/ClassLoader;->loadClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 98
    move-result-object v4

    .line 99
    const-class v6, Ljava/nio/channels/SocketChannel;

    .line 101
    invoke-virtual {v6, v4}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 104
    move-result v6

    .line 105
    if-nez v6, :cond_5

    .line 107
    const-class v6, Ljava/nio/channels/DatagramChannel;

    .line 109
    invoke-virtual {v6, v4}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 112
    move-result v6

    .line 113
    if-eqz v6, :cond_4

    .line 115
    goto :goto_1

    .line 116
    :cond_4
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->javaVersion()I

    .line 119
    move-result v6

    .line 120
    const/4 v7, 0x7

    .line 121
    if-lt v6, v7, :cond_6

    .line 123
    const-string v6, "com.sun.nio.sctp.SctpChannel"

    .line 125
    invoke-virtual {v4}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    .line 128
    move-result-object v4

    .line 129
    invoke-virtual {v4}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 132
    move-result-object v4

    .line 133
    invoke-virtual {v6, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 136
    move-result v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 137
    if-eqz v4, :cond_6

    .line 139
    return v0

    .line 140
    :catchall_0
    move-exception v4

    .line 141
    goto :goto_2

    .line 142
    :cond_5
    :goto_1
    return v0

    .line 143
    :goto_2
    sget-object v6, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 145
    invoke-interface {v6}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->isDebugEnabled()Z

    .line 148
    move-result v7

    .line 149
    if-eqz v7, :cond_6

    .line 151
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 154
    move-result-object v7

    .line 155
    filled-new-array {v7, v5, v4}, [Ljava/lang/Object;

    .line 158
    move-result-object v4

    .line 159
    const-string v5, "Unexpected exception while loading class {} classname {}"

    .line 161
    invoke-interface {v6, v5, v4}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 164
    :cond_6
    :goto_3
    add-int/2addr v3, v0

    .line 165
    goto :goto_0

    .line 166
    :cond_7
    return v2
.end method

.method private static inEventLoop(Ljava/util/concurrent/Executor;)Z
    .locals 1

    .prologue
    .line 1
    instance-of v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 7
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;->inEventLoop()Z

    .line 10
    move-result p0

    .line 11
    if-eqz p0, :cond_0

    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0
.end method

.method public static isEncrypted(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Z
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x5

    .line 6
    if-lt v0, v1, :cond_1

    .line 8
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex()I

    .line 11
    move-result v0

    .line 12
    invoke-static {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslUtils;->getEncryptedPacketLength(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)I

    .line 15
    move-result p0

    .line 16
    const/4 v0, -0x2

    .line 17
    if-eq p0, v0, :cond_0

    .line 19
    const/4 p0, 0x1

    .line 20
    return p0

    .line 21
    :cond_0
    const/4 p0, 0x0

    .line 22
    return p0

    .line 23
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 25
    const-string v0, "buffer must have at least 5 readable bytes"

    .line 27
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 30
    throw p0
.end method

.method private isStateSet(I)Z
    .locals 1

    .prologue
    .line 1
    iget-short v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->state:S

    .line 3
    and-int/2addr v0, p1

    .line 4
    if-ne v0, p1, :cond_0

    .line 6
    const/4 p1, 0x1

    .line 7
    return p1

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    return p1
.end method

.method private static newPendingWritesNullException()Ljava/lang/IllegalStateException;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 3
    const-string v1, "pendingUnencryptedWrites is null, handlerRemoved0 called?"

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 8
    return-object v0
.end method

.method private notifyClosePromise(Ljava/lang/Throwable;)V
    .locals 2

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->sslClosePromise:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$LazyChannelPromise;

    .line 5
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 7
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise;->trySuccess(Ljava/lang/Object;)Z

    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_1

    .line 17
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 19
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslCloseCompletionEvent;->SUCCESS:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslCloseCompletionEvent;

    .line 21
    invoke-interface {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireUserEventTriggered(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 24
    return-void

    .line 25
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->sslClosePromise:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$LazyChannelPromise;

    .line 27
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise;->tryFailure(Ljava/lang/Throwable;)Z

    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 33
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 35
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslCloseCompletionEvent;

    .line 37
    invoke-direct {v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslCloseCompletionEvent;-><init>(Ljava/lang/Throwable;)V

    .line 40
    invoke-interface {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireUserEventTriggered(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 43
    :cond_1
    return-void
.end method

.method private readIfNeeded(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 1

    .prologue
    .line 1
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->config()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;

    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;->isAutoRead()Z

    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_1

    .line 15
    const/16 v0, 0x100

    .line 17
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->isStateSet(I)Z

    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 23
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->handshakePromise:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 25
    invoke-interface {v0}, Ljava/util/concurrent/Future;->isDone()Z

    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_1

    .line 31
    :cond_0
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->read()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 34
    :cond_1
    return-void
.end method

.method private releaseAndFailAll(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->pendingUnencryptedWrites:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslHandlerCoalescingBufferQueue;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractCoalescingBufferQueue;->releaseAndFailAll(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;Ljava/lang/Throwable;)V

    .line 8
    :cond_0
    return-void
.end method

.method private renegotiateOnEventLoop(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise<",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->handshakePromise:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/Future;->isDone()Z

    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_0

    .line 9
    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseNotifier;->cascade(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    .line 12
    return-void

    .line 13
    :cond_0
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->handshakePromise:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 15
    const/4 p1, 0x1

    .line 16
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->handshake(Z)V

    .line 19
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->applyHandshakeTimeout()V

    .line 22
    return-void
.end method

.method private runDelegatedTasks(Z)Z
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->delegatedTaskExecutor:Ljava/util/concurrent/Executor;

    .line 3
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ImmediateExecutor;->INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ImmediateExecutor;

    .line 5
    const/4 v2, 0x0

    .line 6
    if-eq v0, v1, :cond_1

    .line 8
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->inEventLoop(Ljava/util/concurrent/Executor;)Z

    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->executeDelegatedTask(Z)V

    .line 18
    return v2

    .line 19
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->engine:Ljavax/net/ssl/SSLEngine;

    .line 21
    invoke-virtual {v0}, Ljavax/net/ssl/SSLEngine;->getDelegatedTask()Ljava/lang/Runnable;

    .line 24
    move-result-object v0

    .line 25
    if-nez v0, :cond_2

    .line 27
    const/4 p1, 0x1

    .line 28
    return p1

    .line 29
    :cond_2
    const/16 v1, 0x80

    .line 31
    invoke-direct {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->setState(I)V

    .line 34
    instance-of v3, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/AsyncRunnable;

    .line 36
    if-eqz v3, :cond_5

    .line 38
    :try_start_0
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/AsyncRunnable;

    .line 40
    new-instance v3, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$AsyncTaskCompletionHandler;

    .line 42
    invoke-direct {v3, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$AsyncTaskCompletionHandler;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Z)V

    .line 45
    invoke-interface {v0, v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/AsyncRunnable;->run(Ljava/lang/Runnable;)V

    .line 48
    invoke-virtual {v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$AsyncTaskCompletionHandler;->resumeLater()Z

    .line 51
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    if-eqz v0, :cond_4

    .line 54
    if-nez v0, :cond_3

    .line 56
    invoke-direct {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->clearState(I)V

    .line 59
    :cond_3
    return v2

    .line 60
    :cond_4
    if-nez v0, :cond_1

    .line 62
    invoke-direct {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->clearState(I)V

    .line 65
    goto :goto_0

    .line 66
    :catchall_0
    move-exception p1

    .line 67
    invoke-direct {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->clearState(I)V

    .line 70
    throw p1

    .line 71
    :cond_5
    :try_start_1
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 74
    invoke-direct {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->clearState(I)V

    .line 77
    goto :goto_0

    .line 78
    :catchall_1
    move-exception p1

    .line 79
    invoke-direct {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->clearState(I)V

    .line 82
    throw p1
.end method

.method private safeClose(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 6

    .prologue
    .line 1
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->isActive()Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    invoke-interface {p1, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 14
    return-void

    .line 15
    :cond_0
    invoke-interface {p2}, Ljava/util/concurrent/Future;->isDone()Z

    .line 18
    move-result v0

    .line 19
    const/4 v1, 0x0

    .line 20
    if-nez v0, :cond_1

    .line 22
    iget-wide v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->closeNotifyFlushTimeoutMillis:J

    .line 24
    const-wide/16 v4, 0x0

    .line 26
    cmp-long v0, v2, v4

    .line 28
    if-lez v0, :cond_1

    .line 30
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 33
    move-result-object v0

    .line 34
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$9;

    .line 36
    invoke-direct {v1, p0, p2, p1, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$9;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 39
    sget-object v4, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 41
    invoke-interface {v0, v1, v2, v3, v4}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorGroup;->schedule(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ScheduledFuture;

    .line 44
    move-result-object v1

    .line 45
    :cond_1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$10;

    .line 47
    invoke-direct {v0, p0, v1, p1, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$10;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 50
    invoke-interface {p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;->addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 53
    return-void
.end method

.method private setHandshakeFailure(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;)V
    .locals 6

    .prologue
    const/4 v4, 0x1

    const/4 v5, 0x0

    const/4 v3, 0x1

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    .line 1
    invoke-direct/range {v0 .. v5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->setHandshakeFailure(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;ZZZ)V

    return-void
.end method

.method private setHandshakeFailure(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;ZZZ)V
    .locals 3

    .prologue
    const/16 v0, 0x20

    .line 2
    :try_start_0
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->setState(I)V

    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->engine:Ljavax/net/ssl/SSLEngine;

    invoke-virtual {v0}, Ljavax/net/ssl/SSLEngine;->closeOutbound()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz p3, :cond_1

    .line 4
    :try_start_1
    iget-object p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->engine:Ljavax/net/ssl/SSLEngine;

    invoke-virtual {p3}, Ljavax/net/ssl/SSLEngine;->closeInbound()V
    :try_end_1
    .catch Ljavax/net/ssl/SSLException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p3

    goto :goto_1

    :catch_0
    move-exception p3

    .line 5
    :try_start_2
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->isDebugEnabled()Z

    move-result v1

    if-eqz v1, :cond_1

    .line 6
    invoke-virtual {p3}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_0

    .line 7
    const-string v2, "possible truncation attack"

    invoke-virtual {v1, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_1

    const-string v2, "closing inbound before receiving peer\'s close_notify"

    .line 8
    invoke-virtual {v1, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_1

    .line 9
    :cond_0
    const-string v1, "{} SSLEngine.closeInbound() raised an exception."

    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    move-result-object v2

    invoke-interface {v0, v1, v2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 10
    :cond_1
    :goto_0
    iget-object p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->handshakePromise:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    invoke-interface {p3, p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;->tryFailure(Ljava/lang/Throwable;)Z

    move-result p3

    if-nez p3, :cond_2

    if-eqz p5, :cond_3

    .line 11
    :cond_2
    invoke-static {p1, p2, p4}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslUtils;->handleHandshakeFailure(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;Z)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 12
    :cond_3
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->releaseAndFailAll(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;)V

    return-void

    :goto_1
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->releaseAndFailAll(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;)V

    .line 13
    throw p3
.end method

.method private setHandshakeFailureTransportFailure(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;)V
    .locals 2

    .prologue
    .line 1
    :try_start_0
    new-instance v0, Ljavax/net/ssl/SSLException;

    .line 3
    const-string v1, "failure when writing TLS control frames"

    .line 5
    invoke-direct {v0, v1, p2}, Ljavax/net/ssl/SSLException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 8
    invoke-direct {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->releaseAndFailAll(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;)V

    .line 11
    iget-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->handshakePromise:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 13
    invoke-interface {p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;->tryFailure(Ljava/lang/Throwable;)Z

    .line 16
    move-result p2

    .line 17
    if-eqz p2, :cond_0

    .line 19
    new-instance p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandshakeCompletionEvent;

    .line 21
    invoke-direct {p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandshakeCompletionEvent;-><init>(Ljava/lang/Throwable;)V

    .line 24
    invoke-interface {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireUserEventTriggered(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    goto :goto_0

    .line 28
    :catchall_0
    move-exception p2

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    :goto_0
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->close()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 33
    return-void

    .line 34
    :goto_1
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->close()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 37
    throw p2
.end method

.method private setHandshakeSuccess()Z
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->handshakePromise:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/Future;->isDone()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->handshakePromise:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 11
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 13
    invoke-interface {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 16
    move-result-object v1

    .line 17
    invoke-interface {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;->trySuccess(Ljava/lang/Object;)Z

    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 23
    const/4 v0, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v0, 0x0

    .line 26
    :goto_0
    if-eqz v0, :cond_2

    .line 28
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 30
    invoke-interface {v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->isDebugEnabled()Z

    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_1

    .line 36
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->engine:Ljavax/net/ssl/SSLEngine;

    .line 38
    invoke-virtual {v2}, Ljavax/net/ssl/SSLEngine;->getSession()Ljavax/net/ssl/SSLSession;

    .line 41
    move-result-object v2

    .line 42
    iget-object v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 44
    invoke-interface {v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 47
    move-result-object v3

    .line 48
    invoke-interface {v2}, Ljavax/net/ssl/SSLSession;->getProtocol()Ljava/lang/String;

    .line 51
    move-result-object v4

    .line 52
    invoke-interface {v2}, Ljavax/net/ssl/SSLSession;->getCipherSuite()Ljava/lang/String;

    .line 55
    move-result-object v2

    .line 56
    filled-new-array {v3, v4, v2}, [Ljava/lang/Object;

    .line 59
    move-result-object v2

    .line 60
    const-string v3, "{} HANDSHAKEN: protocol:{} cipher suite:{}"

    .line 62
    invoke-interface {v1, v3, v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 65
    :cond_1
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 67
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandshakeCompletionEvent;->SUCCESS:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandshakeCompletionEvent;

    .line 69
    invoke-interface {v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireUserEventTriggered(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 72
    :cond_2
    const/4 v1, 0x4

    .line 73
    invoke-direct {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->isStateSet(I)Z

    .line 76
    move-result v2

    .line 77
    if-eqz v2, :cond_3

    .line 79
    invoke-direct {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->clearState(I)V

    .line 82
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 84
    invoke-interface {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 87
    move-result-object v1

    .line 88
    invoke-interface {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->config()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;

    .line 91
    move-result-object v1

    .line 92
    invoke-interface {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;->isAutoRead()Z

    .line 95
    move-result v1

    .line 96
    if-nez v1, :cond_3

    .line 98
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 100
    invoke-interface {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->read()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 103
    :cond_3
    return v0
.end method

.method private setHandshakeSuccessUnwrapMarkReentry()Z
    .locals 3

    .prologue
    .line 1
    const/16 v0, 0x200

    .line 3
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->isStateSet(I)Z

    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_0

    .line 9
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->setState(I)V

    .line 12
    :cond_0
    :try_start_0
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->setHandshakeSuccess()Z

    .line 15
    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    if-nez v1, :cond_1

    .line 18
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->clearState(I)V

    .line 21
    :cond_1
    return v2

    .line 22
    :catchall_0
    move-exception v2

    .line 23
    if-nez v1, :cond_2

    .line 25
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->clearState(I)V

    .line 28
    :cond_2
    throw v2
.end method

.method private setOpensslEngineSocketFd(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)V
    .locals 2

    .prologue
    .line 1
    instance-of v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/UnixChannel;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->engine:Ljavax/net/ssl/SSLEngine;

    .line 7
    instance-of v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslEngine;

    .line 9
    if-eqz v1, :cond_0

    .line 11
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslEngine;

    .line 13
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/UnixChannel;

    .line 15
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/UnixChannel;->fd()Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;

    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    .line 22
    move-result p1

    .line 23
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslEngine;->bioSetFd(I)V

    .line 26
    :cond_0
    return-void
.end method

.method private setState(I)V
    .locals 1

    .prologue
    .line 1
    iget-short v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->state:S

    .line 3
    or-int/2addr p1, v0

    .line 4
    int-to-short p1, p1

    .line 5
    iput-short p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->state:S

    .line 7
    return-void
.end method

.method private startHandshakeProcessing(Z)V
    .locals 2

    .prologue
    .line 1
    const/16 v0, 0x8

    .line 3
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->isStateSet(I)Z

    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_1

    .line 9
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->setState(I)V

    .line 12
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->engine:Ljavax/net/ssl/SSLEngine;

    .line 14
    invoke-virtual {v0}, Ljavax/net/ssl/SSLEngine;->getUseClientMode()Z

    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 20
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->handshake(Z)V

    .line 23
    :cond_0
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->applyHandshakeTimeout()V

    .line 26
    return-void

    .line 27
    :cond_1
    const/16 p1, 0x10

    .line 29
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->isStateSet(I)Z

    .line 32
    move-result p1

    .line 33
    if-eqz p1, :cond_2

    .line 35
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 37
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->forceFlush(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 40
    :cond_2
    return-void
.end method

.method private static toByteBuffer(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Ljava/nio/ByteBuffer;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->nioBufferCount()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-ne v0, v1, :cond_0

    .line 8
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->internalNioBuffer(II)Ljava/nio/ByteBuffer;

    .line 11
    move-result-object p0

    .line 12
    return-object p0

    .line 13
    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->nioBuffer(II)Ljava/nio/ByteBuffer;

    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method private unwrap(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)I
    .locals 16
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/net/ssl/SSLException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move-object/from16 v2, p1

    .line 5
    move-object/from16 v0, p2

    .line 7
    move/from16 v3, p3

    .line 9
    invoke-direct {v1, v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->allocate(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 12
    move-result-object v4

    .line 13
    move v6, v3

    .line 14
    const/4 v7, 0x0

    .line 15
    const/4 v8, 0x0

    .line 16
    const/4 v9, 0x0

    .line 17
    :cond_0
    :try_start_0
    iget-object v11, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->engineType:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;

    .line 19
    invoke-virtual {v11, v1, v0, v6, v4}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;->unwrap(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Ljavax/net/ssl/SSLEngineResult;

    .line 22
    move-result-object v11

    .line 23
    invoke-virtual {v11}, Ljavax/net/ssl/SSLEngineResult;->getStatus()Ljavax/net/ssl/SSLEngineResult$Status;

    .line 26
    move-result-object v12

    .line 27
    invoke-virtual {v11}, Ljavax/net/ssl/SSLEngineResult;->getHandshakeStatus()Ljavax/net/ssl/SSLEngineResult$HandshakeStatus;

    .line 30
    move-result-object v13

    .line 31
    invoke-virtual {v11}, Ljavax/net/ssl/SSLEngineResult;->bytesProduced()I

    .line 34
    move-result v14

    .line 35
    invoke-virtual {v11}, Ljavax/net/ssl/SSLEngineResult;->bytesConsumed()I

    .line 38
    move-result v11

    .line 39
    invoke-virtual {v0, v11}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->skipBytes(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 42
    sub-int/2addr v6, v11

    .line 43
    sget-object v15, Ljavax/net/ssl/SSLEngineResult$HandshakeStatus;->FINISHED:Ljavax/net/ssl/SSLEngineResult$HandshakeStatus;

    .line 45
    const/4 v5, 0x1

    .line 46
    if-eq v13, v15, :cond_1

    .line 48
    sget-object v10, Ljavax/net/ssl/SSLEngineResult$HandshakeStatus;->NOT_HANDSHAKING:Ljavax/net/ssl/SSLEngineResult$HandshakeStatus;

    .line 50
    if-ne v13, v10, :cond_6

    .line 52
    goto :goto_0

    .line 53
    :catchall_0
    move-exception v0

    .line 54
    goto/16 :goto_a

    .line 56
    :cond_1
    :goto_0
    invoke-virtual {v4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->isReadable()Z

    .line 59
    move-result v10

    .line 60
    if-eqz v10, :cond_2

    .line 62
    invoke-direct {v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->setHandshakeSuccessUnwrapMarkReentry()Z

    .line 65
    move-result v10

    .line 66
    if-eqz v10, :cond_3

    .line 68
    goto :goto_1

    .line 69
    :cond_2
    invoke-direct {v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->setHandshakeSuccess()Z

    .line 72
    move-result v10

    .line 73
    if-nez v10, :cond_5

    .line 75
    :cond_3
    if-ne v13, v15, :cond_4

    .line 77
    goto :goto_1

    .line 78
    :cond_4
    const/4 v10, 0x0

    .line 79
    goto :goto_2

    .line 80
    :cond_5
    :goto_1
    move v10, v5

    .line 81
    :goto_2
    or-int/2addr v7, v10

    .line 82
    :cond_6
    invoke-virtual {v4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->isReadable()Z

    .line 85
    move-result v10

    .line 86
    if-eqz v10, :cond_8

    .line 88
    const/16 v10, 0x100

    .line 90
    invoke-direct {v1, v10}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->setState(I)V

    .line 93
    const/16 v10, 0x200

    .line 95
    invoke-direct {v1, v10}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->isStateSet(I)Z

    .line 98
    move-result v10
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 99
    if-eqz v10, :cond_7

    .line 101
    :try_start_1
    invoke-direct {v1, v2, v4}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->executeChannelRead(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 104
    move v9, v5

    .line 105
    goto :goto_3

    .line 106
    :catchall_1
    move-exception v0

    .line 107
    move v9, v5

    .line 108
    goto/16 :goto_a

    .line 110
    :cond_7
    :try_start_2
    invoke-interface {v2, v4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireChannelRead(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 113
    :goto_3
    const/4 v4, 0x0

    .line 114
    :cond_8
    sget-object v10, Ljavax/net/ssl/SSLEngineResult$Status;->CLOSED:Ljavax/net/ssl/SSLEngineResult$Status;

    .line 116
    if-ne v12, v10, :cond_9

    .line 118
    move v8, v5

    .line 119
    goto :goto_5

    .line 120
    :cond_9
    sget-object v10, Ljavax/net/ssl/SSLEngineResult$Status;->BUFFER_OVERFLOW:Ljavax/net/ssl/SSLEngineResult$Status;

    .line 122
    if-ne v12, v10, :cond_c

    .line 124
    if-eqz v4, :cond_a

    .line 126
    invoke-interface {v4}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    .line 129
    :cond_a
    iget-object v10, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->engine:Ljavax/net/ssl/SSLEngine;

    .line 131
    invoke-virtual {v10}, Ljavax/net/ssl/SSLEngine;->getSession()Ljavax/net/ssl/SSLSession;

    .line 134
    move-result-object v10

    .line 135
    invoke-interface {v10}, Ljavax/net/ssl/SSLSession;->getApplicationBufferSize()I

    .line 138
    move-result v10

    .line 139
    iget-object v11, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->engineType:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;

    .line 141
    if-ge v10, v14, :cond_b

    .line 143
    goto :goto_4

    .line 144
    :cond_b
    sub-int/2addr v10, v14

    .line 145
    :goto_4
    invoke-virtual {v11, v1, v10}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;->calculatePendingData(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;I)I

    .line 148
    move-result v10

    .line 149
    invoke-direct {v1, v2, v10}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->allocate(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 152
    move-result-object v4

    .line 153
    goto :goto_6

    .line 154
    :cond_c
    :goto_5
    sget-object v10, Ljavax/net/ssl/SSLEngineResult$HandshakeStatus;->NEED_TASK:Ljavax/net/ssl/SSLEngineResult$HandshakeStatus;

    .line 156
    if-ne v13, v10, :cond_d

    .line 158
    invoke-direct {v1, v5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->runDelegatedTasks(Z)Z

    .line 161
    move-result v15

    .line 162
    if-nez v15, :cond_e

    .line 164
    const/4 v7, 0x0

    .line 165
    goto :goto_8

    .line 166
    :cond_d
    sget-object v15, Ljavax/net/ssl/SSLEngineResult$HandshakeStatus;->NEED_WRAP:Ljavax/net/ssl/SSLEngineResult$HandshakeStatus;

    .line 168
    if-ne v13, v15, :cond_e

    .line 170
    invoke-direct {v1, v2, v5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->wrapNonAppData(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Z)Z

    .line 173
    move-result v15

    .line 174
    if-eqz v15, :cond_e

    .line 176
    if-nez v6, :cond_e

    .line 178
    goto :goto_8

    .line 179
    :cond_e
    sget-object v15, Ljavax/net/ssl/SSLEngineResult$Status;->BUFFER_UNDERFLOW:Ljavax/net/ssl/SSLEngineResult$Status;

    .line 181
    if-eq v12, v15, :cond_12

    .line 183
    if-eq v13, v10, :cond_10

    .line 185
    if-nez v11, :cond_f

    .line 187
    if-eqz v14, :cond_12

    .line 189
    :cond_f
    if-nez v6, :cond_10

    .line 191
    sget-object v10, Ljavax/net/ssl/SSLEngineResult$HandshakeStatus;->NOT_HANDSHAKING:Ljavax/net/ssl/SSLEngineResult$HandshakeStatus;

    .line 193
    if-ne v13, v10, :cond_10

    .line 195
    goto :goto_7

    .line 196
    :cond_10
    if-nez v4, :cond_11

    .line 198
    invoke-direct {v1, v2, v6}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->allocate(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 201
    move-result-object v4

    .line 202
    :cond_11
    :goto_6
    invoke-interface {v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->isRemoved()Z

    .line 205
    move-result v10

    .line 206
    if-eqz v10, :cond_0

    .line 208
    goto :goto_8

    .line 209
    :cond_12
    :goto_7
    sget-object v0, Ljavax/net/ssl/SSLEngineResult$HandshakeStatus;->NEED_UNWRAP:Ljavax/net/ssl/SSLEngineResult$HandshakeStatus;

    .line 211
    if-ne v13, v0, :cond_13

    .line 213
    invoke-direct/range {p0 .. p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->readIfNeeded(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 216
    :cond_13
    :goto_8
    const/4 v0, 0x2

    .line 217
    invoke-direct {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->isStateSet(I)Z

    .line 220
    move-result v10

    .line 221
    if-eqz v10, :cond_14

    .line 223
    iget-object v10, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->handshakePromise:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 225
    invoke-interface {v10}, Ljava/util/concurrent/Future;->isDone()Z

    .line 228
    move-result v10

    .line 229
    if-eqz v10, :cond_14

    .line 231
    invoke-direct {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->clearState(I)V

    .line 234
    move v7, v5

    .line 235
    :cond_14
    if-eqz v7, :cond_15

    .line 237
    invoke-direct {v1, v2, v5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->wrap(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Z)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 240
    :cond_15
    if-eqz v4, :cond_16

    .line 242
    invoke-interface {v4}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    .line 245
    :cond_16
    if-eqz v8, :cond_18

    .line 247
    if-eqz v9, :cond_17

    .line 249
    invoke-direct/range {p0 .. p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->executeNotifyClosePromise(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 252
    goto :goto_9

    .line 253
    :cond_17
    const/4 v2, 0x0

    .line 254
    invoke-direct {v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->notifyClosePromise(Ljava/lang/Throwable;)V

    .line 257
    :cond_18
    :goto_9
    sub-int v0, v3, v6

    .line 259
    return v0

    .line 260
    :goto_a
    if-eqz v4, :cond_19

    .line 262
    invoke-interface {v4}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    .line 265
    :cond_19
    if-eqz v8, :cond_1b

    .line 267
    if-eqz v9, :cond_1a

    .line 269
    invoke-direct/range {p0 .. p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->executeNotifyClosePromise(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 272
    goto :goto_b

    .line 273
    :cond_1a
    const/4 v2, 0x0

    .line 274
    invoke-direct {v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->notifyClosePromise(Ljava/lang/Throwable;)V

    .line 277
    :cond_1b
    :goto_b
    throw v0
.end method

.method private unwrapNonAppData(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/net/ssl/SSLException;
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/Unpooled;->EMPTY_BUFFER:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {p0, p1, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->unwrap(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)I

    .line 7
    move-result p1

    .line 8
    return p1
.end method

.method private wrap(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;Ljavax/net/ssl/SSLEngine;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Ljavax/net/ssl/SSLEngineResult;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/net/ssl/SSLException;
        }
    .end annotation

    .prologue
    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 46
    :try_start_0
    invoke-virtual {p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex()I

    move-result v2

    .line 47
    invoke-virtual {p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    move-result v3

    .line 48
    invoke-virtual {p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->isDirect()Z

    move-result v4

    if-nez v4, :cond_1

    iget-object v4, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->engineType:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;

    iget-boolean v4, v4, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;->wantsDirectBuffer:Z

    if-nez v4, :cond_0

    goto :goto_0

    .line 49
    :cond_0
    invoke-interface {p1, v3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;->directBuffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 50
    :try_start_1
    invoke-virtual {p1, p3, v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 51
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->singleBuffer:[Ljava/nio/ByteBuffer;

    .line 52
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex()I

    move-result v4

    invoke-virtual {p1, v4, v3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->internalNioBuffer(II)Ljava/nio/ByteBuffer;

    move-result-object v3

    aput-object v3, v2, v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p2

    goto :goto_3

    :catchall_1
    move-exception p2

    move-object p1, v1

    goto :goto_3

    .line 53
    :cond_1
    :goto_0
    :try_start_2
    instance-of p1, p3, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    if-nez p1, :cond_2

    invoke-virtual {p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->nioBufferCount()I

    move-result p1

    const/4 v4, 0x1

    if-ne p1, v4, :cond_2

    .line 54
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->singleBuffer:[Ljava/nio/ByteBuffer;

    .line 55
    invoke-virtual {p3, v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->internalNioBuffer(II)Ljava/nio/ByteBuffer;

    move-result-object v2

    aput-object v2, p1, v0

    move-object v2, p1

    :goto_1
    move-object p1, v1

    goto :goto_2

    .line 56
    :cond_2
    invoke-virtual {p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->nioBuffers()[Ljava/nio/ByteBuffer;

    move-result-object v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    goto :goto_1

    .line 57
    :goto_2
    :try_start_3
    invoke-virtual {p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writerIndex()I

    move-result v3

    invoke-virtual {p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writableBytes()I

    move-result v4

    invoke-static {p4, v3, v4}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->toByteBuffer(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Ljava/nio/ByteBuffer;

    move-result-object v3

    .line 58
    invoke-virtual {p2, v2, v3}, Ljavax/net/ssl/SSLEngine;->wrap([Ljava/nio/ByteBuffer;Ljava/nio/ByteBuffer;)Ljavax/net/ssl/SSLEngineResult;

    move-result-object v3

    .line 59
    invoke-virtual {v3}, Ljavax/net/ssl/SSLEngineResult;->bytesConsumed()I

    move-result v4

    invoke-virtual {p3, v4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->skipBytes(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 60
    invoke-virtual {p4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writerIndex()I

    move-result v4

    invoke-virtual {v3}, Ljavax/net/ssl/SSLEngineResult;->bytesProduced()I

    move-result v5

    add-int/2addr v4, v5

    invoke-virtual {p4, v4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writerIndex(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 61
    invoke-virtual {v3}, Ljavax/net/ssl/SSLEngineResult;->getStatus()Ljavax/net/ssl/SSLEngineResult$Status;

    move-result-object v4

    sget-object v5, Ljavax/net/ssl/SSLEngineResult$Status;->BUFFER_OVERFLOW:Ljavax/net/ssl/SSLEngineResult$Status;

    if-ne v4, v5, :cond_3

    .line 62
    invoke-virtual {p2}, Ljavax/net/ssl/SSLEngine;->getSession()Ljavax/net/ssl/SSLSession;

    move-result-object v3

    invoke-interface {v3}, Ljavax/net/ssl/SSLSession;->getPacketBufferSize()I

    move-result v3

    invoke-virtual {p4, v3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->ensureWritable(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    goto :goto_2

    .line 63
    :cond_3
    iget-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->singleBuffer:[Ljava/nio/ByteBuffer;

    aput-object v1, p2, v0

    if-eqz p1, :cond_4

    .line 64
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    :cond_4
    return-object v3

    .line 65
    :goto_3
    iget-object p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->singleBuffer:[Ljava/nio/ByteBuffer;

    aput-object v1, p3, v0

    if-eqz p1, :cond_5

    .line 66
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    .line 67
    :cond_5
    throw p2
.end method

.method private wrap(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Z)V
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/net/ssl/SSLException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->alloc()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    move-result-object v0

    const/16 v1, 0x10

    const/4 v2, 0x0

    .line 2
    :try_start_0
    iget v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->wrapDataSize:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    move-object v4, v2

    .line 3
    :cond_0
    :goto_0
    :try_start_1
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->isRemoved()Z

    move-result v5

    if-nez v5, :cond_14

    .line 4
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->newPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    move-result-object v5

    if-lez v3, :cond_1

    .line 5
    iget-object v6, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->pendingUnencryptedWrites:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslHandlerCoalescingBufferQueue;

    .line 6
    invoke-virtual {v6, v0, v3, v5}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractCoalescingBufferQueue;->remove(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;ILcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v6

    goto :goto_1

    :catchall_0
    move-exception p1

    move-object v2, v4

    goto/16 :goto_7

    :cond_1
    iget-object v6, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->pendingUnencryptedWrites:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslHandlerCoalescingBufferQueue;

    .line 7
    invoke-virtual {v6, v5}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractCoalescingBufferQueue;->removeFirst(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v6

    :goto_1
    if-nez v6, :cond_2

    goto/16 :goto_6

    .line 8
    :cond_2
    invoke-virtual {v6}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    move-result v7

    const/16 v8, 0x4000

    if-le v7, v8, :cond_5

    .line 9
    invoke-virtual {v6}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    move-result v7

    .line 10
    div-int/lit16 v8, v7, 0x4000

    .line 11
    rem-int/lit16 v9, v7, 0x4000

    if-eqz v9, :cond_3

    add-int/lit8 v8, v8, 0x1

    :cond_3
    if-nez v4, :cond_4

    .line 12
    invoke-virtual {v6}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->nioBufferCount()I

    move-result v9

    add-int/2addr v9, v8

    invoke-direct {p0, p1, v7, v9}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->allocateOutNetBuf(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v4

    .line 13
    :cond_4
    iget-object v7, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->engine:Ljavax/net/ssl/SSLEngine;

    invoke-direct {p0, v0, v7, v6, v4}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->wrapMultiple(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;Ljavax/net/ssl/SSLEngine;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Ljavax/net/ssl/SSLEngineResult;

    move-result-object v7

    goto :goto_2

    :cond_5
    if-nez v4, :cond_6

    .line 14
    invoke-virtual {v6}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    move-result v7

    invoke-virtual {v6}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->nioBufferCount()I

    move-result v8

    invoke-direct {p0, p1, v7, v8}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->allocateOutNetBuf(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v4

    .line 15
    :cond_6
    iget-object v7, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->engine:Ljavax/net/ssl/SSLEngine;

    invoke-direct {p0, v0, v7, v6, v4}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->wrap(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;Ljavax/net/ssl/SSLEngine;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Ljavax/net/ssl/SSLEngineResult;

    move-result-object v7

    .line 16
    :goto_2
    invoke-virtual {v6}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->isReadable()Z

    move-result v8

    if-eqz v8, :cond_7

    .line 17
    iget-object v8, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->pendingUnencryptedWrites:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslHandlerCoalescingBufferQueue;

    invoke-virtual {v8, v6, v5}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractCoalescingBufferQueue;->addFirst(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    move-object v5, v2

    goto :goto_3

    .line 18
    :cond_7
    invoke-interface {v6}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    .line 19
    :goto_3
    invoke-virtual {v4}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->isReadable()Z

    move-result v6
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-eqz v6, :cond_9

    if-eqz v5, :cond_8

    .line 20
    :try_start_2
    invoke-interface {p1, v4, v5}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->write(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    goto :goto_4

    :catchall_1
    move-exception p1

    goto/16 :goto_7

    .line 21
    :cond_8
    invoke-interface {p1, v4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->write(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :goto_4
    move-object v4, v2

    goto :goto_5

    :cond_9
    if-eqz v5, :cond_a

    .line 22
    :try_start_3
    sget-object v6, Lcom/hivemq/client/internal/shaded/io/netty/buffer/Unpooled;->EMPTY_BUFFER:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    invoke-interface {p1, v6, v5}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->write(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 23
    :cond_a
    :goto_5
    invoke-virtual {v7}, Ljavax/net/ssl/SSLEngineResult;->getStatus()Ljavax/net/ssl/SSLEngineResult$Status;

    move-result-object v5

    sget-object v6, Ljavax/net/ssl/SSLEngineResult$Status;->CLOSED:Ljavax/net/ssl/SSLEngineResult$Status;

    if-ne v5, v6, :cond_e

    .line 24
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->pendingUnencryptedWrites:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslHandlerCoalescingBufferQueue;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractCoalescingBufferQueue;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_c

    .line 25
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->handshakePromise:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;->cause()Ljava/lang/Throwable;

    move-result-object v0

    if-nez v0, :cond_b

    .line 26
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->sslClosePromise:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$LazyChannelPromise;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise;->cause()Ljava/lang/Throwable;

    move-result-object v0

    if-nez v0, :cond_b

    .line 27
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslClosedEngineException;

    const-string v2, "SSLEngine closed already"

    invoke-direct {v0, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslClosedEngineException;-><init>(Ljava/lang/String;)V

    .line 28
    :cond_b
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->pendingUnencryptedWrites:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslHandlerCoalescingBufferQueue;

    invoke-virtual {v2, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractCoalescingBufferQueue;->releaseAndFailAll(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :cond_c
    if-eqz v4, :cond_d

    .line 29
    invoke-interface {v4}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    :cond_d
    if-eqz p2, :cond_16

    .line 30
    invoke-direct {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->setState(I)V

    return-void

    .line 31
    :cond_e
    :try_start_4
    sget-object v5, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$11;->$SwitchMap$javax$net$ssl$SSLEngineResult$HandshakeStatus:[I

    invoke-virtual {v7}, Ljavax/net/ssl/SSLEngineResult;->getHandshakeStatus()Ljavax/net/ssl/SSLEngineResult$HandshakeStatus;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    move-result v6

    aget v5, v5, v6

    const/4 v6, 0x1

    if-eq v5, v6, :cond_13

    const/4 v6, 0x2

    if-eq v5, v6, :cond_12

    const/4 v6, 0x3

    if-eq v5, v6, :cond_12

    const/4 v6, 0x4

    if-eq v5, v6, :cond_11

    const/4 v0, 0x5

    if-ne v5, v0, :cond_10

    .line 32
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->readIfNeeded(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    if-eqz v4, :cond_f

    .line 33
    invoke-interface {v4}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    :cond_f
    if-eqz p2, :cond_16

    .line 34
    invoke-direct {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->setState(I)V

    return-void

    .line 35
    :cond_10
    :try_start_5
    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Unknown handshake status: "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    invoke-virtual {v7}, Ljavax/net/ssl/SSLEngineResult;->getHandshakeStatus()Ljavax/net/ssl/SSLEngineResult$HandshakeStatus;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 37
    :cond_11
    invoke-virtual {v7}, Ljavax/net/ssl/SSLEngineResult;->bytesProduced()I

    move-result v5

    if-lez v5, :cond_0

    iget-object v5, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->pendingUnencryptedWrites:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslHandlerCoalescingBufferQueue;

    invoke-virtual {v5}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractCoalescingBufferQueue;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_0

    .line 38
    iget-object v5, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->pendingUnencryptedWrites:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslHandlerCoalescingBufferQueue;

    sget-object v6, Lcom/hivemq/client/internal/shaded/io/netty/buffer/Unpooled;->EMPTY_BUFFER:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    invoke-virtual {v5, v6}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractCoalescingBufferQueue;->add(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    goto/16 :goto_0

    .line 39
    :cond_12
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->setHandshakeSuccess()Z

    goto/16 :goto_0

    .line 40
    :cond_13
    invoke-direct {p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->runDelegatedTasks(Z)Z

    move-result v5
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    if-nez v5, :cond_0

    :cond_14
    :goto_6
    if-eqz v4, :cond_15

    .line 41
    invoke-interface {v4}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    :cond_15
    if-eqz p2, :cond_16

    .line 42
    invoke-direct {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->setState(I)V

    :cond_16
    return-void

    :goto_7
    if-eqz v2, :cond_17

    .line 43
    invoke-interface {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    :cond_17
    if-eqz p2, :cond_18

    .line 44
    invoke-direct {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->setState(I)V

    .line 45
    :cond_18
    throw p1
.end method

.method private wrapAndFlush(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/net/ssl/SSLException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->pendingUnencryptedWrites:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslHandlerCoalescingBufferQueue;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractCoalescingBufferQueue;->isEmpty()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->pendingUnencryptedWrites:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslHandlerCoalescingBufferQueue;

    .line 11
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/Unpooled;->EMPTY_BUFFER:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 13
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->newPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractCoalescingBufferQueue;->add(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 20
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->handshakePromise:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 22
    invoke-interface {v0}, Ljava/util/concurrent/Future;->isDone()Z

    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_1

    .line 28
    const/4 v0, 0x2

    .line 29
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->setState(I)V

    .line 32
    :cond_1
    const/4 v0, 0x0

    .line 33
    :try_start_0
    invoke-direct {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->wrap(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->forceFlush(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 39
    return-void

    .line 40
    :catchall_0
    move-exception v0

    .line 41
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->forceFlush(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 44
    throw v0
.end method

.method private wrapMultiple(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;Ljavax/net/ssl/SSLEngine;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Ljavax/net/ssl/SSLEngineResult;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/net/ssl/SSLException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-virtual {p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 5
    move-result v1

    .line 6
    const/16 v2, 0x4000

    .line 8
    invoke-static {v2, v1}, Ljava/lang/Math;->min(II)I

    .line 11
    move-result v1

    .line 12
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->engineType:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;

    .line 14
    invoke-virtual {p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->nioBufferCount()I

    .line 17
    move-result v3

    .line 18
    invoke-virtual {v2, p0, v1, v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;->calculateRequiredOutBufSpace(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;II)I

    .line 21
    move-result v2

    .line 22
    invoke-virtual {p4, v2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->isWritable(I)Z

    .line 25
    move-result v3

    .line 26
    if-nez v3, :cond_1

    .line 28
    if-eqz v0, :cond_0

    .line 30
    return-object v0

    .line 31
    :cond_0
    invoke-virtual {p4, v2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->ensureWritable(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 34
    :cond_1
    invoke-virtual {p3, v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readSlice(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 37
    move-result-object v0

    .line 38
    invoke-direct {p0, p1, p2, v0, p4}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->wrap(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;Ljavax/net/ssl/SSLEngine;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Ljavax/net/ssl/SSLEngineResult;

    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v1}, Ljavax/net/ssl/SSLEngineResult;->getStatus()Ljavax/net/ssl/SSLEngineResult$Status;

    .line 45
    move-result-object v2

    .line 46
    sget-object v3, Ljavax/net/ssl/SSLEngineResult$Status;->CLOSED:Ljavax/net/ssl/SSLEngineResult$Status;

    .line 48
    if-ne v2, v3, :cond_2

    .line 50
    goto :goto_1

    .line 51
    :cond_2
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->isReadable()Z

    .line 54
    move-result v2

    .line 55
    if-eqz v2, :cond_3

    .line 57
    invoke-virtual {p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex()I

    .line 60
    move-result v2

    .line 61
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 64
    move-result v0

    .line 65
    sub-int/2addr v2, v0

    .line 66
    invoke-virtual {p3, v2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 69
    :cond_3
    invoke-virtual {p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 72
    move-result v0

    .line 73
    if-gtz v0, :cond_4

    .line 75
    :goto_1
    return-object v1

    .line 76
    :cond_4
    move-object v0, v1

    .line 77
    goto :goto_0
.end method

.method private wrapNonAppData(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Z)Z
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/net/ssl/SSLException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->alloc()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    move-object v2, v1

    .line 7
    :cond_0
    :try_start_0
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->isRemoved()Z

    .line 10
    move-result v3

    .line 11
    const/4 v4, 0x0

    .line 12
    if-nez v3, :cond_11

    .line 14
    const/4 v3, 0x1

    .line 15
    if-nez v2, :cond_1

    .line 17
    const/16 v5, 0x800

    .line 19
    invoke-direct {p0, p1, v5, v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->allocateOutNetBuf(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 22
    move-result-object v2

    .line 23
    goto :goto_0

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    goto/16 :goto_2

    .line 27
    :cond_1
    :goto_0
    iget-object v5, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->engine:Ljavax/net/ssl/SSLEngine;

    .line 29
    sget-object v6, Lcom/hivemq/client/internal/shaded/io/netty/buffer/Unpooled;->EMPTY_BUFFER:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 31
    invoke-direct {p0, v0, v5, v6, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->wrap(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;Ljavax/net/ssl/SSLEngine;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Ljavax/net/ssl/SSLEngineResult;

    .line 34
    move-result-object v5

    .line 35
    invoke-virtual {v5}, Ljavax/net/ssl/SSLEngineResult;->bytesProduced()I

    .line 38
    move-result v6

    .line 39
    if-lez v6, :cond_3

    .line 41
    invoke-interface {p1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->write(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 44
    move-result-object v6

    .line 45
    new-instance v7, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$2;

    .line 47
    invoke-direct {v7, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$2;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 50
    invoke-interface {v6, v7}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;->addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 53
    if-eqz p2, :cond_2

    .line 55
    const/16 v6, 0x10

    .line 57
    invoke-direct {p0, v6}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->setState(I)V

    .line 60
    :cond_2
    move-object v2, v1

    .line 61
    :cond_3
    invoke-virtual {v5}, Ljavax/net/ssl/SSLEngineResult;->getHandshakeStatus()Ljavax/net/ssl/SSLEngineResult$HandshakeStatus;

    .line 64
    move-result-object v6

    .line 65
    sget-object v7, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$11;->$SwitchMap$javax$net$ssl$SSLEngineResult$HandshakeStatus:[I

    .line 67
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    .line 70
    move-result v8

    .line 71
    aget v7, v7, v8

    .line 73
    if-eq v7, v3, :cond_e

    .line 75
    const/4 v8, 0x2

    .line 76
    if-eq v7, v8, :cond_b

    .line 78
    const/4 v8, 0x3

    .line 79
    if-eq v7, v8, :cond_7

    .line 81
    const/4 v3, 0x4

    .line 82
    if-eq v7, v3, :cond_f

    .line 84
    const/4 v3, 0x5

    .line 85
    if-ne v7, v3, :cond_6

    .line 87
    if-nez p2, :cond_4

    .line 89
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->unwrapNonAppData(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)I

    .line 92
    move-result v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 93
    if-gtz v3, :cond_f

    .line 95
    :cond_4
    if-eqz v2, :cond_5

    .line 97
    invoke-interface {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    .line 100
    :cond_5
    return v4

    .line 101
    :cond_6
    :try_start_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 103
    new-instance p2, Ljava/lang/StringBuilder;

    .line 105
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 108
    const-string v0, "Unknown handshake status: "

    .line 110
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    invoke-virtual {v5}, Ljavax/net/ssl/SSLEngineResult;->getHandshakeStatus()Ljavax/net/ssl/SSLEngineResult$HandshakeStatus;

    .line 116
    move-result-object v0

    .line 117
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 120
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 123
    move-result-object p2

    .line 124
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 127
    throw p1

    .line 128
    :cond_7
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->setHandshakeSuccess()Z

    .line 131
    move-result v0

    .line 132
    if-eqz v0, :cond_8

    .line 134
    if-eqz p2, :cond_8

    .line 136
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->pendingUnencryptedWrites:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslHandlerCoalescingBufferQueue;

    .line 138
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractCoalescingBufferQueue;->isEmpty()Z

    .line 141
    move-result v0

    .line 142
    if-nez v0, :cond_8

    .line 144
    invoke-direct {p0, p1, v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->wrap(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Z)V

    .line 147
    :cond_8
    if-nez p2, :cond_9

    .line 149
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->unwrapNonAppData(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 152
    :cond_9
    if-eqz v2, :cond_a

    .line 154
    invoke-interface {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    .line 157
    :cond_a
    return v3

    .line 158
    :cond_b
    :try_start_2
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->setHandshakeSuccess()Z

    .line 161
    move-result v0

    .line 162
    if-eqz v0, :cond_c

    .line 164
    if-eqz p2, :cond_c

    .line 166
    iget-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->pendingUnencryptedWrites:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslHandlerCoalescingBufferQueue;

    .line 168
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractCoalescingBufferQueue;->isEmpty()Z

    .line 171
    move-result p2

    .line 172
    if-nez p2, :cond_c

    .line 174
    invoke-direct {p0, p1, v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->wrap(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Z)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 177
    :cond_c
    if-eqz v2, :cond_d

    .line 179
    invoke-interface {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    .line 182
    :cond_d
    return v4

    .line 183
    :cond_e
    :try_start_3
    invoke-direct {p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->runDelegatedTasks(Z)Z

    .line 186
    move-result v3

    .line 187
    if-nez v3, :cond_f

    .line 189
    goto :goto_1

    .line 190
    :cond_f
    invoke-virtual {v5}, Ljavax/net/ssl/SSLEngineResult;->bytesProduced()I

    .line 193
    move-result v3

    .line 194
    if-nez v3, :cond_10

    .line 196
    sget-object v3, Ljavax/net/ssl/SSLEngineResult$HandshakeStatus;->NEED_TASK:Ljavax/net/ssl/SSLEngineResult$HandshakeStatus;

    .line 198
    if-eq v6, v3, :cond_10

    .line 200
    goto :goto_1

    .line 201
    :cond_10
    invoke-virtual {v5}, Ljavax/net/ssl/SSLEngineResult;->bytesConsumed()I

    .line 204
    move-result v3

    .line 205
    if-nez v3, :cond_0

    .line 207
    invoke-virtual {v5}, Ljavax/net/ssl/SSLEngineResult;->getHandshakeStatus()Ljavax/net/ssl/SSLEngineResult$HandshakeStatus;

    .line 210
    move-result-object v3

    .line 211
    sget-object v5, Ljavax/net/ssl/SSLEngineResult$HandshakeStatus;->NOT_HANDSHAKING:Ljavax/net/ssl/SSLEngineResult$HandshakeStatus;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 213
    if-ne v3, v5, :cond_0

    .line 215
    :cond_11
    :goto_1
    if-eqz v2, :cond_12

    .line 217
    invoke-interface {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    .line 220
    :cond_12
    return v4

    .line 221
    :goto_2
    if-eqz v2, :cond_13

    .line 223
    invoke-interface {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    .line 226
    :cond_13
    throw p1
.end method


# virtual methods
.method public applicationProtocol()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->engine()Ljavax/net/ssl/SSLEngine;

    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolAccessor;

    .line 7
    if-nez v1, :cond_0

    .line 9
    const/4 v0, 0x0

    .line 10
    return-object v0

    .line 11
    :cond_0
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolAccessor;

    .line 13
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolAccessor;->getNegotiatedApplicationProtocol()Ljava/lang/String;

    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method public bind(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->bind(Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 4
    return-void
.end method

.method public channelActive(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->setOpensslEngineSocketFd(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)V

    .line 8
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->startTls:Z

    .line 10
    if-nez v0, :cond_0

    .line 12
    const/4 v0, 0x1

    .line 13
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->startHandshakeProcessing(Z)V

    .line 16
    :cond_0
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireChannelActive()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 19
    return-void
.end method

.method public channelInactive(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->handshakePromise:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;->cause()Ljava/lang/Throwable;

    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-eqz v0, :cond_0

    .line 10
    move v2, v1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    move v2, v0

    .line 14
    :goto_0
    new-instance v5, Ljava/nio/channels/ClosedChannelException;

    .line 16
    invoke-direct {v5}, Ljava/nio/channels/ClosedChannelException;-><init>()V

    .line 19
    const/16 v0, 0x8

    .line 21
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->isStateSet(I)Z

    .line 24
    move-result v3

    .line 25
    if-eqz v3, :cond_1

    .line 27
    iget-object v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->handshakePromise:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 29
    invoke-interface {v3}, Ljava/util/concurrent/Future;->isDone()Z

    .line 32
    move-result v3

    .line 33
    if-nez v3, :cond_1

    .line 35
    const-class v3, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;

    .line 37
    const-string v4, "channelInactive"

    .line 39
    const-string v6, "Connection closed while SSL/TLS handshake was in progress"

    .line 41
    invoke-static {v6, v3, v4}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/StacklessSSLHandshakeException;->newInstance(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/StacklessSSLHandshakeException;

    .line 44
    move-result-object v3

    .line 45
    invoke-static {v5, v3}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ThrowableUtil;->addSuppressed(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 48
    :cond_1
    const/16 v3, 0x20

    .line 50
    invoke-direct {p0, v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->isStateSet(I)Z

    .line 53
    move-result v3

    .line 54
    xor-int/lit8 v6, v3, 0x1

    .line 56
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->isStateSet(I)Z

    .line 59
    move-result v7

    .line 60
    const/4 v8, 0x0

    .line 61
    move-object v3, p0

    .line 62
    move-object v4, p1

    .line 63
    invoke-direct/range {v3 .. v8}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->setHandshakeFailure(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;ZZZ)V

    .line 66
    invoke-direct {p0, v5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->notifyClosePromise(Ljava/lang/Throwable;)V

    .line 69
    :try_start_0
    invoke-super {p0, v4}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->channelInactive(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    :try_end_0
    .catch Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderException; {:try_start_0 .. :try_end_0} :catch_0

    .line 72
    return-void

    .line 73
    :catch_0
    move-exception v0

    .line 74
    move-object p1, v0

    .line 75
    if-eqz v2, :cond_2

    .line 77
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 80
    move-result-object v0

    .line 81
    instance-of v0, v0, Ljavax/net/ssl/SSLException;

    .line 83
    if-eqz v0, :cond_2

    .line 85
    return-void

    .line 86
    :cond_2
    throw p1
.end method

.method public channelReadComplete(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->channelReadComplete0(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 4
    return-void
.end method

.method public close()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->closeOutbound()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object v0

    return-object v0
.end method

.method public close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->closeOutbound(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    const/4 v0, 0x0

    .line 3
    invoke-direct {p0, p1, p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->closeOutboundAndChannel(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Z)V

    return-void
.end method

.method public closeOutbound()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->newPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->closeOutbound(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object v0

    return-object v0
.end method

.method public closeOutbound(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 2

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    move-result-object v1

    invoke-interface {v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;->inEventLoop()Z

    move-result v1

    if-eqz v1, :cond_0

    .line 4
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->closeOutbound0(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    return-object p1

    .line 5
    :cond_0
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    move-result-object v0

    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$1;

    invoke-direct {v1, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$1;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-object p1
.end method

.method public connect(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->connect(Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 4
    return-void
.end method

.method protected decode(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/net/ssl/SSLException;
        }
    .end annotation

    .prologue
    .line 1
    const/16 p3, 0x80

    .line 3
    invoke-direct {p0, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->isStateSet(I)Z

    .line 6
    move-result p3

    .line 7
    if-eqz p3, :cond_0

    .line 9
    return-void

    .line 10
    :cond_0
    iget-boolean p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->jdkCompatibilityMode:Z

    .line 12
    if-eqz p3, :cond_1

    .line 14
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->decodeJdkCompatible(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 17
    return-void

    .line 18
    :cond_1
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->decodeNonJdkCompatible(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 21
    return-void
.end method

.method public deregister(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->deregister(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 4
    return-void
.end method

.method public disconnect(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->closeOutboundAndChannel(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Z)V

    .line 5
    return-void
.end method

.method public engine()Ljavax/net/ssl/SSLEngine;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->engine:Ljavax/net/ssl/SSLEngine;

    .line 3
    return-object v0
.end method

.method public exceptionCaught(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->ignoreException(Ljava/lang/Throwable;)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 7
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 9
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->isDebugEnabled()Z

    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 15
    const-string v1, "{} Swallowing a harmless \'connection reset by peer / broken pipe\' error that occurred while writing close_notify in response to the peer\'s close_notify"

    .line 17
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 20
    move-result-object v2

    .line 21
    invoke-interface {v0, v1, v2, p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 24
    :cond_0
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 27
    move-result-object p2

    .line 28
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->isActive()Z

    .line 31
    move-result p2

    .line 32
    if-eqz p2, :cond_1

    .line 34
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->close()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 37
    :cond_1
    return-void

    .line 38
    :cond_2
    invoke-interface {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireExceptionCaught(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 41
    return-void
.end method

.method public flush(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->startTls:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->isStateSet(I)Z

    move-result v1

    if-nez v1, :cond_0

    .line 2
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->setState(I)V

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->pendingUnencryptedWrites:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslHandlerCoalescingBufferQueue;

    invoke-virtual {v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractCoalescingBufferQueue;->writeAndRemoveAll(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 4
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->forceFlush(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 5
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->startHandshakeProcessing(Z)V

    return-void

    :cond_0
    const/16 v0, 0x80

    .line 6
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->isStateSet(I)Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_0

    .line 7
    :cond_1
    :try_start_0
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->wrapAndFlush(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception v0

    .line 8
    invoke-direct {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->setHandshakeFailure(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;)V

    .line 9
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->throwException(Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method

.method public final getCloseNotifyFlushTimeoutMillis()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->closeNotifyFlushTimeoutMillis:J

    .line 3
    return-wide v0
.end method

.method public final getCloseNotifyReadTimeoutMillis()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->closeNotifyReadTimeoutMillis:J

    .line 3
    return-wide v0
.end method

.method public getCloseNotifyTimeoutMillis()J
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->getCloseNotifyFlushTimeoutMillis()J

    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public getHandshakeTimeoutMillis()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->handshakeTimeoutMillis:J

    .line 3
    return-wide v0
.end method

.method public handlerAdded(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 3
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 6
    move-result-object p1

    .line 7
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslHandlerCoalescingBufferQueue;

    .line 9
    const/16 v1, 0x10

    .line 11
    invoke-direct {v0, p0, p1, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslHandlerCoalescingBufferQueue;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;I)V

    .line 14
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->pendingUnencryptedWrites:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslHandlerCoalescingBufferQueue;

    .line 16
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->setOpensslEngineSocketFd(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)V

    .line 19
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 21
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->config()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;

    .line 24
    move-result-object v2

    .line 25
    sget-object v3, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->TCP_FASTOPEN_CONNECT:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 27
    invoke-interface {v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;->getOption(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;)Ljava/lang/Object;

    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v0, v2}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    .line 34
    move-result v0

    .line 35
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->isActive()Z

    .line 38
    move-result v2

    .line 39
    if-nez v2, :cond_0

    .line 41
    if-eqz v0, :cond_2

    .line 43
    :cond_0
    invoke-direct {p0, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->startHandshakeProcessing(Z)V

    .line 46
    if-eqz v0, :cond_2

    .line 48
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->unsafe()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;

    .line 51
    move-result-object p1

    .line 52
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;->outboundBuffer()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;

    .line 55
    move-result-object p1

    .line 56
    if-eqz p1, :cond_1

    .line 58
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->totalPendingWriteBytes()J

    .line 61
    move-result-wide v2

    .line 62
    const-wide/16 v4, 0x0

    .line 64
    cmp-long p1, v2, v4

    .line 66
    if-lez p1, :cond_2

    .line 68
    :cond_1
    invoke-direct {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->setState(I)V

    .line 71
    :cond_2
    return-void
.end method

.method public handlerRemoved0(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->pendingUnencryptedWrites:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslHandlerCoalescingBufferQueue;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractCoalescingBufferQueue;->isEmpty()Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->pendingUnencryptedWrites:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslHandlerCoalescingBufferQueue;

    .line 13
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;

    .line 15
    const-string v2, "Pending write on removal of SslHandler"

    .line 17
    invoke-direct {v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;-><init>(Ljava/lang/String;)V

    .line 20
    invoke-virtual {v0, p1, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractCoalescingBufferQueue;->releaseAndFailAll(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;Ljava/lang/Throwable;)V

    .line 23
    goto :goto_0

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    :goto_0
    const/4 v0, 0x0

    .line 27
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->pendingUnencryptedWrites:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslHandlerCoalescingBufferQueue;

    .line 29
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->handshakePromise:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 31
    invoke-interface {v1}, Ljava/util/concurrent/Future;->isDone()Z

    .line 34
    move-result v1

    .line 35
    if-nez v1, :cond_1

    .line 37
    new-instance v0, Ljavax/net/ssl/SSLHandshakeException;

    .line 39
    const-string v1, "SslHandler removed before handshake completed"

    .line 41
    invoke-direct {v0, v1}, Ljavax/net/ssl/SSLHandshakeException;-><init>(Ljava/lang/String;)V

    .line 44
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->handshakePromise:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 46
    invoke-interface {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;->tryFailure(Ljava/lang/Throwable;)Z

    .line 49
    move-result v1

    .line 50
    if-eqz v1, :cond_1

    .line 52
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandshakeCompletionEvent;

    .line 54
    invoke-direct {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandshakeCompletionEvent;-><init>(Ljava/lang/Throwable;)V

    .line 57
    invoke-interface {p1, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireUserEventTriggered(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 60
    :cond_1
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->sslClosePromise:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$LazyChannelPromise;

    .line 62
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise;->isDone()Z

    .line 65
    move-result p1

    .line 66
    if-nez p1, :cond_3

    .line 68
    if-nez v0, :cond_2

    .line 70
    new-instance v0, Ljavax/net/ssl/SSLException;

    .line 72
    const-string p1, "SslHandler removed before SSLEngine was closed"

    .line 74
    invoke-direct {v0, p1}, Ljavax/net/ssl/SSLException;-><init>(Ljava/lang/String;)V

    .line 77
    :cond_2
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->notifyClosePromise(Ljava/lang/Throwable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 80
    :cond_3
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->engine:Ljavax/net/ssl/SSLEngine;

    .line 82
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCountUtil;->release(Ljava/lang/Object;)Z

    .line 85
    return-void

    .line 86
    :goto_1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->engine:Ljavax/net/ssl/SSLEngine;

    .line 88
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCountUtil;->release(Ljava/lang/Object;)Z

    .line 91
    throw p1
.end method

.method public handshakeFuture()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->handshakePromise:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 3
    return-object v0
.end method

.method public read(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->handshakePromise:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/Future;->isDone()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    const/4 v0, 0x4

    .line 10
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->setState(I)V

    .line 13
    :cond_0
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->read()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 16
    return-void
.end method

.method public renegotiate()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    if-eqz v0, :cond_0

    .line 2
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    move-result-object v0

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;->newPromise()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->renegotiate(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    move-result-object v0

    return-object v0

    .line 3
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    throw v0
.end method

.method public renegotiate(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise<",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;",
            ">;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;",
            ">;"
        }
    .end annotation

    .prologue
    .line 4
    const-string v0, "promise"

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 5
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    if-eqz v0, :cond_1

    .line 6
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    move-result-object v0

    .line 7
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;->inEventLoop()Z

    move-result v1

    if-nez v1, :cond_0

    .line 8
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$6;

    invoke-direct {v1, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$6;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-object p1

    .line 9
    :cond_0
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->renegotiateOnEventLoop(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;)V

    return-object p1

    .line 10
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    throw p1
.end method

.method public final setCloseNotifyFlushTimeout(JLjava/util/concurrent/TimeUnit;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p3, p1, p2}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 4
    move-result-wide p1

    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->setCloseNotifyFlushTimeoutMillis(J)V

    .line 8
    return-void
.end method

.method public final setCloseNotifyFlushTimeoutMillis(J)V
    .locals 1

    .prologue
    .line 1
    const-string v0, "closeNotifyFlushTimeoutMillis"

    .line 3
    invoke-static {p1, p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkPositiveOrZero(JLjava/lang/String;)J

    .line 6
    move-result-wide p1

    .line 7
    iput-wide p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->closeNotifyFlushTimeoutMillis:J

    .line 9
    return-void
.end method

.method public final setCloseNotifyReadTimeout(JLjava/util/concurrent/TimeUnit;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p3, p1, p2}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 4
    move-result-wide p1

    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->setCloseNotifyReadTimeoutMillis(J)V

    .line 8
    return-void
.end method

.method public final setCloseNotifyReadTimeoutMillis(J)V
    .locals 1

    .prologue
    .line 1
    const-string v0, "closeNotifyReadTimeoutMillis"

    .line 3
    invoke-static {p1, p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkPositiveOrZero(JLjava/lang/String;)J

    .line 6
    move-result-wide p1

    .line 7
    iput-wide p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->closeNotifyReadTimeoutMillis:J

    .line 9
    return-void
.end method

.method public setCloseNotifyTimeout(JLjava/util/concurrent/TimeUnit;)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->setCloseNotifyFlushTimeout(JLjava/util/concurrent/TimeUnit;)V

    .line 4
    return-void
.end method

.method public setCloseNotifyTimeoutMillis(J)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->setCloseNotifyFlushTimeoutMillis(J)V

    .line 4
    return-void
.end method

.method public setHandshakeTimeout(JLjava/util/concurrent/TimeUnit;)V
    .locals 1

    .prologue
    .line 1
    const-string v0, "unit"

    .line 3
    invoke-static {p3, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    invoke-virtual {p3, p1, p2}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 9
    move-result-wide p1

    .line 10
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->setHandshakeTimeoutMillis(J)V

    .line 13
    return-void
.end method

.method public setHandshakeTimeoutMillis(J)V
    .locals 1

    .prologue
    .line 1
    const-string v0, "handshakeTimeoutMillis"

    .line 3
    invoke-static {p1, p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkPositiveOrZero(JLjava/lang/String;)J

    .line 6
    move-result-wide p1

    .line 7
    iput-wide p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->handshakeTimeoutMillis:J

    .line 9
    return-void
.end method

.method public final setWrapDataSize(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->wrapDataSize:I

    .line 3
    return-void
.end method

.method public sslCloseFuture()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->sslClosePromise:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$LazyChannelPromise;

    .line 3
    return-object v0
.end method

.method public write(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    instance-of p1, p2, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 3
    if-nez p1, :cond_0

    .line 5
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/UnsupportedMessageTypeException;

    .line 7
    const-class v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    filled-new-array {v0}, [Ljava/lang/Class;

    .line 12
    move-result-object v0

    .line 13
    invoke-direct {p1, p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/UnsupportedMessageTypeException;-><init>(Ljava/lang/Object;[Ljava/lang/Class;)V

    .line 16
    invoke-static {p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCountUtil;->safeRelease(Ljava/lang/Object;)V

    .line 19
    invoke-interface {p3, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;->setFailure(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 22
    return-void

    .line 23
    :cond_0
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->pendingUnencryptedWrites:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslHandlerCoalescingBufferQueue;

    .line 25
    if-nez p1, :cond_1

    .line 27
    invoke-static {p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCountUtil;->safeRelease(Ljava/lang/Object;)V

    .line 30
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->newPendingWritesNullException()Ljava/lang/IllegalStateException;

    .line 33
    move-result-object p1

    .line 34
    invoke-interface {p3, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;->setFailure(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 37
    return-void

    .line 38
    :cond_1
    check-cast p2, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 40
    invoke-virtual {p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractCoalescingBufferQueue;->add(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 43
    return-void
.end method

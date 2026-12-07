.class public final Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;
.super Ljava/lang/Object;
.source "EpollEventArray.java"


# static fields
.field private static final EPOLL_DATA_OFFSET:I

.field private static final EPOLL_EVENT_SIZE:I


# instance fields
.field private length:I

.field private memory:Ljava/nio/ByteBuffer;

.field private memoryAddress:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->sizeofEpollEvent()I

    .line 4
    move-result v0

    .line 5
    sput v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;->EPOLL_EVENT_SIZE:I

    .line 7
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->offsetofEpollData()I

    .line 10
    move-result v0

    .line 11
    sput v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;->EPOLL_DATA_OFFSET:I

    .line 13
    return-void
.end method

.method constructor <init>(I)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x1

    .line 5
    if-lt p1, v0, :cond_0

    .line 7
    iput p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;->length:I

    .line 9
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;->calculateBufferCapacity(I)I

    .line 12
    move-result p1

    .line 13
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Buffer;->allocateDirectWithNativeOrder(I)Ljava/nio/ByteBuffer;

    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;->memory:Ljava/nio/ByteBuffer;

    .line 19
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Buffer;->memoryAddress(Ljava/nio/ByteBuffer;)J

    .line 22
    move-result-wide v0

    .line 23
    iput-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;->memoryAddress:J

    .line 25
    return-void

    .line 26
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 28
    const-string v1, "length must be >= 1 but was "

    .line 30
    invoke-static {v1, p1}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 33
    move-result-object p1

    .line 34
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 37
    throw v0
.end method

.method private static calculateBufferCapacity(I)I
    .locals 1

    .prologue
    .line 1
    sget v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;->EPOLL_EVENT_SIZE:I

    .line 3
    mul-int/2addr p0, v0

    .line 4
    return p0
.end method

.method private getInt(II)I
    .locals 4

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->hasUnsafe()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    int-to-long v0, p1

    .line 8
    sget p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;->EPOLL_EVENT_SIZE:I

    .line 10
    int-to-long v2, p1

    .line 11
    mul-long/2addr v0, v2

    .line 12
    iget-wide v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;->memoryAddress:J

    .line 14
    add-long/2addr v2, v0

    .line 15
    int-to-long p1, p2

    .line 16
    add-long/2addr v2, p1

    .line 17
    invoke-static {v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->getInt(J)I

    .line 20
    move-result p1

    .line 21
    return p1

    .line 22
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;->memory:Ljava/nio/ByteBuffer;

    .line 24
    sget v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;->EPOLL_EVENT_SIZE:I

    .line 26
    mul-int/2addr p1, v1

    .line 27
    add-int/2addr p1, p2

    .line 28
    invoke-virtual {v0, p1}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 31
    move-result p1

    .line 32
    return p1
.end method


# virtual methods
.method events(I)I
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;->getInt(II)I

    .line 5
    move-result p1

    .line 6
    return p1
.end method

.method fd(I)I
    .locals 1

    .prologue
    .line 1
    sget v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;->EPOLL_DATA_OFFSET:I

    .line 3
    invoke-direct {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;->getInt(II)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method free()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;->memory:Ljava/nio/ByteBuffer;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Buffer;->free(Ljava/nio/ByteBuffer;)V

    .line 6
    const-wide/16 v0, 0x0

    .line 8
    iput-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;->memoryAddress:J

    .line 10
    return-void
.end method

.method increase()V
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;->length:I

    .line 3
    shl-int/lit8 v0, v0, 0x1

    .line 5
    iput v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;->length:I

    .line 7
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;->calculateBufferCapacity(I)I

    .line 10
    move-result v0

    .line 11
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Buffer;->allocateDirectWithNativeOrder(I)Ljava/nio/ByteBuffer;

    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;->memory:Ljava/nio/ByteBuffer;

    .line 17
    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Buffer;->free(Ljava/nio/ByteBuffer;)V

    .line 20
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;->memory:Ljava/nio/ByteBuffer;

    .line 22
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Buffer;->memoryAddress(Ljava/nio/ByteBuffer;)J

    .line 25
    move-result-wide v0

    .line 26
    iput-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;->memoryAddress:J

    .line 28
    return-void
.end method

.method length()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;->length:I

    .line 3
    return v0
.end method

.method memoryAddress()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventArray;->memoryAddress:J

    .line 3
    return-wide v0
.end method

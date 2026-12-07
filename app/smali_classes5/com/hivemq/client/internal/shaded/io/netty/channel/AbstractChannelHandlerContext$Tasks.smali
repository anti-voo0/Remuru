.class final Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;
.super Ljava/lang/Object;
.source "AbstractChannelHandlerContext.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "Tasks"
.end annotation


# instance fields
.field private final invokeChannelReadCompleteTask:Ljava/lang/Runnable;

.field private final invokeChannelWritableStateChangedTask:Ljava/lang/Runnable;

.field private final invokeFlushTask:Ljava/lang/Runnable;

.field private final invokeReadTask:Ljava/lang/Runnable;

.field private final next:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks$1;

    .line 6
    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks$1;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;)V

    .line 9
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;->invokeChannelReadCompleteTask:Ljava/lang/Runnable;

    .line 11
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks$2;

    .line 13
    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks$2;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;)V

    .line 16
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;->invokeReadTask:Ljava/lang/Runnable;

    .line 18
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks$3;

    .line 20
    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks$3;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;)V

    .line 23
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;->invokeChannelWritableStateChangedTask:Ljava/lang/Runnable;

    .line 25
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks$4;

    .line 27
    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks$4;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;)V

    .line 30
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;->invokeFlushTask:Ljava/lang/Runnable;

    .line 32
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 34
    return-void
.end method

.method static synthetic access$1400(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;)Ljava/lang/Runnable;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;->invokeReadTask:Ljava/lang/Runnable;

    .line 3
    return-object p0
.end method

.method static synthetic access$1500(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;)Ljava/lang/Runnable;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;->invokeFlushTask:Ljava/lang/Runnable;

    .line 3
    return-object p0
.end method

.method static synthetic access$1800(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 3
    return-object p0
.end method

.method static synthetic access$700(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;)Ljava/lang/Runnable;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;->invokeChannelReadCompleteTask:Ljava/lang/Runnable;

    .line 3
    return-object p0
.end method

.method static synthetic access$800(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;)Ljava/lang/Runnable;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$Tasks;->invokeChannelWritableStateChangedTask:Ljava/lang/Runnable;

    .line 3
    return-object p0
.end method

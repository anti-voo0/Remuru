.class final Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;
.source "EmbeddedChannel.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "EmbeddedUnsafe"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;

.field final wrapped:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;


# direct methods
.method private constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;

    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;)V

    .line 2
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe$1;

    invoke-direct {p1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe$1;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe;)V

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe;->wrapped:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;

    return-void
.end method

.method synthetic constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$1;)V
    .locals 0

    .prologue
    .line 3
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel$EmbeddedUnsafe;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/embedded/EmbeddedChannel;)V

    return-void
.end method


# virtual methods
.method public connect(Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->safeSetSuccess(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 4
    return-void
.end method

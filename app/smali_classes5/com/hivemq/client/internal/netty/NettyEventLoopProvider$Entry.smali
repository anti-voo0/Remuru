.class Lcom/hivemq/client/internal/netty/NettyEventLoopProvider$Entry;
.super Ljava/lang/Object;
.source "NettyEventLoopProvider.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/netty/NettyEventLoopProvider;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "Entry"
.end annotation


# instance fields
.field final eventLoopGroup:Lcom/hivemq/client/internal/shaded/io/netty/channel/MultithreadEventLoopGroup;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field referenceCount:I


# direct methods
.method private constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/MultithreadEventLoopGroup;)V
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/MultithreadEventLoopGroup;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    .line 3
    iput v0, p0, Lcom/hivemq/client/internal/netty/NettyEventLoopProvider$Entry;->referenceCount:I

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/netty/NettyEventLoopProvider$Entry;->eventLoopGroup:Lcom/hivemq/client/internal/shaded/io/netty/channel/MultithreadEventLoopGroup;

    return-void
.end method

.method synthetic constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/MultithreadEventLoopGroup;Lcom/hivemq/client/internal/netty/NettyEventLoopProvider$1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/netty/NettyEventLoopProvider$Entry;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/MultithreadEventLoopGroup;)V

    return-void
.end method

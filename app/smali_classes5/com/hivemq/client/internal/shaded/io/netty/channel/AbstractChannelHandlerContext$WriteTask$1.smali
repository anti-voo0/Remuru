.class final Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask$1;
.super Ljava/lang/Object;
.source "AbstractChannelHandlerContext.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$ObjectCreator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$ObjectCreator<",
        "Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;",
        ">;"
    }
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public newObject(Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$Handle;)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$Handle<",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;",
            ">;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;"
        }
    .end annotation

    .prologue
    .line 2
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$Handle;Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$1;)V

    return-object v0
.end method

.method public bridge synthetic newObject(Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$Handle;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask$1;->newObject(Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$Handle;)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$WriteTask;

    move-result-object p1

    return-object p1
.end method

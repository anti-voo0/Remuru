.class public abstract Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageToMessageEncoder;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandlerAdapter;
.source "MessageToMessageEncoder.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<I:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandlerAdapter;"
    }
.end annotation


# instance fields
.field private final matcher:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/TypeParameterMatcher;


# direct methods
.method protected constructor <init>()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandlerAdapter;-><init>()V

    .line 2
    const-class v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageToMessageEncoder;

    const-string v1, "I"

    invoke-static {p0, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/TypeParameterMatcher;->find(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/TypeParameterMatcher;

    move-result-object v0

    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageToMessageEncoder;->matcher:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/TypeParameterMatcher;

    return-void
.end method

.method protected constructor <init>(Ljava/lang/Class;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+TI;>;)V"
        }
    .end annotation

    .prologue
    .line 3
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandlerAdapter;-><init>()V

    .line 4
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/TypeParameterMatcher;->get(Ljava/lang/Class;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/TypeParameterMatcher;

    move-result-object p1

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageToMessageEncoder;->matcher:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/TypeParameterMatcher;

    return-void
.end method

.method private static writePromiseCombiner(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;

    .line 3
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;)V

    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList;->size()I

    .line 14
    move-result v2

    .line 15
    if-ge v1, v2, :cond_0

    .line 17
    invoke-virtual {p1, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList;->getUnsafe(I)Ljava/lang/Object;

    .line 20
    move-result-object v2

    .line 21
    invoke-interface {p0, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->write(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {v0, v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;->add(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;)V

    .line 28
    add-int/lit8 v1, v1, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    invoke-virtual {v0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;->finish(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;)V

    .line 34
    return-void
.end method

.method private static writeVoidPromise(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList;)V
    .locals 3

    .prologue
    .line 1
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->voidPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList;->size()I

    .line 9
    move-result v2

    .line 10
    if-ge v1, v2, :cond_0

    .line 12
    invoke-virtual {p1, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList;->getUnsafe(I)Ljava/lang/Object;

    .line 15
    move-result-object v2

    .line 16
    invoke-interface {p0, v2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->write(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 19
    add-int/lit8 v1, v1, 0x1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    return-void
.end method


# virtual methods
.method public acceptOutboundMessage(Ljava/lang/Object;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageToMessageEncoder;->matcher:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/TypeParameterMatcher;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/TypeParameterMatcher;->match(Ljava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method protected abstract encode(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;Ljava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;",
            "TI;",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method

.method public write(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :try_start_0
    invoke-virtual {p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageToMessageEncoder;->acceptOutboundMessage(Ljava/lang/Object;)Z

    .line 6
    move-result v2

    .line 7
    if-eqz v2, :cond_1

    .line 9
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList;->newInstance()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList;

    .line 12
    move-result-object v1
    :try_end_0
    .catch Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/EncoderException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 13
    :try_start_1
    invoke-virtual {p0, p1, p2, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageToMessageEncoder;->encode(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;Ljava/util/List;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception v2

    .line 18
    :try_start_2
    invoke-static {p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCountUtil;->safeRelease(Ljava/lang/Object;)V

    .line 21
    invoke-static {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->throwException(Ljava/lang/Throwable;)V

    .line 24
    :goto_0
    invoke-static {p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCountUtil;->release(Ljava/lang/Object;)Z

    .line 27
    invoke-virtual {v1}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 30
    move-result p2

    .line 31
    if-nez p2, :cond_0

    .line 33
    goto :goto_1

    .line 34
    :cond_0
    new-instance p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/EncoderException;

    .line 36
    new-instance v2, Ljava/lang/StringBuilder;

    .line 38
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 41
    invoke-static {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/StringUtil;->simpleClassName(Ljava/lang/Object;)Ljava/lang/String;

    .line 44
    move-result-object v3

    .line 45
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    const-string v3, " must produce at least one message."

    .line 50
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    move-result-object v2

    .line 57
    invoke-direct {p2, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/EncoderException;-><init>(Ljava/lang/String;)V

    .line 60
    throw p2

    .line 61
    :catchall_1
    move-exception p2

    .line 62
    goto :goto_5

    .line 63
    :catch_0
    move-exception p2

    .line 64
    goto :goto_6

    .line 65
    :cond_1
    invoke-interface {p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->write(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    :try_end_2
    .catch Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/EncoderException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 68
    :goto_1
    if-eqz v1, :cond_5

    .line 70
    :try_start_3
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList;->size()I

    .line 73
    move-result p2

    .line 74
    add-int/lit8 p2, p2, -0x1

    .line 76
    if-nez p2, :cond_2

    .line 78
    invoke-virtual {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList;->getUnsafe(I)Ljava/lang/Object;

    .line 81
    move-result-object p2

    .line 82
    invoke-interface {p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->write(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 85
    goto :goto_2

    .line 86
    :catchall_2
    move-exception p1

    .line 87
    goto :goto_3

    .line 88
    :cond_2
    if-lez p2, :cond_4

    .line 90
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->voidPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 93
    move-result-object p2

    .line 94
    if-ne p3, p2, :cond_3

    .line 96
    invoke-static {p1, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageToMessageEncoder;->writeVoidPromise(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList;)V

    .line 99
    goto :goto_2

    .line 100
    :cond_3
    invoke-static {p1, v1, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageToMessageEncoder;->writePromiseCombiner(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 103
    :cond_4
    :goto_2
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList;->recycle()V

    .line 106
    goto :goto_4

    .line 107
    :goto_3
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList;->recycle()V

    .line 110
    throw p1

    .line 111
    :cond_5
    :goto_4
    return-void

    .line 112
    :goto_5
    :try_start_4
    new-instance v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/EncoderException;

    .line 114
    invoke-direct {v2, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/EncoderException;-><init>(Ljava/lang/Throwable;)V

    .line 117
    throw v2

    .line 118
    :catchall_3
    move-exception p2

    .line 119
    goto :goto_7

    .line 120
    :goto_6
    throw p2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 121
    :goto_7
    if-eqz v1, :cond_9

    .line 123
    :try_start_5
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList;->size()I

    .line 126
    move-result v2

    .line 127
    add-int/lit8 v2, v2, -0x1

    .line 129
    if-eqz v2, :cond_7

    .line 131
    if-lez v2, :cond_8

    .line 133
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->voidPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 136
    move-result-object v0

    .line 137
    if-ne p3, v0, :cond_6

    .line 139
    invoke-static {p1, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageToMessageEncoder;->writeVoidPromise(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList;)V

    .line 142
    goto :goto_8

    .line 143
    :catchall_4
    move-exception p1

    .line 144
    goto :goto_9

    .line 145
    :cond_6
    invoke-static {p1, v1, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageToMessageEncoder;->writePromiseCombiner(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 148
    goto :goto_8

    .line 149
    :cond_7
    invoke-virtual {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList;->getUnsafe(I)Ljava/lang/Object;

    .line 152
    move-result-object v0

    .line 153
    invoke-interface {p1, v0, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->write(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 156
    :cond_8
    :goto_8
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList;->recycle()V

    .line 159
    goto :goto_a

    .line 160
    :goto_9
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList;->recycle()V

    .line 163
    throw p1

    .line 164
    :cond_9
    :goto_a
    throw p2
.end method

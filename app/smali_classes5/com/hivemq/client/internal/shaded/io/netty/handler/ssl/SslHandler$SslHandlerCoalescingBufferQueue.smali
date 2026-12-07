.class final Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslHandlerCoalescingBufferQueue;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractCoalescingBufferQueue;
.source "SslHandler.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "SslHandlerCoalescingBufferQueue"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;I)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslHandlerCoalescingBufferQueue;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;

    .line 3
    invoke-direct {p0, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractCoalescingBufferQueue;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;I)V

    .line 6
    return-void
.end method


# virtual methods
.method protected compose(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslHandlerCoalescingBufferQueue;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;

    .line 3
    iget v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->wrapDataSize:I

    .line 5
    instance-of v1, p2, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 7
    if-eqz v1, :cond_2

    .line 9
    check-cast p2, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 11
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->numComponents()I

    .line 14
    move-result p1

    .line 15
    const/4 v1, 0x1

    .line 16
    if-eqz p1, :cond_1

    .line 18
    sub-int/2addr p1, v1

    .line 19
    invoke-virtual {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->internalComponent(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 22
    move-result-object p1

    .line 23
    invoke-static {p1, p3, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$2800(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Z

    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_0

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    return-object p2

    .line 31
    :cond_1
    :goto_0
    invoke-virtual {p2, v1, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->addComponent(ZLcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 34
    return-object p2

    .line 35
    :cond_2
    invoke-static {p2, p3, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$2800(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)Z

    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_3

    .line 41
    return-object p2

    .line 42
    :cond_3
    invoke-virtual {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractCoalescingBufferQueue;->copyAndCompose(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 45
    move-result-object p1

    .line 46
    return-object p1
.end method

.method protected composeFirst(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    instance-of v0, p2, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    check-cast p2, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslHandlerCoalescingBufferQueue;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;

    .line 9
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$2900(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;

    .line 12
    move-result-object v0

    .line 13
    iget-boolean v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;->wantsDirectBuffer:Z

    .line 15
    if-eqz v0, :cond_0

    .line 17
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->readableBytes()I

    .line 20
    move-result v0

    .line 21
    invoke-interface {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;->directBuffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 24
    move-result-object p1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->readableBytes()I

    .line 29
    move-result v0

    .line 30
    invoke-interface {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;->heapBuffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 33
    move-result-object p1

    .line 34
    :goto_0
    :try_start_0
    invoke-virtual {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    goto :goto_1

    .line 38
    :catchall_0
    move-exception v0

    .line 39
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    .line 42
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->throwException(Ljava/lang/Throwable;)V

    .line 45
    :goto_1
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractReferenceCountedByteBuf;->release()Z

    .line 48
    return-object p1

    .line 49
    :cond_1
    return-object p2
.end method

.method protected removeEmptyValue()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.class public Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;
.super Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;
.source "BinaryWebSocketFrame.java"


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/Unpooled;->buffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    return-void
.end method

.method public constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    return-void
.end method

.method public constructor <init>(ZILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V
    .locals 0

    .prologue
    .line 3
    invoke-direct {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;-><init>(ZILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic copy()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;->copy()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;

    move-result-object v0

    return-object v0
.end method

.method public copy()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;
    .locals 1

    .prologue
    .line 3
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;->copy()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;

    move-result-object v0

    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;

    return-object v0
.end method

.method public bridge synthetic copy()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;
    .locals 1

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;->copy()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic duplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;->duplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;

    move-result-object v0

    return-object v0
.end method

.method public duplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;
    .locals 1

    .prologue
    .line 3
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;->duplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;

    move-result-object v0

    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;

    return-object v0
.end method

.method public bridge synthetic duplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;
    .locals 1

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;->duplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;->replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;

    move-result-object p1

    return-object p1
.end method

.method public replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;
    .locals 3

    .prologue
    .line 3
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;

    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;->isFinalFragment()Z

    move-result v1

    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;->rsv()I

    move-result v2

    invoke-direct {v0, v1, v2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;-><init>(ZILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    return-object v0
.end method

.method public bridge synthetic replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;->replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic retain()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;->retain()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic retain(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;->retain(I)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;

    move-result-object p1

    return-object p1
.end method

.method public retain()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;
    .locals 0

    .prologue
    .line 7
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;->retain()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;

    return-object p0
.end method

.method public retain(I)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;
    .locals 0

    .prologue
    .line 8
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;->retain(I)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;

    return-object p0
.end method

.method public bridge synthetic retain()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;
    .locals 1

    .prologue
    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;->retain()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic retain(I)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;
    .locals 0

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;->retain(I)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic retain()Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 1

    .prologue
    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;->retain()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic retain(I)Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 0

    .prologue
    .line 6
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;->retain(I)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;->retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;

    move-result-object v0

    return-object v0
.end method

.method public retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;
    .locals 1

    .prologue
    .line 3
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;->retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;

    move-result-object v0

    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;

    return-object v0
.end method

.method public bridge synthetic retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;
    .locals 1

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;->retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic touch()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;->touch()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;->touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;

    move-result-object p1

    return-object p1
.end method

.method public touch()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;
    .locals 0

    .prologue
    .line 7
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;->touch()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;

    return-object p0
.end method

.method public touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;
    .locals 0

    .prologue
    .line 8
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;->touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;

    return-object p0
.end method

.method public bridge synthetic touch()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;
    .locals 1

    .prologue
    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;->touch()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;
    .locals 0

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;->touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic touch()Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 1

    .prologue
    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;->touch()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 0

    .prologue
    .line 6
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;->touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;

    move-result-object p1

    return-object p1
.end method

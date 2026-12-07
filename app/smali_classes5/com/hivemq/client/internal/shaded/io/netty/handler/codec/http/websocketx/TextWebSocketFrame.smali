.class public Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;
.super Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;
.source "TextWebSocketFrame.java"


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
    .line 3
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 2
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;->fromText(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    return-void
.end method

.method public constructor <init>(ZILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V
    .locals 0

    .prologue
    .line 5
    invoke-direct {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;-><init>(ZILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    return-void
.end method

.method public constructor <init>(ZILjava/lang/String;)V
    .locals 0

    .prologue
    .line 4
    invoke-static {p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;->fromText(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p3

    invoke-direct {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;-><init>(ZILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    return-void
.end method

.method private static fromText(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    if-eqz p0, :cond_1

    .line 3
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/CharsetUtil;->UTF_8:Ljava/nio/charset/Charset;

    .line 12
    invoke-static {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/Unpooled;->copiedBuffer(Ljava/lang/CharSequence;Ljava/nio/charset/Charset;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :cond_1
    :goto_0
    sget-object p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/Unpooled;->EMPTY_BUFFER:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 19
    return-object p0
.end method


# virtual methods
.method public bridge synthetic copy()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;->copy()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;

    move-result-object v0

    return-object v0
.end method

.method public copy()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;
    .locals 1

    .prologue
    .line 3
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;->copy()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;

    move-result-object v0

    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;

    return-object v0
.end method

.method public bridge synthetic copy()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;
    .locals 1

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;->copy()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic duplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;->duplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;

    move-result-object v0

    return-object v0
.end method

.method public duplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;
    .locals 1

    .prologue
    .line 3
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;->duplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;

    move-result-object v0

    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;

    return-object v0
.end method

.method public bridge synthetic duplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;
    .locals 1

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;->duplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;->replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;

    move-result-object p1

    return-object p1
.end method

.method public replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;
    .locals 3

    .prologue
    .line 3
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;

    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;->isFinalFragment()Z

    move-result v1

    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;->rsv()I

    move-result v2

    invoke-direct {v0, v1, v2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;-><init>(ZILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    return-object v0
.end method

.method public bridge synthetic replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;->replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic retain()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;->retain()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic retain(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;->retain(I)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;

    move-result-object p1

    return-object p1
.end method

.method public retain()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;
    .locals 0

    .prologue
    .line 7
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;->retain()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;

    return-object p0
.end method

.method public retain(I)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;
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
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;->retain()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic retain(I)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;
    .locals 0

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;->retain(I)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic retain()Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 1

    .prologue
    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;->retain()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic retain(I)Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 0

    .prologue
    .line 6
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;->retain(I)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;->retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;

    move-result-object v0

    return-object v0
.end method

.method public retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;
    .locals 1

    .prologue
    .line 3
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;->retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;

    move-result-object v0

    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;

    return-object v0
.end method

.method public bridge synthetic retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;
    .locals 1

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;->retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;

    move-result-object v0

    return-object v0
.end method

.method public text()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/DefaultByteBufHolder;->content()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/util/CharsetUtil;->UTF_8:Ljava/nio/charset/Charset;

    .line 7
    invoke-virtual {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->toString(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public bridge synthetic touch()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;->touch()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;->touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;

    move-result-object p1

    return-object p1
.end method

.method public touch()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;
    .locals 0

    .prologue
    .line 7
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;->touch()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;

    return-object p0
.end method

.method public touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;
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
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;->touch()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;
    .locals 0

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;->touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic touch()Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 1

    .prologue
    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;->touch()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 0

    .prologue
    .line 6
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;->touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;

    move-result-object p1

    return-object p1
.end method

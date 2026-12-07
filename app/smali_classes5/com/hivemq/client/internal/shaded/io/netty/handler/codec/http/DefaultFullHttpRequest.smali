.class public Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;
.super Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultHttpRequest;
.source "DefaultFullHttpRequest.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;


# instance fields
.field private final content:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

.field private hash:I

.field private final trailingHeader:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;


# direct methods
.method public constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMethod;Ljava/lang/String;)V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/Unpooled;->buffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    invoke-direct {p0, p1, p2, p3, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMethod;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    return-void
.end method

.method public constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMethod;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V
    .locals 6

    .prologue
    const/4 v5, 0x1

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    .line 2
    invoke-direct/range {v0 .. v5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMethod;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Z)V

    return-void
.end method

.method public constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMethod;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;)V
    .locals 0

    .prologue
    .line 7
    invoke-direct {p0, p1, p2, p3, p5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultHttpRequest;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMethod;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;)V

    .line 8
    const-string p1, "content"

    invoke-static {p4, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->content:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    const-string p1, "trailingHeader"

    invoke-static {p6, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->trailingHeader:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    return-void
.end method

.method public constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMethod;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Z)V
    .locals 0

    .prologue
    .line 4
    invoke-direct {p0, p1, p2, p3, p5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultHttpRequest;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMethod;Ljava/lang/String;Z)V

    .line 5
    const-string p1, "content"

    invoke-static {p4, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->content:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 6
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultHttpHeaders;

    invoke-direct {p1, p5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultHttpHeaders;-><init>(Z)V

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->trailingHeader:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    return-void
.end method

.method public constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMethod;Ljava/lang/String;Z)V
    .locals 7

    .prologue
    const/4 v0, 0x0

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/Unpooled;->buffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v5

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move v6, p4

    invoke-direct/range {v1 .. v6}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMethod;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Z)V

    return-void
.end method


# virtual methods
.method public content()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->content:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 3
    return-object v0
.end method

.method public bridge synthetic copy()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->copy()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic copy()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpMessage;
    .locals 1

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->copy()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;

    move-result-object v0

    return-object v0
.end method

.method public copy()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;
    .locals 1

    .prologue
    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->content()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->copy()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic copy()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContent;
    .locals 1

    .prologue
    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->copy()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic copy()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;
    .locals 1

    .prologue
    .line 4
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->copy()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic duplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->duplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic duplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpMessage;
    .locals 1

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->duplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;

    move-result-object v0

    return-object v0
.end method

.method public duplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;
    .locals 1

    .prologue
    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->content()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->duplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic duplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContent;
    .locals 1

    .prologue
    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->duplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic duplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;
    .locals 1

    .prologue
    .line 4
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->duplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;

    move-result-object v0

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3

    .prologue
    .line 1
    instance-of v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;

    .line 9
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultHttpRequest;->equals(Ljava/lang/Object;)Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 15
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->content()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->content()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {v0, v2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->equals(Ljava/lang/Object;)Z

    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_1

    .line 29
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->trailingHeaders()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->trailingHeaders()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 40
    move-result p1

    .line 41
    if-eqz p1, :cond_1

    .line 43
    const/4 p1, 0x1

    .line 44
    return p1

    .line 45
    :cond_1
    return v1
.end method

.method public hashCode()I
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->hash:I

    .line 3
    if-nez v0, :cond_1

    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->content()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufUtil;->isAccessible(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Z

    .line 12
    move-result v0

    .line 13
    const/16 v1, 0x1f

    .line 15
    if-eqz v0, :cond_0

    .line 17
    :try_start_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->content()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->hashCode()I

    .line 24
    move-result v0
    :try_end_0
    .catch Lcom/hivemq/client/internal/shaded/io/netty/util/IllegalReferenceCountException; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    add-int/2addr v0, v1

    .line 26
    goto :goto_0

    .line 27
    :catch_0
    :cond_0
    move v0, v1

    .line 28
    :goto_0
    mul-int/2addr v0, v1

    .line 29
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->trailingHeaders()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 36
    move-result v2

    .line 37
    add-int/2addr v2, v0

    .line 38
    mul-int/2addr v2, v1

    .line 39
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultHttpRequest;->hashCode()I

    .line 42
    move-result v0

    .line 43
    add-int/2addr v2, v0

    .line 44
    iput v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->hash:I

    .line 46
    return v2

    .line 47
    :cond_1
    return v0
.end method

.method public refCnt()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->content:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->refCnt()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public release()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->content:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    move-result v0

    return v0
.end method

.method public release(I)Z
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->content:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release(I)Z

    move-result p1

    return p1
.end method

.method public bridge synthetic replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpMessage;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;

    move-result-object p1

    return-object p1
.end method

.method public replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;
    .locals 7

    .prologue
    .line 5
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;

    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultHttpMessage;->protocolVersion()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;

    move-result-object v1

    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultHttpRequest;->method()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMethod;

    move-result-object v2

    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultHttpRequest;->uri()Ljava/lang/String;

    move-result-object v3

    .line 6
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultHttpMessage;->headers()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    move-result-object v4

    invoke-virtual {v4}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;->copy()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    move-result-object v5

    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->trailingHeaders()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    move-result-object v4

    invoke-virtual {v4}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;->copy()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    move-result-object v6

    move-object v4, p1

    invoke-direct/range {v0 .. v6}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMethod;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;)V

    .line 7
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultHttpObject;->decoderResult()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;

    move-result-object p1

    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResultProvider;->setDecoderResult(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;)V

    return-object v0
.end method

.method public bridge synthetic replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContent;
    .locals 0

    .prologue
    .line 3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;
    .locals 0

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic retain()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->retain()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic retain(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->retain(I)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic retain()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpMessage;
    .locals 1

    .prologue
    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->retain()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic retain(I)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpMessage;
    .locals 0

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->retain(I)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;

    move-result-object p1

    return-object p1
.end method

.method public retain()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;
    .locals 1

    .prologue
    .line 11
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->content:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->retain()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    return-object p0
.end method

.method public retain(I)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;
    .locals 1

    .prologue
    .line 12
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->content:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->retain(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    return-object p0
.end method

.method public bridge synthetic retain()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContent;
    .locals 1

    .prologue
    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->retain()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic retain(I)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContent;
    .locals 0

    .prologue
    .line 6
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->retain(I)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic retain()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;
    .locals 1

    .prologue
    .line 7
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->retain()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic retain(I)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;
    .locals 0

    .prologue
    .line 8
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->retain(I)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic retain()Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 1

    .prologue
    .line 9
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->retain()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic retain(I)Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 0

    .prologue
    .line 10
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->retain(I)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpMessage;
    .locals 1

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;

    move-result-object v0

    return-object v0
.end method

.method public retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;
    .locals 1

    .prologue
    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->content()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContent;
    .locals 1

    .prologue
    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;
    .locals 1

    .prologue
    .line 4
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;

    move-result-object v0

    return-object v0
.end method

.method public setMethod(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMethod;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;
    .locals 0

    .prologue
    .line 2
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultHttpRequest;->setMethod(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMethod;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpRequest;

    return-object p0
.end method

.method public bridge synthetic setMethod(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMethod;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpRequest;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->setMethod(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMethod;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;

    move-result-object p1

    return-object p1
.end method

.method public setProtocolVersion(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;
    .locals 0

    .prologue
    .line 3
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultHttpRequest;->setProtocolVersion(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpRequest;

    return-object p0
.end method

.method public bridge synthetic setProtocolVersion(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->setProtocolVersion(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setProtocolVersion(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpRequest;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->setProtocolVersion(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;

    move-result-object p1

    return-object p1
.end method

.method public setUri(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;
    .locals 0

    .prologue
    .line 2
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultHttpRequest;->setUri(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpRequest;

    return-object p0
.end method

.method public bridge synthetic setUri(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpRequest;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->setUri(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;

    move-result-object p1

    return-object p1
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const/16 v1, 0x100

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 8
    invoke-static {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessageUtil;->appendFullRequest(Ljava/lang/StringBuilder;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;)Ljava/lang/StringBuilder;

    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    move-result-object v0

    .line 16
    return-object v0
.end method

.method public bridge synthetic touch()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->touch()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic touch()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpMessage;
    .locals 1

    .prologue
    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->touch()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpMessage;
    .locals 0

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;

    move-result-object p1

    return-object p1
.end method

.method public touch()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;
    .locals 1

    .prologue
    .line 11
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->content:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->touch()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    return-object p0
.end method

.method public touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;
    .locals 1

    .prologue
    .line 12
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->content:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    return-object p0
.end method

.method public bridge synthetic touch()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContent;
    .locals 1

    .prologue
    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->touch()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContent;
    .locals 0

    .prologue
    .line 6
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic touch()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;
    .locals 1

    .prologue
    .line 7
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->touch()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;
    .locals 0

    .prologue
    .line 8
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic touch()Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 1

    .prologue
    .line 9
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->touch()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 0

    .prologue
    .line 10
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;

    move-result-object p1

    return-object p1
.end method

.method public trailingHeaders()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;->trailingHeader:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 3
    return-object v0
.end method

.class final Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/ComposedLastHttpContent;
.super Ljava/lang/Object;
.source "ComposedLastHttpContent.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;


# instance fields
.field private result:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;

.field private final trailingHeaders:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/ComposedLastHttpContent;->trailingHeaders:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    return-void
.end method

.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;)V
    .locals 0

    .prologue
    .line 3
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/ComposedLastHttpContent;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;)V

    .line 4
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/ComposedLastHttpContent;->result:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;

    return-void
.end method


# virtual methods
.method public content()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/Unpooled;->EMPTY_BUFFER:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 3
    return-object v0
.end method

.method public bridge synthetic copy()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/ComposedLastHttpContent;->copy()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic copy()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContent;
    .locals 1

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/ComposedLastHttpContent;->copy()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;

    move-result-object v0

    return-object v0
.end method

.method public copy()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;
    .locals 3

    .prologue
    .line 3
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultLastHttpContent;

    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/Unpooled;->EMPTY_BUFFER:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultLastHttpContent;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 4
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;->trailingHeaders()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    move-result-object v1

    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/ComposedLastHttpContent;->trailingHeaders()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;->set(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    return-object v0
.end method

.method public decoderResult()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/ComposedLastHttpContent;->result:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;

    .line 3
    return-object v0
.end method

.method public bridge synthetic duplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/ComposedLastHttpContent;->duplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic duplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContent;
    .locals 1

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/ComposedLastHttpContent;->duplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;

    move-result-object v0

    return-object v0
.end method

.method public duplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;
    .locals 1

    .prologue
    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/ComposedLastHttpContent;->copy()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;

    move-result-object v0

    return-object v0
.end method

.method public getDecoderResult()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/ComposedLastHttpContent;->decoderResult()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public refCnt()I
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public release()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    return v0
.end method

.method public release(I)Z
    .locals 0

    .prologue
    .line 2
    const/4 p1, 0x0

    return p1
.end method

.method public bridge synthetic replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/ComposedLastHttpContent;->replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContent;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/ComposedLastHttpContent;->replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;

    move-result-object p1

    return-object p1
.end method

.method public replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;
    .locals 2

    .prologue
    .line 3
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultLastHttpContent;

    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultLastHttpContent;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 4
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;->trailingHeaders()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    move-result-object p1

    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/ComposedLastHttpContent;->trailingHeaders()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    move-result-object v1

    invoke-virtual {p1, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;->setAll(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    return-object v0
.end method

.method public bridge synthetic retain()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 1

    .prologue
    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/ComposedLastHttpContent;->retain()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic retain(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 0

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/ComposedLastHttpContent;->retain(I)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic retain()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContent;
    .locals 1

    .prologue
    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/ComposedLastHttpContent;->retain()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic retain(I)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContent;
    .locals 0

    .prologue
    .line 6
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/ComposedLastHttpContent;->retain(I)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;

    move-result-object p1

    return-object p1
.end method

.method public retain()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method public retain(I)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;
    .locals 0

    .prologue
    .line 2
    return-object p0
.end method

.method public bridge synthetic retain()Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 1

    .prologue
    .line 7
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/ComposedLastHttpContent;->retain()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic retain(I)Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 0

    .prologue
    .line 8
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/ComposedLastHttpContent;->retain(I)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/ComposedLastHttpContent;->retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContent;
    .locals 1

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/ComposedLastHttpContent;->retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;

    move-result-object v0

    return-object v0
.end method

.method public retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;
    .locals 1

    .prologue
    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/ComposedLastHttpContent;->copy()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;

    move-result-object v0

    return-object v0
.end method

.method public setDecoderResult(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/ComposedLastHttpContent;->result:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;

    .line 3
    return-void
.end method

.method public bridge synthetic touch()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 1

    .prologue
    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/ComposedLastHttpContent;->touch()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 0

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/ComposedLastHttpContent;->touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic touch()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContent;
    .locals 1

    .prologue
    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/ComposedLastHttpContent;->touch()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContent;
    .locals 0

    .prologue
    .line 6
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/ComposedLastHttpContent;->touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;

    move-result-object p1

    return-object p1
.end method

.method public touch()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method public touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;
    .locals 0

    .prologue
    .line 2
    return-object p0
.end method

.method public bridge synthetic touch()Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 1

    .prologue
    .line 7
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/ComposedLastHttpContent;->touch()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 0

    .prologue
    .line 8
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/ComposedLastHttpContent;->touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;

    move-result-object p1

    return-object p1
.end method

.method public trailingHeaders()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/ComposedLastHttpContent;->trailingHeaders:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 3
    return-object v0
.end method

.class Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;
.super Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted;
.source "PemValue.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemEncoded;


# instance fields
.field private final content:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

.field private final sensitive:Z


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Z)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted;-><init>()V

    .line 4
    const-string v0, "content"

    .line 6
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 12
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;->content:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 14
    iput-boolean p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;->sensitive:Z

    .line 16
    return-void
.end method


# virtual methods
.method public content()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted;->refCnt()I

    .line 4
    move-result v0

    .line 5
    if-lez v0, :cond_0

    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;->content:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    return-object v0

    .line 10
    :cond_0
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/util/IllegalReferenceCountException;

    .line 12
    invoke-direct {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/IllegalReferenceCountException;-><init>(I)V

    .line 15
    throw v1
.end method

.method public bridge synthetic copy()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;->copy()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic copy()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemEncoded;
    .locals 1

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;->copy()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;

    move-result-object v0

    return-object v0
.end method

.method public copy()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;->content:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->copy()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;->replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;

    move-result-object v0

    return-object v0
.end method

.method protected deallocate()V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;->sensitive:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;->content:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 7
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslUtils;->zeroout(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;->content:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 12
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    .line 15
    return-void
.end method

.method public bridge synthetic duplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;->duplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic duplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemEncoded;
    .locals 1

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;->duplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;

    move-result-object v0

    return-object v0
.end method

.method public duplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;->content:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->duplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;->replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;

    move-result-object v0

    return-object v0
.end method

.method public isSensitive()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;->sensitive:Z

    .line 3
    return v0
.end method

.method public bridge synthetic replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;->replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemEncoded;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;->replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;

    move-result-object p1

    return-object p1
.end method

.method public replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;
    .locals 2

    .prologue
    .line 3
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;

    iget-boolean v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;->sensitive:Z

    invoke-direct {v0, p1, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Z)V

    return-object v0
.end method

.method public bridge synthetic retain()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;->retain()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic retain(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;->retain(I)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic retain()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemEncoded;
    .locals 1

    .prologue
    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;->retain()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic retain(I)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemEncoded;
    .locals 0

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;->retain(I)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;

    move-result-object p1

    return-object p1
.end method

.method public retain()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;
    .locals 1

    .prologue
    .line 7
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted;->retain()Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;

    move-result-object v0

    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;

    return-object v0
.end method

.method public retain(I)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;
    .locals 0

    .prologue
    .line 8
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted;->retain(I)Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;

    move-result-object p1

    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;

    return-object p1
.end method

.method public bridge synthetic retain()Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 1

    .prologue
    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;->retain()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic retain(I)Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 0

    .prologue
    .line 6
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;->retain(I)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;->retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemEncoded;
    .locals 1

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;->retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;

    move-result-object v0

    return-object v0
.end method

.method public retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;->content:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;->replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic touch()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;->touch()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;->touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic touch()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemEncoded;
    .locals 1

    .prologue
    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;->touch()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemEncoded;
    .locals 0

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;->touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;

    move-result-object p1

    return-object p1
.end method

.method public touch()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;
    .locals 1

    .prologue
    .line 7
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractReferenceCounted;->touch()Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;

    move-result-object v0

    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;

    return-object v0
.end method

.method public touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;
    .locals 1

    .prologue
    .line 8
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;->content:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    return-object p0
.end method

.method public bridge synthetic touch()Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 1

    .prologue
    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;->touch()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 0

    .prologue
    .line 6
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;->touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/PemValue;

    move-result-object p1

    return-object p1
.end method

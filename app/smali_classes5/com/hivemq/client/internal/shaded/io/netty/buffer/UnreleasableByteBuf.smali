.class final Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnreleasableByteBuf;
.super Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;
.source "UnreleasableByteBuf.java"


# instance fields
.field private swappedBuf:Lcom/hivemq/client/internal/shaded/io/netty/buffer/SwappedByteBuf;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V
    .locals 1

    .prologue
    .line 1
    instance-of v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnreleasableByteBuf;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->unwrap()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 8
    move-result-object p1

    .line 9
    :cond_0
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 12
    return-void
.end method


# virtual methods
.method public asReadOnly()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->buf:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->isReadOnly()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    return-object p0

    .line 10
    :cond_0
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnreleasableByteBuf;

    .line 12
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->buf:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 14
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->asReadOnly()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 17
    move-result-object v1

    .line 18
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnreleasableByteBuf;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 21
    return-object v0
.end method

.method public duplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnreleasableByteBuf;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->buf:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 5
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->duplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 8
    move-result-object v1

    .line 9
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnreleasableByteBuf;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 12
    return-object v0
.end method

.method public order(Ljava/nio/ByteOrder;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    const-string v0, "endianness"

    .line 3
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->order()Ljava/nio/ByteOrder;

    .line 10
    move-result-object v0

    .line 11
    if-ne p1, v0, :cond_0

    .line 13
    return-object p0

    .line 14
    :cond_0
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnreleasableByteBuf;->swappedBuf:Lcom/hivemq/client/internal/shaded/io/netty/buffer/SwappedByteBuf;

    .line 16
    if-nez p1, :cond_1

    .line 18
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SwappedByteBuf;

    .line 20
    invoke-direct {p1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/SwappedByteBuf;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 23
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnreleasableByteBuf;->swappedBuf:Lcom/hivemq/client/internal/shaded/io/netty/buffer/SwappedByteBuf;

    .line 25
    :cond_1
    return-object p1
.end method

.method public readRetainedSlice(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnreleasableByteBuf;->readSlice(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public readSlice(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnreleasableByteBuf;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->buf:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 5
    invoke-virtual {v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readSlice(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 8
    move-result-object p1

    .line 9
    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnreleasableByteBuf;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 12
    return-object v0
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

.method public retain()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method public retain(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 2
    return-object p0
.end method

.method public bridge synthetic retain()Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 1

    .prologue
    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnreleasableByteBuf;->retain()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic retain(I)Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 0

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnreleasableByteBuf;->retain(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnreleasableByteBuf;->duplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public retainedSlice()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnreleasableByteBuf;->slice()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public retainedSlice(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnreleasableByteBuf;->slice(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method public slice()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnreleasableByteBuf;

    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->buf:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->slice()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v1

    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnreleasableByteBuf;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    return-object v0
.end method

.method public slice(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 2

    .prologue
    .line 2
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnreleasableByteBuf;

    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;->buf:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    invoke-virtual {v1, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->slice(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnreleasableByteBuf;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    return-object v0
.end method

.method public touch()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method public touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 2
    return-object p0
.end method

.method public bridge synthetic touch()Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 1

    .prologue
    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnreleasableByteBuf;->touch()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 0

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnreleasableByteBuf;->touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

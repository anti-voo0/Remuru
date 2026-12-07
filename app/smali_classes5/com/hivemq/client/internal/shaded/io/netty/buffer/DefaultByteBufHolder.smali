.class public Lcom/hivemq/client/internal/shaded/io/netty/buffer/DefaultByteBufHolder;
.super Ljava/lang/Object;
.source "DefaultByteBufHolder.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;


# instance fields
.field private final data:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;


# direct methods
.method public constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const-string v0, "data"

    .line 6
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 12
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/DefaultByteBufHolder;->data:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 14
    return-void
.end method


# virtual methods
.method public content()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/DefaultByteBufHolder;->data:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufUtil;->ensureAccessible(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method protected final contentToString()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/DefaultByteBufHolder;->data:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->toString()Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public copy()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/DefaultByteBufHolder;->data:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->copy()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/DefaultByteBufHolder;->replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public duplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/DefaultByteBufHolder;->data:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->duplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/DefaultByteBufHolder;->replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 2

    .prologue
    .line 1
    if-ne p0, p1, :cond_0

    .line 3
    const/4 p1, 0x1

    .line 4
    return p1

    .line 5
    :cond_0
    if-eqz p1, :cond_1

    .line 7
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    move-result-object v1

    .line 15
    if-ne v0, v1, :cond_1

    .line 17
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/DefaultByteBufHolder;->data:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 19
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/DefaultByteBufHolder;

    .line 21
    iget-object p1, p1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/DefaultByteBufHolder;->data:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 23
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->equals(Ljava/lang/Object;)Z

    .line 26
    move-result p1

    .line 27
    return p1

    .line 28
    :cond_1
    const/4 p1, 0x0

    .line 29
    return p1
.end method

.method public hashCode()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/DefaultByteBufHolder;->data:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->hashCode()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public refCnt()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/DefaultByteBufHolder;->data:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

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
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/DefaultByteBufHolder;->data:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    move-result v0

    return v0
.end method

.method public release(I)Z
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/DefaultByteBufHolder;->data:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release(I)Z

    move-result p1

    return p1
.end method

.method public replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/DefaultByteBufHolder;

    .line 3
    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/DefaultByteBufHolder;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 6
    return-object v0
.end method

.method public retain()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/DefaultByteBufHolder;->data:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->retain()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    return-object p0
.end method

.method public retain(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 1

    .prologue
    .line 4
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/DefaultByteBufHolder;->data:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->retain(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    return-object p0
.end method

.method public bridge synthetic retain()Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/DefaultByteBufHolder;->retain()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic retain(I)Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/DefaultByteBufHolder;->retain(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;

    move-result-object p1

    return-object p1
.end method

.method public retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/DefaultByteBufHolder;->data:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/DefaultByteBufHolder;->replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    invoke-static {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/StringUtil;->simpleClassName(Ljava/lang/Object;)Ljava/lang/String;

    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    const/16 v1, 0x28

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 18
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/DefaultByteBufHolder;->contentToString()Ljava/lang/String;

    .line 21
    move-result-object v1

    .line 22
    const/16 v2, 0x29

    .line 24
    invoke-static {v0, v1, v2}, Landroidx/compose/foundation/layout/bc;->a(Ljava/lang/StringBuilder;Ljava/lang/String;C)Ljava/lang/String;

    .line 27
    move-result-object v0

    .line 28
    return-object v0
.end method

.method public touch()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/DefaultByteBufHolder;->data:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->touch()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    return-object p0
.end method

.method public touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 1

    .prologue
    .line 4
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/DefaultByteBufHolder;->data:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    return-object p0
.end method

.method public bridge synthetic touch()Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/DefaultByteBufHolder;->touch()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/DefaultByteBufHolder;->touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;

    move-result-object p1

    return-object p1
.end method

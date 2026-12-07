.class final Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$CompositeByteBufIterator;
.super Ljava/lang/Object;
.source "CompositeByteBuf.java"

# interfaces
.implements Ljava/util/Iterator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "CompositeByteBufIterator"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Iterator<",
        "Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;",
        ">;"
    }
.end annotation


# instance fields
.field private index:I

.field private final size:I

.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;


# direct methods
.method private constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$CompositeByteBufIterator;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->numComponents()I

    move-result p1

    iput p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$CompositeByteBufIterator;->size:I

    return-void
.end method

.method synthetic constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$1;)V
    .locals 0

    .prologue
    .line 3
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$CompositeByteBufIterator;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;)V

    return-void
.end method


# virtual methods
.method public hasNext()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$CompositeByteBufIterator;->size:I

    .line 3
    iget v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$CompositeByteBufIterator;->index:I

    .line 5
    if-le v0, v1, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method public next()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 3

    .prologue
    .line 2
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$CompositeByteBufIterator;->size:I

    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$CompositeByteBufIterator;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->numComponents()I

    move-result v1

    if-ne v0, v1, :cond_1

    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$CompositeByteBufIterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 4
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$CompositeByteBufIterator;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;->access$200(Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;)[Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$Component;

    move-result-object v0

    iget v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$CompositeByteBufIterator;->index:I

    add-int/lit8 v2, v1, 0x1

    iput v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$CompositeByteBufIterator;->index:I

    aget-object v0, v0, v1

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$Component;->slice()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    .line 5
    :catch_0
    new-instance v0, Ljava/util/ConcurrentModificationException;

    invoke-direct {v0}, Ljava/util/ConcurrentModificationException;-><init>()V

    throw v0

    .line 6
    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0

    .line 7
    :cond_1
    new-instance v0, Ljava/util/ConcurrentModificationException;

    invoke-direct {v0}, Ljava/util/ConcurrentModificationException;-><init>()V

    throw v0
.end method

.method public bridge synthetic next()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$CompositeByteBufIterator;->next()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    return-object v0
.end method

.method public remove()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 3
    const-string v1, "Read-Only"

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 8
    throw v0
.end method

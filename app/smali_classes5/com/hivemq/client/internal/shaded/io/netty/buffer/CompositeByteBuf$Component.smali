.class final Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$Component;
.super Ljava/lang/Object;
.source "CompositeByteBuf.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "Component"
.end annotation


# instance fields
.field adjustment:I

.field final buf:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

.field endOffset:I

.field offset:I

.field private slice:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

.field srcAdjustment:I

.field final srcBuf:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;IIILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$Component;->srcBuf:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 6
    sub-int/2addr p2, p5

    .line 7
    iput p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$Component;->srcAdjustment:I

    .line 9
    iput-object p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$Component;->buf:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 11
    sub-int/2addr p4, p5

    .line 12
    iput p4, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$Component;->adjustment:I

    .line 14
    iput p5, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$Component;->offset:I

    .line 16
    add-int/2addr p5, p6

    .line 17
    iput p5, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$Component;->endOffset:I

    .line 19
    iput-object p7, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$Component;->slice:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 21
    return-void
.end method

.method static synthetic access$100(Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$Component;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$Component;->slice:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 3
    return-object p0
.end method

.method static synthetic access$102(Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$Component;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$Component;->slice:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 3
    return-object p1
.end method


# virtual methods
.method duplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$Component;->srcBuf:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->duplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method free()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$Component;->slice:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 4
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$Component;->srcBuf:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 6
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    .line 9
    return-void
.end method

.method idx(I)I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$Component;->adjustment:I

    .line 3
    add-int/2addr p1, v0

    .line 4
    return p1
.end method

.method internalNioBuffer(II)Ljava/nio/ByteBuffer;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$Component;->srcBuf:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$Component;->srcIdx(I)I

    .line 6
    move-result p1

    .line 7
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->internalNioBuffer(II)Ljava/nio/ByteBuffer;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method length()I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$Component;->endOffset:I

    .line 3
    iget v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$Component;->offset:I

    .line 5
    sub-int/2addr v0, v1

    .line 6
    return v0
.end method

.method reposition(I)V
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$Component;->offset:I

    .line 3
    sub-int v0, p1, v0

    .line 5
    iget v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$Component;->endOffset:I

    .line 7
    add-int/2addr v1, v0

    .line 8
    iput v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$Component;->endOffset:I

    .line 10
    iget v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$Component;->srcAdjustment:I

    .line 12
    sub-int/2addr v1, v0

    .line 13
    iput v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$Component;->srcAdjustment:I

    .line 15
    iget v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$Component;->adjustment:I

    .line 17
    sub-int/2addr v1, v0

    .line 18
    iput v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$Component;->adjustment:I

    .line 20
    iput p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$Component;->offset:I

    .line 22
    return-void
.end method

.method slice()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$Component;->slice:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$Component;->srcBuf:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 7
    iget v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$Component;->offset:I

    .line 9
    invoke-virtual {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$Component;->srcIdx(I)I

    .line 12
    move-result v1

    .line 13
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$Component;->length()I

    .line 16
    move-result v2

    .line 17
    invoke-virtual {v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->slice(II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 20
    move-result-object v0

    .line 21
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$Component;->slice:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 23
    :cond_0
    return-object v0
.end method

.method srcIdx(I)I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$Component;->srcAdjustment:I

    .line 3
    add-int/2addr p1, v0

    .line 4
    return p1
.end method

.method transferTo(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$Component;->buf:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 3
    iget v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$Component;->offset:I

    .line 5
    invoke-virtual {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$Component;->idx(I)I

    .line 8
    move-result v1

    .line 9
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$Component;->length()I

    .line 12
    move-result v2

    .line 13
    invoke-virtual {p1, v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 16
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/CompositeByteBuf$Component;->free()V

    .line 19
    return-void
.end method

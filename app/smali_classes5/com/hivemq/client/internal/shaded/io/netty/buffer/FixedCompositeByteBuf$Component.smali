.class final Lcom/hivemq/client/internal/shaded/io/netty/buffer/FixedCompositeByteBuf$Component;
.super Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;
.source "FixedCompositeByteBuf.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/buffer/FixedCompositeByteBuf;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "Component"
.end annotation


# instance fields
.field private final endOffset:I

.field private final index:I

.field private final offset:I


# direct methods
.method constructor <init>(IILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/WrappedByteBuf;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 4
    iput p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/FixedCompositeByteBuf$Component;->index:I

    .line 6
    iput p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/FixedCompositeByteBuf$Component;->offset:I

    .line 8
    invoke-virtual {p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 11
    move-result p1

    .line 12
    add-int/2addr p1, p2

    .line 13
    iput p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/FixedCompositeByteBuf$Component;->endOffset:I

    .line 15
    return-void
.end method

.method static synthetic access$000(Lcom/hivemq/client/internal/shaded/io/netty/buffer/FixedCompositeByteBuf$Component;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/FixedCompositeByteBuf$Component;->offset:I

    .line 3
    return p0
.end method

.method static synthetic access$100(Lcom/hivemq/client/internal/shaded/io/netty/buffer/FixedCompositeByteBuf$Component;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/FixedCompositeByteBuf$Component;->endOffset:I

    .line 3
    return p0
.end method

.method static synthetic access$200(Lcom/hivemq/client/internal/shaded/io/netty/buffer/FixedCompositeByteBuf$Component;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/FixedCompositeByteBuf$Component;->index:I

    .line 3
    return p0
.end method

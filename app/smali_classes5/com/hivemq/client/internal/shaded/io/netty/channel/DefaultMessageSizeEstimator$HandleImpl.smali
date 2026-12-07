.class final Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMessageSizeEstimator$HandleImpl;
.super Ljava/lang/Object;
.source "DefaultMessageSizeEstimator.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator$Handle;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMessageSizeEstimator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "HandleImpl"
.end annotation


# instance fields
.field private final unknownSize:I


# direct methods
.method private constructor <init>(I)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMessageSizeEstimator$HandleImpl;->unknownSize:I

    return-void
.end method

.method synthetic constructor <init>(ILcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMessageSizeEstimator$1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMessageSizeEstimator$HandleImpl;-><init>(I)V

    return-void
.end method


# virtual methods
.method public size(Ljava/lang/Object;)I
    .locals 1

    .prologue
    .line 1
    instance-of v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 7
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 10
    move-result p1

    .line 11
    return p1

    .line 12
    :cond_0
    instance-of v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;

    .line 14
    if-eqz v0, :cond_1

    .line 16
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;

    .line 18
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;->content()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 25
    move-result p1

    .line 26
    return p1

    .line 27
    :cond_1
    instance-of p1, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/FileRegion;

    .line 29
    if-eqz p1, :cond_2

    .line 31
    const/4 p1, 0x0

    .line 32
    return p1

    .line 33
    :cond_2
    iget p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMessageSizeEstimator$HandleImpl;->unknownSize:I

    .line 35
    return p1
.end method

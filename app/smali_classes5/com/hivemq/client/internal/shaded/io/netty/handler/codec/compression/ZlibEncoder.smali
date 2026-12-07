.class public abstract Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibEncoder;
.super Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageToByteEncoder;
.source "ZlibEncoder.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageToByteEncoder<",
        "Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;",
        ">;"
    }
.end annotation


# direct methods
.method protected constructor <init>()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageToByteEncoder;-><init>(Z)V

    .line 5
    return-void
.end method


# virtual methods
.method public abstract close()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
.end method

.method public abstract close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
.end method

.method public abstract isClosed()Z
.end method

.class public abstract Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/AbstractSocksMessage;
.super Ljava/lang/Object;
.source "AbstractSocksMessage.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksMessage;


# instance fields
.field private decoderResult:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;->SUCCESS:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;

    .line 6
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/AbstractSocksMessage;->decoderResult:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;

    .line 8
    return-void
.end method


# virtual methods
.method public decoderResult()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/AbstractSocksMessage;->decoderResult:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;

    .line 3
    return-object v0
.end method

.method public setDecoderResult(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;)V
    .locals 1

    .prologue
    .line 1
    const-string v0, "decoderResult"

    .line 3
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;

    .line 9
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/AbstractSocksMessage;->decoderResult:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;

    .line 11
    return-void
.end method

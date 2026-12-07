.class public final Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessageDecoderResult;
.super Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;
.source "HttpMessageDecoderResult.java"


# instance fields
.field private final headerSize:I

.field private final initialLineLength:I


# direct methods
.method constructor <init>(II)V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;->SIGNAL_SUCCESS:Lcom/hivemq/client/internal/shaded/io/netty/util/Signal;

    .line 3
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;-><init>(Ljava/lang/Throwable;)V

    .line 6
    iput p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessageDecoderResult;->initialLineLength:I

    .line 8
    iput p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessageDecoderResult;->headerSize:I

    .line 10
    return-void
.end method


# virtual methods
.method public headerSize()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessageDecoderResult;->headerSize:I

    .line 3
    return v0
.end method

.method public initialLineLength()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessageDecoderResult;->initialLineLength:I

    .line 3
    return v0
.end method

.method public totalSize()I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessageDecoderResult;->initialLineLength:I

    .line 3
    iget v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessageDecoderResult;->headerSize:I

    .line 5
    add-int/2addr v0, v1

    .line 6
    return v0
.end method

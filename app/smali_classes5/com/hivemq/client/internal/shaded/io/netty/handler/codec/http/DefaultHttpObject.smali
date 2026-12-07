.class public Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultHttpObject;
.super Ljava/lang/Object;
.source "DefaultHttpObject.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObject;


# static fields
.field private static final HASH_CODE_PRIME:I = 0x1f


# instance fields
.field private decoderResult:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;


# direct methods
.method protected constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;->SUCCESS:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;

    .line 6
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultHttpObject;->decoderResult:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;

    .line 8
    return-void
.end method


# virtual methods
.method public decoderResult()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultHttpObject;->decoderResult:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;

    .line 3
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .prologue
    .line 1
    instance-of v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultHttpObject;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 p1, 0x0

    .line 6
    return p1

    .line 7
    :cond_0
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultHttpObject;

    .line 9
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultHttpObject;->decoderResult()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;

    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultHttpObject;->decoderResult()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;

    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 20
    move-result p1

    .line 21
    return p1
.end method

.method public getDecoderResult()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultHttpObject;->decoderResult()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public hashCode()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultHttpObject;->decoderResult:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 6
    move-result v0

    .line 7
    add-int/lit8 v0, v0, 0x1f

    .line 9
    return v0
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
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultHttpObject;->decoderResult:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;

    .line 11
    return-void
.end method

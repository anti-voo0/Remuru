.class final Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$LineParser;
.super Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$HeaderParser;
.source "HttpObjectDecoder.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "LineParser"
.end annotation


# static fields
.field static final synthetic $assertionsDisabled:Z


# instance fields
.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$LineParser;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;

    .line 3
    invoke-direct {p0, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$HeaderParser;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)V

    .line 6
    return-void
.end method

.method private skipControlChars(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$HeaderParser;->maxLength:I

    .line 3
    invoke-static {v0, p2}, Ljava/lang/Math;->min(II)I

    .line 6
    move-result v0

    .line 7
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->access$100()Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;

    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p1, p3, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->forEachByte(IILcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;)I

    .line 14
    move-result p3

    .line 15
    const/4 v1, -0x1

    .line 16
    if-ne p3, v1, :cond_1

    .line 18
    invoke-virtual {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->skipBytes(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 21
    iget p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$HeaderParser;->maxLength:I

    .line 23
    if-gt p2, p1, :cond_0

    .line 25
    const/4 p1, 0x1

    .line 26
    return p1

    .line 27
    :cond_0
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$LineParser;->newException(I)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/TooLongFrameException;

    .line 30
    move-result-object p1

    .line 31
    throw p1

    .line 32
    :cond_1
    invoke-virtual {p1, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 35
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$LineParser;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;

    .line 37
    sget-object p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;->READ_INITIAL:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 39
    invoke-static {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->access$002(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 42
    const/4 p1, 0x0

    .line 43
    return p1
.end method


# virtual methods
.method protected newException(I)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/TooLongFrameException;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/TooLongHttpLineException;

    .line 3
    const-string v1, "An HTTP line is larger than "

    .line 5
    const-string v2, " bytes."

    .line 7
    invoke-static {v1, p1, v2}, Landroidx/camera/camera2/internal/y4;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 10
    move-result-object p1

    .line 11
    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/TooLongHttpLineException;-><init>(Ljava/lang/String;)V

    .line 14
    return-object v0
.end method

.method public parse(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$HeaderParser;->reset()V

    .line 4
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x0

    .line 9
    if-nez v0, :cond_0

    .line 11
    return-object v1

    .line 12
    :cond_0
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex()I

    .line 15
    move-result v2

    .line 16
    iget-object v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$LineParser;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;

    .line 18
    invoke-static {v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->access$000(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 21
    move-result-object v3

    .line 22
    sget-object v4, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;->SKIP_CONTROL_CHARS:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 24
    if-ne v3, v4, :cond_1

    .line 26
    invoke-direct {p0, p1, v0, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$LineParser;->skipControlChars(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Z

    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_1

    .line 32
    return-object v1

    .line 33
    :cond_1
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$HeaderParser;->parse(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 36
    move-result-object p1

    .line 37
    return-object p1
.end method

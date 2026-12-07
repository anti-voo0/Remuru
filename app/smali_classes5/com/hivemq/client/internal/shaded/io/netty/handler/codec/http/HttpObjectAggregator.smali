.class public Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator;
.super Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;
.source "HttpObjectAggregator.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator$AggregatedFullHttpResponse;,
        Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator$AggregatedFullHttpRequest;,
        Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator$AggregatedFullHttpMessage;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator<",
        "Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObject;",
        "Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;",
        "Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContent;",
        "Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpMessage;",
        ">;"
    }
.end annotation


# static fields
.field static final synthetic $assertionsDisabled:Z

.field private static final CONTINUE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpResponse;

.field private static final EXPECTATION_FAILED:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpResponse;

.field private static final TOO_LARGE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpResponse;

.field private static final TOO_LARGE_CLOSE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpResponse;

.field private static final logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;


# instance fields
.field private final closeOnExpectationFailed:Z


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .prologue
    .line 1
    const-class v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;->getInstance(Ljava/lang/Class;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 9
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpResponse;

    .line 11
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;->HTTP_1_1:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;

    .line 13
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponseStatus;->CONTINUE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponseStatus;

    .line 15
    sget-object v3, Lcom/hivemq/client/internal/shaded/io/netty/buffer/Unpooled;->EMPTY_BUFFER:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 17
    invoke-direct {v0, v1, v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpResponse;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponseStatus;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 20
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator;->CONTINUE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpResponse;

    .line 22
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpResponse;

    .line 24
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponseStatus;->EXPECTATION_FAILED:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponseStatus;

    .line 26
    invoke-direct {v0, v1, v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpResponse;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponseStatus;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 29
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator;->EXPECTATION_FAILED:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpResponse;

    .line 31
    new-instance v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpResponse;

    .line 33
    sget-object v4, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponseStatus;->REQUEST_ENTITY_TOO_LARGE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponseStatus;

    .line 35
    invoke-direct {v2, v1, v4, v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpResponse;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponseStatus;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 38
    sput-object v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator;->TOO_LARGE_CLOSE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpResponse;

    .line 40
    new-instance v5, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpResponse;

    .line 42
    invoke-direct {v5, v1, v4, v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpResponse;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponseStatus;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 45
    sput-object v5, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator;->TOO_LARGE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpResponse;

    .line 47
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;->headers()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 50
    move-result-object v0

    .line 51
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaderNames;->CONTENT_LENGTH:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 53
    const/4 v3, 0x0

    .line 54
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 57
    move-result-object v4

    .line 58
    invoke-virtual {v0, v1, v4}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;->set(Ljava/lang/CharSequence;Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 61
    invoke-interface {v5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;->headers()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 64
    move-result-object v0

    .line 65
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 68
    move-result-object v4

    .line 69
    invoke-virtual {v0, v1, v4}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;->set(Ljava/lang/CharSequence;Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 72
    invoke-interface {v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;->headers()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 75
    move-result-object v0

    .line 76
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 79
    move-result-object v3

    .line 80
    invoke-virtual {v0, v1, v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;->set(Ljava/lang/CharSequence;Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 83
    invoke-interface {v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;->headers()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 86
    move-result-object v0

    .line 87
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaderNames;->CONNECTION:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 89
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaderValues;->CLOSE:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 91
    invoke-virtual {v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;->set(Ljava/lang/CharSequence;Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 94
    return-void
.end method

.method public constructor <init>(I)V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator;-><init>(IZ)V

    return-void
.end method

.method public constructor <init>(IZ)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;-><init>(I)V

    .line 3
    iput-boolean p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator;->closeOnExpectationFailed:Z

    return-void
.end method

.method static synthetic access$000()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 3
    return-object v0
.end method

.method private static continueResponse(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;ILcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    invoke-static {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpUtil;->isUnsupportedExpectation(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    sget-object p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpExpectationFailedEvent;->INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpExpectationFailedEvent;

    .line 9
    invoke-interface {p2, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->fireUserEventTriggered(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 12
    sget-object p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator;->EXPECTATION_FAILED:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpResponse;

    .line 14
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpResponse;->retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpResponse;

    .line 17
    move-result-object p0

    .line 18
    return-object p0

    .line 19
    :cond_0
    invoke-static {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpUtil;->is100ContinueExpected(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;)Z

    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_2

    .line 25
    const-wide/16 v0, -0x1

    .line 27
    invoke-static {p0, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpUtil;->getContentLength(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;J)J

    .line 30
    move-result-wide v0

    .line 31
    int-to-long p0, p1

    .line 32
    cmp-long p0, v0, p0

    .line 34
    if-gtz p0, :cond_1

    .line 36
    sget-object p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator;->CONTINUE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpResponse;

    .line 38
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpResponse;->retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpResponse;

    .line 41
    move-result-object p0

    .line 42
    return-object p0

    .line 43
    :cond_1
    sget-object p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpExpectationFailedEvent;->INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpExpectationFailedEvent;

    .line 45
    invoke-interface {p2, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->fireUserEventTriggered(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 48
    sget-object p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator;->TOO_LARGE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpResponse;

    .line 50
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpResponse;->retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpResponse;

    .line 53
    move-result-object p0

    .line 54
    return-object p0

    .line 55
    :cond_2
    const/4 p0, 0x0

    .line 56
    return-object p0
.end method


# virtual methods
.method protected bridge synthetic aggregate(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpMessage;

    check-cast p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContent;

    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator;->aggregate(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpMessage;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContent;)V

    return-void
.end method

.method protected aggregate(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpMessage;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContent;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 2
    instance-of v0, p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;

    if-eqz v0, :cond_0

    .line 3
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator$AggregatedFullHttpMessage;

    check-cast p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;

    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;->trailingHeaders()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    move-result-object p2

    invoke-virtual {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator$AggregatedFullHttpMessage;->setTrailingHeaders(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;)V

    :cond_0
    return-void
.end method

.method protected bridge synthetic beginAggregation(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;

    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator;->beginAggregation(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpMessage;

    move-result-object p1

    return-object p1
.end method

.method protected beginAggregation(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpMessage;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    const/4 v0, 0x0

    .line 2
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpUtil;->setTransferEncodingChunked(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;Z)V

    .line 3
    instance-of v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpRequest;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    .line 4
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator$AggregatedFullHttpRequest;

    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpRequest;

    invoke-direct {v0, p1, p2, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator$AggregatedFullHttpRequest;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpRequest;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;)V

    return-object v0

    .line 5
    :cond_0
    instance-of v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponse;

    if-eqz v0, :cond_1

    .line 6
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator$AggregatedFullHttpResponse;

    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponse;

    invoke-direct {v0, p1, p2, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator$AggregatedFullHttpResponse;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponse;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;)V

    return-object v0

    .line 7
    :cond_1
    new-instance p1, Ljava/lang/Error;

    invoke-direct {p1}, Ljava/lang/Error;-><init>()V

    throw p1
.end method

.method protected closeAfterContinueResponse(Ljava/lang/Object;)Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator;->closeOnExpectationFailed:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator;->ignoreContentAfterContinueResponse(Ljava/lang/Object;)Z

    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 11
    const/4 p1, 0x1

    .line 12
    return p1

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    return p1
.end method

.method protected bridge synthetic finishAggregation(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpMessage;

    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator;->finishAggregation(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpMessage;)V

    return-void
.end method

.method protected finishAggregation(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpMessage;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 2
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpUtil;->isContentLengthSet(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;)Z

    move-result v0

    if-nez v0, :cond_0

    .line 3
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;->headers()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    move-result-object v0

    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaderNames;->CONTENT_LENGTH:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 4
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;->content()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    move-result p1

    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p1

    .line 5
    invoke-virtual {v0, v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;->set(Ljava/lang/CharSequence;Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    :cond_0
    return-void
.end method

.method protected handleOversizedMessage(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 2
    instance-of v0, p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpRequest;

    if-eqz v0, :cond_2

    .line 3
    instance-of v0, p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpMessage;

    if-nez v0, :cond_1

    .line 4
    invoke-static {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpUtil;->is100ContinueExpected(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-static {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpUtil;->isKeepAlive(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;)Z

    move-result p2

    if-nez p2, :cond_0

    goto :goto_0

    .line 5
    :cond_0
    sget-object p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator;->TOO_LARGE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpResponse;

    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpResponse;->retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpResponse;

    move-result-object p2

    invoke-interface {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->writeAndFlush(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p2

    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator$2;

    invoke-direct {v0, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator$2;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    invoke-interface {p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;->addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    return-void

    .line 6
    :cond_1
    :goto_0
    sget-object p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator;->TOO_LARGE_CLOSE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpResponse;

    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpResponse;->retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpResponse;

    move-result-object p2

    invoke-interface {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->writeAndFlush(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p2

    .line 7
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator$1;

    invoke-direct {v0, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator$1;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    invoke-interface {p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;->addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    return-void

    .line 8
    :cond_2
    instance-of v0, p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponse;

    if-eqz v0, :cond_3

    .line 9
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->close()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 10
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/TooLongHttpContentException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Response entity too large: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/TooLongHttpContentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 11
    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    throw p1
.end method

.method protected bridge synthetic handleOversizedMessage(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    check-cast p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;

    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator;->handleOversizedMessage(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;)V

    return-void
.end method

.method protected ignoreContentAfterContinueResponse(Ljava/lang/Object;)Z
    .locals 1

    .prologue
    .line 1
    instance-of v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponse;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponse;

    .line 7
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponse;->status()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponseStatus;

    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponseStatus;->codeClass()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;

    .line 14
    move-result-object p1

    .line 15
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;->CLIENT_ERROR:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;

    .line 17
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 20
    move-result p1

    .line 21
    return p1

    .line 22
    :cond_0
    const/4 p1, 0x0

    .line 23
    return p1
.end method

.method protected isAggregated(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObject;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 2
    instance-of p1, p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpMessage;

    return p1
.end method

.method protected bridge synthetic isAggregated(Ljava/lang/Object;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObject;

    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator;->isAggregated(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObject;)Z

    move-result p1

    return p1
.end method

.method protected isContentLengthInvalid(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;I)Z
    .locals 3

    .prologue
    const-wide/16 v0, -0x1

    const/4 v2, 0x0

    .line 2
    :try_start_0
    invoke-static {p1, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpUtil;->getContentLength(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;J)J

    move-result-wide v0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    int-to-long p1, p2

    cmp-long p1, v0, p1

    if-lez p1, :cond_0

    const/4 p1, 0x1

    return p1

    :catch_0
    :cond_0
    return v2
.end method

.method protected bridge synthetic isContentLengthInvalid(Ljava/lang/Object;I)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;

    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator;->isContentLengthInvalid(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;I)Z

    move-result p1

    return p1
.end method

.method protected isContentMessage(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObject;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 2
    instance-of p1, p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContent;

    return p1
.end method

.method protected bridge synthetic isContentMessage(Ljava/lang/Object;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObject;

    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator;->isContentMessage(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObject;)Z

    move-result p1

    return p1
.end method

.method protected bridge synthetic isLastContentMessage(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContent;

    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator;->isLastContentMessage(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContent;)Z

    move-result p1

    return p1
.end method

.method protected isLastContentMessage(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContent;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 2
    instance-of p1, p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;

    return p1
.end method

.method protected isStartMessage(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObject;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 2
    instance-of p1, p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;

    return p1
.end method

.method protected bridge synthetic isStartMessage(Ljava/lang/Object;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObject;

    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator;->isStartMessage(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObject;)Z

    move-result p1

    return p1
.end method

.method protected newContinueResponse(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;ILcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 2
    invoke-static {p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator;->continueResponse(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;ILcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;)Ljava/lang/Object;

    move-result-object p2

    if-eqz p2, :cond_0

    .line 3
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;->headers()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    move-result-object p1

    sget-object p3, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaderNames;->EXPECT:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    invoke-virtual {p1, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;->remove(Ljava/lang/CharSequence;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    :cond_0
    return-object p2
.end method

.method protected bridge synthetic newContinueResponse(Ljava/lang/Object;ILcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;

    invoke-virtual {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator;->newContinueResponse(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;ILcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.class public Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker13;
.super Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker;
.source "WebSocketClientHandshaker13.java"


# static fields
.field public static final MAGIC_GUID:Ljava/lang/String;

.field private static final logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;


# instance fields
.field private final allowExtensions:Z

.field private final allowMaskMismatch:Z

.field private expectedChallengeResponseString:Ljava/lang/String;

.field private final performMasking:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "258EAFA5-E914-47DA-95CA-C5AB0DC85B11"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker13;->MAGIC_GUID:Ljava/lang/String;

    .line 1
    const-class v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker13;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;->getInstance(Ljava/lang/Class;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker13;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 9
    return-void
.end method

.method public constructor <init>(Ljava/net/URI;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;Ljava/lang/String;ZLcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;I)V
    .locals 9

    .prologue
    const/4 v7, 0x1

    const/4 v8, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move v4, p4

    move-object v5, p5

    move v6, p6

    .line 1
    invoke-direct/range {v0 .. v8}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker13;-><init>(Ljava/net/URI;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;Ljava/lang/String;ZLcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;IZZ)V

    return-void
.end method

.method public constructor <init>(Ljava/net/URI;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;Ljava/lang/String;ZLcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;IZZ)V
    .locals 11

    .prologue
    const-wide/16 v9, 0x2710

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move v4, p4

    move-object/from16 v5, p5

    move/from16 v6, p6

    move/from16 v7, p7

    move/from16 v8, p8

    .line 2
    invoke-direct/range {v0 .. v10}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker13;-><init>(Ljava/net/URI;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;Ljava/lang/String;ZLcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;IZZJ)V

    return-void
.end method

.method public constructor <init>(Ljava/net/URI;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;Ljava/lang/String;ZLcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;IZZJ)V
    .locals 12

    .prologue
    const/4 v11, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move/from16 v4, p4

    move-object/from16 v5, p5

    move/from16 v6, p6

    move/from16 v7, p7

    move/from16 v8, p8

    move-wide/from16 v9, p9

    .line 3
    invoke-direct/range {v0 .. v11}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker13;-><init>(Ljava/net/URI;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;Ljava/lang/String;ZLcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;IZZJZ)V

    return-void
.end method

.method constructor <init>(Ljava/net/URI;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;Ljava/lang/String;ZLcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;IZZJZ)V
    .locals 13

    .prologue
    const/4 v12, 0x1

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object/from16 v3, p3

    move/from16 v4, p4

    move-object/from16 v5, p5

    move/from16 v6, p6

    move/from16 v7, p7

    move/from16 v8, p8

    move-wide/from16 v9, p9

    move/from16 v11, p11

    .line 4
    invoke-direct/range {v0 .. v12}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker13;-><init>(Ljava/net/URI;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;Ljava/lang/String;ZLcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;IZZJZZ)V

    return-void
.end method

.method constructor <init>(Ljava/net/URI;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;Ljava/lang/String;ZLcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;IZZJZZ)V
    .locals 10

    .prologue
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p5

    move/from16 v5, p6

    move-wide/from16 v6, p9

    move/from16 v8, p11

    move/from16 v9, p12

    .line 5
    invoke-direct/range {v0 .. v9}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker;-><init>(Ljava/net/URI;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;IJZZ)V

    .line 6
    iput-boolean p4, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker13;->allowExtensions:Z

    move/from16 p1, p7

    .line 7
    iput-boolean p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker13;->performMasking:Z

    move/from16 p1, p8

    .line 8
    iput-boolean p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker13;->allowMaskMismatch:Z

    return-void
.end method


# virtual methods
.method public isAllowExtensions()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker13;->allowExtensions:Z

    .line 3
    return v0
.end method

.method public isAllowMaskMismatch()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker13;->allowMaskMismatch:Z

    .line 3
    return v0
.end method

.method public isPerformMasking()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker13;->performMasking:Z

    .line 3
    return v0
.end method

.method protected newHandshakeRequest()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpRequest;
    .locals 7

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker;->uri()Ljava/net/URI;

    .line 4
    move-result-object v0

    .line 5
    const/16 v1, 0x10

    .line 7
    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketUtil;->randomBytes(I)[B

    .line 10
    move-result-object v1

    .line 11
    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketUtil;->base64([B)Ljava/lang/String;

    .line 14
    move-result-object v1

    .line 15
    const-string v2, "258EAFA5-E914-47DA-95CA-C5AB0DC85B11"

    .line 17
    invoke-static {v1, v2}, Landroidx/camera/core/k;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 20
    move-result-object v2

    .line 21
    sget-object v3, Lcom/hivemq/client/internal/shaded/io/netty/util/CharsetUtil;->US_ASCII:Ljava/nio/charset/Charset;

    .line 23
    invoke-virtual {v2, v3}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 26
    move-result-object v2

    .line 27
    invoke-static {v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketUtil;->sha1([B)[B

    .line 30
    move-result-object v2

    .line 31
    invoke-static {v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketUtil;->base64([B)Ljava/lang/String;

    .line 34
    move-result-object v2

    .line 35
    iput-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker13;->expectedChallengeResponseString:Ljava/lang/String;

    .line 37
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker13;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 39
    invoke-interface {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->isDebugEnabled()Z

    .line 42
    move-result v3

    .line 43
    if-eqz v3, :cond_0

    .line 45
    const-string v3, "WebSocket version 13 client handshake key: {}, expected response: {}"

    .line 47
    iget-object v4, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker13;->expectedChallengeResponseString:Ljava/lang/String;

    .line 49
    invoke-interface {v2, v3, v1, v4}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 52
    :cond_0
    new-instance v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;

    .line 54
    sget-object v3, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;->HTTP_1_1:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;

    .line 56
    sget-object v4, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMethod;->GET:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMethod;

    .line 58
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker;->upgradeUrl(Ljava/net/URI;)Ljava/lang/String;

    .line 61
    move-result-object v5

    .line 62
    sget-object v6, Lcom/hivemq/client/internal/shaded/io/netty/buffer/Unpooled;->EMPTY_BUFFER:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 64
    invoke-direct {v2, v3, v4, v5, v6}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMethod;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 67
    invoke-interface {v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;->headers()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 70
    move-result-object v3

    .line 71
    iget-object v4, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker;->customHeaders:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 73
    if-eqz v4, :cond_1

    .line 75
    invoke-virtual {v3, v4}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;->add(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 78
    sget-object v4, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaderNames;->HOST:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 80
    invoke-virtual {v3, v4}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;->contains(Ljava/lang/CharSequence;)Z

    .line 83
    move-result v5

    .line 84
    if-nez v5, :cond_2

    .line 86
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker;->websocketHostValue(Ljava/net/URI;)Ljava/lang/CharSequence;

    .line 89
    move-result-object v5

    .line 90
    invoke-virtual {v3, v4, v5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;->set(Ljava/lang/CharSequence;Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 93
    goto :goto_0

    .line 94
    :cond_1
    sget-object v4, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaderNames;->HOST:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 96
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker;->websocketHostValue(Ljava/net/URI;)Ljava/lang/CharSequence;

    .line 99
    move-result-object v5

    .line 100
    invoke-virtual {v3, v4, v5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;->set(Ljava/lang/CharSequence;Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 103
    :cond_2
    :goto_0
    sget-object v4, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaderNames;->UPGRADE:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 105
    sget-object v5, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaderValues;->WEBSOCKET:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 107
    invoke-virtual {v3, v4, v5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;->set(Ljava/lang/CharSequence;Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 110
    move-result-object v4

    .line 111
    sget-object v5, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaderNames;->CONNECTION:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 113
    sget-object v6, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaderValues;->UPGRADE:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 115
    invoke-virtual {v4, v5, v6}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;->set(Ljava/lang/CharSequence;Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 118
    move-result-object v4

    .line 119
    sget-object v5, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaderNames;->SEC_WEBSOCKET_KEY:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 121
    invoke-virtual {v4, v5, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;->set(Ljava/lang/CharSequence;Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 124
    iget-boolean v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker;->generateOriginHeader:Z

    .line 126
    if-eqz v1, :cond_3

    .line 128
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaderNames;->ORIGIN:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 130
    invoke-virtual {v3, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;->contains(Ljava/lang/CharSequence;)Z

    .line 133
    move-result v4

    .line 134
    if-nez v4, :cond_3

    .line 136
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker;->websocketOriginValue(Ljava/net/URI;)Ljava/lang/CharSequence;

    .line 139
    move-result-object v0

    .line 140
    invoke-virtual {v3, v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;->set(Ljava/lang/CharSequence;Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 143
    :cond_3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker;->expectedSubprotocol()Ljava/lang/String;

    .line 146
    move-result-object v0

    .line 147
    if-eqz v0, :cond_4

    .line 149
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 152
    move-result v1

    .line 153
    if-nez v1, :cond_4

    .line 155
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaderNames;->SEC_WEBSOCKET_PROTOCOL:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 157
    invoke-virtual {v3, v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;->set(Ljava/lang/CharSequence;Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 160
    :cond_4
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaderNames;->SEC_WEBSOCKET_VERSION:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 162
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker;->version()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;

    .line 165
    move-result-object v1

    .line 166
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;->toAsciiString()Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 169
    move-result-object v1

    .line 170
    invoke-virtual {v3, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;->set(Ljava/lang/CharSequence;Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 173
    return-object v2
.end method

.method protected newWebSocketEncoder()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrameEncoder;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket13FrameEncoder;

    .line 3
    iget-boolean v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker13;->performMasking:Z

    .line 5
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket13FrameEncoder;-><init>(Z)V

    .line 8
    return-object v0
.end method

.method protected newWebsocketDecoder()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrameDecoder;
    .locals 5

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket13FrameDecoder;

    .line 3
    iget-boolean v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker13;->allowExtensions:Z

    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker;->maxFramePayloadLength()I

    .line 8
    move-result v2

    .line 9
    iget-boolean v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker13;->allowMaskMismatch:Z

    .line 11
    const/4 v4, 0x0

    .line 12
    invoke-direct {v0, v4, v1, v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket13FrameDecoder;-><init>(ZZIZ)V

    .line 15
    return-object v0
.end method

.method public setForceCloseTimeoutMillis(J)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker13;
    .locals 0

    .prologue
    .line 2
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker;->setForceCloseTimeoutMillis(J)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker;

    return-object p0
.end method

.method public bridge synthetic setForceCloseTimeoutMillis(J)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker13;->setForceCloseTimeoutMillis(J)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker13;

    move-result-object p1

    return-object p1
.end method

.method protected verify(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpResponse;)V
    .locals 5

    .prologue
    .line 1
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponse;->status()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponseStatus;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponseStatus;->SWITCHING_PROTOCOLS:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponseStatus;

    .line 7
    invoke-virtual {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponseStatus;->equals(Ljava/lang/Object;)Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_3

    .line 13
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;->headers()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 16
    move-result-object v0

    .line 17
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaderNames;->UPGRADE:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 19
    invoke-virtual {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;->get(Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 22
    move-result-object v1

    .line 23
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaderValues;->WEBSOCKET:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 25
    invoke-virtual {v2, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;->contentEqualsIgnoreCase(Ljava/lang/CharSequence;)Z

    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_2

    .line 31
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaderNames;->CONNECTION:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 33
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaderValues;->UPGRADE:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 35
    const/4 v3, 0x1

    .line 36
    invoke-virtual {v0, v1, v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;->containsValue(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 39
    move-result v2

    .line 40
    if-eqz v2, :cond_1

    .line 42
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaderNames;->SEC_WEBSOCKET_ACCEPT:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 44
    invoke-virtual {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;->get(Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 47
    move-result-object v0

    .line 48
    if-eqz v0, :cond_0

    .line 50
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker13;->expectedChallengeResponseString:Ljava/lang/String;

    .line 52
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 55
    move-result v1

    .line 56
    if-eqz v1, :cond_0

    .line 58
    return-void

    .line 59
    :cond_0
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshakeException;

    .line 61
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker13;->expectedChallengeResponseString:Ljava/lang/String;

    .line 63
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 66
    move-result-object v0

    .line 67
    const-string v2, "Invalid challenge. Actual: %s. Expected: %s"

    .line 69
    invoke-static {v2, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 72
    move-result-object v0

    .line 73
    invoke-direct {v1, v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshakeException;-><init>(Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponse;)V

    .line 76
    throw v1

    .line 77
    :cond_1
    new-instance v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshakeException;

    .line 79
    new-instance v3, Ljava/lang/StringBuilder;

    .line 81
    const-string v4, "Invalid handshake response connection: "

    .line 83
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 86
    invoke-virtual {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;->get(Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 89
    move-result-object v0

    .line 90
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 96
    move-result-object v0

    .line 97
    invoke-direct {v2, v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshakeException;-><init>(Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponse;)V

    .line 100
    throw v2

    .line 101
    :cond_2
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshakeException;

    .line 103
    new-instance v2, Ljava/lang/StringBuilder;

    .line 105
    const-string v3, "Invalid handshake response upgrade: "

    .line 107
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 110
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 113
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 116
    move-result-object v1

    .line 117
    invoke-direct {v0, v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshakeException;-><init>(Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponse;)V

    .line 120
    throw v0

    .line 121
    :cond_3
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshakeException;

    .line 123
    new-instance v2, Ljava/lang/StringBuilder;

    .line 125
    const-string v3, "Invalid handshake response getStatus: "

    .line 127
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 130
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 133
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 136
    move-result-object v0

    .line 137
    invoke-direct {v1, v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshakeException;-><init>(Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponse;)V

    .line 140
    throw v1
.end method

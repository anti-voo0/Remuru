.class public Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket13FrameDecoder;
.super Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;
.source "WebSocket13FrameDecoder.java"


# direct methods
.method public constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketDecoderConfig;)V
    .locals 0

    .prologue
    .line 9
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketDecoderConfig;)V

    return-void
.end method

.method public constructor <init>(ZZI)V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, p2, p3, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket13FrameDecoder;-><init>(ZZIZ)V

    return-void
.end method

.method public constructor <init>(ZZIZ)V
    .locals 1

    .prologue
    .line 2
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketDecoderConfig;->newBuilder()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketDecoderConfig$Builder;

    move-result-object v0

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketDecoderConfig$Builder;->expectMaskedFrames(Z)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketDecoderConfig$Builder;

    move-result-object p1

    .line 4
    invoke-virtual {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketDecoderConfig$Builder;->allowExtensions(Z)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketDecoderConfig$Builder;

    move-result-object p1

    .line 5
    invoke-virtual {p1, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketDecoderConfig$Builder;->maxFramePayloadLength(I)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketDecoderConfig$Builder;

    move-result-object p1

    .line 6
    invoke-virtual {p1, p4}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketDecoderConfig$Builder;->allowMaskMismatch(Z)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketDecoderConfig$Builder;

    move-result-object p1

    .line 7
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketDecoderConfig$Builder;->build()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketDecoderConfig;

    move-result-object p1

    .line 8
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket13FrameDecoder;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketDecoderConfig;)V

    return-void
.end method

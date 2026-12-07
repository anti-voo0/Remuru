.class public final Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/CorruptedWebSocketFrameException;
.super Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CorruptedFrameException;
.source "CorruptedWebSocketFrameException.java"


# static fields
.field private static final serialVersionUID:J = 0x365fba625ea3ffb2L


# instance fields
.field private final closeStatus:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;


# direct methods
.method public constructor <init>()V
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;->PROTOCOL_ERROR:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/CorruptedWebSocketFrameException;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;Ljava/lang/String;)V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 4
    invoke-direct {p0, p1, p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/CorruptedWebSocketFrameException;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 0

    .prologue
    if-nez p2, :cond_0

    .line 2
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;->reasonText()Ljava/lang/String;

    move-result-object p2

    :cond_0
    invoke-direct {p0, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CorruptedFrameException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 3
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/CorruptedWebSocketFrameException;->closeStatus:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    return-void
.end method

.method public constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;Ljava/lang/Throwable;)V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 5
    invoke-direct {p0, p1, v0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/CorruptedWebSocketFrameException;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method


# virtual methods
.method public closeStatus()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/CorruptedWebSocketFrameException;->closeStatus:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    .line 3
    return-object v0
.end method

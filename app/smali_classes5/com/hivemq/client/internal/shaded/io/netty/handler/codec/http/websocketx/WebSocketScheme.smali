.class public final Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketScheme;
.super Ljava/lang/Object;
.source "WebSocketScheme.java"


# static fields
.field public static final WS:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketScheme;

.field public static final WSS:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketScheme;


# instance fields
.field private final name:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

.field private final port:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketScheme;

    .line 3
    const/16 v1, 0x50

    .line 5
    const-string v2, "ws"

    .line 7
    invoke-direct {v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketScheme;-><init>(ILjava/lang/String;)V

    .line 10
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketScheme;->WS:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketScheme;

    .line 12
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketScheme;

    .line 14
    const/16 v1, 0x1bb

    .line 16
    const-string v2, "wss"

    .line 18
    invoke-direct {v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketScheme;-><init>(ILjava/lang/String;)V

    .line 21
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketScheme;->WSS:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketScheme;

    .line 23
    return-void
.end method

.method private constructor <init>(ILjava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketScheme;->port:I

    .line 6
    invoke-static {p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;->cached(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketScheme;->name:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 12
    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 3

    .prologue
    .line 1
    instance-of v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketScheme;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketScheme;

    .line 9
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketScheme;->port()I

    .line 12
    move-result v0

    .line 13
    iget v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketScheme;->port:I

    .line 15
    if-ne v0, v2, :cond_1

    .line 17
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketScheme;->name()Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 20
    move-result-object p1

    .line 21
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketScheme;->name:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 23
    invoke-virtual {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;->equals(Ljava/lang/Object;)Z

    .line 26
    move-result p1

    .line 27
    if-eqz p1, :cond_1

    .line 29
    const/4 p1, 0x1

    .line 30
    return p1

    .line 31
    :cond_1
    return v1
.end method

.method public hashCode()I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketScheme;->port:I

    .line 3
    mul-int/lit8 v0, v0, 0x1f

    .line 5
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketScheme;->name:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 7
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;->hashCode()I

    .line 10
    move-result v1

    .line 11
    add-int/2addr v1, v0

    .line 12
    return v1
.end method

.method public name()Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketScheme;->name:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 3
    return-object v0
.end method

.method public port()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketScheme;->port:I

    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketScheme;->name:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;->toString()Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

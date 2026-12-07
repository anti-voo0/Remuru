.class public final enum Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;
.super Ljava/lang/Enum;
.source "WebSocketVersion.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;

.field public static final enum UNKNOWN:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;

.field public static final enum V00:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;

.field public static final enum V07:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;

.field public static final enum V08:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;

.field public static final enum V13:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;


# instance fields
.field private final headerValue:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;

    .line 3
    const-string v1, ""

    .line 5
    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;->cached(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 8
    move-result-object v1

    .line 9
    const-string v2, "UNKNOWN"

    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-direct {v0, v2, v3, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;-><init>(Ljava/lang/String;ILcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;)V

    .line 15
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;->UNKNOWN:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;

    .line 17
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;

    .line 19
    const-string v2, "0"

    .line 21
    invoke-static {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;->cached(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 24
    move-result-object v2

    .line 25
    const-string v3, "V00"

    .line 27
    const/4 v4, 0x1

    .line 28
    invoke-direct {v1, v3, v4, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;-><init>(Ljava/lang/String;ILcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;)V

    .line 31
    sput-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;->V00:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;

    .line 33
    new-instance v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;

    .line 35
    const-string v3, "7"

    .line 37
    invoke-static {v3}, Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;->cached(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 40
    move-result-object v3

    .line 41
    const-string v4, "V07"

    .line 43
    const/4 v5, 0x2

    .line 44
    invoke-direct {v2, v4, v5, v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;-><init>(Ljava/lang/String;ILcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;)V

    .line 47
    sput-object v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;->V07:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;

    .line 49
    new-instance v3, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;

    .line 51
    const-string v4, "8"

    .line 53
    invoke-static {v4}, Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;->cached(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 56
    move-result-object v4

    .line 57
    const-string v5, "V08"

    .line 59
    const/4 v6, 0x3

    .line 60
    invoke-direct {v3, v5, v6, v4}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;-><init>(Ljava/lang/String;ILcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;)V

    .line 63
    sput-object v3, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;->V08:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;

    .line 65
    new-instance v4, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;

    .line 67
    const-string v5, "13"

    .line 69
    invoke-static {v5}, Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;->cached(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 72
    move-result-object v5

    .line 73
    const-string v6, "V13"

    .line 75
    const/4 v7, 0x4

    .line 76
    invoke-direct {v4, v6, v7, v5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;-><init>(Ljava/lang/String;ILcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;)V

    .line 79
    sput-object v4, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;->V13:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;

    .line 81
    filled-new-array {v0, v1, v2, v3, v4}, [Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;

    .line 84
    move-result-object v0

    .line 85
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;->$VALUES:[Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;

    .line 87
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 4
    iput-object p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;->headerValue:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;
    .locals 1

    .prologue
    .line 1
    const-class v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;

    .line 9
    return-object p0
.end method

.method public static values()[Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;->$VALUES:[Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;

    .line 3
    invoke-virtual {v0}, [Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;

    .line 9
    return-object v0
.end method


# virtual methods
.method toAsciiString()Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;
    .locals 3

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;->UNKNOWN:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;

    .line 3
    if-eq p0, v0, :cond_0

    .line 5
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;->headerValue:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 7
    return-object v0

    .line 8
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 10
    new-instance v1, Ljava/lang/StringBuilder;

    .line 12
    const-string v2, "Unknown web socket version: "

    .line 14
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 17
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 20
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    move-result-object v1

    .line 24
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    throw v0
.end method

.method public toHttpHeaderValue()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketVersion;->toAsciiString()Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;->toString()Ljava/lang/String;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

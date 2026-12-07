.class final enum Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;
.super Ljava/lang/Enum;
.source "WebSocket08FrameDecoder.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4018
    name = "State"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;

.field public static final enum CORRUPT:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;

.field public static final enum MASKING_KEY:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;

.field public static final enum PAYLOAD:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;

.field public static final enum READING_FIRST:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;

.field public static final enum READING_SECOND:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;

.field public static final enum READING_SIZE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;

    .line 3
    const-string v1, "READING_FIRST"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;-><init>(Ljava/lang/String;I)V

    .line 9
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;->READING_FIRST:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;

    .line 11
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;

    .line 13
    const-string v2, "READING_SECOND"

    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;-><init>(Ljava/lang/String;I)V

    .line 19
    sput-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;->READING_SECOND:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;

    .line 21
    new-instance v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;

    .line 23
    const-string v3, "READING_SIZE"

    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;-><init>(Ljava/lang/String;I)V

    .line 29
    sput-object v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;->READING_SIZE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;

    .line 31
    new-instance v3, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;

    .line 33
    const-string v4, "MASKING_KEY"

    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v3, v4, v5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;-><init>(Ljava/lang/String;I)V

    .line 39
    sput-object v3, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;->MASKING_KEY:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;

    .line 41
    new-instance v4, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;

    .line 43
    const-string v5, "PAYLOAD"

    .line 45
    const/4 v6, 0x4

    .line 46
    invoke-direct {v4, v5, v6}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;-><init>(Ljava/lang/String;I)V

    .line 49
    sput-object v4, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;->PAYLOAD:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;

    .line 51
    new-instance v5, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;

    .line 53
    const-string v6, "CORRUPT"

    .line 55
    const/4 v7, 0x5

    .line 56
    invoke-direct {v5, v6, v7}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;-><init>(Ljava/lang/String;I)V

    .line 59
    sput-object v5, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;->CORRUPT:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;

    .line 61
    filled-new-array/range {v0 .. v5}, [Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;

    .line 64
    move-result-object v0

    .line 65
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;->$VALUES:[Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;

    .line 67
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 4
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;
    .locals 1

    .prologue
    .line 1
    const-class v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;

    .line 9
    return-object p0
.end method

.method public static values()[Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;->$VALUES:[Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;

    .line 3
    invoke-virtual {v0}, [Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocket08FrameDecoder$State;

    .line 9
    return-object v0
.end method

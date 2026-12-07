.class public final Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;
.super Ljava/lang/Object;
.source "WebSocketCloseStatus.java"

# interfaces
.implements Ljava/lang/Comparable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Comparable<",
        "Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;",
        ">;"
    }
.end annotation


# static fields
.field public static final ABNORMAL_CLOSURE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

.field public static final BAD_GATEWAY:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

.field public static final EMPTY:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

.field public static final ENDPOINT_UNAVAILABLE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

.field public static final INTERNAL_SERVER_ERROR:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

.field public static final INVALID_MESSAGE_TYPE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

.field public static final INVALID_PAYLOAD_DATA:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

.field public static final MANDATORY_EXTENSION:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

.field public static final MESSAGE_TOO_BIG:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

.field public static final NORMAL_CLOSURE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

.field public static final POLICY_VIOLATION:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

.field public static final PROTOCOL_ERROR:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

.field public static final SERVICE_RESTART:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

.field public static final TLS_HANDSHAKE_FAILED:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

.field public static final TRY_AGAIN_LATER:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;


# instance fields
.field private final reasonText:Ljava/lang/String;

.field private final statusCode:I

.field private text:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    .line 3
    const/16 v1, 0x3e8

    .line 5
    const-string v2, "Bye"

    .line 7
    invoke-direct {v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;-><init>(ILjava/lang/String;)V

    .line 10
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;->NORMAL_CLOSURE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    .line 12
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    .line 14
    const/16 v1, 0x3e9

    .line 16
    const-string v2, "Endpoint unavailable"

    .line 18
    invoke-direct {v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;-><init>(ILjava/lang/String;)V

    .line 21
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;->ENDPOINT_UNAVAILABLE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    .line 23
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    .line 25
    const/16 v1, 0x3ea

    .line 27
    const-string v2, "Protocol error"

    .line 29
    invoke-direct {v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;-><init>(ILjava/lang/String;)V

    .line 32
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;->PROTOCOL_ERROR:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    .line 34
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    .line 36
    const/16 v1, 0x3eb

    .line 38
    const-string v2, "Invalid message type"

    .line 40
    invoke-direct {v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;-><init>(ILjava/lang/String;)V

    .line 43
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;->INVALID_MESSAGE_TYPE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    .line 45
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    .line 47
    const/16 v1, 0x3ef

    .line 49
    const-string v2, "Invalid payload data"

    .line 51
    invoke-direct {v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;-><init>(ILjava/lang/String;)V

    .line 54
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;->INVALID_PAYLOAD_DATA:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    .line 56
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    .line 58
    const/16 v1, 0x3f0

    .line 60
    const-string v2, "Policy violation"

    .line 62
    invoke-direct {v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;-><init>(ILjava/lang/String;)V

    .line 65
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;->POLICY_VIOLATION:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    .line 67
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    .line 69
    const/16 v1, 0x3f1

    .line 71
    const-string v2, "Message too big"

    .line 73
    invoke-direct {v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;-><init>(ILjava/lang/String;)V

    .line 76
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;->MESSAGE_TOO_BIG:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    .line 78
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    .line 80
    const/16 v1, 0x3f2

    .line 82
    const-string v2, "Mandatory extension"

    .line 84
    invoke-direct {v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;-><init>(ILjava/lang/String;)V

    .line 87
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;->MANDATORY_EXTENSION:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    .line 89
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    .line 91
    const/16 v1, 0x3f3

    .line 93
    const-string v2, "Internal server error"

    .line 95
    invoke-direct {v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;-><init>(ILjava/lang/String;)V

    .line 98
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;->INTERNAL_SERVER_ERROR:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    .line 100
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    .line 102
    const/16 v1, 0x3f4

    .line 104
    const-string v2, "Service Restart"

    .line 106
    invoke-direct {v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;-><init>(ILjava/lang/String;)V

    .line 109
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;->SERVICE_RESTART:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    .line 111
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    .line 113
    const/16 v1, 0x3f5

    .line 115
    const-string v2, "Try Again Later"

    .line 117
    invoke-direct {v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;-><init>(ILjava/lang/String;)V

    .line 120
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;->TRY_AGAIN_LATER:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    .line 122
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    .line 124
    const/16 v1, 0x3f6

    .line 126
    const-string v2, "Bad Gateway"

    .line 128
    invoke-direct {v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;-><init>(ILjava/lang/String;)V

    .line 131
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;->BAD_GATEWAY:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    .line 133
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    .line 135
    const/16 v1, 0x3ed

    .line 137
    const-string v2, "Empty"

    .line 139
    const/4 v3, 0x0

    .line 140
    invoke-direct {v0, v1, v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;-><init>(ILjava/lang/String;Z)V

    .line 143
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;->EMPTY:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    .line 145
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    .line 147
    const/16 v1, 0x3ee

    .line 149
    const-string v2, "Abnormal closure"

    .line 151
    invoke-direct {v0, v1, v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;-><init>(ILjava/lang/String;Z)V

    .line 154
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;->ABNORMAL_CLOSURE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    .line 156
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    .line 158
    const/16 v1, 0x3f7

    .line 160
    const-string v2, "TLS handshake failed"

    .line 162
    invoke-direct {v0, v1, v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;-><init>(ILjava/lang/String;Z)V

    .line 165
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;->TLS_HANDSHAKE_FAILED:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    .line 167
    return-void
.end method

.method public constructor <init>(ILjava/lang/String;)V
    .locals 1

    .prologue
    const/4 v0, 0x1

    .line 1
    invoke-direct {p0, p1, p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;-><init>(ILjava/lang/String;Z)V

    return-void
.end method

.method public constructor <init>(ILjava/lang/String;Z)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-eqz p3, :cond_1

    .line 3
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;->isValidStatusCode(I)Z

    move-result p3

    if-eqz p3, :cond_0

    goto :goto_0

    .line 4
    :cond_0
    new-instance p2, Ljava/lang/IllegalArgumentException;

    const-string p3, "WebSocket close status code does NOT comply with RFC-6455: "

    .line 5
    invoke-static {p3, p1}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object p1

    .line 6
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    .line 7
    :cond_1
    :goto_0
    iput p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;->statusCode:I

    .line 8
    const-string p1, "reasonText"

    invoke-static {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;->reasonText:Ljava/lang/String;

    return-void
.end method

.method public static isValidStatusCode(I)Z
    .locals 1

    .prologue
    .line 1
    if-ltz p0, :cond_3

    .line 3
    const/16 v0, 0x3e8

    .line 5
    if-gt v0, p0, :cond_0

    .line 7
    const/16 v0, 0x3eb

    .line 9
    if-le p0, v0, :cond_3

    .line 11
    :cond_0
    const/16 v0, 0x3ef

    .line 13
    if-gt v0, p0, :cond_1

    .line 15
    const/16 v0, 0x3f6

    .line 17
    if-le p0, v0, :cond_3

    .line 19
    :cond_1
    const/16 v0, 0xbb8

    .line 21
    if-gt v0, p0, :cond_2

    .line 23
    goto :goto_0

    .line 24
    :cond_2
    const/4 p0, 0x0

    .line 25
    return p0

    .line 26
    :cond_3
    :goto_0
    const/4 p0, 0x1

    .line 27
    return p0
.end method

.method public static valueOf(I)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;
    .locals 2

    .prologue
    .line 1
    packed-switch p0, :pswitch_data_0

    .line 4
    :pswitch_0
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    .line 6
    const-string v1, "Close status #"

    .line 8
    invoke-static {v1, p0}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 11
    move-result-object v1

    .line 12
    invoke-direct {v0, p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;-><init>(ILjava/lang/String;)V

    .line 15
    return-object v0

    .line 16
    :pswitch_1
    sget-object p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;->TLS_HANDSHAKE_FAILED:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    .line 18
    return-object p0

    .line 19
    :pswitch_2
    sget-object p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;->BAD_GATEWAY:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    .line 21
    return-object p0

    .line 22
    :pswitch_3
    sget-object p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;->TRY_AGAIN_LATER:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    .line 24
    return-object p0

    .line 25
    :pswitch_4
    sget-object p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;->SERVICE_RESTART:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    .line 27
    return-object p0

    .line 28
    :pswitch_5
    sget-object p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;->INTERNAL_SERVER_ERROR:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    .line 30
    return-object p0

    .line 31
    :pswitch_6
    sget-object p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;->MANDATORY_EXTENSION:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    .line 33
    return-object p0

    .line 34
    :pswitch_7
    sget-object p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;->MESSAGE_TOO_BIG:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    .line 36
    return-object p0

    .line 37
    :pswitch_8
    sget-object p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;->POLICY_VIOLATION:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    .line 39
    return-object p0

    .line 40
    :pswitch_9
    sget-object p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;->INVALID_PAYLOAD_DATA:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    .line 42
    return-object p0

    .line 43
    :pswitch_a
    sget-object p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;->ABNORMAL_CLOSURE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    .line 45
    return-object p0

    .line 46
    :pswitch_b
    sget-object p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;->EMPTY:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    .line 48
    return-object p0

    .line 49
    :pswitch_c
    sget-object p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;->INVALID_MESSAGE_TYPE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    .line 51
    return-object p0

    .line 52
    :pswitch_d
    sget-object p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;->PROTOCOL_ERROR:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    .line 54
    return-object p0

    .line 55
    :pswitch_e
    sget-object p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;->ENDPOINT_UNAVAILABLE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    .line 57
    return-object p0

    .line 58
    :pswitch_f
    sget-object p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;->NORMAL_CLOSURE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    .line 60
    return-object p0

    .line 1
    :pswitch_data_0
    .packed-switch 0x3e8
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_0
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method


# virtual methods
.method public code()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;->statusCode:I

    .line 3
    return v0
.end method

.method public compareTo(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;)I
    .locals 1

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;->code()I

    move-result v0

    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;->code()I

    move-result p1

    sub-int/2addr v0, p1

    return v0
.end method

.method public bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;->compareTo(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;)I

    move-result p1

    return p1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    if-eqz p1, :cond_2

    .line 8
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    move-result-object v2

    .line 12
    const-class v3, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    .line 14
    if-eq v3, v2, :cond_1

    .line 16
    goto :goto_0

    .line 17
    :cond_1
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;

    .line 19
    iget v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;->statusCode:I

    .line 21
    iget p1, p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;->statusCode:I

    .line 23
    if-ne v2, p1, :cond_2

    .line 25
    return v0

    .line 26
    :cond_2
    :goto_0
    return v1
.end method

.method public hashCode()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;->statusCode:I

    .line 3
    return v0
.end method

.method public reasonText()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;->reasonText:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;->text:Ljava/lang/String;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 7
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;->code()I

    .line 13
    move-result v1

    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 17
    const-string v1, " "

    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;->reasonText()Ljava/lang/String;

    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    move-result-object v0

    .line 33
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketCloseStatus;->text:Ljava/lang/String;

    .line 35
    :cond_0
    return-object v0
.end method

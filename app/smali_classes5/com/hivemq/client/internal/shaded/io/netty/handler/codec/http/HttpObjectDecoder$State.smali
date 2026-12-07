.class final enum Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;
.super Ljava/lang/Enum;
.source "HttpObjectDecoder.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x401a
    name = "State"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

.field public static final enum BAD_MESSAGE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

.field public static final enum READ_CHUNKED_CONTENT:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

.field public static final enum READ_CHUNK_DELIMITER:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

.field public static final enum READ_CHUNK_FOOTER:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

.field public static final enum READ_CHUNK_SIZE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

.field public static final enum READ_FIXED_LENGTH_CONTENT:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

.field public static final enum READ_HEADER:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

.field public static final enum READ_INITIAL:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

.field public static final enum READ_VARIABLE_LENGTH_CONTENT:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

.field public static final enum SKIP_CONTROL_CHARS:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

.field public static final enum UPGRADED:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;


# direct methods
.method static constructor <clinit>()V
    .locals 13

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 3
    const-string v1, "SKIP_CONTROL_CHARS"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;-><init>(Ljava/lang/String;I)V

    .line 9
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;->SKIP_CONTROL_CHARS:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 11
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 13
    const-string v2, "READ_INITIAL"

    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;-><init>(Ljava/lang/String;I)V

    .line 19
    sput-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;->READ_INITIAL:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 21
    new-instance v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 23
    const-string v3, "READ_HEADER"

    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;-><init>(Ljava/lang/String;I)V

    .line 29
    sput-object v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;->READ_HEADER:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 31
    new-instance v3, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 33
    const-string v4, "READ_VARIABLE_LENGTH_CONTENT"

    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v3, v4, v5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;-><init>(Ljava/lang/String;I)V

    .line 39
    sput-object v3, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;->READ_VARIABLE_LENGTH_CONTENT:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 41
    new-instance v4, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 43
    const-string v5, "READ_FIXED_LENGTH_CONTENT"

    .line 45
    const/4 v6, 0x4

    .line 46
    invoke-direct {v4, v5, v6}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;-><init>(Ljava/lang/String;I)V

    .line 49
    sput-object v4, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;->READ_FIXED_LENGTH_CONTENT:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 51
    new-instance v5, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 53
    const-string v6, "READ_CHUNK_SIZE"

    .line 55
    const/4 v7, 0x5

    .line 56
    invoke-direct {v5, v6, v7}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;-><init>(Ljava/lang/String;I)V

    .line 59
    sput-object v5, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;->READ_CHUNK_SIZE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 61
    new-instance v6, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 63
    const-string v7, "READ_CHUNKED_CONTENT"

    .line 65
    const/4 v8, 0x6

    .line 66
    invoke-direct {v6, v7, v8}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;-><init>(Ljava/lang/String;I)V

    .line 69
    sput-object v6, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;->READ_CHUNKED_CONTENT:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 71
    new-instance v7, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 73
    const-string v8, "READ_CHUNK_DELIMITER"

    .line 75
    const/4 v9, 0x7

    .line 76
    invoke-direct {v7, v8, v9}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;-><init>(Ljava/lang/String;I)V

    .line 79
    sput-object v7, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;->READ_CHUNK_DELIMITER:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 81
    new-instance v8, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 83
    const-string v9, "READ_CHUNK_FOOTER"

    .line 85
    const/16 v10, 0x8

    .line 87
    invoke-direct {v8, v9, v10}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;-><init>(Ljava/lang/String;I)V

    .line 90
    sput-object v8, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;->READ_CHUNK_FOOTER:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 92
    new-instance v9, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 94
    const-string v10, "BAD_MESSAGE"

    .line 96
    const/16 v11, 0x9

    .line 98
    invoke-direct {v9, v10, v11}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;-><init>(Ljava/lang/String;I)V

    .line 101
    sput-object v9, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;->BAD_MESSAGE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 103
    new-instance v10, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 105
    const-string v11, "UPGRADED"

    .line 107
    const/16 v12, 0xa

    .line 109
    invoke-direct {v10, v11, v12}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;-><init>(Ljava/lang/String;I)V

    .line 112
    sput-object v10, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;->UPGRADED:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 114
    filled-new-array/range {v0 .. v10}, [Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 117
    move-result-object v0

    .line 118
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;->$VALUES:[Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 120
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

.method public static valueOf(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;
    .locals 1

    .prologue
    .line 1
    const-class v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 9
    return-object p0
.end method

.method public static values()[Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;->$VALUES:[Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 3
    invoke-virtual {v0}, [Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 9
    return-object v0
.end method

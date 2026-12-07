.class public final enum Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibWrapper;
.super Ljava/lang/Enum;
.source "ZlibWrapper.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibWrapper;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibWrapper;

.field public static final enum GZIP:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibWrapper;

.field public static final enum NONE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibWrapper;

.field public static final enum ZLIB:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibWrapper;

.field public static final enum ZLIB_OR_NONE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibWrapper;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibWrapper;

    .line 3
    const-string v1, "ZLIB"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibWrapper;-><init>(Ljava/lang/String;I)V

    .line 9
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibWrapper;->ZLIB:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibWrapper;

    .line 11
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibWrapper;

    .line 13
    const-string v2, "GZIP"

    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibWrapper;-><init>(Ljava/lang/String;I)V

    .line 19
    sput-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibWrapper;->GZIP:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibWrapper;

    .line 21
    new-instance v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibWrapper;

    .line 23
    const-string v3, "NONE"

    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibWrapper;-><init>(Ljava/lang/String;I)V

    .line 29
    sput-object v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibWrapper;->NONE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibWrapper;

    .line 31
    new-instance v3, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibWrapper;

    .line 33
    const-string v4, "ZLIB_OR_NONE"

    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v3, v4, v5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibWrapper;-><init>(Ljava/lang/String;I)V

    .line 39
    sput-object v3, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibWrapper;->ZLIB_OR_NONE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibWrapper;

    .line 41
    filled-new-array {v0, v1, v2, v3}, [Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibWrapper;

    .line 44
    move-result-object v0

    .line 45
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibWrapper;->$VALUES:[Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibWrapper;

    .line 47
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

.method public static valueOf(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibWrapper;
    .locals 1

    .prologue
    .line 1
    const-class v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibWrapper;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibWrapper;

    .line 9
    return-object p0
.end method

.method public static values()[Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibWrapper;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibWrapper;->$VALUES:[Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibWrapper;

    .line 3
    invoke-virtual {v0}, [Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibWrapper;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ZlibWrapper;

    .line 9
    return-object v0
.end method

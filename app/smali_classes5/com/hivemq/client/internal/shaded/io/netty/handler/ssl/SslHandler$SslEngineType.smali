.class abstract enum Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;
.super Ljava/lang/Enum;
.source "SslHandler.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x440a
    name = "SslEngineType"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;

.field public static final enum CONSCRYPT:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;

.field public static final enum JDK:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;

.field public static final enum TCNATIVE:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;


# instance fields
.field final cumulator:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder$Cumulator;

.field final wantsDirectBuffer:Z


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType$1;

    .line 3
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->COMPOSITE_CUMULATOR:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder$Cumulator;

    .line 5
    const-string v2, "TCNATIVE"

    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x1

    .line 9
    invoke-direct {v0, v2, v3, v4, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType$1;-><init>(Ljava/lang/String;IZLcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder$Cumulator;)V

    .line 12
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;->TCNATIVE:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;

    .line 14
    new-instance v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType$2;

    .line 16
    const-string v5, "CONSCRYPT"

    .line 18
    invoke-direct {v2, v5, v4, v4, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType$2;-><init>(Ljava/lang/String;IZLcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder$Cumulator;)V

    .line 21
    sput-object v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;->CONSCRYPT:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;

    .line 23
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType$3;

    .line 25
    const/4 v5, 0x2

    .line 26
    sget-object v6, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->MERGE_CUMULATOR:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder$Cumulator;

    .line 28
    const-string v7, "JDK"

    .line 30
    invoke-direct {v1, v7, v5, v3, v6}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType$3;-><init>(Ljava/lang/String;IZLcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder$Cumulator;)V

    .line 33
    sput-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;->JDK:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;

    .line 35
    const/4 v6, 0x3

    .line 36
    new-array v6, v6, [Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;

    .line 38
    aput-object v0, v6, v3

    .line 40
    aput-object v2, v6, v4

    .line 42
    aput-object v1, v6, v5

    .line 44
    sput-object v6, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;->$VALUES:[Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;

    .line 46
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;IZLcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder$Cumulator;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder$Cumulator;",
            ")V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 3
    iput-boolean p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;->wantsDirectBuffer:Z

    .line 4
    iput-object p4, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;->cumulator:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder$Cumulator;

    return-void
.end method

.method synthetic constructor <init>(Ljava/lang/String;IZLcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder$Cumulator;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;-><init>(Ljava/lang/String;IZLcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder$Cumulator;)V

    return-void
.end method

.method static forEngine(Ljavax/net/ssl/SSLEngine;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;
    .locals 1

    .prologue
    .line 1
    instance-of v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslEngine;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;->TCNATIVE:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;

    .line 7
    return-object p0

    .line 8
    :cond_0
    instance-of p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ConscryptAlpnSslEngine;

    .line 10
    if-eqz p0, :cond_1

    .line 12
    sget-object p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;->CONSCRYPT:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;

    .line 14
    return-object p0

    .line 15
    :cond_1
    sget-object p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;->JDK:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;

    .line 17
    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;
    .locals 1

    .prologue
    .line 1
    const-class v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;

    .line 9
    return-object p0
.end method

.method public static values()[Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;->$VALUES:[Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;

    .line 3
    invoke-virtual {v0}, [Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslEngineType;

    .line 9
    return-object v0
.end method


# virtual methods
.method abstract allocateWrapBuffer(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
.end method

.method abstract calculatePendingData(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;I)I
.end method

.method abstract calculateRequiredOutBufSpace(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;II)I
.end method

.method abstract jdkCompatibilityMode(Ljavax/net/ssl/SSLEngine;)Z
.end method

.method abstract unwrap(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;ILcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Ljavax/net/ssl/SSLEngineResult;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/net/ssl/SSLException;
        }
    .end annotation
.end method

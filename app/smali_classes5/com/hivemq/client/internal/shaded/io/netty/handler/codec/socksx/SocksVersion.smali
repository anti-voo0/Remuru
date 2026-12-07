.class public final enum Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;
.super Ljava/lang/Enum;
.source "SocksVersion.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;

.field public static final enum SOCKS4a:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;

.field public static final enum SOCKS5:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;

.field public static final enum UNKNOWN:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;


# instance fields
.field private final b:B


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x4

    .line 5
    const-string v3, "SOCKS4a"

    .line 7
    invoke-direct {v0, v3, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;-><init>(Ljava/lang/String;IB)V

    .line 10
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;->SOCKS4a:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;

    .line 12
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;

    .line 14
    const/4 v2, 0x1

    .line 15
    const/4 v3, 0x5

    .line 16
    const-string v4, "SOCKS5"

    .line 18
    invoke-direct {v1, v4, v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;-><init>(Ljava/lang/String;IB)V

    .line 21
    sput-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;->SOCKS5:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;

    .line 23
    new-instance v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;

    .line 25
    const/4 v3, 0x2

    .line 26
    const/4 v4, -0x1

    .line 27
    const-string v5, "UNKNOWN"

    .line 29
    invoke-direct {v2, v5, v3, v4}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;-><init>(Ljava/lang/String;IB)V

    .line 32
    sput-object v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;->UNKNOWN:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;

    .line 34
    filled-new-array {v0, v1, v2}, [Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;

    .line 37
    move-result-object v0

    .line 38
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;->$VALUES:[Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;

    .line 40
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;IB)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(B)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 4
    iput-byte p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;->b:B

    .line 6
    return-void
.end method

.method public static valueOf(B)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;
    .locals 2

    .prologue
    .line 2
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;->SOCKS4a:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;->byteValue()B

    move-result v1

    if-ne p0, v1, :cond_0

    return-object v0

    .line 3
    :cond_0
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;->SOCKS5:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;->byteValue()B

    move-result v1

    if-ne p0, v1, :cond_1

    return-object v0

    .line 4
    :cond_1
    sget-object p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;->UNKNOWN:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;

    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;
    .locals 1

    .prologue
    .line 1
    const-class v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;

    return-object p0
.end method

.method public static values()[Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;->$VALUES:[Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;

    .line 3
    invoke-virtual {v0}, [Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;

    .line 9
    return-object v0
.end method


# virtual methods
.method public byteValue()B
    .locals 1

    .prologue
    .line 1
    iget-byte v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;->b:B

    .line 3
    return v0
.end method

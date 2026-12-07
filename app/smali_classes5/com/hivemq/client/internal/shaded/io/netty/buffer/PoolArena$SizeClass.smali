.class final enum Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$SizeClass;
.super Ljava/lang/Enum;
.source "PoolArena.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4018
    name = "SizeClass"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$SizeClass;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$SizeClass;

.field public static final enum Normal:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$SizeClass;

.field public static final enum Small:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$SizeClass;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$SizeClass;

    .line 3
    const-string v1, "Small"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$SizeClass;-><init>(Ljava/lang/String;I)V

    .line 9
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$SizeClass;->Small:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$SizeClass;

    .line 11
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$SizeClass;

    .line 13
    const-string v2, "Normal"

    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$SizeClass;-><init>(Ljava/lang/String;I)V

    .line 19
    sput-object v1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$SizeClass;->Normal:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$SizeClass;

    .line 21
    filled-new-array {v0, v1}, [Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$SizeClass;

    .line 24
    move-result-object v0

    .line 25
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$SizeClass;->$VALUES:[Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$SizeClass;

    .line 27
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

.method public static valueOf(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$SizeClass;
    .locals 1

    .prologue
    .line 1
    const-class v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$SizeClass;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$SizeClass;

    .line 9
    return-object p0
.end method

.method public static values()[Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$SizeClass;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$SizeClass;->$VALUES:[Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$SizeClass;

    .line 3
    invoke-virtual {v0}, [Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$SizeClass;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolArena$SizeClass;

    .line 9
    return-object v0
.end method

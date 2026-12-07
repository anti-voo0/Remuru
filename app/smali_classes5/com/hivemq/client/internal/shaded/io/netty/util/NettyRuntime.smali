.class public final Lcom/hivemq/client/internal/shaded/io/netty/util/NettyRuntime;
.super Ljava/lang/Object;
.source "NettyRuntime.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/util/NettyRuntime$AvailableProcessorsHolder;
    }
.end annotation


# static fields
.field private static final holder:Lcom/hivemq/client/internal/shaded/io/netty/util/NettyRuntime$AvailableProcessorsHolder;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/NettyRuntime$AvailableProcessorsHolder;

    .line 3
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/NettyRuntime$AvailableProcessorsHolder;-><init>()V

    .line 6
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/NettyRuntime;->holder:Lcom/hivemq/client/internal/shaded/io/netty/util/NettyRuntime$AvailableProcessorsHolder;

    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static availableProcessors()I
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/NettyRuntime;->holder:Lcom/hivemq/client/internal/shaded/io/netty/util/NettyRuntime$AvailableProcessorsHolder;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/NettyRuntime$AvailableProcessorsHolder;->availableProcessors()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public static setAvailableProcessors(I)V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/NettyRuntime;->holder:Lcom/hivemq/client/internal/shaded/io/netty/util/NettyRuntime$AvailableProcessorsHolder;

    .line 3
    invoke-virtual {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/NettyRuntime$AvailableProcessorsHolder;->setAvailableProcessors(I)V

    .line 6
    return-void
.end method

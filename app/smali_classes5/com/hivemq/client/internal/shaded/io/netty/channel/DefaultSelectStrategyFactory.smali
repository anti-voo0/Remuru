.class public final Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultSelectStrategyFactory;
.super Ljava/lang/Object;
.source "DefaultSelectStrategyFactory.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/SelectStrategyFactory;


# static fields
.field public static final INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/channel/SelectStrategyFactory;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultSelectStrategyFactory;

    .line 3
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultSelectStrategyFactory;-><init>()V

    .line 6
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultSelectStrategyFactory;->INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/channel/SelectStrategyFactory;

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


# virtual methods
.method public newSelectStrategy()Lcom/hivemq/client/internal/shaded/io/netty/channel/SelectStrategy;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultSelectStrategy;->INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/channel/SelectStrategy;

    .line 3
    return-object v0
.end method

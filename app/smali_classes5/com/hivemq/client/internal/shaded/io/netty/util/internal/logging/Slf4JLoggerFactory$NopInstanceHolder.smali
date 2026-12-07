.class final Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/Slf4JLoggerFactory$NopInstanceHolder;
.super Ljava/lang/Object;
.source "Slf4JLoggerFactory.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/Slf4JLoggerFactory;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "NopInstanceHolder"
.end annotation


# static fields
.field private static final INSTANCE_WITH_NOP_CHECK:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/Slf4JLoggerFactory;

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/Slf4JLoggerFactory;-><init>(Z)V

    .line 7
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/Slf4JLoggerFactory$NopInstanceHolder;->INSTANCE_WITH_NOP_CHECK:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;

    .line 9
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

.method static synthetic access$000()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/Slf4JLoggerFactory$NopInstanceHolder;->INSTANCE_WITH_NOP_CHECK:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;

    .line 3
    return-object v0
.end method

.class public Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/Slf4JLoggerFactory;
.super Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;
.source "Slf4JLoggerFactory.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/Slf4JLoggerFactory$NopInstanceHolder;
    }
.end annotation


# static fields
.field static final synthetic $assertionsDisabled:Z

.field public static final INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/Slf4JLoggerFactory;

    .line 3
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/Slf4JLoggerFactory;-><init>()V

    .line 6
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/Slf4JLoggerFactory;->INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;

    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;-><init>()V

    return-void
.end method

.method constructor <init>(Z)V
    .locals 1

    .prologue
    .line 2
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;-><init>()V

    .line 3
    invoke-static {}, Lorg/slf4j/LoggerFactory;->getILoggerFactory()Lorg/slf4j/ILoggerFactory;

    move-result-object p1

    instance-of p1, p1, Lorg/slf4j/helpers/NOPLoggerFactory;

    if-nez p1, :cond_0

    return-void

    .line 4
    :cond_0
    new-instance p1, Ljava/lang/NoClassDefFoundError;

    const-string v0, "NOPLoggerFactory not supported"

    invoke-direct {p1, v0}, Ljava/lang/NoClassDefFoundError;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method static getInstanceWithNopCheck()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/Slf4JLoggerFactory$NopInstanceHolder;->access$000()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method static wrapLogger(Lorg/slf4j/Logger;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;
    .locals 1

    .prologue
    .line 1
    instance-of v0, p0, Lorg/slf4j/spi/LocationAwareLogger;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/LocationAwareSlf4JLogger;

    .line 7
    check-cast p0, Lorg/slf4j/spi/LocationAwareLogger;

    .line 9
    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/LocationAwareSlf4JLogger;-><init>(Lorg/slf4j/spi/LocationAwareLogger;)V

    .line 12
    return-object v0

    .line 13
    :cond_0
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/Slf4JLogger;

    .line 15
    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/Slf4JLogger;-><init>(Lorg/slf4j/Logger;)V

    .line 18
    return-object v0
.end method


# virtual methods
.method public newInstance(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;
    .locals 0

    .prologue
    .line 1
    invoke-static {p1}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/String;)Lorg/slf4j/Logger;

    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/Slf4JLoggerFactory;->wrapLogger(Lorg/slf4j/Logger;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

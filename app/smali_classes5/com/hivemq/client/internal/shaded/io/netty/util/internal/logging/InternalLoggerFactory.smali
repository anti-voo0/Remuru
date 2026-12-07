.class public abstract Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;
.super Ljava/lang/Object;
.source "InternalLoggerFactory.java"


# static fields
.field private static volatile defaultFactory:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static getDefaultFactory()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;->defaultFactory:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const-class v0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;

    .line 7
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;->newDefaultFactory(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;

    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;->defaultFactory:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;

    .line 17
    :cond_0
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;->defaultFactory:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;

    .line 19
    return-object v0
.end method

.method public static getInstance(Ljava/lang/Class;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;->getInstance(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    move-result-object p0

    return-object p0
.end method

.method public static getInstance(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;
    .locals 1

    .prologue
    .line 2
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;->getDefaultFactory()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;

    move-result-object v0

    invoke-virtual {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;->newInstance(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    move-result-object p0

    return-object p0
.end method

.method private static newDefaultFactory(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;
    .locals 1

    .prologue
    .line 1
    invoke-static {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;->useSlf4JLoggerFactory(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    return-object v0

    .line 8
    :cond_0
    invoke-static {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;->useLog4J2LoggerFactory(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;

    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_1

    .line 14
    return-object v0

    .line 15
    :cond_1
    invoke-static {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;->useLog4JLoggerFactory(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;

    .line 18
    move-result-object v0

    .line 19
    if-eqz v0, :cond_2

    .line 21
    return-object v0

    .line 22
    :cond_2
    invoke-static {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;->useJdkLoggerFactory(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;

    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public static setDefaultFactory(Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;)V
    .locals 1

    .prologue
    .line 1
    const-string v0, "defaultFactory"

    .line 3
    invoke-static {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;

    .line 9
    sput-object p0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;->defaultFactory:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;

    .line 11
    return-void
.end method

.method private static useJdkLoggerFactory(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/JdkLoggerFactory;->INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;

    .line 3
    invoke-virtual {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;->newInstance(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 6
    move-result-object p0

    .line 7
    const-string v1, "Using java.util.logging as the default logging framework"

    .line 9
    invoke-interface {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;)V

    .line 12
    return-object v0
.end method

.method private static useLog4J2LoggerFactory(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/Log4J2LoggerFactory;->INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;

    .line 4
    invoke-virtual {v1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;->newInstance(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 7
    move-result-object p0

    .line 8
    const-string v2, "Using Log4J2 as the default logging framework"

    .line 10
    invoke-interface {p0, v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/LinkageError; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    return-object v1

    .line 14
    :catch_0
    return-object v0
.end method

.method private static useLog4JLoggerFactory(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/Log4JLoggerFactory;->INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;

    .line 4
    invoke-virtual {v1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;->newInstance(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 7
    move-result-object p0

    .line 8
    const-string v2, "Using Log4J as the default logging framework"

    .line 10
    invoke-interface {p0, v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/LinkageError; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    return-object v1

    .line 14
    :catch_0
    return-object v0
.end method

.method private static useSlf4JLoggerFactory(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/Slf4JLoggerFactory;->getInstanceWithNopCheck()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;

    .line 5
    move-result-object v1

    .line 6
    invoke-virtual {v1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;->newInstance(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 9
    move-result-object p0

    .line 10
    const-string v2, "Using SLF4J as the default logging framework"

    .line 12
    invoke-interface {p0, v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/LinkageError; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    return-object v1

    .line 16
    :catch_0
    return-object v0
.end method


# virtual methods
.method protected abstract newInstance(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;
.end method

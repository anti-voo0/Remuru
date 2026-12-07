.class public Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/Log4JLoggerFactory;
.super Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;
.source "Log4JLoggerFactory.java"


# static fields
.field public static final INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/Log4JLoggerFactory;

    .line 3
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/Log4JLoggerFactory;-><init>()V

    .line 6
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/Log4JLoggerFactory;->INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;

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

    .line 4
    return-void
.end method


# virtual methods
.method public newInstance(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/Log4JLogger;

    .line 3
    invoke-static {p1}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/String;)Lorg/apache/log4j/Logger;

    .line 6
    move-result-object p1

    .line 7
    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/Log4JLogger;-><init>(Lorg/apache/log4j/Logger;)V

    .line 10
    return-object v0
.end method

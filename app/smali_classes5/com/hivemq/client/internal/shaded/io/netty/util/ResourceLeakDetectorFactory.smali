.class public abstract Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetectorFactory;
.super Ljava/lang/Object;
.source "ResourceLeakDetectorFactory.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetectorFactory$DefaultResourceLeakDetectorFactory;
    }
.end annotation


# static fields
.field private static volatile factoryInstance:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetectorFactory;

.field private static final logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const-class v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetectorFactory;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;->getInstance(Ljava/lang/Class;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetectorFactory;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 9
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetectorFactory$DefaultResourceLeakDetectorFactory;

    .line 11
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetectorFactory$DefaultResourceLeakDetectorFactory;-><init>()V

    .line 14
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetectorFactory;->factoryInstance:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetectorFactory;

    .line 16
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method static synthetic access$000()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetectorFactory;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 3
    return-object v0
.end method

.method public static instance()Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetectorFactory;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetectorFactory;->factoryInstance:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetectorFactory;

    .line 3
    return-object v0
.end method

.method public static setResourceLeakDetectorFactory(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetectorFactory;)V
    .locals 1

    .prologue
    .line 1
    const-string v0, "factory"

    .line 3
    invoke-static {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetectorFactory;

    .line 9
    sput-object p0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetectorFactory;->factoryInstance:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetectorFactory;

    .line 11
    return-void
.end method


# virtual methods
.method public final newResourceLeakDetector(Ljava/lang/Class;)Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    sget v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->SAMPLING_INTERVAL:I

    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetectorFactory;->newResourceLeakDetector(Ljava/lang/Class;I)Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;

    move-result-object p1

    return-object p1
.end method

.method public newResourceLeakDetector(Ljava/lang/Class;I)Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;I)",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 2
    const-string v0, "samplingInterval"

    invoke-static {p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkPositive(ILjava/lang/String;)I

    const-wide v0, 0x7fffffffffffffffL

    .line 3
    invoke-virtual {p0, p1, p2, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetectorFactory;->newResourceLeakDetector(Ljava/lang/Class;IJ)Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;

    move-result-object p1

    return-object p1
.end method

.method public abstract newResourceLeakDetector(Ljava/lang/Class;IJ)Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;IJ)",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

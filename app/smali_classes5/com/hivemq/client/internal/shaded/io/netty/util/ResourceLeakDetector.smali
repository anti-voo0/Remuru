.class public Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;
.super Ljava/lang/Object;
.source "ResourceLeakDetector.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$TraceRecord;,
        Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$DefaultResourceLeak;,
        Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$LeakListener;,
        Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$Level;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# static fields
.field private static final DEFAULT_LEVEL:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$Level;

.field private static final DEFAULT_SAMPLING_INTERVAL:I = 0x80

.field private static final DEFAULT_TARGET_RECORDS:I = 0x4

.field private static final PROP_LEVEL:Ljava/lang/String;

.field private static final PROP_LEVEL_OLD:Ljava/lang/String;

.field private static final PROP_SAMPLING_INTERVAL:Ljava/lang/String;

.field private static final PROP_TARGET_RECORDS:Ljava/lang/String;

.field static final SAMPLING_INTERVAL:I

.field private static final TARGET_RECORDS:I

.field private static final excludedMethods:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "[",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private static level:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$Level;

.field private static final logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;


# instance fields
.field private final allLeaks:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$DefaultResourceLeak<",
            "*>;>;"
        }
    .end annotation
.end field

.field private volatile leakListener:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$LeakListener;

.field private final refQueue:Ljava/lang/ref/ReferenceQueue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/ReferenceQueue<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private final reportedLeaks:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final resourceType:Ljava/lang/String;

.field private final samplingInterval:I


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .prologue
    const-string v0, "com.hivemq.client.internal.shaded.io.netty.leakDetection.level"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->PROP_LEVEL:Ljava/lang/String;

    const-string v0, "com.hivemq.client.internal.shaded.io.netty.leakDetectionLevel"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->PROP_LEVEL_OLD:Ljava/lang/String;

    const-string v0, "com.hivemq.client.internal.shaded.io.netty.leakDetection.targetRecords"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->PROP_TARGET_RECORDS:Ljava/lang/String;

    const-string v0, "com.hivemq.client.internal.shaded.io.netty.leakDetection.samplingInterval"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->PROP_SAMPLING_INTERVAL:Ljava/lang/String;

    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$Level;->SIMPLE:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$Level;

    .line 3
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->DEFAULT_LEVEL:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$Level;

    .line 5
    const-class v1, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;

    .line 7
    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;->getInstance(Ljava/lang/Class;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 10
    move-result-object v1

    .line 11
    sput-object v1, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 13
    const-string v2, "com.hivemq.client.internal.shaded.io.netty.noResourceLeakDetection"

    .line 15
    invoke-static {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/SystemPropertyUtil;->get(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    move-result-object v3

    .line 19
    const/4 v4, 0x0

    .line 20
    const-string v5, "com.hivemq.client.internal.shaded.io.netty.leakDetection.level"

    .line 22
    if-eqz v3, :cond_0

    .line 24
    invoke-static {v2, v4}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/SystemPropertyUtil;->getBoolean(Ljava/lang/String;Z)Z

    .line 27
    move-result v4

    .line 28
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 31
    move-result-object v2

    .line 32
    const-string v3, "-Dio.netty.noResourceLeakDetection: {}"

    .line 34
    invoke-interface {v1, v3, v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;Ljava/lang/Object;)V

    .line 37
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$Level;->DISABLED:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$Level;

    .line 39
    invoke-virtual {v2}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {v2}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 46
    move-result-object v2

    .line 47
    const-string v3, "-Dio.netty.noResourceLeakDetection is deprecated. Use \'-D{}={}\' instead."

    .line 49
    invoke-interface {v1, v3, v5, v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 52
    :cond_0
    if-eqz v4, :cond_1

    .line 54
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$Level;->DISABLED:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$Level;

    .line 56
    :cond_1
    const-string v2, "com.hivemq.client.internal.shaded.io.netty.leakDetectionLevel"

    .line 58
    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 61
    move-result-object v0

    .line 62
    invoke-static {v2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/SystemPropertyUtil;->get(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 65
    move-result-object v0

    .line 66
    invoke-static {v5, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/SystemPropertyUtil;->get(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 69
    move-result-object v0

    .line 70
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$Level;->parseLevel(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$Level;

    .line 73
    move-result-object v0

    .line 74
    const/4 v2, 0x4

    .line 75
    const-string v3, "com.hivemq.client.internal.shaded.io.netty.leakDetection.targetRecords"

    .line 77
    invoke-static {v3, v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/SystemPropertyUtil;->getInt(Ljava/lang/String;I)I

    .line 80
    move-result v2

    .line 81
    sput v2, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->TARGET_RECORDS:I

    .line 83
    const-string v4, "com.hivemq.client.internal.shaded.io.netty.leakDetection.samplingInterval"

    .line 85
    const/16 v6, 0x80

    .line 87
    invoke-static {v4, v6}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/SystemPropertyUtil;->getInt(Ljava/lang/String;I)I

    .line 90
    move-result v4

    .line 91
    sput v4, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->SAMPLING_INTERVAL:I

    .line 93
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->level:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$Level;

    .line 95
    invoke-interface {v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->isDebugEnabled()Z

    .line 98
    move-result v4

    .line 99
    if-eqz v4, :cond_2

    .line 101
    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 104
    move-result-object v0

    .line 105
    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 108
    move-result-object v0

    .line 109
    const-string v4, "-D{}: {}"

    .line 111
    invoke-interface {v1, v4, v5, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 114
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 117
    move-result-object v0

    .line 118
    invoke-interface {v1, v4, v3, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->debug(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 121
    :cond_2
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 123
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/EmptyArrays;->EMPTY_STRINGS:[Ljava/lang/String;

    .line 125
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 128
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->excludedMethods:Ljava/util/concurrent/atomic/AtomicReference;

    .line 130
    return-void
.end method

.method public constructor <init>(Ljava/lang/Class;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/StringUtil;->simpleClassName(Ljava/lang/Class;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;-><init>(Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/Class;I)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;I)V"
        }
    .end annotation

    .prologue
    .line 4
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/StringUtil;->simpleClassName(Ljava/lang/Class;)Ljava/lang/String;

    move-result-object p1

    const-wide v0, 0x7fffffffffffffffL

    invoke-direct {p0, p1, p2, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;-><init>(Ljava/lang/String;IJ)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/Class;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;IJ)V"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 3
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;-><init>(Ljava/lang/Class;I)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 3
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    const/16 v0, 0x80

    const-wide v1, 0x7fffffffffffffffL

    .line 2
    invoke-direct {p0, p1, v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;-><init>(Ljava/lang/String;IJ)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;IJ)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance p3, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {p3}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 7
    invoke-static {p3}, Ljava/util/Collections;->newSetFromMap(Ljava/util/Map;)Ljava/util/Set;

    move-result-object p3

    iput-object p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->allLeaks:Ljava/util/Set;

    .line 8
    new-instance p3, Ljava/lang/ref/ReferenceQueue;

    invoke-direct {p3}, Ljava/lang/ref/ReferenceQueue;-><init>()V

    iput-object p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->refQueue:Ljava/lang/ref/ReferenceQueue;

    .line 9
    new-instance p3, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {p3}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 10
    invoke-static {p3}, Ljava/util/Collections;->newSetFromMap(Ljava/util/Map;)Ljava/util/Set;

    move-result-object p3

    iput-object p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->reportedLeaks:Ljava/util/Set;

    .line 11
    const-string p3, "resourceType"

    invoke-static {p1, p3}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->resourceType:Ljava/lang/String;

    .line 12
    iput p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->samplingInterval:I

    return-void
.end method

.method static synthetic access$000()Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$Level;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->DEFAULT_LEVEL:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$Level;

    .line 3
    return-object v0
.end method

.method static synthetic access$200()I
    .locals 1

    .prologue
    .line 1
    sget v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->TARGET_RECORDS:I

    .line 3
    return v0
.end method

.method static synthetic access$600()Ljava/util/concurrent/atomic/AtomicReference;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->excludedMethods:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    return-object v0
.end method

.method public static varargs addExclusions(Ljava/lang/Class;[Ljava/lang/String;)V
    .locals 7

    .prologue
    .line 1
    new-instance v0, Ljava/util/HashSet;

    .line 3
    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 10
    invoke-virtual {p0}, Ljava/lang/Class;->getDeclaredMethods()[Ljava/lang/reflect/Method;

    .line 13
    move-result-object v1

    .line 14
    array-length v2, v1

    .line 15
    const/4 v3, 0x0

    .line 16
    move v4, v3

    .line 17
    :goto_0
    if-ge v4, v2, :cond_1

    .line 19
    aget-object v5, v1, v4

    .line 21
    invoke-virtual {v5}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    .line 24
    move-result-object v5

    .line 25
    invoke-virtual {v0, v5}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    .line 28
    move-result v5

    .line 29
    if-eqz v5, :cond_0

    .line 31
    invoke-virtual {v0}, Ljava/util/HashSet;->isEmpty()Z

    .line 34
    move-result v5

    .line 35
    if-eqz v5, :cond_0

    .line 37
    goto :goto_1

    .line 38
    :cond_0
    add-int/lit8 v4, v4, 0x1

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    :goto_1
    invoke-virtual {v0}, Ljava/util/HashSet;->isEmpty()Z

    .line 44
    move-result v1

    .line 45
    if-eqz v1, :cond_4

    .line 47
    :cond_2
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->excludedMethods:Ljava/util/concurrent/atomic/AtomicReference;

    .line 49
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 52
    move-result-object v0

    .line 53
    check-cast v0, [Ljava/lang/String;

    .line 55
    array-length v1, v0

    .line 56
    array-length v2, p1

    .line 57
    mul-int/lit8 v2, v2, 0x2

    .line 59
    add-int/2addr v2, v1

    .line 60
    invoke-static {v0, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 63
    move-result-object v1

    .line 64
    check-cast v1, [Ljava/lang/String;

    .line 66
    move v2, v3

    .line 67
    :goto_2
    array-length v4, p1

    .line 68
    if-ge v2, v4, :cond_3

    .line 70
    array-length v4, v0

    .line 71
    mul-int/lit8 v5, v2, 0x2

    .line 73
    add-int/2addr v4, v5

    .line 74
    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 77
    move-result-object v6

    .line 78
    aput-object v6, v1, v4

    .line 80
    array-length v4, v0

    .line 81
    add-int/2addr v4, v5

    .line 82
    add-int/lit8 v4, v4, 0x1

    .line 84
    aget-object v5, p1, v2

    .line 86
    aput-object v5, v1, v4

    .line 88
    add-int/lit8 v2, v2, 0x1

    .line 90
    goto :goto_2

    .line 91
    :cond_3
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->excludedMethods:Ljava/util/concurrent/atomic/AtomicReference;

    .line 93
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/core/a2;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 96
    move-result v0

    .line 97
    if-eqz v0, :cond_2

    .line 99
    return-void

    .line 100
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 102
    new-instance v1, Ljava/lang/StringBuilder;

    .line 104
    const-string v2, "Can\'t find \'"

    .line 106
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 109
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 112
    const-string v0, "\' in "

    .line 114
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 120
    move-result-object p0

    .line 121
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 127
    move-result-object p0

    .line 128
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 131
    throw p1
.end method

.method private clearRefQueue()V
    .locals 1

    .prologue
    .line 1
    :goto_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->refQueue:Ljava/lang/ref/ReferenceQueue;

    .line 3
    invoke-virtual {v0}, Ljava/lang/ref/ReferenceQueue;->poll()Ljava/lang/ref/Reference;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$DefaultResourceLeak;

    .line 9
    if-nez v0, :cond_0

    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$DefaultResourceLeak;->dispose()Z

    .line 15
    goto :goto_0
.end method

.method public static getLevel()Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$Level;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->level:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$Level;

    .line 3
    return-object v0
.end method

.method public static isEnabled()Z
    .locals 2

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->getLevel()Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$Level;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 8
    move-result v0

    .line 9
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$Level;->DISABLED:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$Level;

    .line 11
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 14
    move-result v1

    .line 15
    if-le v0, v1, :cond_0

    .line 17
    const/4 v0, 0x1

    .line 18
    return v0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    return v0
.end method

.method private reportLeak()V
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->needReport()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->clearRefQueue()V

    .line 10
    return-void

    .line 11
    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->refQueue:Ljava/lang/ref/ReferenceQueue;

    .line 13
    invoke-virtual {v0}, Ljava/lang/ref/ReferenceQueue;->poll()Ljava/lang/ref/Reference;

    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$DefaultResourceLeak;

    .line 19
    if-nez v0, :cond_1

    .line 21
    return-void

    .line 22
    :cond_1
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$DefaultResourceLeak;->dispose()Z

    .line 25
    move-result v1

    .line 26
    if-nez v1, :cond_2

    .line 28
    goto :goto_0

    .line 29
    :cond_2
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$DefaultResourceLeak;->getReportAndClearRecords()Ljava/lang/String;

    .line 32
    move-result-object v0

    .line 33
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->reportedLeaks:Ljava/util/Set;

    .line 35
    invoke-interface {v1, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 38
    move-result v1

    .line 39
    if-eqz v1, :cond_0

    .line 41
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 44
    move-result v1

    .line 45
    if-eqz v1, :cond_3

    .line 47
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->resourceType:Ljava/lang/String;

    .line 49
    invoke-virtual {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->reportUntracedLeak(Ljava/lang/String;)V

    .line 52
    goto :goto_1

    .line 53
    :cond_3
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->resourceType:Ljava/lang/String;

    .line 55
    invoke-virtual {p0, v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->reportTracedLeak(Ljava/lang/String;Ljava/lang/String;)V

    .line 58
    :goto_1
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->leakListener:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$LeakListener;

    .line 60
    if-eqz v1, :cond_0

    .line 62
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->resourceType:Ljava/lang/String;

    .line 64
    invoke-interface {v1, v2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$LeakListener;->onLeak(Ljava/lang/String;Ljava/lang/String;)V

    .line 67
    goto :goto_0
.end method

.method public static setEnabled(Z)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    if-eqz p0, :cond_0

    .line 3
    sget-object p0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$Level;->SIMPLE:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$Level;

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    sget-object p0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$Level;->DISABLED:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$Level;

    .line 8
    :goto_0
    invoke-static {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->setLevel(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$Level;)V

    .line 11
    return-void
.end method

.method public static setLevel(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$Level;)V
    .locals 1

    .prologue
    .line 1
    const-string v0, "level"

    .line 3
    invoke-static {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$Level;

    .line 9
    sput-object p0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->level:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$Level;

    .line 11
    return-void
.end method

.method private track0(Ljava/lang/Object;Z)Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$DefaultResourceLeak;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;Z)",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$DefaultResourceLeak;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->level:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$Level;

    .line 3
    if-nez p2, :cond_1

    .line 5
    sget-object p2, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$Level;->PARANOID:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$Level;

    .line 7
    if-eq v0, p2, :cond_1

    .line 9
    sget-object p2, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$Level;->DISABLED:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$Level;

    .line 11
    if-eq v0, p2, :cond_0

    .line 13
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->threadLocalRandom()Ljava/util/Random;

    .line 16
    move-result-object p2

    .line 17
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->samplingInterval:I

    .line 19
    invoke-virtual {p2, v0}, Ljava/util/Random;->nextInt(I)I

    .line 22
    move-result p2

    .line 23
    if-nez p2, :cond_0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 p1, 0x0

    .line 27
    return-object p1

    .line 28
    :cond_1
    :goto_0
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->reportLeak()V

    .line 31
    new-instance p2, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$DefaultResourceLeak;

    .line 33
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->refQueue:Ljava/lang/ref/ReferenceQueue;

    .line 35
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->allLeaks:Ljava/util/Set;

    .line 37
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->resourceType:Ljava/lang/String;

    .line 39
    invoke-virtual {p0, v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->getInitialHint(Ljava/lang/String;)Ljava/lang/Object;

    .line 42
    move-result-object v2

    .line 43
    invoke-direct {p2, p1, v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$DefaultResourceLeak;-><init>(Ljava/lang/Object;Ljava/lang/ref/ReferenceQueue;Ljava/util/Set;Ljava/lang/Object;)V

    .line 46
    return-object p2
.end method


# virtual methods
.method protected getInitialHint(Ljava/lang/String;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method protected needReport()Z
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->isErrorEnabled()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final open(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeak;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeak;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->track0(Ljava/lang/Object;Z)Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$DefaultResourceLeak;

    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method protected reportInstancesLeak(Ljava/lang/String;)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method protected reportTracedLeak(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 3
    const-string v1, "LEAK: {}.release() was not called before it\'s garbage-collected. See https://netty.io/wiki/reference-counted-objects.html for more information.{}"

    .line 5
    invoke-interface {v0, v1, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->error(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 8
    return-void
.end method

.method protected reportUntracedLeak(Ljava/lang/String;)V
    .locals 4

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 3
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$Level;->ADVANCED:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$Level;

    .line 5
    invoke-virtual {v1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 12
    move-result-object v1

    .line 13
    invoke-static {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/StringUtil;->simpleClassName(Ljava/lang/Object;)Ljava/lang/String;

    .line 16
    move-result-object v2

    .line 17
    const-string v3, "com.hivemq.client.internal.shaded.io.netty.leakDetection.level"

    .line 19
    filled-new-array {p1, v3, v1, v2}, [Ljava/lang/Object;

    .line 22
    move-result-object p1

    .line 23
    const-string v1, "LEAK: {}.release() was not called before it\'s garbage-collected. Enable advanced leak reporting to find out where the leak occurred. To enable advanced leak reporting, specify the JVM option \'-D{}={}\' or call {}.setLevel() See https://netty.io/wiki/reference-counted-objects.html for more information."

    .line 25
    invoke-interface {v0, v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->error(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 28
    return-void
.end method

.method public setLeakListener(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$LeakListener;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->leakListener:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$LeakListener;

    .line 3
    return-void
.end method

.method public final track(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->track0(Ljava/lang/Object;Z)Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$DefaultResourceLeak;

    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public trackForcibly(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->track0(Ljava/lang/Object;Z)Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$DefaultResourceLeak;

    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.class final Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$DefaultResourceLeak;
.super Ljava/lang/ref/WeakReference;
.source "ResourceLeakDetector.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker;
.implements Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeak;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "DefaultResourceLeak"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/ref/WeakReference<",
        "Ljava/lang/Object;",
        ">;",
        "Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakTracker<",
        "TT;>;",
        "Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeak;"
    }
.end annotation


# static fields
.field static final synthetic $assertionsDisabled:Z

.field private static final droppedRecordsUpdater:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater<",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$DefaultResourceLeak<",
            "*>;>;"
        }
    .end annotation
.end field

.field private static final headUpdater:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater<",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$DefaultResourceLeak<",
            "*>;",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$TraceRecord;",
            ">;"
        }
    .end annotation
.end field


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

.field private volatile droppedRecords:I

.field private volatile head:Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$TraceRecord;

.field private final trackedHash:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    const-class v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$TraceRecord;

    .line 3
    const-string v1, "head"

    .line 5
    const-class v2, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$DefaultResourceLeak;

    .line 7
    invoke-static {v2, v0, v1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$DefaultResourceLeak;->headUpdater:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 13
    const-string v0, "droppedRecords"

    .line 15
    invoke-static {v2, v0}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 18
    move-result-object v0

    .line 19
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$DefaultResourceLeak;->droppedRecordsUpdater:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 21
    return-void
.end method

.method constructor <init>(Ljava/lang/Object;Ljava/lang/ref/ReferenceQueue;Ljava/util/Set;Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Ljava/lang/ref/ReferenceQueue<",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/util/Set<",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$DefaultResourceLeak<",
            "*>;>;",
            "Ljava/lang/Object;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;Ljava/lang/ref/ReferenceQueue;)V

    .line 4
    invoke-static {p1}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 7
    move-result p1

    .line 8
    iput p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$DefaultResourceLeak;->trackedHash:I

    .line 10
    invoke-interface {p3, p0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 13
    sget-object p1, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$DefaultResourceLeak;->headUpdater:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 15
    if-nez p4, :cond_0

    .line 17
    new-instance p2, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$TraceRecord;

    .line 19
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$TraceRecord;->access$100()Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$TraceRecord;

    .line 22
    move-result-object p4

    .line 23
    invoke-direct {p2, p4}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$TraceRecord;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$TraceRecord;)V

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance p2, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$TraceRecord;

    .line 29
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$TraceRecord;->access$100()Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$TraceRecord;

    .line 32
    move-result-object v0

    .line 33
    invoke-direct {p2, v0, p4}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$TraceRecord;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$TraceRecord;Ljava/lang/Object;)V

    .line 36
    :goto_0
    invoke-virtual {p1, p0, p2}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 39
    iput-object p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$DefaultResourceLeak;->allLeaks:Ljava/util/Set;

    .line 41
    return-void
.end method

.method private generateReport(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$TraceRecord;)Ljava/lang/String;
    .locals 8

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    const-string p1, ""

    .line 5
    return-object p1

    .line 6
    :cond_0
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$DefaultResourceLeak;->droppedRecordsUpdater:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 8
    invoke-virtual {v0, p0}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->get(Ljava/lang/Object;)I

    .line 11
    move-result v0

    .line 12
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$TraceRecord;->access$300(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$TraceRecord;)I

    .line 15
    move-result v1

    .line 16
    const/4 v2, 0x1

    .line 17
    add-int/2addr v1, v2

    .line 18
    new-instance v3, Ljava/lang/StringBuilder;

    .line 20
    mul-int/lit16 v4, v1, 0x800

    .line 22
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 25
    sget-object v4, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/StringUtil;->NEWLINE:Ljava/lang/String;

    .line 27
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    const-string v5, "Recent access records: "

    .line 32
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    new-instance v4, Ljava/util/HashSet;

    .line 40
    invoke-direct {v4, v1}, Ljava/util/HashSet;-><init>(I)V

    .line 43
    const/4 v1, 0x0

    .line 44
    :goto_0
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$TraceRecord;->access$100()Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$TraceRecord;

    .line 47
    move-result-object v5

    .line 48
    if-eq p1, v5, :cond_3

    .line 50
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$TraceRecord;->toString()Ljava/lang/String;

    .line 53
    move-result-object v5

    .line 54
    invoke-virtual {v4, v5}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 57
    move-result v6

    .line 58
    if-eqz v6, :cond_2

    .line 60
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$TraceRecord;->access$400(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$TraceRecord;)Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$TraceRecord;

    .line 63
    move-result-object v6

    .line 64
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$TraceRecord;->access$100()Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$TraceRecord;

    .line 67
    move-result-object v7

    .line 68
    if-ne v6, v7, :cond_1

    .line 70
    const-string v6, "Created at:"

    .line 72
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    sget-object v6, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/StringUtil;->NEWLINE:Ljava/lang/String;

    .line 77
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    goto :goto_1

    .line 84
    :cond_1
    const/16 v6, 0x23

    .line 86
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 89
    add-int/lit8 v6, v2, 0x1

    .line 91
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 94
    const/16 v2, 0x3a

    .line 96
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 99
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/StringUtil;->NEWLINE:Ljava/lang/String;

    .line 101
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    move v2, v6

    .line 108
    goto :goto_1

    .line 109
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 111
    :goto_1
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$TraceRecord;->access$400(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$TraceRecord;)Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$TraceRecord;

    .line 114
    move-result-object p1

    .line 115
    goto :goto_0

    .line 116
    :cond_3
    const-string p1, ": "

    .line 118
    if-lez v1, :cond_4

    .line 120
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 126
    const-string v1, " leak records were discarded because they were duplicates"

    .line 128
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/StringUtil;->NEWLINE:Ljava/lang/String;

    .line 133
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    :cond_4
    if-lez v0, :cond_5

    .line 138
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 144
    const-string p1, " leak records were discarded because the leak record count is targeted to "

    .line 146
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->access$200()I

    .line 152
    move-result p1

    .line 153
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 156
    const-string p1, ". Use system property com.hivemq.client.internal.shaded.io.netty.leakDetection.targetRecords to increase the limit."

    .line 158
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    sget-object p1, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/StringUtil;->NEWLINE:Ljava/lang/String;

    .line 163
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 166
    :cond_5
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->length()I

    .line 169
    move-result p1

    .line 170
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/StringUtil;->NEWLINE:Ljava/lang/String;

    .line 172
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 175
    move-result v0

    .line 176
    sub-int/2addr p1, v0

    .line 177
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 180
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 183
    move-result-object p1

    .line 184
    return-object p1
.end method

.method private static reachabilityFence0(Ljava/lang/Object;)V
    .locals 1

    .prologue
    .line 1
    if-eqz p0, :cond_0

    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    monitor-exit p0

    .line 5
    return-void

    .line 6
    :catchall_0
    move-exception v0

    .line 7
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    throw v0

    .line 9
    :cond_0
    return-void
.end method

.method private record0(Ljava/lang/Object;)V
    .locals 6

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->access$200()I

    .line 4
    move-result v0

    .line 5
    if-lez v0, :cond_6

    .line 7
    :cond_0
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$DefaultResourceLeak;->headUpdater:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 9
    invoke-virtual {v0, p0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$TraceRecord;

    .line 15
    if-nez v1, :cond_1

    .line 17
    goto :goto_4

    .line 18
    :cond_1
    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$TraceRecord;->access$300(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$TraceRecord;)I

    .line 21
    move-result v2

    .line 22
    const/4 v3, 0x1

    .line 23
    add-int/2addr v2, v3

    .line 24
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->access$200()I

    .line 27
    move-result v4

    .line 28
    const/4 v5, 0x0

    .line 29
    if-lt v2, v4, :cond_4

    .line 31
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector;->access$200()I

    .line 34
    move-result v4

    .line 35
    sub-int/2addr v2, v4

    .line 36
    const/16 v4, 0x1e

    .line 38
    invoke-static {v2, v4}, Ljava/lang/Math;->min(II)I

    .line 41
    move-result v2

    .line 42
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->threadLocalRandom()Ljava/util/Random;

    .line 45
    move-result-object v4

    .line 46
    shl-int v2, v3, v2

    .line 48
    invoke-virtual {v4, v2}, Ljava/util/Random;->nextInt(I)I

    .line 51
    move-result v2

    .line 52
    if-eqz v2, :cond_2

    .line 54
    goto :goto_0

    .line 55
    :cond_2
    move v3, v5

    .line 56
    :goto_0
    if-eqz v3, :cond_3

    .line 58
    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$TraceRecord;->access$400(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$TraceRecord;)Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$TraceRecord;

    .line 61
    move-result-object v2

    .line 62
    goto :goto_1

    .line 63
    :cond_3
    move-object v2, v1

    .line 64
    :goto_1
    move v5, v3

    .line 65
    goto :goto_2

    .line 66
    :cond_4
    move-object v2, v1

    .line 67
    :goto_2
    new-instance v3, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$TraceRecord;

    .line 69
    if-eqz p1, :cond_5

    .line 71
    invoke-direct {v3, v2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$TraceRecord;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$TraceRecord;Ljava/lang/Object;)V

    .line 74
    goto :goto_3

    .line 75
    :cond_5
    invoke-direct {v3, v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$TraceRecord;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$TraceRecord;)V

    .line 78
    :goto_3
    invoke-static {v0, p0, v1, v3}, Landroidx/concurrent/futures/c;->a(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 81
    move-result v0

    .line 82
    if-eqz v0, :cond_0

    .line 84
    if-eqz v5, :cond_6

    .line 86
    sget-object p1, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$DefaultResourceLeak;->droppedRecordsUpdater:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 88
    invoke-virtual {p1, p0}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->incrementAndGet(Ljava/lang/Object;)I

    .line 91
    :cond_6
    :goto_4
    return-void
.end method


# virtual methods
.method public close()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$DefaultResourceLeak;->allLeaks:Ljava/util/Set;

    invoke-interface {v0, p0}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->clear()V

    .line 3
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$DefaultResourceLeak;->headUpdater:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    const/4 v1, 0x0

    invoke-virtual {v0, p0, v1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public close(Ljava/lang/Object;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)Z"
        }
    .end annotation

    .prologue
    .line 4
    :try_start_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$DefaultResourceLeak;->close()Z

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$DefaultResourceLeak;->reachabilityFence0(Ljava/lang/Object;)V

    return v0

    :catchall_0
    move-exception v0

    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$DefaultResourceLeak;->reachabilityFence0(Ljava/lang/Object;)V

    .line 6
    throw v0
.end method

.method dispose()Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->clear()V

    .line 4
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$DefaultResourceLeak;->allLeaks:Ljava/util/Set;

    .line 6
    invoke-interface {v0, p0}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method getReportAndClearRecords()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$DefaultResourceLeak;->headUpdater:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, p0, v1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->getAndSet(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$TraceRecord;

    .line 10
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$DefaultResourceLeak;->generateReport(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$TraceRecord;)Ljava/lang/String;

    .line 13
    move-result-object v0

    .line 14
    return-object v0
.end method

.method public record()V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$DefaultResourceLeak;->record0(Ljava/lang/Object;)V

    return-void
.end method

.method public record(Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$DefaultResourceLeak;->record0(Ljava/lang/Object;)V

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$DefaultResourceLeak;->headUpdater:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 3
    invoke-virtual {v0, p0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$TraceRecord;

    .line 9
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$DefaultResourceLeak;->generateReport(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$TraceRecord;)Ljava/lang/String;

    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

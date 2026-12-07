.class public abstract Lkotlinx/coroutines/r1;
.super Lkotlinx/coroutines/s1;
.source "EventLoop.common.kt"

# interfaces
.implements Lkotlinx/coroutines/b1;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lkotlinx/coroutines/r1$a;,
        Lkotlinx/coroutines/r1$b;,
        Lkotlinx/coroutines/r1$c;,
        Lkotlinx/coroutines/r1$d;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nEventLoop.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventLoop.common.kt\nkotlinx/coroutines/EventLoopImplBase\n+ 2 EventLoop.kt\nkotlinx/coroutines/EventLoopKt\n+ 3 ThreadSafeHeap.kt\nkotlinx/coroutines/internal/ThreadSafeHeap\n+ 4 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 5 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,547:1\n53#2:548\n51#3:549\n52#3,7:552\n27#4:550\n16#5:551\n1#6:559\n*S KotlinDebug\n*F\n+ 1 EventLoop.common.kt\nkotlinx/coroutines/EventLoopImplBase\n*L\n263#1:548\n336#1:549\n336#1:552,7\n336#1:550\n336#1:551\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008 \u0018\u00002\u00020\u00012\u00020\u0002:\u0004@ABCB\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u001b\u0010\t\u001a\u00020\u00082\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\u000b\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006H\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u000f\u0010\u000e\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0004J\u0017\u0010\u0011\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u0004J%\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u00132\u000c\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020\r0\u001cH\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ#\u0010\"\u001a\u00020!2\u0006\u0010\u001b\u001a\u00020\u00132\n\u0010 \u001a\u00060\u0005j\u0002`\u0006H\u0004\u00a2\u0006\u0004\u0008\"\u0010#J\u000f\u0010$\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008$\u0010%J!\u0010(\u001a\u00020\r2\u0006\u0010\'\u001a\u00020&2\n\u0010 \u001a\u00060\u0005j\u0002`\u0006\u00a2\u0006\u0004\u0008(\u0010)J\u001b\u0010*\u001a\u00020\r2\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006H\u0016\u00a2\u0006\u0004\u0008*\u0010+J\u001d\u0010,\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0010\u00a2\u0006\u0004\u0008,\u0010-J\u000f\u0010.\u001a\u00020\rH\u0004\u00a2\u0006\u0004\u0008.\u0010\u0004R$\u00104\u001a\u00020\u00082\u0006\u0010/\u001a\u00020\u00088B@BX\u0082\u000e\u00a2\u0006\u000c\u001a\u0004\u00080\u00101\"\u0004\u00082\u00103R\u0014\u00106\u001a\u00020\u00088TX\u0094\u0004\u00a2\u0006\u0006\u001a\u0004\u00085\u00101R\u0014\u00108\u001a\u00020\u00138TX\u0094\u0004\u00a2\u0006\u0006\u001a\u0004\u00087\u0010%R\u0013\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010:098\u0002X\u0082\u0004R\u0013\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010<098\u0002X\u0082\u0004R\u000b\u0010?\u001a\u00020>8\u0002X\u0082\u0004\u00a8\u0006D"
    }
    d2 = {
        "Lkotlinx/coroutines/r1;",
        "Lkotlinx/coroutines/s1;",
        "Lkotlinx/coroutines/b1;",
        "<init>",
        "()V",
        "Ljava/lang/Runnable;",
        "Lkotlinx/coroutines/Runnable;",
        "task",
        "",
        "p2",
        "(Ljava/lang/Runnable;)Z",
        "U1",
        "()Ljava/lang/Runnable;",
        "",
        "k2",
        "T1",
        "Lkotlinx/coroutines/r1$c;",
        "N3",
        "(Lkotlinx/coroutines/r1$c;)Z",
        "",
        "now",
        "delayedTask",
        "",
        "s3",
        "(JLkotlinx/coroutines/r1$c;)I",
        "Y2",
        "shutdown",
        "timeMillis",
        "Lkotlinx/coroutines/n;",
        "continuation",
        "c0",
        "(JLkotlinx/coroutines/n;)V",
        "block",
        "Lkotlinx/coroutines/m1;",
        "A3",
        "(JLjava/lang/Runnable;)Lkotlinx/coroutines/m1;",
        "F1",
        "()J",
        "Lkotlin/coroutines/CoroutineContext;",
        "context",
        "q0",
        "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V",
        "a2",
        "(Ljava/lang/Runnable;)V",
        "p3",
        "(JLkotlinx/coroutines/r1$c;)V",
        "Z2",
        "value",
        "o",
        "()Z",
        "D3",
        "(Z)V",
        "isCompleted",
        "u1",
        "isEmpty",
        "h1",
        "nextTime",
        "Lkotlinx/atomicfu/AtomicRef;",
        "",
        "_queue",
        "Lkotlinx/coroutines/r1$d;",
        "_delayed",
        "Lkotlinx/atomicfu/AtomicBoolean;",
        "_isCompleted",
        "c",
        "a",
        "b",
        "d",
        "kotlinx-coroutines-core"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nEventLoop.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventLoop.common.kt\nkotlinx/coroutines/EventLoopImplBase\n+ 2 EventLoop.kt\nkotlinx/coroutines/EventLoopKt\n+ 3 ThreadSafeHeap.kt\nkotlinx/coroutines/internal/ThreadSafeHeap\n+ 4 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 5 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,547:1\n53#2:548\n51#3:549\n52#3,7:552\n27#4:550\n16#5:551\n1#6:559\n*S KotlinDebug\n*F\n+ 1 EventLoop.common.kt\nkotlinx/coroutines/EventLoopImplBase\n*L\n263#1:548\n336#1:549\n336#1:552,7\n336#1:550\n336#1:551\n*E\n"
    }
.end annotation


# static fields
.field private static final synthetic f:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

.field private static final synthetic g:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

.field private static final synthetic h:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;


# instance fields
.field private volatile synthetic _delayed$volatile:Ljava/lang/Object;

.field private volatile synthetic _isCompleted$volatile:I

.field private volatile synthetic _queue$volatile:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    const-string v0, "_queue$volatile"

    .line 3
    const-class v1, Lkotlinx/coroutines/r1;

    .line 5
    const-class v2, Ljava/lang/Object;

    .line 7
    invoke-static {v1, v2, v0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lkotlinx/coroutines/r1;->f:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 13
    const-string v0, "_delayed$volatile"

    .line 15
    invoke-static {v1, v2, v0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 18
    move-result-object v0

    .line 19
    sput-object v0, Lkotlinx/coroutines/r1;->g:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 21
    const-string v0, "_isCompleted$volatile"

    .line 23
    invoke-static {v1, v0}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 26
    move-result-object v0

    .line 27
    sput-object v0, Lkotlinx/coroutines/r1;->h:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 29
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lkotlinx/coroutines/q1;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lkotlinx/coroutines/r1;->_isCompleted$volatile:I

    .line 7
    return-void
.end method

.method private final D3(Z)V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lkotlinx/coroutines/r1;->h:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 3
    invoke-virtual {v0, p0, p1}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->set(Ljava/lang/Object;I)V

    .line 6
    return-void
.end method

.method private final synthetic E2()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lkotlinx/coroutines/r1;->_isCompleted$volatile:I

    .line 3
    return v0
.end method

.method private final synthetic G3(Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lkotlinx/coroutines/r1;->_delayed$volatile:Ljava/lang/Object;

    .line 3
    return-void
.end method

.method private static final synthetic I2()Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lkotlinx/coroutines/r1;->h:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 3
    return-object v0
.end method

.method private final synthetic K3(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lkotlinx/coroutines/r1;->_isCompleted$volatile:I

    .line 3
    return-void
.end method

.method private final synthetic L3(Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lkotlinx/coroutines/r1;->_queue$volatile:Ljava/lang/Object;

    .line 3
    return-void
.end method

.method private final N3(Lkotlinx/coroutines/r1$c;)Z
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lkotlinx/coroutines/r1;->g:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 3
    invoke-virtual {v0, p0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lkotlinx/coroutines/r1$d;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-virtual {v0}, Lkotlinx/coroutines/internal/k1;->j()Lkotlinx/coroutines/internal/l1;

    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Lkotlinx/coroutines/r1$c;

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    :goto_0
    if-ne v0, p1, :cond_1

    .line 21
    const/4 p1, 0x1

    .line 22
    return p1

    .line 23
    :cond_1
    const/4 p1, 0x0

    .line 24
    return p1
.end method

.method private final synthetic O2()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lkotlinx/coroutines/r1;->_queue$volatile:Ljava/lang/Object;

    .line 3
    return-object v0
.end method

.method private static final synthetic P2()Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lkotlinx/coroutines/r1;->f:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 3
    return-object v0
.end method

.method public static final synthetic R1(Lkotlinx/coroutines/r1;)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lkotlinx/coroutines/r1;->o()Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private final T1()V
    .locals 5

    .prologue
    .line 1
    sget-object v0, Lkotlinx/coroutines/r1;->f:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 3
    :cond_0
    invoke-virtual {v0, p0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object v1

    .line 7
    if-nez v1, :cond_1

    .line 9
    sget-object v1, Lkotlinx/coroutines/r1;->f:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-static {}, Lkotlinx/coroutines/u1;->a()Lkotlinx/coroutines/internal/x0;

    .line 15
    move-result-object v3

    .line 16
    invoke-static {v1, p0, v2, v3}, Landroidx/concurrent/futures/c;->a(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_0

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    instance-of v2, v1, Lkotlinx/coroutines/internal/f0;

    .line 25
    if-eqz v2, :cond_2

    .line 27
    check-cast v1, Lkotlinx/coroutines/internal/f0;

    .line 29
    invoke-virtual {v1}, Lkotlinx/coroutines/internal/f0;->d()Z

    .line 32
    return-void

    .line 33
    :cond_2
    invoke-static {}, Lkotlinx/coroutines/u1;->a()Lkotlinx/coroutines/internal/x0;

    .line 36
    move-result-object v2

    .line 37
    if-ne v1, v2, :cond_3

    .line 39
    goto :goto_0

    .line 40
    :cond_3
    new-instance v2, Lkotlinx/coroutines/internal/f0;

    .line 42
    const/16 v3, 0x8

    .line 44
    const/4 v4, 0x1

    .line 45
    invoke-direct {v2, v3, v4}, Lkotlinx/coroutines/internal/f0;-><init>(IZ)V

    .line 48
    move-object v3, v1

    .line 49
    check-cast v3, Ljava/lang/Runnable;

    .line 51
    invoke-virtual {v2, v3}, Lkotlinx/coroutines/internal/f0;->a(Ljava/lang/Object;)I

    .line 54
    sget-object v3, Lkotlinx/coroutines/r1;->f:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 56
    invoke-static {v3, p0, v1, v2}, Landroidx/concurrent/futures/c;->a(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 59
    move-result v1

    .line 60
    if-eqz v1, :cond_0

    .line 62
    :goto_0
    return-void
.end method

.method private final U1()Ljava/lang/Runnable;
    .locals 5

    .prologue
    .line 1
    sget-object v0, Lkotlinx/coroutines/r1;->f:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 3
    :cond_0
    :goto_0
    invoke-virtual {v0, p0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return-object v2

    .line 11
    :cond_1
    instance-of v3, v1, Lkotlinx/coroutines/internal/f0;

    .line 13
    if-eqz v3, :cond_3

    .line 15
    move-object v2, v1

    .line 16
    check-cast v2, Lkotlinx/coroutines/internal/f0;

    .line 18
    invoke-virtual {v2}, Lkotlinx/coroutines/internal/f0;->s()Ljava/lang/Object;

    .line 21
    move-result-object v3

    .line 22
    sget-object v4, Lkotlinx/coroutines/internal/f0;->t:Lkotlinx/coroutines/internal/x0;

    .line 24
    if-eq v3, v4, :cond_2

    .line 26
    check-cast v3, Ljava/lang/Runnable;

    .line 28
    return-object v3

    .line 29
    :cond_2
    sget-object v3, Lkotlinx/coroutines/r1;->f:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 31
    invoke-virtual {v2}, Lkotlinx/coroutines/internal/f0;->r()Lkotlinx/coroutines/internal/f0;

    .line 34
    move-result-object v2

    .line 35
    invoke-static {v3, p0, v1, v2}, Landroidx/concurrent/futures/c;->a(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 38
    goto :goto_0

    .line 39
    :cond_3
    invoke-static {}, Lkotlinx/coroutines/u1;->a()Lkotlinx/coroutines/internal/x0;

    .line 42
    move-result-object v3

    .line 43
    if-ne v1, v3, :cond_4

    .line 45
    return-object v2

    .line 46
    :cond_4
    sget-object v3, Lkotlinx/coroutines/r1;->f:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 48
    invoke-static {v3, p0, v1, v2}, Landroidx/concurrent/futures/c;->a(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 51
    move-result v2

    .line 52
    if-eqz v2, :cond_0

    .line 54
    check-cast v1, Ljava/lang/Runnable;

    .line 56
    return-object v1
.end method

.method private final synthetic V2(Ljava/lang/Object;Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;",
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Object;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    :goto_0
    invoke-virtual {p2, p1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {p3, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    goto :goto_0
.end method

.method private final Y2()V
    .locals 3

    .prologue
    .line 1
    invoke-static {}, Lkotlinx/coroutines/c;->a()Lkotlinx/coroutines/b;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {v0}, Lkotlinx/coroutines/b;->b()J

    .line 10
    move-result-wide v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 15
    move-result-wide v0

    .line 16
    :goto_0
    sget-object v2, Lkotlinx/coroutines/r1;->g:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 18
    invoke-virtual {v2, p0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    move-result-object v2

    .line 22
    check-cast v2, Lkotlinx/coroutines/r1$d;

    .line 24
    if-eqz v2, :cond_2

    .line 26
    invoke-virtual {v2}, Lkotlinx/coroutines/internal/k1;->o()Lkotlinx/coroutines/internal/l1;

    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Lkotlinx/coroutines/r1$c;

    .line 32
    if-nez v2, :cond_1

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    invoke-virtual {p0, v0, v1, v2}, Lkotlinx/coroutines/s1;->N1(JLkotlinx/coroutines/r1$c;)V

    .line 38
    goto :goto_0

    .line 39
    :cond_2
    :goto_1
    return-void
.end method

.method private final k2()V
    .locals 7

    .prologue
    .line 1
    sget-object v0, Lkotlinx/coroutines/r1;->g:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 3
    invoke-virtual {v0, p0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lkotlinx/coroutines/r1$d;

    .line 9
    if-eqz v0, :cond_5

    .line 11
    invoke-virtual {v0}, Lkotlinx/coroutines/internal/k1;->i()Z

    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_5

    .line 17
    invoke-static {}, Lkotlinx/coroutines/c;->a()Lkotlinx/coroutines/b;

    .line 20
    move-result-object v1

    .line 21
    if-eqz v1, :cond_0

    .line 23
    invoke-virtual {v1}, Lkotlinx/coroutines/b;->b()J

    .line 26
    move-result-wide v1

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 31
    move-result-wide v1

    .line 32
    :cond_1
    :goto_0
    monitor-enter v0

    .line 33
    :try_start_0
    invoke-virtual {v0}, Lkotlinx/coroutines/internal/k1;->e()Lkotlinx/coroutines/internal/l1;

    .line 36
    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    const/4 v4, 0x0

    .line 38
    if-nez v3, :cond_2

    .line 40
    monitor-exit v0

    .line 41
    goto :goto_2

    .line 42
    :cond_2
    :try_start_1
    check-cast v3, Lkotlinx/coroutines/r1$c;

    .line 44
    invoke-virtual {v3, v1, v2}, Lkotlinx/coroutines/r1$c;->f(J)Z

    .line 47
    move-result v5

    .line 48
    const/4 v6, 0x0

    .line 49
    if-eqz v5, :cond_3

    .line 51
    invoke-direct {p0, v3}, Lkotlinx/coroutines/r1;->p2(Ljava/lang/Runnable;)Z

    .line 54
    move-result v3

    .line 55
    goto :goto_1

    .line 56
    :catchall_0
    move-exception v1

    .line 57
    goto :goto_3

    .line 58
    :cond_3
    move v3, v6

    .line 59
    :goto_1
    if-eqz v3, :cond_4

    .line 61
    invoke-virtual {v0, v6}, Lkotlinx/coroutines/internal/k1;->m(I)Lkotlinx/coroutines/internal/l1;

    .line 64
    move-result-object v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 65
    :cond_4
    monitor-exit v0

    .line 66
    :goto_2
    check-cast v4, Lkotlinx/coroutines/r1$c;

    .line 68
    if-nez v4, :cond_1

    .line 70
    goto :goto_4

    .line 71
    :goto_3
    monitor-exit v0

    .line 72
    throw v1

    .line 73
    :cond_5
    :goto_4
    return-void
.end method

.method private final o()Z
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lkotlinx/coroutines/r1;->h:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 3
    invoke-virtual {v0, p0}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->get(Ljava/lang/Object;)I

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    const/4 v0, 0x1

    .line 10
    return v0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    return v0
.end method

.method private final p2(Ljava/lang/Runnable;)Z
    .locals 6

    .prologue
    .line 1
    sget-object v0, Lkotlinx/coroutines/r1;->f:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 3
    :cond_0
    :goto_0
    invoke-virtual {v0, p0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object v1

    .line 7
    invoke-direct {p0}, Lkotlinx/coroutines/r1;->o()Z

    .line 10
    move-result v2

    .line 11
    const/4 v3, 0x0

    .line 12
    if-eqz v2, :cond_1

    .line 14
    return v3

    .line 15
    :cond_1
    const/4 v2, 0x1

    .line 16
    if-nez v1, :cond_2

    .line 18
    sget-object v1, Lkotlinx/coroutines/r1;->f:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 20
    const/4 v3, 0x0

    .line 21
    invoke-static {v1, p0, v3, p1}, Landroidx/concurrent/futures/c;->a(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_0

    .line 27
    return v2

    .line 28
    :cond_2
    instance-of v4, v1, Lkotlinx/coroutines/internal/f0;

    .line 30
    if-eqz v4, :cond_6

    .line 32
    move-object v4, v1

    .line 33
    check-cast v4, Lkotlinx/coroutines/internal/f0;

    .line 35
    invoke-virtual {v4, p1}, Lkotlinx/coroutines/internal/f0;->a(Ljava/lang/Object;)I

    .line 38
    move-result v5

    .line 39
    if-eqz v5, :cond_5

    .line 41
    if-eq v5, v2, :cond_4

    .line 43
    const/4 v1, 0x2

    .line 44
    if-eq v5, v1, :cond_3

    .line 46
    goto :goto_0

    .line 47
    :cond_3
    return v3

    .line 48
    :cond_4
    sget-object v2, Lkotlinx/coroutines/r1;->f:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 50
    invoke-virtual {v4}, Lkotlinx/coroutines/internal/f0;->r()Lkotlinx/coroutines/internal/f0;

    .line 53
    move-result-object v3

    .line 54
    invoke-static {v2, p0, v1, v3}, Landroidx/concurrent/futures/c;->a(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 57
    goto :goto_0

    .line 58
    :cond_5
    return v2

    .line 59
    :cond_6
    invoke-static {}, Lkotlinx/coroutines/u1;->a()Lkotlinx/coroutines/internal/x0;

    .line 62
    move-result-object v4

    .line 63
    if-ne v1, v4, :cond_7

    .line 65
    return v3

    .line 66
    :cond_7
    new-instance v3, Lkotlinx/coroutines/internal/f0;

    .line 68
    const/16 v4, 0x8

    .line 70
    invoke-direct {v3, v4, v2}, Lkotlinx/coroutines/internal/f0;-><init>(IZ)V

    .line 73
    move-object v4, v1

    .line 74
    check-cast v4, Ljava/lang/Runnable;

    .line 76
    invoke-virtual {v3, v4}, Lkotlinx/coroutines/internal/f0;->a(Ljava/lang/Object;)I

    .line 79
    invoke-virtual {v3, p1}, Lkotlinx/coroutines/internal/f0;->a(Ljava/lang/Object;)I

    .line 82
    sget-object v4, Lkotlinx/coroutines/r1;->f:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 84
    invoke-static {v4, p0, v1, v3}, Landroidx/concurrent/futures/c;->a(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 87
    move-result v1

    .line 88
    if-eqz v1, :cond_0

    .line 90
    return v2
.end method

.method private final s3(JLkotlinx/coroutines/r1$c;)I
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Lkotlinx/coroutines/r1;->o()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 p1, 0x1

    .line 8
    return p1

    .line 9
    :cond_0
    sget-object v0, Lkotlinx/coroutines/r1;->g:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 11
    invoke-virtual {v0, p0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    move-result-object v1

    .line 15
    check-cast v1, Lkotlinx/coroutines/r1$d;

    .line 17
    if-nez v1, :cond_1

    .line 19
    new-instance v1, Lkotlinx/coroutines/r1$d;

    .line 21
    invoke-direct {v1, p1, p2}, Lkotlinx/coroutines/r1$d;-><init>(J)V

    .line 24
    const/4 v2, 0x0

    .line 25
    invoke-static {v0, p0, v2, v1}, Landroidx/concurrent/futures/c;->a(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 28
    invoke-virtual {v0, p0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    move-result-object v0

    .line 32
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 35
    move-object v1, v0

    .line 36
    check-cast v1, Lkotlinx/coroutines/r1$d;

    .line 38
    :cond_1
    invoke-virtual {p3, p1, p2, v1, p0}, Lkotlinx/coroutines/r1$c;->e(JLkotlinx/coroutines/r1$d;Lkotlinx/coroutines/r1;)I

    .line 41
    move-result p1

    .line 42
    return p1
.end method

.method private final synthetic u2()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lkotlinx/coroutines/r1;->_delayed$volatile:Ljava/lang/Object;

    .line 3
    return-object v0
.end method

.method private static final synthetic w2()Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lkotlinx/coroutines/r1;->g:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 3
    return-object v0
.end method


# virtual methods
.method protected final A3(JLjava/lang/Runnable;)Lkotlinx/coroutines/m1;
    .locals 3
    .param p3    # Ljava/lang/Runnable;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p1, p2}, Lkotlinx/coroutines/u1;->d(J)J

    .line 4
    move-result-wide p1

    .line 5
    const-wide v0, 0x3fffffffffffffffL    # 1.9999999999999998

    .line 10
    cmp-long v0, p1, v0

    .line 12
    if-gez v0, :cond_1

    .line 14
    invoke-static {}, Lkotlinx/coroutines/c;->a()Lkotlinx/coroutines/b;

    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_0

    .line 20
    invoke-virtual {v0}, Lkotlinx/coroutines/b;->b()J

    .line 23
    move-result-wide v0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 28
    move-result-wide v0

    .line 29
    :goto_0
    new-instance v2, Lkotlinx/coroutines/r1$b;

    .line 31
    add-long/2addr p1, v0

    .line 32
    invoke-direct {v2, p1, p2, p3}, Lkotlinx/coroutines/r1$b;-><init>(JLjava/lang/Runnable;)V

    .line 35
    invoke-virtual {p0, v0, v1, v2}, Lkotlinx/coroutines/r1;->p3(JLkotlinx/coroutines/r1$c;)V

    .line 38
    return-object v2

    .line 39
    :cond_1
    sget-object p1, Lkotlinx/coroutines/z2;->a:Lkotlinx/coroutines/z2;

    .line 41
    return-object p1
.end method

.method public F1()J
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Lkotlinx/coroutines/q1;->I1()Z

    .line 4
    move-result v0

    .line 5
    const-wide/16 v1, 0x0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    return-wide v1

    .line 10
    :cond_0
    invoke-direct {p0}, Lkotlinx/coroutines/r1;->k2()V

    .line 13
    invoke-direct {p0}, Lkotlinx/coroutines/r1;->U1()Ljava/lang/Runnable;

    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_1

    .line 19
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    .line 22
    return-wide v1

    .line 23
    :cond_1
    invoke-virtual {p0}, Lkotlinx/coroutines/r1;->h1()J

    .line 26
    move-result-wide v0

    .line 27
    return-wide v0
.end method

.method protected final Z2()V
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lkotlinx/coroutines/r1;->f:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, p0, v1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 7
    sget-object v0, Lkotlinx/coroutines/r1;->g:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 9
    invoke-virtual {v0, p0, v1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 12
    return-void
.end method

.method public a2(Ljava/lang/Runnable;)V
    .locals 1
    .param p1    # Ljava/lang/Runnable;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Lkotlinx/coroutines/r1;->k2()V

    .line 4
    invoke-direct {p0, p1}, Lkotlinx/coroutines/r1;->p2(Ljava/lang/Runnable;)Z

    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 10
    invoke-virtual {p0}, Lkotlinx/coroutines/s1;->Q1()V

    .line 13
    return-void

    .line 14
    :cond_0
    sget-object v0, Lkotlinx/coroutines/x0;->i:Lkotlinx/coroutines/x0;

    .line 16
    invoke-virtual {v0, p1}, Lkotlinx/coroutines/x0;->a2(Ljava/lang/Runnable;)V

    .line 19
    return-void
.end method

.method public c0(JLkotlinx/coroutines/n;)V
    .locals 3
    .param p3    # Lkotlinx/coroutines/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lkotlinx/coroutines/n<",
            "-",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1, p2}, Lkotlinx/coroutines/u1;->d(J)J

    .line 4
    move-result-wide p1

    .line 5
    const-wide v0, 0x3fffffffffffffffL    # 1.9999999999999998

    .line 10
    cmp-long v0, p1, v0

    .line 12
    if-gez v0, :cond_1

    .line 14
    invoke-static {}, Lkotlinx/coroutines/c;->a()Lkotlinx/coroutines/b;

    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_0

    .line 20
    invoke-virtual {v0}, Lkotlinx/coroutines/b;->b()J

    .line 23
    move-result-wide v0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 28
    move-result-wide v0

    .line 29
    :goto_0
    new-instance v2, Lkotlinx/coroutines/r1$a;

    .line 31
    add-long/2addr p1, v0

    .line 32
    invoke-direct {v2, p0, p1, p2, p3}, Lkotlinx/coroutines/r1$a;-><init>(Lkotlinx/coroutines/r1;JLkotlinx/coroutines/n;)V

    .line 35
    invoke-virtual {p0, v0, v1, v2}, Lkotlinx/coroutines/r1;->p3(JLkotlinx/coroutines/r1$c;)V

    .line 38
    invoke-static {p3, v2}, Lkotlinx/coroutines/r;->a(Lkotlinx/coroutines/n;Lkotlinx/coroutines/m1;)V

    .line 41
    :cond_1
    return-void
.end method

.method protected h1()J
    .locals 6

    .prologue
    .line 1
    invoke-super {p0}, Lkotlinx/coroutines/q1;->h1()J

    .line 4
    move-result-wide v0

    .line 5
    const-wide/16 v2, 0x0

    .line 7
    cmp-long v0, v0, v2

    .line 9
    if-nez v0, :cond_0

    .line 11
    return-wide v2

    .line 12
    :cond_0
    sget-object v0, Lkotlinx/coroutines/r1;->f:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 14
    invoke-virtual {v0, p0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    move-result-object v0

    .line 18
    const-wide v4, 0x7fffffffffffffffL

    .line 23
    if-eqz v0, :cond_3

    .line 25
    instance-of v1, v0, Lkotlinx/coroutines/internal/f0;

    .line 27
    if-eqz v1, :cond_1

    .line 29
    check-cast v0, Lkotlinx/coroutines/internal/f0;

    .line 31
    invoke-virtual {v0}, Lkotlinx/coroutines/internal/f0;->m()Z

    .line 34
    move-result v0

    .line 35
    if-nez v0, :cond_3

    .line 37
    return-wide v2

    .line 38
    :cond_1
    invoke-static {}, Lkotlinx/coroutines/u1;->a()Lkotlinx/coroutines/internal/x0;

    .line 41
    move-result-object v1

    .line 42
    if-ne v0, v1, :cond_2

    .line 44
    return-wide v4

    .line 45
    :cond_2
    return-wide v2

    .line 46
    :cond_3
    sget-object v0, Lkotlinx/coroutines/r1;->g:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 48
    invoke-virtual {v0, p0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    move-result-object v0

    .line 52
    check-cast v0, Lkotlinx/coroutines/r1$d;

    .line 54
    if-eqz v0, :cond_7

    .line 56
    invoke-virtual {v0}, Lkotlinx/coroutines/internal/k1;->j()Lkotlinx/coroutines/internal/l1;

    .line 59
    move-result-object v0

    .line 60
    check-cast v0, Lkotlinx/coroutines/r1$c;

    .line 62
    if-nez v0, :cond_4

    .line 64
    goto :goto_1

    .line 65
    :cond_4
    iget-wide v0, v0, Lkotlinx/coroutines/r1$c;->a:J

    .line 67
    invoke-static {}, Lkotlinx/coroutines/c;->a()Lkotlinx/coroutines/b;

    .line 70
    move-result-object v4

    .line 71
    if-eqz v4, :cond_5

    .line 73
    invoke-virtual {v4}, Lkotlinx/coroutines/b;->b()J

    .line 76
    move-result-wide v4

    .line 77
    goto :goto_0

    .line 78
    :cond_5
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 81
    move-result-wide v4

    .line 82
    :goto_0
    sub-long/2addr v0, v4

    .line 83
    cmp-long v4, v0, v2

    .line 85
    if-gez v4, :cond_6

    .line 87
    return-wide v2

    .line 88
    :cond_6
    return-wide v0

    .line 89
    :cond_7
    :goto_1
    return-wide v4
.end method

.method public l0(JLjava/lang/Runnable;Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/m1;
    .locals 0
    .param p3    # Ljava/lang/Runnable;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/coroutines/CoroutineContext;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lkotlinx/coroutines/b1$a;->b(Lkotlinx/coroutines/b1;JLjava/lang/Runnable;Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/m1;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public p0(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .param p3    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->ERROR:Lkotlin/DeprecationLevel;
        message = "Deprecated without replacement as an internal method never intended for public use"
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Lkotlinx/coroutines/b1$a;->a(Lkotlinx/coroutines/b1;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final p3(JLkotlinx/coroutines/r1$c;)V
    .locals 2
    .param p3    # Lkotlinx/coroutines/r1$c;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Lkotlinx/coroutines/r1;->s3(JLkotlinx/coroutines/r1$c;)I

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 7
    const/4 v1, 0x1

    .line 8
    if-eq v0, v1, :cond_1

    .line 10
    const/4 p1, 0x2

    .line 11
    if-ne v0, p1, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 16
    const-string p2, "unexpected result"

    .line 18
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    throw p1

    .line 22
    :cond_1
    invoke-virtual {p0, p1, p2, p3}, Lkotlinx/coroutines/s1;->N1(JLkotlinx/coroutines/r1$c;)V

    .line 25
    return-void

    .line 26
    :cond_2
    invoke-direct {p0, p3}, Lkotlinx/coroutines/r1;->N3(Lkotlinx/coroutines/r1$c;)Z

    .line 29
    move-result p1

    .line 30
    if-eqz p1, :cond_3

    .line 32
    invoke-virtual {p0}, Lkotlinx/coroutines/s1;->Q1()V

    .line 35
    :cond_3
    :goto_0
    return-void
.end method

.method public final q0(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V
    .locals 0
    .param p1    # Lkotlin/coroutines/CoroutineContext;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Runnable;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0, p2}, Lkotlinx/coroutines/r1;->a2(Ljava/lang/Runnable;)V

    .line 4
    return-void
.end method

.method public shutdown()V
    .locals 4

    .prologue
    .line 1
    sget-object v0, Lkotlinx/coroutines/p3;->a:Lkotlinx/coroutines/p3;

    .line 3
    invoke-virtual {v0}, Lkotlinx/coroutines/p3;->c()V

    .line 6
    const/4 v0, 0x1

    .line 7
    invoke-direct {p0, v0}, Lkotlinx/coroutines/r1;->D3(Z)V

    .line 10
    invoke-direct {p0}, Lkotlinx/coroutines/r1;->T1()V

    .line 13
    :cond_0
    invoke-virtual {p0}, Lkotlinx/coroutines/r1;->F1()J

    .line 16
    move-result-wide v0

    .line 17
    const-wide/16 v2, 0x0

    .line 19
    cmp-long v0, v0, v2

    .line 21
    if-lez v0, :cond_0

    .line 23
    invoke-direct {p0}, Lkotlinx/coroutines/r1;->Y2()V

    .line 26
    return-void
.end method

.method protected u1()Z
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Lkotlinx/coroutines/q1;->B1()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 8
    return v1

    .line 9
    :cond_0
    sget-object v0, Lkotlinx/coroutines/r1;->g:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 11
    invoke-virtual {v0, p0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Lkotlinx/coroutines/r1$d;

    .line 17
    if-eqz v0, :cond_1

    .line 19
    invoke-virtual {v0}, Lkotlinx/coroutines/internal/k1;->i()Z

    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_1

    .line 25
    return v1

    .line 26
    :cond_1
    sget-object v0, Lkotlinx/coroutines/r1;->f:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 28
    invoke-virtual {v0, p0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    move-result-object v0

    .line 32
    const/4 v2, 0x1

    .line 33
    if-nez v0, :cond_2

    .line 35
    return v2

    .line 36
    :cond_2
    instance-of v3, v0, Lkotlinx/coroutines/internal/f0;

    .line 38
    if-eqz v3, :cond_3

    .line 40
    check-cast v0, Lkotlinx/coroutines/internal/f0;

    .line 42
    invoke-virtual {v0}, Lkotlinx/coroutines/internal/f0;->m()Z

    .line 45
    move-result v0

    .line 46
    return v0

    .line 47
    :cond_3
    invoke-static {}, Lkotlinx/coroutines/u1;->a()Lkotlinx/coroutines/internal/x0;

    .line 50
    move-result-object v3

    .line 51
    if-ne v0, v3, :cond_4

    .line 53
    return v2

    .line 54
    :cond_4
    return v1
.end method

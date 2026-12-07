.class final Landroidx/compose/runtime/s7;
.super Landroidx/compose/runtime/a8;
.source "SnapshotFlow.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSnapshotFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotFlow.kt\nandroidx/compose/runtime/SingleSubscriptionSnapshotFlowManager\n+ 2 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 3 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 4 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 5 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,587:1\n49#2,4:588\n49#2,4:592\n49#2,4:596\n49#2,4:602\n33#3:600\n33#3:601\n33#3:631\n231#4,3:606\n200#4,7:609\n211#4,3:617\n214#4,9:621\n234#4:630\n256#4,2:632\n231#4,3:634\n200#4,7:637\n211#4,3:645\n214#4,9:649\n234#4:658\n258#4:659\n1399#5:616\n1270#5:620\n1399#5:644\n1270#5:648\n*S KotlinDebug\n*F\n+ 1 SnapshotFlow.kt\nandroidx/compose/runtime/SingleSubscriptionSnapshotFlowManager\n*L\n275#1:588,4\n293#1:592,4\n302#1:596,4\n360#1:602,4\n319#1:600\n344#1:601\n258#1:631\n368#1:606,3\n368#1:609,7\n368#1:617,3\n368#1:621,9\n368#1:630\n266#1:632,2\n266#1:634,3\n266#1:637,7\n266#1:645,3\n266#1:649,9\n266#1:658\n266#1:659\n368#1:616\n368#1:620\n266#1:644\n266#1:648\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0002\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0003J%\u0010\n\u001a\u00020\u00042\u000c\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\t\u001a\u00020\u0008H\u0010\u00a2\u0006\u0004\u0008\n\u0010\u000bJ)\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0008\u0012\u0004\u0012\u00020\u00040\u000c2\u000c\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u0006H\u0010\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u001d\u0010\u000f\u001a\u00020\u00042\u000c\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u0006H\u0010\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0010\u00a2\u0006\u0004\u0008\u0011\u0010\u0003J\u001d\u0010\u0012\u001a\u00020\u00042\u000c\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u0006H\u0010\u00a2\u0006\u0004\u0008\u0012\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u0004H\u0010\u00a2\u0006\u0004\u0008\u0013\u0010\u0003J\r\u0010\u0015\u001a\u00020\u0014\u00a2\u0006\u0004\u0008\u0015\u0010\u0016R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0017R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u0017R\u001e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u001cR\u001e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u001cR*\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001f\u0010 \u001a\u0004\u0008!\u0010\"\"\u0004\u0008#\u0010\u0010R \u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0008\u0012\u0004\u0012\u00020\u00040\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010%R\u0014\u0010*\u001a\u00020\'8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008(\u0010)\u00a8\u0006+"
    }
    d2 = {
        "Landroidx/compose/runtime/s7;",
        "Landroidx/compose/runtime/a8;",
        "<init>",
        "()V",
        "",
        "k",
        "Lkotlinx/coroutines/channels/m0;",
        "channel",
        "",
        "obj",
        "h",
        "(Lkotlinx/coroutines/channels/m0;Ljava/lang/Object;)V",
        "Lkotlin/Function1;",
        "e",
        "(Lkotlinx/coroutines/channels/m0;)Lkotlin/jvm/functions/Function1;",
        "a",
        "(Lkotlinx/coroutines/channels/m0;)V",
        "b",
        "f",
        "c",
        "Landroidx/compose/runtime/z4;",
        "m",
        "()Landroidx/compose/runtime/z4;",
        "Ljava/lang/Object;",
        "soleWatchedObject",
        "d",
        "workingSoleWatchedObject",
        "Landroidx/collection/s2;",
        "Landroidx/collection/s2;",
        "watchSet",
        "workingWatchSet",
        "g",
        "Lkotlinx/coroutines/channels/m0;",
        "l",
        "()Lkotlinx/coroutines/channels/m0;",
        "o",
        "subscribedChannel",
        "Lkotlin/jvm/functions/Function1;",
        "readObserverCache",
        "Landroidx/compose/runtime/snapshots/h;",
        "i",
        "Landroidx/compose/runtime/snapshots/h;",
        "unregisterApplyObserver",
        "runtime"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nSnapshotFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotFlow.kt\nandroidx/compose/runtime/SingleSubscriptionSnapshotFlowManager\n+ 2 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 3 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 4 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 5 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,587:1\n49#2,4:588\n49#2,4:592\n49#2,4:596\n49#2,4:602\n33#3:600\n33#3:601\n33#3:631\n231#4,3:606\n200#4,7:609\n211#4,3:617\n214#4,9:621\n234#4:630\n256#4,2:632\n231#4,3:634\n200#4,7:637\n211#4,3:645\n214#4,9:649\n234#4:658\n258#4:659\n1399#5:616\n1270#5:620\n1399#5:644\n1270#5:648\n*S KotlinDebug\n*F\n+ 1 SnapshotFlow.kt\nandroidx/compose/runtime/SingleSubscriptionSnapshotFlowManager\n*L\n275#1:588,4\n293#1:592,4\n302#1:596,4\n360#1:602,4\n319#1:600\n344#1:601\n258#1:631\n368#1:606,3\n368#1:609,7\n368#1:617,3\n368#1:621,9\n368#1:630\n266#1:632,2\n266#1:634,3\n266#1:637,7\n266#1:645,3\n266#1:649,9\n266#1:658\n266#1:659\n368#1:616\n368#1:620\n266#1:644\n266#1:648\n*E\n"
    }
.end annotation


# instance fields
.field private c:Ljava/lang/Object;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private d:Ljava/lang/Object;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private e:Landroidx/collection/s2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/s2<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private f:Landroidx/collection/s2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/s2<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private g:Lkotlinx/coroutines/channels/m0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/channels/m0<",
            "-",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private final h:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Object;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final i:Landroidx/compose/runtime/snapshots/h;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/runtime/a8;-><init>()V

    .line 4
    new-instance v0, Landroidx/compose/runtime/q7;

    .line 6
    invoke-direct {v0, p0}, Landroidx/compose/runtime/q7;-><init>(Landroidx/compose/runtime/s7;)V

    .line 9
    iput-object v0, p0, Landroidx/compose/runtime/s7;->h:Lkotlin/jvm/functions/Function1;

    .line 11
    sget-object v0, Landroidx/compose/runtime/snapshots/m;->e:Landroidx/compose/runtime/snapshots/m$a;

    .line 13
    new-instance v1, Landroidx/compose/runtime/r7;

    .line 15
    invoke-direct {v1, p0}, Landroidx/compose/runtime/r7;-><init>(Landroidx/compose/runtime/s7;)V

    .line 18
    invoke-virtual {v0, v1}, Landroidx/compose/runtime/snapshots/m$a;->t(Lkotlin/jvm/functions/Function2;)Landroidx/compose/runtime/snapshots/h;

    .line 21
    move-result-object v0

    .line 22
    iput-object v0, p0, Landroidx/compose/runtime/s7;->i:Landroidx/compose/runtime/snapshots/h;

    .line 24
    return-void
.end method

.method public static synthetic i(Landroidx/compose/runtime/s7;Ljava/util/Set;Landroidx/compose/runtime/snapshots/m;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/runtime/s7;->p(Landroidx/compose/runtime/s7;Ljava/util/Set;Landroidx/compose/runtime/snapshots/m;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic j(Landroidx/compose/runtime/s7;Ljava/lang/Object;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/runtime/s7;->n(Landroidx/compose/runtime/s7;Ljava/lang/Object;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final k()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/compose/runtime/s7;->d:Ljava/lang/Object;

    .line 4
    iput-object v0, p0, Landroidx/compose/runtime/s7;->f:Landroidx/collection/s2;

    .line 6
    return-void
.end method

.method private static final n(Landroidx/compose/runtime/s7;Ljava/lang/Object;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/s7;->g:Lkotlinx/coroutines/channels/m0;

    .line 3
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 6
    invoke-virtual {p0, v0, p1}, Landroidx/compose/runtime/s7;->h(Lkotlinx/coroutines/channels/m0;Ljava/lang/Object;)V

    .line 9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    return-object p0
.end method

.method private static final p(Landroidx/compose/runtime/s7;Ljava/util/Set;Landroidx/compose/runtime/snapshots/m;)Lkotlin/Unit;
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    invoke-virtual {v0}, Landroidx/compose/runtime/a8;->d()Ljava/lang/Object;

    .line 8
    move-result-object v2

    .line 9
    monitor-enter v2

    .line 10
    :try_start_0
    iget-object v3, v0, Landroidx/compose/runtime/s7;->e:Landroidx/collection/s2;

    .line 12
    if-nez v3, :cond_0

    .line 14
    check-cast v1, Ljava/lang/Iterable;

    .line 16
    iget-object v3, v0, Landroidx/compose/runtime/s7;->c:Ljava/lang/Object;

    .line 18
    invoke-static {v1, v3}, Lkotlin/collections/CollectionsKt;->a2(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_4

    .line 24
    iget-object v0, v0, Landroidx/compose/runtime/s7;->g:Lkotlinx/coroutines/channels/m0;

    .line 26
    goto :goto_2

    .line 27
    :catchall_0
    move-exception v0

    .line 28
    goto :goto_3

    .line 29
    :cond_0
    iget-object v4, v3, Landroidx/collection/j3;->b:[Ljava/lang/Object;

    .line 31
    iget-object v3, v3, Landroidx/collection/j3;->a:[J

    .line 33
    array-length v5, v3

    .line 34
    add-int/lit8 v5, v5, -0x2

    .line 36
    if-ltz v5, :cond_4

    .line 38
    const/4 v6, 0x0

    .line 39
    move v7, v6

    .line 40
    :goto_0
    aget-wide v8, v3, v7

    .line 42
    not-long v10, v8

    .line 43
    const/4 v12, 0x7

    .line 44
    shl-long/2addr v10, v12

    .line 45
    and-long/2addr v10, v8

    .line 46
    const-wide v12, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 51
    and-long/2addr v10, v12

    .line 52
    cmp-long v10, v10, v12

    .line 54
    if-eqz v10, :cond_3

    .line 56
    sub-int v10, v7, v5

    .line 58
    not-int v10, v10

    .line 59
    ushr-int/lit8 v10, v10, 0x1f

    .line 61
    const/16 v11, 0x8

    .line 63
    rsub-int/lit8 v10, v10, 0x8

    .line 65
    move v12, v6

    .line 66
    :goto_1
    if-ge v12, v10, :cond_2

    .line 68
    const-wide/16 v13, 0xff

    .line 70
    and-long/2addr v13, v8

    .line 71
    const-wide/16 v15, 0x80

    .line 73
    cmp-long v13, v13, v15

    .line 75
    if-gez v13, :cond_1

    .line 77
    shl-int/lit8 v13, v7, 0x3

    .line 79
    add-int/2addr v13, v12

    .line 80
    aget-object v13, v4, v13

    .line 82
    invoke-interface {v1, v13}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 85
    move-result v13

    .line 86
    if-eqz v13, :cond_1

    .line 88
    iget-object v0, v0, Landroidx/compose/runtime/s7;->g:Lkotlinx/coroutines/channels/m0;

    .line 90
    goto :goto_2

    .line 91
    :cond_1
    shr-long/2addr v8, v11

    .line 92
    add-int/lit8 v12, v12, 0x1

    .line 94
    goto :goto_1

    .line 95
    :cond_2
    if-ne v10, v11, :cond_4

    .line 97
    :cond_3
    if-eq v7, v5, :cond_4

    .line 99
    add-int/lit8 v7, v7, 0x1

    .line 101
    goto :goto_0

    .line 102
    :cond_4
    const/4 v0, 0x0

    .line 103
    :goto_2
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 105
    monitor-exit v2

    .line 106
    if-eqz v0, :cond_5

    .line 108
    invoke-interface {v0, v1}, Lkotlinx/coroutines/channels/m0;->n(Ljava/lang/Object;)Ljava/lang/Object;

    .line 111
    :cond_5
    return-object v1

    .line 112
    :goto_3
    monitor-exit v2

    .line 113
    throw v0
.end method


# virtual methods
.method public a(Lkotlinx/coroutines/channels/m0;)V
    .locals 0
    .param p1    # Lkotlinx/coroutines/channels/m0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/channels/m0<",
            "-",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/runtime/s7;->k()V

    .line 4
    return-void
.end method

.method public b()V
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/a8;->d()Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    monitor-enter v0

    .line 6
    :try_start_0
    iget-object v1, p0, Landroidx/compose/runtime/s7;->d:Ljava/lang/Object;

    .line 8
    iput-object v1, p0, Landroidx/compose/runtime/s7;->c:Ljava/lang/Object;

    .line 10
    iget-object v1, p0, Landroidx/compose/runtime/s7;->f:Landroidx/collection/s2;

    .line 12
    if-nez v1, :cond_0

    .line 14
    const/4 v1, 0x0

    .line 15
    iput-object v1, p0, Landroidx/compose/runtime/s7;->e:Landroidx/collection/s2;

    .line 17
    goto :goto_0

    .line 18
    :catchall_0
    move-exception v1

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    iget-object v1, p0, Landroidx/compose/runtime/s7;->e:Landroidx/collection/s2;

    .line 22
    if-nez v1, :cond_1

    .line 24
    invoke-static {}, Landroidx/collection/k3;->b()Landroidx/collection/s2;

    .line 27
    move-result-object v1

    .line 28
    iput-object v1, p0, Landroidx/compose/runtime/s7;->e:Landroidx/collection/s2;

    .line 30
    :cond_1
    iget-object v1, p0, Landroidx/compose/runtime/s7;->e:Landroidx/collection/s2;

    .line 32
    iget-object v2, p0, Landroidx/compose/runtime/s7;->f:Landroidx/collection/s2;

    .line 34
    iput-object v2, p0, Landroidx/compose/runtime/s7;->e:Landroidx/collection/s2;

    .line 36
    iput-object v1, p0, Landroidx/compose/runtime/s7;->f:Landroidx/collection/s2;

    .line 38
    :goto_0
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    monitor-exit v0

    .line 41
    return-void

    .line 42
    :goto_1
    monitor-exit v0

    .line 43
    throw v1
.end method

.method public c()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/s7;->i:Landroidx/compose/runtime/snapshots/h;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/snapshots/h;->dispose()V

    .line 6
    invoke-direct {p0}, Landroidx/compose/runtime/s7;->k()V

    .line 9
    invoke-virtual {p0}, Landroidx/compose/runtime/a8;->d()Ljava/lang/Object;

    .line 12
    move-result-object v0

    .line 13
    monitor-enter v0

    .line 14
    const/4 v1, 0x0

    .line 15
    :try_start_0
    iput-object v1, p0, Landroidx/compose/runtime/s7;->g:Lkotlinx/coroutines/channels/m0;

    .line 17
    iput-object v1, p0, Landroidx/compose/runtime/s7;->c:Ljava/lang/Object;

    .line 19
    iput-object v1, p0, Landroidx/compose/runtime/s7;->e:Landroidx/collection/s2;

    .line 21
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    monitor-exit v0

    .line 24
    return-void

    .line 25
    :catchall_0
    move-exception v1

    .line 26
    monitor-exit v0

    .line 27
    throw v1
.end method

.method public e(Lkotlinx/coroutines/channels/m0;)Lkotlin/jvm/functions/Function1;
    .locals 1
    .param p1    # Lkotlinx/coroutines/channels/m0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/channels/m0<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Object;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/s7;->g:Lkotlinx/coroutines/channels/m0;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    goto :goto_1

    .line 14
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 15
    :goto_1
    if-nez v0, :cond_2

    .line 17
    const-string v0, "Requested a SingleSubscriptionSnapshotFlowManager to manage multiple subscriptions"

    .line 19
    invoke-static {v0}, Landroidx/compose/runtime/z5;->e(Ljava/lang/String;)V

    .line 22
    :cond_2
    iput-object p1, p0, Landroidx/compose/runtime/s7;->g:Lkotlinx/coroutines/channels/m0;

    .line 24
    iget-object p1, p0, Landroidx/compose/runtime/s7;->h:Lkotlin/jvm/functions/Function1;

    .line 26
    return-object p1
.end method

.method public f(Lkotlinx/coroutines/channels/m0;)V
    .locals 0
    .param p1    # Lkotlinx/coroutines/channels/m0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/channels/m0<",
            "-",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, Landroidx/compose/runtime/s7;->g:Lkotlinx/coroutines/channels/m0;

    .line 4
    invoke-direct {p0}, Landroidx/compose/runtime/s7;->k()V

    .line 7
    invoke-virtual {p0}, Landroidx/compose/runtime/s7;->b()V

    .line 10
    return-void
.end method

.method public h(Lkotlinx/coroutines/channels/m0;Ljava/lang/Object;)V
    .locals 1
    .param p1    # Lkotlinx/coroutines/channels/m0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/channels/m0<",
            "-",
            "Lkotlin/Unit;",
            ">;",
            "Ljava/lang/Object;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/s7;->g:Lkotlinx/coroutines/channels/m0;

    .line 3
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    if-nez p1, :cond_0

    .line 9
    const-string p1, "Requested a SingleSubscriptionSnapshotFlowManager to manage multiple subscriptions"

    .line 11
    invoke-static {p1}, Landroidx/compose/runtime/z5;->e(Ljava/lang/String;)V

    .line 14
    :cond_0
    iget-object p1, p0, Landroidx/compose/runtime/s7;->f:Landroidx/collection/s2;

    .line 16
    iget-object v0, p0, Landroidx/compose/runtime/s7;->d:Ljava/lang/Object;

    .line 18
    if-nez p1, :cond_2

    .line 20
    if-nez v0, :cond_1

    .line 22
    iput-object p2, p0, Landroidx/compose/runtime/s7;->d:Ljava/lang/Object;

    .line 24
    return-void

    .line 25
    :cond_1
    invoke-static {}, Landroidx/collection/k3;->b()Landroidx/collection/s2;

    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p1, v0}, Landroidx/collection/s2;->C(Ljava/lang/Object;)Z

    .line 32
    invoke-virtual {p1, p2}, Landroidx/collection/s2;->C(Ljava/lang/Object;)Z

    .line 35
    iput-object p1, p0, Landroidx/compose/runtime/s7;->f:Landroidx/collection/s2;

    .line 37
    const/4 p1, 0x0

    .line 38
    iput-object p1, p0, Landroidx/compose/runtime/s7;->d:Ljava/lang/Object;

    .line 40
    return-void

    .line 41
    :cond_2
    if-nez v0, :cond_3

    .line 43
    const/4 v0, 0x1

    .line 44
    goto :goto_0

    .line 45
    :cond_3
    const/4 v0, 0x0

    .line 46
    :goto_0
    if-nez v0, :cond_4

    .line 48
    const-string v0, "workingSoleWatchedObject must be null when workingWatchSet is non-null"

    .line 50
    invoke-static {v0}, Landroidx/compose/runtime/z5;->e(Ljava/lang/String;)V

    .line 53
    :cond_4
    invoke-virtual {p1, p2}, Landroidx/collection/s2;->C(Ljava/lang/Object;)Z

    .line 56
    return-void
.end method

.method public final l()Lkotlinx/coroutines/channels/m0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlinx/coroutines/channels/m0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/s7;->g:Lkotlinx/coroutines/channels/m0;

    .line 3
    return-object v0
.end method

.method public final m()Landroidx/compose/runtime/z4;
    .locals 17
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    new-instance v1, Landroidx/compose/runtime/z4;

    .line 5
    invoke-direct {v1}, Landroidx/compose/runtime/z4;-><init>()V

    .line 8
    iget-object v2, v0, Landroidx/compose/runtime/s7;->g:Lkotlinx/coroutines/channels/m0;

    .line 10
    const/4 v3, 0x0

    .line 11
    if-eqz v2, :cond_0

    .line 13
    const/4 v4, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move v4, v3

    .line 16
    :goto_0
    if-nez v4, :cond_1

    .line 18
    const-string v4, "promote must only be called when a manager is managing subscriptions for one channel and needs to start managing them for a second"

    .line 20
    invoke-static {v4}, Landroidx/compose/runtime/z5;->e(Ljava/lang/String;)V

    .line 23
    :cond_1
    iget-object v4, v0, Landroidx/compose/runtime/s7;->e:Landroidx/collection/s2;

    .line 25
    if-nez v4, :cond_2

    .line 27
    iget-object v3, v0, Landroidx/compose/runtime/s7;->c:Ljava/lang/Object;

    .line 29
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 32
    invoke-virtual {v1, v2, v3}, Landroidx/compose/runtime/z4;->h(Lkotlinx/coroutines/channels/m0;Ljava/lang/Object;)V

    .line 35
    goto :goto_3

    .line 36
    :cond_2
    iget-object v5, v4, Landroidx/collection/j3;->b:[Ljava/lang/Object;

    .line 38
    iget-object v4, v4, Landroidx/collection/j3;->a:[J

    .line 40
    array-length v6, v4

    .line 41
    add-int/lit8 v6, v6, -0x2

    .line 43
    if-ltz v6, :cond_6

    .line 45
    move v7, v3

    .line 46
    :goto_1
    aget-wide v8, v4, v7

    .line 48
    not-long v10, v8

    .line 49
    const/4 v12, 0x7

    .line 50
    shl-long/2addr v10, v12

    .line 51
    and-long/2addr v10, v8

    .line 52
    const-wide v12, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 57
    and-long/2addr v10, v12

    .line 58
    cmp-long v10, v10, v12

    .line 60
    if-eqz v10, :cond_5

    .line 62
    sub-int v10, v7, v6

    .line 64
    not-int v10, v10

    .line 65
    ushr-int/lit8 v10, v10, 0x1f

    .line 67
    const/16 v11, 0x8

    .line 69
    rsub-int/lit8 v10, v10, 0x8

    .line 71
    move v12, v3

    .line 72
    :goto_2
    if-ge v12, v10, :cond_4

    .line 74
    const-wide/16 v13, 0xff

    .line 76
    and-long/2addr v13, v8

    .line 77
    const-wide/16 v15, 0x80

    .line 79
    cmp-long v13, v13, v15

    .line 81
    if-gez v13, :cond_3

    .line 83
    shl-int/lit8 v13, v7, 0x3

    .line 85
    add-int/2addr v13, v12

    .line 86
    aget-object v13, v5, v13

    .line 88
    invoke-virtual {v1, v2, v13}, Landroidx/compose/runtime/z4;->h(Lkotlinx/coroutines/channels/m0;Ljava/lang/Object;)V

    .line 91
    :cond_3
    shr-long/2addr v8, v11

    .line 92
    add-int/lit8 v12, v12, 0x1

    .line 94
    goto :goto_2

    .line 95
    :cond_4
    if-ne v10, v11, :cond_6

    .line 97
    :cond_5
    if-eq v7, v6, :cond_6

    .line 99
    add-int/lit8 v7, v7, 0x1

    .line 101
    goto :goto_1

    .line 102
    :cond_6
    :goto_3
    invoke-virtual {v1}, Landroidx/compose/runtime/z4;->b()V

    .line 105
    invoke-virtual {v0}, Landroidx/compose/runtime/s7;->c()V

    .line 108
    return-object v1
.end method

.method public final o(Lkotlinx/coroutines/channels/m0;)V
    .locals 0
    .param p1    # Lkotlinx/coroutines/channels/m0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/channels/m0<",
            "-",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/runtime/s7;->g:Lkotlinx/coroutines/channels/m0;

    .line 3
    return-void
.end method

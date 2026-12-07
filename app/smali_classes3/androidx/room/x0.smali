.class public final Landroidx/room/x0;
.super Ljava/lang/Object;
.source "InvalidationTracker.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/room/x0$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nInvalidationTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InvalidationTracker.kt\nandroidx/room/ObservedTableStates\n+ 2 ReentrantLock.kt\nandroidx/room/concurrent/ReentrantLockKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,640:1\n28#2,3:641\n28#2,5:644\n32#2:649\n28#2,3:650\n32#2:655\n28#2,3:656\n32#2:661\n28#2,5:662\n28#2,5:667\n13493#3,2:653\n13493#3,2:659\n*S KotlinDebug\n*F\n+ 1 InvalidationTracker.kt\nandroidx/room/ObservedTableStates\n*L\n526#1:641,3\n529#1:644,5\n526#1:649\n563#1:650,3\n563#1:655\n581#1:656,3\n581#1:661\n595#1:662,5\n601#1:667,5\n565#1:653,2\n583#1:659,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0016\n\u0002\u0008\u0003\n\u0002\u0010\u0018\n\u0002\u0008\u000b\u0008\u0000\u0018\u00002\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J-\u0010\u000b\u001a\u00020\t2\u0018\u0010\n\u001a\u0014\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00080\u0007\u0012\u0004\u0012\u00020\t0\u0006H\u0080\u0008\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0000\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0000\u00a2\u0006\u0004\u0008\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\tH\u0000\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\tH\u0000\u00a2\u0006\u0004\u0008\u0015\u0010\u0014R\u0018\u0010\u001a\u001a\u00060\u0016j\u0002`\u00178\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0083\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0083\u0004\u00a2\u0006\u0006\n\u0004\u0008 \u0010!R\u0016\u0010%\u001a\u00020\u000f8\u0002@\u0002X\u0083\u000e\u00a2\u0006\u0006\n\u0004\u0008#\u0010$R\u0018\u0010\'\u001a\u00060\u0016j\u0002`\u00178\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008&\u0010\u0019R\u0016\u0010)\u001a\u00020\u000f8\u0002@\u0002X\u0083\u000e\u00a2\u0006\u0006\n\u0004\u0008(\u0010$\u0082\u0002\u0007\n\u0005\u0008\u009920\u0001\u00a8\u0006*"
    }
    d2 = {
        "Landroidx/room/x0;",
        "",
        "",
        "size",
        "<init>",
        "(I)V",
        "Lkotlin/Function1;",
        "",
        "Landroidx/room/x0$a;",
        "",
        "action",
        "k",
        "(Lkotlin/jvm/functions/Function1;)V",
        "",
        "tableIds",
        "",
        "i",
        "([I)Z",
        "j",
        "l",
        "()V",
        "h",
        "Ljava/util/concurrent/locks/ReentrantLock;",
        "Landroidx/room/concurrent/ReentrantLock;",
        "a",
        "Ljava/util/concurrent/locks/ReentrantLock;",
        "lock",
        "",
        "b",
        "[J",
        "tableObserversCount",
        "",
        "c",
        "[Z",
        "tableObservedState",
        "d",
        "Z",
        "needsSync",
        "e",
        "onSyncLock",
        "f",
        "inProgressSync",
        "room-runtime"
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
        "SMAP\nInvalidationTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InvalidationTracker.kt\nandroidx/room/ObservedTableStates\n+ 2 ReentrantLock.kt\nandroidx/room/concurrent/ReentrantLockKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,640:1\n28#2,3:641\n28#2,5:644\n32#2:649\n28#2,3:650\n32#2:655\n28#2,3:656\n32#2:661\n28#2,5:662\n28#2,5:667\n13493#3,2:653\n13493#3,2:659\n*S KotlinDebug\n*F\n+ 1 InvalidationTracker.kt\nandroidx/room/ObservedTableStates\n*L\n526#1:641,3\n529#1:644,5\n526#1:649\n563#1:650,3\n563#1:655\n581#1:656,3\n581#1:661\n595#1:662,5\n601#1:667,5\n565#1:653,2\n583#1:659,2\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Ljava/util/concurrent/locks/ReentrantLock;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:[J
    .annotation build Landroidx/annotation/b0;
        value = "lock"
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:[Z
    .annotation build Landroidx/annotation/b0;
        value = "lock"
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private volatile d:Z
    .annotation build Landroidx/annotation/b0;
        value = "lock"
    .end annotation
.end field

.field private final e:Ljava/util/concurrent/locks/ReentrantLock;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private volatile f:Z
    .annotation build Landroidx/annotation/b0;
        value = "onSyncLock"
    .end annotation
.end field


# direct methods
.method public constructor <init>(I)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/util/concurrent/locks/ReentrantLock;

    .line 6
    invoke-direct {v0}, Ljava/util/concurrent/locks/ReentrantLock;-><init>()V

    .line 9
    iput-object v0, p0, Landroidx/room/x0;->a:Ljava/util/concurrent/locks/ReentrantLock;

    .line 11
    new-array v0, p1, [J

    .line 13
    iput-object v0, p0, Landroidx/room/x0;->b:[J

    .line 15
    new-array p1, p1, [Z

    .line 17
    iput-object p1, p0, Landroidx/room/x0;->c:[Z

    .line 19
    new-instance p1, Ljava/util/concurrent/locks/ReentrantLock;

    .line 21
    invoke-direct {p1}, Ljava/util/concurrent/locks/ReentrantLock;-><init>()V

    .line 24
    iput-object p1, p0, Landroidx/room/x0;->e:Ljava/util/concurrent/locks/ReentrantLock;

    .line 26
    return-void
.end method

.method public static final synthetic a(Landroidx/room/x0;)Ljava/util/concurrent/locks/ReentrantLock;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/room/x0;->a:Ljava/util/concurrent/locks/ReentrantLock;

    .line 3
    return-object p0
.end method

.method public static final synthetic b(Landroidx/room/x0;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/room/x0;->d:Z

    .line 3
    return p0
.end method

.method public static final synthetic c(Landroidx/room/x0;)Ljava/util/concurrent/locks/ReentrantLock;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/room/x0;->e:Ljava/util/concurrent/locks/ReentrantLock;

    .line 3
    return-object p0
.end method

.method public static final synthetic d(Landroidx/room/x0;)[Z
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/room/x0;->c:[Z

    .line 3
    return-object p0
.end method

.method public static final synthetic e(Landroidx/room/x0;)[J
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/room/x0;->b:[J

    .line 3
    return-object p0
.end method

.method public static final synthetic f(Landroidx/room/x0;Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/room/x0;->f:Z

    .line 3
    return-void
.end method

.method public static final synthetic g(Landroidx/room/x0;Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/room/x0;->d:Z

    .line 3
    return-void
.end method


# virtual methods
.method public final h()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/room/x0;->a:Ljava/util/concurrent/locks/ReentrantLock;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantLock;->lock()V

    .line 6
    const/4 v1, 0x1

    .line 7
    :try_start_0
    iput-boolean v1, p0, Landroidx/room/x0;->d:Z

    .line 9
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 14
    return-void

    .line 15
    :catchall_0
    move-exception v1

    .line 16
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 19
    throw v1
.end method

.method public final i([I)Z
    .locals 12
    .param p1    # [I
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "tableIds"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/room/x0;->a:Ljava/util/concurrent/locks/ReentrantLock;

    .line 8
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantLock;->lock()V

    .line 11
    :try_start_0
    array-length v1, p1

    .line 12
    const/4 v2, 0x0

    .line 13
    move v3, v2

    .line 14
    move v4, v3

    .line 15
    :goto_0
    const/4 v5, 0x1

    .line 16
    if-ge v3, v1, :cond_1

    .line 18
    aget v6, p1, v3

    .line 20
    iget-object v7, p0, Landroidx/room/x0;->b:[J

    .line 22
    aget-wide v8, v7, v6

    .line 24
    const-wide/16 v10, 0x1

    .line 26
    add-long/2addr v10, v8

    .line 27
    aput-wide v10, v7, v6

    .line 29
    const-wide/16 v6, 0x0

    .line 31
    cmp-long v6, v8, v6

    .line 33
    if-nez v6, :cond_0

    .line 35
    iput-boolean v5, p0, Landroidx/room/x0;->d:Z

    .line 37
    move v4, v5

    .line 38
    goto :goto_1

    .line 39
    :catchall_0
    move-exception p1

    .line 40
    goto :goto_2

    .line 41
    :cond_0
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 43
    goto :goto_0

    .line 44
    :cond_1
    if-nez v4, :cond_2

    .line 46
    iget-boolean p1, p0, Landroidx/room/x0;->d:Z

    .line 48
    if-nez p1, :cond_2

    .line 50
    iget-boolean p1, p0, Landroidx/room/x0;->f:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    if-eqz p1, :cond_3

    .line 54
    :cond_2
    move v2, v5

    .line 55
    :cond_3
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 58
    return v2

    .line 59
    :goto_2
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 62
    throw p1
.end method

.method public final j([I)Z
    .locals 14
    .param p1    # [I
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "tableIds"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/room/x0;->a:Ljava/util/concurrent/locks/ReentrantLock;

    .line 8
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantLock;->lock()V

    .line 11
    :try_start_0
    array-length v1, p1

    .line 12
    const/4 v2, 0x0

    .line 13
    move v3, v2

    .line 14
    move v4, v3

    .line 15
    :goto_0
    const/4 v5, 0x1

    .line 16
    if-ge v3, v1, :cond_1

    .line 18
    aget v6, p1, v3

    .line 20
    iget-object v7, p0, Landroidx/room/x0;->b:[J

    .line 22
    aget-wide v8, v7, v6

    .line 24
    const-wide/16 v10, 0x1

    .line 26
    sub-long v12, v8, v10

    .line 28
    aput-wide v12, v7, v6

    .line 30
    cmp-long v6, v8, v10

    .line 32
    if-nez v6, :cond_0

    .line 34
    iput-boolean v5, p0, Landroidx/room/x0;->d:Z

    .line 36
    move v4, v5

    .line 37
    goto :goto_1

    .line 38
    :catchall_0
    move-exception p1

    .line 39
    goto :goto_2

    .line 40
    :cond_0
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    if-nez v4, :cond_2

    .line 45
    iget-boolean p1, p0, Landroidx/room/x0;->d:Z

    .line 47
    if-nez p1, :cond_2

    .line 49
    iget-boolean p1, p0, Landroidx/room/x0;->f:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    if-eqz p1, :cond_3

    .line 53
    :cond_2
    move v2, v5

    .line 54
    :cond_3
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 57
    return v2

    .line 58
    :goto_2
    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 61
    throw p1
.end method

.method public final k(Lkotlin/jvm/functions/Function1;)V
    .locals 17
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-[",
            "Landroidx/room/x0$a;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move-object/from16 v0, p1

    .line 5
    const-string v2, "action"

    .line 7
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    iget-object v2, v1, Landroidx/room/x0;->e:Ljava/util/concurrent/locks/ReentrantLock;

    .line 12
    invoke-virtual {v2}, Ljava/util/concurrent/locks/ReentrantLock;->lock()V

    .line 15
    const/4 v3, 0x1

    .line 16
    :try_start_0
    iput-boolean v3, v1, Landroidx/room/x0;->f:Z

    .line 18
    iget-object v4, v1, Landroidx/room/x0;->a:Ljava/util/concurrent/locks/ReentrantLock;

    .line 20
    invoke-virtual {v4}, Ljava/util/concurrent/locks/ReentrantLock;->lock()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 23
    :try_start_1
    iget-boolean v5, v1, Landroidx/room/x0;->d:Z

    .line 25
    const/4 v6, 0x0

    .line 26
    const/4 v7, 0x0

    .line 27
    if-nez v5, :cond_0

    .line 29
    goto :goto_4

    .line 30
    :cond_0
    iput-boolean v7, v1, Landroidx/room/x0;->d:Z

    .line 32
    iget-object v5, v1, Landroidx/room/x0;->b:[J

    .line 34
    array-length v5, v5

    .line 35
    new-array v8, v5, [Landroidx/room/x0$a;

    .line 37
    move v9, v7

    .line 38
    move v10, v9

    .line 39
    :goto_0
    if-ge v9, v5, :cond_4

    .line 41
    iget-object v11, v1, Landroidx/room/x0;->b:[J

    .line 43
    aget-wide v12, v11, v9

    .line 45
    const-wide/16 v14, 0x0

    .line 47
    cmp-long v11, v12, v14

    .line 49
    if-lez v11, :cond_1

    .line 51
    move v11, v3

    .line 52
    goto :goto_1

    .line 53
    :cond_1
    move v11, v7

    .line 54
    :goto_1
    iget-object v12, v1, Landroidx/room/x0;->c:[Z

    .line 56
    aget-boolean v13, v12, v9

    .line 58
    if-eq v11, v13, :cond_3

    .line 60
    aput-boolean v11, v12, v9

    .line 62
    if-eqz v11, :cond_2

    .line 64
    sget-object v10, Landroidx/room/x0$a;->ADD:Landroidx/room/x0$a;

    .line 66
    :goto_2
    move v11, v3

    .line 67
    goto :goto_3

    .line 68
    :catchall_0
    move-exception v0

    .line 69
    goto :goto_6

    .line 70
    :cond_2
    sget-object v10, Landroidx/room/x0$a;->REMOVE:Landroidx/room/x0$a;

    .line 72
    goto :goto_2

    .line 73
    :cond_3
    sget-object v11, Landroidx/room/x0$a;->NO_OP:Landroidx/room/x0$a;

    .line 75
    move-object/from16 v16, v11

    .line 77
    move v11, v10

    .line 78
    move-object/from16 v10, v16

    .line 80
    :goto_3
    aput-object v10, v8, v9
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 82
    add-int/lit8 v9, v9, 0x1

    .line 84
    move v10, v11

    .line 85
    goto :goto_0

    .line 86
    :cond_4
    if-eqz v10, :cond_5

    .line 88
    move-object v6, v8

    .line 89
    :cond_5
    :goto_4
    :try_start_2
    invoke-virtual {v4}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 92
    if-eqz v6, :cond_7

    .line 94
    :try_start_3
    array-length v3, v6

    .line 95
    if-nez v3, :cond_6

    .line 97
    goto :goto_5

    .line 98
    :cond_6
    invoke-interface {v0, v6}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 101
    goto :goto_5

    .line 102
    :catchall_1
    move-exception v0

    .line 103
    :try_start_4
    iput-boolean v7, v1, Landroidx/room/x0;->f:Z

    .line 105
    throw v0

    .line 106
    :catchall_2
    move-exception v0

    .line 107
    goto :goto_7

    .line 108
    :cond_7
    :goto_5
    iput-boolean v7, v1, Landroidx/room/x0;->f:Z

    .line 110
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 112
    invoke-virtual {v2}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 115
    return-void

    .line 116
    :goto_6
    :try_start_5
    invoke-virtual {v4}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 119
    throw v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 120
    :goto_7
    invoke-virtual {v2}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 123
    throw v0
.end method

.method public final l()V
    .locals 8

    .prologue
    .line 1
    iget-object v1, p0, Landroidx/room/x0;->a:Ljava/util/concurrent/locks/ReentrantLock;

    .line 3
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantLock;->lock()V

    .line 6
    :try_start_0
    iget-object v2, p0, Landroidx/room/x0;->c:[Z

    .line 8
    const/4 v6, 0x6

    .line 9
    const/4 v7, 0x0

    .line 10
    const/4 v3, 0x0

    .line 11
    const/4 v4, 0x0

    .line 12
    const/4 v5, 0x0

    .line 13
    invoke-static/range {v2 .. v7}, Lkotlin/collections/ArraysKt;->X1([ZZIIILjava/lang/Object;)V

    .line 16
    const/4 v0, 0x1

    .line 17
    iput-boolean v0, p0, Landroidx/room/x0;->d:Z

    .line 19
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 24
    return-void

    .line 25
    :catchall_0
    move-exception v0

    .line 26
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 29
    throw v0
.end method

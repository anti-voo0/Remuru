.class Lcom/google/common/cache/m$r;
.super Ljava/util/concurrent/locks/ReentrantLock;
.source "LocalCache.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/common/cache/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "r"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/util/concurrent/locks/ReentrantLock;"
    }
.end annotation


# instance fields
.field final a:Lcom/google/common/cache/m;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/cache/m<",
            "TK;TV;>;"
        }
    .end annotation

    .annotation build Lf7/m;
    .end annotation
.end field

.field volatile b:I

.field c:J
    .annotation build Lz5/a;
        value = "this"
    .end annotation
.end field

.field d:I

.field e:I

.field volatile f:Ljava/util/concurrent/atomic/AtomicReferenceArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReferenceArray<",
            "Lcom/google/common/cache/t<",
            "TK;TV;>;>;"
        }
    .end annotation

    .annotation runtime Ltb/a;
    .end annotation
.end field

.field final g:J

.field final h:Ljava/lang/ref/ReferenceQueue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/ReferenceQueue<",
            "TK;>;"
        }
    .end annotation

    .annotation runtime Ltb/a;
    .end annotation
.end field

.field final i:Ljava/lang/ref/ReferenceQueue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/ReferenceQueue<",
            "TV;>;"
        }
    .end annotation

    .annotation runtime Ltb/a;
    .end annotation
.end field

.field final j:Ljava/util/Queue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Queue<",
            "Lcom/google/common/cache/t<",
            "TK;TV;>;>;"
        }
    .end annotation
.end field

.field final k:Ljava/util/concurrent/atomic/AtomicInteger;

.field final l:Ljava/util/Queue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Queue<",
            "Lcom/google/common/cache/t<",
            "TK;TV;>;>;"
        }
    .end annotation

    .annotation build Lz5/a;
        value = "this"
    .end annotation
.end field

.field final m:Ljava/util/Queue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Queue<",
            "Lcom/google/common/cache/t<",
            "TK;TV;>;>;"
        }
    .end annotation

    .annotation build Lz5/a;
        value = "this"
    .end annotation
.end field

.field final n:Lcom/google/common/cache/a$b;


# direct methods
.method constructor <init>(Lcom/google/common/cache/m;IJLcom/google/common/cache/a$b;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "map",
            "initialCapacity",
            "maxSegmentWeight",
            "statsCounter"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/common/cache/m<",
            "TK;TV;>;IJ",
            "Lcom/google/common/cache/a$b;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/locks/ReentrantLock;-><init>()V

    .line 4
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 6
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 9
    iput-object v0, p0, Lcom/google/common/cache/m$r;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 11
    iput-object p1, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 13
    iput-wide p3, p0, Lcom/google/common/cache/m$r;->g:J

    .line 15
    invoke-virtual {p5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    iput-object p5, p0, Lcom/google/common/cache/m$r;->n:Lcom/google/common/cache/a$b;

    .line 20
    invoke-virtual {p0, p2}, Lcom/google/common/cache/m$r;->F(I)Ljava/util/concurrent/atomic/AtomicReferenceArray;

    .line 23
    move-result-object p2

    .line 24
    invoke-virtual {p0, p2}, Lcom/google/common/cache/m$r;->z(Ljava/util/concurrent/atomic/AtomicReferenceArray;)V

    .line 27
    invoke-virtual {p1}, Lcom/google/common/cache/m;->U()Z

    .line 30
    move-result p2

    .line 31
    const/4 p3, 0x0

    .line 32
    if-eqz p2, :cond_0

    .line 34
    new-instance p2, Ljava/lang/ref/ReferenceQueue;

    .line 36
    invoke-direct {p2}, Ljava/lang/ref/ReferenceQueue;-><init>()V

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    move-object p2, p3

    .line 41
    :goto_0
    iput-object p2, p0, Lcom/google/common/cache/m$r;->h:Ljava/lang/ref/ReferenceQueue;

    .line 43
    invoke-virtual {p1}, Lcom/google/common/cache/m;->V()Z

    .line 46
    move-result p2

    .line 47
    if-eqz p2, :cond_1

    .line 49
    new-instance p3, Ljava/lang/ref/ReferenceQueue;

    .line 51
    invoke-direct {p3}, Ljava/lang/ref/ReferenceQueue;-><init>()V

    .line 54
    :cond_1
    iput-object p3, p0, Lcom/google/common/cache/m$r;->i:Ljava/lang/ref/ReferenceQueue;

    .line 56
    invoke-virtual {p1}, Lcom/google/common/cache/m;->S()Z

    .line 59
    move-result p2

    .line 60
    if-eqz p2, :cond_2

    .line 62
    new-instance p2, Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 64
    invoke-direct {p2}, Ljava/util/concurrent/ConcurrentLinkedQueue;-><init>()V

    .line 67
    goto :goto_1

    .line 68
    :cond_2
    sget-object p2, Lcom/google/common/cache/m;->D:Ljava/util/Queue;

    .line 70
    :goto_1
    iput-object p2, p0, Lcom/google/common/cache/m$r;->j:Ljava/util/Queue;

    .line 72
    invoke-virtual {p1}, Lcom/google/common/cache/m;->X()Z

    .line 75
    move-result p2

    .line 76
    if-eqz p2, :cond_3

    .line 78
    new-instance p2, Lcom/google/common/cache/m$k0;

    .line 80
    invoke-direct {p2}, Lcom/google/common/cache/m$k0;-><init>()V

    .line 83
    goto :goto_2

    .line 84
    :cond_3
    sget-object p2, Lcom/google/common/cache/m;->D:Ljava/util/Queue;

    .line 86
    :goto_2
    iput-object p2, p0, Lcom/google/common/cache/m$r;->l:Ljava/util/Queue;

    .line 88
    invoke-virtual {p1}, Lcom/google/common/cache/m;->S()Z

    .line 91
    move-result p1

    .line 92
    if-eqz p1, :cond_4

    .line 94
    new-instance p1, Lcom/google/common/cache/m$e;

    .line 96
    invoke-direct {p1}, Lcom/google/common/cache/m$e;-><init>()V

    .line 99
    goto :goto_3

    .line 100
    :cond_4
    sget-object p1, Lcom/google/common/cache/m;->D:Ljava/util/Queue;

    .line 102
    :goto_3
    iput-object p1, p0, Lcom/google/common/cache/m$r;->m:Ljava/util/Queue;

    .line 104
    return-void
.end method

.method public static synthetic a(Lcom/google/common/cache/m$r;Ljava/lang/Object;ILcom/google/common/cache/m$m;Lcom/google/common/util/concurrent/t1;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    :try_start_0
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/google/common/cache/m$r;->t(Ljava/lang/Object;ILcom/google/common/cache/m$m;Lcom/google/common/util/concurrent/t1;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    return-void

    .line 8
    :catchall_0
    move-exception p0

    .line 9
    sget-object p1, Lcom/google/common/cache/m;->B:Ljava/util/logging/Logger;

    .line 11
    sget-object p2, Ljava/util/logging/Level;->WARNING:Ljava/util/logging/Level;

    .line 13
    const-string p4, "Exception thrown during refresh"

    .line 15
    invoke-virtual {p1, p2, p4, p0}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 18
    invoke-virtual {p3, p0}, Lcom/google/common/cache/m$m;->m(Ljava/lang/Throwable;)Z

    .line 21
    return-void
.end method


# virtual methods
.method A(Ljava/lang/Object;IZ)Lcom/google/common/cache/m$m;
    .locals 8
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10,
            0x10,
            0x0
        }
        names = {
            "key",
            "hash",
            "checkTime"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;IZ)",
            "Lcom/google/common/cache/m$m<",
            "TK;TV;>;"
        }
    .end annotation

    .annotation runtime Ltb/a;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->lock()V

    .line 4
    :try_start_0
    iget-object v0, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 6
    iget-object v0, v0, Lcom/google/common/cache/m;->p:Lcom/google/common/base/w0;

    .line 8
    invoke-virtual {v0}, Lcom/google/common/base/w0;->a()J

    .line 11
    move-result-wide v0

    .line 12
    invoke-virtual {p0, v0, v1}, Lcom/google/common/cache/m$r;->I(J)V

    .line 15
    iget-object v2, p0, Lcom/google/common/cache/m$r;->f:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    .line 17
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->length()I

    .line 20
    move-result v3

    .line 21
    add-int/lit8 v3, v3, -0x1

    .line 23
    and-int/2addr v3, p2

    .line 24
    invoke-virtual {v2, v3}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->get(I)Ljava/lang/Object;

    .line 27
    move-result-object v4

    .line 28
    check-cast v4, Lcom/google/common/cache/t;

    .line 30
    move-object v5, v4

    .line 31
    :goto_0
    if-eqz v5, :cond_3

    .line 33
    invoke-interface {v5}, Lcom/google/common/cache/t;->getKey()Ljava/lang/Object;

    .line 36
    move-result-object v6

    .line 37
    invoke-interface {v5}, Lcom/google/common/cache/t;->G()I

    .line 40
    move-result v7

    .line 41
    if-ne v7, p2, :cond_2

    .line 43
    if-eqz v6, :cond_2

    .line 45
    iget-object v7, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 47
    iget-object v7, v7, Lcom/google/common/cache/m;->e:Lcom/google/common/base/m;

    .line 49
    invoke-virtual {v7, p1, v6}, Lcom/google/common/base/m;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 52
    move-result v6

    .line 53
    if-eqz v6, :cond_2

    .line 55
    invoke-interface {v5}, Lcom/google/common/cache/t;->H()Lcom/google/common/cache/m$a0;

    .line 58
    move-result-object p1

    .line 59
    invoke-interface {p1}, Lcom/google/common/cache/m$a0;->a()Z

    .line 62
    move-result p2

    .line 63
    if-nez p2, :cond_1

    .line 65
    if-eqz p3, :cond_0

    .line 67
    invoke-interface {v5}, Lcom/google/common/cache/t;->L()J

    .line 70
    move-result-wide p2

    .line 71
    sub-long/2addr v0, p2

    .line 72
    iget-object p2, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 74
    iget-wide p2, p2, Lcom/google/common/cache/m;->m:J

    .line 76
    cmp-long p2, v0, p2

    .line 78
    if-gez p2, :cond_0

    .line 80
    goto :goto_1

    .line 81
    :catchall_0
    move-exception p1

    .line 82
    goto :goto_2

    .line 83
    :cond_0
    iget p2, p0, Lcom/google/common/cache/m$r;->d:I

    .line 85
    add-int/lit8 p2, p2, 0x1

    .line 87
    iput p2, p0, Lcom/google/common/cache/m$r;->d:I

    .line 89
    new-instance p2, Lcom/google/common/cache/m$m;

    .line 91
    invoke-direct {p2, p1}, Lcom/google/common/cache/m$m;-><init>(Lcom/google/common/cache/m$a0;)V

    .line 94
    invoke-interface {v5, p2}, Lcom/google/common/cache/t;->K(Lcom/google/common/cache/m$a0;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 97
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 100
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->H()V

    .line 103
    return-object p2

    .line 104
    :cond_1
    :goto_1
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 107
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->H()V

    .line 110
    const/4 p1, 0x0

    .line 111
    return-object p1

    .line 112
    :cond_2
    :try_start_1
    invoke-interface {v5}, Lcom/google/common/cache/t;->F()Lcom/google/common/cache/t;

    .line 115
    move-result-object v5

    .line 116
    goto :goto_0

    .line 117
    :cond_3
    iget p3, p0, Lcom/google/common/cache/m$r;->d:I

    .line 119
    add-int/lit8 p3, p3, 0x1

    .line 121
    iput p3, p0, Lcom/google/common/cache/m$r;->d:I

    .line 123
    new-instance p3, Lcom/google/common/cache/m$m;

    .line 125
    invoke-direct {p3}, Lcom/google/common/cache/m$m;-><init>()V

    .line 128
    invoke-virtual {p0, p1, p2, v4}, Lcom/google/common/cache/m$r;->E(Ljava/lang/Object;ILcom/google/common/cache/t;)Lcom/google/common/cache/t;

    .line 131
    move-result-object p1

    .line 132
    invoke-interface {p1, p3}, Lcom/google/common/cache/t;->K(Lcom/google/common/cache/m$a0;)V

    .line 135
    invoke-virtual {v2, v3, p1}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->set(ILjava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 138
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 141
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->H()V

    .line 144
    return-object p3

    .line 145
    :goto_2
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 148
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->H()V

    .line 151
    throw p1
.end method

.method B(Ljava/lang/Object;ILcom/google/common/cache/m$m;Lcom/google/common/cache/CacheLoader;)Lcom/google/common/util/concurrent/t1;
    .locals 6
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10,
            0x10,
            0x10,
            0x0
        }
        names = {
            "key",
            "hash",
            "loadingValueReference",
            "loader"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;I",
            "Lcom/google/common/cache/m$m<",
            "TK;TV;>;",
            "Lcom/google/common/cache/CacheLoader<",
            "-TK;TV;>;)",
            "Lcom/google/common/util/concurrent/t1<",
            "TV;>;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p3, p1, p4}, Lcom/google/common/cache/m$m;->k(Ljava/lang/Object;Lcom/google/common/cache/CacheLoader;)Lcom/google/common/util/concurrent/t1;

    .line 4
    move-result-object v5

    .line 5
    new-instance v0, Lcom/google/common/cache/o;

    .line 7
    move-object v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move v3, p2

    .line 10
    move-object v4, p3

    .line 11
    invoke-direct/range {v0 .. v5}, Lcom/google/common/cache/o;-><init>(Lcom/google/common/cache/m$r;Ljava/lang/Object;ILcom/google/common/cache/m$m;Lcom/google/common/util/concurrent/t1;)V

    .line 14
    invoke-static {}, Lcom/google/common/util/concurrent/a2;->c()Ljava/util/concurrent/Executor;

    .line 17
    move-result-object p1

    .line 18
    invoke-interface {v5, v0, p1}, Lcom/google/common/util/concurrent/t1;->addListener(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 21
    return-object v5
.end method

.method C(Ljava/lang/Object;ILcom/google/common/cache/m$m;Lcom/google/common/cache/CacheLoader;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "key",
            "hash",
            "loadingValueReference",
            "loader"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;I",
            "Lcom/google/common/cache/m$m<",
            "TK;TV;>;",
            "Lcom/google/common/cache/CacheLoader<",
            "-TK;TV;>;)TV;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/util/concurrent/ExecutionException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p3, p1, p4}, Lcom/google/common/cache/m$m;->k(Ljava/lang/Object;Lcom/google/common/cache/CacheLoader;)Lcom/google/common/util/concurrent/t1;

    .line 4
    move-result-object p4

    .line 5
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/google/common/cache/m$r;->t(Ljava/lang/Object;ILcom/google/common/cache/m$m;Lcom/google/common/util/concurrent/t1;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method D(Ljava/lang/Object;ILcom/google/common/cache/CacheLoader;)Ljava/lang/Object;
    .locals 15
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "key",
            "hash",
            "loader"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;I",
            "Lcom/google/common/cache/CacheLoader<",
            "-TK;TV;>;)TV;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/util/concurrent/ExecutionException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    move/from16 v3, p2

    .line 5
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->lock()V

    .line 8
    :try_start_0
    iget-object v1, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 10
    iget-object v1, v1, Lcom/google/common/cache/m;->p:Lcom/google/common/base/w0;

    .line 12
    invoke-virtual {v1}, Lcom/google/common/base/w0;->a()J

    .line 15
    move-result-wide v1

    .line 16
    invoke-virtual {p0, v1, v2}, Lcom/google/common/cache/m$r;->I(J)V

    .line 19
    iget v4, p0, Lcom/google/common/cache/m$r;->b:I

    .line 21
    const/4 v7, 0x1

    .line 22
    add-int/lit8 v8, v4, -0x1

    .line 24
    iget-object v9, p0, Lcom/google/common/cache/m$r;->f:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    .line 26
    invoke-virtual {v9}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->length()I

    .line 29
    move-result v4

    .line 30
    sub-int/2addr v4, v7

    .line 31
    and-int v10, v3, v4

    .line 33
    invoke-virtual {v9, v10}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->get(I)Ljava/lang/Object;

    .line 36
    move-result-object v4

    .line 37
    move-object v11, v4

    .line 38
    check-cast v11, Lcom/google/common/cache/t;

    .line 40
    move-object v12, v11

    .line 41
    :goto_0
    const/4 v13, 0x0

    .line 42
    if-eqz v12, :cond_4

    .line 44
    move-wide v4, v1

    .line 45
    invoke-interface {v12}, Lcom/google/common/cache/t;->getKey()Ljava/lang/Object;

    .line 48
    move-result-object v2

    .line 49
    invoke-interface {v12}, Lcom/google/common/cache/t;->G()I

    .line 52
    move-result v1

    .line 53
    if-ne v1, v3, :cond_3

    .line 55
    if-eqz v2, :cond_3

    .line 57
    iget-object v1, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 59
    iget-object v1, v1, Lcom/google/common/cache/m;->e:Lcom/google/common/base/m;

    .line 61
    invoke-virtual {v1, v0, v2}, Lcom/google/common/base/m;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 64
    move-result v1

    .line 65
    if-eqz v1, :cond_3

    .line 67
    invoke-interface {v12}, Lcom/google/common/cache/t;->H()Lcom/google/common/cache/m$a0;

    .line 70
    move-result-object v14

    .line 71
    invoke-interface {v14}, Lcom/google/common/cache/m$a0;->a()Z

    .line 74
    move-result v1

    .line 75
    if-eqz v1, :cond_0

    .line 77
    const/4 v1, 0x0

    .line 78
    move v2, v1

    .line 79
    goto :goto_2

    .line 80
    :cond_0
    move-wide v5, v4

    .line 81
    invoke-interface {v14}, Lcom/google/common/cache/m$a0;->get()Ljava/lang/Object;

    .line 84
    move-result-object v4

    .line 85
    if-nez v4, :cond_1

    .line 87
    invoke-interface {v14}, Lcom/google/common/cache/m$a0;->b()I

    .line 90
    move-result v5

    .line 91
    sget-object v6, Lcom/google/common/cache/u;->COLLECTED:Lcom/google/common/cache/u;

    .line 93
    move-object v1, p0

    .line 94
    invoke-virtual/range {v1 .. v6}, Lcom/google/common/cache/m$r;->n(Ljava/lang/Object;ILjava/lang/Object;ILcom/google/common/cache/u;)V

    .line 97
    move/from16 v3, p2

    .line 99
    goto :goto_1

    .line 100
    :catchall_0
    move-exception v0

    .line 101
    goto/16 :goto_4

    .line 103
    :cond_1
    iget-object v3, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 105
    invoke-virtual {v3, v12, v5, v6}, Lcom/google/common/cache/m;->v(Lcom/google/common/cache/t;J)Z

    .line 108
    move-result v3

    .line 109
    if-eqz v3, :cond_2

    .line 111
    invoke-interface {v14}, Lcom/google/common/cache/m$a0;->b()I

    .line 114
    move-result v5

    .line 115
    sget-object v6, Lcom/google/common/cache/u;->EXPIRED:Lcom/google/common/cache/u;

    .line 117
    move-object v1, p0

    .line 118
    move/from16 v3, p2

    .line 120
    invoke-virtual/range {v1 .. v6}, Lcom/google/common/cache/m$r;->n(Ljava/lang/Object;ILjava/lang/Object;ILcom/google/common/cache/u;)V

    .line 123
    :goto_1
    iget-object v2, p0, Lcom/google/common/cache/m$r;->l:Ljava/util/Queue;

    .line 125
    invoke-interface {v2, v12}, Ljava/util/Collection;->remove(Ljava/lang/Object;)Z

    .line 128
    iget-object v2, p0, Lcom/google/common/cache/m$r;->m:Ljava/util/Queue;

    .line 130
    invoke-interface {v2, v12}, Ljava/util/Collection;->remove(Ljava/lang/Object;)Z

    .line 133
    iput v8, p0, Lcom/google/common/cache/m$r;->b:I

    .line 135
    move v2, v7

    .line 136
    goto :goto_2

    .line 137
    :cond_2
    invoke-virtual {p0, v12, v5, v6}, Lcom/google/common/cache/m$r;->M(Lcom/google/common/cache/t;J)V

    .line 140
    iget-object v0, p0, Lcom/google/common/cache/m$r;->n:Lcom/google/common/cache/a$b;

    .line 142
    invoke-interface {v0, v7}, Lcom/google/common/cache/a$b;->a(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 145
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 148
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->H()V

    .line 151
    return-object v4

    .line 152
    :cond_3
    move-wide v5, v4

    .line 153
    :try_start_1
    invoke-interface {v12}, Lcom/google/common/cache/t;->F()Lcom/google/common/cache/t;

    .line 156
    move-result-object v12

    .line 157
    move-wide v1, v5

    .line 158
    goto :goto_0

    .line 159
    :cond_4
    move v2, v7

    .line 160
    move-object v14, v13

    .line 161
    :goto_2
    if-eqz v2, :cond_6

    .line 163
    new-instance v13, Lcom/google/common/cache/m$m;

    .line 165
    invoke-direct {v13}, Lcom/google/common/cache/m$m;-><init>()V

    .line 168
    if-nez v12, :cond_5

    .line 170
    invoke-virtual {p0, v0, v3, v11}, Lcom/google/common/cache/m$r;->E(Ljava/lang/Object;ILcom/google/common/cache/t;)Lcom/google/common/cache/t;

    .line 173
    move-result-object v12

    .line 174
    invoke-interface {v12, v13}, Lcom/google/common/cache/t;->K(Lcom/google/common/cache/m$a0;)V

    .line 177
    invoke-virtual {v9, v10, v12}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->set(ILjava/lang/Object;)V

    .line 180
    goto :goto_3

    .line 181
    :cond_5
    invoke-interface {v12, v13}, Lcom/google/common/cache/t;->K(Lcom/google/common/cache/m$a0;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 184
    :cond_6
    :goto_3
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 187
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->H()V

    .line 190
    if-eqz v2, :cond_7

    .line 192
    :try_start_2
    monitor-enter v12
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 193
    move-object/from16 v2, p3

    .line 195
    :try_start_3
    invoke-virtual {p0, v0, v3, v13, v2}, Lcom/google/common/cache/m$r;->C(Ljava/lang/Object;ILcom/google/common/cache/m$m;Lcom/google/common/cache/CacheLoader;)Ljava/lang/Object;

    .line 198
    move-result-object v0

    .line 199
    monitor-exit v12
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 200
    iget-object v2, p0, Lcom/google/common/cache/m$r;->n:Lcom/google/common/cache/a$b;

    .line 202
    invoke-interface {v2, v7}, Lcom/google/common/cache/a$b;->d(I)V

    .line 205
    return-object v0

    .line 206
    :catchall_1
    move-exception v0

    .line 207
    :try_start_4
    monitor-exit v12
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 208
    :try_start_5
    throw v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 209
    :catchall_2
    move-exception v0

    .line 210
    iget-object v2, p0, Lcom/google/common/cache/m$r;->n:Lcom/google/common/cache/a$b;

    .line 212
    invoke-interface {v2, v7}, Lcom/google/common/cache/a$b;->d(I)V

    .line 215
    throw v0

    .line 216
    :cond_7
    invoke-virtual {p0, v12, v0, v14}, Lcom/google/common/cache/m$r;->g0(Lcom/google/common/cache/t;Ljava/lang/Object;Lcom/google/common/cache/m$a0;)Ljava/lang/Object;

    .line 219
    move-result-object v0

    .line 220
    return-object v0

    .line 221
    :goto_4
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 224
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->H()V

    .line 227
    throw v0
.end method

.method E(Ljava/lang/Object;ILcom/google/common/cache/t;)Lcom/google/common/cache/t;
    .locals 1
    .param p3    # Lcom/google/common/cache/t;
        .annotation runtime Ltb/a;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "key",
            "hash",
            "next"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;I",
            "Lcom/google/common/cache/t<",
            "TK;TV;>;)",
            "Lcom/google/common/cache/t<",
            "TK;TV;>;"
        }
    .end annotation

    .annotation build Lz5/a;
        value = "this"
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 3
    iget-object v0, v0, Lcom/google/common/cache/m;->q:Lcom/google/common/cache/m$f;

    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    invoke-virtual {v0, p0, p1, p2, p3}, Lcom/google/common/cache/m$f;->f(Lcom/google/common/cache/m$r;Ljava/lang/Object;ILcom/google/common/cache/t;)Lcom/google/common/cache/t;

    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method F(I)Ljava/util/concurrent/atomic/AtomicReferenceArray;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "size"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/concurrent/atomic/AtomicReferenceArray<",
            "Lcom/google/common/cache/t<",
            "TK;TV;>;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReferenceArray;

    .line 3
    invoke-direct {v0, p1}, Ljava/util/concurrent/atomic/AtomicReferenceArray;-><init>(I)V

    .line 6
    return-object v0
.end method

.method G()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/cache/m$r;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 6
    move-result v0

    .line 7
    and-int/lit8 v0, v0, 0x3f

    .line 9
    if-nez v0, :cond_0

    .line 11
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->b()V

    .line 14
    :cond_0
    return-void
.end method

.method H()V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->a0()V

    .line 4
    return-void
.end method

.method I(J)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "now"
        }
    .end annotation

    .annotation build Lz5/a;
        value = "this"
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/google/common/cache/m$r;->Z(J)V

    .line 4
    return-void
.end method

.method J(Ljava/lang/Object;ILjava/lang/Object;Z)Ljava/lang/Object;
    .locals 12
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "key",
            "hash",
            "value",
            "onlyIfAbsent"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;ITV;Z)TV;"
        }
    .end annotation

    .annotation runtime Ltb/a;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->lock()V

    .line 4
    :try_start_0
    iget-object v0, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 6
    iget-object v0, v0, Lcom/google/common/cache/m;->p:Lcom/google/common/base/w0;

    .line 8
    invoke-virtual {v0}, Lcom/google/common/base/w0;->a()J

    .line 11
    move-result-wide v7

    .line 12
    invoke-virtual {p0, v7, v8}, Lcom/google/common/cache/m$r;->I(J)V

    .line 15
    iget v0, p0, Lcom/google/common/cache/m$r;->b:I

    .line 17
    add-int/lit8 v0, v0, 0x1

    .line 19
    iget v1, p0, Lcom/google/common/cache/m$r;->e:I

    .line 21
    if-le v0, v1, :cond_0

    .line 23
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->p()V

    .line 26
    goto :goto_0

    .line 27
    :catchall_0
    move-exception v0

    .line 28
    move-object p1, v0

    .line 29
    goto/16 :goto_4

    .line 31
    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/google/common/cache/m$r;->f:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    .line 33
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->length()I

    .line 36
    move-result v1

    .line 37
    add-int/lit8 v1, v1, -0x1

    .line 39
    and-int v9, p2, v1

    .line 41
    invoke-virtual {v0, v9}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->get(I)Ljava/lang/Object;

    .line 44
    move-result-object v1

    .line 45
    check-cast v1, Lcom/google/common/cache/t;

    .line 47
    move-object v10, v1

    .line 48
    :goto_1
    const/4 v11, 0x0

    .line 49
    if-eqz v10, :cond_5

    .line 51
    invoke-interface {v10}, Lcom/google/common/cache/t;->getKey()Ljava/lang/Object;

    .line 54
    move-result-object v2

    .line 55
    invoke-interface {v10}, Lcom/google/common/cache/t;->G()I

    .line 58
    move-result v4

    .line 59
    if-ne v4, p2, :cond_4

    .line 61
    if-eqz v2, :cond_4

    .line 63
    iget-object v4, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 65
    iget-object v4, v4, Lcom/google/common/cache/m;->e:Lcom/google/common/base/m;

    .line 67
    invoke-virtual {v4, p1, v2}, Lcom/google/common/base/m;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 70
    move-result v2

    .line 71
    if-eqz v2, :cond_4

    .line 73
    invoke-interface {v10}, Lcom/google/common/cache/t;->H()Lcom/google/common/cache/m$a0;

    .line 76
    move-result-object v0

    .line 77
    invoke-interface {v0}, Lcom/google/common/cache/m$a0;->get()Ljava/lang/Object;

    .line 80
    move-result-object v4

    .line 81
    if-nez v4, :cond_2

    .line 83
    iget v1, p0, Lcom/google/common/cache/m$r;->d:I

    .line 85
    add-int/lit8 v1, v1, 0x1

    .line 87
    iput v1, p0, Lcom/google/common/cache/m$r;->d:I

    .line 89
    invoke-interface {v0}, Lcom/google/common/cache/m$a0;->isActive()Z

    .line 92
    move-result v1

    .line 93
    if-eqz v1, :cond_1

    .line 95
    invoke-interface {v0}, Lcom/google/common/cache/m$a0;->b()I

    .line 98
    move-result v5

    .line 99
    sget-object v6, Lcom/google/common/cache/u;->COLLECTED:Lcom/google/common/cache/u;

    .line 101
    move-object v1, p0

    .line 102
    move-object v2, p1

    .line 103
    move v3, p2

    .line 104
    invoke-virtual/range {v1 .. v6}, Lcom/google/common/cache/m$r;->n(Ljava/lang/Object;ILjava/lang/Object;ILcom/google/common/cache/u;)V

    .line 107
    move-object v1, p0

    .line 108
    move-object v3, p1

    .line 109
    move-object v4, p3

    .line 110
    move-wide v5, v7

    .line 111
    move-object v2, v10

    .line 112
    invoke-virtual/range {v1 .. v6}, Lcom/google/common/cache/m$r;->c0(Lcom/google/common/cache/t;Ljava/lang/Object;Ljava/lang/Object;J)V

    .line 115
    iget p1, p0, Lcom/google/common/cache/m$r;->b:I

    .line 117
    move-object v7, v2

    .line 118
    goto :goto_2

    .line 119
    :cond_1
    move-object v1, p0

    .line 120
    move-object v3, p1

    .line 121
    move-object v4, p3

    .line 122
    move-wide v5, v7

    .line 123
    move-object v2, v10

    .line 124
    invoke-virtual/range {v1 .. v6}, Lcom/google/common/cache/m$r;->c0(Lcom/google/common/cache/t;Ljava/lang/Object;Ljava/lang/Object;J)V

    .line 127
    move-object v7, v2

    .line 128
    iget p1, p0, Lcom/google/common/cache/m$r;->b:I

    .line 130
    add-int/lit8 p1, p1, 0x1

    .line 132
    :goto_2
    iput p1, p0, Lcom/google/common/cache/m$r;->b:I

    .line 134
    invoke-virtual {p0, v7}, Lcom/google/common/cache/m$r;->o(Lcom/google/common/cache/t;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 137
    :goto_3
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 140
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->H()V

    .line 143
    return-object v11

    .line 144
    :cond_2
    move-wide v8, v7

    .line 145
    move-object v7, v10

    .line 146
    if-eqz p4, :cond_3

    .line 148
    :try_start_1
    invoke-virtual {p0, v7, v8, v9}, Lcom/google/common/cache/m$r;->M(Lcom/google/common/cache/t;J)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 151
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 154
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->H()V

    .line 157
    return-object v4

    .line 158
    :cond_3
    :try_start_2
    iget v2, p0, Lcom/google/common/cache/m$r;->d:I

    .line 160
    add-int/lit8 v2, v2, 0x1

    .line 162
    iput v2, p0, Lcom/google/common/cache/m$r;->d:I

    .line 164
    invoke-interface {v0}, Lcom/google/common/cache/m$a0;->b()I

    .line 167
    move-result v5

    .line 168
    sget-object v6, Lcom/google/common/cache/u;->REPLACED:Lcom/google/common/cache/u;

    .line 170
    move-object v1, p0

    .line 171
    move-object v2, p1

    .line 172
    move v3, p2

    .line 173
    invoke-virtual/range {v1 .. v6}, Lcom/google/common/cache/m$r;->n(Ljava/lang/Object;ILjava/lang/Object;ILcom/google/common/cache/u;)V

    .line 176
    move-object v0, v4

    .line 177
    move-object v1, p0

    .line 178
    move-object v3, p1

    .line 179
    move-object v4, p3

    .line 180
    move-object v2, v7

    .line 181
    move-wide v5, v8

    .line 182
    invoke-virtual/range {v1 .. v6}, Lcom/google/common/cache/m$r;->c0(Lcom/google/common/cache/t;Ljava/lang/Object;Ljava/lang/Object;J)V

    .line 185
    move-object v7, v2

    .line 186
    invoke-virtual {p0, v7}, Lcom/google/common/cache/m$r;->o(Lcom/google/common/cache/t;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 189
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 192
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->H()V

    .line 195
    return-object v0

    .line 196
    :cond_4
    move-wide v5, v7

    .line 197
    move-object v7, v10

    .line 198
    :try_start_3
    invoke-interface {v7}, Lcom/google/common/cache/t;->F()Lcom/google/common/cache/t;

    .line 201
    move-result-object v10

    .line 202
    move-wide v7, v5

    .line 203
    goto/16 :goto_1

    .line 205
    :cond_5
    move-wide v5, v7

    .line 206
    iget v7, p0, Lcom/google/common/cache/m$r;->d:I

    .line 208
    add-int/lit8 v7, v7, 0x1

    .line 210
    iput v7, p0, Lcom/google/common/cache/m$r;->d:I

    .line 212
    invoke-virtual {p0, p1, p2, v1}, Lcom/google/common/cache/m$r;->E(Ljava/lang/Object;ILcom/google/common/cache/t;)Lcom/google/common/cache/t;

    .line 215
    move-result-object v1

    .line 216
    move-object v3, p1

    .line 217
    move-object v4, p3

    .line 218
    move-object v2, v1

    .line 219
    move-object v1, p0

    .line 220
    invoke-virtual/range {v1 .. v6}, Lcom/google/common/cache/m$r;->c0(Lcom/google/common/cache/t;Ljava/lang/Object;Ljava/lang/Object;J)V

    .line 223
    invoke-virtual {v0, v9, v2}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->set(ILjava/lang/Object;)V

    .line 226
    iget p1, p0, Lcom/google/common/cache/m$r;->b:I

    .line 228
    add-int/lit8 p1, p1, 0x1

    .line 230
    iput p1, p0, Lcom/google/common/cache/m$r;->b:I

    .line 232
    invoke-virtual {p0, v2}, Lcom/google/common/cache/m$r;->o(Lcom/google/common/cache/t;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 235
    goto :goto_3

    .line 236
    :goto_4
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 239
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->H()V

    .line 242
    throw p1
.end method

.method K(Lcom/google/common/cache/t;I)Z
    .locals 12
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "entry",
            "hash"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/common/cache/t<",
            "TK;TV;>;I)Z"
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->lock()V

    .line 4
    :try_start_0
    iget-object v0, p0, Lcom/google/common/cache/m$r;->f:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    .line 6
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->length()I

    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x1

    .line 11
    sub-int/2addr v1, v2

    .line 12
    and-int/2addr v1, p2

    .line 13
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->get(I)Ljava/lang/Object;

    .line 16
    move-result-object v3

    .line 17
    move-object v5, v3

    .line 18
    check-cast v5, Lcom/google/common/cache/t;

    .line 20
    move-object v6, v5

    .line 21
    :goto_0
    if-eqz v6, :cond_1

    .line 23
    if-ne v6, p1, :cond_0

    .line 25
    iget p1, p0, Lcom/google/common/cache/m$r;->d:I

    .line 27
    add-int/2addr p1, v2

    .line 28
    iput p1, p0, Lcom/google/common/cache/m$r;->d:I

    .line 30
    invoke-interface {v6}, Lcom/google/common/cache/t;->getKey()Ljava/lang/Object;

    .line 33
    move-result-object v7

    .line 34
    invoke-interface {v6}, Lcom/google/common/cache/t;->H()Lcom/google/common/cache/m$a0;

    .line 37
    move-result-object p1

    .line 38
    invoke-interface {p1}, Lcom/google/common/cache/m$a0;->get()Ljava/lang/Object;

    .line 41
    move-result-object v9

    .line 42
    invoke-interface {v6}, Lcom/google/common/cache/t;->H()Lcom/google/common/cache/m$a0;

    .line 45
    move-result-object v10

    .line 46
    sget-object v11, Lcom/google/common/cache/u;->COLLECTED:Lcom/google/common/cache/u;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 48
    move-object v4, p0

    .line 49
    move v8, p2

    .line 50
    :try_start_1
    invoke-virtual/range {v4 .. v11}, Lcom/google/common/cache/m$r;->W(Lcom/google/common/cache/t;Lcom/google/common/cache/t;Ljava/lang/Object;ILjava/lang/Object;Lcom/google/common/cache/m$a0;Lcom/google/common/cache/u;)Lcom/google/common/cache/t;

    .line 53
    move-result-object p1

    .line 54
    iget p2, v4, Lcom/google/common/cache/m$r;->b:I

    .line 56
    sub-int/2addr p2, v2

    .line 57
    invoke-virtual {v0, v1, p1}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->set(ILjava/lang/Object;)V

    .line 60
    iput p2, v4, Lcom/google/common/cache/m$r;->b:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 62
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 65
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->H()V

    .line 68
    return v2

    .line 69
    :catchall_0
    move-exception v0

    .line 70
    :goto_1
    move-object p1, v0

    .line 71
    goto :goto_2

    .line 72
    :catchall_1
    move-exception v0

    .line 73
    move-object v4, p0

    .line 74
    goto :goto_1

    .line 75
    :cond_0
    move-object v4, p0

    .line 76
    move v8, p2

    .line 77
    :try_start_2
    invoke-interface {v6}, Lcom/google/common/cache/t;->F()Lcom/google/common/cache/t;

    .line 80
    move-result-object v6
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 81
    move p2, v8

    .line 82
    goto :goto_0

    .line 83
    :cond_1
    move-object v4, p0

    .line 84
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 87
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->H()V

    .line 90
    const/4 p1, 0x0

    .line 91
    return p1

    .line 92
    :goto_2
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 95
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->H()V

    .line 98
    throw p1
.end method

.method L(Ljava/lang/Object;ILcom/google/common/cache/m$a0;)Z
    .locals 12
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "key",
            "hash",
            "valueReference"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;I",
            "Lcom/google/common/cache/m$a0<",
            "TK;TV;>;)Z"
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->lock()V

    .line 4
    :try_start_0
    iget-object v0, p0, Lcom/google/common/cache/m$r;->f:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    .line 6
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->length()I

    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x1

    .line 11
    sub-int/2addr v1, v2

    .line 12
    and-int/2addr v1, p2

    .line 13
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->get(I)Ljava/lang/Object;

    .line 16
    move-result-object v3

    .line 17
    move-object v5, v3

    .line 18
    check-cast v5, Lcom/google/common/cache/t;

    .line 20
    move-object v6, v5

    .line 21
    :goto_0
    const/4 v3, 0x0

    .line 22
    if-eqz v6, :cond_3

    .line 24
    invoke-interface {v6}, Lcom/google/common/cache/t;->getKey()Ljava/lang/Object;

    .line 27
    move-result-object v7

    .line 28
    invoke-interface {v6}, Lcom/google/common/cache/t;->G()I

    .line 31
    move-result v4

    .line 32
    if-ne v4, p2, :cond_2

    .line 34
    if-eqz v7, :cond_2

    .line 36
    iget-object v4, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 38
    iget-object v4, v4, Lcom/google/common/cache/m;->e:Lcom/google/common/base/m;

    .line 40
    invoke-virtual {v4, p1, v7}, Lcom/google/common/base/m;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 43
    move-result v4

    .line 44
    if-eqz v4, :cond_2

    .line 46
    invoke-interface {v6}, Lcom/google/common/cache/t;->H()Lcom/google/common/cache/m$a0;

    .line 49
    move-result-object p1

    .line 50
    if-ne p1, p3, :cond_1

    .line 52
    iget p1, p0, Lcom/google/common/cache/m$r;->d:I

    .line 54
    add-int/2addr p1, v2

    .line 55
    iput p1, p0, Lcom/google/common/cache/m$r;->d:I

    .line 57
    invoke-interface {p3}, Lcom/google/common/cache/m$a0;->get()Ljava/lang/Object;

    .line 60
    move-result-object v9

    .line 61
    sget-object v11, Lcom/google/common/cache/u;->COLLECTED:Lcom/google/common/cache/u;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 63
    move-object v4, p0

    .line 64
    move v8, p2

    .line 65
    move-object v10, p3

    .line 66
    :try_start_1
    invoke-virtual/range {v4 .. v11}, Lcom/google/common/cache/m$r;->W(Lcom/google/common/cache/t;Lcom/google/common/cache/t;Ljava/lang/Object;ILjava/lang/Object;Lcom/google/common/cache/m$a0;Lcom/google/common/cache/u;)Lcom/google/common/cache/t;

    .line 69
    move-result-object p1

    .line 70
    iget p2, v4, Lcom/google/common/cache/m$r;->b:I

    .line 72
    sub-int/2addr p2, v2

    .line 73
    invoke-virtual {v0, v1, p1}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->set(ILjava/lang/Object;)V

    .line 76
    iput p2, v4, Lcom/google/common/cache/m$r;->b:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 78
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 81
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->isHeldByCurrentThread()Z

    .line 84
    move-result p1

    .line 85
    if-nez p1, :cond_0

    .line 87
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->H()V

    .line 90
    :cond_0
    return v2

    .line 91
    :catchall_0
    move-exception v0

    .line 92
    :goto_1
    move-object p1, v0

    .line 93
    goto :goto_2

    .line 94
    :catchall_1
    move-exception v0

    .line 95
    move-object v4, p0

    .line 96
    goto :goto_1

    .line 97
    :cond_1
    move-object v4, p0

    .line 98
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 101
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->isHeldByCurrentThread()Z

    .line 104
    move-result p1

    .line 105
    if-nez p1, :cond_4

    .line 107
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->H()V

    .line 110
    return v3

    .line 111
    :cond_2
    move-object v4, p0

    .line 112
    move v8, p2

    .line 113
    move-object v10, p3

    .line 114
    :try_start_2
    invoke-interface {v6}, Lcom/google/common/cache/t;->F()Lcom/google/common/cache/t;

    .line 117
    move-result-object v6
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 118
    move p2, v8

    .line 119
    move-object p3, v10

    .line 120
    goto :goto_0

    .line 121
    :cond_3
    move-object v4, p0

    .line 122
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 125
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->isHeldByCurrentThread()Z

    .line 128
    move-result p1

    .line 129
    if-nez p1, :cond_4

    .line 131
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->H()V

    .line 134
    :cond_4
    return v3

    .line 135
    :goto_2
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 138
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->isHeldByCurrentThread()Z

    .line 141
    move-result p2

    .line 142
    if-nez p2, :cond_5

    .line 144
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->H()V

    .line 147
    :cond_5
    throw p1
.end method

.method M(Lcom/google/common/cache/t;J)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "entry",
            "now"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/common/cache/t<",
            "TK;TV;>;J)V"
        }
    .end annotation

    .annotation build Lz5/a;
        value = "this"
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 3
    invoke-virtual {v0}, Lcom/google/common/cache/m;->I()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-interface {p1, p2, p3}, Lcom/google/common/cache/t;->M(J)V

    .line 12
    :cond_0
    iget-object p2, p0, Lcom/google/common/cache/m$r;->m:Ljava/util/Queue;

    .line 14
    invoke-interface {p2, p1}, Ljava/util/Queue;->add(Ljava/lang/Object;)Z

    .line 17
    return-void
.end method

.method N(Lcom/google/common/cache/t;J)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "entry",
            "now"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/common/cache/t<",
            "TK;TV;>;J)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 3
    invoke-virtual {v0}, Lcom/google/common/cache/m;->I()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-interface {p1, p2, p3}, Lcom/google/common/cache/t;->M(J)V

    .line 12
    :cond_0
    iget-object p2, p0, Lcom/google/common/cache/m$r;->j:Ljava/util/Queue;

    .line 14
    invoke-interface {p2, p1}, Ljava/util/Queue;->add(Ljava/lang/Object;)Z

    .line 17
    return-void
.end method

.method O(Lcom/google/common/cache/t;IJ)V
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "entry",
            "weight",
            "now"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/common/cache/t<",
            "TK;TV;>;IJ)V"
        }
    .end annotation

    .annotation build Lz5/a;
        value = "this"
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->k()V

    .line 4
    iget-wide v0, p0, Lcom/google/common/cache/m$r;->c:J

    .line 6
    int-to-long v2, p2

    .line 7
    add-long/2addr v0, v2

    .line 8
    iput-wide v0, p0, Lcom/google/common/cache/m$r;->c:J

    .line 10
    iget-object p2, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 12
    invoke-virtual {p2}, Lcom/google/common/cache/m;->I()Z

    .line 15
    move-result p2

    .line 16
    if-eqz p2, :cond_0

    .line 18
    invoke-interface {p1, p3, p4}, Lcom/google/common/cache/t;->M(J)V

    .line 21
    :cond_0
    iget-object p2, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 23
    invoke-virtual {p2}, Lcom/google/common/cache/m;->K()Z

    .line 26
    move-result p2

    .line 27
    if-eqz p2, :cond_1

    .line 29
    invoke-interface {p1, p3, p4}, Lcom/google/common/cache/t;->N(J)V

    .line 32
    :cond_1
    iget-object p2, p0, Lcom/google/common/cache/m$r;->m:Ljava/util/Queue;

    .line 34
    invoke-interface {p2, p1}, Ljava/util/Queue;->add(Ljava/lang/Object;)Z

    .line 37
    iget-object p2, p0, Lcom/google/common/cache/m$r;->l:Ljava/util/Queue;

    .line 39
    invoke-interface {p2, p1}, Ljava/util/Queue;->add(Ljava/lang/Object;)Z

    .line 42
    return-void
.end method

.method P(Ljava/lang/Object;ILcom/google/common/cache/CacheLoader;Z)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "key",
            "hash",
            "loader",
            "checkTime"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;I",
            "Lcom/google/common/cache/CacheLoader<",
            "-TK;TV;>;Z)TV;"
        }
    .end annotation

    .annotation runtime Ltb/a;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2, p4}, Lcom/google/common/cache/m$r;->A(Ljava/lang/Object;IZ)Lcom/google/common/cache/m$m;

    .line 4
    move-result-object p4

    .line 5
    if-nez p4, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p0, p1, p2, p4, p3}, Lcom/google/common/cache/m$r;->B(Ljava/lang/Object;ILcom/google/common/cache/m$m;Lcom/google/common/cache/CacheLoader;)Lcom/google/common/util/concurrent/t1;

    .line 11
    move-result-object p1

    .line 12
    invoke-interface {p1}, Ljava/util/concurrent/Future;->isDone()Z

    .line 15
    move-result p2

    .line 16
    if-eqz p2, :cond_1

    .line 18
    :try_start_0
    invoke-static {p1}, Lcom/google/common/util/concurrent/d3;->f(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    .line 21
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    return-object p1

    .line 23
    :catchall_0
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 24
    return-object p1
.end method

.method Q(Ljava/lang/Object;I)Ljava/lang/Object;
    .locals 11
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "key",
            "hash"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "I)TV;"
        }
    .end annotation

    .annotation runtime Ltb/a;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->lock()V

    .line 4
    :try_start_0
    iget-object v0, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 6
    iget-object v0, v0, Lcom/google/common/cache/m;->p:Lcom/google/common/base/w0;

    .line 8
    invoke-virtual {v0}, Lcom/google/common/base/w0;->a()J

    .line 11
    move-result-wide v0

    .line 12
    invoke-virtual {p0, v0, v1}, Lcom/google/common/cache/m$r;->I(J)V

    .line 15
    iget-object v0, p0, Lcom/google/common/cache/m$r;->f:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    .line 17
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->length()I

    .line 20
    move-result v1

    .line 21
    add-int/lit8 v1, v1, -0x1

    .line 23
    and-int/2addr v1, p2

    .line 24
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->get(I)Ljava/lang/Object;

    .line 27
    move-result-object v2

    .line 28
    move-object v4, v2

    .line 29
    check-cast v4, Lcom/google/common/cache/t;

    .line 31
    move-object v5, v4

    .line 32
    :goto_0
    const/4 v2, 0x0

    .line 33
    if-eqz v5, :cond_1

    .line 35
    invoke-interface {v5}, Lcom/google/common/cache/t;->getKey()Ljava/lang/Object;

    .line 38
    move-result-object v6

    .line 39
    invoke-interface {v5}, Lcom/google/common/cache/t;->G()I

    .line 42
    move-result v3

    .line 43
    if-ne v3, p2, :cond_2

    .line 45
    if-eqz v6, :cond_2

    .line 47
    iget-object v3, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 49
    iget-object v3, v3, Lcom/google/common/cache/m;->e:Lcom/google/common/base/m;

    .line 51
    invoke-virtual {v3, p1, v6}, Lcom/google/common/base/m;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 54
    move-result v3

    .line 55
    if-eqz v3, :cond_2

    .line 57
    invoke-interface {v5}, Lcom/google/common/cache/t;->H()Lcom/google/common/cache/m$a0;

    .line 60
    move-result-object v9

    .line 61
    invoke-interface {v9}, Lcom/google/common/cache/m$a0;->get()Ljava/lang/Object;

    .line 64
    move-result-object v8
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 65
    if-eqz v8, :cond_0

    .line 67
    :try_start_1
    sget-object p1, Lcom/google/common/cache/u;->EXPLICIT:Lcom/google/common/cache/u;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 69
    :goto_1
    move-object v10, p1

    .line 70
    goto :goto_2

    .line 71
    :catchall_0
    move-exception v0

    .line 72
    move-object p1, v0

    .line 73
    move-object v3, p0

    .line 74
    goto :goto_4

    .line 75
    :cond_0
    :try_start_2
    invoke-interface {v9}, Lcom/google/common/cache/m$a0;->isActive()Z

    .line 78
    move-result p1

    .line 79
    if-eqz p1, :cond_1

    .line 81
    sget-object p1, Lcom/google/common/cache/u;->COLLECTED:Lcom/google/common/cache/u;

    .line 83
    goto :goto_1

    .line 84
    :goto_2
    iget p1, p0, Lcom/google/common/cache/m$r;->d:I

    .line 86
    add-int/lit8 p1, p1, 0x1

    .line 88
    iput p1, p0, Lcom/google/common/cache/m$r;->d:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 90
    move-object v3, p0

    .line 91
    move v7, p2

    .line 92
    :try_start_3
    invoke-virtual/range {v3 .. v10}, Lcom/google/common/cache/m$r;->W(Lcom/google/common/cache/t;Lcom/google/common/cache/t;Ljava/lang/Object;ILjava/lang/Object;Lcom/google/common/cache/m$a0;Lcom/google/common/cache/u;)Lcom/google/common/cache/t;

    .line 95
    move-result-object p1

    .line 96
    iget p2, v3, Lcom/google/common/cache/m$r;->b:I

    .line 98
    add-int/lit8 p2, p2, -0x1

    .line 100
    invoke-virtual {v0, v1, p1}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->set(ILjava/lang/Object;)V

    .line 103
    iput p2, v3, Lcom/google/common/cache/m$r;->b:I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 105
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 108
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->H()V

    .line 111
    return-object v8

    .line 112
    :catchall_1
    move-exception v0

    .line 113
    :goto_3
    move-object p1, v0

    .line 114
    goto :goto_4

    .line 115
    :catchall_2
    move-exception v0

    .line 116
    move-object v3, p0

    .line 117
    goto :goto_3

    .line 118
    :cond_1
    move-object v3, p0

    .line 119
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 122
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->H()V

    .line 125
    return-object v2

    .line 126
    :cond_2
    move-object v3, p0

    .line 127
    move v7, p2

    .line 128
    :try_start_4
    invoke-interface {v5}, Lcom/google/common/cache/t;->F()Lcom/google/common/cache/t;

    .line 131
    move-result-object v5
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 132
    move p2, v7

    .line 133
    goto :goto_0

    .line 134
    :goto_4
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 137
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->H()V

    .line 140
    throw p1
.end method

.method R(Ljava/lang/Object;ILjava/lang/Object;)Z
    .locals 12
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "key",
            "hash",
            "value"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->lock()V

    .line 4
    :try_start_0
    iget-object v0, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 6
    iget-object v0, v0, Lcom/google/common/cache/m;->p:Lcom/google/common/base/w0;

    .line 8
    invoke-virtual {v0}, Lcom/google/common/base/w0;->a()J

    .line 11
    move-result-wide v0

    .line 12
    invoke-virtual {p0, v0, v1}, Lcom/google/common/cache/m$r;->I(J)V

    .line 15
    iget-object v0, p0, Lcom/google/common/cache/m$r;->f:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    .line 17
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->length()I

    .line 20
    move-result v1

    .line 21
    const/4 v2, 0x1

    .line 22
    sub-int/2addr v1, v2

    .line 23
    and-int/2addr v1, p2

    .line 24
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->get(I)Ljava/lang/Object;

    .line 27
    move-result-object v3

    .line 28
    move-object v5, v3

    .line 29
    check-cast v5, Lcom/google/common/cache/t;

    .line 31
    move-object v6, v5

    .line 32
    :goto_0
    const/4 v3, 0x0

    .line 33
    if-eqz v6, :cond_3

    .line 35
    invoke-interface {v6}, Lcom/google/common/cache/t;->getKey()Ljava/lang/Object;

    .line 38
    move-result-object v7

    .line 39
    invoke-interface {v6}, Lcom/google/common/cache/t;->G()I

    .line 42
    move-result v4

    .line 43
    if-ne v4, p2, :cond_2

    .line 45
    if-eqz v7, :cond_2

    .line 47
    iget-object v4, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 49
    iget-object v4, v4, Lcom/google/common/cache/m;->e:Lcom/google/common/base/m;

    .line 51
    invoke-virtual {v4, p1, v7}, Lcom/google/common/base/m;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 54
    move-result v4

    .line 55
    if-eqz v4, :cond_2

    .line 57
    invoke-interface {v6}, Lcom/google/common/cache/t;->H()Lcom/google/common/cache/m$a0;

    .line 60
    move-result-object v10

    .line 61
    invoke-interface {v10}, Lcom/google/common/cache/m$a0;->get()Ljava/lang/Object;

    .line 64
    move-result-object v9

    .line 65
    iget-object p1, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 67
    iget-object p1, p1, Lcom/google/common/cache/m;->f:Lcom/google/common/base/m;

    .line 69
    invoke-virtual {p1, p3, v9}, Lcom/google/common/base/m;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 72
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 73
    if-eqz p1, :cond_0

    .line 75
    :try_start_1
    sget-object p1, Lcom/google/common/cache/u;->EXPLICIT:Lcom/google/common/cache/u;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 77
    :goto_1
    move-object v11, p1

    .line 78
    goto :goto_2

    .line 79
    :catchall_0
    move-exception v0

    .line 80
    move-object p1, v0

    .line 81
    move-object v4, p0

    .line 82
    goto :goto_6

    .line 83
    :cond_0
    if-nez v9, :cond_3

    .line 85
    :try_start_2
    invoke-interface {v10}, Lcom/google/common/cache/m$a0;->isActive()Z

    .line 88
    move-result p1

    .line 89
    if-eqz p1, :cond_3

    .line 91
    sget-object p1, Lcom/google/common/cache/u;->COLLECTED:Lcom/google/common/cache/u;

    .line 93
    goto :goto_1

    .line 94
    :goto_2
    iget p1, p0, Lcom/google/common/cache/m$r;->d:I

    .line 96
    add-int/2addr p1, v2

    .line 97
    iput p1, p0, Lcom/google/common/cache/m$r;->d:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 99
    move-object v4, p0

    .line 100
    move v8, p2

    .line 101
    :try_start_3
    invoke-virtual/range {v4 .. v11}, Lcom/google/common/cache/m$r;->W(Lcom/google/common/cache/t;Lcom/google/common/cache/t;Ljava/lang/Object;ILjava/lang/Object;Lcom/google/common/cache/m$a0;Lcom/google/common/cache/u;)Lcom/google/common/cache/t;

    .line 104
    move-result-object p1

    .line 105
    iget p2, v4, Lcom/google/common/cache/m$r;->b:I

    .line 107
    sub-int/2addr p2, v2

    .line 108
    invoke-virtual {v0, v1, p1}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->set(ILjava/lang/Object;)V

    .line 111
    iput p2, v4, Lcom/google/common/cache/m$r;->b:I

    .line 113
    sget-object p1, Lcom/google/common/cache/u;->EXPLICIT:Lcom/google/common/cache/u;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 115
    if-ne v11, p1, :cond_1

    .line 117
    goto :goto_3

    .line 118
    :cond_1
    move v2, v3

    .line 119
    :goto_3
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 122
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->H()V

    .line 125
    return v2

    .line 126
    :catchall_1
    move-exception v0

    .line 127
    :goto_4
    move-object p1, v0

    .line 128
    goto :goto_6

    .line 129
    :catchall_2
    move-exception v0

    .line 130
    move-object v4, p0

    .line 131
    goto :goto_4

    .line 132
    :goto_5
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 135
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->H()V

    .line 138
    return v3

    .line 139
    :cond_2
    move-object v4, p0

    .line 140
    move v8, p2

    .line 141
    :try_start_4
    invoke-interface {v6}, Lcom/google/common/cache/t;->F()Lcom/google/common/cache/t;

    .line 144
    move-result-object v6
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 145
    move p2, v8

    .line 146
    goto :goto_0

    .line 147
    :cond_3
    move-object v4, p0

    .line 148
    goto :goto_5

    .line 149
    :goto_6
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 152
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->H()V

    .line 155
    throw p1
.end method

.method S(Lcom/google/common/cache/t;)V
    .locals 6
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "entry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/common/cache/t<",
            "TK;TV;>;)V"
        }
    .end annotation

    .annotation build Lz5/a;
        value = "this"
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Lcom/google/common/cache/t;->getKey()Ljava/lang/Object;

    .line 4
    move-result-object v1

    .line 5
    invoke-interface {p1}, Lcom/google/common/cache/t;->G()I

    .line 8
    move-result v2

    .line 9
    invoke-interface {p1}, Lcom/google/common/cache/t;->H()Lcom/google/common/cache/m$a0;

    .line 12
    move-result-object v0

    .line 13
    invoke-interface {v0}, Lcom/google/common/cache/m$a0;->get()Ljava/lang/Object;

    .line 16
    move-result-object v3

    .line 17
    invoke-interface {p1}, Lcom/google/common/cache/t;->H()Lcom/google/common/cache/m$a0;

    .line 20
    move-result-object v0

    .line 21
    invoke-interface {v0}, Lcom/google/common/cache/m$a0;->b()I

    .line 24
    move-result v4

    .line 25
    sget-object v5, Lcom/google/common/cache/u;->COLLECTED:Lcom/google/common/cache/u;

    .line 27
    move-object v0, p0

    .line 28
    invoke-virtual/range {v0 .. v5}, Lcom/google/common/cache/m$r;->n(Ljava/lang/Object;ILjava/lang/Object;ILcom/google/common/cache/u;)V

    .line 31
    iget-object v1, v0, Lcom/google/common/cache/m$r;->l:Ljava/util/Queue;

    .line 33
    invoke-interface {v1, p1}, Ljava/util/Collection;->remove(Ljava/lang/Object;)Z

    .line 36
    iget-object v1, v0, Lcom/google/common/cache/m$r;->m:Ljava/util/Queue;

    .line 38
    invoke-interface {v1, p1}, Ljava/util/Collection;->remove(Ljava/lang/Object;)Z

    .line 41
    return-void
.end method

.method T(Lcom/google/common/cache/t;ILcom/google/common/cache/u;)Z
    .locals 12
    .annotation build Lcom/google/common/annotations/e;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "entry",
            "hash",
            "cause"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/common/cache/t<",
            "TK;TV;>;I",
            "Lcom/google/common/cache/u;",
            ")Z"
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .annotation build Lz5/a;
        value = "this"
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/cache/m$r;->f:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->length()I

    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x1

    .line 8
    sub-int/2addr v1, v2

    .line 9
    and-int/2addr v1, p2

    .line 10
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->get(I)Ljava/lang/Object;

    .line 13
    move-result-object v3

    .line 14
    move-object v5, v3

    .line 15
    check-cast v5, Lcom/google/common/cache/t;

    .line 17
    move-object v6, v5

    .line 18
    :goto_0
    if-eqz v6, :cond_1

    .line 20
    if-ne v6, p1, :cond_0

    .line 22
    iget p1, p0, Lcom/google/common/cache/m$r;->d:I

    .line 24
    add-int/2addr p1, v2

    .line 25
    iput p1, p0, Lcom/google/common/cache/m$r;->d:I

    .line 27
    invoke-interface {v6}, Lcom/google/common/cache/t;->getKey()Ljava/lang/Object;

    .line 30
    move-result-object v7

    .line 31
    invoke-interface {v6}, Lcom/google/common/cache/t;->H()Lcom/google/common/cache/m$a0;

    .line 34
    move-result-object p1

    .line 35
    invoke-interface {p1}, Lcom/google/common/cache/m$a0;->get()Ljava/lang/Object;

    .line 38
    move-result-object v9

    .line 39
    invoke-interface {v6}, Lcom/google/common/cache/t;->H()Lcom/google/common/cache/m$a0;

    .line 42
    move-result-object v10

    .line 43
    move-object v4, p0

    .line 44
    move v8, p2

    .line 45
    move-object v11, p3

    .line 46
    invoke-virtual/range {v4 .. v11}, Lcom/google/common/cache/m$r;->W(Lcom/google/common/cache/t;Lcom/google/common/cache/t;Ljava/lang/Object;ILjava/lang/Object;Lcom/google/common/cache/m$a0;Lcom/google/common/cache/u;)Lcom/google/common/cache/t;

    .line 49
    move-result-object p1

    .line 50
    iget p2, v4, Lcom/google/common/cache/m$r;->b:I

    .line 52
    sub-int/2addr p2, v2

    .line 53
    invoke-virtual {v0, v1, p1}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->set(ILjava/lang/Object;)V

    .line 56
    iput p2, v4, Lcom/google/common/cache/m$r;->b:I

    .line 58
    return v2

    .line 59
    :cond_0
    move-object v4, p0

    .line 60
    move v8, p2

    .line 61
    move-object v11, p3

    .line 62
    invoke-interface {v6}, Lcom/google/common/cache/t;->F()Lcom/google/common/cache/t;

    .line 65
    move-result-object v6

    .line 66
    goto :goto_0

    .line 67
    :cond_1
    move-object v4, p0

    .line 68
    const/4 p1, 0x0

    .line 69
    return p1
.end method

.method U(Lcom/google/common/cache/t;Lcom/google/common/cache/t;)Lcom/google/common/cache/t;
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "first",
            "entry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/common/cache/t<",
            "TK;TV;>;",
            "Lcom/google/common/cache/t<",
            "TK;TV;>;)",
            "Lcom/google/common/cache/t<",
            "TK;TV;>;"
        }
    .end annotation

    .annotation runtime Ltb/a;
    .end annotation

    .annotation build Lz5/a;
        value = "this"
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/common/cache/m$r;->b:I

    .line 3
    invoke-interface {p2}, Lcom/google/common/cache/t;->F()Lcom/google/common/cache/t;

    .line 6
    move-result-object v1

    .line 7
    :goto_0
    if-eq p1, p2, :cond_1

    .line 9
    invoke-virtual {p0, p1, v1}, Lcom/google/common/cache/m$r;->i(Lcom/google/common/cache/t;Lcom/google/common/cache/t;)Lcom/google/common/cache/t;

    .line 12
    move-result-object v2

    .line 13
    if-eqz v2, :cond_0

    .line 15
    move-object v1, v2

    .line 16
    goto :goto_1

    .line 17
    :cond_0
    invoke-virtual {p0, p1}, Lcom/google/common/cache/m$r;->S(Lcom/google/common/cache/t;)V

    .line 20
    add-int/lit8 v0, v0, -0x1

    .line 22
    :goto_1
    invoke-interface {p1}, Lcom/google/common/cache/t;->F()Lcom/google/common/cache/t;

    .line 25
    move-result-object p1

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    iput v0, p0, Lcom/google/common/cache/m$r;->b:I

    .line 29
    return-object v1
.end method

.method V(Ljava/lang/Object;ILcom/google/common/cache/m$m;)Z
    .locals 8
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "key",
            "hash",
            "valueReference"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;I",
            "Lcom/google/common/cache/m$m<",
            "TK;TV;>;)Z"
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->lock()V

    .line 4
    :try_start_0
    iget-object v0, p0, Lcom/google/common/cache/m$r;->f:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    .line 6
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->length()I

    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x1

    .line 11
    sub-int/2addr v1, v2

    .line 12
    and-int/2addr v1, p2

    .line 13
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->get(I)Ljava/lang/Object;

    .line 16
    move-result-object v3

    .line 17
    check-cast v3, Lcom/google/common/cache/t;

    .line 19
    move-object v4, v3

    .line 20
    :goto_0
    const/4 v5, 0x0

    .line 21
    if-eqz v4, :cond_1

    .line 23
    invoke-interface {v4}, Lcom/google/common/cache/t;->getKey()Ljava/lang/Object;

    .line 26
    move-result-object v6

    .line 27
    invoke-interface {v4}, Lcom/google/common/cache/t;->G()I

    .line 30
    move-result v7

    .line 31
    if-ne v7, p2, :cond_2

    .line 33
    if-eqz v6, :cond_2

    .line 35
    iget-object v7, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 37
    iget-object v7, v7, Lcom/google/common/cache/m;->e:Lcom/google/common/base/m;

    .line 39
    invoke-virtual {v7, p1, v6}, Lcom/google/common/base/m;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 42
    move-result v6

    .line 43
    if-eqz v6, :cond_2

    .line 45
    invoke-interface {v4}, Lcom/google/common/cache/t;->H()Lcom/google/common/cache/m$a0;

    .line 48
    move-result-object p1

    .line 49
    if-ne p1, p3, :cond_1

    .line 51
    invoke-virtual {p3}, Lcom/google/common/cache/m$m;->isActive()Z

    .line 54
    move-result p1

    .line 55
    if-eqz p1, :cond_0

    .line 57
    invoke-virtual {p3}, Lcom/google/common/cache/m$m;->j()Lcom/google/common/cache/m$a0;

    .line 60
    move-result-object p1

    .line 61
    invoke-interface {v4, p1}, Lcom/google/common/cache/t;->K(Lcom/google/common/cache/m$a0;)V

    .line 64
    goto :goto_1

    .line 65
    :catchall_0
    move-exception p1

    .line 66
    goto :goto_2

    .line 67
    :cond_0
    invoke-virtual {p0, v3, v4}, Lcom/google/common/cache/m$r;->U(Lcom/google/common/cache/t;Lcom/google/common/cache/t;)Lcom/google/common/cache/t;

    .line 70
    move-result-object p1

    .line 71
    invoke-virtual {v0, v1, p1}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->set(ILjava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 74
    :goto_1
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 77
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->H()V

    .line 80
    return v2

    .line 81
    :cond_1
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 84
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->H()V

    .line 87
    return v5

    .line 88
    :cond_2
    :try_start_1
    invoke-interface {v4}, Lcom/google/common/cache/t;->F()Lcom/google/common/cache/t;

    .line 91
    move-result-object v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 92
    goto :goto_0

    .line 93
    :goto_2
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 96
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->H()V

    .line 99
    throw p1
.end method

.method W(Lcom/google/common/cache/t;Lcom/google/common/cache/t;Ljava/lang/Object;ILjava/lang/Object;Lcom/google/common/cache/m$a0;Lcom/google/common/cache/u;)Lcom/google/common/cache/t;
    .locals 6
    .param p3    # Ljava/lang/Object;
        .annotation runtime Ltb/a;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "first",
            "entry",
            "key",
            "hash",
            "value",
            "valueReference",
            "cause"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/common/cache/t<",
            "TK;TV;>;",
            "Lcom/google/common/cache/t<",
            "TK;TV;>;TK;ITV;",
            "Lcom/google/common/cache/m$a0<",
            "TK;TV;>;",
            "Lcom/google/common/cache/u;",
            ")",
            "Lcom/google/common/cache/t<",
            "TK;TV;>;"
        }
    .end annotation

    .annotation runtime Ltb/a;
    .end annotation

    .annotation build Lz5/a;
        value = "this"
    .end annotation

    .prologue
    .line 1
    invoke-interface {p6}, Lcom/google/common/cache/m$a0;->b()I

    .line 4
    move-result v4

    .line 5
    move-object v0, p0

    .line 6
    move-object v1, p3

    .line 7
    move v2, p4

    .line 8
    move-object v3, p5

    .line 9
    move-object v5, p7

    .line 10
    invoke-virtual/range {v0 .. v5}, Lcom/google/common/cache/m$r;->n(Ljava/lang/Object;ILjava/lang/Object;ILcom/google/common/cache/u;)V

    .line 13
    iget-object p3, v0, Lcom/google/common/cache/m$r;->l:Ljava/util/Queue;

    .line 15
    invoke-interface {p3, p2}, Ljava/util/Collection;->remove(Ljava/lang/Object;)Z

    .line 18
    iget-object p3, v0, Lcom/google/common/cache/m$r;->m:Ljava/util/Queue;

    .line 20
    invoke-interface {p3, p2}, Ljava/util/Collection;->remove(Ljava/lang/Object;)Z

    .line 23
    invoke-interface {p6}, Lcom/google/common/cache/m$a0;->a()Z

    .line 26
    move-result p3

    .line 27
    if-eqz p3, :cond_0

    .line 29
    const/4 p2, 0x0

    .line 30
    invoke-interface {p6, p2}, Lcom/google/common/cache/m$a0;->d(Ljava/lang/Object;)V

    .line 33
    return-object p1

    .line 34
    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/google/common/cache/m$r;->U(Lcom/google/common/cache/t;Lcom/google/common/cache/t;)Lcom/google/common/cache/t;

    .line 37
    move-result-object p1

    .line 38
    return-object p1
.end method

.method X(Ljava/lang/Object;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 13
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "key",
            "hash",
            "newValue"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;ITV;)TV;"
        }
    .end annotation

    .annotation runtime Ltb/a;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->lock()V

    .line 4
    :try_start_0
    iget-object v0, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 6
    iget-object v0, v0, Lcom/google/common/cache/m;->p:Lcom/google/common/base/w0;

    .line 8
    invoke-virtual {v0}, Lcom/google/common/base/w0;->a()J

    .line 11
    move-result-wide v7

    .line 12
    invoke-virtual {p0, v7, v8}, Lcom/google/common/cache/m$r;->I(J)V

    .line 15
    iget-object v0, p0, Lcom/google/common/cache/m$r;->f:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    .line 17
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->length()I

    .line 20
    move-result v1

    .line 21
    add-int/lit8 v1, v1, -0x1

    .line 23
    and-int v9, p2, v1

    .line 25
    invoke-virtual {v0, v9}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->get(I)Ljava/lang/Object;

    .line 28
    move-result-object v1

    .line 29
    move-object v2, v1

    .line 30
    check-cast v2, Lcom/google/common/cache/t;

    .line 32
    move-object v1, v2

    .line 33
    :goto_0
    const/4 v10, 0x0

    .line 34
    if-eqz v1, :cond_0

    .line 36
    invoke-interface {v1}, Lcom/google/common/cache/t;->getKey()Ljava/lang/Object;

    .line 39
    move-result-object v4

    .line 40
    invoke-interface {v1}, Lcom/google/common/cache/t;->G()I

    .line 43
    move-result v5

    .line 44
    if-ne v5, p2, :cond_2

    .line 46
    if-eqz v4, :cond_2

    .line 48
    iget-object v5, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 50
    iget-object v5, v5, Lcom/google/common/cache/m;->e:Lcom/google/common/base/m;

    .line 52
    invoke-virtual {v5, p1, v4}, Lcom/google/common/base/m;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 55
    move-result v5

    .line 56
    if-eqz v5, :cond_2

    .line 58
    move-wide v11, v7

    .line 59
    invoke-interface {v1}, Lcom/google/common/cache/t;->H()Lcom/google/common/cache/m$a0;

    .line 62
    move-result-object v7

    .line 63
    invoke-interface {v7}, Lcom/google/common/cache/m$a0;->get()Ljava/lang/Object;

    .line 66
    move-result-object v6

    .line 67
    if-nez v6, :cond_1

    .line 69
    invoke-interface {v7}, Lcom/google/common/cache/m$a0;->isActive()Z

    .line 72
    move-result p1

    .line 73
    if-eqz p1, :cond_0

    .line 75
    iget p1, p0, Lcom/google/common/cache/m$r;->d:I

    .line 77
    add-int/lit8 p1, p1, 0x1

    .line 79
    iput p1, p0, Lcom/google/common/cache/m$r;->d:I

    .line 81
    sget-object v8, Lcom/google/common/cache/u;->COLLECTED:Lcom/google/common/cache/u;

    .line 83
    move v5, p2

    .line 84
    move-object v3, v1

    .line 85
    move-object v1, p0

    .line 86
    invoke-virtual/range {v1 .. v8}, Lcom/google/common/cache/m$r;->W(Lcom/google/common/cache/t;Lcom/google/common/cache/t;Ljava/lang/Object;ILjava/lang/Object;Lcom/google/common/cache/m$a0;Lcom/google/common/cache/u;)Lcom/google/common/cache/t;

    .line 89
    move-result-object p1

    .line 90
    iget v2, p0, Lcom/google/common/cache/m$r;->b:I

    .line 92
    add-int/lit8 v2, v2, -0x1

    .line 94
    invoke-virtual {v0, v9, p1}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->set(ILjava/lang/Object;)V

    .line 97
    iput v2, p0, Lcom/google/common/cache/m$r;->b:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 99
    goto :goto_1

    .line 100
    :catchall_0
    move-exception v0

    .line 101
    move-object p1, v0

    .line 102
    goto :goto_2

    .line 103
    :cond_0
    :goto_1
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 106
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->H()V

    .line 109
    return-object v10

    .line 110
    :cond_1
    move-object v0, v1

    .line 111
    move-object v4, v6

    .line 112
    :try_start_1
    iget v2, p0, Lcom/google/common/cache/m$r;->d:I

    .line 114
    add-int/lit8 v2, v2, 0x1

    .line 116
    iput v2, p0, Lcom/google/common/cache/m$r;->d:I

    .line 118
    invoke-interface {v7}, Lcom/google/common/cache/m$a0;->b()I

    .line 121
    move-result v5

    .line 122
    sget-object v6, Lcom/google/common/cache/u;->REPLACED:Lcom/google/common/cache/u;

    .line 124
    move-object v1, p0

    .line 125
    move-object v2, p1

    .line 126
    move v3, p2

    .line 127
    invoke-virtual/range {v1 .. v6}, Lcom/google/common/cache/m$r;->n(Ljava/lang/Object;ILjava/lang/Object;ILcom/google/common/cache/u;)V

    .line 130
    move-object v7, v4

    .line 131
    move-object v1, p0

    .line 132
    move-object v3, p1

    .line 133
    move-object/from16 v4, p3

    .line 135
    move-object v2, v0

    .line 136
    move-wide v5, v11

    .line 137
    invoke-virtual/range {v1 .. v6}, Lcom/google/common/cache/m$r;->c0(Lcom/google/common/cache/t;Ljava/lang/Object;Ljava/lang/Object;J)V

    .line 140
    invoke-virtual {p0, v2}, Lcom/google/common/cache/m$r;->o(Lcom/google/common/cache/t;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 143
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 146
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->H()V

    .line 149
    return-object v7

    .line 150
    :cond_2
    move-object v3, v2

    .line 151
    move-wide v5, v7

    .line 152
    move-object v2, v1

    .line 153
    :try_start_2
    invoke-interface {v2}, Lcom/google/common/cache/t;->F()Lcom/google/common/cache/t;

    .line 156
    move-result-object v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 157
    move-object v1, v2

    .line 158
    move-object v2, v3

    .line 159
    move-wide v7, v5

    .line 160
    goto :goto_0

    .line 161
    :goto_2
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 164
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->H()V

    .line 167
    throw p1
.end method

.method Y(Ljava/lang/Object;ILjava/lang/Object;Ljava/lang/Object;)Z
    .locals 16
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "key",
            "hash",
            "oldValue",
            "newValue"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;ITV;TV;)Z"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move/from16 v3, p2

    .line 5
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantLock;->lock()V

    .line 8
    :try_start_0
    iget-object v0, v1, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 10
    iget-object v0, v0, Lcom/google/common/cache/m;->p:Lcom/google/common/base/w0;

    .line 12
    invoke-virtual {v0}, Lcom/google/common/base/w0;->a()J

    .line 15
    move-result-wide v7

    .line 16
    invoke-virtual {v1, v7, v8}, Lcom/google/common/cache/m$r;->I(J)V

    .line 19
    iget-object v0, v1, Lcom/google/common/cache/m$r;->f:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    .line 21
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->length()I

    .line 24
    move-result v2

    .line 25
    const/4 v9, 0x1

    .line 26
    sub-int/2addr v2, v9

    .line 27
    and-int v10, v3, v2

    .line 29
    invoke-virtual {v0, v10}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->get(I)Ljava/lang/Object;

    .line 32
    move-result-object v2

    .line 33
    check-cast v2, Lcom/google/common/cache/t;

    .line 35
    move-object v4, v2

    .line 36
    :goto_0
    const/4 v11, 0x0

    .line 37
    if-eqz v4, :cond_0

    .line 39
    move-object v5, v4

    .line 40
    invoke-interface {v5}, Lcom/google/common/cache/t;->getKey()Ljava/lang/Object;

    .line 43
    move-result-object v4

    .line 44
    invoke-interface {v5}, Lcom/google/common/cache/t;->G()I

    .line 47
    move-result v6

    .line 48
    if-ne v6, v3, :cond_3

    .line 50
    if-eqz v4, :cond_3

    .line 52
    iget-object v6, v1, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 54
    iget-object v6, v6, Lcom/google/common/cache/m;->e:Lcom/google/common/base/m;

    .line 56
    move-object/from16 v12, p1

    .line 58
    invoke-virtual {v6, v12, v4}, Lcom/google/common/base/m;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 61
    move-result v6

    .line 62
    if-eqz v6, :cond_3

    .line 64
    move-wide v13, v7

    .line 65
    invoke-interface {v5}, Lcom/google/common/cache/t;->H()Lcom/google/common/cache/m$a0;

    .line 68
    move-result-object v7

    .line 69
    invoke-interface {v7}, Lcom/google/common/cache/m$a0;->get()Ljava/lang/Object;

    .line 72
    move-result-object v6

    .line 73
    if-nez v6, :cond_1

    .line 75
    invoke-interface {v7}, Lcom/google/common/cache/m$a0;->isActive()Z

    .line 78
    move-result v8

    .line 79
    if-eqz v8, :cond_0

    .line 81
    iget v8, v1, Lcom/google/common/cache/m$r;->d:I

    .line 83
    add-int/2addr v8, v9

    .line 84
    iput v8, v1, Lcom/google/common/cache/m$r;->d:I

    .line 86
    sget-object v8, Lcom/google/common/cache/u;->COLLECTED:Lcom/google/common/cache/u;

    .line 88
    move-object v15, v5

    .line 89
    move v5, v3

    .line 90
    move-object v3, v15

    .line 91
    invoke-virtual/range {v1 .. v8}, Lcom/google/common/cache/m$r;->W(Lcom/google/common/cache/t;Lcom/google/common/cache/t;Ljava/lang/Object;ILjava/lang/Object;Lcom/google/common/cache/m$a0;Lcom/google/common/cache/u;)Lcom/google/common/cache/t;

    .line 94
    move-result-object v2

    .line 95
    iget v3, v1, Lcom/google/common/cache/m$r;->b:I

    .line 97
    sub-int/2addr v3, v9

    .line 98
    invoke-virtual {v0, v10, v2}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->set(ILjava/lang/Object;)V

    .line 101
    iput v3, v1, Lcom/google/common/cache/m$r;->b:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 103
    goto :goto_1

    .line 104
    :catchall_0
    move-exception v0

    .line 105
    goto :goto_2

    .line 106
    :cond_0
    :goto_1
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 109
    invoke-virtual {v1}, Lcom/google/common/cache/m$r;->H()V

    .line 112
    return v11

    .line 113
    :cond_1
    move-object v0, v5

    .line 114
    move-object v4, v6

    .line 115
    :try_start_1
    iget-object v2, v1, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 117
    iget-object v2, v2, Lcom/google/common/cache/m;->f:Lcom/google/common/base/m;

    .line 119
    move-object/from16 v3, p3

    .line 121
    invoke-virtual {v2, v3, v4}, Lcom/google/common/base/m;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 124
    move-result v2

    .line 125
    if-eqz v2, :cond_2

    .line 127
    iget v2, v1, Lcom/google/common/cache/m$r;->d:I

    .line 129
    add-int/2addr v2, v9

    .line 130
    iput v2, v1, Lcom/google/common/cache/m$r;->d:I

    .line 132
    invoke-interface {v7}, Lcom/google/common/cache/m$a0;->b()I

    .line 135
    move-result v5

    .line 136
    sget-object v6, Lcom/google/common/cache/u;->REPLACED:Lcom/google/common/cache/u;

    .line 138
    move/from16 v3, p2

    .line 140
    move-object v2, v12

    .line 141
    invoke-virtual/range {v1 .. v6}, Lcom/google/common/cache/m$r;->n(Ljava/lang/Object;ILjava/lang/Object;ILcom/google/common/cache/u;)V

    .line 144
    move-object/from16 v1, p0

    .line 146
    move-object/from16 v3, p1

    .line 148
    move-object/from16 v4, p4

    .line 150
    move-object v2, v0

    .line 151
    move-wide v5, v13

    .line 152
    invoke-virtual/range {v1 .. v6}, Lcom/google/common/cache/m$r;->c0(Lcom/google/common/cache/t;Ljava/lang/Object;Ljava/lang/Object;J)V

    .line 155
    invoke-virtual {v1, v2}, Lcom/google/common/cache/m$r;->o(Lcom/google/common/cache/t;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 158
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 161
    invoke-virtual {v1}, Lcom/google/common/cache/m$r;->H()V

    .line 164
    return v9

    .line 165
    :cond_2
    move-object v2, v0

    .line 166
    :try_start_2
    invoke-virtual {v1, v2, v13, v14}, Lcom/google/common/cache/m$r;->M(Lcom/google/common/cache/t;J)V

    .line 169
    goto :goto_1

    .line 170
    :cond_3
    move-object/from16 v3, p3

    .line 172
    move-object v4, v2

    .line 173
    move-object v2, v5

    .line 174
    move-wide v13, v7

    .line 175
    invoke-interface {v2}, Lcom/google/common/cache/t;->F()Lcom/google/common/cache/t;

    .line 178
    move-result-object v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 179
    move-object v3, v4

    .line 180
    move-object v4, v2

    .line 181
    move-object v2, v3

    .line 182
    move/from16 v3, p2

    .line 184
    move-wide v7, v13

    .line 185
    goto/16 :goto_0

    .line 187
    :goto_2
    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 190
    invoke-virtual {v1}, Lcom/google/common/cache/m$r;->H()V

    .line 193
    throw v0
.end method

.method Z(J)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "now"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->tryLock()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    :try_start_0
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->l()V

    .line 10
    invoke-virtual {p0, p1, p2}, Lcom/google/common/cache/m$r;->q(J)V

    .line 13
    iget-object p1, p0, Lcom/google/common/cache/m$r;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 15
    const/4 p2, 0x0

    .line 16
    invoke-virtual {p1, p2}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 22
    return-void

    .line 23
    :catchall_0
    move-exception p1

    .line 24
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 27
    throw p1

    .line 28
    :cond_0
    return-void
.end method

.method a0()V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->isHeldByCurrentThread()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    iget-object v0, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 9
    invoke-virtual {v0}, Lcom/google/common/cache/m;->F()V

    .line 12
    :cond_0
    return-void
.end method

.method b()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 3
    iget-object v0, v0, Lcom/google/common/cache/m;->p:Lcom/google/common/base/w0;

    .line 5
    invoke-virtual {v0}, Lcom/google/common/base/w0;->a()J

    .line 8
    move-result-wide v0

    .line 9
    invoke-virtual {p0, v0, v1}, Lcom/google/common/cache/m$r;->Z(J)V

    .line 12
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->a0()V

    .line 15
    return-void
.end method

.method b0(Lcom/google/common/cache/t;Ljava/lang/Object;ILjava/lang/Object;JLcom/google/common/cache/CacheLoader;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "entry",
            "key",
            "hash",
            "oldValue",
            "now",
            "loader"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/common/cache/t<",
            "TK;TV;>;TK;ITV;J",
            "Lcom/google/common/cache/CacheLoader<",
            "-TK;TV;>;)TV;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 3
    invoke-virtual {v0}, Lcom/google/common/cache/m;->M()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-interface {p1}, Lcom/google/common/cache/t;->L()J

    .line 12
    move-result-wide v0

    .line 13
    sub-long/2addr p5, v0

    .line 14
    iget-object v0, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 16
    iget-wide v0, v0, Lcom/google/common/cache/m;->m:J

    .line 18
    cmp-long p5, p5, v0

    .line 20
    if-lez p5, :cond_0

    .line 22
    invoke-interface {p1}, Lcom/google/common/cache/t;->H()Lcom/google/common/cache/m$a0;

    .line 25
    move-result-object p1

    .line 26
    invoke-interface {p1}, Lcom/google/common/cache/m$a0;->a()Z

    .line 29
    move-result p1

    .line 30
    if-nez p1, :cond_0

    .line 32
    const/4 p1, 0x1

    .line 33
    invoke-virtual {p0, p2, p3, p7, p1}, Lcom/google/common/cache/m$r;->P(Ljava/lang/Object;ILcom/google/common/cache/CacheLoader;Z)Ljava/lang/Object;

    .line 36
    move-result-object p1

    .line 37
    if-eqz p1, :cond_0

    .line 39
    return-object p1

    .line 40
    :cond_0
    return-object p4
.end method

.method c()V
    .locals 11

    .prologue
    .line 1
    iget v0, p0, Lcom/google/common/cache/m$r;->b:I

    .line 3
    if-eqz v0, :cond_6

    .line 5
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->lock()V

    .line 8
    :try_start_0
    iget-object v0, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 10
    iget-object v0, v0, Lcom/google/common/cache/m;->p:Lcom/google/common/base/w0;

    .line 12
    invoke-virtual {v0}, Lcom/google/common/base/w0;->a()J

    .line 15
    move-result-wide v0

    .line 16
    invoke-virtual {p0, v0, v1}, Lcom/google/common/cache/m$r;->I(J)V

    .line 19
    iget-object v0, p0, Lcom/google/common/cache/m$r;->f:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    .line 21
    const/4 v1, 0x0

    .line 22
    move v2, v1

    .line 23
    :goto_0
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->length()I

    .line 26
    move-result v3

    .line 27
    if-ge v2, v3, :cond_4

    .line 29
    invoke-virtual {v0, v2}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->get(I)Ljava/lang/Object;

    .line 32
    move-result-object v3

    .line 33
    check-cast v3, Lcom/google/common/cache/t;

    .line 35
    :goto_1
    if-eqz v3, :cond_3

    .line 37
    invoke-interface {v3}, Lcom/google/common/cache/t;->H()Lcom/google/common/cache/m$a0;

    .line 40
    move-result-object v4

    .line 41
    invoke-interface {v4}, Lcom/google/common/cache/m$a0;->isActive()Z

    .line 44
    move-result v4

    .line 45
    if-eqz v4, :cond_2

    .line 47
    invoke-interface {v3}, Lcom/google/common/cache/t;->getKey()Ljava/lang/Object;

    .line 50
    move-result-object v6

    .line 51
    invoke-interface {v3}, Lcom/google/common/cache/t;->H()Lcom/google/common/cache/m$a0;

    .line 54
    move-result-object v4

    .line 55
    invoke-interface {v4}, Lcom/google/common/cache/m$a0;->get()Ljava/lang/Object;

    .line 58
    move-result-object v8

    .line 59
    if-eqz v6, :cond_1

    .line 61
    if-nez v8, :cond_0

    .line 63
    goto :goto_3

    .line 64
    :cond_0
    sget-object v4, Lcom/google/common/cache/u;->EXPLICIT:Lcom/google/common/cache/u;

    .line 66
    :goto_2
    move-object v10, v4

    .line 67
    goto :goto_4

    .line 68
    :catchall_0
    move-exception v0

    .line 69
    move-object v5, p0

    .line 70
    goto :goto_7

    .line 71
    :cond_1
    :goto_3
    sget-object v4, Lcom/google/common/cache/u;->COLLECTED:Lcom/google/common/cache/u;

    .line 73
    goto :goto_2

    .line 74
    :goto_4
    invoke-interface {v3}, Lcom/google/common/cache/t;->G()I

    .line 77
    move-result v7

    .line 78
    invoke-interface {v3}, Lcom/google/common/cache/t;->H()Lcom/google/common/cache/m$a0;

    .line 81
    move-result-object v4

    .line 82
    invoke-interface {v4}, Lcom/google/common/cache/m$a0;->b()I

    .line 85
    move-result v9
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 86
    move-object v5, p0

    .line 87
    :try_start_1
    invoke-virtual/range {v5 .. v10}, Lcom/google/common/cache/m$r;->n(Ljava/lang/Object;ILjava/lang/Object;ILcom/google/common/cache/u;)V

    .line 90
    goto :goto_5

    .line 91
    :catchall_1
    move-exception v0

    .line 92
    goto :goto_7

    .line 93
    :cond_2
    move-object v5, p0

    .line 94
    :goto_5
    invoke-interface {v3}, Lcom/google/common/cache/t;->F()Lcom/google/common/cache/t;

    .line 97
    move-result-object v3

    .line 98
    goto :goto_1

    .line 99
    :cond_3
    move-object v5, p0

    .line 100
    add-int/lit8 v2, v2, 0x1

    .line 102
    goto :goto_0

    .line 103
    :cond_4
    move-object v5, p0

    .line 104
    move v2, v1

    .line 105
    :goto_6
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->length()I

    .line 108
    move-result v3

    .line 109
    if-ge v2, v3, :cond_5

    .line 111
    const/4 v3, 0x0

    .line 112
    invoke-virtual {v0, v2, v3}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->set(ILjava/lang/Object;)V

    .line 115
    add-int/lit8 v2, v2, 0x1

    .line 117
    goto :goto_6

    .line 118
    :cond_5
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->e()V

    .line 121
    iget-object v0, v5, Lcom/google/common/cache/m$r;->l:Ljava/util/Queue;

    .line 123
    invoke-interface {v0}, Ljava/util/Collection;->clear()V

    .line 126
    iget-object v0, v5, Lcom/google/common/cache/m$r;->m:Ljava/util/Queue;

    .line 128
    invoke-interface {v0}, Ljava/util/Collection;->clear()V

    .line 131
    iget-object v0, v5, Lcom/google/common/cache/m$r;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 133
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 136
    iget v0, v5, Lcom/google/common/cache/m$r;->d:I

    .line 138
    add-int/lit8 v0, v0, 0x1

    .line 140
    iput v0, v5, Lcom/google/common/cache/m$r;->d:I

    .line 142
    iput v1, v5, Lcom/google/common/cache/m$r;->b:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 144
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 147
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->H()V

    .line 150
    return-void

    .line 151
    :goto_7
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 154
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->H()V

    .line 157
    throw v0

    .line 158
    :cond_6
    move-object v5, p0

    .line 159
    return-void
.end method

.method c0(Lcom/google/common/cache/t;Ljava/lang/Object;Ljava/lang/Object;J)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "entry",
            "key",
            "value",
            "now"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/common/cache/t<",
            "TK;TV;>;TK;TV;J)V"
        }
    .end annotation

    .annotation build Lz5/a;
        value = "this"
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Lcom/google/common/cache/t;->H()Lcom/google/common/cache/m$a0;

    .line 4
    move-result-object p2

    .line 5
    iget-object v0, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 7
    iget-object v0, v0, Lcom/google/common/cache/m;->j:Lcom/google/common/cache/b0;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    iget-object v0, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 14
    iget-object v0, v0, Lcom/google/common/cache/m;->h:Lcom/google/common/cache/m$t;

    .line 16
    const/4 v1, 0x1

    .line 17
    invoke-virtual {v0, p0, p1, p3, v1}, Lcom/google/common/cache/m$t;->c(Lcom/google/common/cache/m$r;Lcom/google/common/cache/t;Ljava/lang/Object;I)Lcom/google/common/cache/m$a0;

    .line 20
    move-result-object v0

    .line 21
    invoke-interface {p1, v0}, Lcom/google/common/cache/t;->K(Lcom/google/common/cache/m$a0;)V

    .line 24
    invoke-virtual {p0, p1, v1, p4, p5}, Lcom/google/common/cache/m$r;->O(Lcom/google/common/cache/t;IJ)V

    .line 27
    invoke-interface {p2, p3}, Lcom/google/common/cache/m$a0;->d(Ljava/lang/Object;)V

    .line 30
    return-void
.end method

.method d()V
    .locals 1

    .prologue
    .line 1
    :goto_0
    iget-object v0, p0, Lcom/google/common/cache/m$r;->h:Ljava/lang/ref/ReferenceQueue;

    .line 3
    invoke-virtual {v0}, Ljava/lang/ref/ReferenceQueue;->poll()Ljava/lang/ref/Reference;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    return-void
.end method

.method d0(Ljava/lang/Object;ILcom/google/common/cache/m$m;Ljava/lang/Object;)Z
    .locals 13
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "key",
            "hash",
            "oldValueReference",
            "newValue"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;I",
            "Lcom/google/common/cache/m$m<",
            "TK;TV;>;TV;)Z"
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->lock()V

    .line 4
    :try_start_0
    iget-object v0, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 6
    iget-object v0, v0, Lcom/google/common/cache/m;->p:Lcom/google/common/base/w0;

    .line 8
    invoke-virtual {v0}, Lcom/google/common/base/w0;->a()J

    .line 11
    move-result-wide v7

    .line 12
    invoke-virtual {p0, v7, v8}, Lcom/google/common/cache/m$r;->I(J)V

    .line 15
    iget v0, p0, Lcom/google/common/cache/m$r;->b:I

    .line 17
    const/4 v9, 0x1

    .line 18
    add-int/2addr v0, v9

    .line 19
    iget v4, p0, Lcom/google/common/cache/m$r;->e:I

    .line 21
    if-le v0, v4, :cond_0

    .line 23
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->p()V

    .line 26
    iget v0, p0, Lcom/google/common/cache/m$r;->b:I

    .line 28
    add-int/2addr v0, v9

    .line 29
    goto :goto_0

    .line 30
    :catchall_0
    move-exception v0

    .line 31
    goto/16 :goto_6

    .line 33
    :cond_0
    :goto_0
    iget-object v10, p0, Lcom/google/common/cache/m$r;->f:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    .line 35
    invoke-virtual {v10}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->length()I

    .line 38
    move-result v4

    .line 39
    sub-int/2addr v4, v9

    .line 40
    and-int v11, p2, v4

    .line 42
    invoke-virtual {v10, v11}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->get(I)Ljava/lang/Object;

    .line 45
    move-result-object v4

    .line 46
    check-cast v4, Lcom/google/common/cache/t;

    .line 48
    move-object v12, v4

    .line 49
    :goto_1
    if-eqz v12, :cond_6

    .line 51
    invoke-interface {v12}, Lcom/google/common/cache/t;->getKey()Ljava/lang/Object;

    .line 54
    move-result-object v5

    .line 55
    invoke-interface {v12}, Lcom/google/common/cache/t;->G()I

    .line 58
    move-result v6

    .line 59
    if-ne v6, p2, :cond_5

    .line 61
    if-eqz v5, :cond_5

    .line 63
    iget-object v6, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 65
    iget-object v6, v6, Lcom/google/common/cache/m;->e:Lcom/google/common/base/m;

    .line 67
    invoke-virtual {v6, p1, v5}, Lcom/google/common/base/m;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 70
    move-result v5

    .line 71
    if-eqz v5, :cond_5

    .line 73
    invoke-interface {v12}, Lcom/google/common/cache/t;->H()Lcom/google/common/cache/m$a0;

    .line 76
    move-result-object v4

    .line 77
    invoke-interface {v4}, Lcom/google/common/cache/m$a0;->get()Ljava/lang/Object;

    .line 80
    move-result-object v5

    .line 81
    move-object/from16 v6, p3

    .line 83
    if-eq v6, v4, :cond_2

    .line 85
    if-nez v5, :cond_1

    .line 87
    sget-object v10, Lcom/google/common/cache/m;->C:Lcom/google/common/cache/m$a0;

    .line 89
    if-eq v4, v10, :cond_1

    .line 91
    goto :goto_2

    .line 92
    :cond_1
    sget-object v6, Lcom/google/common/cache/u;->REPLACED:Lcom/google/common/cache/u;

    .line 94
    const/4 v5, 0x0

    .line 95
    move-object v1, p0

    .line 96
    move-object v2, p1

    .line 97
    move v3, p2

    .line 98
    move-object/from16 v4, p4

    .line 100
    invoke-virtual/range {v1 .. v6}, Lcom/google/common/cache/m$r;->n(Ljava/lang/Object;ILjava/lang/Object;ILcom/google/common/cache/u;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 103
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 106
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->H()V

    .line 109
    const/4 v0, 0x0

    .line 110
    return v0

    .line 111
    :cond_2
    :goto_2
    :try_start_1
    iget v2, p0, Lcom/google/common/cache/m$r;->d:I

    .line 113
    add-int/2addr v2, v9

    .line 114
    iput v2, p0, Lcom/google/common/cache/m$r;->d:I

    .line 116
    invoke-virtual {v6}, Lcom/google/common/cache/m$m;->isActive()Z

    .line 119
    move-result v2

    .line 120
    if-eqz v2, :cond_4

    .line 122
    if-nez v5, :cond_3

    .line 124
    sget-object v2, Lcom/google/common/cache/u;->COLLECTED:Lcom/google/common/cache/u;

    .line 126
    :goto_3
    move-object v4, v5

    .line 127
    goto :goto_4

    .line 128
    :cond_3
    sget-object v2, Lcom/google/common/cache/u;->REPLACED:Lcom/google/common/cache/u;

    .line 130
    goto :goto_3

    .line 131
    :goto_4
    invoke-virtual {v6}, Lcom/google/common/cache/m$m;->b()I

    .line 134
    move-result v5

    .line 135
    move-object v1, p0

    .line 136
    move v3, p2

    .line 137
    move-object v6, v2

    .line 138
    move-object v2, p1

    .line 139
    invoke-virtual/range {v1 .. v6}, Lcom/google/common/cache/m$r;->n(Ljava/lang/Object;ILjava/lang/Object;ILcom/google/common/cache/u;)V

    .line 142
    add-int/lit8 v0, v0, -0x1

    .line 144
    :cond_4
    move-object v1, p0

    .line 145
    move-object v3, p1

    .line 146
    move-object/from16 v4, p4

    .line 148
    move-wide v5, v7

    .line 149
    move-object v2, v12

    .line 150
    invoke-virtual/range {v1 .. v6}, Lcom/google/common/cache/m$r;->c0(Lcom/google/common/cache/t;Ljava/lang/Object;Ljava/lang/Object;J)V

    .line 153
    iput v0, p0, Lcom/google/common/cache/m$r;->b:I

    .line 155
    invoke-virtual {p0, v2}, Lcom/google/common/cache/m$r;->o(Lcom/google/common/cache/t;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 158
    :goto_5
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 161
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->H()V

    .line 164
    return v9

    .line 165
    :cond_5
    move-object/from16 v6, p3

    .line 167
    move-object v2, v12

    .line 168
    :try_start_2
    invoke-interface {v2}, Lcom/google/common/cache/t;->F()Lcom/google/common/cache/t;

    .line 171
    move-result-object v12

    .line 172
    goto :goto_1

    .line 173
    :cond_6
    iget v2, p0, Lcom/google/common/cache/m$r;->d:I

    .line 175
    add-int/2addr v2, v9

    .line 176
    iput v2, p0, Lcom/google/common/cache/m$r;->d:I

    .line 178
    invoke-virtual {p0, p1, p2, v4}, Lcom/google/common/cache/m$r;->E(Ljava/lang/Object;ILcom/google/common/cache/t;)Lcom/google/common/cache/t;

    .line 181
    move-result-object v2

    .line 182
    move-object v1, p0

    .line 183
    move-object v3, p1

    .line 184
    move-object/from16 v4, p4

    .line 186
    move-wide v5, v7

    .line 187
    invoke-virtual/range {v1 .. v6}, Lcom/google/common/cache/m$r;->c0(Lcom/google/common/cache/t;Ljava/lang/Object;Ljava/lang/Object;J)V

    .line 190
    invoke-virtual {v10, v11, v2}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->set(ILjava/lang/Object;)V

    .line 193
    iput v0, p0, Lcom/google/common/cache/m$r;->b:I

    .line 195
    invoke-virtual {p0, v2}, Lcom/google/common/cache/m$r;->o(Lcom/google/common/cache/t;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 198
    goto :goto_5

    .line 199
    :goto_6
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 202
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->H()V

    .line 205
    throw v0
.end method

.method e()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 3
    invoke-virtual {v0}, Lcom/google/common/cache/m;->U()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->d()V

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 14
    invoke-virtual {v0}, Lcom/google/common/cache/m;->V()Z

    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 20
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->f()V

    .line 23
    :cond_1
    return-void
.end method

.method e0()V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->tryLock()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    :try_start_0
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->l()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception v0

    .line 15
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 18
    throw v0

    .line 19
    :cond_0
    return-void
.end method

.method f()V
    .locals 1

    .prologue
    .line 1
    :goto_0
    iget-object v0, p0, Lcom/google/common/cache/m$r;->i:Ljava/lang/ref/ReferenceQueue;

    .line 3
    invoke-virtual {v0}, Ljava/lang/ref/ReferenceQueue;->poll()Ljava/lang/ref/Reference;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    return-void
.end method

.method f0(J)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "now"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->tryLock()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    :try_start_0
    invoke-virtual {p0, p1, p2}, Lcom/google/common/cache/m$r;->q(J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    invoke-virtual {p0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 18
    throw p1

    .line 19
    :cond_0
    return-void
.end method

.method g(Ljava/lang/Object;I)Z
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "key",
            "hash"
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    iget v0, p0, Lcom/google/common/cache/m$r;->b:I

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_2

    .line 6
    iget-object v0, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 8
    iget-object v0, v0, Lcom/google/common/cache/m;->p:Lcom/google/common/base/w0;

    .line 10
    invoke-virtual {v0}, Lcom/google/common/base/w0;->a()J

    .line 13
    move-result-wide v2

    .line 14
    invoke-virtual {p0, p1, p2, v2, v3}, Lcom/google/common/cache/m$r;->w(Ljava/lang/Object;IJ)Lcom/google/common/cache/t;

    .line 17
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    if-nez p1, :cond_0

    .line 20
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->G()V

    .line 23
    return v1

    .line 24
    :cond_0
    :try_start_1
    invoke-interface {p1}, Lcom/google/common/cache/t;->H()Lcom/google/common/cache/m$a0;

    .line 27
    move-result-object p1

    .line 28
    invoke-interface {p1}, Lcom/google/common/cache/m$a0;->get()Ljava/lang/Object;

    .line 31
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 32
    if-eqz p1, :cond_1

    .line 34
    const/4 v1, 0x1

    .line 35
    :cond_1
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->G()V

    .line 38
    return v1

    .line 39
    :catchall_0
    move-exception p1

    .line 40
    goto :goto_0

    .line 41
    :cond_2
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->G()V

    .line 44
    return v1

    .line 45
    :goto_0
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->G()V

    .line 48
    throw p1
.end method

.method g0(Lcom/google/common/cache/t;Ljava/lang/Object;Lcom/google/common/cache/m$a0;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "e",
            "key",
            "valueReference"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/common/cache/t<",
            "TK;TV;>;TK;",
            "Lcom/google/common/cache/m$a0<",
            "TK;TV;>;)TV;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/util/concurrent/ExecutionException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "CacheLoader returned null for key "

    .line 3
    invoke-interface {p3}, Lcom/google/common/cache/m$a0;->a()Z

    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_1

    .line 9
    invoke-static {p1}, Ljava/lang/Thread;->holdsLock(Ljava/lang/Object;)Z

    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x1

    .line 14
    xor-int/2addr v1, v2

    .line 15
    const-string v3, "Recursive load of: %s"

    .line 17
    invoke-static {v1, v3, p2}, Lcom/google/common/base/j0;->x0(ZLjava/lang/String;Ljava/lang/Object;)V

    .line 20
    :try_start_0
    invoke-interface {p3}, Lcom/google/common/cache/m$a0;->e()Ljava/lang/Object;

    .line 23
    move-result-object p3

    .line 24
    if-eqz p3, :cond_0

    .line 26
    iget-object p2, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 28
    iget-object p2, p2, Lcom/google/common/cache/m;->p:Lcom/google/common/base/w0;

    .line 30
    invoke-virtual {p2}, Lcom/google/common/base/w0;->a()J

    .line 33
    move-result-wide v0

    .line 34
    invoke-virtual {p0, p1, v0, v1}, Lcom/google/common/cache/m$r;->N(Lcom/google/common/cache/t;J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    iget-object p1, p0, Lcom/google/common/cache/m$r;->n:Lcom/google/common/cache/a$b;

    .line 39
    invoke-interface {p1, v2}, Lcom/google/common/cache/a$b;->d(I)V

    .line 42
    return-object p3

    .line 43
    :catchall_0
    move-exception p1

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    :try_start_1
    new-instance p1, Lcom/google/common/cache/CacheLoader$InvalidCacheLoadException;

    .line 47
    new-instance p3, Ljava/lang/StringBuilder;

    .line 49
    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 52
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 55
    const-string p2, "."

    .line 57
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 63
    move-result-object p2

    .line 64
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 67
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 68
    :goto_0
    iget-object p2, p0, Lcom/google/common/cache/m$r;->n:Lcom/google/common/cache/a$b;

    .line 70
    invoke-interface {p2, v2}, Lcom/google/common/cache/a$b;->d(I)V

    .line 73
    throw p1

    .line 74
    :cond_1
    new-instance p1, Ljava/lang/AssertionError;

    .line 76
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 79
    throw p1
.end method

.method h(Ljava/lang/Object;)Z
    .locals 9
    .annotation build Lcom/google/common/annotations/e;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "value"
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    iget v0, p0, Lcom/google/common/cache/m$r;->b:I

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_3

    .line 6
    iget-object v0, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 8
    iget-object v0, v0, Lcom/google/common/cache/m;->p:Lcom/google/common/base/w0;

    .line 10
    invoke-virtual {v0}, Lcom/google/common/base/w0;->a()J

    .line 13
    move-result-wide v2

    .line 14
    iget-object v0, p0, Lcom/google/common/cache/m$r;->f:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    .line 16
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->length()I

    .line 19
    move-result v4

    .line 20
    move v5, v1

    .line 21
    :goto_0
    if-ge v5, v4, :cond_3

    .line 23
    invoke-virtual {v0, v5}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->get(I)Ljava/lang/Object;

    .line 26
    move-result-object v6

    .line 27
    check-cast v6, Lcom/google/common/cache/t;

    .line 29
    :goto_1
    if-eqz v6, :cond_2

    .line 31
    invoke-virtual {p0, v6, v2, v3}, Lcom/google/common/cache/m$r;->x(Lcom/google/common/cache/t;J)Ljava/lang/Object;

    .line 34
    move-result-object v7

    .line 35
    if-nez v7, :cond_0

    .line 37
    goto :goto_2

    .line 38
    :cond_0
    iget-object v8, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 40
    iget-object v8, v8, Lcom/google/common/cache/m;->f:Lcom/google/common/base/m;

    .line 42
    invoke-virtual {v8, p1, v7}, Lcom/google/common/base/m;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 45
    move-result v7
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    if-eqz v7, :cond_1

    .line 48
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->G()V

    .line 51
    const/4 p1, 0x1

    .line 52
    return p1

    .line 53
    :cond_1
    :goto_2
    :try_start_1
    invoke-interface {v6}, Lcom/google/common/cache/t;->F()Lcom/google/common/cache/t;

    .line 56
    move-result-object v6
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 57
    goto :goto_1

    .line 58
    :catchall_0
    move-exception p1

    .line 59
    goto :goto_3

    .line 60
    :cond_2
    add-int/lit8 v5, v5, 0x1

    .line 62
    goto :goto_0

    .line 63
    :cond_3
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->G()V

    .line 66
    return v1

    .line 67
    :goto_3
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->G()V

    .line 70
    throw p1
.end method

.method i(Lcom/google/common/cache/t;Lcom/google/common/cache/t;)Lcom/google/common/cache/t;
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "original",
            "newNext"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/common/cache/t<",
            "TK;TV;>;",
            "Lcom/google/common/cache/t<",
            "TK;TV;>;)",
            "Lcom/google/common/cache/t<",
            "TK;TV;>;"
        }
    .end annotation

    .annotation runtime Ltb/a;
    .end annotation

    .annotation build Lz5/a;
        value = "this"
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Lcom/google/common/cache/t;->getKey()Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-interface {p1}, Lcom/google/common/cache/t;->H()Lcom/google/common/cache/m$a0;

    .line 11
    move-result-object v1

    .line 12
    invoke-interface {v1}, Lcom/google/common/cache/m$a0;->get()Ljava/lang/Object;

    .line 15
    move-result-object v2

    .line 16
    if-nez v2, :cond_1

    .line 18
    invoke-interface {v1}, Lcom/google/common/cache/m$a0;->isActive()Z

    .line 21
    move-result v3

    .line 22
    if-eqz v3, :cond_1

    .line 24
    :goto_0
    const/4 p1, 0x0

    .line 25
    return-object p1

    .line 26
    :cond_1
    iget-object v3, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 28
    iget-object v3, v3, Lcom/google/common/cache/m;->q:Lcom/google/common/cache/m$f;

    .line 30
    invoke-virtual {v3, p0, p1, p2, v0}, Lcom/google/common/cache/m$f;->c(Lcom/google/common/cache/m$r;Lcom/google/common/cache/t;Lcom/google/common/cache/t;Ljava/lang/Object;)Lcom/google/common/cache/t;

    .line 33
    move-result-object p1

    .line 34
    iget-object p2, p0, Lcom/google/common/cache/m$r;->i:Ljava/lang/ref/ReferenceQueue;

    .line 36
    invoke-interface {v1, p2, v2, p1}, Lcom/google/common/cache/m$a0;->f(Ljava/lang/ref/ReferenceQueue;Ljava/lang/Object;Lcom/google/common/cache/t;)Lcom/google/common/cache/m$a0;

    .line 39
    move-result-object p2

    .line 40
    invoke-interface {p1, p2}, Lcom/google/common/cache/t;->K(Lcom/google/common/cache/m$a0;)V

    .line 43
    return-object p1
.end method

.method j()V
    .locals 3
    .annotation build Lz5/a;
        value = "this"
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :cond_0
    iget-object v1, p0, Lcom/google/common/cache/m$r;->h:Ljava/lang/ref/ReferenceQueue;

    .line 4
    invoke-virtual {v1}, Ljava/lang/ref/ReferenceQueue;->poll()Ljava/lang/ref/Reference;

    .line 7
    move-result-object v1

    .line 8
    if-eqz v1, :cond_1

    .line 10
    check-cast v1, Lcom/google/common/cache/t;

    .line 12
    iget-object v2, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 14
    invoke-virtual {v2, v1}, Lcom/google/common/cache/m;->G(Lcom/google/common/cache/t;)V

    .line 17
    add-int/lit8 v0, v0, 0x1

    .line 19
    const/16 v1, 0x10

    .line 21
    if-ne v0, v1, :cond_0

    .line 23
    :cond_1
    return-void
.end method

.method k()V
    .locals 2
    .annotation build Lz5/a;
        value = "this"
    .end annotation

    .prologue
    .line 1
    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/google/common/cache/m$r;->j:Ljava/util/Queue;

    .line 3
    invoke-interface {v0}, Ljava/util/Queue;->poll()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/google/common/cache/t;

    .line 9
    if-eqz v0, :cond_1

    .line 11
    iget-object v1, p0, Lcom/google/common/cache/m$r;->m:Ljava/util/Queue;

    .line 13
    invoke-interface {v1, v0}, Ljava/util/Collection;->contains(Ljava/lang/Object;)Z

    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 19
    iget-object v1, p0, Lcom/google/common/cache/m$r;->m:Ljava/util/Queue;

    .line 21
    invoke-interface {v1, v0}, Ljava/util/Queue;->add(Ljava/lang/Object;)Z

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    return-void
.end method

.method l()V
    .locals 1
    .annotation build Lz5/a;
        value = "this"
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 3
    invoke-virtual {v0}, Lcom/google/common/cache/m;->U()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->j()V

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 14
    invoke-virtual {v0}, Lcom/google/common/cache/m;->V()Z

    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 20
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->m()V

    .line 23
    :cond_1
    return-void
.end method

.method m()V
    .locals 3
    .annotation build Lz5/a;
        value = "this"
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :cond_0
    iget-object v1, p0, Lcom/google/common/cache/m$r;->i:Ljava/lang/ref/ReferenceQueue;

    .line 4
    invoke-virtual {v1}, Ljava/lang/ref/ReferenceQueue;->poll()Ljava/lang/ref/Reference;

    .line 7
    move-result-object v1

    .line 8
    if-eqz v1, :cond_1

    .line 10
    check-cast v1, Lcom/google/common/cache/m$a0;

    .line 12
    iget-object v2, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 14
    invoke-virtual {v2, v1}, Lcom/google/common/cache/m;->H(Lcom/google/common/cache/m$a0;)V

    .line 17
    add-int/lit8 v0, v0, 0x1

    .line 19
    const/16 v1, 0x10

    .line 21
    if-ne v0, v1, :cond_0

    .line 23
    :cond_1
    return-void
.end method

.method n(Ljava/lang/Object;ILjava/lang/Object;ILcom/google/common/cache/u;)V
    .locals 4
    .param p1    # Ljava/lang/Object;
        .annotation runtime Ltb/a;
        .end annotation
    .end param
    .param p3    # Ljava/lang/Object;
        .annotation runtime Ltb/a;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "key",
            "hash",
            "value",
            "weight",
            "cause"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;ITV;I",
            "Lcom/google/common/cache/u;",
            ")V"
        }
    .end annotation

    .annotation build Lz5/a;
        value = "this"
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/google/common/cache/m$r;->c:J

    .line 3
    int-to-long v2, p4

    .line 4
    sub-long/2addr v0, v2

    .line 5
    iput-wide v0, p0, Lcom/google/common/cache/m$r;->c:J

    .line 7
    invoke-virtual {p5}, Lcom/google/common/cache/u;->b()Z

    .line 10
    move-result p2

    .line 11
    if-eqz p2, :cond_0

    .line 13
    iget-object p2, p0, Lcom/google/common/cache/m$r;->n:Lcom/google/common/cache/a$b;

    .line 15
    invoke-interface {p2}, Lcom/google/common/cache/a$b;->b()V

    .line 18
    :cond_0
    iget-object p2, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 20
    iget-object p2, p2, Lcom/google/common/cache/m;->n:Ljava/util/Queue;

    .line 22
    sget-object p4, Lcom/google/common/cache/m;->D:Ljava/util/Queue;

    .line 24
    if-eq p2, p4, :cond_1

    .line 26
    invoke-static {p1, p3, p5}, Lcom/google/common/cache/z;->a(Ljava/lang/Object;Ljava/lang/Object;Lcom/google/common/cache/u;)Lcom/google/common/cache/z;

    .line 29
    move-result-object p1

    .line 30
    iget-object p2, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 32
    iget-object p2, p2, Lcom/google/common/cache/m;->n:Ljava/util/Queue;

    .line 34
    invoke-interface {p2, p1}, Ljava/util/Queue;->offer(Ljava/lang/Object;)Z

    .line 37
    :cond_1
    return-void
.end method

.method o(Lcom/google/common/cache/t;)V
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "newest"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/common/cache/t<",
            "TK;TV;>;)V"
        }
    .end annotation

    .annotation build Lz5/a;
        value = "this"
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 3
    invoke-virtual {v0}, Lcom/google/common/cache/m;->i()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    goto :goto_1

    .line 10
    :cond_0
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->k()V

    .line 13
    invoke-interface {p1}, Lcom/google/common/cache/t;->H()Lcom/google/common/cache/m$a0;

    .line 16
    move-result-object v0

    .line 17
    invoke-interface {v0}, Lcom/google/common/cache/m$a0;->b()I

    .line 20
    move-result v0

    .line 21
    int-to-long v0, v0

    .line 22
    iget-wide v2, p0, Lcom/google/common/cache/m$r;->g:J

    .line 24
    cmp-long v0, v0, v2

    .line 26
    if-lez v0, :cond_2

    .line 28
    invoke-interface {p1}, Lcom/google/common/cache/t;->G()I

    .line 31
    move-result v0

    .line 32
    sget-object v1, Lcom/google/common/cache/u;->SIZE:Lcom/google/common/cache/u;

    .line 34
    invoke-virtual {p0, p1, v0, v1}, Lcom/google/common/cache/m$r;->T(Lcom/google/common/cache/t;ILcom/google/common/cache/u;)Z

    .line 37
    move-result p1

    .line 38
    if-eqz p1, :cond_1

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    new-instance p1, Ljava/lang/AssertionError;

    .line 43
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 46
    throw p1

    .line 47
    :cond_2
    :goto_0
    iget-wide v0, p0, Lcom/google/common/cache/m$r;->c:J

    .line 49
    iget-wide v2, p0, Lcom/google/common/cache/m$r;->g:J

    .line 51
    cmp-long p1, v0, v2

    .line 53
    if-lez p1, :cond_4

    .line 55
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->y()Lcom/google/common/cache/t;

    .line 58
    move-result-object p1

    .line 59
    invoke-interface {p1}, Lcom/google/common/cache/t;->G()I

    .line 62
    move-result v0

    .line 63
    sget-object v1, Lcom/google/common/cache/u;->SIZE:Lcom/google/common/cache/u;

    .line 65
    invoke-virtual {p0, p1, v0, v1}, Lcom/google/common/cache/m$r;->T(Lcom/google/common/cache/t;ILcom/google/common/cache/u;)Z

    .line 68
    move-result p1

    .line 69
    if-eqz p1, :cond_3

    .line 71
    goto :goto_0

    .line 72
    :cond_3
    new-instance p1, Ljava/lang/AssertionError;

    .line 74
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 77
    throw p1

    .line 78
    :cond_4
    :goto_1
    return-void
.end method

.method p()V
    .locals 11
    .annotation build Lz5/a;
        value = "this"
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/cache/m$r;->f:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->length()I

    .line 6
    move-result v1

    .line 7
    const/high16 v2, 0x40000000    # 2.0f

    .line 9
    if-lt v1, v2, :cond_0

    .line 11
    return-void

    .line 12
    :cond_0
    iget v2, p0, Lcom/google/common/cache/m$r;->b:I

    .line 14
    shl-int/lit8 v3, v1, 0x1

    .line 16
    invoke-virtual {p0, v3}, Lcom/google/common/cache/m$r;->F(I)Ljava/util/concurrent/atomic/AtomicReferenceArray;

    .line 19
    move-result-object v3

    .line 20
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->length()I

    .line 23
    move-result v4

    .line 24
    mul-int/lit8 v4, v4, 0x3

    .line 26
    div-int/lit8 v4, v4, 0x4

    .line 28
    iput v4, p0, Lcom/google/common/cache/m$r;->e:I

    .line 30
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->length()I

    .line 33
    move-result v4

    .line 34
    add-int/lit8 v4, v4, -0x1

    .line 36
    const/4 v5, 0x0

    .line 37
    :goto_0
    if-ge v5, v1, :cond_6

    .line 39
    invoke-virtual {v0, v5}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->get(I)Ljava/lang/Object;

    .line 42
    move-result-object v6

    .line 43
    check-cast v6, Lcom/google/common/cache/t;

    .line 45
    if-eqz v6, :cond_5

    .line 47
    invoke-interface {v6}, Lcom/google/common/cache/t;->F()Lcom/google/common/cache/t;

    .line 50
    move-result-object v7

    .line 51
    invoke-interface {v6}, Lcom/google/common/cache/t;->G()I

    .line 54
    move-result v8

    .line 55
    and-int/2addr v8, v4

    .line 56
    if-nez v7, :cond_1

    .line 58
    invoke-virtual {v3, v8, v6}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->set(ILjava/lang/Object;)V

    .line 61
    goto :goto_4

    .line 62
    :cond_1
    move-object v9, v6

    .line 63
    :goto_1
    if-eqz v7, :cond_3

    .line 65
    invoke-interface {v7}, Lcom/google/common/cache/t;->G()I

    .line 68
    move-result v10

    .line 69
    and-int/2addr v10, v4

    .line 70
    if-eq v10, v8, :cond_2

    .line 72
    move-object v9, v7

    .line 73
    move v8, v10

    .line 74
    :cond_2
    invoke-interface {v7}, Lcom/google/common/cache/t;->F()Lcom/google/common/cache/t;

    .line 77
    move-result-object v7

    .line 78
    goto :goto_1

    .line 79
    :cond_3
    invoke-virtual {v3, v8, v9}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->set(ILjava/lang/Object;)V

    .line 82
    :goto_2
    if-eq v6, v9, :cond_5

    .line 84
    invoke-interface {v6}, Lcom/google/common/cache/t;->G()I

    .line 87
    move-result v7

    .line 88
    and-int/2addr v7, v4

    .line 89
    invoke-virtual {v3, v7}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->get(I)Ljava/lang/Object;

    .line 92
    move-result-object v8

    .line 93
    check-cast v8, Lcom/google/common/cache/t;

    .line 95
    invoke-virtual {p0, v6, v8}, Lcom/google/common/cache/m$r;->i(Lcom/google/common/cache/t;Lcom/google/common/cache/t;)Lcom/google/common/cache/t;

    .line 98
    move-result-object v8

    .line 99
    if-eqz v8, :cond_4

    .line 101
    invoke-virtual {v3, v7, v8}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->set(ILjava/lang/Object;)V

    .line 104
    goto :goto_3

    .line 105
    :cond_4
    invoke-virtual {p0, v6}, Lcom/google/common/cache/m$r;->S(Lcom/google/common/cache/t;)V

    .line 108
    add-int/lit8 v2, v2, -0x1

    .line 110
    :goto_3
    invoke-interface {v6}, Lcom/google/common/cache/t;->F()Lcom/google/common/cache/t;

    .line 113
    move-result-object v6

    .line 114
    goto :goto_2

    .line 115
    :cond_5
    :goto_4
    add-int/lit8 v5, v5, 0x1

    .line 117
    goto :goto_0

    .line 118
    :cond_6
    iput-object v3, p0, Lcom/google/common/cache/m$r;->f:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    .line 120
    iput v2, p0, Lcom/google/common/cache/m$r;->b:I

    .line 122
    return-void
.end method

.method q(J)V
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "now"
        }
    .end annotation

    .annotation build Lz5/a;
        value = "this"
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->k()V

    .line 4
    :goto_0
    iget-object v0, p0, Lcom/google/common/cache/m$r;->l:Ljava/util/Queue;

    .line 6
    invoke-interface {v0}, Ljava/util/Queue;->peek()Ljava/lang/Object;

    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lcom/google/common/cache/t;

    .line 12
    if-eqz v0, :cond_1

    .line 14
    iget-object v1, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 16
    invoke-virtual {v1, v0, p1, p2}, Lcom/google/common/cache/m;->v(Lcom/google/common/cache/t;J)Z

    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_1

    .line 22
    invoke-interface {v0}, Lcom/google/common/cache/t;->G()I

    .line 25
    move-result v1

    .line 26
    sget-object v2, Lcom/google/common/cache/u;->EXPIRED:Lcom/google/common/cache/u;

    .line 28
    invoke-virtual {p0, v0, v1, v2}, Lcom/google/common/cache/m$r;->T(Lcom/google/common/cache/t;ILcom/google/common/cache/u;)Z

    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_0

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    new-instance p1, Ljava/lang/AssertionError;

    .line 37
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 40
    throw p1

    .line 41
    :cond_1
    :goto_1
    iget-object v0, p0, Lcom/google/common/cache/m$r;->m:Ljava/util/Queue;

    .line 43
    invoke-interface {v0}, Ljava/util/Queue;->peek()Ljava/lang/Object;

    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Lcom/google/common/cache/t;

    .line 49
    if-eqz v0, :cond_3

    .line 51
    iget-object v1, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 53
    invoke-virtual {v1, v0, p1, p2}, Lcom/google/common/cache/m;->v(Lcom/google/common/cache/t;J)Z

    .line 56
    move-result v1

    .line 57
    if-eqz v1, :cond_3

    .line 59
    invoke-interface {v0}, Lcom/google/common/cache/t;->G()I

    .line 62
    move-result v1

    .line 63
    sget-object v2, Lcom/google/common/cache/u;->EXPIRED:Lcom/google/common/cache/u;

    .line 65
    invoke-virtual {p0, v0, v1, v2}, Lcom/google/common/cache/m$r;->T(Lcom/google/common/cache/t;ILcom/google/common/cache/u;)Z

    .line 68
    move-result v0

    .line 69
    if-eqz v0, :cond_2

    .line 71
    goto :goto_1

    .line 72
    :cond_2
    new-instance p1, Ljava/lang/AssertionError;

    .line 74
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 77
    throw p1

    .line 78
    :cond_3
    return-void
.end method

.method r(Ljava/lang/Object;I)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "key",
            "hash"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "I)TV;"
        }
    .end annotation

    .annotation runtime Ltb/a;
    .end annotation

    .prologue
    .line 1
    :try_start_0
    iget v0, p0, Lcom/google/common/cache/m$r;->b:I

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_2

    .line 6
    iget-object v0, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 8
    iget-object v0, v0, Lcom/google/common/cache/m;->p:Lcom/google/common/base/w0;

    .line 10
    invoke-virtual {v0}, Lcom/google/common/base/w0;->a()J

    .line 13
    move-result-wide v7

    .line 14
    invoke-virtual {p0, p1, p2, v7, v8}, Lcom/google/common/cache/m$r;->w(Ljava/lang/Object;IJ)Lcom/google/common/cache/t;

    .line 17
    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    if-nez v3, :cond_0

    .line 20
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->G()V

    .line 23
    return-object v1

    .line 24
    :cond_0
    :try_start_1
    invoke-interface {v3}, Lcom/google/common/cache/t;->H()Lcom/google/common/cache/m$a0;

    .line 27
    move-result-object p1

    .line 28
    invoke-interface {p1}, Lcom/google/common/cache/m$a0;->get()Ljava/lang/Object;

    .line 31
    move-result-object v6

    .line 32
    if-eqz v6, :cond_1

    .line 34
    invoke-virtual {p0, v3, v7, v8}, Lcom/google/common/cache/m$r;->N(Lcom/google/common/cache/t;J)V

    .line 37
    invoke-interface {v3}, Lcom/google/common/cache/t;->getKey()Ljava/lang/Object;

    .line 40
    move-result-object v4

    .line 41
    iget-object p1, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 43
    iget-object v9, p1, Lcom/google/common/cache/m;->s:Lcom/google/common/cache/CacheLoader;

    .line 45
    move-object v2, p0

    .line 46
    move v5, p2

    .line 47
    invoke-virtual/range {v2 .. v9}, Lcom/google/common/cache/m$r;->b0(Lcom/google/common/cache/t;Ljava/lang/Object;ILjava/lang/Object;JLcom/google/common/cache/CacheLoader;)Ljava/lang/Object;

    .line 50
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 51
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->G()V

    .line 54
    return-object p1

    .line 55
    :catchall_0
    move-exception v0

    .line 56
    move-object p1, v0

    .line 57
    goto :goto_0

    .line 58
    :cond_1
    :try_start_2
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->e0()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 61
    :cond_2
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->G()V

    .line 64
    return-object v1

    .line 65
    :goto_0
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->G()V

    .line 68
    throw p1
.end method

.method s(Ljava/lang/Object;ILcom/google/common/cache/CacheLoader;)Ljava/lang/Object;
    .locals 9
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "key",
            "hash",
            "loader"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;I",
            "Lcom/google/common/cache/CacheLoader<",
            "-TK;TV;>;)TV;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/util/concurrent/ExecutionException;
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    :try_start_0
    iget v0, p0, Lcom/google/common/cache/m$r;->b:I

    .line 9
    if-eqz v0, :cond_1

    .line 11
    invoke-virtual {p0, p1, p2}, Lcom/google/common/cache/m$r;->u(Ljava/lang/Object;I)Lcom/google/common/cache/t;

    .line 14
    move-result-object v2

    .line 15
    if-eqz v2, :cond_1

    .line 17
    iget-object v0, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 19
    iget-object v0, v0, Lcom/google/common/cache/m;->p:Lcom/google/common/base/w0;

    .line 21
    invoke-virtual {v0}, Lcom/google/common/base/w0;->a()J

    .line 24
    move-result-wide v6

    .line 25
    invoke-virtual {p0, v2, v6, v7}, Lcom/google/common/cache/m$r;->x(Lcom/google/common/cache/t;J)Ljava/lang/Object;

    .line 28
    move-result-object v5

    .line 29
    if-eqz v5, :cond_0

    .line 31
    invoke-virtual {p0, v2, v6, v7}, Lcom/google/common/cache/m$r;->N(Lcom/google/common/cache/t;J)V

    .line 34
    iget-object v0, p0, Lcom/google/common/cache/m$r;->n:Lcom/google/common/cache/a$b;

    .line 36
    const/4 v1, 0x1

    .line 37
    invoke-interface {v0, v1}, Lcom/google/common/cache/a$b;->a(I)V
    :try_end_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 40
    move-object v1, p0

    .line 41
    move-object v3, p1

    .line 42
    move v4, p2

    .line 43
    move-object v8, p3

    .line 44
    :try_start_1
    invoke-virtual/range {v1 .. v8}, Lcom/google/common/cache/m$r;->b0(Lcom/google/common/cache/t;Ljava/lang/Object;ILjava/lang/Object;JLcom/google/common/cache/CacheLoader;)Ljava/lang/Object;

    .line 47
    move-result-object p1
    :try_end_1
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 48
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->G()V

    .line 51
    return-object p1

    .line 52
    :catchall_0
    move-exception v0

    .line 53
    :goto_0
    move-object p1, v0

    .line 54
    goto :goto_3

    .line 55
    :catch_0
    move-exception v0

    .line 56
    :goto_1
    move-object p1, v0

    .line 57
    goto :goto_2

    .line 58
    :catchall_1
    move-exception v0

    .line 59
    move-object v1, p0

    .line 60
    goto :goto_0

    .line 61
    :catch_1
    move-exception v0

    .line 62
    move-object v1, p0

    .line 63
    goto :goto_1

    .line 64
    :cond_0
    move-object v1, p0

    .line 65
    move-object v3, p1

    .line 66
    move v4, p2

    .line 67
    move-object v8, p3

    .line 68
    :try_start_2
    invoke-interface {v2}, Lcom/google/common/cache/t;->H()Lcom/google/common/cache/m$a0;

    .line 71
    move-result-object p1

    .line 72
    invoke-interface {p1}, Lcom/google/common/cache/m$a0;->a()Z

    .line 75
    move-result p2

    .line 76
    if-eqz p2, :cond_2

    .line 78
    invoke-virtual {p0, v2, v3, p1}, Lcom/google/common/cache/m$r;->g0(Lcom/google/common/cache/t;Ljava/lang/Object;Lcom/google/common/cache/m$a0;)Ljava/lang/Object;

    .line 81
    move-result-object p1
    :try_end_2
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 82
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->G()V

    .line 85
    return-object p1

    .line 86
    :cond_1
    move-object v1, p0

    .line 87
    move-object v3, p1

    .line 88
    move v4, p2

    .line 89
    move-object v8, p3

    .line 90
    :cond_2
    :try_start_3
    invoke-virtual {p0, v3, v4, v8}, Lcom/google/common/cache/m$r;->D(Ljava/lang/Object;ILcom/google/common/cache/CacheLoader;)Ljava/lang/Object;

    .line 93
    move-result-object p1
    :try_end_3
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 94
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->G()V

    .line 97
    return-object p1

    .line 98
    :goto_2
    :try_start_4
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 101
    move-result-object p2

    .line 102
    instance-of p3, p2, Ljava/lang/Error;

    .line 104
    if-nez p3, :cond_4

    .line 106
    instance-of p3, p2, Ljava/lang/RuntimeException;

    .line 108
    if-eqz p3, :cond_3

    .line 110
    new-instance p1, Lcom/google/common/util/concurrent/UncheckedExecutionException;

    .line 112
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 115
    throw p1

    .line 116
    :cond_3
    throw p1

    .line 117
    :cond_4
    new-instance p1, Lcom/google/common/util/concurrent/p0;

    .line 119
    check-cast p2, Ljava/lang/Error;

    .line 121
    invoke-direct {p1, p2}, Ljava/lang/Error;-><init>(Ljava/lang/Throwable;)V

    .line 124
    throw p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 125
    :goto_3
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->G()V

    .line 128
    throw p1
.end method

.method t(Ljava/lang/Object;ILcom/google/common/cache/m$m;Lcom/google/common/util/concurrent/t1;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "key",
            "hash",
            "loadingValueReference",
            "newValue"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;I",
            "Lcom/google/common/cache/m$m<",
            "TK;TV;>;",
            "Lcom/google/common/util/concurrent/t1<",
            "TV;>;)TV;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/util/concurrent/ExecutionException;
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    const-string v0, "CacheLoader returned null for key "

    .line 3
    :try_start_0
    invoke-static {p4}, Lcom/google/common/util/concurrent/d3;->f(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    .line 6
    move-result-object p4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 7
    if-eqz p4, :cond_0

    .line 9
    :try_start_1
    iget-object v0, p0, Lcom/google/common/cache/m$r;->n:Lcom/google/common/cache/a$b;

    .line 11
    invoke-virtual {p3}, Lcom/google/common/cache/m$m;->h()J

    .line 14
    move-result-wide v1

    .line 15
    invoke-interface {v0, v1, v2}, Lcom/google/common/cache/a$b;->c(J)V

    .line 18
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/google/common/cache/m$r;->d0(Ljava/lang/Object;ILcom/google/common/cache/m$m;Ljava/lang/Object;)Z

    .line 21
    return-object p4

    .line 22
    :catchall_0
    move-exception v0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v1, Lcom/google/common/cache/CacheLoader$InvalidCacheLoadException;

    .line 26
    new-instance v2, Ljava/lang/StringBuilder;

    .line 28
    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 31
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 34
    const-string v0, "."

    .line 36
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    move-result-object v0

    .line 43
    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 46
    throw v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 47
    :catchall_1
    move-exception v0

    .line 48
    const/4 p4, 0x0

    .line 49
    :goto_0
    if-nez p4, :cond_1

    .line 51
    iget-object p4, p0, Lcom/google/common/cache/m$r;->n:Lcom/google/common/cache/a$b;

    .line 53
    invoke-virtual {p3}, Lcom/google/common/cache/m$m;->h()J

    .line 56
    move-result-wide v1

    .line 57
    invoke-interface {p4, v1, v2}, Lcom/google/common/cache/a$b;->e(J)V

    .line 60
    invoke-virtual {p0, p1, p2, p3}, Lcom/google/common/cache/m$r;->V(Ljava/lang/Object;ILcom/google/common/cache/m$m;)Z

    .line 63
    :cond_1
    throw v0
.end method

.method u(Ljava/lang/Object;I)Lcom/google/common/cache/t;
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "key",
            "hash"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "I)",
            "Lcom/google/common/cache/t<",
            "TK;TV;>;"
        }
    .end annotation

    .annotation runtime Ltb/a;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p2}, Lcom/google/common/cache/m$r;->v(I)Lcom/google/common/cache/t;

    .line 4
    move-result-object v0

    .line 5
    :goto_0
    if-eqz v0, :cond_3

    .line 7
    invoke-interface {v0}, Lcom/google/common/cache/t;->G()I

    .line 10
    move-result v1

    .line 11
    if-eq v1, p2, :cond_0

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    invoke-interface {v0}, Lcom/google/common/cache/t;->getKey()Ljava/lang/Object;

    .line 17
    move-result-object v1

    .line 18
    if-nez v1, :cond_1

    .line 20
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->e0()V

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    iget-object v2, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 26
    iget-object v2, v2, Lcom/google/common/cache/m;->e:Lcom/google/common/base/m;

    .line 28
    invoke-virtual {v2, p1, v1}, Lcom/google/common/base/m;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_2

    .line 34
    return-object v0

    .line 35
    :cond_2
    :goto_1
    invoke-interface {v0}, Lcom/google/common/cache/t;->F()Lcom/google/common/cache/t;

    .line 38
    move-result-object v0

    .line 39
    goto :goto_0

    .line 40
    :cond_3
    const/4 p1, 0x0

    .line 41
    return-object p1
.end method

.method v(I)Lcom/google/common/cache/t;
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "hash"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lcom/google/common/cache/t<",
            "TK;TV;>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/cache/m$r;->f:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->length()I

    .line 6
    move-result v1

    .line 7
    add-int/lit8 v1, v1, -0x1

    .line 9
    and-int/2addr p1, v1

    .line 10
    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->get(I)Ljava/lang/Object;

    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Lcom/google/common/cache/t;

    .line 16
    return-object p1
.end method

.method w(Ljava/lang/Object;IJ)Lcom/google/common/cache/t;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "key",
            "hash",
            "now"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "IJ)",
            "Lcom/google/common/cache/t<",
            "TK;TV;>;"
        }
    .end annotation

    .annotation runtime Ltb/a;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/google/common/cache/m$r;->u(Ljava/lang/Object;I)Lcom/google/common/cache/t;

    .line 4
    move-result-object p1

    .line 5
    const/4 p2, 0x0

    .line 6
    if-nez p1, :cond_0

    .line 8
    return-object p2

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 11
    invoke-virtual {v0, p1, p3, p4}, Lcom/google/common/cache/m;->v(Lcom/google/common/cache/t;J)Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 17
    invoke-virtual {p0, p3, p4}, Lcom/google/common/cache/m$r;->f0(J)V

    .line 20
    return-object p2

    .line 21
    :cond_1
    return-object p1
.end method

.method x(Lcom/google/common/cache/t;J)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "entry",
            "now"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/common/cache/t<",
            "TK;TV;>;J)TV;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Lcom/google/common/cache/t;->getKey()Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->e0()V

    .line 11
    return-object v1

    .line 12
    :cond_0
    invoke-interface {p1}, Lcom/google/common/cache/t;->H()Lcom/google/common/cache/m$a0;

    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, Lcom/google/common/cache/m$a0;->get()Ljava/lang/Object;

    .line 19
    move-result-object v0

    .line 20
    if-nez v0, :cond_1

    .line 22
    invoke-virtual {p0}, Lcom/google/common/cache/m$r;->e0()V

    .line 25
    return-object v1

    .line 26
    :cond_1
    iget-object v2, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 28
    invoke-virtual {v2, p1, p2, p3}, Lcom/google/common/cache/m;->v(Lcom/google/common/cache/t;J)Z

    .line 31
    move-result p1

    .line 32
    if-eqz p1, :cond_2

    .line 34
    invoke-virtual {p0, p2, p3}, Lcom/google/common/cache/m$r;->f0(J)V

    .line 37
    return-object v1

    .line 38
    :cond_2
    return-object v0
.end method

.method y()Lcom/google/common/cache/t;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/common/cache/t<",
            "TK;TV;>;"
        }
    .end annotation

    .annotation build Lz5/a;
        value = "this"
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/cache/m$r;->m:Ljava/util/Queue;

    .line 3
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 6
    move-result-object v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/google/common/cache/t;

    .line 19
    invoke-interface {v1}, Lcom/google/common/cache/t;->H()Lcom/google/common/cache/m$a0;

    .line 22
    move-result-object v2

    .line 23
    invoke-interface {v2}, Lcom/google/common/cache/m$a0;->b()I

    .line 26
    move-result v2

    .line 27
    if-lez v2, :cond_0

    .line 29
    return-object v1

    .line 30
    :cond_1
    new-instance v0, Ljava/lang/AssertionError;

    .line 32
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 35
    throw v0
.end method

.method z(Ljava/util/concurrent/atomic/AtomicReferenceArray;)V
    .locals 5
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "newTable"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/atomic/AtomicReferenceArray<",
            "Lcom/google/common/cache/t<",
            "TK;TV;>;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->length()I

    .line 4
    move-result v0

    .line 5
    mul-int/lit8 v0, v0, 0x3

    .line 7
    div-int/lit8 v0, v0, 0x4

    .line 9
    iput v0, p0, Lcom/google/common/cache/m$r;->e:I

    .line 11
    iget-object v0, p0, Lcom/google/common/cache/m$r;->a:Lcom/google/common/cache/m;

    .line 13
    invoke-virtual {v0}, Lcom/google/common/cache/m;->g()Z

    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 19
    iget v0, p0, Lcom/google/common/cache/m$r;->e:I

    .line 21
    int-to-long v1, v0

    .line 22
    iget-wide v3, p0, Lcom/google/common/cache/m$r;->g:J

    .line 24
    cmp-long v1, v1, v3

    .line 26
    if-nez v1, :cond_0

    .line 28
    add-int/lit8 v0, v0, 0x1

    .line 30
    iput v0, p0, Lcom/google/common/cache/m$r;->e:I

    .line 32
    :cond_0
    iput-object p1, p0, Lcom/google/common/cache/m$r;->f:Ljava/util/concurrent/atomic/AtomicReferenceArray;

    .line 34
    return-void
.end method

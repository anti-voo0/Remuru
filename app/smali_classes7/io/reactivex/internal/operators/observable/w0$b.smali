.class final Lio/reactivex/internal/operators/observable/w0$b;
.super Ljava/util/concurrent/atomic/AtomicInteger;
.source "ObservableFlatMap.java"

# interfaces
.implements Lio/reactivex/disposables/c;
.implements Lio/reactivex/i0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/reactivex/internal/operators/observable/w0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "U:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/util/concurrent/atomic/AtomicInteger;",
        "Lio/reactivex/disposables/c;",
        "Lio/reactivex/i0<",
        "TT;>;"
    }
.end annotation


# static fields
.field private static final q:J = -0x1d634c9cafb5cc5aL

.field static final r:[Lio/reactivex/internal/operators/observable/w0$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lio/reactivex/internal/operators/observable/w0$a<",
            "**>;"
        }
    .end annotation
.end field

.field static final s:[Lio/reactivex/internal/operators/observable/w0$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lio/reactivex/internal/operators/observable/w0$a<",
            "**>;"
        }
    .end annotation
.end field


# instance fields
.field final a:Lio/reactivex/i0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/i0<",
            "-TU;>;"
        }
    .end annotation
.end field

.field final b:Lqb/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/g0<",
            "+TU;>;>;"
        }
    .end annotation
.end field

.field final c:Z

.field final d:I

.field final e:I

.field volatile f:Lrb/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lrb/n<",
            "TU;>;"
        }
    .end annotation
.end field

.field volatile g:Z

.field final h:Lio/reactivex/internal/util/c;

.field volatile i:Z

.field final j:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "[",
            "Lio/reactivex/internal/operators/observable/w0$a<",
            "**>;>;"
        }
    .end annotation
.end field

.field k:Lio/reactivex/disposables/c;

.field l:J

.field m:J

.field n:I

.field o:Ljava/util/Queue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Queue<",
            "Lio/reactivex/g0<",
            "+TU;>;>;"
        }
    .end annotation
.end field

.field p:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v1, v0, [Lio/reactivex/internal/operators/observable/w0$a;

    .line 4
    sput-object v1, Lio/reactivex/internal/operators/observable/w0$b;->r:[Lio/reactivex/internal/operators/observable/w0$a;

    .line 6
    new-array v0, v0, [Lio/reactivex/internal/operators/observable/w0$a;

    .line 8
    sput-object v0, Lio/reactivex/internal/operators/observable/w0$b;->s:[Lio/reactivex/internal/operators/observable/w0$a;

    .line 10
    return-void
.end method

.method constructor <init>(Lio/reactivex/i0;Lqb/o;ZII)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/i0<",
            "-TU;>;",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/g0<",
            "+TU;>;>;ZII)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 4
    new-instance v0, Lio/reactivex/internal/util/c;

    .line 6
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 9
    iput-object v0, p0, Lio/reactivex/internal/operators/observable/w0$b;->h:Lio/reactivex/internal/util/c;

    .line 11
    iput-object p1, p0, Lio/reactivex/internal/operators/observable/w0$b;->a:Lio/reactivex/i0;

    .line 13
    iput-object p2, p0, Lio/reactivex/internal/operators/observable/w0$b;->b:Lqb/o;

    .line 15
    iput-boolean p3, p0, Lio/reactivex/internal/operators/observable/w0$b;->c:Z

    .line 17
    iput p4, p0, Lio/reactivex/internal/operators/observable/w0$b;->d:I

    .line 19
    iput p5, p0, Lio/reactivex/internal/operators/observable/w0$b;->e:I

    .line 21
    const p1, 0x7fffffff

    .line 24
    if-eq p4, p1, :cond_0

    .line 26
    new-instance p1, Ljava/util/ArrayDeque;

    .line 28
    invoke-direct {p1, p4}, Ljava/util/ArrayDeque;-><init>(I)V

    .line 31
    iput-object p1, p0, Lio/reactivex/internal/operators/observable/w0$b;->o:Ljava/util/Queue;

    .line 33
    :cond_0
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 35
    sget-object p2, Lio/reactivex/internal/operators/observable/w0$b;->r:[Lio/reactivex/internal/operators/observable/w0$a;

    .line 37
    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 40
    iput-object p1, p0, Lio/reactivex/internal/operators/observable/w0$b;->j:Ljava/util/concurrent/atomic/AtomicReference;

    .line 42
    return-void
.end method


# virtual methods
.method a(Lio/reactivex/internal/operators/observable/w0$a;)Z
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/internal/operators/observable/w0$a<",
            "TT;TU;>;)Z"
        }
    .end annotation

    .prologue
    .line 1
    :cond_0
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/w0$b;->j:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lio/reactivex/internal/operators/observable/w0$a;

    .line 9
    sget-object v1, Lio/reactivex/internal/operators/observable/w0$b;->s:[Lio/reactivex/internal/operators/observable/w0$a;

    .line 11
    const/4 v2, 0x0

    .line 12
    if-ne v0, v1, :cond_1

    .line 14
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    invoke-static {p1}, Lio/reactivex/internal/disposables/d;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 20
    return v2

    .line 21
    :cond_1
    array-length v1, v0

    .line 22
    add-int/lit8 v3, v1, 0x1

    .line 24
    new-array v3, v3, [Lio/reactivex/internal/operators/observable/w0$a;

    .line 26
    invoke-static {v0, v2, v3, v2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 29
    aput-object p1, v3, v1

    .line 31
    iget-object v1, p0, Lio/reactivex/internal/operators/observable/w0$b;->j:Ljava/util/concurrent/atomic/AtomicReference;

    .line 33
    invoke-static {v1, v0, v3}, Landroidx/compose/animation/core/a2;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_0

    .line 39
    const/4 p1, 0x1

    .line 40
    return p1
.end method

.method b()Z
    .locals 3

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/internal/operators/observable/w0$b;->i:Z

    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/w0$b;->h:Lio/reactivex/internal/util/c;

    .line 9
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Ljava/lang/Throwable;

    .line 15
    iget-boolean v2, p0, Lio/reactivex/internal/operators/observable/w0$b;->c:Z

    .line 17
    if-nez v2, :cond_2

    .line 19
    if-eqz v0, :cond_2

    .line 21
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/w0$b;->c()Z

    .line 24
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/w0$b;->h:Lio/reactivex/internal/util/c;

    .line 26
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    invoke-static {v0}, Lio/reactivex/internal/util/k;->c(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 32
    move-result-object v0

    .line 33
    sget-object v2, Lio/reactivex/internal/util/k;->a:Ljava/lang/Throwable;

    .line 35
    if-eq v0, v2, :cond_1

    .line 37
    iget-object v2, p0, Lio/reactivex/internal/operators/observable/w0$b;->a:Lio/reactivex/i0;

    .line 39
    invoke-interface {v2, v0}, Lio/reactivex/i0;->onError(Ljava/lang/Throwable;)V

    .line 42
    :cond_1
    return v1

    .line 43
    :cond_2
    const/4 v0, 0x0

    .line 44
    return v0
.end method

.method c()Z
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/w0$b;->k:Lio/reactivex/disposables/c;

    .line 3
    invoke-interface {v0}, Lio/reactivex/disposables/c;->dispose()V

    .line 6
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/w0$b;->j:Ljava/util/concurrent/atomic/AtomicReference;

    .line 8
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 11
    move-result-object v0

    .line 12
    check-cast v0, [Lio/reactivex/internal/operators/observable/w0$a;

    .line 14
    sget-object v1, Lio/reactivex/internal/operators/observable/w0$b;->s:[Lio/reactivex/internal/operators/observable/w0$a;

    .line 16
    const/4 v2, 0x0

    .line 17
    if-eq v0, v1, :cond_1

    .line 19
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/w0$b;->j:Ljava/util/concurrent/atomic/AtomicReference;

    .line 21
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    move-result-object v0

    .line 25
    check-cast v0, [Lio/reactivex/internal/operators/observable/w0$a;

    .line 27
    if-eq v0, v1, :cond_1

    .line 29
    array-length v1, v0

    .line 30
    :goto_0
    if-ge v2, v1, :cond_0

    .line 32
    aget-object v3, v0, v2

    .line 34
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    invoke-static {v3}, Lio/reactivex/internal/disposables/d;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 40
    add-int/lit8 v2, v2, 0x1

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    const/4 v0, 0x1

    .line 44
    return v0

    .line 45
    :cond_1
    return v2
.end method

.method d()V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/w0$b;->e()V

    .line 10
    :cond_0
    return-void
.end method

.method public dispose()V
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/internal/operators/observable/w0$b;->i:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lio/reactivex/internal/operators/observable/w0$b;->i:Z

    .line 8
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/w0$b;->c()Z

    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 14
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/w0$b;->h:Lio/reactivex/internal/util/c;

    .line 16
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    invoke-static {v0}, Lio/reactivex/internal/util/k;->c(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 22
    move-result-object v0

    .line 23
    if-eqz v0, :cond_0

    .line 25
    sget-object v1, Lio/reactivex/internal/util/k;->a:Ljava/lang/Throwable;

    .line 27
    if-eq v0, v1, :cond_0

    .line 29
    invoke-static {v0}, Lio/reactivex/plugins/a;->Y(Ljava/lang/Throwable;)V

    .line 32
    :cond_0
    return-void
.end method

.method e()V
    .locals 13

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/w0$b;->a:Lio/reactivex/i0;

    .line 3
    const/4 v1, 0x1

    .line 4
    :cond_0
    :goto_0
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/w0$b;->b()Z

    .line 7
    move-result v2

    .line 8
    if-eqz v2, :cond_1

    .line 10
    goto/16 :goto_9

    .line 12
    :cond_1
    iget-object v2, p0, Lio/reactivex/internal/operators/observable/w0$b;->f:Lrb/n;

    .line 14
    const/4 v3, 0x0

    .line 15
    move v4, v3

    .line 16
    if-eqz v2, :cond_4

    .line 18
    :goto_1
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/w0$b;->b()Z

    .line 21
    move-result v5

    .line 22
    if-eqz v5, :cond_2

    .line 24
    goto/16 :goto_9

    .line 26
    :cond_2
    invoke-interface {v2}, Lrb/n;->poll()Ljava/lang/Object;

    .line 29
    move-result-object v5

    .line 30
    if-nez v5, :cond_3

    .line 32
    goto :goto_2

    .line 33
    :cond_3
    invoke-interface {v0, v5}, Lio/reactivex/i0;->onNext(Ljava/lang/Object;)V

    .line 36
    add-int/lit8 v4, v4, 0x1

    .line 38
    goto :goto_1

    .line 39
    :cond_4
    :goto_2
    const v2, 0x7fffffff

    .line 42
    if-eqz v4, :cond_5

    .line 44
    iget v3, p0, Lio/reactivex/internal/operators/observable/w0$b;->d:I

    .line 46
    if-eq v3, v2, :cond_0

    .line 48
    invoke-virtual {p0, v4}, Lio/reactivex/internal/operators/observable/w0$b;->h(I)V

    .line 51
    goto :goto_0

    .line 52
    :cond_5
    iget-boolean v5, p0, Lio/reactivex/internal/operators/observable/w0$b;->g:Z

    .line 54
    iget-object v6, p0, Lio/reactivex/internal/operators/observable/w0$b;->f:Lrb/n;

    .line 56
    iget-object v7, p0, Lio/reactivex/internal/operators/observable/w0$b;->j:Ljava/util/concurrent/atomic/AtomicReference;

    .line 58
    invoke-virtual {v7}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 61
    move-result-object v7

    .line 62
    check-cast v7, [Lio/reactivex/internal/operators/observable/w0$a;

    .line 64
    array-length v8, v7

    .line 65
    iget v9, p0, Lio/reactivex/internal/operators/observable/w0$b;->d:I

    .line 67
    if-eq v9, v2, :cond_6

    .line 69
    monitor-enter p0

    .line 70
    :try_start_0
    iget-object v9, p0, Lio/reactivex/internal/operators/observable/w0$b;->o:Ljava/util/Queue;

    .line 72
    invoke-interface {v9}, Ljava/util/Collection;->size()I

    .line 75
    move-result v9

    .line 76
    monitor-exit p0

    .line 77
    goto :goto_3

    .line 78
    :catchall_0
    move-exception v0

    .line 79
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 80
    throw v0

    .line 81
    :cond_6
    move v9, v3

    .line 82
    :goto_3
    if-eqz v5, :cond_9

    .line 84
    if-eqz v6, :cond_7

    .line 86
    invoke-interface {v6}, Lrb/o;->isEmpty()Z

    .line 89
    move-result v5

    .line 90
    if-eqz v5, :cond_9

    .line 92
    :cond_7
    if-nez v8, :cond_9

    .line 94
    if-nez v9, :cond_9

    .line 96
    iget-object v1, p0, Lio/reactivex/internal/operators/observable/w0$b;->h:Lio/reactivex/internal/util/c;

    .line 98
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 101
    invoke-static {v1}, Lio/reactivex/internal/util/k;->c(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 104
    move-result-object v1

    .line 105
    sget-object v2, Lio/reactivex/internal/util/k;->a:Ljava/lang/Throwable;

    .line 107
    if-eq v1, v2, :cond_1c

    .line 109
    if-nez v1, :cond_8

    .line 111
    invoke-interface {v0}, Lio/reactivex/i0;->onComplete()V

    .line 114
    goto/16 :goto_9

    .line 116
    :cond_8
    invoke-interface {v0, v1}, Lio/reactivex/i0;->onError(Ljava/lang/Throwable;)V

    .line 119
    goto/16 :goto_9

    .line 121
    :cond_9
    if-eqz v8, :cond_1a

    .line 123
    iget-wide v5, p0, Lio/reactivex/internal/operators/observable/w0$b;->m:J

    .line 125
    iget v9, p0, Lio/reactivex/internal/operators/observable/w0$b;->n:I

    .line 127
    if-le v8, v9, :cond_a

    .line 129
    aget-object v10, v7, v9

    .line 131
    iget-wide v10, v10, Lio/reactivex/internal/operators/observable/w0$a;->a:J

    .line 133
    cmp-long v10, v10, v5

    .line 135
    if-eqz v10, :cond_f

    .line 137
    :cond_a
    if-gt v8, v9, :cond_b

    .line 139
    move v9, v3

    .line 140
    :cond_b
    move v10, v3

    .line 141
    :goto_4
    if-ge v10, v8, :cond_e

    .line 143
    aget-object v11, v7, v9

    .line 145
    iget-wide v11, v11, Lio/reactivex/internal/operators/observable/w0$a;->a:J

    .line 147
    cmp-long v11, v11, v5

    .line 149
    if-nez v11, :cond_c

    .line 151
    goto :goto_5

    .line 152
    :cond_c
    add-int/lit8 v9, v9, 0x1

    .line 154
    if-ne v9, v8, :cond_d

    .line 156
    move v9, v3

    .line 157
    :cond_d
    add-int/lit8 v10, v10, 0x1

    .line 159
    goto :goto_4

    .line 160
    :cond_e
    :goto_5
    iput v9, p0, Lio/reactivex/internal/operators/observable/w0$b;->n:I

    .line 162
    aget-object v5, v7, v9

    .line 164
    iget-wide v5, v5, Lio/reactivex/internal/operators/observable/w0$a;->a:J

    .line 166
    iput-wide v5, p0, Lio/reactivex/internal/operators/observable/w0$b;->m:J

    .line 168
    :cond_f
    move v5, v3

    .line 169
    :goto_6
    if-ge v5, v8, :cond_19

    .line 171
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/w0$b;->b()Z

    .line 174
    move-result v6

    .line 175
    if-eqz v6, :cond_10

    .line 177
    goto/16 :goto_9

    .line 179
    :cond_10
    aget-object v6, v7, v9

    .line 181
    iget-object v10, v6, Lio/reactivex/internal/operators/observable/w0$a;->d:Lrb/o;

    .line 183
    if-eqz v10, :cond_14

    .line 185
    :cond_11
    :try_start_1
    invoke-interface {v10}, Lrb/o;->poll()Ljava/lang/Object;

    .line 188
    move-result-object v11
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 189
    if-nez v11, :cond_12

    .line 191
    goto :goto_7

    .line 192
    :cond_12
    invoke-interface {v0, v11}, Lio/reactivex/i0;->onNext(Ljava/lang/Object;)V

    .line 195
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/w0$b;->b()Z

    .line 198
    move-result v11

    .line 199
    if-eqz v11, :cond_11

    .line 201
    goto :goto_9

    .line 202
    :catchall_1
    move-exception v10

    .line 203
    invoke-static {v10}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 206
    invoke-static {v6}, Lio/reactivex/internal/disposables/d;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 209
    iget-object v11, p0, Lio/reactivex/internal/operators/observable/w0$b;->h:Lio/reactivex/internal/util/c;

    .line 211
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 214
    invoke-static {v11, v10}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 217
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/w0$b;->b()Z

    .line 220
    move-result v10

    .line 221
    if-eqz v10, :cond_13

    .line 223
    goto :goto_9

    .line 224
    :cond_13
    invoke-virtual {p0, v6}, Lio/reactivex/internal/operators/observable/w0$b;->f(Lio/reactivex/internal/operators/observable/w0$a;)V

    .line 227
    add-int/lit8 v4, v4, 0x1

    .line 229
    add-int/lit8 v9, v9, 0x1

    .line 231
    if-ne v9, v8, :cond_18

    .line 233
    goto :goto_8

    .line 234
    :cond_14
    :goto_7
    iget-boolean v10, v6, Lio/reactivex/internal/operators/observable/w0$a;->c:Z

    .line 236
    iget-object v11, v6, Lio/reactivex/internal/operators/observable/w0$a;->d:Lrb/o;

    .line 238
    if-eqz v10, :cond_17

    .line 240
    if-eqz v11, :cond_15

    .line 242
    invoke-interface {v11}, Lrb/o;->isEmpty()Z

    .line 245
    move-result v10

    .line 246
    if-eqz v10, :cond_17

    .line 248
    :cond_15
    invoke-virtual {p0, v6}, Lio/reactivex/internal/operators/observable/w0$b;->f(Lio/reactivex/internal/operators/observable/w0$a;)V

    .line 251
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/w0$b;->b()Z

    .line 254
    move-result v6

    .line 255
    if-eqz v6, :cond_16

    .line 257
    goto :goto_9

    .line 258
    :cond_16
    add-int/lit8 v4, v4, 0x1

    .line 260
    :cond_17
    add-int/lit8 v9, v9, 0x1

    .line 262
    if-ne v9, v8, :cond_18

    .line 264
    :goto_8
    move v9, v3

    .line 265
    :cond_18
    add-int/lit8 v5, v5, 0x1

    .line 267
    goto :goto_6

    .line 268
    :cond_19
    iput v9, p0, Lio/reactivex/internal/operators/observable/w0$b;->n:I

    .line 270
    aget-object v3, v7, v9

    .line 272
    iget-wide v5, v3, Lio/reactivex/internal/operators/observable/w0$a;->a:J

    .line 274
    iput-wide v5, p0, Lio/reactivex/internal/operators/observable/w0$b;->m:J

    .line 276
    :cond_1a
    if-eqz v4, :cond_1b

    .line 278
    iget v3, p0, Lio/reactivex/internal/operators/observable/w0$b;->d:I

    .line 280
    if-eq v3, v2, :cond_0

    .line 282
    invoke-virtual {p0, v4}, Lio/reactivex/internal/operators/observable/w0$b;->h(I)V

    .line 285
    goto/16 :goto_0

    .line 287
    :cond_1b
    neg-int v1, v1

    .line 288
    invoke-virtual {p0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 291
    move-result v1

    .line 292
    if-nez v1, :cond_0

    .line 294
    :cond_1c
    :goto_9
    return-void
.end method

.method f(Lio/reactivex/internal/operators/observable/w0$a;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/internal/operators/observable/w0$a<",
            "TT;TU;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    :cond_0
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/w0$b;->j:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lio/reactivex/internal/operators/observable/w0$a;

    .line 9
    array-length v1, v0

    .line 10
    if-nez v1, :cond_1

    .line 12
    goto :goto_3

    .line 13
    :cond_1
    const/4 v2, 0x0

    .line 14
    move v3, v2

    .line 15
    :goto_0
    if-ge v3, v1, :cond_3

    .line 17
    aget-object v4, v0, v3

    .line 19
    if-ne v4, p1, :cond_2

    .line 21
    goto :goto_1

    .line 22
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_3
    const/4 v3, -0x1

    .line 26
    :goto_1
    if-gez v3, :cond_4

    .line 28
    goto :goto_3

    .line 29
    :cond_4
    const/4 v4, 0x1

    .line 30
    if-ne v1, v4, :cond_5

    .line 32
    sget-object v1, Lio/reactivex/internal/operators/observable/w0$b;->r:[Lio/reactivex/internal/operators/observable/w0$a;

    .line 34
    goto :goto_2

    .line 35
    :cond_5
    add-int/lit8 v5, v1, -0x1

    .line 37
    new-array v5, v5, [Lio/reactivex/internal/operators/observable/w0$a;

    .line 39
    invoke-static {v0, v2, v5, v2, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 42
    add-int/lit8 v2, v3, 0x1

    .line 44
    sub-int/2addr v1, v3

    .line 45
    sub-int/2addr v1, v4

    .line 46
    invoke-static {v0, v2, v5, v3, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 49
    move-object v1, v5

    .line 50
    :goto_2
    iget-object v2, p0, Lio/reactivex/internal/operators/observable/w0$b;->j:Ljava/util/concurrent/atomic/AtomicReference;

    .line 52
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/core/a2;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 55
    move-result v0

    .line 56
    if-eqz v0, :cond_0

    .line 58
    :goto_3
    return-void
.end method

.method g(Lio/reactivex/g0;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/g0<",
            "+TU;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    :cond_0
    instance-of v0, p1, Ljava/util/concurrent/Callable;

    .line 3
    if-eqz v0, :cond_2

    .line 5
    check-cast p1, Ljava/util/concurrent/Callable;

    .line 7
    invoke-virtual {p0, p1}, Lio/reactivex/internal/operators/observable/w0$b;->j(Ljava/util/concurrent/Callable;)Z

    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_3

    .line 13
    iget p1, p0, Lio/reactivex/internal/operators/observable/w0$b;->d:I

    .line 15
    const v0, 0x7fffffff

    .line 18
    if-eq p1, v0, :cond_3

    .line 20
    monitor-enter p0

    .line 21
    :try_start_0
    iget-object p1, p0, Lio/reactivex/internal/operators/observable/w0$b;->o:Ljava/util/Queue;

    .line 23
    invoke-interface {p1}, Ljava/util/Queue;->poll()Ljava/lang/Object;

    .line 26
    move-result-object p1

    .line 27
    check-cast p1, Lio/reactivex/g0;

    .line 29
    if-nez p1, :cond_1

    .line 31
    iget v0, p0, Lio/reactivex/internal/operators/observable/w0$b;->p:I

    .line 33
    const/4 v1, 0x1

    .line 34
    sub-int/2addr v0, v1

    .line 35
    iput v0, p0, Lio/reactivex/internal/operators/observable/w0$b;->p:I

    .line 37
    goto :goto_0

    .line 38
    :catchall_0
    move-exception p1

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    const/4 v1, 0x0

    .line 41
    :goto_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    if-eqz v1, :cond_0

    .line 44
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/w0$b;->d()V

    .line 47
    return-void

    .line 48
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 49
    throw p1

    .line 50
    :cond_2
    new-instance v0, Lio/reactivex/internal/operators/observable/w0$a;

    .line 52
    iget-wide v1, p0, Lio/reactivex/internal/operators/observable/w0$b;->l:J

    .line 54
    const-wide/16 v3, 0x1

    .line 56
    add-long/2addr v3, v1

    .line 57
    iput-wide v3, p0, Lio/reactivex/internal/operators/observable/w0$b;->l:J

    .line 59
    invoke-direct {v0, p0, v1, v2}, Lio/reactivex/internal/operators/observable/w0$a;-><init>(Lio/reactivex/internal/operators/observable/w0$b;J)V

    .line 62
    invoke-virtual {p0, v0}, Lio/reactivex/internal/operators/observable/w0$b;->a(Lio/reactivex/internal/operators/observable/w0$a;)Z

    .line 65
    move-result v1

    .line 66
    if-eqz v1, :cond_3

    .line 68
    invoke-interface {p1, v0}, Lio/reactivex/g0;->b(Lio/reactivex/i0;)V

    .line 71
    :cond_3
    return-void
.end method

.method h(I)V
    .locals 1

    .prologue
    .line 1
    :goto_0
    add-int/lit8 v0, p1, -0x1

    .line 3
    if-eqz p1, :cond_1

    .line 5
    monitor-enter p0

    .line 6
    :try_start_0
    iget-object p1, p0, Lio/reactivex/internal/operators/observable/w0$b;->o:Ljava/util/Queue;

    .line 8
    invoke-interface {p1}, Ljava/util/Queue;->poll()Ljava/lang/Object;

    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Lio/reactivex/g0;

    .line 14
    if-nez p1, :cond_0

    .line 16
    iget p1, p0, Lio/reactivex/internal/operators/observable/w0$b;->p:I

    .line 18
    add-int/lit8 p1, p1, -0x1

    .line 20
    iput p1, p0, Lio/reactivex/internal/operators/observable/w0$b;->p:I

    .line 22
    monitor-exit p0

    .line 23
    goto :goto_1

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    goto :goto_2

    .line 26
    :cond_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    invoke-virtual {p0, p1}, Lio/reactivex/internal/operators/observable/w0$b;->g(Lio/reactivex/g0;)V

    .line 30
    :goto_1
    move p1, v0

    .line 31
    goto :goto_0

    .line 32
    :goto_2
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 33
    throw p1

    .line 34
    :cond_1
    return-void
.end method

.method i(Ljava/lang/Object;Lio/reactivex/internal/operators/observable/w0$a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TU;",
            "Lio/reactivex/internal/operators/observable/w0$a<",
            "TT;TU;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    const/4 v0, 0x0

    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-virtual {p0, v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    iget-object p2, p0, Lio/reactivex/internal/operators/observable/w0$b;->a:Lio/reactivex/i0;

    .line 17
    invoke-interface {p2, p1}, Lio/reactivex/i0;->onNext(Ljava/lang/Object;)V

    .line 20
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 23
    move-result p1

    .line 24
    if-nez p1, :cond_2

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget-object v0, p2, Lio/reactivex/internal/operators/observable/w0$a;->d:Lrb/o;

    .line 29
    if-nez v0, :cond_1

    .line 31
    new-instance v0, Lio/reactivex/internal/queue/c;

    .line 33
    iget v1, p0, Lio/reactivex/internal/operators/observable/w0$b;->e:I

    .line 35
    invoke-direct {v0, v1}, Lio/reactivex/internal/queue/c;-><init>(I)V

    .line 38
    iput-object v0, p2, Lio/reactivex/internal/operators/observable/w0$a;->d:Lrb/o;

    .line 40
    :cond_1
    invoke-interface {v0, p1}, Lrb/o;->offer(Ljava/lang/Object;)Z

    .line 43
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 46
    move-result p1

    .line 47
    if-eqz p1, :cond_2

    .line 49
    :goto_0
    return-void

    .line 50
    :cond_2
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/w0$b;->e()V

    .line 53
    return-void
.end method

.method public isDisposed()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/internal/operators/observable/w0$b;->i:Z

    .line 3
    return v0
.end method

.method j(Ljava/util/concurrent/Callable;)Z
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/Callable<",
            "+TU;>;)Z"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    :try_start_0
    invoke-interface {p1}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 5
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    if-nez p1, :cond_0

    .line 8
    return v0

    .line 9
    :cond_0
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x0

    .line 14
    if-nez v1, :cond_1

    .line 16
    invoke-virtual {p0, v2, v0}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_1

    .line 22
    iget-object v1, p0, Lio/reactivex/internal/operators/observable/w0$b;->a:Lio/reactivex/i0;

    .line 24
    invoke-interface {v1, p1}, Lio/reactivex/i0;->onNext(Ljava/lang/Object;)V

    .line 27
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 30
    move-result p1

    .line 31
    if-nez p1, :cond_5

    .line 33
    return v0

    .line 34
    :cond_1
    iget-object v1, p0, Lio/reactivex/internal/operators/observable/w0$b;->f:Lrb/n;

    .line 36
    if-nez v1, :cond_3

    .line 38
    iget v1, p0, Lio/reactivex/internal/operators/observable/w0$b;->d:I

    .line 40
    const v3, 0x7fffffff

    .line 43
    if-ne v1, v3, :cond_2

    .line 45
    new-instance v1, Lio/reactivex/internal/queue/c;

    .line 47
    iget v3, p0, Lio/reactivex/internal/operators/observable/w0$b;->e:I

    .line 49
    invoke-direct {v1, v3}, Lio/reactivex/internal/queue/c;-><init>(I)V

    .line 52
    goto :goto_0

    .line 53
    :cond_2
    new-instance v1, Lio/reactivex/internal/queue/b;

    .line 55
    iget v3, p0, Lio/reactivex/internal/operators/observable/w0$b;->d:I

    .line 57
    invoke-direct {v1, v3}, Lio/reactivex/internal/queue/b;-><init>(I)V

    .line 60
    :goto_0
    iput-object v1, p0, Lio/reactivex/internal/operators/observable/w0$b;->f:Lrb/n;

    .line 62
    :cond_3
    invoke-interface {v1, p1}, Lrb/o;->offer(Ljava/lang/Object;)Z

    .line 65
    move-result p1

    .line 66
    if-nez p1, :cond_4

    .line 68
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 70
    const-string v1, "Scalar queue full?!"

    .line 72
    invoke-direct {p1, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 75
    invoke-virtual {p0, p1}, Lio/reactivex/internal/operators/observable/w0$b;->onError(Ljava/lang/Throwable;)V

    .line 78
    return v0

    .line 79
    :cond_4
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 82
    move-result p1

    .line 83
    if-eqz p1, :cond_5

    .line 85
    return v2

    .line 86
    :cond_5
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/w0$b;->e()V

    .line 89
    return v0

    .line 90
    :catchall_0
    move-exception p1

    .line 91
    invoke-static {p1}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 94
    iget-object v1, p0, Lio/reactivex/internal/operators/observable/w0$b;->h:Lio/reactivex/internal/util/c;

    .line 96
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 99
    invoke-static {v1, p1}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 102
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/w0$b;->d()V

    .line 105
    return v0
.end method

.method public onComplete()V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/internal/operators/observable/w0$b;->g:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lio/reactivex/internal/operators/observable/w0$b;->g:Z

    .line 9
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/w0$b;->d()V

    .line 12
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/internal/operators/observable/w0$b;->g:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {p1}, Lio/reactivex/plugins/a;->Y(Ljava/lang/Throwable;)V

    .line 8
    return-void

    .line 9
    :cond_0
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/w0$b;->h:Lio/reactivex/internal/util/c;

    .line 11
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    invoke-static {v0, p1}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 20
    const/4 p1, 0x1

    .line 21
    iput-boolean p1, p0, Lio/reactivex/internal/operators/observable/w0$b;->g:Z

    .line 23
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/w0$b;->d()V

    .line 26
    return-void

    .line 27
    :cond_1
    invoke-static {p1}, Lio/reactivex/plugins/a;->Y(Ljava/lang/Throwable;)V

    .line 30
    return-void
.end method

.method public onNext(Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/internal/operators/observable/w0$b;->g:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    :try_start_0
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/w0$b;->b:Lqb/o;

    .line 8
    invoke-interface {v0, p1}, Lqb/o;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    move-result-object p1

    .line 12
    const-string v0, "The mapper returned a null ObservableSource"

    .line 14
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 17
    check-cast p1, Lio/reactivex/g0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 19
    iget v0, p0, Lio/reactivex/internal/operators/observable/w0$b;->d:I

    .line 21
    const v1, 0x7fffffff

    .line 24
    if-eq v0, v1, :cond_2

    .line 26
    monitor-enter p0

    .line 27
    :try_start_1
    iget v0, p0, Lio/reactivex/internal/operators/observable/w0$b;->p:I

    .line 29
    iget v1, p0, Lio/reactivex/internal/operators/observable/w0$b;->d:I

    .line 31
    if-ne v0, v1, :cond_1

    .line 33
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/w0$b;->o:Ljava/util/Queue;

    .line 35
    invoke-interface {v0, p1}, Ljava/util/Queue;->offer(Ljava/lang/Object;)Z

    .line 38
    monitor-exit p0

    .line 39
    return-void

    .line 40
    :catchall_0
    move-exception p1

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 44
    iput v0, p0, Lio/reactivex/internal/operators/observable/w0$b;->p:I

    .line 46
    monitor-exit p0

    .line 47
    goto :goto_1

    .line 48
    :goto_0
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 49
    throw p1

    .line 50
    :cond_2
    :goto_1
    invoke-virtual {p0, p1}, Lio/reactivex/internal/operators/observable/w0$b;->g(Lio/reactivex/g0;)V

    .line 53
    return-void

    .line 54
    :catchall_1
    move-exception p1

    .line 55
    invoke-static {p1}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 58
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/w0$b;->k:Lio/reactivex/disposables/c;

    .line 60
    invoke-interface {v0}, Lio/reactivex/disposables/c;->dispose()V

    .line 63
    invoke-virtual {p0, p1}, Lio/reactivex/internal/operators/observable/w0$b;->onError(Ljava/lang/Throwable;)V

    .line 66
    return-void
.end method

.method public onSubscribe(Lio/reactivex/disposables/c;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/w0$b;->k:Lio/reactivex/disposables/c;

    .line 3
    invoke-static {v0, p1}, Lio/reactivex/internal/disposables/d;->h(Lio/reactivex/disposables/c;Lio/reactivex/disposables/c;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iput-object p1, p0, Lio/reactivex/internal/operators/observable/w0$b;->k:Lio/reactivex/disposables/c;

    .line 11
    iget-object p1, p0, Lio/reactivex/internal/operators/observable/w0$b;->a:Lio/reactivex/i0;

    .line 13
    invoke-interface {p1, p0}, Lio/reactivex/i0;->onSubscribe(Lio/reactivex/disposables/c;)V

    .line 16
    :cond_0
    return-void
.end method

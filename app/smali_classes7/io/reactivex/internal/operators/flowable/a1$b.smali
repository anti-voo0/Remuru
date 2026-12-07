.class final Lio/reactivex/internal/operators/flowable/a1$b;
.super Ljava/util/concurrent/atomic/AtomicInteger;
.source "FlowableFlatMap.java"

# interfaces
.implements Lio/reactivex/q;
.implements Lorg/reactivestreams/w;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/reactivex/internal/operators/flowable/a1;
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
        "Lio/reactivex/q<",
        "TT;>;",
        "Lorg/reactivestreams/w;"
    }
.end annotation


# static fields
.field private static final r:J = -0x1d634c9cafb5cc5aL

.field static final s:[Lio/reactivex/internal/operators/flowable/a1$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lio/reactivex/internal/operators/flowable/a1$a<",
            "**>;"
        }
    .end annotation
.end field

.field static final t:[Lio/reactivex/internal/operators/flowable/a1$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lio/reactivex/internal/operators/flowable/a1$a<",
            "**>;"
        }
    .end annotation
.end field


# instance fields
.field final a:Lorg/reactivestreams/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lorg/reactivestreams/v<",
            "-TU;>;"
        }
    .end annotation
.end field

.field final b:Lqb/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/o<",
            "-TT;+",
            "Lorg/reactivestreams/u<",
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
            "Lio/reactivex/internal/operators/flowable/a1$a<",
            "**>;>;"
        }
    .end annotation
.end field

.field final k:Ljava/util/concurrent/atomic/AtomicLong;

.field l:Lorg/reactivestreams/w;

.field m:J

.field n:J

.field o:I

.field p:I

.field final q:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v1, v0, [Lio/reactivex/internal/operators/flowable/a1$a;

    .line 4
    sput-object v1, Lio/reactivex/internal/operators/flowable/a1$b;->s:[Lio/reactivex/internal/operators/flowable/a1$a;

    .line 6
    new-array v0, v0, [Lio/reactivex/internal/operators/flowable/a1$a;

    .line 8
    sput-object v0, Lio/reactivex/internal/operators/flowable/a1$b;->t:[Lio/reactivex/internal/operators/flowable/a1$a;

    .line 10
    return-void
.end method

.method constructor <init>(Lorg/reactivestreams/v;Lqb/o;ZII)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/v<",
            "-TU;>;",
            "Lqb/o<",
            "-TT;+",
            "Lorg/reactivestreams/u<",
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
    iput-object v0, p0, Lio/reactivex/internal/operators/flowable/a1$b;->h:Lio/reactivex/internal/util/c;

    .line 11
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 13
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 16
    iput-object v0, p0, Lio/reactivex/internal/operators/flowable/a1$b;->j:Ljava/util/concurrent/atomic/AtomicReference;

    .line 18
    new-instance v1, Ljava/util/concurrent/atomic/AtomicLong;

    .line 20
    invoke-direct {v1}, Ljava/util/concurrent/atomic/AtomicLong;-><init>()V

    .line 23
    iput-object v1, p0, Lio/reactivex/internal/operators/flowable/a1$b;->k:Ljava/util/concurrent/atomic/AtomicLong;

    .line 25
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/a1$b;->a:Lorg/reactivestreams/v;

    .line 27
    iput-object p2, p0, Lio/reactivex/internal/operators/flowable/a1$b;->b:Lqb/o;

    .line 29
    iput-boolean p3, p0, Lio/reactivex/internal/operators/flowable/a1$b;->c:Z

    .line 31
    iput p4, p0, Lio/reactivex/internal/operators/flowable/a1$b;->d:I

    .line 33
    iput p5, p0, Lio/reactivex/internal/operators/flowable/a1$b;->e:I

    .line 35
    const/4 p1, 0x1

    .line 36
    shr-int/lit8 p2, p4, 0x1

    .line 38
    invoke-static {p1, p2}, Ljava/lang/Math;->max(II)I

    .line 41
    move-result p1

    .line 42
    iput p1, p0, Lio/reactivex/internal/operators/flowable/a1$b;->q:I

    .line 44
    sget-object p1, Lio/reactivex/internal/operators/flowable/a1$b;->s:[Lio/reactivex/internal/operators/flowable/a1$a;

    .line 46
    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicReference;->lazySet(Ljava/lang/Object;)V

    .line 49
    return-void
.end method


# virtual methods
.method a(Lio/reactivex/internal/operators/flowable/a1$a;)Z
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/internal/operators/flowable/a1$a<",
            "TT;TU;>;)Z"
        }
    .end annotation

    .prologue
    .line 1
    :cond_0
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/a1$b;->j:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lio/reactivex/internal/operators/flowable/a1$a;

    .line 9
    sget-object v1, Lio/reactivex/internal/operators/flowable/a1$b;->t:[Lio/reactivex/internal/operators/flowable/a1$a;

    .line 11
    const/4 v2, 0x0

    .line 12
    if-ne v0, v1, :cond_1

    .line 14
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    invoke-static {p1}, Lio/reactivex/internal/subscriptions/j;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 20
    return v2

    .line 21
    :cond_1
    array-length v1, v0

    .line 22
    add-int/lit8 v3, v1, 0x1

    .line 24
    new-array v3, v3, [Lio/reactivex/internal/operators/flowable/a1$a;

    .line 26
    invoke-static {v0, v2, v3, v2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 29
    aput-object p1, v3, v1

    .line 31
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/a1$b;->j:Ljava/util/concurrent/atomic/AtomicReference;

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
    iget-boolean v0, p0, Lio/reactivex/internal/operators/flowable/a1$b;->i:Z

    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 6
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/a1$b;->c()V

    .line 9
    return v1

    .line 10
    :cond_0
    iget-boolean v0, p0, Lio/reactivex/internal/operators/flowable/a1$b;->c:Z

    .line 12
    if-nez v0, :cond_2

    .line 14
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/a1$b;->h:Lio/reactivex/internal/util/c;

    .line 16
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_2

    .line 22
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/a1$b;->c()V

    .line 25
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/a1$b;->h:Lio/reactivex/internal/util/c;

    .line 27
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    invoke-static {v0}, Lio/reactivex/internal/util/k;->c(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 33
    move-result-object v0

    .line 34
    sget-object v2, Lio/reactivex/internal/util/k;->a:Ljava/lang/Throwable;

    .line 36
    if-eq v0, v2, :cond_1

    .line 38
    iget-object v2, p0, Lio/reactivex/internal/operators/flowable/a1$b;->a:Lorg/reactivestreams/v;

    .line 40
    invoke-interface {v2, v0}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V

    .line 43
    :cond_1
    return v1

    .line 44
    :cond_2
    const/4 v0, 0x0

    .line 45
    return v0
.end method

.method c()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/a1$b;->f:Lrb/n;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0}, Lrb/o;->clear()V

    .line 8
    :cond_0
    return-void
.end method

.method public cancel()V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/internal/operators/flowable/a1$b;->i:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lio/reactivex/internal/operators/flowable/a1$b;->i:Z

    .line 8
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/a1$b;->l:Lorg/reactivestreams/w;

    .line 10
    invoke-interface {v0}, Lorg/reactivestreams/w;->cancel()V

    .line 13
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/a1$b;->d()V

    .line 16
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_0

    .line 22
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/a1$b;->f:Lrb/n;

    .line 24
    if-eqz v0, :cond_0

    .line 26
    invoke-interface {v0}, Lrb/o;->clear()V

    .line 29
    :cond_0
    return-void
.end method

.method d()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/a1$b;->j:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lio/reactivex/internal/operators/flowable/a1$a;

    .line 9
    sget-object v1, Lio/reactivex/internal/operators/flowable/a1$b;->t:[Lio/reactivex/internal/operators/flowable/a1$a;

    .line 11
    if-eq v0, v1, :cond_1

    .line 13
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/a1$b;->j:Ljava/util/concurrent/atomic/AtomicReference;

    .line 15
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    move-result-object v0

    .line 19
    check-cast v0, [Lio/reactivex/internal/operators/flowable/a1$a;

    .line 21
    if-eq v0, v1, :cond_1

    .line 23
    array-length v1, v0

    .line 24
    const/4 v2, 0x0

    .line 25
    :goto_0
    if-ge v2, v1, :cond_0

    .line 27
    aget-object v3, v0, v2

    .line 29
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    invoke-static {v3}, Lio/reactivex/internal/subscriptions/j;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 35
    add-int/lit8 v2, v2, 0x1

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/a1$b;->h:Lio/reactivex/internal/util/c;

    .line 40
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    invoke-static {v0}, Lio/reactivex/internal/util/k;->c(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 46
    move-result-object v0

    .line 47
    if-eqz v0, :cond_1

    .line 49
    sget-object v1, Lio/reactivex/internal/util/k;->a:Ljava/lang/Throwable;

    .line 51
    if-eq v0, v1, :cond_1

    .line 53
    invoke-static {v0}, Lio/reactivex/plugins/a;->Y(Ljava/lang/Throwable;)V

    .line 56
    :cond_1
    return-void
.end method

.method e()V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/a1$b;->f()V

    .line 10
    :cond_0
    return-void
.end method

.method f()V
    .locals 25

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    iget-object v2, v1, Lio/reactivex/internal/operators/flowable/a1$b;->a:Lorg/reactivestreams/v;

    .line 5
    const/4 v4, 0x1

    .line 6
    :cond_0
    :goto_0
    invoke-virtual {v1}, Lio/reactivex/internal/operators/flowable/a1$b;->b()Z

    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_1

    .line 12
    goto/16 :goto_16

    .line 14
    :cond_1
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/a1$b;->f:Lrb/n;

    .line 16
    iget-object v5, v1, Lio/reactivex/internal/operators/flowable/a1$b;->k:Ljava/util/concurrent/atomic/AtomicLong;

    .line 18
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 21
    move-result-wide v5

    .line 22
    const-wide v7, 0x7fffffffffffffffL

    .line 27
    cmp-long v9, v5, v7

    .line 29
    if-nez v9, :cond_2

    .line 31
    const/4 v9, 0x1

    .line 32
    goto :goto_1

    .line 33
    :cond_2
    const/4 v9, 0x0

    .line 34
    :goto_1
    const-wide/16 v12, 0x1

    .line 36
    const-wide/16 v14, 0x0

    .line 38
    if-eqz v0, :cond_9

    .line 40
    move-wide/from16 v16, v14

    .line 42
    :goto_2
    move-wide v7, v14

    .line 43
    const/16 v18, 0x0

    .line 45
    :goto_3
    cmp-long v19, v5, v14

    .line 47
    if-eqz v19, :cond_5

    .line 49
    const/16 v19, 0x1

    .line 51
    invoke-interface {v0}, Lrb/n;->poll()Ljava/lang/Object;

    .line 54
    move-result-object v3

    .line 55
    invoke-virtual {v1}, Lio/reactivex/internal/operators/flowable/a1$b;->b()Z

    .line 58
    move-result v18

    .line 59
    if-eqz v18, :cond_3

    .line 61
    goto/16 :goto_16

    .line 63
    :cond_3
    if-nez v3, :cond_4

    .line 65
    move-object/from16 v18, v3

    .line 67
    goto :goto_4

    .line 68
    :cond_4
    invoke-interface {v2, v3}, Lorg/reactivestreams/v;->onNext(Ljava/lang/Object;)V

    .line 71
    add-long v16, v16, v12

    .line 73
    add-long/2addr v7, v12

    .line 74
    sub-long/2addr v5, v12

    .line 75
    move-object/from16 v18, v3

    .line 77
    goto :goto_3

    .line 78
    :cond_5
    const/16 v19, 0x1

    .line 80
    :goto_4
    cmp-long v3, v7, v14

    .line 82
    if-eqz v3, :cond_7

    .line 84
    if-eqz v9, :cond_6

    .line 86
    const-wide v5, 0x7fffffffffffffffL

    .line 91
    goto :goto_5

    .line 92
    :cond_6
    iget-object v3, v1, Lio/reactivex/internal/operators/flowable/a1$b;->k:Ljava/util/concurrent/atomic/AtomicLong;

    .line 94
    neg-long v5, v7

    .line 95
    invoke-virtual {v3, v5, v6}, Ljava/util/concurrent/atomic/AtomicLong;->addAndGet(J)J

    .line 98
    move-result-wide v5

    .line 99
    :cond_7
    :goto_5
    cmp-long v3, v5, v14

    .line 101
    if-eqz v3, :cond_a

    .line 103
    if-nez v18, :cond_8

    .line 105
    goto :goto_6

    .line 106
    :cond_8
    const-wide v7, 0x7fffffffffffffffL

    .line 111
    goto :goto_2

    .line 112
    :cond_9
    const/16 v19, 0x1

    .line 114
    move-wide/from16 v16, v14

    .line 116
    :cond_a
    :goto_6
    iget-boolean v0, v1, Lio/reactivex/internal/operators/flowable/a1$b;->g:Z

    .line 118
    iget-object v3, v1, Lio/reactivex/internal/operators/flowable/a1$b;->f:Lrb/n;

    .line 120
    iget-object v7, v1, Lio/reactivex/internal/operators/flowable/a1$b;->j:Ljava/util/concurrent/atomic/AtomicReference;

    .line 122
    invoke-virtual {v7}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 125
    move-result-object v7

    .line 126
    check-cast v7, [Lio/reactivex/internal/operators/flowable/a1$a;

    .line 128
    array-length v8, v7

    .line 129
    if-eqz v0, :cond_d

    .line 131
    if-eqz v3, :cond_b

    .line 133
    invoke-interface {v3}, Lrb/o;->isEmpty()Z

    .line 136
    move-result v0

    .line 137
    if-eqz v0, :cond_d

    .line 139
    :cond_b
    if-nez v8, :cond_d

    .line 141
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/a1$b;->h:Lio/reactivex/internal/util/c;

    .line 143
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 146
    invoke-static {v0}, Lio/reactivex/internal/util/k;->c(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 149
    move-result-object v0

    .line 150
    sget-object v3, Lio/reactivex/internal/util/k;->a:Ljava/lang/Throwable;

    .line 152
    if-eq v0, v3, :cond_29

    .line 154
    if-nez v0, :cond_c

    .line 156
    invoke-interface {v2}, Lorg/reactivestreams/v;->onComplete()V

    .line 159
    goto/16 :goto_16

    .line 161
    :cond_c
    invoke-interface {v2, v0}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V

    .line 164
    goto/16 :goto_16

    .line 166
    :cond_d
    if-eqz v8, :cond_26

    .line 168
    iget-wide v10, v1, Lio/reactivex/internal/operators/flowable/a1$b;->n:J

    .line 170
    iget v0, v1, Lio/reactivex/internal/operators/flowable/a1$b;->o:I

    .line 172
    if-le v8, v0, :cond_e

    .line 174
    aget-object v3, v7, v0

    .line 176
    move-wide/from16 v20, v12

    .line 178
    iget-wide v12, v3, Lio/reactivex/internal/operators/flowable/a1$a;->a:J

    .line 180
    cmp-long v3, v12, v10

    .line 182
    if-eqz v3, :cond_13

    .line 184
    goto :goto_7

    .line 185
    :cond_e
    move-wide/from16 v20, v12

    .line 187
    :goto_7
    if-gt v8, v0, :cond_f

    .line 189
    const/4 v0, 0x0

    .line 190
    :cond_f
    const/4 v3, 0x0

    .line 191
    :goto_8
    if-ge v3, v8, :cond_12

    .line 193
    aget-object v12, v7, v0

    .line 195
    iget-wide v12, v12, Lio/reactivex/internal/operators/flowable/a1$a;->a:J

    .line 197
    cmp-long v12, v12, v10

    .line 199
    if-nez v12, :cond_10

    .line 201
    goto :goto_9

    .line 202
    :cond_10
    add-int/lit8 v0, v0, 0x1

    .line 204
    if-ne v0, v8, :cond_11

    .line 206
    const/4 v0, 0x0

    .line 207
    :cond_11
    add-int/lit8 v3, v3, 0x1

    .line 209
    goto :goto_8

    .line 210
    :cond_12
    :goto_9
    iput v0, v1, Lio/reactivex/internal/operators/flowable/a1$b;->o:I

    .line 212
    aget-object v3, v7, v0

    .line 214
    iget-wide v10, v3, Lio/reactivex/internal/operators/flowable/a1$a;->a:J

    .line 216
    iput-wide v10, v1, Lio/reactivex/internal/operators/flowable/a1$b;->n:J

    .line 218
    :cond_13
    move v3, v0

    .line 219
    const/4 v0, 0x0

    .line 220
    const/4 v10, 0x0

    .line 221
    :goto_a
    if-ge v10, v8, :cond_25

    .line 223
    invoke-virtual {v1}, Lio/reactivex/internal/operators/flowable/a1$b;->b()Z

    .line 226
    move-result v11

    .line 227
    if-eqz v11, :cond_14

    .line 229
    goto/16 :goto_16

    .line 231
    :cond_14
    aget-object v11, v7, v3

    .line 233
    const/4 v12, 0x0

    .line 234
    :goto_b
    invoke-virtual {v1}, Lio/reactivex/internal/operators/flowable/a1$b;->b()Z

    .line 237
    move-result v13

    .line 238
    if-eqz v13, :cond_15

    .line 240
    goto/16 :goto_16

    .line 242
    :cond_15
    iget-object v13, v11, Lio/reactivex/internal/operators/flowable/a1$a;->f:Lrb/o;

    .line 244
    if-nez v13, :cond_16

    .line 246
    move-object v13, v7

    .line 247
    move-wide/from16 v22, v14

    .line 249
    goto/16 :goto_10

    .line 251
    :cond_16
    move-wide/from16 v22, v14

    .line 253
    :goto_c
    cmp-long v24, v5, v22

    .line 255
    if-eqz v24, :cond_1b

    .line 257
    :try_start_0
    invoke-interface {v13}, Lrb/o;->poll()Ljava/lang/Object;

    .line 260
    move-result-object v12
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 261
    if-nez v12, :cond_17

    .line 263
    goto :goto_d

    .line 264
    :cond_17
    invoke-interface {v2, v12}, Lorg/reactivestreams/v;->onNext(Ljava/lang/Object;)V

    .line 267
    invoke-virtual {v1}, Lio/reactivex/internal/operators/flowable/a1$b;->b()Z

    .line 270
    move-result v24

    .line 271
    if-eqz v24, :cond_18

    .line 273
    goto/16 :goto_16

    .line 275
    :cond_18
    sub-long v5, v5, v20

    .line 277
    add-long v14, v14, v20

    .line 279
    goto :goto_c

    .line 280
    :catchall_0
    move-exception v0

    .line 281
    invoke-static {v0}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 284
    invoke-static {v11}, Lio/reactivex/internal/subscriptions/j;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 287
    iget-object v12, v1, Lio/reactivex/internal/operators/flowable/a1$b;->h:Lio/reactivex/internal/util/c;

    .line 289
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 292
    invoke-static {v12, v0}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 295
    iget-boolean v0, v1, Lio/reactivex/internal/operators/flowable/a1$b;->c:Z

    .line 297
    if-nez v0, :cond_19

    .line 299
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/a1$b;->l:Lorg/reactivestreams/w;

    .line 301
    invoke-interface {v0}, Lorg/reactivestreams/w;->cancel()V

    .line 304
    :cond_19
    invoke-virtual {v1}, Lio/reactivex/internal/operators/flowable/a1$b;->b()Z

    .line 307
    move-result v0

    .line 308
    if-eqz v0, :cond_1a

    .line 310
    goto/16 :goto_16

    .line 312
    :cond_1a
    invoke-virtual {v1, v11}, Lio/reactivex/internal/operators/flowable/a1$b;->j(Lio/reactivex/internal/operators/flowable/a1$a;)V

    .line 315
    add-int/lit8 v10, v10, 0x1

    .line 317
    move-object v13, v7

    .line 318
    move/from16 v0, v19

    .line 320
    goto :goto_12

    .line 321
    :cond_1b
    :goto_d
    cmp-long v13, v14, v22

    .line 323
    if-eqz v13, :cond_1d

    .line 325
    if-nez v9, :cond_1c

    .line 327
    iget-object v5, v1, Lio/reactivex/internal/operators/flowable/a1$b;->k:Ljava/util/concurrent/atomic/AtomicLong;

    .line 329
    move-object v13, v7

    .line 330
    neg-long v6, v14

    .line 331
    invoke-virtual {v5, v6, v7}, Ljava/util/concurrent/atomic/AtomicLong;->addAndGet(J)J

    .line 334
    move-result-wide v5

    .line 335
    goto :goto_e

    .line 336
    :cond_1c
    move-object v13, v7

    .line 337
    const-wide v5, 0x7fffffffffffffffL

    .line 342
    :goto_e
    invoke-virtual {v11, v14, v15}, Lio/reactivex/internal/operators/flowable/a1$a;->a(J)V

    .line 345
    goto :goto_f

    .line 346
    :cond_1d
    move-object v13, v7

    .line 347
    :goto_f
    cmp-long v7, v5, v22

    .line 349
    if-eqz v7, :cond_1f

    .line 351
    if-nez v12, :cond_1e

    .line 353
    goto :goto_10

    .line 354
    :cond_1e
    move-object v7, v13

    .line 355
    move-wide/from16 v14, v22

    .line 357
    goto :goto_b

    .line 358
    :cond_1f
    :goto_10
    iget-boolean v7, v11, Lio/reactivex/internal/operators/flowable/a1$a;->e:Z

    .line 360
    iget-object v12, v11, Lio/reactivex/internal/operators/flowable/a1$a;->f:Lrb/o;

    .line 362
    if-eqz v7, :cond_22

    .line 364
    if-eqz v12, :cond_20

    .line 366
    invoke-interface {v12}, Lrb/o;->isEmpty()Z

    .line 369
    move-result v7

    .line 370
    if-eqz v7, :cond_22

    .line 372
    :cond_20
    invoke-virtual {v1, v11}, Lio/reactivex/internal/operators/flowable/a1$b;->j(Lio/reactivex/internal/operators/flowable/a1$a;)V

    .line 375
    invoke-virtual {v1}, Lio/reactivex/internal/operators/flowable/a1$b;->b()Z

    .line 378
    move-result v0

    .line 379
    if-eqz v0, :cond_21

    .line 381
    goto :goto_16

    .line 382
    :cond_21
    add-long v16, v16, v20

    .line 384
    move/from16 v0, v19

    .line 386
    :cond_22
    cmp-long v7, v5, v22

    .line 388
    if-nez v7, :cond_23

    .line 390
    :goto_11
    move v10, v0

    .line 391
    goto :goto_13

    .line 392
    :cond_23
    add-int/lit8 v3, v3, 0x1

    .line 394
    if-ne v3, v8, :cond_24

    .line 396
    const/4 v3, 0x0

    .line 397
    :cond_24
    :goto_12
    add-int/lit8 v10, v10, 0x1

    .line 399
    move-object v7, v13

    .line 400
    move-wide/from16 v14, v22

    .line 402
    goto/16 :goto_a

    .line 404
    :cond_25
    move-object v13, v7

    .line 405
    move-wide/from16 v22, v14

    .line 407
    goto :goto_11

    .line 408
    :goto_13
    iput v3, v1, Lio/reactivex/internal/operators/flowable/a1$b;->o:I

    .line 410
    aget-object v0, v13, v3

    .line 412
    iget-wide v5, v0, Lio/reactivex/internal/operators/flowable/a1$a;->a:J

    .line 414
    iput-wide v5, v1, Lio/reactivex/internal/operators/flowable/a1$b;->n:J

    .line 416
    :goto_14
    move-wide/from16 v5, v16

    .line 418
    goto :goto_15

    .line 419
    :cond_26
    move-wide/from16 v22, v14

    .line 421
    const/4 v10, 0x0

    .line 422
    goto :goto_14

    .line 423
    :goto_15
    cmp-long v0, v5, v22

    .line 425
    if-eqz v0, :cond_27

    .line 427
    iget-boolean v0, v1, Lio/reactivex/internal/operators/flowable/a1$b;->i:Z

    .line 429
    if-nez v0, :cond_27

    .line 431
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/a1$b;->l:Lorg/reactivestreams/w;

    .line 433
    invoke-interface {v0, v5, v6}, Lorg/reactivestreams/w;->request(J)V

    .line 436
    :cond_27
    if-eqz v10, :cond_28

    .line 438
    goto/16 :goto_0

    .line 440
    :cond_28
    neg-int v0, v4

    .line 441
    invoke-virtual {v1, v0}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 444
    move-result v4

    .line 445
    if-nez v4, :cond_0

    .line 447
    :cond_29
    :goto_16
    return-void
.end method

.method g(Lio/reactivex/internal/operators/flowable/a1$a;)Lrb/o;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/internal/operators/flowable/a1$a<",
            "TT;TU;>;)",
            "Lrb/o<",
            "TU;>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p1, Lio/reactivex/internal/operators/flowable/a1$a;->f:Lrb/o;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Lio/reactivex/internal/queue/b;

    .line 7
    iget v1, p0, Lio/reactivex/internal/operators/flowable/a1$b;->e:I

    .line 9
    invoke-direct {v0, v1}, Lio/reactivex/internal/queue/b;-><init>(I)V

    .line 12
    iput-object v0, p1, Lio/reactivex/internal/operators/flowable/a1$a;->f:Lrb/o;

    .line 14
    :cond_0
    return-object v0
.end method

.method h()Lrb/o;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lrb/o<",
            "TU;>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/a1$b;->f:Lrb/n;

    .line 3
    if-nez v0, :cond_1

    .line 5
    iget v0, p0, Lio/reactivex/internal/operators/flowable/a1$b;->d:I

    .line 7
    const v1, 0x7fffffff

    .line 10
    if-ne v0, v1, :cond_0

    .line 12
    new-instance v0, Lio/reactivex/internal/queue/c;

    .line 14
    iget v1, p0, Lio/reactivex/internal/operators/flowable/a1$b;->e:I

    .line 16
    invoke-direct {v0, v1}, Lio/reactivex/internal/queue/c;-><init>(I)V

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lio/reactivex/internal/queue/b;

    .line 22
    iget v1, p0, Lio/reactivex/internal/operators/flowable/a1$b;->d:I

    .line 24
    invoke-direct {v0, v1}, Lio/reactivex/internal/queue/b;-><init>(I)V

    .line 27
    :goto_0
    iput-object v0, p0, Lio/reactivex/internal/operators/flowable/a1$b;->f:Lrb/n;

    .line 29
    :cond_1
    return-object v0
.end method

.method i(Lio/reactivex/internal/operators/flowable/a1$a;Ljava/lang/Throwable;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/internal/operators/flowable/a1$a<",
            "TT;TU;>;",
            "Ljava/lang/Throwable;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/a1$b;->h:Lio/reactivex/internal/util/c;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {v0, p2}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_1

    .line 12
    const/4 p2, 0x1

    .line 13
    iput-boolean p2, p1, Lio/reactivex/internal/operators/flowable/a1$a;->e:Z

    .line 15
    iget-boolean p1, p0, Lio/reactivex/internal/operators/flowable/a1$b;->c:Z

    .line 17
    if-nez p1, :cond_0

    .line 19
    iget-object p1, p0, Lio/reactivex/internal/operators/flowable/a1$b;->l:Lorg/reactivestreams/w;

    .line 21
    invoke-interface {p1}, Lorg/reactivestreams/w;->cancel()V

    .line 24
    iget-object p1, p0, Lio/reactivex/internal/operators/flowable/a1$b;->j:Ljava/util/concurrent/atomic/AtomicReference;

    .line 26
    sget-object p2, Lio/reactivex/internal/operators/flowable/a1$b;->t:[Lio/reactivex/internal/operators/flowable/a1$a;

    .line 28
    invoke-virtual {p1, p2}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    move-result-object p1

    .line 32
    check-cast p1, [Lio/reactivex/internal/operators/flowable/a1$a;

    .line 34
    array-length p2, p1

    .line 35
    const/4 v0, 0x0

    .line 36
    :goto_0
    if-ge v0, p2, :cond_0

    .line 38
    aget-object v1, p1, v0

    .line 40
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    invoke-static {v1}, Lio/reactivex/internal/subscriptions/j;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 46
    add-int/lit8 v0, v0, 0x1

    .line 48
    goto :goto_0

    .line 49
    :cond_0
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/a1$b;->e()V

    .line 52
    return-void

    .line 53
    :cond_1
    invoke-static {p2}, Lio/reactivex/plugins/a;->Y(Ljava/lang/Throwable;)V

    .line 56
    return-void
.end method

.method j(Lio/reactivex/internal/operators/flowable/a1$a;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/internal/operators/flowable/a1$a<",
            "TT;TU;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    :cond_0
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/a1$b;->j:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lio/reactivex/internal/operators/flowable/a1$a;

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
    sget-object v1, Lio/reactivex/internal/operators/flowable/a1$b;->s:[Lio/reactivex/internal/operators/flowable/a1$a;

    .line 34
    goto :goto_2

    .line 35
    :cond_5
    add-int/lit8 v5, v1, -0x1

    .line 37
    new-array v5, v5, [Lio/reactivex/internal/operators/flowable/a1$a;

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
    iget-object v2, p0, Lio/reactivex/internal/operators/flowable/a1$b;->j:Ljava/util/concurrent/atomic/AtomicReference;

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

.method k(Ljava/lang/Object;Lio/reactivex/internal/operators/flowable/a1$a;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TU;",
            "Lio/reactivex/internal/operators/flowable/a1$a<",
            "TT;TU;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 4
    move-result v0

    .line 5
    const-string v1, "Inner queue full?!"

    .line 7
    if-nez v0, :cond_5

    .line 9
    const/4 v0, 0x0

    .line 10
    const/4 v2, 0x1

    .line 11
    invoke-virtual {p0, v0, v2}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_5

    .line 17
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/a1$b;->k:Ljava/util/concurrent/atomic/AtomicLong;

    .line 19
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 22
    move-result-wide v2

    .line 23
    iget-object v0, p2, Lio/reactivex/internal/operators/flowable/a1$a;->f:Lrb/o;

    .line 25
    const-wide/16 v4, 0x0

    .line 27
    cmp-long v4, v2, v4

    .line 29
    if-eqz v4, :cond_2

    .line 31
    if-eqz v0, :cond_0

    .line 33
    invoke-interface {v0}, Lrb/o;->isEmpty()Z

    .line 36
    move-result v4

    .line 37
    if-eqz v4, :cond_2

    .line 39
    :cond_0
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/a1$b;->a:Lorg/reactivestreams/v;

    .line 41
    invoke-interface {v0, p1}, Lorg/reactivestreams/v;->onNext(Ljava/lang/Object;)V

    .line 44
    const-wide v0, 0x7fffffffffffffffL

    .line 49
    cmp-long p1, v2, v0

    .line 51
    if-eqz p1, :cond_1

    .line 53
    iget-object p1, p0, Lio/reactivex/internal/operators/flowable/a1$b;->k:Ljava/util/concurrent/atomic/AtomicLong;

    .line 55
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicLong;->decrementAndGet()J

    .line 58
    :cond_1
    const-wide/16 v0, 0x1

    .line 60
    invoke-virtual {p2, v0, v1}, Lio/reactivex/internal/operators/flowable/a1$a;->a(J)V

    .line 63
    goto :goto_0

    .line 64
    :cond_2
    if-nez v0, :cond_3

    .line 66
    invoke-virtual {p0, p2}, Lio/reactivex/internal/operators/flowable/a1$b;->g(Lio/reactivex/internal/operators/flowable/a1$a;)Lrb/o;

    .line 69
    move-result-object v0

    .line 70
    :cond_3
    invoke-interface {v0, p1}, Lrb/o;->offer(Ljava/lang/Object;)Z

    .line 73
    move-result p1

    .line 74
    if-nez p1, :cond_4

    .line 76
    new-instance p1, Lio/reactivex/exceptions/MissingBackpressureException;

    .line 78
    invoke-direct {p1, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 81
    invoke-virtual {p0, p1}, Lio/reactivex/internal/operators/flowable/a1$b;->onError(Ljava/lang/Throwable;)V

    .line 84
    return-void

    .line 85
    :cond_4
    :goto_0
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 88
    move-result p1

    .line 89
    if-nez p1, :cond_8

    .line 91
    goto :goto_1

    .line 92
    :cond_5
    iget-object v0, p2, Lio/reactivex/internal/operators/flowable/a1$a;->f:Lrb/o;

    .line 94
    if-nez v0, :cond_6

    .line 96
    new-instance v0, Lio/reactivex/internal/queue/b;

    .line 98
    iget v2, p0, Lio/reactivex/internal/operators/flowable/a1$b;->e:I

    .line 100
    invoke-direct {v0, v2}, Lio/reactivex/internal/queue/b;-><init>(I)V

    .line 103
    iput-object v0, p2, Lio/reactivex/internal/operators/flowable/a1$a;->f:Lrb/o;

    .line 105
    :cond_6
    invoke-interface {v0, p1}, Lrb/o;->offer(Ljava/lang/Object;)Z

    .line 108
    move-result p1

    .line 109
    if-nez p1, :cond_7

    .line 111
    new-instance p1, Lio/reactivex/exceptions/MissingBackpressureException;

    .line 113
    invoke-direct {p1, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 116
    invoke-virtual {p0, p1}, Lio/reactivex/internal/operators/flowable/a1$b;->onError(Ljava/lang/Throwable;)V

    .line 119
    return-void

    .line 120
    :cond_7
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 123
    move-result p1

    .line 124
    if-eqz p1, :cond_8

    .line 126
    :goto_1
    return-void

    .line 127
    :cond_8
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/a1$b;->f()V

    .line 130
    return-void
.end method

.method l(Ljava/lang/Object;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TU;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 4
    move-result v0

    .line 5
    const-string v1, "Scalar queue full?!"

    .line 7
    if-nez v0, :cond_5

    .line 9
    const/4 v0, 0x0

    .line 10
    const/4 v2, 0x1

    .line 11
    invoke-virtual {p0, v0, v2}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    .line 14
    move-result v3

    .line 15
    if-eqz v3, :cond_5

    .line 17
    iget-object v3, p0, Lio/reactivex/internal/operators/flowable/a1$b;->k:Ljava/util/concurrent/atomic/AtomicLong;

    .line 19
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 22
    move-result-wide v3

    .line 23
    iget-object v5, p0, Lio/reactivex/internal/operators/flowable/a1$b;->f:Lrb/n;

    .line 25
    const-wide/16 v6, 0x0

    .line 27
    cmp-long v6, v3, v6

    .line 29
    if-eqz v6, :cond_2

    .line 31
    if-eqz v5, :cond_0

    .line 33
    invoke-interface {v5}, Lrb/o;->isEmpty()Z

    .line 36
    move-result v6

    .line 37
    if-eqz v6, :cond_2

    .line 39
    :cond_0
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/a1$b;->a:Lorg/reactivestreams/v;

    .line 41
    invoke-interface {v1, p1}, Lorg/reactivestreams/v;->onNext(Ljava/lang/Object;)V

    .line 44
    const-wide v5, 0x7fffffffffffffffL

    .line 49
    cmp-long p1, v3, v5

    .line 51
    if-eqz p1, :cond_1

    .line 53
    iget-object p1, p0, Lio/reactivex/internal/operators/flowable/a1$b;->k:Ljava/util/concurrent/atomic/AtomicLong;

    .line 55
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicLong;->decrementAndGet()J

    .line 58
    :cond_1
    iget p1, p0, Lio/reactivex/internal/operators/flowable/a1$b;->d:I

    .line 60
    const v1, 0x7fffffff

    .line 63
    if-eq p1, v1, :cond_4

    .line 65
    iget-boolean p1, p0, Lio/reactivex/internal/operators/flowable/a1$b;->i:Z

    .line 67
    if-nez p1, :cond_4

    .line 69
    iget p1, p0, Lio/reactivex/internal/operators/flowable/a1$b;->p:I

    .line 71
    add-int/2addr p1, v2

    .line 72
    iput p1, p0, Lio/reactivex/internal/operators/flowable/a1$b;->p:I

    .line 74
    iget v1, p0, Lio/reactivex/internal/operators/flowable/a1$b;->q:I

    .line 76
    if-ne p1, v1, :cond_4

    .line 78
    iput v0, p0, Lio/reactivex/internal/operators/flowable/a1$b;->p:I

    .line 80
    iget-object p1, p0, Lio/reactivex/internal/operators/flowable/a1$b;->l:Lorg/reactivestreams/w;

    .line 82
    int-to-long v0, v1

    .line 83
    invoke-interface {p1, v0, v1}, Lorg/reactivestreams/w;->request(J)V

    .line 86
    goto :goto_0

    .line 87
    :cond_2
    if-nez v5, :cond_3

    .line 89
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/a1$b;->h()Lrb/o;

    .line 92
    move-result-object v5

    .line 93
    :cond_3
    invoke-interface {v5, p1}, Lrb/o;->offer(Ljava/lang/Object;)Z

    .line 96
    move-result p1

    .line 97
    if-nez p1, :cond_4

    .line 99
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 101
    invoke-direct {p1, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 104
    invoke-virtual {p0, p1}, Lio/reactivex/internal/operators/flowable/a1$b;->onError(Ljava/lang/Throwable;)V

    .line 107
    return-void

    .line 108
    :cond_4
    :goto_0
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 111
    move-result p1

    .line 112
    if-nez p1, :cond_7

    .line 114
    goto :goto_1

    .line 115
    :cond_5
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/a1$b;->h()Lrb/o;

    .line 118
    move-result-object v0

    .line 119
    invoke-interface {v0, p1}, Lrb/o;->offer(Ljava/lang/Object;)Z

    .line 122
    move-result p1

    .line 123
    if-nez p1, :cond_6

    .line 125
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 127
    invoke-direct {p1, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 130
    invoke-virtual {p0, p1}, Lio/reactivex/internal/operators/flowable/a1$b;->onError(Ljava/lang/Throwable;)V

    .line 133
    return-void

    .line 134
    :cond_6
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 137
    move-result p1

    .line 138
    if-eqz p1, :cond_7

    .line 140
    :goto_1
    return-void

    .line 141
    :cond_7
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/a1$b;->f()V

    .line 144
    return-void
.end method

.method public onComplete()V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/internal/operators/flowable/a1$b;->g:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lio/reactivex/internal/operators/flowable/a1$b;->g:Z

    .line 9
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/a1$b;->e()V

    .line 12
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 3

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/internal/operators/flowable/a1$b;->g:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {p1}, Lio/reactivex/plugins/a;->Y(Ljava/lang/Throwable;)V

    .line 8
    return-void

    .line 9
    :cond_0
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/a1$b;->h:Lio/reactivex/internal/util/c;

    .line 11
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    invoke-static {v0, p1}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_2

    .line 20
    const/4 p1, 0x1

    .line 21
    iput-boolean p1, p0, Lio/reactivex/internal/operators/flowable/a1$b;->g:Z

    .line 23
    iget-boolean p1, p0, Lio/reactivex/internal/operators/flowable/a1$b;->c:Z

    .line 25
    if-nez p1, :cond_1

    .line 27
    iget-object p1, p0, Lio/reactivex/internal/operators/flowable/a1$b;->j:Ljava/util/concurrent/atomic/AtomicReference;

    .line 29
    sget-object v0, Lio/reactivex/internal/operators/flowable/a1$b;->t:[Lio/reactivex/internal/operators/flowable/a1$a;

    .line 31
    invoke-virtual {p1, v0}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    move-result-object p1

    .line 35
    check-cast p1, [Lio/reactivex/internal/operators/flowable/a1$a;

    .line 37
    array-length v0, p1

    .line 38
    const/4 v1, 0x0

    .line 39
    :goto_0
    if-ge v1, v0, :cond_1

    .line 41
    aget-object v2, p1, v1

    .line 43
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    invoke-static {v2}, Lio/reactivex/internal/subscriptions/j;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 49
    add-int/lit8 v1, v1, 0x1

    .line 51
    goto :goto_0

    .line 52
    :cond_1
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/a1$b;->e()V

    .line 55
    return-void

    .line 56
    :cond_2
    invoke-static {p1}, Lio/reactivex/plugins/a;->Y(Ljava/lang/Throwable;)V

    .line 59
    return-void
.end method

.method public onNext(Ljava/lang/Object;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/internal/operators/flowable/a1$b;->g:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    :try_start_0
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/a1$b;->b:Lqb/o;

    .line 8
    invoke-interface {v0, p1}, Lqb/o;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    move-result-object p1

    .line 12
    const-string v0, "The mapper returned a null Publisher"

    .line 14
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 17
    check-cast p1, Lorg/reactivestreams/u;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 19
    instance-of v0, p1, Ljava/util/concurrent/Callable;

    .line 21
    if-eqz v0, :cond_2

    .line 23
    :try_start_1
    check-cast p1, Ljava/util/concurrent/Callable;

    .line 25
    invoke-interface {p1}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 28
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 29
    if-eqz p1, :cond_1

    .line 31
    invoke-virtual {p0, p1}, Lio/reactivex/internal/operators/flowable/a1$b;->l(Ljava/lang/Object;)V

    .line 34
    return-void

    .line 35
    :cond_1
    iget p1, p0, Lio/reactivex/internal/operators/flowable/a1$b;->d:I

    .line 37
    const v0, 0x7fffffff

    .line 40
    if-eq p1, v0, :cond_3

    .line 42
    iget-boolean p1, p0, Lio/reactivex/internal/operators/flowable/a1$b;->i:Z

    .line 44
    if-nez p1, :cond_3

    .line 46
    iget p1, p0, Lio/reactivex/internal/operators/flowable/a1$b;->p:I

    .line 48
    add-int/lit8 p1, p1, 0x1

    .line 50
    iput p1, p0, Lio/reactivex/internal/operators/flowable/a1$b;->p:I

    .line 52
    iget v0, p0, Lio/reactivex/internal/operators/flowable/a1$b;->q:I

    .line 54
    if-ne p1, v0, :cond_3

    .line 56
    const/4 p1, 0x0

    .line 57
    iput p1, p0, Lio/reactivex/internal/operators/flowable/a1$b;->p:I

    .line 59
    iget-object p1, p0, Lio/reactivex/internal/operators/flowable/a1$b;->l:Lorg/reactivestreams/w;

    .line 61
    int-to-long v0, v0

    .line 62
    invoke-interface {p1, v0, v1}, Lorg/reactivestreams/w;->request(J)V

    .line 65
    return-void

    .line 66
    :catchall_0
    move-exception p1

    .line 67
    invoke-static {p1}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 70
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/a1$b;->h:Lio/reactivex/internal/util/c;

    .line 72
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    invoke-static {v0, p1}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 78
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/a1$b;->e()V

    .line 81
    return-void

    .line 82
    :cond_2
    new-instance v0, Lio/reactivex/internal/operators/flowable/a1$a;

    .line 84
    iget-wide v1, p0, Lio/reactivex/internal/operators/flowable/a1$b;->m:J

    .line 86
    const-wide/16 v3, 0x1

    .line 88
    add-long/2addr v3, v1

    .line 89
    iput-wide v3, p0, Lio/reactivex/internal/operators/flowable/a1$b;->m:J

    .line 91
    invoke-direct {v0, p0, v1, v2}, Lio/reactivex/internal/operators/flowable/a1$a;-><init>(Lio/reactivex/internal/operators/flowable/a1$b;J)V

    .line 94
    invoke-virtual {p0, v0}, Lio/reactivex/internal/operators/flowable/a1$b;->a(Lio/reactivex/internal/operators/flowable/a1$a;)Z

    .line 97
    move-result v1

    .line 98
    if-eqz v1, :cond_3

    .line 100
    invoke-interface {p1, v0}, Lorg/reactivestreams/u;->subscribe(Lorg/reactivestreams/v;)V

    .line 103
    :cond_3
    :goto_0
    return-void

    .line 104
    :catchall_1
    move-exception p1

    .line 105
    invoke-static {p1}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 108
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/a1$b;->l:Lorg/reactivestreams/w;

    .line 110
    invoke-interface {v0}, Lorg/reactivestreams/w;->cancel()V

    .line 113
    invoke-virtual {p0, p1}, Lio/reactivex/internal/operators/flowable/a1$b;->onError(Ljava/lang/Throwable;)V

    .line 116
    return-void
.end method

.method public onSubscribe(Lorg/reactivestreams/w;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/a1$b;->l:Lorg/reactivestreams/w;

    .line 3
    invoke-static {v0, p1}, Lio/reactivex/internal/subscriptions/j;->k(Lorg/reactivestreams/w;Lorg/reactivestreams/w;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 9
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/a1$b;->l:Lorg/reactivestreams/w;

    .line 11
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/a1$b;->a:Lorg/reactivestreams/v;

    .line 13
    invoke-interface {v0, p0}, Lorg/reactivestreams/v;->onSubscribe(Lorg/reactivestreams/w;)V

    .line 16
    iget-boolean v0, p0, Lio/reactivex/internal/operators/flowable/a1$b;->i:Z

    .line 18
    if-nez v0, :cond_1

    .line 20
    iget v0, p0, Lio/reactivex/internal/operators/flowable/a1$b;->d:I

    .line 22
    const v1, 0x7fffffff

    .line 25
    if-ne v0, v1, :cond_0

    .line 27
    const-wide v0, 0x7fffffffffffffffL

    .line 32
    invoke-interface {p1, v0, v1}, Lorg/reactivestreams/w;->request(J)V

    .line 35
    return-void

    .line 36
    :cond_0
    int-to-long v0, v0

    .line 37
    invoke-interface {p1, v0, v1}, Lorg/reactivestreams/w;->request(J)V

    .line 40
    :cond_1
    return-void
.end method

.method public request(J)V
    .locals 1

    .prologue
    .line 1
    invoke-static {p1, p2}, Lio/reactivex/internal/subscriptions/j;->j(J)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/a1$b;->k:Ljava/util/concurrent/atomic/AtomicLong;

    .line 9
    invoke-static {v0, p1, p2}, Lio/reactivex/internal/util/d;->a(Ljava/util/concurrent/atomic/AtomicLong;J)J

    .line 12
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/a1$b;->e()V

    .line 15
    :cond_0
    return-void
.end method

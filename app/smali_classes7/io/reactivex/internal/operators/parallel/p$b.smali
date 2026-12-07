.class final Lio/reactivex/internal/operators/parallel/p$b;
.super Ljava/util/concurrent/atomic/AtomicInteger;
.source "ParallelSortedJoin.java"

# interfaces
.implements Lorg/reactivestreams/w;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/reactivex/internal/operators/parallel/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/util/concurrent/atomic/AtomicInteger;",
        "Lorg/reactivestreams/w;"
    }
.end annotation


# static fields
.field private static final j:J = 0x30527af9756114d9L


# instance fields
.field final a:Lorg/reactivestreams/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lorg/reactivestreams/v<",
            "-TT;>;"
        }
    .end annotation
.end field

.field final b:[Lio/reactivex/internal/operators/parallel/p$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lio/reactivex/internal/operators/parallel/p$a<",
            "TT;>;"
        }
    .end annotation
.end field

.field final c:[Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation
.end field

.field final d:[I

.field final e:Ljava/util/Comparator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Comparator<",
            "-TT;>;"
        }
    .end annotation
.end field

.field final f:Ljava/util/concurrent/atomic/AtomicLong;

.field volatile g:Z

.field final h:Ljava/util/concurrent/atomic/AtomicInteger;

.field final i:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Ljava/lang/Throwable;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lorg/reactivestreams/v;ILjava/util/Comparator;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/v<",
            "-TT;>;I",
            "Ljava/util/Comparator<",
            "-TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 4
    new-instance v0, Ljava/util/concurrent/atomic/AtomicLong;

    .line 6
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicLong;-><init>()V

    .line 9
    iput-object v0, p0, Lio/reactivex/internal/operators/parallel/p$b;->f:Ljava/util/concurrent/atomic/AtomicLong;

    .line 11
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 13
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 16
    iput-object v0, p0, Lio/reactivex/internal/operators/parallel/p$b;->h:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 18
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 20
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 23
    iput-object v0, p0, Lio/reactivex/internal/operators/parallel/p$b;->i:Ljava/util/concurrent/atomic/AtomicReference;

    .line 25
    iput-object p1, p0, Lio/reactivex/internal/operators/parallel/p$b;->a:Lorg/reactivestreams/v;

    .line 27
    iput-object p3, p0, Lio/reactivex/internal/operators/parallel/p$b;->e:Ljava/util/Comparator;

    .line 29
    new-array p1, p2, [Lio/reactivex/internal/operators/parallel/p$a;

    .line 31
    const/4 p3, 0x0

    .line 32
    :goto_0
    if-ge p3, p2, :cond_0

    .line 34
    new-instance v0, Lio/reactivex/internal/operators/parallel/p$a;

    .line 36
    invoke-direct {v0, p0, p3}, Lio/reactivex/internal/operators/parallel/p$a;-><init>(Lio/reactivex/internal/operators/parallel/p$b;I)V

    .line 39
    aput-object v0, p1, p3

    .line 41
    add-int/lit8 p3, p3, 0x1

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    iput-object p1, p0, Lio/reactivex/internal/operators/parallel/p$b;->b:[Lio/reactivex/internal/operators/parallel/p$a;

    .line 46
    new-array p1, p2, [Ljava/util/List;

    .line 48
    iput-object p1, p0, Lio/reactivex/internal/operators/parallel/p$b;->c:[Ljava/util/List;

    .line 50
    new-array p1, p2, [I

    .line 52
    iput-object p1, p0, Lio/reactivex/internal/operators/parallel/p$b;->d:[I

    .line 54
    iget-object p1, p0, Lio/reactivex/internal/operators/parallel/p$b;->h:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 56
    invoke-virtual {p1, p2}, Ljava/util/concurrent/atomic/AtomicInteger;->lazySet(I)V

    .line 59
    return-void
.end method


# virtual methods
.method a()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/parallel/p$b;->b:[Lio/reactivex/internal/operators/parallel/p$a;

    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    if-ge v2, v1, :cond_0

    .line 7
    aget-object v3, v0, v2

    .line 9
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    invoke-static {v3}, Lio/reactivex/internal/subscriptions/j;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 15
    add-int/lit8 v2, v2, 0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    return-void
.end method

.method b()V
    .locals 19

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    goto/16 :goto_7

    .line 11
    :cond_0
    iget-object v2, v1, Lio/reactivex/internal/operators/parallel/p$b;->a:Lorg/reactivestreams/v;

    .line 13
    iget-object v3, v1, Lio/reactivex/internal/operators/parallel/p$b;->c:[Ljava/util/List;

    .line 15
    iget-object v0, v1, Lio/reactivex/internal/operators/parallel/p$b;->d:[I

    .line 17
    array-length v4, v0

    .line 18
    const/4 v6, 0x1

    .line 19
    :goto_0
    iget-object v7, v1, Lio/reactivex/internal/operators/parallel/p$b;->f:Ljava/util/concurrent/atomic/AtomicLong;

    .line 21
    invoke-virtual {v7}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 24
    move-result-wide v7

    .line 25
    const-wide/16 v11, 0x0

    .line 27
    :goto_1
    cmp-long v13, v11, v7

    .line 29
    const/4 v14, 0x0

    .line 30
    const/4 v15, 0x0

    .line 31
    if-eqz v13, :cond_8

    .line 33
    iget-boolean v13, v1, Lio/reactivex/internal/operators/parallel/p$b;->g:Z

    .line 35
    if-eqz v13, :cond_1

    .line 37
    invoke-static {v3, v15}, Ljava/util/Arrays;->fill([Ljava/lang/Object;Ljava/lang/Object;)V

    .line 40
    return-void

    .line 41
    :cond_1
    iget-object v13, v1, Lio/reactivex/internal/operators/parallel/p$b;->i:Ljava/util/concurrent/atomic/AtomicReference;

    .line 43
    invoke-virtual {v13}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 46
    move-result-object v13

    .line 47
    check-cast v13, Ljava/lang/Throwable;

    .line 49
    if-eqz v13, :cond_2

    .line 51
    invoke-virtual {v1}, Lio/reactivex/internal/operators/parallel/p$b;->a()V

    .line 54
    invoke-static {v3, v15}, Ljava/util/Arrays;->fill([Ljava/lang/Object;Ljava/lang/Object;)V

    .line 57
    invoke-interface {v2, v13}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V

    .line 60
    return-void

    .line 61
    :cond_2
    const/4 v13, -0x1

    .line 62
    move-object v5, v15

    .line 63
    const/16 v16, 0x1

    .line 65
    :goto_2
    if-ge v14, v4, :cond_6

    .line 67
    const-wide/16 v17, 0x0

    .line 69
    aget-object v9, v3, v14

    .line 71
    aget v10, v0, v14

    .line 73
    invoke-interface {v9}, Ljava/util/List;->size()I

    .line 76
    move-result v15

    .line 77
    if-eq v15, v10, :cond_5

    .line 79
    if-nez v5, :cond_3

    .line 81
    invoke-interface {v9, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 84
    move-result-object v5

    .line 85
    :goto_3
    move v13, v14

    .line 86
    goto :goto_4

    .line 87
    :cond_3
    invoke-interface {v9, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 90
    move-result-object v9

    .line 91
    :try_start_0
    iget-object v10, v1, Lio/reactivex/internal/operators/parallel/p$b;->e:Ljava/util/Comparator;

    .line 93
    invoke-interface {v10, v5, v9}, Ljava/util/Comparator;->compare(Ljava/lang/Object;Ljava/lang/Object;)I

    .line 96
    move-result v10
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 97
    if-lez v10, :cond_5

    .line 99
    move-object v5, v9

    .line 100
    goto :goto_3

    .line 101
    :catchall_0
    move-exception v0

    .line 102
    invoke-static {v0}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 105
    invoke-virtual {v1}, Lio/reactivex/internal/operators/parallel/p$b;->a()V

    .line 108
    const/4 v4, 0x0

    .line 109
    invoke-static {v3, v4}, Ljava/util/Arrays;->fill([Ljava/lang/Object;Ljava/lang/Object;)V

    .line 112
    iget-object v3, v1, Lio/reactivex/internal/operators/parallel/p$b;->i:Ljava/util/concurrent/atomic/AtomicReference;

    .line 114
    invoke-static {v3, v4, v0}, Landroidx/compose/animation/core/a2;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 117
    move-result v3

    .line 118
    if-nez v3, :cond_4

    .line 120
    invoke-static {v0}, Lio/reactivex/plugins/a;->Y(Ljava/lang/Throwable;)V

    .line 123
    :cond_4
    iget-object v0, v1, Lio/reactivex/internal/operators/parallel/p$b;->i:Ljava/util/concurrent/atomic/AtomicReference;

    .line 125
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 128
    move-result-object v0

    .line 129
    check-cast v0, Ljava/lang/Throwable;

    .line 131
    invoke-interface {v2, v0}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V

    .line 134
    return-void

    .line 135
    :cond_5
    :goto_4
    add-int/lit8 v14, v14, 0x1

    .line 137
    const/4 v15, 0x0

    .line 138
    goto :goto_2

    .line 139
    :cond_6
    const-wide/16 v17, 0x0

    .line 141
    if-nez v5, :cond_7

    .line 143
    const/4 v9, 0x0

    .line 144
    invoke-static {v3, v9}, Ljava/util/Arrays;->fill([Ljava/lang/Object;Ljava/lang/Object;)V

    .line 147
    invoke-interface {v2}, Lorg/reactivestreams/v;->onComplete()V

    .line 150
    return-void

    .line 151
    :cond_7
    invoke-interface {v2, v5}, Lorg/reactivestreams/v;->onNext(Ljava/lang/Object;)V

    .line 154
    aget v5, v0, v13

    .line 156
    add-int/lit8 v5, v5, 0x1

    .line 158
    aput v5, v0, v13

    .line 160
    const-wide/16 v9, 0x1

    .line 162
    add-long/2addr v11, v9

    .line 163
    goto/16 :goto_1

    .line 165
    :cond_8
    const/16 v16, 0x1

    .line 167
    const-wide/16 v17, 0x0

    .line 169
    if-nez v13, :cond_d

    .line 171
    iget-boolean v5, v1, Lio/reactivex/internal/operators/parallel/p$b;->g:Z

    .line 173
    if-eqz v5, :cond_9

    .line 175
    const/4 v9, 0x0

    .line 176
    invoke-static {v3, v9}, Ljava/util/Arrays;->fill([Ljava/lang/Object;Ljava/lang/Object;)V

    .line 179
    return-void

    .line 180
    :cond_9
    const/4 v9, 0x0

    .line 181
    iget-object v5, v1, Lio/reactivex/internal/operators/parallel/p$b;->i:Ljava/util/concurrent/atomic/AtomicReference;

    .line 183
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 186
    move-result-object v5

    .line 187
    check-cast v5, Ljava/lang/Throwable;

    .line 189
    if-eqz v5, :cond_a

    .line 191
    invoke-virtual {v1}, Lio/reactivex/internal/operators/parallel/p$b;->a()V

    .line 194
    invoke-static {v3, v9}, Ljava/util/Arrays;->fill([Ljava/lang/Object;Ljava/lang/Object;)V

    .line 197
    invoke-interface {v2, v5}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V

    .line 200
    return-void

    .line 201
    :cond_a
    :goto_5
    if-ge v14, v4, :cond_c

    .line 203
    aget v5, v0, v14

    .line 205
    aget-object v9, v3, v14

    .line 207
    invoke-interface {v9}, Ljava/util/List;->size()I

    .line 210
    move-result v9

    .line 211
    if-eq v5, v9, :cond_b

    .line 213
    goto :goto_6

    .line 214
    :cond_b
    add-int/lit8 v14, v14, 0x1

    .line 216
    goto :goto_5

    .line 217
    :cond_c
    const/4 v9, 0x0

    .line 218
    invoke-static {v3, v9}, Ljava/util/Arrays;->fill([Ljava/lang/Object;Ljava/lang/Object;)V

    .line 221
    invoke-interface {v2}, Lorg/reactivestreams/v;->onComplete()V

    .line 224
    return-void

    .line 225
    :cond_d
    :goto_6
    cmp-long v5, v11, v17

    .line 227
    if-eqz v5, :cond_e

    .line 229
    const-wide v9, 0x7fffffffffffffffL

    .line 234
    cmp-long v5, v7, v9

    .line 236
    if-eqz v5, :cond_e

    .line 238
    iget-object v5, v1, Lio/reactivex/internal/operators/parallel/p$b;->f:Ljava/util/concurrent/atomic/AtomicLong;

    .line 240
    neg-long v7, v11

    .line 241
    invoke-virtual {v5, v7, v8}, Ljava/util/concurrent/atomic/AtomicLong;->addAndGet(J)J

    .line 244
    :cond_e
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 247
    move-result v5

    .line 248
    if-ne v5, v6, :cond_f

    .line 250
    neg-int v5, v6

    .line 251
    invoke-virtual {v1, v5}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 254
    move-result v5

    .line 255
    if-nez v5, :cond_f

    .line 257
    :goto_7
    return-void

    .line 258
    :cond_f
    move v6, v5

    .line 259
    goto/16 :goto_0
.end method

.method c(Ljava/lang/Throwable;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/parallel/p$b;->i:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1, p1}, Landroidx/compose/animation/core/a2;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 10
    invoke-virtual {p0}, Lio/reactivex/internal/operators/parallel/p$b;->b()V

    .line 13
    return-void

    .line 14
    :cond_0
    iget-object v0, p0, Lio/reactivex/internal/operators/parallel/p$b;->i:Ljava/util/concurrent/atomic/AtomicReference;

    .line 16
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 19
    move-result-object v0

    .line 20
    if-eq p1, v0, :cond_1

    .line 22
    invoke-static {p1}, Lio/reactivex/plugins/a;->Y(Ljava/lang/Throwable;)V

    .line 25
    :cond_1
    return-void
.end method

.method public cancel()V
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/internal/operators/parallel/p$b;->g:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lio/reactivex/internal/operators/parallel/p$b;->g:Z

    .line 8
    invoke-virtual {p0}, Lio/reactivex/internal/operators/parallel/p$b;->a()V

    .line 11
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 17
    iget-object v0, p0, Lio/reactivex/internal/operators/parallel/p$b;->c:[Ljava/util/List;

    .line 19
    const/4 v1, 0x0

    .line 20
    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([Ljava/lang/Object;Ljava/lang/Object;)V

    .line 23
    :cond_0
    return-void
.end method

.method d(Ljava/util/List;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "TT;>;I)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/parallel/p$b;->c:[Ljava/util/List;

    .line 3
    aput-object p1, v0, p2

    .line 5
    iget-object p1, p0, Lio/reactivex/internal/operators/parallel/p$b;->h:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 7
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 10
    move-result p1

    .line 11
    if-nez p1, :cond_0

    .line 13
    invoke-virtual {p0}, Lio/reactivex/internal/operators/parallel/p$b;->b()V

    .line 16
    :cond_0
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
    iget-object v0, p0, Lio/reactivex/internal/operators/parallel/p$b;->f:Ljava/util/concurrent/atomic/AtomicLong;

    .line 9
    invoke-static {v0, p1, p2}, Lio/reactivex/internal/util/d;->a(Ljava/util/concurrent/atomic/AtomicLong;J)J

    .line 12
    iget-object p1, p0, Lio/reactivex/internal/operators/parallel/p$b;->h:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 14
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 17
    move-result p1

    .line 18
    if-nez p1, :cond_0

    .line 20
    invoke-virtual {p0}, Lio/reactivex/internal/operators/parallel/p$b;->b()V

    .line 23
    :cond_0
    return-void
.end method

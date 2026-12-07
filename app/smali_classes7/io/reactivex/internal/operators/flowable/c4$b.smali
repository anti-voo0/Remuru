.class final Lio/reactivex/internal/operators/flowable/c4$b;
.super Ljava/util/concurrent/atomic/AtomicInteger;
.source "FlowableSwitchMap.java"

# interfaces
.implements Lio/reactivex/q;
.implements Lorg/reactivestreams/w;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/reactivex/internal/operators/flowable/c4;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/util/concurrent/atomic/AtomicInteger;",
        "Lio/reactivex/q<",
        "TT;>;",
        "Lorg/reactivestreams/w;"
    }
.end annotation


# static fields
.field private static final l:J = -0x3072c973d405526bL

.field static final m:Lio/reactivex/internal/operators/flowable/c4$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/internal/operators/flowable/c4$a<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field final a:Lorg/reactivestreams/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lorg/reactivestreams/v<",
            "-TR;>;"
        }
    .end annotation
.end field

.field final b:Lqb/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/o<",
            "-TT;+",
            "Lorg/reactivestreams/u<",
            "+TR;>;>;"
        }
    .end annotation
.end field

.field final c:I

.field final d:Z

.field volatile e:Z

.field final f:Lio/reactivex/internal/util/c;

.field volatile g:Z

.field h:Lorg/reactivestreams/w;

.field final i:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Lio/reactivex/internal/operators/flowable/c4$a<",
            "TT;TR;>;>;"
        }
    .end annotation
.end field

.field final j:Ljava/util/concurrent/atomic/AtomicLong;

.field volatile k:J


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/flowable/c4$a;

    .line 3
    const-wide/16 v1, -0x1

    .line 5
    const/4 v3, 0x1

    .line 6
    const/4 v4, 0x0

    .line 7
    invoke-direct {v0, v4, v1, v2, v3}, Lio/reactivex/internal/operators/flowable/c4$a;-><init>(Lio/reactivex/internal/operators/flowable/c4$b;JI)V

    .line 10
    sput-object v0, Lio/reactivex/internal/operators/flowable/c4$b;->m:Lio/reactivex/internal/operators/flowable/c4$a;

    .line 12
    invoke-static {v0}, Lio/reactivex/internal/subscriptions/j;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 15
    return-void
.end method

.method constructor <init>(Lorg/reactivestreams/v;Lqb/o;IZ)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/v<",
            "-TR;>;",
            "Lqb/o<",
            "-TT;+",
            "Lorg/reactivestreams/u<",
            "+TR;>;>;IZ)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 4
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 6
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 9
    iput-object v0, p0, Lio/reactivex/internal/operators/flowable/c4$b;->i:Ljava/util/concurrent/atomic/AtomicReference;

    .line 11
    new-instance v0, Ljava/util/concurrent/atomic/AtomicLong;

    .line 13
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicLong;-><init>()V

    .line 16
    iput-object v0, p0, Lio/reactivex/internal/operators/flowable/c4$b;->j:Ljava/util/concurrent/atomic/AtomicLong;

    .line 18
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/c4$b;->a:Lorg/reactivestreams/v;

    .line 20
    iput-object p2, p0, Lio/reactivex/internal/operators/flowable/c4$b;->b:Lqb/o;

    .line 22
    iput p3, p0, Lio/reactivex/internal/operators/flowable/c4$b;->c:I

    .line 24
    iput-boolean p4, p0, Lio/reactivex/internal/operators/flowable/c4$b;->d:Z

    .line 26
    new-instance p1, Lio/reactivex/internal/util/c;

    .line 28
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 31
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/c4$b;->f:Lio/reactivex/internal/util/c;

    .line 33
    return-void
.end method


# virtual methods
.method a()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/c4$b;->i:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lio/reactivex/internal/operators/flowable/c4$a;

    .line 9
    sget-object v1, Lio/reactivex/internal/operators/flowable/c4$b;->m:Lio/reactivex/internal/operators/flowable/c4$a;

    .line 11
    if-eq v0, v1, :cond_0

    .line 13
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/c4$b;->i:Ljava/util/concurrent/atomic/AtomicReference;

    .line 15
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lio/reactivex/internal/operators/flowable/c4$a;

    .line 21
    if-eq v0, v1, :cond_0

    .line 23
    if-eqz v0, :cond_0

    .line 25
    invoke-static {v0}, Lio/reactivex/internal/subscriptions/j;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 28
    :cond_0
    return-void
.end method

.method b()V
    .locals 17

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
    iget-object v2, v1, Lio/reactivex/internal/operators/flowable/c4$b;->a:Lorg/reactivestreams/v;

    .line 13
    const/4 v4, 0x1

    .line 14
    :cond_1
    :goto_0
    iget-boolean v0, v1, Lio/reactivex/internal/operators/flowable/c4$b;->g:Z

    .line 16
    if-eqz v0, :cond_2

    .line 18
    goto/16 :goto_7

    .line 20
    :cond_2
    iget-boolean v0, v1, Lio/reactivex/internal/operators/flowable/c4$b;->e:Z

    .line 22
    if-eqz v0, :cond_6

    .line 24
    iget-boolean v0, v1, Lio/reactivex/internal/operators/flowable/c4$b;->d:Z

    .line 26
    if-eqz v0, :cond_4

    .line 28
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/c4$b;->i:Ljava/util/concurrent/atomic/AtomicReference;

    .line 30
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 33
    move-result-object v0

    .line 34
    if-nez v0, :cond_6

    .line 36
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/c4$b;->f:Lio/reactivex/internal/util/c;

    .line 38
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Ljava/lang/Throwable;

    .line 44
    if-eqz v0, :cond_3

    .line 46
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/c4$b;->f:Lio/reactivex/internal/util/c;

    .line 48
    invoke-static {v0, v0, v2}, Lio/reactivex/internal/operators/flowable/n;->a(Lio/reactivex/internal/util/c;Lio/reactivex/internal/util/c;Lorg/reactivestreams/v;)V

    .line 51
    goto/16 :goto_7

    .line 53
    :cond_3
    invoke-interface {v2}, Lorg/reactivestreams/v;->onComplete()V

    .line 56
    goto/16 :goto_7

    .line 58
    :cond_4
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/c4$b;->f:Lio/reactivex/internal/util/c;

    .line 60
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 63
    move-result-object v0

    .line 64
    check-cast v0, Ljava/lang/Throwable;

    .line 66
    if-eqz v0, :cond_5

    .line 68
    invoke-virtual {v1}, Lio/reactivex/internal/operators/flowable/c4$b;->a()V

    .line 71
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/c4$b;->f:Lio/reactivex/internal/util/c;

    .line 73
    invoke-static {v0, v0, v2}, Lio/reactivex/internal/operators/flowable/n;->a(Lio/reactivex/internal/util/c;Lio/reactivex/internal/util/c;Lorg/reactivestreams/v;)V

    .line 76
    return-void

    .line 77
    :cond_5
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/c4$b;->i:Ljava/util/concurrent/atomic/AtomicReference;

    .line 79
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 82
    move-result-object v0

    .line 83
    if-nez v0, :cond_6

    .line 85
    invoke-interface {v2}, Lorg/reactivestreams/v;->onComplete()V

    .line 88
    return-void

    .line 89
    :cond_6
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/c4$b;->i:Ljava/util/concurrent/atomic/AtomicReference;

    .line 91
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 94
    move-result-object v0

    .line 95
    move-object v5, v0

    .line 96
    check-cast v5, Lio/reactivex/internal/operators/flowable/c4$a;

    .line 98
    const/4 v6, 0x0

    .line 99
    if-eqz v5, :cond_7

    .line 101
    iget-object v0, v5, Lio/reactivex/internal/operators/flowable/c4$a;->d:Lrb/o;

    .line 103
    move-object v7, v0

    .line 104
    goto :goto_1

    .line 105
    :cond_7
    move-object v7, v6

    .line 106
    :goto_1
    if-eqz v7, :cond_15

    .line 108
    iget-boolean v0, v5, Lio/reactivex/internal/operators/flowable/c4$a;->e:Z

    .line 110
    if-eqz v0, :cond_a

    .line 112
    iget-boolean v0, v1, Lio/reactivex/internal/operators/flowable/c4$b;->d:Z

    .line 114
    if-nez v0, :cond_9

    .line 116
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/c4$b;->f:Lio/reactivex/internal/util/c;

    .line 118
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 121
    move-result-object v0

    .line 122
    check-cast v0, Ljava/lang/Throwable;

    .line 124
    if-eqz v0, :cond_8

    .line 126
    invoke-virtual {v1}, Lio/reactivex/internal/operators/flowable/c4$b;->a()V

    .line 129
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/c4$b;->f:Lio/reactivex/internal/util/c;

    .line 131
    invoke-static {v0, v0, v2}, Lio/reactivex/internal/operators/flowable/n;->a(Lio/reactivex/internal/util/c;Lio/reactivex/internal/util/c;Lorg/reactivestreams/v;)V

    .line 134
    return-void

    .line 135
    :cond_8
    invoke-interface {v7}, Lrb/o;->isEmpty()Z

    .line 138
    move-result v0

    .line 139
    if-eqz v0, :cond_a

    .line 141
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/c4$b;->i:Ljava/util/concurrent/atomic/AtomicReference;

    .line 143
    invoke-static {v0, v5, v6}, Landroidx/compose/animation/core/a2;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 146
    goto/16 :goto_0

    .line 148
    :cond_9
    invoke-interface {v7}, Lrb/o;->isEmpty()Z

    .line 151
    move-result v0

    .line 152
    if-eqz v0, :cond_a

    .line 154
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/c4$b;->i:Ljava/util/concurrent/atomic/AtomicReference;

    .line 156
    invoke-static {v0, v5, v6}, Landroidx/compose/animation/core/a2;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 159
    goto/16 :goto_0

    .line 161
    :cond_a
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/c4$b;->j:Ljava/util/concurrent/atomic/AtomicLong;

    .line 163
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 166
    move-result-wide v8

    .line 167
    const-wide/16 v10, 0x0

    .line 169
    move-wide v12, v10

    .line 170
    :goto_2
    cmp-long v0, v12, v8

    .line 172
    const/4 v14, 0x0

    .line 173
    if-eqz v0, :cond_12

    .line 175
    iget-boolean v0, v1, Lio/reactivex/internal/operators/flowable/c4$b;->g:Z

    .line 177
    if-eqz v0, :cond_b

    .line 179
    goto/16 :goto_7

    .line 181
    :cond_b
    iget-boolean v0, v5, Lio/reactivex/internal/operators/flowable/c4$a;->e:Z

    .line 183
    :try_start_0
    invoke-interface {v7}, Lrb/o;->poll()Ljava/lang/Object;

    .line 186
    move-result-object v15
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 187
    goto :goto_3

    .line 188
    :catchall_0
    move-exception v0

    .line 189
    invoke-static {v0}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 192
    invoke-static {v5}, Lio/reactivex/internal/subscriptions/j;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 195
    iget-object v15, v1, Lio/reactivex/internal/operators/flowable/c4$b;->f:Lio/reactivex/internal/util/c;

    .line 197
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 200
    invoke-static {v15, v0}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 203
    move-object v15, v6

    .line 204
    const/4 v0, 0x1

    .line 205
    :goto_3
    if-nez v15, :cond_c

    .line 207
    const/16 v16, 0x1

    .line 209
    goto :goto_4

    .line 210
    :cond_c
    move/from16 v16, v14

    .line 212
    :goto_4
    iget-object v3, v1, Lio/reactivex/internal/operators/flowable/c4$b;->i:Ljava/util/concurrent/atomic/AtomicReference;

    .line 214
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 217
    move-result-object v3

    .line 218
    if-eq v5, v3, :cond_d

    .line 220
    :goto_5
    const/4 v14, 0x1

    .line 221
    goto :goto_6

    .line 222
    :cond_d
    if-eqz v0, :cond_10

    .line 224
    iget-boolean v0, v1, Lio/reactivex/internal/operators/flowable/c4$b;->d:Z

    .line 226
    if-nez v0, :cond_f

    .line 228
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/c4$b;->f:Lio/reactivex/internal/util/c;

    .line 230
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 233
    move-result-object v0

    .line 234
    check-cast v0, Ljava/lang/Throwable;

    .line 236
    if-eqz v0, :cond_e

    .line 238
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/c4$b;->f:Lio/reactivex/internal/util/c;

    .line 240
    invoke-static {v0, v0, v2}, Lio/reactivex/internal/operators/flowable/n;->a(Lio/reactivex/internal/util/c;Lio/reactivex/internal/util/c;Lorg/reactivestreams/v;)V

    .line 243
    return-void

    .line 244
    :cond_e
    if-eqz v16, :cond_10

    .line 246
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/c4$b;->i:Ljava/util/concurrent/atomic/AtomicReference;

    .line 248
    invoke-static {v0, v5, v6}, Landroidx/compose/animation/core/a2;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 251
    goto :goto_5

    .line 252
    :cond_f
    if-eqz v16, :cond_10

    .line 254
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/c4$b;->i:Ljava/util/concurrent/atomic/AtomicReference;

    .line 256
    invoke-static {v0, v5, v6}, Landroidx/compose/animation/core/a2;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 259
    goto :goto_5

    .line 260
    :cond_10
    if-eqz v16, :cond_11

    .line 262
    goto :goto_6

    .line 263
    :cond_11
    invoke-interface {v2, v15}, Lorg/reactivestreams/v;->onNext(Ljava/lang/Object;)V

    .line 266
    const-wide/16 v14, 0x1

    .line 268
    add-long/2addr v12, v14

    .line 269
    goto :goto_2

    .line 270
    :cond_12
    :goto_6
    cmp-long v0, v12, v10

    .line 272
    if-eqz v0, :cond_14

    .line 274
    iget-boolean v0, v1, Lio/reactivex/internal/operators/flowable/c4$b;->g:Z

    .line 276
    if-nez v0, :cond_14

    .line 278
    const-wide v6, 0x7fffffffffffffffL

    .line 283
    cmp-long v0, v8, v6

    .line 285
    if-eqz v0, :cond_13

    .line 287
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/c4$b;->j:Ljava/util/concurrent/atomic/AtomicLong;

    .line 289
    neg-long v6, v12

    .line 290
    invoke-virtual {v0, v6, v7}, Ljava/util/concurrent/atomic/AtomicLong;->addAndGet(J)J

    .line 293
    :cond_13
    invoke-virtual {v5, v12, v13}, Lio/reactivex/internal/operators/flowable/c4$a;->b(J)V

    .line 296
    :cond_14
    if-eqz v14, :cond_15

    .line 298
    goto/16 :goto_0

    .line 300
    :cond_15
    neg-int v0, v4

    .line 301
    invoke-virtual {v1, v0}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 304
    move-result v4

    .line 305
    if-nez v4, :cond_1

    .line 307
    :goto_7
    return-void
.end method

.method public cancel()V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/internal/operators/flowable/c4$b;->g:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lio/reactivex/internal/operators/flowable/c4$b;->g:Z

    .line 8
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/c4$b;->h:Lorg/reactivestreams/w;

    .line 10
    invoke-interface {v0}, Lorg/reactivestreams/w;->cancel()V

    .line 13
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/c4$b;->a()V

    .line 16
    :cond_0
    return-void
.end method

.method public onComplete()V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/internal/operators/flowable/c4$b;->e:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lio/reactivex/internal/operators/flowable/c4$b;->e:Z

    .line 9
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/c4$b;->b()V

    .line 12
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/internal/operators/flowable/c4$b;->e:Z

    .line 3
    if-nez v0, :cond_1

    .line 5
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/c4$b;->f:Lio/reactivex/internal/util/c;

    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {v0, p1}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_1

    .line 16
    iget-boolean p1, p0, Lio/reactivex/internal/operators/flowable/c4$b;->d:Z

    .line 18
    if-nez p1, :cond_0

    .line 20
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/c4$b;->a()V

    .line 23
    :cond_0
    const/4 p1, 0x1

    .line 24
    iput-boolean p1, p0, Lio/reactivex/internal/operators/flowable/c4$b;->e:Z

    .line 26
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/c4$b;->b()V

    .line 29
    return-void

    .line 30
    :cond_1
    invoke-static {p1}, Lio/reactivex/plugins/a;->Y(Ljava/lang/Throwable;)V

    .line 33
    return-void
.end method

.method public onNext(Ljava/lang/Object;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/internal/operators/flowable/c4$b;->e:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-wide v0, p0, Lio/reactivex/internal/operators/flowable/c4$b;->k:J

    .line 8
    const-wide/16 v2, 0x1

    .line 10
    add-long/2addr v0, v2

    .line 11
    iput-wide v0, p0, Lio/reactivex/internal/operators/flowable/c4$b;->k:J

    .line 13
    iget-object v2, p0, Lio/reactivex/internal/operators/flowable/c4$b;->i:Ljava/util/concurrent/atomic/AtomicReference;

    .line 15
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 18
    move-result-object v2

    .line 19
    check-cast v2, Lio/reactivex/internal/operators/flowable/c4$a;

    .line 21
    if-eqz v2, :cond_1

    .line 23
    invoke-static {v2}, Lio/reactivex/internal/subscriptions/j;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 26
    :cond_1
    :try_start_0
    iget-object v2, p0, Lio/reactivex/internal/operators/flowable/c4$b;->b:Lqb/o;

    .line 28
    invoke-interface {v2, p1}, Lqb/o;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    move-result-object p1

    .line 32
    const-string v2, "The publisher returned is null"

    .line 34
    invoke-static {p1, v2}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 37
    check-cast p1, Lorg/reactivestreams/u;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    new-instance v2, Lio/reactivex/internal/operators/flowable/c4$a;

    .line 41
    iget v3, p0, Lio/reactivex/internal/operators/flowable/c4$b;->c:I

    .line 43
    invoke-direct {v2, p0, v0, v1, v3}, Lio/reactivex/internal/operators/flowable/c4$a;-><init>(Lio/reactivex/internal/operators/flowable/c4$b;JI)V

    .line 46
    :cond_2
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/c4$b;->i:Ljava/util/concurrent/atomic/AtomicReference;

    .line 48
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 51
    move-result-object v0

    .line 52
    check-cast v0, Lio/reactivex/internal/operators/flowable/c4$a;

    .line 54
    sget-object v1, Lio/reactivex/internal/operators/flowable/c4$b;->m:Lio/reactivex/internal/operators/flowable/c4$a;

    .line 56
    if-ne v0, v1, :cond_3

    .line 58
    :goto_0
    return-void

    .line 59
    :cond_3
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/c4$b;->i:Ljava/util/concurrent/atomic/AtomicReference;

    .line 61
    invoke-static {v1, v0, v2}, Landroidx/compose/animation/core/a2;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 64
    move-result v0

    .line 65
    if-eqz v0, :cond_2

    .line 67
    invoke-interface {p1, v2}, Lorg/reactivestreams/u;->subscribe(Lorg/reactivestreams/v;)V

    .line 70
    return-void

    .line 71
    :catchall_0
    move-exception p1

    .line 72
    invoke-static {p1}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 75
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/c4$b;->h:Lorg/reactivestreams/w;

    .line 77
    invoke-interface {v0}, Lorg/reactivestreams/w;->cancel()V

    .line 80
    invoke-virtual {p0, p1}, Lio/reactivex/internal/operators/flowable/c4$b;->onError(Ljava/lang/Throwable;)V

    .line 83
    return-void
.end method

.method public onSubscribe(Lorg/reactivestreams/w;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/c4$b;->h:Lorg/reactivestreams/w;

    .line 3
    invoke-static {v0, p1}, Lio/reactivex/internal/subscriptions/j;->k(Lorg/reactivestreams/w;Lorg/reactivestreams/w;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/c4$b;->h:Lorg/reactivestreams/w;

    .line 11
    iget-object p1, p0, Lio/reactivex/internal/operators/flowable/c4$b;->a:Lorg/reactivestreams/v;

    .line 13
    invoke-interface {p1, p0}, Lorg/reactivestreams/v;->onSubscribe(Lorg/reactivestreams/w;)V

    .line 16
    :cond_0
    return-void
.end method

.method public request(J)V
    .locals 2

    .prologue
    .line 1
    invoke-static {p1, p2}, Lio/reactivex/internal/subscriptions/j;->j(J)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/c4$b;->j:Ljava/util/concurrent/atomic/AtomicLong;

    .line 9
    invoke-static {v0, p1, p2}, Lio/reactivex/internal/util/d;->a(Ljava/util/concurrent/atomic/AtomicLong;J)J

    .line 12
    iget-wide p1, p0, Lio/reactivex/internal/operators/flowable/c4$b;->k:J

    .line 14
    const-wide/16 v0, 0x0

    .line 16
    cmp-long p1, p1, v0

    .line 18
    if-nez p1, :cond_0

    .line 20
    iget-object p1, p0, Lio/reactivex/internal/operators/flowable/c4$b;->h:Lorg/reactivestreams/w;

    .line 22
    const-wide v0, 0x7fffffffffffffffL

    .line 27
    invoke-interface {p1, v0, v1}, Lorg/reactivestreams/w;->request(J)V

    .line 30
    return-void

    .line 31
    :cond_0
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/c4$b;->b()V

    .line 34
    :cond_1
    return-void
.end method

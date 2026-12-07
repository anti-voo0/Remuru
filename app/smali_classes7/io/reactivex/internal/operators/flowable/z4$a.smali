.class final Lio/reactivex/internal/operators/flowable/z4$a;
.super Lio/reactivex/internal/subscribers/n;
.source "FlowableWindowTimed.java"

# interfaces
.implements Lorg/reactivestreams/w;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/reactivex/internal/operators/flowable/z4;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/flowable/z4$a$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lio/reactivex/internal/subscribers/n<",
        "TT;",
        "Ljava/lang/Object;",
        "Lio/reactivex/l<",
        "TT;>;>;",
        "Lorg/reactivestreams/w;"
    }
.end annotation


# instance fields
.field final D2:J

.field final E2:Ljava/util/concurrent/TimeUnit;

.field final F2:Lio/reactivex/j0;

.field final G2:I

.field final H2:Z

.field final I2:J

.field final J2:Lio/reactivex/j0$c;

.field K2:J

.field L2:J

.field M2:Lorg/reactivestreams/w;

.field N2:Lio/reactivex/processors/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/processors/h<",
            "TT;>;"
        }
    .end annotation
.end field

.field volatile O2:Z

.field final P2:Lio/reactivex/internal/disposables/h;


# direct methods
.method constructor <init>(Lorg/reactivestreams/v;JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;IJZ)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/v<",
            "-",
            "Lio/reactivex/l<",
            "TT;>;>;J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            "IJZ)V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/queue/a;

    .line 3
    invoke-direct {v0}, Lio/reactivex/internal/queue/a;-><init>()V

    .line 6
    invoke-direct {p0, p1, v0}, Lio/reactivex/internal/subscribers/n;-><init>(Lorg/reactivestreams/v;Lrb/n;)V

    .line 9
    new-instance p1, Lio/reactivex/internal/disposables/h;

    .line 11
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 14
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/z4$a;->P2:Lio/reactivex/internal/disposables/h;

    .line 16
    iput-wide p2, p0, Lio/reactivex/internal/operators/flowable/z4$a;->D2:J

    .line 18
    iput-object p4, p0, Lio/reactivex/internal/operators/flowable/z4$a;->E2:Ljava/util/concurrent/TimeUnit;

    .line 20
    iput-object p5, p0, Lio/reactivex/internal/operators/flowable/z4$a;->F2:Lio/reactivex/j0;

    .line 22
    iput p6, p0, Lio/reactivex/internal/operators/flowable/z4$a;->G2:I

    .line 24
    iput-wide p7, p0, Lio/reactivex/internal/operators/flowable/z4$a;->I2:J

    .line 26
    iput-boolean p9, p0, Lio/reactivex/internal/operators/flowable/z4$a;->H2:Z

    .line 28
    if-eqz p9, :cond_0

    .line 30
    invoke-virtual {p5}, Lio/reactivex/j0;->d()Lio/reactivex/j0$c;

    .line 33
    move-result-object p1

    .line 34
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/z4$a;->J2:Lio/reactivex/j0$c;

    .line 36
    return-void

    .line 37
    :cond_0
    const/4 p1, 0x0

    .line 38
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/z4$a;->J2:Lio/reactivex/j0$c;

    .line 40
    return-void
.end method

.method static synthetic j(Lio/reactivex/internal/operators/flowable/z4$a;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Lio/reactivex/internal/subscribers/n;->A2:Z

    .line 3
    return p0
.end method

.method static synthetic k(Lio/reactivex/internal/operators/flowable/z4$a;)Lrb/n;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lio/reactivex/internal/subscribers/n;->z2:Lrb/n;

    .line 3
    return-object p0
.end method


# virtual methods
.method public cancel()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lio/reactivex/internal/subscribers/n;->A2:Z

    .line 4
    return-void
.end method

.method public l()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/z4$a;->P2:Lio/reactivex/internal/disposables/h;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {v0}, Lio/reactivex/internal/disposables/d;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 9
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/z4$a;->J2:Lio/reactivex/j0$c;

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-interface {v0}, Lio/reactivex/disposables/c;->dispose()V

    .line 16
    :cond_0
    return-void
.end method

.method m()V
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Lio/reactivex/internal/subscribers/n;->z2:Lrb/n;

    .line 5
    iget-object v2, v0, Lio/reactivex/internal/subscribers/n;->y2:Lorg/reactivestreams/v;

    .line 7
    iget-object v3, v0, Lio/reactivex/internal/operators/flowable/z4$a;->N2:Lio/reactivex/processors/h;

    .line 9
    const/4 v5, 0x1

    .line 10
    :cond_0
    :goto_0
    iget-boolean v6, v0, Lio/reactivex/internal/operators/flowable/z4$a;->O2:Z

    .line 12
    if-eqz v6, :cond_1

    .line 14
    iget-object v2, v0, Lio/reactivex/internal/operators/flowable/z4$a;->M2:Lorg/reactivestreams/w;

    .line 16
    invoke-interface {v2}, Lorg/reactivestreams/w;->cancel()V

    .line 19
    invoke-interface {v1}, Lrb/o;->clear()V

    .line 22
    invoke-virtual {v0}, Lio/reactivex/internal/operators/flowable/z4$a;->l()V

    .line 25
    return-void

    .line 26
    :cond_1
    iget-boolean v6, v0, Lio/reactivex/internal/subscribers/n;->B2:Z

    .line 28
    invoke-interface {v1}, Lrb/n;->poll()Ljava/lang/Object;

    .line 31
    move-result-object v7

    .line 32
    if-nez v7, :cond_2

    .line 34
    const/4 v8, 0x1

    .line 35
    goto :goto_1

    .line 36
    :cond_2
    const/4 v8, 0x0

    .line 37
    :goto_1
    instance-of v9, v7, Lio/reactivex/internal/operators/flowable/z4$a$a;

    .line 39
    const/4 v10, 0x0

    .line 40
    if-eqz v6, :cond_5

    .line 42
    if-nez v8, :cond_3

    .line 44
    if-eqz v9, :cond_5

    .line 46
    :cond_3
    iput-object v10, v0, Lio/reactivex/internal/operators/flowable/z4$a;->N2:Lio/reactivex/processors/h;

    .line 48
    invoke-interface {v1}, Lrb/o;->clear()V

    .line 51
    iget-object v1, v0, Lio/reactivex/internal/subscribers/n;->C2:Ljava/lang/Throwable;

    .line 53
    if-eqz v1, :cond_4

    .line 55
    invoke-virtual {v3, v1}, Lio/reactivex/processors/h;->onError(Ljava/lang/Throwable;)V

    .line 58
    goto :goto_2

    .line 59
    :cond_4
    invoke-virtual {v3}, Lio/reactivex/processors/h;->onComplete()V

    .line 62
    :goto_2
    invoke-virtual {v0}, Lio/reactivex/internal/operators/flowable/z4$a;->l()V

    .line 65
    return-void

    .line 66
    :cond_5
    if-eqz v8, :cond_6

    .line 68
    neg-int v5, v5

    .line 69
    invoke-virtual {v0, v5}, Lio/reactivex/internal/subscribers/n;->a(I)I

    .line 72
    move-result v5

    .line 73
    if-nez v5, :cond_0

    .line 75
    return-void

    .line 76
    :cond_6
    const-wide/16 v13, 0x1

    .line 78
    move v8, v5

    .line 79
    const-wide/16 v4, 0x0

    .line 81
    if-eqz v9, :cond_a

    .line 83
    check-cast v7, Lio/reactivex/internal/operators/flowable/z4$a$a;

    .line 85
    iget-boolean v9, v0, Lio/reactivex/internal/operators/flowable/z4$a;->H2:Z

    .line 87
    const-wide v15, 0x7fffffffffffffffL

    .line 92
    if-eqz v9, :cond_8

    .line 94
    iget-wide v11, v0, Lio/reactivex/internal/operators/flowable/z4$a;->L2:J

    .line 96
    iget-wide v6, v7, Lio/reactivex/internal/operators/flowable/z4$a$a;->a:J

    .line 98
    cmp-long v6, v11, v6

    .line 100
    if-nez v6, :cond_7

    .line 102
    goto :goto_4

    .line 103
    :cond_7
    :goto_3
    move v5, v8

    .line 104
    goto :goto_0

    .line 105
    :cond_8
    :goto_4
    invoke-virtual {v3}, Lio/reactivex/processors/h;->onComplete()V

    .line 108
    iput-wide v4, v0, Lio/reactivex/internal/operators/flowable/z4$a;->K2:J

    .line 110
    iget v3, v0, Lio/reactivex/internal/operators/flowable/z4$a;->G2:I

    .line 112
    invoke-static {v3}, Lio/reactivex/processors/h;->k(I)Lio/reactivex/processors/h;

    .line 115
    move-result-object v3

    .line 116
    iput-object v3, v0, Lio/reactivex/internal/operators/flowable/z4$a;->N2:Lio/reactivex/processors/h;

    .line 118
    invoke-virtual {v0}, Lio/reactivex/internal/subscribers/n;->requested()J

    .line 121
    move-result-wide v6

    .line 122
    cmp-long v4, v6, v4

    .line 124
    if-eqz v4, :cond_9

    .line 126
    invoke-interface {v2, v3}, Lorg/reactivestreams/v;->onNext(Ljava/lang/Object;)V

    .line 129
    cmp-long v4, v6, v15

    .line 131
    if-eqz v4, :cond_7

    .line 133
    invoke-virtual {v0, v13, v14}, Lio/reactivex/internal/subscribers/n;->d(J)J

    .line 136
    goto :goto_3

    .line 137
    :cond_9
    iput-object v10, v0, Lio/reactivex/internal/operators/flowable/z4$a;->N2:Lio/reactivex/processors/h;

    .line 139
    iget-object v1, v0, Lio/reactivex/internal/subscribers/n;->z2:Lrb/n;

    .line 141
    invoke-interface {v1}, Lrb/o;->clear()V

    .line 144
    iget-object v1, v0, Lio/reactivex/internal/operators/flowable/z4$a;->M2:Lorg/reactivestreams/w;

    .line 146
    invoke-interface {v1}, Lorg/reactivestreams/w;->cancel()V

    .line 149
    new-instance v1, Lio/reactivex/exceptions/MissingBackpressureException;

    .line 151
    const-string v3, "Could not deliver first window due to lack of requests."

    .line 153
    invoke-direct {v1, v3}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 156
    invoke-interface {v2, v1}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V

    .line 159
    invoke-virtual {v0}, Lio/reactivex/internal/operators/flowable/z4$a;->l()V

    .line 162
    return-void

    .line 163
    :cond_a
    const-wide v15, 0x7fffffffffffffffL

    .line 168
    invoke-virtual {v3, v7}, Lio/reactivex/processors/h;->onNext(Ljava/lang/Object;)V

    .line 171
    iget-wide v6, v0, Lio/reactivex/internal/operators/flowable/z4$a;->K2:J

    .line 173
    add-long/2addr v6, v13

    .line 174
    iget-wide v11, v0, Lio/reactivex/internal/operators/flowable/z4$a;->I2:J

    .line 176
    cmp-long v11, v6, v11

    .line 178
    if-ltz v11, :cond_d

    .line 180
    iget-wide v6, v0, Lio/reactivex/internal/operators/flowable/z4$a;->L2:J

    .line 182
    add-long/2addr v6, v13

    .line 183
    iput-wide v6, v0, Lio/reactivex/internal/operators/flowable/z4$a;->L2:J

    .line 185
    iput-wide v4, v0, Lio/reactivex/internal/operators/flowable/z4$a;->K2:J

    .line 187
    invoke-virtual {v3}, Lio/reactivex/processors/h;->onComplete()V

    .line 190
    invoke-virtual {v0}, Lio/reactivex/internal/subscribers/n;->requested()J

    .line 193
    move-result-wide v6

    .line 194
    cmp-long v3, v6, v4

    .line 196
    if-eqz v3, :cond_c

    .line 198
    iget v3, v0, Lio/reactivex/internal/operators/flowable/z4$a;->G2:I

    .line 200
    invoke-static {v3}, Lio/reactivex/processors/h;->k(I)Lio/reactivex/processors/h;

    .line 203
    move-result-object v3

    .line 204
    iput-object v3, v0, Lio/reactivex/internal/operators/flowable/z4$a;->N2:Lio/reactivex/processors/h;

    .line 206
    iget-object v4, v0, Lio/reactivex/internal/subscribers/n;->y2:Lorg/reactivestreams/v;

    .line 208
    invoke-interface {v4, v3}, Lorg/reactivestreams/v;->onNext(Ljava/lang/Object;)V

    .line 211
    cmp-long v4, v6, v15

    .line 213
    if-eqz v4, :cond_b

    .line 215
    invoke-virtual {v0, v13, v14}, Lio/reactivex/internal/subscribers/n;->d(J)J

    .line 218
    :cond_b
    iget-boolean v4, v0, Lio/reactivex/internal/operators/flowable/z4$a;->H2:Z

    .line 220
    if-eqz v4, :cond_7

    .line 222
    iget-object v4, v0, Lio/reactivex/internal/operators/flowable/z4$a;->P2:Lio/reactivex/internal/disposables/h;

    .line 224
    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 227
    move-result-object v4

    .line 228
    check-cast v4, Lio/reactivex/disposables/c;

    .line 230
    invoke-interface {v4}, Lio/reactivex/disposables/c;->dispose()V

    .line 233
    iget-object v10, v0, Lio/reactivex/internal/operators/flowable/z4$a;->J2:Lio/reactivex/j0$c;

    .line 235
    new-instance v11, Lio/reactivex/internal/operators/flowable/z4$a$a;

    .line 237
    iget-wide v4, v0, Lio/reactivex/internal/operators/flowable/z4$a;->L2:J

    .line 239
    invoke-direct {v11, v4, v5, v0}, Lio/reactivex/internal/operators/flowable/z4$a$a;-><init>(JLio/reactivex/internal/operators/flowable/z4$a;)V

    .line 242
    iget-wide v12, v0, Lio/reactivex/internal/operators/flowable/z4$a;->D2:J

    .line 244
    iget-object v4, v0, Lio/reactivex/internal/operators/flowable/z4$a;->E2:Ljava/util/concurrent/TimeUnit;

    .line 246
    move-wide v14, v12

    .line 247
    move-object/from16 v16, v4

    .line 249
    invoke-virtual/range {v10 .. v16}, Lio/reactivex/j0$c;->d(Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;)Lio/reactivex/disposables/c;

    .line 252
    move-result-object v4

    .line 253
    iget-object v5, v0, Lio/reactivex/internal/operators/flowable/z4$a;->P2:Lio/reactivex/internal/disposables/h;

    .line 255
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 258
    invoke-static {v5, v4}, Lio/reactivex/internal/disposables/d;->c(Ljava/util/concurrent/atomic/AtomicReference;Lio/reactivex/disposables/c;)Z

    .line 261
    goto/16 :goto_3

    .line 263
    :cond_c
    iput-object v10, v0, Lio/reactivex/internal/operators/flowable/z4$a;->N2:Lio/reactivex/processors/h;

    .line 265
    iget-object v1, v0, Lio/reactivex/internal/operators/flowable/z4$a;->M2:Lorg/reactivestreams/w;

    .line 267
    invoke-interface {v1}, Lorg/reactivestreams/w;->cancel()V

    .line 270
    iget-object v1, v0, Lio/reactivex/internal/subscribers/n;->y2:Lorg/reactivestreams/v;

    .line 272
    new-instance v2, Lio/reactivex/exceptions/MissingBackpressureException;

    .line 274
    const-string v3, "Could not deliver window due to lack of requests"

    .line 276
    invoke-direct {v2, v3}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 279
    invoke-interface {v1, v2}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V

    .line 282
    invoke-virtual {v0}, Lio/reactivex/internal/operators/flowable/z4$a;->l()V

    .line 285
    return-void

    .line 286
    :cond_d
    iput-wide v6, v0, Lio/reactivex/internal/operators/flowable/z4$a;->K2:J

    .line 288
    goto/16 :goto_3
.end method

.method public onComplete()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lio/reactivex/internal/subscribers/n;->B2:Z

    .line 4
    invoke-virtual {p0}, Lio/reactivex/internal/subscribers/n;->b()Z

    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 10
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/z4$a;->m()V

    .line 13
    :cond_0
    iget-object v0, p0, Lio/reactivex/internal/subscribers/n;->y2:Lorg/reactivestreams/v;

    .line 15
    invoke-interface {v0}, Lorg/reactivestreams/v;->onComplete()V

    .line 18
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .prologue
    .line 1
    iput-object p1, p0, Lio/reactivex/internal/subscribers/n;->C2:Ljava/lang/Throwable;

    .line 3
    const/4 v0, 0x1

    .line 4
    iput-boolean v0, p0, Lio/reactivex/internal/subscribers/n;->B2:Z

    .line 6
    invoke-virtual {p0}, Lio/reactivex/internal/subscribers/n;->b()Z

    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 12
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/z4$a;->m()V

    .line 15
    :cond_0
    iget-object v0, p0, Lio/reactivex/internal/subscribers/n;->y2:Lorg/reactivestreams/v;

    .line 17
    invoke-interface {v0, p1}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V

    .line 20
    return-void
.end method

.method public onNext(Ljava/lang/Object;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/internal/operators/flowable/z4$a;->O2:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    goto/16 :goto_1

    .line 7
    :cond_0
    invoke-virtual {p0}, Lio/reactivex/internal/subscribers/n;->f()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_5

    .line 13
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/z4$a;->N2:Lio/reactivex/processors/h;

    .line 15
    invoke-virtual {v0, p1}, Lio/reactivex/processors/h;->onNext(Ljava/lang/Object;)V

    .line 18
    iget-wide v1, p0, Lio/reactivex/internal/operators/flowable/z4$a;->K2:J

    .line 20
    const-wide/16 v3, 0x1

    .line 22
    add-long/2addr v1, v3

    .line 23
    iget-wide v5, p0, Lio/reactivex/internal/operators/flowable/z4$a;->I2:J

    .line 25
    cmp-long p1, v1, v5

    .line 27
    if-ltz p1, :cond_3

    .line 29
    iget-wide v1, p0, Lio/reactivex/internal/operators/flowable/z4$a;->L2:J

    .line 31
    add-long/2addr v1, v3

    .line 32
    iput-wide v1, p0, Lio/reactivex/internal/operators/flowable/z4$a;->L2:J

    .line 34
    const-wide/16 v1, 0x0

    .line 36
    iput-wide v1, p0, Lio/reactivex/internal/operators/flowable/z4$a;->K2:J

    .line 38
    invoke-virtual {v0}, Lio/reactivex/processors/h;->onComplete()V

    .line 41
    invoke-virtual {p0}, Lio/reactivex/internal/subscribers/n;->requested()J

    .line 44
    move-result-wide v5

    .line 45
    cmp-long p1, v5, v1

    .line 47
    if-eqz p1, :cond_2

    .line 49
    iget p1, p0, Lio/reactivex/internal/operators/flowable/z4$a;->G2:I

    .line 51
    invoke-static {p1}, Lio/reactivex/processors/h;->k(I)Lio/reactivex/processors/h;

    .line 54
    move-result-object p1

    .line 55
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/z4$a;->N2:Lio/reactivex/processors/h;

    .line 57
    iget-object v0, p0, Lio/reactivex/internal/subscribers/n;->y2:Lorg/reactivestreams/v;

    .line 59
    invoke-interface {v0, p1}, Lorg/reactivestreams/v;->onNext(Ljava/lang/Object;)V

    .line 62
    const-wide v0, 0x7fffffffffffffffL

    .line 67
    cmp-long p1, v5, v0

    .line 69
    if-eqz p1, :cond_1

    .line 71
    invoke-virtual {p0, v3, v4}, Lio/reactivex/internal/subscribers/n;->d(J)J

    .line 74
    :cond_1
    iget-boolean p1, p0, Lio/reactivex/internal/operators/flowable/z4$a;->H2:Z

    .line 76
    if-eqz p1, :cond_4

    .line 78
    iget-object p1, p0, Lio/reactivex/internal/operators/flowable/z4$a;->P2:Lio/reactivex/internal/disposables/h;

    .line 80
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 83
    move-result-object p1

    .line 84
    check-cast p1, Lio/reactivex/disposables/c;

    .line 86
    invoke-interface {p1}, Lio/reactivex/disposables/c;->dispose()V

    .line 89
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/z4$a;->J2:Lio/reactivex/j0$c;

    .line 91
    new-instance v1, Lio/reactivex/internal/operators/flowable/z4$a$a;

    .line 93
    iget-wide v2, p0, Lio/reactivex/internal/operators/flowable/z4$a;->L2:J

    .line 95
    invoke-direct {v1, v2, v3, p0}, Lio/reactivex/internal/operators/flowable/z4$a$a;-><init>(JLio/reactivex/internal/operators/flowable/z4$a;)V

    .line 98
    iget-wide v2, p0, Lio/reactivex/internal/operators/flowable/z4$a;->D2:J

    .line 100
    iget-object v6, p0, Lio/reactivex/internal/operators/flowable/z4$a;->E2:Ljava/util/concurrent/TimeUnit;

    .line 102
    move-wide v4, v2

    .line 103
    invoke-virtual/range {v0 .. v6}, Lio/reactivex/j0$c;->d(Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;)Lio/reactivex/disposables/c;

    .line 106
    move-result-object p1

    .line 107
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/z4$a;->P2:Lio/reactivex/internal/disposables/h;

    .line 109
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 112
    invoke-static {v0, p1}, Lio/reactivex/internal/disposables/d;->c(Ljava/util/concurrent/atomic/AtomicReference;Lio/reactivex/disposables/c;)Z

    .line 115
    goto :goto_0

    .line 116
    :cond_2
    const/4 p1, 0x0

    .line 117
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/z4$a;->N2:Lio/reactivex/processors/h;

    .line 119
    iget-object p1, p0, Lio/reactivex/internal/operators/flowable/z4$a;->M2:Lorg/reactivestreams/w;

    .line 121
    invoke-interface {p1}, Lorg/reactivestreams/w;->cancel()V

    .line 124
    iget-object p1, p0, Lio/reactivex/internal/subscribers/n;->y2:Lorg/reactivestreams/v;

    .line 126
    new-instance v0, Lio/reactivex/exceptions/MissingBackpressureException;

    .line 128
    const-string v1, "Could not deliver window due to lack of requests"

    .line 130
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 133
    invoke-interface {p1, v0}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V

    .line 136
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/z4$a;->l()V

    .line 139
    return-void

    .line 140
    :cond_3
    iput-wide v1, p0, Lio/reactivex/internal/operators/flowable/z4$a;->K2:J

    .line 142
    :cond_4
    :goto_0
    const/4 p1, -0x1

    .line 143
    invoke-virtual {p0, p1}, Lio/reactivex/internal/subscribers/n;->a(I)I

    .line 146
    move-result p1

    .line 147
    if-nez p1, :cond_6

    .line 149
    goto :goto_1

    .line 150
    :cond_5
    iget-object v0, p0, Lio/reactivex/internal/subscribers/n;->z2:Lrb/n;

    .line 152
    invoke-interface {v0, p1}, Lrb/o;->offer(Ljava/lang/Object;)Z

    .line 155
    invoke-virtual {p0}, Lio/reactivex/internal/subscribers/n;->b()Z

    .line 158
    move-result p1

    .line 159
    if-nez p1, :cond_6

    .line 161
    :goto_1
    return-void

    .line 162
    :cond_6
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/z4$a;->m()V

    .line 165
    return-void
.end method

.method public onSubscribe(Lorg/reactivestreams/w;)V
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/z4$a;->M2:Lorg/reactivestreams/w;

    .line 3
    invoke-static {v0, p1}, Lio/reactivex/internal/subscriptions/j;->k(Lorg/reactivestreams/w;Lorg/reactivestreams/w;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_4

    .line 9
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/z4$a;->M2:Lorg/reactivestreams/w;

    .line 11
    iget-object v0, p0, Lio/reactivex/internal/subscribers/n;->y2:Lorg/reactivestreams/v;

    .line 13
    invoke-interface {v0, p0}, Lorg/reactivestreams/v;->onSubscribe(Lorg/reactivestreams/w;)V

    .line 16
    iget-boolean v1, p0, Lio/reactivex/internal/subscribers/n;->A2:Z

    .line 18
    if-eqz v1, :cond_0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    iget v1, p0, Lio/reactivex/internal/operators/flowable/z4$a;->G2:I

    .line 23
    invoke-static {v1}, Lio/reactivex/processors/h;->k(I)Lio/reactivex/processors/h;

    .line 26
    move-result-object v1

    .line 27
    iput-object v1, p0, Lio/reactivex/internal/operators/flowable/z4$a;->N2:Lio/reactivex/processors/h;

    .line 29
    invoke-virtual {p0}, Lio/reactivex/internal/subscribers/n;->requested()J

    .line 32
    move-result-wide v2

    .line 33
    const-wide/16 v4, 0x0

    .line 35
    cmp-long v4, v2, v4

    .line 37
    if-eqz v4, :cond_3

    .line 39
    invoke-interface {v0, v1}, Lorg/reactivestreams/v;->onNext(Ljava/lang/Object;)V

    .line 42
    const-wide v0, 0x7fffffffffffffffL

    .line 47
    cmp-long v2, v2, v0

    .line 49
    if-eqz v2, :cond_1

    .line 51
    const-wide/16 v2, 0x1

    .line 53
    invoke-virtual {p0, v2, v3}, Lio/reactivex/internal/subscribers/n;->d(J)J

    .line 56
    :cond_1
    new-instance v5, Lio/reactivex/internal/operators/flowable/z4$a$a;

    .line 58
    iget-wide v2, p0, Lio/reactivex/internal/operators/flowable/z4$a;->L2:J

    .line 60
    invoke-direct {v5, v2, v3, p0}, Lio/reactivex/internal/operators/flowable/z4$a$a;-><init>(JLio/reactivex/internal/operators/flowable/z4$a;)V

    .line 63
    iget-boolean v2, p0, Lio/reactivex/internal/operators/flowable/z4$a;->H2:Z

    .line 65
    if-eqz v2, :cond_2

    .line 67
    iget-object v4, p0, Lio/reactivex/internal/operators/flowable/z4$a;->J2:Lio/reactivex/j0$c;

    .line 69
    iget-wide v6, p0, Lio/reactivex/internal/operators/flowable/z4$a;->D2:J

    .line 71
    iget-object v10, p0, Lio/reactivex/internal/operators/flowable/z4$a;->E2:Ljava/util/concurrent/TimeUnit;

    .line 73
    move-wide v8, v6

    .line 74
    invoke-virtual/range {v4 .. v10}, Lio/reactivex/j0$c;->d(Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;)Lio/reactivex/disposables/c;

    .line 77
    move-result-object v2

    .line 78
    goto :goto_0

    .line 79
    :cond_2
    iget-object v4, p0, Lio/reactivex/internal/operators/flowable/z4$a;->F2:Lio/reactivex/j0;

    .line 81
    iget-wide v6, p0, Lio/reactivex/internal/operators/flowable/z4$a;->D2:J

    .line 83
    iget-object v10, p0, Lio/reactivex/internal/operators/flowable/z4$a;->E2:Ljava/util/concurrent/TimeUnit;

    .line 85
    move-wide v8, v6

    .line 86
    invoke-virtual/range {v4 .. v10}, Lio/reactivex/j0;->h(Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;)Lio/reactivex/disposables/c;

    .line 89
    move-result-object v2

    .line 90
    :goto_0
    iget-object v3, p0, Lio/reactivex/internal/operators/flowable/z4$a;->P2:Lio/reactivex/internal/disposables/h;

    .line 92
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 95
    invoke-static {v3, v2}, Lio/reactivex/internal/disposables/d;->c(Ljava/util/concurrent/atomic/AtomicReference;Lio/reactivex/disposables/c;)Z

    .line 98
    move-result v2

    .line 99
    if-eqz v2, :cond_4

    .line 101
    invoke-interface {p1, v0, v1}, Lorg/reactivestreams/w;->request(J)V

    .line 104
    return-void

    .line 105
    :cond_3
    const/4 v1, 0x1

    .line 106
    iput-boolean v1, p0, Lio/reactivex/internal/subscribers/n;->A2:Z

    .line 108
    invoke-interface {p1}, Lorg/reactivestreams/w;->cancel()V

    .line 111
    new-instance p1, Lio/reactivex/exceptions/MissingBackpressureException;

    .line 113
    const-string v1, "Could not deliver initial window due to lack of requests."

    .line 115
    invoke-direct {p1, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 118
    invoke-interface {v0, p1}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V

    .line 121
    :cond_4
    :goto_1
    return-void
.end method

.method public request(J)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lio/reactivex/internal/subscribers/n;->i(J)V

    .line 4
    return-void
.end method

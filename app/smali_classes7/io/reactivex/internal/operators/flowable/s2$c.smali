.class final Lio/reactivex/internal/operators/flowable/s2$c;
.super Ljava/util/concurrent/atomic/AtomicInteger;
.source "FlowablePublish.java"

# interfaces
.implements Lio/reactivex/q;
.implements Lio/reactivex/disposables/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/reactivex/internal/operators/flowable/s2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/util/concurrent/atomic/AtomicInteger;",
        "Lio/reactivex/q<",
        "TT;>;",
        "Lio/reactivex/disposables/c;"
    }
.end annotation


# static fields
.field private static final i:J = -0x2cec618a478db7eL

.field static final j:[Lio/reactivex/internal/operators/flowable/s2$b;

.field static final k:[Lio/reactivex/internal/operators/flowable/s2$b;


# instance fields
.field final a:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Lio/reactivex/internal/operators/flowable/s2$c<",
            "TT;>;>;"
        }
    .end annotation
.end field

.field final b:I

.field final c:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "[",
            "Lio/reactivex/internal/operators/flowable/s2$b<",
            "TT;>;>;"
        }
    .end annotation
.end field

.field final d:Ljava/util/concurrent/atomic/AtomicBoolean;

.field final e:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Lorg/reactivestreams/w;",
            ">;"
        }
    .end annotation
.end field

.field volatile f:Ljava/lang/Object;

.field g:I

.field volatile h:Lrb/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lrb/o<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v1, v0, [Lio/reactivex/internal/operators/flowable/s2$b;

    .line 4
    sput-object v1, Lio/reactivex/internal/operators/flowable/s2$c;->j:[Lio/reactivex/internal/operators/flowable/s2$b;

    .line 6
    new-array v0, v0, [Lio/reactivex/internal/operators/flowable/s2$b;

    .line 8
    sput-object v0, Lio/reactivex/internal/operators/flowable/s2$c;->k:[Lio/reactivex/internal/operators/flowable/s2$b;

    .line 10
    return-void
.end method

.method constructor <init>(Ljava/util/concurrent/atomic/AtomicReference;I)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Lio/reactivex/internal/operators/flowable/s2$c<",
            "TT;>;>;I)V"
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
    iput-object v0, p0, Lio/reactivex/internal/operators/flowable/s2$c;->e:Ljava/util/concurrent/atomic/AtomicReference;

    .line 11
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 13
    sget-object v1, Lio/reactivex/internal/operators/flowable/s2$c;->j:[Lio/reactivex/internal/operators/flowable/s2$b;

    .line 15
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 18
    iput-object v0, p0, Lio/reactivex/internal/operators/flowable/s2$c;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 20
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/s2$c;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 22
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 24
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>()V

    .line 27
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/s2$c;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 29
    iput p2, p0, Lio/reactivex/internal/operators/flowable/s2$c;->b:I

    .line 31
    return-void
.end method


# virtual methods
.method a(Lio/reactivex/internal/operators/flowable/s2$b;)Z
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/internal/operators/flowable/s2$b<",
            "TT;>;)Z"
        }
    .end annotation

    .prologue
    .line 1
    :cond_0
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/s2$c;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lio/reactivex/internal/operators/flowable/s2$b;

    .line 9
    sget-object v1, Lio/reactivex/internal/operators/flowable/s2$c;->k:[Lio/reactivex/internal/operators/flowable/s2$b;

    .line 11
    const/4 v2, 0x0

    .line 12
    if-ne v0, v1, :cond_1

    .line 14
    return v2

    .line 15
    :cond_1
    array-length v1, v0

    .line 16
    add-int/lit8 v3, v1, 0x1

    .line 18
    new-array v3, v3, [Lio/reactivex/internal/operators/flowable/s2$b;

    .line 20
    invoke-static {v0, v2, v3, v2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 23
    aput-object p1, v3, v1

    .line 25
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/s2$c;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 27
    invoke-static {v1, v0, v3}, Landroidx/compose/animation/core/a2;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_0

    .line 33
    const/4 p1, 0x1

    .line 34
    return p1
.end method

.method b(Ljava/lang/Object;Z)Z
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_4

    .line 4
    invoke-static {p1}, Lio/reactivex/internal/util/q;->l(Ljava/lang/Object;)Z

    .line 7
    move-result v1

    .line 8
    const/4 v2, 0x0

    .line 9
    const/4 v3, 0x1

    .line 10
    if-eqz v1, :cond_1

    .line 12
    if-eqz p2, :cond_4

    .line 14
    iget-object p1, p0, Lio/reactivex/internal/operators/flowable/s2$c;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 16
    invoke-static {p1, p0, v2}, Landroidx/compose/animation/core/a2;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 19
    iget-object p1, p0, Lio/reactivex/internal/operators/flowable/s2$c;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 21
    sget-object p2, Lio/reactivex/internal/operators/flowable/s2$c;->k:[Lio/reactivex/internal/operators/flowable/s2$b;

    .line 23
    invoke-virtual {p1, p2}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    move-result-object p1

    .line 27
    check-cast p1, [Lio/reactivex/internal/operators/flowable/s2$b;

    .line 29
    array-length p2, p1

    .line 30
    :goto_0
    if-ge v0, p2, :cond_0

    .line 32
    aget-object v1, p1, v0

    .line 34
    iget-object v1, v1, Lio/reactivex/internal/operators/flowable/s2$b;->a:Lorg/reactivestreams/v;

    .line 36
    invoke-interface {v1}, Lorg/reactivestreams/v;->onComplete()V

    .line 39
    add-int/lit8 v0, v0, 0x1

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    return v3

    .line 43
    :cond_1
    invoke-static {p1}, Lio/reactivex/internal/util/q;->i(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 46
    move-result-object p1

    .line 47
    iget-object p2, p0, Lio/reactivex/internal/operators/flowable/s2$c;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 49
    invoke-static {p2, p0, v2}, Landroidx/compose/animation/core/a2;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 52
    iget-object p2, p0, Lio/reactivex/internal/operators/flowable/s2$c;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 54
    sget-object v1, Lio/reactivex/internal/operators/flowable/s2$c;->k:[Lio/reactivex/internal/operators/flowable/s2$b;

    .line 56
    invoke-virtual {p2, v1}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    move-result-object p2

    .line 60
    check-cast p2, [Lio/reactivex/internal/operators/flowable/s2$b;

    .line 62
    array-length v1, p2

    .line 63
    if-eqz v1, :cond_2

    .line 65
    array-length v1, p2

    .line 66
    :goto_1
    if-ge v0, v1, :cond_3

    .line 68
    aget-object v2, p2, v0

    .line 70
    iget-object v2, v2, Lio/reactivex/internal/operators/flowable/s2$b;->a:Lorg/reactivestreams/v;

    .line 72
    invoke-interface {v2, p1}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V

    .line 75
    add-int/lit8 v0, v0, 0x1

    .line 77
    goto :goto_1

    .line 78
    :cond_2
    invoke-static {p1}, Lio/reactivex/plugins/a;->Y(Ljava/lang/Throwable;)V

    .line 81
    :cond_3
    return v3

    .line 82
    :cond_4
    return v0
.end method

.method c()V
    .locals 26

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
    goto/16 :goto_11

    .line 11
    :cond_0
    iget-object v2, v1, Lio/reactivex/internal/operators/flowable/s2$c;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 13
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 16
    move-result-object v0

    .line 17
    check-cast v0, [Lio/reactivex/internal/operators/flowable/s2$b;

    .line 19
    const/4 v3, 0x1

    .line 20
    move-object v4, v0

    .line 21
    move v5, v3

    .line 22
    :goto_0
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/s2$c;->f:Ljava/lang/Object;

    .line 24
    iget-object v6, v1, Lio/reactivex/internal/operators/flowable/s2$c;->h:Lrb/o;

    .line 26
    if-eqz v6, :cond_2

    .line 28
    invoke-interface {v6}, Lrb/o;->isEmpty()Z

    .line 31
    move-result v8

    .line 32
    if-eqz v8, :cond_1

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    const/4 v8, 0x0

    .line 36
    goto :goto_2

    .line 37
    :cond_2
    :goto_1
    move v8, v3

    .line 38
    :goto_2
    invoke-virtual {v1, v0, v8}, Lio/reactivex/internal/operators/flowable/s2$c;->b(Ljava/lang/Object;Z)Z

    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_3

    .line 44
    goto/16 :goto_11

    .line 46
    :cond_3
    if-nez v8, :cond_16

    .line 48
    array-length v0, v4

    .line 49
    array-length v9, v4

    .line 50
    const/4 v12, 0x0

    .line 51
    const/4 v13, 0x0

    .line 52
    const-wide v14, 0x7fffffffffffffffL

    .line 57
    :goto_3
    const-wide/high16 v16, -0x8000000000000000L

    .line 59
    if-ge v12, v9, :cond_5

    .line 61
    aget-object v7, v4, v12

    .line 63
    invoke-virtual {v7}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 66
    move-result-wide v18

    .line 67
    cmp-long v16, v18, v16

    .line 69
    if-eqz v16, :cond_4

    .line 71
    const-wide v20, 0x7fffffffffffffffL

    .line 76
    iget-wide v10, v7, Lio/reactivex/internal/operators/flowable/s2$b;->c:J

    .line 78
    sub-long v10, v18, v10

    .line 80
    invoke-static {v14, v15, v10, v11}, Ljava/lang/Math;->min(JJ)J

    .line 83
    move-result-wide v14

    .line 84
    goto :goto_4

    .line 85
    :cond_4
    const-wide v20, 0x7fffffffffffffffL

    .line 90
    add-int/lit8 v13, v13, 0x1

    .line 92
    :goto_4
    add-int/lit8 v12, v12, 0x1

    .line 94
    goto :goto_3

    .line 95
    :cond_5
    const-wide v20, 0x7fffffffffffffffL

    .line 100
    const-wide/16 v9, 0x1

    .line 102
    if-ne v0, v13, :cond_9

    .line 104
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/s2$c;->f:Ljava/lang/Object;

    .line 106
    :try_start_0
    invoke-interface {v6}, Lrb/o;->poll()Ljava/lang/Object;

    .line 109
    move-result-object v7
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 110
    goto :goto_5

    .line 111
    :catchall_0
    move-exception v0

    .line 112
    invoke-static {v0}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 115
    iget-object v6, v1, Lio/reactivex/internal/operators/flowable/s2$c;->e:Ljava/util/concurrent/atomic/AtomicReference;

    .line 117
    invoke-virtual {v6}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 120
    move-result-object v6

    .line 121
    check-cast v6, Lorg/reactivestreams/w;

    .line 123
    invoke-interface {v6}, Lorg/reactivestreams/w;->cancel()V

    .line 126
    invoke-static {v0}, Lio/reactivex/internal/util/q;->g(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 129
    move-result-object v0

    .line 130
    iput-object v0, v1, Lio/reactivex/internal/operators/flowable/s2$c;->f:Ljava/lang/Object;

    .line 132
    const/4 v7, 0x0

    .line 133
    :goto_5
    if-nez v7, :cond_6

    .line 135
    move v7, v3

    .line 136
    goto :goto_6

    .line 137
    :cond_6
    const/4 v7, 0x0

    .line 138
    :goto_6
    invoke-virtual {v1, v0, v7}, Lio/reactivex/internal/operators/flowable/s2$c;->b(Ljava/lang/Object;Z)Z

    .line 141
    move-result v0

    .line 142
    if-eqz v0, :cond_7

    .line 144
    goto/16 :goto_11

    .line 146
    :cond_7
    iget v0, v1, Lio/reactivex/internal/operators/flowable/s2$c;->g:I

    .line 148
    if-eq v0, v3, :cond_8

    .line 150
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/s2$c;->e:Ljava/util/concurrent/atomic/AtomicReference;

    .line 152
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 155
    move-result-object v0

    .line 156
    check-cast v0, Lorg/reactivestreams/w;

    .line 158
    invoke-interface {v0, v9, v10}, Lorg/reactivestreams/w;->request(J)V

    .line 161
    :cond_8
    move v10, v3

    .line 162
    move-object v3, v4

    .line 163
    goto/16 :goto_f

    .line 165
    :cond_9
    const/4 v11, 0x0

    .line 166
    :goto_7
    int-to-long v12, v11

    .line 167
    cmp-long v0, v12, v14

    .line 169
    if-gez v0, :cond_c

    .line 171
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/s2$c;->f:Ljava/lang/Object;

    .line 173
    :try_start_1
    invoke-interface {v6}, Lrb/o;->poll()Ljava/lang/Object;

    .line 176
    move-result-object v8
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 177
    goto :goto_8

    .line 178
    :catchall_1
    move-exception v0

    .line 179
    invoke-static {v0}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 182
    iget-object v8, v1, Lio/reactivex/internal/operators/flowable/s2$c;->e:Ljava/util/concurrent/atomic/AtomicReference;

    .line 184
    invoke-virtual {v8}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 187
    move-result-object v8

    .line 188
    check-cast v8, Lorg/reactivestreams/w;

    .line 190
    invoke-interface {v8}, Lorg/reactivestreams/w;->cancel()V

    .line 193
    invoke-static {v0}, Lio/reactivex/internal/util/q;->g(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 196
    move-result-object v0

    .line 197
    iput-object v0, v1, Lio/reactivex/internal/operators/flowable/s2$c;->f:Ljava/lang/Object;

    .line 199
    const/4 v8, 0x0

    .line 200
    :goto_8
    if-nez v8, :cond_a

    .line 202
    move v7, v3

    .line 203
    goto :goto_9

    .line 204
    :cond_a
    const/4 v7, 0x0

    .line 205
    :goto_9
    invoke-virtual {v1, v0, v7}, Lio/reactivex/internal/operators/flowable/s2$c;->b(Ljava/lang/Object;Z)Z

    .line 208
    move-result v0

    .line 209
    if-eqz v0, :cond_b

    .line 211
    goto/16 :goto_11

    .line 213
    :cond_b
    if-eqz v7, :cond_d

    .line 215
    move v8, v7

    .line 216
    :cond_c
    move-object v3, v4

    .line 217
    goto/16 :goto_d

    .line 219
    :cond_d
    array-length v0, v4

    .line 220
    const/4 v12, 0x0

    .line 221
    const/4 v13, 0x0

    .line 222
    :goto_a
    if-ge v12, v0, :cond_10

    .line 224
    move-wide/from16 v22, v9

    .line 226
    aget-object v9, v4, v12

    .line 228
    invoke-virtual {v9}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 231
    move-result-wide v24

    .line 232
    cmp-long v10, v24, v16

    .line 234
    if-eqz v10, :cond_f

    .line 236
    cmp-long v10, v24, v20

    .line 238
    move-object/from16 v19, v4

    .line 240
    if-eqz v10, :cond_e

    .line 242
    iget-wide v3, v9, Lio/reactivex/internal/operators/flowable/s2$b;->c:J

    .line 244
    add-long v3, v3, v22

    .line 246
    iput-wide v3, v9, Lio/reactivex/internal/operators/flowable/s2$b;->c:J

    .line 248
    :cond_e
    iget-object v3, v9, Lio/reactivex/internal/operators/flowable/s2$b;->a:Lorg/reactivestreams/v;

    .line 250
    invoke-interface {v3, v8}, Lorg/reactivestreams/v;->onNext(Ljava/lang/Object;)V

    .line 253
    goto :goto_b

    .line 254
    :cond_f
    move-object/from16 v19, v4

    .line 256
    const/4 v13, 0x1

    .line 257
    :goto_b
    add-int/lit8 v12, v12, 0x1

    .line 259
    move-object/from16 v4, v19

    .line 261
    move-wide/from16 v9, v22

    .line 263
    const/4 v3, 0x1

    .line 264
    goto :goto_a

    .line 265
    :cond_10
    move-object/from16 v19, v4

    .line 267
    move-wide/from16 v22, v9

    .line 269
    add-int/lit8 v11, v11, 0x1

    .line 271
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 274
    move-result-object v0

    .line 275
    check-cast v0, [Lio/reactivex/internal/operators/flowable/s2$b;

    .line 277
    if-nez v13, :cond_12

    .line 279
    move-object/from16 v3, v19

    .line 281
    if-eq v0, v3, :cond_11

    .line 283
    goto :goto_c

    .line 284
    :cond_11
    move-object v4, v3

    .line 285
    move v8, v7

    .line 286
    move-wide/from16 v9, v22

    .line 288
    const/4 v3, 0x1

    .line 289
    goto :goto_7

    .line 290
    :cond_12
    :goto_c
    if-eqz v11, :cond_13

    .line 292
    iget v3, v1, Lio/reactivex/internal/operators/flowable/s2$c;->g:I

    .line 294
    const/4 v10, 0x1

    .line 295
    if-eq v3, v10, :cond_13

    .line 297
    iget-object v3, v1, Lio/reactivex/internal/operators/flowable/s2$c;->e:Ljava/util/concurrent/atomic/AtomicReference;

    .line 299
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 302
    move-result-object v3

    .line 303
    check-cast v3, Lorg/reactivestreams/w;

    .line 305
    int-to-long v6, v11

    .line 306
    invoke-interface {v3, v6, v7}, Lorg/reactivestreams/w;->request(J)V

    .line 309
    :cond_13
    move-object v4, v0

    .line 310
    const/4 v3, 0x1

    .line 311
    goto/16 :goto_0

    .line 313
    :goto_d
    if-eqz v11, :cond_14

    .line 315
    iget v0, v1, Lio/reactivex/internal/operators/flowable/s2$c;->g:I

    .line 317
    const/4 v10, 0x1

    .line 318
    if-eq v0, v10, :cond_15

    .line 320
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/s2$c;->e:Ljava/util/concurrent/atomic/AtomicReference;

    .line 322
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 325
    move-result-object v0

    .line 326
    check-cast v0, Lorg/reactivestreams/w;

    .line 328
    invoke-interface {v0, v12, v13}, Lorg/reactivestreams/w;->request(J)V

    .line 331
    goto :goto_e

    .line 332
    :cond_14
    const/4 v10, 0x1

    .line 333
    :cond_15
    :goto_e
    const-wide/16 v6, 0x0

    .line 335
    cmp-long v0, v14, v6

    .line 337
    if-eqz v0, :cond_17

    .line 339
    if-nez v8, :cond_17

    .line 341
    :goto_f
    move-object v4, v3

    .line 342
    :goto_10
    move v3, v10

    .line 343
    goto/16 :goto_0

    .line 345
    :cond_16
    move v10, v3

    .line 346
    :cond_17
    neg-int v0, v5

    .line 347
    invoke-virtual {v1, v0}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 350
    move-result v5

    .line 351
    if-nez v5, :cond_18

    .line 353
    :goto_11
    return-void

    .line 354
    :cond_18
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 357
    move-result-object v0

    .line 358
    move-object v4, v0

    .line 359
    check-cast v4, [Lio/reactivex/internal/operators/flowable/s2$b;

    .line 361
    goto :goto_10
.end method

.method d(Lio/reactivex/internal/operators/flowable/s2$b;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/internal/operators/flowable/s2$b<",
            "TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    :cond_0
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/s2$c;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lio/reactivex/internal/operators/flowable/s2$b;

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
    invoke-virtual {v4, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 22
    move-result v4

    .line 23
    if-eqz v4, :cond_2

    .line 25
    goto :goto_1

    .line 26
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_3
    const/4 v3, -0x1

    .line 30
    :goto_1
    if-gez v3, :cond_4

    .line 32
    goto :goto_3

    .line 33
    :cond_4
    const/4 v4, 0x1

    .line 34
    if-ne v1, v4, :cond_5

    .line 36
    sget-object v1, Lio/reactivex/internal/operators/flowable/s2$c;->j:[Lio/reactivex/internal/operators/flowable/s2$b;

    .line 38
    goto :goto_2

    .line 39
    :cond_5
    add-int/lit8 v5, v1, -0x1

    .line 41
    new-array v5, v5, [Lio/reactivex/internal/operators/flowable/s2$b;

    .line 43
    invoke-static {v0, v2, v5, v2, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 46
    add-int/lit8 v2, v3, 0x1

    .line 48
    sub-int/2addr v1, v3

    .line 49
    sub-int/2addr v1, v4

    .line 50
    invoke-static {v0, v2, v5, v3, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 53
    move-object v1, v5

    .line 54
    :goto_2
    iget-object v2, p0, Lio/reactivex/internal/operators/flowable/s2$c;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 56
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/core/a2;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 59
    move-result v0

    .line 60
    if-eqz v0, :cond_0

    .line 62
    :goto_3
    return-void
.end method

.method public dispose()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/s2$c;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lio/reactivex/internal/operators/flowable/s2$c;->k:[Lio/reactivex/internal/operators/flowable/s2$b;

    .line 9
    if-eq v0, v1, :cond_0

    .line 11
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/s2$c;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 13
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    move-result-object v0

    .line 17
    check-cast v0, [Lio/reactivex/internal/operators/flowable/s2$b;

    .line 19
    if-eq v0, v1, :cond_0

    .line 21
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/s2$c;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 23
    const/4 v1, 0x0

    .line 24
    invoke-static {v0, p0, v1}, Landroidx/compose/animation/core/a2;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 27
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/s2$c;->e:Ljava/util/concurrent/atomic/AtomicReference;

    .line 29
    invoke-static {v0}, Lio/reactivex/internal/subscriptions/j;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 32
    :cond_0
    return-void
.end method

.method public isDisposed()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/s2$c;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lio/reactivex/internal/operators/flowable/s2$c;->k:[Lio/reactivex/internal/operators/flowable/s2$b;

    .line 9
    if-ne v0, v1, :cond_0

    .line 11
    const/4 v0, 0x1

    .line 12
    return v0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    return v0
.end method

.method public onComplete()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/s2$c;->f:Ljava/lang/Object;

    .line 3
    if-nez v0, :cond_0

    .line 5
    sget-object v0, Lio/reactivex/internal/util/q;->COMPLETE:Lio/reactivex/internal/util/q;

    .line 7
    iput-object v0, p0, Lio/reactivex/internal/operators/flowable/s2$c;->f:Ljava/lang/Object;

    .line 9
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/s2$c;->c()V

    .line 12
    :cond_0
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/s2$c;->f:Ljava/lang/Object;

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-static {p1}, Lio/reactivex/internal/util/q;->g(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/s2$c;->f:Ljava/lang/Object;

    .line 11
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/s2$c;->c()V

    .line 14
    return-void

    .line 15
    :cond_0
    invoke-static {p1}, Lio/reactivex/plugins/a;->Y(Ljava/lang/Throwable;)V

    .line 18
    return-void
.end method

.method public onNext(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lio/reactivex/internal/operators/flowable/s2$c;->g:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/s2$c;->h:Lrb/o;

    .line 7
    invoke-interface {v0, p1}, Lrb/o;->offer(Ljava/lang/Object;)Z

    .line 10
    move-result p1

    .line 11
    if-nez p1, :cond_0

    .line 13
    new-instance p1, Lio/reactivex/exceptions/MissingBackpressureException;

    .line 15
    const-string v0, "Prefetch queue is full?!"

    .line 17
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 20
    invoke-virtual {p0, p1}, Lio/reactivex/internal/operators/flowable/s2$c;->onError(Ljava/lang/Throwable;)V

    .line 23
    return-void

    .line 24
    :cond_0
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/s2$c;->c()V

    .line 27
    return-void
.end method

.method public onSubscribe(Lorg/reactivestreams/w;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/s2$c;->e:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    invoke-static {v0, p1}, Lio/reactivex/internal/subscriptions/j;->h(Ljava/util/concurrent/atomic/AtomicReference;Lorg/reactivestreams/w;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_2

    .line 9
    instance-of v0, p1, Lrb/l;

    .line 11
    if-eqz v0, :cond_1

    .line 13
    move-object v0, p1

    .line 14
    check-cast v0, Lrb/l;

    .line 16
    const/4 v1, 0x7

    .line 17
    invoke-interface {v0, v1}, Lrb/k;->e(I)I

    .line 20
    move-result v1

    .line 21
    const/4 v2, 0x1

    .line 22
    if-ne v1, v2, :cond_0

    .line 24
    iput v1, p0, Lio/reactivex/internal/operators/flowable/s2$c;->g:I

    .line 26
    iput-object v0, p0, Lio/reactivex/internal/operators/flowable/s2$c;->h:Lrb/o;

    .line 28
    sget-object p1, Lio/reactivex/internal/util/q;->COMPLETE:Lio/reactivex/internal/util/q;

    .line 30
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/s2$c;->f:Ljava/lang/Object;

    .line 32
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/s2$c;->c()V

    .line 35
    return-void

    .line 36
    :cond_0
    const/4 v2, 0x2

    .line 37
    if-ne v1, v2, :cond_1

    .line 39
    iput v1, p0, Lio/reactivex/internal/operators/flowable/s2$c;->g:I

    .line 41
    iput-object v0, p0, Lio/reactivex/internal/operators/flowable/s2$c;->h:Lrb/o;

    .line 43
    iget v0, p0, Lio/reactivex/internal/operators/flowable/s2$c;->b:I

    .line 45
    int-to-long v0, v0

    .line 46
    invoke-interface {p1, v0, v1}, Lorg/reactivestreams/w;->request(J)V

    .line 49
    return-void

    .line 50
    :cond_1
    new-instance v0, Lio/reactivex/internal/queue/b;

    .line 52
    iget v1, p0, Lio/reactivex/internal/operators/flowable/s2$c;->b:I

    .line 54
    invoke-direct {v0, v1}, Lio/reactivex/internal/queue/b;-><init>(I)V

    .line 57
    iput-object v0, p0, Lio/reactivex/internal/operators/flowable/s2$c;->h:Lrb/o;

    .line 59
    iget v0, p0, Lio/reactivex/internal/operators/flowable/s2$c;->b:I

    .line 61
    int-to-long v0, v0

    .line 62
    invoke-interface {p1, v0, v1}, Lorg/reactivestreams/w;->request(J)V

    .line 65
    :cond_2
    return-void
.end method

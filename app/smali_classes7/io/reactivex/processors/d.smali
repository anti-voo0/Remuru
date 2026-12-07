.class public final Lio/reactivex/processors/d;
.super Lio/reactivex/processors/c;
.source "MulticastProcessor.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/processors/d$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lio/reactivex/processors/c<",
        "TT;>;"
    }
.end annotation

.annotation runtime Lpb/b;
    value = .enum Lpb/a;->FULL:Lpb/a;
.end annotation

.annotation runtime Lpb/h;
    value = "none"
.end annotation


# static fields
.field static final m:[Lio/reactivex/processors/d$a;

.field static final n:[Lio/reactivex/processors/d$a;


# instance fields
.field final a:Ljava/util/concurrent/atomic/AtomicInteger;

.field final b:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Lorg/reactivestreams/w;",
            ">;"
        }
    .end annotation
.end field

.field final c:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "[",
            "Lio/reactivex/processors/d$a<",
            "TT;>;>;"
        }
    .end annotation
.end field

.field final d:Ljava/util/concurrent/atomic/AtomicBoolean;

.field final e:I

.field final f:I

.field final g:Z

.field volatile h:Lrb/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lrb/o<",
            "TT;>;"
        }
    .end annotation
.end field

.field volatile i:Z

.field volatile j:Ljava/lang/Throwable;

.field k:I

.field l:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v1, v0, [Lio/reactivex/processors/d$a;

    .line 4
    sput-object v1, Lio/reactivex/processors/d;->m:[Lio/reactivex/processors/d$a;

    .line 6
    new-array v0, v0, [Lio/reactivex/processors/d$a;

    .line 8
    sput-object v0, Lio/reactivex/processors/d;->n:[Lio/reactivex/processors/d$a;

    .line 10
    return-void
.end method

.method constructor <init>(IZ)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lio/reactivex/l;-><init>()V

    .line 4
    const-string v0, "bufferSize"

    .line 6
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 9
    iput p1, p0, Lio/reactivex/processors/d;->e:I

    .line 11
    shr-int/lit8 v0, p1, 0x2

    .line 13
    sub-int/2addr p1, v0

    .line 14
    iput p1, p0, Lio/reactivex/processors/d;->f:I

    .line 16
    new-instance p1, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 18
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 21
    iput-object p1, p0, Lio/reactivex/processors/d;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 23
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 25
    sget-object v0, Lio/reactivex/processors/d;->m:[Lio/reactivex/processors/d$a;

    .line 27
    invoke-direct {p1, v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 30
    iput-object p1, p0, Lio/reactivex/processors/d;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 32
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 34
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 37
    iput-object p1, p0, Lio/reactivex/processors/d;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 39
    iput-boolean p2, p0, Lio/reactivex/processors/d;->g:Z

    .line 41
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 43
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>()V

    .line 46
    iput-object p1, p0, Lio/reactivex/processors/d;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 48
    return-void
.end method

.method public static j()Lio/reactivex/processors/d;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">()",
            "Lio/reactivex/processors/d<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/processors/d;

    .line 3
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v0, v1, v2}, Lio/reactivex/processors/d;-><init>(IZ)V

    .line 11
    return-object v0
.end method

.method public static k(I)Lio/reactivex/processors/d;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(I)",
            "Lio/reactivex/processors/d<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/processors/d;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lio/reactivex/processors/d;-><init>(IZ)V

    .line 7
    return-object v0
.end method

.method public static l(IZ)Lio/reactivex/processors/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(IZ)",
            "Lio/reactivex/processors/d<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/processors/d;

    .line 3
    invoke-direct {v0, p0, p1}, Lio/reactivex/processors/d;-><init>(IZ)V

    .line 6
    return-object v0
.end method

.method public static m(Z)Lio/reactivex/processors/d;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(Z)",
            "Lio/reactivex/processors/d<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/processors/d;

    .line 3
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 6
    move-result v1

    .line 7
    invoke-direct {v0, v1, p0}, Lio/reactivex/processors/d;-><init>(IZ)V

    .line 10
    return-object v0
.end method


# virtual methods
.method public d()Ljava/lang/Throwable;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/processors/d;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Lio/reactivex/processors/d;->j:Ljava/lang/Throwable;

    .line 11
    return-object v0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return-object v0
.end method

.method public e()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/processors/d;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Lio/reactivex/processors/d;->j:Ljava/lang/Throwable;

    .line 11
    if-nez v0, :cond_0

    .line 13
    const/4 v0, 0x1

    .line 14
    return v0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    return v0
.end method

.method public f()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/processors/d;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lio/reactivex/processors/d$a;

    .line 9
    array-length v0, v0

    .line 10
    if-eqz v0, :cond_0

    .line 12
    const/4 v0, 0x1

    .line 13
    return v0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    return v0
.end method

.method public g()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/processors/d;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Lio/reactivex/processors/d;->j:Ljava/lang/Throwable;

    .line 11
    if-eqz v0, :cond_0

    .line 13
    const/4 v0, 0x1

    .line 14
    return v0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    return v0
.end method

.method i(Lio/reactivex/processors/d$a;)Z
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/processors/d$a<",
            "TT;>;)Z"
        }
    .end annotation

    .prologue
    .line 1
    :cond_0
    iget-object v0, p0, Lio/reactivex/processors/d;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lio/reactivex/processors/d$a;

    .line 9
    sget-object v1, Lio/reactivex/processors/d;->n:[Lio/reactivex/processors/d$a;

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
    new-array v3, v3, [Lio/reactivex/processors/d$a;

    .line 20
    invoke-static {v0, v2, v3, v2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 23
    aput-object p1, v3, v1

    .line 25
    iget-object v1, p0, Lio/reactivex/processors/d;->c:Ljava/util/concurrent/atomic/AtomicReference;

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

.method n()V
    .locals 22

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    iget-object v0, v1, Lio/reactivex/processors/d;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 5
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    goto/16 :goto_d

    .line 13
    :cond_0
    iget-object v2, v1, Lio/reactivex/processors/d;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 15
    iget v0, v1, Lio/reactivex/processors/d;->k:I

    .line 17
    iget v3, v1, Lio/reactivex/processors/d;->f:I

    .line 19
    iget v4, v1, Lio/reactivex/processors/d;->l:I

    .line 21
    const/4 v5, 0x1

    .line 22
    move v6, v5

    .line 23
    :cond_1
    :goto_0
    iget-object v7, v1, Lio/reactivex/processors/d;->h:Lrb/o;

    .line 25
    if-eqz v7, :cond_12

    .line 27
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 30
    move-result-object v8

    .line 31
    check-cast v8, [Lio/reactivex/processors/d$a;

    .line 33
    array-length v9, v8

    .line 34
    if-eqz v9, :cond_12

    .line 36
    array-length v9, v8

    .line 37
    const/4 v12, 0x0

    .line 38
    move v13, v12

    .line 39
    const-wide/16 v14, -0x1

    .line 41
    :goto_1
    const-wide/16 v16, 0x0

    .line 43
    if-ge v13, v9, :cond_4

    .line 45
    const-wide/16 v18, -0x1

    .line 47
    aget-object v10, v8, v13

    .line 49
    invoke-virtual {v10}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 52
    move-result-wide v20

    .line 53
    cmp-long v11, v20, v16

    .line 55
    if-ltz v11, :cond_3

    .line 57
    cmp-long v11, v14, v18

    .line 59
    if-nez v11, :cond_2

    .line 61
    iget-wide v10, v10, Lio/reactivex/processors/d$a;->c:J

    .line 63
    sub-long v14, v20, v10

    .line 65
    goto :goto_2

    .line 66
    :cond_2
    iget-wide v10, v10, Lio/reactivex/processors/d$a;->c:J

    .line 68
    sub-long v10, v20, v10

    .line 70
    invoke-static {v14, v15, v10, v11}, Ljava/lang/Math;->min(JJ)J

    .line 73
    move-result-wide v14

    .line 74
    :cond_3
    :goto_2
    add-int/lit8 v13, v13, 0x1

    .line 76
    goto :goto_1

    .line 77
    :cond_4
    move v9, v0

    .line 78
    :cond_5
    :goto_3
    cmp-long v10, v14, v16

    .line 80
    if-lez v10, :cond_d

    .line 82
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 85
    move-result-object v0

    .line 86
    check-cast v0, [Lio/reactivex/processors/d$a;

    .line 88
    sget-object v11, Lio/reactivex/processors/d;->n:[Lio/reactivex/processors/d$a;

    .line 90
    if-ne v0, v11, :cond_6

    .line 92
    invoke-interface {v7}, Lrb/o;->clear()V

    .line 95
    return-void

    .line 96
    :cond_6
    if-eq v8, v0, :cond_7

    .line 98
    goto/16 :goto_a

    .line 100
    :cond_7
    iget-boolean v0, v1, Lio/reactivex/processors/d;->i:Z

    .line 102
    :try_start_0
    invoke-interface {v7}, Lrb/o;->poll()Ljava/lang/Object;

    .line 105
    move-result-object v11
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 106
    goto :goto_4

    .line 107
    :catchall_0
    move-exception v0

    .line 108
    invoke-static {v0}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 111
    iget-object v11, v1, Lio/reactivex/processors/d;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 113
    invoke-static {v11}, Lio/reactivex/internal/subscriptions/j;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 116
    iput-object v0, v1, Lio/reactivex/processors/d;->j:Ljava/lang/Throwable;

    .line 118
    iput-boolean v5, v1, Lio/reactivex/processors/d;->i:Z

    .line 120
    const/4 v11, 0x0

    .line 121
    move v0, v5

    .line 122
    :goto_4
    if-nez v11, :cond_8

    .line 124
    move v13, v5

    .line 125
    goto :goto_5

    .line 126
    :cond_8
    move v13, v12

    .line 127
    :goto_5
    if-eqz v0, :cond_a

    .line 129
    if-eqz v13, :cond_a

    .line 131
    iget-object v0, v1, Lio/reactivex/processors/d;->j:Ljava/lang/Throwable;

    .line 133
    if-eqz v0, :cond_9

    .line 135
    sget-object v3, Lio/reactivex/processors/d;->n:[Lio/reactivex/processors/d$a;

    .line 137
    invoke-virtual {v2, v3}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 140
    move-result-object v2

    .line 141
    check-cast v2, [Lio/reactivex/processors/d$a;

    .line 143
    array-length v3, v2

    .line 144
    :goto_6
    if-ge v12, v3, :cond_13

    .line 146
    aget-object v4, v2, v12

    .line 148
    invoke-virtual {v4, v0}, Lio/reactivex/processors/d$a;->b(Ljava/lang/Throwable;)V

    .line 151
    add-int/lit8 v12, v12, 0x1

    .line 153
    goto :goto_6

    .line 154
    :cond_9
    sget-object v0, Lio/reactivex/processors/d;->n:[Lio/reactivex/processors/d$a;

    .line 156
    invoke-virtual {v2, v0}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 159
    move-result-object v0

    .line 160
    check-cast v0, [Lio/reactivex/processors/d$a;

    .line 162
    array-length v2, v0

    .line 163
    :goto_7
    if-ge v12, v2, :cond_13

    .line 165
    aget-object v3, v0, v12

    .line 167
    invoke-virtual {v3}, Lio/reactivex/processors/d$a;->a()V

    .line 170
    add-int/lit8 v12, v12, 0x1

    .line 172
    goto :goto_7

    .line 173
    :cond_a
    if-eqz v13, :cond_b

    .line 175
    goto :goto_9

    .line 176
    :cond_b
    array-length v0, v8

    .line 177
    move v10, v12

    .line 178
    :goto_8
    if-ge v10, v0, :cond_c

    .line 180
    aget-object v13, v8, v10

    .line 182
    invoke-virtual {v13, v11}, Lio/reactivex/processors/d$a;->c(Ljava/lang/Object;)V

    .line 185
    add-int/lit8 v10, v10, 0x1

    .line 187
    goto :goto_8

    .line 188
    :cond_c
    const-wide/16 v10, 0x1

    .line 190
    sub-long/2addr v14, v10

    .line 191
    if-eq v4, v5, :cond_5

    .line 193
    add-int/lit8 v9, v9, 0x1

    .line 195
    if-ne v9, v3, :cond_5

    .line 197
    iget-object v0, v1, Lio/reactivex/processors/d;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 199
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 202
    move-result-object v0

    .line 203
    check-cast v0, Lorg/reactivestreams/w;

    .line 205
    int-to-long v9, v3

    .line 206
    invoke-interface {v0, v9, v10}, Lorg/reactivestreams/w;->request(J)V

    .line 209
    move v9, v12

    .line 210
    goto/16 :goto_3

    .line 212
    :cond_d
    :goto_9
    if-nez v10, :cond_11

    .line 214
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 217
    move-result-object v0

    .line 218
    check-cast v0, [Lio/reactivex/processors/d$a;

    .line 220
    sget-object v10, Lio/reactivex/processors/d;->n:[Lio/reactivex/processors/d$a;

    .line 222
    if-ne v0, v10, :cond_e

    .line 224
    invoke-interface {v7}, Lrb/o;->clear()V

    .line 227
    return-void

    .line 228
    :cond_e
    if-eq v8, v0, :cond_f

    .line 230
    :goto_a
    move v0, v9

    .line 231
    goto/16 :goto_0

    .line 233
    :cond_f
    iget-boolean v0, v1, Lio/reactivex/processors/d;->i:Z

    .line 235
    if-eqz v0, :cond_11

    .line 237
    invoke-interface {v7}, Lrb/o;->isEmpty()Z

    .line 240
    move-result v0

    .line 241
    if-eqz v0, :cond_11

    .line 243
    iget-object v0, v1, Lio/reactivex/processors/d;->j:Ljava/lang/Throwable;

    .line 245
    if-eqz v0, :cond_10

    .line 247
    invoke-virtual {v2, v10}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 250
    move-result-object v2

    .line 251
    check-cast v2, [Lio/reactivex/processors/d$a;

    .line 253
    array-length v3, v2

    .line 254
    :goto_b
    if-ge v12, v3, :cond_13

    .line 256
    aget-object v4, v2, v12

    .line 258
    invoke-virtual {v4, v0}, Lio/reactivex/processors/d$a;->b(Ljava/lang/Throwable;)V

    .line 261
    add-int/lit8 v12, v12, 0x1

    .line 263
    goto :goto_b

    .line 264
    :cond_10
    invoke-virtual {v2, v10}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 267
    move-result-object v0

    .line 268
    check-cast v0, [Lio/reactivex/processors/d$a;

    .line 270
    array-length v2, v0

    .line 271
    :goto_c
    if-ge v12, v2, :cond_13

    .line 273
    aget-object v3, v0, v12

    .line 275
    invoke-virtual {v3}, Lio/reactivex/processors/d$a;->a()V

    .line 278
    add-int/lit8 v12, v12, 0x1

    .line 280
    goto :goto_c

    .line 281
    :cond_11
    move v0, v9

    .line 282
    :cond_12
    iput v0, v1, Lio/reactivex/processors/d;->k:I

    .line 284
    iget-object v7, v1, Lio/reactivex/processors/d;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 286
    neg-int v6, v6

    .line 287
    invoke-virtual {v7, v6}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 290
    move-result v6

    .line 291
    if-nez v6, :cond_1

    .line 293
    :cond_13
    :goto_d
    return-void
.end method

.method public o(Ljava/lang/Object;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)Z"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/processors/d;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 10
    return v1

    .line 11
    :cond_0
    const-string v0, "offer called with null. Null values are generally not allowed in 2.x operators and sources."

    .line 13
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    iget v0, p0, Lio/reactivex/processors/d;->l:I

    .line 18
    if-nez v0, :cond_1

    .line 20
    iget-object v0, p0, Lio/reactivex/processors/d;->h:Lrb/o;

    .line 22
    invoke-interface {v0, p1}, Lrb/o;->offer(Ljava/lang/Object;)Z

    .line 25
    move-result p1

    .line 26
    if-eqz p1, :cond_1

    .line 28
    invoke-virtual {p0}, Lio/reactivex/processors/d;->n()V

    .line 31
    const/4 p1, 0x1

    .line 32
    return p1

    .line 33
    :cond_1
    return v1
.end method

.method public onComplete()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/processors/d;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    iput-boolean v2, p0, Lio/reactivex/processors/d;->i:Z

    .line 13
    invoke-virtual {p0}, Lio/reactivex/processors/d;->n()V

    .line 16
    :cond_0
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 3

    .prologue
    .line 1
    const-string v0, "onError called with null. Null values are generally not allowed in 2.x operators and sources."

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    iget-object v0, p0, Lio/reactivex/processors/d;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 8
    const/4 v1, 0x0

    .line 9
    const/4 v2, 0x1

    .line 10
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 16
    iput-object p1, p0, Lio/reactivex/processors/d;->j:Ljava/lang/Throwable;

    .line 18
    iput-boolean v2, p0, Lio/reactivex/processors/d;->i:Z

    .line 20
    invoke-virtual {p0}, Lio/reactivex/processors/d;->n()V

    .line 23
    return-void

    .line 24
    :cond_0
    invoke-static {p1}, Lio/reactivex/plugins/a;->Y(Ljava/lang/Throwable;)V

    .line 27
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
    iget-object v0, p0, Lio/reactivex/processors/d;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    return-void

    .line 10
    :cond_0
    iget v0, p0, Lio/reactivex/processors/d;->l:I

    .line 12
    if-nez v0, :cond_1

    .line 14
    const-string v0, "onNext called with null. Null values are generally not allowed in 2.x operators and sources."

    .line 16
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    iget-object v0, p0, Lio/reactivex/processors/d;->h:Lrb/o;

    .line 21
    invoke-interface {v0, p1}, Lrb/o;->offer(Ljava/lang/Object;)Z

    .line 24
    move-result p1

    .line 25
    if-nez p1, :cond_1

    .line 27
    iget-object p1, p0, Lio/reactivex/processors/d;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 29
    invoke-static {p1}, Lio/reactivex/internal/subscriptions/j;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 32
    new-instance p1, Lio/reactivex/exceptions/MissingBackpressureException;

    .line 34
    invoke-direct {p1}, Lio/reactivex/exceptions/MissingBackpressureException;-><init>()V

    .line 37
    invoke-virtual {p0, p1}, Lio/reactivex/processors/d;->onError(Ljava/lang/Throwable;)V

    .line 40
    return-void

    .line 41
    :cond_1
    invoke-virtual {p0}, Lio/reactivex/processors/d;->n()V

    .line 44
    return-void
.end method

.method public onSubscribe(Lorg/reactivestreams/w;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/processors/d;->b:Ljava/util/concurrent/atomic/AtomicReference;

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
    const/4 v1, 0x3

    .line 17
    invoke-interface {v0, v1}, Lrb/k;->e(I)I

    .line 20
    move-result v1

    .line 21
    const/4 v2, 0x1

    .line 22
    if-ne v1, v2, :cond_0

    .line 24
    iput v1, p0, Lio/reactivex/processors/d;->l:I

    .line 26
    iput-object v0, p0, Lio/reactivex/processors/d;->h:Lrb/o;

    .line 28
    iput-boolean v2, p0, Lio/reactivex/processors/d;->i:Z

    .line 30
    invoke-virtual {p0}, Lio/reactivex/processors/d;->n()V

    .line 33
    return-void

    .line 34
    :cond_0
    const/4 v2, 0x2

    .line 35
    if-ne v1, v2, :cond_1

    .line 37
    iput v1, p0, Lio/reactivex/processors/d;->l:I

    .line 39
    iput-object v0, p0, Lio/reactivex/processors/d;->h:Lrb/o;

    .line 41
    iget v0, p0, Lio/reactivex/processors/d;->e:I

    .line 43
    int-to-long v0, v0

    .line 44
    invoke-interface {p1, v0, v1}, Lorg/reactivestreams/w;->request(J)V

    .line 47
    return-void

    .line 48
    :cond_1
    new-instance v0, Lio/reactivex/internal/queue/b;

    .line 50
    iget v1, p0, Lio/reactivex/processors/d;->e:I

    .line 52
    invoke-direct {v0, v1}, Lio/reactivex/internal/queue/b;-><init>(I)V

    .line 55
    iput-object v0, p0, Lio/reactivex/processors/d;->h:Lrb/o;

    .line 57
    iget v0, p0, Lio/reactivex/processors/d;->e:I

    .line 59
    int-to-long v0, v0

    .line 60
    invoke-interface {p1, v0, v1}, Lorg/reactivestreams/w;->request(J)V

    .line 63
    :cond_2
    return-void
.end method

.method p(Lio/reactivex/processors/d$a;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/processors/d$a<",
            "TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    :cond_0
    iget-object v0, p0, Lio/reactivex/processors/d;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lio/reactivex/processors/d$a;

    .line 9
    array-length v1, v0

    .line 10
    if-nez v1, :cond_1

    .line 12
    goto :goto_2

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
    goto :goto_2

    .line 29
    :cond_4
    const/4 v4, 0x1

    .line 30
    if-ne v1, v4, :cond_6

    .line 32
    iget-boolean v1, p0, Lio/reactivex/processors/d;->g:Z

    .line 34
    if-eqz v1, :cond_5

    .line 36
    iget-object v1, p0, Lio/reactivex/processors/d;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 38
    sget-object v2, Lio/reactivex/processors/d;->n:[Lio/reactivex/processors/d$a;

    .line 40
    invoke-static {v1, v0, v2}, Landroidx/compose/animation/core/a2;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_0

    .line 46
    iget-object p1, p0, Lio/reactivex/processors/d;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 48
    invoke-static {p1}, Lio/reactivex/internal/subscriptions/j;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 51
    iget-object p1, p0, Lio/reactivex/processors/d;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 53
    invoke-virtual {p1, v4}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 56
    return-void

    .line 57
    :cond_5
    iget-object v1, p0, Lio/reactivex/processors/d;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 59
    sget-object v2, Lio/reactivex/processors/d;->m:[Lio/reactivex/processors/d$a;

    .line 61
    invoke-static {v1, v0, v2}, Landroidx/compose/animation/core/a2;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 64
    move-result v0

    .line 65
    if-eqz v0, :cond_0

    .line 67
    goto :goto_2

    .line 68
    :cond_6
    add-int/lit8 v5, v1, -0x1

    .line 70
    new-array v5, v5, [Lio/reactivex/processors/d$a;

    .line 72
    invoke-static {v0, v2, v5, v2, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 75
    add-int/lit8 v2, v3, 0x1

    .line 77
    sub-int/2addr v1, v3

    .line 78
    sub-int/2addr v1, v4

    .line 79
    invoke-static {v0, v2, v5, v3, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 82
    iget-object v1, p0, Lio/reactivex/processors/d;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 84
    invoke-static {v1, v0, v5}, Landroidx/compose/animation/core/a2;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 87
    move-result v0

    .line 88
    if-eqz v0, :cond_0

    .line 90
    :goto_2
    return-void
.end method

.method public q()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/processors/d;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    sget-object v1, Lio/reactivex/internal/subscriptions/g;->INSTANCE:Lio/reactivex/internal/subscriptions/g;

    .line 5
    invoke-static {v0, v1}, Lio/reactivex/internal/subscriptions/j;->h(Ljava/util/concurrent/atomic/AtomicReference;Lorg/reactivestreams/w;)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    new-instance v0, Lio/reactivex/internal/queue/b;

    .line 13
    iget v1, p0, Lio/reactivex/processors/d;->e:I

    .line 15
    invoke-direct {v0, v1}, Lio/reactivex/internal/queue/b;-><init>(I)V

    .line 18
    iput-object v0, p0, Lio/reactivex/processors/d;->h:Lrb/o;

    .line 20
    :cond_0
    return-void
.end method

.method public r()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/processors/d;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    sget-object v1, Lio/reactivex/internal/subscriptions/g;->INSTANCE:Lio/reactivex/internal/subscriptions/g;

    .line 5
    invoke-static {v0, v1}, Lio/reactivex/internal/subscriptions/j;->h(Ljava/util/concurrent/atomic/AtomicReference;Lorg/reactivestreams/w;)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    new-instance v0, Lio/reactivex/internal/queue/c;

    .line 13
    iget v1, p0, Lio/reactivex/processors/d;->e:I

    .line 15
    invoke-direct {v0, v1}, Lio/reactivex/internal/queue/c;-><init>(I)V

    .line 18
    iput-object v0, p0, Lio/reactivex/processors/d;->h:Lrb/o;

    .line 20
    :cond_0
    return-void
.end method

.method protected subscribeActual(Lorg/reactivestreams/v;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/v<",
            "-TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/processors/d$a;

    .line 3
    invoke-direct {v0, p1, p0}, Lio/reactivex/processors/d$a;-><init>(Lorg/reactivestreams/v;Lio/reactivex/processors/d;)V

    .line 6
    invoke-interface {p1, v0}, Lorg/reactivestreams/v;->onSubscribe(Lorg/reactivestreams/w;)V

    .line 9
    invoke-virtual {p0, v0}, Lio/reactivex/processors/d;->i(Lio/reactivex/processors/d$a;)Z

    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_1

    .line 15
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 18
    move-result-wide v1

    .line 19
    const-wide/high16 v3, -0x8000000000000000L

    .line 21
    cmp-long p1, v1, v3

    .line 23
    if-nez p1, :cond_0

    .line 25
    invoke-virtual {p0, v0}, Lio/reactivex/processors/d;->p(Lio/reactivex/processors/d$a;)V

    .line 28
    return-void

    .line 29
    :cond_0
    invoke-virtual {p0}, Lio/reactivex/processors/d;->n()V

    .line 32
    return-void

    .line 33
    :cond_1
    iget-object v0, p0, Lio/reactivex/processors/d;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 35
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 38
    move-result v0

    .line 39
    if-nez v0, :cond_2

    .line 41
    iget-boolean v0, p0, Lio/reactivex/processors/d;->g:Z

    .line 43
    if-nez v0, :cond_3

    .line 45
    :cond_2
    iget-object v0, p0, Lio/reactivex/processors/d;->j:Ljava/lang/Throwable;

    .line 47
    if-eqz v0, :cond_3

    .line 49
    invoke-interface {p1, v0}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V

    .line 52
    return-void

    .line 53
    :cond_3
    invoke-interface {p1}, Lorg/reactivestreams/v;->onComplete()V

    .line 56
    return-void
.end method

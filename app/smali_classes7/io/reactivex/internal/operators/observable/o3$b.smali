.class final Lio/reactivex/internal/operators/observable/o3$b;
.super Ljava/util/concurrent/atomic/AtomicInteger;
.source "ObservableSwitchMap.java"

# interfaces
.implements Lio/reactivex/i0;
.implements Lio/reactivex/disposables/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/reactivex/internal/operators/observable/o3;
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
        "Lio/reactivex/i0<",
        "TT;>;",
        "Lio/reactivex/disposables/c;"
    }
.end annotation


# static fields
.field private static final k:J = -0x3072c973d405526bL

.field static final l:Lio/reactivex/internal/operators/observable/o3$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/internal/operators/observable/o3$a<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field final a:Lio/reactivex/i0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/i0<",
            "-TR;>;"
        }
    .end annotation
.end field

.field final b:Lqb/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/g0<",
            "+TR;>;>;"
        }
    .end annotation
.end field

.field final c:I

.field final d:Z

.field final e:Lio/reactivex/internal/util/c;

.field volatile f:Z

.field volatile g:Z

.field h:Lio/reactivex/disposables/c;

.field final i:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Lio/reactivex/internal/operators/observable/o3$a<",
            "TT;TR;>;>;"
        }
    .end annotation
.end field

.field volatile j:J


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/observable/o3$a;

    .line 3
    const-wide/16 v1, -0x1

    .line 5
    const/4 v3, 0x1

    .line 6
    const/4 v4, 0x0

    .line 7
    invoke-direct {v0, v4, v1, v2, v3}, Lio/reactivex/internal/operators/observable/o3$a;-><init>(Lio/reactivex/internal/operators/observable/o3$b;JI)V

    .line 10
    sput-object v0, Lio/reactivex/internal/operators/observable/o3$b;->l:Lio/reactivex/internal/operators/observable/o3$a;

    .line 12
    invoke-static {v0}, Lio/reactivex/internal/disposables/d;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 15
    return-void
.end method

.method constructor <init>(Lio/reactivex/i0;Lqb/o;IZ)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/i0<",
            "-TR;>;",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/g0<",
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
    iput-object v0, p0, Lio/reactivex/internal/operators/observable/o3$b;->i:Ljava/util/concurrent/atomic/AtomicReference;

    .line 11
    iput-object p1, p0, Lio/reactivex/internal/operators/observable/o3$b;->a:Lio/reactivex/i0;

    .line 13
    iput-object p2, p0, Lio/reactivex/internal/operators/observable/o3$b;->b:Lqb/o;

    .line 15
    iput p3, p0, Lio/reactivex/internal/operators/observable/o3$b;->c:I

    .line 17
    iput-boolean p4, p0, Lio/reactivex/internal/operators/observable/o3$b;->d:Z

    .line 19
    new-instance p1, Lio/reactivex/internal/util/c;

    .line 21
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 24
    iput-object p1, p0, Lio/reactivex/internal/operators/observable/o3$b;->e:Lio/reactivex/internal/util/c;

    .line 26
    return-void
.end method


# virtual methods
.method a()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/o3$b;->i:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lio/reactivex/internal/operators/observable/o3$a;

    .line 9
    sget-object v1, Lio/reactivex/internal/operators/observable/o3$b;->l:Lio/reactivex/internal/operators/observable/o3$a;

    .line 11
    if-eq v0, v1, :cond_0

    .line 13
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/o3$b;->i:Ljava/util/concurrent/atomic/AtomicReference;

    .line 15
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lio/reactivex/internal/operators/observable/o3$a;

    .line 21
    if-eq v0, v1, :cond_0

    .line 23
    if-eqz v0, :cond_0

    .line 25
    invoke-static {v0}, Lio/reactivex/internal/disposables/d;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 28
    :cond_0
    return-void
.end method

.method b()V
    .locals 13

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    goto/16 :goto_8

    .line 9
    :cond_0
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/o3$b;->a:Lio/reactivex/i0;

    .line 11
    iget-object v1, p0, Lio/reactivex/internal/operators/observable/o3$b;->i:Ljava/util/concurrent/atomic/AtomicReference;

    .line 13
    iget-boolean v2, p0, Lio/reactivex/internal/operators/observable/o3$b;->d:Z

    .line 15
    const/4 v3, 0x1

    .line 16
    move v4, v3

    .line 17
    :cond_1
    :goto_0
    iget-boolean v5, p0, Lio/reactivex/internal/operators/observable/o3$b;->g:Z

    .line 19
    if-eqz v5, :cond_2

    .line 21
    goto/16 :goto_8

    .line 23
    :cond_2
    iget-boolean v5, p0, Lio/reactivex/internal/operators/observable/o3$b;->f:Z

    .line 25
    const/4 v6, 0x0

    .line 26
    if-eqz v5, :cond_7

    .line 28
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 31
    move-result-object v5

    .line 32
    if-nez v5, :cond_3

    .line 34
    move v5, v3

    .line 35
    goto :goto_1

    .line 36
    :cond_3
    move v5, v6

    .line 37
    :goto_1
    if-eqz v2, :cond_5

    .line 39
    if-eqz v5, :cond_7

    .line 41
    iget-object v1, p0, Lio/reactivex/internal/operators/observable/o3$b;->e:Lio/reactivex/internal/util/c;

    .line 43
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 46
    move-result-object v1

    .line 47
    check-cast v1, Ljava/lang/Throwable;

    .line 49
    if-eqz v1, :cond_4

    .line 51
    invoke-interface {v0, v1}, Lio/reactivex/i0;->onError(Ljava/lang/Throwable;)V

    .line 54
    goto/16 :goto_8

    .line 56
    :cond_4
    invoke-interface {v0}, Lio/reactivex/i0;->onComplete()V

    .line 59
    goto/16 :goto_8

    .line 61
    :cond_5
    iget-object v7, p0, Lio/reactivex/internal/operators/observable/o3$b;->e:Lio/reactivex/internal/util/c;

    .line 63
    invoke-virtual {v7}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 66
    move-result-object v7

    .line 67
    check-cast v7, Ljava/lang/Throwable;

    .line 69
    if-eqz v7, :cond_6

    .line 71
    iget-object v1, p0, Lio/reactivex/internal/operators/observable/o3$b;->e:Lio/reactivex/internal/util/c;

    .line 73
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 76
    invoke-static {v1}, Lio/reactivex/internal/util/k;->c(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 79
    move-result-object v1

    .line 80
    invoke-interface {v0, v1}, Lio/reactivex/i0;->onError(Ljava/lang/Throwable;)V

    .line 83
    return-void

    .line 84
    :cond_6
    if-eqz v5, :cond_7

    .line 86
    invoke-interface {v0}, Lio/reactivex/i0;->onComplete()V

    .line 89
    return-void

    .line 90
    :cond_7
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 93
    move-result-object v5

    .line 94
    check-cast v5, Lio/reactivex/internal/operators/observable/o3$a;

    .line 96
    if-eqz v5, :cond_12

    .line 98
    iget-object v7, v5, Lio/reactivex/internal/operators/observable/o3$a;->d:Lrb/o;

    .line 100
    if-eqz v7, :cond_12

    .line 102
    iget-boolean v8, v5, Lio/reactivex/internal/operators/observable/o3$a;->e:Z

    .line 104
    const/4 v9, 0x0

    .line 105
    if-eqz v8, :cond_a

    .line 107
    invoke-interface {v7}, Lrb/o;->isEmpty()Z

    .line 110
    move-result v8

    .line 111
    if-eqz v2, :cond_8

    .line 113
    if-eqz v8, :cond_a

    .line 115
    invoke-static {v1, v5, v9}, Landroidx/compose/animation/core/a2;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 118
    goto :goto_0

    .line 119
    :cond_8
    iget-object v10, p0, Lio/reactivex/internal/operators/observable/o3$b;->e:Lio/reactivex/internal/util/c;

    .line 121
    invoke-virtual {v10}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 124
    move-result-object v10

    .line 125
    check-cast v10, Ljava/lang/Throwable;

    .line 127
    if-eqz v10, :cond_9

    .line 129
    iget-object v1, p0, Lio/reactivex/internal/operators/observable/o3$b;->e:Lio/reactivex/internal/util/c;

    .line 131
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 134
    invoke-static {v1}, Lio/reactivex/internal/util/k;->c(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 137
    move-result-object v1

    .line 138
    invoke-interface {v0, v1}, Lio/reactivex/i0;->onError(Ljava/lang/Throwable;)V

    .line 141
    return-void

    .line 142
    :cond_9
    if-eqz v8, :cond_a

    .line 144
    invoke-static {v1, v5, v9}, Landroidx/compose/animation/core/a2;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 147
    goto/16 :goto_0

    .line 149
    :cond_a
    move v8, v6

    .line 150
    :goto_2
    iget-boolean v10, p0, Lio/reactivex/internal/operators/observable/o3$b;->g:Z

    .line 152
    if-eqz v10, :cond_b

    .line 154
    goto/16 :goto_8

    .line 156
    :cond_b
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 159
    move-result-object v10

    .line 160
    if-eq v5, v10, :cond_c

    .line 162
    :goto_3
    move v8, v3

    .line 163
    goto :goto_7

    .line 164
    :cond_c
    if-nez v2, :cond_d

    .line 166
    iget-object v10, p0, Lio/reactivex/internal/operators/observable/o3$b;->e:Lio/reactivex/internal/util/c;

    .line 168
    invoke-virtual {v10}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 171
    move-result-object v10

    .line 172
    check-cast v10, Ljava/lang/Throwable;

    .line 174
    if-eqz v10, :cond_d

    .line 176
    iget-object v1, p0, Lio/reactivex/internal/operators/observable/o3$b;->e:Lio/reactivex/internal/util/c;

    .line 178
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 181
    invoke-static {v1}, Lio/reactivex/internal/util/k;->c(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 184
    move-result-object v1

    .line 185
    invoke-interface {v0, v1}, Lio/reactivex/i0;->onError(Ljava/lang/Throwable;)V

    .line 188
    return-void

    .line 189
    :cond_d
    iget-boolean v10, v5, Lio/reactivex/internal/operators/observable/o3$a;->e:Z

    .line 191
    :try_start_0
    invoke-interface {v7}, Lrb/o;->poll()Ljava/lang/Object;

    .line 194
    move-result-object v11
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 195
    goto :goto_5

    .line 196
    :catchall_0
    move-exception v8

    .line 197
    invoke-static {v8}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 200
    iget-object v11, p0, Lio/reactivex/internal/operators/observable/o3$b;->e:Lio/reactivex/internal/util/c;

    .line 202
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 205
    invoke-static {v11, v8}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 208
    invoke-static {v1, v5, v9}, Landroidx/compose/animation/core/a2;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 211
    if-nez v2, :cond_e

    .line 213
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/o3$b;->a()V

    .line 216
    iget-object v8, p0, Lio/reactivex/internal/operators/observable/o3$b;->h:Lio/reactivex/disposables/c;

    .line 218
    invoke-interface {v8}, Lio/reactivex/disposables/c;->dispose()V

    .line 221
    iput-boolean v3, p0, Lio/reactivex/internal/operators/observable/o3$b;->f:Z

    .line 223
    goto :goto_4

    .line 224
    :cond_e
    invoke-static {v5}, Lio/reactivex/internal/disposables/d;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 227
    :goto_4
    move v8, v3

    .line 228
    move-object v11, v9

    .line 229
    :goto_5
    if-nez v11, :cond_f

    .line 231
    move v12, v3

    .line 232
    goto :goto_6

    .line 233
    :cond_f
    move v12, v6

    .line 234
    :goto_6
    if-eqz v10, :cond_10

    .line 236
    if-eqz v12, :cond_10

    .line 238
    invoke-static {v1, v5, v9}, Landroidx/compose/animation/core/a2;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 241
    goto :goto_3

    .line 242
    :cond_10
    if-eqz v12, :cond_11

    .line 244
    :goto_7
    if-eqz v8, :cond_12

    .line 246
    goto/16 :goto_0

    .line 248
    :cond_11
    invoke-interface {v0, v11}, Lio/reactivex/i0;->onNext(Ljava/lang/Object;)V

    .line 251
    goto :goto_2

    .line 252
    :cond_12
    neg-int v4, v4

    .line 253
    invoke-virtual {p0, v4}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 256
    move-result v4

    .line 257
    if-nez v4, :cond_1

    .line 259
    :goto_8
    return-void
.end method

.method c(Lio/reactivex/internal/operators/observable/o3$a;Ljava/lang/Throwable;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/internal/operators/observable/o3$a<",
            "TT;TR;>;",
            "Ljava/lang/Throwable;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p1, Lio/reactivex/internal/operators/observable/o3$a;->b:J

    .line 3
    iget-wide v2, p0, Lio/reactivex/internal/operators/observable/o3$b;->j:J

    .line 5
    cmp-long v0, v0, v2

    .line 7
    if-nez v0, :cond_1

    .line 9
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/o3$b;->e:Lio/reactivex/internal/util/c;

    .line 11
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    invoke-static {v0, p2}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 20
    iget-boolean p2, p0, Lio/reactivex/internal/operators/observable/o3$b;->d:Z

    .line 22
    const/4 v0, 0x1

    .line 23
    if-nez p2, :cond_0

    .line 25
    iget-object p2, p0, Lio/reactivex/internal/operators/observable/o3$b;->h:Lio/reactivex/disposables/c;

    .line 27
    invoke-interface {p2}, Lio/reactivex/disposables/c;->dispose()V

    .line 30
    iput-boolean v0, p0, Lio/reactivex/internal/operators/observable/o3$b;->f:Z

    .line 32
    :cond_0
    iput-boolean v0, p1, Lio/reactivex/internal/operators/observable/o3$a;->e:Z

    .line 34
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/o3$b;->b()V

    .line 37
    return-void

    .line 38
    :cond_1
    invoke-static {p2}, Lio/reactivex/plugins/a;->Y(Ljava/lang/Throwable;)V

    .line 41
    return-void
.end method

.method public dispose()V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/internal/operators/observable/o3$b;->g:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lio/reactivex/internal/operators/observable/o3$b;->g:Z

    .line 8
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/o3$b;->h:Lio/reactivex/disposables/c;

    .line 10
    invoke-interface {v0}, Lio/reactivex/disposables/c;->dispose()V

    .line 13
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/o3$b;->a()V

    .line 16
    :cond_0
    return-void
.end method

.method public isDisposed()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/internal/operators/observable/o3$b;->g:Z

    .line 3
    return v0
.end method

.method public onComplete()V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/internal/operators/observable/o3$b;->f:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lio/reactivex/internal/operators/observable/o3$b;->f:Z

    .line 8
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/o3$b;->b()V

    .line 11
    :cond_0
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/internal/operators/observable/o3$b;->f:Z

    .line 3
    if-nez v0, :cond_1

    .line 5
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/o3$b;->e:Lio/reactivex/internal/util/c;

    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {v0, p1}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_1

    .line 16
    iget-boolean p1, p0, Lio/reactivex/internal/operators/observable/o3$b;->d:Z

    .line 18
    if-nez p1, :cond_0

    .line 20
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/o3$b;->a()V

    .line 23
    :cond_0
    const/4 p1, 0x1

    .line 24
    iput-boolean p1, p0, Lio/reactivex/internal/operators/observable/o3$b;->f:Z

    .line 26
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/o3$b;->b()V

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
    iget-wide v0, p0, Lio/reactivex/internal/operators/observable/o3$b;->j:J

    .line 3
    const-wide/16 v2, 0x1

    .line 5
    add-long/2addr v0, v2

    .line 6
    iput-wide v0, p0, Lio/reactivex/internal/operators/observable/o3$b;->j:J

    .line 8
    iget-object v2, p0, Lio/reactivex/internal/operators/observable/o3$b;->i:Ljava/util/concurrent/atomic/AtomicReference;

    .line 10
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 13
    move-result-object v2

    .line 14
    check-cast v2, Lio/reactivex/internal/operators/observable/o3$a;

    .line 16
    if-eqz v2, :cond_0

    .line 18
    invoke-static {v2}, Lio/reactivex/internal/disposables/d;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 21
    :cond_0
    :try_start_0
    iget-object v2, p0, Lio/reactivex/internal/operators/observable/o3$b;->b:Lqb/o;

    .line 23
    invoke-interface {v2, p1}, Lqb/o;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    move-result-object p1

    .line 27
    const-string v2, "The ObservableSource returned is null"

    .line 29
    invoke-static {p1, v2}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 32
    check-cast p1, Lio/reactivex/g0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    new-instance v2, Lio/reactivex/internal/operators/observable/o3$a;

    .line 36
    iget v3, p0, Lio/reactivex/internal/operators/observable/o3$b;->c:I

    .line 38
    invoke-direct {v2, p0, v0, v1, v3}, Lio/reactivex/internal/operators/observable/o3$a;-><init>(Lio/reactivex/internal/operators/observable/o3$b;JI)V

    .line 41
    :cond_1
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/o3$b;->i:Ljava/util/concurrent/atomic/AtomicReference;

    .line 43
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Lio/reactivex/internal/operators/observable/o3$a;

    .line 49
    sget-object v1, Lio/reactivex/internal/operators/observable/o3$b;->l:Lio/reactivex/internal/operators/observable/o3$a;

    .line 51
    if-ne v0, v1, :cond_2

    .line 53
    return-void

    .line 54
    :cond_2
    iget-object v1, p0, Lio/reactivex/internal/operators/observable/o3$b;->i:Ljava/util/concurrent/atomic/AtomicReference;

    .line 56
    invoke-static {v1, v0, v2}, Landroidx/compose/animation/core/a2;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 59
    move-result v0

    .line 60
    if-eqz v0, :cond_1

    .line 62
    invoke-interface {p1, v2}, Lio/reactivex/g0;->b(Lio/reactivex/i0;)V

    .line 65
    return-void

    .line 66
    :catchall_0
    move-exception p1

    .line 67
    invoke-static {p1}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 70
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/o3$b;->h:Lio/reactivex/disposables/c;

    .line 72
    invoke-interface {v0}, Lio/reactivex/disposables/c;->dispose()V

    .line 75
    invoke-virtual {p0, p1}, Lio/reactivex/internal/operators/observable/o3$b;->onError(Ljava/lang/Throwable;)V

    .line 78
    return-void
.end method

.method public onSubscribe(Lio/reactivex/disposables/c;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/o3$b;->h:Lio/reactivex/disposables/c;

    .line 3
    invoke-static {v0, p1}, Lio/reactivex/internal/disposables/d;->h(Lio/reactivex/disposables/c;Lio/reactivex/disposables/c;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iput-object p1, p0, Lio/reactivex/internal/operators/observable/o3$b;->h:Lio/reactivex/disposables/c;

    .line 11
    iget-object p1, p0, Lio/reactivex/internal/operators/observable/o3$b;->a:Lio/reactivex/i0;

    .line 13
    invoke-interface {p1, p0}, Lio/reactivex/i0;->onSubscribe(Lio/reactivex/disposables/c;)V

    .line 16
    :cond_0
    return-void
.end method

.class final Lio/reactivex/internal/operators/flowable/q3$a;
.super Ljava/util/concurrent/atomic/AtomicInteger;
.source "FlowableSequenceEqualSingle.java"

# interfaces
.implements Lio/reactivex/disposables/c;
.implements Lio/reactivex/internal/operators/flowable/p3$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/reactivex/internal/operators/flowable/q3;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/util/concurrent/atomic/AtomicInteger;",
        "Lio/reactivex/disposables/c;",
        "Lio/reactivex/internal/operators/flowable/p3$b;"
    }
.end annotation


# static fields
.field private static final h:J = -0x55bcb3aaa8a061f8L


# instance fields
.field final a:Lio/reactivex/n0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/n0<",
            "-",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field final b:Lqb/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/d<",
            "-TT;-TT;>;"
        }
    .end annotation
.end field

.field final c:Lio/reactivex/internal/operators/flowable/p3$c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/internal/operators/flowable/p3$c<",
            "TT;>;"
        }
    .end annotation
.end field

.field final d:Lio/reactivex/internal/operators/flowable/p3$c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/internal/operators/flowable/p3$c<",
            "TT;>;"
        }
    .end annotation
.end field

.field final e:Lio/reactivex/internal/util/c;

.field f:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field g:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lio/reactivex/n0;ILqb/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/n0<",
            "-",
            "Ljava/lang/Boolean;",
            ">;I",
            "Lqb/d<",
            "-TT;-TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 4
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/q3$a;->a:Lio/reactivex/n0;

    .line 6
    iput-object p3, p0, Lio/reactivex/internal/operators/flowable/q3$a;->b:Lqb/d;

    .line 8
    new-instance p1, Lio/reactivex/internal/operators/flowable/p3$c;

    .line 10
    invoke-direct {p1, p0, p2}, Lio/reactivex/internal/operators/flowable/p3$c;-><init>(Lio/reactivex/internal/operators/flowable/p3$b;I)V

    .line 13
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/q3$a;->c:Lio/reactivex/internal/operators/flowable/p3$c;

    .line 15
    new-instance p1, Lio/reactivex/internal/operators/flowable/p3$c;

    .line 17
    invoke-direct {p1, p0, p2}, Lio/reactivex/internal/operators/flowable/p3$c;-><init>(Lio/reactivex/internal/operators/flowable/p3$b;I)V

    .line 20
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/q3$a;->d:Lio/reactivex/internal/operators/flowable/p3$c;

    .line 22
    new-instance p1, Lio/reactivex/internal/util/c;

    .line 24
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 27
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/q3$a;->e:Lio/reactivex/internal/util/c;

    .line 29
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Throwable;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/q3$a;->e:Lio/reactivex/internal/util/c;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {v0, p1}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 12
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/q3$a;->b()V

    .line 15
    return-void

    .line 16
    :cond_0
    invoke-static {p1}, Lio/reactivex/plugins/a;->Y(Ljava/lang/Throwable;)V

    .line 19
    return-void
.end method

.method public b()V
    .locals 10

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    goto/16 :goto_5

    .line 9
    :cond_0
    const/4 v0, 0x1

    .line 10
    move v1, v0

    .line 11
    :cond_1
    iget-object v2, p0, Lio/reactivex/internal/operators/flowable/q3$a;->c:Lio/reactivex/internal/operators/flowable/p3$c;

    .line 13
    iget-object v2, v2, Lio/reactivex/internal/operators/flowable/p3$c;->e:Lrb/o;

    .line 15
    iget-object v3, p0, Lio/reactivex/internal/operators/flowable/q3$a;->d:Lio/reactivex/internal/operators/flowable/p3$c;

    .line 17
    iget-object v3, v3, Lio/reactivex/internal/operators/flowable/p3$c;->e:Lrb/o;

    .line 19
    if-eqz v2, :cond_c

    .line 21
    if-eqz v3, :cond_c

    .line 23
    :goto_0
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/q3$a;->isDisposed()Z

    .line 26
    move-result v4

    .line 27
    if-eqz v4, :cond_2

    .line 29
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/q3$a;->c:Lio/reactivex/internal/operators/flowable/p3$c;

    .line 31
    invoke-virtual {v0}, Lio/reactivex/internal/operators/flowable/p3$c;->b()V

    .line 34
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/q3$a;->d:Lio/reactivex/internal/operators/flowable/p3$c;

    .line 36
    invoke-virtual {v0}, Lio/reactivex/internal/operators/flowable/p3$c;->b()V

    .line 39
    return-void

    .line 40
    :cond_2
    iget-object v4, p0, Lio/reactivex/internal/operators/flowable/q3$a;->e:Lio/reactivex/internal/util/c;

    .line 42
    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 45
    move-result-object v4

    .line 46
    check-cast v4, Ljava/lang/Throwable;

    .line 48
    if-eqz v4, :cond_3

    .line 50
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/q3$a;->c()V

    .line 53
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/q3$a;->a:Lio/reactivex/n0;

    .line 55
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/q3$a;->e:Lio/reactivex/internal/util/c;

    .line 57
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    invoke-static {v1}, Lio/reactivex/internal/util/k;->c(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 63
    move-result-object v1

    .line 64
    invoke-interface {v0, v1}, Lio/reactivex/n0;->onError(Ljava/lang/Throwable;)V

    .line 67
    return-void

    .line 68
    :cond_3
    iget-object v4, p0, Lio/reactivex/internal/operators/flowable/q3$a;->c:Lio/reactivex/internal/operators/flowable/p3$c;

    .line 70
    iget-boolean v4, v4, Lio/reactivex/internal/operators/flowable/p3$c;->f:Z

    .line 72
    iget-object v5, p0, Lio/reactivex/internal/operators/flowable/q3$a;->f:Ljava/lang/Object;

    .line 74
    if-nez v5, :cond_4

    .line 76
    :try_start_0
    invoke-interface {v2}, Lrb/o;->poll()Ljava/lang/Object;

    .line 79
    move-result-object v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 80
    iput-object v5, p0, Lio/reactivex/internal/operators/flowable/q3$a;->f:Ljava/lang/Object;

    .line 82
    goto :goto_1

    .line 83
    :catchall_0
    move-exception v0

    .line 84
    invoke-static {v0}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 87
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/q3$a;->c()V

    .line 90
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/q3$a;->e:Lio/reactivex/internal/util/c;

    .line 92
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 95
    invoke-static {v1, v0}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 98
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/q3$a;->a:Lio/reactivex/n0;

    .line 100
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/q3$a;->e:Lio/reactivex/internal/util/c;

    .line 102
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 105
    invoke-static {v1}, Lio/reactivex/internal/util/k;->c(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 108
    move-result-object v1

    .line 109
    invoke-interface {v0, v1}, Lio/reactivex/n0;->onError(Ljava/lang/Throwable;)V

    .line 112
    return-void

    .line 113
    :cond_4
    :goto_1
    const/4 v6, 0x0

    .line 114
    if-nez v5, :cond_5

    .line 116
    move v7, v0

    .line 117
    goto :goto_2

    .line 118
    :cond_5
    move v7, v6

    .line 119
    :goto_2
    iget-object v8, p0, Lio/reactivex/internal/operators/flowable/q3$a;->d:Lio/reactivex/internal/operators/flowable/p3$c;

    .line 121
    iget-boolean v8, v8, Lio/reactivex/internal/operators/flowable/p3$c;->f:Z

    .line 123
    iget-object v9, p0, Lio/reactivex/internal/operators/flowable/q3$a;->g:Ljava/lang/Object;

    .line 125
    if-nez v9, :cond_6

    .line 127
    :try_start_1
    invoke-interface {v3}, Lrb/o;->poll()Ljava/lang/Object;

    .line 130
    move-result-object v9
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 131
    iput-object v9, p0, Lio/reactivex/internal/operators/flowable/q3$a;->g:Ljava/lang/Object;

    .line 133
    goto :goto_3

    .line 134
    :catchall_1
    move-exception v0

    .line 135
    invoke-static {v0}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 138
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/q3$a;->c()V

    .line 141
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/q3$a;->e:Lio/reactivex/internal/util/c;

    .line 143
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 146
    invoke-static {v1, v0}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 149
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/q3$a;->a:Lio/reactivex/n0;

    .line 151
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/q3$a;->e:Lio/reactivex/internal/util/c;

    .line 153
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 156
    invoke-static {v1}, Lio/reactivex/internal/util/k;->c(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 159
    move-result-object v1

    .line 160
    invoke-interface {v0, v1}, Lio/reactivex/n0;->onError(Ljava/lang/Throwable;)V

    .line 163
    return-void

    .line 164
    :cond_6
    :goto_3
    if-nez v9, :cond_7

    .line 166
    move v6, v0

    .line 167
    :cond_7
    if-eqz v4, :cond_8

    .line 169
    if-eqz v8, :cond_8

    .line 171
    if-eqz v7, :cond_8

    .line 173
    if-eqz v6, :cond_8

    .line 175
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/q3$a;->a:Lio/reactivex/n0;

    .line 177
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 179
    invoke-interface {v0, v1}, Lio/reactivex/n0;->onSuccess(Ljava/lang/Object;)V

    .line 182
    return-void

    .line 183
    :cond_8
    if-eqz v4, :cond_9

    .line 185
    if-eqz v8, :cond_9

    .line 187
    if-eq v7, v6, :cond_9

    .line 189
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/q3$a;->c()V

    .line 192
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/q3$a;->a:Lio/reactivex/n0;

    .line 194
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 196
    invoke-interface {v0, v1}, Lio/reactivex/n0;->onSuccess(Ljava/lang/Object;)V

    .line 199
    return-void

    .line 200
    :cond_9
    if-nez v7, :cond_e

    .line 202
    if-eqz v6, :cond_a

    .line 204
    goto :goto_4

    .line 205
    :cond_a
    :try_start_2
    iget-object v4, p0, Lio/reactivex/internal/operators/flowable/q3$a;->b:Lqb/d;

    .line 207
    invoke-interface {v4, v5, v9}, Lqb/d;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 210
    move-result v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 211
    if-nez v4, :cond_b

    .line 213
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/q3$a;->c()V

    .line 216
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/q3$a;->a:Lio/reactivex/n0;

    .line 218
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 220
    invoke-interface {v0, v1}, Lio/reactivex/n0;->onSuccess(Ljava/lang/Object;)V

    .line 223
    return-void

    .line 224
    :cond_b
    const/4 v4, 0x0

    .line 225
    iput-object v4, p0, Lio/reactivex/internal/operators/flowable/q3$a;->f:Ljava/lang/Object;

    .line 227
    iput-object v4, p0, Lio/reactivex/internal/operators/flowable/q3$a;->g:Ljava/lang/Object;

    .line 229
    iget-object v4, p0, Lio/reactivex/internal/operators/flowable/q3$a;->c:Lio/reactivex/internal/operators/flowable/p3$c;

    .line 231
    invoke-virtual {v4}, Lio/reactivex/internal/operators/flowable/p3$c;->c()V

    .line 234
    iget-object v4, p0, Lio/reactivex/internal/operators/flowable/q3$a;->d:Lio/reactivex/internal/operators/flowable/p3$c;

    .line 236
    invoke-virtual {v4}, Lio/reactivex/internal/operators/flowable/p3$c;->c()V

    .line 239
    goto/16 :goto_0

    .line 241
    :catchall_2
    move-exception v0

    .line 242
    invoke-static {v0}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 245
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/q3$a;->c()V

    .line 248
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/q3$a;->e:Lio/reactivex/internal/util/c;

    .line 250
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 253
    invoke-static {v1, v0}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 256
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/q3$a;->a:Lio/reactivex/n0;

    .line 258
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/q3$a;->e:Lio/reactivex/internal/util/c;

    .line 260
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 263
    invoke-static {v1}, Lio/reactivex/internal/util/k;->c(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 266
    move-result-object v1

    .line 267
    invoke-interface {v0, v1}, Lio/reactivex/n0;->onError(Ljava/lang/Throwable;)V

    .line 270
    return-void

    .line 271
    :cond_c
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/q3$a;->isDisposed()Z

    .line 274
    move-result v2

    .line 275
    if-eqz v2, :cond_d

    .line 277
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/q3$a;->c:Lio/reactivex/internal/operators/flowable/p3$c;

    .line 279
    invoke-virtual {v0}, Lio/reactivex/internal/operators/flowable/p3$c;->b()V

    .line 282
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/q3$a;->d:Lio/reactivex/internal/operators/flowable/p3$c;

    .line 284
    invoke-virtual {v0}, Lio/reactivex/internal/operators/flowable/p3$c;->b()V

    .line 287
    return-void

    .line 288
    :cond_d
    iget-object v2, p0, Lio/reactivex/internal/operators/flowable/q3$a;->e:Lio/reactivex/internal/util/c;

    .line 290
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 293
    move-result-object v2

    .line 294
    check-cast v2, Ljava/lang/Throwable;

    .line 296
    if-eqz v2, :cond_e

    .line 298
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/q3$a;->c()V

    .line 301
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/q3$a;->a:Lio/reactivex/n0;

    .line 303
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/q3$a;->e:Lio/reactivex/internal/util/c;

    .line 305
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 308
    invoke-static {v1}, Lio/reactivex/internal/util/k;->c(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 311
    move-result-object v1

    .line 312
    invoke-interface {v0, v1}, Lio/reactivex/n0;->onError(Ljava/lang/Throwable;)V

    .line 315
    return-void

    .line 316
    :cond_e
    :goto_4
    neg-int v1, v1

    .line 317
    invoke-virtual {p0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 320
    move-result v1

    .line 321
    if-nez v1, :cond_1

    .line 323
    :goto_5
    return-void
.end method

.method c()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/q3$a;->c:Lio/reactivex/internal/operators/flowable/p3$c;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {v0}, Lio/reactivex/internal/subscriptions/j;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 9
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/q3$a;->c:Lio/reactivex/internal/operators/flowable/p3$c;

    .line 11
    invoke-virtual {v0}, Lio/reactivex/internal/operators/flowable/p3$c;->b()V

    .line 14
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/q3$a;->d:Lio/reactivex/internal/operators/flowable/p3$c;

    .line 16
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    invoke-static {v0}, Lio/reactivex/internal/subscriptions/j;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 22
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/q3$a;->d:Lio/reactivex/internal/operators/flowable/p3$c;

    .line 24
    invoke-virtual {v0}, Lio/reactivex/internal/operators/flowable/p3$c;->b()V

    .line 27
    return-void
.end method

.method d(Lorg/reactivestreams/u;Lorg/reactivestreams/u;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/u<",
            "+TT;>;",
            "Lorg/reactivestreams/u<",
            "+TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/q3$a;->c:Lio/reactivex/internal/operators/flowable/p3$c;

    .line 3
    invoke-interface {p1, v0}, Lorg/reactivestreams/u;->subscribe(Lorg/reactivestreams/v;)V

    .line 6
    iget-object p1, p0, Lio/reactivex/internal/operators/flowable/q3$a;->d:Lio/reactivex/internal/operators/flowable/p3$c;

    .line 8
    invoke-interface {p2, p1}, Lorg/reactivestreams/u;->subscribe(Lorg/reactivestreams/v;)V

    .line 11
    return-void
.end method

.method public dispose()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/q3$a;->c:Lio/reactivex/internal/operators/flowable/p3$c;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {v0}, Lio/reactivex/internal/subscriptions/j;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 9
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/q3$a;->d:Lio/reactivex/internal/operators/flowable/p3$c;

    .line 11
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    invoke-static {v0}, Lio/reactivex/internal/subscriptions/j;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 17
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_0

    .line 23
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/q3$a;->c:Lio/reactivex/internal/operators/flowable/p3$c;

    .line 25
    invoke-virtual {v0}, Lio/reactivex/internal/operators/flowable/p3$c;->b()V

    .line 28
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/q3$a;->d:Lio/reactivex/internal/operators/flowable/p3$c;

    .line 30
    invoke-virtual {v0}, Lio/reactivex/internal/operators/flowable/p3$c;->b()V

    .line 33
    :cond_0
    return-void
.end method

.method public isDisposed()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/q3$a;->c:Lio/reactivex/internal/operators/flowable/p3$c;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lio/reactivex/internal/subscriptions/j;->CANCELLED:Lio/reactivex/internal/subscriptions/j;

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

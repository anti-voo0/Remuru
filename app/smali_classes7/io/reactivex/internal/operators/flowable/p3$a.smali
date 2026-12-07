.class final Lio/reactivex/internal/operators/flowable/p3$a;
.super Lio/reactivex/internal/subscriptions/f;
.source "FlowableSequenceEqual.java"

# interfaces
.implements Lio/reactivex/internal/operators/flowable/p3$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/reactivex/internal/operators/flowable/p3;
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
        "Lio/reactivex/internal/subscriptions/f<",
        "Ljava/lang/Boolean;",
        ">;",
        "Lio/reactivex/internal/operators/flowable/p3$b;"
    }
.end annotation


# static fields
.field private static final t:J = -0x55bcb3aaa8a061f8L


# instance fields
.field final m:Lqb/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/d<",
            "-TT;-TT;>;"
        }
    .end annotation
.end field

.field final n:Lio/reactivex/internal/operators/flowable/p3$c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/internal/operators/flowable/p3$c<",
            "TT;>;"
        }
    .end annotation
.end field

.field final o:Lio/reactivex/internal/operators/flowable/p3$c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/internal/operators/flowable/p3$c<",
            "TT;>;"
        }
    .end annotation
.end field

.field final p:Lio/reactivex/internal/util/c;

.field final q:Ljava/util/concurrent/atomic/AtomicInteger;

.field r:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field s:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lorg/reactivestreams/v;ILqb/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/v<",
            "-",
            "Ljava/lang/Boolean;",
            ">;I",
            "Lqb/d<",
            "-TT;-TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lio/reactivex/internal/subscriptions/f;-><init>(Lorg/reactivestreams/v;)V

    .line 4
    iput-object p3, p0, Lio/reactivex/internal/operators/flowable/p3$a;->m:Lqb/d;

    .line 6
    new-instance p1, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 8
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 11
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/p3$a;->q:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 13
    new-instance p1, Lio/reactivex/internal/operators/flowable/p3$c;

    .line 15
    invoke-direct {p1, p0, p2}, Lio/reactivex/internal/operators/flowable/p3$c;-><init>(Lio/reactivex/internal/operators/flowable/p3$b;I)V

    .line 18
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/p3$a;->n:Lio/reactivex/internal/operators/flowable/p3$c;

    .line 20
    new-instance p1, Lio/reactivex/internal/operators/flowable/p3$c;

    .line 22
    invoke-direct {p1, p0, p2}, Lio/reactivex/internal/operators/flowable/p3$c;-><init>(Lio/reactivex/internal/operators/flowable/p3$b;I)V

    .line 25
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/p3$a;->o:Lio/reactivex/internal/operators/flowable/p3$c;

    .line 27
    new-instance p1, Lio/reactivex/internal/util/c;

    .line 29
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 32
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/p3$a;->p:Lio/reactivex/internal/util/c;

    .line 34
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Throwable;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/p3$a;->p:Lio/reactivex/internal/util/c;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {v0, p1}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 12
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/p3$a;->b()V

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
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/p3$a;->q:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    goto/16 :goto_5

    .line 11
    :cond_0
    const/4 v0, 0x1

    .line 12
    move v1, v0

    .line 13
    :cond_1
    iget-object v2, p0, Lio/reactivex/internal/operators/flowable/p3$a;->n:Lio/reactivex/internal/operators/flowable/p3$c;

    .line 15
    iget-object v2, v2, Lio/reactivex/internal/operators/flowable/p3$c;->e:Lrb/o;

    .line 17
    iget-object v3, p0, Lio/reactivex/internal/operators/flowable/p3$a;->o:Lio/reactivex/internal/operators/flowable/p3$c;

    .line 19
    iget-object v3, v3, Lio/reactivex/internal/operators/flowable/p3$c;->e:Lrb/o;

    .line 21
    if-eqz v2, :cond_c

    .line 23
    if-eqz v3, :cond_c

    .line 25
    :goto_0
    invoke-virtual {p0}, Lio/reactivex/internal/subscriptions/f;->g()Z

    .line 28
    move-result v4

    .line 29
    if-eqz v4, :cond_2

    .line 31
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/p3$a;->n:Lio/reactivex/internal/operators/flowable/p3$c;

    .line 33
    invoke-virtual {v0}, Lio/reactivex/internal/operators/flowable/p3$c;->b()V

    .line 36
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/p3$a;->o:Lio/reactivex/internal/operators/flowable/p3$c;

    .line 38
    invoke-virtual {v0}, Lio/reactivex/internal/operators/flowable/p3$c;->b()V

    .line 41
    return-void

    .line 42
    :cond_2
    iget-object v4, p0, Lio/reactivex/internal/operators/flowable/p3$a;->p:Lio/reactivex/internal/util/c;

    .line 44
    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 47
    move-result-object v4

    .line 48
    check-cast v4, Ljava/lang/Throwable;

    .line 50
    if-eqz v4, :cond_3

    .line 52
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/p3$a;->k()V

    .line 55
    iget-object v0, p0, Lio/reactivex/internal/subscriptions/f;->b:Lorg/reactivestreams/v;

    .line 57
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/p3$a;->p:Lio/reactivex/internal/util/c;

    .line 59
    invoke-static {v1, v1, v0}, Lio/reactivex/internal/operators/flowable/n;->a(Lio/reactivex/internal/util/c;Lio/reactivex/internal/util/c;Lorg/reactivestreams/v;)V

    .line 62
    return-void

    .line 63
    :cond_3
    iget-object v4, p0, Lio/reactivex/internal/operators/flowable/p3$a;->n:Lio/reactivex/internal/operators/flowable/p3$c;

    .line 65
    iget-boolean v4, v4, Lio/reactivex/internal/operators/flowable/p3$c;->f:Z

    .line 67
    iget-object v5, p0, Lio/reactivex/internal/operators/flowable/p3$a;->r:Ljava/lang/Object;

    .line 69
    if-nez v5, :cond_4

    .line 71
    :try_start_0
    invoke-interface {v2}, Lrb/o;->poll()Ljava/lang/Object;

    .line 74
    move-result-object v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 75
    iput-object v5, p0, Lio/reactivex/internal/operators/flowable/p3$a;->r:Ljava/lang/Object;

    .line 77
    goto :goto_1

    .line 78
    :catchall_0
    move-exception v0

    .line 79
    invoke-static {v0}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 82
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/p3$a;->k()V

    .line 85
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/p3$a;->p:Lio/reactivex/internal/util/c;

    .line 87
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 90
    invoke-static {v1, v0}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 93
    iget-object v0, p0, Lio/reactivex/internal/subscriptions/f;->b:Lorg/reactivestreams/v;

    .line 95
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/p3$a;->p:Lio/reactivex/internal/util/c;

    .line 97
    invoke-static {v1, v1, v0}, Lio/reactivex/internal/operators/flowable/n;->a(Lio/reactivex/internal/util/c;Lio/reactivex/internal/util/c;Lorg/reactivestreams/v;)V

    .line 100
    return-void

    .line 101
    :cond_4
    :goto_1
    const/4 v6, 0x0

    .line 102
    if-nez v5, :cond_5

    .line 104
    move v7, v0

    .line 105
    goto :goto_2

    .line 106
    :cond_5
    move v7, v6

    .line 107
    :goto_2
    iget-object v8, p0, Lio/reactivex/internal/operators/flowable/p3$a;->o:Lio/reactivex/internal/operators/flowable/p3$c;

    .line 109
    iget-boolean v8, v8, Lio/reactivex/internal/operators/flowable/p3$c;->f:Z

    .line 111
    iget-object v9, p0, Lio/reactivex/internal/operators/flowable/p3$a;->s:Ljava/lang/Object;

    .line 113
    if-nez v9, :cond_6

    .line 115
    :try_start_1
    invoke-interface {v3}, Lrb/o;->poll()Ljava/lang/Object;

    .line 118
    move-result-object v9
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 119
    iput-object v9, p0, Lio/reactivex/internal/operators/flowable/p3$a;->s:Ljava/lang/Object;

    .line 121
    goto :goto_3

    .line 122
    :catchall_1
    move-exception v0

    .line 123
    invoke-static {v0}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 126
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/p3$a;->k()V

    .line 129
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/p3$a;->p:Lio/reactivex/internal/util/c;

    .line 131
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 134
    invoke-static {v1, v0}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 137
    iget-object v0, p0, Lio/reactivex/internal/subscriptions/f;->b:Lorg/reactivestreams/v;

    .line 139
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/p3$a;->p:Lio/reactivex/internal/util/c;

    .line 141
    invoke-static {v1, v1, v0}, Lio/reactivex/internal/operators/flowable/n;->a(Lio/reactivex/internal/util/c;Lio/reactivex/internal/util/c;Lorg/reactivestreams/v;)V

    .line 144
    return-void

    .line 145
    :cond_6
    :goto_3
    if-nez v9, :cond_7

    .line 147
    move v6, v0

    .line 148
    :cond_7
    if-eqz v4, :cond_8

    .line 150
    if-eqz v8, :cond_8

    .line 152
    if-eqz v7, :cond_8

    .line 154
    if-eqz v6, :cond_8

    .line 156
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 158
    invoke-virtual {p0, v0}, Lio/reactivex/internal/subscriptions/f;->d(Ljava/lang/Object;)V

    .line 161
    return-void

    .line 162
    :cond_8
    if-eqz v4, :cond_9

    .line 164
    if-eqz v8, :cond_9

    .line 166
    if-eq v7, v6, :cond_9

    .line 168
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/p3$a;->k()V

    .line 171
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 173
    invoke-virtual {p0, v0}, Lio/reactivex/internal/subscriptions/f;->d(Ljava/lang/Object;)V

    .line 176
    return-void

    .line 177
    :cond_9
    if-nez v7, :cond_e

    .line 179
    if-eqz v6, :cond_a

    .line 181
    goto :goto_4

    .line 182
    :cond_a
    :try_start_2
    iget-object v4, p0, Lio/reactivex/internal/operators/flowable/p3$a;->m:Lqb/d;

    .line 184
    invoke-interface {v4, v5, v9}, Lqb/d;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 187
    move-result v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 188
    if-nez v4, :cond_b

    .line 190
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/p3$a;->k()V

    .line 193
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 195
    invoke-virtual {p0, v0}, Lio/reactivex/internal/subscriptions/f;->d(Ljava/lang/Object;)V

    .line 198
    return-void

    .line 199
    :cond_b
    const/4 v4, 0x0

    .line 200
    iput-object v4, p0, Lio/reactivex/internal/operators/flowable/p3$a;->r:Ljava/lang/Object;

    .line 202
    iput-object v4, p0, Lio/reactivex/internal/operators/flowable/p3$a;->s:Ljava/lang/Object;

    .line 204
    iget-object v4, p0, Lio/reactivex/internal/operators/flowable/p3$a;->n:Lio/reactivex/internal/operators/flowable/p3$c;

    .line 206
    invoke-virtual {v4}, Lio/reactivex/internal/operators/flowable/p3$c;->c()V

    .line 209
    iget-object v4, p0, Lio/reactivex/internal/operators/flowable/p3$a;->o:Lio/reactivex/internal/operators/flowable/p3$c;

    .line 211
    invoke-virtual {v4}, Lio/reactivex/internal/operators/flowable/p3$c;->c()V

    .line 214
    goto/16 :goto_0

    .line 216
    :catchall_2
    move-exception v0

    .line 217
    invoke-static {v0}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 220
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/p3$a;->k()V

    .line 223
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/p3$a;->p:Lio/reactivex/internal/util/c;

    .line 225
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 228
    invoke-static {v1, v0}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 231
    iget-object v0, p0, Lio/reactivex/internal/subscriptions/f;->b:Lorg/reactivestreams/v;

    .line 233
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/p3$a;->p:Lio/reactivex/internal/util/c;

    .line 235
    invoke-static {v1, v1, v0}, Lio/reactivex/internal/operators/flowable/n;->a(Lio/reactivex/internal/util/c;Lio/reactivex/internal/util/c;Lorg/reactivestreams/v;)V

    .line 238
    return-void

    .line 239
    :cond_c
    invoke-virtual {p0}, Lio/reactivex/internal/subscriptions/f;->g()Z

    .line 242
    move-result v2

    .line 243
    if-eqz v2, :cond_d

    .line 245
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/p3$a;->n:Lio/reactivex/internal/operators/flowable/p3$c;

    .line 247
    invoke-virtual {v0}, Lio/reactivex/internal/operators/flowable/p3$c;->b()V

    .line 250
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/p3$a;->o:Lio/reactivex/internal/operators/flowable/p3$c;

    .line 252
    invoke-virtual {v0}, Lio/reactivex/internal/operators/flowable/p3$c;->b()V

    .line 255
    return-void

    .line 256
    :cond_d
    iget-object v2, p0, Lio/reactivex/internal/operators/flowable/p3$a;->p:Lio/reactivex/internal/util/c;

    .line 258
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 261
    move-result-object v2

    .line 262
    check-cast v2, Ljava/lang/Throwable;

    .line 264
    if-eqz v2, :cond_e

    .line 266
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/p3$a;->k()V

    .line 269
    iget-object v0, p0, Lio/reactivex/internal/subscriptions/f;->b:Lorg/reactivestreams/v;

    .line 271
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/p3$a;->p:Lio/reactivex/internal/util/c;

    .line 273
    invoke-static {v1, v1, v0}, Lio/reactivex/internal/operators/flowable/n;->a(Lio/reactivex/internal/util/c;Lio/reactivex/internal/util/c;Lorg/reactivestreams/v;)V

    .line 276
    return-void

    .line 277
    :cond_e
    :goto_4
    iget-object v2, p0, Lio/reactivex/internal/operators/flowable/p3$a;->q:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 279
    neg-int v1, v1

    .line 280
    invoke-virtual {v2, v1}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 283
    move-result v1

    .line 284
    if-nez v1, :cond_1

    .line 286
    :goto_5
    return-void
.end method

.method public cancel()V
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Lio/reactivex/internal/subscriptions/f;->cancel()V

    .line 4
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/p3$a;->n:Lio/reactivex/internal/operators/flowable/p3$c;

    .line 6
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    invoke-static {v0}, Lio/reactivex/internal/subscriptions/j;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 12
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/p3$a;->o:Lio/reactivex/internal/operators/flowable/p3$c;

    .line 14
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    invoke-static {v0}, Lio/reactivex/internal/subscriptions/j;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 20
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/p3$a;->q:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 22
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_0

    .line 28
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/p3$a;->n:Lio/reactivex/internal/operators/flowable/p3$c;

    .line 30
    invoke-virtual {v0}, Lio/reactivex/internal/operators/flowable/p3$c;->b()V

    .line 33
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/p3$a;->o:Lio/reactivex/internal/operators/flowable/p3$c;

    .line 35
    invoke-virtual {v0}, Lio/reactivex/internal/operators/flowable/p3$c;->b()V

    .line 38
    :cond_0
    return-void
.end method

.method k()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/p3$a;->n:Lio/reactivex/internal/operators/flowable/p3$c;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {v0}, Lio/reactivex/internal/subscriptions/j;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 9
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/p3$a;->n:Lio/reactivex/internal/operators/flowable/p3$c;

    .line 11
    invoke-virtual {v0}, Lio/reactivex/internal/operators/flowable/p3$c;->b()V

    .line 14
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/p3$a;->o:Lio/reactivex/internal/operators/flowable/p3$c;

    .line 16
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    invoke-static {v0}, Lio/reactivex/internal/subscriptions/j;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 22
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/p3$a;->o:Lio/reactivex/internal/operators/flowable/p3$c;

    .line 24
    invoke-virtual {v0}, Lio/reactivex/internal/operators/flowable/p3$c;->b()V

    .line 27
    return-void
.end method

.method l(Lorg/reactivestreams/u;Lorg/reactivestreams/u;)V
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
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/p3$a;->n:Lio/reactivex/internal/operators/flowable/p3$c;

    .line 3
    invoke-interface {p1, v0}, Lorg/reactivestreams/u;->subscribe(Lorg/reactivestreams/v;)V

    .line 6
    iget-object p1, p0, Lio/reactivex/internal/operators/flowable/p3$a;->o:Lio/reactivex/internal/operators/flowable/p3$c;

    .line 8
    invoke-interface {p2, p1}, Lorg/reactivestreams/u;->subscribe(Lorg/reactivestreams/v;)V

    .line 11
    return-void
.end method

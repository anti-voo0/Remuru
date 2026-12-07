.class final Lio/reactivex/internal/operators/observable/i4$c;
.super Lio/reactivex/internal/observers/v;
.source "ObservableWindowBoundarySelector.java"

# interfaces
.implements Lio/reactivex/disposables/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/reactivex/internal/operators/observable/i4;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "B:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "Lio/reactivex/internal/observers/v<",
        "TT;",
        "Ljava/lang/Object;",
        "Lio/reactivex/b0<",
        "TT;>;>;",
        "Lio/reactivex/disposables/c;"
    }
.end annotation


# instance fields
.field final M:Lio/reactivex/g0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/g0<",
            "TB;>;"
        }
    .end annotation
.end field

.field final Q:Lqb/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/o<",
            "-TB;+",
            "Lio/reactivex/g0<",
            "TV;>;>;"
        }
    .end annotation
.end field

.field final Q1:Ljava/util/concurrent/atomic/AtomicLong;

.field final X:I

.field final Y:Lio/reactivex/disposables/b;

.field Z:Lio/reactivex/disposables/c;

.field final p0:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Lio/reactivex/disposables/c;",
            ">;"
        }
    .end annotation
.end field

.field final p1:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lio/reactivex/subjects/j<",
            "TT;>;>;"
        }
    .end annotation
.end field

.field final p2:Ljava/util/concurrent/atomic/AtomicBoolean;


# direct methods
.method constructor <init>(Lio/reactivex/i0;Lio/reactivex/g0;Lqb/o;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/i0<",
            "-",
            "Lio/reactivex/b0<",
            "TT;>;>;",
            "Lio/reactivex/g0<",
            "TB;>;",
            "Lqb/o<",
            "-TB;+",
            "Lio/reactivex/g0<",
            "TV;>;>;I)V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/queue/a;

    .line 3
    invoke-direct {v0}, Lio/reactivex/internal/queue/a;-><init>()V

    .line 6
    invoke-direct {p0, p1, v0}, Lio/reactivex/internal/observers/v;-><init>(Lio/reactivex/i0;Lrb/n;)V

    .line 9
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 11
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 14
    iput-object p1, p0, Lio/reactivex/internal/operators/observable/i4$c;->p0:Ljava/util/concurrent/atomic/AtomicReference;

    .line 16
    new-instance p1, Ljava/util/concurrent/atomic/AtomicLong;

    .line 18
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicLong;-><init>()V

    .line 21
    iput-object p1, p0, Lio/reactivex/internal/operators/observable/i4$c;->Q1:Ljava/util/concurrent/atomic/AtomicLong;

    .line 23
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 25
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>()V

    .line 28
    iput-object v0, p0, Lio/reactivex/internal/operators/observable/i4$c;->p2:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 30
    iput-object p2, p0, Lio/reactivex/internal/operators/observable/i4$c;->M:Lio/reactivex/g0;

    .line 32
    iput-object p3, p0, Lio/reactivex/internal/operators/observable/i4$c;->Q:Lqb/o;

    .line 34
    iput p4, p0, Lio/reactivex/internal/operators/observable/i4$c;->X:I

    .line 36
    new-instance p2, Lio/reactivex/disposables/b;

    .line 38
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 41
    iput-object p2, p0, Lio/reactivex/internal/operators/observable/i4$c;->Y:Lio/reactivex/disposables/b;

    .line 43
    new-instance p2, Ljava/util/ArrayList;

    .line 45
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 48
    iput-object p2, p0, Lio/reactivex/internal/operators/observable/i4$c;->p1:Ljava/util/List;

    .line 50
    const-wide/16 p2, 0x1

    .line 52
    invoke-virtual {p1, p2, p3}, Ljava/util/concurrent/atomic/AtomicLong;->lazySet(J)V

    .line 55
    return-void
.end method


# virtual methods
.method public d(Lio/reactivex/i0;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/i0<",
            "-",
            "Lio/reactivex/b0<",
            "TT;>;>;",
            "Ljava/lang/Object;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public dispose()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/i4$c;->p2:Ljava/util/concurrent/atomic/AtomicBoolean;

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
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/i4$c;->p0:Ljava/util/concurrent/atomic/AtomicReference;

    .line 13
    invoke-static {v0}, Lio/reactivex/internal/disposables/d;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 16
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/i4$c;->Q1:Ljava/util/concurrent/atomic/AtomicLong;

    .line 18
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->decrementAndGet()J

    .line 21
    move-result-wide v0

    .line 22
    const-wide/16 v2, 0x0

    .line 24
    cmp-long v0, v0, v2

    .line 26
    if-nez v0, :cond_0

    .line 28
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/i4$c;->Z:Lio/reactivex/disposables/c;

    .line 30
    invoke-interface {v0}, Lio/reactivex/disposables/c;->dispose()V

    .line 33
    :cond_0
    return-void
.end method

.method h(Lio/reactivex/internal/operators/observable/i4$a;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/internal/operators/observable/i4$a<",
            "TT;TV;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/i4$c;->Y:Lio/reactivex/disposables/b;

    .line 3
    invoke-virtual {v0, p1}, Lio/reactivex/disposables/b;->b(Lio/reactivex/disposables/c;)Z

    .line 6
    iget-object v0, p0, Lio/reactivex/internal/observers/v;->G:Lrb/n;

    .line 8
    new-instance v1, Lio/reactivex/internal/operators/observable/i4$d;

    .line 10
    iget-object p1, p1, Lio/reactivex/internal/operators/observable/i4$a;->c:Lio/reactivex/subjects/j;

    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-direct {v1, p1, v2}, Lio/reactivex/internal/operators/observable/i4$d;-><init>(Lio/reactivex/subjects/j;Ljava/lang/Object;)V

    .line 16
    invoke-interface {v0, v1}, Lrb/o;->offer(Ljava/lang/Object;)Z

    .line 19
    invoke-virtual {p0}, Lio/reactivex/internal/observers/v;->b()Z

    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_0

    .line 25
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/i4$c;->j()V

    .line 28
    :cond_0
    return-void
.end method

.method i()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/i4$c;->Y:Lio/reactivex/disposables/b;

    .line 3
    invoke-virtual {v0}, Lio/reactivex/disposables/b;->dispose()V

    .line 6
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/i4$c;->p0:Ljava/util/concurrent/atomic/AtomicReference;

    .line 8
    invoke-static {v0}, Lio/reactivex/internal/disposables/d;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 11
    return-void
.end method

.method public isDisposed()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/i4$c;->p2:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method j()V
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/observers/v;->G:Lrb/n;

    .line 3
    check-cast v0, Lio/reactivex/internal/queue/a;

    .line 5
    iget-object v1, p0, Lio/reactivex/internal/observers/v;->F:Lio/reactivex/i0;

    .line 7
    iget-object v2, p0, Lio/reactivex/internal/operators/observable/i4$c;->p1:Ljava/util/List;

    .line 9
    const/4 v3, 0x1

    .line 10
    move v4, v3

    .line 11
    :cond_0
    :goto_0
    iget-boolean v5, p0, Lio/reactivex/internal/observers/v;->I:Z

    .line 13
    invoke-virtual {v0}, Lio/reactivex/internal/queue/a;->poll()Ljava/lang/Object;

    .line 16
    move-result-object v6

    .line 17
    if-nez v6, :cond_1

    .line 19
    move v7, v3

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    const/4 v7, 0x0

    .line 22
    :goto_1
    if-eqz v5, :cond_4

    .line 24
    if-eqz v7, :cond_4

    .line 26
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/i4$c;->i()V

    .line 29
    iget-object v0, p0, Lio/reactivex/internal/observers/v;->L:Ljava/lang/Throwable;

    .line 31
    if-eqz v0, :cond_2

    .line 33
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 36
    move-result-object v1

    .line 37
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 40
    move-result v3

    .line 41
    if-eqz v3, :cond_3

    .line 43
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 46
    move-result-object v3

    .line 47
    check-cast v3, Lio/reactivex/subjects/j;

    .line 49
    invoke-virtual {v3, v0}, Lio/reactivex/subjects/j;->onError(Ljava/lang/Throwable;)V

    .line 52
    goto :goto_2

    .line 53
    :cond_2
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 56
    move-result-object v0

    .line 57
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 60
    move-result v1

    .line 61
    if-eqz v1, :cond_3

    .line 63
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 66
    move-result-object v1

    .line 67
    check-cast v1, Lio/reactivex/subjects/j;

    .line 69
    invoke-virtual {v1}, Lio/reactivex/subjects/j;->onComplete()V

    .line 72
    goto :goto_3

    .line 73
    :cond_3
    invoke-interface {v2}, Ljava/util/List;->clear()V

    .line 76
    return-void

    .line 77
    :cond_4
    if-eqz v7, :cond_5

    .line 79
    neg-int v4, v4

    .line 80
    invoke-virtual {p0, v4}, Lio/reactivex/internal/observers/v;->a(I)I

    .line 83
    move-result v4

    .line 84
    if-nez v4, :cond_0

    .line 86
    return-void

    .line 87
    :cond_5
    instance-of v5, v6, Lio/reactivex/internal/operators/observable/i4$d;

    .line 89
    if-eqz v5, :cond_8

    .line 91
    check-cast v6, Lio/reactivex/internal/operators/observable/i4$d;

    .line 93
    iget-object v5, v6, Lio/reactivex/internal/operators/observable/i4$d;->a:Lio/reactivex/subjects/j;

    .line 95
    if-eqz v5, :cond_6

    .line 97
    invoke-interface {v2, v5}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 100
    move-result v5

    .line 101
    if-eqz v5, :cond_0

    .line 103
    iget-object v5, v6, Lio/reactivex/internal/operators/observable/i4$d;->a:Lio/reactivex/subjects/j;

    .line 105
    invoke-virtual {v5}, Lio/reactivex/subjects/j;->onComplete()V

    .line 108
    iget-object v5, p0, Lio/reactivex/internal/operators/observable/i4$c;->Q1:Ljava/util/concurrent/atomic/AtomicLong;

    .line 110
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicLong;->decrementAndGet()J

    .line 113
    move-result-wide v5

    .line 114
    const-wide/16 v7, 0x0

    .line 116
    cmp-long v5, v5, v7

    .line 118
    if-nez v5, :cond_0

    .line 120
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/i4$c;->i()V

    .line 123
    return-void

    .line 124
    :cond_6
    iget-object v5, p0, Lio/reactivex/internal/operators/observable/i4$c;->p2:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 126
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 129
    move-result v5

    .line 130
    if-eqz v5, :cond_7

    .line 132
    goto :goto_0

    .line 133
    :cond_7
    iget v5, p0, Lio/reactivex/internal/operators/observable/i4$c;->X:I

    .line 135
    invoke-static {v5}, Lio/reactivex/subjects/j;->n8(I)Lio/reactivex/subjects/j;

    .line 138
    move-result-object v5

    .line 139
    invoke-interface {v2, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 142
    invoke-interface {v1, v5}, Lio/reactivex/i0;->onNext(Ljava/lang/Object;)V

    .line 145
    :try_start_0
    iget-object v7, p0, Lio/reactivex/internal/operators/observable/i4$c;->Q:Lqb/o;

    .line 147
    iget-object v6, v6, Lio/reactivex/internal/operators/observable/i4$d;->b:Ljava/lang/Object;

    .line 149
    invoke-interface {v7, v6}, Lqb/o;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 152
    move-result-object v6

    .line 153
    const-string v7, "The ObservableSource supplied is null"

    .line 155
    invoke-static {v6, v7}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 158
    check-cast v6, Lio/reactivex/g0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 160
    new-instance v7, Lio/reactivex/internal/operators/observable/i4$a;

    .line 162
    invoke-direct {v7, p0, v5}, Lio/reactivex/internal/operators/observable/i4$a;-><init>(Lio/reactivex/internal/operators/observable/i4$c;Lio/reactivex/subjects/j;)V

    .line 165
    iget-object v5, p0, Lio/reactivex/internal/operators/observable/i4$c;->Y:Lio/reactivex/disposables/b;

    .line 167
    invoke-virtual {v5, v7}, Lio/reactivex/disposables/b;->c(Lio/reactivex/disposables/c;)Z

    .line 170
    move-result v5

    .line 171
    if-eqz v5, :cond_0

    .line 173
    iget-object v5, p0, Lio/reactivex/internal/operators/observable/i4$c;->Q1:Ljava/util/concurrent/atomic/AtomicLong;

    .line 175
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicLong;->getAndIncrement()J

    .line 178
    invoke-interface {v6, v7}, Lio/reactivex/g0;->b(Lio/reactivex/i0;)V

    .line 181
    goto/16 :goto_0

    .line 183
    :catchall_0
    move-exception v5

    .line 184
    invoke-static {v5}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 187
    iget-object v6, p0, Lio/reactivex/internal/operators/observable/i4$c;->p2:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 189
    invoke-virtual {v6, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 192
    invoke-interface {v1, v5}, Lio/reactivex/i0;->onError(Ljava/lang/Throwable;)V

    .line 195
    goto/16 :goto_0

    .line 197
    :cond_8
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 200
    move-result-object v5

    .line 201
    :goto_4
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 204
    move-result v7

    .line 205
    if-eqz v7, :cond_0

    .line 207
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 210
    move-result-object v7

    .line 211
    check-cast v7, Lio/reactivex/subjects/j;

    .line 213
    invoke-virtual {v7, v6}, Lio/reactivex/subjects/j;->onNext(Ljava/lang/Object;)V

    .line 216
    goto :goto_4
.end method

.method k(Ljava/lang/Throwable;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/i4$c;->Z:Lio/reactivex/disposables/c;

    .line 3
    invoke-interface {v0}, Lio/reactivex/disposables/c;->dispose()V

    .line 6
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/i4$c;->Y:Lio/reactivex/disposables/b;

    .line 8
    invoke-virtual {v0}, Lio/reactivex/disposables/b;->dispose()V

    .line 11
    invoke-virtual {p0, p1}, Lio/reactivex/internal/operators/observable/i4$c;->onError(Ljava/lang/Throwable;)V

    .line 14
    return-void
.end method

.method l(Ljava/lang/Object;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TB;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/observers/v;->G:Lrb/n;

    .line 3
    new-instance v1, Lio/reactivex/internal/operators/observable/i4$d;

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, v2, p1}, Lio/reactivex/internal/operators/observable/i4$d;-><init>(Lio/reactivex/subjects/j;Ljava/lang/Object;)V

    .line 9
    invoke-interface {v0, v1}, Lrb/o;->offer(Ljava/lang/Object;)Z

    .line 12
    invoke-virtual {p0}, Lio/reactivex/internal/observers/v;->b()Z

    .line 15
    move-result p1

    .line 16
    if-eqz p1, :cond_0

    .line 18
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/i4$c;->j()V

    .line 21
    :cond_0
    return-void
.end method

.method public onComplete()V
    .locals 4

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/internal/observers/v;->I:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lio/reactivex/internal/observers/v;->I:Z

    .line 9
    invoke-virtual {p0}, Lio/reactivex/internal/observers/v;->b()Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 15
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/i4$c;->j()V

    .line 18
    :cond_1
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/i4$c;->Q1:Ljava/util/concurrent/atomic/AtomicLong;

    .line 20
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->decrementAndGet()J

    .line 23
    move-result-wide v0

    .line 24
    const-wide/16 v2, 0x0

    .line 26
    cmp-long v0, v0, v2

    .line 28
    if-nez v0, :cond_2

    .line 30
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/i4$c;->Y:Lio/reactivex/disposables/b;

    .line 32
    invoke-virtual {v0}, Lio/reactivex/disposables/b;->dispose()V

    .line 35
    :cond_2
    iget-object v0, p0, Lio/reactivex/internal/observers/v;->F:Lio/reactivex/i0;

    .line 37
    invoke-interface {v0}, Lio/reactivex/i0;->onComplete()V

    .line 40
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 4

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/internal/observers/v;->I:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {p1}, Lio/reactivex/plugins/a;->Y(Ljava/lang/Throwable;)V

    .line 8
    return-void

    .line 9
    :cond_0
    iput-object p1, p0, Lio/reactivex/internal/observers/v;->L:Ljava/lang/Throwable;

    .line 11
    const/4 v0, 0x1

    .line 12
    iput-boolean v0, p0, Lio/reactivex/internal/observers/v;->I:Z

    .line 14
    invoke-virtual {p0}, Lio/reactivex/internal/observers/v;->b()Z

    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 20
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/i4$c;->j()V

    .line 23
    :cond_1
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/i4$c;->Q1:Ljava/util/concurrent/atomic/AtomicLong;

    .line 25
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->decrementAndGet()J

    .line 28
    move-result-wide v0

    .line 29
    const-wide/16 v2, 0x0

    .line 31
    cmp-long v0, v0, v2

    .line 33
    if-nez v0, :cond_2

    .line 35
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/i4$c;->Y:Lio/reactivex/disposables/b;

    .line 37
    invoke-virtual {v0}, Lio/reactivex/disposables/b;->dispose()V

    .line 40
    :cond_2
    iget-object v0, p0, Lio/reactivex/internal/observers/v;->F:Lio/reactivex/i0;

    .line 42
    invoke-interface {v0, p1}, Lio/reactivex/i0;->onError(Ljava/lang/Throwable;)V

    .line 45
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
    invoke-virtual {p0}, Lio/reactivex/internal/observers/v;->e()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/i4$c;->p1:Ljava/util/List;

    .line 9
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 12
    move-result-object v0

    .line 13
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 19
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Lio/reactivex/subjects/j;

    .line 25
    invoke-virtual {v1, p1}, Lio/reactivex/subjects/j;->onNext(Ljava/lang/Object;)V

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 p1, -0x1

    .line 30
    invoke-virtual {p0, p1}, Lio/reactivex/internal/observers/v;->a(I)I

    .line 33
    move-result p1

    .line 34
    if-nez p1, :cond_2

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    iget-object v0, p0, Lio/reactivex/internal/observers/v;->G:Lrb/n;

    .line 39
    invoke-interface {v0, p1}, Lrb/o;->offer(Ljava/lang/Object;)Z

    .line 42
    invoke-virtual {p0}, Lio/reactivex/internal/observers/v;->b()Z

    .line 45
    move-result p1

    .line 46
    if-nez p1, :cond_2

    .line 48
    :goto_1
    return-void

    .line 49
    :cond_2
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/i4$c;->j()V

    .line 52
    return-void
.end method

.method public onSubscribe(Lio/reactivex/disposables/c;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/i4$c;->Z:Lio/reactivex/disposables/c;

    .line 3
    invoke-static {v0, p1}, Lio/reactivex/internal/disposables/d;->h(Lio/reactivex/disposables/c;Lio/reactivex/disposables/c;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 9
    iput-object p1, p0, Lio/reactivex/internal/operators/observable/i4$c;->Z:Lio/reactivex/disposables/c;

    .line 11
    iget-object p1, p0, Lio/reactivex/internal/observers/v;->F:Lio/reactivex/i0;

    .line 13
    invoke-interface {p1, p0}, Lio/reactivex/i0;->onSubscribe(Lio/reactivex/disposables/c;)V

    .line 16
    iget-object p1, p0, Lio/reactivex/internal/operators/observable/i4$c;->p2:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 18
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 21
    move-result p1

    .line 22
    if-eqz p1, :cond_0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    new-instance p1, Lio/reactivex/internal/operators/observable/i4$b;

    .line 27
    invoke-direct {p1, p0}, Lio/reactivex/internal/operators/observable/i4$b;-><init>(Lio/reactivex/internal/operators/observable/i4$c;)V

    .line 30
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/i4$c;->p0:Ljava/util/concurrent/atomic/AtomicReference;

    .line 32
    const/4 v1, 0x0

    .line 33
    invoke-static {v0, v1, p1}, Landroidx/compose/animation/core/a2;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_1

    .line 39
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/i4$c;->M:Lio/reactivex/g0;

    .line 41
    invoke-interface {v0, p1}, Lio/reactivex/g0;->b(Lio/reactivex/i0;)V

    .line 44
    :cond_1
    :goto_0
    return-void
.end method

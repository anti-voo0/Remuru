.class final Lio/reactivex/internal/operators/observable/k4$a;
.super Lio/reactivex/internal/observers/v;
.source "ObservableWindowTimed.java"

# interfaces
.implements Lio/reactivex/disposables/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/reactivex/internal/operators/observable/k4;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/observable/k4$a$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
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
.field final M:J

.field final Q:Ljava/util/concurrent/TimeUnit;

.field Q1:J

.field final X:Lio/reactivex/j0;

.field final Y:I

.field final Z:Z

.field final p0:J

.field final p1:Lio/reactivex/j0$c;

.field p2:J

.field w2:Lio/reactivex/disposables/c;

.field x2:Lio/reactivex/subjects/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/subjects/j<",
            "TT;>;"
        }
    .end annotation
.end field

.field volatile y2:Z

.field final z2:Lio/reactivex/internal/disposables/h;


# direct methods
.method constructor <init>(Lio/reactivex/i0;JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;IJZ)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/i0<",
            "-",
            "Lio/reactivex/b0<",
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
    invoke-direct {p0, p1, v0}, Lio/reactivex/internal/observers/v;-><init>(Lio/reactivex/i0;Lrb/n;)V

    .line 9
    new-instance p1, Lio/reactivex/internal/disposables/h;

    .line 11
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 14
    iput-object p1, p0, Lio/reactivex/internal/operators/observable/k4$a;->z2:Lio/reactivex/internal/disposables/h;

    .line 16
    iput-wide p2, p0, Lio/reactivex/internal/operators/observable/k4$a;->M:J

    .line 18
    iput-object p4, p0, Lio/reactivex/internal/operators/observable/k4$a;->Q:Ljava/util/concurrent/TimeUnit;

    .line 20
    iput-object p5, p0, Lio/reactivex/internal/operators/observable/k4$a;->X:Lio/reactivex/j0;

    .line 22
    iput p6, p0, Lio/reactivex/internal/operators/observable/k4$a;->Y:I

    .line 24
    iput-wide p7, p0, Lio/reactivex/internal/operators/observable/k4$a;->p0:J

    .line 26
    iput-boolean p9, p0, Lio/reactivex/internal/operators/observable/k4$a;->Z:Z

    .line 28
    if-eqz p9, :cond_0

    .line 30
    invoke-virtual {p5}, Lio/reactivex/j0;->d()Lio/reactivex/j0$c;

    .line 33
    move-result-object p1

    .line 34
    iput-object p1, p0, Lio/reactivex/internal/operators/observable/k4$a;->p1:Lio/reactivex/j0$c;

    .line 36
    return-void

    .line 37
    :cond_0
    const/4 p1, 0x0

    .line 38
    iput-object p1, p0, Lio/reactivex/internal/operators/observable/k4$a;->p1:Lio/reactivex/j0$c;

    .line 40
    return-void
.end method

.method static synthetic h(Lio/reactivex/internal/operators/observable/k4$a;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Lio/reactivex/internal/observers/v;->H:Z

    .line 3
    return p0
.end method

.method static synthetic i(Lio/reactivex/internal/operators/observable/k4$a;)Lrb/n;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lio/reactivex/internal/observers/v;->G:Lrb/n;

    .line 3
    return-object p0
.end method


# virtual methods
.method public dispose()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lio/reactivex/internal/observers/v;->H:Z

    .line 4
    return-void
.end method

.method public isDisposed()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/internal/observers/v;->H:Z

    .line 3
    return v0
.end method

.method j()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/k4$a;->z2:Lio/reactivex/internal/disposables/h;

    .line 3
    invoke-static {v0}, Lio/reactivex/internal/disposables/d;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 6
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/k4$a;->p1:Lio/reactivex/j0$c;

    .line 8
    if-eqz v0, :cond_0

    .line 10
    invoke-interface {v0}, Lio/reactivex/disposables/c;->dispose()V

    .line 13
    :cond_0
    return-void
.end method

.method k()V
    .locals 13

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/observers/v;->G:Lrb/n;

    .line 3
    check-cast v0, Lio/reactivex/internal/queue/a;

    .line 5
    iget-object v1, p0, Lio/reactivex/internal/observers/v;->F:Lio/reactivex/i0;

    .line 7
    iget-object v2, p0, Lio/reactivex/internal/operators/observable/k4$a;->x2:Lio/reactivex/subjects/j;

    .line 9
    const/4 v3, 0x1

    .line 10
    move v4, v3

    .line 11
    :cond_0
    :goto_0
    iget-boolean v5, p0, Lio/reactivex/internal/operators/observable/k4$a;->y2:Z

    .line 13
    if-eqz v5, :cond_1

    .line 15
    iget-object v1, p0, Lio/reactivex/internal/operators/observable/k4$a;->w2:Lio/reactivex/disposables/c;

    .line 17
    invoke-interface {v1}, Lio/reactivex/disposables/c;->dispose()V

    .line 20
    invoke-virtual {v0}, Lio/reactivex/internal/queue/a;->clear()V

    .line 23
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/k4$a;->j()V

    .line 26
    return-void

    .line 27
    :cond_1
    iget-boolean v5, p0, Lio/reactivex/internal/observers/v;->I:Z

    .line 29
    invoke-virtual {v0}, Lio/reactivex/internal/queue/a;->poll()Ljava/lang/Object;

    .line 32
    move-result-object v6

    .line 33
    if-nez v6, :cond_2

    .line 35
    move v7, v3

    .line 36
    goto :goto_1

    .line 37
    :cond_2
    const/4 v7, 0x0

    .line 38
    :goto_1
    instance-of v8, v6, Lio/reactivex/internal/operators/observable/k4$a$a;

    .line 40
    if-eqz v5, :cond_5

    .line 42
    if-nez v7, :cond_3

    .line 44
    if-eqz v8, :cond_5

    .line 46
    :cond_3
    const/4 v1, 0x0

    .line 47
    iput-object v1, p0, Lio/reactivex/internal/operators/observable/k4$a;->x2:Lio/reactivex/subjects/j;

    .line 49
    invoke-virtual {v0}, Lio/reactivex/internal/queue/a;->clear()V

    .line 52
    iget-object v0, p0, Lio/reactivex/internal/observers/v;->L:Ljava/lang/Throwable;

    .line 54
    if-eqz v0, :cond_4

    .line 56
    invoke-virtual {v2, v0}, Lio/reactivex/subjects/j;->onError(Ljava/lang/Throwable;)V

    .line 59
    goto :goto_2

    .line 60
    :cond_4
    invoke-virtual {v2}, Lio/reactivex/subjects/j;->onComplete()V

    .line 63
    :goto_2
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/k4$a;->j()V

    .line 66
    return-void

    .line 67
    :cond_5
    if-eqz v7, :cond_6

    .line 69
    neg-int v4, v4

    .line 70
    invoke-virtual {p0, v4}, Lio/reactivex/internal/observers/v;->a(I)I

    .line 73
    move-result v4

    .line 74
    if-nez v4, :cond_0

    .line 76
    return-void

    .line 77
    :cond_6
    const-wide/16 v9, 0x0

    .line 79
    if-eqz v8, :cond_8

    .line 81
    check-cast v6, Lio/reactivex/internal/operators/observable/k4$a$a;

    .line 83
    iget-boolean v5, p0, Lio/reactivex/internal/operators/observable/k4$a;->Z:Z

    .line 85
    if-eqz v5, :cond_7

    .line 87
    iget-wide v7, p0, Lio/reactivex/internal/operators/observable/k4$a;->p2:J

    .line 89
    iget-wide v5, v6, Lio/reactivex/internal/operators/observable/k4$a$a;->a:J

    .line 91
    cmp-long v5, v7, v5

    .line 93
    if-nez v5, :cond_0

    .line 95
    :cond_7
    invoke-virtual {v2}, Lio/reactivex/subjects/j;->onComplete()V

    .line 98
    iput-wide v9, p0, Lio/reactivex/internal/operators/observable/k4$a;->Q1:J

    .line 100
    iget v2, p0, Lio/reactivex/internal/operators/observable/k4$a;->Y:I

    .line 102
    invoke-static {v2}, Lio/reactivex/subjects/j;->n8(I)Lio/reactivex/subjects/j;

    .line 105
    move-result-object v2

    .line 106
    iput-object v2, p0, Lio/reactivex/internal/operators/observable/k4$a;->x2:Lio/reactivex/subjects/j;

    .line 108
    invoke-interface {v1, v2}, Lio/reactivex/i0;->onNext(Ljava/lang/Object;)V

    .line 111
    goto :goto_0

    .line 112
    :cond_8
    invoke-virtual {v2, v6}, Lio/reactivex/subjects/j;->onNext(Ljava/lang/Object;)V

    .line 115
    iget-wide v5, p0, Lio/reactivex/internal/operators/observable/k4$a;->Q1:J

    .line 117
    const-wide/16 v7, 0x1

    .line 119
    add-long/2addr v5, v7

    .line 120
    iget-wide v11, p0, Lio/reactivex/internal/operators/observable/k4$a;->p0:J

    .line 122
    cmp-long v11, v5, v11

    .line 124
    if-ltz v11, :cond_9

    .line 126
    iget-wide v5, p0, Lio/reactivex/internal/operators/observable/k4$a;->p2:J

    .line 128
    add-long/2addr v5, v7

    .line 129
    iput-wide v5, p0, Lio/reactivex/internal/operators/observable/k4$a;->p2:J

    .line 131
    iput-wide v9, p0, Lio/reactivex/internal/operators/observable/k4$a;->Q1:J

    .line 133
    invoke-virtual {v2}, Lio/reactivex/subjects/j;->onComplete()V

    .line 136
    iget v2, p0, Lio/reactivex/internal/operators/observable/k4$a;->Y:I

    .line 138
    invoke-static {v2}, Lio/reactivex/subjects/j;->n8(I)Lio/reactivex/subjects/j;

    .line 141
    move-result-object v2

    .line 142
    iput-object v2, p0, Lio/reactivex/internal/operators/observable/k4$a;->x2:Lio/reactivex/subjects/j;

    .line 144
    iget-object v5, p0, Lio/reactivex/internal/observers/v;->F:Lio/reactivex/i0;

    .line 146
    invoke-interface {v5, v2}, Lio/reactivex/i0;->onNext(Ljava/lang/Object;)V

    .line 149
    iget-boolean v5, p0, Lio/reactivex/internal/operators/observable/k4$a;->Z:Z

    .line 151
    if-eqz v5, :cond_0

    .line 153
    iget-object v5, p0, Lio/reactivex/internal/operators/observable/k4$a;->z2:Lio/reactivex/internal/disposables/h;

    .line 155
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 158
    move-result-object v5

    .line 159
    check-cast v5, Lio/reactivex/disposables/c;

    .line 161
    invoke-interface {v5}, Lio/reactivex/disposables/c;->dispose()V

    .line 164
    iget-object v6, p0, Lio/reactivex/internal/operators/observable/k4$a;->p1:Lio/reactivex/j0$c;

    .line 166
    new-instance v7, Lio/reactivex/internal/operators/observable/k4$a$a;

    .line 168
    iget-wide v8, p0, Lio/reactivex/internal/operators/observable/k4$a;->p2:J

    .line 170
    invoke-direct {v7, v8, v9, p0}, Lio/reactivex/internal/operators/observable/k4$a$a;-><init>(JLio/reactivex/internal/operators/observable/k4$a;)V

    .line 173
    iget-wide v8, p0, Lio/reactivex/internal/operators/observable/k4$a;->M:J

    .line 175
    iget-object v12, p0, Lio/reactivex/internal/operators/observable/k4$a;->Q:Ljava/util/concurrent/TimeUnit;

    .line 177
    move-wide v10, v8

    .line 178
    invoke-virtual/range {v6 .. v12}, Lio/reactivex/j0$c;->d(Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;)Lio/reactivex/disposables/c;

    .line 181
    move-result-object v6

    .line 182
    iget-object v7, p0, Lio/reactivex/internal/operators/observable/k4$a;->z2:Lio/reactivex/internal/disposables/h;

    .line 184
    invoke-virtual {v7, v5, v6}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 187
    move-result v5

    .line 188
    if-nez v5, :cond_0

    .line 190
    invoke-interface {v6}, Lio/reactivex/disposables/c;->dispose()V

    .line 193
    goto/16 :goto_0

    .line 195
    :cond_9
    iput-wide v5, p0, Lio/reactivex/internal/operators/observable/k4$a;->Q1:J

    .line 197
    goto/16 :goto_0
.end method

.method public onComplete()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lio/reactivex/internal/observers/v;->I:Z

    .line 4
    invoke-virtual {p0}, Lio/reactivex/internal/observers/v;->b()Z

    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 10
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/k4$a;->k()V

    .line 13
    :cond_0
    iget-object v0, p0, Lio/reactivex/internal/observers/v;->F:Lio/reactivex/i0;

    .line 15
    invoke-interface {v0}, Lio/reactivex/i0;->onComplete()V

    .line 18
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .prologue
    .line 1
    iput-object p1, p0, Lio/reactivex/internal/observers/v;->L:Ljava/lang/Throwable;

    .line 3
    const/4 v0, 0x1

    .line 4
    iput-boolean v0, p0, Lio/reactivex/internal/observers/v;->I:Z

    .line 6
    invoke-virtual {p0}, Lio/reactivex/internal/observers/v;->b()Z

    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 12
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/k4$a;->k()V

    .line 15
    :cond_0
    iget-object v0, p0, Lio/reactivex/internal/observers/v;->F:Lio/reactivex/i0;

    .line 17
    invoke-interface {v0, p1}, Lio/reactivex/i0;->onError(Ljava/lang/Throwable;)V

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
    iget-boolean v0, p0, Lio/reactivex/internal/operators/observable/k4$a;->y2:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    goto :goto_1

    .line 6
    :cond_0
    invoke-virtual {p0}, Lio/reactivex/internal/observers/v;->e()Z

    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_3

    .line 12
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/k4$a;->x2:Lio/reactivex/subjects/j;

    .line 14
    invoke-virtual {v0, p1}, Lio/reactivex/subjects/j;->onNext(Ljava/lang/Object;)V

    .line 17
    iget-wide v1, p0, Lio/reactivex/internal/operators/observable/k4$a;->Q1:J

    .line 19
    const-wide/16 v3, 0x1

    .line 21
    add-long/2addr v1, v3

    .line 22
    iget-wide v5, p0, Lio/reactivex/internal/operators/observable/k4$a;->p0:J

    .line 24
    cmp-long p1, v1, v5

    .line 26
    if-ltz p1, :cond_1

    .line 28
    iget-wide v1, p0, Lio/reactivex/internal/operators/observable/k4$a;->p2:J

    .line 30
    add-long/2addr v1, v3

    .line 31
    iput-wide v1, p0, Lio/reactivex/internal/operators/observable/k4$a;->p2:J

    .line 33
    const-wide/16 v1, 0x0

    .line 35
    iput-wide v1, p0, Lio/reactivex/internal/operators/observable/k4$a;->Q1:J

    .line 37
    invoke-virtual {v0}, Lio/reactivex/subjects/j;->onComplete()V

    .line 40
    iget p1, p0, Lio/reactivex/internal/operators/observable/k4$a;->Y:I

    .line 42
    invoke-static {p1}, Lio/reactivex/subjects/j;->n8(I)Lio/reactivex/subjects/j;

    .line 45
    move-result-object p1

    .line 46
    iput-object p1, p0, Lio/reactivex/internal/operators/observable/k4$a;->x2:Lio/reactivex/subjects/j;

    .line 48
    iget-object v0, p0, Lio/reactivex/internal/observers/v;->F:Lio/reactivex/i0;

    .line 50
    invoke-interface {v0, p1}, Lio/reactivex/i0;->onNext(Ljava/lang/Object;)V

    .line 53
    iget-boolean p1, p0, Lio/reactivex/internal/operators/observable/k4$a;->Z:Z

    .line 55
    if-eqz p1, :cond_2

    .line 57
    iget-object p1, p0, Lio/reactivex/internal/operators/observable/k4$a;->z2:Lio/reactivex/internal/disposables/h;

    .line 59
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 62
    move-result-object p1

    .line 63
    check-cast p1, Lio/reactivex/disposables/c;

    .line 65
    invoke-interface {p1}, Lio/reactivex/disposables/c;->dispose()V

    .line 68
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/k4$a;->p1:Lio/reactivex/j0$c;

    .line 70
    new-instance v1, Lio/reactivex/internal/operators/observable/k4$a$a;

    .line 72
    iget-wide v2, p0, Lio/reactivex/internal/operators/observable/k4$a;->p2:J

    .line 74
    invoke-direct {v1, v2, v3, p0}, Lio/reactivex/internal/operators/observable/k4$a$a;-><init>(JLio/reactivex/internal/operators/observable/k4$a;)V

    .line 77
    iget-wide v2, p0, Lio/reactivex/internal/operators/observable/k4$a;->M:J

    .line 79
    iget-object v6, p0, Lio/reactivex/internal/operators/observable/k4$a;->Q:Ljava/util/concurrent/TimeUnit;

    .line 81
    move-wide v4, v2

    .line 82
    invoke-virtual/range {v0 .. v6}, Lio/reactivex/j0$c;->d(Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;)Lio/reactivex/disposables/c;

    .line 85
    move-result-object p1

    .line 86
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/k4$a;->z2:Lio/reactivex/internal/disposables/h;

    .line 88
    invoke-static {v0, p1}, Lio/reactivex/internal/disposables/d;->c(Ljava/util/concurrent/atomic/AtomicReference;Lio/reactivex/disposables/c;)Z

    .line 91
    goto :goto_0

    .line 92
    :cond_1
    iput-wide v1, p0, Lio/reactivex/internal/operators/observable/k4$a;->Q1:J

    .line 94
    :cond_2
    :goto_0
    const/4 p1, -0x1

    .line 95
    invoke-virtual {p0, p1}, Lio/reactivex/internal/observers/v;->a(I)I

    .line 98
    move-result p1

    .line 99
    if-nez p1, :cond_4

    .line 101
    goto :goto_1

    .line 102
    :cond_3
    iget-object v0, p0, Lio/reactivex/internal/observers/v;->G:Lrb/n;

    .line 104
    invoke-interface {v0, p1}, Lrb/o;->offer(Ljava/lang/Object;)Z

    .line 107
    invoke-virtual {p0}, Lio/reactivex/internal/observers/v;->b()Z

    .line 110
    move-result p1

    .line 111
    if-nez p1, :cond_4

    .line 113
    :goto_1
    return-void

    .line 114
    :cond_4
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/k4$a;->k()V

    .line 117
    return-void
.end method

.method public onSubscribe(Lio/reactivex/disposables/c;)V
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/k4$a;->w2:Lio/reactivex/disposables/c;

    .line 3
    invoke-static {v0, p1}, Lio/reactivex/internal/disposables/d;->h(Lio/reactivex/disposables/c;Lio/reactivex/disposables/c;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_2

    .line 9
    iput-object p1, p0, Lio/reactivex/internal/operators/observable/k4$a;->w2:Lio/reactivex/disposables/c;

    .line 11
    iget-object p1, p0, Lio/reactivex/internal/observers/v;->F:Lio/reactivex/i0;

    .line 13
    invoke-interface {p1, p0}, Lio/reactivex/i0;->onSubscribe(Lio/reactivex/disposables/c;)V

    .line 16
    iget-boolean v0, p0, Lio/reactivex/internal/observers/v;->H:Z

    .line 18
    if-eqz v0, :cond_0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    iget v0, p0, Lio/reactivex/internal/operators/observable/k4$a;->Y:I

    .line 23
    invoke-static {v0}, Lio/reactivex/subjects/j;->n8(I)Lio/reactivex/subjects/j;

    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, Lio/reactivex/internal/operators/observable/k4$a;->x2:Lio/reactivex/subjects/j;

    .line 29
    invoke-interface {p1, v0}, Lio/reactivex/i0;->onNext(Ljava/lang/Object;)V

    .line 32
    new-instance v2, Lio/reactivex/internal/operators/observable/k4$a$a;

    .line 34
    iget-wide v0, p0, Lio/reactivex/internal/operators/observable/k4$a;->p2:J

    .line 36
    invoke-direct {v2, v0, v1, p0}, Lio/reactivex/internal/operators/observable/k4$a$a;-><init>(JLio/reactivex/internal/operators/observable/k4$a;)V

    .line 39
    iget-boolean p1, p0, Lio/reactivex/internal/operators/observable/k4$a;->Z:Z

    .line 41
    if-eqz p1, :cond_1

    .line 43
    iget-object v1, p0, Lio/reactivex/internal/operators/observable/k4$a;->p1:Lio/reactivex/j0$c;

    .line 45
    iget-wide v3, p0, Lio/reactivex/internal/operators/observable/k4$a;->M:J

    .line 47
    iget-object v7, p0, Lio/reactivex/internal/operators/observable/k4$a;->Q:Ljava/util/concurrent/TimeUnit;

    .line 49
    move-wide v5, v3

    .line 50
    invoke-virtual/range {v1 .. v7}, Lio/reactivex/j0$c;->d(Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;)Lio/reactivex/disposables/c;

    .line 53
    move-result-object p1

    .line 54
    goto :goto_0

    .line 55
    :cond_1
    iget-object v1, p0, Lio/reactivex/internal/operators/observable/k4$a;->X:Lio/reactivex/j0;

    .line 57
    iget-wide v3, p0, Lio/reactivex/internal/operators/observable/k4$a;->M:J

    .line 59
    iget-object v7, p0, Lio/reactivex/internal/operators/observable/k4$a;->Q:Ljava/util/concurrent/TimeUnit;

    .line 61
    move-wide v5, v3

    .line 62
    invoke-virtual/range {v1 .. v7}, Lio/reactivex/j0;->h(Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;)Lio/reactivex/disposables/c;

    .line 65
    move-result-object p1

    .line 66
    :goto_0
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/k4$a;->z2:Lio/reactivex/internal/disposables/h;

    .line 68
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    invoke-static {v0, p1}, Lio/reactivex/internal/disposables/d;->c(Ljava/util/concurrent/atomic/AtomicReference;Lio/reactivex/disposables/c;)Z

    .line 74
    :cond_2
    :goto_1
    return-void
.end method

.class public abstract Lio/reactivex/flowables/a;
.super Lio/reactivex/l;
.source "ConnectableFlowable.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lio/reactivex/l<",
        "TT;>;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lio/reactivex/l;-><init>()V

    .line 4
    return-void
.end method

.method private i()Lio/reactivex/flowables/a;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lio/reactivex/flowables/a<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p0, Lio/reactivex/internal/operators/flowable/u2;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, Lio/reactivex/internal/operators/flowable/u2;

    .line 8
    new-instance v1, Lio/reactivex/internal/operators/flowable/t2;

    .line 10
    invoke-interface {v0}, Lio/reactivex/internal/operators/flowable/u2;->a()Lorg/reactivestreams/u;

    .line 13
    move-result-object v2

    .line 14
    invoke-interface {v0}, Lio/reactivex/internal/operators/flowable/u2;->b()I

    .line 17
    move-result v0

    .line 18
    invoke-direct {v1, v2, v0}, Lio/reactivex/internal/operators/flowable/t2;-><init>(Lorg/reactivestreams/u;I)V

    .line 21
    invoke-static {v1}, Lio/reactivex/plugins/a;->T(Lio/reactivex/flowables/a;)Lio/reactivex/flowables/a;

    .line 24
    move-result-object v0

    .line 25
    return-object v0

    .line 26
    :cond_0
    return-object p0
.end method


# virtual methods
.method public d()Lio/reactivex/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lio/reactivex/l<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lio/reactivex/flowables/a;->e(I)Lio/reactivex/l;

    .line 5
    move-result-object v0

    .line 6
    return-object v0
.end method

.method public e(I)Lio/reactivex/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lio/reactivex/l<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lio/reactivex/internal/functions/a;->h()Lqb/g;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1, v0}, Lio/reactivex/flowables/a;->f(ILqb/g;)Lio/reactivex/l;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public f(ILqb/g;)Lio/reactivex/l;
    .locals 1
    .param p2    # Lqb/g;
        .annotation build Lpb/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lqb/g<",
            "-",
            "Lio/reactivex/disposables/c;",
            ">;)",
            "Lio/reactivex/l<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .prologue
    .line 1
    if-gtz p1, :cond_0

    .line 3
    invoke-virtual {p0, p2}, Lio/reactivex/flowables/a;->h(Lqb/g;)V

    .line 6
    invoke-static {p0}, Lio/reactivex/plugins/a;->T(Lio/reactivex/flowables/a;)Lio/reactivex/flowables/a;

    .line 9
    move-result-object p1

    .line 10
    return-object p1

    .line 11
    :cond_0
    new-instance v0, Lio/reactivex/internal/operators/flowable/k;

    .line 13
    invoke-direct {v0, p0, p1, p2}, Lio/reactivex/internal/operators/flowable/k;-><init>(Lio/reactivex/flowables/a;ILqb/g;)V

    .line 16
    invoke-static {v0}, Lio/reactivex/plugins/a;->P(Lio/reactivex/l;)Lio/reactivex/l;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final g()Lio/reactivex/disposables/c;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/util/g;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    invoke-virtual {p0, v0}, Lio/reactivex/flowables/a;->h(Lqb/g;)V

    .line 9
    iget-object v0, v0, Lio/reactivex/internal/util/g;->a:Lio/reactivex/disposables/c;

    .line 11
    return-object v0
.end method

.method public abstract h(Lqb/g;)V
    .param p1    # Lqb/g;
        .annotation build Lpb/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/g<",
            "-",
            "Lio/reactivex/disposables/c;",
            ">;)V"
        }
    .end annotation
.end method

.method public j()Lio/reactivex/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lio/reactivex/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->PASS_THROUGH:Lpb/a;
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/flowable/c3;

    .line 3
    invoke-direct {p0}, Lio/reactivex/flowables/a;->i()Lio/reactivex/flowables/a;

    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Lio/reactivex/internal/operators/flowable/c3;-><init>(Lio/reactivex/flowables/a;)V

    .line 10
    invoke-static {v0}, Lio/reactivex/plugins/a;->P(Lio/reactivex/l;)Lio/reactivex/l;

    .line 13
    move-result-object v0

    .line 14
    return-object v0
.end method

.method public final k(I)Lio/reactivex/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lio/reactivex/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->PASS_THROUGH:Lpb/a;
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    sget-object v4, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 3
    invoke-static {}, Lio/reactivex/schedulers/b;->i()Lio/reactivex/j0;

    .line 6
    move-result-object v5

    .line 7
    const-wide/16 v2, 0x0

    .line 9
    move-object v0, p0

    .line 10
    move v1, p1

    .line 11
    invoke-virtual/range {v0 .. v5}, Lio/reactivex/flowables/a;->m(IJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/l;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final l(IJLjava/util/concurrent/TimeUnit;)Lio/reactivex/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IJ",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lio/reactivex/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->PASS_THROUGH:Lpb/a;
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "io.reactivex:computation"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lio/reactivex/schedulers/b;->a()Lio/reactivex/j0;

    .line 4
    move-result-object v5

    .line 5
    move-object v0, p0

    .line 6
    move v1, p1

    .line 7
    move-wide v2, p2

    .line 8
    move-object v4, p4

    .line 9
    invoke-virtual/range {v0 .. v5}, Lio/reactivex/flowables/a;->m(IJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/l;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final m(IJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/l;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            ")",
            "Lio/reactivex/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->PASS_THROUGH:Lpb/a;
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 1
    const-string v0, "subscriberCount"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 6
    const-string v0, "unit is null"

    .line 8
    invoke-static {p4, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "scheduler is null"

    .line 13
    invoke-static {p5, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    new-instance v1, Lio/reactivex/internal/operators/flowable/c3;

    .line 18
    invoke-direct {p0}, Lio/reactivex/flowables/a;->i()Lio/reactivex/flowables/a;

    .line 21
    move-result-object v2

    .line 22
    move v3, p1

    .line 23
    move-wide v4, p2

    .line 24
    move-object v6, p4

    .line 25
    move-object v7, p5

    .line 26
    invoke-direct/range {v1 .. v7}, Lio/reactivex/internal/operators/flowable/c3;-><init>(Lio/reactivex/flowables/a;IJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)V

    .line 29
    invoke-static {v1}, Lio/reactivex/plugins/a;->P(Lio/reactivex/l;)Lio/reactivex/l;

    .line 32
    move-result-object p1

    .line 33
    return-object p1
.end method

.method public final n(JLjava/util/concurrent/TimeUnit;)Lio/reactivex/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lio/reactivex/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->PASS_THROUGH:Lpb/a;
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "io.reactivex:computation"
    .end annotation

    .prologue
    .line 1
    const/4 v1, 0x1

    .line 2
    invoke-static {}, Lio/reactivex/schedulers/b;->a()Lio/reactivex/j0;

    .line 5
    move-result-object v5

    .line 6
    move-object v0, p0

    .line 7
    move-wide v2, p1

    .line 8
    move-object v4, p3

    .line 9
    invoke-virtual/range {v0 .. v5}, Lio/reactivex/flowables/a;->m(IJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/l;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final o(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            ")",
            "Lio/reactivex/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->PASS_THROUGH:Lpb/a;
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 1
    const/4 v1, 0x1

    .line 2
    move-object v0, p0

    .line 3
    move-wide v2, p1

    .line 4
    move-object v4, p3

    .line 5
    move-object v5, p4

    .line 6
    invoke-virtual/range {v0 .. v5}, Lio/reactivex/flowables/a;->m(IJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/l;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.class public final Lio/reactivex/internal/operators/flowable/l3;
.super Lio/reactivex/internal/operators/flowable/a;
.source "FlowableSampleTimed.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/flowable/l3$a;,
        Lio/reactivex/internal/operators/flowable/l3$b;,
        Lio/reactivex/internal/operators/flowable/l3$c;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lio/reactivex/internal/operators/flowable/a<",
        "TT;TT;>;"
    }
.end annotation


# instance fields
.field final b:J

.field final c:Ljava/util/concurrent/TimeUnit;

.field final d:Lio/reactivex/j0;

.field final e:Z


# direct methods
.method public constructor <init>(Lio/reactivex/l;JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/l<",
            "TT;>;J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            "Z)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lio/reactivex/internal/operators/flowable/a;-><init>(Lio/reactivex/l;)V

    .line 4
    iput-wide p2, p0, Lio/reactivex/internal/operators/flowable/l3;->b:J

    .line 6
    iput-object p4, p0, Lio/reactivex/internal/operators/flowable/l3;->c:Ljava/util/concurrent/TimeUnit;

    .line 8
    iput-object p5, p0, Lio/reactivex/internal/operators/flowable/l3;->d:Lio/reactivex/j0;

    .line 10
    iput-boolean p6, p0, Lio/reactivex/internal/operators/flowable/l3;->e:Z

    .line 12
    return-void
.end method


# virtual methods
.method protected subscribeActual(Lorg/reactivestreams/v;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/v<",
            "-TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v1, Lio/reactivex/subscribers/e;

    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {v1, p1, v0}, Lio/reactivex/subscribers/e;-><init>(Lorg/reactivestreams/v;Z)V

    .line 7
    iget-boolean p1, p0, Lio/reactivex/internal/operators/flowable/l3;->e:Z

    .line 9
    if-eqz p1, :cond_0

    .line 11
    iget-object p1, p0, Lio/reactivex/internal/operators/flowable/a;->a:Lio/reactivex/l;

    .line 13
    new-instance v0, Lio/reactivex/internal/operators/flowable/l3$a;

    .line 15
    iget-wide v2, p0, Lio/reactivex/internal/operators/flowable/l3;->b:J

    .line 17
    iget-object v4, p0, Lio/reactivex/internal/operators/flowable/l3;->c:Ljava/util/concurrent/TimeUnit;

    .line 19
    iget-object v5, p0, Lio/reactivex/internal/operators/flowable/l3;->d:Lio/reactivex/j0;

    .line 21
    invoke-direct/range {v0 .. v5}, Lio/reactivex/internal/operators/flowable/l3$a;-><init>(Lorg/reactivestreams/v;JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)V

    .line 24
    invoke-virtual {p1, v0}, Lio/reactivex/l;->subscribe(Lio/reactivex/q;)V

    .line 27
    return-void

    .line 28
    :cond_0
    iget-object p1, p0, Lio/reactivex/internal/operators/flowable/a;->a:Lio/reactivex/l;

    .line 30
    new-instance v0, Lio/reactivex/internal/operators/flowable/l3$b;

    .line 32
    iget-wide v2, p0, Lio/reactivex/internal/operators/flowable/l3;->b:J

    .line 34
    iget-object v4, p0, Lio/reactivex/internal/operators/flowable/l3;->c:Ljava/util/concurrent/TimeUnit;

    .line 36
    iget-object v5, p0, Lio/reactivex/internal/operators/flowable/l3;->d:Lio/reactivex/j0;

    .line 38
    invoke-direct/range {v0 .. v5}, Lio/reactivex/internal/operators/flowable/l3$c;-><init>(Lorg/reactivestreams/v;JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)V

    .line 41
    invoke-virtual {p1, v0}, Lio/reactivex/l;->subscribe(Lio/reactivex/q;)V

    .line 44
    return-void
.end method

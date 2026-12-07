.class public final Lio/reactivex/internal/operators/flowable/x3;
.super Lio/reactivex/internal/operators/flowable/a;
.source "FlowableSkipLastTimed.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/flowable/x3$a;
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

.field final e:I

.field final f:Z


# direct methods
.method public constructor <init>(Lio/reactivex/l;JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;IZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/l<",
            "TT;>;J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            "IZ)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lio/reactivex/internal/operators/flowable/a;-><init>(Lio/reactivex/l;)V

    .line 4
    iput-wide p2, p0, Lio/reactivex/internal/operators/flowable/x3;->b:J

    .line 6
    iput-object p4, p0, Lio/reactivex/internal/operators/flowable/x3;->c:Ljava/util/concurrent/TimeUnit;

    .line 8
    iput-object p5, p0, Lio/reactivex/internal/operators/flowable/x3;->d:Lio/reactivex/j0;

    .line 10
    iput p6, p0, Lio/reactivex/internal/operators/flowable/x3;->e:I

    .line 12
    iput-boolean p7, p0, Lio/reactivex/internal/operators/flowable/x3;->f:Z

    .line 14
    return-void
.end method


# virtual methods
.method protected subscribeActual(Lorg/reactivestreams/v;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/v<",
            "-TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/a;->a:Lio/reactivex/l;

    .line 3
    new-instance v1, Lio/reactivex/internal/operators/flowable/x3$a;

    .line 5
    iget-wide v3, p0, Lio/reactivex/internal/operators/flowable/x3;->b:J

    .line 7
    iget-object v5, p0, Lio/reactivex/internal/operators/flowable/x3;->c:Ljava/util/concurrent/TimeUnit;

    .line 9
    iget-object v6, p0, Lio/reactivex/internal/operators/flowable/x3;->d:Lio/reactivex/j0;

    .line 11
    iget v7, p0, Lio/reactivex/internal/operators/flowable/x3;->e:I

    .line 13
    iget-boolean v8, p0, Lio/reactivex/internal/operators/flowable/x3;->f:Z

    .line 15
    move-object v2, p1

    .line 16
    invoke-direct/range {v1 .. v8}, Lio/reactivex/internal/operators/flowable/x3$a;-><init>(Lorg/reactivestreams/v;JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;IZ)V

    .line 19
    invoke-virtual {v0, v1}, Lio/reactivex/l;->subscribe(Lio/reactivex/q;)V

    .line 22
    return-void
.end method

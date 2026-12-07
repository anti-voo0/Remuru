.class public final Lio/reactivex/internal/operators/flowable/m2;
.super Lio/reactivex/internal/operators/flowable/a;
.source "FlowableOnBackpressureBufferStrategy.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/flowable/m2$b;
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

.field final c:Lqb/a;

.field final d:Lio/reactivex/a;


# direct methods
.method public constructor <init>(Lio/reactivex/l;JLqb/a;Lio/reactivex/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/l<",
            "TT;>;J",
            "Lqb/a;",
            "Lio/reactivex/a;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lio/reactivex/internal/operators/flowable/a;-><init>(Lio/reactivex/l;)V

    .line 4
    iput-wide p2, p0, Lio/reactivex/internal/operators/flowable/m2;->b:J

    .line 6
    iput-object p4, p0, Lio/reactivex/internal/operators/flowable/m2;->c:Lqb/a;

    .line 8
    iput-object p5, p0, Lio/reactivex/internal/operators/flowable/m2;->d:Lio/reactivex/a;

    .line 10
    return-void
.end method


# virtual methods
.method protected subscribeActual(Lorg/reactivestreams/v;)V
    .locals 7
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
    new-instance v1, Lio/reactivex/internal/operators/flowable/m2$b;

    .line 5
    iget-object v3, p0, Lio/reactivex/internal/operators/flowable/m2;->c:Lqb/a;

    .line 7
    iget-object v4, p0, Lio/reactivex/internal/operators/flowable/m2;->d:Lio/reactivex/a;

    .line 9
    iget-wide v5, p0, Lio/reactivex/internal/operators/flowable/m2;->b:J

    .line 11
    move-object v2, p1

    .line 12
    invoke-direct/range {v1 .. v6}, Lio/reactivex/internal/operators/flowable/m2$b;-><init>(Lorg/reactivestreams/v;Lqb/a;Lio/reactivex/a;J)V

    .line 15
    invoke-virtual {v0, v1}, Lio/reactivex/l;->subscribe(Lio/reactivex/q;)V

    .line 18
    return-void
.end method

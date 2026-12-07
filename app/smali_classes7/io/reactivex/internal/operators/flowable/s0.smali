.class public final Lio/reactivex/internal/operators/flowable/s0;
.super Lio/reactivex/internal/operators/flowable/a;
.source "FlowableDoOnEach.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/flowable/s0$a;,
        Lio/reactivex/internal/operators/flowable/s0$b;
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
.field final b:Lqb/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/g<",
            "-TT;>;"
        }
    .end annotation
.end field

.field final c:Lqb/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/g<",
            "-",
            "Ljava/lang/Throwable;",
            ">;"
        }
    .end annotation
.end field

.field final d:Lqb/a;

.field final e:Lqb/a;


# direct methods
.method public constructor <init>(Lio/reactivex/l;Lqb/g;Lqb/g;Lqb/a;Lqb/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/l<",
            "TT;>;",
            "Lqb/g<",
            "-TT;>;",
            "Lqb/g<",
            "-",
            "Ljava/lang/Throwable;",
            ">;",
            "Lqb/a;",
            "Lqb/a;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lio/reactivex/internal/operators/flowable/a;-><init>(Lio/reactivex/l;)V

    .line 4
    iput-object p2, p0, Lio/reactivex/internal/operators/flowable/s0;->b:Lqb/g;

    .line 6
    iput-object p3, p0, Lio/reactivex/internal/operators/flowable/s0;->c:Lqb/g;

    .line 8
    iput-object p4, p0, Lio/reactivex/internal/operators/flowable/s0;->d:Lqb/a;

    .line 10
    iput-object p5, p0, Lio/reactivex/internal/operators/flowable/s0;->e:Lqb/a;

    .line 12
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
    instance-of v0, p1, Lrb/a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/a;->a:Lio/reactivex/l;

    .line 7
    new-instance v1, Lio/reactivex/internal/operators/flowable/s0$a;

    .line 9
    move-object v2, p1

    .line 10
    check-cast v2, Lrb/a;

    .line 12
    iget-object v3, p0, Lio/reactivex/internal/operators/flowable/s0;->b:Lqb/g;

    .line 14
    iget-object v4, p0, Lio/reactivex/internal/operators/flowable/s0;->c:Lqb/g;

    .line 16
    iget-object v5, p0, Lio/reactivex/internal/operators/flowable/s0;->d:Lqb/a;

    .line 18
    iget-object v6, p0, Lio/reactivex/internal/operators/flowable/s0;->e:Lqb/a;

    .line 20
    invoke-direct/range {v1 .. v6}, Lio/reactivex/internal/operators/flowable/s0$a;-><init>(Lrb/a;Lqb/g;Lqb/g;Lqb/a;Lqb/a;)V

    .line 23
    invoke-virtual {v0, v1}, Lio/reactivex/l;->subscribe(Lio/reactivex/q;)V

    .line 26
    return-void

    .line 27
    :cond_0
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/a;->a:Lio/reactivex/l;

    .line 29
    new-instance v1, Lio/reactivex/internal/operators/flowable/s0$b;

    .line 31
    iget-object v3, p0, Lio/reactivex/internal/operators/flowable/s0;->b:Lqb/g;

    .line 33
    iget-object v4, p0, Lio/reactivex/internal/operators/flowable/s0;->c:Lqb/g;

    .line 35
    iget-object v5, p0, Lio/reactivex/internal/operators/flowable/s0;->d:Lqb/a;

    .line 37
    iget-object v6, p0, Lio/reactivex/internal/operators/flowable/s0;->e:Lqb/a;

    .line 39
    move-object v2, p1

    .line 40
    invoke-direct/range {v1 .. v6}, Lio/reactivex/internal/operators/flowable/s0$b;-><init>(Lorg/reactivestreams/v;Lqb/g;Lqb/g;Lqb/a;Lqb/a;)V

    .line 43
    invoke-virtual {v0, v1}, Lio/reactivex/l;->subscribe(Lio/reactivex/q;)V

    .line 46
    return-void
.end method

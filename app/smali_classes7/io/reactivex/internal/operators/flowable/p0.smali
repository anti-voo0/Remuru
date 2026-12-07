.class public final Lio/reactivex/internal/operators/flowable/p0;
.super Lio/reactivex/internal/operators/flowable/a;
.source "FlowableDistinctUntilChanged.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/flowable/p0$a;,
        Lio/reactivex/internal/operators/flowable/p0$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "K:",
        "Ljava/lang/Object;",
        ">",
        "Lio/reactivex/internal/operators/flowable/a<",
        "TT;TT;>;"
    }
.end annotation


# instance fields
.field final b:Lqb/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/o<",
            "-TT;TK;>;"
        }
    .end annotation
.end field

.field final c:Lqb/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/d<",
            "-TK;-TK;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lio/reactivex/l;Lqb/o;Lqb/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/l<",
            "TT;>;",
            "Lqb/o<",
            "-TT;TK;>;",
            "Lqb/d<",
            "-TK;-TK;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lio/reactivex/internal/operators/flowable/a;-><init>(Lio/reactivex/l;)V

    .line 4
    iput-object p2, p0, Lio/reactivex/internal/operators/flowable/p0;->b:Lqb/o;

    .line 6
    iput-object p3, p0, Lio/reactivex/internal/operators/flowable/p0;->c:Lqb/d;

    .line 8
    return-void
.end method


# virtual methods
.method protected subscribeActual(Lorg/reactivestreams/v;)V
    .locals 4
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
    check-cast p1, Lrb/a;

    .line 7
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/a;->a:Lio/reactivex/l;

    .line 9
    new-instance v1, Lio/reactivex/internal/operators/flowable/p0$a;

    .line 11
    iget-object v2, p0, Lio/reactivex/internal/operators/flowable/p0;->b:Lqb/o;

    .line 13
    iget-object v3, p0, Lio/reactivex/internal/operators/flowable/p0;->c:Lqb/d;

    .line 15
    invoke-direct {v1, p1, v2, v3}, Lio/reactivex/internal/operators/flowable/p0$a;-><init>(Lrb/a;Lqb/o;Lqb/d;)V

    .line 18
    invoke-virtual {v0, v1}, Lio/reactivex/l;->subscribe(Lio/reactivex/q;)V

    .line 21
    return-void

    .line 22
    :cond_0
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/a;->a:Lio/reactivex/l;

    .line 24
    new-instance v1, Lio/reactivex/internal/operators/flowable/p0$b;

    .line 26
    iget-object v2, p0, Lio/reactivex/internal/operators/flowable/p0;->b:Lqb/o;

    .line 28
    iget-object v3, p0, Lio/reactivex/internal/operators/flowable/p0;->c:Lqb/d;

    .line 30
    invoke-direct {v1, p1, v2, v3}, Lio/reactivex/internal/operators/flowable/p0$b;-><init>(Lorg/reactivestreams/v;Lqb/o;Lqb/d;)V

    .line 33
    invoke-virtual {v0, v1}, Lio/reactivex/l;->subscribe(Lio/reactivex/q;)V

    .line 36
    return-void
.end method

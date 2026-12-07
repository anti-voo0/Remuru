.class public final Lio/reactivex/internal/operators/flowable/k2;
.super Lio/reactivex/internal/operators/flowable/a;
.source "FlowableObserveOn.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/flowable/k2$b;,
        Lio/reactivex/internal/operators/flowable/k2$c;,
        Lio/reactivex/internal/operators/flowable/k2$a;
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
.field final b:Lio/reactivex/j0;

.field final c:Z

.field final d:I


# direct methods
.method public constructor <init>(Lio/reactivex/l;Lio/reactivex/j0;ZI)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/l<",
            "TT;>;",
            "Lio/reactivex/j0;",
            "ZI)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lio/reactivex/internal/operators/flowable/a;-><init>(Lio/reactivex/l;)V

    .line 4
    iput-object p2, p0, Lio/reactivex/internal/operators/flowable/k2;->b:Lio/reactivex/j0;

    .line 6
    iput-boolean p3, p0, Lio/reactivex/internal/operators/flowable/k2;->c:Z

    .line 8
    iput p4, p0, Lio/reactivex/internal/operators/flowable/k2;->d:I

    .line 10
    return-void
.end method


# virtual methods
.method public subscribeActual(Lorg/reactivestreams/v;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/v<",
            "-TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/k2;->b:Lio/reactivex/j0;

    .line 3
    invoke-virtual {v0}, Lio/reactivex/j0;->d()Lio/reactivex/j0$c;

    .line 6
    move-result-object v0

    .line 7
    instance-of v1, p1, Lrb/a;

    .line 9
    if-eqz v1, :cond_0

    .line 11
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/a;->a:Lio/reactivex/l;

    .line 13
    new-instance v2, Lio/reactivex/internal/operators/flowable/k2$b;

    .line 15
    check-cast p1, Lrb/a;

    .line 17
    iget-boolean v3, p0, Lio/reactivex/internal/operators/flowable/k2;->c:Z

    .line 19
    iget v4, p0, Lio/reactivex/internal/operators/flowable/k2;->d:I

    .line 21
    invoke-direct {v2, p1, v0, v3, v4}, Lio/reactivex/internal/operators/flowable/k2$b;-><init>(Lrb/a;Lio/reactivex/j0$c;ZI)V

    .line 24
    invoke-virtual {v1, v2}, Lio/reactivex/l;->subscribe(Lio/reactivex/q;)V

    .line 27
    return-void

    .line 28
    :cond_0
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/a;->a:Lio/reactivex/l;

    .line 30
    new-instance v2, Lio/reactivex/internal/operators/flowable/k2$c;

    .line 32
    iget-boolean v3, p0, Lio/reactivex/internal/operators/flowable/k2;->c:Z

    .line 34
    iget v4, p0, Lio/reactivex/internal/operators/flowable/k2;->d:I

    .line 36
    invoke-direct {v2, p1, v0, v3, v4}, Lio/reactivex/internal/operators/flowable/k2$c;-><init>(Lorg/reactivestreams/v;Lio/reactivex/j0$c;ZI)V

    .line 39
    invoke-virtual {v1, v2}, Lio/reactivex/l;->subscribe(Lio/reactivex/q;)V

    .line 42
    return-void
.end method

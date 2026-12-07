.class public final Lio/reactivex/internal/operators/flowable/e1;
.super Lio/reactivex/l;
.source "FlowableFlatMapPublisher.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "U:",
        "Ljava/lang/Object;",
        ">",
        "Lio/reactivex/l<",
        "TU;>;"
    }
.end annotation


# instance fields
.field final a:Lorg/reactivestreams/u;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lorg/reactivestreams/u<",
            "TT;>;"
        }
    .end annotation
.end field

.field final b:Lqb/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/o<",
            "-TT;+",
            "Lorg/reactivestreams/u<",
            "+TU;>;>;"
        }
    .end annotation
.end field

.field final c:Z

.field final d:I

.field final e:I


# direct methods
.method public constructor <init>(Lorg/reactivestreams/u;Lqb/o;ZII)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/u<",
            "TT;>;",
            "Lqb/o<",
            "-TT;+",
            "Lorg/reactivestreams/u<",
            "+TU;>;>;ZII)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lio/reactivex/l;-><init>()V

    .line 4
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/e1;->a:Lorg/reactivestreams/u;

    .line 6
    iput-object p2, p0, Lio/reactivex/internal/operators/flowable/e1;->b:Lqb/o;

    .line 8
    iput-boolean p3, p0, Lio/reactivex/internal/operators/flowable/e1;->c:Z

    .line 10
    iput p4, p0, Lio/reactivex/internal/operators/flowable/e1;->d:I

    .line 12
    iput p5, p0, Lio/reactivex/internal/operators/flowable/e1;->e:I

    .line 14
    return-void
.end method


# virtual methods
.method protected subscribeActual(Lorg/reactivestreams/v;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/v<",
            "-TU;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/e1;->a:Lorg/reactivestreams/u;

    .line 3
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/e1;->b:Lqb/o;

    .line 5
    invoke-static {v0, p1, v1}, Lio/reactivex/internal/operators/flowable/m3;->b(Lorg/reactivestreams/u;Lorg/reactivestreams/v;Lqb/o;)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/e1;->a:Lorg/reactivestreams/u;

    .line 14
    iget-object v3, p0, Lio/reactivex/internal/operators/flowable/e1;->b:Lqb/o;

    .line 16
    iget-boolean v4, p0, Lio/reactivex/internal/operators/flowable/e1;->c:Z

    .line 18
    iget v5, p0, Lio/reactivex/internal/operators/flowable/e1;->d:I

    .line 20
    iget v6, p0, Lio/reactivex/internal/operators/flowable/e1;->e:I

    .line 22
    new-instance v1, Lio/reactivex/internal/operators/flowable/a1$b;

    .line 24
    move-object v2, p1

    .line 25
    invoke-direct/range {v1 .. v6}, Lio/reactivex/internal/operators/flowable/a1$b;-><init>(Lorg/reactivestreams/v;Lqb/o;ZII)V

    .line 28
    invoke-interface {v0, v1}, Lorg/reactivestreams/u;->subscribe(Lorg/reactivestreams/v;)V

    .line 31
    return-void
.end method

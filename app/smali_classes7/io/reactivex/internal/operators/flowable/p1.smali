.class public final Lio/reactivex/internal/operators/flowable/p1;
.super Lio/reactivex/internal/operators/flowable/a;
.source "FlowableGroupJoin.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/flowable/p1$c;,
        Lio/reactivex/internal/operators/flowable/p1$d;,
        Lio/reactivex/internal/operators/flowable/p1$a;,
        Lio/reactivex/internal/operators/flowable/p1$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T",
        "Left:Ljava/lang/Object;",
        "TRight:",
        "Ljava/lang/Object;",
        "T",
        "LeftEnd:Ljava/lang/Object;",
        "TRightEnd:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Lio/reactivex/internal/operators/flowable/a<",
        "TT",
        "Left;",
        "TR;>;"
    }
.end annotation


# instance fields
.field final b:Lorg/reactivestreams/u;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lorg/reactivestreams/u<",
            "+TTRight;>;"
        }
    .end annotation
.end field

.field final c:Lqb/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/o<",
            "-TT",
            "Left;",
            "+",
            "Lorg/reactivestreams/u<",
            "TT",
            "LeftEnd;",
            ">;>;"
        }
    .end annotation
.end field

.field final d:Lqb/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/o<",
            "-TTRight;+",
            "Lorg/reactivestreams/u<",
            "TTRightEnd;>;>;"
        }
    .end annotation
.end field

.field final e:Lqb/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/c<",
            "-TT",
            "Left;",
            "-",
            "Lio/reactivex/l<",
            "TTRight;>;+TR;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lio/reactivex/l;Lorg/reactivestreams/u;Lqb/o;Lqb/o;Lqb/c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/l<",
            "TT",
            "Left;",
            ">;",
            "Lorg/reactivestreams/u<",
            "+TTRight;>;",
            "Lqb/o<",
            "-TT",
            "Left;",
            "+",
            "Lorg/reactivestreams/u<",
            "TT",
            "LeftEnd;",
            ">;>;",
            "Lqb/o<",
            "-TTRight;+",
            "Lorg/reactivestreams/u<",
            "TTRightEnd;>;>;",
            "Lqb/c<",
            "-TT",
            "Left;",
            "-",
            "Lio/reactivex/l<",
            "TTRight;>;+TR;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lio/reactivex/internal/operators/flowable/a;-><init>(Lio/reactivex/l;)V

    .line 4
    iput-object p2, p0, Lio/reactivex/internal/operators/flowable/p1;->b:Lorg/reactivestreams/u;

    .line 6
    iput-object p3, p0, Lio/reactivex/internal/operators/flowable/p1;->c:Lqb/o;

    .line 8
    iput-object p4, p0, Lio/reactivex/internal/operators/flowable/p1;->d:Lqb/o;

    .line 10
    iput-object p5, p0, Lio/reactivex/internal/operators/flowable/p1;->e:Lqb/c;

    .line 12
    return-void
.end method


# virtual methods
.method protected subscribeActual(Lorg/reactivestreams/v;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/v<",
            "-TR;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/flowable/p1$a;

    .line 3
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/p1;->c:Lqb/o;

    .line 5
    iget-object v2, p0, Lio/reactivex/internal/operators/flowable/p1;->d:Lqb/o;

    .line 7
    iget-object v3, p0, Lio/reactivex/internal/operators/flowable/p1;->e:Lqb/c;

    .line 9
    invoke-direct {v0, p1, v1, v2, v3}, Lio/reactivex/internal/operators/flowable/p1$a;-><init>(Lorg/reactivestreams/v;Lqb/o;Lqb/o;Lqb/c;)V

    .line 12
    invoke-interface {p1, v0}, Lorg/reactivestreams/v;->onSubscribe(Lorg/reactivestreams/w;)V

    .line 15
    new-instance p1, Lio/reactivex/internal/operators/flowable/p1$d;

    .line 17
    const/4 v1, 0x1

    .line 18
    invoke-direct {p1, v0, v1}, Lio/reactivex/internal/operators/flowable/p1$d;-><init>(Lio/reactivex/internal/operators/flowable/p1$b;Z)V

    .line 21
    iget-object v1, v0, Lio/reactivex/internal/operators/flowable/p1$a;->d:Lio/reactivex/disposables/b;

    .line 23
    invoke-virtual {v1, p1}, Lio/reactivex/disposables/b;->c(Lio/reactivex/disposables/c;)Z

    .line 26
    new-instance v1, Lio/reactivex/internal/operators/flowable/p1$d;

    .line 28
    const/4 v2, 0x0

    .line 29
    invoke-direct {v1, v0, v2}, Lio/reactivex/internal/operators/flowable/p1$d;-><init>(Lio/reactivex/internal/operators/flowable/p1$b;Z)V

    .line 32
    iget-object v0, v0, Lio/reactivex/internal/operators/flowable/p1$a;->d:Lio/reactivex/disposables/b;

    .line 34
    invoke-virtual {v0, v1}, Lio/reactivex/disposables/b;->c(Lio/reactivex/disposables/c;)Z

    .line 37
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/a;->a:Lio/reactivex/l;

    .line 39
    invoke-virtual {v0, p1}, Lio/reactivex/l;->subscribe(Lio/reactivex/q;)V

    .line 42
    iget-object p1, p0, Lio/reactivex/internal/operators/flowable/p1;->b:Lorg/reactivestreams/u;

    .line 44
    invoke-interface {p1, v1}, Lorg/reactivestreams/u;->subscribe(Lorg/reactivestreams/v;)V

    .line 47
    return-void
.end method

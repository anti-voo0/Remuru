.class public final Lio/reactivex/internal/operators/flowable/y;
.super Lio/reactivex/internal/operators/flowable/a;
.source "FlowableConcatMapEager.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/flowable/y$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Lio/reactivex/internal/operators/flowable/a<",
        "TT;TR;>;"
    }
.end annotation


# instance fields
.field final b:Lqb/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/o<",
            "-TT;+",
            "Lorg/reactivestreams/u<",
            "+TR;>;>;"
        }
    .end annotation
.end field

.field final c:I

.field final d:I

.field final e:Lio/reactivex/internal/util/j;


# direct methods
.method public constructor <init>(Lio/reactivex/l;Lqb/o;IILio/reactivex/internal/util/j;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/l<",
            "TT;>;",
            "Lqb/o<",
            "-TT;+",
            "Lorg/reactivestreams/u<",
            "+TR;>;>;II",
            "Lio/reactivex/internal/util/j;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lio/reactivex/internal/operators/flowable/a;-><init>(Lio/reactivex/l;)V

    .line 4
    iput-object p2, p0, Lio/reactivex/internal/operators/flowable/y;->b:Lqb/o;

    .line 6
    iput p3, p0, Lio/reactivex/internal/operators/flowable/y;->c:I

    .line 8
    iput p4, p0, Lio/reactivex/internal/operators/flowable/y;->d:I

    .line 10
    iput-object p5, p0, Lio/reactivex/internal/operators/flowable/y;->e:Lio/reactivex/internal/util/j;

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
            "-TR;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/a;->a:Lio/reactivex/l;

    .line 3
    new-instance v1, Lio/reactivex/internal/operators/flowable/y$a;

    .line 5
    iget-object v3, p0, Lio/reactivex/internal/operators/flowable/y;->b:Lqb/o;

    .line 7
    iget v4, p0, Lio/reactivex/internal/operators/flowable/y;->c:I

    .line 9
    iget v5, p0, Lio/reactivex/internal/operators/flowable/y;->d:I

    .line 11
    iget-object v6, p0, Lio/reactivex/internal/operators/flowable/y;->e:Lio/reactivex/internal/util/j;

    .line 13
    move-object v2, p1

    .line 14
    invoke-direct/range {v1 .. v6}, Lio/reactivex/internal/operators/flowable/y$a;-><init>(Lorg/reactivestreams/v;Lqb/o;IILio/reactivex/internal/util/j;)V

    .line 17
    invoke-virtual {v0, v1}, Lio/reactivex/l;->subscribe(Lio/reactivex/q;)V

    .line 20
    return-void
.end method

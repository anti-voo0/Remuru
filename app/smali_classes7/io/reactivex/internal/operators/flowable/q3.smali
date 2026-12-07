.class public final Lio/reactivex/internal/operators/flowable/q3;
.super Lio/reactivex/k0;
.source "FlowableSequenceEqualSingle.java"

# interfaces
.implements Lrb/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/flowable/q3$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lio/reactivex/k0<",
        "Ljava/lang/Boolean;",
        ">;",
        "Lrb/b<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field final a:Lorg/reactivestreams/u;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lorg/reactivestreams/u<",
            "+TT;>;"
        }
    .end annotation
.end field

.field final b:Lorg/reactivestreams/u;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lorg/reactivestreams/u<",
            "+TT;>;"
        }
    .end annotation
.end field

.field final c:Lqb/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/d<",
            "-TT;-TT;>;"
        }
    .end annotation
.end field

.field final d:I


# direct methods
.method public constructor <init>(Lorg/reactivestreams/u;Lorg/reactivestreams/u;Lqb/d;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/u<",
            "+TT;>;",
            "Lorg/reactivestreams/u<",
            "+TT;>;",
            "Lqb/d<",
            "-TT;-TT;>;I)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lio/reactivex/k0;-><init>()V

    .line 4
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/q3;->a:Lorg/reactivestreams/u;

    .line 6
    iput-object p2, p0, Lio/reactivex/internal/operators/flowable/q3;->b:Lorg/reactivestreams/u;

    .line 8
    iput-object p3, p0, Lio/reactivex/internal/operators/flowable/q3;->c:Lqb/d;

    .line 10
    iput p4, p0, Lio/reactivex/internal/operators/flowable/q3;->d:I

    .line 12
    return-void
.end method


# virtual methods
.method public c()Lio/reactivex/l;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lio/reactivex/l<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/flowable/p3;

    .line 3
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/q3;->a:Lorg/reactivestreams/u;

    .line 5
    iget-object v2, p0, Lio/reactivex/internal/operators/flowable/q3;->b:Lorg/reactivestreams/u;

    .line 7
    iget-object v3, p0, Lio/reactivex/internal/operators/flowable/q3;->c:Lqb/d;

    .line 9
    iget v4, p0, Lio/reactivex/internal/operators/flowable/q3;->d:I

    .line 11
    invoke-direct {v0, v1, v2, v3, v4}, Lio/reactivex/internal/operators/flowable/p3;-><init>(Lorg/reactivestreams/u;Lorg/reactivestreams/u;Lqb/d;I)V

    .line 14
    invoke-static {v0}, Lio/reactivex/plugins/a;->P(Lio/reactivex/l;)Lio/reactivex/l;

    .line 17
    move-result-object v0

    .line 18
    return-object v0
.end method

.method public subscribeActual(Lio/reactivex/n0;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/n0<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/flowable/q3$a;

    .line 3
    iget v1, p0, Lio/reactivex/internal/operators/flowable/q3;->d:I

    .line 5
    iget-object v2, p0, Lio/reactivex/internal/operators/flowable/q3;->c:Lqb/d;

    .line 7
    invoke-direct {v0, p1, v1, v2}, Lio/reactivex/internal/operators/flowable/q3$a;-><init>(Lio/reactivex/n0;ILqb/d;)V

    .line 10
    invoke-interface {p1, v0}, Lio/reactivex/n0;->onSubscribe(Lio/reactivex/disposables/c;)V

    .line 13
    iget-object p1, p0, Lio/reactivex/internal/operators/flowable/q3;->a:Lorg/reactivestreams/u;

    .line 15
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/q3;->b:Lorg/reactivestreams/u;

    .line 17
    invoke-virtual {v0, p1, v1}, Lio/reactivex/internal/operators/flowable/q3$a;->d(Lorg/reactivestreams/u;Lorg/reactivestreams/u;)V

    .line 20
    return-void
.end method

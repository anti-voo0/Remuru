.class final Lio/reactivex/internal/operators/flowable/t1$h;
.super Ljava/lang/Object;
.source "FlowableInternalHelper.java"

# interfaces
.implements Lqb/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/reactivex/internal/operators/flowable/t1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "h"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lqb/o<",
        "Lio/reactivex/l<",
        "TT;>;",
        "Lorg/reactivestreams/u<",
        "TR;>;>;"
    }
.end annotation


# instance fields
.field private final a:Lqb/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/o<",
            "-",
            "Lio/reactivex/l<",
            "TT;>;+",
            "Lorg/reactivestreams/u<",
            "TR;>;>;"
        }
    .end annotation
.end field

.field private final b:Lio/reactivex/j0;


# direct methods
.method constructor <init>(Lqb/o;Lio/reactivex/j0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/o<",
            "-",
            "Lio/reactivex/l<",
            "TT;>;+",
            "Lorg/reactivestreams/u<",
            "TR;>;>;",
            "Lio/reactivex/j0;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/t1$h;->a:Lqb/o;

    .line 6
    iput-object p2, p0, Lio/reactivex/internal/operators/flowable/t1$h;->b:Lio/reactivex/j0;

    .line 8
    return-void
.end method


# virtual methods
.method public a(Lio/reactivex/l;)Lorg/reactivestreams/u;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/l<",
            "TT;>;)",
            "Lorg/reactivestreams/u<",
            "TR;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/t1$h;->a:Lqb/o;

    .line 3
    invoke-interface {v0, p1}, Lqb/o;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    const-string v0, "The selector returned a null Publisher"

    .line 9
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    check-cast p1, Lorg/reactivestreams/u;

    .line 14
    invoke-static {p1}, Lio/reactivex/l;->fromPublisher(Lorg/reactivestreams/u;)Lio/reactivex/l;

    .line 17
    move-result-object p1

    .line 18
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/t1$h;->b:Lio/reactivex/j0;

    .line 20
    invoke-virtual {p1, v0}, Lio/reactivex/l;->observeOn(Lio/reactivex/j0;)Lio/reactivex/l;

    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method

.method public bridge synthetic apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Lio/reactivex/l;

    .line 3
    invoke-virtual {p0, p1}, Lio/reactivex/internal/operators/flowable/t1$h;->a(Lio/reactivex/l;)Lorg/reactivestreams/u;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

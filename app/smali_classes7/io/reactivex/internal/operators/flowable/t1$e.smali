.class final Lio/reactivex/internal/operators/flowable/t1$e;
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
    name = "e"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        "U:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lqb/o<",
        "TT;",
        "Lorg/reactivestreams/u<",
        "TR;>;>;"
    }
.end annotation


# instance fields
.field private final a:Lqb/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/c<",
            "-TT;-TU;+TR;>;"
        }
    .end annotation
.end field

.field private final b:Lqb/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/o<",
            "-TT;+",
            "Lorg/reactivestreams/u<",
            "+TU;>;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lqb/c;Lqb/o;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/c<",
            "-TT;-TU;+TR;>;",
            "Lqb/o<",
            "-TT;+",
            "Lorg/reactivestreams/u<",
            "+TU;>;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/t1$e;->a:Lqb/c;

    .line 6
    iput-object p2, p0, Lio/reactivex/internal/operators/flowable/t1$e;->b:Lqb/o;

    .line 8
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;)Lorg/reactivestreams/u;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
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
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/t1$e;->b:Lqb/o;

    .line 3
    invoke-interface {v0, p1}, Lqb/o;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    const-string v1, "The mapper returned a null Publisher"

    .line 9
    invoke-static {v0, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    check-cast v0, Lorg/reactivestreams/u;

    .line 14
    new-instance v1, Lio/reactivex/internal/operators/flowable/e2;

    .line 16
    new-instance v2, Lio/reactivex/internal/operators/flowable/t1$d;

    .line 18
    iget-object v3, p0, Lio/reactivex/internal/operators/flowable/t1$e;->a:Lqb/c;

    .line 20
    invoke-direct {v2, v3, p1}, Lio/reactivex/internal/operators/flowable/t1$d;-><init>(Lqb/c;Ljava/lang/Object;)V

    .line 23
    invoke-direct {v1, v0, v2}, Lio/reactivex/internal/operators/flowable/e2;-><init>(Lorg/reactivestreams/u;Lqb/o;)V

    .line 26
    return-object v1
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
    invoke-virtual {p0, p1}, Lio/reactivex/internal/operators/flowable/t1$e;->a(Ljava/lang/Object;)Lorg/reactivestreams/u;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

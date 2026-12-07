.class public final Lio/reactivex/internal/operators/mixed/h;
.super Lio/reactivex/l;
.source "FlowableSwitchMapSingle.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/mixed/h$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Lio/reactivex/l<",
        "TR;>;"
    }
.end annotation


# instance fields
.field final a:Lio/reactivex/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/l<",
            "TT;>;"
        }
    .end annotation
.end field

.field final b:Lqb/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/q0<",
            "+TR;>;>;"
        }
    .end annotation
.end field

.field final c:Z


# direct methods
.method public constructor <init>(Lio/reactivex/l;Lqb/o;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/l<",
            "TT;>;",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/q0<",
            "+TR;>;>;Z)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lio/reactivex/l;-><init>()V

    .line 4
    iput-object p1, p0, Lio/reactivex/internal/operators/mixed/h;->a:Lio/reactivex/l;

    .line 6
    iput-object p2, p0, Lio/reactivex/internal/operators/mixed/h;->b:Lqb/o;

    .line 8
    iput-boolean p3, p0, Lio/reactivex/internal/operators/mixed/h;->c:Z

    .line 10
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
    iget-object v0, p0, Lio/reactivex/internal/operators/mixed/h;->a:Lio/reactivex/l;

    .line 3
    new-instance v1, Lio/reactivex/internal/operators/mixed/h$a;

    .line 5
    iget-object v2, p0, Lio/reactivex/internal/operators/mixed/h;->b:Lqb/o;

    .line 7
    iget-boolean v3, p0, Lio/reactivex/internal/operators/mixed/h;->c:Z

    .line 9
    invoke-direct {v1, p1, v2, v3}, Lio/reactivex/internal/operators/mixed/h$a;-><init>(Lorg/reactivestreams/v;Lqb/o;Z)V

    .line 12
    invoke-virtual {v0, v1}, Lio/reactivex/l;->subscribe(Lio/reactivex/q;)V

    .line 15
    return-void
.end method

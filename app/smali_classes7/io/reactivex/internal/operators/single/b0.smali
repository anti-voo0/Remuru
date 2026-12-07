.class public final Lio/reactivex/internal/operators/single/b0;
.super Lio/reactivex/s;
.source "SingleFlatMapMaybe.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/single/b0$a;,
        Lio/reactivex/internal/operators/single/b0$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Lio/reactivex/s<",
        "TR;>;"
    }
.end annotation


# instance fields
.field final a:Lio/reactivex/q0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/q0<",
            "+TT;>;"
        }
    .end annotation
.end field

.field final b:Lqb/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/y<",
            "+TR;>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lio/reactivex/q0;Lqb/o;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/q0<",
            "+TT;>;",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/y<",
            "+TR;>;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lio/reactivex/s;-><init>()V

    .line 4
    iput-object p2, p0, Lio/reactivex/internal/operators/single/b0;->b:Lqb/o;

    .line 6
    iput-object p1, p0, Lio/reactivex/internal/operators/single/b0;->a:Lio/reactivex/q0;

    .line 8
    return-void
.end method


# virtual methods
.method protected subscribeActual(Lio/reactivex/v;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/v<",
            "-TR;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/single/b0;->a:Lio/reactivex/q0;

    .line 3
    new-instance v1, Lio/reactivex/internal/operators/single/b0$b;

    .line 5
    iget-object v2, p0, Lio/reactivex/internal/operators/single/b0;->b:Lqb/o;

    .line 7
    invoke-direct {v1, p1, v2}, Lio/reactivex/internal/operators/single/b0$b;-><init>(Lio/reactivex/v;Lqb/o;)V

    .line 10
    invoke-interface {v0, v1}, Lio/reactivex/q0;->subscribe(Lio/reactivex/n0;)V

    .line 13
    return-void
.end method

.class public final Lio/reactivex/internal/operators/mixed/q;
.super Lio/reactivex/b0;
.source "ObservableSwitchMapSingle.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/mixed/q$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Lio/reactivex/b0<",
        "TR;>;"
    }
.end annotation


# instance fields
.field final a:Lio/reactivex/b0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/b0<",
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
.method public constructor <init>(Lio/reactivex/b0;Lqb/o;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/b0<",
            "TT;>;",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/q0<",
            "+TR;>;>;Z)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lio/reactivex/b0;-><init>()V

    .line 4
    iput-object p1, p0, Lio/reactivex/internal/operators/mixed/q;->a:Lio/reactivex/b0;

    .line 6
    iput-object p2, p0, Lio/reactivex/internal/operators/mixed/q;->b:Lqb/o;

    .line 8
    iput-boolean p3, p0, Lio/reactivex/internal/operators/mixed/q;->c:Z

    .line 10
    return-void
.end method


# virtual methods
.method protected H5(Lio/reactivex/i0;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/i0<",
            "-TR;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/mixed/q;->a:Lio/reactivex/b0;

    .line 3
    iget-object v1, p0, Lio/reactivex/internal/operators/mixed/q;->b:Lqb/o;

    .line 5
    invoke-static {v0, v1, p1}, Lio/reactivex/internal/operators/mixed/r;->c(Ljava/lang/Object;Lqb/o;Lio/reactivex/i0;)Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    iget-object v0, p0, Lio/reactivex/internal/operators/mixed/q;->a:Lio/reactivex/b0;

    .line 13
    new-instance v1, Lio/reactivex/internal/operators/mixed/q$a;

    .line 15
    iget-object v2, p0, Lio/reactivex/internal/operators/mixed/q;->b:Lqb/o;

    .line 17
    iget-boolean v3, p0, Lio/reactivex/internal/operators/mixed/q;->c:Z

    .line 19
    invoke-direct {v1, p1, v2, v3}, Lio/reactivex/internal/operators/mixed/q$a;-><init>(Lio/reactivex/i0;Lqb/o;Z)V

    .line 22
    invoke-virtual {v0, v1}, Lio/reactivex/b0;->b(Lio/reactivex/i0;)V

    .line 25
    :cond_0
    return-void
.end method

.class public final Lio/reactivex/internal/operators/observable/j1;
.super Lio/reactivex/internal/operators/observable/a;
.source "ObservableGroupBy.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/observable/j1$c;,
        Lio/reactivex/internal/operators/observable/j1$b;,
        Lio/reactivex/internal/operators/observable/j1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "K:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "Lio/reactivex/internal/operators/observable/a<",
        "TT;",
        "Lio/reactivex/observables/b<",
        "TK;TV;>;>;"
    }
.end annotation


# instance fields
.field final b:Lqb/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/o<",
            "-TT;+TK;>;"
        }
    .end annotation
.end field

.field final c:Lqb/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/o<",
            "-TT;+TV;>;"
        }
    .end annotation
.end field

.field final d:I

.field final e:Z


# direct methods
.method public constructor <init>(Lio/reactivex/g0;Lqb/o;Lqb/o;IZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/g0<",
            "TT;>;",
            "Lqb/o<",
            "-TT;+TK;>;",
            "Lqb/o<",
            "-TT;+TV;>;IZ)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lio/reactivex/internal/operators/observable/a;-><init>(Lio/reactivex/g0;)V

    .line 4
    iput-object p2, p0, Lio/reactivex/internal/operators/observable/j1;->b:Lqb/o;

    .line 6
    iput-object p3, p0, Lio/reactivex/internal/operators/observable/j1;->c:Lqb/o;

    .line 8
    iput p4, p0, Lio/reactivex/internal/operators/observable/j1;->d:I

    .line 10
    iput-boolean p5, p0, Lio/reactivex/internal/operators/observable/j1;->e:Z

    .line 12
    return-void
.end method


# virtual methods
.method public H5(Lio/reactivex/i0;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/i0<",
            "-",
            "Lio/reactivex/observables/b<",
            "TK;TV;>;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/a;->a:Lio/reactivex/g0;

    .line 3
    new-instance v1, Lio/reactivex/internal/operators/observable/j1$a;

    .line 5
    iget-object v3, p0, Lio/reactivex/internal/operators/observable/j1;->b:Lqb/o;

    .line 7
    iget-object v4, p0, Lio/reactivex/internal/operators/observable/j1;->c:Lqb/o;

    .line 9
    iget v5, p0, Lio/reactivex/internal/operators/observable/j1;->d:I

    .line 11
    iget-boolean v6, p0, Lio/reactivex/internal/operators/observable/j1;->e:Z

    .line 13
    move-object v2, p1

    .line 14
    invoke-direct/range {v1 .. v6}, Lio/reactivex/internal/operators/observable/j1$a;-><init>(Lio/reactivex/i0;Lqb/o;Lqb/o;IZ)V

    .line 17
    invoke-interface {v0, v1}, Lio/reactivex/g0;->b(Lio/reactivex/i0;)V

    .line 20
    return-void
.end method

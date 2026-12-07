.class public final Lio/reactivex/internal/operators/observable/o0;
.super Lio/reactivex/internal/operators/observable/a;
.source "ObservableDoOnEach.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/observable/o0$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lio/reactivex/internal/operators/observable/a<",
        "TT;TT;>;"
    }
.end annotation


# instance fields
.field final b:Lqb/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/g<",
            "-TT;>;"
        }
    .end annotation
.end field

.field final c:Lqb/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/g<",
            "-",
            "Ljava/lang/Throwable;",
            ">;"
        }
    .end annotation
.end field

.field final d:Lqb/a;

.field final e:Lqb/a;


# direct methods
.method public constructor <init>(Lio/reactivex/g0;Lqb/g;Lqb/g;Lqb/a;Lqb/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/g0<",
            "TT;>;",
            "Lqb/g<",
            "-TT;>;",
            "Lqb/g<",
            "-",
            "Ljava/lang/Throwable;",
            ">;",
            "Lqb/a;",
            "Lqb/a;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lio/reactivex/internal/operators/observable/a;-><init>(Lio/reactivex/g0;)V

    .line 4
    iput-object p2, p0, Lio/reactivex/internal/operators/observable/o0;->b:Lqb/g;

    .line 6
    iput-object p3, p0, Lio/reactivex/internal/operators/observable/o0;->c:Lqb/g;

    .line 8
    iput-object p4, p0, Lio/reactivex/internal/operators/observable/o0;->d:Lqb/a;

    .line 10
    iput-object p5, p0, Lio/reactivex/internal/operators/observable/o0;->e:Lqb/a;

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
            "-TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/a;->a:Lio/reactivex/g0;

    .line 3
    new-instance v1, Lio/reactivex/internal/operators/observable/o0$a;

    .line 5
    iget-object v3, p0, Lio/reactivex/internal/operators/observable/o0;->b:Lqb/g;

    .line 7
    iget-object v4, p0, Lio/reactivex/internal/operators/observable/o0;->c:Lqb/g;

    .line 9
    iget-object v5, p0, Lio/reactivex/internal/operators/observable/o0;->d:Lqb/a;

    .line 11
    iget-object v6, p0, Lio/reactivex/internal/operators/observable/o0;->e:Lqb/a;

    .line 13
    move-object v2, p1

    .line 14
    invoke-direct/range {v1 .. v6}, Lio/reactivex/internal/operators/observable/o0$a;-><init>(Lio/reactivex/i0;Lqb/g;Lqb/g;Lqb/a;Lqb/a;)V

    .line 17
    invoke-interface {v0, v1}, Lio/reactivex/g0;->b(Lio/reactivex/i0;)V

    .line 20
    return-void
.end method

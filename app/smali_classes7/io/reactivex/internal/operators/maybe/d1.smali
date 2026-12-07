.class public final Lio/reactivex/internal/operators/maybe/d1;
.super Lio/reactivex/internal/operators/maybe/a;
.source "MaybePeek.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/maybe/d1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lio/reactivex/internal/operators/maybe/a<",
        "TT;TT;>;"
    }
.end annotation


# instance fields
.field final b:Lqb/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/g<",
            "-",
            "Lio/reactivex/disposables/c;",
            ">;"
        }
    .end annotation
.end field

.field final c:Lqb/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/g<",
            "-TT;>;"
        }
    .end annotation
.end field

.field final d:Lqb/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/g<",
            "-",
            "Ljava/lang/Throwable;",
            ">;"
        }
    .end annotation
.end field

.field final e:Lqb/a;

.field final f:Lqb/a;

.field final g:Lqb/a;


# direct methods
.method public constructor <init>(Lio/reactivex/y;Lqb/g;Lqb/g;Lqb/g;Lqb/a;Lqb/a;Lqb/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/y<",
            "TT;>;",
            "Lqb/g<",
            "-",
            "Lio/reactivex/disposables/c;",
            ">;",
            "Lqb/g<",
            "-TT;>;",
            "Lqb/g<",
            "-",
            "Ljava/lang/Throwable;",
            ">;",
            "Lqb/a;",
            "Lqb/a;",
            "Lqb/a;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lio/reactivex/internal/operators/maybe/a;-><init>(Lio/reactivex/y;)V

    .line 4
    iput-object p2, p0, Lio/reactivex/internal/operators/maybe/d1;->b:Lqb/g;

    .line 6
    iput-object p3, p0, Lio/reactivex/internal/operators/maybe/d1;->c:Lqb/g;

    .line 8
    iput-object p4, p0, Lio/reactivex/internal/operators/maybe/d1;->d:Lqb/g;

    .line 10
    iput-object p5, p0, Lio/reactivex/internal/operators/maybe/d1;->e:Lqb/a;

    .line 12
    iput-object p6, p0, Lio/reactivex/internal/operators/maybe/d1;->f:Lqb/a;

    .line 14
    iput-object p7, p0, Lio/reactivex/internal/operators/maybe/d1;->g:Lqb/a;

    .line 16
    return-void
.end method


# virtual methods
.method protected subscribeActual(Lio/reactivex/v;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/v<",
            "-TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/maybe/a;->a:Lio/reactivex/y;

    .line 3
    new-instance v1, Lio/reactivex/internal/operators/maybe/d1$a;

    .line 5
    invoke-direct {v1, p1, p0}, Lio/reactivex/internal/operators/maybe/d1$a;-><init>(Lio/reactivex/v;Lio/reactivex/internal/operators/maybe/d1;)V

    .line 8
    invoke-interface {v0, v1}, Lio/reactivex/y;->subscribe(Lio/reactivex/v;)V

    .line 11
    return-void
.end method

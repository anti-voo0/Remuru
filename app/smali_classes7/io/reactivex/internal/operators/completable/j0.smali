.class public final Lio/reactivex/internal/operators/completable/j0;
.super Lio/reactivex/c;
.source "CompletableResumeNext.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/completable/j0$a;
    }
.end annotation


# instance fields
.field final a:Lio/reactivex/i;

.field final b:Lqb/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/o<",
            "-",
            "Ljava/lang/Throwable;",
            "+",
            "Lio/reactivex/i;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lio/reactivex/i;Lqb/o;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/i;",
            "Lqb/o<",
            "-",
            "Ljava/lang/Throwable;",
            "+",
            "Lio/reactivex/i;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lio/reactivex/c;-><init>()V

    .line 4
    iput-object p1, p0, Lio/reactivex/internal/operators/completable/j0;->a:Lio/reactivex/i;

    .line 6
    iput-object p2, p0, Lio/reactivex/internal/operators/completable/j0;->b:Lqb/o;

    .line 8
    return-void
.end method


# virtual methods
.method protected subscribeActual(Lio/reactivex/f;)V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/completable/j0$a;

    .line 3
    iget-object v1, p0, Lio/reactivex/internal/operators/completable/j0;->b:Lqb/o;

    .line 5
    invoke-direct {v0, p1, v1}, Lio/reactivex/internal/operators/completable/j0$a;-><init>(Lio/reactivex/f;Lqb/o;)V

    .line 8
    invoke-interface {p1, v0}, Lio/reactivex/f;->onSubscribe(Lio/reactivex/disposables/c;)V

    .line 11
    iget-object p1, p0, Lio/reactivex/internal/operators/completable/j0;->a:Lio/reactivex/i;

    .line 13
    invoke-interface {p1, v0}, Lio/reactivex/i;->subscribe(Lio/reactivex/f;)V

    .line 16
    return-void
.end method

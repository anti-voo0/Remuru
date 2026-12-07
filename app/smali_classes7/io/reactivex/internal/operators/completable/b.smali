.class public final Lio/reactivex/internal/operators/completable/b;
.super Lio/reactivex/c;
.source "CompletableAndThenCompletable.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/completable/b$a;,
        Lio/reactivex/internal/operators/completable/b$b;
    }
.end annotation


# instance fields
.field final a:Lio/reactivex/i;

.field final b:Lio/reactivex/i;


# direct methods
.method public constructor <init>(Lio/reactivex/i;Lio/reactivex/i;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lio/reactivex/c;-><init>()V

    .line 4
    iput-object p1, p0, Lio/reactivex/internal/operators/completable/b;->a:Lio/reactivex/i;

    .line 6
    iput-object p2, p0, Lio/reactivex/internal/operators/completable/b;->b:Lio/reactivex/i;

    .line 8
    return-void
.end method


# virtual methods
.method protected subscribeActual(Lio/reactivex/f;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/completable/b;->a:Lio/reactivex/i;

    .line 3
    new-instance v1, Lio/reactivex/internal/operators/completable/b$b;

    .line 5
    iget-object v2, p0, Lio/reactivex/internal/operators/completable/b;->b:Lio/reactivex/i;

    .line 7
    invoke-direct {v1, p1, v2}, Lio/reactivex/internal/operators/completable/b$b;-><init>(Lio/reactivex/f;Lio/reactivex/i;)V

    .line 10
    invoke-interface {v0, v1}, Lio/reactivex/i;->subscribe(Lio/reactivex/f;)V

    .line 13
    return-void
.end method

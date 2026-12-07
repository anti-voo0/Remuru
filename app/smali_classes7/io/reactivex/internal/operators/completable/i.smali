.class public final Lio/reactivex/internal/operators/completable/i;
.super Lio/reactivex/c;
.source "CompletableDelay.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/completable/i$a;
    }
.end annotation


# instance fields
.field final a:Lio/reactivex/i;

.field final b:J

.field final c:Ljava/util/concurrent/TimeUnit;

.field final d:Lio/reactivex/j0;

.field final e:Z


# direct methods
.method public constructor <init>(Lio/reactivex/i;JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lio/reactivex/c;-><init>()V

    .line 4
    iput-object p1, p0, Lio/reactivex/internal/operators/completable/i;->a:Lio/reactivex/i;

    .line 6
    iput-wide p2, p0, Lio/reactivex/internal/operators/completable/i;->b:J

    .line 8
    iput-object p4, p0, Lio/reactivex/internal/operators/completable/i;->c:Ljava/util/concurrent/TimeUnit;

    .line 10
    iput-object p5, p0, Lio/reactivex/internal/operators/completable/i;->d:Lio/reactivex/j0;

    .line 12
    iput-boolean p6, p0, Lio/reactivex/internal/operators/completable/i;->e:Z

    .line 14
    return-void
.end method


# virtual methods
.method protected subscribeActual(Lio/reactivex/f;)V
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/completable/i;->a:Lio/reactivex/i;

    .line 3
    new-instance v1, Lio/reactivex/internal/operators/completable/i$a;

    .line 5
    iget-wide v3, p0, Lio/reactivex/internal/operators/completable/i;->b:J

    .line 7
    iget-object v5, p0, Lio/reactivex/internal/operators/completable/i;->c:Ljava/util/concurrent/TimeUnit;

    .line 9
    iget-object v6, p0, Lio/reactivex/internal/operators/completable/i;->d:Lio/reactivex/j0;

    .line 11
    iget-boolean v7, p0, Lio/reactivex/internal/operators/completable/i;->e:Z

    .line 13
    move-object v2, p1

    .line 14
    invoke-direct/range {v1 .. v7}, Lio/reactivex/internal/operators/completable/i$a;-><init>(Lio/reactivex/f;JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;Z)V

    .line 17
    invoke-interface {v0, v1}, Lio/reactivex/i;->subscribe(Lio/reactivex/f;)V

    .line 20
    return-void
.end method

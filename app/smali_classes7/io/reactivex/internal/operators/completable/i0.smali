.class public final Lio/reactivex/internal/operators/completable/i0;
.super Lio/reactivex/c;
.source "CompletablePeek.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/completable/i0$a;
    }
.end annotation


# instance fields
.field final a:Lio/reactivex/i;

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
            "-",
            "Ljava/lang/Throwable;",
            ">;"
        }
    .end annotation
.end field

.field final d:Lqb/a;

.field final e:Lqb/a;

.field final f:Lqb/a;

.field final g:Lqb/a;


# direct methods
.method public constructor <init>(Lio/reactivex/i;Lqb/g;Lqb/g;Lqb/a;Lqb/a;Lqb/a;Lqb/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/i;",
            "Lqb/g<",
            "-",
            "Lio/reactivex/disposables/c;",
            ">;",
            "Lqb/g<",
            "-",
            "Ljava/lang/Throwable;",
            ">;",
            "Lqb/a;",
            "Lqb/a;",
            "Lqb/a;",
            "Lqb/a;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lio/reactivex/c;-><init>()V

    .line 4
    iput-object p1, p0, Lio/reactivex/internal/operators/completable/i0;->a:Lio/reactivex/i;

    .line 6
    iput-object p2, p0, Lio/reactivex/internal/operators/completable/i0;->b:Lqb/g;

    .line 8
    iput-object p3, p0, Lio/reactivex/internal/operators/completable/i0;->c:Lqb/g;

    .line 10
    iput-object p4, p0, Lio/reactivex/internal/operators/completable/i0;->d:Lqb/a;

    .line 12
    iput-object p5, p0, Lio/reactivex/internal/operators/completable/i0;->e:Lqb/a;

    .line 14
    iput-object p6, p0, Lio/reactivex/internal/operators/completable/i0;->f:Lqb/a;

    .line 16
    iput-object p7, p0, Lio/reactivex/internal/operators/completable/i0;->g:Lqb/a;

    .line 18
    return-void
.end method


# virtual methods
.method protected subscribeActual(Lio/reactivex/f;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/completable/i0;->a:Lio/reactivex/i;

    .line 3
    new-instance v1, Lio/reactivex/internal/operators/completable/i0$a;

    .line 5
    invoke-direct {v1, p0, p1}, Lio/reactivex/internal/operators/completable/i0$a;-><init>(Lio/reactivex/internal/operators/completable/i0;Lio/reactivex/f;)V

    .line 8
    invoke-interface {v0, v1}, Lio/reactivex/i;->subscribe(Lio/reactivex/f;)V

    .line 11
    return-void
.end method

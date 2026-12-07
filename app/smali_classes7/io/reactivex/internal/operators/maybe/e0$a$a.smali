.class final Lio/reactivex/internal/operators/maybe/e0$a$a;
.super Ljava/lang/Object;
.source "MaybeFlatMapNotification.java"

# interfaces
.implements Lio/reactivex/v;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/reactivex/internal/operators/maybe/e0$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x10
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lio/reactivex/v<",
        "TR;>;"
    }
.end annotation


# instance fields
.field final synthetic a:Lio/reactivex/internal/operators/maybe/e0$a;


# direct methods
.method constructor <init>(Lio/reactivex/internal/operators/maybe/e0$a;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lio/reactivex/internal/operators/maybe/e0$a$a;->a:Lio/reactivex/internal/operators/maybe/e0$a;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public onComplete()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/maybe/e0$a$a;->a:Lio/reactivex/internal/operators/maybe/e0$a;

    .line 3
    iget-object v0, v0, Lio/reactivex/internal/operators/maybe/e0$a;->a:Lio/reactivex/v;

    .line 5
    invoke-interface {v0}, Lio/reactivex/v;->onComplete()V

    .line 8
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/maybe/e0$a$a;->a:Lio/reactivex/internal/operators/maybe/e0$a;

    .line 3
    iget-object v0, v0, Lio/reactivex/internal/operators/maybe/e0$a;->a:Lio/reactivex/v;

    .line 5
    invoke-interface {v0, p1}, Lio/reactivex/v;->onError(Ljava/lang/Throwable;)V

    .line 8
    return-void
.end method

.method public onSubscribe(Lio/reactivex/disposables/c;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/maybe/e0$a$a;->a:Lio/reactivex/internal/operators/maybe/e0$a;

    .line 3
    invoke-static {v0, p1}, Lio/reactivex/internal/disposables/d;->f(Ljava/util/concurrent/atomic/AtomicReference;Lio/reactivex/disposables/c;)Z

    .line 6
    return-void
.end method

.method public onSuccess(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TR;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/maybe/e0$a$a;->a:Lio/reactivex/internal/operators/maybe/e0$a;

    .line 3
    iget-object v0, v0, Lio/reactivex/internal/operators/maybe/e0$a;->a:Lio/reactivex/v;

    .line 5
    invoke-interface {v0, p1}, Lio/reactivex/v;->onSuccess(Ljava/lang/Object;)V

    .line 8
    return-void
.end method

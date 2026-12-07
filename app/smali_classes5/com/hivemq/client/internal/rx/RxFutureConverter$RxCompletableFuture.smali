.class Lcom/hivemq/client/internal/rx/RxFutureConverter$RxCompletableFuture;
.super Lcom/hivemq/client/internal/rx/RxFutureConverter$RxFuture;
.source "RxFutureConverter.java"

# interfaces
.implements Lio/reactivex/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/rx/RxFutureConverter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "RxCompletableFuture"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/hivemq/client/internal/rx/RxFutureConverter$RxFuture<",
        "Ljava/lang/Void;",
        ">;",
        "Lio/reactivex/f;"
    }
.end annotation


# direct methods
.method constructor <init>(Lio/reactivex/c;)V
    .locals 1
    .param p1    # Lio/reactivex/c;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/rx/RxFutureConverter$RxFuture;-><init>(Lcom/hivemq/client/internal/rx/RxFutureConverter$1;)V

    .line 5
    invoke-virtual {p1, p0}, Lio/reactivex/c;->subscribe(Lio/reactivex/f;)V

    .line 8
    return-void
.end method


# virtual methods
.method public onComplete()V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/rx/RxFutureConverter$RxFuture;->cancelled:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p0, v0}, Ljava/util/concurrent/CompletableFuture;->complete(Ljava/lang/Object;)Z

    .line 9
    :cond_0
    return-void
.end method

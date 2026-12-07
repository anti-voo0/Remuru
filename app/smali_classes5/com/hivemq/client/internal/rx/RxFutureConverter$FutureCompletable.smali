.class Lcom/hivemq/client/internal/rx/RxFutureConverter$FutureCompletable;
.super Lio/reactivex/c;
.source "RxFutureConverter.java"

# interfaces
.implements Lio/reactivex/disposables/c;
.implements Ljava/util/function/BiConsumer;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/rx/RxFutureConverter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "FutureCompletable"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lio/reactivex/c;",
        "Lio/reactivex/disposables/c;",
        "Ljava/util/function/BiConsumer<",
        "Ljava/lang/Object;",
        "Ljava/lang/Throwable;",
        ">;"
    }
.end annotation


# static fields
.field static final synthetic $assertionsDisabled:Z


# instance fields
.field private final done:Ljava/util/concurrent/atomic/AtomicInteger;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private final future:Ljava/util/concurrent/CompletableFuture;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/CompletableFuture<",
            "*>;"
        }
    .end annotation
.end field

.field private volatile observer:Lio/reactivex/f;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private volatile throwable:Ljava/lang/Throwable;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method constructor <init>(Ljava/util/concurrent/CompletableFuture;)V
    .locals 2
    .param p1    # Ljava/util/concurrent/CompletableFuture;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/CompletableFuture<",
            "*>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lio/reactivex/c;-><init>()V

    .line 4
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 10
    iput-object v0, p0, Lcom/hivemq/client/internal/rx/RxFutureConverter$FutureCompletable;->done:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 12
    iput-object p1, p0, Lcom/hivemq/client/internal/rx/RxFutureConverter$FutureCompletable;->future:Ljava/util/concurrent/CompletableFuture;

    .line 14
    invoke-virtual {p1, p0}, Ljava/util/concurrent/CompletableFuture;->whenComplete(Ljava/util/function/BiConsumer;)Ljava/util/concurrent/CompletableFuture;

    .line 17
    return-void
.end method

.method private static complete(Lio/reactivex/f;Ljava/lang/Throwable;)V
    .locals 0
    .param p0    # Lio/reactivex/f;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    invoke-interface {p0}, Lio/reactivex/f;->onComplete()V

    .line 6
    return-void

    .line 7
    :cond_0
    invoke-interface {p0, p1}, Lio/reactivex/f;->onError(Ljava/lang/Throwable;)V

    .line 10
    return-void
.end method


# virtual methods
.method public bridge synthetic accept(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .prologue
    .line 1
    check-cast p2, Ljava/lang/Throwable;

    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/rx/RxFutureConverter$FutureCompletable;->accept(Ljava/lang/Object;Ljava/lang/Throwable;)V

    return-void
.end method

.method public accept(Ljava/lang/Object;Ljava/lang/Throwable;)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Throwable;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .prologue
    .line 2
    iput-object p2, p0, Lcom/hivemq/client/internal/rx/RxFutureConverter$FutureCompletable;->throwable:Ljava/lang/Throwable;

    .line 3
    iget-object p1, p0, Lcom/hivemq/client/internal/rx/RxFutureConverter$FutureCompletable;->done:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-static {p1}, Lcom/hivemq/client/internal/rx/RxFutureConverter;->access$100(Ljava/util/concurrent/atomic/AtomicInteger;)Z

    move-result p1

    if-eqz p1, :cond_0

    .line 4
    iget-object p1, p0, Lcom/hivemq/client/internal/rx/RxFutureConverter$FutureCompletable;->observer:Lio/reactivex/f;

    .line 5
    invoke-static {p1, p2}, Lcom/hivemq/client/internal/rx/RxFutureConverter$FutureCompletable;->complete(Lio/reactivex/f;Ljava/lang/Throwable;)V

    :cond_0
    return-void
.end method

.method public dispose()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/rx/RxFutureConverter$FutureCompletable;->done:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/rx/RxFutureConverter$FutureCompletable;->future:Ljava/util/concurrent/CompletableFuture;

    .line 5
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/rx/RxFutureConverter;->access$200(Ljava/util/concurrent/atomic/AtomicInteger;Ljava/util/concurrent/CompletableFuture;)V

    .line 8
    return-void
.end method

.method public isDisposed()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/rx/RxFutureConverter$FutureCompletable;->done:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/rx/RxFutureConverter;->access$300(Ljava/util/concurrent/atomic/AtomicInteger;)Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method protected subscribeActual(Lio/reactivex/f;)V
    .locals 1
    .param p1    # Lio/reactivex/f;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/rx/RxFutureConverter$FutureCompletable;->observer:Lio/reactivex/f;

    .line 3
    invoke-interface {p1, p0}, Lio/reactivex/f;->onSubscribe(Lio/reactivex/disposables/c;)V

    .line 6
    iget-object v0, p0, Lcom/hivemq/client/internal/rx/RxFutureConverter$FutureCompletable;->done:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 8
    invoke-static {v0}, Lcom/hivemq/client/internal/rx/RxFutureConverter;->access$100(Ljava/util/concurrent/atomic/AtomicInteger;)Z

    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 14
    iget-object v0, p0, Lcom/hivemq/client/internal/rx/RxFutureConverter$FutureCompletable;->throwable:Ljava/lang/Throwable;

    .line 16
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/rx/RxFutureConverter$FutureCompletable;->complete(Lio/reactivex/f;Ljava/lang/Throwable;)V

    .line 19
    :cond_0
    return-void
.end method

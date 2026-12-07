.class public final Lcom/hivemq/client/internal/rx/RxFutureConverter;
.super Ljava/lang/Object;
.source "RxFutureConverter.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/rx/RxFutureConverter$FutureSingle;,
        Lcom/hivemq/client/internal/rx/RxFutureConverter$FutureMaybe;,
        Lcom/hivemq/client/internal/rx/RxFutureConverter$FutureCompletable;,
        Lcom/hivemq/client/internal/rx/RxFutureConverter$RxSingleFuture;,
        Lcom/hivemq/client/internal/rx/RxFutureConverter$RxMaybeFuture;,
        Lcom/hivemq/client/internal/rx/RxFutureConverter$RxCompletableFuture;,
        Lcom/hivemq/client/internal/rx/RxFutureConverter$RxFuture;
    }
.end annotation


# static fields
.field private static final INITIAL:I = 0x0

.field private static final SUBSCRIBED_AND_COMPLETE_OR_CANCELLED:I = 0x2

.field private static final SUBSCRIBED_OR_COMPLETE:I = 0x1


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method static synthetic access$100(Ljava/util/concurrent/atomic/AtomicInteger;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lcom/hivemq/client/internal/rx/RxFutureConverter;->checkComplete(Ljava/util/concurrent/atomic/AtomicInteger;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method static synthetic access$200(Ljava/util/concurrent/atomic/AtomicInteger;Ljava/util/concurrent/CompletableFuture;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Lcom/hivemq/client/internal/rx/RxFutureConverter;->dispose(Ljava/util/concurrent/atomic/AtomicInteger;Ljava/util/concurrent/CompletableFuture;)V

    .line 4
    return-void
.end method

.method static synthetic access$300(Ljava/util/concurrent/atomic/AtomicInteger;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lcom/hivemq/client/internal/rx/RxFutureConverter;->isDisposed(Ljava/util/concurrent/atomic/AtomicInteger;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static checkComplete(Ljava/util/concurrent/atomic/AtomicInteger;)Z
    .locals 3
    .param p0    # Ljava/util/concurrent/atomic/AtomicInteger;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    invoke-virtual {p0, v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    .line 6
    move-result v2

    .line 7
    if-nez v2, :cond_0

    .line 9
    const/4 v2, 0x2

    .line 10
    invoke-virtual {p0, v1, v2}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    .line 13
    move-result p0

    .line 14
    if-eqz p0, :cond_0

    .line 16
    return v1

    .line 17
    :cond_0
    return v0
.end method

.method private static dispose(Ljava/util/concurrent/atomic/AtomicInteger;Ljava/util/concurrent/CompletableFuture;)V
    .locals 1
    .param p0    # Ljava/util/concurrent/atomic/AtomicInteger;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p1    # Ljava/util/concurrent/CompletableFuture;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/atomic/AtomicInteger;",
            "Ljava/util/concurrent/CompletableFuture<",
            "*>;)V"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, v0}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 5
    const/4 p0, 0x0

    .line 6
    invoke-virtual {p1, p0}, Ljava/util/concurrent/CompletableFuture;->cancel(Z)Z

    .line 9
    return-void
.end method

.method private static isDisposed(Ljava/util/concurrent/atomic/AtomicInteger;)Z
    .locals 1
    .param p0    # Ljava/util/concurrent/atomic/AtomicInteger;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 4
    move-result p0

    .line 5
    const/4 v0, 0x2

    .line 6
    if-ne p0, v0, :cond_0

    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public static toCompletable(Ljava/util/concurrent/CompletableFuture;)Lio/reactivex/c;
    .locals 1
    .param p0    # Ljava/util/concurrent/CompletableFuture;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/CompletableFuture<",
            "*>;)",
            "Lio/reactivex/c;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/rx/RxFutureConverter$FutureCompletable;

    .line 3
    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/rx/RxFutureConverter$FutureCompletable;-><init>(Ljava/util/concurrent/CompletableFuture;)V

    .line 6
    return-object v0
.end method

.method public static toFuture(Lio/reactivex/c;)Ljava/util/concurrent/CompletableFuture;
    .locals 1
    .param p0    # Lio/reactivex/c;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/c;",
            ")",
            "Ljava/util/concurrent/CompletableFuture<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/rx/RxFutureConverter$RxCompletableFuture;

    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/rx/RxFutureConverter$RxCompletableFuture;-><init>(Lio/reactivex/c;)V

    return-object v0
.end method

.method public static toFuture(Lio/reactivex/k0;)Ljava/util/concurrent/CompletableFuture;
    .locals 1
    .param p0    # Lio/reactivex/k0;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/k0<",
            "TT;>;)",
            "Ljava/util/concurrent/CompletableFuture<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 3
    new-instance v0, Lcom/hivemq/client/internal/rx/RxFutureConverter$RxSingleFuture;

    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/rx/RxFutureConverter$RxSingleFuture;-><init>(Lio/reactivex/k0;)V

    return-object v0
.end method

.method public static toFuture(Lio/reactivex/s;)Ljava/util/concurrent/CompletableFuture;
    .locals 1
    .param p0    # Lio/reactivex/s;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/s<",
            "TT;>;)",
            "Ljava/util/concurrent/CompletableFuture<",
            "Ljava/util/Optional<",
            "TT;>;>;"
        }
    .end annotation

    .prologue
    .line 2
    new-instance v0, Lcom/hivemq/client/internal/rx/RxFutureConverter$RxMaybeFuture;

    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/rx/RxFutureConverter$RxMaybeFuture;-><init>(Lio/reactivex/s;)V

    return-object v0
.end method

.method public static toMaybe(Ljava/util/concurrent/CompletableFuture;)Lio/reactivex/s;
    .locals 1
    .param p0    # Ljava/util/concurrent/CompletableFuture;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/CompletableFuture<",
            "Ljava/util/Optional<",
            "TT;>;>;)",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/rx/RxFutureConverter$FutureMaybe;

    .line 3
    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/rx/RxFutureConverter$FutureMaybe;-><init>(Ljava/util/concurrent/CompletableFuture;)V

    .line 6
    return-object v0
.end method

.method public static toSingle(Ljava/util/concurrent/CompletableFuture;)Lio/reactivex/k0;
    .locals 1
    .param p0    # Ljava/util/concurrent/CompletableFuture;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/CompletableFuture<",
            "TT;>;)",
            "Lio/reactivex/k0<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/rx/RxFutureConverter$FutureSingle;

    .line 3
    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/rx/RxFutureConverter$FutureSingle;-><init>(Ljava/util/concurrent/CompletableFuture;)V

    .line 6
    return-object v0
.end method

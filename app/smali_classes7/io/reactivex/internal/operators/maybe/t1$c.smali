.class final Lio/reactivex/internal/operators/maybe/t1$c;
.super Ljava/util/concurrent/atomic/AtomicReference;
.source "MaybeZipArray.java"

# interfaces
.implements Lio/reactivex/v;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/reactivex/internal/operators/maybe/t1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/util/concurrent/atomic/AtomicReference<",
        "Lio/reactivex/disposables/c;",
        ">;",
        "Lio/reactivex/v<",
        "TT;>;"
    }
.end annotation


# static fields
.field private static final c:J = 0x2e204f2d0e121106L


# instance fields
.field final a:Lio/reactivex/internal/operators/maybe/t1$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/internal/operators/maybe/t1$b<",
            "TT;*>;"
        }
    .end annotation
.end field

.field final b:I


# direct methods
.method constructor <init>(Lio/reactivex/internal/operators/maybe/t1$b;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/internal/operators/maybe/t1$b<",
            "TT;*>;I)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 4
    iput-object p1, p0, Lio/reactivex/internal/operators/maybe/t1$c;->a:Lio/reactivex/internal/operators/maybe/t1$b;

    .line 6
    iput p2, p0, Lio/reactivex/internal/operators/maybe/t1$c;->b:I

    .line 8
    return-void
.end method


# virtual methods
.method public a()V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lio/reactivex/internal/disposables/d;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 4
    return-void
.end method

.method public onComplete()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/maybe/t1$c;->a:Lio/reactivex/internal/operators/maybe/t1$b;

    .line 3
    iget v1, p0, Lio/reactivex/internal/operators/maybe/t1$c;->b:I

    .line 5
    invoke-virtual {v0, v1}, Lio/reactivex/internal/operators/maybe/t1$b;->b(I)V

    .line 8
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/maybe/t1$c;->a:Lio/reactivex/internal/operators/maybe/t1$b;

    .line 3
    iget v1, p0, Lio/reactivex/internal/operators/maybe/t1$c;->b:I

    .line 5
    invoke-virtual {v0, p1, v1}, Lio/reactivex/internal/operators/maybe/t1$b;->c(Ljava/lang/Throwable;I)V

    .line 8
    return-void
.end method

.method public onSubscribe(Lio/reactivex/disposables/c;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Lio/reactivex/internal/disposables/d;->f(Ljava/util/concurrent/atomic/AtomicReference;Lio/reactivex/disposables/c;)Z

    .line 4
    return-void
.end method

.method public onSuccess(Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/maybe/t1$c;->a:Lio/reactivex/internal/operators/maybe/t1$b;

    .line 3
    iget v1, p0, Lio/reactivex/internal/operators/maybe/t1$c;->b:I

    .line 5
    invoke-virtual {v0, p1, v1}, Lio/reactivex/internal/operators/maybe/t1$b;->d(Ljava/lang/Object;I)V

    .line 8
    return-void
.end method

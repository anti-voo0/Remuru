.class final Lio/reactivex/internal/operators/observable/t3$a$a;
.super Ljava/util/concurrent/atomic/AtomicReference;
.source "ObservableTakeUntil.java"

# interfaces
.implements Lio/reactivex/i0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/reactivex/internal/operators/observable/t3$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x10
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/util/concurrent/atomic/AtomicReference<",
        "Lio/reactivex/disposables/c;",
        ">;",
        "Lio/reactivex/i0<",
        "TU;>;"
    }
.end annotation


# static fields
.field private static final b:J = -0x78a53ec6852cfbbfL


# instance fields
.field final synthetic a:Lio/reactivex/internal/operators/observable/t3$a;


# direct methods
.method constructor <init>(Lio/reactivex/internal/operators/observable/t3$a;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lio/reactivex/internal/operators/observable/t3$a$a;->a:Lio/reactivex/internal/operators/observable/t3$a;

    .line 3
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public onComplete()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/t3$a$a;->a:Lio/reactivex/internal/operators/observable/t3$a;

    .line 3
    invoke-virtual {v0}, Lio/reactivex/internal/operators/observable/t3$a;->a()V

    .line 6
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/t3$a$a;->a:Lio/reactivex/internal/operators/observable/t3$a;

    .line 3
    invoke-virtual {v0, p1}, Lio/reactivex/internal/operators/observable/t3$a;->b(Ljava/lang/Throwable;)V

    .line 6
    return-void
.end method

.method public onNext(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TU;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Lio/reactivex/internal/disposables/d;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 4
    iget-object p1, p0, Lio/reactivex/internal/operators/observable/t3$a$a;->a:Lio/reactivex/internal/operators/observable/t3$a;

    .line 6
    invoke-virtual {p1}, Lio/reactivex/internal/operators/observable/t3$a;->a()V

    .line 9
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

.class final Lio/reactivex/internal/operators/single/f$a;
.super Ljava/lang/Object;
.source "SingleDelay.java"

# interfaces
.implements Lio/reactivex/n0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/reactivex/internal/operators/single/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x10
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/single/f$a$a;,
        Lio/reactivex/internal/operators/single/f$a$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lio/reactivex/n0<",
        "TT;>;"
    }
.end annotation


# instance fields
.field private final a:Lio/reactivex/internal/disposables/h;

.field final b:Lio/reactivex/n0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/n0<",
            "-TT;>;"
        }
    .end annotation
.end field

.field final synthetic c:Lio/reactivex/internal/operators/single/f;


# direct methods
.method constructor <init>(Lio/reactivex/internal/operators/single/f;Lio/reactivex/internal/disposables/h;Lio/reactivex/n0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/internal/disposables/h;",
            "Lio/reactivex/n0<",
            "-TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lio/reactivex/internal/operators/single/f$a;->c:Lio/reactivex/internal/operators/single/f;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object p2, p0, Lio/reactivex/internal/operators/single/f$a;->a:Lio/reactivex/internal/disposables/h;

    .line 8
    iput-object p3, p0, Lio/reactivex/internal/operators/single/f$a;->b:Lio/reactivex/n0;

    .line 10
    return-void
.end method


# virtual methods
.method public onError(Ljava/lang/Throwable;)V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/single/f$a;->a:Lio/reactivex/internal/disposables/h;

    .line 3
    iget-object v1, p0, Lio/reactivex/internal/operators/single/f$a;->c:Lio/reactivex/internal/operators/single/f;

    .line 5
    iget-object v2, v1, Lio/reactivex/internal/operators/single/f;->d:Lio/reactivex/j0;

    .line 7
    new-instance v3, Lio/reactivex/internal/operators/single/f$a$a;

    .line 9
    invoke-direct {v3, p0, p1}, Lio/reactivex/internal/operators/single/f$a$a;-><init>(Lio/reactivex/internal/operators/single/f$a;Ljava/lang/Throwable;)V

    .line 12
    iget-boolean p1, v1, Lio/reactivex/internal/operators/single/f;->e:Z

    .line 14
    if-eqz p1, :cond_0

    .line 16
    iget-wide v4, v1, Lio/reactivex/internal/operators/single/f;->b:J

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const-wide/16 v4, 0x0

    .line 21
    :goto_0
    iget-object p1, v1, Lio/reactivex/internal/operators/single/f;->c:Ljava/util/concurrent/TimeUnit;

    .line 23
    invoke-virtual {v2, v3, v4, v5, p1}, Lio/reactivex/j0;->g(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Lio/reactivex/disposables/c;

    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    invoke-static {v0, p1}, Lio/reactivex/internal/disposables/d;->c(Ljava/util/concurrent/atomic/AtomicReference;Lio/reactivex/disposables/c;)Z

    .line 33
    return-void
.end method

.method public onSubscribe(Lio/reactivex/disposables/c;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/single/f$a;->a:Lio/reactivex/internal/disposables/h;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {v0, p1}, Lio/reactivex/internal/disposables/d;->c(Ljava/util/concurrent/atomic/AtomicReference;Lio/reactivex/disposables/c;)Z

    .line 9
    return-void
.end method

.method public onSuccess(Ljava/lang/Object;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/single/f$a;->a:Lio/reactivex/internal/disposables/h;

    .line 3
    iget-object v1, p0, Lio/reactivex/internal/operators/single/f$a;->c:Lio/reactivex/internal/operators/single/f;

    .line 5
    iget-object v2, v1, Lio/reactivex/internal/operators/single/f;->d:Lio/reactivex/j0;

    .line 7
    new-instance v3, Lio/reactivex/internal/operators/single/f$a$b;

    .line 9
    invoke-direct {v3, p0, p1}, Lio/reactivex/internal/operators/single/f$a$b;-><init>(Lio/reactivex/internal/operators/single/f$a;Ljava/lang/Object;)V

    .line 12
    iget-wide v4, v1, Lio/reactivex/internal/operators/single/f;->b:J

    .line 14
    iget-object p1, v1, Lio/reactivex/internal/operators/single/f;->c:Ljava/util/concurrent/TimeUnit;

    .line 16
    invoke-virtual {v2, v3, v4, v5, p1}, Lio/reactivex/j0;->g(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Lio/reactivex/disposables/c;

    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    invoke-static {v0, p1}, Lio/reactivex/internal/disposables/d;->c(Ljava/util/concurrent/atomic/AtomicReference;Lio/reactivex/disposables/c;)Z

    .line 26
    return-void
.end method

.class public final Lio/reactivex/internal/operators/single/x0;
.super Lio/reactivex/k0;
.source "SingleUsing.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/single/x0$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "U:",
        "Ljava/lang/Object;",
        ">",
        "Lio/reactivex/k0<",
        "TT;>;"
    }
.end annotation


# instance fields
.field final a:Ljava/util/concurrent/Callable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/Callable<",
            "TU;>;"
        }
    .end annotation
.end field

.field final b:Lqb/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/o<",
            "-TU;+",
            "Lio/reactivex/q0<",
            "+TT;>;>;"
        }
    .end annotation
.end field

.field final c:Lqb/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/g<",
            "-TU;>;"
        }
    .end annotation
.end field

.field final d:Z


# direct methods
.method public constructor <init>(Ljava/util/concurrent/Callable;Lqb/o;Lqb/g;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/Callable<",
            "TU;>;",
            "Lqb/o<",
            "-TU;+",
            "Lio/reactivex/q0<",
            "+TT;>;>;",
            "Lqb/g<",
            "-TU;>;Z)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lio/reactivex/k0;-><init>()V

    .line 4
    iput-object p1, p0, Lio/reactivex/internal/operators/single/x0;->a:Ljava/util/concurrent/Callable;

    .line 6
    iput-object p2, p0, Lio/reactivex/internal/operators/single/x0;->b:Lqb/o;

    .line 8
    iput-object p3, p0, Lio/reactivex/internal/operators/single/x0;->c:Lqb/g;

    .line 10
    iput-boolean p4, p0, Lio/reactivex/internal/operators/single/x0;->d:Z

    .line 12
    return-void
.end method


# virtual methods
.method protected subscribeActual(Lio/reactivex/n0;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/n0<",
            "-TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lio/reactivex/internal/operators/single/x0;->a:Ljava/util/concurrent/Callable;

    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 6
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 7
    :try_start_1
    iget-object v1, p0, Lio/reactivex/internal/operators/single/x0;->b:Lqb/o;

    .line 9
    invoke-interface {v1, v0}, Lqb/o;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object v1

    .line 13
    const-string v2, "The singleFunction returned a null SingleSource"

    .line 15
    invoke-static {v1, v2}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 18
    check-cast v1, Lio/reactivex/q0;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 20
    new-instance v2, Lio/reactivex/internal/operators/single/x0$a;

    .line 22
    iget-boolean v3, p0, Lio/reactivex/internal/operators/single/x0;->d:Z

    .line 24
    iget-object v4, p0, Lio/reactivex/internal/operators/single/x0;->c:Lqb/g;

    .line 26
    invoke-direct {v2, p1, v0, v3, v4}, Lio/reactivex/internal/operators/single/x0$a;-><init>(Lio/reactivex/n0;Ljava/lang/Object;ZLqb/g;)V

    .line 29
    invoke-interface {v1, v2}, Lio/reactivex/q0;->subscribe(Lio/reactivex/n0;)V

    .line 32
    return-void

    .line 33
    :catchall_0
    move-exception v1

    .line 34
    invoke-static {v1}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 37
    iget-boolean v2, p0, Lio/reactivex/internal/operators/single/x0;->d:Z

    .line 39
    if-eqz v2, :cond_0

    .line 41
    :try_start_2
    iget-object v2, p0, Lio/reactivex/internal/operators/single/x0;->c:Lqb/g;

    .line 43
    invoke-interface {v2, v0}, Lqb/g;->accept(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 46
    goto :goto_0

    .line 47
    :catchall_1
    move-exception v2

    .line 48
    invoke-static {v2}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 51
    new-instance v3, Lio/reactivex/exceptions/CompositeException;

    .line 53
    filled-new-array {v1, v2}, [Ljava/lang/Throwable;

    .line 56
    move-result-object v1

    .line 57
    invoke-direct {v3, v1}, Lio/reactivex/exceptions/CompositeException;-><init>([Ljava/lang/Throwable;)V

    .line 60
    move-object v1, v3

    .line 61
    :cond_0
    :goto_0
    invoke-static {v1, p1}, Lio/reactivex/internal/disposables/e;->l(Ljava/lang/Throwable;Lio/reactivex/n0;)V

    .line 64
    iget-boolean p1, p0, Lio/reactivex/internal/operators/single/x0;->d:Z

    .line 66
    if-nez p1, :cond_1

    .line 68
    :try_start_3
    iget-object p1, p0, Lio/reactivex/internal/operators/single/x0;->c:Lqb/g;

    .line 70
    invoke-interface {p1, v0}, Lqb/g;->accept(Ljava/lang/Object;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 73
    goto :goto_1

    .line 74
    :catchall_2
    move-exception p1

    .line 75
    invoke-static {p1}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 78
    invoke-static {p1}, Lio/reactivex/plugins/a;->Y(Ljava/lang/Throwable;)V

    .line 81
    :cond_1
    :goto_1
    return-void

    .line 82
    :catchall_3
    move-exception v0

    .line 83
    invoke-static {v0}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 86
    invoke-static {v0, p1}, Lio/reactivex/internal/disposables/e;->l(Ljava/lang/Throwable;Lio/reactivex/n0;)V

    .line 89
    return-void
.end method

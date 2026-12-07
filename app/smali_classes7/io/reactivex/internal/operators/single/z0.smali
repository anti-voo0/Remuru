.class public final Lio/reactivex/internal/operators/single/z0;
.super Lio/reactivex/k0;
.source "SingleZipIterable.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/single/z0$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Lio/reactivex/k0<",
        "TR;>;"
    }
.end annotation


# instance fields
.field final a:Ljava/lang/Iterable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Iterable<",
            "+",
            "Lio/reactivex/q0<",
            "+TT;>;>;"
        }
    .end annotation
.end field

.field final b:Lqb/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/o<",
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/Iterable;Lqb/o;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "+",
            "Lio/reactivex/q0<",
            "+TT;>;>;",
            "Lqb/o<",
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lio/reactivex/k0;-><init>()V

    .line 4
    iput-object p1, p0, Lio/reactivex/internal/operators/single/z0;->a:Ljava/lang/Iterable;

    .line 6
    iput-object p2, p0, Lio/reactivex/internal/operators/single/z0;->b:Lqb/o;

    .line 8
    return-void
.end method


# virtual methods
.method protected subscribeActual(Lio/reactivex/n0;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/n0<",
            "-TR;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x8

    .line 3
    new-array v0, v0, [Lio/reactivex/q0;

    .line 5
    :try_start_0
    iget-object v1, p0, Lio/reactivex/internal/operators/single/z0;->a:Ljava/lang/Iterable;

    .line 7
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 10
    move-result-object v1

    .line 11
    const/4 v2, 0x0

    .line 12
    move v3, v2

    .line 13
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    move-result v4

    .line 17
    if-eqz v4, :cond_2

    .line 19
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    move-result-object v4

    .line 23
    check-cast v4, Lio/reactivex/q0;

    .line 25
    if-nez v4, :cond_0

    .line 27
    new-instance v0, Ljava/lang/NullPointerException;

    .line 29
    const-string v1, "One of the sources is null"

    .line 31
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 34
    invoke-static {v0, p1}, Lio/reactivex/internal/disposables/e;->l(Ljava/lang/Throwable;Lio/reactivex/n0;)V

    .line 37
    return-void

    .line 38
    :catchall_0
    move-exception v0

    .line 39
    goto :goto_3

    .line 40
    :cond_0
    array-length v5, v0

    .line 41
    if-ne v3, v5, :cond_1

    .line 43
    shr-int/lit8 v5, v3, 0x2

    .line 45
    add-int/2addr v5, v3

    .line 46
    invoke-static {v0, v5}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 49
    move-result-object v0

    .line 50
    check-cast v0, [Lio/reactivex/q0;

    .line 52
    :cond_1
    add-int/lit8 v5, v3, 0x1

    .line 54
    aput-object v4, v0, v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 56
    move v3, v5

    .line 57
    goto :goto_0

    .line 58
    :cond_2
    if-nez v3, :cond_3

    .line 60
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 62
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 65
    invoke-static {v0, p1}, Lio/reactivex/internal/disposables/e;->l(Ljava/lang/Throwable;Lio/reactivex/n0;)V

    .line 68
    return-void

    .line 69
    :cond_3
    const/4 v1, 0x1

    .line 70
    if-ne v3, v1, :cond_4

    .line 72
    aget-object v0, v0, v2

    .line 74
    new-instance v1, Lio/reactivex/internal/operators/single/k0$a;

    .line 76
    new-instance v2, Lio/reactivex/internal/operators/single/z0$a;

    .line 78
    invoke-direct {v2, p0}, Lio/reactivex/internal/operators/single/z0$a;-><init>(Lio/reactivex/internal/operators/single/z0;)V

    .line 81
    invoke-direct {v1, p1, v2}, Lio/reactivex/internal/operators/single/k0$a;-><init>(Lio/reactivex/n0;Lqb/o;)V

    .line 84
    invoke-interface {v0, v1}, Lio/reactivex/q0;->subscribe(Lio/reactivex/n0;)V

    .line 87
    return-void

    .line 88
    :cond_4
    new-instance v1, Lio/reactivex/internal/operators/single/y0$b;

    .line 90
    iget-object v4, p0, Lio/reactivex/internal/operators/single/z0;->b:Lqb/o;

    .line 92
    invoke-direct {v1, p1, v3, v4}, Lio/reactivex/internal/operators/single/y0$b;-><init>(Lio/reactivex/n0;ILqb/o;)V

    .line 95
    invoke-interface {p1, v1}, Lio/reactivex/n0;->onSubscribe(Lio/reactivex/disposables/c;)V

    .line 98
    :goto_1
    if-ge v2, v3, :cond_6

    .line 100
    invoke-virtual {v1}, Lio/reactivex/internal/operators/single/y0$b;->isDisposed()Z

    .line 103
    move-result p1

    .line 104
    if-eqz p1, :cond_5

    .line 106
    goto :goto_2

    .line 107
    :cond_5
    aget-object p1, v0, v2

    .line 109
    iget-object v4, v1, Lio/reactivex/internal/operators/single/y0$b;->c:[Lio/reactivex/internal/operators/single/y0$c;

    .line 111
    aget-object v4, v4, v2

    .line 113
    invoke-interface {p1, v4}, Lio/reactivex/q0;->subscribe(Lio/reactivex/n0;)V

    .line 116
    add-int/lit8 v2, v2, 0x1

    .line 118
    goto :goto_1

    .line 119
    :cond_6
    :goto_2
    return-void

    .line 120
    :goto_3
    invoke-static {v0}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 123
    invoke-static {v0, p1}, Lio/reactivex/internal/disposables/e;->l(Ljava/lang/Throwable;Lio/reactivex/n0;)V

    .line 126
    return-void
.end method

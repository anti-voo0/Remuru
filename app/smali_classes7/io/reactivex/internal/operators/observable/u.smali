.class public final Lio/reactivex/internal/operators/observable/u;
.super Lio/reactivex/b0;
.source "ObservableCombineLatest.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/observable/u$a;,
        Lio/reactivex/internal/operators/observable/u$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Lio/reactivex/b0<",
        "TR;>;"
    }
.end annotation


# instance fields
.field final a:[Lio/reactivex/g0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lio/reactivex/g0<",
            "+TT;>;"
        }
    .end annotation
.end field

.field final b:Ljava/lang/Iterable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Iterable<",
            "+",
            "Lio/reactivex/g0<",
            "+TT;>;>;"
        }
    .end annotation
.end field

.field final c:Lqb/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/o<",
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;"
        }
    .end annotation
.end field

.field final d:I

.field final e:Z


# direct methods
.method public constructor <init>([Lio/reactivex/g0;Ljava/lang/Iterable;Lqb/o;IZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lio/reactivex/g0<",
            "+TT;>;",
            "Ljava/lang/Iterable<",
            "+",
            "Lio/reactivex/g0<",
            "+TT;>;>;",
            "Lqb/o<",
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;IZ)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lio/reactivex/b0;-><init>()V

    .line 4
    iput-object p1, p0, Lio/reactivex/internal/operators/observable/u;->a:[Lio/reactivex/g0;

    .line 6
    iput-object p2, p0, Lio/reactivex/internal/operators/observable/u;->b:Ljava/lang/Iterable;

    .line 8
    iput-object p3, p0, Lio/reactivex/internal/operators/observable/u;->c:Lqb/o;

    .line 10
    iput p4, p0, Lio/reactivex/internal/operators/observable/u;->d:I

    .line 12
    iput-boolean p5, p0, Lio/reactivex/internal/operators/observable/u;->e:Z

    .line 14
    return-void
.end method


# virtual methods
.method public H5(Lio/reactivex/i0;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/i0<",
            "-TR;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/u;->a:[Lio/reactivex/g0;

    .line 3
    if-nez v0, :cond_2

    .line 5
    const/16 v0, 0x8

    .line 7
    new-array v0, v0, [Lio/reactivex/g0;

    .line 9
    iget-object v1, p0, Lio/reactivex/internal/operators/observable/u;->b:Ljava/lang/Iterable;

    .line 11
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 14
    move-result-object v1

    .line 15
    const/4 v2, 0x0

    .line 16
    move v3, v2

    .line 17
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    move-result v4

    .line 21
    if-eqz v4, :cond_1

    .line 23
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    move-result-object v4

    .line 27
    check-cast v4, Lio/reactivex/g0;

    .line 29
    array-length v5, v0

    .line 30
    if-ne v3, v5, :cond_0

    .line 32
    shr-int/lit8 v5, v3, 0x2

    .line 34
    add-int/2addr v5, v3

    .line 35
    new-array v5, v5, [Lio/reactivex/g0;

    .line 37
    invoke-static {v0, v2, v5, v2, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 40
    move-object v0, v5

    .line 41
    :cond_0
    add-int/lit8 v5, v3, 0x1

    .line 43
    aput-object v4, v0, v3

    .line 45
    move v3, v5

    .line 46
    goto :goto_0

    .line 47
    :cond_1
    :goto_1
    move v4, v3

    .line 48
    goto :goto_2

    .line 49
    :cond_2
    array-length v3, v0

    .line 50
    goto :goto_1

    .line 51
    :goto_2
    if-nez v4, :cond_3

    .line 53
    invoke-static {p1}, Lio/reactivex/internal/disposables/e;->d(Lio/reactivex/i0;)V

    .line 56
    return-void

    .line 57
    :cond_3
    new-instance v1, Lio/reactivex/internal/operators/observable/u$b;

    .line 59
    iget-object v3, p0, Lio/reactivex/internal/operators/observable/u;->c:Lqb/o;

    .line 61
    iget v5, p0, Lio/reactivex/internal/operators/observable/u;->d:I

    .line 63
    iget-boolean v6, p0, Lio/reactivex/internal/operators/observable/u;->e:Z

    .line 65
    move-object v2, p1

    .line 66
    invoke-direct/range {v1 .. v6}, Lio/reactivex/internal/operators/observable/u$b;-><init>(Lio/reactivex/i0;Lqb/o;IIZ)V

    .line 69
    invoke-virtual {v1, v0}, Lio/reactivex/internal/operators/observable/u$b;->g([Lio/reactivex/g0;)V

    .line 72
    return-void
.end method

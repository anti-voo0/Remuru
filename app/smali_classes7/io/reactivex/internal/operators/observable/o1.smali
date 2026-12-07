.class public final Lio/reactivex/internal/operators/observable/o1;
.super Ljava/lang/Object;
.source "ObservableInternalHelper.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/observable/o1$l;,
        Lio/reactivex/internal/operators/observable/o1$o;,
        Lio/reactivex/internal/operators/observable/o1$b;,
        Lio/reactivex/internal/operators/observable/o1$a;,
        Lio/reactivex/internal/operators/observable/o1$k;,
        Lio/reactivex/internal/operators/observable/o1$p;,
        Lio/reactivex/internal/operators/observable/o1$g;,
        Lio/reactivex/internal/operators/observable/o1$c;,
        Lio/reactivex/internal/operators/observable/o1$e;,
        Lio/reactivex/internal/operators/observable/o1$d;,
        Lio/reactivex/internal/operators/observable/o1$h;,
        Lio/reactivex/internal/operators/observable/o1$i;,
        Lio/reactivex/internal/operators/observable/o1$j;,
        Lio/reactivex/internal/operators/observable/o1$f;,
        Lio/reactivex/internal/operators/observable/o1$m;,
        Lio/reactivex/internal/operators/observable/o1$n;
    }
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 6
    const-string v1, "No instances!"

    .line 8
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 11
    throw v0
.end method

.method public static a(Lqb/o;)Lqb/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "U:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+",
            "Ljava/lang/Iterable<",
            "+TU;>;>;)",
            "Lqb/o<",
            "TT;",
            "Lio/reactivex/g0<",
            "TU;>;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/observable/o1$c;

    .line 3
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/observable/o1$c;-><init>(Lqb/o;)V

    .line 6
    return-object v0
.end method

.method public static b(Lqb/o;Lqb/c;)Lqb/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "U:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/g0<",
            "+TU;>;>;",
            "Lqb/c<",
            "-TT;-TU;+TR;>;)",
            "Lqb/o<",
            "TT;",
            "Lio/reactivex/g0<",
            "TR;>;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/observable/o1$e;

    .line 3
    invoke-direct {v0, p1, p0}, Lio/reactivex/internal/operators/observable/o1$e;-><init>(Lqb/c;Lqb/o;)V

    .line 6
    return-object v0
.end method

.method public static c(Lqb/o;)Lqb/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "U:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/g0<",
            "TU;>;>;)",
            "Lqb/o<",
            "TT;",
            "Lio/reactivex/g0<",
            "TT;>;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/observable/o1$f;

    .line 3
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/observable/o1$f;-><init>(Lqb/o;)V

    .line 6
    return-object v0
.end method

.method public static d(Lio/reactivex/i0;)Lqb/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/i0<",
            "TT;>;)",
            "Lqb/a;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/observable/o1$h;

    .line 3
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/observable/o1$h;-><init>(Lio/reactivex/i0;)V

    .line 6
    return-object v0
.end method

.method public static e(Lio/reactivex/i0;)Lqb/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/i0<",
            "TT;>;)",
            "Lqb/g<",
            "Ljava/lang/Throwable;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/observable/o1$i;

    .line 3
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/observable/o1$i;-><init>(Lio/reactivex/i0;)V

    .line 6
    return-object v0
.end method

.method public static f(Lio/reactivex/i0;)Lqb/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/i0<",
            "TT;>;)",
            "Lqb/g<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/observable/o1$j;

    .line 3
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/observable/o1$j;-><init>(Lio/reactivex/i0;)V

    .line 6
    return-object v0
.end method

.method public static g(Lio/reactivex/b0;)Ljava/util/concurrent/Callable;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/b0<",
            "TT;>;)",
            "Ljava/util/concurrent/Callable<",
            "Lio/reactivex/observables/a<",
            "TT;>;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/observable/o1$k;

    .line 3
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/observable/o1$k;-><init>(Lio/reactivex/b0;)V

    .line 6
    return-object v0
.end method

.method public static h(Lio/reactivex/b0;I)Ljava/util/concurrent/Callable;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/b0<",
            "TT;>;I)",
            "Ljava/util/concurrent/Callable<",
            "Lio/reactivex/observables/a<",
            "TT;>;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/observable/o1$a;

    .line 3
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/observable/o1$a;-><init>(Lio/reactivex/b0;I)V

    .line 6
    return-object v0
.end method

.method public static i(Lio/reactivex/b0;IJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Ljava/util/concurrent/Callable;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/b0<",
            "TT;>;IJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            ")",
            "Ljava/util/concurrent/Callable<",
            "Lio/reactivex/observables/a<",
            "TT;>;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/observable/o1$b;

    .line 3
    move-object v1, p0

    .line 4
    move v2, p1

    .line 5
    move-wide v3, p2

    .line 6
    move-object v5, p4

    .line 7
    move-object v6, p5

    .line 8
    invoke-direct/range {v0 .. v6}, Lio/reactivex/internal/operators/observable/o1$b;-><init>(Lio/reactivex/b0;IJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)V

    .line 11
    return-object v0
.end method

.method public static j(Lio/reactivex/b0;JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Ljava/util/concurrent/Callable;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/b0<",
            "TT;>;J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            ")",
            "Ljava/util/concurrent/Callable<",
            "Lio/reactivex/observables/a<",
            "TT;>;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/observable/o1$o;

    .line 3
    move-object v1, p0

    .line 4
    move-wide v2, p1

    .line 5
    move-object v4, p3

    .line 6
    move-object v5, p4

    .line 7
    invoke-direct/range {v0 .. v5}, Lio/reactivex/internal/operators/observable/o1$o;-><init>(Lio/reactivex/b0;JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)V

    .line 10
    return-object v0
.end method

.method public static k(Lqb/o;Lio/reactivex/j0;)Lqb/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-",
            "Lio/reactivex/b0<",
            "TT;>;+",
            "Lio/reactivex/g0<",
            "TR;>;>;",
            "Lio/reactivex/j0;",
            ")",
            "Lqb/o<",
            "Lio/reactivex/b0<",
            "TT;>;",
            "Lio/reactivex/g0<",
            "TR;>;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/observable/o1$l;

    .line 3
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/observable/o1$l;-><init>(Lqb/o;Lio/reactivex/j0;)V

    .line 6
    return-object v0
.end method

.method public static l(Lqb/b;)Lqb/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "S:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/b<",
            "TS;",
            "Lio/reactivex/k<",
            "TT;>;>;)",
            "Lqb/c<",
            "TS;",
            "Lio/reactivex/k<",
            "TT;>;TS;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/observable/o1$m;

    .line 3
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/observable/o1$m;-><init>(Lqb/b;)V

    .line 6
    return-object v0
.end method

.method public static m(Lqb/g;)Lqb/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "S:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/g<",
            "Lio/reactivex/k<",
            "TT;>;>;)",
            "Lqb/c<",
            "TS;",
            "Lio/reactivex/k<",
            "TT;>;TS;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/observable/o1$n;

    .line 3
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/observable/o1$n;-><init>(Lqb/g;)V

    .line 6
    return-object v0
.end method

.method public static n(Lqb/o;)Lqb/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;)",
            "Lqb/o<",
            "Ljava/util/List<",
            "Lio/reactivex/g0<",
            "+TT;>;>;",
            "Lio/reactivex/g0<",
            "+TR;>;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/observable/o1$p;

    .line 3
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/observable/o1$p;-><init>(Lqb/o;)V

    .line 6
    return-object v0
.end method

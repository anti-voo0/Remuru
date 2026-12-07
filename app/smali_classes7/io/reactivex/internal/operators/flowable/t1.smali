.class public final Lio/reactivex/internal/operators/flowable/t1;
.super Ljava/lang/Object;
.source "FlowableInternalHelper.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/flowable/t1$h;,
        Lio/reactivex/internal/operators/flowable/t1$o;,
        Lio/reactivex/internal/operators/flowable/t1$b;,
        Lio/reactivex/internal/operators/flowable/t1$a;,
        Lio/reactivex/internal/operators/flowable/t1$g;,
        Lio/reactivex/internal/operators/flowable/t1$p;,
        Lio/reactivex/internal/operators/flowable/t1$i;,
        Lio/reactivex/internal/operators/flowable/t1$c;,
        Lio/reactivex/internal/operators/flowable/t1$e;,
        Lio/reactivex/internal/operators/flowable/t1$d;,
        Lio/reactivex/internal/operators/flowable/t1$l;,
        Lio/reactivex/internal/operators/flowable/t1$m;,
        Lio/reactivex/internal/operators/flowable/t1$n;,
        Lio/reactivex/internal/operators/flowable/t1$f;,
        Lio/reactivex/internal/operators/flowable/t1$j;,
        Lio/reactivex/internal/operators/flowable/t1$k;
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
            "Lorg/reactivestreams/u<",
            "TU;>;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/flowable/t1$c;

    .line 3
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/flowable/t1$c;-><init>(Lqb/o;)V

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
            "Lorg/reactivestreams/u<",
            "+TU;>;>;",
            "Lqb/c<",
            "-TT;-TU;+TR;>;)",
            "Lqb/o<",
            "TT;",
            "Lorg/reactivestreams/u<",
            "TR;>;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/flowable/t1$e;

    .line 3
    invoke-direct {v0, p1, p0}, Lio/reactivex/internal/operators/flowable/t1$e;-><init>(Lqb/c;Lqb/o;)V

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
            "Lorg/reactivestreams/u<",
            "TU;>;>;)",
            "Lqb/o<",
            "TT;",
            "Lorg/reactivestreams/u<",
            "TT;>;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/flowable/t1$f;

    .line 3
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/flowable/t1$f;-><init>(Lqb/o;)V

    .line 6
    return-object v0
.end method

.method public static d(Lio/reactivex/l;)Ljava/util/concurrent/Callable;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/l<",
            "TT;>;)",
            "Ljava/util/concurrent/Callable<",
            "Lio/reactivex/flowables/a<",
            "TT;>;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/flowable/t1$g;

    .line 3
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/flowable/t1$g;-><init>(Lio/reactivex/l;)V

    .line 6
    return-object v0
.end method

.method public static e(Lio/reactivex/l;I)Ljava/util/concurrent/Callable;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/l<",
            "TT;>;I)",
            "Ljava/util/concurrent/Callable<",
            "Lio/reactivex/flowables/a<",
            "TT;>;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/flowable/t1$a;

    .line 3
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/flowable/t1$a;-><init>(Lio/reactivex/l;I)V

    .line 6
    return-object v0
.end method

.method public static f(Lio/reactivex/l;IJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Ljava/util/concurrent/Callable;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/l<",
            "TT;>;IJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            ")",
            "Ljava/util/concurrent/Callable<",
            "Lio/reactivex/flowables/a<",
            "TT;>;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/flowable/t1$b;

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
    invoke-direct/range {v0 .. v6}, Lio/reactivex/internal/operators/flowable/t1$b;-><init>(Lio/reactivex/l;IJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)V

    .line 11
    return-object v0
.end method

.method public static g(Lio/reactivex/l;JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Ljava/util/concurrent/Callable;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/l<",
            "TT;>;J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            ")",
            "Ljava/util/concurrent/Callable<",
            "Lio/reactivex/flowables/a<",
            "TT;>;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/flowable/t1$o;

    .line 3
    move-object v1, p0

    .line 4
    move-wide v2, p1

    .line 5
    move-object v4, p3

    .line 6
    move-object v5, p4

    .line 7
    invoke-direct/range {v0 .. v5}, Lio/reactivex/internal/operators/flowable/t1$o;-><init>(Lio/reactivex/l;JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)V

    .line 10
    return-object v0
.end method

.method public static h(Lqb/o;Lio/reactivex/j0;)Lqb/o;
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
            "Lio/reactivex/l<",
            "TT;>;+",
            "Lorg/reactivestreams/u<",
            "TR;>;>;",
            "Lio/reactivex/j0;",
            ")",
            "Lqb/o<",
            "Lio/reactivex/l<",
            "TT;>;",
            "Lorg/reactivestreams/u<",
            "TR;>;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/flowable/t1$h;

    .line 3
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/flowable/t1$h;-><init>(Lqb/o;Lio/reactivex/j0;)V

    .line 6
    return-object v0
.end method

.method public static i(Lqb/b;)Lqb/c;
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
    new-instance v0, Lio/reactivex/internal/operators/flowable/t1$j;

    .line 3
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/flowable/t1$j;-><init>(Lqb/b;)V

    .line 6
    return-object v0
.end method

.method public static j(Lqb/g;)Lqb/c;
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
    new-instance v0, Lio/reactivex/internal/operators/flowable/t1$k;

    .line 3
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/flowable/t1$k;-><init>(Lqb/g;)V

    .line 6
    return-object v0
.end method

.method public static k(Lorg/reactivestreams/v;)Lqb/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/v<",
            "TT;>;)",
            "Lqb/a;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/flowable/t1$l;

    .line 3
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/flowable/t1$l;-><init>(Lorg/reactivestreams/v;)V

    .line 6
    return-object v0
.end method

.method public static l(Lorg/reactivestreams/v;)Lqb/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/v<",
            "TT;>;)",
            "Lqb/g<",
            "Ljava/lang/Throwable;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/flowable/t1$m;

    .line 3
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/flowable/t1$m;-><init>(Lorg/reactivestreams/v;)V

    .line 6
    return-object v0
.end method

.method public static m(Lorg/reactivestreams/v;)Lqb/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/v<",
            "TT;>;)",
            "Lqb/g<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/flowable/t1$n;

    .line 3
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/flowable/t1$n;-><init>(Lorg/reactivestreams/v;)V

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
            "Lorg/reactivestreams/u<",
            "+TT;>;>;",
            "Lorg/reactivestreams/u<",
            "+TR;>;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/flowable/t1$p;

    .line 3
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/flowable/t1$p;-><init>(Lqb/o;)V

    .line 6
    return-object v0
.end method

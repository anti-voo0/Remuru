.class public abstract Lio/reactivex/s;
.super Ljava/lang/Object;
.source "Maybe.java"

# interfaces
.implements Lio/reactivex/y;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lio/reactivex/y<",
        "TT;>;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static amb(Ljava/lang/Iterable;)Lio/reactivex/s;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lio/reactivex/y<",
            "+TT;>;>;)",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "sources is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/maybe/b;

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, v1, p0}, Lio/reactivex/internal/operators/maybe/b;-><init>([Lio/reactivex/y;Ljava/lang/Iterable;)V

    .line 12
    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static varargs ambArray([Lio/reactivex/y;)Lio/reactivex/s;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([",
            "Lio/reactivex/y<",
            "+TT;>;)",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    array-length v0, p0

    .line 2
    if-nez v0, :cond_0

    .line 4
    invoke-static {}, Lio/reactivex/s;->empty()Lio/reactivex/s;

    .line 7
    move-result-object p0

    .line 8
    return-object p0

    .line 9
    :cond_0
    array-length v0, p0

    .line 10
    const/4 v1, 0x1

    .line 11
    if-ne v0, v1, :cond_1

    .line 13
    const/4 v0, 0x0

    .line 14
    aget-object p0, p0, v0

    .line 16
    invoke-static {p0}, Lio/reactivex/s;->wrap(Lio/reactivex/y;)Lio/reactivex/s;

    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :cond_1
    new-instance v0, Lio/reactivex/internal/operators/maybe/b;

    .line 23
    const/4 v1, 0x0

    .line 24
    invoke-direct {v0, p0, v1}, Lio/reactivex/internal/operators/maybe/b;-><init>([Lio/reactivex/y;Ljava/lang/Iterable;)V

    .line 27
    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    .line 30
    move-result-object p0

    .line 31
    return-object p0
.end method

.method public static concat(Lio/reactivex/y;Lio/reactivex/y;)Lio/reactivex/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/y<",
            "+TT;>;",
            "Lio/reactivex/y<",
            "+TT;>;)",
            "Lio/reactivex/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->FULL:Lpb/a;
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 3
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    const/4 v0, 0x2

    .line 5
    new-array v0, v0, [Lio/reactivex/y;

    const/4 v1, 0x0

    aput-object p0, v0, v1

    const/4 p0, 0x1

    aput-object p1, v0, p0

    invoke-static {v0}, Lio/reactivex/s;->concatArray([Lio/reactivex/y;)Lio/reactivex/l;

    move-result-object p0

    return-object p0
.end method

.method public static concat(Lio/reactivex/y;Lio/reactivex/y;Lio/reactivex/y;)Lio/reactivex/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/y<",
            "+TT;>;",
            "Lio/reactivex/y<",
            "+TT;>;",
            "Lio/reactivex/y<",
            "+TT;>;)",
            "Lio/reactivex/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->FULL:Lpb/a;
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 6
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 7
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    const-string v0, "source3 is null"

    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    const/4 v0, 0x3

    .line 9
    new-array v0, v0, [Lio/reactivex/y;

    const/4 v1, 0x0

    aput-object p0, v0, v1

    const/4 p0, 0x1

    aput-object p1, v0, p0

    const/4 p0, 0x2

    aput-object p2, v0, p0

    invoke-static {v0}, Lio/reactivex/s;->concatArray([Lio/reactivex/y;)Lio/reactivex/l;

    move-result-object p0

    return-object p0
.end method

.method public static concat(Lio/reactivex/y;Lio/reactivex/y;Lio/reactivex/y;Lio/reactivex/y;)Lio/reactivex/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/y<",
            "+TT;>;",
            "Lio/reactivex/y<",
            "+TT;>;",
            "Lio/reactivex/y<",
            "+TT;>;",
            "Lio/reactivex/y<",
            "+TT;>;)",
            "Lio/reactivex/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->FULL:Lpb/a;
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 10
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    const-string v0, "source3 is null"

    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 13
    const-string v0, "source4 is null"

    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    const/4 v0, 0x4

    .line 14
    new-array v0, v0, [Lio/reactivex/y;

    const/4 v1, 0x0

    aput-object p0, v0, v1

    const/4 p0, 0x1

    aput-object p1, v0, p0

    const/4 p0, 0x2

    aput-object p2, v0, p0

    const/4 p0, 0x3

    aput-object p3, v0, p0

    invoke-static {v0}, Lio/reactivex/s;->concatArray([Lio/reactivex/y;)Lio/reactivex/l;

    move-result-object p0

    return-object p0
.end method

.method public static concat(Ljava/lang/Iterable;)Lio/reactivex/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lio/reactivex/y<",
            "+TT;>;>;)",
            "Lio/reactivex/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->FULL:Lpb/a;
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "sources is null"

    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    new-instance v0, Lio/reactivex/internal/operators/maybe/g;

    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/maybe/g;-><init>(Ljava/lang/Iterable;)V

    invoke-static {v0}, Lio/reactivex/plugins/a;->P(Lio/reactivex/l;)Lio/reactivex/l;

    move-result-object p0

    return-object p0
.end method

.method public static concat(Lorg/reactivestreams/u;)Lio/reactivex/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/u<",
            "+",
            "Lio/reactivex/y<",
            "+TT;>;>;)",
            "Lio/reactivex/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->FULL:Lpb/a;
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    const/4 v0, 0x2

    .line 15
    invoke-static {p0, v0}, Lio/reactivex/s;->concat(Lorg/reactivestreams/u;I)Lio/reactivex/l;

    move-result-object p0

    return-object p0
.end method

.method public static concat(Lorg/reactivestreams/u;I)Lio/reactivex/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/u<",
            "+",
            "Lio/reactivex/y<",
            "+TT;>;>;I)",
            "Lio/reactivex/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->FULL:Lpb/a;
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 16
    const-string v0, "sources is null"

    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 17
    const-string v0, "prefetch"

    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 18
    new-instance v0, Lio/reactivex/internal/operators/flowable/a0;

    .line 19
    sget-object v1, Lio/reactivex/internal/operators/maybe/o1;->INSTANCE:Lio/reactivex/internal/operators/maybe/o1;

    .line 20
    sget-object v2, Lio/reactivex/internal/util/j;->IMMEDIATE:Lio/reactivex/internal/util/j;

    invoke-direct {v0, p0, v1, p1, v2}, Lio/reactivex/internal/operators/flowable/a0;-><init>(Lorg/reactivestreams/u;Lqb/o;ILio/reactivex/internal/util/j;)V

    invoke-static {v0}, Lio/reactivex/plugins/a;->P(Lio/reactivex/l;)Lio/reactivex/l;

    move-result-object p0

    return-object p0
.end method

.method public static varargs concatArray([Lio/reactivex/y;)Lio/reactivex/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([",
            "Lio/reactivex/y<",
            "+TT;>;)",
            "Lio/reactivex/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->FULL:Lpb/a;
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "sources is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    array-length v0, p0

    .line 7
    if-nez v0, :cond_0

    .line 9
    invoke-static {}, Lio/reactivex/l;->empty()Lio/reactivex/l;

    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    array-length v0, p0

    .line 15
    const/4 v1, 0x1

    .line 16
    if-ne v0, v1, :cond_1

    .line 18
    new-instance v0, Lio/reactivex/internal/operators/maybe/m1;

    .line 20
    const/4 v1, 0x0

    .line 21
    aget-object p0, p0, v1

    .line 23
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/maybe/m1;-><init>(Lio/reactivex/y;)V

    .line 26
    invoke-static {v0}, Lio/reactivex/plugins/a;->P(Lio/reactivex/l;)Lio/reactivex/l;

    .line 29
    move-result-object p0

    .line 30
    return-object p0

    .line 31
    :cond_1
    new-instance v0, Lio/reactivex/internal/operators/maybe/e;

    .line 33
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/maybe/e;-><init>([Lio/reactivex/y;)V

    .line 36
    invoke-static {v0}, Lio/reactivex/plugins/a;->P(Lio/reactivex/l;)Lio/reactivex/l;

    .line 39
    move-result-object p0

    .line 40
    return-object p0
.end method

.method public static varargs concatArrayDelayError([Lio/reactivex/y;)Lio/reactivex/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([",
            "Lio/reactivex/y<",
            "+TT;>;)",
            "Lio/reactivex/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->FULL:Lpb/a;
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    array-length v0, p0

    .line 2
    if-nez v0, :cond_0

    .line 4
    invoke-static {}, Lio/reactivex/l;->empty()Lio/reactivex/l;

    .line 7
    move-result-object p0

    .line 8
    return-object p0

    .line 9
    :cond_0
    array-length v0, p0

    .line 10
    const/4 v1, 0x1

    .line 11
    if-ne v0, v1, :cond_1

    .line 13
    new-instance v0, Lio/reactivex/internal/operators/maybe/m1;

    .line 15
    const/4 v1, 0x0

    .line 16
    aget-object p0, p0, v1

    .line 18
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/maybe/m1;-><init>(Lio/reactivex/y;)V

    .line 21
    invoke-static {v0}, Lio/reactivex/plugins/a;->P(Lio/reactivex/l;)Lio/reactivex/l;

    .line 24
    move-result-object p0

    .line 25
    return-object p0

    .line 26
    :cond_1
    new-instance v0, Lio/reactivex/internal/operators/maybe/f;

    .line 28
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/maybe/f;-><init>([Lio/reactivex/y;)V

    .line 31
    invoke-static {v0}, Lio/reactivex/plugins/a;->P(Lio/reactivex/l;)Lio/reactivex/l;

    .line 34
    move-result-object p0

    .line 35
    return-object p0
.end method

.method public static varargs concatArrayEager([Lio/reactivex/y;)Lio/reactivex/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([",
            "Lio/reactivex/y<",
            "+TT;>;)",
            "Lio/reactivex/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->FULL:Lpb/a;
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Lio/reactivex/l;->fromArray([Ljava/lang/Object;)Lio/reactivex/l;

    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Lio/reactivex/internal/operators/maybe/o1;->INSTANCE:Lio/reactivex/internal/operators/maybe/o1;

    .line 7
    invoke-virtual {p0, v0}, Lio/reactivex/l;->concatMapEager(Lqb/o;)Lio/reactivex/l;

    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static concatDelayError(Ljava/lang/Iterable;)Lio/reactivex/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lio/reactivex/y<",
            "+TT;>;>;)",
            "Lio/reactivex/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->FULL:Lpb/a;
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "sources is null"

    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    invoke-static {p0}, Lio/reactivex/l;->fromIterable(Ljava/lang/Iterable;)Lio/reactivex/l;

    move-result-object p0

    .line 3
    sget-object v0, Lio/reactivex/internal/operators/maybe/o1;->INSTANCE:Lio/reactivex/internal/operators/maybe/o1;

    .line 4
    invoke-virtual {p0, v0}, Lio/reactivex/l;->concatMapDelayError(Lqb/o;)Lio/reactivex/l;

    move-result-object p0

    return-object p0
.end method

.method public static concatDelayError(Lorg/reactivestreams/u;)Lio/reactivex/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/u<",
            "+",
            "Lio/reactivex/y<",
            "+TT;>;>;)",
            "Lio/reactivex/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->FULL:Lpb/a;
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 5
    invoke-static {p0}, Lio/reactivex/l;->fromPublisher(Lorg/reactivestreams/u;)Lio/reactivex/l;

    move-result-object p0

    .line 6
    sget-object v0, Lio/reactivex/internal/operators/maybe/o1;->INSTANCE:Lio/reactivex/internal/operators/maybe/o1;

    .line 7
    invoke-virtual {p0, v0}, Lio/reactivex/l;->concatMapDelayError(Lqb/o;)Lio/reactivex/l;

    move-result-object p0

    return-object p0
.end method

.method public static concatEager(Ljava/lang/Iterable;)Lio/reactivex/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lio/reactivex/y<",
            "+TT;>;>;)",
            "Lio/reactivex/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->FULL:Lpb/a;
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Lio/reactivex/l;->fromIterable(Ljava/lang/Iterable;)Lio/reactivex/l;

    move-result-object p0

    .line 2
    sget-object v0, Lio/reactivex/internal/operators/maybe/o1;->INSTANCE:Lio/reactivex/internal/operators/maybe/o1;

    .line 3
    invoke-virtual {p0, v0}, Lio/reactivex/l;->concatMapEager(Lqb/o;)Lio/reactivex/l;

    move-result-object p0

    return-object p0
.end method

.method public static concatEager(Lorg/reactivestreams/u;)Lio/reactivex/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/u<",
            "+",
            "Lio/reactivex/y<",
            "+TT;>;>;)",
            "Lio/reactivex/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->FULL:Lpb/a;
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 4
    invoke-static {p0}, Lio/reactivex/l;->fromPublisher(Lorg/reactivestreams/u;)Lio/reactivex/l;

    move-result-object p0

    .line 5
    sget-object v0, Lio/reactivex/internal/operators/maybe/o1;->INSTANCE:Lio/reactivex/internal/operators/maybe/o1;

    .line 6
    invoke-virtual {p0, v0}, Lio/reactivex/l;->concatMapEager(Lqb/o;)Lio/reactivex/l;

    move-result-object p0

    return-object p0
.end method

.method public static create(Lio/reactivex/w;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/w<",
            "TT;>;)",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "onSubscribe is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/maybe/j;

    .line 8
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/maybe/j;-><init>(Lio/reactivex/w;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static defer(Ljava/util/concurrent/Callable;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Lio/reactivex/y<",
            "+TT;>;>;)",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "maybeSupplier is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/maybe/k;

    .line 8
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/maybe/k;-><init>(Ljava/util/concurrent/Callable;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static empty()Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">()",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lio/reactivex/internal/operators/maybe/u;->a:Lio/reactivex/internal/operators/maybe/u;

    .line 3
    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public static error(Ljava/lang/Throwable;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Throwable;",
            ")",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "exception is null"

    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    new-instance v0, Lio/reactivex/internal/operators/maybe/w;

    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/maybe/w;-><init>(Ljava/lang/Throwable;)V

    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    move-result-object p0

    return-object p0
.end method

.method public static error(Ljava/util/concurrent/Callable;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Ljava/lang/Throwable;",
            ">;)",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 3
    const-string v0, "errorSupplier is null"

    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    new-instance v0, Lio/reactivex/internal/operators/maybe/x;

    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/maybe/x;-><init>(Ljava/util/concurrent/Callable;)V

    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    move-result-object p0

    return-object p0
.end method

.method public static fromAction(Lqb/a;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/a;",
            ")",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "run is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/maybe/i0;

    .line 8
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/maybe/i0;-><init>(Lqb/a;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static fromCallable(Ljava/util/concurrent/Callable;)Lio/reactivex/s;
    .locals 1
    .param p0    # Ljava/util/concurrent/Callable;
        .annotation build Lpb/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "+TT;>;)",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "callable is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/maybe/j0;

    .line 8
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/maybe/j0;-><init>(Ljava/util/concurrent/Callable;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static fromCompletable(Lio/reactivex/i;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/i;",
            ")",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "completableSource is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/maybe/k0;

    .line 8
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/maybe/k0;-><init>(Lio/reactivex/i;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static fromFuture(Ljava/util/concurrent/Future;)Lio/reactivex/s;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Future<",
            "+TT;>;)",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "future is null"

    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    new-instance v0, Lio/reactivex/internal/operators/maybe/l0;

    const-wide/16 v1, 0x0

    const/4 v3, 0x0

    invoke-direct {v0, p0, v1, v2, v3}, Lio/reactivex/internal/operators/maybe/l0;-><init>(Ljava/util/concurrent/Future;JLjava/util/concurrent/TimeUnit;)V

    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    move-result-object p0

    return-object p0
.end method

.method public static fromFuture(Ljava/util/concurrent/Future;JLjava/util/concurrent/TimeUnit;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Future<",
            "+TT;>;J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 3
    const-string v0, "future is null"

    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    const-string v0, "unit is null"

    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 5
    new-instance v0, Lio/reactivex/internal/operators/maybe/l0;

    invoke-direct {v0, p0, p1, p2, p3}, Lio/reactivex/internal/operators/maybe/l0;-><init>(Ljava/util/concurrent/Future;JLjava/util/concurrent/TimeUnit;)V

    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    move-result-object p0

    return-object p0
.end method

.method public static fromRunnable(Ljava/lang/Runnable;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Runnable;",
            ")",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "run is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/maybe/m0;

    .line 8
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/maybe/m0;-><init>(Ljava/lang/Runnable;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static fromSingle(Lio/reactivex/q0;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/q0<",
            "TT;>;)",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "singleSource is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/maybe/n0;

    .line 8
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/maybe/n0;-><init>(Lio/reactivex/q0;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static just(Ljava/lang/Object;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;)",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "item is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/maybe/t0;

    .line 8
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/maybe/t0;-><init>(Ljava/lang/Object;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static merge(Lio/reactivex/y;Lio/reactivex/y;)Lio/reactivex/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/y<",
            "+TT;>;",
            "Lio/reactivex/y<",
            "+TT;>;)",
            "Lio/reactivex/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->FULL:Lpb/a;
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 10
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    const/4 v0, 0x2

    .line 12
    new-array v0, v0, [Lio/reactivex/y;

    const/4 v1, 0x0

    aput-object p0, v0, v1

    const/4 p0, 0x1

    aput-object p1, v0, p0

    invoke-static {v0}, Lio/reactivex/s;->mergeArray([Lio/reactivex/y;)Lio/reactivex/l;

    move-result-object p0

    return-object p0
.end method

.method public static merge(Lio/reactivex/y;Lio/reactivex/y;Lio/reactivex/y;)Lio/reactivex/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/y<",
            "+TT;>;",
            "Lio/reactivex/y<",
            "+TT;>;",
            "Lio/reactivex/y<",
            "+TT;>;)",
            "Lio/reactivex/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->FULL:Lpb/a;
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 13
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 15
    const-string v0, "source3 is null"

    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    const/4 v0, 0x3

    .line 16
    new-array v0, v0, [Lio/reactivex/y;

    const/4 v1, 0x0

    aput-object p0, v0, v1

    const/4 p0, 0x1

    aput-object p1, v0, p0

    const/4 p0, 0x2

    aput-object p2, v0, p0

    invoke-static {v0}, Lio/reactivex/s;->mergeArray([Lio/reactivex/y;)Lio/reactivex/l;

    move-result-object p0

    return-object p0
.end method

.method public static merge(Lio/reactivex/y;Lio/reactivex/y;Lio/reactivex/y;Lio/reactivex/y;)Lio/reactivex/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/y<",
            "+TT;>;",
            "Lio/reactivex/y<",
            "+TT;>;",
            "Lio/reactivex/y<",
            "+TT;>;",
            "Lio/reactivex/y<",
            "+TT;>;)",
            "Lio/reactivex/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->FULL:Lpb/a;
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 17
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 18
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    const-string v0, "source3 is null"

    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 20
    const-string v0, "source4 is null"

    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    const/4 v0, 0x4

    .line 21
    new-array v0, v0, [Lio/reactivex/y;

    const/4 v1, 0x0

    aput-object p0, v0, v1

    const/4 p0, 0x1

    aput-object p1, v0, p0

    const/4 p0, 0x2

    aput-object p2, v0, p0

    const/4 p0, 0x3

    aput-object p3, v0, p0

    invoke-static {v0}, Lio/reactivex/s;->mergeArray([Lio/reactivex/y;)Lio/reactivex/l;

    move-result-object p0

    return-object p0
.end method

.method public static merge(Ljava/lang/Iterable;)Lio/reactivex/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lio/reactivex/y<",
            "+TT;>;>;)",
            "Lio/reactivex/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->FULL:Lpb/a;
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Lio/reactivex/l;->fromIterable(Ljava/lang/Iterable;)Lio/reactivex/l;

    move-result-object p0

    invoke-static {p0}, Lio/reactivex/s;->merge(Lorg/reactivestreams/u;)Lio/reactivex/l;

    move-result-object p0

    return-object p0
.end method

.method public static merge(Lorg/reactivestreams/u;)Lio/reactivex/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/u<",
            "+",
            "Lio/reactivex/y<",
            "+TT;>;>;)",
            "Lio/reactivex/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->FULL:Lpb/a;
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    const v0, 0x7fffffff

    .line 2
    invoke-static {p0, v0}, Lio/reactivex/s;->merge(Lorg/reactivestreams/u;I)Lio/reactivex/l;

    move-result-object p0

    return-object p0
.end method

.method public static merge(Lorg/reactivestreams/u;I)Lio/reactivex/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/u<",
            "+",
            "Lio/reactivex/y<",
            "+TT;>;>;I)",
            "Lio/reactivex/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->FULL:Lpb/a;
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 3
    const-string v0, "source is null"

    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    const-string v0, "maxConcurrency"

    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 5
    new-instance v1, Lio/reactivex/internal/operators/flowable/e1;

    .line 6
    sget-object v3, Lio/reactivex/internal/operators/maybe/o1;->INSTANCE:Lio/reactivex/internal/operators/maybe/o1;

    const/4 v4, 0x0

    const/4 v6, 0x1

    move-object v2, p0

    move v5, p1

    .line 7
    invoke-direct/range {v1 .. v6}, Lio/reactivex/internal/operators/flowable/e1;-><init>(Lorg/reactivestreams/u;Lqb/o;ZII)V

    invoke-static {v1}, Lio/reactivex/plugins/a;->P(Lio/reactivex/l;)Lio/reactivex/l;

    move-result-object p0

    return-object p0
.end method

.method public static merge(Lio/reactivex/y;)Lio/reactivex/s;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/y<",
            "+",
            "Lio/reactivex/y<",
            "+TT;>;>;)",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 8
    const-string v0, "source is null"

    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    new-instance v0, Lio/reactivex/internal/operators/maybe/h0;

    invoke-static {}, Lio/reactivex/internal/functions/a;->k()Lqb/o;

    move-result-object v1

    invoke-direct {v0, p0, v1}, Lio/reactivex/internal/operators/maybe/h0;-><init>(Lio/reactivex/y;Lqb/o;)V

    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    move-result-object p0

    return-object p0
.end method

.method public static varargs mergeArray([Lio/reactivex/y;)Lio/reactivex/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([",
            "Lio/reactivex/y<",
            "+TT;>;)",
            "Lio/reactivex/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->FULL:Lpb/a;
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "sources is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    array-length v0, p0

    .line 7
    if-nez v0, :cond_0

    .line 9
    invoke-static {}, Lio/reactivex/l;->empty()Lio/reactivex/l;

    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    array-length v0, p0

    .line 15
    const/4 v1, 0x1

    .line 16
    if-ne v0, v1, :cond_1

    .line 18
    new-instance v0, Lio/reactivex/internal/operators/maybe/m1;

    .line 20
    const/4 v1, 0x0

    .line 21
    aget-object p0, p0, v1

    .line 23
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/maybe/m1;-><init>(Lio/reactivex/y;)V

    .line 26
    invoke-static {v0}, Lio/reactivex/plugins/a;->P(Lio/reactivex/l;)Lio/reactivex/l;

    .line 29
    move-result-object p0

    .line 30
    return-object p0

    .line 31
    :cond_1
    new-instance v0, Lio/reactivex/internal/operators/maybe/x0;

    .line 33
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/maybe/x0;-><init>([Lio/reactivex/y;)V

    .line 36
    invoke-static {v0}, Lio/reactivex/plugins/a;->P(Lio/reactivex/l;)Lio/reactivex/l;

    .line 39
    move-result-object p0

    .line 40
    return-object p0
.end method

.method public static varargs mergeArrayDelayError([Lio/reactivex/y;)Lio/reactivex/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([",
            "Lio/reactivex/y<",
            "+TT;>;)",
            "Lio/reactivex/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->FULL:Lpb/a;
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    array-length v0, p0

    .line 2
    if-nez v0, :cond_0

    .line 4
    invoke-static {}, Lio/reactivex/l;->empty()Lio/reactivex/l;

    .line 7
    move-result-object p0

    .line 8
    return-object p0

    .line 9
    :cond_0
    invoke-static {p0}, Lio/reactivex/l;->fromArray([Ljava/lang/Object;)Lio/reactivex/l;

    .line 12
    move-result-object v0

    .line 13
    sget-object v1, Lio/reactivex/internal/operators/maybe/o1;->INSTANCE:Lio/reactivex/internal/operators/maybe/o1;

    .line 15
    const/4 v2, 0x1

    .line 16
    array-length p0, p0

    .line 17
    invoke-virtual {v0, v1, v2, p0}, Lio/reactivex/l;->flatMap(Lqb/o;ZI)Lio/reactivex/l;

    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public static mergeDelayError(Lio/reactivex/y;Lio/reactivex/y;)Lio/reactivex/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/y<",
            "+TT;>;",
            "Lio/reactivex/y<",
            "+TT;>;)",
            "Lio/reactivex/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->FULL:Lpb/a;
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 10
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    const/4 v0, 0x2

    .line 12
    new-array v0, v0, [Lio/reactivex/y;

    const/4 v1, 0x0

    aput-object p0, v0, v1

    const/4 p0, 0x1

    aput-object p1, v0, p0

    invoke-static {v0}, Lio/reactivex/s;->mergeArrayDelayError([Lio/reactivex/y;)Lio/reactivex/l;

    move-result-object p0

    return-object p0
.end method

.method public static mergeDelayError(Lio/reactivex/y;Lio/reactivex/y;Lio/reactivex/y;)Lio/reactivex/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/y<",
            "+TT;>;",
            "Lio/reactivex/y<",
            "+TT;>;",
            "Lio/reactivex/y<",
            "+TT;>;)",
            "Lio/reactivex/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->FULL:Lpb/a;
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 13
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 15
    const-string v0, "source3 is null"

    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    const/4 v0, 0x3

    .line 16
    new-array v0, v0, [Lio/reactivex/y;

    const/4 v1, 0x0

    aput-object p0, v0, v1

    const/4 p0, 0x1

    aput-object p1, v0, p0

    const/4 p0, 0x2

    aput-object p2, v0, p0

    invoke-static {v0}, Lio/reactivex/s;->mergeArrayDelayError([Lio/reactivex/y;)Lio/reactivex/l;

    move-result-object p0

    return-object p0
.end method

.method public static mergeDelayError(Lio/reactivex/y;Lio/reactivex/y;Lio/reactivex/y;Lio/reactivex/y;)Lio/reactivex/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/y<",
            "+TT;>;",
            "Lio/reactivex/y<",
            "+TT;>;",
            "Lio/reactivex/y<",
            "+TT;>;",
            "Lio/reactivex/y<",
            "+TT;>;)",
            "Lio/reactivex/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->FULL:Lpb/a;
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 17
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 18
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    const-string v0, "source3 is null"

    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 20
    const-string v0, "source4 is null"

    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    const/4 v0, 0x4

    .line 21
    new-array v0, v0, [Lio/reactivex/y;

    const/4 v1, 0x0

    aput-object p0, v0, v1

    const/4 p0, 0x1

    aput-object p1, v0, p0

    const/4 p0, 0x2

    aput-object p2, v0, p0

    const/4 p0, 0x3

    aput-object p3, v0, p0

    invoke-static {v0}, Lio/reactivex/s;->mergeArrayDelayError([Lio/reactivex/y;)Lio/reactivex/l;

    move-result-object p0

    return-object p0
.end method

.method public static mergeDelayError(Ljava/lang/Iterable;)Lio/reactivex/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lio/reactivex/y<",
            "+TT;>;>;)",
            "Lio/reactivex/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->FULL:Lpb/a;
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Lio/reactivex/l;->fromIterable(Ljava/lang/Iterable;)Lio/reactivex/l;

    move-result-object p0

    .line 2
    sget-object v0, Lio/reactivex/internal/operators/maybe/o1;->INSTANCE:Lio/reactivex/internal/operators/maybe/o1;

    const/4 v1, 0x1

    .line 3
    invoke-virtual {p0, v0, v1}, Lio/reactivex/l;->flatMap(Lqb/o;Z)Lio/reactivex/l;

    move-result-object p0

    return-object p0
.end method

.method public static mergeDelayError(Lorg/reactivestreams/u;)Lio/reactivex/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/u<",
            "+",
            "Lio/reactivex/y<",
            "+TT;>;>;)",
            "Lio/reactivex/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->FULL:Lpb/a;
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    const v0, 0x7fffffff

    .line 4
    invoke-static {p0, v0}, Lio/reactivex/s;->mergeDelayError(Lorg/reactivestreams/u;I)Lio/reactivex/l;

    move-result-object p0

    return-object p0
.end method

.method public static mergeDelayError(Lorg/reactivestreams/u;I)Lio/reactivex/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/u<",
            "+",
            "Lio/reactivex/y<",
            "+TT;>;>;I)",
            "Lio/reactivex/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->FULL:Lpb/a;
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 5
    const-string v0, "source is null"

    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "maxConcurrency"

    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 7
    new-instance v1, Lio/reactivex/internal/operators/flowable/e1;

    .line 8
    sget-object v3, Lio/reactivex/internal/operators/maybe/o1;->INSTANCE:Lio/reactivex/internal/operators/maybe/o1;

    const/4 v4, 0x1

    const/4 v6, 0x1

    move-object v2, p0

    move v5, p1

    .line 9
    invoke-direct/range {v1 .. v6}, Lio/reactivex/internal/operators/flowable/e1;-><init>(Lorg/reactivestreams/u;Lqb/o;ZII)V

    invoke-static {v1}, Lio/reactivex/plugins/a;->P(Lio/reactivex/l;)Lio/reactivex/l;

    move-result-object p0

    return-object p0
.end method

.method public static never()Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">()",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lio/reactivex/internal/operators/maybe/y0;->a:Lio/reactivex/internal/operators/maybe/y0;

    .line 3
    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public static sequenceEqual(Lio/reactivex/y;Lio/reactivex/y;)Lio/reactivex/k0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/y<",
            "+TT;>;",
            "Lio/reactivex/y<",
            "+TT;>;)",
            "Lio/reactivex/k0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lio/reactivex/internal/functions/b;->d()Lqb/d;

    move-result-object v0

    invoke-static {p0, p1, v0}, Lio/reactivex/s;->sequenceEqual(Lio/reactivex/y;Lio/reactivex/y;Lqb/d;)Lio/reactivex/k0;

    move-result-object p0

    return-object p0
.end method

.method public static sequenceEqual(Lio/reactivex/y;Lio/reactivex/y;Lqb/d;)Lio/reactivex/k0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/y<",
            "+TT;>;",
            "Lio/reactivex/y<",
            "+TT;>;",
            "Lqb/d<",
            "-TT;-TT;>;)",
            "Lio/reactivex/k0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 2
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 3
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    const-string v0, "isEqual is null"

    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 5
    new-instance v0, Lio/reactivex/internal/operators/maybe/v;

    invoke-direct {v0, p0, p1, p2}, Lio/reactivex/internal/operators/maybe/v;-><init>(Lio/reactivex/y;Lio/reactivex/y;Lqb/d;)V

    invoke-static {v0}, Lio/reactivex/plugins/a;->S(Lio/reactivex/k0;)Lio/reactivex/k0;

    move-result-object p0

    return-object p0
.end method

.method public static timer(JLjava/util/concurrent/TimeUnit;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lio/reactivex/s<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "io.reactivex:computation"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lio/reactivex/schedulers/b;->a()Lio/reactivex/j0;

    move-result-object v0

    invoke-static {p0, p1, p2, v0}, Lio/reactivex/s;->timer(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/s;

    move-result-object p0

    return-object p0
.end method

.method public static timer(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/s;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            ")",
            "Lio/reactivex/s<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 2
    const-string v0, "unit is null"

    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 3
    const-string v0, "scheduler is null"

    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    new-instance v0, Lio/reactivex/internal/operators/maybe/l1;

    const-wide/16 v1, 0x0

    invoke-static {v1, v2, p0, p1}, Ljava/lang/Math;->max(JJ)J

    move-result-wide p0

    invoke-direct {v0, p0, p1, p2, p3}, Lio/reactivex/internal/operators/maybe/l1;-><init>(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)V

    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    move-result-object p0

    return-object p0
.end method

.method public static unsafeCreate(Lio/reactivex/y;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/y<",
            "TT;>;)",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    instance-of v0, p0, Lio/reactivex/s;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const-string v0, "onSubscribe is null"

    .line 7
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    new-instance v0, Lio/reactivex/internal/operators/maybe/q1;

    .line 12
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/maybe/q1;-><init>(Lio/reactivex/y;)V

    .line 15
    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    .line 18
    move-result-object p0

    .line 19
    return-object p0

    .line 20
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 22
    const-string v0, "unsafeCreate(Maybe) should be upgraded"

    .line 24
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 27
    throw p0
.end method

.method public static using(Ljava/util/concurrent/Callable;Lqb/o;Lqb/g;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "D:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "+TD;>;",
            "Lqb/o<",
            "-TD;+",
            "Lio/reactivex/y<",
            "+TT;>;>;",
            "Lqb/g<",
            "-TD;>;)",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    const/4 v0, 0x1

    .line 1
    invoke-static {p0, p1, p2, v0}, Lio/reactivex/s;->using(Ljava/util/concurrent/Callable;Lqb/o;Lqb/g;Z)Lio/reactivex/s;

    move-result-object p0

    return-object p0
.end method

.method public static using(Ljava/util/concurrent/Callable;Lqb/o;Lqb/g;Z)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "D:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "+TD;>;",
            "Lqb/o<",
            "-TD;+",
            "Lio/reactivex/y<",
            "+TT;>;>;",
            "Lqb/g<",
            "-TD;>;Z)",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 2
    const-string v0, "resourceSupplier is null"

    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 3
    const-string v0, "sourceSupplier is null"

    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    const-string v0, "disposer is null"

    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 5
    new-instance v0, Lio/reactivex/internal/operators/maybe/s1;

    invoke-direct {v0, p0, p1, p2, p3}, Lio/reactivex/internal/operators/maybe/s1;-><init>(Ljava/util/concurrent/Callable;Lqb/o;Lqb/g;Z)V

    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    move-result-object p0

    return-object p0
.end method

.method public static wrap(Lio/reactivex/y;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/y<",
            "TT;>;)",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    instance-of v0, p0, Lio/reactivex/s;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p0, Lio/reactivex/s;

    .line 7
    invoke-static {p0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    const-string v0, "onSubscribe is null"

    .line 14
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 17
    new-instance v0, Lio/reactivex/internal/operators/maybe/q1;

    .line 19
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/maybe/q1;-><init>(Lio/reactivex/y;)V

    .line 22
    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public static zip(Lio/reactivex/y;Lio/reactivex/y;Lio/reactivex/y;Lio/reactivex/y;Lio/reactivex/y;Lio/reactivex/y;Lio/reactivex/y;Lio/reactivex/y;Lio/reactivex/y;Lqb/n;)Lio/reactivex/s;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "T3:",
            "Ljava/lang/Object;",
            "T4:",
            "Ljava/lang/Object;",
            "T5:",
            "Ljava/lang/Object;",
            "T6:",
            "Ljava/lang/Object;",
            "T7:",
            "Ljava/lang/Object;",
            "T8:",
            "Ljava/lang/Object;",
            "T9:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/y<",
            "+TT1;>;",
            "Lio/reactivex/y<",
            "+TT2;>;",
            "Lio/reactivex/y<",
            "+TT3;>;",
            "Lio/reactivex/y<",
            "+TT4;>;",
            "Lio/reactivex/y<",
            "+TT5;>;",
            "Lio/reactivex/y<",
            "+TT6;>;",
            "Lio/reactivex/y<",
            "+TT7;>;",
            "Lio/reactivex/y<",
            "+TT8;>;",
            "Lio/reactivex/y<",
            "+TT9;>;",
            "Lqb/n<",
            "-TT1;-TT2;-TT3;-TT4;-TT5;-TT6;-TT7;-TT8;-TT9;+TR;>;)",
            "Lio/reactivex/s<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 46
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 47
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 48
    const-string v0, "source3 is null"

    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 49
    const-string v0, "source4 is null"

    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 50
    const-string v0, "source5 is null"

    invoke-static {p4, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 51
    const-string v0, "source6 is null"

    invoke-static {p5, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 52
    const-string v0, "source7 is null"

    invoke-static {p6, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 53
    const-string v0, "source8 is null"

    invoke-static {p7, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 54
    const-string v0, "source9 is null"

    invoke-static {p8, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 55
    invoke-static {p9}, Lio/reactivex/internal/functions/a;->E(Lqb/n;)Lqb/o;

    move-result-object p9

    const/16 v0, 0x9

    new-array v0, v0, [Lio/reactivex/y;

    const/4 v1, 0x0

    aput-object p0, v0, v1

    const/4 p0, 0x1

    aput-object p1, v0, p0

    const/4 p0, 0x2

    aput-object p2, v0, p0

    const/4 p0, 0x3

    aput-object p3, v0, p0

    const/4 p0, 0x4

    aput-object p4, v0, p0

    const/4 p0, 0x5

    aput-object p5, v0, p0

    const/4 p0, 0x6

    aput-object p6, v0, p0

    const/4 p0, 0x7

    aput-object p7, v0, p0

    const/16 p0, 0x8

    aput-object p8, v0, p0

    invoke-static {p9, v0}, Lio/reactivex/s;->zipArray(Lqb/o;[Lio/reactivex/y;)Lio/reactivex/s;

    move-result-object p0

    return-object p0
.end method

.method public static zip(Lio/reactivex/y;Lio/reactivex/y;Lio/reactivex/y;Lio/reactivex/y;Lio/reactivex/y;Lio/reactivex/y;Lio/reactivex/y;Lio/reactivex/y;Lqb/m;)Lio/reactivex/s;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "T3:",
            "Ljava/lang/Object;",
            "T4:",
            "Ljava/lang/Object;",
            "T5:",
            "Ljava/lang/Object;",
            "T6:",
            "Ljava/lang/Object;",
            "T7:",
            "Ljava/lang/Object;",
            "T8:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/y<",
            "+TT1;>;",
            "Lio/reactivex/y<",
            "+TT2;>;",
            "Lio/reactivex/y<",
            "+TT3;>;",
            "Lio/reactivex/y<",
            "+TT4;>;",
            "Lio/reactivex/y<",
            "+TT5;>;",
            "Lio/reactivex/y<",
            "+TT6;>;",
            "Lio/reactivex/y<",
            "+TT7;>;",
            "Lio/reactivex/y<",
            "+TT8;>;",
            "Lqb/m<",
            "-TT1;-TT2;-TT3;-TT4;-TT5;-TT6;-TT7;-TT8;+TR;>;)",
            "Lio/reactivex/s<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 37
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 38
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 39
    const-string v0, "source3 is null"

    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 40
    const-string v0, "source4 is null"

    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 41
    const-string v0, "source5 is null"

    invoke-static {p4, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 42
    const-string v0, "source6 is null"

    invoke-static {p5, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 43
    const-string v0, "source7 is null"

    invoke-static {p6, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 44
    const-string v0, "source8 is null"

    invoke-static {p7, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 45
    invoke-static {p8}, Lio/reactivex/internal/functions/a;->D(Lqb/m;)Lqb/o;

    move-result-object p8

    const/16 v0, 0x8

    new-array v0, v0, [Lio/reactivex/y;

    const/4 v1, 0x0

    aput-object p0, v0, v1

    const/4 p0, 0x1

    aput-object p1, v0, p0

    const/4 p0, 0x2

    aput-object p2, v0, p0

    const/4 p0, 0x3

    aput-object p3, v0, p0

    const/4 p0, 0x4

    aput-object p4, v0, p0

    const/4 p0, 0x5

    aput-object p5, v0, p0

    const/4 p0, 0x6

    aput-object p6, v0, p0

    const/4 p0, 0x7

    aput-object p7, v0, p0

    invoke-static {p8, v0}, Lio/reactivex/s;->zipArray(Lqb/o;[Lio/reactivex/y;)Lio/reactivex/s;

    move-result-object p0

    return-object p0
.end method

.method public static zip(Lio/reactivex/y;Lio/reactivex/y;Lio/reactivex/y;Lio/reactivex/y;Lio/reactivex/y;Lio/reactivex/y;Lio/reactivex/y;Lqb/l;)Lio/reactivex/s;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "T3:",
            "Ljava/lang/Object;",
            "T4:",
            "Ljava/lang/Object;",
            "T5:",
            "Ljava/lang/Object;",
            "T6:",
            "Ljava/lang/Object;",
            "T7:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/y<",
            "+TT1;>;",
            "Lio/reactivex/y<",
            "+TT2;>;",
            "Lio/reactivex/y<",
            "+TT3;>;",
            "Lio/reactivex/y<",
            "+TT4;>;",
            "Lio/reactivex/y<",
            "+TT5;>;",
            "Lio/reactivex/y<",
            "+TT6;>;",
            "Lio/reactivex/y<",
            "+TT7;>;",
            "Lqb/l<",
            "-TT1;-TT2;-TT3;-TT4;-TT5;-TT6;-TT7;+TR;>;)",
            "Lio/reactivex/s<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 29
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 30
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 31
    const-string v0, "source3 is null"

    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 32
    const-string v0, "source4 is null"

    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 33
    const-string v0, "source5 is null"

    invoke-static {p4, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 34
    const-string v0, "source6 is null"

    invoke-static {p5, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 35
    const-string v0, "source7 is null"

    invoke-static {p6, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 36
    invoke-static {p7}, Lio/reactivex/internal/functions/a;->C(Lqb/l;)Lqb/o;

    move-result-object p7

    const/4 v0, 0x7

    new-array v0, v0, [Lio/reactivex/y;

    const/4 v1, 0x0

    aput-object p0, v0, v1

    const/4 p0, 0x1

    aput-object p1, v0, p0

    const/4 p0, 0x2

    aput-object p2, v0, p0

    const/4 p0, 0x3

    aput-object p3, v0, p0

    const/4 p0, 0x4

    aput-object p4, v0, p0

    const/4 p0, 0x5

    aput-object p5, v0, p0

    const/4 p0, 0x6

    aput-object p6, v0, p0

    invoke-static {p7, v0}, Lio/reactivex/s;->zipArray(Lqb/o;[Lio/reactivex/y;)Lio/reactivex/s;

    move-result-object p0

    return-object p0
.end method

.method public static zip(Lio/reactivex/y;Lio/reactivex/y;Lio/reactivex/y;Lio/reactivex/y;Lio/reactivex/y;Lio/reactivex/y;Lqb/k;)Lio/reactivex/s;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "T3:",
            "Ljava/lang/Object;",
            "T4:",
            "Ljava/lang/Object;",
            "T5:",
            "Ljava/lang/Object;",
            "T6:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/y<",
            "+TT1;>;",
            "Lio/reactivex/y<",
            "+TT2;>;",
            "Lio/reactivex/y<",
            "+TT3;>;",
            "Lio/reactivex/y<",
            "+TT4;>;",
            "Lio/reactivex/y<",
            "+TT5;>;",
            "Lio/reactivex/y<",
            "+TT6;>;",
            "Lqb/k<",
            "-TT1;-TT2;-TT3;-TT4;-TT5;-TT6;+TR;>;)",
            "Lio/reactivex/s<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 22
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 23
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 24
    const-string v0, "source3 is null"

    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 25
    const-string v0, "source4 is null"

    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 26
    const-string v0, "source5 is null"

    invoke-static {p4, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 27
    const-string v0, "source6 is null"

    invoke-static {p5, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 28
    invoke-static {p6}, Lio/reactivex/internal/functions/a;->B(Lqb/k;)Lqb/o;

    move-result-object p6

    const/4 v0, 0x6

    new-array v0, v0, [Lio/reactivex/y;

    const/4 v1, 0x0

    aput-object p0, v0, v1

    const/4 p0, 0x1

    aput-object p1, v0, p0

    const/4 p0, 0x2

    aput-object p2, v0, p0

    const/4 p0, 0x3

    aput-object p3, v0, p0

    const/4 p0, 0x4

    aput-object p4, v0, p0

    const/4 p0, 0x5

    aput-object p5, v0, p0

    invoke-static {p6, v0}, Lio/reactivex/s;->zipArray(Lqb/o;[Lio/reactivex/y;)Lio/reactivex/s;

    move-result-object p0

    return-object p0
.end method

.method public static zip(Lio/reactivex/y;Lio/reactivex/y;Lio/reactivex/y;Lio/reactivex/y;Lio/reactivex/y;Lqb/j;)Lio/reactivex/s;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "T3:",
            "Ljava/lang/Object;",
            "T4:",
            "Ljava/lang/Object;",
            "T5:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/y<",
            "+TT1;>;",
            "Lio/reactivex/y<",
            "+TT2;>;",
            "Lio/reactivex/y<",
            "+TT3;>;",
            "Lio/reactivex/y<",
            "+TT4;>;",
            "Lio/reactivex/y<",
            "+TT5;>;",
            "Lqb/j<",
            "-TT1;-TT2;-TT3;-TT4;-TT5;+TR;>;)",
            "Lio/reactivex/s<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 16
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 17
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 18
    const-string v0, "source3 is null"

    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    const-string v0, "source4 is null"

    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 20
    const-string v0, "source5 is null"

    invoke-static {p4, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 21
    invoke-static {p5}, Lio/reactivex/internal/functions/a;->A(Lqb/j;)Lqb/o;

    move-result-object p5

    const/4 v0, 0x5

    new-array v0, v0, [Lio/reactivex/y;

    const/4 v1, 0x0

    aput-object p0, v0, v1

    const/4 p0, 0x1

    aput-object p1, v0, p0

    const/4 p0, 0x2

    aput-object p2, v0, p0

    const/4 p0, 0x3

    aput-object p3, v0, p0

    const/4 p0, 0x4

    aput-object p4, v0, p0

    invoke-static {p5, v0}, Lio/reactivex/s;->zipArray(Lqb/o;[Lio/reactivex/y;)Lio/reactivex/s;

    move-result-object p0

    return-object p0
.end method

.method public static zip(Lio/reactivex/y;Lio/reactivex/y;Lio/reactivex/y;Lio/reactivex/y;Lqb/i;)Lio/reactivex/s;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "T3:",
            "Ljava/lang/Object;",
            "T4:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/y<",
            "+TT1;>;",
            "Lio/reactivex/y<",
            "+TT2;>;",
            "Lio/reactivex/y<",
            "+TT3;>;",
            "Lio/reactivex/y<",
            "+TT4;>;",
            "Lqb/i<",
            "-TT1;-TT2;-TT3;-TT4;+TR;>;)",
            "Lio/reactivex/s<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 11
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 13
    const-string v0, "source3 is null"

    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    const-string v0, "source4 is null"

    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 15
    invoke-static {p4}, Lio/reactivex/internal/functions/a;->z(Lqb/i;)Lqb/o;

    move-result-object p4

    const/4 v0, 0x4

    new-array v0, v0, [Lio/reactivex/y;

    const/4 v1, 0x0

    aput-object p0, v0, v1

    const/4 p0, 0x1

    aput-object p1, v0, p0

    const/4 p0, 0x2

    aput-object p2, v0, p0

    const/4 p0, 0x3

    aput-object p3, v0, p0

    invoke-static {p4, v0}, Lio/reactivex/s;->zipArray(Lqb/o;[Lio/reactivex/y;)Lio/reactivex/s;

    move-result-object p0

    return-object p0
.end method

.method public static zip(Lio/reactivex/y;Lio/reactivex/y;Lio/reactivex/y;Lqb/h;)Lio/reactivex/s;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "T3:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/y<",
            "+TT1;>;",
            "Lio/reactivex/y<",
            "+TT2;>;",
            "Lio/reactivex/y<",
            "+TT3;>;",
            "Lqb/h<",
            "-TT1;-TT2;-TT3;+TR;>;)",
            "Lio/reactivex/s<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 7
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    const-string v0, "source3 is null"

    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    invoke-static {p3}, Lio/reactivex/internal/functions/a;->y(Lqb/h;)Lqb/o;

    move-result-object p3

    const/4 v0, 0x3

    new-array v0, v0, [Lio/reactivex/y;

    const/4 v1, 0x0

    aput-object p0, v0, v1

    const/4 p0, 0x1

    aput-object p1, v0, p0

    const/4 p0, 0x2

    aput-object p2, v0, p0

    invoke-static {p3, v0}, Lio/reactivex/s;->zipArray(Lqb/o;[Lio/reactivex/y;)Lio/reactivex/s;

    move-result-object p0

    return-object p0
.end method

.method public static zip(Lio/reactivex/y;Lio/reactivex/y;Lqb/c;)Lio/reactivex/s;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/y<",
            "+TT1;>;",
            "Lio/reactivex/y<",
            "+TT2;>;",
            "Lqb/c<",
            "-TT1;-TT2;+TR;>;)",
            "Lio/reactivex/s<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 4
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 5
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    invoke-static {p2}, Lio/reactivex/internal/functions/a;->x(Lqb/c;)Lqb/o;

    move-result-object p2

    const/4 v0, 0x2

    new-array v0, v0, [Lio/reactivex/y;

    const/4 v1, 0x0

    aput-object p0, v0, v1

    const/4 p0, 0x1

    aput-object p1, v0, p0

    invoke-static {p2, v0}, Lio/reactivex/s;->zipArray(Lqb/o;[Lio/reactivex/y;)Lio/reactivex/s;

    move-result-object p0

    return-object p0
.end method

.method public static zip(Ljava/lang/Iterable;Lqb/o;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lio/reactivex/y<",
            "+TT;>;>;",
            "Lqb/o<",
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;)",
            "Lio/reactivex/s<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "zipper is null"

    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    const-string v0, "sources is null"

    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 3
    new-instance v0, Lio/reactivex/internal/operators/maybe/u1;

    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/maybe/u1;-><init>(Ljava/lang/Iterable;Lqb/o;)V

    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    move-result-object p0

    return-object p0
.end method

.method public static varargs zipArray(Lqb/o;[Lio/reactivex/y;)Lio/reactivex/s;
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
            "+TR;>;[",
            "Lio/reactivex/y<",
            "+TT;>;)",
            "Lio/reactivex/s<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "sources is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    array-length v0, p1

    .line 7
    if-nez v0, :cond_0

    .line 9
    invoke-static {}, Lio/reactivex/s;->empty()Lio/reactivex/s;

    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    const-string v0, "zipper is null"

    .line 16
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    new-instance v0, Lio/reactivex/internal/operators/maybe/t1;

    .line 21
    invoke-direct {v0, p1, p0}, Lio/reactivex/internal/operators/maybe/t1;-><init>([Lio/reactivex/y;Lqb/o;)V

    .line 24
    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method


# virtual methods
.method public final ambWith(Lio/reactivex/y;)Lio/reactivex/s;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/y<",
            "+TT;>;)",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "other is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const/4 v0, 0x2

    .line 7
    new-array v0, v0, [Lio/reactivex/y;

    .line 9
    const/4 v1, 0x0

    .line 10
    aput-object p0, v0, v1

    .line 12
    const/4 v1, 0x1

    .line 13
    aput-object p1, v0, v1

    .line 15
    invoke-static {v0}, Lio/reactivex/s;->ambArray([Lio/reactivex/y;)Lio/reactivex/s;

    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public final as(Lio/reactivex/t;)Ljava/lang/Object;
    .locals 1
    .param p1    # Lio/reactivex/t;
        .annotation build Lpb/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/t<",
            "TT;+TR;>;)TR;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "converter is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    check-cast p1, Lio/reactivex/t;

    .line 8
    invoke-interface {p1, p0}, Lio/reactivex/t;->a(Lio/reactivex/s;)Ljava/lang/Object;

    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public final blockingGet()Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/observers/h;

    const/4 v1, 0x1

    .line 2
    invoke-direct {v0, v1}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    .line 3
    invoke-virtual {p0, v0}, Lio/reactivex/s;->subscribe(Lio/reactivex/v;)V

    .line 4
    invoke-virtual {v0}, Lio/reactivex/internal/observers/h;->b()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final blockingGet(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)TT;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 5
    const-string v0, "defaultValue is null"

    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/observers/h;

    const/4 v1, 0x1

    .line 7
    invoke-direct {v0, v1}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    .line 8
    invoke-virtual {p0, v0}, Lio/reactivex/s;->subscribe(Lio/reactivex/v;)V

    .line 9
    invoke-virtual {v0, p1}, Lio/reactivex/internal/observers/h;->c(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final cache()Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/maybe/c;

    .line 3
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/maybe/c;-><init>(Lio/reactivex/y;)V

    .line 6
    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final cast(Ljava/lang/Class;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "+TU;>;)",
            "Lio/reactivex/s<",
            "TU;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "clazz is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    invoke-static {p1}, Lio/reactivex/internal/functions/a;->e(Ljava/lang/Class;)Lqb/o;

    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1}, Lio/reactivex/s;->map(Lqb/o;)Lio/reactivex/s;

    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final compose(Lio/reactivex/z;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/z<",
            "-TT;+TR;>;)",
            "Lio/reactivex/s<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "transformer is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    check-cast p1, Lio/reactivex/z;

    .line 8
    invoke-interface {p1, p0}, Lio/reactivex/z;->a(Lio/reactivex/s;)Lio/reactivex/y;

    .line 11
    move-result-object p1

    .line 12
    invoke-static {p1}, Lio/reactivex/s;->wrap(Lio/reactivex/y;)Lio/reactivex/s;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final concatMap(Lqb/o;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/y<",
            "+TR;>;>;)",
            "Lio/reactivex/s<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "mapper is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/maybe/h0;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/maybe/h0;-><init>(Lio/reactivex/y;Lqb/o;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final concatWith(Lio/reactivex/y;)Lio/reactivex/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/y<",
            "+TT;>;)",
            "Lio/reactivex/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->FULL:Lpb/a;
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "other is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    invoke-static {p0, p1}, Lio/reactivex/s;->concat(Lio/reactivex/y;Lio/reactivex/y;)Lio/reactivex/l;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final contains(Ljava/lang/Object;)Lio/reactivex/k0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")",
            "Lio/reactivex/k0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "item is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/maybe/h;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/maybe/h;-><init>(Lio/reactivex/y;Ljava/lang/Object;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->S(Lio/reactivex/k0;)Lio/reactivex/k0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final count()Lio/reactivex/k0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lio/reactivex/k0<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/maybe/i;

    .line 3
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/maybe/i;-><init>(Lio/reactivex/y;)V

    .line 6
    invoke-static {v0}, Lio/reactivex/plugins/a;->S(Lio/reactivex/k0;)Lio/reactivex/k0;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final defaultIfEmpty(Ljava/lang/Object;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "defaultItem is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    invoke-static {p1}, Lio/reactivex/s;->just(Ljava/lang/Object;)Lio/reactivex/s;

    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1}, Lio/reactivex/s;->switchIfEmpty(Lio/reactivex/y;)Lio/reactivex/s;

    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final delay(JLjava/util/concurrent/TimeUnit;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "io.reactivex:computation"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lio/reactivex/schedulers/b;->a()Lio/reactivex/j0;

    move-result-object v0

    invoke-virtual {p0, p1, p2, p3, v0}, Lio/reactivex/s;->delay(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/s;

    move-result-object p1

    return-object p1
.end method

.method public final delay(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/s;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            ")",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 2
    const-string v0, "unit is null"

    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 3
    const-string v0, "scheduler is null"

    invoke-static {p4, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    new-instance v1, Lio/reactivex/internal/operators/maybe/l;

    const-wide/16 v2, 0x0

    invoke-static {v2, v3, p1, p2}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v3

    move-object v2, p0

    move-object v5, p3

    move-object v6, p4

    invoke-direct/range {v1 .. v6}, Lio/reactivex/internal/operators/maybe/l;-><init>(Lio/reactivex/y;JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)V

    invoke-static {v1}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    move-result-object p1

    return-object p1
.end method

.method public final delay(Lorg/reactivestreams/u;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/u<",
            "TU;>;)",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->UNBOUNDED_IN:Lpb/a;
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 5
    const-string v0, "delayIndicator is null"

    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/maybe/m;

    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/maybe/m;-><init>(Lio/reactivex/y;Lorg/reactivestreams/u;)V

    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    move-result-object p1

    return-object p1
.end method

.method public final delaySubscription(JLjava/util/concurrent/TimeUnit;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "io.reactivex:computation"
    .end annotation

    .prologue
    .line 3
    invoke-static {}, Lio/reactivex/schedulers/b;->a()Lio/reactivex/j0;

    move-result-object v0

    invoke-virtual {p0, p1, p2, p3, v0}, Lio/reactivex/s;->delaySubscription(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/s;

    move-result-object p1

    return-object p1
.end method

.method public final delaySubscription(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/s;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            ")",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 4
    invoke-static {p1, p2, p3, p4}, Lio/reactivex/l;->timer(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/l;

    move-result-object p1

    invoke-virtual {p0, p1}, Lio/reactivex/s;->delaySubscription(Lorg/reactivestreams/u;)Lio/reactivex/s;

    move-result-object p1

    return-object p1
.end method

.method public final delaySubscription(Lorg/reactivestreams/u;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/u<",
            "TU;>;)",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->UNBOUNDED_IN:Lpb/a;
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "subscriptionIndicator is null"

    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    new-instance v0, Lio/reactivex/internal/operators/maybe/n;

    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/maybe/n;-><init>(Lio/reactivex/y;Lorg/reactivestreams/u;)V

    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    move-result-object p1

    return-object p1
.end method

.method public final doAfterSuccess(Lqb/g;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/g<",
            "-TT;>;)",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "onAfterSuccess is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/maybe/q;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/maybe/q;-><init>(Lio/reactivex/y;Lqb/g;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final doAfterTerminate(Lqb/a;)Lio/reactivex/s;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/a;",
            ")",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/maybe/d1;

    .line 3
    invoke-static {}, Lio/reactivex/internal/functions/a;->h()Lqb/g;

    .line 6
    move-result-object v2

    .line 7
    invoke-static {}, Lio/reactivex/internal/functions/a;->h()Lqb/g;

    .line 10
    move-result-object v3

    .line 11
    invoke-static {}, Lio/reactivex/internal/functions/a;->h()Lqb/g;

    .line 14
    move-result-object v4

    .line 15
    sget-object v5, Lio/reactivex/internal/functions/a;->c:Lqb/a;

    .line 17
    const-string v1, "onAfterTerminate is null"

    .line 19
    invoke-static {p1, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 22
    move-object v6, p1

    .line 23
    check-cast v6, Lqb/a;

    .line 25
    move-object v7, v5

    .line 26
    move-object v1, p0

    .line 27
    invoke-direct/range {v0 .. v7}, Lio/reactivex/internal/operators/maybe/d1;-><init>(Lio/reactivex/y;Lqb/g;Lqb/g;Lqb/g;Lqb/a;Lqb/a;Lqb/a;)V

    .line 30
    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    .line 33
    move-result-object p1

    .line 34
    return-object p1
.end method

.method public final doFinally(Lqb/a;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/a;",
            ")",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "onFinally is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/maybe/r;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/maybe/r;-><init>(Lio/reactivex/y;Lqb/a;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final doOnComplete(Lqb/a;)Lio/reactivex/s;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/a;",
            ")",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/maybe/d1;

    .line 3
    invoke-static {}, Lio/reactivex/internal/functions/a;->h()Lqb/g;

    .line 6
    move-result-object v2

    .line 7
    invoke-static {}, Lio/reactivex/internal/functions/a;->h()Lqb/g;

    .line 10
    move-result-object v3

    .line 11
    invoke-static {}, Lio/reactivex/internal/functions/a;->h()Lqb/g;

    .line 14
    move-result-object v4

    .line 15
    const-string v1, "onComplete is null"

    .line 17
    invoke-static {p1, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 20
    move-object v5, p1

    .line 21
    check-cast v5, Lqb/a;

    .line 23
    sget-object v6, Lio/reactivex/internal/functions/a;->c:Lqb/a;

    .line 25
    move-object v7, v6

    .line 26
    move-object v1, p0

    .line 27
    invoke-direct/range {v0 .. v7}, Lio/reactivex/internal/operators/maybe/d1;-><init>(Lio/reactivex/y;Lqb/g;Lqb/g;Lqb/g;Lqb/a;Lqb/a;Lqb/a;)V

    .line 30
    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    .line 33
    move-result-object p1

    .line 34
    return-object p1
.end method

.method public final doOnDispose(Lqb/a;)Lio/reactivex/s;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/a;",
            ")",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/maybe/d1;

    .line 3
    invoke-static {}, Lio/reactivex/internal/functions/a;->h()Lqb/g;

    .line 6
    move-result-object v2

    .line 7
    invoke-static {}, Lio/reactivex/internal/functions/a;->h()Lqb/g;

    .line 10
    move-result-object v3

    .line 11
    invoke-static {}, Lio/reactivex/internal/functions/a;->h()Lqb/g;

    .line 14
    move-result-object v4

    .line 15
    sget-object v5, Lio/reactivex/internal/functions/a;->c:Lqb/a;

    .line 17
    const-string v1, "onDispose is null"

    .line 19
    invoke-static {p1, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 22
    move-object v7, p1

    .line 23
    check-cast v7, Lqb/a;

    .line 25
    move-object v6, v5

    .line 26
    move-object v1, p0

    .line 27
    invoke-direct/range {v0 .. v7}, Lio/reactivex/internal/operators/maybe/d1;-><init>(Lio/reactivex/y;Lqb/g;Lqb/g;Lqb/g;Lqb/a;Lqb/a;Lqb/a;)V

    .line 30
    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    .line 33
    move-result-object p1

    .line 34
    return-object p1
.end method

.method public final doOnError(Lqb/g;)Lio/reactivex/s;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/g<",
            "-",
            "Ljava/lang/Throwable;",
            ">;)",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/maybe/d1;

    .line 3
    invoke-static {}, Lio/reactivex/internal/functions/a;->h()Lqb/g;

    .line 6
    move-result-object v2

    .line 7
    invoke-static {}, Lio/reactivex/internal/functions/a;->h()Lqb/g;

    .line 10
    move-result-object v3

    .line 11
    const-string v1, "onError is null"

    .line 13
    invoke-static {p1, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    move-object v4, p1

    .line 17
    check-cast v4, Lqb/g;

    .line 19
    sget-object v5, Lio/reactivex/internal/functions/a;->c:Lqb/a;

    .line 21
    move-object v6, v5

    .line 22
    move-object v7, v5

    .line 23
    move-object v1, p0

    .line 24
    invoke-direct/range {v0 .. v7}, Lio/reactivex/internal/operators/maybe/d1;-><init>(Lio/reactivex/y;Lqb/g;Lqb/g;Lqb/g;Lqb/a;Lqb/a;Lqb/a;)V

    .line 27
    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    .line 30
    move-result-object p1

    .line 31
    return-object p1
.end method

.method public final doOnEvent(Lqb/b;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/b<",
            "-TT;-",
            "Ljava/lang/Throwable;",
            ">;)",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "onEvent is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/maybe/s;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/maybe/s;-><init>(Lio/reactivex/y;Lqb/b;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final doOnSubscribe(Lqb/g;)Lio/reactivex/s;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/g<",
            "-",
            "Lio/reactivex/disposables/c;",
            ">;)",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/maybe/d1;

    .line 3
    const-string v1, "onSubscribe is null"

    .line 5
    invoke-static {p1, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    move-object v2, p1

    .line 9
    check-cast v2, Lqb/g;

    .line 11
    invoke-static {}, Lio/reactivex/internal/functions/a;->h()Lqb/g;

    .line 14
    move-result-object v3

    .line 15
    invoke-static {}, Lio/reactivex/internal/functions/a;->h()Lqb/g;

    .line 18
    move-result-object v4

    .line 19
    sget-object v5, Lio/reactivex/internal/functions/a;->c:Lqb/a;

    .line 21
    move-object v6, v5

    .line 22
    move-object v7, v5

    .line 23
    move-object v1, p0

    .line 24
    invoke-direct/range {v0 .. v7}, Lio/reactivex/internal/operators/maybe/d1;-><init>(Lio/reactivex/y;Lqb/g;Lqb/g;Lqb/g;Lqb/a;Lqb/a;Lqb/a;)V

    .line 27
    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    .line 30
    move-result-object p1

    .line 31
    return-object p1
.end method

.method public final doOnSuccess(Lqb/g;)Lio/reactivex/s;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/g<",
            "-TT;>;)",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/maybe/d1;

    .line 3
    invoke-static {}, Lio/reactivex/internal/functions/a;->h()Lqb/g;

    .line 6
    move-result-object v2

    .line 7
    const-string v1, "onSuccess is null"

    .line 9
    invoke-static {p1, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    move-object v3, p1

    .line 13
    check-cast v3, Lqb/g;

    .line 15
    invoke-static {}, Lio/reactivex/internal/functions/a;->h()Lqb/g;

    .line 18
    move-result-object v4

    .line 19
    sget-object v5, Lio/reactivex/internal/functions/a;->c:Lqb/a;

    .line 21
    move-object v6, v5

    .line 22
    move-object v7, v5

    .line 23
    move-object v1, p0

    .line 24
    invoke-direct/range {v0 .. v7}, Lio/reactivex/internal/operators/maybe/d1;-><init>(Lio/reactivex/y;Lqb/g;Lqb/g;Lqb/g;Lqb/a;Lqb/a;Lqb/a;)V

    .line 27
    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    .line 30
    move-result-object p1

    .line 31
    return-object p1
.end method

.method public final doOnTerminate(Lqb/a;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/a;",
            ")",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/e;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "onTerminate is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/maybe/t;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/maybe/t;-><init>(Lio/reactivex/y;Lqb/a;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final filter(Lqb/r;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/r<",
            "-TT;>;)",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "predicate is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/maybe/y;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/maybe/y;-><init>(Lio/reactivex/y;Lqb/r;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final flatMap(Lqb/o;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/y<",
            "+TR;>;>;)",
            "Lio/reactivex/s<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "mapper is null"

    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    new-instance v0, Lio/reactivex/internal/operators/maybe/h0;

    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/maybe/h0;-><init>(Lio/reactivex/y;Lqb/o;)V

    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    move-result-object p1

    return-object p1
.end method

.method public final flatMap(Lqb/o;Lqb/c;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/y<",
            "+TU;>;>;",
            "Lqb/c<",
            "-TT;-TU;+TR;>;)",
            "Lio/reactivex/s<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 7
    const-string v0, "mapper is null"

    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    const-string v0, "resultSelector is null"

    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    new-instance v0, Lio/reactivex/internal/operators/maybe/a0;

    invoke-direct {v0, p0, p1, p2}, Lio/reactivex/internal/operators/maybe/a0;-><init>(Lio/reactivex/y;Lqb/o;Lqb/c;)V

    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    move-result-object p1

    return-object p1
.end method

.method public final flatMap(Lqb/o;Lqb/o;Ljava/util/concurrent/Callable;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/y<",
            "+TR;>;>;",
            "Lqb/o<",
            "-",
            "Ljava/lang/Throwable;",
            "+",
            "Lio/reactivex/y<",
            "+TR;>;>;",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Lio/reactivex/y<",
            "+TR;>;>;)",
            "Lio/reactivex/s<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 3
    const-string v0, "onSuccessMapper is null"

    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    const-string v0, "onErrorMapper is null"

    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 5
    const-string v0, "onCompleteSupplier is null"

    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/maybe/e0;

    invoke-direct {v0, p0, p1, p2, p3}, Lio/reactivex/internal/operators/maybe/e0;-><init>(Lio/reactivex/y;Lqb/o;Lqb/o;Ljava/util/concurrent/Callable;)V

    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    move-result-object p1

    return-object p1
.end method

.method public final flatMapCompletable(Lqb/o;)Lio/reactivex/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/i;",
            ">;)",
            "Lio/reactivex/c;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "mapper is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/maybe/b0;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/maybe/b0;-><init>(Lio/reactivex/y;Lqb/o;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->O(Lio/reactivex/c;)Lio/reactivex/c;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final flatMapObservable(Lqb/o;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/g0<",
            "+TR;>;>;)",
            "Lio/reactivex/b0<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "mapper is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/mixed/j;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/mixed/j;-><init>(Lio/reactivex/y;Lqb/o;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final flatMapPublisher(Lqb/o;)Lio/reactivex/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+",
            "Lorg/reactivestreams/u<",
            "+TR;>;>;)",
            "Lio/reactivex/l<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->FULL:Lpb/a;
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "mapper is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/mixed/k;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/mixed/k;-><init>(Lio/reactivex/y;Lqb/o;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->P(Lio/reactivex/l;)Lio/reactivex/l;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final flatMapSingle(Lqb/o;)Lio/reactivex/k0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/q0<",
            "+TR;>;>;)",
            "Lio/reactivex/k0<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "mapper is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/maybe/f0;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/maybe/f0;-><init>(Lio/reactivex/y;Lqb/o;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->S(Lio/reactivex/k0;)Lio/reactivex/k0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final flatMapSingleElement(Lqb/o;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/q0<",
            "+TR;>;>;)",
            "Lio/reactivex/s<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "mapper is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/maybe/g0;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/maybe/g0;-><init>(Lio/reactivex/y;Lqb/o;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final flattenAsFlowable(Lqb/o;)Lio/reactivex/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+",
            "Ljava/lang/Iterable<",
            "+TU;>;>;)",
            "Lio/reactivex/l<",
            "TU;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->FULL:Lpb/a;
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "mapper is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/maybe/c0;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/maybe/c0;-><init>(Lio/reactivex/y;Lqb/o;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->P(Lio/reactivex/l;)Lio/reactivex/l;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final flattenAsObservable(Lqb/o;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+",
            "Ljava/lang/Iterable<",
            "+TU;>;>;)",
            "Lio/reactivex/b0<",
            "TU;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "mapper is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/maybe/d0;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/maybe/d0;-><init>(Lio/reactivex/y;Lqb/o;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final hide()Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/maybe/o0;

    .line 3
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/maybe/o0;-><init>(Lio/reactivex/y;)V

    .line 6
    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final ignoreElement()Lio/reactivex/c;
    .locals 1
    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/maybe/q0;

    .line 3
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/maybe/q0;-><init>(Lio/reactivex/y;)V

    .line 6
    invoke-static {v0}, Lio/reactivex/plugins/a;->O(Lio/reactivex/c;)Lio/reactivex/c;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final isEmpty()Lio/reactivex/k0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lio/reactivex/k0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/maybe/s0;

    .line 3
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/maybe/s0;-><init>(Lio/reactivex/y;)V

    .line 6
    invoke-static {v0}, Lio/reactivex/plugins/a;->S(Lio/reactivex/k0;)Lio/reactivex/k0;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final lift(Lio/reactivex/x;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/x<",
            "+TR;-TT;>;)",
            "Lio/reactivex/s<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "lift is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/maybe/u0;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/maybe/u0;-><init>(Lio/reactivex/y;Lio/reactivex/x;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final map(Lqb/o;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+TR;>;)",
            "Lio/reactivex/s<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "mapper is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/maybe/v0;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/maybe/v0;-><init>(Lio/reactivex/y;Lqb/o;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final materialize()Lio/reactivex/k0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lio/reactivex/k0<",
            "Lio/reactivex/a0<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/e;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/maybe/w0;

    .line 3
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/maybe/w0;-><init>(Lio/reactivex/s;)V

    .line 6
    invoke-static {v0}, Lio/reactivex/plugins/a;->S(Lio/reactivex/k0;)Lio/reactivex/k0;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final mergeWith(Lio/reactivex/y;)Lio/reactivex/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/y<",
            "+TT;>;)",
            "Lio/reactivex/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->FULL:Lpb/a;
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "other is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    invoke-static {p0, p1}, Lio/reactivex/s;->merge(Lio/reactivex/y;Lio/reactivex/y;)Lio/reactivex/l;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final observeOn(Lio/reactivex/j0;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/j0;",
            ")",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 1
    const-string v0, "scheduler is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/maybe/z0;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/maybe/z0;-><init>(Lio/reactivex/y;Lio/reactivex/j0;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final ofType(Ljava/lang/Class;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TU;>;)",
            "Lio/reactivex/s<",
            "TU;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "clazz is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    invoke-static {p1}, Lio/reactivex/internal/functions/a;->l(Ljava/lang/Class;)Lqb/r;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lio/reactivex/s;->filter(Lqb/r;)Lio/reactivex/s;

    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0, p1}, Lio/reactivex/s;->cast(Ljava/lang/Class;)Lio/reactivex/s;

    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public final onErrorComplete()Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lio/reactivex/internal/functions/a;->c()Lqb/r;

    move-result-object v0

    invoke-virtual {p0, v0}, Lio/reactivex/s;->onErrorComplete(Lqb/r;)Lio/reactivex/s;

    move-result-object v0

    return-object v0
.end method

.method public final onErrorComplete(Lqb/r;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/r<",
            "-",
            "Ljava/lang/Throwable;",
            ">;)",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 2
    const-string v0, "predicate is null"

    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 3
    new-instance v0, Lio/reactivex/internal/operators/maybe/a1;

    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/maybe/a1;-><init>(Lio/reactivex/y;Lqb/r;)V

    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    move-result-object p1

    return-object p1
.end method

.method public final onErrorResumeNext(Lio/reactivex/y;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/y<",
            "+TT;>;)",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "next is null"

    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    invoke-static {p1}, Lio/reactivex/internal/functions/a;->n(Ljava/lang/Object;)Lqb/o;

    move-result-object p1

    invoke-virtual {p0, p1}, Lio/reactivex/s;->onErrorResumeNext(Lqb/o;)Lio/reactivex/s;

    move-result-object p1

    return-object p1
.end method

.method public final onErrorResumeNext(Lqb/o;)Lio/reactivex/s;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/o<",
            "-",
            "Ljava/lang/Throwable;",
            "+",
            "Lio/reactivex/y<",
            "+TT;>;>;)",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 3
    const-string v0, "resumeFunction is null"

    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    new-instance v0, Lio/reactivex/internal/operators/maybe/b1;

    const/4 v1, 0x1

    invoke-direct {v0, p0, p1, v1}, Lio/reactivex/internal/operators/maybe/b1;-><init>(Lio/reactivex/y;Lqb/o;Z)V

    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    move-result-object p1

    return-object p1
.end method

.method public final onErrorReturn(Lqb/o;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/o<",
            "-",
            "Ljava/lang/Throwable;",
            "+TT;>;)",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "valueSupplier is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/maybe/c1;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/maybe/c1;-><init>(Lio/reactivex/y;Lqb/o;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final onErrorReturnItem(Ljava/lang/Object;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "item is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    invoke-static {p1}, Lio/reactivex/internal/functions/a;->n(Ljava/lang/Object;)Lqb/o;

    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1}, Lio/reactivex/s;->onErrorReturn(Lqb/o;)Lio/reactivex/s;

    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final onExceptionResumeNext(Lio/reactivex/y;)Lio/reactivex/s;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/y<",
            "+TT;>;)",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "next is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/maybe/b1;

    .line 8
    invoke-static {p1}, Lio/reactivex/internal/functions/a;->n(Ljava/lang/Object;)Lqb/o;

    .line 11
    move-result-object p1

    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-direct {v0, p0, p1, v1}, Lio/reactivex/internal/operators/maybe/b1;-><init>(Lio/reactivex/y;Lqb/o;Z)V

    .line 16
    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final onTerminateDetach()Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/maybe/p;

    .line 3
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/maybe/p;-><init>(Lio/reactivex/y;)V

    .line 6
    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final repeat()Lio/reactivex/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lio/reactivex/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->FULL:Lpb/a;
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    const-wide v0, 0x7fffffffffffffffL

    .line 1
    invoke-virtual {p0, v0, v1}, Lio/reactivex/s;->repeat(J)Lio/reactivex/l;

    move-result-object v0

    return-object v0
.end method

.method public final repeat(J)Lio/reactivex/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Lio/reactivex/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->FULL:Lpb/a;
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 2
    invoke-virtual {p0}, Lio/reactivex/s;->toFlowable()Lio/reactivex/l;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lio/reactivex/l;->repeat(J)Lio/reactivex/l;

    move-result-object p1

    return-object p1
.end method

.method public final repeatUntil(Lqb/e;)Lio/reactivex/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/e;",
            ")",
            "Lio/reactivex/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->FULL:Lpb/a;
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lio/reactivex/s;->toFlowable()Lio/reactivex/l;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lio/reactivex/l;->repeatUntil(Lqb/e;)Lio/reactivex/l;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final repeatWhen(Lqb/o;)Lio/reactivex/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/o<",
            "-",
            "Lio/reactivex/l<",
            "Ljava/lang/Object;",
            ">;+",
            "Lorg/reactivestreams/u<",
            "*>;>;)",
            "Lio/reactivex/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->FULL:Lpb/a;
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lio/reactivex/s;->toFlowable()Lio/reactivex/l;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lio/reactivex/l;->repeatWhen(Lqb/o;)Lio/reactivex/l;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final retry()Lio/reactivex/s;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    const-wide v0, 0x7fffffffffffffffL

    .line 1
    invoke-static {}, Lio/reactivex/internal/functions/a;->c()Lqb/r;

    move-result-object v2

    invoke-virtual {p0, v0, v1, v2}, Lio/reactivex/s;->retry(JLqb/r;)Lio/reactivex/s;

    move-result-object v0

    return-object v0
.end method

.method public final retry(J)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 3
    invoke-static {}, Lio/reactivex/internal/functions/a;->c()Lqb/r;

    move-result-object v0

    invoke-virtual {p0, p1, p2, v0}, Lio/reactivex/s;->retry(JLqb/r;)Lio/reactivex/s;

    move-result-object p1

    return-object p1
.end method

.method public final retry(JLqb/r;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lqb/r<",
            "-",
            "Ljava/lang/Throwable;",
            ">;)",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 4
    invoke-virtual {p0}, Lio/reactivex/s;->toFlowable()Lio/reactivex/l;

    move-result-object v0

    invoke-virtual {v0, p1, p2, p3}, Lio/reactivex/l;->retry(JLqb/r;)Lio/reactivex/l;

    move-result-object p1

    invoke-virtual {p1}, Lio/reactivex/l;->singleElement()Lio/reactivex/s;

    move-result-object p1

    return-object p1
.end method

.method public final retry(Lqb/d;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/d<",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/lang/Throwable;",
            ">;)",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 2
    invoke-virtual {p0}, Lio/reactivex/s;->toFlowable()Lio/reactivex/l;

    move-result-object v0

    invoke-virtual {v0, p1}, Lio/reactivex/l;->retry(Lqb/d;)Lio/reactivex/l;

    move-result-object p1

    invoke-virtual {p1}, Lio/reactivex/l;->singleElement()Lio/reactivex/s;

    move-result-object p1

    return-object p1
.end method

.method public final retry(Lqb/r;)Lio/reactivex/s;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/r<",
            "-",
            "Ljava/lang/Throwable;",
            ">;)",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    const-wide v0, 0x7fffffffffffffffL

    .line 5
    invoke-virtual {p0, v0, v1, p1}, Lio/reactivex/s;->retry(JLqb/r;)Lio/reactivex/s;

    move-result-object p1

    return-object p1
.end method

.method public final retryUntil(Lqb/e;)Lio/reactivex/s;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/e;",
            ")",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "stop is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    invoke-static {p1}, Lio/reactivex/internal/functions/a;->v(Lqb/e;)Lqb/r;

    .line 9
    move-result-object p1

    .line 10
    const-wide v0, 0x7fffffffffffffffL

    .line 15
    invoke-virtual {p0, v0, v1, p1}, Lio/reactivex/s;->retry(JLqb/r;)Lio/reactivex/s;

    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public final retryWhen(Lqb/o;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/o<",
            "-",
            "Lio/reactivex/l<",
            "Ljava/lang/Throwable;",
            ">;+",
            "Lorg/reactivestreams/u<",
            "*>;>;)",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lio/reactivex/s;->toFlowable()Lio/reactivex/l;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lio/reactivex/l;->retryWhen(Lqb/o;)Lio/reactivex/l;

    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, Lio/reactivex/l;->singleElement()Lio/reactivex/s;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final subscribe()Lio/reactivex/disposables/c;
    .locals 3
    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lio/reactivex/internal/functions/a;->h()Lqb/g;

    move-result-object v0

    sget-object v1, Lio/reactivex/internal/functions/a;->f:Lqb/g;

    sget-object v2, Lio/reactivex/internal/functions/a;->c:Lqb/a;

    invoke-virtual {p0, v0, v1, v2}, Lio/reactivex/s;->subscribe(Lqb/g;Lqb/g;Lqb/a;)Lio/reactivex/disposables/c;

    move-result-object v0

    return-object v0
.end method

.method public final subscribe(Lqb/g;)Lio/reactivex/disposables/c;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/g<",
            "-TT;>;)",
            "Lio/reactivex/disposables/c;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 2
    sget-object v0, Lio/reactivex/internal/functions/a;->f:Lqb/g;

    sget-object v1, Lio/reactivex/internal/functions/a;->c:Lqb/a;

    invoke-virtual {p0, p1, v0, v1}, Lio/reactivex/s;->subscribe(Lqb/g;Lqb/g;Lqb/a;)Lio/reactivex/disposables/c;

    move-result-object p1

    return-object p1
.end method

.method public final subscribe(Lqb/g;Lqb/g;)Lio/reactivex/disposables/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/g<",
            "-TT;>;",
            "Lqb/g<",
            "-",
            "Ljava/lang/Throwable;",
            ">;)",
            "Lio/reactivex/disposables/c;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 3
    sget-object v0, Lio/reactivex/internal/functions/a;->c:Lqb/a;

    invoke-virtual {p0, p1, p2, v0}, Lio/reactivex/s;->subscribe(Lqb/g;Lqb/g;Lqb/a;)Lio/reactivex/disposables/c;

    move-result-object p1

    return-object p1
.end method

.method public final subscribe(Lqb/g;Lqb/g;Lqb/a;)Lio/reactivex/disposables/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/g<",
            "-TT;>;",
            "Lqb/g<",
            "-",
            "Ljava/lang/Throwable;",
            ">;",
            "Lqb/a;",
            ")",
            "Lio/reactivex/disposables/c;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 4
    const-string v0, "onSuccess is null"

    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 5
    const-string v0, "onError is null"

    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "onComplete is null"

    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 7
    new-instance v0, Lio/reactivex/internal/operators/maybe/d;

    invoke-direct {v0, p1, p2, p3}, Lio/reactivex/internal/operators/maybe/d;-><init>(Lqb/g;Lqb/g;Lqb/a;)V

    invoke-virtual {p0, v0}, Lio/reactivex/s;->subscribeWith(Lio/reactivex/v;)Lio/reactivex/v;

    move-result-object p1

    check-cast p1, Lio/reactivex/disposables/c;

    return-object p1
.end method

.method public final subscribe(Lio/reactivex/v;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/v<",
            "-TT;>;)V"
        }
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 8
    const-string v0, "observer is null"

    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    invoke-static {p0, p1}, Lio/reactivex/plugins/a;->e0(Lio/reactivex/s;Lio/reactivex/v;)Lio/reactivex/v;

    move-result-object p1

    .line 10
    const-string v0, "The RxJavaPlugins.onSubscribe hook returned a null MaybeObserver. Please check the handler provided to RxJavaPlugins.setOnMaybeSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins"

    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    :try_start_0
    invoke-virtual {p0, p1}, Lio/reactivex/s;->subscribeActual(Lio/reactivex/v;)V
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    .line 12
    invoke-static {p1}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 13
    new-instance v0, Ljava/lang/NullPointerException;

    const-string v1, "subscribeActual failed"

    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 14
    invoke-virtual {v0, p1}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 15
    throw v0

    :catch_0
    move-exception p1

    .line 16
    throw p1
.end method

.method protected abstract subscribeActual(Lio/reactivex/v;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/v<",
            "-TT;>;)V"
        }
    .end annotation
.end method

.method public final subscribeOn(Lio/reactivex/j0;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/j0;",
            ")",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 1
    const-string v0, "scheduler is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/maybe/e1;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/maybe/e1;-><init>(Lio/reactivex/y;Lio/reactivex/j0;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final subscribeWith(Lio/reactivex/v;)Lio/reactivex/v;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Lio/reactivex/v<",
            "-TT;>;>(TE;)TE;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lio/reactivex/s;->subscribe(Lio/reactivex/v;)V

    .line 4
    return-object p1
.end method

.method public final switchIfEmpty(Lio/reactivex/q0;)Lio/reactivex/k0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/q0<",
            "+TT;>;)",
            "Lio/reactivex/k0<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 3
    const-string v0, "other is null"

    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    new-instance v0, Lio/reactivex/internal/operators/maybe/g1;

    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/maybe/g1;-><init>(Lio/reactivex/y;Lio/reactivex/q0;)V

    invoke-static {v0}, Lio/reactivex/plugins/a;->S(Lio/reactivex/k0;)Lio/reactivex/k0;

    move-result-object p1

    return-object p1
.end method

.method public final switchIfEmpty(Lio/reactivex/y;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/y<",
            "+TT;>;)",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "other is null"

    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    new-instance v0, Lio/reactivex/internal/operators/maybe/f1;

    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/maybe/f1;-><init>(Lio/reactivex/y;Lio/reactivex/y;)V

    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    move-result-object p1

    return-object p1
.end method

.method public final takeUntil(Lio/reactivex/y;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/y<",
            "TU;>;)",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "other is null"

    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    new-instance v0, Lio/reactivex/internal/operators/maybe/h1;

    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/maybe/h1;-><init>(Lio/reactivex/y;Lio/reactivex/y;)V

    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    move-result-object p1

    return-object p1
.end method

.method public final takeUntil(Lorg/reactivestreams/u;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/u<",
            "TU;>;)",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->UNBOUNDED_IN:Lpb/a;
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 3
    const-string v0, "other is null"

    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    new-instance v0, Lio/reactivex/internal/operators/maybe/i1;

    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/maybe/i1;-><init>(Lio/reactivex/y;Lorg/reactivestreams/u;)V

    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    move-result-object p1

    return-object p1
.end method

.method public final test()Lio/reactivex/observers/n;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lio/reactivex/observers/n<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/observers/n;

    invoke-direct {v0}, Lio/reactivex/observers/n;-><init>()V

    .line 2
    invoke-virtual {p0, v0}, Lio/reactivex/s;->subscribe(Lio/reactivex/v;)V

    return-object v0
.end method

.method public final test(Z)Lio/reactivex/observers/n;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)",
            "Lio/reactivex/observers/n<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 3
    new-instance v0, Lio/reactivex/observers/n;

    invoke-direct {v0}, Lio/reactivex/observers/n;-><init>()V

    if-eqz p1, :cond_0

    .line 4
    invoke-virtual {v0}, Lio/reactivex/observers/n;->dispose()V

    .line 5
    :cond_0
    invoke-virtual {p0, v0}, Lio/reactivex/s;->subscribe(Lio/reactivex/v;)V

    return-object v0
.end method

.method public final timeout(JLjava/util/concurrent/TimeUnit;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "io.reactivex:computation"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lio/reactivex/schedulers/b;->a()Lio/reactivex/j0;

    move-result-object v0

    invoke-virtual {p0, p1, p2, p3, v0}, Lio/reactivex/s;->timeout(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/s;

    move-result-object p1

    return-object p1
.end method

.method public final timeout(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/s;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            ")",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 6
    invoke-static {p1, p2, p3, p4}, Lio/reactivex/s;->timer(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/s;

    move-result-object p1

    invoke-virtual {p0, p1}, Lio/reactivex/s;->timeout(Lio/reactivex/y;)Lio/reactivex/s;

    move-result-object p1

    return-object p1
.end method

.method public final timeout(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;Lio/reactivex/y;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            "Lio/reactivex/y<",
            "+TT;>;)",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 4
    const-string v0, "fallback is null"

    invoke-static {p5, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 5
    invoke-static {p1, p2, p3, p4}, Lio/reactivex/s;->timer(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/s;

    move-result-object p1

    invoke-virtual {p0, p1, p5}, Lio/reactivex/s;->timeout(Lio/reactivex/y;Lio/reactivex/y;)Lio/reactivex/s;

    move-result-object p1

    return-object p1
.end method

.method public final timeout(JLjava/util/concurrent/TimeUnit;Lio/reactivex/y;)Lio/reactivex/s;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/y<",
            "+TT;>;)",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "io.reactivex:computation"
    .end annotation

    .prologue
    .line 2
    const-string v0, "fallback is null"

    invoke-static {p4, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 3
    invoke-static {}, Lio/reactivex/schedulers/b;->a()Lio/reactivex/j0;

    move-result-object v5

    move-object v1, p0

    move-wide v2, p1

    move-object v4, p3

    move-object v6, p4

    invoke-virtual/range {v1 .. v6}, Lio/reactivex/s;->timeout(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;Lio/reactivex/y;)Lio/reactivex/s;

    move-result-object p1

    return-object p1
.end method

.method public final timeout(Lio/reactivex/y;)Lio/reactivex/s;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/y<",
            "TU;>;)",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 7
    const-string v0, "timeoutIndicator is null"

    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    new-instance v0, Lio/reactivex/internal/operators/maybe/j1;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, v1}, Lio/reactivex/internal/operators/maybe/j1;-><init>(Lio/reactivex/y;Lio/reactivex/y;Lio/reactivex/y;)V

    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    move-result-object p1

    return-object p1
.end method

.method public final timeout(Lio/reactivex/y;Lio/reactivex/y;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/y<",
            "TU;>;",
            "Lio/reactivex/y<",
            "+TT;>;)",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 9
    const-string v0, "timeoutIndicator is null"

    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    const-string v0, "fallback is null"

    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    new-instance v0, Lio/reactivex/internal/operators/maybe/j1;

    invoke-direct {v0, p0, p1, p2}, Lio/reactivex/internal/operators/maybe/j1;-><init>(Lio/reactivex/y;Lio/reactivex/y;Lio/reactivex/y;)V

    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    move-result-object p1

    return-object p1
.end method

.method public final timeout(Lorg/reactivestreams/u;)Lio/reactivex/s;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/u<",
            "TU;>;)",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->UNBOUNDED_IN:Lpb/a;
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 12
    const-string v0, "timeoutIndicator is null"

    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 13
    new-instance v0, Lio/reactivex/internal/operators/maybe/k1;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, v1}, Lio/reactivex/internal/operators/maybe/k1;-><init>(Lio/reactivex/y;Lorg/reactivestreams/u;Lio/reactivex/y;)V

    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    move-result-object p1

    return-object p1
.end method

.method public final timeout(Lorg/reactivestreams/u;Lio/reactivex/y;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/u<",
            "TU;>;",
            "Lio/reactivex/y<",
            "+TT;>;)",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->UNBOUNDED_IN:Lpb/a;
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 14
    const-string v0, "timeoutIndicator is null"

    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 15
    const-string v0, "fallback is null"

    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    new-instance v0, Lio/reactivex/internal/operators/maybe/k1;

    invoke-direct {v0, p0, p1, p2}, Lio/reactivex/internal/operators/maybe/k1;-><init>(Lio/reactivex/y;Lorg/reactivestreams/u;Lio/reactivex/y;)V

    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    move-result-object p1

    return-object p1
.end method

.method public final to(Lqb/o;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-",
            "Lio/reactivex/s<",
            "TT;>;TR;>;)TR;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    :try_start_0
    const-string v0, "convert is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    check-cast p1, Lqb/o;

    .line 8
    invoke-interface {p1, p0}, Lqb/o;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    return-object p1

    .line 13
    :catchall_0
    move-exception p1

    .line 14
    invoke-static {p1}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 17
    invoke-static {p1}, Lio/reactivex/internal/util/k;->f(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;

    .line 20
    move-result-object p1

    .line 21
    throw p1
.end method

.method public final toFlowable()Lio/reactivex/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lio/reactivex/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->FULL:Lpb/a;
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    instance-of v0, p0, Lrb/b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, Lrb/b;

    .line 8
    invoke-interface {v0}, Lrb/b;->c()Lio/reactivex/l;

    .line 11
    move-result-object v0

    .line 12
    return-object v0

    .line 13
    :cond_0
    new-instance v0, Lio/reactivex/internal/operators/maybe/m1;

    .line 15
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/maybe/m1;-><init>(Lio/reactivex/y;)V

    .line 18
    invoke-static {v0}, Lio/reactivex/plugins/a;->P(Lio/reactivex/l;)Lio/reactivex/l;

    .line 21
    move-result-object v0

    .line 22
    return-object v0
.end method

.method public final toObservable()Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lio/reactivex/b0<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    instance-of v0, p0, Lrb/d;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, Lrb/d;

    .line 8
    invoke-interface {v0}, Lrb/d;->a()Lio/reactivex/b0;

    .line 11
    move-result-object v0

    .line 12
    return-object v0

    .line 13
    :cond_0
    new-instance v0, Lio/reactivex/internal/operators/maybe/n1;

    .line 15
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/maybe/n1;-><init>(Lio/reactivex/y;)V

    .line 18
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 21
    move-result-object v0

    .line 22
    return-object v0
.end method

.method public final toSingle()Lio/reactivex/k0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lio/reactivex/k0<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 3
    new-instance v0, Lio/reactivex/internal/operators/maybe/p1;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lio/reactivex/internal/operators/maybe/p1;-><init>(Lio/reactivex/y;Ljava/lang/Object;)V

    invoke-static {v0}, Lio/reactivex/plugins/a;->S(Lio/reactivex/k0;)Lio/reactivex/k0;

    move-result-object v0

    return-object v0
.end method

.method public final toSingle(Ljava/lang/Object;)Lio/reactivex/k0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
            "Lio/reactivex/k0<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "defaultValue is null"

    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    new-instance v0, Lio/reactivex/internal/operators/maybe/p1;

    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/maybe/p1;-><init>(Lio/reactivex/y;Ljava/lang/Object;)V

    invoke-static {v0}, Lio/reactivex/plugins/a;->S(Lio/reactivex/k0;)Lio/reactivex/k0;

    move-result-object p1

    return-object p1
.end method

.method public final unsubscribeOn(Lio/reactivex/j0;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/j0;",
            ")",
            "Lio/reactivex/s<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 1
    const-string v0, "scheduler is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/maybe/r1;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/maybe/r1;-><init>(Lio/reactivex/y;Lio/reactivex/j0;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final zipWith(Lio/reactivex/y;Lqb/c;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/y<",
            "+TU;>;",
            "Lqb/c<",
            "-TT;-TU;+TR;>;)",
            "Lio/reactivex/s<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation build Lpb/f;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "other is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    invoke-static {p0, p1, p2}, Lio/reactivex/s;->zip(Lio/reactivex/y;Lio/reactivex/y;Lqb/c;)Lio/reactivex/s;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

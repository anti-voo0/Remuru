.class public abstract Lio/reactivex/b0;
.super Ljava/lang/Object;
.source "Observable.java"

# interfaces
.implements Lio/reactivex/g0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lio/reactivex/g0<",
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

.method public static varargs A0(II[Lio/reactivex/g0;)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(II[",
            "Lio/reactivex/g0<",
            "+TT;>;)",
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
    invoke-static {p2}, Lio/reactivex/b0;->I2([Ljava/lang/Object;)Lio/reactivex/b0;

    .line 4
    move-result-object p2

    .line 5
    invoke-static {}, Lio/reactivex/internal/functions/a;->k()Lqb/o;

    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {p2, v0, p0, p1, v1}, Lio/reactivex/b0;->W0(Lqb/o;IIZ)Lio/reactivex/b0;

    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static varargs B0([Lio/reactivex/g0;)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([",
            "Lio/reactivex/g0<",
            "+TT;>;)",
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
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 4
    move-result v0

    .line 5
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 8
    move-result v1

    .line 9
    invoke-static {v0, v1, p0}, Lio/reactivex/b0;->A0(II[Lio/reactivex/g0;)Lio/reactivex/b0;

    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static B3(Lio/reactivex/g0;)Lio/reactivex/b0;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "+",
            "Lio/reactivex/g0<",
            "+TT;>;>;)",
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
    const-string v0, "sources is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v1, Lio/reactivex/internal/operators/observable/w0;

    .line 8
    invoke-static {}, Lio/reactivex/internal/functions/a;->k()Lqb/o;

    .line 11
    move-result-object v3

    .line 12
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 15
    move-result v6

    .line 16
    const/4 v4, 0x0

    .line 17
    const v5, 0x7fffffff

    .line 20
    move-object v2, p0

    .line 21
    invoke-direct/range {v1 .. v6}, Lio/reactivex/internal/operators/observable/w0;-><init>(Lio/reactivex/g0;Lqb/o;ZII)V

    .line 24
    invoke-static {v1}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method

.method public static varargs C0(II[Lio/reactivex/g0;)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(II[",
            "Lio/reactivex/g0<",
            "+TT;>;)",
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
    invoke-static {p2}, Lio/reactivex/b0;->I2([Ljava/lang/Object;)Lio/reactivex/b0;

    .line 4
    move-result-object p2

    .line 5
    invoke-static {}, Lio/reactivex/internal/functions/a;->k()Lqb/o;

    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x1

    .line 10
    invoke-virtual {p2, v0, p0, p1, v1}, Lio/reactivex/b0;->W0(Lqb/o;IIZ)Lio/reactivex/b0;

    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static C3(Lio/reactivex/g0;I)Lio/reactivex/b0;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "+",
            "Lio/reactivex/g0<",
            "+TT;>;>;I)",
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
    const-string v0, "sources is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "maxConcurrency"

    .line 8
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 11
    new-instance v1, Lio/reactivex/internal/operators/observable/w0;

    .line 13
    invoke-static {}, Lio/reactivex/internal/functions/a;->k()Lqb/o;

    .line 16
    move-result-object v3

    .line 17
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 20
    move-result v6

    .line 21
    const/4 v4, 0x0

    .line 22
    move-object v2, p0

    .line 23
    move v5, p1

    .line 24
    invoke-direct/range {v1 .. v6}, Lio/reactivex/internal/operators/observable/w0;-><init>(Lio/reactivex/g0;Lqb/o;ZII)V

    .line 27
    invoke-static {v1}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 30
    move-result-object p0

    .line 31
    return-object p0
.end method

.method public static varargs D0([Lio/reactivex/g0;)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([",
            "Lio/reactivex/g0<",
            "+TT;>;)",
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
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 4
    move-result v0

    .line 5
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 8
    move-result v1

    .line 9
    invoke-static {v0, v1, p0}, Lio/reactivex/b0;->C0(II[Lio/reactivex/g0;)Lio/reactivex/b0;

    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static D3(Lio/reactivex/g0;Lio/reactivex/g0;)Lio/reactivex/b0;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "+TT;>;",
            "Lio/reactivex/g0<",
            "+TT;>;)",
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
    const-string v0, "source1 is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "source2 is null"

    .line 8
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const/4 v0, 0x2

    .line 12
    new-array v1, v0, [Lio/reactivex/g0;

    .line 14
    const/4 v2, 0x0

    .line 15
    aput-object p0, v1, v2

    .line 17
    const/4 p0, 0x1

    .line 18
    aput-object p1, v1, p0

    .line 20
    invoke-static {v1}, Lio/reactivex/b0;->I2([Ljava/lang/Object;)Lio/reactivex/b0;

    .line 23
    move-result-object p0

    .line 24
    invoke-static {}, Lio/reactivex/internal/functions/a;->k()Lqb/o;

    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p0, p1, v2, v0}, Lio/reactivex/b0;->u2(Lqb/o;ZI)Lio/reactivex/b0;

    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method

.method public static E0(Lio/reactivex/g0;)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "+",
            "Lio/reactivex/g0<",
            "+TT;>;>;)",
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
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-static {p0, v0, v1}, Lio/reactivex/b0;->F0(Lio/reactivex/g0;IZ)Lio/reactivex/b0;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static E3(Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;)Lio/reactivex/b0;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "+TT;>;",
            "Lio/reactivex/g0<",
            "+TT;>;",
            "Lio/reactivex/g0<",
            "+TT;>;)",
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
    const-string v0, "source1 is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "source2 is null"

    .line 8
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "source3 is null"

    .line 13
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    const/4 v0, 0x3

    .line 17
    new-array v1, v0, [Lio/reactivex/g0;

    .line 19
    const/4 v2, 0x0

    .line 20
    aput-object p0, v1, v2

    .line 22
    const/4 p0, 0x1

    .line 23
    aput-object p1, v1, p0

    .line 25
    const/4 p0, 0x2

    .line 26
    aput-object p2, v1, p0

    .line 28
    invoke-static {v1}, Lio/reactivex/b0;->I2([Ljava/lang/Object;)Lio/reactivex/b0;

    .line 31
    move-result-object p0

    .line 32
    invoke-static {}, Lio/reactivex/internal/functions/a;->k()Lqb/o;

    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p0, p1, v2, v0}, Lio/reactivex/b0;->u2(Lqb/o;ZI)Lio/reactivex/b0;

    .line 39
    move-result-object p0

    .line 40
    return-object p0
.end method

.method public static F0(Lio/reactivex/g0;IZ)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "+",
            "Lio/reactivex/g0<",
            "+TT;>;>;IZ)",
            "Lio/reactivex/b0<",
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
    const-string v0, "prefetch is null"

    .line 8
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 11
    new-instance v0, Lio/reactivex/internal/operators/observable/v;

    .line 13
    invoke-static {}, Lio/reactivex/internal/functions/a;->k()Lqb/o;

    .line 16
    move-result-object v1

    .line 17
    if-eqz p2, :cond_0

    .line 19
    sget-object p2, Lio/reactivex/internal/util/j;->END:Lio/reactivex/internal/util/j;

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    sget-object p2, Lio/reactivex/internal/util/j;->BOUNDARY:Lio/reactivex/internal/util/j;

    .line 24
    :goto_0
    invoke-direct {v0, p0, v1, p1, p2}, Lio/reactivex/internal/operators/observable/v;-><init>(Lio/reactivex/g0;Lqb/o;ILio/reactivex/internal/util/j;)V

    .line 27
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 30
    move-result-object p0

    .line 31
    return-object p0
.end method

.method public static F3(Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;)Lio/reactivex/b0;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "+TT;>;",
            "Lio/reactivex/g0<",
            "+TT;>;",
            "Lio/reactivex/g0<",
            "+TT;>;",
            "Lio/reactivex/g0<",
            "+TT;>;)",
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
    const-string v0, "source1 is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "source2 is null"

    .line 8
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "source3 is null"

    .line 13
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    const-string v0, "source4 is null"

    .line 18
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 21
    const/4 v0, 0x4

    .line 22
    new-array v1, v0, [Lio/reactivex/g0;

    .line 24
    const/4 v2, 0x0

    .line 25
    aput-object p0, v1, v2

    .line 27
    const/4 p0, 0x1

    .line 28
    aput-object p1, v1, p0

    .line 30
    const/4 p0, 0x2

    .line 31
    aput-object p2, v1, p0

    .line 33
    const/4 p0, 0x3

    .line 34
    aput-object p3, v1, p0

    .line 36
    invoke-static {v1}, Lio/reactivex/b0;->I2([Ljava/lang/Object;)Lio/reactivex/b0;

    .line 39
    move-result-object p0

    .line 40
    invoke-static {}, Lio/reactivex/internal/functions/a;->k()Lqb/o;

    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {p0, p1, v2, v0}, Lio/reactivex/b0;->u2(Lqb/o;ZI)Lio/reactivex/b0;

    .line 47
    move-result-object p0

    .line 48
    return-object p0
.end method

.method public static G0(Ljava/lang/Iterable;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lio/reactivex/g0<",
            "+TT;>;>;)",
            "Lio/reactivex/b0<",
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
    invoke-static {p0}, Lio/reactivex/b0;->O2(Ljava/lang/Iterable;)Lio/reactivex/b0;

    .line 9
    move-result-object p0

    .line 10
    invoke-static {p0}, Lio/reactivex/b0;->E0(Lio/reactivex/g0;)Lio/reactivex/b0;

    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static G3(Ljava/lang/Iterable;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lio/reactivex/g0<",
            "+TT;>;>;)",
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
    invoke-static {p0}, Lio/reactivex/b0;->O2(Ljava/lang/Iterable;)Lio/reactivex/b0;

    .line 4
    move-result-object p0

    .line 5
    invoke-static {}, Lio/reactivex/internal/functions/a;->k()Lqb/o;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0, v0}, Lio/reactivex/b0;->k2(Lqb/o;)Lio/reactivex/b0;

    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static H0(Lio/reactivex/g0;)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "+",
            "Lio/reactivex/g0<",
            "+TT;>;>;)",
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
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 4
    move-result v0

    .line 5
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 8
    move-result v1

    .line 9
    invoke-static {p0, v0, v1}, Lio/reactivex/b0;->I0(Lio/reactivex/g0;II)Lio/reactivex/b0;

    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static H3(Ljava/lang/Iterable;I)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lio/reactivex/g0<",
            "+TT;>;>;I)",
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
    invoke-static {p0}, Lio/reactivex/b0;->O2(Ljava/lang/Iterable;)Lio/reactivex/b0;

    .line 4
    move-result-object p0

    .line 5
    invoke-static {}, Lio/reactivex/internal/functions/a;->k()Lqb/o;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0, v0, p1}, Lio/reactivex/b0;->l2(Lqb/o;I)Lio/reactivex/b0;

    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static I0(Lio/reactivex/g0;II)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "+",
            "Lio/reactivex/g0<",
            "+TT;>;>;II)",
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
    invoke-static {p0}, Lio/reactivex/b0;->O7(Lio/reactivex/g0;)Lio/reactivex/b0;

    .line 4
    move-result-object p0

    .line 5
    invoke-static {}, Lio/reactivex/internal/functions/a;->k()Lqb/o;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0, v0, p1, p2}, Lio/reactivex/b0;->V0(Lqb/o;II)Lio/reactivex/b0;

    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static varargs I2([Ljava/lang/Object;)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([TT;)",
            "Lio/reactivex/b0<",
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
    const-string v0, "items is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    array-length v0, p0

    .line 7
    if-nez v0, :cond_0

    .line 9
    sget-object p0, Lio/reactivex/internal/operators/observable/t0;->a:Lio/reactivex/b0;

    .line 11
    invoke-static {p0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_0
    array-length v0, p0

    .line 17
    const/4 v1, 0x1

    .line 18
    if-ne v0, v1, :cond_1

    .line 20
    const/4 v0, 0x0

    .line 21
    aget-object p0, p0, v0

    .line 23
    invoke-static {p0}, Lio/reactivex/b0;->l3(Ljava/lang/Object;)Lio/reactivex/b0;

    .line 26
    move-result-object p0

    .line 27
    return-object p0

    .line 28
    :cond_1
    new-instance v0, Lio/reactivex/internal/operators/observable/c1;

    .line 30
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/observable/c1;-><init>([Ljava/lang/Object;)V

    .line 33
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 36
    move-result-object p0

    .line 37
    return-object p0
.end method

.method public static I3(Ljava/lang/Iterable;II)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lio/reactivex/g0<",
            "+TT;>;>;II)",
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
    invoke-static {p0}, Lio/reactivex/b0;->O2(Ljava/lang/Iterable;)Lio/reactivex/b0;

    .line 4
    move-result-object p0

    .line 5
    invoke-static {}, Lio/reactivex/internal/functions/a;->k()Lqb/o;

    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {p0, v0, v1, p1, p2}, Lio/reactivex/b0;->v2(Lqb/o;ZII)Lio/reactivex/b0;

    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static J0(Ljava/lang/Iterable;)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lio/reactivex/g0<",
            "+TT;>;>;)",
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
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 4
    move-result v0

    .line 5
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 8
    move-result v1

    .line 9
    invoke-static {p0, v0, v1}, Lio/reactivex/b0;->K0(Ljava/lang/Iterable;II)Lio/reactivex/b0;

    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static J2(Ljava/util/concurrent/Callable;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "+TT;>;)",
            "Lio/reactivex/b0<",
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
    const-string v0, "supplier is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/d1;

    .line 8
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/observable/d1;-><init>(Ljava/util/concurrent/Callable;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static varargs J3(II[Lio/reactivex/g0;)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(II[",
            "Lio/reactivex/g0<",
            "+TT;>;)",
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
    invoke-static {p2}, Lio/reactivex/b0;->I2([Ljava/lang/Object;)Lio/reactivex/b0;

    .line 4
    move-result-object p2

    .line 5
    invoke-static {}, Lio/reactivex/internal/functions/a;->k()Lqb/o;

    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {p2, v0, v1, p0, p1}, Lio/reactivex/b0;->v2(Lqb/o;ZII)Lio/reactivex/b0;

    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static K0(Ljava/lang/Iterable;II)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lio/reactivex/g0<",
            "+TT;>;>;II)",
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
    invoke-static {p0}, Lio/reactivex/b0;->O2(Ljava/lang/Iterable;)Lio/reactivex/b0;

    .line 4
    move-result-object p0

    .line 5
    invoke-static {}, Lio/reactivex/internal/functions/a;->k()Lqb/o;

    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {p0, v0, p1, p2, v1}, Lio/reactivex/b0;->W0(Lqb/o;IIZ)Lio/reactivex/b0;

    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static K2(Ljava/util/concurrent/Future;)Lio/reactivex/b0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Future<",
            "+TT;>;)",
            "Lio/reactivex/b0<",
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

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/e1;

    .line 8
    const-wide/16 v1, 0x0

    .line 10
    const/4 v3, 0x0

    .line 11
    invoke-direct {v0, p0, v1, v2, v3}, Lio/reactivex/internal/operators/observable/e1;-><init>(Ljava/util/concurrent/Future;JLjava/util/concurrent/TimeUnit;)V

    .line 14
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static varargs K3([Lio/reactivex/g0;)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([",
            "Lio/reactivex/g0<",
            "+TT;>;)",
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
    invoke-static {p0}, Lio/reactivex/b0;->I2([Ljava/lang/Object;)Lio/reactivex/b0;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lio/reactivex/internal/functions/a;->k()Lqb/o;

    .line 8
    move-result-object v1

    .line 9
    array-length p0, p0

    .line 10
    invoke-virtual {v0, v1, p0}, Lio/reactivex/b0;->l2(Lqb/o;I)Lio/reactivex/b0;

    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static L2(Ljava/util/concurrent/Future;JLjava/util/concurrent/TimeUnit;)Lio/reactivex/b0;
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
            "Lio/reactivex/b0<",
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

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "unit is null"

    .line 8
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    new-instance v0, Lio/reactivex/internal/operators/observable/e1;

    .line 13
    invoke-direct {v0, p0, p1, p2, p3}, Lio/reactivex/internal/operators/observable/e1;-><init>(Ljava/util/concurrent/Future;JLjava/util/concurrent/TimeUnit;)V

    .line 16
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public static varargs L3(II[Lio/reactivex/g0;)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(II[",
            "Lio/reactivex/g0<",
            "+TT;>;)",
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
    invoke-static {p2}, Lio/reactivex/b0;->I2([Ljava/lang/Object;)Lio/reactivex/b0;

    .line 4
    move-result-object p2

    .line 5
    invoke-static {}, Lio/reactivex/internal/functions/a;->k()Lqb/o;

    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x1

    .line 10
    invoke-virtual {p2, v0, v1, p0, p1}, Lio/reactivex/b0;->v2(Lqb/o;ZII)Lio/reactivex/b0;

    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static M2(Ljava/util/concurrent/Future;JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Future<",
            "+TT;>;J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            ")",
            "Lio/reactivex/b0<",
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
    invoke-static {p4, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    invoke-static {p0, p1, p2, p3}, Lio/reactivex/b0;->L2(Ljava/util/concurrent/Future;JLjava/util/concurrent/TimeUnit;)Lio/reactivex/b0;

    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0, p4}, Lio/reactivex/b0;->I5(Lio/reactivex/j0;)Lio/reactivex/b0;

    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static varargs M3([Lio/reactivex/g0;)Lio/reactivex/b0;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([",
            "Lio/reactivex/g0<",
            "+TT;>;)",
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
    invoke-static {p0}, Lio/reactivex/b0;->I2([Ljava/lang/Object;)Lio/reactivex/b0;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lio/reactivex/internal/functions/a;->k()Lqb/o;

    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x1

    .line 10
    array-length p0, p0

    .line 11
    invoke-virtual {v0, v1, v2, p0}, Lio/reactivex/b0;->u2(Lqb/o;ZI)Lio/reactivex/b0;

    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method private M6(JLjava/util/concurrent/TimeUnit;Lio/reactivex/g0;Lio/reactivex/j0;)Lio/reactivex/b0;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/g0<",
            "+TT;>;",
            "Lio/reactivex/j0;",
            ")",
            "Lio/reactivex/b0<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "timeUnit is null"

    .line 3
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "scheduler is null"

    .line 8
    invoke-static {p5, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    new-instance v1, Lio/reactivex/internal/operators/observable/a4;

    .line 13
    move-object v2, p0

    .line 14
    move-wide v3, p1

    .line 15
    move-object v5, p3

    .line 16
    move-object v7, p4

    .line 17
    move-object v6, p5

    .line 18
    invoke-direct/range {v1 .. v7}, Lio/reactivex/internal/operators/observable/a4;-><init>(Lio/reactivex/b0;JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;Lio/reactivex/g0;)V

    .line 21
    invoke-static {v1}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method

.method public static N2(Ljava/util/concurrent/Future;Lio/reactivex/j0;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Future<",
            "+TT;>;",
            "Lio/reactivex/j0;",
            ")",
            "Lio/reactivex/b0<",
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
    invoke-static {p0}, Lio/reactivex/b0;->K2(Ljava/util/concurrent/Future;)Lio/reactivex/b0;

    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0, p1}, Lio/reactivex/b0;->I5(Lio/reactivex/j0;)Lio/reactivex/b0;

    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static N3(Lio/reactivex/g0;)Lio/reactivex/b0;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "+",
            "Lio/reactivex/g0<",
            "+TT;>;>;)",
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
    const-string v0, "sources is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v1, Lio/reactivex/internal/operators/observable/w0;

    .line 8
    invoke-static {}, Lio/reactivex/internal/functions/a;->k()Lqb/o;

    .line 11
    move-result-object v3

    .line 12
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 15
    move-result v6

    .line 16
    const/4 v4, 0x1

    .line 17
    const v5, 0x7fffffff

    .line 20
    move-object v2, p0

    .line 21
    invoke-direct/range {v1 .. v6}, Lio/reactivex/internal/operators/observable/w0;-><init>(Lio/reactivex/g0;Lqb/o;ZII)V

    .line 24
    invoke-static {v1}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method

.method private N6(Lio/reactivex/g0;Lqb/o;Lio/reactivex/g0;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "TU;>;",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/g0<",
            "TV;>;>;",
            "Lio/reactivex/g0<",
            "+TT;>;)",
            "Lio/reactivex/b0<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "itemTimeoutIndicator is null"

    .line 3
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/z3;

    .line 8
    invoke-direct {v0, p0, p1, p2, p3}, Lio/reactivex/internal/operators/observable/z3;-><init>(Lio/reactivex/b0;Lio/reactivex/g0;Lqb/o;Lio/reactivex/g0;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public static O2(Ljava/lang/Iterable;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+TT;>;)",
            "Lio/reactivex/b0<",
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
    const-string v0, "source is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/f1;

    .line 8
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/observable/f1;-><init>(Ljava/lang/Iterable;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static O3(Lio/reactivex/g0;I)Lio/reactivex/b0;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "+",
            "Lio/reactivex/g0<",
            "+TT;>;>;I)",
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
    const-string v0, "sources is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "maxConcurrency"

    .line 8
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 11
    new-instance v1, Lio/reactivex/internal/operators/observable/w0;

    .line 13
    invoke-static {}, Lio/reactivex/internal/functions/a;->k()Lqb/o;

    .line 16
    move-result-object v3

    .line 17
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 20
    move-result v6

    .line 21
    const/4 v4, 0x1

    .line 22
    move-object v2, p0

    .line 23
    move v5, p1

    .line 24
    invoke-direct/range {v1 .. v6}, Lio/reactivex/internal/operators/observable/w0;-><init>(Lio/reactivex/g0;Lqb/o;ZII)V

    .line 27
    invoke-static {v1}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 30
    move-result-object p0

    .line 31
    return-object p0
.end method

.method public static O6(JLjava/util/concurrent/TimeUnit;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lio/reactivex/b0<",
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

    .line 4
    move-result-object v0

    .line 5
    invoke-static {p0, p1, p2, v0}, Lio/reactivex/b0;->P6(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/b0;

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static O7(Lio/reactivex/g0;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "TT;>;)",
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
    const-string v0, "source is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    instance-of v0, p0, Lio/reactivex/b0;

    .line 8
    if-eqz v0, :cond_0

    .line 10
    check-cast p0, Lio/reactivex/b0;

    .line 12
    invoke-static {p0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :cond_0
    new-instance v0, Lio/reactivex/internal/operators/observable/h1;

    .line 19
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/observable/h1;-><init>(Lio/reactivex/g0;)V

    .line 22
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public static P2(Lorg/reactivestreams/u;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/u<",
            "+TT;>;)",
            "Lio/reactivex/b0<",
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
    const-string v0, "publisher is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/g1;

    .line 8
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/observable/g1;-><init>(Lorg/reactivestreams/u;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static P3(Lio/reactivex/g0;Lio/reactivex/g0;)Lio/reactivex/b0;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "+TT;>;",
            "Lio/reactivex/g0<",
            "+TT;>;)",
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
    const-string v0, "source1 is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "source2 is null"

    .line 8
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const/4 v0, 0x2

    .line 12
    new-array v1, v0, [Lio/reactivex/g0;

    .line 14
    const/4 v2, 0x0

    .line 15
    aput-object p0, v1, v2

    .line 17
    const/4 p0, 0x1

    .line 18
    aput-object p1, v1, p0

    .line 20
    invoke-static {v1}, Lio/reactivex/b0;->I2([Ljava/lang/Object;)Lio/reactivex/b0;

    .line 23
    move-result-object p1

    .line 24
    invoke-static {}, Lio/reactivex/internal/functions/a;->k()Lqb/o;

    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {p1, v1, p0, v0}, Lio/reactivex/b0;->u2(Lqb/o;ZI)Lio/reactivex/b0;

    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method

.method public static P6(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/b0;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            ")",
            "Lio/reactivex/b0<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 1
    const-string v0, "unit is null"

    .line 3
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "scheduler is null"

    .line 8
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    new-instance v0, Lio/reactivex/internal/operators/observable/b4;

    .line 13
    const-wide/16 v1, 0x0

    .line 15
    invoke-static {p0, p1, v1, v2}, Ljava/lang/Math;->max(JJ)J

    .line 18
    move-result-wide p0

    .line 19
    invoke-direct {v0, p0, p1, p2, p3}, Lio/reactivex/internal/operators/observable/b4;-><init>(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)V

    .line 22
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public static P7(Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lqb/n;)Lio/reactivex/b0;
    .locals 3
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
            "Lio/reactivex/g0<",
            "+TT1;>;",
            "Lio/reactivex/g0<",
            "+TT2;>;",
            "Lio/reactivex/g0<",
            "+TT3;>;",
            "Lio/reactivex/g0<",
            "+TT4;>;",
            "Lio/reactivex/g0<",
            "+TT5;>;",
            "Lio/reactivex/g0<",
            "+TT6;>;",
            "Lio/reactivex/g0<",
            "+TT7;>;",
            "Lio/reactivex/g0<",
            "+TT8;>;",
            "Lio/reactivex/g0<",
            "+TT9;>;",
            "Lqb/n<",
            "-TT1;-TT2;-TT3;-TT4;-TT5;-TT6;-TT7;-TT8;-TT9;+TR;>;)",
            "Lio/reactivex/b0<",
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
    const/4 v0, 0x0

    .line 2
    const-string v1, "source1 is null"

    .line 4
    invoke-static {p0, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 7
    const-string v1, "source2 is null"

    .line 9
    invoke-static {p1, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    const-string v1, "source3 is null"

    .line 14
    invoke-static {p2, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 17
    const-string v1, "source4 is null"

    .line 19
    invoke-static {p3, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 22
    const-string v1, "source5 is null"

    .line 24
    invoke-static {p4, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 27
    const-string v1, "source6 is null"

    .line 29
    invoke-static {p5, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 32
    const-string v1, "source7 is null"

    .line 34
    invoke-static {p6, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 37
    const-string v1, "source8 is null"

    .line 39
    invoke-static {p7, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 42
    const-string v1, "source9 is null"

    .line 44
    invoke-static {p8, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 47
    invoke-static {p9}, Lio/reactivex/internal/functions/a;->E(Lqb/n;)Lqb/o;

    .line 50
    move-result-object p9

    .line 51
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 54
    move-result v1

    .line 55
    const/16 v2, 0x9

    .line 57
    new-array v2, v2, [Lio/reactivex/g0;

    .line 59
    aput-object p0, v2, v0

    .line 61
    const/4 p0, 0x1

    .line 62
    aput-object p1, v2, p0

    .line 64
    const/4 p0, 0x2

    .line 65
    aput-object p2, v2, p0

    .line 67
    const/4 p0, 0x3

    .line 68
    aput-object p3, v2, p0

    .line 70
    const/4 p0, 0x4

    .line 71
    aput-object p4, v2, p0

    .line 73
    const/4 p0, 0x5

    .line 74
    aput-object p5, v2, p0

    .line 76
    const/4 p0, 0x6

    .line 77
    aput-object p6, v2, p0

    .line 79
    const/4 p0, 0x7

    .line 80
    aput-object p7, v2, p0

    .line 82
    const/16 p0, 0x8

    .line 84
    aput-object p8, v2, p0

    .line 86
    invoke-static {p9, v0, v1, v2}, Lio/reactivex/b0;->b8(Lqb/o;ZI[Lio/reactivex/g0;)Lio/reactivex/b0;

    .line 89
    move-result-object p0

    .line 90
    return-object p0
.end method

.method public static Q2(Ljava/util/concurrent/Callable;Lqb/b;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "S:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "TS;>;",
            "Lqb/b<",
            "TS;",
            "Lio/reactivex/k<",
            "TT;>;>;)",
            "Lio/reactivex/b0<",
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
    const-string v0, "generator is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    invoke-static {p1}, Lio/reactivex/internal/operators/observable/o1;->l(Lqb/b;)Lqb/c;

    .line 9
    move-result-object p1

    .line 10
    invoke-static {}, Lio/reactivex/internal/functions/a;->h()Lqb/g;

    .line 13
    move-result-object v0

    .line 14
    invoke-static {p0, p1, v0}, Lio/reactivex/b0;->T2(Ljava/util/concurrent/Callable;Lqb/c;Lqb/g;)Lio/reactivex/b0;

    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static Q3(Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;)Lio/reactivex/b0;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "+TT;>;",
            "Lio/reactivex/g0<",
            "+TT;>;",
            "Lio/reactivex/g0<",
            "+TT;>;)",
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
    const-string v0, "source1 is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "source2 is null"

    .line 8
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "source3 is null"

    .line 13
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    const/4 v0, 0x3

    .line 17
    new-array v1, v0, [Lio/reactivex/g0;

    .line 19
    const/4 v2, 0x0

    .line 20
    aput-object p0, v1, v2

    .line 22
    const/4 p0, 0x1

    .line 23
    aput-object p1, v1, p0

    .line 25
    const/4 p1, 0x2

    .line 26
    aput-object p2, v1, p1

    .line 28
    invoke-static {v1}, Lio/reactivex/b0;->I2([Ljava/lang/Object;)Lio/reactivex/b0;

    .line 31
    move-result-object p1

    .line 32
    invoke-static {}, Lio/reactivex/internal/functions/a;->k()Lqb/o;

    .line 35
    move-result-object p2

    .line 36
    invoke-virtual {p1, p2, p0, v0}, Lio/reactivex/b0;->u2(Lqb/o;ZI)Lio/reactivex/b0;

    .line 39
    move-result-object p0

    .line 40
    return-object p0
.end method

.method public static Q7(Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lqb/m;)Lio/reactivex/b0;
    .locals 3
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
            "Lio/reactivex/g0<",
            "+TT1;>;",
            "Lio/reactivex/g0<",
            "+TT2;>;",
            "Lio/reactivex/g0<",
            "+TT3;>;",
            "Lio/reactivex/g0<",
            "+TT4;>;",
            "Lio/reactivex/g0<",
            "+TT5;>;",
            "Lio/reactivex/g0<",
            "+TT6;>;",
            "Lio/reactivex/g0<",
            "+TT7;>;",
            "Lio/reactivex/g0<",
            "+TT8;>;",
            "Lqb/m<",
            "-TT1;-TT2;-TT3;-TT4;-TT5;-TT6;-TT7;-TT8;+TR;>;)",
            "Lio/reactivex/b0<",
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
    const/4 v0, 0x0

    .line 2
    const-string v1, "source1 is null"

    .line 4
    invoke-static {p0, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 7
    const-string v1, "source2 is null"

    .line 9
    invoke-static {p1, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    const-string v1, "source3 is null"

    .line 14
    invoke-static {p2, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 17
    const-string v1, "source4 is null"

    .line 19
    invoke-static {p3, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 22
    const-string v1, "source5 is null"

    .line 24
    invoke-static {p4, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 27
    const-string v1, "source6 is null"

    .line 29
    invoke-static {p5, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 32
    const-string v1, "source7 is null"

    .line 34
    invoke-static {p6, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 37
    const-string v1, "source8 is null"

    .line 39
    invoke-static {p7, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 42
    invoke-static {p8}, Lio/reactivex/internal/functions/a;->D(Lqb/m;)Lqb/o;

    .line 45
    move-result-object p8

    .line 46
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 49
    move-result v1

    .line 50
    const/16 v2, 0x8

    .line 52
    new-array v2, v2, [Lio/reactivex/g0;

    .line 54
    aput-object p0, v2, v0

    .line 56
    const/4 p0, 0x1

    .line 57
    aput-object p1, v2, p0

    .line 59
    const/4 p0, 0x2

    .line 60
    aput-object p2, v2, p0

    .line 62
    const/4 p0, 0x3

    .line 63
    aput-object p3, v2, p0

    .line 65
    const/4 p0, 0x4

    .line 66
    aput-object p4, v2, p0

    .line 68
    const/4 p0, 0x5

    .line 69
    aput-object p5, v2, p0

    .line 71
    const/4 p0, 0x6

    .line 72
    aput-object p6, v2, p0

    .line 74
    const/4 p0, 0x7

    .line 75
    aput-object p7, v2, p0

    .line 77
    invoke-static {p8, v0, v1, v2}, Lio/reactivex/b0;->b8(Lqb/o;ZI[Lio/reactivex/g0;)Lio/reactivex/b0;

    .line 80
    move-result-object p0

    .line 81
    return-object p0
.end method

.method public static R2(Ljava/util/concurrent/Callable;Lqb/b;Lqb/g;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "S:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "TS;>;",
            "Lqb/b<",
            "TS;",
            "Lio/reactivex/k<",
            "TT;>;>;",
            "Lqb/g<",
            "-TS;>;)",
            "Lio/reactivex/b0<",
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
    const-string v0, "generator is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    invoke-static {p1}, Lio/reactivex/internal/operators/observable/o1;->l(Lqb/b;)Lqb/c;

    .line 9
    move-result-object p1

    .line 10
    invoke-static {p0, p1, p2}, Lio/reactivex/b0;->T2(Ljava/util/concurrent/Callable;Lqb/c;Lqb/g;)Lio/reactivex/b0;

    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static R3(Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;)Lio/reactivex/b0;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "+TT;>;",
            "Lio/reactivex/g0<",
            "+TT;>;",
            "Lio/reactivex/g0<",
            "+TT;>;",
            "Lio/reactivex/g0<",
            "+TT;>;)",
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
    const-string v0, "source1 is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "source2 is null"

    .line 8
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "source3 is null"

    .line 13
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    const-string v0, "source4 is null"

    .line 18
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 21
    const/4 v0, 0x4

    .line 22
    new-array v1, v0, [Lio/reactivex/g0;

    .line 24
    const/4 v2, 0x0

    .line 25
    aput-object p0, v1, v2

    .line 27
    const/4 p0, 0x1

    .line 28
    aput-object p1, v1, p0

    .line 30
    const/4 p1, 0x2

    .line 31
    aput-object p2, v1, p1

    .line 33
    const/4 p1, 0x3

    .line 34
    aput-object p3, v1, p1

    .line 36
    invoke-static {v1}, Lio/reactivex/b0;->I2([Ljava/lang/Object;)Lio/reactivex/b0;

    .line 39
    move-result-object p1

    .line 40
    invoke-static {}, Lio/reactivex/internal/functions/a;->k()Lqb/o;

    .line 43
    move-result-object p2

    .line 44
    invoke-virtual {p1, p2, p0, v0}, Lio/reactivex/b0;->u2(Lqb/o;ZI)Lio/reactivex/b0;

    .line 47
    move-result-object p0

    .line 48
    return-object p0
.end method

.method public static R7(Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lqb/l;)Lio/reactivex/b0;
    .locals 3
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
            "Lio/reactivex/g0<",
            "+TT1;>;",
            "Lio/reactivex/g0<",
            "+TT2;>;",
            "Lio/reactivex/g0<",
            "+TT3;>;",
            "Lio/reactivex/g0<",
            "+TT4;>;",
            "Lio/reactivex/g0<",
            "+TT5;>;",
            "Lio/reactivex/g0<",
            "+TT6;>;",
            "Lio/reactivex/g0<",
            "+TT7;>;",
            "Lqb/l<",
            "-TT1;-TT2;-TT3;-TT4;-TT5;-TT6;-TT7;+TR;>;)",
            "Lio/reactivex/b0<",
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
    const/4 v0, 0x0

    .line 2
    const-string v1, "source1 is null"

    .line 4
    invoke-static {p0, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 7
    const-string v1, "source2 is null"

    .line 9
    invoke-static {p1, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    const-string v1, "source3 is null"

    .line 14
    invoke-static {p2, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 17
    const-string v1, "source4 is null"

    .line 19
    invoke-static {p3, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 22
    const-string v1, "source5 is null"

    .line 24
    invoke-static {p4, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 27
    const-string v1, "source6 is null"

    .line 29
    invoke-static {p5, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 32
    const-string v1, "source7 is null"

    .line 34
    invoke-static {p6, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 37
    invoke-static {p7}, Lio/reactivex/internal/functions/a;->C(Lqb/l;)Lqb/o;

    .line 40
    move-result-object p7

    .line 41
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 44
    move-result v1

    .line 45
    const/4 v2, 0x7

    .line 46
    new-array v2, v2, [Lio/reactivex/g0;

    .line 48
    aput-object p0, v2, v0

    .line 50
    const/4 p0, 0x1

    .line 51
    aput-object p1, v2, p0

    .line 53
    const/4 p0, 0x2

    .line 54
    aput-object p2, v2, p0

    .line 56
    const/4 p0, 0x3

    .line 57
    aput-object p3, v2, p0

    .line 59
    const/4 p0, 0x4

    .line 60
    aput-object p4, v2, p0

    .line 62
    const/4 p0, 0x5

    .line 63
    aput-object p5, v2, p0

    .line 65
    const/4 p0, 0x6

    .line 66
    aput-object p6, v2, p0

    .line 68
    invoke-static {p7, v0, v1, v2}, Lio/reactivex/b0;->b8(Lqb/o;ZI[Lio/reactivex/g0;)Lio/reactivex/b0;

    .line 71
    move-result-object p0

    .line 72
    return-object p0
.end method

.method public static S2(Ljava/util/concurrent/Callable;Lqb/c;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "S:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "TS;>;",
            "Lqb/c<",
            "TS;",
            "Lio/reactivex/k<",
            "TT;>;TS;>;)",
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
    invoke-static {}, Lio/reactivex/internal/functions/a;->h()Lqb/g;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {p0, p1, v0}, Lio/reactivex/b0;->T2(Ljava/util/concurrent/Callable;Lqb/c;Lqb/g;)Lio/reactivex/b0;

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static S3(Ljava/lang/Iterable;)Lio/reactivex/b0;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lio/reactivex/g0<",
            "+TT;>;>;)",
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
    invoke-static {p0}, Lio/reactivex/b0;->O2(Ljava/lang/Iterable;)Lio/reactivex/b0;

    .line 4
    move-result-object p0

    .line 5
    invoke-static {}, Lio/reactivex/internal/functions/a;->k()Lqb/o;

    .line 8
    move-result-object v0

    .line 9
    const v1, 0x7fffffff

    .line 12
    const/4 v2, 0x1

    .line 13
    invoke-virtual {p0, v0, v2, v1}, Lio/reactivex/b0;->u2(Lqb/o;ZI)Lio/reactivex/b0;

    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public static S7(Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lqb/k;)Lio/reactivex/b0;
    .locals 3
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
            "Lio/reactivex/g0<",
            "+TT1;>;",
            "Lio/reactivex/g0<",
            "+TT2;>;",
            "Lio/reactivex/g0<",
            "+TT3;>;",
            "Lio/reactivex/g0<",
            "+TT4;>;",
            "Lio/reactivex/g0<",
            "+TT5;>;",
            "Lio/reactivex/g0<",
            "+TT6;>;",
            "Lqb/k<",
            "-TT1;-TT2;-TT3;-TT4;-TT5;-TT6;+TR;>;)",
            "Lio/reactivex/b0<",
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
    const/4 v0, 0x0

    .line 2
    const-string v1, "source1 is null"

    .line 4
    invoke-static {p0, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 7
    const-string v1, "source2 is null"

    .line 9
    invoke-static {p1, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    const-string v1, "source3 is null"

    .line 14
    invoke-static {p2, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 17
    const-string v1, "source4 is null"

    .line 19
    invoke-static {p3, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 22
    const-string v1, "source5 is null"

    .line 24
    invoke-static {p4, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 27
    const-string v1, "source6 is null"

    .line 29
    invoke-static {p5, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 32
    invoke-static {p6}, Lio/reactivex/internal/functions/a;->B(Lqb/k;)Lqb/o;

    .line 35
    move-result-object p6

    .line 36
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 39
    move-result v1

    .line 40
    const/4 v2, 0x6

    .line 41
    new-array v2, v2, [Lio/reactivex/g0;

    .line 43
    aput-object p0, v2, v0

    .line 45
    const/4 p0, 0x1

    .line 46
    aput-object p1, v2, p0

    .line 48
    const/4 p0, 0x2

    .line 49
    aput-object p2, v2, p0

    .line 51
    const/4 p0, 0x3

    .line 52
    aput-object p3, v2, p0

    .line 54
    const/4 p0, 0x4

    .line 55
    aput-object p4, v2, p0

    .line 57
    const/4 p0, 0x5

    .line 58
    aput-object p5, v2, p0

    .line 60
    invoke-static {p6, v0, v1, v2}, Lio/reactivex/b0;->b8(Lqb/o;ZI[Lio/reactivex/g0;)Lio/reactivex/b0;

    .line 63
    move-result-object p0

    .line 64
    return-object p0
.end method

.method public static T()I
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public static T2(Ljava/util/concurrent/Callable;Lqb/c;Lqb/g;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "S:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "TS;>;",
            "Lqb/c<",
            "TS;",
            "Lio/reactivex/k<",
            "TT;>;TS;>;",
            "Lqb/g<",
            "-TS;>;)",
            "Lio/reactivex/b0<",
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
    const-string v0, "initialState is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "generator is null"

    .line 8
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "disposeState is null"

    .line 13
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    new-instance v0, Lio/reactivex/internal/operators/observable/i1;

    .line 18
    invoke-direct {v0, p0, p1, p2}, Lio/reactivex/internal/operators/observable/i1;-><init>(Ljava/util/concurrent/Callable;Lqb/c;Lqb/g;)V

    .line 21
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method public static T3(Ljava/lang/Iterable;I)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lio/reactivex/g0<",
            "+TT;>;>;I)",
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
    invoke-static {p0}, Lio/reactivex/b0;->O2(Ljava/lang/Iterable;)Lio/reactivex/b0;

    .line 4
    move-result-object p0

    .line 5
    invoke-static {}, Lio/reactivex/internal/functions/a;->k()Lqb/o;

    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x1

    .line 10
    invoke-virtual {p0, v0, v1, p1}, Lio/reactivex/b0;->u2(Lqb/o;ZI)Lio/reactivex/b0;

    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static T7(Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lqb/j;)Lio/reactivex/b0;
    .locals 3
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
            "Lio/reactivex/g0<",
            "+TT1;>;",
            "Lio/reactivex/g0<",
            "+TT2;>;",
            "Lio/reactivex/g0<",
            "+TT3;>;",
            "Lio/reactivex/g0<",
            "+TT4;>;",
            "Lio/reactivex/g0<",
            "+TT5;>;",
            "Lqb/j<",
            "-TT1;-TT2;-TT3;-TT4;-TT5;+TR;>;)",
            "Lio/reactivex/b0<",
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
    const/4 v0, 0x0

    .line 2
    const-string v1, "source1 is null"

    .line 4
    invoke-static {p0, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 7
    const-string v1, "source2 is null"

    .line 9
    invoke-static {p1, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    const-string v1, "source3 is null"

    .line 14
    invoke-static {p2, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 17
    const-string v1, "source4 is null"

    .line 19
    invoke-static {p3, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 22
    const-string v1, "source5 is null"

    .line 24
    invoke-static {p4, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 27
    invoke-static {p5}, Lio/reactivex/internal/functions/a;->A(Lqb/j;)Lqb/o;

    .line 30
    move-result-object p5

    .line 31
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 34
    move-result v1

    .line 35
    const/4 v2, 0x5

    .line 36
    new-array v2, v2, [Lio/reactivex/g0;

    .line 38
    aput-object p0, v2, v0

    .line 40
    const/4 p0, 0x1

    .line 41
    aput-object p1, v2, p0

    .line 43
    const/4 p0, 0x2

    .line 44
    aput-object p2, v2, p0

    .line 46
    const/4 p0, 0x3

    .line 47
    aput-object p3, v2, p0

    .line 49
    const/4 p0, 0x4

    .line 50
    aput-object p4, v2, p0

    .line 52
    invoke-static {p5, v0, v1, v2}, Lio/reactivex/b0;->b8(Lqb/o;ZI[Lio/reactivex/g0;)Lio/reactivex/b0;

    .line 55
    move-result-object p0

    .line 56
    return-object p0
.end method

.method private U1(Lqb/g;Lqb/g;Lqb/a;Lqb/a;)Lio/reactivex/b0;
    .locals 7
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
            "Lqb/a;",
            ")",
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
    const-string v0, "onNext is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "onError is null"

    .line 8
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "onComplete is null"

    .line 13
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    const-string v0, "onAfterTerminate is null"

    .line 18
    invoke-static {p4, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 21
    new-instance v1, Lio/reactivex/internal/operators/observable/o0;

    .line 23
    move-object v2, p0

    .line 24
    move-object v3, p1

    .line 25
    move-object v4, p2

    .line 26
    move-object v5, p3

    .line 27
    move-object v6, p4

    .line 28
    invoke-direct/range {v1 .. v6}, Lio/reactivex/internal/operators/observable/o0;-><init>(Lio/reactivex/g0;Lqb/g;Lqb/g;Lqb/a;Lqb/a;)V

    .line 31
    invoke-static {v1}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 34
    move-result-object p1

    .line 35
    return-object p1
.end method

.method public static U2(Lqb/g;)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/g<",
            "Lio/reactivex/k<",
            "TT;>;>;)",
            "Lio/reactivex/b0<",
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
    const-string v0, "generator is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    invoke-static {}, Lio/reactivex/internal/functions/a;->u()Ljava/util/concurrent/Callable;

    .line 9
    move-result-object v0

    .line 10
    invoke-static {p0}, Lio/reactivex/internal/operators/observable/o1;->m(Lqb/g;)Lqb/c;

    .line 13
    move-result-object p0

    .line 14
    invoke-static {}, Lio/reactivex/internal/functions/a;->h()Lqb/g;

    .line 17
    move-result-object v1

    .line 18
    invoke-static {v0, p0, v1}, Lio/reactivex/b0;->T2(Ljava/util/concurrent/Callable;Lqb/c;Lqb/g;)Lio/reactivex/b0;

    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public static U3(Ljava/lang/Iterable;II)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lio/reactivex/g0<",
            "+TT;>;>;II)",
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
    invoke-static {p0}, Lio/reactivex/b0;->O2(Ljava/lang/Iterable;)Lio/reactivex/b0;

    .line 4
    move-result-object p0

    .line 5
    invoke-static {}, Lio/reactivex/internal/functions/a;->k()Lqb/o;

    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x1

    .line 10
    invoke-virtual {p0, v0, v1, p1, p2}, Lio/reactivex/b0;->v2(Lqb/o;ZII)Lio/reactivex/b0;

    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static U7(Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lqb/i;)Lio/reactivex/b0;
    .locals 3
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
            "Lio/reactivex/g0<",
            "+TT1;>;",
            "Lio/reactivex/g0<",
            "+TT2;>;",
            "Lio/reactivex/g0<",
            "+TT3;>;",
            "Lio/reactivex/g0<",
            "+TT4;>;",
            "Lqb/i<",
            "-TT1;-TT2;-TT3;-TT4;+TR;>;)",
            "Lio/reactivex/b0<",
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
    const/4 v0, 0x0

    .line 2
    const-string v1, "source1 is null"

    .line 4
    invoke-static {p0, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 7
    const-string v1, "source2 is null"

    .line 9
    invoke-static {p1, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    const-string v1, "source3 is null"

    .line 14
    invoke-static {p2, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 17
    const-string v1, "source4 is null"

    .line 19
    invoke-static {p3, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 22
    invoke-static {p4}, Lio/reactivex/internal/functions/a;->z(Lqb/i;)Lqb/o;

    .line 25
    move-result-object p4

    .line 26
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 29
    move-result v1

    .line 30
    const/4 v2, 0x4

    .line 31
    new-array v2, v2, [Lio/reactivex/g0;

    .line 33
    aput-object p0, v2, v0

    .line 35
    const/4 p0, 0x1

    .line 36
    aput-object p1, v2, p0

    .line 38
    const/4 p0, 0x2

    .line 39
    aput-object p2, v2, p0

    .line 41
    const/4 p0, 0x3

    .line 42
    aput-object p3, v2, p0

    .line 44
    invoke-static {p4, v0, v1, v2}, Lio/reactivex/b0;->b8(Lqb/o;ZI[Lio/reactivex/g0;)Lio/reactivex/b0;

    .line 47
    move-result-object p0

    .line 48
    return-object p0
.end method

.method public static V5(Lio/reactivex/g0;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "+",
            "Lio/reactivex/g0<",
            "+TT;>;>;)",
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
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 4
    move-result v0

    .line 5
    invoke-static {p0, v0}, Lio/reactivex/b0;->W5(Lio/reactivex/g0;I)Lio/reactivex/b0;

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static V7(Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lqb/h;)Lio/reactivex/b0;
    .locals 3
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
            "Lio/reactivex/g0<",
            "+TT1;>;",
            "Lio/reactivex/g0<",
            "+TT2;>;",
            "Lio/reactivex/g0<",
            "+TT3;>;",
            "Lqb/h<",
            "-TT1;-TT2;-TT3;+TR;>;)",
            "Lio/reactivex/b0<",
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
    const/4 v0, 0x0

    .line 2
    const-string v1, "source1 is null"

    .line 4
    invoke-static {p0, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 7
    const-string v1, "source2 is null"

    .line 9
    invoke-static {p1, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    const-string v1, "source3 is null"

    .line 14
    invoke-static {p2, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 17
    invoke-static {p3}, Lio/reactivex/internal/functions/a;->y(Lqb/h;)Lqb/o;

    .line 20
    move-result-object p3

    .line 21
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 24
    move-result v1

    .line 25
    const/4 v2, 0x3

    .line 26
    new-array v2, v2, [Lio/reactivex/g0;

    .line 28
    aput-object p0, v2, v0

    .line 30
    const/4 p0, 0x1

    .line 31
    aput-object p1, v2, p0

    .line 33
    const/4 p0, 0x2

    .line 34
    aput-object p2, v2, p0

    .line 36
    invoke-static {p3, v0, v1, v2}, Lio/reactivex/b0;->b8(Lqb/o;ZI[Lio/reactivex/g0;)Lio/reactivex/b0;

    .line 39
    move-result-object p0

    .line 40
    return-object p0
.end method

.method public static W5(Lio/reactivex/g0;I)Lio/reactivex/b0;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "+",
            "Lio/reactivex/g0<",
            "+TT;>;>;I)",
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
    const-string v0, "sources is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "bufferSize"

    .line 8
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 11
    new-instance v0, Lio/reactivex/internal/operators/observable/o3;

    .line 13
    invoke-static {}, Lio/reactivex/internal/functions/a;->k()Lqb/o;

    .line 16
    move-result-object v1

    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-direct {v0, p0, v1, p1, v2}, Lio/reactivex/internal/operators/observable/o3;-><init>(Lio/reactivex/g0;Lqb/o;IZ)V

    .line 21
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method public static W7(Lio/reactivex/g0;Lio/reactivex/g0;Lqb/c;)Lio/reactivex/b0;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "+TT1;>;",
            "Lio/reactivex/g0<",
            "+TT2;>;",
            "Lqb/c<",
            "-TT1;-TT2;+TR;>;)",
            "Lio/reactivex/b0<",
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
    const/4 v0, 0x0

    .line 2
    const-string v1, "source1 is null"

    .line 4
    invoke-static {p0, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 7
    const-string v1, "source2 is null"

    .line 9
    invoke-static {p1, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    invoke-static {p2}, Lio/reactivex/internal/functions/a;->x(Lqb/c;)Lqb/o;

    .line 15
    move-result-object p2

    .line 16
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 19
    move-result v1

    .line 20
    const/4 v2, 0x2

    .line 21
    new-array v2, v2, [Lio/reactivex/g0;

    .line 23
    aput-object p0, v2, v0

    .line 25
    const/4 p0, 0x1

    .line 26
    aput-object p1, v2, p0

    .line 28
    invoke-static {p2, v0, v1, v2}, Lio/reactivex/b0;->b8(Lqb/o;ZI[Lio/reactivex/g0;)Lio/reactivex/b0;

    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method

.method public static X5(Lio/reactivex/g0;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "+",
            "Lio/reactivex/g0<",
            "+TT;>;>;)",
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
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 4
    move-result v0

    .line 5
    invoke-static {p0, v0}, Lio/reactivex/b0;->Y5(Lio/reactivex/g0;I)Lio/reactivex/b0;

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static X7(Lio/reactivex/g0;Lio/reactivex/g0;Lqb/c;Z)Lio/reactivex/b0;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "+TT1;>;",
            "Lio/reactivex/g0<",
            "+TT2;>;",
            "Lqb/c<",
            "-TT1;-TT2;+TR;>;Z)",
            "Lio/reactivex/b0<",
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
    const-string v0, "source1 is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "source2 is null"

    .line 8
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    invoke-static {p2}, Lio/reactivex/internal/functions/a;->x(Lqb/c;)Lqb/o;

    .line 14
    move-result-object p2

    .line 15
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 18
    move-result v0

    .line 19
    const/4 v1, 0x2

    .line 20
    new-array v1, v1, [Lio/reactivex/g0;

    .line 22
    const/4 v2, 0x0

    .line 23
    aput-object p0, v1, v2

    .line 25
    const/4 p0, 0x1

    .line 26
    aput-object p1, v1, p0

    .line 28
    invoke-static {p2, p3, v0, v1}, Lio/reactivex/b0;->b8(Lqb/o;ZI[Lio/reactivex/g0;)Lio/reactivex/b0;

    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method

.method public static Y5(Lio/reactivex/g0;I)Lio/reactivex/b0;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "+",
            "Lio/reactivex/g0<",
            "+TT;>;>;I)",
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
    const-string v0, "sources is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "prefetch"

    .line 8
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 11
    new-instance v0, Lio/reactivex/internal/operators/observable/o3;

    .line 13
    invoke-static {}, Lio/reactivex/internal/functions/a;->k()Lqb/o;

    .line 16
    move-result-object v1

    .line 17
    const/4 v2, 0x1

    .line 18
    invoke-direct {v0, p0, v1, p1, v2}, Lio/reactivex/internal/operators/observable/o3;-><init>(Lio/reactivex/g0;Lqb/o;IZ)V

    .line 21
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method public static Y7(Lio/reactivex/g0;Lio/reactivex/g0;Lqb/c;ZI)Lio/reactivex/b0;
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
            "Lio/reactivex/g0<",
            "+TT1;>;",
            "Lio/reactivex/g0<",
            "+TT2;>;",
            "Lqb/c<",
            "-TT1;-TT2;+TR;>;ZI)",
            "Lio/reactivex/b0<",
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
    const-string v0, "source1 is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "source2 is null"

    .line 8
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    invoke-static {p2}, Lio/reactivex/internal/functions/a;->x(Lqb/c;)Lqb/o;

    .line 14
    move-result-object p2

    .line 15
    const/4 v0, 0x2

    .line 16
    new-array v0, v0, [Lio/reactivex/g0;

    .line 18
    const/4 v1, 0x0

    .line 19
    aput-object p0, v0, v1

    .line 21
    const/4 p0, 0x1

    .line 22
    aput-object p1, v0, p0

    .line 24
    invoke-static {p2, p3, p4, v0}, Lio/reactivex/b0;->b8(Lqb/o;ZI[Lio/reactivex/g0;)Lio/reactivex/b0;

    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method

.method public static Z(Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lqb/n;)Lio/reactivex/b0;
    .locals 3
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
            "Lio/reactivex/g0<",
            "+TT1;>;",
            "Lio/reactivex/g0<",
            "+TT2;>;",
            "Lio/reactivex/g0<",
            "+TT3;>;",
            "Lio/reactivex/g0<",
            "+TT4;>;",
            "Lio/reactivex/g0<",
            "+TT5;>;",
            "Lio/reactivex/g0<",
            "+TT6;>;",
            "Lio/reactivex/g0<",
            "+TT7;>;",
            "Lio/reactivex/g0<",
            "+TT8;>;",
            "Lio/reactivex/g0<",
            "+TT9;>;",
            "Lqb/n<",
            "-TT1;-TT2;-TT3;-TT4;-TT5;-TT6;-TT7;-TT8;-TT9;+TR;>;)",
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
    const-string v0, "source1 is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "source2 is null"

    .line 8
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "source3 is null"

    .line 13
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    const-string v0, "source4 is null"

    .line 18
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 21
    const-string v0, "source5 is null"

    .line 23
    invoke-static {p4, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 26
    const-string v0, "source6 is null"

    .line 28
    invoke-static {p5, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 31
    const-string v0, "source7 is null"

    .line 33
    invoke-static {p6, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 36
    const-string v0, "source8 is null"

    .line 38
    invoke-static {p7, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 41
    const-string v0, "source9 is null"

    .line 43
    invoke-static {p8, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 46
    invoke-static {p9}, Lio/reactivex/internal/functions/a;->E(Lqb/n;)Lqb/o;

    .line 49
    move-result-object p9

    .line 50
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 53
    move-result v0

    .line 54
    const/16 v1, 0x9

    .line 56
    new-array v1, v1, [Lio/reactivex/g0;

    .line 58
    const/4 v2, 0x0

    .line 59
    aput-object p0, v1, v2

    .line 61
    const/4 p0, 0x1

    .line 62
    aput-object p1, v1, p0

    .line 64
    const/4 p0, 0x2

    .line 65
    aput-object p2, v1, p0

    .line 67
    const/4 p0, 0x3

    .line 68
    aput-object p3, v1, p0

    .line 70
    const/4 p0, 0x4

    .line 71
    aput-object p4, v1, p0

    .line 73
    const/4 p0, 0x5

    .line 74
    aput-object p5, v1, p0

    .line 76
    const/4 p0, 0x6

    .line 77
    aput-object p6, v1, p0

    .line 79
    const/4 p0, 0x7

    .line 80
    aput-object p7, v1, p0

    .line 82
    const/16 p0, 0x8

    .line 84
    aput-object p8, v1, p0

    .line 86
    invoke-static {v1, p9, v0}, Lio/reactivex/b0;->l0([Lio/reactivex/g0;Lqb/o;I)Lio/reactivex/b0;

    .line 89
    move-result-object p0

    .line 90
    return-object p0
.end method

.method public static Z3()Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">()",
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
    sget-object v0, Lio/reactivex/internal/operators/observable/c2;->a:Lio/reactivex/b0;

    .line 3
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public static Z7(Lio/reactivex/g0;Lqb/o;)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "+",
            "Lio/reactivex/g0<",
            "+TT;>;>;",
            "Lqb/o<",
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;)",
            "Lio/reactivex/b0<",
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
    const-string v0, "zipper is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "sources is null"

    .line 8
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    new-instance v0, Lio/reactivex/internal/operators/observable/c4;

    .line 13
    const/16 v1, 0x10

    .line 15
    invoke-direct {v0, p0, v1}, Lio/reactivex/internal/operators/observable/c4;-><init>(Lio/reactivex/g0;I)V

    .line 18
    invoke-static {p1}, Lio/reactivex/internal/operators/observable/o1;->n(Lqb/o;)Lqb/o;

    .line 21
    move-result-object p0

    .line 22
    invoke-virtual {v0, p0}, Lio/reactivex/b0;->k2(Lqb/o;)Lio/reactivex/b0;

    .line 25
    move-result-object p0

    .line 26
    invoke-static {p0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 29
    move-result-object p0

    .line 30
    return-object p0
.end method

.method public static a0(Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lqb/m;)Lio/reactivex/b0;
    .locals 3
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
            "Lio/reactivex/g0<",
            "+TT1;>;",
            "Lio/reactivex/g0<",
            "+TT2;>;",
            "Lio/reactivex/g0<",
            "+TT3;>;",
            "Lio/reactivex/g0<",
            "+TT4;>;",
            "Lio/reactivex/g0<",
            "+TT5;>;",
            "Lio/reactivex/g0<",
            "+TT6;>;",
            "Lio/reactivex/g0<",
            "+TT7;>;",
            "Lio/reactivex/g0<",
            "+TT8;>;",
            "Lqb/m<",
            "-TT1;-TT2;-TT3;-TT4;-TT5;-TT6;-TT7;-TT8;+TR;>;)",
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
    const-string v0, "source1 is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "source2 is null"

    .line 8
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "source3 is null"

    .line 13
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    const-string v0, "source4 is null"

    .line 18
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 21
    const-string v0, "source5 is null"

    .line 23
    invoke-static {p4, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 26
    const-string v0, "source6 is null"

    .line 28
    invoke-static {p5, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 31
    const-string v0, "source7 is null"

    .line 33
    invoke-static {p6, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 36
    const-string v0, "source8 is null"

    .line 38
    invoke-static {p7, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 41
    invoke-static {p8}, Lio/reactivex/internal/functions/a;->D(Lqb/m;)Lqb/o;

    .line 44
    move-result-object p8

    .line 45
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 48
    move-result v0

    .line 49
    const/16 v1, 0x8

    .line 51
    new-array v1, v1, [Lio/reactivex/g0;

    .line 53
    const/4 v2, 0x0

    .line 54
    aput-object p0, v1, v2

    .line 56
    const/4 p0, 0x1

    .line 57
    aput-object p1, v1, p0

    .line 59
    const/4 p0, 0x2

    .line 60
    aput-object p2, v1, p0

    .line 62
    const/4 p0, 0x3

    .line 63
    aput-object p3, v1, p0

    .line 65
    const/4 p0, 0x4

    .line 66
    aput-object p4, v1, p0

    .line 68
    const/4 p0, 0x5

    .line 69
    aput-object p5, v1, p0

    .line 71
    const/4 p0, 0x6

    .line 72
    aput-object p6, v1, p0

    .line 74
    const/4 p0, 0x7

    .line 75
    aput-object p7, v1, p0

    .line 77
    invoke-static {v1, p8, v0}, Lio/reactivex/b0;->l0([Lio/reactivex/g0;Lqb/o;I)Lio/reactivex/b0;

    .line 80
    move-result-object p0

    .line 81
    return-object p0
.end method

.method public static a8(Ljava/lang/Iterable;Lqb/o;)Lio/reactivex/b0;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lio/reactivex/g0<",
            "+TT;>;>;",
            "Lqb/o<",
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;)",
            "Lio/reactivex/b0<",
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
    const-string v0, "zipper is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "sources is null"

    .line 8
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    new-instance v1, Lio/reactivex/internal/operators/observable/n4;

    .line 13
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 16
    move-result v5

    .line 17
    const/4 v6, 0x0

    .line 18
    const/4 v2, 0x0

    .line 19
    move-object v3, p0

    .line 20
    move-object v4, p1

    .line 21
    invoke-direct/range {v1 .. v6}, Lio/reactivex/internal/operators/observable/n4;-><init>([Lio/reactivex/g0;Ljava/lang/Iterable;Lqb/o;IZ)V

    .line 24
    invoke-static {v1}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method

.method public static b0(Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lqb/l;)Lio/reactivex/b0;
    .locals 3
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
            "Lio/reactivex/g0<",
            "+TT1;>;",
            "Lio/reactivex/g0<",
            "+TT2;>;",
            "Lio/reactivex/g0<",
            "+TT3;>;",
            "Lio/reactivex/g0<",
            "+TT4;>;",
            "Lio/reactivex/g0<",
            "+TT5;>;",
            "Lio/reactivex/g0<",
            "+TT6;>;",
            "Lio/reactivex/g0<",
            "+TT7;>;",
            "Lqb/l<",
            "-TT1;-TT2;-TT3;-TT4;-TT5;-TT6;-TT7;+TR;>;)",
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
    const-string v0, "source1 is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "source2 is null"

    .line 8
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "source3 is null"

    .line 13
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    const-string v0, "source4 is null"

    .line 18
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 21
    const-string v0, "source5 is null"

    .line 23
    invoke-static {p4, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 26
    const-string v0, "source6 is null"

    .line 28
    invoke-static {p5, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 31
    const-string v0, "source7 is null"

    .line 33
    invoke-static {p6, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 36
    invoke-static {p7}, Lio/reactivex/internal/functions/a;->C(Lqb/l;)Lqb/o;

    .line 39
    move-result-object p7

    .line 40
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 43
    move-result v0

    .line 44
    const/4 v1, 0x7

    .line 45
    new-array v1, v1, [Lio/reactivex/g0;

    .line 47
    const/4 v2, 0x0

    .line 48
    aput-object p0, v1, v2

    .line 50
    const/4 p0, 0x1

    .line 51
    aput-object p1, v1, p0

    .line 53
    const/4 p0, 0x2

    .line 54
    aput-object p2, v1, p0

    .line 56
    const/4 p0, 0x3

    .line 57
    aput-object p3, v1, p0

    .line 59
    const/4 p0, 0x4

    .line 60
    aput-object p4, v1, p0

    .line 62
    const/4 p0, 0x5

    .line 63
    aput-object p5, v1, p0

    .line 65
    const/4 p0, 0x6

    .line 66
    aput-object p6, v1, p0

    .line 68
    invoke-static {v1, p7, v0}, Lio/reactivex/b0;->l0([Lio/reactivex/g0;Lqb/o;I)Lio/reactivex/b0;

    .line 71
    move-result-object p0

    .line 72
    return-object p0
.end method

.method public static varargs b8(Lqb/o;ZI[Lio/reactivex/g0;)Lio/reactivex/b0;
    .locals 7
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
            "+TR;>;ZI[",
            "Lio/reactivex/g0<",
            "+TT;>;)",
            "Lio/reactivex/b0<",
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
    array-length v0, p3

    .line 2
    if-nez v0, :cond_0

    .line 4
    sget-object p0, Lio/reactivex/internal/operators/observable/t0;->a:Lio/reactivex/b0;

    .line 6
    invoke-static {p0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 9
    move-result-object p0

    .line 10
    return-object p0

    .line 11
    :cond_0
    const-string v0, "zipper is null"

    .line 13
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    const-string v0, "bufferSize"

    .line 18
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 21
    new-instance v1, Lio/reactivex/internal/operators/observable/n4;

    .line 23
    const/4 v3, 0x0

    .line 24
    move-object v4, p0

    .line 25
    move v6, p1

    .line 26
    move v5, p2

    .line 27
    move-object v2, p3

    .line 28
    invoke-direct/range {v1 .. v6}, Lio/reactivex/internal/operators/observable/n4;-><init>([Lio/reactivex/g0;Ljava/lang/Iterable;Lqb/o;IZ)V

    .line 31
    invoke-static {v1}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 34
    move-result-object p0

    .line 35
    return-object p0
.end method

.method public static c0(Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lqb/k;)Lio/reactivex/b0;
    .locals 3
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
            "Lio/reactivex/g0<",
            "+TT1;>;",
            "Lio/reactivex/g0<",
            "+TT2;>;",
            "Lio/reactivex/g0<",
            "+TT3;>;",
            "Lio/reactivex/g0<",
            "+TT4;>;",
            "Lio/reactivex/g0<",
            "+TT5;>;",
            "Lio/reactivex/g0<",
            "+TT6;>;",
            "Lqb/k<",
            "-TT1;-TT2;-TT3;-TT4;-TT5;-TT6;+TR;>;)",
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
    const-string v0, "source1 is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "source2 is null"

    .line 8
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "source3 is null"

    .line 13
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    const-string v0, "source4 is null"

    .line 18
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 21
    const-string v0, "source5 is null"

    .line 23
    invoke-static {p4, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 26
    const-string v0, "source6 is null"

    .line 28
    invoke-static {p5, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 31
    invoke-static {p6}, Lio/reactivex/internal/functions/a;->B(Lqb/k;)Lqb/o;

    .line 34
    move-result-object p6

    .line 35
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 38
    move-result v0

    .line 39
    const/4 v1, 0x6

    .line 40
    new-array v1, v1, [Lio/reactivex/g0;

    .line 42
    const/4 v2, 0x0

    .line 43
    aput-object p0, v1, v2

    .line 45
    const/4 p0, 0x1

    .line 46
    aput-object p1, v1, p0

    .line 48
    const/4 p0, 0x2

    .line 49
    aput-object p2, v1, p0

    .line 51
    const/4 p0, 0x3

    .line 52
    aput-object p3, v1, p0

    .line 54
    const/4 p0, 0x4

    .line 55
    aput-object p4, v1, p0

    .line 57
    const/4 p0, 0x5

    .line 58
    aput-object p5, v1, p0

    .line 60
    invoke-static {v1, p6, v0}, Lio/reactivex/b0;->l0([Lio/reactivex/g0;Lqb/o;I)Lio/reactivex/b0;

    .line 63
    move-result-object p0

    .line 64
    return-object p0
.end method

.method public static c5(Lio/reactivex/g0;Lio/reactivex/g0;)Lio/reactivex/k0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "+TT;>;",
            "Lio/reactivex/g0<",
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

    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 8
    move-result v1

    .line 9
    invoke-static {p0, p1, v0, v1}, Lio/reactivex/b0;->f5(Lio/reactivex/g0;Lio/reactivex/g0;Lqb/d;I)Lio/reactivex/k0;

    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static c8(Ljava/lang/Iterable;Lqb/o;ZI)Lio/reactivex/b0;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lio/reactivex/g0<",
            "+TT;>;>;",
            "Lqb/o<",
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;ZI)",
            "Lio/reactivex/b0<",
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
    const-string v0, "zipper is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "sources is null"

    .line 8
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "bufferSize"

    .line 13
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 16
    new-instance v1, Lio/reactivex/internal/operators/observable/n4;

    .line 18
    const/4 v2, 0x0

    .line 19
    move-object v3, p0

    .line 20
    move-object v4, p1

    .line 21
    move v6, p2

    .line 22
    move v5, p3

    .line 23
    invoke-direct/range {v1 .. v6}, Lio/reactivex/internal/operators/observable/n4;-><init>([Lio/reactivex/g0;Ljava/lang/Iterable;Lqb/o;IZ)V

    .line 26
    invoke-static {v1}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 29
    move-result-object p0

    .line 30
    return-object p0
.end method

.method public static d0(Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lqb/j;)Lio/reactivex/b0;
    .locals 3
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
            "Lio/reactivex/g0<",
            "+TT1;>;",
            "Lio/reactivex/g0<",
            "+TT2;>;",
            "Lio/reactivex/g0<",
            "+TT3;>;",
            "Lio/reactivex/g0<",
            "+TT4;>;",
            "Lio/reactivex/g0<",
            "+TT5;>;",
            "Lqb/j<",
            "-TT1;-TT2;-TT3;-TT4;-TT5;+TR;>;)",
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
    const-string v0, "source1 is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "source2 is null"

    .line 8
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "source3 is null"

    .line 13
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    const-string v0, "source4 is null"

    .line 18
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 21
    const-string v0, "source5 is null"

    .line 23
    invoke-static {p4, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 26
    invoke-static {p5}, Lio/reactivex/internal/functions/a;->A(Lqb/j;)Lqb/o;

    .line 29
    move-result-object p5

    .line 30
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 33
    move-result v0

    .line 34
    const/4 v1, 0x5

    .line 35
    new-array v1, v1, [Lio/reactivex/g0;

    .line 37
    const/4 v2, 0x0

    .line 38
    aput-object p0, v1, v2

    .line 40
    const/4 p0, 0x1

    .line 41
    aput-object p1, v1, p0

    .line 43
    const/4 p0, 0x2

    .line 44
    aput-object p2, v1, p0

    .line 46
    const/4 p0, 0x3

    .line 47
    aput-object p3, v1, p0

    .line 49
    const/4 p0, 0x4

    .line 50
    aput-object p4, v1, p0

    .line 52
    invoke-static {v1, p5, v0}, Lio/reactivex/b0;->l0([Lio/reactivex/g0;Lqb/o;I)Lio/reactivex/b0;

    .line 55
    move-result-object p0

    .line 56
    return-object p0
.end method

.method public static d2()Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">()",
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
    sget-object v0, Lio/reactivex/internal/operators/observable/t0;->a:Lio/reactivex/b0;

    .line 3
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public static d3(JJLjava/util/concurrent/TimeUnit;)Lio/reactivex/b0;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lio/reactivex/b0<",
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

    .line 4
    move-result-object v5

    .line 5
    move-wide v0, p0

    .line 6
    move-wide v2, p2

    .line 7
    move-object v4, p4

    .line 8
    invoke-static/range {v0 .. v5}, Lio/reactivex/b0;->e3(JJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/b0;

    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public static d5(Lio/reactivex/g0;Lio/reactivex/g0;I)Lio/reactivex/k0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "+TT;>;",
            "Lio/reactivex/g0<",
            "+TT;>;I)",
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

    .line 4
    move-result-object v0

    .line 5
    invoke-static {p0, p1, v0, p2}, Lio/reactivex/b0;->f5(Lio/reactivex/g0;Lio/reactivex/g0;Lqb/d;I)Lio/reactivex/k0;

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static e(Ljava/lang/Iterable;)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lio/reactivex/g0<",
            "+TT;>;>;)",
            "Lio/reactivex/b0<",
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
    new-instance v0, Lio/reactivex/internal/operators/observable/h;

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, v1, p0}, Lio/reactivex/internal/operators/observable/h;-><init>([Lio/reactivex/g0;Ljava/lang/Iterable;)V

    .line 12
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static e0(Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lqb/i;)Lio/reactivex/b0;
    .locals 3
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
            "Lio/reactivex/g0<",
            "+TT1;>;",
            "Lio/reactivex/g0<",
            "+TT2;>;",
            "Lio/reactivex/g0<",
            "+TT3;>;",
            "Lio/reactivex/g0<",
            "+TT4;>;",
            "Lqb/i<",
            "-TT1;-TT2;-TT3;-TT4;+TR;>;)",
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
    const-string v0, "source1 is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "source2 is null"

    .line 8
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "source3 is null"

    .line 13
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    const-string v0, "source4 is null"

    .line 18
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 21
    invoke-static {p4}, Lio/reactivex/internal/functions/a;->z(Lqb/i;)Lqb/o;

    .line 24
    move-result-object p4

    .line 25
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 28
    move-result v0

    .line 29
    const/4 v1, 0x4

    .line 30
    new-array v1, v1, [Lio/reactivex/g0;

    .line 32
    const/4 v2, 0x0

    .line 33
    aput-object p0, v1, v2

    .line 35
    const/4 p0, 0x1

    .line 36
    aput-object p1, v1, p0

    .line 38
    const/4 p0, 0x2

    .line 39
    aput-object p2, v1, p0

    .line 41
    const/4 p0, 0x3

    .line 42
    aput-object p3, v1, p0

    .line 44
    invoke-static {v1, p4, v0}, Lio/reactivex/b0;->l0([Lio/reactivex/g0;Lqb/o;I)Lio/reactivex/b0;

    .line 47
    move-result-object p0

    .line 48
    return-object p0
.end method

.method public static e2(Ljava/lang/Throwable;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Throwable;",
            ")",
            "Lio/reactivex/b0<",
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

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    invoke-static {p0}, Lio/reactivex/internal/functions/a;->m(Ljava/lang/Object;)Ljava/util/concurrent/Callable;

    .line 9
    move-result-object p0

    .line 10
    invoke-static {p0}, Lio/reactivex/b0;->f2(Ljava/util/concurrent/Callable;)Lio/reactivex/b0;

    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static e3(JJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/b0;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            ")",
            "Lio/reactivex/b0<",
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
    .line 1
    const-string v0, "unit is null"

    .line 3
    invoke-static {p4, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "scheduler is null"

    .line 8
    invoke-static {p5, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    new-instance v1, Lio/reactivex/internal/operators/observable/p1;

    .line 13
    const-wide/16 v2, 0x0

    .line 15
    invoke-static {v2, v3, p0, p1}, Ljava/lang/Math;->max(JJ)J

    .line 18
    move-result-wide p0

    .line 19
    invoke-static {v2, v3, p2, p3}, Ljava/lang/Math;->max(JJ)J

    .line 22
    move-result-wide v4

    .line 23
    move-wide v2, p0

    .line 24
    move-object v6, p4

    .line 25
    move-object v7, p5

    .line 26
    invoke-direct/range {v1 .. v7}, Lio/reactivex/internal/operators/observable/p1;-><init>(JJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)V

    .line 29
    invoke-static {v1}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 32
    move-result-object p0

    .line 33
    return-object p0
.end method

.method public static e5(Lio/reactivex/g0;Lio/reactivex/g0;Lqb/d;)Lio/reactivex/k0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "+TT;>;",
            "Lio/reactivex/g0<",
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

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 4
    move-result v0

    .line 5
    invoke-static {p0, p1, p2, v0}, Lio/reactivex/b0;->f5(Lio/reactivex/g0;Lio/reactivex/g0;Lqb/d;I)Lio/reactivex/k0;

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static varargs f([Lio/reactivex/g0;)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([",
            "Lio/reactivex/g0<",
            "+TT;>;)",
            "Lio/reactivex/b0<",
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
    array-length v0, p0

    .line 7
    if-nez v0, :cond_0

    .line 9
    sget-object p0, Lio/reactivex/internal/operators/observable/t0;->a:Lio/reactivex/b0;

    .line 11
    invoke-static {p0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_0
    const/4 v1, 0x1

    .line 17
    if-ne v0, v1, :cond_1

    .line 19
    const/4 v0, 0x0

    .line 20
    aget-object p0, p0, v0

    .line 22
    invoke-static {p0}, Lio/reactivex/b0;->O7(Lio/reactivex/g0;)Lio/reactivex/b0;

    .line 25
    move-result-object p0

    .line 26
    return-object p0

    .line 27
    :cond_1
    new-instance v0, Lio/reactivex/internal/operators/observable/h;

    .line 29
    const/4 v1, 0x0

    .line 30
    invoke-direct {v0, p0, v1}, Lio/reactivex/internal/operators/observable/h;-><init>([Lio/reactivex/g0;Ljava/lang/Iterable;)V

    .line 33
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 36
    move-result-object p0

    .line 37
    return-object p0
.end method

.method public static f0(Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lqb/h;)Lio/reactivex/b0;
    .locals 3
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
            "Lio/reactivex/g0<",
            "+TT1;>;",
            "Lio/reactivex/g0<",
            "+TT2;>;",
            "Lio/reactivex/g0<",
            "+TT3;>;",
            "Lqb/h<",
            "-TT1;-TT2;-TT3;+TR;>;)",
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
    const-string v0, "source1 is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "source2 is null"

    .line 8
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "source3 is null"

    .line 13
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    invoke-static {p3}, Lio/reactivex/internal/functions/a;->y(Lqb/h;)Lqb/o;

    .line 19
    move-result-object p3

    .line 20
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 23
    move-result v0

    .line 24
    const/4 v1, 0x3

    .line 25
    new-array v1, v1, [Lio/reactivex/g0;

    .line 27
    const/4 v2, 0x0

    .line 28
    aput-object p0, v1, v2

    .line 30
    const/4 p0, 0x1

    .line 31
    aput-object p1, v1, p0

    .line 33
    const/4 p0, 0x2

    .line 34
    aput-object p2, v1, p0

    .line 36
    invoke-static {v1, p3, v0}, Lio/reactivex/b0;->l0([Lio/reactivex/g0;Lqb/o;I)Lio/reactivex/b0;

    .line 39
    move-result-object p0

    .line 40
    return-object p0
.end method

.method public static f2(Ljava/util/concurrent/Callable;)Lio/reactivex/b0;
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
            "Lio/reactivex/b0<",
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
    const-string v0, "errorSupplier is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/u0;

    .line 8
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/observable/u0;-><init>(Ljava/util/concurrent/Callable;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static f3(JLjava/util/concurrent/TimeUnit;)Lio/reactivex/b0;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lio/reactivex/b0<",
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

    .line 4
    move-result-object v5

    .line 5
    move-wide v2, p0

    .line 6
    move-wide v0, p0

    .line 7
    move-object v4, p2

    .line 8
    invoke-static/range {v0 .. v5}, Lio/reactivex/b0;->e3(JJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/b0;

    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public static f5(Lio/reactivex/g0;Lio/reactivex/g0;Lqb/d;I)Lio/reactivex/k0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "+TT;>;",
            "Lio/reactivex/g0<",
            "+TT;>;",
            "Lqb/d<",
            "-TT;-TT;>;I)",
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
    const-string v0, "source1 is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "source2 is null"

    .line 8
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "isEqual is null"

    .line 13
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    const-string v0, "bufferSize"

    .line 18
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 21
    new-instance v0, Lio/reactivex/internal/operators/observable/d3;

    .line 23
    invoke-direct {v0, p0, p1, p2, p3}, Lio/reactivex/internal/operators/observable/d3;-><init>(Lio/reactivex/g0;Lio/reactivex/g0;Lqb/d;I)V

    .line 26
    invoke-static {v0}, Lio/reactivex/plugins/a;->S(Lio/reactivex/k0;)Lio/reactivex/k0;

    .line 29
    move-result-object p0

    .line 30
    return-object p0
.end method

.method public static g0(Lio/reactivex/g0;Lio/reactivex/g0;Lqb/c;)Lio/reactivex/b0;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "+TT1;>;",
            "Lio/reactivex/g0<",
            "+TT2;>;",
            "Lqb/c<",
            "-TT1;-TT2;+TR;>;)",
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
    const-string v0, "source1 is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "source2 is null"

    .line 8
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    invoke-static {p2}, Lio/reactivex/internal/functions/a;->x(Lqb/c;)Lqb/o;

    .line 14
    move-result-object p2

    .line 15
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 18
    move-result v0

    .line 19
    const/4 v1, 0x2

    .line 20
    new-array v1, v1, [Lio/reactivex/g0;

    .line 22
    const/4 v2, 0x0

    .line 23
    aput-object p0, v1, v2

    .line 25
    const/4 p0, 0x1

    .line 26
    aput-object p1, v1, p0

    .line 28
    invoke-static {v1, p2, v0}, Lio/reactivex/b0;->l0([Lio/reactivex/g0;Lqb/o;I)Lio/reactivex/b0;

    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method

.method public static g3(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/b0;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            ")",
            "Lio/reactivex/b0<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 1
    move-wide v2, p0

    .line 2
    move-wide v0, p0

    .line 3
    move-object v4, p2

    .line 4
    move-object v5, p3

    .line 5
    invoke-static/range {v0 .. v5}, Lio/reactivex/b0;->e3(JJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/b0;

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static h0(Ljava/lang/Iterable;Lqb/o;)Lio/reactivex/b0;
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
            "Lio/reactivex/g0<",
            "+TT;>;>;",
            "Lqb/o<",
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;)",
            "Lio/reactivex/b0<",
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
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 4
    move-result v0

    .line 5
    invoke-static {p0, p1, v0}, Lio/reactivex/b0;->i0(Ljava/lang/Iterable;Lqb/o;I)Lio/reactivex/b0;

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static h3(JJJJLjava/util/concurrent/TimeUnit;)Lio/reactivex/b0;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJJJ",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lio/reactivex/b0<",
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

    .line 4
    move-result-object v9

    .line 5
    move-wide v0, p0

    .line 6
    move-wide v2, p2

    .line 7
    move-wide v4, p4

    .line 8
    move-wide/from16 v6, p6

    .line 10
    move-object/from16 v8, p8

    .line 12
    invoke-static/range {v0 .. v9}, Lio/reactivex/b0;->i3(JJJJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/b0;

    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static i0(Ljava/lang/Iterable;Lqb/o;I)Lio/reactivex/b0;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lio/reactivex/g0<",
            "+TT;>;>;",
            "Lqb/o<",
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;I)",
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
    const-string v0, "sources is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "combiner is null"

    .line 8
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "bufferSize"

    .line 13
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 16
    shl-int/lit8 v5, p2, 0x1

    .line 18
    new-instance v1, Lio/reactivex/internal/operators/observable/u;

    .line 20
    const/4 v2, 0x0

    .line 21
    const/4 v6, 0x0

    .line 22
    move-object v3, p0

    .line 23
    move-object v4, p1

    .line 24
    invoke-direct/range {v1 .. v6}, Lio/reactivex/internal/operators/observable/u;-><init>([Lio/reactivex/g0;Ljava/lang/Iterable;Lqb/o;IZ)V

    .line 27
    invoke-static {v1}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 30
    move-result-object p0

    .line 31
    return-object p0
.end method

.method public static i3(JJJJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/b0;
    .locals 15
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJJJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            ")",
            "Lio/reactivex/b0<",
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
    .line 1
    move-wide/from16 v0, p2

    .line 3
    const-wide/16 v2, 0x0

    .line 5
    cmp-long v4, v0, v2

    .line 7
    if-ltz v4, :cond_3

    .line 9
    if-nez v4, :cond_0

    .line 11
    sget-object v0, Lio/reactivex/internal/operators/observable/t0;->a:Lio/reactivex/b0;

    .line 13
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 16
    move-result-object v1

    .line 17
    const/4 v6, 0x0

    .line 18
    move-wide/from16 v2, p4

    .line 20
    move-object/from16 v4, p8

    .line 22
    move-object/from16 v5, p9

    .line 24
    invoke-virtual/range {v1 .. v6}, Lio/reactivex/b0;->y1(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;Z)Lio/reactivex/b0;

    .line 27
    move-result-object v0

    .line 28
    return-object v0

    .line 29
    :cond_0
    const-wide/16 v4, 0x1

    .line 31
    sub-long/2addr v0, v4

    .line 32
    add-long v7, v0, p0

    .line 34
    cmp-long v0, p0, v2

    .line 36
    if-lez v0, :cond_2

    .line 38
    cmp-long v0, v7, v2

    .line 40
    if-ltz v0, :cond_1

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 45
    const-string v1, "Overflow! start + count is bigger than Long.MAX_VALUE"

    .line 47
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 50
    throw v0

    .line 51
    :cond_2
    :goto_0
    const-string v0, "unit is null"

    .line 53
    move-object/from16 v13, p8

    .line 55
    invoke-static {v13, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 58
    const-string v0, "scheduler is null"

    .line 60
    move-object/from16 v14, p9

    .line 62
    invoke-static {v14, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 65
    new-instance v4, Lio/reactivex/internal/operators/observable/q1;

    .line 67
    move-wide/from16 v0, p4

    .line 69
    invoke-static {v2, v3, v0, v1}, Ljava/lang/Math;->max(JJ)J

    .line 72
    move-result-wide v9

    .line 73
    move-wide/from16 v0, p6

    .line 75
    invoke-static {v2, v3, v0, v1}, Ljava/lang/Math;->max(JJ)J

    .line 78
    move-result-wide v11

    .line 79
    move-wide v5, p0

    .line 80
    invoke-direct/range {v4 .. v14}, Lio/reactivex/internal/operators/observable/q1;-><init>(JJJJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)V

    .line 83
    invoke-static {v4}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 86
    move-result-object v0

    .line 87
    return-object v0

    .line 88
    :cond_3
    new-instance v2, Ljava/lang/IllegalArgumentException;

    .line 90
    const-string v3, "count >= 0 required but it was "

    .line 92
    invoke-static {v3, v0, v1}, Landroidx/camera/camera2/internal/u;->a(Ljava/lang/String;J)Ljava/lang/String;

    .line 95
    move-result-object v0

    .line 96
    invoke-direct {v2, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 99
    throw v2
.end method

.method public static varargs j0(Lqb/o;I[Lio/reactivex/g0;)Lio/reactivex/b0;
    .locals 0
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
            "+TR;>;I[",
            "Lio/reactivex/g0<",
            "+TT;>;)",
            "Lio/reactivex/b0<",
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
    invoke-static {p2, p0, p1}, Lio/reactivex/b0;->l0([Lio/reactivex/g0;Lqb/o;I)Lio/reactivex/b0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static k0([Lio/reactivex/g0;Lqb/o;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">([",
            "Lio/reactivex/g0<",
            "+TT;>;",
            "Lqb/o<",
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;)",
            "Lio/reactivex/b0<",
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
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 4
    move-result v0

    .line 5
    invoke-static {p0, p1, v0}, Lio/reactivex/b0;->l0([Lio/reactivex/g0;Lqb/o;I)Lio/reactivex/b0;

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static l0([Lio/reactivex/g0;Lqb/o;I)Lio/reactivex/b0;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">([",
            "Lio/reactivex/g0<",
            "+TT;>;",
            "Lqb/o<",
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;I)",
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
    const-string v0, "sources is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    array-length v0, p0

    .line 7
    if-nez v0, :cond_0

    .line 9
    sget-object p0, Lio/reactivex/internal/operators/observable/t0;->a:Lio/reactivex/b0;

    .line 11
    invoke-static {p0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_0
    const-string v0, "combiner is null"

    .line 18
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 21
    const-string v0, "bufferSize"

    .line 23
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 26
    shl-int/lit8 v5, p2, 0x1

    .line 28
    new-instance v1, Lio/reactivex/internal/operators/observable/u;

    .line 30
    const/4 v3, 0x0

    .line 31
    const/4 v6, 0x0

    .line 32
    move-object v2, p0

    .line 33
    move-object v4, p1

    .line 34
    invoke-direct/range {v1 .. v6}, Lio/reactivex/internal/operators/observable/u;-><init>([Lio/reactivex/g0;Ljava/lang/Iterable;Lqb/o;IZ)V

    .line 37
    invoke-static {v1}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 40
    move-result-object p0

    .line 41
    return-object p0
.end method

.method public static l3(Ljava/lang/Object;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;)",
            "Lio/reactivex/b0<",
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
    new-instance v0, Lio/reactivex/internal/operators/observable/s1;

    .line 8
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/observable/s1;-><init>(Ljava/lang/Object;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static l7(Lio/reactivex/g0;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "TT;>;)",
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
    const-string v0, "onSubscribe is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    instance-of v0, p0, Lio/reactivex/b0;

    .line 8
    if-nez v0, :cond_0

    .line 10
    new-instance v0, Lio/reactivex/internal/operators/observable/h1;

    .line 12
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/observable/h1;-><init>(Lio/reactivex/g0;)V

    .line 15
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 18
    move-result-object p0

    .line 19
    return-object p0

    .line 20
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 22
    const-string v0, "unsafeCreate(Observable) should be upgraded"

    .line 24
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 27
    throw p0
.end method

.method public static m0(Ljava/lang/Iterable;Lqb/o;)Lio/reactivex/b0;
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
            "Lio/reactivex/g0<",
            "+TT;>;>;",
            "Lqb/o<",
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;)",
            "Lio/reactivex/b0<",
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
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 4
    move-result v0

    .line 5
    invoke-static {p0, p1, v0}, Lio/reactivex/b0;->n0(Ljava/lang/Iterable;Lqb/o;I)Lio/reactivex/b0;

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static m3(Ljava/lang/Object;Ljava/lang/Object;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;TT;)",
            "Lio/reactivex/b0<",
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
    const-string v0, "item1 is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "item2 is null"

    .line 8
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    filled-new-array {p0, p1}, [Ljava/lang/Object;

    .line 14
    move-result-object p0

    .line 15
    invoke-static {p0}, Lio/reactivex/b0;->I2([Ljava/lang/Object;)Lio/reactivex/b0;

    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method public static m4(II)Lio/reactivex/b0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Lio/reactivex/b0<",
            "Ljava/lang/Integer;",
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
    if-ltz p1, :cond_3

    .line 3
    if-nez p1, :cond_0

    .line 5
    sget-object p0, Lio/reactivex/internal/operators/observable/t0;->a:Lio/reactivex/b0;

    .line 7
    invoke-static {p0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 v0, 0x1

    .line 13
    if-ne p1, v0, :cond_1

    .line 15
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 18
    move-result-object p0

    .line 19
    invoke-static {p0}, Lio/reactivex/b0;->l3(Ljava/lang/Object;)Lio/reactivex/b0;

    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :cond_1
    int-to-long v0, p0

    .line 25
    add-int/lit8 v2, p1, -0x1

    .line 27
    int-to-long v2, v2

    .line 28
    add-long/2addr v0, v2

    .line 29
    const-wide/32 v2, 0x7fffffff

    .line 32
    cmp-long v0, v0, v2

    .line 34
    if-gtz v0, :cond_2

    .line 36
    new-instance v0, Lio/reactivex/internal/operators/observable/k2;

    .line 38
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/observable/k2;-><init>(II)V

    .line 41
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 44
    move-result-object p0

    .line 45
    return-object p0

    .line 46
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 48
    const-string p1, "Integer overflow"

    .line 50
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 53
    throw p0

    .line 54
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 56
    const-string v0, "count >= 0 required but it was "

    .line 58
    invoke-static {v0, p1}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 61
    move-result-object p1

    .line 62
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 65
    throw p0
.end method

.method public static n0(Ljava/lang/Iterable;Lqb/o;I)Lio/reactivex/b0;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lio/reactivex/g0<",
            "+TT;>;>;",
            "Lqb/o<",
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;I)",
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
    const-string v0, "sources is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "combiner is null"

    .line 8
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "bufferSize"

    .line 13
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 16
    shl-int/lit8 v5, p2, 0x1

    .line 18
    new-instance v1, Lio/reactivex/internal/operators/observable/u;

    .line 20
    const/4 v2, 0x0

    .line 21
    const/4 v6, 0x1

    .line 22
    move-object v3, p0

    .line 23
    move-object v4, p1

    .line 24
    invoke-direct/range {v1 .. v6}, Lio/reactivex/internal/operators/observable/u;-><init>([Lio/reactivex/g0;Ljava/lang/Iterable;Lqb/o;IZ)V

    .line 27
    invoke-static {v1}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 30
    move-result-object p0

    .line 31
    return-object p0
.end method

.method public static n3(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;TT;TT;)",
            "Lio/reactivex/b0<",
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
    const-string v0, "item1 is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "item2 is null"

    .line 8
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "item3 is null"

    .line 13
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    filled-new-array {p0, p1, p2}, [Ljava/lang/Object;

    .line 19
    move-result-object p0

    .line 20
    invoke-static {p0}, Lio/reactivex/b0;->I2([Ljava/lang/Object;)Lio/reactivex/b0;

    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public static n4(JJ)Lio/reactivex/b0;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ)",
            "Lio/reactivex/b0<",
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
    const-wide/16 v0, 0x0

    .line 3
    cmp-long v2, p2, v0

    .line 5
    if-ltz v2, :cond_4

    .line 7
    if-nez v2, :cond_0

    .line 9
    sget-object p0, Lio/reactivex/internal/operators/observable/t0;->a:Lio/reactivex/b0;

    .line 11
    invoke-static {p0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_0
    const-wide/16 v2, 0x1

    .line 18
    cmp-long v4, p2, v2

    .line 20
    if-nez v4, :cond_1

    .line 22
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 25
    move-result-object p0

    .line 26
    invoke-static {p0}, Lio/reactivex/b0;->l3(Ljava/lang/Object;)Lio/reactivex/b0;

    .line 29
    move-result-object p0

    .line 30
    return-object p0

    .line 31
    :cond_1
    sub-long v2, p2, v2

    .line 33
    add-long/2addr v2, p0

    .line 34
    cmp-long v4, p0, v0

    .line 36
    if-lez v4, :cond_3

    .line 38
    cmp-long v0, v2, v0

    .line 40
    if-ltz v0, :cond_2

    .line 42
    goto :goto_0

    .line 43
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 45
    const-string p1, "Overflow! start + count is bigger than Long.MAX_VALUE"

    .line 47
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 50
    throw p0

    .line 51
    :cond_3
    :goto_0
    new-instance v0, Lio/reactivex/internal/operators/observable/l2;

    .line 53
    invoke-direct {v0, p0, p1, p2, p3}, Lio/reactivex/internal/operators/observable/l2;-><init>(JJ)V

    .line 56
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 59
    move-result-object p0

    .line 60
    return-object p0

    .line 61
    :cond_4
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 63
    const-string p1, "count >= 0 required but it was "

    .line 65
    invoke-static {p1, p2, p3}, Landroidx/camera/camera2/internal/u;->a(Ljava/lang/String;J)Ljava/lang/String;

    .line 68
    move-result-object p1

    .line 69
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 72
    throw p0
.end method

.method public static n7(Ljava/util/concurrent/Callable;Lqb/o;Lqb/g;)Lio/reactivex/b0;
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
            "Lio/reactivex/g0<",
            "+TT;>;>;",
            "Lqb/g<",
            "-TD;>;)",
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
    const/4 v0, 0x1

    .line 2
    invoke-static {p0, p1, p2, v0}, Lio/reactivex/b0;->o7(Ljava/util/concurrent/Callable;Lqb/o;Lqb/g;Z)Lio/reactivex/b0;

    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public static varargs o0(Lqb/o;I[Lio/reactivex/g0;)Lio/reactivex/b0;
    .locals 0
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
            "+TR;>;I[",
            "Lio/reactivex/g0<",
            "+TT;>;)",
            "Lio/reactivex/b0<",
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
    invoke-static {p2, p0, p1}, Lio/reactivex/b0;->q0([Lio/reactivex/g0;Lqb/o;I)Lio/reactivex/b0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static o3(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;TT;TT;TT;)",
            "Lio/reactivex/b0<",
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
    const-string v0, "item1 is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "item2 is null"

    .line 8
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "item3 is null"

    .line 13
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    const-string v0, "item4 is null"

    .line 18
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 21
    filled-new-array {p0, p1, p2, p3}, [Ljava/lang/Object;

    .line 24
    move-result-object p0

    .line 25
    invoke-static {p0}, Lio/reactivex/b0;->I2([Ljava/lang/Object;)Lio/reactivex/b0;

    .line 28
    move-result-object p0

    .line 29
    return-object p0
.end method

.method public static o7(Ljava/util/concurrent/Callable;Lqb/o;Lqb/g;Z)Lio/reactivex/b0;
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
            "Lio/reactivex/g0<",
            "+TT;>;>;",
            "Lqb/g<",
            "-TD;>;Z)",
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
    const-string v0, "resourceSupplier is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "sourceSupplier is null"

    .line 8
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "disposer is null"

    .line 13
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    new-instance v0, Lio/reactivex/internal/operators/observable/f4;

    .line 18
    invoke-direct {v0, p0, p1, p2, p3}, Lio/reactivex/internal/operators/observable/f4;-><init>(Ljava/util/concurrent/Callable;Lqb/o;Lqb/g;Z)V

    .line 21
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method public static p0([Lio/reactivex/g0;Lqb/o;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">([",
            "Lio/reactivex/g0<",
            "+TT;>;",
            "Lqb/o<",
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;)",
            "Lio/reactivex/b0<",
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
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 4
    move-result v0

    .line 5
    invoke-static {p0, p1, v0}, Lio/reactivex/b0;->q0([Lio/reactivex/g0;Lqb/o;I)Lio/reactivex/b0;

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static p3(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;TT;TT;TT;TT;)",
            "Lio/reactivex/b0<",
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
    const-string v0, "item1 is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "item2 is null"

    .line 8
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "item3 is null"

    .line 13
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    const-string v0, "item4 is null"

    .line 18
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 21
    const-string v0, "item5 is null"

    .line 23
    invoke-static {p4, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 26
    filled-new-array {p0, p1, p2, p3, p4}, [Ljava/lang/Object;

    .line 29
    move-result-object p0

    .line 30
    invoke-static {p0}, Lio/reactivex/b0;->I2([Ljava/lang/Object;)Lio/reactivex/b0;

    .line 33
    move-result-object p0

    .line 34
    return-object p0
.end method

.method public static q0([Lio/reactivex/g0;Lqb/o;I)Lio/reactivex/b0;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">([",
            "Lio/reactivex/g0<",
            "+TT;>;",
            "Lqb/o<",
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;I)",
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
    const-string v0, "bufferSize"

    .line 3
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 6
    const-string v0, "combiner is null"

    .line 8
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    array-length v0, p0

    .line 12
    if-nez v0, :cond_0

    .line 14
    sget-object p0, Lio/reactivex/internal/operators/observable/t0;->a:Lio/reactivex/b0;

    .line 16
    invoke-static {p0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :cond_0
    shl-int/lit8 v4, p2, 0x1

    .line 23
    new-instance v0, Lio/reactivex/internal/operators/observable/u;

    .line 25
    const/4 v2, 0x0

    .line 26
    const/4 v5, 0x1

    .line 27
    move-object v1, p0

    .line 28
    move-object v3, p1

    .line 29
    invoke-direct/range {v0 .. v5}, Lio/reactivex/internal/operators/observable/u;-><init>([Lio/reactivex/g0;Ljava/lang/Iterable;Lqb/o;IZ)V

    .line 32
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 35
    move-result-object p0

    .line 36
    return-object p0
.end method

.method public static q1(Lio/reactivex/e0;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/e0<",
            "TT;>;)",
            "Lio/reactivex/b0<",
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
    const-string v0, "source is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/c0;

    .line 8
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/observable/c0;-><init>(Lio/reactivex/e0;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static q3(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;TT;TT;TT;TT;TT;)",
            "Lio/reactivex/b0<",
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
    const-string v0, "item1 is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "item2 is null"

    .line 8
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "item3 is null"

    .line 13
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    const-string v0, "item4 is null"

    .line 18
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 21
    const-string v0, "item5 is null"

    .line 23
    invoke-static {p4, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 26
    const-string v0, "item6 is null"

    .line 28
    invoke-static {p5, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 31
    filled-new-array/range {p0 .. p5}, [Ljava/lang/Object;

    .line 34
    move-result-object p0

    .line 35
    invoke-static {p0}, Lio/reactivex/b0;->I2([Ljava/lang/Object;)Lio/reactivex/b0;

    .line 38
    move-result-object p0

    .line 39
    return-object p0
.end method

.method public static r3(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;TT;TT;TT;TT;TT;TT;)",
            "Lio/reactivex/b0<",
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
    const-string v0, "item1 is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "item2 is null"

    .line 8
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "item3 is null"

    .line 13
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    const-string v0, "item4 is null"

    .line 18
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 21
    const-string v0, "item5 is null"

    .line 23
    invoke-static {p4, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 26
    const-string v0, "item6 is null"

    .line 28
    invoke-static {p5, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 31
    const-string v0, "item7 is null"

    .line 33
    invoke-static {p6, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 36
    filled-new-array/range {p0 .. p6}, [Ljava/lang/Object;

    .line 39
    move-result-object p0

    .line 40
    invoke-static {p0}, Lio/reactivex/b0;->I2([Ljava/lang/Object;)Lio/reactivex/b0;

    .line 43
    move-result-object p0

    .line 44
    return-object p0
.end method

.method public static s0(Lio/reactivex/g0;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "+",
            "Lio/reactivex/g0<",
            "+TT;>;>;)",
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
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 4
    move-result v0

    .line 5
    invoke-static {p0, v0}, Lio/reactivex/b0;->t0(Lio/reactivex/g0;I)Lio/reactivex/b0;

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static s3(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;TT;TT;TT;TT;TT;TT;TT;)",
            "Lio/reactivex/b0<",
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
    const-string v0, "item1 is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "item2 is null"

    .line 8
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "item3 is null"

    .line 13
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    const-string v0, "item4 is null"

    .line 18
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 21
    const-string v0, "item5 is null"

    .line 23
    invoke-static {p4, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 26
    const-string v0, "item6 is null"

    .line 28
    invoke-static {p5, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 31
    const-string v0, "item7 is null"

    .line 33
    invoke-static {p6, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 36
    const-string v0, "item8 is null"

    .line 38
    invoke-static {p7, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 41
    filled-new-array/range {p0 .. p7}, [Ljava/lang/Object;

    .line 44
    move-result-object p0

    .line 45
    invoke-static {p0}, Lio/reactivex/b0;->I2([Ljava/lang/Object;)Lio/reactivex/b0;

    .line 48
    move-result-object p0

    .line 49
    return-object p0
.end method

.method public static t0(Lio/reactivex/g0;I)Lio/reactivex/b0;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "+",
            "Lio/reactivex/g0<",
            "+TT;>;>;I)",
            "Lio/reactivex/b0<",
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
    const-string v0, "prefetch"

    .line 8
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 11
    new-instance v0, Lio/reactivex/internal/operators/observable/v;

    .line 13
    invoke-static {}, Lio/reactivex/internal/functions/a;->k()Lqb/o;

    .line 16
    move-result-object v1

    .line 17
    sget-object v2, Lio/reactivex/internal/util/j;->IMMEDIATE:Lio/reactivex/internal/util/j;

    .line 19
    invoke-direct {v0, p0, v1, p1, v2}, Lio/reactivex/internal/operators/observable/v;-><init>(Lio/reactivex/g0;Lqb/o;ILio/reactivex/internal/util/j;)V

    .line 22
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public static t3(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;TT;TT;TT;TT;TT;TT;TT;TT;)",
            "Lio/reactivex/b0<",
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
    const-string v0, "item1 is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "item2 is null"

    .line 8
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "item3 is null"

    .line 13
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    const-string v0, "item4 is null"

    .line 18
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 21
    const-string v0, "item5 is null"

    .line 23
    invoke-static {p4, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 26
    const-string v0, "item6 is null"

    .line 28
    invoke-static {p5, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 31
    const-string v0, "item7 is null"

    .line 33
    invoke-static {p6, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 36
    const-string v0, "item8 is null"

    .line 38
    invoke-static {p7, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 41
    const-string v0, "item9 is null"

    .line 43
    invoke-static {p8, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 46
    filled-new-array/range {p0 .. p8}, [Ljava/lang/Object;

    .line 49
    move-result-object p0

    .line 50
    invoke-static {p0}, Lio/reactivex/b0;->I2([Ljava/lang/Object;)Lio/reactivex/b0;

    .line 53
    move-result-object p0

    .line 54
    return-object p0
.end method

.method public static u0(Lio/reactivex/g0;Lio/reactivex/g0;)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "+TT;>;",
            "Lio/reactivex/g0<",
            "+TT;>;)",
            "Lio/reactivex/b0<",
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
    const-string v0, "source1 is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "source2 is null"

    .line 8
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const/4 v0, 0x2

    .line 12
    new-array v0, v0, [Lio/reactivex/g0;

    .line 14
    const/4 v1, 0x0

    .line 15
    aput-object p0, v0, v1

    .line 17
    const/4 p0, 0x1

    .line 18
    aput-object p1, v0, p0

    .line 20
    invoke-static {v0}, Lio/reactivex/b0;->y0([Lio/reactivex/g0;)Lio/reactivex/b0;

    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public static u3(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;TT;TT;TT;TT;TT;TT;TT;TT;TT;)",
            "Lio/reactivex/b0<",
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
    const-string v0, "item1 is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "item2 is null"

    .line 8
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "item3 is null"

    .line 13
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    const-string v0, "item4 is null"

    .line 18
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 21
    const-string v0, "item5 is null"

    .line 23
    invoke-static {p4, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 26
    const-string v0, "item6 is null"

    .line 28
    invoke-static {p5, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 31
    const-string v0, "item7 is null"

    .line 33
    invoke-static {p6, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 36
    const-string v0, "item8 is null"

    .line 38
    invoke-static {p7, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 41
    const-string v0, "item9 is null"

    .line 43
    invoke-static {p8, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 46
    const-string v0, "item10 is null"

    .line 48
    invoke-static {p9, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 51
    filled-new-array/range {p0 .. p9}, [Ljava/lang/Object;

    .line 54
    move-result-object p0

    .line 55
    invoke-static {p0}, Lio/reactivex/b0;->I2([Ljava/lang/Object;)Lio/reactivex/b0;

    .line 58
    move-result-object p0

    .line 59
    return-object p0
.end method

.method public static v0(Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "+TT;>;",
            "Lio/reactivex/g0<",
            "+TT;>;",
            "Lio/reactivex/g0<",
            "+TT;>;)",
            "Lio/reactivex/b0<",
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
    const-string v0, "source1 is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "source2 is null"

    .line 8
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "source3 is null"

    .line 13
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    const/4 v0, 0x3

    .line 17
    new-array v0, v0, [Lio/reactivex/g0;

    .line 19
    const/4 v1, 0x0

    .line 20
    aput-object p0, v0, v1

    .line 22
    const/4 p0, 0x1

    .line 23
    aput-object p1, v0, p0

    .line 25
    const/4 p0, 0x2

    .line 26
    aput-object p2, v0, p0

    .line 28
    invoke-static {v0}, Lio/reactivex/b0;->y0([Lio/reactivex/g0;)Lio/reactivex/b0;

    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method

.method public static v1(Ljava/util/concurrent/Callable;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Lio/reactivex/g0<",
            "+TT;>;>;)",
            "Lio/reactivex/b0<",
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
    const-string v0, "supplier is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/f0;

    .line 8
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/observable/f0;-><init>(Ljava/util/concurrent/Callable;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static w0(Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "+TT;>;",
            "Lio/reactivex/g0<",
            "+TT;>;",
            "Lio/reactivex/g0<",
            "+TT;>;",
            "Lio/reactivex/g0<",
            "+TT;>;)",
            "Lio/reactivex/b0<",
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
    const-string v0, "source1 is null"

    .line 3
    invoke-static {p0, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "source2 is null"

    .line 8
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "source3 is null"

    .line 13
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    const-string v0, "source4 is null"

    .line 18
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 21
    const/4 v0, 0x4

    .line 22
    new-array v0, v0, [Lio/reactivex/g0;

    .line 24
    const/4 v1, 0x0

    .line 25
    aput-object p0, v0, v1

    .line 27
    const/4 p0, 0x1

    .line 28
    aput-object p1, v0, p0

    .line 30
    const/4 p0, 0x2

    .line 31
    aput-object p2, v0, p0

    .line 33
    const/4 p0, 0x3

    .line 34
    aput-object p3, v0, p0

    .line 36
    invoke-static {v0}, Lio/reactivex/b0;->y0([Lio/reactivex/g0;)Lio/reactivex/b0;

    .line 39
    move-result-object p0

    .line 40
    return-object p0
.end method

.method public static x0(Ljava/lang/Iterable;)Lio/reactivex/b0;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lio/reactivex/g0<",
            "+TT;>;>;)",
            "Lio/reactivex/b0<",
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
    invoke-static {p0}, Lio/reactivex/b0;->O2(Ljava/lang/Iterable;)Lio/reactivex/b0;

    .line 9
    move-result-object p0

    .line 10
    invoke-static {}, Lio/reactivex/internal/functions/a;->k()Lqb/o;

    .line 13
    move-result-object v0

    .line 14
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 17
    move-result v1

    .line 18
    const/4 v2, 0x0

    .line 19
    invoke-virtual {p0, v0, v1, v2}, Lio/reactivex/b0;->T0(Lqb/o;IZ)Lio/reactivex/b0;

    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method

.method public static varargs y0([Lio/reactivex/g0;)Lio/reactivex/b0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([",
            "Lio/reactivex/g0<",
            "+TT;>;)",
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
    array-length v0, p0

    .line 2
    if-nez v0, :cond_0

    .line 4
    sget-object p0, Lio/reactivex/internal/operators/observable/t0;->a:Lio/reactivex/b0;

    .line 6
    invoke-static {p0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 9
    move-result-object p0

    .line 10
    return-object p0

    .line 11
    :cond_0
    array-length v0, p0

    .line 12
    const/4 v1, 0x1

    .line 13
    if-ne v0, v1, :cond_1

    .line 15
    const/4 v0, 0x0

    .line 16
    aget-object p0, p0, v0

    .line 18
    invoke-static {p0}, Lio/reactivex/b0;->O7(Lio/reactivex/g0;)Lio/reactivex/b0;

    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :cond_1
    new-instance v0, Lio/reactivex/internal/operators/observable/v;

    .line 25
    invoke-static {p0}, Lio/reactivex/b0;->I2([Ljava/lang/Object;)Lio/reactivex/b0;

    .line 28
    move-result-object p0

    .line 29
    invoke-static {}, Lio/reactivex/internal/functions/a;->k()Lqb/o;

    .line 32
    move-result-object v1

    .line 33
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 36
    move-result v2

    .line 37
    sget-object v3, Lio/reactivex/internal/util/j;->BOUNDARY:Lio/reactivex/internal/util/j;

    .line 39
    invoke-direct {v0, p0, v1, v2, v3}, Lio/reactivex/internal/operators/observable/v;-><init>(Lio/reactivex/g0;Lqb/o;ILio/reactivex/internal/util/j;)V

    .line 42
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 45
    move-result-object p0

    .line 46
    return-object p0
.end method

.method public static varargs z0([Lio/reactivex/g0;)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([",
            "Lio/reactivex/g0<",
            "+TT;>;)",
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
    array-length v0, p0

    .line 2
    if-nez v0, :cond_0

    .line 4
    sget-object p0, Lio/reactivex/internal/operators/observable/t0;->a:Lio/reactivex/b0;

    .line 6
    invoke-static {p0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 9
    move-result-object p0

    .line 10
    return-object p0

    .line 11
    :cond_0
    array-length v0, p0

    .line 12
    const/4 v1, 0x1

    .line 13
    if-ne v0, v1, :cond_1

    .line 15
    const/4 v0, 0x0

    .line 16
    aget-object p0, p0, v0

    .line 18
    invoke-static {p0}, Lio/reactivex/b0;->O7(Lio/reactivex/g0;)Lio/reactivex/b0;

    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :cond_1
    invoke-static {p0}, Lio/reactivex/b0;->I2([Ljava/lang/Object;)Lio/reactivex/b0;

    .line 26
    move-result-object p0

    .line 27
    invoke-static {p0}, Lio/reactivex/b0;->E0(Lio/reactivex/g0;)Lio/reactivex/b0;

    .line 30
    move-result-object p0

    .line 31
    return-object p0
.end method


# virtual methods
.method public final A(I)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lio/reactivex/b0<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lio/reactivex/internal/util/b;->INSTANCE:Lio/reactivex/internal/util/b;

    .line 3
    invoke-virtual {p0, p1, p1, v0}, Lio/reactivex/b0;->C(IILjava/util/concurrent/Callable;)Lio/reactivex/b0;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final A1(Lio/reactivex/g0;Lqb/o;)Lio/reactivex/b0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "TU;>;",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/g0<",
            "TV;>;>;)",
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
    invoke-virtual {p0, p1}, Lio/reactivex/b0;->E1(Lio/reactivex/g0;)Lio/reactivex/b0;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1, p2}, Lio/reactivex/b0;->B1(Lqb/o;)Lio/reactivex/b0;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final A2(Lqb/o;)Lio/reactivex/b0;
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
            "Lio/reactivex/b0<",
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
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lio/reactivex/b0;->B2(Lqb/o;Z)Lio/reactivex/b0;

    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public final A3()Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lio/reactivex/b0<",
            "Lio/reactivex/a0<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/observable/y1;

    .line 3
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/observable/y1;-><init>(Lio/reactivex/g0;)V

    .line 6
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final A4(Lqb/o;JLjava/util/concurrent/TimeUnit;)Lio/reactivex/b0;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-",
            "Lio/reactivex/b0<",
            "TT;>;+",
            "Lio/reactivex/g0<",
            "TR;>;>;J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lio/reactivex/b0<",
            "TR;>;"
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

    .line 4
    move-result-object v5

    .line 5
    move-object v0, p0

    .line 6
    move-object v1, p1

    .line 7
    move-wide v2, p2

    .line 8
    move-object v4, p4

    .line 9
    invoke-virtual/range {v0 .. v5}, Lio/reactivex/b0;->B4(Lqb/o;JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/b0;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final A5(Ljava/lang/Object;)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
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
    const-string v0, "item is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    invoke-static {p1}, Lio/reactivex/b0;->l3(Ljava/lang/Object;)Lio/reactivex/b0;

    .line 9
    move-result-object p1

    .line 10
    const/4 v0, 0x2

    .line 11
    new-array v0, v0, [Lio/reactivex/g0;

    .line 13
    const/4 v1, 0x0

    .line 14
    aput-object p1, v0, v1

    .line 16
    const/4 p1, 0x1

    .line 17
    aput-object p0, v0, p1

    .line 19
    invoke-static {v0}, Lio/reactivex/b0;->y0([Lio/reactivex/g0;)Lio/reactivex/b0;

    .line 22
    move-result-object p1

    .line 23
    return-object p1
.end method

.method public final A6()Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lio/reactivex/b0<",
            "Lio/reactivex/schedulers/d<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 3
    invoke-static {}, Lio/reactivex/schedulers/b;->a()Lio/reactivex/j0;

    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p0, v0, v1}, Lio/reactivex/b0;->D6(Ljava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/b0;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final A7(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;JZ)Lio/reactivex/b0;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            "JZ)",
            "Lio/reactivex/b0<",
            "Lio/reactivex/b0<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 4
    move-result v8

    .line 5
    move-object v0, p0

    .line 6
    move-wide v1, p1

    .line 7
    move-object v3, p3

    .line 8
    move-object v4, p4

    .line 9
    move-wide v5, p5

    .line 10
    move/from16 v7, p7

    .line 12
    invoke-virtual/range {v0 .. v8}, Lio/reactivex/b0;->B7(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;JZI)Lio/reactivex/b0;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final B(II)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Lio/reactivex/b0<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lio/reactivex/internal/util/b;->INSTANCE:Lio/reactivex/internal/util/b;

    .line 3
    invoke-virtual {p0, p1, p2, v0}, Lio/reactivex/b0;->C(IILjava/util/concurrent/Callable;)Lio/reactivex/b0;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final B1(Lqb/o;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/g0<",
            "TU;>;>;)",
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
    const-string v0, "itemDelay is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    invoke-static {p1}, Lio/reactivex/internal/operators/observable/o1;->c(Lqb/o;)Lqb/o;

    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1}, Lio/reactivex/b0;->k2(Lqb/o;)Lio/reactivex/b0;

    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final B2(Lqb/o;Z)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/y<",
            "+TR;>;>;Z)",
            "Lio/reactivex/b0<",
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
    const-string v0, "mapper is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/z0;

    .line 8
    invoke-direct {v0, p0, p1, p2}, Lio/reactivex/internal/operators/observable/z0;-><init>(Lio/reactivex/g0;Lqb/o;Z)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final B4(Lqb/o;JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-",
            "Lio/reactivex/b0<",
            "TT;>;+",
            "Lio/reactivex/g0<",
            "TR;>;>;J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            ")",
            "Lio/reactivex/b0<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 1
    const-string v0, "selector is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "unit is null"

    .line 8
    invoke-static {p4, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "scheduler is null"

    .line 13
    invoke-static {p5, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    invoke-static {p0, p2, p3, p4, p5}, Lio/reactivex/internal/operators/observable/o1;->j(Lio/reactivex/b0;JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Ljava/util/concurrent/Callable;

    .line 19
    move-result-object p2

    .line 20
    invoke-static {p2, p1}, Lio/reactivex/internal/operators/observable/t2;->y8(Ljava/util/concurrent/Callable;Lqb/o;)Lio/reactivex/b0;

    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method

.method public final varargs B5([Ljava/lang/Object;)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([TT;)",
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
    invoke-static {p1}, Lio/reactivex/b0;->I2([Ljava/lang/Object;)Lio/reactivex/b0;

    .line 4
    move-result-object p1

    .line 5
    sget-object v0, Lio/reactivex/internal/operators/observable/t0;->a:Lio/reactivex/b0;

    .line 7
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 10
    move-result-object v0

    .line 11
    if-ne p1, v0, :cond_0

    .line 13
    invoke-static {p0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 16
    move-result-object p1

    .line 17
    return-object p1

    .line 18
    :cond_0
    const/4 v0, 0x2

    .line 19
    new-array v0, v0, [Lio/reactivex/g0;

    .line 21
    const/4 v1, 0x0

    .line 22
    aput-object p1, v0, v1

    .line 24
    const/4 p1, 0x1

    .line 25
    aput-object p0, v0, p1

    .line 27
    invoke-static {v0}, Lio/reactivex/b0;->y0([Lio/reactivex/g0;)Lio/reactivex/b0;

    .line 30
    move-result-object p1

    .line 31
    return-object p1
.end method

.method public final B6(Lio/reactivex/j0;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/j0;",
            ")",
            "Lio/reactivex/b0<",
            "Lio/reactivex/schedulers/d<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 3
    invoke-virtual {p0, v0, p1}, Lio/reactivex/b0;->D6(Ljava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/b0;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final B7(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;JZI)Lio/reactivex/b0;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            "JZI)",
            "Lio/reactivex/b0<",
            "Lio/reactivex/b0<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 1
    const-string v0, "bufferSize"

    .line 3
    move/from16 v11, p8

    .line 5
    invoke-static {v11, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 8
    const-string v0, "scheduler is null"

    .line 10
    move-object/from16 v8, p4

    .line 12
    invoke-static {v8, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 15
    const-string v0, "unit is null"

    .line 17
    move-object/from16 v7, p3

    .line 19
    invoke-static {v7, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 22
    const-string v0, "count"

    .line 24
    move-wide/from16 v9, p5

    .line 26
    invoke-static {v9, v10, v0}, Lio/reactivex/internal/functions/b;->i(JLjava/lang/String;)J

    .line 29
    new-instance v1, Lio/reactivex/internal/operators/observable/k4;

    .line 31
    move-wide v5, p1

    .line 32
    move-object v2, p0

    .line 33
    move-wide v3, p1

    .line 34
    move/from16 v12, p7

    .line 36
    invoke-direct/range {v1 .. v12}, Lio/reactivex/internal/operators/observable/k4;-><init>(Lio/reactivex/g0;JJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;JIZ)V

    .line 39
    invoke-static {v1}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 42
    move-result-object p1

    .line 43
    return-object p1
.end method

.method public final C(IILjava/util/concurrent/Callable;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U::",
            "Ljava/util/Collection<",
            "-TT;>;>(II",
            "Ljava/util/concurrent/Callable<",
            "TU;>;)",
            "Lio/reactivex/b0<",
            "TU;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "count"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 6
    const-string v0, "skip"

    .line 8
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 11
    const-string v0, "bufferSupplier is null"

    .line 13
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    new-instance v0, Lio/reactivex/internal/operators/observable/m;

    .line 18
    invoke-direct {v0, p0, p1, p2, p3}, Lio/reactivex/internal/operators/observable/m;-><init>(Lio/reactivex/g0;IILjava/util/concurrent/Callable;)V

    .line 21
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method

.method public final C1(JLjava/util/concurrent/TimeUnit;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lio/reactivex/b0<",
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

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1, p2, p3, v0}, Lio/reactivex/b0;->D1(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/b0;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final C2(Lqb/o;)Lio/reactivex/b0;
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
            "Lio/reactivex/b0<",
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
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lio/reactivex/b0;->D2(Lqb/o;Z)Lio/reactivex/b0;

    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public final C4(Lqb/o;Lio/reactivex/j0;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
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
            "Lio/reactivex/b0<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 1
    const-string v0, "selector is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "scheduler is null"

    .line 8
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    invoke-static {p0}, Lio/reactivex/internal/operators/observable/o1;->g(Lio/reactivex/b0;)Ljava/util/concurrent/Callable;

    .line 14
    move-result-object v0

    .line 15
    invoke-static {p1, p2}, Lio/reactivex/internal/operators/observable/o1;->k(Lqb/o;Lio/reactivex/j0;)Lqb/o;

    .line 18
    move-result-object p1

    .line 19
    invoke-static {v0, p1}, Lio/reactivex/internal/operators/observable/t2;->y8(Ljava/util/concurrent/Callable;Lqb/o;)Lio/reactivex/b0;

    .line 22
    move-result-object p1

    .line 23
    return-object p1
.end method

.method public final C5()Lio/reactivex/disposables/c;
    .locals 4
    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lio/reactivex/internal/functions/a;->h()Lqb/g;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lio/reactivex/internal/functions/a;->f:Lqb/g;

    .line 7
    sget-object v2, Lio/reactivex/internal/functions/a;->c:Lqb/a;

    .line 9
    invoke-static {}, Lio/reactivex/internal/functions/a;->h()Lqb/g;

    .line 12
    move-result-object v3

    .line 13
    invoke-virtual {p0, v0, v1, v2, v3}, Lio/reactivex/b0;->G5(Lqb/g;Lqb/g;Lqb/a;Lqb/g;)Lio/reactivex/disposables/c;

    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method public final C6(Ljava/util/concurrent/TimeUnit;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lio/reactivex/b0<",
            "Lio/reactivex/schedulers/d<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lio/reactivex/schedulers/b;->a()Lio/reactivex/j0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1, v0}, Lio/reactivex/b0;->D6(Ljava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/b0;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final C7(Lio/reactivex/g0;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<B:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "TB;>;)",
            "Lio/reactivex/b0<",
            "Lio/reactivex/b0<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, p1, v0}, Lio/reactivex/b0;->D7(Lio/reactivex/g0;I)Lio/reactivex/b0;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final D(ILjava/util/concurrent/Callable;)Lio/reactivex/b0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U::",
            "Ljava/util/Collection<",
            "-TT;>;>(I",
            "Ljava/util/concurrent/Callable<",
            "TU;>;)",
            "Lio/reactivex/b0<",
            "TU;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p1, p2}, Lio/reactivex/b0;->C(IILjava/util/concurrent/Callable;)Lio/reactivex/b0;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final D1(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/b0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            ")",
            "Lio/reactivex/b0<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 1
    invoke-static {p1, p2, p3, p4}, Lio/reactivex/b0;->P6(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/b0;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lio/reactivex/b0;->E1(Lio/reactivex/g0;)Lio/reactivex/b0;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final D2(Lqb/o;Z)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/q0<",
            "+TR;>;>;Z)",
            "Lio/reactivex/b0<",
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
    const-string v0, "mapper is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/a1;

    .line 8
    invoke-direct {v0, p0, p1, p2}, Lio/reactivex/internal/operators/observable/a1;-><init>(Lio/reactivex/g0;Lqb/o;Z)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final D4()Lio/reactivex/observables/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lio/reactivex/observables/a<",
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
    invoke-static {p0}, Lio/reactivex/internal/operators/observable/t2;->x8(Lio/reactivex/g0;)Lio/reactivex/observables/a;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final D5(Lqb/g;)Lio/reactivex/disposables/c;
    .locals 3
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
    .line 1
    sget-object v0, Lio/reactivex/internal/functions/a;->f:Lqb/g;

    .line 3
    sget-object v1, Lio/reactivex/internal/functions/a;->c:Lqb/a;

    .line 5
    invoke-static {}, Lio/reactivex/internal/functions/a;->h()Lqb/g;

    .line 8
    move-result-object v2

    .line 9
    invoke-virtual {p0, p1, v0, v1, v2}, Lio/reactivex/b0;->G5(Lqb/g;Lqb/g;Lqb/a;Lqb/g;)Lio/reactivex/disposables/c;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final D6(Ljava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            ")",
            "Lio/reactivex/b0<",
            "Lio/reactivex/schedulers/d<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "unit is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "scheduler is null"

    .line 8
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    new-instance v0, Lio/reactivex/internal/operators/observable/y3;

    .line 13
    invoke-direct {v0, p0, p1, p2}, Lio/reactivex/internal/operators/observable/y3;-><init>(Lio/reactivex/g0;Ljava/util/concurrent/TimeUnit;Lio/reactivex/j0;)V

    .line 16
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final D7(Lio/reactivex/g0;I)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<B:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "TB;>;I)",
            "Lio/reactivex/b0<",
            "Lio/reactivex/b0<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "boundary is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "bufferSize"

    .line 8
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 11
    new-instance v0, Lio/reactivex/internal/operators/observable/h4;

    .line 13
    invoke-direct {v0, p0, p1, p2}, Lio/reactivex/internal/operators/observable/h4;-><init>(Lio/reactivex/g0;Lio/reactivex/g0;I)V

    .line 16
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final E(JJLjava/util/concurrent/TimeUnit;)Lio/reactivex/b0;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lio/reactivex/b0<",
            "Ljava/util/List<",
            "TT;>;>;"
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

    .line 4
    move-result-object v6

    .line 5
    sget-object v7, Lio/reactivex/internal/util/b;->INSTANCE:Lio/reactivex/internal/util/b;

    .line 7
    move-object v0, p0

    .line 8
    move-wide v1, p1

    .line 9
    move-wide v3, p3

    .line 10
    move-object v5, p5

    .line 11
    invoke-virtual/range {v0 .. v7}, Lio/reactivex/b0;->G(JJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;Ljava/util/concurrent/Callable;)Lio/reactivex/b0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final E1(Lio/reactivex/g0;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "TU;>;)",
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
    const-string v0, "other is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/h0;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/observable/h0;-><init>(Lio/reactivex/g0;Lio/reactivex/g0;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final E2(Lqb/g;)Lio/reactivex/disposables/c;
    .locals 0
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
    .line 1
    invoke-virtual {p0, p1}, Lio/reactivex/b0;->D5(Lqb/g;)Lio/reactivex/disposables/c;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final E4(I)Lio/reactivex/observables/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lio/reactivex/observables/a<",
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
    const-string v0, "bufferSize"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 6
    invoke-static {p0, p1}, Lio/reactivex/internal/operators/observable/t2;->t8(Lio/reactivex/g0;I)Lio/reactivex/observables/a;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final E5(Lqb/g;Lqb/g;)Lio/reactivex/disposables/c;
    .locals 2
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
    .line 1
    sget-object v0, Lio/reactivex/internal/functions/a;->c:Lqb/a;

    .line 3
    invoke-static {}, Lio/reactivex/internal/functions/a;->h()Lqb/g;

    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p0, p1, p2, v0, v1}, Lio/reactivex/b0;->G5(Lqb/g;Lqb/g;Lqb/a;Lqb/g;)Lio/reactivex/disposables/c;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final E6(JLjava/util/concurrent/TimeUnit;)Lio/reactivex/b0;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lio/reactivex/b0<",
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
    const/4 v4, 0x0

    .line 2
    invoke-static {}, Lio/reactivex/schedulers/b;->a()Lio/reactivex/j0;

    .line 5
    move-result-object v5

    .line 6
    move-object v0, p0

    .line 7
    move-wide v1, p1

    .line 8
    move-object v3, p3

    .line 9
    invoke-direct/range {v0 .. v5}, Lio/reactivex/b0;->M6(JLjava/util/concurrent/TimeUnit;Lio/reactivex/g0;Lio/reactivex/j0;)Lio/reactivex/b0;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final E7(Lio/reactivex/g0;Lqb/o;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "TU;>;",
            "Lqb/o<",
            "-TU;+",
            "Lio/reactivex/g0<",
            "TV;>;>;)",
            "Lio/reactivex/b0<",
            "Lio/reactivex/b0<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, p1, p2, v0}, Lio/reactivex/b0;->F7(Lio/reactivex/g0;Lqb/o;I)Lio/reactivex/b0;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final F(JJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/b0;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            ")",
            "Lio/reactivex/b0<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 1
    sget-object v7, Lio/reactivex/internal/util/b;->INSTANCE:Lio/reactivex/internal/util/b;

    .line 3
    move-object v0, p0

    .line 4
    move-wide v1, p1

    .line 5
    move-wide v3, p3

    .line 6
    move-object v5, p5

    .line 7
    move-object v6, p6

    .line 8
    invoke-virtual/range {v0 .. v7}, Lio/reactivex/b0;->G(JJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;Ljava/util/concurrent/Callable;)Lio/reactivex/b0;

    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public final F1()Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T2:",
            "Ljava/lang/Object;",
            ">()",
            "Lio/reactivex/b0<",
            "TT2;>;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/observable/i0;

    .line 3
    invoke-static {}, Lio/reactivex/internal/functions/a;->k()Lqb/o;

    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, p0, v1}, Lio/reactivex/internal/operators/observable/i0;-><init>(Lio/reactivex/g0;Lqb/o;)V

    .line 10
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 13
    move-result-object v0

    .line 14
    return-object v0
.end method

.method public final F2(Lqb/r;)Lio/reactivex/disposables/c;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/r<",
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
    .line 1
    sget-object v0, Lio/reactivex/internal/functions/a;->f:Lqb/g;

    .line 3
    sget-object v1, Lio/reactivex/internal/functions/a;->c:Lqb/a;

    .line 5
    invoke-virtual {p0, p1, v0, v1}, Lio/reactivex/b0;->H2(Lqb/r;Lqb/g;Lqb/a;)Lio/reactivex/disposables/c;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final F4(IJLjava/util/concurrent/TimeUnit;)Lio/reactivex/observables/a;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IJ",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lio/reactivex/observables/a<",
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

    .line 4
    move-result-object v5

    .line 5
    move-object v0, p0

    .line 6
    move v1, p1

    .line 7
    move-wide v2, p2

    .line 8
    move-object v4, p4

    .line 9
    invoke-virtual/range {v0 .. v5}, Lio/reactivex/b0;->G4(IJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/observables/a;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final F5(Lqb/g;Lqb/g;Lqb/a;)Lio/reactivex/disposables/c;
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

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lio/reactivex/internal/functions/a;->h()Lqb/g;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1, p2, p3, v0}, Lio/reactivex/b0;->G5(Lqb/g;Lqb/g;Lqb/a;Lqb/g;)Lio/reactivex/disposables/c;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final F6(JLjava/util/concurrent/TimeUnit;Lio/reactivex/g0;)Lio/reactivex/b0;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/g0<",
            "+TT;>;)",
            "Lio/reactivex/b0<",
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
    const-string v0, "other is null"

    .line 3
    invoke-static {p4, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    invoke-static {}, Lio/reactivex/schedulers/b;->a()Lio/reactivex/j0;

    .line 9
    move-result-object v6

    .line 10
    move-object v1, p0

    .line 11
    move-wide v2, p1

    .line 12
    move-object v4, p3

    .line 13
    move-object v5, p4

    .line 14
    invoke-direct/range {v1 .. v6}, Lio/reactivex/b0;->M6(JLjava/util/concurrent/TimeUnit;Lio/reactivex/g0;Lio/reactivex/j0;)Lio/reactivex/b0;

    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public final F7(Lio/reactivex/g0;Lqb/o;I)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "TU;>;",
            "Lqb/o<",
            "-TU;+",
            "Lio/reactivex/g0<",
            "TV;>;>;I)",
            "Lio/reactivex/b0<",
            "Lio/reactivex/b0<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "openingIndicator is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "closingIndicator is null"

    .line 8
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "bufferSize"

    .line 13
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 16
    new-instance v0, Lio/reactivex/internal/operators/observable/i4;

    .line 18
    invoke-direct {v0, p0, p1, p2, p3}, Lio/reactivex/internal/operators/observable/i4;-><init>(Lio/reactivex/g0;Lio/reactivex/g0;Lqb/o;I)V

    .line 21
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method

.method public final G(JJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;Ljava/util/concurrent/Callable;)Lio/reactivex/b0;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U::",
            "Ljava/util/Collection<",
            "-TT;>;>(JJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            "Ljava/util/concurrent/Callable<",
            "TU;>;)",
            "Lio/reactivex/b0<",
            "TU;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 1
    const-string v0, "unit is null"

    .line 3
    move-object/from16 v7, p5

    .line 5
    invoke-static {v7, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    const-string v0, "scheduler is null"

    .line 10
    move-object/from16 v8, p6

    .line 12
    invoke-static {v8, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 15
    const-string v0, "bufferSupplier is null"

    .line 17
    move-object/from16 v9, p7

    .line 19
    invoke-static {v9, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 22
    new-instance v1, Lio/reactivex/internal/operators/observable/q;

    .line 24
    const v10, 0x7fffffff

    .line 27
    const/4 v11, 0x0

    .line 28
    move-object v2, p0

    .line 29
    move-wide v3, p1

    .line 30
    move-wide v5, p3

    .line 31
    invoke-direct/range {v1 .. v11}, Lio/reactivex/internal/operators/observable/q;-><init>(Lio/reactivex/g0;JJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;Ljava/util/concurrent/Callable;IZ)V

    .line 34
    invoke-static {v1}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 37
    move-result-object p1

    .line 38
    return-object p1
.end method

.method public final G1(Lqb/o;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;",
            "Lio/reactivex/a0<",
            "TR;>;>;)",
            "Lio/reactivex/b0<",
            "TR;>;"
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
    const-string v0, "selector is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/i0;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/observable/i0;-><init>(Lio/reactivex/g0;Lqb/o;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final G2(Lqb/r;Lqb/g;)Lio/reactivex/disposables/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/r<",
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
    .line 1
    sget-object v0, Lio/reactivex/internal/functions/a;->c:Lqb/a;

    .line 3
    invoke-virtual {p0, p1, p2, v0}, Lio/reactivex/b0;->H2(Lqb/r;Lqb/g;Lqb/a;)Lio/reactivex/disposables/c;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final G4(IJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/observables/a;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            ")",
            "Lio/reactivex/observables/a<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 1
    const-string v0, "bufferSize"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 6
    const-string v0, "unit is null"

    .line 8
    invoke-static {p4, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "scheduler is null"

    .line 13
    invoke-static {p5, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    move-object v1, p0

    .line 17
    move v6, p1

    .line 18
    move-wide v2, p2

    .line 19
    move-object v4, p4

    .line 20
    move-object v5, p5

    .line 21
    invoke-static/range {v1 .. v6}, Lio/reactivex/internal/operators/observable/t2;->v8(Lio/reactivex/g0;JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;I)Lio/reactivex/observables/a;

    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method

.method public final G5(Lqb/g;Lqb/g;Lqb/a;Lqb/g;)Lio/reactivex/disposables/c;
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
            "Lqb/g<",
            "-",
            "Lio/reactivex/disposables/c;",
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
    .line 1
    const-string v0, "onNext is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "onError is null"

    .line 8
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "onComplete is null"

    .line 13
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    const-string v0, "onSubscribe is null"

    .line 18
    invoke-static {p4, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 21
    new-instance v0, Lio/reactivex/internal/observers/u;

    .line 23
    invoke-direct {v0, p1, p2, p3, p4}, Lio/reactivex/internal/observers/u;-><init>(Lqb/g;Lqb/g;Lqb/a;Lqb/g;)V

    .line 26
    invoke-virtual {p0, v0}, Lio/reactivex/b0;->b(Lio/reactivex/i0;)V

    .line 29
    return-object v0
.end method

.method public final G6(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/b0;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            ")",
            "Lio/reactivex/b0<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 1
    const/4 v4, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move-wide v1, p1

    .line 4
    move-object v3, p3

    .line 5
    move-object v5, p4

    .line 6
    invoke-direct/range {v0 .. v5}, Lio/reactivex/b0;->M6(JLjava/util/concurrent/TimeUnit;Lio/reactivex/g0;Lio/reactivex/j0;)Lio/reactivex/b0;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final G7(Ljava/util/concurrent/Callable;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<B:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Lio/reactivex/g0<",
            "TB;>;>;)",
            "Lio/reactivex/b0<",
            "Lio/reactivex/b0<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, p1, v0}, Lio/reactivex/b0;->H7(Ljava/util/concurrent/Callable;I)Lio/reactivex/b0;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final H(JLjava/util/concurrent/TimeUnit;)Lio/reactivex/b0;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lio/reactivex/b0<",
            "Ljava/util/List<",
            "TT;>;>;"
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

    .line 4
    move-result-object v4

    .line 5
    const v5, 0x7fffffff

    .line 8
    move-object v0, p0

    .line 9
    move-wide v1, p1

    .line 10
    move-object v3, p3

    .line 11
    invoke-virtual/range {v0 .. v5}, Lio/reactivex/b0;->K(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;I)Lio/reactivex/b0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final H1()Lio/reactivex/b0;
    .locals 2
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
    invoke-static {}, Lio/reactivex/internal/functions/a;->k()Lqb/o;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lio/reactivex/internal/functions/a;->g()Ljava/util/concurrent/Callable;

    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0, v0, v1}, Lio/reactivex/b0;->J1(Lqb/o;Ljava/util/concurrent/Callable;)Lio/reactivex/b0;

    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public final H2(Lqb/r;Lqb/g;Lqb/a;)Lio/reactivex/disposables/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/r<",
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

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "onNext is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "onError is null"

    .line 8
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "onComplete is null"

    .line 13
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    new-instance v0, Lio/reactivex/internal/observers/p;

    .line 18
    invoke-direct {v0, p1, p2, p3}, Lio/reactivex/internal/observers/p;-><init>(Lqb/r;Lqb/g;Lqb/a;)V

    .line 21
    invoke-virtual {p0, v0}, Lio/reactivex/b0;->b(Lio/reactivex/i0;)V

    .line 24
    return-object v0
.end method

.method public final H4(ILio/reactivex/j0;)Lio/reactivex/observables/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lio/reactivex/j0;",
            ")",
            "Lio/reactivex/observables/a<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 1
    const-string v0, "bufferSize"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 6
    invoke-virtual {p0, p1}, Lio/reactivex/b0;->E4(I)Lio/reactivex/observables/a;

    .line 9
    move-result-object p1

    .line 10
    invoke-static {p1, p2}, Lio/reactivex/internal/operators/observable/t2;->z8(Lio/reactivex/observables/a;Lio/reactivex/j0;)Lio/reactivex/observables/a;

    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method protected abstract H5(Lio/reactivex/i0;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/i0<",
            "-TT;>;)V"
        }
    .end annotation
.end method

.method public final H6(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;Lio/reactivex/g0;)Lio/reactivex/b0;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            "Lio/reactivex/g0<",
            "+TT;>;)",
            "Lio/reactivex/b0<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 1
    const-string v0, "other is null"

    .line 3
    invoke-static {p5, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    move-object v1, p0

    .line 7
    move-wide v2, p1

    .line 8
    move-object v4, p3

    .line 9
    move-object v6, p4

    .line 10
    move-object v5, p5

    .line 11
    invoke-direct/range {v1 .. v6}, Lio/reactivex/b0;->M6(JLjava/util/concurrent/TimeUnit;Lio/reactivex/g0;Lio/reactivex/j0;)Lio/reactivex/b0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final H7(Ljava/util/concurrent/Callable;I)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<B:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Lio/reactivex/g0<",
            "TB;>;>;I)",
            "Lio/reactivex/b0<",
            "Lio/reactivex/b0<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "boundary is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "bufferSize"

    .line 8
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 11
    new-instance v0, Lio/reactivex/internal/operators/observable/j4;

    .line 13
    invoke-direct {v0, p0, p1, p2}, Lio/reactivex/internal/operators/observable/j4;-><init>(Lio/reactivex/g0;Ljava/util/concurrent/Callable;I)V

    .line 16
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final I(JLjava/util/concurrent/TimeUnit;I)Lio/reactivex/b0;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "I)",
            "Lio/reactivex/b0<",
            "Ljava/util/List<",
            "TT;>;>;"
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

    .line 4
    move-result-object v4

    .line 5
    move-object v0, p0

    .line 6
    move-wide v1, p1

    .line 7
    move-object v3, p3

    .line 8
    move v5, p4

    .line 9
    invoke-virtual/range {v0 .. v5}, Lio/reactivex/b0;->K(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;I)Lio/reactivex/b0;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final I1(Lqb/o;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;TK;>;)",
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
    invoke-static {}, Lio/reactivex/internal/functions/a;->g()Ljava/util/concurrent/Callable;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1, v0}, Lio/reactivex/b0;->J1(Lqb/o;Ljava/util/concurrent/Callable;)Lio/reactivex/b0;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final I4(JLjava/util/concurrent/TimeUnit;)Lio/reactivex/observables/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lio/reactivex/observables/a<",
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

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1, p2, p3, v0}, Lio/reactivex/b0;->J4(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/observables/a;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final I5(Lio/reactivex/j0;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/j0;",
            ")",
            "Lio/reactivex/b0<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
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
    new-instance v0, Lio/reactivex/internal/operators/observable/m3;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/observable/m3;-><init>(Lio/reactivex/g0;Lio/reactivex/j0;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final I6(Lio/reactivex/g0;Lqb/o;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "TU;>;",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/g0<",
            "TV;>;>;)",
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
    const-string v0, "firstTimeoutIndicator is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-direct {p0, p1, p2, v0}, Lio/reactivex/b0;->N6(Lio/reactivex/g0;Lqb/o;Lio/reactivex/g0;)Lio/reactivex/b0;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final I7(Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lqb/j;)Lio/reactivex/b0;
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
            "Lio/reactivex/g0<",
            "TT1;>;",
            "Lio/reactivex/g0<",
            "TT2;>;",
            "Lio/reactivex/g0<",
            "TT3;>;",
            "Lio/reactivex/g0<",
            "TT4;>;",
            "Lqb/j<",
            "-TT;-TT1;-TT2;-TT3;-TT4;TR;>;)",
            "Lio/reactivex/b0<",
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
    const-string v0, "o1 is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "o2 is null"

    .line 8
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "o3 is null"

    .line 13
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    const-string v0, "o4 is null"

    .line 18
    invoke-static {p4, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 21
    const-string v0, "combiner is null"

    .line 23
    invoke-static {p5, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 26
    invoke-static {p5}, Lio/reactivex/internal/functions/a;->A(Lqb/j;)Lqb/o;

    .line 29
    move-result-object p5

    .line 30
    const/4 v0, 0x4

    .line 31
    new-array v0, v0, [Lio/reactivex/g0;

    .line 33
    const/4 v1, 0x0

    .line 34
    aput-object p1, v0, v1

    .line 36
    const/4 p1, 0x1

    .line 37
    aput-object p2, v0, p1

    .line 39
    const/4 p1, 0x2

    .line 40
    aput-object p3, v0, p1

    .line 42
    const/4 p1, 0x3

    .line 43
    aput-object p4, v0, p1

    .line 45
    invoke-virtual {p0, v0, p5}, Lio/reactivex/b0;->N7([Lio/reactivex/g0;Lqb/o;)Lio/reactivex/b0;

    .line 48
    move-result-object p1

    .line 49
    return-object p1
.end method

.method public final J(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/b0;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            ")",
            "Lio/reactivex/b0<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 1
    sget-object v6, Lio/reactivex/internal/util/b;->INSTANCE:Lio/reactivex/internal/util/b;

    .line 3
    const/4 v7, 0x0

    .line 4
    const v5, 0x7fffffff

    .line 7
    move-object v0, p0

    .line 8
    move-wide v1, p1

    .line 9
    move-object v3, p3

    .line 10
    move-object v4, p4

    .line 11
    invoke-virtual/range {v0 .. v7}, Lio/reactivex/b0;->L(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;ILjava/util/concurrent/Callable;Z)Lio/reactivex/b0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final J1(Lqb/o;Ljava/util/concurrent/Callable;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;TK;>;",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Ljava/util/Collection<",
            "-TK;>;>;)",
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
    const-string v0, "keySelector is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "collectionSupplier is null"

    .line 8
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    new-instance v0, Lio/reactivex/internal/operators/observable/k0;

    .line 13
    invoke-direct {v0, p0, p1, p2}, Lio/reactivex/internal/operators/observable/k0;-><init>(Lio/reactivex/g0;Lqb/o;Ljava/util/concurrent/Callable;)V

    .line 16
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final J4(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/observables/a;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            ")",
            "Lio/reactivex/observables/a<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 1
    const-string v0, "unit is null"

    .line 3
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "scheduler is null"

    .line 8
    invoke-static {p4, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const v6, 0x7fffffff

    .line 14
    move-object v1, p0

    .line 15
    move-wide v2, p1

    .line 16
    move-object v4, p3

    .line 17
    move-object v5, p4

    .line 18
    invoke-static/range {v1 .. v6}, Lio/reactivex/internal/operators/observable/t2;->v8(Lio/reactivex/g0;JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;I)Lio/reactivex/observables/a;

    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public final J5(Lio/reactivex/i0;)Lio/reactivex/i0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Lio/reactivex/i0<",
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
    invoke-virtual {p0, p1}, Lio/reactivex/b0;->b(Lio/reactivex/i0;)V

    .line 4
    return-object p1
.end method

.method public final J6(Lio/reactivex/g0;Lqb/o;Lio/reactivex/g0;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "TU;>;",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/g0<",
            "TV;>;>;",
            "Lio/reactivex/g0<",
            "+TT;>;)",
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
    const-string v0, "firstTimeoutIndicator is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "other is null"

    .line 8
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    invoke-direct {p0, p1, p2, p3}, Lio/reactivex/b0;->N6(Lio/reactivex/g0;Lqb/o;Lio/reactivex/g0;)Lio/reactivex/b0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final J7(Lio/reactivex/g0;Lio/reactivex/g0;Lio/reactivex/g0;Lqb/i;)Lio/reactivex/b0;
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
            "Lio/reactivex/g0<",
            "TT1;>;",
            "Lio/reactivex/g0<",
            "TT2;>;",
            "Lio/reactivex/g0<",
            "TT3;>;",
            "Lqb/i<",
            "-TT;-TT1;-TT2;-TT3;TR;>;)",
            "Lio/reactivex/b0<",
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
    const-string v0, "o1 is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "o2 is null"

    .line 8
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "o3 is null"

    .line 13
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    const-string v0, "combiner is null"

    .line 18
    invoke-static {p4, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 21
    invoke-static {p4}, Lio/reactivex/internal/functions/a;->z(Lqb/i;)Lqb/o;

    .line 24
    move-result-object p4

    .line 25
    const/4 v0, 0x3

    .line 26
    new-array v0, v0, [Lio/reactivex/g0;

    .line 28
    const/4 v1, 0x0

    .line 29
    aput-object p1, v0, v1

    .line 31
    const/4 p1, 0x1

    .line 32
    aput-object p2, v0, p1

    .line 34
    const/4 p1, 0x2

    .line 35
    aput-object p3, v0, p1

    .line 37
    invoke-virtual {p0, v0, p4}, Lio/reactivex/b0;->N7([Lio/reactivex/g0;Lqb/o;)Lio/reactivex/b0;

    .line 40
    move-result-object p1

    .line 41
    return-object p1
.end method

.method public final K(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;I)Lio/reactivex/b0;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            "I)",
            "Lio/reactivex/b0<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 1
    sget-object v6, Lio/reactivex/internal/util/b;->INSTANCE:Lio/reactivex/internal/util/b;

    .line 3
    const/4 v7, 0x0

    .line 4
    move-object v0, p0

    .line 5
    move-wide v1, p1

    .line 6
    move-object v3, p3

    .line 7
    move-object v4, p4

    .line 8
    move v5, p5

    .line 9
    invoke-virtual/range {v0 .. v7}, Lio/reactivex/b0;->L(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;ILjava/util/concurrent/Callable;Z)Lio/reactivex/b0;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final K1()Lio/reactivex/b0;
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
    invoke-static {}, Lio/reactivex/internal/functions/a;->k()Lqb/o;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, Lio/reactivex/b0;->M1(Lqb/o;)Lio/reactivex/b0;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final K4(Lio/reactivex/j0;)Lio/reactivex/observables/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/j0;",
            ")",
            "Lio/reactivex/observables/a<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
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
    invoke-static {p0}, Lio/reactivex/internal/operators/observable/t2;->x8(Lio/reactivex/g0;)Lio/reactivex/observables/a;

    .line 9
    move-result-object v0

    .line 10
    invoke-static {v0, p1}, Lio/reactivex/internal/operators/observable/t2;->z8(Lio/reactivex/observables/a;Lio/reactivex/j0;)Lio/reactivex/observables/a;

    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final K5(Lio/reactivex/g0;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/g0<",
            "+TT;>;)",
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
    const-string v0, "other is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/n3;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/observable/n3;-><init>(Lio/reactivex/g0;Lio/reactivex/g0;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final K6(Lqb/o;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/g0<",
            "TV;>;>;)",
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
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0, p1, v0}, Lio/reactivex/b0;->N6(Lio/reactivex/g0;Lqb/o;Lio/reactivex/g0;)Lio/reactivex/b0;

    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public final K7(Lio/reactivex/g0;Lio/reactivex/g0;Lqb/h;)Lio/reactivex/b0;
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
            "Lio/reactivex/g0<",
            "TT1;>;",
            "Lio/reactivex/g0<",
            "TT2;>;",
            "Lqb/h<",
            "-TT;-TT1;-TT2;TR;>;)",
            "Lio/reactivex/b0<",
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
    const-string v0, "o1 is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "o2 is null"

    .line 8
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "combiner is null"

    .line 13
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    invoke-static {p3}, Lio/reactivex/internal/functions/a;->y(Lqb/h;)Lqb/o;

    .line 19
    move-result-object p3

    .line 20
    const/4 v0, 0x2

    .line 21
    new-array v0, v0, [Lio/reactivex/g0;

    .line 23
    const/4 v1, 0x0

    .line 24
    aput-object p1, v0, v1

    .line 26
    const/4 p1, 0x1

    .line 27
    aput-object p2, v0, p1

    .line 29
    invoke-virtual {p0, v0, p3}, Lio/reactivex/b0;->N7([Lio/reactivex/g0;Lqb/o;)Lio/reactivex/b0;

    .line 32
    move-result-object p1

    .line 33
    return-object p1
.end method

.method public final L(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;ILjava/util/concurrent/Callable;Z)Lio/reactivex/b0;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U::",
            "Ljava/util/Collection<",
            "-TT;>;>(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            "I",
            "Ljava/util/concurrent/Callable<",
            "TU;>;Z)",
            "Lio/reactivex/b0<",
            "TU;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 1
    const-string v0, "unit is null"

    .line 3
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "scheduler is null"

    .line 8
    move-object/from16 v8, p4

    .line 10
    invoke-static {v8, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 13
    const-string v0, "bufferSupplier is null"

    .line 15
    move-object/from16 v9, p6

    .line 17
    invoke-static {v9, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 20
    const-string v0, "count"

    .line 22
    move/from16 v10, p5

    .line 24
    invoke-static {v10, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 27
    new-instance v1, Lio/reactivex/internal/operators/observable/q;

    .line 29
    move-wide v5, p1

    .line 30
    move-object v2, p0

    .line 31
    move-wide v3, p1

    .line 32
    move-object v7, p3

    .line 33
    move/from16 v11, p7

    .line 35
    invoke-direct/range {v1 .. v11}, Lio/reactivex/internal/operators/observable/q;-><init>(Lio/reactivex/g0;JJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;Ljava/util/concurrent/Callable;IZ)V

    .line 38
    invoke-static {v1}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 41
    move-result-object p1

    .line 42
    return-object p1
.end method

.method public final L0(Lqb/o;)Lio/reactivex/b0;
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

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, p1, v0}, Lio/reactivex/b0;->M0(Lqb/o;I)Lio/reactivex/b0;

    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public final L1(Lqb/d;)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/d<",
            "-TT;-TT;>;)",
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
    const-string v0, "comparer is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/l0;

    .line 8
    invoke-static {}, Lio/reactivex/internal/functions/a;->k()Lqb/o;

    .line 11
    move-result-object v1

    .line 12
    invoke-direct {v0, p0, v1, p1}, Lio/reactivex/internal/operators/observable/l0;-><init>(Lio/reactivex/g0;Lqb/o;Lqb/d;)V

    .line 15
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public final L4()Lio/reactivex/b0;
    .locals 3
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
    const-wide v0, 0x7fffffffffffffffL

    .line 6
    invoke-static {}, Lio/reactivex/internal/functions/a;->c()Lqb/r;

    .line 9
    move-result-object v2

    .line 10
    invoke-virtual {p0, v0, v1, v2}, Lio/reactivex/b0;->N4(JLqb/r;)Lio/reactivex/b0;

    .line 13
    move-result-object v0

    .line 14
    return-object v0
.end method

.method public final L5(Lqb/o;)Lio/reactivex/b0;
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

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, p1, v0}, Lio/reactivex/b0;->M5(Lqb/o;I)Lio/reactivex/b0;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final L6(Lqb/o;Lio/reactivex/g0;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/g0<",
            "TV;>;>;",
            "Lio/reactivex/g0<",
            "+TT;>;)",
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
    const-string v0, "other is null"

    .line 3
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-direct {p0, v0, p1, p2}, Lio/reactivex/b0;->N6(Lio/reactivex/g0;Lqb/o;Lio/reactivex/g0;)Lio/reactivex/b0;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final L7(Lio/reactivex/g0;Lqb/c;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "+TU;>;",
            "Lqb/c<",
            "-TT;-TU;+TR;>;)",
            "Lio/reactivex/b0<",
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
    const-string v0, "other is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "combiner is null"

    .line 8
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    new-instance v0, Lio/reactivex/internal/operators/observable/l4;

    .line 13
    invoke-direct {v0, p0, p2, p1}, Lio/reactivex/internal/operators/observable/l4;-><init>(Lio/reactivex/g0;Lqb/c;Lio/reactivex/g0;)V

    .line 16
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final M(Lio/reactivex/g0;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<B:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "TB;>;)",
            "Lio/reactivex/b0<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lio/reactivex/internal/util/b;->INSTANCE:Lio/reactivex/internal/util/b;

    .line 3
    invoke-virtual {p0, p1, v0}, Lio/reactivex/b0;->O(Lio/reactivex/g0;Ljava/util/concurrent/Callable;)Lio/reactivex/b0;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final M0(Lqb/o;I)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/g0<",
            "+TR;>;>;I)",
            "Lio/reactivex/b0<",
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
    const-string v0, "mapper is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "prefetch"

    .line 8
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 11
    instance-of v0, p0, Lrb/m;

    .line 13
    if-eqz v0, :cond_1

    .line 15
    move-object p2, p0

    .line 16
    check-cast p2, Lrb/m;

    .line 18
    invoke-interface {p2}, Lrb/m;->call()Ljava/lang/Object;

    .line 21
    move-result-object p2

    .line 22
    if-nez p2, :cond_0

    .line 24
    sget-object p1, Lio/reactivex/internal/operators/observable/t0;->a:Lio/reactivex/b0;

    .line 26
    invoke-static {p1}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 29
    move-result-object p1

    .line 30
    return-object p1

    .line 31
    :cond_0
    invoke-static {p2, p1}, Lio/reactivex/internal/operators/observable/z2;->a(Ljava/lang/Object;Lqb/o;)Lio/reactivex/b0;

    .line 34
    move-result-object p1

    .line 35
    return-object p1

    .line 36
    :cond_1
    new-instance v0, Lio/reactivex/internal/operators/observable/v;

    .line 38
    sget-object v1, Lio/reactivex/internal/util/j;->IMMEDIATE:Lio/reactivex/internal/util/j;

    .line 40
    invoke-direct {v0, p0, p1, p2, v1}, Lio/reactivex/internal/operators/observable/v;-><init>(Lio/reactivex/g0;Lqb/o;ILio/reactivex/internal/util/j;)V

    .line 43
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 46
    move-result-object p1

    .line 47
    return-object p1
.end method

.method public final M1(Lqb/o;)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;TK;>;)",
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
    const-string v0, "keySelector is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/l0;

    .line 8
    invoke-static {}, Lio/reactivex/internal/functions/b;->d()Lqb/d;

    .line 11
    move-result-object v1

    .line 12
    invoke-direct {v0, p0, p1, v1}, Lio/reactivex/internal/operators/observable/l0;-><init>(Lio/reactivex/g0;Lqb/o;Lqb/d;)V

    .line 15
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public final M4(J)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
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
    invoke-static {}, Lio/reactivex/internal/functions/a;->c()Lqb/r;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1, p2, v0}, Lio/reactivex/b0;->N4(JLqb/r;)Lio/reactivex/b0;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final M5(Lqb/o;I)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/g0<",
            "+TR;>;>;I)",
            "Lio/reactivex/b0<",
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
    const-string v0, "mapper is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "bufferSize"

    .line 8
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 11
    instance-of v0, p0, Lrb/m;

    .line 13
    if-eqz v0, :cond_1

    .line 15
    move-object p2, p0

    .line 16
    check-cast p2, Lrb/m;

    .line 18
    invoke-interface {p2}, Lrb/m;->call()Ljava/lang/Object;

    .line 21
    move-result-object p2

    .line 22
    if-nez p2, :cond_0

    .line 24
    sget-object p1, Lio/reactivex/internal/operators/observable/t0;->a:Lio/reactivex/b0;

    .line 26
    invoke-static {p1}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 29
    move-result-object p1

    .line 30
    return-object p1

    .line 31
    :cond_0
    invoke-static {p2, p1}, Lio/reactivex/internal/operators/observable/z2;->a(Ljava/lang/Object;Lqb/o;)Lio/reactivex/b0;

    .line 34
    move-result-object p1

    .line 35
    return-object p1

    .line 36
    :cond_1
    new-instance v0, Lio/reactivex/internal/operators/observable/o3;

    .line 38
    const/4 v1, 0x0

    .line 39
    invoke-direct {v0, p0, p1, p2, v1}, Lio/reactivex/internal/operators/observable/o3;-><init>(Lio/reactivex/g0;Lqb/o;IZ)V

    .line 42
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 45
    move-result-object p1

    .line 46
    return-object p1
.end method

.method public final M7(Ljava/lang/Iterable;Lqb/o;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lio/reactivex/g0<",
            "*>;>;",
            "Lqb/o<",
            "-[",
            "Ljava/lang/Object;",
            "TR;>;)",
            "Lio/reactivex/b0<",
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
    const-string v0, "others is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "combiner is null"

    .line 8
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    new-instance v0, Lio/reactivex/internal/operators/observable/m4;

    .line 13
    invoke-direct {v0, p0, p1, p2}, Lio/reactivex/internal/operators/observable/m4;-><init>(Lio/reactivex/g0;Ljava/lang/Iterable;Lqb/o;)V

    .line 16
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final N(Lio/reactivex/g0;I)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<B:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "TB;>;I)",
            "Lio/reactivex/b0<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "initialCapacity"

    .line 3
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 6
    invoke-static {p2}, Lio/reactivex/internal/functions/a;->f(I)Ljava/util/concurrent/Callable;

    .line 9
    move-result-object p2

    .line 10
    invoke-virtual {p0, p1, p2}, Lio/reactivex/b0;->O(Lio/reactivex/g0;Ljava/util/concurrent/Callable;)Lio/reactivex/b0;

    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final N0(Lqb/o;)Lio/reactivex/c;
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

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, p1, v0}, Lio/reactivex/b0;->O0(Lqb/o;I)Lio/reactivex/c;

    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public final N1(Lqb/g;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/g<",
            "-TT;>;)",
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
    const-string v0, "onAfterNext is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/m0;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/observable/m0;-><init>(Lio/reactivex/g0;Lqb/g;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final N4(JLqb/r;)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lqb/r<",
            "-",
            "Ljava/lang/Throwable;",
            ">;)",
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
    const-wide/16 v0, 0x0

    .line 3
    cmp-long v0, p1, v0

    .line 5
    if-ltz v0, :cond_0

    .line 7
    const-string v0, "predicate is null"

    .line 9
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    new-instance v0, Lio/reactivex/internal/operators/observable/v2;

    .line 14
    invoke-direct {v0, p0, p1, p2, p3}, Lio/reactivex/internal/operators/observable/v2;-><init>(Lio/reactivex/b0;JLqb/r;)V

    .line 17
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 20
    move-result-object p1

    .line 21
    return-object p1

    .line 22
    :cond_0
    new-instance p3, Ljava/lang/IllegalArgumentException;

    .line 24
    const-string v0, "times >= 0 required but it was "

    .line 26
    invoke-static {v0, p1, p2}, Landroidx/camera/camera2/internal/u;->a(Ljava/lang/String;J)Ljava/lang/String;

    .line 29
    move-result-object p1

    .line 30
    invoke-direct {p3, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 33
    throw p3
.end method

.method public final N5(Lqb/o;)Lio/reactivex/c;
    .locals 2
    .param p1    # Lqb/o;
        .annotation build Lpb/f;
        .end annotation
    .end param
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

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "mapper is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/mixed/o;

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, p1, v1}, Lio/reactivex/internal/operators/mixed/o;-><init>(Lio/reactivex/b0;Lqb/o;Z)V

    .line 12
    invoke-static {v0}, Lio/reactivex/plugins/a;->O(Lio/reactivex/c;)Lio/reactivex/c;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final N7([Lio/reactivex/g0;Lqb/o;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">([",
            "Lio/reactivex/g0<",
            "*>;",
            "Lqb/o<",
            "-[",
            "Ljava/lang/Object;",
            "TR;>;)",
            "Lio/reactivex/b0<",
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
    const-string v0, "others is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "combiner is null"

    .line 8
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    new-instance v0, Lio/reactivex/internal/operators/observable/m4;

    .line 13
    invoke-direct {v0, p0, p1, p2}, Lio/reactivex/internal/operators/observable/m4;-><init>(Lio/reactivex/g0;[Lio/reactivex/g0;Lqb/o;)V

    .line 16
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final O(Lio/reactivex/g0;Ljava/util/concurrent/Callable;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<B:",
            "Ljava/lang/Object;",
            "U::",
            "Ljava/util/Collection<",
            "-TT;>;>(",
            "Lio/reactivex/g0<",
            "TB;>;",
            "Ljava/util/concurrent/Callable<",
            "TU;>;)",
            "Lio/reactivex/b0<",
            "TU;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "boundary is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "bufferSupplier is null"

    .line 8
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    new-instance v0, Lio/reactivex/internal/operators/observable/p;

    .line 13
    invoke-direct {v0, p0, p1, p2}, Lio/reactivex/internal/operators/observable/p;-><init>(Lio/reactivex/g0;Lio/reactivex/g0;Ljava/util/concurrent/Callable;)V

    .line 16
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final O0(Lqb/o;I)Lio/reactivex/c;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/i;",
            ">;I)",
            "Lio/reactivex/c;"
        }
    .end annotation

    .annotation runtime Lpb/d;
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
    const-string v0, "capacityHint"

    .line 8
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 11
    new-instance v0, Lio/reactivex/internal/operators/mixed/l;

    .line 13
    sget-object v1, Lio/reactivex/internal/util/j;->IMMEDIATE:Lio/reactivex/internal/util/j;

    .line 15
    invoke-direct {v0, p0, p1, v1, p2}, Lio/reactivex/internal/operators/mixed/l;-><init>(Lio/reactivex/b0;Lqb/o;Lio/reactivex/internal/util/j;I)V

    .line 18
    invoke-static {v0}, Lio/reactivex/plugins/a;->O(Lio/reactivex/c;)Lio/reactivex/c;

    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public final O1(Lqb/a;)Lio/reactivex/b0;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/a;",
            ")",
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
    const-string v0, "onFinally is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    invoke-static {}, Lio/reactivex/internal/functions/a;->h()Lqb/g;

    .line 9
    move-result-object v0

    .line 10
    invoke-static {}, Lio/reactivex/internal/functions/a;->h()Lqb/g;

    .line 13
    move-result-object v1

    .line 14
    sget-object v2, Lio/reactivex/internal/functions/a;->c:Lqb/a;

    .line 16
    invoke-direct {p0, v0, v1, v2, p1}, Lio/reactivex/b0;->U1(Lqb/g;Lqb/g;Lqb/a;Lqb/a;)Lio/reactivex/b0;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final O4(Lqb/d;)Lio/reactivex/b0;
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
    const-string v0, "predicate is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/u2;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/observable/u2;-><init>(Lio/reactivex/b0;Lqb/d;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final O5(Lqb/o;)Lio/reactivex/c;
    .locals 2
    .param p1    # Lqb/o;
        .annotation build Lpb/f;
        .end annotation
    .end param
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

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "mapper is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/mixed/o;

    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-direct {v0, p0, p1, v1}, Lio/reactivex/internal/operators/mixed/o;-><init>(Lio/reactivex/b0;Lqb/o;Z)V

    .line 12
    invoke-static {v0}, Lio/reactivex/plugins/a;->O(Lio/reactivex/c;)Lio/reactivex/c;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final P(Lio/reactivex/g0;Lqb/o;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<TOpening:",
            "Ljava/lang/Object;",
            "TClosing:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "+TTOpening;>;",
            "Lqb/o<",
            "-TTOpening;+",
            "Lio/reactivex/g0<",
            "+TTClosing;>;>;)",
            "Lio/reactivex/b0<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lio/reactivex/internal/util/b;->INSTANCE:Lio/reactivex/internal/util/b;

    .line 3
    invoke-virtual {p0, p1, p2, v0}, Lio/reactivex/b0;->Q(Lio/reactivex/g0;Lqb/o;Ljava/util/concurrent/Callable;)Lio/reactivex/b0;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final P0(Lqb/o;)Lio/reactivex/c;
    .locals 2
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

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x2

    .line 3
    invoke-virtual {p0, p1, v0, v1}, Lio/reactivex/b0;->R0(Lqb/o;ZI)Lio/reactivex/c;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final P1(Lqb/a;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/a;",
            ")",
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
    const-string v0, "onFinally is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/n0;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/observable/n0;-><init>(Lio/reactivex/g0;Lqb/a;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final P4(Lqb/r;)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/r<",
            "-",
            "Ljava/lang/Throwable;",
            ">;)",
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
    const-wide v0, 0x7fffffffffffffffL

    .line 6
    invoke-virtual {p0, v0, v1, p1}, Lio/reactivex/b0;->N4(JLqb/r;)Lio/reactivex/b0;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final P5(Lqb/o;)Lio/reactivex/b0;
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

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, p1, v0}, Lio/reactivex/b0;->Q5(Lqb/o;I)Lio/reactivex/b0;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final Q(Lio/reactivex/g0;Lqb/o;Ljava/util/concurrent/Callable;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<TOpening:",
            "Ljava/lang/Object;",
            "TClosing:",
            "Ljava/lang/Object;",
            "U::",
            "Ljava/util/Collection<",
            "-TT;>;>(",
            "Lio/reactivex/g0<",
            "+TTOpening;>;",
            "Lqb/o<",
            "-TTOpening;+",
            "Lio/reactivex/g0<",
            "+TTClosing;>;>;",
            "Ljava/util/concurrent/Callable<",
            "TU;>;)",
            "Lio/reactivex/b0<",
            "TU;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "openingIndicator is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "closingIndicator is null"

    .line 8
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "bufferSupplier is null"

    .line 13
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    new-instance v0, Lio/reactivex/internal/operators/observable/n;

    .line 18
    invoke-direct {v0, p0, p1, p2, p3}, Lio/reactivex/internal/operators/observable/n;-><init>(Lio/reactivex/g0;Lio/reactivex/g0;Lqb/o;Ljava/util/concurrent/Callable;)V

    .line 21
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method

.method public final Q0(Lqb/o;Z)Lio/reactivex/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/i;",
            ">;Z)",
            "Lio/reactivex/c;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, p1, p2, v0}, Lio/reactivex/b0;->R0(Lqb/o;ZI)Lio/reactivex/c;

    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public final Q1(Lqb/a;)Lio/reactivex/b0;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/a;",
            ")",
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
    invoke-static {}, Lio/reactivex/internal/functions/a;->h()Lqb/g;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lio/reactivex/internal/functions/a;->h()Lqb/g;

    .line 8
    move-result-object v1

    .line 9
    sget-object v2, Lio/reactivex/internal/functions/a;->c:Lqb/a;

    .line 11
    invoke-direct {p0, v0, v1, p1, v2}, Lio/reactivex/b0;->U1(Lqb/g;Lqb/g;Lqb/a;Lqb/a;)Lio/reactivex/b0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final Q4(Lqb/e;)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/e;",
            ")",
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
    invoke-virtual {p0, v0, v1, p1}, Lio/reactivex/b0;->N4(JLqb/r;)Lio/reactivex/b0;

    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public final Q5(Lqb/o;I)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/g0<",
            "+TR;>;>;I)",
            "Lio/reactivex/b0<",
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
    const-string v0, "mapper is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "bufferSize"

    .line 8
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 11
    instance-of v0, p0, Lrb/m;

    .line 13
    if-eqz v0, :cond_1

    .line 15
    move-object p2, p0

    .line 16
    check-cast p2, Lrb/m;

    .line 18
    invoke-interface {p2}, Lrb/m;->call()Ljava/lang/Object;

    .line 21
    move-result-object p2

    .line 22
    if-nez p2, :cond_0

    .line 24
    sget-object p1, Lio/reactivex/internal/operators/observable/t0;->a:Lio/reactivex/b0;

    .line 26
    invoke-static {p1}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 29
    move-result-object p1

    .line 30
    return-object p1

    .line 31
    :cond_0
    invoke-static {p2, p1}, Lio/reactivex/internal/operators/observable/z2;->a(Ljava/lang/Object;Lqb/o;)Lio/reactivex/b0;

    .line 34
    move-result-object p1

    .line 35
    return-object p1

    .line 36
    :cond_1
    new-instance v0, Lio/reactivex/internal/operators/observable/o3;

    .line 38
    const/4 v1, 0x1

    .line 39
    invoke-direct {v0, p0, p1, p2, v1}, Lio/reactivex/internal/operators/observable/o3;-><init>(Lio/reactivex/g0;Lqb/o;IZ)V

    .line 42
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 45
    move-result-object p1

    .line 46
    return-object p1
.end method

.method public final Q6()Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lio/reactivex/b0<",
            "Lio/reactivex/schedulers/d<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 3
    invoke-static {}, Lio/reactivex/schedulers/b;->a()Lio/reactivex/j0;

    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p0, v0, v1}, Lio/reactivex/b0;->T6(Ljava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/b0;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final R(Ljava/util/concurrent/Callable;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<B:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Lio/reactivex/g0<",
            "TB;>;>;)",
            "Lio/reactivex/b0<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lio/reactivex/internal/util/b;->INSTANCE:Lio/reactivex/internal/util/b;

    .line 3
    invoke-virtual {p0, p1, v0}, Lio/reactivex/b0;->S(Ljava/util/concurrent/Callable;Ljava/util/concurrent/Callable;)Lio/reactivex/b0;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final R0(Lqb/o;ZI)Lio/reactivex/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/i;",
            ">;ZI)",
            "Lio/reactivex/c;"
        }
    .end annotation

    .annotation runtime Lpb/d;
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
    const-string v0, "prefetch"

    .line 8
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 11
    new-instance v0, Lio/reactivex/internal/operators/mixed/l;

    .line 13
    if-eqz p2, :cond_0

    .line 15
    sget-object p2, Lio/reactivex/internal/util/j;->END:Lio/reactivex/internal/util/j;

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    sget-object p2, Lio/reactivex/internal/util/j;->BOUNDARY:Lio/reactivex/internal/util/j;

    .line 20
    :goto_0
    invoke-direct {v0, p0, p1, p2, p3}, Lio/reactivex/internal/operators/mixed/l;-><init>(Lio/reactivex/b0;Lqb/o;Lio/reactivex/internal/util/j;I)V

    .line 23
    invoke-static {v0}, Lio/reactivex/plugins/a;->O(Lio/reactivex/c;)Lio/reactivex/c;

    .line 26
    move-result-object p1

    .line 27
    return-object p1
.end method

.method public final R1(Lqb/a;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/a;",
            ")",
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
    invoke-static {}, Lio/reactivex/internal/functions/a;->h()Lqb/g;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0, p1}, Lio/reactivex/b0;->W1(Lqb/g;Lqb/a;)Lio/reactivex/b0;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final R4(Lqb/o;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/o<",
            "-",
            "Lio/reactivex/b0<",
            "Ljava/lang/Throwable;",
            ">;+",
            "Lio/reactivex/g0<",
            "*>;>;)",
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
    const-string v0, "handler is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/w2;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/observable/w2;-><init>(Lio/reactivex/g0;Lqb/o;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final R5(Lqb/o;)Lio/reactivex/b0;
    .locals 2
    .param p1    # Lqb/o;
        .annotation build Lpb/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/y<",
            "+TR;>;>;)",
            "Lio/reactivex/b0<",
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
    const-string v0, "mapper is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/mixed/p;

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, p1, v1}, Lio/reactivex/internal/operators/mixed/p;-><init>(Lio/reactivex/b0;Lqb/o;Z)V

    .line 12
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final R6(Lio/reactivex/j0;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/j0;",
            ")",
            "Lio/reactivex/b0<",
            "Lio/reactivex/schedulers/d<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 3
    invoke-virtual {p0, v0, p1}, Lio/reactivex/b0;->T6(Ljava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/b0;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final S(Ljava/util/concurrent/Callable;Ljava/util/concurrent/Callable;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<B:",
            "Ljava/lang/Object;",
            "U::",
            "Ljava/util/Collection<",
            "-TT;>;>(",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Lio/reactivex/g0<",
            "TB;>;>;",
            "Ljava/util/concurrent/Callable<",
            "TU;>;)",
            "Lio/reactivex/b0<",
            "TU;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "boundarySupplier is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "bufferSupplier is null"

    .line 8
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    new-instance v0, Lio/reactivex/internal/operators/observable/o;

    .line 13
    invoke-direct {v0, p0, p1, p2}, Lio/reactivex/internal/operators/observable/o;-><init>(Lio/reactivex/g0;Ljava/util/concurrent/Callable;Ljava/util/concurrent/Callable;)V

    .line 16
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final S0(Lqb/o;)Lio/reactivex/b0;
    .locals 2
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

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {p0, p1, v0, v1}, Lio/reactivex/b0;->T0(Lqb/o;IZ)Lio/reactivex/b0;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final S1(Lio/reactivex/i0;)Lio/reactivex/b0;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/i0<",
            "-TT;>;)",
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
    const-string v0, "observer is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    invoke-static {p1}, Lio/reactivex/internal/operators/observable/o1;->f(Lio/reactivex/i0;)Lqb/g;

    .line 9
    move-result-object v0

    .line 10
    invoke-static {p1}, Lio/reactivex/internal/operators/observable/o1;->e(Lio/reactivex/i0;)Lqb/g;

    .line 13
    move-result-object v1

    .line 14
    invoke-static {p1}, Lio/reactivex/internal/operators/observable/o1;->d(Lio/reactivex/i0;)Lqb/a;

    .line 17
    move-result-object p1

    .line 18
    sget-object v2, Lio/reactivex/internal/functions/a;->c:Lqb/a;

    .line 20
    invoke-direct {p0, v0, v1, p1, v2}, Lio/reactivex/b0;->U1(Lqb/g;Lqb/g;Lqb/a;Lqb/a;)Lio/reactivex/b0;

    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method

.method public final S4(Lio/reactivex/i0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/i0<",
            "-TT;>;)V"
        }
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "observer is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    instance-of v0, p1, Lio/reactivex/observers/l;

    .line 8
    if-eqz v0, :cond_0

    .line 10
    invoke-virtual {p0, p1}, Lio/reactivex/b0;->b(Lio/reactivex/i0;)V

    .line 13
    return-void

    .line 14
    :cond_0
    new-instance v0, Lio/reactivex/observers/l;

    .line 16
    invoke-direct {v0, p1}, Lio/reactivex/observers/l;-><init>(Lio/reactivex/i0;)V

    .line 19
    invoke-virtual {p0, v0}, Lio/reactivex/b0;->b(Lio/reactivex/i0;)V

    .line 22
    return-void
.end method

.method public final S5(Lqb/o;)Lio/reactivex/b0;
    .locals 2
    .param p1    # Lqb/o;
        .annotation build Lpb/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/y<",
            "+TR;>;>;)",
            "Lio/reactivex/b0<",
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
    const-string v0, "mapper is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/mixed/p;

    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-direct {v0, p0, p1, v1}, Lio/reactivex/internal/operators/mixed/p;-><init>(Lio/reactivex/b0;Lqb/o;Z)V

    .line 12
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final S6(Ljava/util/concurrent/TimeUnit;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lio/reactivex/b0<",
            "Lio/reactivex/schedulers/d<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lio/reactivex/schedulers/b;->a()Lio/reactivex/j0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1, v0}, Lio/reactivex/b0;->T6(Ljava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/b0;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final T0(Lqb/o;IZ)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/g0<",
            "+TR;>;>;IZ)",
            "Lio/reactivex/b0<",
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
    const-string v0, "mapper is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "prefetch"

    .line 8
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 11
    instance-of v0, p0, Lrb/m;

    .line 13
    if-eqz v0, :cond_1

    .line 15
    move-object p2, p0

    .line 16
    check-cast p2, Lrb/m;

    .line 18
    invoke-interface {p2}, Lrb/m;->call()Ljava/lang/Object;

    .line 21
    move-result-object p2

    .line 22
    if-nez p2, :cond_0

    .line 24
    sget-object p1, Lio/reactivex/internal/operators/observable/t0;->a:Lio/reactivex/b0;

    .line 26
    invoke-static {p1}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 29
    move-result-object p1

    .line 30
    return-object p1

    .line 31
    :cond_0
    invoke-static {p2, p1}, Lio/reactivex/internal/operators/observable/z2;->a(Ljava/lang/Object;Lqb/o;)Lio/reactivex/b0;

    .line 34
    move-result-object p1

    .line 35
    return-object p1

    .line 36
    :cond_1
    new-instance v0, Lio/reactivex/internal/operators/observable/v;

    .line 38
    if-eqz p3, :cond_2

    .line 40
    sget-object p3, Lio/reactivex/internal/util/j;->END:Lio/reactivex/internal/util/j;

    .line 42
    goto :goto_0

    .line 43
    :cond_2
    sget-object p3, Lio/reactivex/internal/util/j;->BOUNDARY:Lio/reactivex/internal/util/j;

    .line 45
    :goto_0
    invoke-direct {v0, p0, p1, p2, p3}, Lio/reactivex/internal/operators/observable/v;-><init>(Lio/reactivex/g0;Lqb/o;ILio/reactivex/internal/util/j;)V

    .line 48
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 51
    move-result-object p1

    .line 52
    return-object p1
.end method

.method public final T1(Lqb/g;)Lio/reactivex/b0;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/g<",
            "-",
            "Lio/reactivex/a0<",
            "TT;>;>;)",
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
    const-string v0, "onNotification is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    invoke-static {p1}, Lio/reactivex/internal/functions/a;->t(Lqb/g;)Lqb/g;

    .line 9
    move-result-object v0

    .line 10
    invoke-static {p1}, Lio/reactivex/internal/functions/a;->s(Lqb/g;)Lqb/g;

    .line 13
    move-result-object v1

    .line 14
    invoke-static {p1}, Lio/reactivex/internal/functions/a;->r(Lqb/g;)Lqb/a;

    .line 17
    move-result-object p1

    .line 18
    sget-object v2, Lio/reactivex/internal/functions/a;->c:Lqb/a;

    .line 20
    invoke-direct {p0, v0, v1, p1, v2}, Lio/reactivex/b0;->U1(Lqb/g;Lqb/g;Lqb/a;Lqb/a;)Lio/reactivex/b0;

    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method

.method public final T4(JLjava/util/concurrent/TimeUnit;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lio/reactivex/b0<",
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

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1, p2, p3, v0}, Lio/reactivex/b0;->U4(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/b0;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final T5(Lqb/o;)Lio/reactivex/b0;
    .locals 2
    .param p1    # Lqb/o;
        .annotation build Lpb/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/q0<",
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
    new-instance v0, Lio/reactivex/internal/operators/mixed/q;

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, p1, v1}, Lio/reactivex/internal/operators/mixed/q;-><init>(Lio/reactivex/b0;Lqb/o;Z)V

    .line 12
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final T6(Ljava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            ")",
            "Lio/reactivex/b0<",
            "Lio/reactivex/schedulers/d<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "unit is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "scheduler is null"

    .line 8
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    invoke-static {p1, p2}, Lio/reactivex/internal/functions/a;->w(Ljava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lqb/o;

    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0, p1}, Lio/reactivex/b0;->z3(Lqb/o;)Lio/reactivex/b0;

    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public final U()Lio/reactivex/b0;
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
    const/16 v0, 0x10

    .line 3
    invoke-virtual {p0, v0}, Lio/reactivex/b0;->V(I)Lio/reactivex/b0;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final U0(Lqb/o;)Lio/reactivex/b0;
    .locals 2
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

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 4
    move-result v0

    .line 5
    const v1, 0x7fffffff

    .line 8
    invoke-virtual {p0, p1, v1, v0}, Lio/reactivex/b0;->V0(Lqb/o;II)Lio/reactivex/b0;

    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public final U4(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/b0;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            ")",
            "Lio/reactivex/b0<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 1
    const-string v0, "unit is null"

    .line 3
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "scheduler is null"

    .line 8
    invoke-static {p4, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    new-instance v1, Lio/reactivex/internal/operators/observable/x2;

    .line 13
    const/4 v7, 0x0

    .line 14
    move-object v2, p0

    .line 15
    move-wide v3, p1

    .line 16
    move-object v5, p3

    .line 17
    move-object v6, p4

    .line 18
    invoke-direct/range {v1 .. v7}, Lio/reactivex/internal/operators/observable/x2;-><init>(Lio/reactivex/g0;JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;Z)V

    .line 21
    invoke-static {v1}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method

.method public final U5(Lqb/o;)Lio/reactivex/b0;
    .locals 2
    .param p1    # Lqb/o;
        .annotation build Lpb/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/q0<",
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
    new-instance v0, Lio/reactivex/internal/operators/mixed/q;

    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-direct {v0, p0, p1, v1}, Lio/reactivex/internal/operators/mixed/q;-><init>(Lio/reactivex/b0;Lqb/o;Z)V

    .line 12
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final U6(Lqb/o;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-",
            "Lio/reactivex/b0<",
            "TT;>;TR;>;)TR;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    :try_start_0
    const-string v0, "converter is null"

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

.method public final V(I)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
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
    const-string v0, "initialCapacity"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/r;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/observable/r;-><init>(Lio/reactivex/b0;I)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final V0(Lqb/o;II)Lio/reactivex/b0;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/g0<",
            "+TR;>;>;II)",
            "Lio/reactivex/b0<",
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
    const-string v0, "mapper is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "maxConcurrency"

    .line 8
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 11
    const-string v0, "prefetch"

    .line 13
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 16
    new-instance v1, Lio/reactivex/internal/operators/observable/w;

    .line 18
    sget-object v4, Lio/reactivex/internal/util/j;->IMMEDIATE:Lio/reactivex/internal/util/j;

    .line 20
    move-object v2, p0

    .line 21
    move-object v3, p1

    .line 22
    move v5, p2

    .line 23
    move v6, p3

    .line 24
    invoke-direct/range {v1 .. v6}, Lio/reactivex/internal/operators/observable/w;-><init>(Lio/reactivex/g0;Lqb/o;Lio/reactivex/internal/util/j;II)V

    .line 27
    invoke-static {v1}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 30
    move-result-object p1

    .line 31
    return-object p1
.end method

.method public final V1(Lqb/g;)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/g<",
            "-",
            "Ljava/lang/Throwable;",
            ">;)",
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
    invoke-static {}, Lio/reactivex/internal/functions/a;->h()Lqb/g;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lio/reactivex/internal/functions/a;->c:Lqb/a;

    .line 7
    invoke-direct {p0, v0, p1, v1, v1}, Lio/reactivex/b0;->U1(Lqb/g;Lqb/g;Lqb/a;Lqb/a;)Lio/reactivex/b0;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final V2(Lqb/o;)Lio/reactivex/b0;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+TK;>;)",
            "Lio/reactivex/b0<",
            "Lio/reactivex/observables/b<",
            "TK;TT;>;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lio/reactivex/internal/functions/a;->k()Lqb/o;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-virtual {p0, p1, v0, v2, v1}, Lio/reactivex/b0;->Y2(Lqb/o;Lqb/o;ZI)Lio/reactivex/b0;

    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final V3(Lio/reactivex/i;)Lio/reactivex/b0;
    .locals 1
    .param p1    # Lio/reactivex/i;
        .annotation build Lpb/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/i;",
            ")",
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
    const-string v0, "other is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/z1;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/observable/z1;-><init>(Lio/reactivex/b0;Lio/reactivex/i;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final V4(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;Z)Lio/reactivex/b0;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            "Z)",
            "Lio/reactivex/b0<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 1
    const-string v0, "unit is null"

    .line 3
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "scheduler is null"

    .line 8
    invoke-static {p4, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    new-instance v1, Lio/reactivex/internal/operators/observable/x2;

    .line 13
    move-object v2, p0

    .line 14
    move-wide v3, p1

    .line 15
    move-object v5, p3

    .line 16
    move-object v6, p4

    .line 17
    move v7, p5

    .line 18
    invoke-direct/range {v1 .. v7}, Lio/reactivex/internal/operators/observable/x2;-><init>(Lio/reactivex/g0;JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;Z)V

    .line 21
    invoke-static {v1}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method

.method public final V6(Lio/reactivex/b;)Lio/reactivex/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/b;",
            ")",
            "Lio/reactivex/l<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->SPECIAL:Lpb/a;
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/flowable/l1;

    .line 3
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/flowable/l1;-><init>(Lio/reactivex/b0;)V

    .line 6
    sget-object v1, Lio/reactivex/b0$a;->a:[I

    .line 8
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 11
    move-result p1

    .line 12
    aget p1, v1, p1

    .line 14
    const/4 v1, 0x1

    .line 15
    if-eq p1, v1, :cond_3

    .line 17
    const/4 v1, 0x2

    .line 18
    if-eq p1, v1, :cond_2

    .line 20
    const/4 v1, 0x3

    .line 21
    if-eq p1, v1, :cond_1

    .line 23
    const/4 v1, 0x4

    .line 24
    if-eq p1, v1, :cond_0

    .line 26
    invoke-virtual {v0}, Lio/reactivex/l;->onBackpressureBuffer()Lio/reactivex/l;

    .line 29
    move-result-object p1

    .line 30
    return-object p1

    .line 31
    :cond_0
    new-instance p1, Lio/reactivex/internal/operators/flowable/o2;

    .line 33
    invoke-direct {p1, v0}, Lio/reactivex/internal/operators/flowable/o2;-><init>(Lio/reactivex/l;)V

    .line 36
    invoke-static {p1}, Lio/reactivex/plugins/a;->P(Lio/reactivex/l;)Lio/reactivex/l;

    .line 39
    move-result-object p1

    .line 40
    return-object p1

    .line 41
    :cond_1
    return-object v0

    .line 42
    :cond_2
    invoke-virtual {v0}, Lio/reactivex/l;->onBackpressureLatest()Lio/reactivex/l;

    .line 45
    move-result-object p1

    .line 46
    return-object p1

    .line 47
    :cond_3
    invoke-virtual {v0}, Lio/reactivex/l;->onBackpressureDrop()Lio/reactivex/l;

    .line 50
    move-result-object p1

    .line 51
    return-object p1
.end method

.method public final W(Ljava/lang/Class;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TU;>;)",
            "Lio/reactivex/b0<",
            "TU;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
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
    invoke-virtual {p0, p1}, Lio/reactivex/b0;->z3(Lqb/o;)Lio/reactivex/b0;

    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final W0(Lqb/o;IIZ)Lio/reactivex/b0;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/g0<",
            "+TR;>;>;IIZ)",
            "Lio/reactivex/b0<",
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
    const-string v0, "mapper is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "maxConcurrency"

    .line 8
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 11
    const-string v0, "prefetch"

    .line 13
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 16
    new-instance v1, Lio/reactivex/internal/operators/observable/w;

    .line 18
    if-eqz p4, :cond_0

    .line 20
    sget-object p4, Lio/reactivex/internal/util/j;->END:Lio/reactivex/internal/util/j;

    .line 22
    :goto_0
    move-object v2, p0

    .line 23
    move-object v3, p1

    .line 24
    move v5, p2

    .line 25
    move v6, p3

    .line 26
    move-object v4, p4

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    sget-object p4, Lio/reactivex/internal/util/j;->BOUNDARY:Lio/reactivex/internal/util/j;

    .line 30
    goto :goto_0

    .line 31
    :goto_1
    invoke-direct/range {v1 .. v6}, Lio/reactivex/internal/operators/observable/w;-><init>(Lio/reactivex/g0;Lqb/o;Lio/reactivex/internal/util/j;II)V

    .line 34
    invoke-static {v1}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 37
    move-result-object p1

    .line 38
    return-object p1
.end method

.method public final W1(Lqb/g;Lqb/a;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/g<",
            "-",
            "Lio/reactivex/disposables/c;",
            ">;",
            "Lqb/a;",
            ")",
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
    const-string v0, "onSubscribe is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "onDispose is null"

    .line 8
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    new-instance v0, Lio/reactivex/internal/operators/observable/p0;

    .line 13
    invoke-direct {v0, p0, p1, p2}, Lio/reactivex/internal/operators/observable/p0;-><init>(Lio/reactivex/b0;Lqb/g;Lqb/a;)V

    .line 16
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final W2(Lqb/o;Lqb/o;)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+TK;>;",
            "Lqb/o<",
            "-TT;+TV;>;)",
            "Lio/reactivex/b0<",
            "Lio/reactivex/observables/b<",
            "TK;TV;>;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {p0, p1, p2, v1, v0}, Lio/reactivex/b0;->Y2(Lqb/o;Lqb/o;ZI)Lio/reactivex/b0;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final W3(Lio/reactivex/y;)Lio/reactivex/b0;
    .locals 1
    .param p1    # Lio/reactivex/y;
        .annotation build Lpb/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/y<",
            "+TT;>;)",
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
    const-string v0, "other is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/a2;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/observable/a2;-><init>(Lio/reactivex/b0;Lio/reactivex/y;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final W4(JLjava/util/concurrent/TimeUnit;Z)Lio/reactivex/b0;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Z)",
            "Lio/reactivex/b0<",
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

    .line 4
    move-result-object v4

    .line 5
    move-object v0, p0

    .line 6
    move-wide v1, p1

    .line 7
    move-object v3, p3

    .line 8
    move v5, p4

    .line 9
    invoke-virtual/range {v0 .. v5}, Lio/reactivex/b0;->V4(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;Z)Lio/reactivex/b0;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final W6()Ljava/util/concurrent/Future;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/concurrent/Future<",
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
    new-instance v0, Lio/reactivex/internal/observers/q;

    .line 3
    invoke-direct {v0}, Lio/reactivex/internal/observers/q;-><init>()V

    .line 6
    invoke-virtual {p0, v0}, Lio/reactivex/b0;->b(Lio/reactivex/i0;)V

    .line 9
    return-object v0
.end method

.method public final X(Ljava/util/concurrent/Callable;Lqb/b;)Lio/reactivex/k0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "+TU;>;",
            "Lqb/b<",
            "-TU;-TT;>;)",
            "Lio/reactivex/k0<",
            "TU;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "initialValueSupplier is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "collector is null"

    .line 8
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    new-instance v0, Lio/reactivex/internal/operators/observable/t;

    .line 13
    invoke-direct {v0, p0, p1, p2}, Lio/reactivex/internal/operators/observable/t;-><init>(Lio/reactivex/g0;Ljava/util/concurrent/Callable;Lqb/b;)V

    .line 16
    invoke-static {v0}, Lio/reactivex/plugins/a;->S(Lio/reactivex/k0;)Lio/reactivex/k0;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final X0(Lqb/o;Z)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/g0<",
            "+TR;>;>;Z)",
            "Lio/reactivex/b0<",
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
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 4
    move-result v0

    .line 5
    const v1, 0x7fffffff

    .line 8
    invoke-virtual {p0, p1, v1, v0, p2}, Lio/reactivex/b0;->W0(Lqb/o;IIZ)Lio/reactivex/b0;

    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public final X1(Lqb/g;)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/g<",
            "-TT;>;)",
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
    invoke-static {}, Lio/reactivex/internal/functions/a;->h()Lqb/g;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lio/reactivex/internal/functions/a;->c:Lqb/a;

    .line 7
    invoke-direct {p0, p1, v0, v1, v1}, Lio/reactivex/b0;->U1(Lqb/g;Lqb/g;Lqb/a;Lqb/a;)Lio/reactivex/b0;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final X2(Lqb/o;Lqb/o;Z)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+TK;>;",
            "Lqb/o<",
            "-TT;+TV;>;Z)",
            "Lio/reactivex/b0<",
            "Lio/reactivex/observables/b<",
            "TK;TV;>;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, p1, p2, p3, v0}, Lio/reactivex/b0;->Y2(Lqb/o;Lqb/o;ZI)Lio/reactivex/b0;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final X3(Lio/reactivex/g0;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/g0<",
            "+TT;>;)",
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
    const-string v0, "other is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    invoke-static {p0, p1}, Lio/reactivex/b0;->D3(Lio/reactivex/g0;Lio/reactivex/g0;)Lio/reactivex/b0;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final X4(Lio/reactivex/g0;)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "TU;>;)",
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
    const-string v0, "sampler is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/y2;

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, p1, v1}, Lio/reactivex/internal/operators/observable/y2;-><init>(Lio/reactivex/g0;Lio/reactivex/g0;Z)V

    .line 12
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final X6()Lio/reactivex/k0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lio/reactivex/k0<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x10

    .line 3
    invoke-virtual {p0, v0}, Lio/reactivex/b0;->Y6(I)Lio/reactivex/k0;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final Y(Ljava/lang/Object;Lqb/b;)Lio/reactivex/k0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(TU;",
            "Lqb/b<",
            "-TU;-TT;>;)",
            "Lio/reactivex/k0<",
            "TU;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "initialValue is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    invoke-static {p1}, Lio/reactivex/internal/functions/a;->m(Ljava/lang/Object;)Ljava/util/concurrent/Callable;

    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1, p2}, Lio/reactivex/b0;->X(Ljava/util/concurrent/Callable;Lqb/b;)Lio/reactivex/k0;

    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final Y0(Lqb/o;)Lio/reactivex/b0;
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

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "mapper is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/b1;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/observable/b1;-><init>(Lio/reactivex/g0;Lqb/o;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final Y1(Lqb/g;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/g<",
            "-",
            "Lio/reactivex/disposables/c;",
            ">;)",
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
    sget-object v0, Lio/reactivex/internal/functions/a;->c:Lqb/a;

    .line 3
    invoke-virtual {p0, p1, v0}, Lio/reactivex/b0;->W1(Lqb/g;Lqb/a;)Lio/reactivex/b0;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final Y2(Lqb/o;Lqb/o;ZI)Lio/reactivex/b0;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+TK;>;",
            "Lqb/o<",
            "-TT;+TV;>;ZI)",
            "Lio/reactivex/b0<",
            "Lio/reactivex/observables/b<",
            "TK;TV;>;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "keySelector is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "valueSelector is null"

    .line 8
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "bufferSize"

    .line 13
    invoke-static {p4, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 16
    new-instance v1, Lio/reactivex/internal/operators/observable/j1;

    .line 18
    move-object v2, p0

    .line 19
    move-object v3, p1

    .line 20
    move-object v4, p2

    .line 21
    move v6, p3

    .line 22
    move v5, p4

    .line 23
    invoke-direct/range {v1 .. v6}, Lio/reactivex/internal/operators/observable/j1;-><init>(Lio/reactivex/g0;Lqb/o;Lqb/o;IZ)V

    .line 26
    invoke-static {v1}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method

.method public final Y3(Lio/reactivex/q0;)Lio/reactivex/b0;
    .locals 1
    .param p1    # Lio/reactivex/q0;
        .annotation build Lpb/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/q0<",
            "+TT;>;)",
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
    const-string v0, "other is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/b2;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/observable/b2;-><init>(Lio/reactivex/b0;Lio/reactivex/q0;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final Y4(Lio/reactivex/g0;Z)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "TU;>;Z)",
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
    const-string v0, "sampler is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/y2;

    .line 8
    invoke-direct {v0, p0, p1, p2}, Lio/reactivex/internal/operators/observable/y2;-><init>(Lio/reactivex/g0;Lio/reactivex/g0;Z)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final Y6(I)Lio/reactivex/k0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lio/reactivex/k0<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "capacityHint"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/d4;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/observable/d4;-><init>(Lio/reactivex/g0;I)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->S(Lio/reactivex/k0;)Lio/reactivex/k0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final Z0(Lqb/o;I)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+",
            "Ljava/lang/Iterable<",
            "+TU;>;>;I)",
            "Lio/reactivex/b0<",
            "TU;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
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
    const-string v0, "prefetch"

    .line 8
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 11
    invoke-static {p1}, Lio/reactivex/internal/operators/observable/o1;->a(Lqb/o;)Lqb/o;

    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0, p1, p2}, Lio/reactivex/b0;->M0(Lqb/o;I)Lio/reactivex/b0;

    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public final Z1(Lqb/a;)Lio/reactivex/b0;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/a;",
            ")",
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
    const-string v0, "onTerminate is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    invoke-static {}, Lio/reactivex/internal/functions/a;->h()Lqb/g;

    .line 9
    move-result-object v0

    .line 10
    invoke-static {p1}, Lio/reactivex/internal/functions/a;->a(Lqb/a;)Lqb/g;

    .line 13
    move-result-object v1

    .line 14
    sget-object v2, Lio/reactivex/internal/functions/a;->c:Lqb/a;

    .line 16
    invoke-direct {p0, v0, v1, p1, v2}, Lio/reactivex/b0;->U1(Lqb/g;Lqb/g;Lqb/a;Lqb/a;)Lio/reactivex/b0;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final Z2(Lqb/o;Z)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+TK;>;Z)",
            "Lio/reactivex/b0<",
            "Lio/reactivex/observables/b<",
            "TK;TT;>;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lio/reactivex/internal/functions/a;->k()Lqb/o;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 8
    move-result v1

    .line 9
    invoke-virtual {p0, p1, v0, p2, v1}, Lio/reactivex/b0;->Y2(Lqb/o;Lqb/o;ZI)Lio/reactivex/b0;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final Z4(Ljava/lang/Object;Lqb/c;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(TR;",
            "Lqb/c<",
            "TR;-TT;TR;>;)",
            "Lio/reactivex/b0<",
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
    const-string v0, "initialValue is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    invoke-static {p1}, Lio/reactivex/internal/functions/a;->m(Ljava/lang/Object;)Ljava/util/concurrent/Callable;

    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1, p2}, Lio/reactivex/b0;->b5(Ljava/util/concurrent/Callable;Lqb/c;)Lio/reactivex/b0;

    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final Z5(J)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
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
    const-wide/16 v0, 0x0

    .line 3
    cmp-long v0, p1, v0

    .line 5
    if-ltz v0, :cond_0

    .line 7
    new-instance v0, Lio/reactivex/internal/operators/observable/p3;

    .line 9
    invoke-direct {v0, p0, p1, p2}, Lio/reactivex/internal/operators/observable/p3;-><init>(Lio/reactivex/g0;J)V

    .line 12
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 15
    move-result-object p1

    .line 16
    return-object p1

    .line 17
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 19
    const-string v1, "count >= 0 required but it was "

    .line 21
    invoke-static {v1, p1, p2}, Landroidx/camera/camera2/internal/u;->a(Ljava/lang/String;J)Ljava/lang/String;

    .line 24
    move-result-object p1

    .line 25
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 28
    throw v0
.end method

.method public final Z6(Ljava/util/concurrent/Callable;)Lio/reactivex/k0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U::",
            "Ljava/util/Collection<",
            "-TT;>;>(",
            "Ljava/util/concurrent/Callable<",
            "TU;>;)",
            "Lio/reactivex/k0<",
            "TU;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "collectionSupplier is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/d4;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/observable/d4;-><init>(Lio/reactivex/g0;Ljava/util/concurrent/Callable;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->S(Lio/reactivex/k0;)Lio/reactivex/k0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final a1(Lqb/o;)Lio/reactivex/b0;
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
            "Lio/reactivex/b0<",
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
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, p1, v0}, Lio/reactivex/b0;->b1(Lqb/o;I)Lio/reactivex/b0;

    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public final a2(J)Lio/reactivex/s;
    .locals 2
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
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    cmp-long v0, p1, v0

    .line 5
    if-ltz v0, :cond_0

    .line 7
    new-instance v0, Lio/reactivex/internal/operators/observable/r0;

    .line 9
    invoke-direct {v0, p0, p1, p2}, Lio/reactivex/internal/operators/observable/r0;-><init>(Lio/reactivex/g0;J)V

    .line 12
    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    .line 15
    move-result-object p1

    .line 16
    return-object p1

    .line 17
    :cond_0
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    .line 19
    const-string v1, "index >= 0 required but it was "

    .line 21
    invoke-static {v1, p1, p2}, Landroidx/camera/camera2/internal/u;->a(Ljava/lang/String;J)Ljava/lang/String;

    .line 24
    move-result-object p1

    .line 25
    invoke-direct {v0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 28
    throw v0
.end method

.method public final a3(Lio/reactivex/g0;Lqb/o;Lqb/o;Lqb/c;)Lio/reactivex/b0;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<TRight:",
            "Ljava/lang/Object;",
            "T",
            "LeftEnd:Ljava/lang/Object;",
            "TRightEnd:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "+TTRight;>;",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/g0<",
            "TT",
            "LeftEnd;",
            ">;>;",
            "Lqb/o<",
            "-TTRight;+",
            "Lio/reactivex/g0<",
            "TTRightEnd;>;>;",
            "Lqb/c<",
            "-TT;-",
            "Lio/reactivex/b0<",
            "TTRight;>;+TR;>;)",
            "Lio/reactivex/b0<",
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
    const-string v0, "other is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "leftEnd is null"

    .line 8
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "rightEnd is null"

    .line 13
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    const-string v0, "resultSelector is null"

    .line 18
    invoke-static {p4, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 21
    new-instance v1, Lio/reactivex/internal/operators/observable/k1;

    .line 23
    move-object v2, p0

    .line 24
    move-object v3, p1

    .line 25
    move-object v4, p2

    .line 26
    move-object v5, p3

    .line 27
    move-object v6, p4

    .line 28
    invoke-direct/range {v1 .. v6}, Lio/reactivex/internal/operators/observable/k1;-><init>(Lio/reactivex/g0;Lio/reactivex/g0;Lqb/o;Lqb/o;Lqb/c;)V

    .line 31
    invoke-static {v1}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 34
    move-result-object p1

    .line 35
    return-object p1
.end method

.method public final a4(Lio/reactivex/j0;)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/j0;",
            ")",
            "Lio/reactivex/b0<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {p0, p1, v1, v0}, Lio/reactivex/b0;->c4(Lio/reactivex/j0;ZI)Lio/reactivex/b0;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final a5(Lqb/c;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/c<",
            "TT;TT;TT;>;)",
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
    const-string v0, "accumulator is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/a3;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/observable/a3;-><init>(Lio/reactivex/g0;Lqb/c;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final a6(JLjava/util/concurrent/TimeUnit;)Lio/reactivex/b0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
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
    invoke-static {p1, p2, p3}, Lio/reactivex/b0;->O6(JLjava/util/concurrent/TimeUnit;)Lio/reactivex/b0;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lio/reactivex/b0;->l6(Lio/reactivex/g0;)Lio/reactivex/b0;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final a7(Lqb/o;)Lio/reactivex/k0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+TK;>;)",
            "Lio/reactivex/k0<",
            "Ljava/util/Map<",
            "TK;TT;>;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "keySelector is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    sget-object v0, Lio/reactivex/internal/util/m;->INSTANCE:Lio/reactivex/internal/util/m;

    .line 8
    invoke-static {p1}, Lio/reactivex/internal/functions/a;->F(Lqb/o;)Lqb/b;

    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p0, v0, p1}, Lio/reactivex/b0;->X(Ljava/util/concurrent/Callable;Lqb/b;)Lio/reactivex/k0;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final b(Lio/reactivex/i0;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/i0<",
            "-TT;>;)V"
        }
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "observer is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    :try_start_0
    invoke-static {p0, p1}, Lio/reactivex/plugins/a;->f0(Lio/reactivex/b0;Lio/reactivex/i0;)Lio/reactivex/i0;

    .line 9
    move-result-object p1

    .line 10
    const-string v0, "The RxJavaPlugins.onSubscribe hook returned a null Observer. Please change the handler provided to RxJavaPlugins.setOnObservableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins"

    .line 12
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 15
    invoke-virtual {p0, p1}, Lio/reactivex/b0;->H5(Lio/reactivex/i0;)V
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    return-void

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    goto :goto_0

    .line 21
    :catch_0
    move-exception p1

    .line 22
    goto :goto_1

    .line 23
    :goto_0
    invoke-static {p1}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 26
    invoke-static {p1}, Lio/reactivex/plugins/a;->Y(Ljava/lang/Throwable;)V

    .line 29
    new-instance v0, Ljava/lang/NullPointerException;

    .line 31
    const-string v1, "Actually not, but can\'t throw other exceptions due to RS"

    .line 33
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 36
    invoke-virtual {v0, p1}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 39
    throw v0

    .line 40
    :goto_1
    throw p1
.end method

.method public final b1(Lqb/o;I)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/y<",
            "+TR;>;>;I)",
            "Lio/reactivex/b0<",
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
    const-string v0, "mapper is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "prefetch"

    .line 8
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 11
    new-instance v0, Lio/reactivex/internal/operators/mixed/m;

    .line 13
    sget-object v1, Lio/reactivex/internal/util/j;->IMMEDIATE:Lio/reactivex/internal/util/j;

    .line 15
    invoke-direct {v0, p0, p1, v1, p2}, Lio/reactivex/internal/operators/mixed/m;-><init>(Lio/reactivex/b0;Lqb/o;Lio/reactivex/internal/util/j;I)V

    .line 18
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public final b2(JLjava/lang/Object;)Lio/reactivex/k0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JTT;)",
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
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    cmp-long v0, p1, v0

    .line 5
    if-ltz v0, :cond_0

    .line 7
    const-string v0, "defaultItem is null"

    .line 9
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    new-instance v0, Lio/reactivex/internal/operators/observable/s0;

    .line 14
    invoke-direct {v0, p0, p1, p2, p3}, Lio/reactivex/internal/operators/observable/s0;-><init>(Lio/reactivex/g0;JLjava/lang/Object;)V

    .line 17
    invoke-static {v0}, Lio/reactivex/plugins/a;->S(Lio/reactivex/k0;)Lio/reactivex/k0;

    .line 20
    move-result-object p1

    .line 21
    return-object p1

    .line 22
    :cond_0
    new-instance p3, Ljava/lang/IndexOutOfBoundsException;

    .line 24
    const-string v0, "index >= 0 required but it was "

    .line 26
    invoke-static {v0, p1, p2}, Landroidx/camera/camera2/internal/u;->a(Ljava/lang/String;J)Ljava/lang/String;

    .line 29
    move-result-object p1

    .line 30
    invoke-direct {p3, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 33
    throw p3
.end method

.method public final b3()Lio/reactivex/b0;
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
    new-instance v0, Lio/reactivex/internal/operators/observable/l1;

    .line 3
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/observable/l1;-><init>(Lio/reactivex/g0;)V

    .line 6
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final b4(Lio/reactivex/j0;Z)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/j0;",
            "Z)",
            "Lio/reactivex/b0<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, p1, p2, v0}, Lio/reactivex/b0;->c4(Lio/reactivex/j0;ZI)Lio/reactivex/b0;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final b5(Ljava/util/concurrent/Callable;Lqb/c;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "TR;>;",
            "Lqb/c<",
            "TR;-TT;TR;>;)",
            "Lio/reactivex/b0<",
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
    const-string v0, "seedSupplier is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "accumulator is null"

    .line 8
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    new-instance v0, Lio/reactivex/internal/operators/observable/b3;

    .line 13
    invoke-direct {v0, p0, p1, p2}, Lio/reactivex/internal/operators/observable/b3;-><init>(Lio/reactivex/g0;Ljava/util/concurrent/Callable;Lqb/c;)V

    .line 16
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final b6(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/b0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            ")",
            "Lio/reactivex/b0<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 1
    invoke-static {p1, p2, p3, p4}, Lio/reactivex/b0;->P6(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/b0;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lio/reactivex/b0;->l6(Lio/reactivex/g0;)Lio/reactivex/b0;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final b7(Lqb/o;Lqb/o;)Lio/reactivex/k0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+TK;>;",
            "Lqb/o<",
            "-TT;+TV;>;)",
            "Lio/reactivex/k0<",
            "Ljava/util/Map<",
            "TK;TV;>;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "keySelector is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "valueSelector is null"

    .line 8
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    sget-object v0, Lio/reactivex/internal/util/m;->INSTANCE:Lio/reactivex/internal/util/m;

    .line 13
    invoke-static {p1, p2}, Lio/reactivex/internal/functions/a;->G(Lqb/o;Lqb/o;)Lqb/b;

    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p0, v0, p1}, Lio/reactivex/b0;->X(Ljava/util/concurrent/Callable;Lqb/b;)Lio/reactivex/k0;

    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method

.method public final c1(Lqb/o;)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/y<",
            "+TR;>;>;)",
            "Lio/reactivex/b0<",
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
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x2

    .line 3
    invoke-virtual {p0, p1, v0, v1}, Lio/reactivex/b0;->e1(Lqb/o;ZI)Lio/reactivex/b0;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final c2(J)Lio/reactivex/k0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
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
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    cmp-long v0, p1, v0

    .line 5
    if-ltz v0, :cond_0

    .line 7
    new-instance v0, Lio/reactivex/internal/operators/observable/s0;

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-direct {v0, p0, p1, p2, v1}, Lio/reactivex/internal/operators/observable/s0;-><init>(Lio/reactivex/g0;JLjava/lang/Object;)V

    .line 13
    invoke-static {v0}, Lio/reactivex/plugins/a;->S(Lio/reactivex/k0;)Lio/reactivex/k0;

    .line 16
    move-result-object p1

    .line 17
    return-object p1

    .line 18
    :cond_0
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    .line 20
    const-string v1, "index >= 0 required but it was "

    .line 22
    invoke-static {v1, p1, p2}, Landroidx/camera/camera2/internal/u;->a(Ljava/lang/String;J)Ljava/lang/String;

    .line 25
    move-result-object p1

    .line 26
    invoke-direct {v0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 29
    throw v0
.end method

.method public final c3()Lio/reactivex/c;
    .locals 1
    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/observable/n1;

    .line 3
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/observable/n1;-><init>(Lio/reactivex/g0;)V

    .line 6
    invoke-static {v0}, Lio/reactivex/plugins/a;->O(Lio/reactivex/c;)Lio/reactivex/c;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final c4(Lio/reactivex/j0;ZI)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/j0;",
            "ZI)",
            "Lio/reactivex/b0<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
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
    const-string v0, "bufferSize"

    .line 8
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 11
    new-instance v0, Lio/reactivex/internal/operators/observable/d2;

    .line 13
    invoke-direct {v0, p0, p1, p2, p3}, Lio/reactivex/internal/operators/observable/d2;-><init>(Lio/reactivex/g0;Lio/reactivex/j0;ZI)V

    .line 16
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final c6(I)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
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
    if-ltz p1, :cond_2

    .line 3
    if-nez p1, :cond_0

    .line 5
    new-instance p1, Lio/reactivex/internal/operators/observable/m1;

    .line 7
    invoke-direct {p1, p0}, Lio/reactivex/internal/operators/observable/m1;-><init>(Lio/reactivex/g0;)V

    .line 10
    invoke-static {p1}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 13
    move-result-object p1

    .line 14
    return-object p1

    .line 15
    :cond_0
    const/4 v0, 0x1

    .line 16
    if-ne p1, v0, :cond_1

    .line 18
    new-instance p1, Lio/reactivex/internal/operators/observable/r3;

    .line 20
    invoke-direct {p1, p0}, Lio/reactivex/internal/operators/observable/r3;-><init>(Lio/reactivex/g0;)V

    .line 23
    invoke-static {p1}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 26
    move-result-object p1

    .line 27
    return-object p1

    .line 28
    :cond_1
    new-instance v0, Lio/reactivex/internal/operators/observable/q3;

    .line 30
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/observable/q3;-><init>(Lio/reactivex/g0;I)V

    .line 33
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 36
    move-result-object p1

    .line 37
    return-object p1

    .line 38
    :cond_2
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    .line 40
    const-string v1, "count >= 0 required but it was "

    .line 42
    invoke-static {v1, p1}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 45
    move-result-object p1

    .line 46
    invoke-direct {v0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 49
    throw v0
.end method

.method public final c7(Lqb/o;Lqb/o;Ljava/util/concurrent/Callable;)Lio/reactivex/k0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+TK;>;",
            "Lqb/o<",
            "-TT;+TV;>;",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Ljava/util/Map<",
            "TK;TV;>;>;)",
            "Lio/reactivex/k0<",
            "Ljava/util/Map<",
            "TK;TV;>;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "keySelector is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "valueSelector is null"

    .line 8
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "mapSupplier is null"

    .line 13
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    invoke-static {p1, p2}, Lio/reactivex/internal/functions/a;->G(Lqb/o;Lqb/o;)Lqb/b;

    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p0, p3, p1}, Lio/reactivex/b0;->X(Ljava/util/concurrent/Callable;Lqb/b;)Lio/reactivex/k0;

    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method

.method public final d(Lqb/r;)Lio/reactivex/k0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/r<",
            "-TT;>;)",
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
    const-string v0, "predicate is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/g;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/observable/g;-><init>(Lio/reactivex/g0;Lqb/r;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->S(Lio/reactivex/k0;)Lio/reactivex/k0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final d1(Lqb/o;Z)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/y<",
            "+TR;>;>;Z)",
            "Lio/reactivex/b0<",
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
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, p1, p2, v0}, Lio/reactivex/b0;->e1(Lqb/o;ZI)Lio/reactivex/b0;

    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public final d4(Ljava/lang/Class;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TU;>;)",
            "Lio/reactivex/b0<",
            "TU;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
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
    invoke-virtual {p0, v0}, Lio/reactivex/b0;->g2(Lqb/r;)Lio/reactivex/b0;

    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0, p1}, Lio/reactivex/b0;->W(Ljava/lang/Class;)Lio/reactivex/b0;

    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public final d6(JJLjava/util/concurrent/TimeUnit;)Lio/reactivex/b0;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lio/reactivex/b0<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "io.reactivex:trampoline"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lio/reactivex/schedulers/b;->i()Lio/reactivex/j0;

    .line 4
    move-result-object v6

    .line 5
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 8
    move-result v8

    .line 9
    const/4 v7, 0x0

    .line 10
    move-object v0, p0

    .line 11
    move-wide v1, p1

    .line 12
    move-wide v3, p3

    .line 13
    move-object v5, p5

    .line 14
    invoke-virtual/range {v0 .. v8}, Lio/reactivex/b0;->f6(JJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;ZI)Lio/reactivex/b0;

    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public final d7(Lqb/o;)Lio/reactivex/k0;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+TK;>;)",
            "Lio/reactivex/k0<",
            "Ljava/util/Map<",
            "TK;",
            "Ljava/util/Collection<",
            "TT;>;>;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lio/reactivex/internal/functions/a;->k()Lqb/o;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lio/reactivex/internal/util/m;->INSTANCE:Lio/reactivex/internal/util/m;

    .line 7
    sget-object v2, Lio/reactivex/internal/util/b;->INSTANCE:Lio/reactivex/internal/util/b;

    .line 9
    invoke-virtual {p0, p1, v0, v1, v2}, Lio/reactivex/b0;->g7(Lqb/o;Lqb/o;Ljava/util/concurrent/Callable;Lqb/o;)Lio/reactivex/k0;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final d8(Lio/reactivex/g0;Lqb/c;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "+TU;>;",
            "Lqb/c<",
            "-TT;-TU;+TR;>;)",
            "Lio/reactivex/b0<",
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
    const-string v0, "other is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    invoke-static {p0, p1, p2}, Lio/reactivex/b0;->W7(Lio/reactivex/g0;Lio/reactivex/g0;Lqb/c;)Lio/reactivex/b0;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final e1(Lqb/o;ZI)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/y<",
            "+TR;>;>;ZI)",
            "Lio/reactivex/b0<",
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
    const-string v0, "mapper is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "prefetch"

    .line 8
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 11
    new-instance v0, Lio/reactivex/internal/operators/mixed/m;

    .line 13
    if-eqz p2, :cond_0

    .line 15
    sget-object p2, Lio/reactivex/internal/util/j;->END:Lio/reactivex/internal/util/j;

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    sget-object p2, Lio/reactivex/internal/util/j;->BOUNDARY:Lio/reactivex/internal/util/j;

    .line 20
    :goto_0
    invoke-direct {v0, p0, p1, p2, p3}, Lio/reactivex/internal/operators/mixed/m;-><init>(Lio/reactivex/b0;Lqb/o;Lio/reactivex/internal/util/j;I)V

    .line 23
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 26
    move-result-object p1

    .line 27
    return-object p1
.end method

.method public final e4(Lio/reactivex/g0;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/g0<",
            "+TT;>;)",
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
    const-string v0, "next is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    invoke-static {p1}, Lio/reactivex/internal/functions/a;->n(Ljava/lang/Object;)Lqb/o;

    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1}, Lio/reactivex/b0;->f4(Lqb/o;)Lio/reactivex/b0;

    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final e6(JJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/b0;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            ")",
            "Lio/reactivex/b0<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 4
    move-result v8

    .line 5
    const/4 v7, 0x0

    .line 6
    move-object v0, p0

    .line 7
    move-wide v1, p1

    .line 8
    move-wide v3, p3

    .line 9
    move-object v5, p5

    .line 10
    move-object v6, p6

    .line 11
    invoke-virtual/range {v0 .. v8}, Lio/reactivex/b0;->f6(JJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;ZI)Lio/reactivex/b0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final e7(Lqb/o;Lqb/o;)Lio/reactivex/k0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+TK;>;",
            "Lqb/o<",
            "-TT;+TV;>;)",
            "Lio/reactivex/k0<",
            "Ljava/util/Map<",
            "TK;",
            "Ljava/util/Collection<",
            "TV;>;>;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lio/reactivex/internal/util/m;->INSTANCE:Lio/reactivex/internal/util/m;

    .line 3
    sget-object v1, Lio/reactivex/internal/util/b;->INSTANCE:Lio/reactivex/internal/util/b;

    .line 5
    invoke-virtual {p0, p1, p2, v0, v1}, Lio/reactivex/b0;->g7(Lqb/o;Lqb/o;Ljava/util/concurrent/Callable;Lqb/o;)Lio/reactivex/k0;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final e8(Lio/reactivex/g0;Lqb/c;Z)Lio/reactivex/b0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "+TU;>;",
            "Lqb/c<",
            "-TT;-TU;+TR;>;Z)",
            "Lio/reactivex/b0<",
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
    invoke-static {p0, p1, p2, p3}, Lio/reactivex/b0;->X7(Lio/reactivex/g0;Lio/reactivex/g0;Lqb/c;Z)Lio/reactivex/b0;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final f1(Lqb/o;)Lio/reactivex/b0;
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
            "Lio/reactivex/b0<",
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
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, p1, v0}, Lio/reactivex/b0;->g1(Lqb/o;I)Lio/reactivex/b0;

    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public final f4(Lqb/o;)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/o<",
            "-",
            "Ljava/lang/Throwable;",
            "+",
            "Lio/reactivex/g0<",
            "+TT;>;>;)",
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
    const-string v0, "resumeFunction is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/e2;

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, p1, v1}, Lio/reactivex/internal/operators/observable/e2;-><init>(Lio/reactivex/g0;Lqb/o;Z)V

    .line 12
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final f6(JJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;ZI)Lio/reactivex/b0;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            "ZI)",
            "Lio/reactivex/b0<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 1
    const-string v0, "unit is null"

    .line 3
    invoke-static {p5, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "scheduler is null"

    .line 8
    move-object/from16 v7, p6

    .line 10
    invoke-static {v7, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 13
    const-string v0, "bufferSize"

    .line 15
    move/from16 v8, p8

    .line 17
    invoke-static {v8, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 20
    const-wide/16 v0, 0x0

    .line 22
    cmp-long v0, p1, v0

    .line 24
    if-ltz v0, :cond_0

    .line 26
    new-instance v0, Lio/reactivex/internal/operators/observable/s3;

    .line 28
    move-object v1, p0

    .line 29
    move-wide v2, p1

    .line 30
    move-wide v4, p3

    .line 31
    move-object v6, p5

    .line 32
    move/from16 v9, p7

    .line 34
    invoke-direct/range {v0 .. v9}, Lio/reactivex/internal/operators/observable/s3;-><init>(Lio/reactivex/g0;JJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;IZ)V

    .line 37
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 40
    move-result-object v0

    .line 41
    return-object v0

    .line 42
    :cond_0
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    .line 44
    const-string v1, "count >= 0 required but it was "

    .line 46
    invoke-static {v1, p1, p2}, Landroidx/camera/camera2/internal/u;->a(Ljava/lang/String;J)Ljava/lang/String;

    .line 49
    move-result-object v1

    .line 50
    invoke-direct {v0, v1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 53
    throw v0
.end method

.method public final f7(Lqb/o;Lqb/o;Ljava/util/concurrent/Callable;)Lio/reactivex/k0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+TK;>;",
            "Lqb/o<",
            "-TT;+TV;>;",
            "Ljava/util/concurrent/Callable<",
            "Ljava/util/Map<",
            "TK;",
            "Ljava/util/Collection<",
            "TV;>;>;>;)",
            "Lio/reactivex/k0<",
            "Ljava/util/Map<",
            "TK;",
            "Ljava/util/Collection<",
            "TV;>;>;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lio/reactivex/internal/util/b;->INSTANCE:Lio/reactivex/internal/util/b;

    .line 3
    invoke-virtual {p0, p1, p2, p3, v0}, Lio/reactivex/b0;->g7(Lqb/o;Lqb/o;Ljava/util/concurrent/Callable;Lqb/o;)Lio/reactivex/k0;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final f8(Lio/reactivex/g0;Lqb/c;ZI)Lio/reactivex/b0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "+TU;>;",
            "Lqb/c<",
            "-TT;-TU;+TR;>;ZI)",
            "Lio/reactivex/b0<",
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
    invoke-static {p0, p1, p2, p3, p4}, Lio/reactivex/b0;->Y7(Lio/reactivex/g0;Lio/reactivex/g0;Lqb/c;ZI)Lio/reactivex/b0;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final g(Lio/reactivex/g0;)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/g0<",
            "+TT;>;)",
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
    const-string v0, "other is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const/4 v0, 0x2

    .line 7
    new-array v0, v0, [Lio/reactivex/g0;

    .line 9
    const/4 v1, 0x0

    .line 10
    aput-object p0, v0, v1

    .line 12
    const/4 v1, 0x1

    .line 13
    aput-object p1, v0, v1

    .line 15
    invoke-static {v0}, Lio/reactivex/b0;->f([Lio/reactivex/g0;)Lio/reactivex/b0;

    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public final g1(Lqb/o;I)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/q0<",
            "+TR;>;>;I)",
            "Lio/reactivex/b0<",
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
    const-string v0, "mapper is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "prefetch"

    .line 8
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 11
    new-instance v0, Lio/reactivex/internal/operators/mixed/n;

    .line 13
    sget-object v1, Lio/reactivex/internal/util/j;->IMMEDIATE:Lio/reactivex/internal/util/j;

    .line 15
    invoke-direct {v0, p0, p1, v1, p2}, Lio/reactivex/internal/operators/mixed/n;-><init>(Lio/reactivex/b0;Lqb/o;Lio/reactivex/internal/util/j;I)V

    .line 18
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public final g2(Lqb/r;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/r<",
            "-TT;>;)",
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
    const-string v0, "predicate is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/v0;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/observable/v0;-><init>(Lio/reactivex/g0;Lqb/r;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final g4(Lqb/o;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/o<",
            "-",
            "Ljava/lang/Throwable;",
            "+TT;>;)",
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
    const-string v0, "valueSupplier is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/f2;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/observable/f2;-><init>(Lio/reactivex/g0;Lqb/o;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final g5()Lio/reactivex/b0;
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
    new-instance v0, Lio/reactivex/internal/operators/observable/e3;

    .line 3
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/observable/e3;-><init>(Lio/reactivex/b0;)V

    .line 6
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final g6(JLjava/util/concurrent/TimeUnit;)Lio/reactivex/b0;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lio/reactivex/b0<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "io.reactivex:trampoline"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lio/reactivex/schedulers/b;->i()Lio/reactivex/j0;

    .line 4
    move-result-object v6

    .line 5
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 8
    move-result v8

    .line 9
    const-wide v1, 0x7fffffffffffffffL

    .line 14
    const/4 v7, 0x0

    .line 15
    move-object v0, p0

    .line 16
    move-wide v3, p1

    .line 17
    move-object v5, p3

    .line 18
    invoke-virtual/range {v0 .. v8}, Lio/reactivex/b0;->f6(JJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;ZI)Lio/reactivex/b0;

    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public final g7(Lqb/o;Lqb/o;Ljava/util/concurrent/Callable;Lqb/o;)Lio/reactivex/k0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+TK;>;",
            "Lqb/o<",
            "-TT;+TV;>;",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Ljava/util/Map<",
            "TK;",
            "Ljava/util/Collection<",
            "TV;>;>;>;",
            "Lqb/o<",
            "-TK;+",
            "Ljava/util/Collection<",
            "-TV;>;>;)",
            "Lio/reactivex/k0<",
            "Ljava/util/Map<",
            "TK;",
            "Ljava/util/Collection<",
            "TV;>;>;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "keySelector is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "valueSelector is null"

    .line 8
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "mapSupplier is null"

    .line 13
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    const-string v0, "collectionFactory is null"

    .line 18
    invoke-static {p4, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 21
    invoke-static {p1, p2, p4}, Lio/reactivex/internal/functions/a;->H(Lqb/o;Lqb/o;Lqb/o;)Lqb/b;

    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p0, p3, p1}, Lio/reactivex/b0;->X(Ljava/util/concurrent/Callable;Lqb/b;)Lio/reactivex/k0;

    .line 28
    move-result-object p1

    .line 29
    return-object p1
.end method

.method public final g8(Ljava/lang/Iterable;Lqb/c;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "TU;>;",
            "Lqb/c<",
            "-TT;-TU;+TR;>;)",
            "Lio/reactivex/b0<",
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
    const-string v0, "other is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "zipper is null"

    .line 8
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    new-instance v0, Lio/reactivex/internal/operators/observable/o4;

    .line 13
    invoke-direct {v0, p0, p1, p2}, Lio/reactivex/internal/operators/observable/o4;-><init>(Lio/reactivex/b0;Ljava/lang/Iterable;Lqb/c;)V

    .line 16
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final h(Lqb/r;)Lio/reactivex/k0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/r<",
            "-TT;>;)",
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
    const-string v0, "predicate is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/j;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/observable/j;-><init>(Lio/reactivex/g0;Lqb/r;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->S(Lio/reactivex/k0;)Lio/reactivex/k0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final h1(Lqb/o;)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/q0<",
            "+TR;>;>;)",
            "Lio/reactivex/b0<",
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
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x2

    .line 3
    invoke-virtual {p0, p1, v0, v1}, Lio/reactivex/b0;->j1(Lqb/o;ZI)Lio/reactivex/b0;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final h2(Ljava/lang/Object;)Lio/reactivex/k0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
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
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    invoke-virtual {p0, v0, v1, p1}, Lio/reactivex/b0;->b2(JLjava/lang/Object;)Lio/reactivex/k0;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final h4(Ljava/lang/Object;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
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
    const-string v0, "item is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    invoke-static {p1}, Lio/reactivex/internal/functions/a;->n(Ljava/lang/Object;)Lqb/o;

    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1}, Lio/reactivex/b0;->g4(Lqb/o;)Lio/reactivex/b0;

    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final h5()Lio/reactivex/b0;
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
    invoke-static {p0}, Lio/reactivex/internal/operators/observable/g2;->t8(Lio/reactivex/g0;)Lio/reactivex/observables/a;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lio/reactivex/observables/a;->n8()Lio/reactivex/b0;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final h6(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/b0;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            ")",
            "Lio/reactivex/b0<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 4
    move-result v8

    .line 5
    const-wide v1, 0x7fffffffffffffffL

    .line 10
    const/4 v7, 0x0

    .line 11
    move-object v0, p0

    .line 12
    move-wide v3, p1

    .line 13
    move-object v5, p3

    .line 14
    move-object v6, p4

    .line 15
    invoke-virtual/range {v0 .. v8}, Lio/reactivex/b0;->f6(JJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;ZI)Lio/reactivex/b0;

    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public final h7()Lio/reactivex/k0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lio/reactivex/k0<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lio/reactivex/internal/functions/a;->q()Ljava/util/Comparator;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, Lio/reactivex/b0;->j7(Ljava/util/Comparator;)Lio/reactivex/k0;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final i(Lio/reactivex/c0;)Ljava/lang/Object;
    .locals 1
    .param p1    # Lio/reactivex/c0;
        .annotation build Lpb/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/c0<",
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
    check-cast p1, Lio/reactivex/c0;

    .line 8
    invoke-interface {p1, p0}, Lio/reactivex/c0;->a(Lio/reactivex/b0;)Ljava/lang/Object;

    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public final i1(Lqb/o;Z)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/q0<",
            "+TR;>;>;Z)",
            "Lio/reactivex/b0<",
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
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, p1, p2, v0}, Lio/reactivex/b0;->j1(Lqb/o;ZI)Lio/reactivex/b0;

    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public final i2()Lio/reactivex/s;
    .locals 2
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
    const-wide/16 v0, 0x0

    .line 3
    invoke-virtual {p0, v0, v1}, Lio/reactivex/b0;->a2(J)Lio/reactivex/s;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final i4(Lio/reactivex/g0;)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/g0<",
            "+TT;>;)",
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
    const-string v0, "next is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/e2;

    .line 8
    invoke-static {p1}, Lio/reactivex/internal/functions/a;->n(Ljava/lang/Object;)Lqb/o;

    .line 11
    move-result-object p1

    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-direct {v0, p0, p1, v1}, Lio/reactivex/internal/operators/observable/e2;-><init>(Lio/reactivex/g0;Lqb/o;Z)V

    .line 16
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final i5(Ljava/lang/Object;)Lio/reactivex/k0;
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

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "defaultItem is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/g3;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/observable/g3;-><init>(Lio/reactivex/g0;Ljava/lang/Object;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->S(Lio/reactivex/k0;)Lio/reactivex/k0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final i6(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;Z)Lio/reactivex/b0;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            "Z)",
            "Lio/reactivex/b0<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 4
    move-result v8

    .line 5
    const-wide v1, 0x7fffffffffffffffL

    .line 10
    move-object v0, p0

    .line 11
    move-wide v3, p1

    .line 12
    move-object v5, p3

    .line 13
    move-object v6, p4

    .line 14
    move v7, p5

    .line 15
    invoke-virtual/range {v0 .. v8}, Lio/reactivex/b0;->f6(JJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;ZI)Lio/reactivex/b0;

    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public final i7(I)Lio/reactivex/k0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lio/reactivex/k0<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lio/reactivex/internal/functions/a;->q()Ljava/util/Comparator;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0, p1}, Lio/reactivex/b0;->k7(Ljava/util/Comparator;I)Lio/reactivex/k0;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final j()Ljava/lang/Object;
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
    new-instance v0, Lio/reactivex/internal/observers/f;

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    .line 7
    invoke-virtual {p0, v0}, Lio/reactivex/b0;->b(Lio/reactivex/i0;)V

    .line 10
    invoke-virtual {v0}, Lio/reactivex/internal/observers/e;->a()Ljava/lang/Object;

    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_0

    .line 16
    return-object v0

    .line 17
    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 19
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 22
    throw v0
.end method

.method public final j1(Lqb/o;ZI)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/q0<",
            "+TR;>;>;ZI)",
            "Lio/reactivex/b0<",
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
    const-string v0, "mapper is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "prefetch"

    .line 8
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 11
    new-instance v0, Lio/reactivex/internal/operators/mixed/n;

    .line 13
    if-eqz p2, :cond_0

    .line 15
    sget-object p2, Lio/reactivex/internal/util/j;->END:Lio/reactivex/internal/util/j;

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    sget-object p2, Lio/reactivex/internal/util/j;->BOUNDARY:Lio/reactivex/internal/util/j;

    .line 20
    :goto_0
    invoke-direct {v0, p0, p1, p2, p3}, Lio/reactivex/internal/operators/mixed/n;-><init>(Lio/reactivex/b0;Lqb/o;Lio/reactivex/internal/util/j;I)V

    .line 23
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 26
    move-result-object p1

    .line 27
    return-object p1
.end method

.method public final j2()Lio/reactivex/k0;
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
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    invoke-virtual {p0, v0, v1}, Lio/reactivex/b0;->c2(J)Lio/reactivex/k0;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final j3()Lio/reactivex/k0;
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
    invoke-static {}, Lio/reactivex/internal/functions/a;->b()Lqb/r;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, Lio/reactivex/b0;->d(Lqb/r;)Lio/reactivex/k0;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final j4()Lio/reactivex/b0;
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
    new-instance v0, Lio/reactivex/internal/operators/observable/j0;

    .line 3
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/observable/j0;-><init>(Lio/reactivex/g0;)V

    .line 6
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final j5()Lio/reactivex/s;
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
    new-instance v0, Lio/reactivex/internal/operators/observable/f3;

    .line 3
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/observable/f3;-><init>(Lio/reactivex/g0;)V

    .line 6
    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final j6(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;ZI)Lio/reactivex/b0;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            "ZI)",
            "Lio/reactivex/b0<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 1
    const-wide v1, 0x7fffffffffffffffL

    .line 6
    move-object v0, p0

    .line 7
    move-wide v3, p1

    .line 8
    move-object v5, p3

    .line 9
    move-object v6, p4

    .line 10
    move v7, p5

    .line 11
    move v8, p6

    .line 12
    invoke-virtual/range {v0 .. v8}, Lio/reactivex/b0;->f6(JJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;ZI)Lio/reactivex/b0;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final j7(Ljava/util/Comparator;)Lio/reactivex/k0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Comparator<",
            "-TT;>;)",
            "Lio/reactivex/k0<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "comparator is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const/16 v0, 0x10

    .line 8
    invoke-virtual {p0, v0}, Lio/reactivex/b0;->Y6(I)Lio/reactivex/k0;

    .line 11
    move-result-object v0

    .line 12
    invoke-static {p1}, Lio/reactivex/internal/functions/a;->o(Ljava/util/Comparator;)Lqb/o;

    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {v0, p1}, Lio/reactivex/k0;->map(Lqb/o;)Lio/reactivex/k0;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final k(Ljava/lang/Object;)Ljava/lang/Object;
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
    .line 1
    new-instance v0, Lio/reactivex/internal/observers/f;

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    .line 7
    invoke-virtual {p0, v0}, Lio/reactivex/b0;->b(Lio/reactivex/i0;)V

    .line 10
    invoke-virtual {v0}, Lio/reactivex/internal/observers/e;->a()Ljava/lang/Object;

    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_0

    .line 16
    return-object v0

    .line 17
    :cond_0
    return-object p1
.end method

.method public final k1(Lio/reactivex/i;)Lio/reactivex/b0;
    .locals 1
    .param p1    # Lio/reactivex/i;
        .annotation build Lpb/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/i;",
            ")",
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
    const-string v0, "other is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/x;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/observable/x;-><init>(Lio/reactivex/b0;Lio/reactivex/i;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final k2(Lqb/o;)Lio/reactivex/b0;
    .locals 2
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

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const v0, 0x7fffffff

    .line 4
    const/4 v1, 0x0

    .line 5
    invoke-virtual {p0, p1, v1, v0}, Lio/reactivex/b0;->u2(Lqb/o;ZI)Lio/reactivex/b0;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final k3(Lio/reactivex/g0;Lqb/o;Lqb/o;Lqb/c;)Lio/reactivex/b0;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<TRight:",
            "Ljava/lang/Object;",
            "T",
            "LeftEnd:Ljava/lang/Object;",
            "TRightEnd:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "+TTRight;>;",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/g0<",
            "TT",
            "LeftEnd;",
            ">;>;",
            "Lqb/o<",
            "-TTRight;+",
            "Lio/reactivex/g0<",
            "TTRightEnd;>;>;",
            "Lqb/c<",
            "-TT;-TTRight;+TR;>;)",
            "Lio/reactivex/b0<",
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
    const-string v0, "other is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "leftEnd is null"

    .line 8
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "rightEnd is null"

    .line 13
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    const-string v0, "resultSelector is null"

    .line 18
    invoke-static {p4, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 21
    new-instance v1, Lio/reactivex/internal/operators/observable/r1;

    .line 23
    move-object v2, p0

    .line 24
    move-object v3, p1

    .line 25
    move-object v4, p2

    .line 26
    move-object v5, p3

    .line 27
    move-object v6, p4

    .line 28
    invoke-direct/range {v1 .. v6}, Lio/reactivex/internal/operators/observable/r1;-><init>(Lio/reactivex/g0;Lio/reactivex/g0;Lqb/o;Lqb/o;Lqb/c;)V

    .line 31
    invoke-static {v1}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 34
    move-result-object p1

    .line 35
    return-object p1
.end method

.method public final k4(Lqb/o;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-",
            "Lio/reactivex/b0<",
            "TT;>;+",
            "Lio/reactivex/g0<",
            "TR;>;>;)",
            "Lio/reactivex/b0<",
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
    const-string v0, "selector is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/j2;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/observable/j2;-><init>(Lio/reactivex/g0;Lqb/o;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final k5()Lio/reactivex/k0;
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
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/observable/g3;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lio/reactivex/internal/operators/observable/g3;-><init>(Lio/reactivex/g0;Ljava/lang/Object;)V

    .line 7
    invoke-static {v0}, Lio/reactivex/plugins/a;->S(Lio/reactivex/k0;)Lio/reactivex/k0;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final k6(JLjava/util/concurrent/TimeUnit;Z)Lio/reactivex/b0;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Z)",
            "Lio/reactivex/b0<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "io.reactivex:trampoline"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lio/reactivex/schedulers/b;->i()Lio/reactivex/j0;

    .line 4
    move-result-object v6

    .line 5
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 8
    move-result v8

    .line 9
    const-wide v1, 0x7fffffffffffffffL

    .line 14
    move-object v0, p0

    .line 15
    move-wide v3, p1

    .line 16
    move-object v5, p3

    .line 17
    move v7, p4

    .line 18
    invoke-virtual/range {v0 .. v8}, Lio/reactivex/b0;->f6(JJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;ZI)Lio/reactivex/b0;

    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public final k7(Ljava/util/Comparator;I)Lio/reactivex/k0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Comparator<",
            "-TT;>;I)",
            "Lio/reactivex/k0<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "comparator is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    invoke-virtual {p0, p2}, Lio/reactivex/b0;->Y6(I)Lio/reactivex/k0;

    .line 9
    move-result-object p2

    .line 10
    invoke-static {p1}, Lio/reactivex/internal/functions/a;->o(Ljava/util/Comparator;)Lqb/o;

    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p2, p1}, Lio/reactivex/k0;->map(Lqb/o;)Lio/reactivex/k0;

    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public final l(Lqb/g;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/g<",
            "-TT;>;)V"
        }
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lio/reactivex/b0;->m()Ljava/lang/Iterable;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lio/reactivex/internal/operators/observable/b;

    .line 7
    invoke-virtual {v0}, Lio/reactivex/internal/operators/observable/b;->iterator()Ljava/util/Iterator;

    .line 10
    move-result-object v0

    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 17
    :try_start_0
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    move-result-object v1

    .line 21
    invoke-interface {p1, v1}, Lqb/g;->accept(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    goto :goto_0

    .line 25
    :catchall_0
    move-exception p1

    .line 26
    invoke-static {p1}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 29
    check-cast v0, Lio/reactivex/disposables/c;

    .line 31
    invoke-interface {v0}, Lio/reactivex/disposables/c;->dispose()V

    .line 34
    invoke-static {p1}, Lio/reactivex/internal/util/k;->f(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;

    .line 37
    move-result-object p1

    .line 38
    throw p1

    .line 39
    :cond_0
    return-void
.end method

.method public final l1(Lio/reactivex/y;)Lio/reactivex/b0;
    .locals 1
    .param p1    # Lio/reactivex/y;
        .annotation build Lpb/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/y<",
            "+TT;>;)",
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
    const-string v0, "other is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/y;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/observable/y;-><init>(Lio/reactivex/b0;Lio/reactivex/y;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final l2(Lqb/o;I)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/g0<",
            "+TR;>;>;I)",
            "Lio/reactivex/b0<",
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
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {p0, p1, v1, p2, v0}, Lio/reactivex/b0;->v2(Lqb/o;ZII)Lio/reactivex/b0;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final l4()Lio/reactivex/observables/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lio/reactivex/observables/a<",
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
    invoke-static {p0}, Lio/reactivex/internal/operators/observable/g2;->t8(Lio/reactivex/g0;)Lio/reactivex/observables/a;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final l5(J)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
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
    const-wide/16 v0, 0x0

    .line 3
    cmp-long v0, p1, v0

    .line 5
    if-gtz v0, :cond_0

    .line 7
    invoke-static {p0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :cond_0
    new-instance v0, Lio/reactivex/internal/operators/observable/h3;

    .line 14
    invoke-direct {v0, p0, p1, p2}, Lio/reactivex/internal/operators/observable/h3;-><init>(Lio/reactivex/g0;J)V

    .line 17
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method

.method public final l6(Lio/reactivex/g0;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "TU;>;)",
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
    const-string v0, "other is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/t3;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/observable/t3;-><init>(Lio/reactivex/g0;Lio/reactivex/g0;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final m()Ljava/lang/Iterable;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Iterable<",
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
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, v0}, Lio/reactivex/b0;->n(I)Ljava/lang/Iterable;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final m1(Lio/reactivex/g0;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/g0<",
            "+TT;>;)",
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
    const-string v0, "other is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    invoke-static {p0, p1}, Lio/reactivex/b0;->u0(Lio/reactivex/g0;Lio/reactivex/g0;)Lio/reactivex/b0;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final m2(Lqb/o;Lqb/c;)Lio/reactivex/b0;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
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
            "Lio/reactivex/b0<",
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
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 4
    move-result v4

    .line 5
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 8
    move-result v5

    .line 9
    const/4 v3, 0x0

    .line 10
    move-object v0, p0

    .line 11
    move-object v1, p1

    .line 12
    move-object v2, p2

    .line 13
    invoke-virtual/range {v0 .. v5}, Lio/reactivex/b0;->q2(Lqb/o;Lqb/c;ZII)Lio/reactivex/b0;

    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public final m5(JLjava/util/concurrent/TimeUnit;)Lio/reactivex/b0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lio/reactivex/b0<",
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
    invoke-static {p1, p2, p3}, Lio/reactivex/b0;->O6(JLjava/util/concurrent/TimeUnit;)Lio/reactivex/b0;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lio/reactivex/b0;->u5(Lio/reactivex/g0;)Lio/reactivex/b0;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final m6(Lqb/r;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/r<",
            "-TT;>;)",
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
    const-string v0, "stopPredicate is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/u3;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/observable/u3;-><init>(Lio/reactivex/g0;Lqb/r;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final m7(Lio/reactivex/j0;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/j0;",
            ")",
            "Lio/reactivex/b0<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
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
    new-instance v0, Lio/reactivex/internal/operators/observable/e4;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/observable/e4;-><init>(Lio/reactivex/g0;Lio/reactivex/j0;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final n(I)Ljava/lang/Iterable;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/lang/Iterable<",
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
    const-string v0, "bufferSize"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/b;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/observable/b;-><init>(Lio/reactivex/g0;I)V

    .line 11
    return-object v0
.end method

.method public final n1(Lio/reactivex/q0;)Lio/reactivex/b0;
    .locals 1
    .param p1    # Lio/reactivex/q0;
        .annotation build Lpb/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/q0<",
            "+TT;>;)",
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
    const-string v0, "other is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/z;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/observable/z;-><init>(Lio/reactivex/b0;Lio/reactivex/q0;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final n2(Lqb/o;Lqb/c;I)Lio/reactivex/b0;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/g0<",
            "+TU;>;>;",
            "Lqb/c<",
            "-TT;-TU;+TR;>;I)",
            "Lio/reactivex/b0<",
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
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 4
    move-result v5

    .line 5
    const/4 v3, 0x0

    .line 6
    move-object v0, p0

    .line 7
    move-object v1, p1

    .line 8
    move-object v2, p2

    .line 9
    move v4, p3

    .line 10
    invoke-virtual/range {v0 .. v5}, Lio/reactivex/b0;->q2(Lqb/o;Lqb/c;ZII)Lio/reactivex/b0;

    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final n5(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/b0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            ")",
            "Lio/reactivex/b0<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 1
    invoke-static {p1, p2, p3, p4}, Lio/reactivex/b0;->P6(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/b0;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lio/reactivex/b0;->u5(Lio/reactivex/g0;)Lio/reactivex/b0;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final n6(Lqb/r;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/r<",
            "-TT;>;)",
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
    const-string v0, "predicate is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/v3;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/observable/v3;-><init>(Lio/reactivex/g0;Lqb/r;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final o()Ljava/lang/Object;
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
    new-instance v0, Lio/reactivex/internal/observers/g;

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    .line 7
    invoke-virtual {p0, v0}, Lio/reactivex/b0;->b(Lio/reactivex/i0;)V

    .line 10
    invoke-virtual {v0}, Lio/reactivex/internal/observers/e;->a()Ljava/lang/Object;

    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_0

    .line 16
    return-object v0

    .line 17
    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 19
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 22
    throw v0
.end method

.method public final o1(Ljava/lang/Object;)Lio/reactivex/k0;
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

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "element is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    invoke-static {p1}, Lio/reactivex/internal/functions/a;->i(Ljava/lang/Object;)Lqb/r;

    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1}, Lio/reactivex/b0;->h(Lqb/r;)Lio/reactivex/k0;

    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final o2(Lqb/o;Lqb/c;Z)Lio/reactivex/b0;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/g0<",
            "+TU;>;>;",
            "Lqb/c<",
            "-TT;-TU;+TR;>;Z)",
            "Lio/reactivex/b0<",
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
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 4
    move-result v4

    .line 5
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 8
    move-result v5

    .line 9
    move-object v0, p0

    .line 10
    move-object v1, p1

    .line 11
    move-object v2, p2

    .line 12
    move v3, p3

    .line 13
    invoke-virtual/range {v0 .. v5}, Lio/reactivex/b0;->q2(Lqb/o;Lqb/c;ZII)Lio/reactivex/b0;

    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public final o4(Lqb/c;)Lio/reactivex/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/c<",
            "TT;TT;TT;>;)",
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
    const-string v0, "reducer is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/m2;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/observable/m2;-><init>(Lio/reactivex/g0;Lqb/c;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final o5(I)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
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
    if-ltz p1, :cond_1

    .line 3
    if-nez p1, :cond_0

    .line 5
    invoke-static {p0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 8
    move-result-object p1

    .line 9
    return-object p1

    .line 10
    :cond_0
    new-instance v0, Lio/reactivex/internal/operators/observable/i3;

    .line 12
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/observable/i3;-><init>(Lio/reactivex/g0;I)V

    .line 15
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 18
    move-result-object p1

    .line 19
    return-object p1

    .line 20
    :cond_1
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    .line 22
    const-string v1, "count >= 0 required but it was "

    .line 24
    invoke-static {v1, p1}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 27
    move-result-object p1

    .line 28
    invoke-direct {v0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 31
    throw v0
.end method

.method public final o6()Lio/reactivex/observers/n;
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

    .line 3
    invoke-direct {v0}, Lio/reactivex/observers/n;-><init>()V

    .line 6
    invoke-virtual {p0, v0}, Lio/reactivex/b0;->b(Lio/reactivex/i0;)V

    .line 9
    return-object v0
.end method

.method public final p(Ljava/lang/Object;)Ljava/lang/Object;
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
    .line 1
    new-instance v0, Lio/reactivex/internal/observers/g;

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    .line 7
    invoke-virtual {p0, v0}, Lio/reactivex/b0;->b(Lio/reactivex/i0;)V

    .line 10
    invoke-virtual {v0}, Lio/reactivex/internal/observers/e;->a()Ljava/lang/Object;

    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_0

    .line 16
    return-object v0

    .line 17
    :cond_0
    return-object p1
.end method

.method public final p1()Lio/reactivex/k0;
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
    new-instance v0, Lio/reactivex/internal/operators/observable/b0;

    .line 3
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/observable/b0;-><init>(Lio/reactivex/g0;)V

    .line 6
    invoke-static {v0}, Lio/reactivex/plugins/a;->S(Lio/reactivex/k0;)Lio/reactivex/k0;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final p2(Lqb/o;Lqb/c;ZI)Lio/reactivex/b0;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/g0<",
            "+TU;>;>;",
            "Lqb/c<",
            "-TT;-TU;+TR;>;ZI)",
            "Lio/reactivex/b0<",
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
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 4
    move-result v5

    .line 5
    move-object v0, p0

    .line 6
    move-object v1, p1

    .line 7
    move-object v2, p2

    .line 8
    move v3, p3

    .line 9
    move v4, p4

    .line 10
    invoke-virtual/range {v0 .. v5}, Lio/reactivex/b0;->q2(Lqb/o;Lqb/c;ZII)Lio/reactivex/b0;

    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final p4(Ljava/lang/Object;Lqb/c;)Lio/reactivex/k0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(TR;",
            "Lqb/c<",
            "TR;-TT;TR;>;)",
            "Lio/reactivex/k0<",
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
    const-string v0, "seed is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "reducer is null"

    .line 8
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    new-instance v0, Lio/reactivex/internal/operators/observable/n2;

    .line 13
    invoke-direct {v0, p0, p1, p2}, Lio/reactivex/internal/operators/observable/n2;-><init>(Lio/reactivex/g0;Ljava/lang/Object;Lqb/c;)V

    .line 16
    invoke-static {v0}, Lio/reactivex/plugins/a;->S(Lio/reactivex/k0;)Lio/reactivex/k0;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final p5(JLjava/util/concurrent/TimeUnit;)Lio/reactivex/b0;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lio/reactivex/b0<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "io.reactivex:trampoline"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lio/reactivex/schedulers/b;->i()Lio/reactivex/j0;

    .line 4
    move-result-object v4

    .line 5
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 8
    move-result v6

    .line 9
    const/4 v5, 0x0

    .line 10
    move-object v0, p0

    .line 11
    move-wide v1, p1

    .line 12
    move-object v3, p3

    .line 13
    invoke-virtual/range {v0 .. v6}, Lio/reactivex/b0;->s5(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;ZI)Lio/reactivex/b0;

    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public final p6(Z)Lio/reactivex/observers/n;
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
    .line 1
    new-instance v0, Lio/reactivex/observers/n;

    .line 3
    invoke-direct {v0}, Lio/reactivex/observers/n;-><init>()V

    .line 6
    if-eqz p1, :cond_0

    .line 8
    invoke-virtual {v0}, Lio/reactivex/observers/n;->dispose()V

    .line 11
    :cond_0
    invoke-virtual {p0, v0}, Lio/reactivex/b0;->b(Lio/reactivex/i0;)V

    .line 14
    return-object v0
.end method

.method public final p7(J)Lio/reactivex/b0;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Lio/reactivex/b0<",
            "Lio/reactivex/b0<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 4
    move-result v5

    .line 5
    move-wide v3, p1

    .line 6
    move-object v0, p0

    .line 7
    move-wide v1, p1

    .line 8
    invoke-virtual/range {v0 .. v5}, Lio/reactivex/b0;->r7(JJI)Lio/reactivex/b0;

    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public final q()Ljava/lang/Iterable;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Iterable<",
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
    new-instance v0, Lio/reactivex/internal/operators/observable/c;

    .line 3
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/observable/c;-><init>(Lio/reactivex/g0;)V

    .line 6
    return-object v0
.end method

.method public final q2(Lqb/o;Lqb/c;ZII)Lio/reactivex/b0;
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
            "Lio/reactivex/g0<",
            "+TU;>;>;",
            "Lqb/c<",
            "-TT;-TU;+TR;>;ZII)",
            "Lio/reactivex/b0<",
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
    const-string v0, "mapper is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "combiner is null"

    .line 8
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    invoke-static {p1, p2}, Lio/reactivex/internal/operators/observable/o1;->b(Lqb/o;Lqb/c;)Lqb/o;

    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0, p1, p3, p4, p5}, Lio/reactivex/b0;->v2(Lqb/o;ZII)Lio/reactivex/b0;

    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public final q4(Ljava/util/concurrent/Callable;Lqb/c;)Lio/reactivex/k0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "TR;>;",
            "Lqb/c<",
            "TR;-TT;TR;>;)",
            "Lio/reactivex/k0<",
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
    const-string v0, "seedSupplier is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "reducer is null"

    .line 8
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    new-instance v0, Lio/reactivex/internal/operators/observable/o2;

    .line 13
    invoke-direct {v0, p0, p1, p2}, Lio/reactivex/internal/operators/observable/o2;-><init>(Lio/reactivex/g0;Ljava/util/concurrent/Callable;Lqb/c;)V

    .line 16
    invoke-static {v0}, Lio/reactivex/plugins/a;->S(Lio/reactivex/k0;)Lio/reactivex/k0;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final q5(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/b0;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            ")",
            "Lio/reactivex/b0<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 4
    move-result v6

    .line 5
    const/4 v5, 0x0

    .line 6
    move-object v0, p0

    .line 7
    move-wide v1, p1

    .line 8
    move-object v3, p3

    .line 9
    move-object v4, p4

    .line 10
    invoke-virtual/range {v0 .. v6}, Lio/reactivex/b0;->s5(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;ZI)Lio/reactivex/b0;

    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final q6(JLjava/util/concurrent/TimeUnit;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lio/reactivex/b0<",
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

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1, p2, p3, v0}, Lio/reactivex/b0;->r6(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/b0;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final q7(JJ)Lio/reactivex/b0;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ)",
            "Lio/reactivex/b0<",
            "Lio/reactivex/b0<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 4
    move-result v5

    .line 5
    move-object v0, p0

    .line 6
    move-wide v1, p1

    .line 7
    move-wide v3, p3

    .line 8
    invoke-virtual/range {v0 .. v5}, Lio/reactivex/b0;->r7(JJI)Lio/reactivex/b0;

    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public final r(Ljava/lang/Object;)Ljava/lang/Iterable;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
            "Ljava/lang/Iterable<",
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
    new-instance v0, Lio/reactivex/internal/operators/observable/d;

    .line 3
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/observable/d;-><init>(Lio/reactivex/g0;Ljava/lang/Object;)V

    .line 6
    return-object v0
.end method

.method public final r0(Lio/reactivex/h0;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/h0<",
            "-TT;+TR;>;)",
            "Lio/reactivex/b0<",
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
    const-string v0, "composer is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    check-cast p1, Lio/reactivex/h0;

    .line 8
    invoke-interface {p1, p0}, Lio/reactivex/h0;->a(Lio/reactivex/b0;)Lio/reactivex/g0;

    .line 11
    move-result-object p1

    .line 12
    invoke-static {p1}, Lio/reactivex/b0;->O7(Lio/reactivex/g0;)Lio/reactivex/b0;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final r1(JLjava/util/concurrent/TimeUnit;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lio/reactivex/b0<",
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

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1, p2, p3, v0}, Lio/reactivex/b0;->s1(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/b0;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final r2(Lqb/o;Lqb/o;Ljava/util/concurrent/Callable;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/g0<",
            "+TR;>;>;",
            "Lqb/o<",
            "-",
            "Ljava/lang/Throwable;",
            "+",
            "Lio/reactivex/g0<",
            "+TR;>;>;",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Lio/reactivex/g0<",
            "+TR;>;>;)",
            "Lio/reactivex/b0<",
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
    const-string v0, "onNextMapper is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "onErrorMapper is null"

    .line 8
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "onCompleteSupplier is null"

    .line 13
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    new-instance v0, Lio/reactivex/internal/operators/observable/x1;

    .line 18
    invoke-direct {v0, p0, p1, p2, p3}, Lio/reactivex/internal/operators/observable/x1;-><init>(Lio/reactivex/g0;Lqb/o;Lqb/o;Ljava/util/concurrent/Callable;)V

    .line 21
    invoke-static {v0}, Lio/reactivex/b0;->B3(Lio/reactivex/g0;)Lio/reactivex/b0;

    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method

.method public final r4()Lio/reactivex/b0;
    .locals 2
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
    const-wide v0, 0x7fffffffffffffffL

    .line 6
    invoke-virtual {p0, v0, v1}, Lio/reactivex/b0;->s4(J)Lio/reactivex/b0;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final r5(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;Z)Lio/reactivex/b0;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            "Z)",
            "Lio/reactivex/b0<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 4
    move-result v6

    .line 5
    move-object v0, p0

    .line 6
    move-wide v1, p1

    .line 7
    move-object v3, p3

    .line 8
    move-object v4, p4

    .line 9
    move v5, p5

    .line 10
    invoke-virtual/range {v0 .. v6}, Lio/reactivex/b0;->s5(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;ZI)Lio/reactivex/b0;

    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final r6(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/b0;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            ")",
            "Lio/reactivex/b0<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 1
    const-string v0, "unit is null"

    .line 3
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "scheduler is null"

    .line 8
    invoke-static {p4, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    new-instance v1, Lio/reactivex/internal/operators/observable/w3;

    .line 13
    move-object v2, p0

    .line 14
    move-wide v3, p1

    .line 15
    move-object v5, p3

    .line 16
    move-object v6, p4

    .line 17
    invoke-direct/range {v1 .. v6}, Lio/reactivex/internal/operators/observable/w3;-><init>(Lio/reactivex/g0;JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)V

    .line 20
    invoke-static {v1}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method

.method public final r7(JJI)Lio/reactivex/b0;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJI)",
            "Lio/reactivex/b0<",
            "Lio/reactivex/b0<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "count"

    .line 3
    invoke-static {p1, p2, v0}, Lio/reactivex/internal/functions/b;->i(JLjava/lang/String;)J

    .line 6
    const-string v0, "skip"

    .line 8
    invoke-static {p3, p4, v0}, Lio/reactivex/internal/functions/b;->i(JLjava/lang/String;)J

    .line 11
    const-string v0, "bufferSize"

    .line 13
    invoke-static {p5, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 16
    new-instance v1, Lio/reactivex/internal/operators/observable/g4;

    .line 18
    move-object v2, p0

    .line 19
    move-wide v3, p1

    .line 20
    move-wide v5, p3

    .line 21
    move v7, p5

    .line 22
    invoke-direct/range {v1 .. v7}, Lio/reactivex/internal/operators/observable/g4;-><init>(Lio/reactivex/g0;JJI)V

    .line 25
    invoke-static {v1}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 28
    move-result-object p1

    .line 29
    return-object p1
.end method

.method public final s()Ljava/lang/Iterable;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Iterable<",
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
    new-instance v0, Lio/reactivex/internal/operators/observable/e;

    .line 3
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/observable/e;-><init>(Lio/reactivex/g0;)V

    .line 6
    return-object v0
.end method

.method public final s1(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/b0;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            ")",
            "Lio/reactivex/b0<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 1
    const-string v0, "unit is null"

    .line 3
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "scheduler is null"

    .line 8
    invoke-static {p4, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    new-instance v1, Lio/reactivex/internal/operators/observable/e0;

    .line 13
    move-object v2, p0

    .line 14
    move-wide v3, p1

    .line 15
    move-object v5, p3

    .line 16
    move-object v6, p4

    .line 17
    invoke-direct/range {v1 .. v6}, Lio/reactivex/internal/operators/observable/e0;-><init>(Lio/reactivex/g0;JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)V

    .line 20
    invoke-static {v1}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method

.method public final s2(Lqb/o;Lqb/o;Ljava/util/concurrent/Callable;I)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/g0<",
            "+TR;>;>;",
            "Lqb/o<",
            "Ljava/lang/Throwable;",
            "+",
            "Lio/reactivex/g0<",
            "+TR;>;>;",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Lio/reactivex/g0<",
            "+TR;>;>;I)",
            "Lio/reactivex/b0<",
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
    const-string v0, "onNextMapper is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "onErrorMapper is null"

    .line 8
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "onCompleteSupplier is null"

    .line 13
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    new-instance v0, Lio/reactivex/internal/operators/observable/x1;

    .line 18
    invoke-direct {v0, p0, p1, p2, p3}, Lio/reactivex/internal/operators/observable/x1;-><init>(Lio/reactivex/g0;Lqb/o;Lqb/o;Ljava/util/concurrent/Callable;)V

    .line 21
    invoke-static {v0, p4}, Lio/reactivex/b0;->C3(Lio/reactivex/g0;I)Lio/reactivex/b0;

    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method

.method public final s4(J)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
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
    const-wide/16 v0, 0x0

    .line 3
    cmp-long v0, p1, v0

    .line 5
    if-ltz v0, :cond_1

    .line 7
    if-nez v0, :cond_0

    .line 9
    sget-object p1, Lio/reactivex/internal/operators/observable/t0;->a:Lio/reactivex/b0;

    .line 11
    invoke-static {p1}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :cond_0
    new-instance v0, Lio/reactivex/internal/operators/observable/q2;

    .line 18
    invoke-direct {v0, p0, p1, p2}, Lio/reactivex/internal/operators/observable/q2;-><init>(Lio/reactivex/b0;J)V

    .line 21
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 24
    move-result-object p1

    .line 25
    return-object p1

    .line 26
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 28
    const-string v1, "times >= 0 required but it was "

    .line 30
    invoke-static {v1, p1, p2}, Landroidx/camera/camera2/internal/u;->a(Ljava/lang/String;J)Ljava/lang/String;

    .line 33
    move-result-object p1

    .line 34
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 37
    throw v0
.end method

.method public final s5(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;ZI)Lio/reactivex/b0;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            "ZI)",
            "Lio/reactivex/b0<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 1
    const-string v0, "unit is null"

    .line 3
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "scheduler is null"

    .line 8
    invoke-static {p4, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "bufferSize"

    .line 13
    invoke-static {p6, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 16
    shl-int/lit8 v7, p6, 0x1

    .line 18
    new-instance v1, Lio/reactivex/internal/operators/observable/j3;

    .line 20
    move-object v2, p0

    .line 21
    move-wide v3, p1

    .line 22
    move-object v5, p3

    .line 23
    move-object v6, p4

    .line 24
    move v8, p5

    .line 25
    invoke-direct/range {v1 .. v8}, Lio/reactivex/internal/operators/observable/j3;-><init>(Lio/reactivex/g0;JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;IZ)V

    .line 28
    invoke-static {v1}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 31
    move-result-object p1

    .line 32
    return-object p1
.end method

.method public final s6(JLjava/util/concurrent/TimeUnit;)Lio/reactivex/b0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lio/reactivex/b0<",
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
    invoke-virtual {p0, p1, p2, p3}, Lio/reactivex/b0;->T4(JLjava/util/concurrent/TimeUnit;)Lio/reactivex/b0;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final s7(JJLjava/util/concurrent/TimeUnit;)Lio/reactivex/b0;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lio/reactivex/b0<",
            "Lio/reactivex/b0<",
            "TT;>;>;"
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

    .line 4
    move-result-object v6

    .line 5
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 8
    move-result v7

    .line 9
    move-object v0, p0

    .line 10
    move-wide v1, p1

    .line 11
    move-wide v3, p3

    .line 12
    move-object v5, p5

    .line 13
    invoke-virtual/range {v0 .. v7}, Lio/reactivex/b0;->u7(JJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;I)Lio/reactivex/b0;

    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public final t()Ljava/lang/Object;
    .locals 1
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
    invoke-virtual {p0}, Lio/reactivex/b0;->j5()Lio/reactivex/s;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lio/reactivex/s;->blockingGet()Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    return-object v0

    .line 12
    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 14
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 17
    throw v0
.end method

.method public final t1(Lqb/o;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/g0<",
            "TU;>;>;)",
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
    const-string v0, "debounceSelector is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/d0;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/observable/d0;-><init>(Lio/reactivex/g0;Lqb/o;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final t2(Lqb/o;Z)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/g0<",
            "+TR;>;>;Z)",
            "Lio/reactivex/b0<",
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
    const v0, 0x7fffffff

    .line 4
    invoke-virtual {p0, p1, p2, v0}, Lio/reactivex/b0;->u2(Lqb/o;ZI)Lio/reactivex/b0;

    .line 7
    move-result-object p1

    .line 8
    return-object p1
.end method

.method public final t4(Lqb/e;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/e;",
            ")",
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
    const-string v0, "stop is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/r2;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/observable/r2;-><init>(Lio/reactivex/b0;Lqb/e;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final t5(JLjava/util/concurrent/TimeUnit;Z)Lio/reactivex/b0;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Z)",
            "Lio/reactivex/b0<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "io.reactivex:trampoline"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lio/reactivex/schedulers/b;->i()Lio/reactivex/j0;

    .line 4
    move-result-object v4

    .line 5
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 8
    move-result v6

    .line 9
    move-object v0, p0

    .line 10
    move-wide v1, p1

    .line 11
    move-object v3, p3

    .line 12
    move v5, p4

    .line 13
    invoke-virtual/range {v0 .. v6}, Lio/reactivex/b0;->s5(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;ZI)Lio/reactivex/b0;

    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public final t6(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/b0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            ")",
            "Lio/reactivex/b0<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lio/reactivex/b0;->U4(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/b0;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final t7(JJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/b0;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            ")",
            "Lio/reactivex/b0<",
            "Lio/reactivex/b0<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 4
    move-result v7

    .line 5
    move-object v0, p0

    .line 6
    move-wide v1, p1

    .line 7
    move-wide v3, p3

    .line 8
    move-object v5, p5

    .line 9
    move-object v6, p6

    .line 10
    invoke-virtual/range {v0 .. v7}, Lio/reactivex/b0;->u7(JJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;I)Lio/reactivex/b0;

    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final u(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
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
    .line 1
    invoke-virtual {p0, p1}, Lio/reactivex/b0;->i5(Ljava/lang/Object;)Lio/reactivex/k0;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lio/reactivex/k0;->blockingGet()Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final u1(Ljava/lang/Object;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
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
    const-string v0, "defaultItem is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    invoke-static {p1}, Lio/reactivex/b0;->l3(Ljava/lang/Object;)Lio/reactivex/b0;

    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1}, Lio/reactivex/b0;->K5(Lio/reactivex/g0;)Lio/reactivex/b0;

    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final u2(Lqb/o;ZI)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/g0<",
            "+TR;>;>;ZI)",
            "Lio/reactivex/b0<",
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
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, p1, p2, p3, v0}, Lio/reactivex/b0;->v2(Lqb/o;ZII)Lio/reactivex/b0;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final u4(Lqb/o;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/o<",
            "-",
            "Lio/reactivex/b0<",
            "Ljava/lang/Object;",
            ">;+",
            "Lio/reactivex/g0<",
            "*>;>;)",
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
    const-string v0, "handler is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/s2;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/observable/s2;-><init>(Lio/reactivex/g0;Lqb/o;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final u5(Lio/reactivex/g0;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/g0<",
            "TU;>;)",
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
    const-string v0, "other is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/k3;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/observable/k3;-><init>(Lio/reactivex/g0;Lio/reactivex/g0;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final u6(JLjava/util/concurrent/TimeUnit;)Lio/reactivex/b0;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lio/reactivex/b0<",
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

    .line 4
    move-result-object v4

    .line 5
    const/4 v5, 0x0

    .line 6
    move-object v0, p0

    .line 7
    move-wide v1, p1

    .line 8
    move-object v3, p3

    .line 9
    invoke-virtual/range {v0 .. v5}, Lio/reactivex/b0;->w6(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;Z)Lio/reactivex/b0;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final u7(JJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;I)Lio/reactivex/b0;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            "I)",
            "Lio/reactivex/b0<",
            "Lio/reactivex/b0<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 1
    const-string v0, "timespan"

    .line 3
    invoke-static {p1, p2, v0}, Lio/reactivex/internal/functions/b;->i(JLjava/lang/String;)J

    .line 6
    const-string v0, "timeskip"

    .line 8
    move-wide/from16 v5, p3

    .line 10
    invoke-static {v5, v6, v0}, Lio/reactivex/internal/functions/b;->i(JLjava/lang/String;)J

    .line 13
    const-string v0, "bufferSize"

    .line 15
    move/from16 v11, p7

    .line 17
    invoke-static {v11, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 20
    const-string v0, "scheduler is null"

    .line 22
    move-object/from16 v8, p6

    .line 24
    invoke-static {v8, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 27
    const-string v0, "unit is null"

    .line 29
    move-object/from16 v7, p5

    .line 31
    invoke-static {v7, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 34
    new-instance v1, Lio/reactivex/internal/operators/observable/k4;

    .line 36
    const-wide v9, 0x7fffffffffffffffL

    .line 41
    const/4 v12, 0x0

    .line 42
    move-object v2, p0

    .line 43
    move-wide v3, p1

    .line 44
    invoke-direct/range {v1 .. v12}, Lio/reactivex/internal/operators/observable/k4;-><init>(Lio/reactivex/g0;JJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;JIZ)V

    .line 47
    invoke-static {v1}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 50
    move-result-object p1

    .line 51
    return-object p1
.end method

.method public final v()V
    .locals 0
    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Lio/reactivex/internal/operators/observable/l;->a(Lio/reactivex/g0;)V

    .line 4
    return-void
.end method

.method public final v2(Lqb/o;ZII)Lio/reactivex/b0;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/g0<",
            "+TR;>;>;ZII)",
            "Lio/reactivex/b0<",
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
    const-string v0, "mapper is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "maxConcurrency"

    .line 8
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 11
    const-string v0, "bufferSize"

    .line 13
    invoke-static {p4, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 16
    instance-of v0, p0, Lrb/m;

    .line 18
    if-eqz v0, :cond_1

    .line 20
    move-object p2, p0

    .line 21
    check-cast p2, Lrb/m;

    .line 23
    invoke-interface {p2}, Lrb/m;->call()Ljava/lang/Object;

    .line 26
    move-result-object p2

    .line 27
    if-nez p2, :cond_0

    .line 29
    sget-object p1, Lio/reactivex/internal/operators/observable/t0;->a:Lio/reactivex/b0;

    .line 31
    invoke-static {p1}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 34
    move-result-object p1

    .line 35
    return-object p1

    .line 36
    :cond_0
    invoke-static {p2, p1}, Lio/reactivex/internal/operators/observable/z2;->a(Ljava/lang/Object;Lqb/o;)Lio/reactivex/b0;

    .line 39
    move-result-object p1

    .line 40
    return-object p1

    .line 41
    :cond_1
    new-instance v0, Lio/reactivex/internal/operators/observable/w0;

    .line 43
    move-object v1, p0

    .line 44
    move-object v2, p1

    .line 45
    move v3, p2

    .line 46
    move v4, p3

    .line 47
    move v5, p4

    .line 48
    invoke-direct/range {v0 .. v5}, Lio/reactivex/internal/operators/observable/w0;-><init>(Lio/reactivex/g0;Lqb/o;ZII)V

    .line 51
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 54
    move-result-object p1

    .line 55
    return-object p1
.end method

.method public final v3(Ljava/lang/Object;)Lio/reactivex/k0;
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

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "defaultItem is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/u1;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/observable/u1;-><init>(Lio/reactivex/g0;Ljava/lang/Object;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->S(Lio/reactivex/k0;)Lio/reactivex/k0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final v4(Lqb/o;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-",
            "Lio/reactivex/b0<",
            "TT;>;+",
            "Lio/reactivex/g0<",
            "TR;>;>;)",
            "Lio/reactivex/b0<",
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
    const-string v0, "selector is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    invoke-static {p0}, Lio/reactivex/internal/operators/observable/o1;->g(Lio/reactivex/b0;)Ljava/util/concurrent/Callable;

    .line 9
    move-result-object v0

    .line 10
    invoke-static {v0, p1}, Lio/reactivex/internal/operators/observable/t2;->y8(Ljava/util/concurrent/Callable;Lqb/o;)Lio/reactivex/b0;

    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final v5(Lqb/r;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/r<",
            "-TT;>;)",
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
    const-string v0, "predicate is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/l3;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/observable/l3;-><init>(Lio/reactivex/g0;Lqb/r;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final v6(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/b0;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            ")",
            "Lio/reactivex/b0<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 1
    const/4 v5, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move-wide v1, p1

    .line 4
    move-object v3, p3

    .line 5
    move-object v4, p4

    .line 6
    invoke-virtual/range {v0 .. v5}, Lio/reactivex/b0;->w6(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;Z)Lio/reactivex/b0;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final v7(JLjava/util/concurrent/TimeUnit;)Lio/reactivex/b0;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lio/reactivex/b0<",
            "Lio/reactivex/b0<",
            "TT;>;>;"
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

    .line 4
    move-result-object v4

    .line 5
    const-wide v5, 0x7fffffffffffffffL

    .line 10
    const/4 v7, 0x0

    .line 11
    move-object v0, p0

    .line 12
    move-wide v1, p1

    .line 13
    move-object v3, p3

    .line 14
    invoke-virtual/range {v0 .. v7}, Lio/reactivex/b0;->A7(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;JZ)Lio/reactivex/b0;

    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public final w(Lio/reactivex/i0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/i0<",
            "-TT;>;)V"
        }
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Lio/reactivex/internal/operators/observable/l;->b(Lio/reactivex/g0;Lio/reactivex/i0;)V

    .line 4
    return-void
.end method

.method public final w1(JLjava/util/concurrent/TimeUnit;)Lio/reactivex/b0;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lio/reactivex/b0<",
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

    .line 4
    move-result-object v4

    .line 5
    const/4 v5, 0x0

    .line 6
    move-object v0, p0

    .line 7
    move-wide v1, p1

    .line 8
    move-object v3, p3

    .line 9
    invoke-virtual/range {v0 .. v5}, Lio/reactivex/b0;->y1(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;Z)Lio/reactivex/b0;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final w2(Lqb/o;)Lio/reactivex/c;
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

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lio/reactivex/b0;->x2(Lqb/o;Z)Lio/reactivex/c;

    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public final w3()Lio/reactivex/s;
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
    new-instance v0, Lio/reactivex/internal/operators/observable/t1;

    .line 3
    invoke-direct {v0, p0}, Lio/reactivex/internal/operators/observable/t1;-><init>(Lio/reactivex/g0;)V

    .line 6
    invoke-static {v0}, Lio/reactivex/plugins/a;->Q(Lio/reactivex/s;)Lio/reactivex/s;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final w4(Lqb/o;I)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-",
            "Lio/reactivex/b0<",
            "TT;>;+",
            "Lio/reactivex/g0<",
            "TR;>;>;I)",
            "Lio/reactivex/b0<",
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
    const-string v0, "selector is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "bufferSize"

    .line 8
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 11
    invoke-static {p0, p2}, Lio/reactivex/internal/operators/observable/o1;->h(Lio/reactivex/b0;I)Ljava/util/concurrent/Callable;

    .line 14
    move-result-object p2

    .line 15
    invoke-static {p2, p1}, Lio/reactivex/internal/operators/observable/t2;->y8(Ljava/util/concurrent/Callable;Lqb/o;)Lio/reactivex/b0;

    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public final w5()Lio/reactivex/b0;
    .locals 2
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
    const/16 v0, 0x10

    .line 3
    invoke-virtual {p0, v0}, Lio/reactivex/b0;->Y6(I)Lio/reactivex/k0;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lio/reactivex/k0;->toObservable()Lio/reactivex/b0;

    .line 10
    move-result-object v0

    .line 11
    invoke-static {}, Lio/reactivex/internal/functions/a;->p()Ljava/util/Comparator;

    .line 14
    move-result-object v1

    .line 15
    invoke-static {v1}, Lio/reactivex/internal/functions/a;->o(Ljava/util/Comparator;)Lqb/o;

    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Lio/reactivex/b0;->z3(Lqb/o;)Lio/reactivex/b0;

    .line 22
    move-result-object v0

    .line 23
    invoke-static {}, Lio/reactivex/internal/functions/a;->k()Lqb/o;

    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v0, v1}, Lio/reactivex/b0;->y2(Lqb/o;)Lio/reactivex/b0;

    .line 30
    move-result-object v0

    .line 31
    return-object v0
.end method

.method public final w6(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;Z)Lio/reactivex/b0;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            "Z)",
            "Lio/reactivex/b0<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 1
    const-string v0, "unit is null"

    .line 3
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "scheduler is null"

    .line 8
    invoke-static {p4, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    new-instance v1, Lio/reactivex/internal/operators/observable/x3;

    .line 13
    move-object v2, p0

    .line 14
    move-wide v3, p1

    .line 15
    move-object v5, p3

    .line 16
    move-object v6, p4

    .line 17
    move v7, p5

    .line 18
    invoke-direct/range {v1 .. v7}, Lio/reactivex/internal/operators/observable/x3;-><init>(Lio/reactivex/b0;JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;Z)V

    .line 21
    invoke-static {v1}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method

.method public final w7(JLjava/util/concurrent/TimeUnit;J)Lio/reactivex/b0;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "J)",
            "Lio/reactivex/b0<",
            "Lio/reactivex/b0<",
            "TT;>;>;"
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

    .line 4
    move-result-object v4

    .line 5
    const/4 v7, 0x0

    .line 6
    move-object v0, p0

    .line 7
    move-wide v1, p1

    .line 8
    move-object v3, p3

    .line 9
    move-wide v5, p4

    .line 10
    invoke-virtual/range {v0 .. v7}, Lio/reactivex/b0;->A7(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;JZ)Lio/reactivex/b0;

    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final x(Lqb/g;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/g<",
            "-TT;>;)V"
        }
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lio/reactivex/internal/functions/a;->f:Lqb/g;

    .line 3
    sget-object v1, Lio/reactivex/internal/functions/a;->c:Lqb/a;

    .line 5
    invoke-static {p0, p1, v0, v1}, Lio/reactivex/internal/operators/observable/l;->c(Lio/reactivex/g0;Lqb/g;Lqb/g;Lqb/a;)V

    .line 8
    return-void
.end method

.method public final x1(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/b0;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            ")",
            "Lio/reactivex/b0<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 1
    const/4 v5, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move-wide v1, p1

    .line 4
    move-object v3, p3

    .line 5
    move-object v4, p4

    .line 6
    invoke-virtual/range {v0 .. v5}, Lio/reactivex/b0;->y1(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;Z)Lio/reactivex/b0;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final x2(Lqb/o;Z)Lio/reactivex/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/i;",
            ">;Z)",
            "Lio/reactivex/c;"
        }
    .end annotation

    .annotation runtime Lpb/d;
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
    new-instance v0, Lio/reactivex/internal/operators/observable/y0;

    .line 8
    invoke-direct {v0, p0, p1, p2}, Lio/reactivex/internal/operators/observable/y0;-><init>(Lio/reactivex/g0;Lqb/o;Z)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->O(Lio/reactivex/c;)Lio/reactivex/c;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final x3()Lio/reactivex/k0;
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
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/observable/u1;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lio/reactivex/internal/operators/observable/u1;-><init>(Lio/reactivex/g0;Ljava/lang/Object;)V

    .line 7
    invoke-static {v0}, Lio/reactivex/plugins/a;->S(Lio/reactivex/k0;)Lio/reactivex/k0;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final x4(Lqb/o;IJLjava/util/concurrent/TimeUnit;)Lio/reactivex/b0;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-",
            "Lio/reactivex/b0<",
            "TT;>;+",
            "Lio/reactivex/g0<",
            "TR;>;>;IJ",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lio/reactivex/b0<",
            "TR;>;"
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

    .line 4
    move-result-object v6

    .line 5
    move-object v0, p0

    .line 6
    move-object v1, p1

    .line 7
    move v2, p2

    .line 8
    move-wide v3, p3

    .line 9
    move-object v5, p5

    .line 10
    invoke-virtual/range {v0 .. v6}, Lio/reactivex/b0;->y4(Lqb/o;IJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/b0;

    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final x5(Ljava/util/Comparator;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Comparator<",
            "-TT;>;)",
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
    const-string v0, "sortFunction is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const/16 v0, 0x10

    .line 8
    invoke-virtual {p0, v0}, Lio/reactivex/b0;->Y6(I)Lio/reactivex/k0;

    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lio/reactivex/k0;->toObservable()Lio/reactivex/b0;

    .line 15
    move-result-object v0

    .line 16
    invoke-static {p1}, Lio/reactivex/internal/functions/a;->o(Ljava/util/Comparator;)Lqb/o;

    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {v0, p1}, Lio/reactivex/b0;->z3(Lqb/o;)Lio/reactivex/b0;

    .line 23
    move-result-object p1

    .line 24
    invoke-static {}, Lio/reactivex/internal/functions/a;->k()Lqb/o;

    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {p1, v0}, Lio/reactivex/b0;->y2(Lqb/o;)Lio/reactivex/b0;

    .line 31
    move-result-object p1

    .line 32
    return-object p1
.end method

.method public final x6(JLjava/util/concurrent/TimeUnit;Z)Lio/reactivex/b0;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Z)",
            "Lio/reactivex/b0<",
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

    .line 4
    move-result-object v4

    .line 5
    move-object v0, p0

    .line 6
    move-wide v1, p1

    .line 7
    move-object v3, p3

    .line 8
    move v5, p4

    .line 9
    invoke-virtual/range {v0 .. v5}, Lio/reactivex/b0;->w6(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;Z)Lio/reactivex/b0;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final x7(JLjava/util/concurrent/TimeUnit;JZ)Lio/reactivex/b0;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "JZ)",
            "Lio/reactivex/b0<",
            "Lio/reactivex/b0<",
            "TT;>;>;"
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

    .line 4
    move-result-object v4

    .line 5
    move-object v0, p0

    .line 6
    move-wide v1, p1

    .line 7
    move-object v3, p3

    .line 8
    move-wide v5, p4

    .line 9
    move v7, p6

    .line 10
    invoke-virtual/range {v0 .. v7}, Lio/reactivex/b0;->A7(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;JZ)Lio/reactivex/b0;

    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final y(Lqb/g;Lqb/g;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/g<",
            "-TT;>;",
            "Lqb/g<",
            "-",
            "Ljava/lang/Throwable;",
            ">;)V"
        }
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lio/reactivex/internal/functions/a;->c:Lqb/a;

    .line 3
    invoke-static {p0, p1, p2, v0}, Lio/reactivex/internal/operators/observable/l;->c(Lio/reactivex/g0;Lqb/g;Lqb/g;Lqb/a;)V

    .line 6
    return-void
.end method

.method public final y1(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;Z)Lio/reactivex/b0;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            "Z)",
            "Lio/reactivex/b0<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 1
    const-string v0, "unit is null"

    .line 3
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "scheduler is null"

    .line 8
    invoke-static {p4, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    new-instance v1, Lio/reactivex/internal/operators/observable/g0;

    .line 13
    move-object v2, p0

    .line 14
    move-wide v3, p1

    .line 15
    move-object v5, p3

    .line 16
    move-object v6, p4

    .line 17
    move v7, p5

    .line 18
    invoke-direct/range {v1 .. v7}, Lio/reactivex/internal/operators/observable/g0;-><init>(Lio/reactivex/g0;JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;Z)V

    .line 21
    invoke-static {v1}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method

.method public final y2(Lqb/o;)Lio/reactivex/b0;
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

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "mapper is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/b1;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/observable/b1;-><init>(Lio/reactivex/g0;Lqb/o;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final y3(Lio/reactivex/f0;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/f0<",
            "+TR;-TT;>;)",
            "Lio/reactivex/b0<",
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
    const-string v0, "lifter is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/v1;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/observable/v1;-><init>(Lio/reactivex/g0;Lio/reactivex/f0;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final y4(Lqb/o;IJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/b0;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-",
            "Lio/reactivex/b0<",
            "TT;>;+",
            "Lio/reactivex/g0<",
            "TR;>;>;IJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            ")",
            "Lio/reactivex/b0<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 1
    const-string v0, "selector is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "bufferSize"

    .line 8
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 11
    const-string v0, "unit is null"

    .line 13
    invoke-static {p5, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    const-string v0, "scheduler is null"

    .line 18
    invoke-static {p6, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 21
    move-object v1, p0

    .line 22
    move v2, p2

    .line 23
    move-wide v3, p3

    .line 24
    move-object v5, p5

    .line 25
    move-object v6, p6

    .line 26
    invoke-static/range {v1 .. v6}, Lio/reactivex/internal/operators/observable/o1;->i(Lio/reactivex/b0;IJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Ljava/util/concurrent/Callable;

    .line 29
    move-result-object p2

    .line 30
    invoke-static {p2, p1}, Lio/reactivex/internal/operators/observable/t2;->y8(Ljava/util/concurrent/Callable;Lqb/o;)Lio/reactivex/b0;

    .line 33
    move-result-object p1

    .line 34
    return-object p1
.end method

.method public final y5(Lio/reactivex/g0;)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/g0<",
            "+TT;>;)",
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
    const-string v0, "other is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const/4 v0, 0x2

    .line 7
    new-array v0, v0, [Lio/reactivex/g0;

    .line 9
    const/4 v1, 0x0

    .line 10
    aput-object p1, v0, v1

    .line 12
    const/4 p1, 0x1

    .line 13
    aput-object p0, v0, p1

    .line 15
    invoke-static {v0}, Lio/reactivex/b0;->y0([Lio/reactivex/g0;)Lio/reactivex/b0;

    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public final y6(JLjava/util/concurrent/TimeUnit;)Lio/reactivex/b0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lio/reactivex/b0<",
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
    invoke-virtual {p0, p1, p2, p3}, Lio/reactivex/b0;->r1(JLjava/util/concurrent/TimeUnit;)Lio/reactivex/b0;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final y7(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/b0;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            ")",
            "Lio/reactivex/b0<",
            "Lio/reactivex/b0<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 1
    const-wide v5, 0x7fffffffffffffffL

    .line 6
    const/4 v7, 0x0

    .line 7
    move-object v0, p0

    .line 8
    move-wide v1, p1

    .line 9
    move-object v3, p3

    .line 10
    move-object v4, p4

    .line 11
    invoke-virtual/range {v0 .. v7}, Lio/reactivex/b0;->A7(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;JZ)Lio/reactivex/b0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final z(Lqb/g;Lqb/g;Lqb/a;)V
    .locals 0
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
            ")V"
        }
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Lio/reactivex/internal/operators/observable/l;->c(Lio/reactivex/g0;Lqb/g;Lqb/g;Lqb/a;)V

    .line 4
    return-void
.end method

.method public final z1(JLjava/util/concurrent/TimeUnit;Z)Lio/reactivex/b0;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Z)",
            "Lio/reactivex/b0<",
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

    .line 4
    move-result-object v4

    .line 5
    move-object v0, p0

    .line 6
    move-wide v1, p1

    .line 7
    move-object v3, p3

    .line 8
    move v5, p4

    .line 9
    invoke-virtual/range {v0 .. v5}, Lio/reactivex/b0;->y1(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;Z)Lio/reactivex/b0;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final z2(Lqb/o;Lqb/c;)Lio/reactivex/b0;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+",
            "Ljava/lang/Iterable<",
            "+TU;>;>;",
            "Lqb/c<",
            "-TT;-TU;+TV;>;)",
            "Lio/reactivex/b0<",
            "TV;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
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
    const-string v0, "resultSelector is null"

    .line 8
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    invoke-static {p1}, Lio/reactivex/internal/operators/observable/o1;->a(Lqb/o;)Lqb/o;

    .line 14
    move-result-object v2

    .line 15
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 18
    move-result v5

    .line 19
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 22
    move-result v6

    .line 23
    const/4 v4, 0x0

    .line 24
    move-object v1, p0

    .line 25
    move-object v3, p2

    .line 26
    invoke-virtual/range {v1 .. v6}, Lio/reactivex/b0;->q2(Lqb/o;Lqb/c;ZII)Lio/reactivex/b0;

    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method

.method public final z3(Lqb/o;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TT;+TR;>;)",
            "Lio/reactivex/b0<",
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
    const-string v0, "mapper is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lio/reactivex/internal/operators/observable/w1;

    .line 8
    invoke-direct {v0, p0, p1}, Lio/reactivex/internal/operators/observable/w1;-><init>(Lio/reactivex/g0;Lqb/o;)V

    .line 11
    invoke-static {v0}, Lio/reactivex/plugins/a;->R(Lio/reactivex/b0;)Lio/reactivex/b0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final z4(Lqb/o;ILio/reactivex/j0;)Lio/reactivex/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-",
            "Lio/reactivex/b0<",
            "TT;>;+",
            "Lio/reactivex/g0<",
            "TR;>;>;I",
            "Lio/reactivex/j0;",
            ")",
            "Lio/reactivex/b0<",
            "TR;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 1
    const-string v0, "selector is null"

    .line 3
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "scheduler is null"

    .line 8
    invoke-static {p3, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    const-string v0, "bufferSize"

    .line 13
    invoke-static {p2, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 16
    invoke-static {p0, p2}, Lio/reactivex/internal/operators/observable/o1;->h(Lio/reactivex/b0;I)Ljava/util/concurrent/Callable;

    .line 19
    move-result-object p2

    .line 20
    invoke-static {p1, p3}, Lio/reactivex/internal/operators/observable/o1;->k(Lqb/o;Lio/reactivex/j0;)Lqb/o;

    .line 23
    move-result-object p1

    .line 24
    invoke-static {p2, p1}, Lio/reactivex/internal/operators/observable/t2;->y8(Ljava/util/concurrent/Callable;Lqb/o;)Lio/reactivex/b0;

    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public final z5(Ljava/lang/Iterable;)Lio/reactivex/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "+TT;>;)",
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
    invoke-static {p1}, Lio/reactivex/b0;->O2(Ljava/lang/Iterable;)Lio/reactivex/b0;

    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x2

    .line 6
    new-array v0, v0, [Lio/reactivex/g0;

    .line 8
    const/4 v1, 0x0

    .line 9
    aput-object p1, v0, v1

    .line 11
    const/4 p1, 0x1

    .line 12
    aput-object p0, v0, p1

    .line 14
    invoke-static {v0}, Lio/reactivex/b0;->y0([Lio/reactivex/g0;)Lio/reactivex/b0;

    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public final z6(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/b0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            ")",
            "Lio/reactivex/b0<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lio/reactivex/b0;->s1(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/b0;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final z7(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;J)Lio/reactivex/b0;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            "J)",
            "Lio/reactivex/b0<",
            "Lio/reactivex/b0<",
            "TT;>;>;"
        }
    .end annotation

    .annotation runtime Lpb/d;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 1
    const/4 v7, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move-wide v1, p1

    .line 4
    move-object v3, p3

    .line 5
    move-object v4, p4

    .line 6
    move-wide v5, p5

    .line 7
    invoke-virtual/range {v0 .. v7}, Lio/reactivex/b0;->A7(JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;JZ)Lio/reactivex/b0;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

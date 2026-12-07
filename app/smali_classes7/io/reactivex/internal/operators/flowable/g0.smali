.class public final Lio/reactivex/internal/operators/flowable/g0;
.super Lio/reactivex/l;
.source "FlowableCreate.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/flowable/g0$f;,
        Lio/reactivex/internal/operators/flowable/g0$c;,
        Lio/reactivex/internal/operators/flowable/g0$e;,
        Lio/reactivex/internal/operators/flowable/g0$d;,
        Lio/reactivex/internal/operators/flowable/g0$h;,
        Lio/reactivex/internal/operators/flowable/g0$g;,
        Lio/reactivex/internal/operators/flowable/g0$b;,
        Lio/reactivex/internal/operators/flowable/g0$i;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lio/reactivex/l<",
        "TT;>;"
    }
.end annotation


# instance fields
.field final a:Lio/reactivex/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/o<",
            "TT;>;"
        }
    .end annotation
.end field

.field final b:Lio/reactivex/b;


# direct methods
.method public constructor <init>(Lio/reactivex/o;Lio/reactivex/b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/o<",
            "TT;>;",
            "Lio/reactivex/b;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lio/reactivex/l;-><init>()V

    .line 4
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/g0;->a:Lio/reactivex/o;

    .line 6
    iput-object p2, p0, Lio/reactivex/internal/operators/flowable/g0;->b:Lio/reactivex/b;

    .line 8
    return-void
.end method


# virtual methods
.method public subscribeActual(Lorg/reactivestreams/v;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/v<",
            "-TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lio/reactivex/internal/operators/flowable/g0$a;->a:[I

    .line 3
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/g0;->b:Lio/reactivex/b;

    .line 5
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 8
    move-result v1

    .line 9
    aget v0, v0, v1

    .line 11
    const/4 v1, 0x1

    .line 12
    if-eq v0, v1, :cond_3

    .line 14
    const/4 v1, 0x2

    .line 15
    if-eq v0, v1, :cond_2

    .line 17
    const/4 v1, 0x3

    .line 18
    if-eq v0, v1, :cond_1

    .line 20
    const/4 v1, 0x4

    .line 21
    if-eq v0, v1, :cond_0

    .line 23
    new-instance v0, Lio/reactivex/internal/operators/flowable/g0$c;

    .line 25
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 28
    move-result v1

    .line 29
    invoke-direct {v0, p1, v1}, Lio/reactivex/internal/operators/flowable/g0$c;-><init>(Lorg/reactivestreams/v;I)V

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    new-instance v0, Lio/reactivex/internal/operators/flowable/g0$f;

    .line 35
    invoke-direct {v0, p1}, Lio/reactivex/internal/operators/flowable/g0$f;-><init>(Lorg/reactivestreams/v;)V

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    new-instance v0, Lio/reactivex/internal/operators/flowable/g0$d;

    .line 41
    invoke-direct {v0, p1}, Lio/reactivex/internal/operators/flowable/g0$b;-><init>(Lorg/reactivestreams/v;)V

    .line 44
    goto :goto_0

    .line 45
    :cond_2
    new-instance v0, Lio/reactivex/internal/operators/flowable/g0$e;

    .line 47
    invoke-direct {v0, p1}, Lio/reactivex/internal/operators/flowable/g0$b;-><init>(Lorg/reactivestreams/v;)V

    .line 50
    goto :goto_0

    .line 51
    :cond_3
    new-instance v0, Lio/reactivex/internal/operators/flowable/g0$g;

    .line 53
    invoke-direct {v0, p1}, Lio/reactivex/internal/operators/flowable/g0$b;-><init>(Lorg/reactivestreams/v;)V

    .line 56
    :goto_0
    invoke-interface {p1, v0}, Lorg/reactivestreams/v;->onSubscribe(Lorg/reactivestreams/w;)V

    .line 59
    :try_start_0
    iget-object p1, p0, Lio/reactivex/internal/operators/flowable/g0;->a:Lio/reactivex/o;

    .line 61
    invoke-interface {p1, v0}, Lio/reactivex/o;->a(Lio/reactivex/n;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 64
    return-void

    .line 65
    :catchall_0
    move-exception p1

    .line 66
    invoke-static {p1}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 69
    invoke-virtual {v0, p1}, Lio/reactivex/internal/operators/flowable/g0$b;->onError(Ljava/lang/Throwable;)V

    .line 72
    return-void
.end method

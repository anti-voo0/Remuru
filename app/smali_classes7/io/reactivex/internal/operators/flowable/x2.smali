.class public final Lio/reactivex/internal/operators/flowable/x2;
.super Lio/reactivex/l;
.source "FlowableRangeLong.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/flowable/x2$b;,
        Lio/reactivex/internal/operators/flowable/x2$c;,
        Lio/reactivex/internal/operators/flowable/x2$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lio/reactivex/l<",
        "Ljava/lang/Long;",
        ">;"
    }
.end annotation


# instance fields
.field final a:J

.field final b:J


# direct methods
.method public constructor <init>(JJ)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lio/reactivex/l;-><init>()V

    .line 4
    iput-wide p1, p0, Lio/reactivex/internal/operators/flowable/x2;->a:J

    .line 6
    add-long/2addr p1, p3

    .line 7
    iput-wide p1, p0, Lio/reactivex/internal/operators/flowable/x2;->b:J

    .line 9
    return-void
.end method


# virtual methods
.method public subscribeActual(Lorg/reactivestreams/v;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/v<",
            "-",
            "Ljava/lang/Long;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Lrb/a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    new-instance v1, Lio/reactivex/internal/operators/flowable/x2$b;

    .line 7
    move-object v2, p1

    .line 8
    check-cast v2, Lrb/a;

    .line 10
    iget-wide v3, p0, Lio/reactivex/internal/operators/flowable/x2;->a:J

    .line 12
    iget-wide v5, p0, Lio/reactivex/internal/operators/flowable/x2;->b:J

    .line 14
    invoke-direct/range {v1 .. v6}, Lio/reactivex/internal/operators/flowable/x2$b;-><init>(Lrb/a;JJ)V

    .line 17
    invoke-interface {p1, v1}, Lorg/reactivestreams/v;->onSubscribe(Lorg/reactivestreams/w;)V

    .line 20
    return-void

    .line 21
    :cond_0
    new-instance v2, Lio/reactivex/internal/operators/flowable/x2$c;

    .line 23
    iget-wide v4, p0, Lio/reactivex/internal/operators/flowable/x2;->a:J

    .line 25
    iget-wide v6, p0, Lio/reactivex/internal/operators/flowable/x2;->b:J

    .line 27
    move-object v3, p1

    .line 28
    invoke-direct/range {v2 .. v7}, Lio/reactivex/internal/operators/flowable/x2$c;-><init>(Lorg/reactivestreams/v;JJ)V

    .line 31
    invoke-interface {v3, v2}, Lorg/reactivestreams/v;->onSubscribe(Lorg/reactivestreams/w;)V

    .line 34
    return-void
.end method

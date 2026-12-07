.class public final Lio/reactivex/internal/operators/flowable/v4;
.super Lio/reactivex/internal/operators/flowable/a;
.source "FlowableWindow.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/flowable/v4$b;,
        Lio/reactivex/internal/operators/flowable/v4$c;,
        Lio/reactivex/internal/operators/flowable/v4$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lio/reactivex/internal/operators/flowable/a<",
        "TT;",
        "Lio/reactivex/l<",
        "TT;>;>;"
    }
.end annotation


# instance fields
.field final b:J

.field final c:J

.field final d:I


# direct methods
.method public constructor <init>(Lio/reactivex/l;JJI)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/l<",
            "TT;>;JJI)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lio/reactivex/internal/operators/flowable/a;-><init>(Lio/reactivex/l;)V

    .line 4
    iput-wide p2, p0, Lio/reactivex/internal/operators/flowable/v4;->b:J

    .line 6
    iput-wide p4, p0, Lio/reactivex/internal/operators/flowable/v4;->c:J

    .line 8
    iput p6, p0, Lio/reactivex/internal/operators/flowable/v4;->d:I

    .line 10
    return-void
.end method


# virtual methods
.method public subscribeActual(Lorg/reactivestreams/v;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/v<",
            "-",
            "Lio/reactivex/l<",
            "TT;>;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Lio/reactivex/internal/operators/flowable/v4;->c:J

    .line 3
    iget-wide v2, p0, Lio/reactivex/internal/operators/flowable/v4;->b:J

    .line 5
    cmp-long v4, v0, v2

    .line 7
    if-nez v4, :cond_0

    .line 9
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/a;->a:Lio/reactivex/l;

    .line 11
    new-instance v1, Lio/reactivex/internal/operators/flowable/v4$a;

    .line 13
    iget-wide v2, p0, Lio/reactivex/internal/operators/flowable/v4;->b:J

    .line 15
    iget v4, p0, Lio/reactivex/internal/operators/flowable/v4;->d:I

    .line 17
    invoke-direct {v1, p1, v2, v3, v4}, Lio/reactivex/internal/operators/flowable/v4$a;-><init>(Lorg/reactivestreams/v;JI)V

    .line 20
    invoke-virtual {v0, v1}, Lio/reactivex/l;->subscribe(Lio/reactivex/q;)V

    .line 23
    return-void

    .line 24
    :cond_0
    cmp-long v0, v0, v2

    .line 26
    if-lez v0, :cond_1

    .line 28
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/a;->a:Lio/reactivex/l;

    .line 30
    new-instance v1, Lio/reactivex/internal/operators/flowable/v4$c;

    .line 32
    iget-wide v3, p0, Lio/reactivex/internal/operators/flowable/v4;->b:J

    .line 34
    iget-wide v5, p0, Lio/reactivex/internal/operators/flowable/v4;->c:J

    .line 36
    iget v7, p0, Lio/reactivex/internal/operators/flowable/v4;->d:I

    .line 38
    move-object v2, p1

    .line 39
    invoke-direct/range {v1 .. v7}, Lio/reactivex/internal/operators/flowable/v4$c;-><init>(Lorg/reactivestreams/v;JJI)V

    .line 42
    invoke-virtual {v0, v1}, Lio/reactivex/l;->subscribe(Lio/reactivex/q;)V

    .line 45
    return-void

    .line 46
    :cond_1
    move-object v2, p1

    .line 47
    iget-object p1, p0, Lio/reactivex/internal/operators/flowable/a;->a:Lio/reactivex/l;

    .line 49
    move-object v3, v2

    .line 50
    new-instance v2, Lio/reactivex/internal/operators/flowable/v4$b;

    .line 52
    iget-wide v4, p0, Lio/reactivex/internal/operators/flowable/v4;->b:J

    .line 54
    iget-wide v6, p0, Lio/reactivex/internal/operators/flowable/v4;->c:J

    .line 56
    iget v8, p0, Lio/reactivex/internal/operators/flowable/v4;->d:I

    .line 58
    invoke-direct/range {v2 .. v8}, Lio/reactivex/internal/operators/flowable/v4$b;-><init>(Lorg/reactivestreams/v;JJI)V

    .line 61
    invoke-virtual {p1, v2}, Lio/reactivex/l;->subscribe(Lio/reactivex/q;)V

    .line 64
    return-void
.end method

.class public final Lio/reactivex/internal/operators/flowable/u0;
.super Lio/reactivex/internal/operators/flowable/a;
.source "FlowableElementAt.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/flowable/u0$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lio/reactivex/internal/operators/flowable/a<",
        "TT;TT;>;"
    }
.end annotation


# instance fields
.field final b:J

.field final c:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field final d:Z


# direct methods
.method public constructor <init>(Lio/reactivex/l;JLjava/lang/Object;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/l<",
            "TT;>;JTT;Z)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lio/reactivex/internal/operators/flowable/a;-><init>(Lio/reactivex/l;)V

    .line 4
    iput-wide p2, p0, Lio/reactivex/internal/operators/flowable/u0;->b:J

    .line 6
    iput-object p4, p0, Lio/reactivex/internal/operators/flowable/u0;->c:Ljava/lang/Object;

    .line 8
    iput-boolean p5, p0, Lio/reactivex/internal/operators/flowable/u0;->d:Z

    .line 10
    return-void
.end method


# virtual methods
.method protected subscribeActual(Lorg/reactivestreams/v;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/v<",
            "-TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/a;->a:Lio/reactivex/l;

    .line 3
    new-instance v1, Lio/reactivex/internal/operators/flowable/u0$a;

    .line 5
    iget-wide v3, p0, Lio/reactivex/internal/operators/flowable/u0;->b:J

    .line 7
    iget-object v5, p0, Lio/reactivex/internal/operators/flowable/u0;->c:Ljava/lang/Object;

    .line 9
    iget-boolean v6, p0, Lio/reactivex/internal/operators/flowable/u0;->d:Z

    .line 11
    move-object v2, p1

    .line 12
    invoke-direct/range {v1 .. v6}, Lio/reactivex/internal/operators/flowable/u0$a;-><init>(Lorg/reactivestreams/v;JLjava/lang/Object;Z)V

    .line 15
    invoke-virtual {v0, v1}, Lio/reactivex/l;->subscribe(Lio/reactivex/q;)V

    .line 18
    return-void
.end method

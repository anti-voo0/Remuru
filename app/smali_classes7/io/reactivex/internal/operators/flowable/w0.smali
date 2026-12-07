.class public final Lio/reactivex/internal/operators/flowable/w0;
.super Lio/reactivex/k0;
.source "FlowableElementAtSingle.java"

# interfaces
.implements Lrb/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/flowable/w0$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lio/reactivex/k0<",
        "TT;>;",
        "Lrb/b<",
        "TT;>;"
    }
.end annotation


# instance fields
.field final a:Lio/reactivex/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/l<",
            "TT;>;"
        }
    .end annotation
.end field

.field final b:J

.field final c:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lio/reactivex/l;JLjava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/l<",
            "TT;>;JTT;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lio/reactivex/k0;-><init>()V

    .line 4
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/w0;->a:Lio/reactivex/l;

    .line 6
    iput-wide p2, p0, Lio/reactivex/internal/operators/flowable/w0;->b:J

    .line 8
    iput-object p4, p0, Lio/reactivex/internal/operators/flowable/w0;->c:Ljava/lang/Object;

    .line 10
    return-void
.end method


# virtual methods
.method public c()Lio/reactivex/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lio/reactivex/l<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/flowable/u0;

    .line 3
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/w0;->a:Lio/reactivex/l;

    .line 5
    iget-wide v2, p0, Lio/reactivex/internal/operators/flowable/w0;->b:J

    .line 7
    iget-object v4, p0, Lio/reactivex/internal/operators/flowable/w0;->c:Ljava/lang/Object;

    .line 9
    const/4 v5, 0x1

    .line 10
    invoke-direct/range {v0 .. v5}, Lio/reactivex/internal/operators/flowable/u0;-><init>(Lio/reactivex/l;JLjava/lang/Object;Z)V

    .line 13
    invoke-static {v0}, Lio/reactivex/plugins/a;->P(Lio/reactivex/l;)Lio/reactivex/l;

    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method protected subscribeActual(Lio/reactivex/n0;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/n0<",
            "-TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/w0;->a:Lio/reactivex/l;

    .line 3
    new-instance v1, Lio/reactivex/internal/operators/flowable/w0$a;

    .line 5
    iget-wide v2, p0, Lio/reactivex/internal/operators/flowable/w0;->b:J

    .line 7
    iget-object v4, p0, Lio/reactivex/internal/operators/flowable/w0;->c:Ljava/lang/Object;

    .line 9
    invoke-direct {v1, p1, v2, v3, v4}, Lio/reactivex/internal/operators/flowable/w0$a;-><init>(Lio/reactivex/n0;JLjava/lang/Object;)V

    .line 12
    invoke-virtual {v0, v1}, Lio/reactivex/l;->subscribe(Lio/reactivex/q;)V

    .line 15
    return-void
.end method

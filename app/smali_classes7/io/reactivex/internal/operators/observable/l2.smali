.class public final Lio/reactivex/internal/operators/observable/l2;
.super Lio/reactivex/b0;
.source "ObservableRangeLong.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/observable/l2$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lio/reactivex/b0<",
        "Ljava/lang/Long;",
        ">;"
    }
.end annotation


# instance fields
.field private final a:J

.field private final b:J


# direct methods
.method public constructor <init>(JJ)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lio/reactivex/b0;-><init>()V

    .line 4
    iput-wide p1, p0, Lio/reactivex/internal/operators/observable/l2;->a:J

    .line 6
    iput-wide p3, p0, Lio/reactivex/internal/operators/observable/l2;->b:J

    .line 8
    return-void
.end method


# virtual methods
.method protected H5(Lio/reactivex/i0;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/i0<",
            "-",
            "Ljava/lang/Long;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/observable/l2$a;

    .line 3
    iget-wide v2, p0, Lio/reactivex/internal/operators/observable/l2;->a:J

    .line 5
    iget-wide v4, p0, Lio/reactivex/internal/operators/observable/l2;->b:J

    .line 7
    add-long/2addr v4, v2

    .line 8
    move-object v1, p1

    .line 9
    invoke-direct/range {v0 .. v5}, Lio/reactivex/internal/operators/observable/l2$a;-><init>(Lio/reactivex/i0;JJ)V

    .line 12
    invoke-interface {v1, v0}, Lio/reactivex/i0;->onSubscribe(Lio/reactivex/disposables/c;)V

    .line 15
    invoke-virtual {v0}, Lio/reactivex/internal/operators/observable/l2$a;->run()V

    .line 18
    return-void
.end method

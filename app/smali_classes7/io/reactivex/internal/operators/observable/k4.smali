.class public final Lio/reactivex/internal/operators/observable/k4;
.super Lio/reactivex/internal/operators/observable/a;
.source "ObservableWindowTimed.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/observable/k4$c;,
        Lio/reactivex/internal/operators/observable/k4$a;,
        Lio/reactivex/internal/operators/observable/k4$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lio/reactivex/internal/operators/observable/a<",
        "TT;",
        "Lio/reactivex/b0<",
        "TT;>;>;"
    }
.end annotation


# instance fields
.field final b:J

.field final c:J

.field final d:Ljava/util/concurrent/TimeUnit;

.field final e:Lio/reactivex/j0;

.field final f:J

.field final g:I

.field final h:Z


# direct methods
.method public constructor <init>(Lio/reactivex/g0;JJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;JIZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/g0<",
            "TT;>;JJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            "JIZ)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lio/reactivex/internal/operators/observable/a;-><init>(Lio/reactivex/g0;)V

    .line 4
    iput-wide p2, p0, Lio/reactivex/internal/operators/observable/k4;->b:J

    .line 6
    iput-wide p4, p0, Lio/reactivex/internal/operators/observable/k4;->c:J

    .line 8
    iput-object p6, p0, Lio/reactivex/internal/operators/observable/k4;->d:Ljava/util/concurrent/TimeUnit;

    .line 10
    iput-object p7, p0, Lio/reactivex/internal/operators/observable/k4;->e:Lio/reactivex/j0;

    .line 12
    iput-wide p8, p0, Lio/reactivex/internal/operators/observable/k4;->f:J

    .line 14
    iput p10, p0, Lio/reactivex/internal/operators/observable/k4;->g:I

    .line 16
    iput-boolean p11, p0, Lio/reactivex/internal/operators/observable/k4;->h:Z

    .line 18
    return-void
.end method


# virtual methods
.method public H5(Lio/reactivex/i0;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/i0<",
            "-",
            "Lio/reactivex/b0<",
            "TT;>;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v1, Lio/reactivex/observers/m;

    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {v1, p1, v0}, Lio/reactivex/observers/m;-><init>(Lio/reactivex/i0;Z)V

    .line 7
    iget-wide v2, p0, Lio/reactivex/internal/operators/observable/k4;->b:J

    .line 9
    iget-wide v4, p0, Lio/reactivex/internal/operators/observable/k4;->c:J

    .line 11
    cmp-long p1, v2, v4

    .line 13
    if-nez p1, :cond_1

    .line 15
    iget-wide v7, p0, Lio/reactivex/internal/operators/observable/k4;->f:J

    .line 17
    const-wide v4, 0x7fffffffffffffffL

    .line 22
    cmp-long p1, v7, v4

    .line 24
    if-nez p1, :cond_0

    .line 26
    iget-object p1, p0, Lio/reactivex/internal/operators/observable/a;->a:Lio/reactivex/g0;

    .line 28
    new-instance v0, Lio/reactivex/internal/operators/observable/k4$b;

    .line 30
    iget-object v4, p0, Lio/reactivex/internal/operators/observable/k4;->d:Ljava/util/concurrent/TimeUnit;

    .line 32
    iget-object v5, p0, Lio/reactivex/internal/operators/observable/k4;->e:Lio/reactivex/j0;

    .line 34
    iget v6, p0, Lio/reactivex/internal/operators/observable/k4;->g:I

    .line 36
    invoke-direct/range {v0 .. v6}, Lio/reactivex/internal/operators/observable/k4$b;-><init>(Lio/reactivex/i0;JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;I)V

    .line 39
    invoke-interface {p1, v0}, Lio/reactivex/g0;->b(Lio/reactivex/i0;)V

    .line 42
    return-void

    .line 43
    :cond_0
    iget-object p1, p0, Lio/reactivex/internal/operators/observable/a;->a:Lio/reactivex/g0;

    .line 45
    new-instance v0, Lio/reactivex/internal/operators/observable/k4$a;

    .line 47
    iget-object v4, p0, Lio/reactivex/internal/operators/observable/k4;->d:Ljava/util/concurrent/TimeUnit;

    .line 49
    iget-object v5, p0, Lio/reactivex/internal/operators/observable/k4;->e:Lio/reactivex/j0;

    .line 51
    iget v6, p0, Lio/reactivex/internal/operators/observable/k4;->g:I

    .line 53
    iget-boolean v9, p0, Lio/reactivex/internal/operators/observable/k4;->h:Z

    .line 55
    invoke-direct/range {v0 .. v9}, Lio/reactivex/internal/operators/observable/k4$a;-><init>(Lio/reactivex/i0;JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;IJZ)V

    .line 58
    invoke-interface {p1, v0}, Lio/reactivex/g0;->b(Lio/reactivex/i0;)V

    .line 61
    return-void

    .line 62
    :cond_1
    iget-object p1, p0, Lio/reactivex/internal/operators/observable/a;->a:Lio/reactivex/g0;

    .line 64
    new-instance v0, Lio/reactivex/internal/operators/observable/k4$c;

    .line 66
    iget-object v6, p0, Lio/reactivex/internal/operators/observable/k4;->d:Ljava/util/concurrent/TimeUnit;

    .line 68
    iget-object v7, p0, Lio/reactivex/internal/operators/observable/k4;->e:Lio/reactivex/j0;

    .line 70
    invoke-virtual {v7}, Lio/reactivex/j0;->d()Lio/reactivex/j0$c;

    .line 73
    move-result-object v7

    .line 74
    iget v8, p0, Lio/reactivex/internal/operators/observable/k4;->g:I

    .line 76
    invoke-direct/range {v0 .. v8}, Lio/reactivex/internal/operators/observable/k4$c;-><init>(Lio/reactivex/i0;JJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0$c;I)V

    .line 79
    invoke-interface {p1, v0}, Lio/reactivex/g0;->b(Lio/reactivex/i0;)V

    .line 82
    return-void
.end method

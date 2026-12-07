.class final Lio/reactivex/internal/operators/observable/o1$b;
.super Ljava/lang/Object;
.source "ObservableInternalHelper.java"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/reactivex/internal/operators/observable/o1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Ljava/util/concurrent/Callable<",
        "Lio/reactivex/observables/a<",
        "TT;>;>;"
    }
.end annotation


# instance fields
.field private final a:Lio/reactivex/b0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/b0<",
            "TT;>;"
        }
    .end annotation
.end field

.field private final b:I

.field private final c:J

.field private final d:Ljava/util/concurrent/TimeUnit;

.field private final e:Lio/reactivex/j0;


# direct methods
.method constructor <init>(Lio/reactivex/b0;IJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/b0<",
            "TT;>;IJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lio/reactivex/internal/operators/observable/o1$b;->a:Lio/reactivex/b0;

    .line 6
    iput p2, p0, Lio/reactivex/internal/operators/observable/o1$b;->b:I

    .line 8
    iput-wide p3, p0, Lio/reactivex/internal/operators/observable/o1$b;->c:J

    .line 10
    iput-object p5, p0, Lio/reactivex/internal/operators/observable/o1$b;->d:Ljava/util/concurrent/TimeUnit;

    .line 12
    iput-object p6, p0, Lio/reactivex/internal/operators/observable/o1$b;->e:Lio/reactivex/j0;

    .line 14
    return-void
.end method


# virtual methods
.method public a()Lio/reactivex/observables/a;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lio/reactivex/observables/a<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/o1$b;->a:Lio/reactivex/b0;

    .line 3
    iget v1, p0, Lio/reactivex/internal/operators/observable/o1$b;->b:I

    .line 5
    iget-wide v2, p0, Lio/reactivex/internal/operators/observable/o1$b;->c:J

    .line 7
    iget-object v4, p0, Lio/reactivex/internal/operators/observable/o1$b;->d:Ljava/util/concurrent/TimeUnit;

    .line 9
    iget-object v5, p0, Lio/reactivex/internal/operators/observable/o1$b;->e:Lio/reactivex/j0;

    .line 11
    invoke-virtual/range {v0 .. v5}, Lio/reactivex/b0;->G4(IJLjava/util/concurrent/TimeUnit;Lio/reactivex/j0;)Lio/reactivex/observables/a;

    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method public bridge synthetic call()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/o1$b;->a()Lio/reactivex/observables/a;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

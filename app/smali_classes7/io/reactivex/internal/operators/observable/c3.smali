.class public final Lio/reactivex/internal/operators/observable/c3;
.super Lio/reactivex/b0;
.source "ObservableSequenceEqual.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/observable/c3$b;,
        Lio/reactivex/internal/operators/observable/c3$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lio/reactivex/b0<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field final a:Lio/reactivex/g0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/g0<",
            "+TT;>;"
        }
    .end annotation
.end field

.field final b:Lio/reactivex/g0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/g0<",
            "+TT;>;"
        }
    .end annotation
.end field

.field final c:Lqb/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/d<",
            "-TT;-TT;>;"
        }
    .end annotation
.end field

.field final d:I


# direct methods
.method public constructor <init>(Lio/reactivex/g0;Lio/reactivex/g0;Lqb/d;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/g0<",
            "+TT;>;",
            "Lio/reactivex/g0<",
            "+TT;>;",
            "Lqb/d<",
            "-TT;-TT;>;I)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lio/reactivex/b0;-><init>()V

    .line 4
    iput-object p1, p0, Lio/reactivex/internal/operators/observable/c3;->a:Lio/reactivex/g0;

    .line 6
    iput-object p2, p0, Lio/reactivex/internal/operators/observable/c3;->b:Lio/reactivex/g0;

    .line 8
    iput-object p3, p0, Lio/reactivex/internal/operators/observable/c3;->c:Lqb/d;

    .line 10
    iput p4, p0, Lio/reactivex/internal/operators/observable/c3;->d:I

    .line 12
    return-void
.end method


# virtual methods
.method public H5(Lio/reactivex/i0;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/i0<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/observable/c3$a;

    .line 3
    iget v2, p0, Lio/reactivex/internal/operators/observable/c3;->d:I

    .line 5
    iget-object v3, p0, Lio/reactivex/internal/operators/observable/c3;->a:Lio/reactivex/g0;

    .line 7
    iget-object v4, p0, Lio/reactivex/internal/operators/observable/c3;->b:Lio/reactivex/g0;

    .line 9
    iget-object v5, p0, Lio/reactivex/internal/operators/observable/c3;->c:Lqb/d;

    .line 11
    move-object v1, p1

    .line 12
    invoke-direct/range {v0 .. v5}, Lio/reactivex/internal/operators/observable/c3$a;-><init>(Lio/reactivex/i0;ILio/reactivex/g0;Lio/reactivex/g0;Lqb/d;)V

    .line 15
    invoke-interface {v1, v0}, Lio/reactivex/i0;->onSubscribe(Lio/reactivex/disposables/c;)V

    .line 18
    invoke-virtual {v0}, Lio/reactivex/internal/operators/observable/c3$a;->d()V

    .line 21
    return-void
.end method

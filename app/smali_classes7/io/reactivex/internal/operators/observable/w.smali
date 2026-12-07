.class public final Lio/reactivex/internal/operators/observable/w;
.super Lio/reactivex/internal/operators/observable/a;
.source "ObservableConcatMapEager.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/observable/w$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Lio/reactivex/internal/operators/observable/a<",
        "TT;TR;>;"
    }
.end annotation


# instance fields
.field final b:Lqb/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/g0<",
            "+TR;>;>;"
        }
    .end annotation
.end field

.field final c:Lio/reactivex/internal/util/j;

.field final d:I

.field final e:I


# direct methods
.method public constructor <init>(Lio/reactivex/g0;Lqb/o;Lio/reactivex/internal/util/j;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/g0<",
            "TT;>;",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/g0<",
            "+TR;>;>;",
            "Lio/reactivex/internal/util/j;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lio/reactivex/internal/operators/observable/a;-><init>(Lio/reactivex/g0;)V

    .line 4
    iput-object p2, p0, Lio/reactivex/internal/operators/observable/w;->b:Lqb/o;

    .line 6
    iput-object p3, p0, Lio/reactivex/internal/operators/observable/w;->c:Lio/reactivex/internal/util/j;

    .line 8
    iput p4, p0, Lio/reactivex/internal/operators/observable/w;->d:I

    .line 10
    iput p5, p0, Lio/reactivex/internal/operators/observable/w;->e:I

    .line 12
    return-void
.end method


# virtual methods
.method protected H5(Lio/reactivex/i0;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/i0<",
            "-TR;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/a;->a:Lio/reactivex/g0;

    .line 3
    new-instance v1, Lio/reactivex/internal/operators/observable/w$a;

    .line 5
    iget-object v3, p0, Lio/reactivex/internal/operators/observable/w;->b:Lqb/o;

    .line 7
    iget v4, p0, Lio/reactivex/internal/operators/observable/w;->d:I

    .line 9
    iget v5, p0, Lio/reactivex/internal/operators/observable/w;->e:I

    .line 11
    iget-object v6, p0, Lio/reactivex/internal/operators/observable/w;->c:Lio/reactivex/internal/util/j;

    .line 13
    move-object v2, p1

    .line 14
    invoke-direct/range {v1 .. v6}, Lio/reactivex/internal/operators/observable/w$a;-><init>(Lio/reactivex/i0;Lqb/o;IILio/reactivex/internal/util/j;)V

    .line 17
    invoke-interface {v0, v1}, Lio/reactivex/g0;->b(Lio/reactivex/i0;)V

    .line 20
    return-void
.end method

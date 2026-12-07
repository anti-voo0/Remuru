.class public final Lio/reactivex/internal/operators/parallel/l;
.super Lio/reactivex/parallel/b;
.source "ParallelPeek.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/parallel/l$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lio/reactivex/parallel/b<",
        "TT;>;"
    }
.end annotation


# instance fields
.field final a:Lio/reactivex/parallel/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/parallel/b<",
            "TT;>;"
        }
    .end annotation
.end field

.field final b:Lqb/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/g<",
            "-TT;>;"
        }
    .end annotation
.end field

.field final c:Lqb/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/g<",
            "-TT;>;"
        }
    .end annotation
.end field

.field final d:Lqb/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/g<",
            "-",
            "Ljava/lang/Throwable;",
            ">;"
        }
    .end annotation
.end field

.field final e:Lqb/a;

.field final f:Lqb/a;

.field final g:Lqb/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/g<",
            "-",
            "Lorg/reactivestreams/w;",
            ">;"
        }
    .end annotation
.end field

.field final h:Lqb/q;

.field final i:Lqb/a;


# direct methods
.method public constructor <init>(Lio/reactivex/parallel/b;Lqb/g;Lqb/g;Lqb/g;Lqb/a;Lqb/a;Lqb/g;Lqb/q;Lqb/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/parallel/b<",
            "TT;>;",
            "Lqb/g<",
            "-TT;>;",
            "Lqb/g<",
            "-TT;>;",
            "Lqb/g<",
            "-",
            "Ljava/lang/Throwable;",
            ">;",
            "Lqb/a;",
            "Lqb/a;",
            "Lqb/g<",
            "-",
            "Lorg/reactivestreams/w;",
            ">;",
            "Lqb/q;",
            "Lqb/a;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lio/reactivex/parallel/b;-><init>()V

    .line 4
    iput-object p1, p0, Lio/reactivex/internal/operators/parallel/l;->a:Lio/reactivex/parallel/b;

    .line 6
    const-string p1, "onNext is null"

    .line 8
    invoke-static {p2, p1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    check-cast p2, Lqb/g;

    .line 13
    iput-object p2, p0, Lio/reactivex/internal/operators/parallel/l;->b:Lqb/g;

    .line 15
    const-string p1, "onAfterNext is null"

    .line 17
    invoke-static {p3, p1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 20
    check-cast p3, Lqb/g;

    .line 22
    iput-object p3, p0, Lio/reactivex/internal/operators/parallel/l;->c:Lqb/g;

    .line 24
    const-string p1, "onError is null"

    .line 26
    invoke-static {p4, p1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 29
    check-cast p4, Lqb/g;

    .line 31
    iput-object p4, p0, Lio/reactivex/internal/operators/parallel/l;->d:Lqb/g;

    .line 33
    const-string p1, "onComplete is null"

    .line 35
    invoke-static {p5, p1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 38
    check-cast p5, Lqb/a;

    .line 40
    iput-object p5, p0, Lio/reactivex/internal/operators/parallel/l;->e:Lqb/a;

    .line 42
    const-string p1, "onAfterTerminated is null"

    .line 44
    invoke-static {p6, p1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 47
    check-cast p6, Lqb/a;

    .line 49
    iput-object p6, p0, Lio/reactivex/internal/operators/parallel/l;->f:Lqb/a;

    .line 51
    const-string p1, "onSubscribe is null"

    .line 53
    invoke-static {p7, p1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 56
    check-cast p7, Lqb/g;

    .line 58
    iput-object p7, p0, Lio/reactivex/internal/operators/parallel/l;->g:Lqb/g;

    .line 60
    const-string p1, "onRequest is null"

    .line 62
    invoke-static {p8, p1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 65
    check-cast p8, Lqb/q;

    .line 67
    iput-object p8, p0, Lio/reactivex/internal/operators/parallel/l;->h:Lqb/q;

    .line 69
    const-string p1, "onCancel is null"

    .line 71
    invoke-static {p9, p1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 74
    check-cast p9, Lqb/a;

    .line 76
    iput-object p9, p0, Lio/reactivex/internal/operators/parallel/l;->i:Lqb/a;

    .line 78
    return-void
.end method


# virtual methods
.method public F()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/parallel/l;->a:Lio/reactivex/parallel/b;

    .line 3
    invoke-virtual {v0}, Lio/reactivex/parallel/b;->F()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public Q([Lorg/reactivestreams/v;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lorg/reactivestreams/v<",
            "-TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lio/reactivex/parallel/b;->U([Lorg/reactivestreams/v;)Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    array-length v0, p1

    .line 9
    new-array v1, v0, [Lorg/reactivestreams/v;

    .line 11
    const/4 v2, 0x0

    .line 12
    :goto_0
    if-ge v2, v0, :cond_1

    .line 14
    new-instance v3, Lio/reactivex/internal/operators/parallel/l$a;

    .line 16
    aget-object v4, p1, v2

    .line 18
    invoke-direct {v3, v4, p0}, Lio/reactivex/internal/operators/parallel/l$a;-><init>(Lorg/reactivestreams/v;Lio/reactivex/internal/operators/parallel/l;)V

    .line 21
    aput-object v3, v1, v2

    .line 23
    add-int/lit8 v2, v2, 0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_1
    iget-object p1, p0, Lio/reactivex/internal/operators/parallel/l;->a:Lio/reactivex/parallel/b;

    .line 28
    invoke-virtual {p1, v1}, Lio/reactivex/parallel/b;->Q([Lorg/reactivestreams/v;)V

    .line 31
    return-void
.end method

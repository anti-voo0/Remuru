.class final Landroidx/constraintlayout/compose/carousel/b$c;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "CarouselSwipeable.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/constraintlayout/compose/carousel/b;->i(FLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Landroidx/compose/foundation/gestures/f2;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\u0008\u0000\u0010\u0000*\u00020\u0001H\u008a@\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "T",
        "Landroidx/compose/foundation/gestures/f2;",
        "",
        "<anonymous>",
        "(Landroidx/compose/foundation/gestures/f2;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.constraintlayout.compose.carousel.CarouselSwipeableState$animateInternalToOffset$2"
    f = "CarouselSwipeable.kt"
    i = {}
    l = {
        0xd1
    }
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation


# instance fields
.field a:I

.field private synthetic b:Ljava/lang/Object;

.field final synthetic c:Landroidx/constraintlayout/compose/carousel/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/constraintlayout/compose/carousel/b<",
            "TT;>;"
        }
    .end annotation
.end field

.field final synthetic d:F

.field final synthetic e:Landroidx/compose/animation/core/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/constraintlayout/compose/carousel/b;FLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/constraintlayout/compose/carousel/b<",
            "TT;>;F",
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/constraintlayout/compose/carousel/b$c;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/compose/carousel/b$c;->c:Landroidx/constraintlayout/compose/carousel/b;

    .line 3
    iput p2, p0, Landroidx/constraintlayout/compose/carousel/b$c;->d:F

    .line 5
    iput-object p3, p0, Landroidx/constraintlayout/compose/carousel/b$c;->e:Landroidx/compose/animation/core/n;

    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/constraintlayout/compose/carousel/b$c;

    .line 3
    iget-object v1, p0, Landroidx/constraintlayout/compose/carousel/b$c;->c:Landroidx/constraintlayout/compose/carousel/b;

    .line 5
    iget v2, p0, Landroidx/constraintlayout/compose/carousel/b$c;->d:F

    .line 7
    iget-object v3, p0, Landroidx/constraintlayout/compose/carousel/b$c;->e:Landroidx/compose/animation/core/n;

    .line 9
    invoke-direct {v0, v1, v2, v3, p2}, Landroidx/constraintlayout/compose/carousel/b$c;-><init>(Landroidx/constraintlayout/compose/carousel/b;FLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)V

    .line 12
    iput-object p1, v0, Landroidx/constraintlayout/compose/carousel/b$c;->b:Ljava/lang/Object;

    .line 14
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/foundation/gestures/f2;

    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/constraintlayout/compose/carousel/b$c;->j(Landroidx/compose/foundation/gestures/f2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .prologue
    .line 1
    sget-object v8, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v0, p0, Landroidx/constraintlayout/compose/carousel/b$c;->a:I

    .line 5
    const/4 v9, 0x0

    .line 6
    const/4 v10, 0x0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-eqz v0, :cond_1

    .line 10
    if-ne v0, v1, :cond_0

    .line 12
    :try_start_0
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception v0

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 20
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 22
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    throw v0

    .line 26
    :cond_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 29
    iget-object v0, p0, Landroidx/constraintlayout/compose/carousel/b$c;->b:Ljava/lang/Object;

    .line 31
    check-cast v0, Landroidx/compose/foundation/gestures/f2;

    .line 33
    new-instance v2, Lkotlin/jvm/internal/Ref$FloatRef;

    .line 35
    invoke-direct {v2}, Lkotlin/jvm/internal/Ref$FloatRef;-><init>()V

    .line 38
    iget-object v3, p0, Landroidx/constraintlayout/compose/carousel/b$c;->c:Landroidx/constraintlayout/compose/carousel/b;

    .line 40
    invoke-static {v3}, Landroidx/constraintlayout/compose/carousel/b;->b(Landroidx/constraintlayout/compose/carousel/b;)Landroidx/compose/runtime/b5;

    .line 43
    move-result-object v3

    .line 44
    invoke-interface {v3}, Landroidx/compose/runtime/b5;->d()F

    .line 47
    move-result v3

    .line 48
    iput v3, v2, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 50
    iget-object v3, p0, Landroidx/constraintlayout/compose/carousel/b$c;->c:Landroidx/constraintlayout/compose/carousel/b;

    .line 52
    invoke-static {v3}, Landroidx/constraintlayout/compose/carousel/b;->c(Landroidx/constraintlayout/compose/carousel/b;)Landroidx/compose/runtime/e5;

    .line 55
    move-result-object v3

    .line 56
    iget v4, p0, Landroidx/constraintlayout/compose/carousel/b$c;->d:F

    .line 58
    new-instance v6, Ljava/lang/Float;

    .line 60
    invoke-direct {v6, v4}, Ljava/lang/Float;-><init>(F)V

    .line 63
    invoke-interface {v3, v6}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 66
    iget-object v3, p0, Landroidx/constraintlayout/compose/carousel/b$c;->c:Landroidx/constraintlayout/compose/carousel/b;

    .line 68
    invoke-static {v3, v1}, Landroidx/constraintlayout/compose/carousel/b;->f(Landroidx/constraintlayout/compose/carousel/b;Z)V

    .line 71
    :try_start_1
    iget v3, v2, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 73
    const/4 v4, 0x0

    .line 74
    const/4 v6, 0x2

    .line 75
    invoke-static {v3, v4, v6, v10}, Landroidx/compose/animation/core/d;->b(FFILjava/lang/Object;)Landroidx/compose/animation/core/c;

    .line 78
    move-result-object v3

    .line 79
    iget v4, p0, Landroidx/constraintlayout/compose/carousel/b$c;->d:F

    .line 81
    new-instance v6, Ljava/lang/Float;

    .line 83
    invoke-direct {v6, v4}, Ljava/lang/Float;-><init>(F)V

    .line 86
    iget-object v4, p0, Landroidx/constraintlayout/compose/carousel/b$c;->e:Landroidx/compose/animation/core/n;

    .line 88
    move-object v7, v4

    .line 89
    new-instance v4, Landroidx/constraintlayout/compose/carousel/b$c$a;

    .line 91
    invoke-direct {v4, v0, v2}, Landroidx/constraintlayout/compose/carousel/b$c$a;-><init>(Landroidx/compose/foundation/gestures/f2;Lkotlin/jvm/internal/Ref$FloatRef;)V

    .line 94
    iput v1, p0, Landroidx/constraintlayout/compose/carousel/b$c;->a:I

    .line 96
    move-object v0, v3

    .line 97
    const/4 v3, 0x0

    .line 98
    move-object v1, v6

    .line 99
    const/4 v6, 0x4

    .line 100
    move-object v2, v7

    .line 101
    const/4 v7, 0x0

    .line 102
    move-object v5, p0

    .line 103
    invoke-static/range {v0 .. v7}, Landroidx/compose/animation/core/c;->i(Landroidx/compose/animation/core/c;Ljava/lang/Object;Landroidx/compose/animation/core/n;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 106
    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 107
    if-ne v0, v8, :cond_2

    .line 109
    return-object v8

    .line 110
    :cond_2
    :goto_0
    iget-object v0, p0, Landroidx/constraintlayout/compose/carousel/b$c;->c:Landroidx/constraintlayout/compose/carousel/b;

    .line 112
    invoke-static {v0}, Landroidx/constraintlayout/compose/carousel/b;->c(Landroidx/constraintlayout/compose/carousel/b;)Landroidx/compose/runtime/e5;

    .line 115
    move-result-object v0

    .line 116
    invoke-interface {v0, v10}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 119
    iget-object v0, p0, Landroidx/constraintlayout/compose/carousel/b$c;->c:Landroidx/constraintlayout/compose/carousel/b;

    .line 121
    invoke-static {v0, v9}, Landroidx/constraintlayout/compose/carousel/b;->f(Landroidx/constraintlayout/compose/carousel/b;Z)V

    .line 124
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 126
    return-object v0

    .line 127
    :goto_1
    iget-object v1, p0, Landroidx/constraintlayout/compose/carousel/b$c;->c:Landroidx/constraintlayout/compose/carousel/b;

    .line 129
    invoke-static {v1}, Landroidx/constraintlayout/compose/carousel/b;->c(Landroidx/constraintlayout/compose/carousel/b;)Landroidx/compose/runtime/e5;

    .line 132
    move-result-object v1

    .line 133
    invoke-interface {v1, v10}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 136
    iget-object v1, p0, Landroidx/constraintlayout/compose/carousel/b$c;->c:Landroidx/constraintlayout/compose/carousel/b;

    .line 138
    invoke-static {v1, v9}, Landroidx/constraintlayout/compose/carousel/b;->f(Landroidx/constraintlayout/compose/carousel/b;Z)V

    .line 141
    throw v0
.end method

.method public final j(Landroidx/compose/foundation/gestures/f2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/f2;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/constraintlayout/compose/carousel/b$c;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/constraintlayout/compose/carousel/b$c;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/constraintlayout/compose/carousel/b$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.class final Landroidx/compose/material/em$b;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "Swipeable.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material/em;->l(FLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Landroidx/compose/foundation/gestures/f2;",
        "",
        "<anonymous>",
        "(Landroidx/compose/foundation/gestures/f2;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.compose.material.SwipeableState$animateInternalToOffset$2"
    f = "Swipeable.kt"
    i = {}
    l = {
        0xd9
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation


# instance fields
.field a:I

.field private synthetic b:Ljava/lang/Object;

.field final synthetic c:Landroidx/compose/material/em;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/material/em<",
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
.method constructor <init>(Landroidx/compose/material/em;FLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material/em<",
            "TT;>;F",
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/material/em$b;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material/em$b;->c:Landroidx/compose/material/em;

    .line 3
    iput p2, p0, Landroidx/compose/material/em$b;->d:F

    .line 5
    iput-object p3, p0, Landroidx/compose/material/em$b;->e:Landroidx/compose/animation/core/n;

    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    return-void
.end method

.method public static synthetic j(Landroidx/compose/foundation/gestures/f2;Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/animation/core/c;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/material/em$b;->n(Landroidx/compose/foundation/gestures/f2;Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/animation/core/c;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final n(Landroidx/compose/foundation/gestures/f2;Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/animation/core/c;)Lkotlin/Unit;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p2}, Landroidx/compose/animation/core/c;->v()Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ljava/lang/Number;

    .line 7
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 10
    move-result v0

    .line 11
    iget v1, p1, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 13
    sub-float/2addr v0, v1

    .line 14
    invoke-interface {p0, v0}, Landroidx/compose/foundation/gestures/f2;->a(F)V

    .line 17
    invoke-virtual {p2}, Landroidx/compose/animation/core/c;->v()Ljava/lang/Object;

    .line 20
    move-result-object p0

    .line 21
    check-cast p0, Ljava/lang/Number;

    .line 23
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 26
    move-result p0

    .line 27
    iput p0, p1, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 29
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    return-object p0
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
    new-instance v0, Landroidx/compose/material/em$b;

    .line 3
    iget-object v1, p0, Landroidx/compose/material/em$b;->c:Landroidx/compose/material/em;

    .line 5
    iget v2, p0, Landroidx/compose/material/em$b;->d:F

    .line 7
    iget-object v3, p0, Landroidx/compose/material/em$b;->e:Landroidx/compose/animation/core/n;

    .line 9
    invoke-direct {v0, v1, v2, v3, p2}, Landroidx/compose/material/em$b;-><init>(Landroidx/compose/material/em;FLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)V

    .line 12
    iput-object p1, v0, Landroidx/compose/material/em$b;->b:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material/em$b;->l(Landroidx/compose/foundation/gestures/f2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    iget v0, p0, Landroidx/compose/material/em$b;->a:I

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
    move-object v0, p1

    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception v0

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 21
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 23
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 26
    throw v0

    .line 27
    :cond_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 30
    iget-object v0, p0, Landroidx/compose/material/em$b;->b:Ljava/lang/Object;

    .line 32
    check-cast v0, Landroidx/compose/foundation/gestures/f2;

    .line 34
    new-instance v2, Lkotlin/jvm/internal/Ref$FloatRef;

    .line 36
    invoke-direct {v2}, Lkotlin/jvm/internal/Ref$FloatRef;-><init>()V

    .line 39
    iget-object v3, p0, Landroidx/compose/material/em$b;->c:Landroidx/compose/material/em;

    .line 41
    invoke-static {v3}, Landroidx/compose/material/em;->g(Landroidx/compose/material/em;)Landroidx/compose/runtime/b5;

    .line 44
    move-result-object v3

    .line 45
    invoke-interface {v3}, Landroidx/compose/runtime/b5;->d()F

    .line 48
    move-result v3

    .line 49
    iput v3, v2, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 51
    iget-object v3, p0, Landroidx/compose/material/em$b;->c:Landroidx/compose/material/em;

    .line 53
    invoke-static {v3}, Landroidx/compose/material/em;->h(Landroidx/compose/material/em;)Landroidx/compose/runtime/e5;

    .line 56
    move-result-object v3

    .line 57
    iget v4, p0, Landroidx/compose/material/em$b;->d:F

    .line 59
    new-instance v6, Ljava/lang/Float;

    .line 61
    invoke-direct {v6, v4}, Ljava/lang/Float;-><init>(F)V

    .line 64
    invoke-interface {v3, v6}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 67
    iget-object v3, p0, Landroidx/compose/material/em$b;->c:Landroidx/compose/material/em;

    .line 69
    invoke-static {v3, v1}, Landroidx/compose/material/em;->i(Landroidx/compose/material/em;Z)V

    .line 72
    :try_start_1
    iget v3, v2, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 74
    const/4 v4, 0x0

    .line 75
    const/4 v6, 0x2

    .line 76
    invoke-static {v3, v4, v6, v10}, Landroidx/compose/animation/core/d;->b(FFILjava/lang/Object;)Landroidx/compose/animation/core/c;

    .line 79
    move-result-object v3

    .line 80
    iget v4, p0, Landroidx/compose/material/em$b;->d:F

    .line 82
    new-instance v6, Ljava/lang/Float;

    .line 84
    invoke-direct {v6, v4}, Ljava/lang/Float;-><init>(F)V

    .line 87
    iget-object v4, p0, Landroidx/compose/material/em$b;->e:Landroidx/compose/animation/core/n;

    .line 89
    move-object v7, v4

    .line 90
    new-instance v4, Landroidx/compose/material/fm;

    .line 92
    invoke-direct {v4, v0, v2}, Landroidx/compose/material/fm;-><init>(Landroidx/compose/foundation/gestures/f2;Lkotlin/jvm/internal/Ref$FloatRef;)V

    .line 95
    iput v1, p0, Landroidx/compose/material/em$b;->a:I

    .line 97
    move-object v0, v3

    .line 98
    const/4 v3, 0x0

    .line 99
    move-object v1, v6

    .line 100
    const/4 v6, 0x4

    .line 101
    move-object v2, v7

    .line 102
    const/4 v7, 0x0

    .line 103
    move-object v5, p0

    .line 104
    invoke-static/range {v0 .. v7}, Landroidx/compose/animation/core/c;->i(Landroidx/compose/animation/core/c;Ljava/lang/Object;Landroidx/compose/animation/core/n;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 107
    move-result-object v0

    .line 108
    if-ne v0, v8, :cond_2

    .line 110
    return-object v8

    .line 111
    :cond_2
    :goto_0
    check-cast v0, Landroidx/compose/animation/core/l;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 113
    iget-object v0, p0, Landroidx/compose/material/em$b;->c:Landroidx/compose/material/em;

    .line 115
    invoke-static {v0}, Landroidx/compose/material/em;->h(Landroidx/compose/material/em;)Landroidx/compose/runtime/e5;

    .line 118
    move-result-object v0

    .line 119
    invoke-interface {v0, v10}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 122
    iget-object v0, p0, Landroidx/compose/material/em$b;->c:Landroidx/compose/material/em;

    .line 124
    invoke-static {v0, v9}, Landroidx/compose/material/em;->i(Landroidx/compose/material/em;Z)V

    .line 127
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 129
    return-object v0

    .line 130
    :goto_1
    iget-object v1, p0, Landroidx/compose/material/em$b;->c:Landroidx/compose/material/em;

    .line 132
    invoke-static {v1}, Landroidx/compose/material/em;->h(Landroidx/compose/material/em;)Landroidx/compose/runtime/e5;

    .line 135
    move-result-object v1

    .line 136
    invoke-interface {v1, v10}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 139
    iget-object v1, p0, Landroidx/compose/material/em$b;->c:Landroidx/compose/material/em;

    .line 141
    invoke-static {v1, v9}, Landroidx/compose/material/em;->i(Landroidx/compose/material/em;Z)V

    .line 144
    throw v0
.end method

.method public final l(Landroidx/compose/foundation/gestures/f2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material/em$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/material/em$b;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/material/em$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

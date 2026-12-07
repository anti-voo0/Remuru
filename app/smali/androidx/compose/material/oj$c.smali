.class final Landroidx/compose/material/oj$c;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "Slider.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material/oj;->A(Lkotlin/ranges/ClosedFloatingPointRange;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLkotlin/ranges/ClosedFloatingPointRange;ILkotlin/jvm/functions/Function0;Landroidx/compose/material/oi;Landroidx/compose/runtime/h0;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Lkotlinx/coroutines/r0;",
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
        "Lkotlinx/coroutines/r0;",
        "",
        "<anonymous>",
        "(Lkotlinx/coroutines/r0;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.compose.material.SliderKt$RangeSlider$2$gestureEndAction$1$1$1"
    f = "Slider.kt"
    i = {}
    l = {
        0x1d1
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation


# instance fields
.field a:I

.field final synthetic b:F

.field final synthetic c:F

.field final synthetic d:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic e:Z

.field final synthetic f:Landroidx/compose/runtime/b5;

.field final synthetic g:Landroidx/compose/runtime/b5;

.field final synthetic h:Landroidx/compose/runtime/d9;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/d9<",
            "Lkotlin/jvm/functions/Function1<",
            "Lkotlin/ranges/ClosedFloatingPointRange<",
            "Ljava/lang/Float;",
            ">;",
            "Lkotlin/Unit;",
            ">;>;"
        }
    .end annotation
.end field

.field final synthetic i:Lkotlin/jvm/internal/Ref$FloatRef;

.field final synthetic j:Lkotlin/jvm/internal/Ref$FloatRef;

.field final synthetic k:Lkotlin/ranges/ClosedFloatingPointRange;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/ranges/ClosedFloatingPointRange<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(FFLkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/b5;Landroidx/compose/runtime/b5;Landroidx/compose/runtime/d9;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/ranges/ClosedFloatingPointRange;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(FF",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;Z",
            "Landroidx/compose/runtime/b5;",
            "Landroidx/compose/runtime/b5;",
            "Landroidx/compose/runtime/d9<",
            "+",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lkotlin/ranges/ClosedFloatingPointRange<",
            "Ljava/lang/Float;",
            ">;",
            "Lkotlin/Unit;",
            ">;>;",
            "Lkotlin/jvm/internal/Ref$FloatRef;",
            "Lkotlin/jvm/internal/Ref$FloatRef;",
            "Lkotlin/ranges/ClosedFloatingPointRange<",
            "Ljava/lang/Float;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/material/oj$c;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/material/oj$c;->b:F

    .line 3
    iput p2, p0, Landroidx/compose/material/oj$c;->c:F

    .line 5
    iput-object p3, p0, Landroidx/compose/material/oj$c;->d:Lkotlin/jvm/functions/Function0;

    .line 7
    iput-boolean p4, p0, Landroidx/compose/material/oj$c;->e:Z

    .line 9
    iput-object p5, p0, Landroidx/compose/material/oj$c;->f:Landroidx/compose/runtime/b5;

    .line 11
    iput-object p6, p0, Landroidx/compose/material/oj$c;->g:Landroidx/compose/runtime/b5;

    .line 13
    iput-object p7, p0, Landroidx/compose/material/oj$c;->h:Landroidx/compose/runtime/d9;

    .line 15
    iput-object p8, p0, Landroidx/compose/material/oj$c;->i:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 17
    iput-object p9, p0, Landroidx/compose/material/oj$c;->j:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 19
    iput-object p10, p0, Landroidx/compose/material/oj$c;->k:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 21
    const/4 p1, 0x2

    .line 22
    invoke-direct {p0, p1, p11}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 25
    return-void
.end method

.method public static synthetic j(ZLandroidx/compose/runtime/b5;Landroidx/compose/runtime/b5;Landroidx/compose/runtime/d9;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/ranges/ClosedFloatingPointRange;Landroidx/compose/animation/core/c;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p7}, Landroidx/compose/material/oj$c;->n(ZLandroidx/compose/runtime/b5;Landroidx/compose/runtime/b5;Landroidx/compose/runtime/d9;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/ranges/ClosedFloatingPointRange;Landroidx/compose/animation/core/c;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final n(ZLandroidx/compose/runtime/b5;Landroidx/compose/runtime/b5;Landroidx/compose/runtime/d9;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/ranges/ClosedFloatingPointRange;Landroidx/compose/animation/core/c;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    if-eqz p0, :cond_0

    .line 3
    move-object p0, p1

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    move-object p0, p2

    .line 6
    :goto_0
    invoke-virtual {p7}, Landroidx/compose/animation/core/c;->v()Ljava/lang/Object;

    .line 9
    move-result-object p7

    .line 10
    check-cast p7, Ljava/lang/Number;

    .line 12
    invoke-virtual {p7}, Ljava/lang/Number;->floatValue()F

    .line 15
    move-result p7

    .line 16
    invoke-interface {p0, p7}, Landroidx/compose/runtime/b5;->A(F)V

    .line 19
    invoke-interface {p3}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 22
    move-result-object p0

    .line 23
    check-cast p0, Lkotlin/jvm/functions/Function1;

    .line 25
    invoke-interface {p1}, Landroidx/compose/runtime/b5;->d()F

    .line 28
    move-result p1

    .line 29
    invoke-interface {p2}, Landroidx/compose/runtime/b5;->d()F

    .line 32
    move-result p2

    .line 33
    invoke-static {p1, p2}, Lkotlin/ranges/RangesKt;->e(FF)Lkotlin/ranges/ClosedFloatingPointRange;

    .line 36
    move-result-object p1

    .line 37
    invoke-static {p4, p5, p6, p1}, Landroidx/compose/material/oj;->c0(Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/ranges/ClosedFloatingPointRange;Lkotlin/ranges/ClosedFloatingPointRange;)Lkotlin/ranges/ClosedFloatingPointRange;

    .line 40
    move-result-object p1

    .line 41
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 46
    return-object p0
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 12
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
    new-instance v0, Landroidx/compose/material/oj$c;

    .line 3
    iget v1, p0, Landroidx/compose/material/oj$c;->b:F

    .line 5
    iget v2, p0, Landroidx/compose/material/oj$c;->c:F

    .line 7
    iget-object v3, p0, Landroidx/compose/material/oj$c;->d:Lkotlin/jvm/functions/Function0;

    .line 9
    iget-boolean v4, p0, Landroidx/compose/material/oj$c;->e:Z

    .line 11
    iget-object v5, p0, Landroidx/compose/material/oj$c;->f:Landroidx/compose/runtime/b5;

    .line 13
    iget-object v6, p0, Landroidx/compose/material/oj$c;->g:Landroidx/compose/runtime/b5;

    .line 15
    iget-object v7, p0, Landroidx/compose/material/oj$c;->h:Landroidx/compose/runtime/d9;

    .line 17
    iget-object v8, p0, Landroidx/compose/material/oj$c;->i:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 19
    iget-object v9, p0, Landroidx/compose/material/oj$c;->j:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 21
    iget-object v10, p0, Landroidx/compose/material/oj$c;->k:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 23
    move-object v11, p2

    .line 24
    invoke-direct/range {v0 .. v11}, Landroidx/compose/material/oj$c;-><init>(FFLkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/b5;Landroidx/compose/runtime/b5;Landroidx/compose/runtime/d9;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/ranges/ClosedFloatingPointRange;Lkotlin/coroutines/Continuation;)V

    .line 27
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lkotlinx/coroutines/r0;

    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material/oj$c;->l(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    .prologue
    .line 1
    move-object/from16 v5, p0

    .line 3
    sget-object v6, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 5
    iget v0, v5, Landroidx/compose/material/oj$c;->a:I

    .line 7
    const/4 v1, 0x1

    .line 8
    if-eqz v0, :cond_1

    .line 10
    if-ne v0, v1, :cond_0

    .line 12
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 18
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 20
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    throw v0

    .line 24
    :cond_1
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 27
    iget v0, v5, Landroidx/compose/material/oj$c;->b:F

    .line 29
    const/4 v2, 0x2

    .line 30
    const/4 v3, 0x0

    .line 31
    const/4 v4, 0x0

    .line 32
    invoke-static {v0, v4, v2, v3}, Landroidx/compose/animation/core/d;->b(FFILjava/lang/Object;)Landroidx/compose/animation/core/c;

    .line 35
    move-result-object v0

    .line 36
    iget v2, v5, Landroidx/compose/material/oj$c;->c:F

    .line 38
    new-instance v3, Ljava/lang/Float;

    .line 40
    invoke-direct {v3, v2}, Ljava/lang/Float;-><init>(F)V

    .line 43
    invoke-static {}, Landroidx/compose/material/oj;->g0()Landroidx/compose/animation/core/a4;

    .line 46
    move-result-object v2

    .line 47
    move-object v7, v3

    .line 48
    new-instance v3, Ljava/lang/Float;

    .line 50
    invoke-direct {v3, v4}, Ljava/lang/Float;-><init>(F)V

    .line 53
    iget-boolean v9, v5, Landroidx/compose/material/oj$c;->e:Z

    .line 55
    iget-object v10, v5, Landroidx/compose/material/oj$c;->f:Landroidx/compose/runtime/b5;

    .line 57
    iget-object v11, v5, Landroidx/compose/material/oj$c;->g:Landroidx/compose/runtime/b5;

    .line 59
    iget-object v12, v5, Landroidx/compose/material/oj$c;->h:Landroidx/compose/runtime/d9;

    .line 61
    iget-object v13, v5, Landroidx/compose/material/oj$c;->i:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 63
    iget-object v14, v5, Landroidx/compose/material/oj$c;->j:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 65
    iget-object v15, v5, Landroidx/compose/material/oj$c;->k:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 67
    new-instance v4, Landroidx/compose/material/pj;

    .line 69
    move-object v8, v4

    .line 70
    invoke-direct/range {v8 .. v15}, Landroidx/compose/material/pj;-><init>(ZLandroidx/compose/runtime/b5;Landroidx/compose/runtime/b5;Landroidx/compose/runtime/d9;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/ranges/ClosedFloatingPointRange;)V

    .line 73
    iput v1, v5, Landroidx/compose/material/oj$c;->a:I

    .line 75
    move-object v1, v7

    .line 76
    invoke-virtual/range {v0 .. v5}, Landroidx/compose/animation/core/c;->h(Ljava/lang/Object;Landroidx/compose/animation/core/n;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 79
    move-result-object v0

    .line 80
    if-ne v0, v6, :cond_2

    .line 82
    return-object v6

    .line 83
    :cond_2
    :goto_0
    iget-object v0, v5, Landroidx/compose/material/oj$c;->d:Lkotlin/jvm/functions/Function0;

    .line 85
    if-eqz v0, :cond_3

    .line 87
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 90
    :cond_3
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 92
    return-object v0
.end method

.method public final l(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/r0;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material/oj$c;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/material/oj$c;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/material/oj$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

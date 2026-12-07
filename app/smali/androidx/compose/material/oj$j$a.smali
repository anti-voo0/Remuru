.class final Landroidx/compose/material/oj$j$a;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "Slider.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material/oj$j;->invoke(Landroidx/compose/ui/input/pointer/n0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    c = "androidx.compose.material.SliderKt$rangeSliderPressDragModifier$1$1"
    f = "Slider.kt"
    i = {}
    l = {
        0x439
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation


# instance fields
.field a:I

.field private synthetic b:Ljava/lang/Object;

.field final synthetic c:Landroidx/compose/ui/input/pointer/n0;

.field final synthetic d:Z

.field final synthetic e:F

.field final synthetic f:Landroidx/compose/material/eh;

.field final synthetic g:Landroidx/compose/runtime/d9;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/d9<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic h:Landroidx/compose/runtime/d9;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/d9<",
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;>;"
        }
    .end annotation
.end field

.field final synthetic i:Landroidx/compose/runtime/d9;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/d9<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic j:Landroidx/compose/runtime/d9;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/d9<",
            "Lkotlin/jvm/functions/Function2<",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Float;",
            "Lkotlin/Unit;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/compose/ui/input/pointer/n0;ZFLandroidx/compose/material/eh;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/input/pointer/n0;",
            "ZF",
            "Landroidx/compose/material/eh;",
            "Landroidx/compose/runtime/d9<",
            "Ljava/lang/Float;",
            ">;",
            "Landroidx/compose/runtime/d9<",
            "+",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;>;",
            "Landroidx/compose/runtime/d9<",
            "Ljava/lang/Float;",
            ">;",
            "Landroidx/compose/runtime/d9<",
            "+",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Ljava/lang/Boolean;",
            "-",
            "Ljava/lang/Float;",
            "Lkotlin/Unit;",
            ">;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/material/oj$j$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material/oj$j$a;->c:Landroidx/compose/ui/input/pointer/n0;

    .line 3
    iput-boolean p2, p0, Landroidx/compose/material/oj$j$a;->d:Z

    .line 5
    iput p3, p0, Landroidx/compose/material/oj$j$a;->e:F

    .line 7
    iput-object p4, p0, Landroidx/compose/material/oj$j$a;->f:Landroidx/compose/material/eh;

    .line 9
    iput-object p5, p0, Landroidx/compose/material/oj$j$a;->g:Landroidx/compose/runtime/d9;

    .line 11
    iput-object p6, p0, Landroidx/compose/material/oj$j$a;->h:Landroidx/compose/runtime/d9;

    .line 13
    iput-object p7, p0, Landroidx/compose/material/oj$j$a;->i:Landroidx/compose/runtime/d9;

    .line 15
    iput-object p8, p0, Landroidx/compose/material/oj$j$a;->j:Landroidx/compose/runtime/d9;

    .line 17
    const/4 p1, 0x2

    .line 18
    invoke-direct {p0, p1, p9}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 21
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 10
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
    new-instance v0, Landroidx/compose/material/oj$j$a;

    .line 3
    iget-object v1, p0, Landroidx/compose/material/oj$j$a;->c:Landroidx/compose/ui/input/pointer/n0;

    .line 5
    iget-boolean v2, p0, Landroidx/compose/material/oj$j$a;->d:Z

    .line 7
    iget v3, p0, Landroidx/compose/material/oj$j$a;->e:F

    .line 9
    iget-object v4, p0, Landroidx/compose/material/oj$j$a;->f:Landroidx/compose/material/eh;

    .line 11
    iget-object v5, p0, Landroidx/compose/material/oj$j$a;->g:Landroidx/compose/runtime/d9;

    .line 13
    iget-object v6, p0, Landroidx/compose/material/oj$j$a;->h:Landroidx/compose/runtime/d9;

    .line 15
    iget-object v7, p0, Landroidx/compose/material/oj$j$a;->i:Landroidx/compose/runtime/d9;

    .line 17
    iget-object v8, p0, Landroidx/compose/material/oj$j$a;->j:Landroidx/compose/runtime/d9;

    .line 19
    move-object v9, p2

    .line 20
    invoke-direct/range {v0 .. v9}, Landroidx/compose/material/oj$j$a;-><init>(Landroidx/compose/ui/input/pointer/n0;ZFLandroidx/compose/material/eh;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Lkotlin/coroutines/Continuation;)V

    .line 23
    iput-object p1, v0, Landroidx/compose/material/oj$j$a;->b:Ljava/lang/Object;

    .line 25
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material/oj$j$a;->j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/material/oj$j$a;->a:I

    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 8
    if-ne v1, v2, :cond_0

    .line 10
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 16
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 18
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    throw p1

    .line 22
    :cond_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 25
    iget-object p1, p0, Landroidx/compose/material/oj$j$a;->b:Ljava/lang/Object;

    .line 27
    move-object v8, p1

    .line 28
    check-cast v8, Lkotlinx/coroutines/r0;

    .line 30
    iget-object p1, p0, Landroidx/compose/material/oj$j$a;->c:Landroidx/compose/ui/input/pointer/n0;

    .line 32
    new-instance v3, Landroidx/compose/material/oj$j$a$a;

    .line 34
    iget-boolean v4, p0, Landroidx/compose/material/oj$j$a;->d:Z

    .line 36
    iget v5, p0, Landroidx/compose/material/oj$j$a;->e:F

    .line 38
    iget-object v6, p0, Landroidx/compose/material/oj$j$a;->f:Landroidx/compose/material/eh;

    .line 40
    iget-object v7, p0, Landroidx/compose/material/oj$j$a;->g:Landroidx/compose/runtime/d9;

    .line 42
    iget-object v9, p0, Landroidx/compose/material/oj$j$a;->h:Landroidx/compose/runtime/d9;

    .line 44
    iget-object v10, p0, Landroidx/compose/material/oj$j$a;->i:Landroidx/compose/runtime/d9;

    .line 46
    iget-object v11, p0, Landroidx/compose/material/oj$j$a;->j:Landroidx/compose/runtime/d9;

    .line 48
    const/4 v12, 0x0

    .line 49
    invoke-direct/range {v3 .. v12}, Landroidx/compose/material/oj$j$a$a;-><init>(ZFLandroidx/compose/material/eh;Landroidx/compose/runtime/d9;Lkotlinx/coroutines/r0;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Lkotlin/coroutines/Continuation;)V

    .line 52
    iput v2, p0, Landroidx/compose/material/oj$j$a;->a:I

    .line 54
    invoke-static {p1, v3, p0}, Landroidx/compose/foundation/gestures/z2;->e(Landroidx/compose/ui/input/pointer/n0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 57
    move-result-object p1

    .line 58
    if-ne p1, v0, :cond_2

    .line 60
    return-object v0

    .line 61
    :cond_2
    :goto_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 63
    return-object p1
.end method

.method public final j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material/oj$j$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/material/oj$j$a;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/material/oj$j$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

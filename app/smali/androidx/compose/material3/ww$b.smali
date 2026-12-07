.class final Landroidx/compose/material3/ww$b;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "Chip.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/ww;->c(ZLandroidx/compose/foundation/interaction/h;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;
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
        0x0,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.compose.material3.SelectableChipElevation$animateElevation$2$1"
    f = "Chip.kt"
    i = {}
    l = {
        0xa02,
        0xa04
    }
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation


# instance fields
.field a:I

.field final synthetic b:Landroidx/compose/animation/core/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/c<",
            "Landroidx/compose/ui/unit/i;",
            "Landroidx/compose/animation/core/r;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic c:F

.field final synthetic d:Z

.field final synthetic e:Landroidx/compose/foundation/interaction/g;

.field final synthetic f:Landroidx/compose/runtime/e5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/e5<",
            "Landroidx/compose/foundation/interaction/g;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/compose/animation/core/c;FZLandroidx/compose/foundation/interaction/g;Landroidx/compose/runtime/e5;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/c<",
            "Landroidx/compose/ui/unit/i;",
            "Landroidx/compose/animation/core/r;",
            ">;FZ",
            "Landroidx/compose/foundation/interaction/g;",
            "Landroidx/compose/runtime/e5<",
            "Landroidx/compose/foundation/interaction/g;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/material3/ww$b;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/ww$b;->b:Landroidx/compose/animation/core/c;

    .line 3
    iput p2, p0, Landroidx/compose/material3/ww$b;->c:F

    .line 5
    iput-boolean p3, p0, Landroidx/compose/material3/ww$b;->d:Z

    .line 7
    iput-object p4, p0, Landroidx/compose/material3/ww$b;->e:Landroidx/compose/foundation/interaction/g;

    .line 9
    iput-object p5, p0, Landroidx/compose/material3/ww$b;->f:Landroidx/compose/runtime/e5;

    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1, p6}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 15
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 7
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
    new-instance v0, Landroidx/compose/material3/ww$b;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/ww$b;->b:Landroidx/compose/animation/core/c;

    .line 5
    iget v2, p0, Landroidx/compose/material3/ww$b;->c:F

    .line 7
    iget-boolean v3, p0, Landroidx/compose/material3/ww$b;->d:Z

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/ww$b;->e:Landroidx/compose/foundation/interaction/g;

    .line 11
    iget-object v5, p0, Landroidx/compose/material3/ww$b;->f:Landroidx/compose/runtime/e5;

    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v0 .. v6}, Landroidx/compose/material3/ww$b;-><init>(Landroidx/compose/animation/core/c;FZLandroidx/compose/foundation/interaction/g;Landroidx/compose/runtime/e5;Lkotlin/coroutines/Continuation;)V

    .line 17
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/ww$b;->j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/material3/ww$b;->a:I

    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_2

    .line 9
    if-eq v1, v3, :cond_1

    .line 11
    if-ne v1, v2, :cond_0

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
    :goto_0
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 25
    goto :goto_2

    .line 26
    :cond_2
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 29
    iget-object p1, p0, Landroidx/compose/material3/ww$b;->b:Landroidx/compose/animation/core/c;

    .line 31
    invoke-virtual {p1}, Landroidx/compose/animation/core/c;->s()Ljava/lang/Object;

    .line 34
    move-result-object p1

    .line 35
    check-cast p1, Landroidx/compose/ui/unit/i;

    .line 37
    invoke-virtual {p1}, Landroidx/compose/ui/unit/i;->u()F

    .line 40
    move-result p1

    .line 41
    iget v1, p0, Landroidx/compose/material3/ww$b;->c:F

    .line 43
    invoke-static {p1, v1}, Landroidx/compose/ui/unit/i;->l(FF)Z

    .line 46
    move-result p1

    .line 47
    if-nez p1, :cond_5

    .line 49
    iget-boolean p1, p0, Landroidx/compose/material3/ww$b;->d:Z

    .line 51
    if-nez p1, :cond_3

    .line 53
    iget-object p1, p0, Landroidx/compose/material3/ww$b;->b:Landroidx/compose/animation/core/c;

    .line 55
    iget v1, p0, Landroidx/compose/material3/ww$b;->c:F

    .line 57
    invoke-static {v1}, Landroidx/compose/ui/unit/i;->d(F)Landroidx/compose/ui/unit/i;

    .line 60
    move-result-object v1

    .line 61
    iput v3, p0, Landroidx/compose/material3/ww$b;->a:I

    .line 63
    invoke-virtual {p1, v1, p0}, Landroidx/compose/animation/core/c;->C(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 66
    move-result-object p1

    .line 67
    if-ne p1, v0, :cond_4

    .line 69
    goto :goto_1

    .line 70
    :cond_3
    iget-object p1, p0, Landroidx/compose/material3/ww$b;->f:Landroidx/compose/runtime/e5;

    .line 72
    invoke-interface {p1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 75
    move-result-object p1

    .line 76
    check-cast p1, Landroidx/compose/foundation/interaction/g;

    .line 78
    iget-object v1, p0, Landroidx/compose/material3/ww$b;->b:Landroidx/compose/animation/core/c;

    .line 80
    iget v3, p0, Landroidx/compose/material3/ww$b;->c:F

    .line 82
    iget-object v4, p0, Landroidx/compose/material3/ww$b;->e:Landroidx/compose/foundation/interaction/g;

    .line 84
    iput v2, p0, Landroidx/compose/material3/ww$b;->a:I

    .line 86
    invoke-static {v1, v3, p1, v4, p0}, Landroidx/compose/material3/internal/n2;->d(Landroidx/compose/animation/core/c;FLandroidx/compose/foundation/interaction/g;Landroidx/compose/foundation/interaction/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 89
    move-result-object p1

    .line 90
    if-ne p1, v0, :cond_4

    .line 92
    :goto_1
    return-object v0

    .line 93
    :cond_4
    :goto_2
    iget-object p1, p0, Landroidx/compose/material3/ww$b;->f:Landroidx/compose/runtime/e5;

    .line 95
    iget-object v0, p0, Landroidx/compose/material3/ww$b;->e:Landroidx/compose/foundation/interaction/g;

    .line 97
    invoke-interface {p1, v0}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 100
    :cond_5
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 102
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/ww$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/material3/ww$b;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/material3/ww$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

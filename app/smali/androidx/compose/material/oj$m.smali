.class final Landroidx/compose/material/oj$m;
.super Ljava/lang/Object;
.source "Slider.kt"

# interfaces
.implements Landroidx/compose/ui/input/pointer/PointerInputEventHandler;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material/oj;->v0(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/x2;Landroidx/compose/foundation/interaction/j;FZLandroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/e5;Z)Landroidx/compose/ui/g0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic a:Z

.field final synthetic b:F

.field final synthetic c:Landroidx/compose/runtime/e5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/e5<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic d:Landroidx/compose/runtime/d9;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/d9<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic e:Lkotlinx/coroutines/r0;

.field final synthetic f:Landroidx/compose/foundation/gestures/x2;

.field final synthetic g:Landroidx/compose/runtime/d9;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/d9<",
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Float;",
            "Lkotlin/Unit;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(ZFLandroidx/compose/runtime/e5;Landroidx/compose/runtime/d9;Lkotlinx/coroutines/r0;Landroidx/compose/foundation/gestures/x2;Landroidx/compose/runtime/d9;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ZF",
            "Landroidx/compose/runtime/e5<",
            "Ljava/lang/Float;",
            ">;",
            "Landroidx/compose/runtime/d9<",
            "Ljava/lang/Float;",
            ">;",
            "Lkotlinx/coroutines/r0;",
            "Landroidx/compose/foundation/gestures/x2;",
            "Landroidx/compose/runtime/d9<",
            "+",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Float;",
            "Lkotlin/Unit;",
            ">;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/material/oj$m;->a:Z

    .line 3
    iput p2, p0, Landroidx/compose/material/oj$m;->b:F

    .line 5
    iput-object p3, p0, Landroidx/compose/material/oj$m;->c:Landroidx/compose/runtime/e5;

    .line 7
    iput-object p4, p0, Landroidx/compose/material/oj$m;->d:Landroidx/compose/runtime/d9;

    .line 9
    iput-object p5, p0, Landroidx/compose/material/oj$m;->e:Lkotlinx/coroutines/r0;

    .line 11
    iput-object p6, p0, Landroidx/compose/material/oj$m;->f:Landroidx/compose/foundation/gestures/x2;

    .line 13
    iput-object p7, p0, Landroidx/compose/material/oj$m;->g:Landroidx/compose/runtime/d9;

    .line 15
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 18
    return-void
.end method

.method public static synthetic a(Lkotlinx/coroutines/r0;Landroidx/compose/foundation/gestures/x2;Landroidx/compose/runtime/d9;Lo0/g;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material/oj$m;->b(Lkotlinx/coroutines/r0;Landroidx/compose/foundation/gestures/x2;Landroidx/compose/runtime/d9;Lo0/g;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final b(Lkotlinx/coroutines/r0;Landroidx/compose/foundation/gestures/x2;Landroidx/compose/runtime/d9;Lo0/g;)Lkotlin/Unit;
    .locals 6

    .prologue
    .line 1
    new-instance v3, Landroidx/compose/material/oj$m$b;

    .line 3
    const/4 p3, 0x0

    .line 4
    invoke-direct {v3, p1, p2, p3}, Landroidx/compose/material/oj$m$b;-><init>(Landroidx/compose/foundation/gestures/x2;Landroidx/compose/runtime/d9;Lkotlin/coroutines/Continuation;)V

    .line 7
    const/4 v4, 0x3

    .line 8
    const/4 v5, 0x0

    .line 9
    const/4 v1, 0x0

    .line 10
    const/4 v2, 0x0

    .line 11
    move-object v0, p0

    .line 12
    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    return-object p0
.end method


# virtual methods
.method public final invoke(Landroidx/compose/ui/input/pointer/n0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/input/pointer/n0;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material/oj$m$a;

    .line 3
    iget-boolean v1, p0, Landroidx/compose/material/oj$m;->a:Z

    .line 5
    iget v2, p0, Landroidx/compose/material/oj$m;->b:F

    .line 7
    iget-object v3, p0, Landroidx/compose/material/oj$m;->c:Landroidx/compose/runtime/e5;

    .line 9
    iget-object v4, p0, Landroidx/compose/material/oj$m;->d:Landroidx/compose/runtime/d9;

    .line 11
    const/4 v5, 0x0

    .line 12
    invoke-direct/range {v0 .. v5}, Landroidx/compose/material/oj$m$a;-><init>(ZFLandroidx/compose/runtime/e5;Landroidx/compose/runtime/d9;Lkotlin/coroutines/Continuation;)V

    .line 15
    iget-object v1, p0, Landroidx/compose/material/oj$m;->e:Lkotlinx/coroutines/r0;

    .line 17
    iget-object v2, p0, Landroidx/compose/material/oj$m;->f:Landroidx/compose/foundation/gestures/x2;

    .line 19
    iget-object v3, p0, Landroidx/compose/material/oj$m;->g:Landroidx/compose/runtime/d9;

    .line 21
    new-instance v4, Landroidx/compose/material/sj;

    .line 23
    invoke-direct {v4, v1, v2, v3}, Landroidx/compose/material/sj;-><init>(Lkotlinx/coroutines/r0;Landroidx/compose/foundation/gestures/x2;Landroidx/compose/runtime/d9;)V

    .line 26
    const/4 v6, 0x3

    .line 27
    const/4 v7, 0x0

    .line 28
    const/4 v1, 0x0

    .line 29
    const/4 v2, 0x0

    .line 30
    move-object v5, p2

    .line 31
    move-object v3, v0

    .line 32
    move-object v0, p1

    .line 33
    invoke-static/range {v0 .. v7}, Landroidx/compose/foundation/gestures/j5;->o(Landroidx/compose/ui/input/pointer/n0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 36
    move-result-object p1

    .line 37
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 39
    if-ne p1, p2, :cond_0

    .line 41
    return-object p1

    .line 42
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 44
    return-object p1
.end method

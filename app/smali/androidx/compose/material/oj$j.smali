.class final Landroidx/compose/material/oj$j;
.super Ljava/lang/Object;
.source "Slider.kt"

# interfaces
.implements Landroidx/compose/ui/input/pointer/PointerInputEventHandler;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material/oj;->n0(Landroidx/compose/ui/g0;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;ZZFLkotlin/ranges/ClosedFloatingPointRange;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;)Landroidx/compose/ui/g0;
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
.field final synthetic a:Landroidx/compose/foundation/interaction/j;

.field final synthetic b:Landroidx/compose/foundation/interaction/j;

.field final synthetic c:Landroidx/compose/runtime/d9;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/d9<",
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

.field final synthetic e:Landroidx/compose/runtime/d9;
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

.field final synthetic f:Z

.field final synthetic g:F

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


# direct methods
.method constructor <init>(Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;ZFLandroidx/compose/runtime/d9;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/interaction/j;",
            "Landroidx/compose/foundation/interaction/j;",
            "Landroidx/compose/runtime/d9<",
            "Ljava/lang/Float;",
            ">;",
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
            ">;>;ZF",
            "Landroidx/compose/runtime/d9<",
            "+",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material/oj$j;->a:Landroidx/compose/foundation/interaction/j;

    .line 3
    iput-object p2, p0, Landroidx/compose/material/oj$j;->b:Landroidx/compose/foundation/interaction/j;

    .line 5
    iput-object p3, p0, Landroidx/compose/material/oj$j;->c:Landroidx/compose/runtime/d9;

    .line 7
    iput-object p4, p0, Landroidx/compose/material/oj$j;->d:Landroidx/compose/runtime/d9;

    .line 9
    iput-object p5, p0, Landroidx/compose/material/oj$j;->e:Landroidx/compose/runtime/d9;

    .line 11
    iput-boolean p6, p0, Landroidx/compose/material/oj$j;->f:Z

    .line 13
    iput p7, p0, Landroidx/compose/material/oj$j;->g:F

    .line 15
    iput-object p8, p0, Landroidx/compose/material/oj$j;->h:Landroidx/compose/runtime/d9;

    .line 17
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Landroidx/compose/ui/input/pointer/n0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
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
    new-instance v0, Landroidx/compose/material/eh;

    .line 3
    iget-object v1, p0, Landroidx/compose/material/oj$j;->a:Landroidx/compose/foundation/interaction/j;

    .line 5
    iget-object v2, p0, Landroidx/compose/material/oj$j;->b:Landroidx/compose/foundation/interaction/j;

    .line 7
    iget-object v3, p0, Landroidx/compose/material/oj$j;->c:Landroidx/compose/runtime/d9;

    .line 9
    iget-object v4, p0, Landroidx/compose/material/oj$j;->d:Landroidx/compose/runtime/d9;

    .line 11
    iget-object v5, p0, Landroidx/compose/material/oj$j;->e:Landroidx/compose/runtime/d9;

    .line 13
    invoke-direct/range {v0 .. v5}, Landroidx/compose/material/eh;-><init>(Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;)V

    .line 16
    new-instance v1, Landroidx/compose/material/oj$j$a;

    .line 18
    iget-boolean v2, p0, Landroidx/compose/material/oj$j;->f:Z

    .line 20
    move-object v8, v5

    .line 21
    move-object v5, v3

    .line 22
    iget v3, p0, Landroidx/compose/material/oj$j;->g:F

    .line 24
    iget-object v6, p0, Landroidx/compose/material/oj$j;->h:Landroidx/compose/runtime/d9;

    .line 26
    const/4 v9, 0x0

    .line 27
    move-object v7, v4

    .line 28
    move-object v4, v0

    .line 29
    move-object v0, v1

    .line 30
    move-object v1, p1

    .line 31
    invoke-direct/range {v0 .. v9}, Landroidx/compose/material/oj$j$a;-><init>(Landroidx/compose/ui/input/pointer/n0;ZFLandroidx/compose/material/eh;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Lkotlin/coroutines/Continuation;)V

    .line 34
    invoke-static {v0, p2}, Lkotlinx/coroutines/s0;->g(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 37
    move-result-object p1

    .line 38
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 40
    if-ne p1, p2, :cond_0

    .line 42
    return-object p1

    .line 43
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 45
    return-object p1
.end method

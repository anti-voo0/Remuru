.class final Landroidx/compose/material3/i00$w;
.super Ljava/lang/Object;
.source "Slider.kt"

# interfaces
.implements Landroidx/compose/ui/input/pointer/PointerInputEventHandler;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/i00;->u0(Landroidx/compose/ui/g0;Landroidx/compose/material3/ct;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/interaction/j;Z)Landroidx/compose/ui/g0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/material3/ct;

.field final synthetic b:Landroidx/compose/foundation/interaction/j;

.field final synthetic c:Landroidx/compose/foundation/interaction/j;


# direct methods
.method constructor <init>(Landroidx/compose/material3/ct;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/interaction/j;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/i00$w;->a:Landroidx/compose/material3/ct;

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/i00$w;->b:Landroidx/compose/foundation/interaction/j;

    .line 5
    iput-object p3, p0, Landroidx/compose/material3/i00$w;->c:Landroidx/compose/foundation/interaction/j;

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Landroidx/compose/ui/input/pointer/n0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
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
    new-instance v0, Landroidx/compose/material3/ys;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/i00$w;->a:Landroidx/compose/material3/ct;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/i00$w;->b:Landroidx/compose/foundation/interaction/j;

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/i00$w;->c:Landroidx/compose/foundation/interaction/j;

    .line 9
    invoke-direct {v0, v1, v2, v3}, Landroidx/compose/material3/ys;-><init>(Landroidx/compose/material3/ct;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/interaction/j;)V

    .line 12
    new-instance v2, Landroidx/compose/material3/i00$w$a;

    .line 14
    const/4 v3, 0x0

    .line 15
    invoke-direct {v2, p1, v1, v0, v3}, Landroidx/compose/material3/i00$w$a;-><init>(Landroidx/compose/ui/input/pointer/n0;Landroidx/compose/material3/ct;Landroidx/compose/material3/ys;Lkotlin/coroutines/Continuation;)V

    .line 18
    invoke-static {v2, p2}, Lkotlinx/coroutines/s0;->g(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 21
    move-result-object p1

    .line 22
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 24
    if-ne p1, p2, :cond_0

    .line 26
    return-object p1

    .line 27
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 29
    return-object p1
.end method

.class final Landroidx/compose/foundation/text/f4$g;
.super Ljava/lang/Object;
.source "CoreTextField.kt"

# interfaces
.implements Landroidx/compose/ui/input/pointer/PointerInputEventHandler;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/f4;->T(Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/runtime/h0;I)V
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
.field final synthetic a:Landroidx/compose/foundation/text/r6;

.field final synthetic b:Landroidx/compose/foundation/text/selection/s4;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/text/r6;Landroidx/compose/foundation/text/selection/s4;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/f4$g;->a:Landroidx/compose/foundation/text/r6;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/text/f4$g;->b:Landroidx/compose/foundation/text/selection/s4;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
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
    new-instance v0, Landroidx/compose/foundation/text/f4$g$a;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/f4$g;->a:Landroidx/compose/foundation/text/r6;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/text/f4$g;->b:Landroidx/compose/foundation/text/selection/s4;

    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v0, p1, v1, v2, v3}, Landroidx/compose/foundation/text/f4$g$a;-><init>(Landroidx/compose/ui/input/pointer/n0;Landroidx/compose/foundation/text/r6;Landroidx/compose/foundation/text/selection/s4;Lkotlin/coroutines/Continuation;)V

    .line 11
    invoke-static {v0, p2}, Lkotlinx/coroutines/s0;->g(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 14
    move-result-object p1

    .line 15
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 17
    if-ne p1, p2, :cond_0

    .line 19
    return-object p1

    .line 20
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    return-object p1
.end method

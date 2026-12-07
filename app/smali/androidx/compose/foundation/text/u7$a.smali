.class final Landroidx/compose/foundation/text/u7$a;
.super Ljava/lang/Object;
.source "TextFieldPointerModifier.common.kt"

# interfaces
.implements Landroidx/compose/ui/input/pointer/PointerInputEventHandler;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/u7;->c(Landroidx/compose/ui/g0;Landroidx/compose/foundation/text/selection/s4;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/text/s5;Landroidx/compose/ui/focus/k0;ZLandroidx/compose/ui/text/input/m0;)Landroidx/compose/ui/g0;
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
.field final synthetic a:Landroidx/compose/foundation/text/selection/s4;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/text/selection/s4;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/u7$a;->a:Landroidx/compose/foundation/text/selection/s4;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Landroidx/compose/ui/input/pointer/n0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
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
    iget-object v0, p0, Landroidx/compose/foundation/text/u7$a;->a:Landroidx/compose/foundation/text/selection/s4;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/s4;->g0()Landroidx/compose/foundation/text/selection/v;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Landroidx/compose/foundation/text/u7$a;->a:Landroidx/compose/foundation/text/selection/s4;

    .line 9
    invoke-virtual {v1}, Landroidx/compose/foundation/text/selection/s4;->s0()Landroidx/compose/foundation/text/r6;

    .line 12
    move-result-object v1

    .line 13
    invoke-static {p1, v0, v1, p2}, Landroidx/compose/foundation/text/selection/y1;->i(Landroidx/compose/ui/input/pointer/n0;Landroidx/compose/foundation/text/selection/v;Landroidx/compose/foundation/text/r6;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 16
    move-result-object p1

    .line 17
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 19
    if-ne p1, p2, :cond_0

    .line 21
    return-object p1

    .line 22
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 24
    return-object p1
.end method

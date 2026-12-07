.class final Landroidx/compose/foundation/gestures/a6$b;
.super Ljava/lang/Object;
.source "Transformable.kt"

# interfaces
.implements Landroidx/compose/ui/input/pointer/PointerInputEventHandler;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/gestures/a6;-><init>(Landroidx/compose/foundation/gestures/b6;Lkotlin/jvm/functions/Function1;ZZ)V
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
.field final synthetic a:Landroidx/compose/foundation/gestures/a6;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/gestures/a6;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/a6$b;->a:Landroidx/compose/foundation/gestures/a6;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Landroidx/compose/ui/input/pointer/n0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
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
    iget-object v0, p0, Landroidx/compose/foundation/gestures/a6$b;->a:Landroidx/compose/foundation/gestures/a6;

    .line 3
    invoke-static {v0}, Landroidx/compose/foundation/gestures/a6;->tc(Landroidx/compose/foundation/gestures/a6;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    return-object p1

    .line 12
    :cond_0
    new-instance v0, Landroidx/compose/foundation/gestures/a6$b$a;

    .line 14
    iget-object v1, p0, Landroidx/compose/foundation/gestures/a6$b;->a:Landroidx/compose/foundation/gestures/a6;

    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-direct {v0, p1, v1, v2}, Landroidx/compose/foundation/gestures/a6$b$a;-><init>(Landroidx/compose/ui/input/pointer/n0;Landroidx/compose/foundation/gestures/a6;Lkotlin/coroutines/Continuation;)V

    .line 20
    invoke-static {v0, p2}, Lkotlinx/coroutines/s0;->g(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 23
    move-result-object p1

    .line 24
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 26
    if-ne p1, p2, :cond_1

    .line 28
    return-object p1

    .line 29
    :cond_1
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    return-object p1
.end method

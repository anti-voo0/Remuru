.class final Landroidx/compose/foundation/gestures/a6$a;
.super Ljava/lang/Object;
.source "Transformable.kt"

# interfaces
.implements Landroidx/compose/ui/input/pointer/PointerInputEventHandler;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/gestures/a6;->f7(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V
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

.field final synthetic b:Landroidx/compose/foundation/gestures/y3;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/gestures/a6;Landroidx/compose/foundation/gestures/y3;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/a6$a;->a:Landroidx/compose/foundation/gestures/a6;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/gestures/a6$a;->b:Landroidx/compose/foundation/gestures/y3;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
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
    iget-object v0, p0, Landroidx/compose/foundation/gestures/a6$a;->a:Landroidx/compose/foundation/gestures/a6;

    .line 3
    invoke-static {v0}, Landroidx/compose/foundation/gestures/a6;->sc(Landroidx/compose/foundation/gestures/a6;)Lkotlinx/coroutines/channels/p;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Landroidx/compose/foundation/gestures/a6$a;->b:Landroidx/compose/foundation/gestures/y3;

    .line 9
    invoke-static {p1, v0, v1, p2}, Landroidx/compose/foundation/gestures/y5;->e(Landroidx/compose/ui/input/pointer/n0;Lkotlinx/coroutines/channels/p;Landroidx/compose/foundation/gestures/y3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 15
    if-ne p1, p2, :cond_0

    .line 17
    return-object p1

    .line 18
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    return-object p1
.end method

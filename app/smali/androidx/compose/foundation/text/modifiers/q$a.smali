.class final Landroidx/compose/foundation/text/modifiers/q$a;
.super Ljava/lang/Object;
.source "SelectionController.kt"

# interfaces
.implements Landroidx/compose/ui/input/pointer/PointerInputEventHandler;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/modifiers/q;->a(Landroidx/compose/foundation/text/selection/w3;JLkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;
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
.field final synthetic a:Landroidx/compose/foundation/text/modifiers/q$c;

.field final synthetic b:Landroidx/compose/foundation/text/modifiers/q$b;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/text/modifiers/q$c;Landroidx/compose/foundation/text/modifiers/q$b;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/modifiers/q$a;->a:Landroidx/compose/foundation/text/modifiers/q$c;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/text/modifiers/q$a;->b:Landroidx/compose/foundation/text/modifiers/q$b;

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
    iget-object v0, p0, Landroidx/compose/foundation/text/modifiers/q$a;->a:Landroidx/compose/foundation/text/modifiers/q$c;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/modifiers/q$a;->b:Landroidx/compose/foundation/text/modifiers/q$b;

    .line 5
    invoke-static {p1, v0, v1, p2}, Landroidx/compose/foundation/text/selection/y1;->i(Landroidx/compose/ui/input/pointer/n0;Landroidx/compose/foundation/text/selection/v;Landroidx/compose/foundation/text/r6;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 11
    if-ne p1, p2, :cond_0

    .line 13
    return-object p1

    .line 14
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    return-object p1
.end method

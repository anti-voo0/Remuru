.class public final synthetic Landroidx/compose/foundation/text/q2;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Lkotlinx/coroutines/r0;

.field public final synthetic b:Landroidx/compose/runtime/e5;

.field public final synthetic c:Landroidx/compose/foundation/text/input/internal/selection/a0;


# direct methods
.method public synthetic constructor <init>(Lkotlinx/coroutines/r0;Landroidx/compose/runtime/e5;Landroidx/compose/foundation/text/input/internal/selection/a0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/q2;->a:Lkotlinx/coroutines/r0;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/q2;->b:Landroidx/compose/runtime/e5;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/text/q2;->c:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/q2;->a:Lkotlinx/coroutines/r0;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/q2;->b:Landroidx/compose/runtime/e5;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/text/q2;->c:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 7
    invoke-static {v0, v1, v2}, Landroidx/compose/foundation/text/s2;->i(Lkotlinx/coroutines/r0;Landroidx/compose/runtime/e5;Landroidx/compose/foundation/text/input/internal/selection/a0;)Lkotlin/Unit;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

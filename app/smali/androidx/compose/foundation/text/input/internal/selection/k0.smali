.class public final synthetic Landroidx/compose/foundation/text/input/internal/selection/k0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/text/input/internal/selection/a0;

.field public final synthetic b:Lkotlinx/coroutines/r0;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlinx/coroutines/r0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/k0;->a:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/input/internal/selection/k0;->b:Lkotlinx/coroutines/r0;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/k0;->a:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/k0;->b:Lkotlinx/coroutines/r0;

    .line 5
    check-cast p1, Lz/a;

    .line 7
    check-cast p2, Landroid/content/Context;

    .line 9
    invoke-static {v0, v1, p1, p2}, Landroidx/compose/foundation/text/input/internal/selection/o0;->b(Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlinx/coroutines/r0;Lz/a;Landroid/content/Context;)Lkotlin/Unit;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

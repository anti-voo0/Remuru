.class public final synthetic Landroidx/compose/material/ti;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Lkotlin/ranges/ClosedFloatingPointRange;

.field public final synthetic b:Lkotlin/jvm/functions/Function1;

.field public final synthetic c:F

.field public final synthetic d:Landroidx/compose/runtime/e5;

.field public final synthetic e:Lkotlin/ranges/ClosedFloatingPointRange;


# direct methods
.method public synthetic constructor <init>(Lkotlin/ranges/ClosedFloatingPointRange;Lkotlin/jvm/functions/Function1;FLandroidx/compose/runtime/e5;Lkotlin/ranges/ClosedFloatingPointRange;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/ti;->a:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 6
    iput-object p2, p0, Landroidx/compose/material/ti;->b:Lkotlin/jvm/functions/Function1;

    .line 8
    iput p3, p0, Landroidx/compose/material/ti;->c:F

    .line 10
    iput-object p4, p0, Landroidx/compose/material/ti;->d:Landroidx/compose/runtime/e5;

    .line 12
    iput-object p5, p0, Landroidx/compose/material/ti;->e:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 14
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/ti;->a:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 3
    iget-object v1, p0, Landroidx/compose/material/ti;->b:Lkotlin/jvm/functions/Function1;

    .line 5
    iget v2, p0, Landroidx/compose/material/ti;->c:F

    .line 7
    iget-object v3, p0, Landroidx/compose/material/ti;->d:Landroidx/compose/runtime/e5;

    .line 9
    iget-object v4, p0, Landroidx/compose/material/ti;->e:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 11
    invoke-static {v0, v1, v2, v3, v4}, Landroidx/compose/material/oj;->g(Lkotlin/ranges/ClosedFloatingPointRange;Lkotlin/jvm/functions/Function1;FLandroidx/compose/runtime/e5;Lkotlin/ranges/ClosedFloatingPointRange;)Lkotlin/Unit;

    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

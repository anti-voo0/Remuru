.class public final synthetic Landroidx/compose/material/ri;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic a:Lkotlin/ranges/ClosedFloatingPointRange;

.field public final synthetic b:F

.field public final synthetic c:Ljava/util/List;

.field public final synthetic d:Lkotlin/jvm/functions/Function0;

.field public final synthetic e:Landroidx/compose/foundation/interaction/j;

.field public final synthetic f:Z

.field public final synthetic g:Landroidx/compose/material/oi;

.field public final synthetic h:Landroidx/compose/runtime/d9;


# direct methods
.method public synthetic constructor <init>(Lkotlin/ranges/ClosedFloatingPointRange;FLjava/util/List;Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/interaction/j;ZLandroidx/compose/material/oi;Landroidx/compose/runtime/d9;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/ri;->a:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 6
    iput p2, p0, Landroidx/compose/material/ri;->b:F

    .line 8
    iput-object p3, p0, Landroidx/compose/material/ri;->c:Ljava/util/List;

    .line 10
    iput-object p4, p0, Landroidx/compose/material/ri;->d:Lkotlin/jvm/functions/Function0;

    .line 12
    iput-object p5, p0, Landroidx/compose/material/ri;->e:Landroidx/compose/foundation/interaction/j;

    .line 14
    iput-boolean p6, p0, Landroidx/compose/material/ri;->f:Z

    .line 16
    iput-object p7, p0, Landroidx/compose/material/ri;->g:Landroidx/compose/material/oi;

    .line 18
    iput-object p8, p0, Landroidx/compose/material/ri;->h:Landroidx/compose/runtime/d9;

    .line 20
    return-void
.end method


# virtual methods
.method public final r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/ri;->a:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 3
    iget v1, p0, Landroidx/compose/material/ri;->b:F

    .line 5
    iget-object v2, p0, Landroidx/compose/material/ri;->c:Ljava/util/List;

    .line 7
    iget-object v3, p0, Landroidx/compose/material/ri;->d:Lkotlin/jvm/functions/Function0;

    .line 9
    iget-object v4, p0, Landroidx/compose/material/ri;->e:Landroidx/compose/foundation/interaction/j;

    .line 11
    iget-boolean v5, p0, Landroidx/compose/material/ri;->f:Z

    .line 13
    iget-object v6, p0, Landroidx/compose/material/ri;->g:Landroidx/compose/material/oi;

    .line 15
    iget-object v7, p0, Landroidx/compose/material/ri;->h:Landroidx/compose/runtime/d9;

    .line 17
    move-object v8, p1

    .line 18
    check-cast v8, Landroidx/compose/foundation/layout/n0;

    .line 20
    move-object v9, p2

    .line 21
    check-cast v9, Landroidx/compose/runtime/h0;

    .line 23
    check-cast p3, Ljava/lang/Integer;

    .line 25
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 28
    move-result v10

    .line 29
    invoke-static/range {v0 .. v10}, Landroidx/compose/material/oj;->r(Lkotlin/ranges/ClosedFloatingPointRange;FLjava/util/List;Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/interaction/j;ZLandroidx/compose/material/oi;Landroidx/compose/runtime/d9;Landroidx/compose/foundation/layout/n0;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 32
    move-result-object p1

    .line 33
    return-object p1
.end method

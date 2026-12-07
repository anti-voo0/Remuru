.class public final synthetic Landroidx/compose/material/gj;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic a:Lkotlin/ranges/ClosedFloatingPointRange;

.field public final synthetic b:Lkotlin/ranges/ClosedFloatingPointRange;

.field public final synthetic c:Ljava/util/List;

.field public final synthetic d:Lkotlin/jvm/functions/Function0;

.field public final synthetic e:Landroidx/compose/runtime/d9;

.field public final synthetic f:Landroidx/compose/foundation/interaction/j;

.field public final synthetic g:Landroidx/compose/foundation/interaction/j;

.field public final synthetic h:Z

.field public final synthetic i:I

.field public final synthetic j:Landroidx/compose/material/oi;


# direct methods
.method public synthetic constructor <init>(Lkotlin/ranges/ClosedFloatingPointRange;Lkotlin/ranges/ClosedFloatingPointRange;Ljava/util/List;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/d9;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/interaction/j;ZILandroidx/compose/material/oi;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/gj;->a:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 6
    iput-object p2, p0, Landroidx/compose/material/gj;->b:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 8
    iput-object p3, p0, Landroidx/compose/material/gj;->c:Ljava/util/List;

    .line 10
    iput-object p4, p0, Landroidx/compose/material/gj;->d:Lkotlin/jvm/functions/Function0;

    .line 12
    iput-object p5, p0, Landroidx/compose/material/gj;->e:Landroidx/compose/runtime/d9;

    .line 14
    iput-object p6, p0, Landroidx/compose/material/gj;->f:Landroidx/compose/foundation/interaction/j;

    .line 16
    iput-object p7, p0, Landroidx/compose/material/gj;->g:Landroidx/compose/foundation/interaction/j;

    .line 18
    iput-boolean p8, p0, Landroidx/compose/material/gj;->h:Z

    .line 20
    iput p9, p0, Landroidx/compose/material/gj;->i:I

    .line 22
    iput-object p10, p0, Landroidx/compose/material/gj;->j:Landroidx/compose/material/oi;

    .line 24
    return-void
.end method


# virtual methods
.method public final r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/gj;->a:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 3
    iget-object v1, p0, Landroidx/compose/material/gj;->b:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 5
    iget-object v2, p0, Landroidx/compose/material/gj;->c:Ljava/util/List;

    .line 7
    iget-object v3, p0, Landroidx/compose/material/gj;->d:Lkotlin/jvm/functions/Function0;

    .line 9
    iget-object v4, p0, Landroidx/compose/material/gj;->e:Landroidx/compose/runtime/d9;

    .line 11
    iget-object v5, p0, Landroidx/compose/material/gj;->f:Landroidx/compose/foundation/interaction/j;

    .line 13
    iget-object v6, p0, Landroidx/compose/material/gj;->g:Landroidx/compose/foundation/interaction/j;

    .line 15
    iget-boolean v7, p0, Landroidx/compose/material/gj;->h:Z

    .line 17
    iget v8, p0, Landroidx/compose/material/gj;->i:I

    .line 19
    iget-object v9, p0, Landroidx/compose/material/gj;->j:Landroidx/compose/material/oi;

    .line 21
    move-object v10, p1

    .line 22
    check-cast v10, Landroidx/compose/foundation/layout/n0;

    .line 24
    move-object v11, p2

    .line 25
    check-cast v11, Landroidx/compose/runtime/h0;

    .line 27
    move-object/from16 p1, p3

    .line 29
    check-cast p1, Ljava/lang/Integer;

    .line 31
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 34
    move-result v12

    .line 35
    invoke-static/range {v0 .. v12}, Landroidx/compose/material/oj;->h(Lkotlin/ranges/ClosedFloatingPointRange;Lkotlin/ranges/ClosedFloatingPointRange;Ljava/util/List;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/d9;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/interaction/j;ZILandroidx/compose/material/oi;Landroidx/compose/foundation/layout/n0;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 38
    move-result-object p1

    .line 39
    return-object p1
.end method

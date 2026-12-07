.class public final synthetic Landroidx/compose/foundation/lazy/staggeredgrid/i;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/lazy/staggeredgrid/e1;

.field public final synthetic b:Landroidx/compose/ui/g0;

.field public final synthetic c:Landroidx/compose/foundation/lazy/staggeredgrid/a1;

.field public final synthetic d:Landroidx/compose/foundation/layout/g8;

.field public final synthetic e:Z

.field public final synthetic f:Landroidx/compose/foundation/layout/t$n;

.field public final synthetic g:F

.field public final synthetic h:Landroidx/compose/foundation/gestures/y2;

.field public final synthetic i:Z

.field public final synthetic j:Landroidx/compose/foundation/f5;

.field public final synthetic k:Lkotlin/jvm/functions/Function1;

.field public final synthetic l:I

.field public final synthetic m:I

.field public final synthetic n:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/staggeredgrid/a1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$n;FLandroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function1;III)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/i;->a:Landroidx/compose/foundation/lazy/staggeredgrid/e1;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/lazy/staggeredgrid/i;->b:Landroidx/compose/ui/g0;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/lazy/staggeredgrid/i;->c:Landroidx/compose/foundation/lazy/staggeredgrid/a1;

    .line 10
    iput-object p4, p0, Landroidx/compose/foundation/lazy/staggeredgrid/i;->d:Landroidx/compose/foundation/layout/g8;

    .line 12
    iput-boolean p5, p0, Landroidx/compose/foundation/lazy/staggeredgrid/i;->e:Z

    .line 14
    iput-object p6, p0, Landroidx/compose/foundation/lazy/staggeredgrid/i;->f:Landroidx/compose/foundation/layout/t$n;

    .line 16
    iput p7, p0, Landroidx/compose/foundation/lazy/staggeredgrid/i;->g:F

    .line 18
    iput-object p8, p0, Landroidx/compose/foundation/lazy/staggeredgrid/i;->h:Landroidx/compose/foundation/gestures/y2;

    .line 20
    iput-boolean p9, p0, Landroidx/compose/foundation/lazy/staggeredgrid/i;->i:Z

    .line 22
    iput-object p10, p0, Landroidx/compose/foundation/lazy/staggeredgrid/i;->j:Landroidx/compose/foundation/f5;

    .line 24
    iput-object p11, p0, Landroidx/compose/foundation/lazy/staggeredgrid/i;->k:Lkotlin/jvm/functions/Function1;

    .line 26
    iput p12, p0, Landroidx/compose/foundation/lazy/staggeredgrid/i;->l:I

    .line 28
    iput p13, p0, Landroidx/compose/foundation/lazy/staggeredgrid/i;->m:I

    .line 30
    iput p14, p0, Landroidx/compose/foundation/lazy/staggeredgrid/i;->n:I

    .line 32
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/compose/foundation/lazy/staggeredgrid/i;->a:Landroidx/compose/foundation/lazy/staggeredgrid/e1;

    .line 5
    iget-object v2, v0, Landroidx/compose/foundation/lazy/staggeredgrid/i;->b:Landroidx/compose/ui/g0;

    .line 7
    iget-object v3, v0, Landroidx/compose/foundation/lazy/staggeredgrid/i;->c:Landroidx/compose/foundation/lazy/staggeredgrid/a1;

    .line 9
    iget-object v4, v0, Landroidx/compose/foundation/lazy/staggeredgrid/i;->d:Landroidx/compose/foundation/layout/g8;

    .line 11
    iget-boolean v5, v0, Landroidx/compose/foundation/lazy/staggeredgrid/i;->e:Z

    .line 13
    iget-object v6, v0, Landroidx/compose/foundation/lazy/staggeredgrid/i;->f:Landroidx/compose/foundation/layout/t$n;

    .line 15
    iget v7, v0, Landroidx/compose/foundation/lazy/staggeredgrid/i;->g:F

    .line 17
    iget-object v8, v0, Landroidx/compose/foundation/lazy/staggeredgrid/i;->h:Landroidx/compose/foundation/gestures/y2;

    .line 19
    iget-boolean v9, v0, Landroidx/compose/foundation/lazy/staggeredgrid/i;->i:Z

    .line 21
    iget-object v10, v0, Landroidx/compose/foundation/lazy/staggeredgrid/i;->j:Landroidx/compose/foundation/f5;

    .line 23
    iget-object v11, v0, Landroidx/compose/foundation/lazy/staggeredgrid/i;->k:Lkotlin/jvm/functions/Function1;

    .line 25
    iget v12, v0, Landroidx/compose/foundation/lazy/staggeredgrid/i;->l:I

    .line 27
    iget v13, v0, Landroidx/compose/foundation/lazy/staggeredgrid/i;->m:I

    .line 29
    iget v14, v0, Landroidx/compose/foundation/lazy/staggeredgrid/i;->n:I

    .line 31
    move-object/from16 v15, p1

    .line 33
    check-cast v15, Landroidx/compose/runtime/h0;

    .line 35
    move-object/from16 v16, p2

    .line 37
    check-cast v16, Ljava/lang/Integer;

    .line 39
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Integer;->intValue()I

    .line 42
    move-result v16

    .line 43
    invoke-static/range {v1 .. v16}, Landroidx/compose/foundation/lazy/staggeredgrid/k;->a(Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/staggeredgrid/a1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$n;FLandroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function1;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 46
    move-result-object v1

    .line 47
    return-object v1
.end method

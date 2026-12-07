.class public final synthetic Landroidx/compose/material/r5;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Lkotlin/jvm/functions/Function0;

.field public final synthetic c:Landroidx/compose/ui/g0;

.field public final synthetic d:Z

.field public final synthetic e:Landroidx/compose/foundation/interaction/j;

.field public final synthetic f:Landroidx/compose/ui/graphics/j5;

.field public final synthetic g:Landroidx/compose/foundation/l1;

.field public final synthetic h:Landroidx/compose/material/ki;

.field public final synthetic i:Lkotlin/jvm/functions/Function2;

.field public final synthetic j:Lkotlin/jvm/functions/Function2;

.field public final synthetic k:Lkotlin/jvm/functions/Function2;

.field public final synthetic l:Lkotlin/jvm/functions/Function3;

.field public final synthetic m:I

.field public final synthetic n:I

.field public final synthetic o:I


# direct methods
.method public synthetic constructor <init>(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Landroidx/compose/foundation/l1;Landroidx/compose/material/ki;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;III)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Landroidx/compose/material/r5;->a:Z

    .line 6
    iput-object p2, p0, Landroidx/compose/material/r5;->b:Lkotlin/jvm/functions/Function0;

    .line 8
    iput-object p3, p0, Landroidx/compose/material/r5;->c:Landroidx/compose/ui/g0;

    .line 10
    iput-boolean p4, p0, Landroidx/compose/material/r5;->d:Z

    .line 12
    iput-object p5, p0, Landroidx/compose/material/r5;->e:Landroidx/compose/foundation/interaction/j;

    .line 14
    iput-object p6, p0, Landroidx/compose/material/r5;->f:Landroidx/compose/ui/graphics/j5;

    .line 16
    iput-object p7, p0, Landroidx/compose/material/r5;->g:Landroidx/compose/foundation/l1;

    .line 18
    iput-object p8, p0, Landroidx/compose/material/r5;->h:Landroidx/compose/material/ki;

    .line 20
    iput-object p9, p0, Landroidx/compose/material/r5;->i:Lkotlin/jvm/functions/Function2;

    .line 22
    iput-object p10, p0, Landroidx/compose/material/r5;->j:Lkotlin/jvm/functions/Function2;

    .line 24
    iput-object p11, p0, Landroidx/compose/material/r5;->k:Lkotlin/jvm/functions/Function2;

    .line 26
    iput-object p12, p0, Landroidx/compose/material/r5;->l:Lkotlin/jvm/functions/Function3;

    .line 28
    iput p13, p0, Landroidx/compose/material/r5;->m:I

    .line 30
    iput p14, p0, Landroidx/compose/material/r5;->n:I

    .line 32
    iput p15, p0, Landroidx/compose/material/r5;->o:I

    .line 34
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-boolean v1, v0, Landroidx/compose/material/r5;->a:Z

    .line 5
    iget-object v2, v0, Landroidx/compose/material/r5;->b:Lkotlin/jvm/functions/Function0;

    .line 7
    iget-object v3, v0, Landroidx/compose/material/r5;->c:Landroidx/compose/ui/g0;

    .line 9
    iget-boolean v4, v0, Landroidx/compose/material/r5;->d:Z

    .line 11
    iget-object v5, v0, Landroidx/compose/material/r5;->e:Landroidx/compose/foundation/interaction/j;

    .line 13
    iget-object v6, v0, Landroidx/compose/material/r5;->f:Landroidx/compose/ui/graphics/j5;

    .line 15
    iget-object v7, v0, Landroidx/compose/material/r5;->g:Landroidx/compose/foundation/l1;

    .line 17
    iget-object v8, v0, Landroidx/compose/material/r5;->h:Landroidx/compose/material/ki;

    .line 19
    iget-object v9, v0, Landroidx/compose/material/r5;->i:Lkotlin/jvm/functions/Function2;

    .line 21
    iget-object v10, v0, Landroidx/compose/material/r5;->j:Lkotlin/jvm/functions/Function2;

    .line 23
    iget-object v11, v0, Landroidx/compose/material/r5;->k:Lkotlin/jvm/functions/Function2;

    .line 25
    iget-object v12, v0, Landroidx/compose/material/r5;->l:Lkotlin/jvm/functions/Function3;

    .line 27
    iget v13, v0, Landroidx/compose/material/r5;->m:I

    .line 29
    iget v14, v0, Landroidx/compose/material/r5;->n:I

    .line 31
    iget v15, v0, Landroidx/compose/material/r5;->o:I

    .line 33
    move-object/from16 v16, p1

    .line 35
    check-cast v16, Landroidx/compose/runtime/h0;

    .line 37
    move-object/from16 v17, p2

    .line 39
    check-cast v17, Ljava/lang/Integer;

    .line 41
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Integer;->intValue()I

    .line 44
    move-result v17

    .line 45
    invoke-static/range {v1 .. v17}, Landroidx/compose/material/z5;->d(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Landroidx/compose/foundation/l1;Landroidx/compose/material/ki;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 48
    move-result-object v1

    .line 49
    return-object v1
.end method

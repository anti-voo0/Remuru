.class public final synthetic Landroidx/compose/material3/bb0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/g0;

.field public final synthetic b:Landroidx/compose/material3/rb0;

.field public final synthetic c:Z

.field public final synthetic d:Landroidx/compose/ui/graphics/j5;

.field public final synthetic e:Landroidx/compose/ui/graphics/j5;

.field public final synthetic f:Landroidx/compose/material3/ra0;

.field public final synthetic g:Lkotlin/jvm/functions/Function2;

.field public final synthetic h:F

.field public final synthetic i:Landroidx/compose/foundation/layout/qa;

.field public final synthetic j:Landroidx/compose/foundation/layout/t$n;

.field public final synthetic k:Landroidx/compose/material3/cm;

.field public final synthetic l:Lkotlin/jvm/functions/Function2;

.field public final synthetic m:I

.field public final synthetic n:I

.field public final synthetic o:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/g0;Landroidx/compose/material3/rb0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/ra0;Lkotlin/jvm/functions/Function2;FLandroidx/compose/foundation/layout/qa;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/material3/cm;Lkotlin/jvm/functions/Function2;III)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/bb0;->a:Landroidx/compose/ui/g0;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/bb0;->b:Landroidx/compose/material3/rb0;

    .line 8
    iput-boolean p3, p0, Landroidx/compose/material3/bb0;->c:Z

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/bb0;->d:Landroidx/compose/ui/graphics/j5;

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/bb0;->e:Landroidx/compose/ui/graphics/j5;

    .line 14
    iput-object p6, p0, Landroidx/compose/material3/bb0;->f:Landroidx/compose/material3/ra0;

    .line 16
    iput-object p7, p0, Landroidx/compose/material3/bb0;->g:Lkotlin/jvm/functions/Function2;

    .line 18
    iput p8, p0, Landroidx/compose/material3/bb0;->h:F

    .line 20
    iput-object p9, p0, Landroidx/compose/material3/bb0;->i:Landroidx/compose/foundation/layout/qa;

    .line 22
    iput-object p10, p0, Landroidx/compose/material3/bb0;->j:Landroidx/compose/foundation/layout/t$n;

    .line 24
    iput-object p11, p0, Landroidx/compose/material3/bb0;->k:Landroidx/compose/material3/cm;

    .line 26
    iput-object p12, p0, Landroidx/compose/material3/bb0;->l:Lkotlin/jvm/functions/Function2;

    .line 28
    iput p13, p0, Landroidx/compose/material3/bb0;->m:I

    .line 30
    iput p14, p0, Landroidx/compose/material3/bb0;->n:I

    .line 32
    iput p15, p0, Landroidx/compose/material3/bb0;->o:I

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
    iget-object v1, v0, Landroidx/compose/material3/bb0;->a:Landroidx/compose/ui/g0;

    .line 5
    iget-object v2, v0, Landroidx/compose/material3/bb0;->b:Landroidx/compose/material3/rb0;

    .line 7
    iget-boolean v3, v0, Landroidx/compose/material3/bb0;->c:Z

    .line 9
    iget-object v4, v0, Landroidx/compose/material3/bb0;->d:Landroidx/compose/ui/graphics/j5;

    .line 11
    iget-object v5, v0, Landroidx/compose/material3/bb0;->e:Landroidx/compose/ui/graphics/j5;

    .line 13
    iget-object v6, v0, Landroidx/compose/material3/bb0;->f:Landroidx/compose/material3/ra0;

    .line 15
    iget-object v7, v0, Landroidx/compose/material3/bb0;->g:Lkotlin/jvm/functions/Function2;

    .line 17
    iget v8, v0, Landroidx/compose/material3/bb0;->h:F

    .line 19
    iget-object v9, v0, Landroidx/compose/material3/bb0;->i:Landroidx/compose/foundation/layout/qa;

    .line 21
    iget-object v10, v0, Landroidx/compose/material3/bb0;->j:Landroidx/compose/foundation/layout/t$n;

    .line 23
    iget-object v11, v0, Landroidx/compose/material3/bb0;->k:Landroidx/compose/material3/cm;

    .line 25
    iget-object v12, v0, Landroidx/compose/material3/bb0;->l:Lkotlin/jvm/functions/Function2;

    .line 27
    iget v13, v0, Landroidx/compose/material3/bb0;->m:I

    .line 29
    iget v14, v0, Landroidx/compose/material3/bb0;->n:I

    .line 31
    iget v15, v0, Landroidx/compose/material3/bb0;->o:I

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
    invoke-static/range {v1 .. v17}, Landroidx/compose/material3/jb0;->e(Landroidx/compose/ui/g0;Landroidx/compose/material3/rb0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/ra0;Lkotlin/jvm/functions/Function2;FLandroidx/compose/foundation/layout/qa;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/material3/cm;Lkotlin/jvm/functions/Function2;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 48
    move-result-object v1

    .line 49
    return-object v1
.end method

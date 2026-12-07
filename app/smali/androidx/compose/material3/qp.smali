.class public final synthetic Landroidx/compose/material3/qp;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/interaction/h;

.field public final synthetic b:J

.field public final synthetic c:Landroidx/compose/ui/graphics/j5;

.field public final synthetic d:Lkotlin/jvm/functions/Function2;

.field public final synthetic e:I

.field public final synthetic f:Lkotlin/jvm/functions/Function2;

.field public final synthetic g:Lkotlin/jvm/functions/Function0;

.field public final synthetic h:F

.field public final synthetic i:F

.field public final synthetic j:F

.field public final synthetic k:F

.field public final synthetic l:F

.field public final synthetic m:I

.field public final synthetic n:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/interaction/h;JLandroidx/compose/ui/graphics/j5;Lkotlin/jvm/functions/Function2;ILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;FFFFFII)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/qp;->a:Landroidx/compose/foundation/interaction/h;

    .line 6
    iput-wide p2, p0, Landroidx/compose/material3/qp;->b:J

    .line 8
    iput-object p4, p0, Landroidx/compose/material3/qp;->c:Landroidx/compose/ui/graphics/j5;

    .line 10
    iput-object p5, p0, Landroidx/compose/material3/qp;->d:Lkotlin/jvm/functions/Function2;

    .line 12
    iput p6, p0, Landroidx/compose/material3/qp;->e:I

    .line 14
    iput-object p7, p0, Landroidx/compose/material3/qp;->f:Lkotlin/jvm/functions/Function2;

    .line 16
    iput-object p8, p0, Landroidx/compose/material3/qp;->g:Lkotlin/jvm/functions/Function0;

    .line 18
    iput p9, p0, Landroidx/compose/material3/qp;->h:F

    .line 20
    iput p10, p0, Landroidx/compose/material3/qp;->i:F

    .line 22
    iput p11, p0, Landroidx/compose/material3/qp;->j:F

    .line 24
    iput p12, p0, Landroidx/compose/material3/qp;->k:F

    .line 26
    iput p13, p0, Landroidx/compose/material3/qp;->l:F

    .line 28
    iput p14, p0, Landroidx/compose/material3/qp;->m:I

    .line 30
    iput p15, p0, Landroidx/compose/material3/qp;->n:I

    .line 32
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/compose/material3/qp;->a:Landroidx/compose/foundation/interaction/h;

    .line 5
    iget-wide v2, v0, Landroidx/compose/material3/qp;->b:J

    .line 7
    iget-object v4, v0, Landroidx/compose/material3/qp;->c:Landroidx/compose/ui/graphics/j5;

    .line 9
    iget-object v5, v0, Landroidx/compose/material3/qp;->d:Lkotlin/jvm/functions/Function2;

    .line 11
    iget v6, v0, Landroidx/compose/material3/qp;->e:I

    .line 13
    iget-object v7, v0, Landroidx/compose/material3/qp;->f:Lkotlin/jvm/functions/Function2;

    .line 15
    iget-object v8, v0, Landroidx/compose/material3/qp;->g:Lkotlin/jvm/functions/Function0;

    .line 17
    iget v9, v0, Landroidx/compose/material3/qp;->h:F

    .line 19
    iget v10, v0, Landroidx/compose/material3/qp;->i:F

    .line 21
    iget v11, v0, Landroidx/compose/material3/qp;->j:F

    .line 23
    iget v12, v0, Landroidx/compose/material3/qp;->k:F

    .line 25
    iget v13, v0, Landroidx/compose/material3/qp;->l:F

    .line 27
    iget v14, v0, Landroidx/compose/material3/qp;->m:I

    .line 29
    iget v15, v0, Landroidx/compose/material3/qp;->n:I

    .line 31
    move-object/from16 v16, p1

    .line 33
    check-cast v16, Landroidx/compose/runtime/h0;

    .line 35
    move-object/from16 v17, p2

    .line 37
    check-cast v17, Ljava/lang/Integer;

    .line 39
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Integer;->intValue()I

    .line 42
    move-result v17

    .line 43
    invoke-static/range {v1 .. v17}, Landroidx/compose/material3/sp;->b(Landroidx/compose/foundation/interaction/h;JLandroidx/compose/ui/graphics/j5;Lkotlin/jvm/functions/Function2;ILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;FFFFFIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 46
    move-result-object v1

    .line 47
    return-object v1
.end method

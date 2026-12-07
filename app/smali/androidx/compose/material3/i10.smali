.class public final synthetic Landroidx/compose/material3/i10;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/g0;

.field public final synthetic b:Lkotlin/jvm/functions/Function2;

.field public final synthetic c:Lkotlin/jvm/functions/Function2;

.field public final synthetic d:Z

.field public final synthetic e:Landroidx/compose/ui/graphics/j5;

.field public final synthetic f:J

.field public final synthetic g:J

.field public final synthetic h:J

.field public final synthetic i:J

.field public final synthetic j:Lkotlin/jvm/functions/Function2;

.field public final synthetic k:I

.field public final synthetic l:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/graphics/j5;JJJJLkotlin/jvm/functions/Function2;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/i10;->a:Landroidx/compose/ui/g0;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/i10;->b:Lkotlin/jvm/functions/Function2;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/i10;->c:Lkotlin/jvm/functions/Function2;

    .line 10
    iput-boolean p4, p0, Landroidx/compose/material3/i10;->d:Z

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/i10;->e:Landroidx/compose/ui/graphics/j5;

    .line 14
    iput-wide p6, p0, Landroidx/compose/material3/i10;->f:J

    .line 16
    iput-wide p8, p0, Landroidx/compose/material3/i10;->g:J

    .line 18
    iput-wide p10, p0, Landroidx/compose/material3/i10;->h:J

    .line 20
    iput-wide p12, p0, Landroidx/compose/material3/i10;->i:J

    .line 22
    iput-object p14, p0, Landroidx/compose/material3/i10;->j:Lkotlin/jvm/functions/Function2;

    .line 24
    iput p15, p0, Landroidx/compose/material3/i10;->k:I

    .line 26
    move/from16 p1, p16

    .line 28
    iput p1, p0, Landroidx/compose/material3/i10;->l:I

    .line 30
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/compose/material3/i10;->a:Landroidx/compose/ui/g0;

    .line 5
    iget-object v2, v0, Landroidx/compose/material3/i10;->b:Lkotlin/jvm/functions/Function2;

    .line 7
    iget-object v3, v0, Landroidx/compose/material3/i10;->c:Lkotlin/jvm/functions/Function2;

    .line 9
    iget-boolean v4, v0, Landroidx/compose/material3/i10;->d:Z

    .line 11
    iget-object v5, v0, Landroidx/compose/material3/i10;->e:Landroidx/compose/ui/graphics/j5;

    .line 13
    iget-wide v6, v0, Landroidx/compose/material3/i10;->f:J

    .line 15
    iget-wide v8, v0, Landroidx/compose/material3/i10;->g:J

    .line 17
    iget-wide v10, v0, Landroidx/compose/material3/i10;->h:J

    .line 19
    iget-wide v12, v0, Landroidx/compose/material3/i10;->i:J

    .line 21
    iget-object v14, v0, Landroidx/compose/material3/i10;->j:Lkotlin/jvm/functions/Function2;

    .line 23
    iget v15, v0, Landroidx/compose/material3/i10;->k:I

    .line 25
    move-object/from16 v16, v1

    .line 27
    iget v1, v0, Landroidx/compose/material3/i10;->l:I

    .line 29
    move-object/from16 v17, p1

    .line 31
    check-cast v17, Landroidx/compose/runtime/h0;

    .line 33
    move-object/from16 v18, p2

    .line 35
    check-cast v18, Ljava/lang/Integer;

    .line 37
    invoke-virtual/range {v18 .. v18}, Ljava/lang/Integer;->intValue()I

    .line 40
    move-result v18

    .line 41
    move-object/from16 v19, v16

    .line 43
    move/from16 v16, v1

    .line 45
    move-object/from16 v1, v19

    .line 47
    invoke-static/range {v1 .. v18}, Landroidx/compose/material3/k10;->d(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/graphics/j5;JJJJLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 50
    move-result-object v1

    .line 51
    return-object v1
.end method

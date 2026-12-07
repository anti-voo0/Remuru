.class public final synthetic Landroidx/compose/material3/xy;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:Landroidx/compose/material3/s00;

.field public final synthetic c:J

.field public final synthetic d:J

.field public final synthetic e:J

.field public final synthetic f:J

.field public final synthetic g:F

.field public final synthetic h:F

.field public final synthetic i:Lkotlin/jvm/functions/Function2;

.field public final synthetic j:Lkotlin/jvm/functions/Function3;

.field public final synthetic k:Z

.field public final synthetic l:Z


# direct methods
.method public synthetic constructor <init>(FLandroidx/compose/material3/s00;JJJJFFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;ZZ)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/material3/xy;->a:F

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/xy;->b:Landroidx/compose/material3/s00;

    .line 8
    iput-wide p3, p0, Landroidx/compose/material3/xy;->c:J

    .line 10
    iput-wide p5, p0, Landroidx/compose/material3/xy;->d:J

    .line 12
    iput-wide p7, p0, Landroidx/compose/material3/xy;->e:J

    .line 14
    iput-wide p9, p0, Landroidx/compose/material3/xy;->f:J

    .line 16
    iput p11, p0, Landroidx/compose/material3/xy;->g:F

    .line 18
    iput p12, p0, Landroidx/compose/material3/xy;->h:F

    .line 20
    iput-object p13, p0, Landroidx/compose/material3/xy;->i:Lkotlin/jvm/functions/Function2;

    .line 22
    iput-object p14, p0, Landroidx/compose/material3/xy;->j:Lkotlin/jvm/functions/Function3;

    .line 24
    iput-boolean p15, p0, Landroidx/compose/material3/xy;->k:Z

    .line 26
    move/from16 p1, p16

    .line 28
    iput-boolean p1, p0, Landroidx/compose/material3/xy;->l:Z

    .line 30
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget v1, v0, Landroidx/compose/material3/xy;->a:F

    .line 5
    iget-object v2, v0, Landroidx/compose/material3/xy;->b:Landroidx/compose/material3/s00;

    .line 7
    iget-wide v3, v0, Landroidx/compose/material3/xy;->c:J

    .line 9
    iget-wide v5, v0, Landroidx/compose/material3/xy;->d:J

    .line 11
    iget-wide v7, v0, Landroidx/compose/material3/xy;->e:J

    .line 13
    iget-wide v9, v0, Landroidx/compose/material3/xy;->f:J

    .line 15
    iget v11, v0, Landroidx/compose/material3/xy;->g:F

    .line 17
    iget v12, v0, Landroidx/compose/material3/xy;->h:F

    .line 19
    iget-object v13, v0, Landroidx/compose/material3/xy;->i:Lkotlin/jvm/functions/Function2;

    .line 21
    iget-object v14, v0, Landroidx/compose/material3/xy;->j:Lkotlin/jvm/functions/Function3;

    .line 23
    iget-boolean v15, v0, Landroidx/compose/material3/xy;->k:Z

    .line 25
    move/from16 v16, v1

    .line 27
    iget-boolean v1, v0, Landroidx/compose/material3/xy;->l:Z

    .line 29
    move-object/from16 v17, p1

    .line 31
    check-cast v17, Landroidx/compose/ui/graphics/drawscope/f;

    .line 33
    move/from16 v18, v16

    .line 35
    move/from16 v16, v1

    .line 37
    move/from16 v1, v18

    .line 39
    invoke-static/range {v1 .. v17}, Landroidx/compose/material3/jz;->c(FLandroidx/compose/material3/s00;JJJJFFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;ZZLandroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;

    .line 42
    move-result-object v1

    .line 43
    return-object v1
.end method

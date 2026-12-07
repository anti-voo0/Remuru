.class public final synthetic Landroidx/compose/material3/g10;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/t00;

.field public final synthetic b:Landroidx/compose/ui/g0;

.field public final synthetic c:Z

.field public final synthetic d:Landroidx/compose/ui/graphics/j5;

.field public final synthetic e:J

.field public final synthetic f:J

.field public final synthetic g:J

.field public final synthetic h:J

.field public final synthetic i:J

.field public final synthetic j:I

.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/t00;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;JJJJJII)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/g10;->a:Landroidx/compose/material3/t00;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/g10;->b:Landroidx/compose/ui/g0;

    .line 8
    iput-boolean p3, p0, Landroidx/compose/material3/g10;->c:Z

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/g10;->d:Landroidx/compose/ui/graphics/j5;

    .line 12
    iput-wide p5, p0, Landroidx/compose/material3/g10;->e:J

    .line 14
    iput-wide p7, p0, Landroidx/compose/material3/g10;->f:J

    .line 16
    iput-wide p9, p0, Landroidx/compose/material3/g10;->g:J

    .line 18
    iput-wide p11, p0, Landroidx/compose/material3/g10;->h:J

    .line 20
    iput-wide p13, p0, Landroidx/compose/material3/g10;->i:J

    .line 22
    iput p15, p0, Landroidx/compose/material3/g10;->j:I

    .line 24
    move/from16 p1, p16

    .line 26
    iput p1, p0, Landroidx/compose/material3/g10;->k:I

    .line 28
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/compose/material3/g10;->a:Landroidx/compose/material3/t00;

    .line 5
    iget-object v2, v0, Landroidx/compose/material3/g10;->b:Landroidx/compose/ui/g0;

    .line 7
    iget-boolean v3, v0, Landroidx/compose/material3/g10;->c:Z

    .line 9
    iget-object v4, v0, Landroidx/compose/material3/g10;->d:Landroidx/compose/ui/graphics/j5;

    .line 11
    iget-wide v5, v0, Landroidx/compose/material3/g10;->e:J

    .line 13
    iget-wide v7, v0, Landroidx/compose/material3/g10;->f:J

    .line 15
    iget-wide v9, v0, Landroidx/compose/material3/g10;->g:J

    .line 17
    iget-wide v11, v0, Landroidx/compose/material3/g10;->h:J

    .line 19
    iget-wide v13, v0, Landroidx/compose/material3/g10;->i:J

    .line 21
    iget v15, v0, Landroidx/compose/material3/g10;->j:I

    .line 23
    move-object/from16 v16, v1

    .line 25
    iget v1, v0, Landroidx/compose/material3/g10;->k:I

    .line 27
    move-object/from16 v17, p1

    .line 29
    check-cast v17, Landroidx/compose/runtime/h0;

    .line 31
    move-object/from16 v18, p2

    .line 33
    check-cast v18, Ljava/lang/Integer;

    .line 35
    invoke-virtual/range {v18 .. v18}, Ljava/lang/Integer;->intValue()I

    .line 38
    move-result v18

    .line 39
    move-object/from16 v19, v16

    .line 41
    move/from16 v16, v1

    .line 43
    move-object/from16 v1, v19

    .line 45
    invoke-static/range {v1 .. v18}, Landroidx/compose/material3/k10;->a(Landroidx/compose/material3/t00;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;JJJJJIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 48
    move-result-object v1

    .line 49
    return-object v1
.end method

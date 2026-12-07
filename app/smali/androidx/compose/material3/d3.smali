.class public final synthetic Landroidx/compose/material3/d3;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/sx;

.field public final synthetic b:F

.field public final synthetic c:F

.field public final synthetic d:Z

.field public final synthetic e:Landroidx/compose/ui/graphics/j5;

.field public final synthetic f:J

.field public final synthetic g:J

.field public final synthetic h:F

.field public final synthetic i:F

.field public final synthetic j:Lkotlin/jvm/functions/Function2;

.field public final synthetic k:Lkotlin/jvm/functions/Function3;

.field public final synthetic l:I

.field public final synthetic m:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/sx;FFZLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/d3;->a:Landroidx/compose/material3/sx;

    .line 6
    iput p2, p0, Landroidx/compose/material3/d3;->b:F

    .line 8
    iput p3, p0, Landroidx/compose/material3/d3;->c:F

    .line 10
    iput-boolean p4, p0, Landroidx/compose/material3/d3;->d:Z

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/d3;->e:Landroidx/compose/ui/graphics/j5;

    .line 14
    iput-wide p6, p0, Landroidx/compose/material3/d3;->f:J

    .line 16
    iput-wide p8, p0, Landroidx/compose/material3/d3;->g:J

    .line 18
    iput p10, p0, Landroidx/compose/material3/d3;->h:F

    .line 20
    iput p11, p0, Landroidx/compose/material3/d3;->i:F

    .line 22
    iput-object p12, p0, Landroidx/compose/material3/d3;->j:Lkotlin/jvm/functions/Function2;

    .line 24
    iput-object p13, p0, Landroidx/compose/material3/d3;->k:Lkotlin/jvm/functions/Function3;

    .line 26
    iput p14, p0, Landroidx/compose/material3/d3;->l:I

    .line 28
    iput p15, p0, Landroidx/compose/material3/d3;->m:I

    .line 30
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/compose/material3/d3;->a:Landroidx/compose/material3/sx;

    .line 5
    iget v2, v0, Landroidx/compose/material3/d3;->b:F

    .line 7
    iget v3, v0, Landroidx/compose/material3/d3;->c:F

    .line 9
    iget-boolean v4, v0, Landroidx/compose/material3/d3;->d:Z

    .line 11
    iget-object v5, v0, Landroidx/compose/material3/d3;->e:Landroidx/compose/ui/graphics/j5;

    .line 13
    iget-wide v6, v0, Landroidx/compose/material3/d3;->f:J

    .line 15
    iget-wide v8, v0, Landroidx/compose/material3/d3;->g:J

    .line 17
    iget v10, v0, Landroidx/compose/material3/d3;->h:F

    .line 19
    iget v11, v0, Landroidx/compose/material3/d3;->i:F

    .line 21
    iget-object v12, v0, Landroidx/compose/material3/d3;->j:Lkotlin/jvm/functions/Function2;

    .line 23
    iget-object v13, v0, Landroidx/compose/material3/d3;->k:Lkotlin/jvm/functions/Function3;

    .line 25
    iget v14, v0, Landroidx/compose/material3/d3;->l:I

    .line 27
    iget v15, v0, Landroidx/compose/material3/d3;->m:I

    .line 29
    move-object/from16 v16, p1

    .line 31
    check-cast v16, Landroidx/compose/runtime/h0;

    .line 33
    move-object/from16 v17, p2

    .line 35
    check-cast v17, Ljava/lang/Integer;

    .line 37
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Integer;->intValue()I

    .line 40
    move-result v17

    .line 41
    invoke-static/range {v1 .. v17}, Landroidx/compose/material3/k3;->a(Landroidx/compose/material3/sx;FFZLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 44
    move-result-object v1

    .line 45
    return-object v1
.end method

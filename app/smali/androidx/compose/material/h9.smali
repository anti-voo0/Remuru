.class public final synthetic Landroidx/compose/material/h9;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Lkotlin/jvm/functions/Function3;

.field public final synthetic b:Landroidx/compose/ui/g0;

.field public final synthetic c:Landroidx/compose/material/w9;

.field public final synthetic d:Z

.field public final synthetic e:Landroidx/compose/ui/graphics/j5;

.field public final synthetic f:F

.field public final synthetic g:J

.field public final synthetic h:J

.field public final synthetic i:J

.field public final synthetic j:Lkotlin/jvm/functions/Function2;

.field public final synthetic k:I

.field public final synthetic l:I


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;Landroidx/compose/material/w9;ZLandroidx/compose/ui/graphics/j5;FJJJLkotlin/jvm/functions/Function2;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/h9;->a:Lkotlin/jvm/functions/Function3;

    .line 6
    iput-object p2, p0, Landroidx/compose/material/h9;->b:Landroidx/compose/ui/g0;

    .line 8
    iput-object p3, p0, Landroidx/compose/material/h9;->c:Landroidx/compose/material/w9;

    .line 10
    iput-boolean p4, p0, Landroidx/compose/material/h9;->d:Z

    .line 12
    iput-object p5, p0, Landroidx/compose/material/h9;->e:Landroidx/compose/ui/graphics/j5;

    .line 14
    iput p6, p0, Landroidx/compose/material/h9;->f:F

    .line 16
    iput-wide p7, p0, Landroidx/compose/material/h9;->g:J

    .line 18
    iput-wide p9, p0, Landroidx/compose/material/h9;->h:J

    .line 20
    iput-wide p11, p0, Landroidx/compose/material/h9;->i:J

    .line 22
    iput-object p13, p0, Landroidx/compose/material/h9;->j:Lkotlin/jvm/functions/Function2;

    .line 24
    iput p14, p0, Landroidx/compose/material/h9;->k:I

    .line 26
    iput p15, p0, Landroidx/compose/material/h9;->l:I

    .line 28
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/compose/material/h9;->a:Lkotlin/jvm/functions/Function3;

    .line 5
    iget-object v2, v0, Landroidx/compose/material/h9;->b:Landroidx/compose/ui/g0;

    .line 7
    iget-object v3, v0, Landroidx/compose/material/h9;->c:Landroidx/compose/material/w9;

    .line 9
    iget-boolean v4, v0, Landroidx/compose/material/h9;->d:Z

    .line 11
    iget-object v5, v0, Landroidx/compose/material/h9;->e:Landroidx/compose/ui/graphics/j5;

    .line 13
    iget v6, v0, Landroidx/compose/material/h9;->f:F

    .line 15
    iget-wide v7, v0, Landroidx/compose/material/h9;->g:J

    .line 17
    iget-wide v9, v0, Landroidx/compose/material/h9;->h:J

    .line 19
    iget-wide v11, v0, Landroidx/compose/material/h9;->i:J

    .line 21
    iget-object v13, v0, Landroidx/compose/material/h9;->j:Lkotlin/jvm/functions/Function2;

    .line 23
    iget v14, v0, Landroidx/compose/material/h9;->k:I

    .line 25
    iget v15, v0, Landroidx/compose/material/h9;->l:I

    .line 27
    move-object/from16 v16, p1

    .line 29
    check-cast v16, Landroidx/compose/runtime/h0;

    .line 31
    move-object/from16 v17, p2

    .line 33
    check-cast v17, Ljava/lang/Integer;

    .line 35
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Integer;->intValue()I

    .line 38
    move-result v17

    .line 39
    invoke-static/range {v1 .. v17}, Landroidx/compose/material/o9;->r(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;Landroidx/compose/material/w9;ZLandroidx/compose/ui/graphics/j5;FJJJLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 42
    move-result-object v1

    .line 43
    return-object v1
.end method

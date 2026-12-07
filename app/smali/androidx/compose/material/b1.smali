.class public final synthetic Landroidx/compose/material/b1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function4;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:Z

.field public final synthetic c:Z

.field public final synthetic d:Landroidx/compose/material/l2;

.field public final synthetic e:Landroidx/compose/material/z;

.field public final synthetic f:Lkotlinx/coroutines/r0;

.field public final synthetic g:Landroidx/compose/ui/graphics/j5;

.field public final synthetic h:J

.field public final synthetic i:J

.field public final synthetic j:F

.field public final synthetic k:F

.field public final synthetic l:F

.field public final synthetic m:F

.field public final synthetic n:Lkotlin/jvm/functions/Function2;

.field public final synthetic o:J

.field public final synthetic p:Lkotlin/jvm/functions/Function3;


# direct methods
.method public synthetic constructor <init>(FZZLandroidx/compose/material/l2;Landroidx/compose/material/z;Lkotlinx/coroutines/r0;Landroidx/compose/ui/graphics/j5;JJFFFFLkotlin/jvm/functions/Function2;JLkotlin/jvm/functions/Function3;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/material/b1;->a:F

    .line 6
    iput-boolean p2, p0, Landroidx/compose/material/b1;->b:Z

    .line 8
    iput-boolean p3, p0, Landroidx/compose/material/b1;->c:Z

    .line 10
    iput-object p4, p0, Landroidx/compose/material/b1;->d:Landroidx/compose/material/l2;

    .line 12
    iput-object p5, p0, Landroidx/compose/material/b1;->e:Landroidx/compose/material/z;

    .line 14
    iput-object p6, p0, Landroidx/compose/material/b1;->f:Lkotlinx/coroutines/r0;

    .line 16
    iput-object p7, p0, Landroidx/compose/material/b1;->g:Landroidx/compose/ui/graphics/j5;

    .line 18
    iput-wide p8, p0, Landroidx/compose/material/b1;->h:J

    .line 20
    iput-wide p10, p0, Landroidx/compose/material/b1;->i:J

    .line 22
    iput p12, p0, Landroidx/compose/material/b1;->j:F

    .line 24
    iput p13, p0, Landroidx/compose/material/b1;->k:F

    .line 26
    iput p14, p0, Landroidx/compose/material/b1;->l:F

    .line 28
    iput p15, p0, Landroidx/compose/material/b1;->m:F

    .line 30
    move-object/from16 p1, p16

    .line 32
    iput-object p1, p0, Landroidx/compose/material/b1;->n:Lkotlin/jvm/functions/Function2;

    .line 34
    move-wide/from16 p1, p17

    .line 36
    iput-wide p1, p0, Landroidx/compose/material/b1;->o:J

    .line 38
    move-object/from16 p1, p19

    .line 40
    iput-object p1, p0, Landroidx/compose/material/b1;->p:Lkotlin/jvm/functions/Function3;

    .line 42
    return-void
.end method


# virtual methods
.method public final H(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 26

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget v1, v0, Landroidx/compose/material/b1;->a:F

    .line 5
    iget-boolean v2, v0, Landroidx/compose/material/b1;->b:Z

    .line 7
    iget-boolean v3, v0, Landroidx/compose/material/b1;->c:Z

    .line 9
    iget-object v4, v0, Landroidx/compose/material/b1;->d:Landroidx/compose/material/l2;

    .line 11
    iget-object v5, v0, Landroidx/compose/material/b1;->e:Landroidx/compose/material/z;

    .line 13
    iget-object v6, v0, Landroidx/compose/material/b1;->f:Lkotlinx/coroutines/r0;

    .line 15
    iget-object v7, v0, Landroidx/compose/material/b1;->g:Landroidx/compose/ui/graphics/j5;

    .line 17
    iget-wide v8, v0, Landroidx/compose/material/b1;->h:J

    .line 19
    iget-wide v10, v0, Landroidx/compose/material/b1;->i:J

    .line 21
    iget v12, v0, Landroidx/compose/material/b1;->j:F

    .line 23
    iget v13, v0, Landroidx/compose/material/b1;->k:F

    .line 25
    iget v14, v0, Landroidx/compose/material/b1;->l:F

    .line 27
    iget v15, v0, Landroidx/compose/material/b1;->m:F

    .line 29
    move/from16 v16, v1

    .line 31
    iget-object v1, v0, Landroidx/compose/material/b1;->n:Lkotlin/jvm/functions/Function2;

    .line 33
    move-object/from16 v18, v1

    .line 35
    move/from16 v17, v2

    .line 37
    iget-wide v1, v0, Landroidx/compose/material/b1;->o:J

    .line 39
    move-wide/from16 v19, v1

    .line 41
    iget-object v1, v0, Landroidx/compose/material/b1;->p:Lkotlin/jvm/functions/Function3;

    .line 43
    move-object/from16 v2, p1

    .line 45
    check-cast v2, Landroidx/compose/ui/unit/c;

    .line 47
    move-object/from16 v21, p2

    .line 49
    check-cast v21, Ljava/lang/Float;

    .line 51
    invoke-virtual/range {v21 .. v21}, Ljava/lang/Float;->floatValue()F

    .line 54
    move-result v21

    .line 55
    move-object/from16 v22, p3

    .line 57
    check-cast v22, Landroidx/compose/runtime/h0;

    .line 59
    move-object/from16 v23, p4

    .line 61
    check-cast v23, Ljava/lang/Integer;

    .line 63
    invoke-virtual/range {v23 .. v23}, Ljava/lang/Integer;->intValue()I

    .line 66
    move-result v23

    .line 67
    move-wide/from16 v24, v19

    .line 69
    move-object/from16 v19, v1

    .line 71
    move-object/from16 v20, v2

    .line 73
    move/from16 v1, v16

    .line 75
    move/from16 v2, v17

    .line 77
    move-object/from16 v16, v18

    .line 79
    move-wide/from16 v17, v24

    .line 81
    invoke-static/range {v1 .. v23}, Landroidx/compose/material/e2;->m(FZZLandroidx/compose/material/l2;Landroidx/compose/material/z;Lkotlinx/coroutines/r0;Landroidx/compose/ui/graphics/j5;JJFFFFLkotlin/jvm/functions/Function2;JLkotlin/jvm/functions/Function3;Landroidx/compose/ui/unit/c;FLandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 84
    move-result-object v1

    .line 85
    return-object v1
.end method

.class public final synthetic Landroidx/compose/material3/k50;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Landroidx/compose/ui/g0;

.field public final synthetic c:J

.field public final synthetic d:J

.field public final synthetic e:Landroidx/compose/ui/text/font/q0;

.field public final synthetic f:Landroidx/compose/ui/text/font/v0;

.field public final synthetic g:Landroidx/compose/ui/text/font/y;

.field public final synthetic h:J

.field public final synthetic i:Landroidx/compose/ui/text/style/n;

.field public final synthetic j:Landroidx/compose/ui/text/style/l;

.field public final synthetic k:J

.field public final synthetic l:I

.field public final synthetic m:Z

.field public final synthetic n:I

.field public final synthetic o:Lkotlin/jvm/functions/Function1;

.field public final synthetic p:Landroidx/compose/ui/text/v4;

.field public final synthetic q:I

.field public final synthetic r:I

.field public final synthetic s:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Landroidx/compose/ui/g0;JJLandroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/y;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/text/style/l;JIZILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/v4;III)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/k50;->a:Ljava/lang/String;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/k50;->b:Landroidx/compose/ui/g0;

    .line 8
    iput-wide p3, p0, Landroidx/compose/material3/k50;->c:J

    .line 10
    iput-wide p5, p0, Landroidx/compose/material3/k50;->d:J

    .line 12
    iput-object p7, p0, Landroidx/compose/material3/k50;->e:Landroidx/compose/ui/text/font/q0;

    .line 14
    iput-object p8, p0, Landroidx/compose/material3/k50;->f:Landroidx/compose/ui/text/font/v0;

    .line 16
    iput-object p9, p0, Landroidx/compose/material3/k50;->g:Landroidx/compose/ui/text/font/y;

    .line 18
    iput-wide p10, p0, Landroidx/compose/material3/k50;->h:J

    .line 20
    iput-object p12, p0, Landroidx/compose/material3/k50;->i:Landroidx/compose/ui/text/style/n;

    .line 22
    iput-object p13, p0, Landroidx/compose/material3/k50;->j:Landroidx/compose/ui/text/style/l;

    .line 24
    iput-wide p14, p0, Landroidx/compose/material3/k50;->k:J

    .line 26
    move/from16 p1, p16

    .line 28
    iput p1, p0, Landroidx/compose/material3/k50;->l:I

    .line 30
    move/from16 p1, p17

    .line 32
    iput-boolean p1, p0, Landroidx/compose/material3/k50;->m:Z

    .line 34
    move/from16 p1, p18

    .line 36
    iput p1, p0, Landroidx/compose/material3/k50;->n:I

    .line 38
    move-object/from16 p1, p19

    .line 40
    iput-object p1, p0, Landroidx/compose/material3/k50;->o:Lkotlin/jvm/functions/Function1;

    .line 42
    move-object/from16 p1, p20

    .line 44
    iput-object p1, p0, Landroidx/compose/material3/k50;->p:Landroidx/compose/ui/text/v4;

    .line 46
    move/from16 p1, p21

    .line 48
    iput p1, p0, Landroidx/compose/material3/k50;->q:I

    .line 50
    move/from16 p1, p22

    .line 52
    iput p1, p0, Landroidx/compose/material3/k50;->r:I

    .line 54
    move/from16 p1, p23

    .line 56
    iput p1, p0, Landroidx/compose/material3/k50;->s:I

    .line 58
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 27

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/compose/material3/k50;->a:Ljava/lang/String;

    .line 5
    iget-object v2, v0, Landroidx/compose/material3/k50;->b:Landroidx/compose/ui/g0;

    .line 7
    iget-wide v3, v0, Landroidx/compose/material3/k50;->c:J

    .line 9
    iget-wide v5, v0, Landroidx/compose/material3/k50;->d:J

    .line 11
    iget-object v7, v0, Landroidx/compose/material3/k50;->e:Landroidx/compose/ui/text/font/q0;

    .line 13
    iget-object v8, v0, Landroidx/compose/material3/k50;->f:Landroidx/compose/ui/text/font/v0;

    .line 15
    iget-object v9, v0, Landroidx/compose/material3/k50;->g:Landroidx/compose/ui/text/font/y;

    .line 17
    iget-wide v10, v0, Landroidx/compose/material3/k50;->h:J

    .line 19
    iget-object v12, v0, Landroidx/compose/material3/k50;->i:Landroidx/compose/ui/text/style/n;

    .line 21
    iget-object v13, v0, Landroidx/compose/material3/k50;->j:Landroidx/compose/ui/text/style/l;

    .line 23
    iget-wide v14, v0, Landroidx/compose/material3/k50;->k:J

    .line 25
    move-object/from16 v16, v1

    .line 27
    iget v1, v0, Landroidx/compose/material3/k50;->l:I

    .line 29
    move/from16 v17, v1

    .line 31
    iget-boolean v1, v0, Landroidx/compose/material3/k50;->m:Z

    .line 33
    move/from16 v18, v1

    .line 35
    iget v1, v0, Landroidx/compose/material3/k50;->n:I

    .line 37
    move/from16 v19, v1

    .line 39
    iget-object v1, v0, Landroidx/compose/material3/k50;->o:Lkotlin/jvm/functions/Function1;

    .line 41
    move-object/from16 v20, v1

    .line 43
    iget-object v1, v0, Landroidx/compose/material3/k50;->p:Landroidx/compose/ui/text/v4;

    .line 45
    move-object/from16 v21, v1

    .line 47
    iget v1, v0, Landroidx/compose/material3/k50;->q:I

    .line 49
    move/from16 v22, v1

    .line 51
    iget v1, v0, Landroidx/compose/material3/k50;->r:I

    .line 53
    move/from16 v23, v1

    .line 55
    iget v1, v0, Landroidx/compose/material3/k50;->s:I

    .line 57
    move-object/from16 v24, p1

    .line 59
    check-cast v24, Landroidx/compose/runtime/h0;

    .line 61
    move-object/from16 v25, p2

    .line 63
    check-cast v25, Ljava/lang/Integer;

    .line 65
    invoke-virtual/range {v25 .. v25}, Ljava/lang/Integer;->intValue()I

    .line 68
    move-result v25

    .line 69
    move/from16 v26, v23

    .line 71
    move/from16 v23, v1

    .line 73
    move-object/from16 v1, v16

    .line 75
    move/from16 v16, v17

    .line 77
    move/from16 v17, v18

    .line 79
    move/from16 v18, v19

    .line 81
    move-object/from16 v19, v20

    .line 83
    move-object/from16 v20, v21

    .line 85
    move/from16 v21, v22

    .line 87
    move/from16 v22, v26

    .line 89
    invoke-static/range {v1 .. v25}, Landroidx/compose/material3/q50;->j(Ljava/lang/String;Landroidx/compose/ui/g0;JJLandroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/y;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/text/style/l;JIZILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/v4;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 92
    move-result-object v1

    .line 93
    return-object v1
.end method

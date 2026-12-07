.class public final synthetic Landroidx/compose/material/fl;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Lkotlin/jvm/functions/Function1;

.field public final synthetic c:Landroidx/compose/ui/g0;

.field public final synthetic d:Z

.field public final synthetic e:Landroidx/compose/ui/graphics/j5;

.field public final synthetic f:J

.field public final synthetic g:J

.field public final synthetic h:Landroidx/compose/foundation/l1;

.field public final synthetic i:F

.field public final synthetic j:Landroidx/compose/foundation/interaction/j;

.field public final synthetic k:Lkotlin/jvm/functions/Function2;

.field public final synthetic l:I

.field public final synthetic m:I

.field public final synthetic n:I


# direct methods
.method public synthetic constructor <init>(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;JJLandroidx/compose/foundation/l1;FLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;III)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Landroidx/compose/material/fl;->a:Z

    .line 6
    iput-object p2, p0, Landroidx/compose/material/fl;->b:Lkotlin/jvm/functions/Function1;

    .line 8
    iput-object p3, p0, Landroidx/compose/material/fl;->c:Landroidx/compose/ui/g0;

    .line 10
    iput-boolean p4, p0, Landroidx/compose/material/fl;->d:Z

    .line 12
    iput-object p5, p0, Landroidx/compose/material/fl;->e:Landroidx/compose/ui/graphics/j5;

    .line 14
    iput-wide p6, p0, Landroidx/compose/material/fl;->f:J

    .line 16
    iput-wide p8, p0, Landroidx/compose/material/fl;->g:J

    .line 18
    iput-object p10, p0, Landroidx/compose/material/fl;->h:Landroidx/compose/foundation/l1;

    .line 20
    iput p11, p0, Landroidx/compose/material/fl;->i:F

    .line 22
    iput-object p12, p0, Landroidx/compose/material/fl;->j:Landroidx/compose/foundation/interaction/j;

    .line 24
    iput-object p13, p0, Landroidx/compose/material/fl;->k:Lkotlin/jvm/functions/Function2;

    .line 26
    iput p14, p0, Landroidx/compose/material/fl;->l:I

    .line 28
    iput p15, p0, Landroidx/compose/material/fl;->m:I

    .line 30
    move/from16 p1, p16

    .line 32
    iput p1, p0, Landroidx/compose/material/fl;->n:I

    .line 34
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-boolean v1, v0, Landroidx/compose/material/fl;->a:Z

    .line 5
    iget-object v2, v0, Landroidx/compose/material/fl;->b:Lkotlin/jvm/functions/Function1;

    .line 7
    iget-object v3, v0, Landroidx/compose/material/fl;->c:Landroidx/compose/ui/g0;

    .line 9
    iget-boolean v4, v0, Landroidx/compose/material/fl;->d:Z

    .line 11
    iget-object v5, v0, Landroidx/compose/material/fl;->e:Landroidx/compose/ui/graphics/j5;

    .line 13
    iget-wide v6, v0, Landroidx/compose/material/fl;->f:J

    .line 15
    iget-wide v8, v0, Landroidx/compose/material/fl;->g:J

    .line 17
    iget-object v10, v0, Landroidx/compose/material/fl;->h:Landroidx/compose/foundation/l1;

    .line 19
    iget v11, v0, Landroidx/compose/material/fl;->i:F

    .line 21
    iget-object v12, v0, Landroidx/compose/material/fl;->j:Landroidx/compose/foundation/interaction/j;

    .line 23
    iget-object v13, v0, Landroidx/compose/material/fl;->k:Lkotlin/jvm/functions/Function2;

    .line 25
    iget v14, v0, Landroidx/compose/material/fl;->l:I

    .line 27
    iget v15, v0, Landroidx/compose/material/fl;->m:I

    .line 29
    move/from16 v16, v1

    .line 31
    iget v1, v0, Landroidx/compose/material/fl;->n:I

    .line 33
    move-object/from16 v17, p1

    .line 35
    check-cast v17, Landroidx/compose/runtime/h0;

    .line 37
    move-object/from16 v18, p2

    .line 39
    check-cast v18, Ljava/lang/Integer;

    .line 41
    invoke-virtual/range {v18 .. v18}, Ljava/lang/Integer;->intValue()I

    .line 44
    move-result v18

    .line 45
    move/from16 v19, v16

    .line 47
    move/from16 v16, v1

    .line 49
    move/from16 v1, v19

    .line 51
    invoke-static/range {v1 .. v18}, Landroidx/compose/material/il;->f(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;JJLandroidx/compose/foundation/l1;FLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 54
    move-result-object v1

    .line 55
    return-object v1
.end method

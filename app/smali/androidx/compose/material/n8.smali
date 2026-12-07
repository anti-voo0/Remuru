.class public final synthetic Landroidx/compose/material/n8;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Landroidx/compose/material/a3;

.field public final synthetic c:Lkotlin/jvm/functions/Function2;

.field public final synthetic d:J

.field public final synthetic e:Lkotlinx/coroutines/r0;

.field public final synthetic f:Landroidx/compose/ui/graphics/j5;

.field public final synthetic g:J

.field public final synthetic h:J

.field public final synthetic i:F

.field public final synthetic j:Lkotlin/jvm/functions/Function3;


# direct methods
.method public synthetic constructor <init>(ZLandroidx/compose/material/a3;Lkotlin/jvm/functions/Function2;JLkotlinx/coroutines/r0;Landroidx/compose/ui/graphics/j5;JJFLkotlin/jvm/functions/Function3;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Landroidx/compose/material/n8;->a:Z

    .line 6
    iput-object p2, p0, Landroidx/compose/material/n8;->b:Landroidx/compose/material/a3;

    .line 8
    iput-object p3, p0, Landroidx/compose/material/n8;->c:Lkotlin/jvm/functions/Function2;

    .line 10
    iput-wide p4, p0, Landroidx/compose/material/n8;->d:J

    .line 12
    iput-object p6, p0, Landroidx/compose/material/n8;->e:Lkotlinx/coroutines/r0;

    .line 14
    iput-object p7, p0, Landroidx/compose/material/n8;->f:Landroidx/compose/ui/graphics/j5;

    .line 16
    iput-wide p8, p0, Landroidx/compose/material/n8;->g:J

    .line 18
    iput-wide p10, p0, Landroidx/compose/material/n8;->h:J

    .line 20
    iput p12, p0, Landroidx/compose/material/n8;->i:F

    .line 22
    iput-object p13, p0, Landroidx/compose/material/n8;->j:Lkotlin/jvm/functions/Function3;

    .line 24
    return-void
.end method


# virtual methods
.method public final r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-boolean v1, v0, Landroidx/compose/material/n8;->a:Z

    .line 5
    iget-object v2, v0, Landroidx/compose/material/n8;->b:Landroidx/compose/material/a3;

    .line 7
    iget-object v3, v0, Landroidx/compose/material/n8;->c:Lkotlin/jvm/functions/Function2;

    .line 9
    iget-wide v4, v0, Landroidx/compose/material/n8;->d:J

    .line 11
    iget-object v6, v0, Landroidx/compose/material/n8;->e:Lkotlinx/coroutines/r0;

    .line 13
    iget-object v7, v0, Landroidx/compose/material/n8;->f:Landroidx/compose/ui/graphics/j5;

    .line 15
    iget-wide v8, v0, Landroidx/compose/material/n8;->g:J

    .line 17
    iget-wide v10, v0, Landroidx/compose/material/n8;->h:J

    .line 19
    iget v12, v0, Landroidx/compose/material/n8;->i:F

    .line 21
    iget-object v13, v0, Landroidx/compose/material/n8;->j:Lkotlin/jvm/functions/Function3;

    .line 23
    move-object/from16 v14, p1

    .line 25
    check-cast v14, Landroidx/compose/foundation/layout/n0;

    .line 27
    move-object/from16 v15, p2

    .line 29
    check-cast v15, Landroidx/compose/runtime/h0;

    .line 31
    move-object/from16 v16, p3

    .line 33
    check-cast v16, Ljava/lang/Integer;

    .line 35
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Integer;->intValue()I

    .line 38
    move-result v16

    .line 39
    invoke-static/range {v1 .. v16}, Landroidx/compose/material/o9;->o(ZLandroidx/compose/material/a3;Lkotlin/jvm/functions/Function2;JLkotlinx/coroutines/r0;Landroidx/compose/ui/graphics/j5;JJFLkotlin/jvm/functions/Function3;Landroidx/compose/foundation/layout/n0;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 42
    move-result-object v1

    .line 43
    return-object v1
.end method

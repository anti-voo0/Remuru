.class public final synthetic Landroidx/compose/material/f9;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic a:Landroidx/compose/material/w9;

.field public final synthetic b:Z

.field public final synthetic c:Lkotlinx/coroutines/r0;

.field public final synthetic d:J

.field public final synthetic e:Landroidx/compose/ui/graphics/j5;

.field public final synthetic f:J

.field public final synthetic g:J

.field public final synthetic h:F

.field public final synthetic i:Lkotlin/jvm/functions/Function2;

.field public final synthetic j:Lkotlin/jvm/functions/Function3;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material/w9;ZLkotlinx/coroutines/r0;JLandroidx/compose/ui/graphics/j5;JJFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/f9;->a:Landroidx/compose/material/w9;

    .line 6
    iput-boolean p2, p0, Landroidx/compose/material/f9;->b:Z

    .line 8
    iput-object p3, p0, Landroidx/compose/material/f9;->c:Lkotlinx/coroutines/r0;

    .line 10
    iput-wide p4, p0, Landroidx/compose/material/f9;->d:J

    .line 12
    iput-object p6, p0, Landroidx/compose/material/f9;->e:Landroidx/compose/ui/graphics/j5;

    .line 14
    iput-wide p7, p0, Landroidx/compose/material/f9;->f:J

    .line 16
    iput-wide p9, p0, Landroidx/compose/material/f9;->g:J

    .line 18
    iput p11, p0, Landroidx/compose/material/f9;->h:F

    .line 20
    iput-object p12, p0, Landroidx/compose/material/f9;->i:Lkotlin/jvm/functions/Function2;

    .line 22
    iput-object p13, p0, Landroidx/compose/material/f9;->j:Lkotlin/jvm/functions/Function3;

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
    iget-object v1, v0, Landroidx/compose/material/f9;->a:Landroidx/compose/material/w9;

    .line 5
    iget-boolean v2, v0, Landroidx/compose/material/f9;->b:Z

    .line 7
    iget-object v3, v0, Landroidx/compose/material/f9;->c:Lkotlinx/coroutines/r0;

    .line 9
    iget-wide v4, v0, Landroidx/compose/material/f9;->d:J

    .line 11
    iget-object v6, v0, Landroidx/compose/material/f9;->e:Landroidx/compose/ui/graphics/j5;

    .line 13
    iget-wide v7, v0, Landroidx/compose/material/f9;->f:J

    .line 15
    iget-wide v9, v0, Landroidx/compose/material/f9;->g:J

    .line 17
    iget v11, v0, Landroidx/compose/material/f9;->h:F

    .line 19
    iget-object v12, v0, Landroidx/compose/material/f9;->i:Lkotlin/jvm/functions/Function2;

    .line 21
    iget-object v13, v0, Landroidx/compose/material/f9;->j:Lkotlin/jvm/functions/Function3;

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
    invoke-static/range {v1 .. v16}, Landroidx/compose/material/o9;->u(Landroidx/compose/material/w9;ZLkotlinx/coroutines/r0;JLandroidx/compose/ui/graphics/j5;JJFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/foundation/layout/n0;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 42
    move-result-object v1

    .line 43
    return-object v1
.end method

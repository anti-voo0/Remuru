.class public final synthetic Landroidx/compose/material3/j0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:Landroidx/compose/foundation/layout/t$e;

.field public final synthetic c:Landroidx/compose/ui/g0;

.field public final synthetic d:J

.field public final synthetic e:J

.field public final synthetic f:F

.field public final synthetic g:Landroidx/compose/foundation/layout/g8;

.field public final synthetic h:Landroidx/compose/foundation/layout/qa;

.field public final synthetic i:Landroidx/compose/material3/r2;

.field public final synthetic j:Lkotlin/jvm/functions/Function3;

.field public final synthetic k:I

.field public final synthetic l:I


# direct methods
.method public synthetic constructor <init>(FLandroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/g0;JJFLandroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/layout/qa;Landroidx/compose/material3/r2;Lkotlin/jvm/functions/Function3;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/material3/j0;->a:F

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/j0;->b:Landroidx/compose/foundation/layout/t$e;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/j0;->c:Landroidx/compose/ui/g0;

    .line 10
    iput-wide p4, p0, Landroidx/compose/material3/j0;->d:J

    .line 12
    iput-wide p6, p0, Landroidx/compose/material3/j0;->e:J

    .line 14
    iput p8, p0, Landroidx/compose/material3/j0;->f:F

    .line 16
    iput-object p9, p0, Landroidx/compose/material3/j0;->g:Landroidx/compose/foundation/layout/g8;

    .line 18
    iput-object p10, p0, Landroidx/compose/material3/j0;->h:Landroidx/compose/foundation/layout/qa;

    .line 20
    iput-object p11, p0, Landroidx/compose/material3/j0;->i:Landroidx/compose/material3/r2;

    .line 22
    iput-object p12, p0, Landroidx/compose/material3/j0;->j:Lkotlin/jvm/functions/Function3;

    .line 24
    iput p13, p0, Landroidx/compose/material3/j0;->k:I

    .line 26
    iput p14, p0, Landroidx/compose/material3/j0;->l:I

    .line 28
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget v1, v0, Landroidx/compose/material3/j0;->a:F

    .line 5
    iget-object v2, v0, Landroidx/compose/material3/j0;->b:Landroidx/compose/foundation/layout/t$e;

    .line 7
    iget-object v3, v0, Landroidx/compose/material3/j0;->c:Landroidx/compose/ui/g0;

    .line 9
    iget-wide v4, v0, Landroidx/compose/material3/j0;->d:J

    .line 11
    iget-wide v6, v0, Landroidx/compose/material3/j0;->e:J

    .line 13
    iget v8, v0, Landroidx/compose/material3/j0;->f:F

    .line 15
    iget-object v9, v0, Landroidx/compose/material3/j0;->g:Landroidx/compose/foundation/layout/g8;

    .line 17
    iget-object v10, v0, Landroidx/compose/material3/j0;->h:Landroidx/compose/foundation/layout/qa;

    .line 19
    iget-object v11, v0, Landroidx/compose/material3/j0;->i:Landroidx/compose/material3/r2;

    .line 21
    iget-object v12, v0, Landroidx/compose/material3/j0;->j:Lkotlin/jvm/functions/Function3;

    .line 23
    iget v13, v0, Landroidx/compose/material3/j0;->k:I

    .line 25
    iget v14, v0, Landroidx/compose/material3/j0;->l:I

    .line 27
    move-object/from16 v15, p1

    .line 29
    check-cast v15, Landroidx/compose/runtime/h0;

    .line 31
    move-object/from16 v16, p2

    .line 33
    check-cast v16, Ljava/lang/Integer;

    .line 35
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Integer;->intValue()I

    .line 38
    move-result v16

    .line 39
    invoke-static/range {v1 .. v16}, Landroidx/compose/material3/p1;->q(FLandroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/g0;JJFLandroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/layout/qa;Landroidx/compose/material3/r2;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 42
    move-result-object v1

    .line 43
    return-object v1
.end method

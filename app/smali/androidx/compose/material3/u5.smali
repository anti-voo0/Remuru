.class public final synthetic Landroidx/compose/material3/u5;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Lkotlin/jvm/functions/Function2;

.field public final synthetic b:Landroidx/compose/ui/text/v4;

.field public final synthetic c:J

.field public final synthetic d:Lkotlin/jvm/functions/Function2;

.field public final synthetic e:Lkotlin/jvm/functions/Function2;

.field public final synthetic f:Lkotlin/jvm/functions/Function2;

.field public final synthetic g:J

.field public final synthetic h:J

.field public final synthetic i:F

.field public final synthetic j:Landroidx/compose/foundation/layout/g8;

.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/v4;JLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;JJFLandroidx/compose/foundation/layout/g8;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/u5;->a:Lkotlin/jvm/functions/Function2;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/u5;->b:Landroidx/compose/ui/text/v4;

    .line 8
    iput-wide p3, p0, Landroidx/compose/material3/u5;->c:J

    .line 10
    iput-object p5, p0, Landroidx/compose/material3/u5;->d:Lkotlin/jvm/functions/Function2;

    .line 12
    iput-object p6, p0, Landroidx/compose/material3/u5;->e:Lkotlin/jvm/functions/Function2;

    .line 14
    iput-object p7, p0, Landroidx/compose/material3/u5;->f:Lkotlin/jvm/functions/Function2;

    .line 16
    iput-wide p8, p0, Landroidx/compose/material3/u5;->g:J

    .line 18
    iput-wide p10, p0, Landroidx/compose/material3/u5;->h:J

    .line 20
    iput p12, p0, Landroidx/compose/material3/u5;->i:F

    .line 22
    iput-object p13, p0, Landroidx/compose/material3/u5;->j:Landroidx/compose/foundation/layout/g8;

    .line 24
    iput p14, p0, Landroidx/compose/material3/u5;->k:I

    .line 26
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/compose/material3/u5;->a:Lkotlin/jvm/functions/Function2;

    .line 5
    iget-object v2, v0, Landroidx/compose/material3/u5;->b:Landroidx/compose/ui/text/v4;

    .line 7
    iget-wide v3, v0, Landroidx/compose/material3/u5;->c:J

    .line 9
    iget-object v5, v0, Landroidx/compose/material3/u5;->d:Lkotlin/jvm/functions/Function2;

    .line 11
    iget-object v6, v0, Landroidx/compose/material3/u5;->e:Lkotlin/jvm/functions/Function2;

    .line 13
    iget-object v7, v0, Landroidx/compose/material3/u5;->f:Lkotlin/jvm/functions/Function2;

    .line 15
    iget-wide v8, v0, Landroidx/compose/material3/u5;->g:J

    .line 17
    iget-wide v10, v0, Landroidx/compose/material3/u5;->h:J

    .line 19
    iget v12, v0, Landroidx/compose/material3/u5;->i:F

    .line 21
    iget-object v13, v0, Landroidx/compose/material3/u5;->j:Landroidx/compose/foundation/layout/g8;

    .line 23
    iget v14, v0, Landroidx/compose/material3/u5;->k:I

    .line 25
    move-object/from16 v15, p1

    .line 27
    check-cast v15, Landroidx/compose/runtime/h0;

    .line 29
    move-object/from16 v16, p2

    .line 31
    check-cast v16, Ljava/lang/Integer;

    .line 33
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Integer;->intValue()I

    .line 36
    move-result v16

    .line 37
    invoke-static/range {v1 .. v16}, Landroidx/compose/material3/x5;->e(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/v4;JLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;JJFLandroidx/compose/foundation/layout/g8;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 40
    move-result-object v1

    .line 41
    return-object v1
.end method

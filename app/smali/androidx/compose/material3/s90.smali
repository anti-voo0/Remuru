.class public final synthetic Landroidx/compose/material3/s90;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/l90;

.field public final synthetic b:Landroidx/compose/ui/g0;

.field public final synthetic c:J

.field public final synthetic d:Landroidx/compose/ui/graphics/j5;

.field public final synthetic e:J

.field public final synthetic f:J

.field public final synthetic g:F

.field public final synthetic h:F

.field public final synthetic i:Lkotlin/jvm/functions/Function2;

.field public final synthetic j:I

.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;JLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/s90;->a:Landroidx/compose/material3/l90;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/s90;->b:Landroidx/compose/ui/g0;

    .line 8
    iput-wide p3, p0, Landroidx/compose/material3/s90;->c:J

    .line 10
    iput-object p5, p0, Landroidx/compose/material3/s90;->d:Landroidx/compose/ui/graphics/j5;

    .line 12
    iput-wide p6, p0, Landroidx/compose/material3/s90;->e:J

    .line 14
    iput-wide p8, p0, Landroidx/compose/material3/s90;->f:J

    .line 16
    iput p10, p0, Landroidx/compose/material3/s90;->g:F

    .line 18
    iput p11, p0, Landroidx/compose/material3/s90;->h:F

    .line 20
    iput-object p12, p0, Landroidx/compose/material3/s90;->i:Lkotlin/jvm/functions/Function2;

    .line 22
    iput p13, p0, Landroidx/compose/material3/s90;->j:I

    .line 24
    iput p14, p0, Landroidx/compose/material3/s90;->k:I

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
    iget-object v1, v0, Landroidx/compose/material3/s90;->a:Landroidx/compose/material3/l90;

    .line 5
    iget-object v2, v0, Landroidx/compose/material3/s90;->b:Landroidx/compose/ui/g0;

    .line 7
    iget-wide v3, v0, Landroidx/compose/material3/s90;->c:J

    .line 9
    iget-object v5, v0, Landroidx/compose/material3/s90;->d:Landroidx/compose/ui/graphics/j5;

    .line 11
    iget-wide v6, v0, Landroidx/compose/material3/s90;->e:J

    .line 13
    iget-wide v8, v0, Landroidx/compose/material3/s90;->f:J

    .line 15
    iget v10, v0, Landroidx/compose/material3/s90;->g:F

    .line 17
    iget v11, v0, Landroidx/compose/material3/s90;->h:F

    .line 19
    iget-object v12, v0, Landroidx/compose/material3/s90;->i:Lkotlin/jvm/functions/Function2;

    .line 21
    iget v13, v0, Landroidx/compose/material3/s90;->j:I

    .line 23
    iget v14, v0, Landroidx/compose/material3/s90;->k:I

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
    invoke-static/range {v1 .. v16}, Landroidx/compose/material3/u90;->a(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;JLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 40
    move-result-object v1

    .line 41
    return-object v1
.end method

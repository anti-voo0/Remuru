.class public final synthetic Landroidx/compose/material3/z80;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/l90;

.field public final synthetic b:Landroidx/compose/ui/g0;

.field public final synthetic c:Landroidx/compose/ui/graphics/j5;

.field public final synthetic d:F

.field public final synthetic e:Landroidx/compose/ui/graphics/j5;

.field public final synthetic f:J

.field public final synthetic g:J

.field public final synthetic h:F

.field public final synthetic i:F

.field public final synthetic j:Lkotlin/jvm/functions/Function2;

.field public final synthetic k:I

.field public final synthetic l:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;FLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/z80;->a:Landroidx/compose/material3/l90;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/z80;->b:Landroidx/compose/ui/g0;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/z80;->c:Landroidx/compose/ui/graphics/j5;

    .line 10
    iput p4, p0, Landroidx/compose/material3/z80;->d:F

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/z80;->e:Landroidx/compose/ui/graphics/j5;

    .line 14
    iput-wide p6, p0, Landroidx/compose/material3/z80;->f:J

    .line 16
    iput-wide p8, p0, Landroidx/compose/material3/z80;->g:J

    .line 18
    iput p10, p0, Landroidx/compose/material3/z80;->h:F

    .line 20
    iput p11, p0, Landroidx/compose/material3/z80;->i:F

    .line 22
    iput-object p12, p0, Landroidx/compose/material3/z80;->j:Lkotlin/jvm/functions/Function2;

    .line 24
    iput p13, p0, Landroidx/compose/material3/z80;->k:I

    .line 26
    iput p14, p0, Landroidx/compose/material3/z80;->l:I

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
    iget-object v1, v0, Landroidx/compose/material3/z80;->a:Landroidx/compose/material3/l90;

    .line 5
    iget-object v2, v0, Landroidx/compose/material3/z80;->b:Landroidx/compose/ui/g0;

    .line 7
    iget-object v3, v0, Landroidx/compose/material3/z80;->c:Landroidx/compose/ui/graphics/j5;

    .line 9
    iget v4, v0, Landroidx/compose/material3/z80;->d:F

    .line 11
    iget-object v5, v0, Landroidx/compose/material3/z80;->e:Landroidx/compose/ui/graphics/j5;

    .line 13
    iget-wide v6, v0, Landroidx/compose/material3/z80;->f:J

    .line 15
    iget-wide v8, v0, Landroidx/compose/material3/z80;->g:J

    .line 17
    iget v10, v0, Landroidx/compose/material3/z80;->h:F

    .line 19
    iget v11, v0, Landroidx/compose/material3/z80;->i:F

    .line 21
    iget-object v12, v0, Landroidx/compose/material3/z80;->j:Lkotlin/jvm/functions/Function2;

    .line 23
    iget v13, v0, Landroidx/compose/material3/z80;->k:I

    .line 25
    iget v14, v0, Landroidx/compose/material3/z80;->l:I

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
    invoke-static/range {v1 .. v16}, Landroidx/compose/material3/i90;->i(Landroidx/compose/material3/l90;Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;FLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 42
    move-result-object v1

    .line 43
    return-object v1
.end method

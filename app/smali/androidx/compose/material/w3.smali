.class public final synthetic Landroidx/compose/material/w3;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/material/k4;

.field public final synthetic b:Lkotlin/jvm/functions/Function2;

.field public final synthetic c:Lkotlin/jvm/functions/Function2;

.field public final synthetic d:F

.field public final synthetic e:I

.field public final synthetic f:Lkotlin/jvm/functions/Function3;

.field public final synthetic g:Z

.field public final synthetic h:Landroidx/compose/ui/graphics/j5;

.field public final synthetic i:F

.field public final synthetic j:J

.field public final synthetic k:J

.field public final synthetic l:Lkotlin/jvm/functions/Function3;

.field public final synthetic m:Lkotlin/jvm/functions/Function3;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material/k4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;FILkotlin/jvm/functions/Function3;ZLandroidx/compose/ui/graphics/j5;FJJLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/w3;->a:Landroidx/compose/material/k4;

    .line 6
    iput-object p2, p0, Landroidx/compose/material/w3;->b:Lkotlin/jvm/functions/Function2;

    .line 8
    iput-object p3, p0, Landroidx/compose/material/w3;->c:Lkotlin/jvm/functions/Function2;

    .line 10
    iput p4, p0, Landroidx/compose/material/w3;->d:F

    .line 12
    iput p5, p0, Landroidx/compose/material/w3;->e:I

    .line 14
    iput-object p6, p0, Landroidx/compose/material/w3;->f:Lkotlin/jvm/functions/Function3;

    .line 16
    iput-boolean p7, p0, Landroidx/compose/material/w3;->g:Z

    .line 18
    iput-object p8, p0, Landroidx/compose/material/w3;->h:Landroidx/compose/ui/graphics/j5;

    .line 20
    iput p9, p0, Landroidx/compose/material/w3;->i:F

    .line 22
    iput-wide p10, p0, Landroidx/compose/material/w3;->j:J

    .line 24
    iput-wide p12, p0, Landroidx/compose/material/w3;->k:J

    .line 26
    iput-object p14, p0, Landroidx/compose/material/w3;->l:Lkotlin/jvm/functions/Function3;

    .line 28
    iput-object p15, p0, Landroidx/compose/material/w3;->m:Lkotlin/jvm/functions/Function3;

    .line 30
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/compose/material/w3;->a:Landroidx/compose/material/k4;

    .line 5
    iget-object v2, v0, Landroidx/compose/material/w3;->b:Lkotlin/jvm/functions/Function2;

    .line 7
    iget-object v3, v0, Landroidx/compose/material/w3;->c:Lkotlin/jvm/functions/Function2;

    .line 9
    iget v4, v0, Landroidx/compose/material/w3;->d:F

    .line 11
    iget v5, v0, Landroidx/compose/material/w3;->e:I

    .line 13
    iget-object v6, v0, Landroidx/compose/material/w3;->f:Lkotlin/jvm/functions/Function3;

    .line 15
    iget-boolean v7, v0, Landroidx/compose/material/w3;->g:Z

    .line 17
    iget-object v8, v0, Landroidx/compose/material/w3;->h:Landroidx/compose/ui/graphics/j5;

    .line 19
    iget v9, v0, Landroidx/compose/material/w3;->i:F

    .line 21
    iget-wide v10, v0, Landroidx/compose/material/w3;->j:J

    .line 23
    iget-wide v12, v0, Landroidx/compose/material/w3;->k:J

    .line 25
    iget-object v14, v0, Landroidx/compose/material/w3;->l:Lkotlin/jvm/functions/Function3;

    .line 27
    iget-object v15, v0, Landroidx/compose/material/w3;->m:Lkotlin/jvm/functions/Function3;

    .line 29
    move-object/from16 v16, p1

    .line 31
    check-cast v16, Landroidx/compose/runtime/h0;

    .line 33
    move-object/from16 v17, p2

    .line 35
    check-cast v17, Ljava/lang/Integer;

    .line 37
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Integer;->intValue()I

    .line 40
    move-result v17

    .line 41
    invoke-static/range {v1 .. v17}, Landroidx/compose/material/i4;->i(Landroidx/compose/material/k4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;FILkotlin/jvm/functions/Function3;ZLandroidx/compose/ui/graphics/j5;FJJLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 44
    move-result-object v1

    .line 45
    return-object v1
.end method

.class public final synthetic Landroidx/compose/material/hl;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Lkotlin/jvm/functions/Function0;

.field public final synthetic b:Landroidx/compose/ui/g0;

.field public final synthetic c:Z

.field public final synthetic d:Landroidx/compose/ui/graphics/j5;

.field public final synthetic e:J

.field public final synthetic f:J

.field public final synthetic g:Landroidx/compose/foundation/l1;

.field public final synthetic h:F

.field public final synthetic i:Landroidx/compose/foundation/interaction/j;

.field public final synthetic j:Lkotlin/jvm/functions/Function2;

.field public final synthetic k:I

.field public final synthetic l:I


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;JJLandroidx/compose/foundation/l1;FLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/hl;->a:Lkotlin/jvm/functions/Function0;

    .line 6
    iput-object p2, p0, Landroidx/compose/material/hl;->b:Landroidx/compose/ui/g0;

    .line 8
    iput-boolean p3, p0, Landroidx/compose/material/hl;->c:Z

    .line 10
    iput-object p4, p0, Landroidx/compose/material/hl;->d:Landroidx/compose/ui/graphics/j5;

    .line 12
    iput-wide p5, p0, Landroidx/compose/material/hl;->e:J

    .line 14
    iput-wide p7, p0, Landroidx/compose/material/hl;->f:J

    .line 16
    iput-object p9, p0, Landroidx/compose/material/hl;->g:Landroidx/compose/foundation/l1;

    .line 18
    iput p10, p0, Landroidx/compose/material/hl;->h:F

    .line 20
    iput-object p11, p0, Landroidx/compose/material/hl;->i:Landroidx/compose/foundation/interaction/j;

    .line 22
    iput-object p12, p0, Landroidx/compose/material/hl;->j:Lkotlin/jvm/functions/Function2;

    .line 24
    iput p13, p0, Landroidx/compose/material/hl;->k:I

    .line 26
    iput p14, p0, Landroidx/compose/material/hl;->l:I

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
    iget-object v1, v0, Landroidx/compose/material/hl;->a:Lkotlin/jvm/functions/Function0;

    .line 5
    iget-object v2, v0, Landroidx/compose/material/hl;->b:Landroidx/compose/ui/g0;

    .line 7
    iget-boolean v3, v0, Landroidx/compose/material/hl;->c:Z

    .line 9
    iget-object v4, v0, Landroidx/compose/material/hl;->d:Landroidx/compose/ui/graphics/j5;

    .line 11
    iget-wide v5, v0, Landroidx/compose/material/hl;->e:J

    .line 13
    iget-wide v7, v0, Landroidx/compose/material/hl;->f:J

    .line 15
    iget-object v9, v0, Landroidx/compose/material/hl;->g:Landroidx/compose/foundation/l1;

    .line 17
    iget v10, v0, Landroidx/compose/material/hl;->h:F

    .line 19
    iget-object v11, v0, Landroidx/compose/material/hl;->i:Landroidx/compose/foundation/interaction/j;

    .line 21
    iget-object v12, v0, Landroidx/compose/material/hl;->j:Lkotlin/jvm/functions/Function2;

    .line 23
    iget v13, v0, Landroidx/compose/material/hl;->k:I

    .line 25
    iget v14, v0, Landroidx/compose/material/hl;->l:I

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
    invoke-static/range {v1 .. v16}, Landroidx/compose/material/il;->h(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;JJLandroidx/compose/foundation/l1;FLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 42
    move-result-object v1

    .line 43
    return-object v1
.end method

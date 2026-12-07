.class public final synthetic Landroidx/compose/material/ve;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Lkotlin/jvm/functions/Function0;

.field public final synthetic c:Lkotlin/jvm/functions/Function2;

.field public final synthetic d:Landroidx/compose/ui/g0;

.field public final synthetic e:Z

.field public final synthetic f:Lkotlin/jvm/functions/Function2;

.field public final synthetic g:Z

.field public final synthetic h:Landroidx/compose/foundation/interaction/j;

.field public final synthetic i:J

.field public final synthetic j:J

.field public final synthetic k:I

.field public final synthetic l:I


# direct methods
.method public synthetic constructor <init>(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/interaction/j;JJII)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Landroidx/compose/material/ve;->a:Z

    .line 6
    iput-object p2, p0, Landroidx/compose/material/ve;->b:Lkotlin/jvm/functions/Function0;

    .line 8
    iput-object p3, p0, Landroidx/compose/material/ve;->c:Lkotlin/jvm/functions/Function2;

    .line 10
    iput-object p4, p0, Landroidx/compose/material/ve;->d:Landroidx/compose/ui/g0;

    .line 12
    iput-boolean p5, p0, Landroidx/compose/material/ve;->e:Z

    .line 14
    iput-object p6, p0, Landroidx/compose/material/ve;->f:Lkotlin/jvm/functions/Function2;

    .line 16
    iput-boolean p7, p0, Landroidx/compose/material/ve;->g:Z

    .line 18
    iput-object p8, p0, Landroidx/compose/material/ve;->h:Landroidx/compose/foundation/interaction/j;

    .line 20
    iput-wide p9, p0, Landroidx/compose/material/ve;->i:J

    .line 22
    iput-wide p11, p0, Landroidx/compose/material/ve;->j:J

    .line 24
    iput p13, p0, Landroidx/compose/material/ve;->k:I

    .line 26
    iput p14, p0, Landroidx/compose/material/ve;->l:I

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
    iget-boolean v1, v0, Landroidx/compose/material/ve;->a:Z

    .line 5
    iget-object v2, v0, Landroidx/compose/material/ve;->b:Lkotlin/jvm/functions/Function0;

    .line 7
    iget-object v3, v0, Landroidx/compose/material/ve;->c:Lkotlin/jvm/functions/Function2;

    .line 9
    iget-object v4, v0, Landroidx/compose/material/ve;->d:Landroidx/compose/ui/g0;

    .line 11
    iget-boolean v5, v0, Landroidx/compose/material/ve;->e:Z

    .line 13
    iget-object v6, v0, Landroidx/compose/material/ve;->f:Lkotlin/jvm/functions/Function2;

    .line 15
    iget-boolean v7, v0, Landroidx/compose/material/ve;->g:Z

    .line 17
    iget-object v8, v0, Landroidx/compose/material/ve;->h:Landroidx/compose/foundation/interaction/j;

    .line 19
    iget-wide v9, v0, Landroidx/compose/material/ve;->i:J

    .line 21
    iget-wide v11, v0, Landroidx/compose/material/ve;->j:J

    .line 23
    iget v13, v0, Landroidx/compose/material/ve;->k:I

    .line 25
    iget v14, v0, Landroidx/compose/material/ve;->l:I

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
    invoke-static/range {v1 .. v16}, Landroidx/compose/material/af;->d(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/interaction/j;JJIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 42
    move-result-object v1

    .line 43
    return-object v1
.end method

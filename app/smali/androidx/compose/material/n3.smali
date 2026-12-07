.class public final synthetic Landroidx/compose/material/n3;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/layout/f9;

.field public final synthetic b:Z

.field public final synthetic c:Lkotlin/jvm/functions/Function0;

.field public final synthetic d:Lkotlin/jvm/functions/Function2;

.field public final synthetic e:Landroidx/compose/ui/g0;

.field public final synthetic f:Z

.field public final synthetic g:Lkotlin/jvm/functions/Function2;

.field public final synthetic h:Z

.field public final synthetic i:Landroidx/compose/foundation/interaction/j;

.field public final synthetic j:J

.field public final synthetic k:J

.field public final synthetic l:I

.field public final synthetic m:I

.field public final synthetic n:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/layout/f9;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/interaction/j;JJIII)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/n3;->a:Landroidx/compose/foundation/layout/f9;

    .line 6
    iput-boolean p2, p0, Landroidx/compose/material/n3;->b:Z

    .line 8
    iput-object p3, p0, Landroidx/compose/material/n3;->c:Lkotlin/jvm/functions/Function0;

    .line 10
    iput-object p4, p0, Landroidx/compose/material/n3;->d:Lkotlin/jvm/functions/Function2;

    .line 12
    iput-object p5, p0, Landroidx/compose/material/n3;->e:Landroidx/compose/ui/g0;

    .line 14
    iput-boolean p6, p0, Landroidx/compose/material/n3;->f:Z

    .line 16
    iput-object p7, p0, Landroidx/compose/material/n3;->g:Lkotlin/jvm/functions/Function2;

    .line 18
    iput-boolean p8, p0, Landroidx/compose/material/n3;->h:Z

    .line 20
    iput-object p9, p0, Landroidx/compose/material/n3;->i:Landroidx/compose/foundation/interaction/j;

    .line 22
    iput-wide p10, p0, Landroidx/compose/material/n3;->j:J

    .line 24
    iput-wide p12, p0, Landroidx/compose/material/n3;->k:J

    .line 26
    iput p14, p0, Landroidx/compose/material/n3;->l:I

    .line 28
    iput p15, p0, Landroidx/compose/material/n3;->m:I

    .line 30
    move/from16 p1, p16

    .line 32
    iput p1, p0, Landroidx/compose/material/n3;->n:I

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
    iget-object v1, v0, Landroidx/compose/material/n3;->a:Landroidx/compose/foundation/layout/f9;

    .line 5
    iget-boolean v2, v0, Landroidx/compose/material/n3;->b:Z

    .line 7
    iget-object v3, v0, Landroidx/compose/material/n3;->c:Lkotlin/jvm/functions/Function0;

    .line 9
    iget-object v4, v0, Landroidx/compose/material/n3;->d:Lkotlin/jvm/functions/Function2;

    .line 11
    iget-object v5, v0, Landroidx/compose/material/n3;->e:Landroidx/compose/ui/g0;

    .line 13
    iget-boolean v6, v0, Landroidx/compose/material/n3;->f:Z

    .line 15
    iget-object v7, v0, Landroidx/compose/material/n3;->g:Lkotlin/jvm/functions/Function2;

    .line 17
    iget-boolean v8, v0, Landroidx/compose/material/n3;->h:Z

    .line 19
    iget-object v9, v0, Landroidx/compose/material/n3;->i:Landroidx/compose/foundation/interaction/j;

    .line 21
    iget-wide v10, v0, Landroidx/compose/material/n3;->j:J

    .line 23
    iget-wide v12, v0, Landroidx/compose/material/n3;->k:J

    .line 25
    iget v14, v0, Landroidx/compose/material/n3;->l:I

    .line 27
    iget v15, v0, Landroidx/compose/material/n3;->m:I

    .line 29
    move-object/from16 v16, v1

    .line 31
    iget v1, v0, Landroidx/compose/material/n3;->n:I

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
    move-object/from16 v19, v16

    .line 47
    move/from16 v16, v1

    .line 49
    move-object/from16 v1, v19

    .line 51
    invoke-static/range {v1 .. v18}, Landroidx/compose/material/q3;->d(Landroidx/compose/foundation/layout/f9;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/interaction/j;JJIIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 54
    move-result-object v1

    .line 55
    return-object v1
.end method

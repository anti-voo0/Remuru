.class public final synthetic Landroidx/compose/material3/pg;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Lkotlin/jvm/functions/Function2;

.field public final synthetic b:Lkotlin/jvm/functions/Function2;

.field public final synthetic c:Lkotlin/jvm/functions/Function0;

.field public final synthetic d:Landroidx/compose/ui/g0;

.field public final synthetic e:Z

.field public final synthetic f:Landroidx/compose/ui/graphics/j5;

.field public final synthetic g:J

.field public final synthetic h:J

.field public final synthetic i:Landroidx/compose/material3/ng;

.field public final synthetic j:Landroidx/compose/foundation/interaction/j;

.field public final synthetic k:I

.field public final synthetic l:I


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;JJLandroidx/compose/material3/ng;Landroidx/compose/foundation/interaction/j;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/pg;->a:Lkotlin/jvm/functions/Function2;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/pg;->b:Lkotlin/jvm/functions/Function2;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/pg;->c:Lkotlin/jvm/functions/Function0;

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/pg;->d:Landroidx/compose/ui/g0;

    .line 12
    iput-boolean p5, p0, Landroidx/compose/material3/pg;->e:Z

    .line 14
    iput-object p6, p0, Landroidx/compose/material3/pg;->f:Landroidx/compose/ui/graphics/j5;

    .line 16
    iput-wide p7, p0, Landroidx/compose/material3/pg;->g:J

    .line 18
    iput-wide p9, p0, Landroidx/compose/material3/pg;->h:J

    .line 20
    iput-object p11, p0, Landroidx/compose/material3/pg;->i:Landroidx/compose/material3/ng;

    .line 22
    iput-object p12, p0, Landroidx/compose/material3/pg;->j:Landroidx/compose/foundation/interaction/j;

    .line 24
    iput p13, p0, Landroidx/compose/material3/pg;->k:I

    .line 26
    iput p14, p0, Landroidx/compose/material3/pg;->l:I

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
    iget-object v1, v0, Landroidx/compose/material3/pg;->a:Lkotlin/jvm/functions/Function2;

    .line 5
    iget-object v2, v0, Landroidx/compose/material3/pg;->b:Lkotlin/jvm/functions/Function2;

    .line 7
    iget-object v3, v0, Landroidx/compose/material3/pg;->c:Lkotlin/jvm/functions/Function0;

    .line 9
    iget-object v4, v0, Landroidx/compose/material3/pg;->d:Landroidx/compose/ui/g0;

    .line 11
    iget-boolean v5, v0, Landroidx/compose/material3/pg;->e:Z

    .line 13
    iget-object v6, v0, Landroidx/compose/material3/pg;->f:Landroidx/compose/ui/graphics/j5;

    .line 15
    iget-wide v7, v0, Landroidx/compose/material3/pg;->g:J

    .line 17
    iget-wide v9, v0, Landroidx/compose/material3/pg;->h:J

    .line 19
    iget-object v11, v0, Landroidx/compose/material3/pg;->i:Landroidx/compose/material3/ng;

    .line 21
    iget-object v12, v0, Landroidx/compose/material3/pg;->j:Landroidx/compose/foundation/interaction/j;

    .line 23
    iget v13, v0, Landroidx/compose/material3/pg;->k:I

    .line 25
    iget v14, v0, Landroidx/compose/material3/pg;->l:I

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
    invoke-static/range {v1 .. v16}, Landroidx/compose/material3/xg;->b(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;JJLandroidx/compose/material3/ng;Landroidx/compose/foundation/interaction/j;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 42
    move-result-object v1

    .line 43
    return-object v1
.end method

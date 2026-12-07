.class public final synthetic Landroidx/compose/material3/p30;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Landroidx/compose/ui/g0;

.field public final synthetic c:Landroidx/compose/foundation/m6;

.field public final synthetic d:J

.field public final synthetic e:J

.field public final synthetic f:F

.field public final synthetic g:Lkotlin/jvm/functions/Function3;

.field public final synthetic h:Lkotlin/jvm/functions/Function2;

.field public final synthetic i:F

.field public final synthetic j:Lkotlin/jvm/functions/Function2;

.field public final synthetic k:I

.field public final synthetic l:I


# direct methods
.method public synthetic constructor <init>(ILandroidx/compose/ui/g0;Landroidx/compose/foundation/m6;JJFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;FLkotlin/jvm/functions/Function2;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/material3/p30;->a:I

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/p30;->b:Landroidx/compose/ui/g0;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/p30;->c:Landroidx/compose/foundation/m6;

    .line 10
    iput-wide p4, p0, Landroidx/compose/material3/p30;->d:J

    .line 12
    iput-wide p6, p0, Landroidx/compose/material3/p30;->e:J

    .line 14
    iput p8, p0, Landroidx/compose/material3/p30;->f:F

    .line 16
    iput-object p9, p0, Landroidx/compose/material3/p30;->g:Lkotlin/jvm/functions/Function3;

    .line 18
    iput-object p10, p0, Landroidx/compose/material3/p30;->h:Lkotlin/jvm/functions/Function2;

    .line 20
    iput p11, p0, Landroidx/compose/material3/p30;->i:F

    .line 22
    iput-object p12, p0, Landroidx/compose/material3/p30;->j:Lkotlin/jvm/functions/Function2;

    .line 24
    iput p13, p0, Landroidx/compose/material3/p30;->k:I

    .line 26
    iput p14, p0, Landroidx/compose/material3/p30;->l:I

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
    iget v1, v0, Landroidx/compose/material3/p30;->a:I

    .line 5
    iget-object v2, v0, Landroidx/compose/material3/p30;->b:Landroidx/compose/ui/g0;

    .line 7
    iget-object v3, v0, Landroidx/compose/material3/p30;->c:Landroidx/compose/foundation/m6;

    .line 9
    iget-wide v4, v0, Landroidx/compose/material3/p30;->d:J

    .line 11
    iget-wide v6, v0, Landroidx/compose/material3/p30;->e:J

    .line 13
    iget v8, v0, Landroidx/compose/material3/p30;->f:F

    .line 15
    iget-object v9, v0, Landroidx/compose/material3/p30;->g:Lkotlin/jvm/functions/Function3;

    .line 17
    iget-object v10, v0, Landroidx/compose/material3/p30;->h:Lkotlin/jvm/functions/Function2;

    .line 19
    iget v11, v0, Landroidx/compose/material3/p30;->i:F

    .line 21
    iget-object v12, v0, Landroidx/compose/material3/p30;->j:Lkotlin/jvm/functions/Function2;

    .line 23
    iget v13, v0, Landroidx/compose/material3/p30;->k:I

    .line 25
    iget v14, v0, Landroidx/compose/material3/p30;->l:I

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
    invoke-static/range {v1 .. v16}, Landroidx/compose/material3/y30;->e(ILandroidx/compose/ui/g0;Landroidx/compose/foundation/m6;JJFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;FLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 42
    move-result-object v1

    .line 43
    return-object v1
.end method

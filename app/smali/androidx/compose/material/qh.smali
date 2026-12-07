.class public final synthetic Landroidx/compose/material/qh;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic a:Landroidx/compose/material/ne;

.field public final synthetic b:Landroidx/compose/foundation/layout/qa;

.field public final synthetic c:J

.field public final synthetic d:J

.field public final synthetic e:Z

.field public final synthetic f:I

.field public final synthetic g:Lkotlin/jvm/functions/Function2;

.field public final synthetic h:Lkotlin/jvm/functions/Function3;

.field public final synthetic i:Lkotlin/jvm/functions/Function2;

.field public final synthetic j:Lkotlin/jvm/functions/Function2;

.field public final synthetic k:Lkotlin/jvm/functions/Function3;

.field public final synthetic l:Landroidx/compose/material/bi;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material/ne;Landroidx/compose/foundation/layout/qa;JJZILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/material/bi;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/qh;->a:Landroidx/compose/material/ne;

    .line 6
    iput-object p2, p0, Landroidx/compose/material/qh;->b:Landroidx/compose/foundation/layout/qa;

    .line 8
    iput-wide p3, p0, Landroidx/compose/material/qh;->c:J

    .line 10
    iput-wide p5, p0, Landroidx/compose/material/qh;->d:J

    .line 12
    iput-boolean p7, p0, Landroidx/compose/material/qh;->e:Z

    .line 14
    iput p8, p0, Landroidx/compose/material/qh;->f:I

    .line 16
    iput-object p9, p0, Landroidx/compose/material/qh;->g:Lkotlin/jvm/functions/Function2;

    .line 18
    iput-object p10, p0, Landroidx/compose/material/qh;->h:Lkotlin/jvm/functions/Function3;

    .line 20
    iput-object p11, p0, Landroidx/compose/material/qh;->i:Lkotlin/jvm/functions/Function2;

    .line 22
    iput-object p12, p0, Landroidx/compose/material/qh;->j:Lkotlin/jvm/functions/Function2;

    .line 24
    iput-object p13, p0, Landroidx/compose/material/qh;->k:Lkotlin/jvm/functions/Function3;

    .line 26
    iput-object p14, p0, Landroidx/compose/material/qh;->l:Landroidx/compose/material/bi;

    .line 28
    return-void
.end method


# virtual methods
.method public final r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/compose/material/qh;->a:Landroidx/compose/material/ne;

    .line 5
    iget-object v2, v0, Landroidx/compose/material/qh;->b:Landroidx/compose/foundation/layout/qa;

    .line 7
    iget-wide v3, v0, Landroidx/compose/material/qh;->c:J

    .line 9
    iget-wide v5, v0, Landroidx/compose/material/qh;->d:J

    .line 11
    iget-boolean v7, v0, Landroidx/compose/material/qh;->e:Z

    .line 13
    iget v8, v0, Landroidx/compose/material/qh;->f:I

    .line 15
    iget-object v9, v0, Landroidx/compose/material/qh;->g:Lkotlin/jvm/functions/Function2;

    .line 17
    iget-object v10, v0, Landroidx/compose/material/qh;->h:Lkotlin/jvm/functions/Function3;

    .line 19
    iget-object v11, v0, Landroidx/compose/material/qh;->i:Lkotlin/jvm/functions/Function2;

    .line 21
    iget-object v12, v0, Landroidx/compose/material/qh;->j:Lkotlin/jvm/functions/Function2;

    .line 23
    iget-object v13, v0, Landroidx/compose/material/qh;->k:Lkotlin/jvm/functions/Function3;

    .line 25
    iget-object v14, v0, Landroidx/compose/material/qh;->l:Landroidx/compose/material/bi;

    .line 27
    move-object/from16 v15, p1

    .line 29
    check-cast v15, Landroidx/compose/ui/g0;

    .line 31
    move-object/from16 v16, p2

    .line 33
    check-cast v16, Landroidx/compose/runtime/h0;

    .line 35
    move-object/from16 v17, p3

    .line 37
    check-cast v17, Ljava/lang/Integer;

    .line 39
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Integer;->intValue()I

    .line 42
    move-result v17

    .line 43
    invoke-static/range {v1 .. v17}, Landroidx/compose/material/zh;->b(Landroidx/compose/material/ne;Landroidx/compose/foundation/layout/qa;JJZILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/material/bi;Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 46
    move-result-object v1

    .line 47
    return-object v1
.end method

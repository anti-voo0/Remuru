.class public final synthetic Landroidx/compose/material/hf;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/text/input/y0;

.field public final synthetic b:Z

.field public final synthetic c:Z

.field public final synthetic d:Landroidx/compose/ui/text/input/j1;

.field public final synthetic e:Landroidx/compose/foundation/interaction/j;

.field public final synthetic f:Z

.field public final synthetic g:Lkotlin/jvm/functions/Function2;

.field public final synthetic h:Lkotlin/jvm/functions/Function2;

.field public final synthetic i:Lkotlin/jvm/functions/Function2;

.field public final synthetic j:Lkotlin/jvm/functions/Function2;

.field public final synthetic k:Landroidx/compose/ui/graphics/j5;

.field public final synthetic l:Landroidx/compose/material/zn;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/text/input/y0;ZZLandroidx/compose/ui/text/input/j1;Landroidx/compose/foundation/interaction/j;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material/zn;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/hf;->a:Landroidx/compose/ui/text/input/y0;

    .line 6
    iput-boolean p2, p0, Landroidx/compose/material/hf;->b:Z

    .line 8
    iput-boolean p3, p0, Landroidx/compose/material/hf;->c:Z

    .line 10
    iput-object p4, p0, Landroidx/compose/material/hf;->d:Landroidx/compose/ui/text/input/j1;

    .line 12
    iput-object p5, p0, Landroidx/compose/material/hf;->e:Landroidx/compose/foundation/interaction/j;

    .line 14
    iput-boolean p6, p0, Landroidx/compose/material/hf;->f:Z

    .line 16
    iput-object p7, p0, Landroidx/compose/material/hf;->g:Lkotlin/jvm/functions/Function2;

    .line 18
    iput-object p8, p0, Landroidx/compose/material/hf;->h:Lkotlin/jvm/functions/Function2;

    .line 20
    iput-object p9, p0, Landroidx/compose/material/hf;->i:Lkotlin/jvm/functions/Function2;

    .line 22
    iput-object p10, p0, Landroidx/compose/material/hf;->j:Lkotlin/jvm/functions/Function2;

    .line 24
    iput-object p11, p0, Landroidx/compose/material/hf;->k:Landroidx/compose/ui/graphics/j5;

    .line 26
    iput-object p12, p0, Landroidx/compose/material/hf;->l:Landroidx/compose/material/zn;

    .line 28
    return-void
.end method


# virtual methods
.method public final r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/compose/material/hf;->a:Landroidx/compose/ui/text/input/y0;

    .line 5
    iget-boolean v2, v0, Landroidx/compose/material/hf;->b:Z

    .line 7
    iget-boolean v3, v0, Landroidx/compose/material/hf;->c:Z

    .line 9
    iget-object v4, v0, Landroidx/compose/material/hf;->d:Landroidx/compose/ui/text/input/j1;

    .line 11
    iget-object v5, v0, Landroidx/compose/material/hf;->e:Landroidx/compose/foundation/interaction/j;

    .line 13
    iget-boolean v6, v0, Landroidx/compose/material/hf;->f:Z

    .line 15
    iget-object v7, v0, Landroidx/compose/material/hf;->g:Lkotlin/jvm/functions/Function2;

    .line 17
    iget-object v8, v0, Landroidx/compose/material/hf;->h:Lkotlin/jvm/functions/Function2;

    .line 19
    iget-object v9, v0, Landroidx/compose/material/hf;->i:Lkotlin/jvm/functions/Function2;

    .line 21
    iget-object v10, v0, Landroidx/compose/material/hf;->j:Lkotlin/jvm/functions/Function2;

    .line 23
    iget-object v11, v0, Landroidx/compose/material/hf;->k:Landroidx/compose/ui/graphics/j5;

    .line 25
    iget-object v12, v0, Landroidx/compose/material/hf;->l:Landroidx/compose/material/zn;

    .line 27
    move-object/from16 v13, p1

    .line 29
    check-cast v13, Lkotlin/jvm/functions/Function2;

    .line 31
    move-object/from16 v14, p2

    .line 33
    check-cast v14, Landroidx/compose/runtime/h0;

    .line 35
    move-object/from16 v15, p3

    .line 37
    check-cast v15, Ljava/lang/Integer;

    .line 39
    invoke-virtual {v15}, Ljava/lang/Integer;->intValue()I

    .line 42
    move-result v15

    .line 43
    invoke-static/range {v1 .. v15}, Landroidx/compose/material/uf;->j(Landroidx/compose/ui/text/input/y0;ZZLandroidx/compose/ui/text/input/j1;Landroidx/compose/foundation/interaction/j;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material/zn;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 46
    move-result-object v1

    .line 47
    return-object v1
.end method

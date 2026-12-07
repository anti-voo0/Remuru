.class public final synthetic Landroidx/compose/foundation/text/m1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/g0;

.field public final synthetic b:Landroidx/compose/ui/text/f;

.field public final synthetic c:Lkotlin/jvm/functions/Function1;

.field public final synthetic d:Z

.field public final synthetic e:Ljava/util/Map;

.field public final synthetic f:Landroidx/compose/ui/text/v4;

.field public final synthetic g:I

.field public final synthetic h:Z

.field public final synthetic i:I

.field public final synthetic j:I

.field public final synthetic k:Landroidx/compose/ui/text/font/y$b;

.field public final synthetic l:Landroidx/compose/foundation/text/modifiers/p;

.field public final synthetic m:Landroidx/compose/ui/graphics/o2;

.field public final synthetic n:Lkotlin/jvm/functions/Function1;

.field public final synthetic o:Landroidx/compose/foundation/text/m6;

.field public final synthetic p:I

.field public final synthetic q:I

.field public final synthetic r:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/g0;Landroidx/compose/ui/text/f;Lkotlin/jvm/functions/Function1;ZLjava/util/Map;Landroidx/compose/ui/text/v4;IZIILandroidx/compose/ui/text/font/y$b;Landroidx/compose/foundation/text/modifiers/p;Landroidx/compose/ui/graphics/o2;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/m6;III)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/m1;->a:Landroidx/compose/ui/g0;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/m1;->b:Landroidx/compose/ui/text/f;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/text/m1;->c:Lkotlin/jvm/functions/Function1;

    .line 10
    iput-boolean p4, p0, Landroidx/compose/foundation/text/m1;->d:Z

    .line 12
    iput-object p5, p0, Landroidx/compose/foundation/text/m1;->e:Ljava/util/Map;

    .line 14
    iput-object p6, p0, Landroidx/compose/foundation/text/m1;->f:Landroidx/compose/ui/text/v4;

    .line 16
    iput p7, p0, Landroidx/compose/foundation/text/m1;->g:I

    .line 18
    iput-boolean p8, p0, Landroidx/compose/foundation/text/m1;->h:Z

    .line 20
    iput p9, p0, Landroidx/compose/foundation/text/m1;->i:I

    .line 22
    iput p10, p0, Landroidx/compose/foundation/text/m1;->j:I

    .line 24
    iput-object p11, p0, Landroidx/compose/foundation/text/m1;->k:Landroidx/compose/ui/text/font/y$b;

    .line 26
    iput-object p12, p0, Landroidx/compose/foundation/text/m1;->l:Landroidx/compose/foundation/text/modifiers/p;

    .line 28
    iput-object p13, p0, Landroidx/compose/foundation/text/m1;->m:Landroidx/compose/ui/graphics/o2;

    .line 30
    iput-object p14, p0, Landroidx/compose/foundation/text/m1;->n:Lkotlin/jvm/functions/Function1;

    .line 32
    iput-object p15, p0, Landroidx/compose/foundation/text/m1;->o:Landroidx/compose/foundation/text/m6;

    .line 34
    move/from16 p1, p16

    .line 36
    iput p1, p0, Landroidx/compose/foundation/text/m1;->p:I

    .line 38
    move/from16 p1, p17

    .line 40
    iput p1, p0, Landroidx/compose/foundation/text/m1;->q:I

    .line 42
    move/from16 p1, p18

    .line 44
    iput p1, p0, Landroidx/compose/foundation/text/m1;->r:I

    .line 46
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 22

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/compose/foundation/text/m1;->a:Landroidx/compose/ui/g0;

    .line 5
    iget-object v2, v0, Landroidx/compose/foundation/text/m1;->b:Landroidx/compose/ui/text/f;

    .line 7
    iget-object v3, v0, Landroidx/compose/foundation/text/m1;->c:Lkotlin/jvm/functions/Function1;

    .line 9
    iget-boolean v4, v0, Landroidx/compose/foundation/text/m1;->d:Z

    .line 11
    iget-object v5, v0, Landroidx/compose/foundation/text/m1;->e:Ljava/util/Map;

    .line 13
    iget-object v6, v0, Landroidx/compose/foundation/text/m1;->f:Landroidx/compose/ui/text/v4;

    .line 15
    iget v7, v0, Landroidx/compose/foundation/text/m1;->g:I

    .line 17
    iget-boolean v8, v0, Landroidx/compose/foundation/text/m1;->h:Z

    .line 19
    iget v9, v0, Landroidx/compose/foundation/text/m1;->i:I

    .line 21
    iget v10, v0, Landroidx/compose/foundation/text/m1;->j:I

    .line 23
    iget-object v11, v0, Landroidx/compose/foundation/text/m1;->k:Landroidx/compose/ui/text/font/y$b;

    .line 25
    iget-object v12, v0, Landroidx/compose/foundation/text/m1;->l:Landroidx/compose/foundation/text/modifiers/p;

    .line 27
    iget-object v13, v0, Landroidx/compose/foundation/text/m1;->m:Landroidx/compose/ui/graphics/o2;

    .line 29
    iget-object v14, v0, Landroidx/compose/foundation/text/m1;->n:Lkotlin/jvm/functions/Function1;

    .line 31
    iget-object v15, v0, Landroidx/compose/foundation/text/m1;->o:Landroidx/compose/foundation/text/m6;

    .line 33
    move-object/from16 v16, v1

    .line 35
    iget v1, v0, Landroidx/compose/foundation/text/m1;->p:I

    .line 37
    move/from16 v17, v1

    .line 39
    iget v1, v0, Landroidx/compose/foundation/text/m1;->q:I

    .line 41
    move/from16 v18, v1

    .line 43
    iget v1, v0, Landroidx/compose/foundation/text/m1;->r:I

    .line 45
    move-object/from16 v19, p1

    .line 47
    check-cast v19, Landroidx/compose/runtime/h0;

    .line 49
    move-object/from16 v20, p2

    .line 51
    check-cast v20, Ljava/lang/Integer;

    .line 53
    invoke-virtual/range {v20 .. v20}, Ljava/lang/Integer;->intValue()I

    .line 56
    move-result v20

    .line 57
    move/from16 v21, v18

    .line 59
    move/from16 v18, v1

    .line 61
    move-object/from16 v1, v16

    .line 63
    move/from16 v16, v17

    .line 65
    move/from16 v17, v21

    .line 67
    invoke-static/range {v1 .. v20}, Landroidx/compose/foundation/text/y1;->m(Landroidx/compose/ui/g0;Landroidx/compose/ui/text/f;Lkotlin/jvm/functions/Function1;ZLjava/util/Map;Landroidx/compose/ui/text/v4;IZIILandroidx/compose/ui/text/font/y$b;Landroidx/compose/foundation/text/modifiers/p;Landroidx/compose/ui/graphics/o2;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/m6;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 70
    move-result-object v1

    .line 71
    return-object v1
.end method

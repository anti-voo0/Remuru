.class public final synthetic Landroidx/compose/foundation/text/e1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/text/f;

.field public final synthetic b:Landroidx/compose/ui/g0;

.field public final synthetic c:Landroidx/compose/ui/text/v4;

.field public final synthetic d:Lkotlin/jvm/functions/Function1;

.field public final synthetic e:I

.field public final synthetic f:Z

.field public final synthetic g:I

.field public final synthetic h:I

.field public final synthetic i:Ljava/util/Map;

.field public final synthetic j:Landroidx/compose/ui/graphics/o2;

.field public final synthetic k:Landroidx/compose/foundation/text/m6;

.field public final synthetic l:I

.field public final synthetic m:I

.field public final synthetic n:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILjava/util/Map;Landroidx/compose/ui/graphics/o2;Landroidx/compose/foundation/text/m6;III)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/e1;->a:Landroidx/compose/ui/text/f;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/e1;->b:Landroidx/compose/ui/g0;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/text/e1;->c:Landroidx/compose/ui/text/v4;

    .line 10
    iput-object p4, p0, Landroidx/compose/foundation/text/e1;->d:Lkotlin/jvm/functions/Function1;

    .line 12
    iput p5, p0, Landroidx/compose/foundation/text/e1;->e:I

    .line 14
    iput-boolean p6, p0, Landroidx/compose/foundation/text/e1;->f:Z

    .line 16
    iput p7, p0, Landroidx/compose/foundation/text/e1;->g:I

    .line 18
    iput p8, p0, Landroidx/compose/foundation/text/e1;->h:I

    .line 20
    iput-object p9, p0, Landroidx/compose/foundation/text/e1;->i:Ljava/util/Map;

    .line 22
    iput-object p10, p0, Landroidx/compose/foundation/text/e1;->j:Landroidx/compose/ui/graphics/o2;

    .line 24
    iput-object p11, p0, Landroidx/compose/foundation/text/e1;->k:Landroidx/compose/foundation/text/m6;

    .line 26
    iput p12, p0, Landroidx/compose/foundation/text/e1;->l:I

    .line 28
    iput p13, p0, Landroidx/compose/foundation/text/e1;->m:I

    .line 30
    iput p14, p0, Landroidx/compose/foundation/text/e1;->n:I

    .line 32
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/compose/foundation/text/e1;->a:Landroidx/compose/ui/text/f;

    .line 5
    iget-object v2, v0, Landroidx/compose/foundation/text/e1;->b:Landroidx/compose/ui/g0;

    .line 7
    iget-object v3, v0, Landroidx/compose/foundation/text/e1;->c:Landroidx/compose/ui/text/v4;

    .line 9
    iget-object v4, v0, Landroidx/compose/foundation/text/e1;->d:Lkotlin/jvm/functions/Function1;

    .line 11
    iget v5, v0, Landroidx/compose/foundation/text/e1;->e:I

    .line 13
    iget-boolean v6, v0, Landroidx/compose/foundation/text/e1;->f:Z

    .line 15
    iget v7, v0, Landroidx/compose/foundation/text/e1;->g:I

    .line 17
    iget v8, v0, Landroidx/compose/foundation/text/e1;->h:I

    .line 19
    iget-object v9, v0, Landroidx/compose/foundation/text/e1;->i:Ljava/util/Map;

    .line 21
    iget-object v10, v0, Landroidx/compose/foundation/text/e1;->j:Landroidx/compose/ui/graphics/o2;

    .line 23
    iget-object v11, v0, Landroidx/compose/foundation/text/e1;->k:Landroidx/compose/foundation/text/m6;

    .line 25
    iget v12, v0, Landroidx/compose/foundation/text/e1;->l:I

    .line 27
    iget v13, v0, Landroidx/compose/foundation/text/e1;->m:I

    .line 29
    iget v14, v0, Landroidx/compose/foundation/text/e1;->n:I

    .line 31
    move-object/from16 v15, p1

    .line 33
    check-cast v15, Landroidx/compose/runtime/h0;

    .line 35
    move-object/from16 v16, p2

    .line 37
    check-cast v16, Ljava/lang/Integer;

    .line 39
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Integer;->intValue()I

    .line 42
    move-result v16

    .line 43
    invoke-static/range {v1 .. v16}, Landroidx/compose/foundation/text/y1;->i(Landroidx/compose/ui/text/f;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILjava/util/Map;Landroidx/compose/ui/graphics/o2;Landroidx/compose/foundation/text/m6;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 46
    move-result-object v1

    .line 47
    return-object v1
.end method

.class public final synthetic Landroidx/compose/material3/lv;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Lkotlin/jvm/functions/Function2;

.field public final synthetic b:Z

.field public final synthetic c:Lkotlin/jvm/functions/Function1;

.field public final synthetic d:Landroidx/compose/ui/g0;

.field public final synthetic e:Landroidx/compose/ui/graphics/j5;

.field public final synthetic f:Landroidx/compose/material3/tt;

.field public final synthetic g:F

.field public final synthetic h:F

.field public final synthetic i:Landroidx/compose/foundation/layout/qa;

.field public final synthetic j:Lkotlin/jvm/functions/Function3;

.field public final synthetic k:I

.field public final synthetic l:I


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/tt;FFLandroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function3;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/lv;->a:Lkotlin/jvm/functions/Function2;

    .line 6
    iput-boolean p2, p0, Landroidx/compose/material3/lv;->b:Z

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/lv;->c:Lkotlin/jvm/functions/Function1;

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/lv;->d:Landroidx/compose/ui/g0;

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/lv;->e:Landroidx/compose/ui/graphics/j5;

    .line 14
    iput-object p6, p0, Landroidx/compose/material3/lv;->f:Landroidx/compose/material3/tt;

    .line 16
    iput p7, p0, Landroidx/compose/material3/lv;->g:F

    .line 18
    iput p8, p0, Landroidx/compose/material3/lv;->h:F

    .line 20
    iput-object p9, p0, Landroidx/compose/material3/lv;->i:Landroidx/compose/foundation/layout/qa;

    .line 22
    iput-object p10, p0, Landroidx/compose/material3/lv;->j:Lkotlin/jvm/functions/Function3;

    .line 24
    iput p11, p0, Landroidx/compose/material3/lv;->k:I

    .line 26
    iput p12, p0, Landroidx/compose/material3/lv;->l:I

    .line 28
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/lv;->a:Lkotlin/jvm/functions/Function2;

    .line 3
    iget-boolean v1, p0, Landroidx/compose/material3/lv;->b:Z

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/lv;->c:Lkotlin/jvm/functions/Function1;

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/lv;->d:Landroidx/compose/ui/g0;

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/lv;->e:Landroidx/compose/ui/graphics/j5;

    .line 11
    iget-object v5, p0, Landroidx/compose/material3/lv;->f:Landroidx/compose/material3/tt;

    .line 13
    iget v6, p0, Landroidx/compose/material3/lv;->g:F

    .line 15
    iget v7, p0, Landroidx/compose/material3/lv;->h:F

    .line 17
    iget-object v8, p0, Landroidx/compose/material3/lv;->i:Landroidx/compose/foundation/layout/qa;

    .line 19
    iget-object v9, p0, Landroidx/compose/material3/lv;->j:Lkotlin/jvm/functions/Function3;

    .line 21
    iget v10, p0, Landroidx/compose/material3/lv;->k:I

    .line 23
    iget v11, p0, Landroidx/compose/material3/lv;->l:I

    .line 25
    move-object v12, p1

    .line 26
    check-cast v12, Landroidx/compose/runtime/h0;

    .line 28
    move-object/from16 p1, p2

    .line 30
    check-cast p1, Ljava/lang/Integer;

    .line 32
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 35
    move-result v13

    .line 36
    invoke-static/range {v0 .. v13}, Landroidx/compose/material3/nv;->z(Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/tt;FFLandroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 39
    move-result-object p1

    .line 40
    return-object p1
.end method

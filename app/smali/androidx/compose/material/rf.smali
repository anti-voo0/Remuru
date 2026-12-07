.class public final synthetic Landroidx/compose/material/rf;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/g0;

.field public final synthetic b:Lkotlin/jvm/functions/Function2;

.field public final synthetic c:Lkotlin/jvm/functions/Function3;

.field public final synthetic d:Lkotlin/jvm/functions/Function2;

.field public final synthetic e:Lkotlin/jvm/functions/Function2;

.field public final synthetic f:Lkotlin/jvm/functions/Function2;

.field public final synthetic g:Z

.field public final synthetic h:F

.field public final synthetic i:Lkotlin/jvm/functions/Function1;

.field public final synthetic j:Lkotlin/jvm/functions/Function2;

.field public final synthetic k:Landroidx/compose/foundation/layout/g8;

.field public final synthetic l:I

.field public final synthetic m:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZFLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/g8;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/rf;->a:Landroidx/compose/ui/g0;

    .line 6
    iput-object p2, p0, Landroidx/compose/material/rf;->b:Lkotlin/jvm/functions/Function2;

    .line 8
    iput-object p3, p0, Landroidx/compose/material/rf;->c:Lkotlin/jvm/functions/Function3;

    .line 10
    iput-object p4, p0, Landroidx/compose/material/rf;->d:Lkotlin/jvm/functions/Function2;

    .line 12
    iput-object p5, p0, Landroidx/compose/material/rf;->e:Lkotlin/jvm/functions/Function2;

    .line 14
    iput-object p6, p0, Landroidx/compose/material/rf;->f:Lkotlin/jvm/functions/Function2;

    .line 16
    iput-boolean p7, p0, Landroidx/compose/material/rf;->g:Z

    .line 18
    iput p8, p0, Landroidx/compose/material/rf;->h:F

    .line 20
    iput-object p9, p0, Landroidx/compose/material/rf;->i:Lkotlin/jvm/functions/Function1;

    .line 22
    iput-object p10, p0, Landroidx/compose/material/rf;->j:Lkotlin/jvm/functions/Function2;

    .line 24
    iput-object p11, p0, Landroidx/compose/material/rf;->k:Landroidx/compose/foundation/layout/g8;

    .line 26
    iput p12, p0, Landroidx/compose/material/rf;->l:I

    .line 28
    iput p13, p0, Landroidx/compose/material/rf;->m:I

    .line 30
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/compose/material/rf;->a:Landroidx/compose/ui/g0;

    .line 5
    iget-object v2, v0, Landroidx/compose/material/rf;->b:Lkotlin/jvm/functions/Function2;

    .line 7
    iget-object v3, v0, Landroidx/compose/material/rf;->c:Lkotlin/jvm/functions/Function3;

    .line 9
    iget-object v4, v0, Landroidx/compose/material/rf;->d:Lkotlin/jvm/functions/Function2;

    .line 11
    iget-object v5, v0, Landroidx/compose/material/rf;->e:Lkotlin/jvm/functions/Function2;

    .line 13
    iget-object v6, v0, Landroidx/compose/material/rf;->f:Lkotlin/jvm/functions/Function2;

    .line 15
    iget-boolean v7, v0, Landroidx/compose/material/rf;->g:Z

    .line 17
    iget v8, v0, Landroidx/compose/material/rf;->h:F

    .line 19
    iget-object v9, v0, Landroidx/compose/material/rf;->i:Lkotlin/jvm/functions/Function1;

    .line 21
    iget-object v10, v0, Landroidx/compose/material/rf;->j:Lkotlin/jvm/functions/Function2;

    .line 23
    iget-object v11, v0, Landroidx/compose/material/rf;->k:Landroidx/compose/foundation/layout/g8;

    .line 25
    iget v12, v0, Landroidx/compose/material/rf;->l:I

    .line 27
    iget v13, v0, Landroidx/compose/material/rf;->m:I

    .line 29
    move-object/from16 v14, p1

    .line 31
    check-cast v14, Landroidx/compose/runtime/h0;

    .line 33
    move-object/from16 v15, p2

    .line 35
    check-cast v15, Ljava/lang/Integer;

    .line 37
    invoke-virtual {v15}, Ljava/lang/Integer;->intValue()I

    .line 40
    move-result v15

    .line 41
    invoke-static/range {v1 .. v15}, Landroidx/compose/material/uf;->n(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZFLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/g8;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 44
    move-result-object v1

    .line 45
    return-object v1
.end method

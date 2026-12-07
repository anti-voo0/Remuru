.class public final synthetic Landroidx/compose/material3/v5;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Lkotlin/jvm/functions/Function0;

.field public final synthetic b:Lkotlin/jvm/functions/Function2;

.field public final synthetic c:Landroidx/compose/ui/g0;

.field public final synthetic d:Z

.field public final synthetic e:Lkotlin/jvm/functions/Function2;

.field public final synthetic f:Landroidx/compose/ui/graphics/j5;

.field public final synthetic g:Landroidx/compose/material3/e5;

.field public final synthetic h:Landroidx/compose/material3/f5;

.field public final synthetic i:Landroidx/compose/foundation/l1;

.field public final synthetic j:Landroidx/compose/foundation/interaction/j;

.field public final synthetic k:I

.field public final synthetic l:I


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/e5;Landroidx/compose/material3/f5;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/v5;->a:Lkotlin/jvm/functions/Function0;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/v5;->b:Lkotlin/jvm/functions/Function2;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/v5;->c:Landroidx/compose/ui/g0;

    .line 10
    iput-boolean p4, p0, Landroidx/compose/material3/v5;->d:Z

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/v5;->e:Lkotlin/jvm/functions/Function2;

    .line 14
    iput-object p6, p0, Landroidx/compose/material3/v5;->f:Landroidx/compose/ui/graphics/j5;

    .line 16
    iput-object p7, p0, Landroidx/compose/material3/v5;->g:Landroidx/compose/material3/e5;

    .line 18
    iput-object p8, p0, Landroidx/compose/material3/v5;->h:Landroidx/compose/material3/f5;

    .line 20
    iput-object p9, p0, Landroidx/compose/material3/v5;->i:Landroidx/compose/foundation/l1;

    .line 22
    iput-object p10, p0, Landroidx/compose/material3/v5;->j:Landroidx/compose/foundation/interaction/j;

    .line 24
    iput p11, p0, Landroidx/compose/material3/v5;->k:I

    .line 26
    iput p12, p0, Landroidx/compose/material3/v5;->l:I

    .line 28
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/v5;->a:Lkotlin/jvm/functions/Function0;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/v5;->b:Lkotlin/jvm/functions/Function2;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/v5;->c:Landroidx/compose/ui/g0;

    .line 7
    iget-boolean v3, p0, Landroidx/compose/material3/v5;->d:Z

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/v5;->e:Lkotlin/jvm/functions/Function2;

    .line 11
    iget-object v5, p0, Landroidx/compose/material3/v5;->f:Landroidx/compose/ui/graphics/j5;

    .line 13
    iget-object v6, p0, Landroidx/compose/material3/v5;->g:Landroidx/compose/material3/e5;

    .line 15
    iget-object v7, p0, Landroidx/compose/material3/v5;->h:Landroidx/compose/material3/f5;

    .line 17
    iget-object v8, p0, Landroidx/compose/material3/v5;->i:Landroidx/compose/foundation/l1;

    .line 19
    iget-object v9, p0, Landroidx/compose/material3/v5;->j:Landroidx/compose/foundation/interaction/j;

    .line 21
    iget v10, p0, Landroidx/compose/material3/v5;->k:I

    .line 23
    iget v11, p0, Landroidx/compose/material3/v5;->l:I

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
    invoke-static/range {v0 .. v13}, Landroidx/compose/material3/x5;->k(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/e5;Landroidx/compose/material3/f5;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 39
    move-result-object p1

    .line 40
    return-object p1
.end method

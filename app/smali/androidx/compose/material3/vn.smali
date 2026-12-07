.class public final synthetic Landroidx/compose/material3/vn;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Lkotlin/jvm/functions/Function2;

.field public final synthetic b:Z

.field public final synthetic c:Lkotlin/jvm/functions/Function0;

.field public final synthetic d:Landroidx/compose/ui/g0;

.field public final synthetic e:Lkotlin/jvm/functions/Function2;

.field public final synthetic f:Lkotlin/jvm/functions/Function2;

.field public final synthetic g:Landroidx/compose/ui/graphics/j5;

.field public final synthetic h:Landroidx/compose/material3/en;

.field public final synthetic i:Landroidx/compose/foundation/interaction/j;

.field public final synthetic j:I

.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/en;Landroidx/compose/foundation/interaction/j;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/vn;->a:Lkotlin/jvm/functions/Function2;

    .line 6
    iput-boolean p2, p0, Landroidx/compose/material3/vn;->b:Z

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/vn;->c:Lkotlin/jvm/functions/Function0;

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/vn;->d:Landroidx/compose/ui/g0;

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/vn;->e:Lkotlin/jvm/functions/Function2;

    .line 14
    iput-object p6, p0, Landroidx/compose/material3/vn;->f:Lkotlin/jvm/functions/Function2;

    .line 16
    iput-object p7, p0, Landroidx/compose/material3/vn;->g:Landroidx/compose/ui/graphics/j5;

    .line 18
    iput-object p8, p0, Landroidx/compose/material3/vn;->h:Landroidx/compose/material3/en;

    .line 20
    iput-object p9, p0, Landroidx/compose/material3/vn;->i:Landroidx/compose/foundation/interaction/j;

    .line 22
    iput p10, p0, Landroidx/compose/material3/vn;->j:I

    .line 24
    iput p11, p0, Landroidx/compose/material3/vn;->k:I

    .line 26
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/vn;->a:Lkotlin/jvm/functions/Function2;

    .line 3
    iget-boolean v1, p0, Landroidx/compose/material3/vn;->b:Z

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/vn;->c:Lkotlin/jvm/functions/Function0;

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/vn;->d:Landroidx/compose/ui/g0;

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/vn;->e:Lkotlin/jvm/functions/Function2;

    .line 11
    iget-object v5, p0, Landroidx/compose/material3/vn;->f:Lkotlin/jvm/functions/Function2;

    .line 13
    iget-object v6, p0, Landroidx/compose/material3/vn;->g:Landroidx/compose/ui/graphics/j5;

    .line 15
    iget-object v7, p0, Landroidx/compose/material3/vn;->h:Landroidx/compose/material3/en;

    .line 17
    iget-object v8, p0, Landroidx/compose/material3/vn;->i:Landroidx/compose/foundation/interaction/j;

    .line 19
    iget v9, p0, Landroidx/compose/material3/vn;->j:I

    .line 21
    iget v10, p0, Landroidx/compose/material3/vn;->k:I

    .line 23
    move-object v11, p1

    .line 24
    check-cast v11, Landroidx/compose/runtime/h0;

    .line 26
    check-cast p2, Ljava/lang/Integer;

    .line 28
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 31
    move-result v12

    .line 32
    invoke-static/range {v0 .. v12}, Landroidx/compose/material3/po;->n(Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/en;Landroidx/compose/foundation/interaction/j;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 35
    move-result-object p1

    .line 36
    return-object p1
.end method

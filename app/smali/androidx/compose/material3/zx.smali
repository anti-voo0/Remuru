.class public final synthetic Landroidx/compose/material3/zx;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Lkotlin/jvm/functions/Function0;

.field public final synthetic c:Lkotlin/jvm/functions/Function2;

.field public final synthetic d:Lkotlin/jvm/functions/Function2;

.field public final synthetic e:Landroidx/compose/ui/g0;

.field public final synthetic f:Z

.field public final synthetic g:I

.field public final synthetic h:Landroidx/compose/material3/xo;

.field public final synthetic i:Landroidx/compose/foundation/interaction/j;

.field public final synthetic j:I

.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZILandroidx/compose/material3/xo;Landroidx/compose/foundation/interaction/j;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Landroidx/compose/material3/zx;->a:Z

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/zx;->b:Lkotlin/jvm/functions/Function0;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/zx;->c:Lkotlin/jvm/functions/Function2;

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/zx;->d:Lkotlin/jvm/functions/Function2;

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/zx;->e:Landroidx/compose/ui/g0;

    .line 14
    iput-boolean p6, p0, Landroidx/compose/material3/zx;->f:Z

    .line 16
    iput p7, p0, Landroidx/compose/material3/zx;->g:I

    .line 18
    iput-object p8, p0, Landroidx/compose/material3/zx;->h:Landroidx/compose/material3/xo;

    .line 20
    iput-object p9, p0, Landroidx/compose/material3/zx;->i:Landroidx/compose/foundation/interaction/j;

    .line 22
    iput p10, p0, Landroidx/compose/material3/zx;->j:I

    .line 24
    iput p11, p0, Landroidx/compose/material3/zx;->k:I

    .line 26
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/material3/zx;->a:Z

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/zx;->b:Lkotlin/jvm/functions/Function0;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/zx;->c:Lkotlin/jvm/functions/Function2;

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/zx;->d:Lkotlin/jvm/functions/Function2;

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/zx;->e:Landroidx/compose/ui/g0;

    .line 11
    iget-boolean v5, p0, Landroidx/compose/material3/zx;->f:Z

    .line 13
    iget v6, p0, Landroidx/compose/material3/zx;->g:I

    .line 15
    iget-object v7, p0, Landroidx/compose/material3/zx;->h:Landroidx/compose/material3/xo;

    .line 17
    iget-object v8, p0, Landroidx/compose/material3/zx;->i:Landroidx/compose/foundation/interaction/j;

    .line 19
    iget v9, p0, Landroidx/compose/material3/zx;->j:I

    .line 21
    iget v10, p0, Landroidx/compose/material3/zx;->k:I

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
    invoke-static/range {v0 .. v12}, Landroidx/compose/material3/cy;->b(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZILandroidx/compose/material3/xo;Landroidx/compose/foundation/interaction/j;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 35
    move-result-object p1

    .line 36
    return-object p1
.end method

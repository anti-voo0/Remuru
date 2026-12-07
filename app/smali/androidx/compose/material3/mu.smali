.class public final synthetic Landroidx/compose/material3/mu;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/animation/core/c;

.field public final synthetic b:Landroidx/compose/runtime/b5;

.field public final synthetic c:Landroidx/compose/runtime/e5;

.field public final synthetic d:Landroidx/compose/runtime/e5;

.field public final synthetic e:Landroidx/compose/ui/g0;

.field public final synthetic f:Landroidx/compose/foundation/layout/qa;

.field public final synthetic g:Lkotlin/jvm/functions/Function2;

.field public final synthetic h:Lkotlin/jvm/functions/Function2;

.field public final synthetic i:Lkotlin/jvm/functions/Function2;

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/animation/core/c;Landroidx/compose/runtime/b5;Landroidx/compose/runtime/e5;Landroidx/compose/runtime/e5;Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/mu;->a:Landroidx/compose/animation/core/c;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/mu;->b:Landroidx/compose/runtime/b5;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/mu;->c:Landroidx/compose/runtime/e5;

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/mu;->d:Landroidx/compose/runtime/e5;

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/mu;->e:Landroidx/compose/ui/g0;

    .line 14
    iput-object p6, p0, Landroidx/compose/material3/mu;->f:Landroidx/compose/foundation/layout/qa;

    .line 16
    iput-object p7, p0, Landroidx/compose/material3/mu;->g:Lkotlin/jvm/functions/Function2;

    .line 18
    iput-object p8, p0, Landroidx/compose/material3/mu;->h:Lkotlin/jvm/functions/Function2;

    .line 20
    iput-object p9, p0, Landroidx/compose/material3/mu;->i:Lkotlin/jvm/functions/Function2;

    .line 22
    iput p10, p0, Landroidx/compose/material3/mu;->j:I

    .line 24
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/mu;->a:Landroidx/compose/animation/core/c;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/mu;->b:Landroidx/compose/runtime/b5;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/mu;->c:Landroidx/compose/runtime/e5;

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/mu;->d:Landroidx/compose/runtime/e5;

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/mu;->e:Landroidx/compose/ui/g0;

    .line 11
    iget-object v5, p0, Landroidx/compose/material3/mu;->f:Landroidx/compose/foundation/layout/qa;

    .line 13
    iget-object v6, p0, Landroidx/compose/material3/mu;->g:Lkotlin/jvm/functions/Function2;

    .line 15
    iget-object v7, p0, Landroidx/compose/material3/mu;->h:Lkotlin/jvm/functions/Function2;

    .line 17
    iget-object v8, p0, Landroidx/compose/material3/mu;->i:Lkotlin/jvm/functions/Function2;

    .line 19
    iget v9, p0, Landroidx/compose/material3/mu;->j:I

    .line 21
    move-object v10, p1

    .line 22
    check-cast v10, Landroidx/compose/runtime/h0;

    .line 24
    check-cast p2, Ljava/lang/Integer;

    .line 26
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 29
    move-result v11

    .line 30
    invoke-static/range {v0 .. v11}, Landroidx/compose/material3/nv;->l(Landroidx/compose/animation/core/c;Landroidx/compose/runtime/b5;Landroidx/compose/runtime/e5;Landroidx/compose/runtime/e5;Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 33
    move-result-object p1

    .line 34
    return-object p1
.end method

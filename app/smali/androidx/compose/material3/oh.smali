.class public final synthetic Landroidx/compose/material3/oh;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Lkotlin/jvm/functions/Function1;

.field public final synthetic c:Landroidx/compose/ui/g0;

.field public final synthetic d:Z

.field public final synthetic e:Landroidx/compose/ui/graphics/j5;

.field public final synthetic f:Landroidx/compose/material3/oi;

.field public final synthetic g:Landroidx/compose/foundation/l1;

.field public final synthetic h:Landroidx/compose/foundation/interaction/j;

.field public final synthetic i:Lkotlin/jvm/functions/Function2;

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/oi;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Landroidx/compose/material3/oh;->a:Z

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/oh;->b:Lkotlin/jvm/functions/Function1;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/oh;->c:Landroidx/compose/ui/g0;

    .line 10
    iput-boolean p4, p0, Landroidx/compose/material3/oh;->d:Z

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/oh;->e:Landroidx/compose/ui/graphics/j5;

    .line 14
    iput-object p6, p0, Landroidx/compose/material3/oh;->f:Landroidx/compose/material3/oi;

    .line 16
    iput-object p7, p0, Landroidx/compose/material3/oh;->g:Landroidx/compose/foundation/l1;

    .line 18
    iput-object p8, p0, Landroidx/compose/material3/oh;->h:Landroidx/compose/foundation/interaction/j;

    .line 20
    iput-object p9, p0, Landroidx/compose/material3/oh;->i:Lkotlin/jvm/functions/Function2;

    .line 22
    iput p10, p0, Landroidx/compose/material3/oh;->j:I

    .line 24
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/material3/oh;->a:Z

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/oh;->b:Lkotlin/jvm/functions/Function1;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/oh;->c:Landroidx/compose/ui/g0;

    .line 7
    iget-boolean v3, p0, Landroidx/compose/material3/oh;->d:Z

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/oh;->e:Landroidx/compose/ui/graphics/j5;

    .line 11
    iget-object v5, p0, Landroidx/compose/material3/oh;->f:Landroidx/compose/material3/oi;

    .line 13
    iget-object v6, p0, Landroidx/compose/material3/oh;->g:Landroidx/compose/foundation/l1;

    .line 15
    iget-object v7, p0, Landroidx/compose/material3/oh;->h:Landroidx/compose/foundation/interaction/j;

    .line 17
    iget-object v8, p0, Landroidx/compose/material3/oh;->i:Lkotlin/jvm/functions/Function2;

    .line 19
    iget v9, p0, Landroidx/compose/material3/oh;->j:I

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
    invoke-static/range {v0 .. v11}, Landroidx/compose/material3/ei;->r(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/oi;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 33
    move-result-object p1

    .line 34
    return-object p1
.end method

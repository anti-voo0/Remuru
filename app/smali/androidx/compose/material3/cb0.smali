.class public final synthetic Landroidx/compose/material3/cb0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/g0;

.field public final synthetic b:Z

.field public final synthetic c:Z

.field public final synthetic d:Landroidx/compose/material3/ra0;

.field public final synthetic e:Landroidx/compose/ui/graphics/j5;

.field public final synthetic f:Lkotlin/jvm/functions/Function2;

.field public final synthetic g:Landroidx/compose/foundation/layout/qa;

.field public final synthetic h:Landroidx/compose/foundation/layout/t$n;

.field public final synthetic i:Lkotlin/jvm/functions/Function2;

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/g0;ZZLandroidx/compose/material3/ra0;Landroidx/compose/ui/graphics/j5;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/qa;Landroidx/compose/foundation/layout/t$n;Lkotlin/jvm/functions/Function2;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/cb0;->a:Landroidx/compose/ui/g0;

    .line 6
    iput-boolean p2, p0, Landroidx/compose/material3/cb0;->b:Z

    .line 8
    iput-boolean p3, p0, Landroidx/compose/material3/cb0;->c:Z

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/cb0;->d:Landroidx/compose/material3/ra0;

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/cb0;->e:Landroidx/compose/ui/graphics/j5;

    .line 14
    iput-object p6, p0, Landroidx/compose/material3/cb0;->f:Lkotlin/jvm/functions/Function2;

    .line 16
    iput-object p7, p0, Landroidx/compose/material3/cb0;->g:Landroidx/compose/foundation/layout/qa;

    .line 18
    iput-object p8, p0, Landroidx/compose/material3/cb0;->h:Landroidx/compose/foundation/layout/t$n;

    .line 20
    iput-object p9, p0, Landroidx/compose/material3/cb0;->i:Lkotlin/jvm/functions/Function2;

    .line 22
    iput p10, p0, Landroidx/compose/material3/cb0;->j:I

    .line 24
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/cb0;->a:Landroidx/compose/ui/g0;

    .line 3
    iget-boolean v1, p0, Landroidx/compose/material3/cb0;->b:Z

    .line 5
    iget-boolean v2, p0, Landroidx/compose/material3/cb0;->c:Z

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/cb0;->d:Landroidx/compose/material3/ra0;

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/cb0;->e:Landroidx/compose/ui/graphics/j5;

    .line 11
    iget-object v5, p0, Landroidx/compose/material3/cb0;->f:Lkotlin/jvm/functions/Function2;

    .line 13
    iget-object v6, p0, Landroidx/compose/material3/cb0;->g:Landroidx/compose/foundation/layout/qa;

    .line 15
    iget-object v7, p0, Landroidx/compose/material3/cb0;->h:Landroidx/compose/foundation/layout/t$n;

    .line 17
    iget-object v8, p0, Landroidx/compose/material3/cb0;->i:Lkotlin/jvm/functions/Function2;

    .line 19
    iget v9, p0, Landroidx/compose/material3/cb0;->j:I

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
    invoke-static/range {v0 .. v11}, Landroidx/compose/material3/jb0;->c(Landroidx/compose/ui/g0;ZZLandroidx/compose/material3/ra0;Landroidx/compose/ui/graphics/j5;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/qa;Landroidx/compose/foundation/layout/t$n;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 33
    move-result-object p1

    .line 34
    return-object p1
.end method

.class public final synthetic Landroidx/compose/material3/z9;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lkotlin/ranges/IntRange;

.field public final synthetic b:Landroidx/compose/material3/internal/h1;

.field public final synthetic c:I

.field public final synthetic d:I

.field public final synthetic e:Lkotlin/jvm/functions/Function1;

.field public final synthetic f:Landroidx/compose/material3/xw;

.field public final synthetic g:Landroidx/compose/material3/u7;


# direct methods
.method public synthetic constructor <init>(Lkotlin/ranges/IntRange;Landroidx/compose/material3/internal/h1;IILkotlin/jvm/functions/Function1;Landroidx/compose/material3/xw;Landroidx/compose/material3/u7;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/z9;->a:Lkotlin/ranges/IntRange;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/z9;->b:Landroidx/compose/material3/internal/h1;

    .line 8
    iput p3, p0, Landroidx/compose/material3/z9;->c:I

    .line 10
    iput p4, p0, Landroidx/compose/material3/z9;->d:I

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/z9;->e:Lkotlin/jvm/functions/Function1;

    .line 14
    iput-object p6, p0, Landroidx/compose/material3/z9;->f:Landroidx/compose/material3/xw;

    .line 16
    iput-object p7, p0, Landroidx/compose/material3/z9;->g:Landroidx/compose/material3/u7;

    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/z9;->a:Lkotlin/ranges/IntRange;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/z9;->b:Landroidx/compose/material3/internal/h1;

    .line 5
    iget v2, p0, Landroidx/compose/material3/z9;->c:I

    .line 7
    iget v3, p0, Landroidx/compose/material3/z9;->d:I

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/z9;->e:Lkotlin/jvm/functions/Function1;

    .line 11
    iget-object v5, p0, Landroidx/compose/material3/z9;->f:Landroidx/compose/material3/xw;

    .line 13
    iget-object v6, p0, Landroidx/compose/material3/z9;->g:Landroidx/compose/material3/u7;

    .line 15
    move-object v7, p1

    .line 16
    check-cast v7, Landroidx/compose/foundation/lazy/grid/g1;

    .line 18
    invoke-static/range {v0 .. v7}, Landroidx/compose/material3/l9$u;->d(Lkotlin/ranges/IntRange;Landroidx/compose/material3/internal/h1;IILkotlin/jvm/functions/Function1;Landroidx/compose/material3/xw;Landroidx/compose/material3/u7;Landroidx/compose/foundation/lazy/grid/g1;)Lkotlin/Unit;

    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

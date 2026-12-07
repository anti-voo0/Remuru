.class public final synthetic Landroidx/compose/material3/j7;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Ljava/lang/Long;

.field public final synthetic b:Lkotlin/jvm/functions/Function1;

.field public final synthetic c:Landroidx/compose/material3/internal/h1;

.field public final synthetic d:Lkotlin/ranges/IntRange;

.field public final synthetic e:Landroidx/compose/material3/b8;

.field public final synthetic f:Landroidx/compose/material3/xw;

.field public final synthetic g:Landroidx/compose/material3/u7;

.field public final synthetic h:Landroidx/compose/ui/focus/k0;

.field public final synthetic i:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/internal/h1;Lkotlin/ranges/IntRange;Landroidx/compose/material3/b8;Landroidx/compose/material3/xw;Landroidx/compose/material3/u7;Landroidx/compose/ui/focus/k0;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/j7;->a:Ljava/lang/Long;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/j7;->b:Lkotlin/jvm/functions/Function1;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/j7;->c:Landroidx/compose/material3/internal/h1;

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/j7;->d:Lkotlin/ranges/IntRange;

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/j7;->e:Landroidx/compose/material3/b8;

    .line 14
    iput-object p6, p0, Landroidx/compose/material3/j7;->f:Landroidx/compose/material3/xw;

    .line 16
    iput-object p7, p0, Landroidx/compose/material3/j7;->g:Landroidx/compose/material3/u7;

    .line 18
    iput-object p8, p0, Landroidx/compose/material3/j7;->h:Landroidx/compose/ui/focus/k0;

    .line 20
    iput p9, p0, Landroidx/compose/material3/j7;->i:I

    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/j7;->a:Ljava/lang/Long;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/j7;->b:Lkotlin/jvm/functions/Function1;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/j7;->c:Landroidx/compose/material3/internal/h1;

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/j7;->d:Lkotlin/ranges/IntRange;

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/j7;->e:Landroidx/compose/material3/b8;

    .line 11
    iget-object v5, p0, Landroidx/compose/material3/j7;->f:Landroidx/compose/material3/xw;

    .line 13
    iget-object v6, p0, Landroidx/compose/material3/j7;->g:Landroidx/compose/material3/u7;

    .line 15
    iget-object v7, p0, Landroidx/compose/material3/j7;->h:Landroidx/compose/ui/focus/k0;

    .line 17
    iget v8, p0, Landroidx/compose/material3/j7;->i:I

    .line 19
    move-object v9, p1

    .line 20
    check-cast v9, Landroidx/compose/runtime/h0;

    .line 22
    check-cast p2, Ljava/lang/Integer;

    .line 24
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 27
    move-result v10

    .line 28
    invoke-static/range {v0 .. v10}, Landroidx/compose/material3/q7;->b(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/internal/h1;Lkotlin/ranges/IntRange;Landroidx/compose/material3/b8;Landroidx/compose/material3/xw;Landroidx/compose/material3/u7;Landroidx/compose/ui/focus/k0;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 31
    move-result-object p1

    .line 32
    return-object p1
.end method

.class public final synthetic Landroidx/compose/material3/nk;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/sx;

.field public final synthetic b:Lkotlinx/coroutines/r0;

.field public final synthetic c:Landroidx/compose/animation/core/c;

.field public final synthetic d:Lkotlin/jvm/functions/Function0;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/sx;Lkotlinx/coroutines/r0;Landroidx/compose/animation/core/c;Lkotlin/jvm/functions/Function0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/nk;->a:Landroidx/compose/material3/sx;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/nk;->b:Lkotlinx/coroutines/r0;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/nk;->c:Landroidx/compose/animation/core/c;

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/nk;->d:Lkotlin/jvm/functions/Function0;

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/nk;->a:Landroidx/compose/material3/sx;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/nk;->b:Lkotlinx/coroutines/r0;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/nk;->c:Landroidx/compose/animation/core/c;

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/nk;->d:Lkotlin/jvm/functions/Function0;

    .line 9
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/material3/el;->b(Landroidx/compose/material3/sx;Lkotlinx/coroutines/r0;Landroidx/compose/animation/core/c;Lkotlin/jvm/functions/Function0;)Lkotlin/Unit;

    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

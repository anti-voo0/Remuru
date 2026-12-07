.class public final synthetic Landroidx/compose/material3/cl;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/sx;

.field public final synthetic b:Landroidx/compose/animation/core/z0;

.field public final synthetic c:Landroidx/compose/animation/core/z0;

.field public final synthetic d:Landroidx/compose/animation/core/z0;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/sx;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/z0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/cl;->a:Landroidx/compose/material3/sx;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/cl;->b:Landroidx/compose/animation/core/z0;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/cl;->c:Landroidx/compose/animation/core/z0;

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/cl;->d:Landroidx/compose/animation/core/z0;

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/cl;->a:Landroidx/compose/material3/sx;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/cl;->b:Landroidx/compose/animation/core/z0;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/cl;->c:Landroidx/compose/animation/core/z0;

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/cl;->d:Landroidx/compose/animation/core/z0;

    .line 9
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/material3/el;->d(Landroidx/compose/material3/sx;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/z0;)Lkotlin/Unit;

    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

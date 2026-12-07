.class public final synthetic Landroidx/compose/material3/hv;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/yv;

.field public final synthetic b:Landroidx/compose/animation/core/n;

.field public final synthetic c:Landroidx/compose/animation/core/n;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/yv;Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/n;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/hv;->a:Landroidx/compose/material3/yv;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/hv;->b:Landroidx/compose/animation/core/n;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/hv;->c:Landroidx/compose/animation/core/n;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/hv;->a:Landroidx/compose/material3/yv;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/hv;->b:Landroidx/compose/animation/core/n;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/hv;->c:Landroidx/compose/animation/core/n;

    .line 7
    invoke-static {v0, v1, v2}, Landroidx/compose/material3/nv;->v(Landroidx/compose/material3/yv;Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/n;)Landroidx/compose/material3/xv;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

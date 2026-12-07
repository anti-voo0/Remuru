.class public final synthetic Landroidx/compose/material3/wb0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/yb0;

.field public final synthetic b:Landroidx/compose/animation/core/z0;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/yb0;Landroidx/compose/animation/core/z0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/wb0;->a:Landroidx/compose/material3/yb0;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/wb0;->b:Landroidx/compose/animation/core/z0;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/wb0;->a:Landroidx/compose/material3/yb0;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/wb0;->b:Landroidx/compose/animation/core/z0;

    .line 5
    new-instance v2, Landroidx/compose/material3/vb0;

    .line 7
    invoke-direct {v2, v0, v1}, Landroidx/compose/material3/vb0;-><init>(Landroidx/compose/material3/yb0;Landroidx/compose/animation/core/n;)V

    .line 10
    return-object v2
.end method

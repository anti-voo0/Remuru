.class public final synthetic Landroidx/compose/material3/tk;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/sx;

.field public final synthetic b:Landroidx/compose/animation/core/c;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/sx;Landroidx/compose/animation/core/c;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/tk;->a:Landroidx/compose/material3/sx;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/tk;->b:Landroidx/compose/animation/core/c;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/tk;->a:Landroidx/compose/material3/sx;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/tk;->b:Landroidx/compose/animation/core/c;

    .line 5
    check-cast p1, Landroidx/compose/ui/graphics/j3;

    .line 7
    invoke-static {v0, v1, p1}, Landroidx/compose/material3/el;->r(Landroidx/compose/material3/sx;Landroidx/compose/animation/core/c;Landroidx/compose/ui/graphics/j3;)Lkotlin/Unit;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

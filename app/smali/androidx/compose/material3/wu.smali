.class public final synthetic Landroidx/compose/material3/wu;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/unit/e;

.field public final synthetic b:Landroidx/compose/animation/core/c;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/unit/e;Landroidx/compose/animation/core/c;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/wu;->a:Landroidx/compose/ui/unit/e;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/wu;->b:Landroidx/compose/animation/core/c;

    .line 8
    return-void
.end method


# virtual methods
.method public final r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/wu;->a:Landroidx/compose/ui/unit/e;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/wu;->b:Landroidx/compose/animation/core/c;

    .line 5
    check-cast p1, Landroidx/compose/ui/graphics/d4;

    .line 7
    check-cast p2, Lo0/n;

    .line 9
    check-cast p3, Landroidx/compose/ui/unit/x;

    .line 11
    invoke-static {v0, v1, p1, p2, p3}, Landroidx/compose/material3/nv;->m(Landroidx/compose/ui/unit/e;Landroidx/compose/animation/core/c;Landroidx/compose/ui/graphics/d4;Lo0/n;Landroidx/compose/ui/unit/x;)Lkotlin/Unit;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.class public final synthetic Landroidx/compose/material/k2;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/unit/e;

.field public final synthetic b:Landroidx/compose/animation/core/n;

.field public final synthetic c:Lkotlin/jvm/functions/Function1;

.field public final synthetic d:Landroidx/compose/material/gk;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/unit/e;Landroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function1;Landroidx/compose/material/gk;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/k2;->a:Landroidx/compose/ui/unit/e;

    .line 6
    iput-object p2, p0, Landroidx/compose/material/k2;->b:Landroidx/compose/animation/core/n;

    .line 8
    iput-object p3, p0, Landroidx/compose/material/k2;->c:Lkotlin/jvm/functions/Function1;

    .line 10
    iput-object p4, p0, Landroidx/compose/material/k2;->d:Landroidx/compose/material/gk;

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/k2;->a:Landroidx/compose/ui/unit/e;

    .line 3
    iget-object v1, p0, Landroidx/compose/material/k2;->b:Landroidx/compose/animation/core/n;

    .line 5
    iget-object v2, p0, Landroidx/compose/material/k2;->c:Lkotlin/jvm/functions/Function1;

    .line 7
    iget-object v3, p0, Landroidx/compose/material/k2;->d:Landroidx/compose/material/gk;

    .line 9
    check-cast p1, Landroidx/compose/material/m2;

    .line 11
    invoke-static {p1, v0, v1, v2, v3}, Landroidx/compose/material/e2;->N(Landroidx/compose/material/m2;Landroidx/compose/ui/unit/e;Landroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function1;Landroidx/compose/material/gk;)Landroidx/compose/material/l2;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.class public final synthetic Landroidx/compose/material3/internal/e2;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/layout/h1;

.field public final synthetic b:Landroidx/compose/material3/internal/g2;

.field public final synthetic c:Landroidx/compose/ui/layout/t2;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/layout/h1;Landroidx/compose/material3/internal/g2;Landroidx/compose/ui/layout/t2;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/internal/e2;->a:Landroidx/compose/ui/layout/h1;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/internal/e2;->b:Landroidx/compose/material3/internal/g2;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/internal/e2;->c:Landroidx/compose/ui/layout/t2;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/internal/e2;->a:Landroidx/compose/ui/layout/h1;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/internal/e2;->b:Landroidx/compose/material3/internal/g2;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/internal/e2;->c:Landroidx/compose/ui/layout/t2;

    .line 7
    check-cast p1, Landroidx/compose/ui/layout/t2$a;

    .line 9
    invoke-static {v0, v1, v2, p1}, Landroidx/compose/material3/internal/g2;->hc(Landroidx/compose/ui/layout/h1;Landroidx/compose/material3/internal/g2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

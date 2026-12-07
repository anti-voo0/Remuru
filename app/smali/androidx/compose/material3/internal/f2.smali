.class public final synthetic Landroidx/compose/material3/internal/f2;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/layout/t2;

.field public final synthetic b:F

.field public final synthetic c:F


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/layout/t2;FF)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/internal/f2;->a:Landroidx/compose/ui/layout/t2;

    .line 6
    iput p2, p0, Landroidx/compose/material3/internal/f2;->b:F

    .line 8
    iput p3, p0, Landroidx/compose/material3/internal/f2;->c:F

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/internal/f2;->a:Landroidx/compose/ui/layout/t2;

    .line 3
    iget v1, p0, Landroidx/compose/material3/internal/f2;->b:F

    .line 5
    iget v2, p0, Landroidx/compose/material3/internal/f2;->c:F

    .line 7
    check-cast p1, Landroidx/compose/ui/layout/t2$a;

    .line 9
    invoke-static {v0, v1, v2, p1}, Landroidx/compose/material3/internal/g2;->gc(Landroidx/compose/ui/layout/t2;FFLandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

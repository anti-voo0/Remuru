.class public final synthetic Landroidx/compose/material3/tn;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/internal/o2;

.field public final synthetic b:F

.field public final synthetic c:Z


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/internal/o2;FZ)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/tn;->a:Landroidx/compose/material3/internal/o2;

    .line 6
    iput p2, p0, Landroidx/compose/material3/tn;->b:F

    .line 8
    iput-boolean p3, p0, Landroidx/compose/material3/tn;->c:Z

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/tn;->a:Landroidx/compose/material3/internal/o2;

    .line 3
    iget v1, p0, Landroidx/compose/material3/tn;->b:F

    .line 5
    iget-boolean v2, p0, Landroidx/compose/material3/tn;->c:Z

    .line 7
    check-cast p1, Landroidx/compose/ui/graphics/j3;

    .line 9
    invoke-static {v0, v1, v2, p1}, Landroidx/compose/material3/po;->e(Landroidx/compose/material3/internal/o2;FZLandroidx/compose/ui/graphics/j3;)Lkotlin/Unit;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

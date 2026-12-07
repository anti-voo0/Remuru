.class public final synthetic Landroidx/compose/material3/gx;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/unit/e;

.field public final synthetic b:F


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/unit/e;F)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/gx;->a:Landroidx/compose/ui/unit/e;

    .line 6
    iput p2, p0, Landroidx/compose/material3/gx;->b:F

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/gx;->a:Landroidx/compose/ui/unit/e;

    .line 3
    iget v1, p0, Landroidx/compose/material3/gx;->b:F

    .line 5
    invoke-static {v0, v1}, Landroidx/compose/material3/jx;->e(Landroidx/compose/ui/unit/e;F)F

    .line 8
    move-result v0

    .line 9
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

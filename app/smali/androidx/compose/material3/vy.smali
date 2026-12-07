.class public final synthetic Landroidx/compose/material3/vy;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:Landroidx/compose/material3/s00;


# direct methods
.method public synthetic constructor <init>(FLandroidx/compose/material3/s00;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/material3/vy;->a:F

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/vy;->b:Landroidx/compose/material3/s00;

    .line 8
    return-void
.end method


# virtual methods
.method public final r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material3/vy;->a:F

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/vy;->b:Landroidx/compose/material3/s00;

    .line 5
    check-cast p1, Landroidx/compose/ui/layout/h1;

    .line 7
    check-cast p2, Landroidx/compose/ui/layout/e1;

    .line 9
    check-cast p3, Landroidx/compose/ui/unit/c;

    .line 11
    invoke-static {v0, v1, p1, p2, p3}, Landroidx/compose/material3/jz;->j(FLandroidx/compose/material3/s00;Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;Landroidx/compose/ui/unit/c;)Landroidx/compose/ui/layout/g1;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

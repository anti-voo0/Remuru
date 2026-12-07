.class public final synthetic Landroidx/compose/material3/h3;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/sx;

.field public final synthetic b:F

.field public final synthetic c:F

.field public final synthetic d:F


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/sx;FFF)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/h3;->a:Landroidx/compose/material3/sx;

    .line 6
    iput p2, p0, Landroidx/compose/material3/h3;->b:F

    .line 8
    iput p3, p0, Landroidx/compose/material3/h3;->c:F

    .line 10
    iput p4, p0, Landroidx/compose/material3/h3;->d:F

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/h3;->a:Landroidx/compose/material3/sx;

    .line 3
    iget v1, p0, Landroidx/compose/material3/h3;->b:F

    .line 5
    iget v2, p0, Landroidx/compose/material3/h3;->c:F

    .line 7
    iget v3, p0, Landroidx/compose/material3/h3;->d:F

    .line 9
    check-cast p1, Landroidx/compose/material3/internal/a2;

    .line 11
    invoke-static {v0, v1, v2, v3, p1}, Landroidx/compose/material3/k3;->h(Landroidx/compose/material3/sx;FFFLandroidx/compose/material3/internal/a2;)Lkotlin/Unit;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

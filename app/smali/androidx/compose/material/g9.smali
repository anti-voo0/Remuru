.class public final synthetic Landroidx/compose/material/g9;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:F


# direct methods
.method public synthetic constructor <init>(FF)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/material/g9;->a:F

    .line 6
    iput p2, p0, Landroidx/compose/material/g9;->b:F

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material/g9;->a:F

    .line 3
    iget v1, p0, Landroidx/compose/material/g9;->b:F

    .line 5
    check-cast p1, Landroidx/compose/material/e8;

    .line 7
    invoke-static {v0, v1, p1}, Landroidx/compose/material/o9;->d(FFLandroidx/compose/material/e8;)Lkotlin/Unit;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

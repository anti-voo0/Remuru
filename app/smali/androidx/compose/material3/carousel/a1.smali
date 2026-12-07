.class public final synthetic Landroidx/compose/material3/carousel/a1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/carousel/p0;

.field public final synthetic b:F


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/carousel/p0;F)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/carousel/a1;->a:Landroidx/compose/material3/carousel/p0;

    .line 6
    iput p2, p0, Landroidx/compose/material3/carousel/a1;->b:F

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/carousel/a1;->a:Landroidx/compose/material3/carousel/p0;

    .line 3
    iget v1, p0, Landroidx/compose/material3/carousel/a1;->b:F

    .line 5
    check-cast p1, Landroidx/compose/material3/carousel/r0;

    .line 7
    invoke-static {v0, v1, p1}, Landroidx/compose/material3/carousel/b1;->b(Landroidx/compose/material3/carousel/p0;FLandroidx/compose/material3/carousel/r0;)Lkotlin/Unit;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

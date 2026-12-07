.class public final synthetic Landroidx/compose/material3/carousel/v0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:Landroidx/compose/material3/carousel/a;

.field public final synthetic c:F


# direct methods
.method public synthetic constructor <init>(FLandroidx/compose/material3/carousel/a;F)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/material3/carousel/v0;->a:F

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/carousel/v0;->b:Landroidx/compose/material3/carousel/a;

    .line 8
    iput p3, p0, Landroidx/compose/material3/carousel/v0;->c:F

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material3/carousel/v0;->a:F

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/carousel/v0;->b:Landroidx/compose/material3/carousel/a;

    .line 5
    iget v2, p0, Landroidx/compose/material3/carousel/v0;->c:F

    .line 7
    check-cast p1, Landroidx/compose/material3/carousel/r0;

    .line 9
    invoke-static {v0, v1, v2, p1}, Landroidx/compose/material3/carousel/w0;->b(FLandroidx/compose/material3/carousel/a;FLandroidx/compose/material3/carousel/r0;)Lkotlin/Unit;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

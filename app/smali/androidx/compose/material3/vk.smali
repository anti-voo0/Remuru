.class public final synthetic Landroidx/compose/material3/vk;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:Landroidx/compose/ui/unit/v;

.field public final synthetic c:Landroidx/compose/material3/sx;


# direct methods
.method public synthetic constructor <init>(FLandroidx/compose/ui/unit/v;Landroidx/compose/material3/sx;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/material3/vk;->a:F

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/vk;->b:Landroidx/compose/ui/unit/v;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/vk;->c:Landroidx/compose/material3/sx;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material3/vk;->a:F

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/vk;->b:Landroidx/compose/ui/unit/v;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/vk;->c:Landroidx/compose/material3/sx;

    .line 7
    check-cast p1, Landroidx/compose/material3/internal/a2;

    .line 9
    invoke-static {v0, v1, v2, p1}, Landroidx/compose/material3/el;->p(FLandroidx/compose/ui/unit/v;Landroidx/compose/material3/sx;Landroidx/compose/material3/internal/a2;)Lkotlin/Unit;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

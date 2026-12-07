.class public final synthetic Landroidx/compose/material3/carousel/q;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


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
    iput-object p1, p0, Landroidx/compose/material3/carousel/q;->a:Landroidx/compose/ui/unit/e;

    .line 6
    iput p2, p0, Landroidx/compose/material3/carousel/q;->b:F

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/carousel/q;->a:Landroidx/compose/ui/unit/e;

    .line 3
    iget v1, p0, Landroidx/compose/material3/carousel/q;->b:F

    .line 5
    check-cast p1, Ljava/lang/Float;

    .line 7
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 10
    move-result p1

    .line 11
    check-cast p2, Ljava/lang/Float;

    .line 13
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 16
    move-result p2

    .line 17
    invoke-static {v0, v1, p1, p2}, Landroidx/compose/material3/carousel/z;->l(Landroidx/compose/ui/unit/e;FFF)Landroidx/compose/material3/carousel/p0;

    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method

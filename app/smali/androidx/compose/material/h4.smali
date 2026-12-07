.class public final synthetic Landroidx/compose/material/h4;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/material/q4;

.field public final synthetic b:F


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material/q4;F)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/h4;->a:Landroidx/compose/material/q4;

    .line 6
    iput p2, p0, Landroidx/compose/material/h4;->b:F

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/h4;->a:Landroidx/compose/material/q4;

    .line 3
    iget v1, p0, Landroidx/compose/material/h4;->b:F

    .line 5
    check-cast p1, Landroidx/compose/ui/unit/v;

    .line 7
    check-cast p2, Landroidx/compose/ui/unit/c;

    .line 9
    invoke-static {v0, v1, p1, p2}, Landroidx/compose/material/i4;->e(Landroidx/compose/material/q4;FLandroidx/compose/ui/unit/v;Landroidx/compose/ui/unit/c;)Lkotlin/Pair;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

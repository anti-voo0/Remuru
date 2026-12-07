.class public final synthetic Landroidx/compose/material/hc;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:Landroidx/compose/ui/text/v4;

.field public final synthetic c:Landroidx/compose/ui/text/style/j;

.field public final synthetic d:Lkotlin/jvm/functions/Function2;


# direct methods
.method public synthetic constructor <init>(FLandroidx/compose/ui/text/v4;Landroidx/compose/ui/text/style/j;Lkotlin/jvm/functions/Function2;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/material/hc;->a:F

    .line 6
    iput-object p2, p0, Landroidx/compose/material/hc;->b:Landroidx/compose/ui/text/v4;

    .line 8
    iput-object p3, p0, Landroidx/compose/material/hc;->c:Landroidx/compose/ui/text/style/j;

    .line 10
    iput-object p4, p0, Landroidx/compose/material/hc;->d:Lkotlin/jvm/functions/Function2;

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material/hc;->a:F

    .line 3
    iget-object v1, p0, Landroidx/compose/material/hc;->b:Landroidx/compose/ui/text/v4;

    .line 5
    iget-object v2, p0, Landroidx/compose/material/hc;->c:Landroidx/compose/ui/text/style/j;

    .line 7
    iget-object v3, p0, Landroidx/compose/material/hc;->d:Lkotlin/jvm/functions/Function2;

    .line 9
    move-object v4, p1

    .line 10
    check-cast v4, Landroidx/compose/runtime/h0;

    .line 12
    check-cast p2, Ljava/lang/Integer;

    .line 14
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 17
    move-result v5

    .line 18
    invoke-static/range {v0 .. v5}, Landroidx/compose/material/nc;->b(FLandroidx/compose/ui/text/v4;Landroidx/compose/ui/text/style/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

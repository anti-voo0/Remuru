.class public final synthetic Landroidx/compose/material/k9;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/compose/material/w9;

.field public final synthetic b:Landroidx/compose/ui/unit/e;

.field public final synthetic c:F

.field public final synthetic d:F


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material/w9;Landroidx/compose/ui/unit/e;FF)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/k9;->a:Landroidx/compose/material/w9;

    .line 6
    iput-object p2, p0, Landroidx/compose/material/k9;->b:Landroidx/compose/ui/unit/e;

    .line 8
    iput p3, p0, Landroidx/compose/material/k9;->c:F

    .line 10
    iput p4, p0, Landroidx/compose/material/k9;->d:F

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/k9;->a:Landroidx/compose/material/w9;

    .line 3
    iget-object v1, p0, Landroidx/compose/material/k9;->b:Landroidx/compose/ui/unit/e;

    .line 5
    iget v2, p0, Landroidx/compose/material/k9;->c:F

    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/material/o9;->n(Landroidx/compose/material/w9;Landroidx/compose/ui/unit/e;FF)Lkotlin/Unit;

    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.class public final synthetic Landroidx/compose/foundation/layout/y7;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:F

.field public final synthetic c:F

.field public final synthetic d:F


# direct methods
.method public synthetic constructor <init>(FFFF)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/foundation/layout/y7;->a:F

    .line 6
    iput p2, p0, Landroidx/compose/foundation/layout/y7;->b:F

    .line 8
    iput p3, p0, Landroidx/compose/foundation/layout/y7;->c:F

    .line 10
    iput p4, p0, Landroidx/compose/foundation/layout/y7;->d:F

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/y7;->a:F

    .line 3
    iget v1, p0, Landroidx/compose/foundation/layout/y7;->b:F

    .line 5
    iget v2, p0, Landroidx/compose/foundation/layout/y7;->c:F

    .line 7
    iget v3, p0, Landroidx/compose/foundation/layout/y7;->d:F

    .line 9
    check-cast p1, Landroidx/compose/ui/platform/n2;

    .line 11
    invoke-static {v0, v1, v2, v3, p1}, Landroidx/compose/foundation/layout/d8;->b(FFFFLandroidx/compose/ui/platform/n2;)Lkotlin/Unit;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

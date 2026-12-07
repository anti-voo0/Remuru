.class public final synthetic Landroidx/compose/foundation/layout/p7;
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
    iput p1, p0, Landroidx/compose/foundation/layout/p7;->a:F

    .line 6
    iput p2, p0, Landroidx/compose/foundation/layout/p7;->b:F

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/p7;->a:F

    .line 3
    iget v1, p0, Landroidx/compose/foundation/layout/p7;->b:F

    .line 5
    check-cast p1, Landroidx/compose/ui/platform/n2;

    .line 7
    invoke-static {v0, v1, p1}, Landroidx/compose/foundation/layout/q7;->a(FFLandroidx/compose/ui/platform/n2;)Lkotlin/Unit;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

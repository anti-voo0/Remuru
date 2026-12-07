.class public final synthetic Landroidx/compose/foundation/r0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"


# direct methods
.method public static a(ILkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p1, p2, p0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->y()V

    .line 11
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 14
    move-result p0

    .line 15
    return p0
.end method

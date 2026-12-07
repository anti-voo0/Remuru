.class public final synthetic Landroidx/compose/foundation/lazy/grid/v;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# direct methods
.method public synthetic constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/foundation/lazy/grid/i0;

    .line 3
    check-cast p2, Ljava/lang/Integer;

    .line 5
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 8
    move-result p2

    .line 9
    invoke-static {p1, p2}, Landroidx/compose/foundation/lazy/grid/w;->S(Landroidx/compose/foundation/lazy/grid/i0;I)Landroidx/compose/foundation/lazy/grid/c;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.class public final synthetic Landroidx/compose/foundation/contextmenu/a;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function8;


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
.method public final I(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/g0;

    .line 3
    check-cast p2, Ljava/lang/String;

    .line 5
    check-cast p3, Ljava/lang/Boolean;

    .line 7
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    move-result p3

    .line 11
    check-cast p4, Landroidx/compose/foundation/contextmenu/j;

    .line 13
    check-cast p5, Lkotlin/jvm/functions/Function3;

    .line 15
    check-cast p6, Lkotlin/jvm/functions/Function0;

    .line 17
    check-cast p7, Landroidx/compose/runtime/h0;

    .line 19
    check-cast p8, Ljava/lang/Integer;

    .line 21
    invoke-virtual {p8}, Ljava/lang/Integer;->intValue()I

    .line 24
    move-result p8

    .line 25
    invoke-static/range {p1 .. p8}, Landroidx/compose/foundation/contextmenu/c;->b(Landroidx/compose/ui/g0;Ljava/lang/String;ZLandroidx/compose/foundation/contextmenu/j;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 28
    move-result-object p1

    .line 29
    return-object p1
.end method

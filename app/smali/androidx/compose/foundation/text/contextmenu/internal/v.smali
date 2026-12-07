.class public final synthetic Landroidx/compose/foundation/text/contextmenu/internal/v;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function5;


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
.method public final v(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, La0/h;

    .line 3
    check-cast p2, Landroidx/compose/foundation/text/contextmenu/provider/k;

    .line 5
    check-cast p3, Lkotlin/jvm/functions/Function0;

    .line 7
    check-cast p4, Landroidx/compose/runtime/h0;

    .line 9
    check-cast p5, Ljava/lang/Integer;

    .line 11
    invoke-virtual {p5}, Ljava/lang/Integer;->intValue()I

    .line 14
    move-result p5

    .line 15
    invoke-static {p1, p2, p3, p4, p5}, Landroidx/compose/foundation/text/contextmenu/internal/x;->c(La0/h;Landroidx/compose/foundation/text/contextmenu/provider/k;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

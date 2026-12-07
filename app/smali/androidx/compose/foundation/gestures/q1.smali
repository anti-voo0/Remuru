.class public final synthetic Landroidx/compose/foundation/gestures/q1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic a:Lkotlin/jvm/functions/Function1;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/gestures/q1;->a:Lkotlin/jvm/functions/Function1;

    .line 6
    return-void
.end method


# virtual methods
.method public final r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/q1;->a:Lkotlin/jvm/functions/Function1;

    .line 3
    check-cast p1, Landroidx/compose/ui/input/pointer/f0;

    .line 5
    check-cast p2, Landroidx/compose/ui/input/pointer/f0;

    .line 7
    check-cast p3, Lo0/g;

    .line 9
    invoke-static {v0, p1, p2, p3}, Landroidx/compose/foundation/gestures/x1;->o(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/input/pointer/f0;Landroidx/compose/ui/input/pointer/f0;Lo0/g;)Lkotlin/Unit;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

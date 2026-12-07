.class public final synthetic Landroidx/compose/foundation/text/selection/p5;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/text/selection/s4;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/text/selection/s4;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/p5;->a:Landroidx/compose/foundation/text/selection/s4;

    .line 6
    return-void
.end method


# virtual methods
.method public final r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/p5;->a:Landroidx/compose/foundation/text/selection/s4;

    .line 3
    check-cast p1, Landroidx/compose/ui/g0;

    .line 5
    check-cast p2, Landroidx/compose/runtime/h0;

    .line 7
    check-cast p3, Ljava/lang/Integer;

    .line 9
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 12
    move-result p3

    .line 13
    invoke-static {v0, p1, p2, p3}, Landroidx/compose/foundation/text/selection/s5;->c(Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;

    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

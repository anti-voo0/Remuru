.class public final synthetic Landroidx/compose/foundation/text/selection/n1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/text/selection/e3;

.field public final synthetic b:Landroidx/compose/foundation/text/selection/b4;

.field public final synthetic c:Lkotlin/jvm/functions/Function2;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/text/selection/e3;Landroidx/compose/foundation/text/selection/b4;Lkotlin/jvm/functions/Function2;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/n1;->a:Landroidx/compose/foundation/text/selection/e3;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/selection/n1;->b:Landroidx/compose/foundation/text/selection/b4;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/text/selection/n1;->c:Lkotlin/jvm/functions/Function2;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/n1;->a:Landroidx/compose/foundation/text/selection/e3;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/selection/n1;->b:Landroidx/compose/foundation/text/selection/b4;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/text/selection/n1;->c:Lkotlin/jvm/functions/Function2;

    .line 7
    check-cast p1, Landroidx/compose/runtime/h0;

    .line 9
    check-cast p2, Ljava/lang/Integer;

    .line 11
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 14
    move-result p2

    .line 15
    invoke-static {v0, v1, v2, p1, p2}, Landroidx/compose/foundation/text/selection/t1;->l(Landroidx/compose/foundation/text/selection/e3;Landroidx/compose/foundation/text/selection/b4;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

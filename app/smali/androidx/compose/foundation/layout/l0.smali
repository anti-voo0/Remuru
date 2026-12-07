.class public final synthetic Landroidx/compose/foundation/layout/l0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Lkotlin/jvm/functions/Function3;

.field public final synthetic b:Landroidx/compose/foundation/layout/o0;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function3;Landroidx/compose/foundation/layout/o0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/layout/l0;->a:Lkotlin/jvm/functions/Function3;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/layout/l0;->b:Landroidx/compose/foundation/layout/o0;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/l0;->a:Lkotlin/jvm/functions/Function3;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/layout/l0;->b:Landroidx/compose/foundation/layout/o0;

    .line 5
    check-cast p1, Landroidx/compose/runtime/h0;

    .line 7
    check-cast p2, Ljava/lang/Integer;

    .line 9
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 12
    move-result p2

    .line 13
    invoke-static {v0, v1, p1, p2}, Landroidx/compose/foundation/layout/m0;->a(Lkotlin/jvm/functions/Function3;Landroidx/compose/foundation/layout/o0;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.class public final synthetic Landroidx/compose/foundation/z3;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/w3;

.field public final synthetic b:Landroidx/compose/foundation/interaction/h;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/w3;Landroidx/compose/foundation/interaction/h;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/z3;->a:Landroidx/compose/foundation/w3;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/z3;->b:Landroidx/compose/foundation/interaction/h;

    .line 8
    return-void
.end method


# virtual methods
.method public final r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/z3;->a:Landroidx/compose/foundation/w3;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/z3;->b:Landroidx/compose/foundation/interaction/h;

    .line 5
    check-cast p1, Landroidx/compose/ui/g0;

    .line 7
    check-cast p2, Landroidx/compose/runtime/h0;

    .line 9
    check-cast p3, Ljava/lang/Integer;

    .line 11
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 14
    move-result p3

    .line 15
    invoke-static {v0, v1, p1, p2, p3}, Landroidx/compose/foundation/a4;->b(Landroidx/compose/foundation/w3;Landroidx/compose/foundation/interaction/h;Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;

    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

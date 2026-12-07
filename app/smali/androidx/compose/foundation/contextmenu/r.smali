.class public final synthetic Landroidx/compose/foundation/contextmenu/r;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/contextmenu/s;

.field public final synthetic b:Landroidx/compose/foundation/contextmenu/j;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/contextmenu/s;Landroidx/compose/foundation/contextmenu/j;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/contextmenu/r;->a:Landroidx/compose/foundation/contextmenu/s;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/contextmenu/r;->b:Landroidx/compose/foundation/contextmenu/j;

    .line 8
    iput p3, p0, Landroidx/compose/foundation/contextmenu/r;->c:I

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/contextmenu/r;->a:Landroidx/compose/foundation/contextmenu/s;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/contextmenu/r;->b:Landroidx/compose/foundation/contextmenu/j;

    .line 5
    iget v2, p0, Landroidx/compose/foundation/contextmenu/r;->c:I

    .line 7
    check-cast p1, Landroidx/compose/runtime/h0;

    .line 9
    check-cast p2, Ljava/lang/Integer;

    .line 11
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 14
    move-result p2

    .line 15
    invoke-static {v0, v1, v2, p1, p2}, Landroidx/compose/foundation/contextmenu/s;->b(Landroidx/compose/foundation/contextmenu/s;Landroidx/compose/foundation/contextmenu/j;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

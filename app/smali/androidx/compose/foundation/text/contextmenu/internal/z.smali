.class public final synthetic Landroidx/compose/foundation/text/contextmenu/internal/z;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/text/contextmenu/provider/k;

.field public final synthetic b:La0/h;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/text/contextmenu/provider/k;La0/h;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/contextmenu/internal/z;->a:Landroidx/compose/foundation/text/contextmenu/provider/k;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/contextmenu/internal/z;->b:La0/h;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/internal/z;->a:Landroidx/compose/foundation/text/contextmenu/provider/k;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/contextmenu/internal/z;->b:La0/h;

    .line 5
    check-cast p1, Landroidx/compose/runtime/h0;

    .line 7
    check-cast p2, Ljava/lang/Integer;

    .line 9
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 12
    move-result p2

    .line 13
    invoke-static {v0, v1, p1, p2}, Landroidx/compose/foundation/text/contextmenu/internal/k0;->f(Landroidx/compose/foundation/text/contextmenu/provider/k;La0/h;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

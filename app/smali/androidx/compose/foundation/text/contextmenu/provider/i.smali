.class public final synthetic Landroidx/compose/foundation/text/contextmenu/provider/i;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/g0;

.field public final synthetic b:Landroidx/compose/runtime/g6;

.field public final synthetic c:Lkotlin/jvm/functions/Function5;

.field public final synthetic d:Lkotlin/jvm/functions/Function2;

.field public final synthetic e:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/g0;Landroidx/compose/runtime/g6;Lkotlin/jvm/functions/Function5;Lkotlin/jvm/functions/Function2;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/contextmenu/provider/i;->a:Landroidx/compose/ui/g0;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/contextmenu/provider/i;->b:Landroidx/compose/runtime/g6;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/text/contextmenu/provider/i;->c:Lkotlin/jvm/functions/Function5;

    .line 10
    iput-object p4, p0, Landroidx/compose/foundation/text/contextmenu/provider/i;->d:Lkotlin/jvm/functions/Function2;

    .line 12
    iput p5, p0, Landroidx/compose/foundation/text/contextmenu/provider/i;->e:I

    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/provider/i;->a:Landroidx/compose/ui/g0;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/contextmenu/provider/i;->b:Landroidx/compose/runtime/g6;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/text/contextmenu/provider/i;->c:Lkotlin/jvm/functions/Function5;

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/text/contextmenu/provider/i;->d:Lkotlin/jvm/functions/Function2;

    .line 9
    iget v4, p0, Landroidx/compose/foundation/text/contextmenu/provider/i;->e:I

    .line 11
    move-object v5, p1

    .line 12
    check-cast v5, Landroidx/compose/runtime/h0;

    .line 14
    check-cast p2, Ljava/lang/Integer;

    .line 16
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 19
    move-result v6

    .line 20
    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/text/contextmenu/provider/j;->a(Landroidx/compose/ui/g0;Landroidx/compose/runtime/g6;Lkotlin/jvm/functions/Function5;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method

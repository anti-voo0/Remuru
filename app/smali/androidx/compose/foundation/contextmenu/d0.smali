.class public final synthetic Landroidx/compose/foundation/contextmenu/d0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/window/v;

.field public final synthetic b:Lkotlin/jvm/functions/Function0;

.field public final synthetic c:Landroidx/compose/ui/g0;

.field public final synthetic d:Landroidx/compose/foundation/contextmenu/j;

.field public final synthetic e:Lkotlin/jvm/functions/Function1;

.field public final synthetic f:I

.field public final synthetic g:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/foundation/contextmenu/j;Lkotlin/jvm/functions/Function1;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/contextmenu/d0;->a:Landroidx/compose/ui/window/v;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/contextmenu/d0;->b:Lkotlin/jvm/functions/Function0;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/contextmenu/d0;->c:Landroidx/compose/ui/g0;

    .line 10
    iput-object p4, p0, Landroidx/compose/foundation/contextmenu/d0;->d:Landroidx/compose/foundation/contextmenu/j;

    .line 12
    iput-object p5, p0, Landroidx/compose/foundation/contextmenu/d0;->e:Lkotlin/jvm/functions/Function1;

    .line 14
    iput p6, p0, Landroidx/compose/foundation/contextmenu/d0;->f:I

    .line 16
    iput p7, p0, Landroidx/compose/foundation/contextmenu/d0;->g:I

    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/contextmenu/d0;->a:Landroidx/compose/ui/window/v;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/contextmenu/d0;->b:Lkotlin/jvm/functions/Function0;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/contextmenu/d0;->c:Landroidx/compose/ui/g0;

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/contextmenu/d0;->d:Landroidx/compose/foundation/contextmenu/j;

    .line 9
    iget-object v4, p0, Landroidx/compose/foundation/contextmenu/d0;->e:Lkotlin/jvm/functions/Function1;

    .line 11
    iget v5, p0, Landroidx/compose/foundation/contextmenu/d0;->f:I

    .line 13
    iget v6, p0, Landroidx/compose/foundation/contextmenu/d0;->g:I

    .line 15
    move-object v7, p1

    .line 16
    check-cast v7, Landroidx/compose/runtime/h0;

    .line 18
    check-cast p2, Ljava/lang/Integer;

    .line 20
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 23
    move-result v8

    .line 24
    invoke-static/range {v0 .. v8}, Landroidx/compose/foundation/contextmenu/f0;->g(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/foundation/contextmenu/j;Lkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

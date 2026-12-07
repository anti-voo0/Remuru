.class public final synthetic Landroidx/compose/foundation/contextmenu/q;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic a:Lkotlin/jvm/functions/Function2;

.field public final synthetic b:Landroidx/compose/foundation/contextmenu/s;

.field public final synthetic c:Landroidx/compose/ui/g0;

.field public final synthetic d:Z

.field public final synthetic e:Lkotlin/jvm/functions/Function3;

.field public final synthetic f:Lkotlin/jvm/functions/Function0;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/contextmenu/s;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/contextmenu/q;->a:Lkotlin/jvm/functions/Function2;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/contextmenu/q;->b:Landroidx/compose/foundation/contextmenu/s;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/contextmenu/q;->c:Landroidx/compose/ui/g0;

    .line 10
    iput-boolean p4, p0, Landroidx/compose/foundation/contextmenu/q;->d:Z

    .line 12
    iput-object p5, p0, Landroidx/compose/foundation/contextmenu/q;->e:Lkotlin/jvm/functions/Function3;

    .line 14
    iput-object p6, p0, Landroidx/compose/foundation/contextmenu/q;->f:Lkotlin/jvm/functions/Function0;

    .line 16
    return-void
.end method


# virtual methods
.method public final r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/contextmenu/q;->a:Lkotlin/jvm/functions/Function2;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/contextmenu/q;->b:Landroidx/compose/foundation/contextmenu/s;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/contextmenu/q;->c:Landroidx/compose/ui/g0;

    .line 7
    iget-boolean v3, p0, Landroidx/compose/foundation/contextmenu/q;->d:Z

    .line 9
    iget-object v4, p0, Landroidx/compose/foundation/contextmenu/q;->e:Lkotlin/jvm/functions/Function3;

    .line 11
    iget-object v5, p0, Landroidx/compose/foundation/contextmenu/q;->f:Lkotlin/jvm/functions/Function0;

    .line 13
    move-object v6, p1

    .line 14
    check-cast v6, Landroidx/compose/foundation/contextmenu/j;

    .line 16
    move-object v7, p2

    .line 17
    check-cast v7, Landroidx/compose/runtime/h0;

    .line 19
    check-cast p3, Ljava/lang/Integer;

    .line 21
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 24
    move-result v8

    .line 25
    invoke-static/range {v0 .. v8}, Landroidx/compose/foundation/contextmenu/s;->a(Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/contextmenu/s;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/contextmenu/j;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 28
    move-result-object p1

    .line 29
    return-object p1
.end method

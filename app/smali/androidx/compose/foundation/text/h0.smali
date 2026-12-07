.class public final synthetic Landroidx/compose/foundation/text/h0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lkotlin/jvm/functions/Function1;

.field public final synthetic b:Landroidx/compose/runtime/e5;

.field public final synthetic c:Landroidx/compose/runtime/e5;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/e5;Landroidx/compose/runtime/e5;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/h0;->a:Lkotlin/jvm/functions/Function1;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/h0;->b:Landroidx/compose/runtime/e5;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/text/h0;->c:Landroidx/compose/runtime/e5;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/h0;->a:Lkotlin/jvm/functions/Function1;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/h0;->b:Landroidx/compose/runtime/e5;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/text/h0;->c:Landroidx/compose/runtime/e5;

    .line 7
    check-cast p1, Landroidx/compose/ui/text/input/y0;

    .line 9
    invoke-static {v0, v1, v2, p1}, Landroidx/compose/foundation/text/b1;->x(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/e5;Landroidx/compose/runtime/e5;Landroidx/compose/ui/text/input/y0;)Lkotlin/Unit;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

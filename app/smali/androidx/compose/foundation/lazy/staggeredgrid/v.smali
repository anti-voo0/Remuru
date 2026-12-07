.class public final synthetic Landroidx/compose/foundation/lazy/staggeredgrid/v;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/compose/runtime/d9;

.field public final synthetic b:Landroidx/compose/foundation/lazy/staggeredgrid/a1;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/runtime/d9;Landroidx/compose/foundation/lazy/staggeredgrid/a1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/v;->a:Landroidx/compose/runtime/d9;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/lazy/staggeredgrid/v;->b:Landroidx/compose/foundation/lazy/staggeredgrid/a1;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/v;->a:Landroidx/compose/runtime/d9;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/v;->b:Landroidx/compose/foundation/lazy/staggeredgrid/a1;

    .line 5
    invoke-static {v0, v1}, Landroidx/compose/foundation/lazy/staggeredgrid/w;->a(Landroidx/compose/runtime/d9;Landroidx/compose/foundation/lazy/staggeredgrid/a1;)Landroidx/compose/foundation/lazy/staggeredgrid/t;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

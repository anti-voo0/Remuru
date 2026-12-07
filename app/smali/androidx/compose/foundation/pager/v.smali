.class public final synthetic Landroidx/compose/foundation/pager/v;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lkotlin/jvm/functions/Function2;

.field public final synthetic b:Landroidx/compose/foundation/pager/w;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/pager/w;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/pager/v;->a:Lkotlin/jvm/functions/Function2;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/pager/v;->b:Landroidx/compose/foundation/pager/w;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/v;->a:Lkotlin/jvm/functions/Function2;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/pager/v;->b:Landroidx/compose/foundation/pager/w;

    .line 5
    check-cast p1, Landroidx/compose/foundation/lazy/layout/t1$c;

    .line 7
    invoke-static {v0, v1, p1}, Landroidx/compose/foundation/pager/w;->p(Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/pager/w;Landroidx/compose/foundation/lazy/layout/t1$c;)Lkotlin/Unit;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

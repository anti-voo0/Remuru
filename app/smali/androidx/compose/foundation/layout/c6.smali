.class public final synthetic Landroidx/compose/foundation/layout/c6;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/layout/h6;

.field public final synthetic b:Landroidx/compose/foundation/layout/x8;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/layout/h6;Landroidx/compose/foundation/layout/x8;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/layout/c6;->a:Landroidx/compose/foundation/layout/h6;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/layout/c6;->b:Landroidx/compose/foundation/layout/x8;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/c6;->a:Landroidx/compose/foundation/layout/h6;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/layout/c6;->b:Landroidx/compose/foundation/layout/x8;

    .line 5
    check-cast p1, Landroidx/compose/ui/layout/t2$a;

    .line 7
    invoke-static {v0, v1, p1}, Landroidx/compose/foundation/layout/d6;->f(Landroidx/compose/foundation/layout/h6;Landroidx/compose/foundation/layout/x8;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

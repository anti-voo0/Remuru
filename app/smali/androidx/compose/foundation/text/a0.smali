.class public final synthetic Landroidx/compose/foundation/text/a0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/text/input/internal/d7;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/text/input/internal/d7;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/a0;->a:Landroidx/compose/foundation/text/input/internal/d7;

    .line 6
    return-void
.end method


# virtual methods
.method public final r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/a0;->a:Landroidx/compose/foundation/text/input/internal/d7;

    .line 3
    check-cast p1, Landroidx/compose/ui/layout/h1;

    .line 5
    check-cast p2, Landroidx/compose/ui/layout/e1;

    .line 7
    check-cast p3, Landroidx/compose/ui/unit/c;

    .line 9
    invoke-static {v0, p1, p2, p3}, Landroidx/compose/foundation/text/b1;->e(Landroidx/compose/foundation/text/input/internal/d7;Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;Landroidx/compose/ui/unit/c;)Landroidx/compose/ui/layout/g1;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

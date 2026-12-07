.class public final synthetic Landroidx/compose/foundation/layout/a5;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/layout/n3;

.field public final synthetic b:Landroidx/compose/foundation/layout/d5;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/layout/n3;Landroidx/compose/foundation/layout/d5;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/layout/a5;->a:Landroidx/compose/ui/layout/n3;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/layout/a5;->b:Landroidx/compose/foundation/layout/d5;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/a5;->a:Landroidx/compose/ui/layout/n3;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/layout/a5;->b:Landroidx/compose/foundation/layout/d5;

    .line 5
    check-cast p1, Ljava/lang/Integer;

    .line 7
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 10
    move-result p1

    .line 11
    check-cast p2, Landroidx/compose/foundation/layout/u4;

    .line 13
    invoke-static {v0, v1, p1, p2}, Landroidx/compose/foundation/layout/d5;->b(Landroidx/compose/ui/layout/n3;Landroidx/compose/foundation/layout/d5;ILandroidx/compose/foundation/layout/u4;)Ljava/util/List;

    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

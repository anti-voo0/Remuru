.class public final synthetic Landroidx/compose/foundation/text/a8;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/text/h8;

.field public final synthetic b:Z

.field public final synthetic c:Landroidx/compose/foundation/f5;

.field public final synthetic d:Landroidx/compose/foundation/interaction/j;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/text/h8;ZLandroidx/compose/foundation/f5;Landroidx/compose/foundation/interaction/j;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/a8;->a:Landroidx/compose/foundation/text/h8;

    .line 6
    iput-boolean p2, p0, Landroidx/compose/foundation/text/a8;->b:Z

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/text/a8;->c:Landroidx/compose/foundation/f5;

    .line 10
    iput-object p4, p0, Landroidx/compose/foundation/text/a8;->d:Landroidx/compose/foundation/interaction/j;

    .line 12
    return-void
.end method


# virtual methods
.method public final r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/a8;->a:Landroidx/compose/foundation/text/h8;

    .line 3
    iget-boolean v1, p0, Landroidx/compose/foundation/text/a8;->b:Z

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/text/a8;->c:Landroidx/compose/foundation/f5;

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/text/a8;->d:Landroidx/compose/foundation/interaction/j;

    .line 9
    move-object v4, p1

    .line 10
    check-cast v4, Landroidx/compose/ui/g0;

    .line 12
    move-object v5, p2

    .line 13
    check-cast v5, Landroidx/compose/runtime/h0;

    .line 15
    check-cast p3, Ljava/lang/Integer;

    .line 17
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 20
    move-result v6

    .line 21
    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/text/b8;->b(Landroidx/compose/foundation/text/h8;ZLandroidx/compose/foundation/f5;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;

    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method

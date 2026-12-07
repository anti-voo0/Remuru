.class public final synthetic Landroidx/compose/foundation/text/selection/z4;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Landroidx/compose/ui/text/style/k;

.field public final synthetic c:Landroidx/compose/foundation/text/selection/s4;

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(ZLandroidx/compose/ui/text/style/k;Landroidx/compose/foundation/text/selection/s4;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Landroidx/compose/foundation/text/selection/z4;->a:Z

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/selection/z4;->b:Landroidx/compose/ui/text/style/k;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/text/selection/z4;->c:Landroidx/compose/foundation/text/selection/s4;

    .line 10
    iput p4, p0, Landroidx/compose/foundation/text/selection/z4;->d:I

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/text/selection/z4;->a:Z

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/selection/z4;->b:Landroidx/compose/ui/text/style/k;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/text/selection/z4;->c:Landroidx/compose/foundation/text/selection/s4;

    .line 7
    iget v3, p0, Landroidx/compose/foundation/text/selection/z4;->d:I

    .line 9
    move-object v4, p1

    .line 10
    check-cast v4, Landroidx/compose/runtime/h0;

    .line 12
    check-cast p2, Ljava/lang/Integer;

    .line 14
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 17
    move-result v5

    .line 18
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/text/selection/f5;->c(ZLandroidx/compose/ui/text/style/k;Landroidx/compose/foundation/text/selection/s4;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

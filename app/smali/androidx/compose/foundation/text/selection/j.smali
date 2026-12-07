.class public final synthetic Landroidx/compose/foundation/text/selection/j;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lkotlin/jvm/functions/Function0;

.field public final synthetic b:Z

.field public final synthetic c:Landroidx/compose/ui/graphics/l3;

.field public final synthetic d:Landroidx/compose/ui/graphics/i2;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function0;ZLandroidx/compose/ui/graphics/l3;Landroidx/compose/ui/graphics/i2;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/j;->a:Lkotlin/jvm/functions/Function0;

    .line 6
    iput-boolean p2, p0, Landroidx/compose/foundation/text/selection/j;->b:Z

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/text/selection/j;->c:Landroidx/compose/ui/graphics/l3;

    .line 10
    iput-object p4, p0, Landroidx/compose/foundation/text/selection/j;->d:Landroidx/compose/ui/graphics/i2;

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/j;->a:Lkotlin/jvm/functions/Function0;

    .line 3
    iget-boolean v1, p0, Landroidx/compose/foundation/text/selection/j;->b:Z

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/text/selection/j;->c:Landroidx/compose/ui/graphics/l3;

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/text/selection/j;->d:Landroidx/compose/ui/graphics/i2;

    .line 9
    check-cast p1, Landroidx/compose/ui/graphics/drawscope/c;

    .line 11
    invoke-static {v0, v1, v2, v3, p1}, Landroidx/compose/foundation/text/selection/l;->e(Lkotlin/jvm/functions/Function0;ZLandroidx/compose/ui/graphics/l3;Landroidx/compose/ui/graphics/i2;Landroidx/compose/ui/graphics/drawscope/c;)Lkotlin/Unit;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

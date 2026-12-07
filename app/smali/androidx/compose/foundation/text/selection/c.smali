.class public final synthetic Landroidx/compose/foundation/text/selection/c;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/text/selection/a0;

.field public final synthetic b:Z

.field public final synthetic c:Z


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/text/selection/a0;ZZ)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/c;->a:Landroidx/compose/foundation/text/selection/a0;

    .line 6
    iput-boolean p2, p0, Landroidx/compose/foundation/text/selection/c;->b:Z

    .line 8
    iput-boolean p3, p0, Landroidx/compose/foundation/text/selection/c;->c:Z

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/c;->a:Landroidx/compose/foundation/text/selection/a0;

    .line 3
    iget-boolean v1, p0, Landroidx/compose/foundation/text/selection/c;->b:Z

    .line 5
    iget-boolean v2, p0, Landroidx/compose/foundation/text/selection/c;->c:Z

    .line 7
    check-cast p1, Landroidx/compose/ui/semantics/k0;

    .line 9
    invoke-static {v0, v1, v2, p1}, Landroidx/compose/foundation/text/selection/l;->h(Landroidx/compose/foundation/text/selection/a0;ZZLandroidx/compose/ui/semantics/k0;)Lkotlin/Unit;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

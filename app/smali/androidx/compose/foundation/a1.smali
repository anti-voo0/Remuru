.class public final synthetic Landroidx/compose/foundation/a1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/graphics/x1;

.field public final synthetic b:J

.field public final synthetic c:J

.field public final synthetic d:Landroidx/compose/ui/graphics/drawscope/i;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/graphics/x1;JJLandroidx/compose/ui/graphics/drawscope/i;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/a1;->a:Landroidx/compose/ui/graphics/x1;

    .line 6
    iput-wide p2, p0, Landroidx/compose/foundation/a1;->b:J

    .line 8
    iput-wide p4, p0, Landroidx/compose/foundation/a1;->c:J

    .line 10
    iput-object p6, p0, Landroidx/compose/foundation/a1;->d:Landroidx/compose/ui/graphics/drawscope/i;

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/a1;->a:Landroidx/compose/ui/graphics/x1;

    .line 3
    iget-wide v1, p0, Landroidx/compose/foundation/a1;->b:J

    .line 5
    iget-wide v3, p0, Landroidx/compose/foundation/a1;->c:J

    .line 7
    iget-object v5, p0, Landroidx/compose/foundation/a1;->d:Landroidx/compose/ui/graphics/drawscope/i;

    .line 9
    move-object v6, p1

    .line 10
    check-cast v6, Landroidx/compose/ui/graphics/drawscope/c;

    .line 12
    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/c1;->a(Landroidx/compose/ui/graphics/x1;JJLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/drawscope/c;)Lkotlin/Unit;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

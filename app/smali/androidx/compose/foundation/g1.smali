.class public final synthetic Landroidx/compose/foundation/g1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lo0/j;

.field public final synthetic b:Lkotlin/jvm/internal/Ref$ObjectRef;

.field public final synthetic c:J

.field public final synthetic d:Landroidx/compose/ui/graphics/i2;


# direct methods
.method public synthetic constructor <init>(Lo0/j;Lkotlin/jvm/internal/Ref$ObjectRef;JLandroidx/compose/ui/graphics/i2;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/g1;->a:Lo0/j;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/g1;->b:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 8
    iput-wide p3, p0, Landroidx/compose/foundation/g1;->c:J

    .line 10
    iput-object p5, p0, Landroidx/compose/foundation/g1;->d:Landroidx/compose/ui/graphics/i2;

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/g1;->a:Lo0/j;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/g1;->b:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 5
    iget-wide v2, p0, Landroidx/compose/foundation/g1;->c:J

    .line 7
    iget-object v4, p0, Landroidx/compose/foundation/g1;->d:Landroidx/compose/ui/graphics/i2;

    .line 9
    move-object v5, p1

    .line 10
    check-cast v5, Landroidx/compose/ui/graphics/drawscope/c;

    .line 12
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/i1;->tc(Lo0/j;Lkotlin/jvm/internal/Ref$ObjectRef;JLandroidx/compose/ui/graphics/i2;Landroidx/compose/ui/graphics/drawscope/c;)Lkotlin/Unit;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

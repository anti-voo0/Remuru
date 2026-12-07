.class public final synthetic Landroidx/compose/foundation/text/s6;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/text/input/internal/d1;

.field public final synthetic b:Landroidx/compose/ui/text/input/m0;

.field public final synthetic c:Landroidx/compose/ui/text/input/y0;

.field public final synthetic d:Landroidx/compose/foundation/text/s5;

.field public final synthetic e:Landroidx/compose/ui/graphics/x1;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/text/input/internal/d1;Landroidx/compose/ui/text/input/m0;Landroidx/compose/ui/text/input/y0;Landroidx/compose/foundation/text/s5;Landroidx/compose/ui/graphics/x1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/s6;->a:Landroidx/compose/foundation/text/input/internal/d1;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/s6;->b:Landroidx/compose/ui/text/input/m0;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/text/s6;->c:Landroidx/compose/ui/text/input/y0;

    .line 10
    iput-object p4, p0, Landroidx/compose/foundation/text/s6;->d:Landroidx/compose/foundation/text/s5;

    .line 12
    iput-object p5, p0, Landroidx/compose/foundation/text/s6;->e:Landroidx/compose/ui/graphics/x1;

    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/s6;->a:Landroidx/compose/foundation/text/input/internal/d1;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/s6;->b:Landroidx/compose/ui/text/input/m0;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/text/s6;->c:Landroidx/compose/ui/text/input/y0;

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/text/s6;->d:Landroidx/compose/foundation/text/s5;

    .line 9
    iget-object v4, p0, Landroidx/compose/foundation/text/s6;->e:Landroidx/compose/ui/graphics/x1;

    .line 11
    move-object v5, p1

    .line 12
    check-cast v5, Landroidx/compose/ui/graphics/drawscope/c;

    .line 14
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/text/u6;->a(Landroidx/compose/foundation/text/input/internal/d1;Landroidx/compose/ui/text/input/m0;Landroidx/compose/ui/text/input/y0;Landroidx/compose/foundation/text/s5;Landroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/drawscope/c;)Lkotlin/Unit;

    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

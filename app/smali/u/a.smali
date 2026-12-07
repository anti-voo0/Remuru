.class public final synthetic Lu/a;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lo0/j;

.field public final synthetic b:Landroidx/compose/ui/graphics/y3$a;

.field public final synthetic c:Landroidx/compose/ui/graphics/x1;

.field public final synthetic d:F

.field public final synthetic e:Landroidx/compose/ui/graphics/d4;


# direct methods
.method public synthetic constructor <init>(Lo0/j;Landroidx/compose/ui/graphics/y3$a;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/d4;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lu/a;->a:Lo0/j;

    .line 6
    iput-object p2, p0, Lu/a;->b:Landroidx/compose/ui/graphics/y3$a;

    .line 8
    iput-object p3, p0, Lu/a;->c:Landroidx/compose/ui/graphics/x1;

    .line 10
    iput p4, p0, Lu/a;->d:F

    .line 12
    iput-object p5, p0, Lu/a;->e:Landroidx/compose/ui/graphics/d4;

    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Lu/a;->a:Lo0/j;

    .line 3
    iget-object v1, p0, Lu/a;->b:Landroidx/compose/ui/graphics/y3$a;

    .line 5
    iget-object v2, p0, Lu/a;->c:Landroidx/compose/ui/graphics/x1;

    .line 7
    iget v3, p0, Lu/a;->d:F

    .line 9
    iget-object v4, p0, Lu/a;->e:Landroidx/compose/ui/graphics/d4;

    .line 11
    move-object v5, p1

    .line 12
    check-cast v5, Landroidx/compose/ui/graphics/drawscope/f;

    .line 14
    invoke-static/range {v0 .. v5}, Lu/f;->c(Lo0/j;Landroidx/compose/ui/graphics/y3$a;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;

    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

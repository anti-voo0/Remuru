.class public final synthetic Lu/d;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lu/f;

.field public final synthetic b:Lo0/j;

.field public final synthetic c:Landroidx/compose/ui/graphics/x1;


# direct methods
.method public synthetic constructor <init>(Lu/f;Lo0/j;Landroidx/compose/ui/graphics/x1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lu/d;->a:Lu/f;

    .line 6
    iput-object p2, p0, Lu/d;->b:Lo0/j;

    .line 8
    iput-object p3, p0, Lu/d;->c:Landroidx/compose/ui/graphics/x1;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lu/d;->a:Lu/f;

    .line 3
    iget-object v1, p0, Lu/d;->b:Lo0/j;

    .line 5
    iget-object v2, p0, Lu/d;->c:Landroidx/compose/ui/graphics/x1;

    .line 7
    check-cast p1, Landroidx/compose/ui/graphics/drawscope/f;

    .line 9
    invoke-static {v0, v1, v2, p1}, Lu/f;->b(Lu/f;Lo0/j;Landroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

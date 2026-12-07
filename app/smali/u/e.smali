.class public final synthetic Lu/e;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lu/f;

.field public final synthetic b:F

.field public final synthetic c:Landroidx/compose/ui/graphics/y3$a;

.field public final synthetic d:Landroidx/compose/ui/graphics/x1;

.field public final synthetic e:Lkotlin/jvm/functions/Function0;

.field public final synthetic f:Lo0/j;

.field public final synthetic g:J

.field public final synthetic h:Landroidx/compose/ui/graphics/d4;


# direct methods
.method public synthetic constructor <init>(Lu/f;FLandroidx/compose/ui/graphics/y3$a;Landroidx/compose/ui/graphics/x1;Lkotlin/jvm/functions/Function0;Lo0/j;JLandroidx/compose/ui/graphics/d4;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lu/e;->a:Lu/f;

    .line 6
    iput p2, p0, Lu/e;->b:F

    .line 8
    iput-object p3, p0, Lu/e;->c:Landroidx/compose/ui/graphics/y3$a;

    .line 10
    iput-object p4, p0, Lu/e;->d:Landroidx/compose/ui/graphics/x1;

    .line 12
    iput-object p5, p0, Lu/e;->e:Lkotlin/jvm/functions/Function0;

    .line 14
    iput-object p6, p0, Lu/e;->f:Lo0/j;

    .line 16
    iput-wide p7, p0, Lu/e;->g:J

    .line 18
    iput-object p9, p0, Lu/e;->h:Landroidx/compose/ui/graphics/d4;

    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Lu/e;->a:Lu/f;

    .line 3
    iget v1, p0, Lu/e;->b:F

    .line 5
    iget-object v2, p0, Lu/e;->c:Landroidx/compose/ui/graphics/y3$a;

    .line 7
    iget-object v3, p0, Lu/e;->d:Landroidx/compose/ui/graphics/x1;

    .line 9
    iget-object v4, p0, Lu/e;->e:Lkotlin/jvm/functions/Function0;

    .line 11
    iget-object v5, p0, Lu/e;->f:Lo0/j;

    .line 13
    iget-wide v6, p0, Lu/e;->g:J

    .line 15
    iget-object v8, p0, Lu/e;->h:Landroidx/compose/ui/graphics/d4;

    .line 17
    move-object v9, p1

    .line 18
    check-cast v9, Landroidx/compose/ui/graphics/drawscope/f;

    .line 20
    invoke-static/range {v0 .. v9}, Lu/f;->d(Lu/f;FLandroidx/compose/ui/graphics/y3$a;Landroidx/compose/ui/graphics/x1;Lkotlin/jvm/functions/Function0;Lo0/j;JLandroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;

    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method

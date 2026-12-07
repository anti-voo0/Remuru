.class public final synthetic Landroidx/compose/foundation/d1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Landroidx/compose/ui/graphics/x1;

.field public final synthetic c:J

.field public final synthetic d:F

.field public final synthetic e:F

.field public final synthetic f:J

.field public final synthetic g:J

.field public final synthetic h:Landroidx/compose/ui/graphics/drawscope/n;


# direct methods
.method public synthetic constructor <init>(ZLandroidx/compose/ui/graphics/x1;JFFJJLandroidx/compose/ui/graphics/drawscope/n;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Landroidx/compose/foundation/d1;->a:Z

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/d1;->b:Landroidx/compose/ui/graphics/x1;

    .line 8
    iput-wide p3, p0, Landroidx/compose/foundation/d1;->c:J

    .line 10
    iput p5, p0, Landroidx/compose/foundation/d1;->d:F

    .line 12
    iput p6, p0, Landroidx/compose/foundation/d1;->e:F

    .line 14
    iput-wide p7, p0, Landroidx/compose/foundation/d1;->f:J

    .line 16
    iput-wide p9, p0, Landroidx/compose/foundation/d1;->g:J

    .line 18
    iput-object p11, p0, Landroidx/compose/foundation/d1;->h:Landroidx/compose/ui/graphics/drawscope/n;

    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/d1;->a:Z

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/d1;->b:Landroidx/compose/ui/graphics/x1;

    .line 5
    iget-wide v2, p0, Landroidx/compose/foundation/d1;->c:J

    .line 7
    iget v4, p0, Landroidx/compose/foundation/d1;->d:F

    .line 9
    iget v5, p0, Landroidx/compose/foundation/d1;->e:F

    .line 11
    iget-wide v6, p0, Landroidx/compose/foundation/d1;->f:J

    .line 13
    iget-wide v8, p0, Landroidx/compose/foundation/d1;->g:J

    .line 15
    iget-object v10, p0, Landroidx/compose/foundation/d1;->h:Landroidx/compose/ui/graphics/drawscope/n;

    .line 17
    move-object v11, p1

    .line 18
    check-cast v11, Landroidx/compose/ui/graphics/drawscope/c;

    .line 20
    invoke-static/range {v0 .. v11}, Landroidx/compose/foundation/i1;->uc(ZLandroidx/compose/ui/graphics/x1;JFFJJLandroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/graphics/drawscope/c;)Lkotlin/Unit;

    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method

.class public final synthetic Landroidx/compose/foundation/text/selection/e;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/text/selection/a0;

.field public final synthetic b:Z

.field public final synthetic c:Landroidx/compose/ui/text/style/k;

.field public final synthetic d:Z

.field public final synthetic e:J

.field public final synthetic f:F

.field public final synthetic g:Landroidx/compose/ui/g0;

.field public final synthetic h:I

.field public final synthetic i:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/text/selection/a0;ZLandroidx/compose/ui/text/style/k;ZJFLandroidx/compose/ui/g0;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/e;->a:Landroidx/compose/foundation/text/selection/a0;

    .line 6
    iput-boolean p2, p0, Landroidx/compose/foundation/text/selection/e;->b:Z

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/text/selection/e;->c:Landroidx/compose/ui/text/style/k;

    .line 10
    iput-boolean p4, p0, Landroidx/compose/foundation/text/selection/e;->d:Z

    .line 12
    iput-wide p5, p0, Landroidx/compose/foundation/text/selection/e;->e:J

    .line 14
    iput p7, p0, Landroidx/compose/foundation/text/selection/e;->f:F

    .line 16
    iput-object p8, p0, Landroidx/compose/foundation/text/selection/e;->g:Landroidx/compose/ui/g0;

    .line 18
    iput p9, p0, Landroidx/compose/foundation/text/selection/e;->h:I

    .line 20
    iput p10, p0, Landroidx/compose/foundation/text/selection/e;->i:I

    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e;->a:Landroidx/compose/foundation/text/selection/a0;

    .line 3
    iget-boolean v1, p0, Landroidx/compose/foundation/text/selection/e;->b:Z

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/text/selection/e;->c:Landroidx/compose/ui/text/style/k;

    .line 7
    iget-boolean v3, p0, Landroidx/compose/foundation/text/selection/e;->d:Z

    .line 9
    iget-wide v4, p0, Landroidx/compose/foundation/text/selection/e;->e:J

    .line 11
    iget v6, p0, Landroidx/compose/foundation/text/selection/e;->f:F

    .line 13
    iget-object v7, p0, Landroidx/compose/foundation/text/selection/e;->g:Landroidx/compose/ui/g0;

    .line 15
    iget v8, p0, Landroidx/compose/foundation/text/selection/e;->h:I

    .line 17
    iget v9, p0, Landroidx/compose/foundation/text/selection/e;->i:I

    .line 19
    move-object v10, p1

    .line 20
    check-cast v10, Landroidx/compose/runtime/h0;

    .line 22
    check-cast p2, Ljava/lang/Integer;

    .line 24
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 27
    move-result v11

    .line 28
    invoke-static/range {v0 .. v11}, Landroidx/compose/foundation/text/selection/l;->g(Landroidx/compose/foundation/text/selection/a0;ZLandroidx/compose/ui/text/style/k;ZJFLandroidx/compose/ui/g0;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 31
    move-result-object p1

    .line 32
    return-object p1
.end method

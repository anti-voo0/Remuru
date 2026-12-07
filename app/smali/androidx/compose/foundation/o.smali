.class public final synthetic Landroidx/compose/foundation/o;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:Z

.field public final synthetic c:I

.field public final synthetic d:Z


# direct methods
.method public synthetic constructor <init>(JZIZ)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-wide p1, p0, Landroidx/compose/foundation/o;->a:J

    .line 6
    iput-boolean p3, p0, Landroidx/compose/foundation/o;->b:Z

    .line 8
    iput p4, p0, Landroidx/compose/foundation/o;->c:I

    .line 10
    iput-boolean p5, p0, Landroidx/compose/foundation/o;->d:Z

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/o;->a:J

    .line 3
    iget-boolean v2, p0, Landroidx/compose/foundation/o;->b:Z

    .line 5
    iget v3, p0, Landroidx/compose/foundation/o;->c:I

    .line 7
    iget-boolean v4, p0, Landroidx/compose/foundation/o;->d:Z

    .line 9
    move-object v5, p1

    .line 10
    check-cast v5, Landroid/view/SurfaceView;

    .line 12
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/u;->g(JZIZLandroid/view/SurfaceView;)Lkotlin/Unit;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

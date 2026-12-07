.class public final synthetic Landroidx/compose/foundation/s;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:Landroidx/compose/foundation/i;

.field public final synthetic c:Lkotlin/jvm/functions/Function1;

.field public final synthetic d:Z

.field public final synthetic e:[F


# direct methods
.method public synthetic constructor <init>(JLandroidx/compose/foundation/i;Lkotlin/jvm/functions/Function1;Z[F)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-wide p1, p0, Landroidx/compose/foundation/s;->a:J

    .line 6
    iput-object p3, p0, Landroidx/compose/foundation/s;->b:Landroidx/compose/foundation/i;

    .line 8
    iput-object p4, p0, Landroidx/compose/foundation/s;->c:Lkotlin/jvm/functions/Function1;

    .line 10
    iput-boolean p5, p0, Landroidx/compose/foundation/s;->d:Z

    .line 12
    iput-object p6, p0, Landroidx/compose/foundation/s;->e:[F

    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/s;->a:J

    .line 3
    iget-object v2, p0, Landroidx/compose/foundation/s;->b:Landroidx/compose/foundation/i;

    .line 5
    iget-object v3, p0, Landroidx/compose/foundation/s;->c:Lkotlin/jvm/functions/Function1;

    .line 7
    iget-boolean v4, p0, Landroidx/compose/foundation/s;->d:Z

    .line 9
    iget-object v5, p0, Landroidx/compose/foundation/s;->e:[F

    .line 11
    move-object v6, p1

    .line 12
    check-cast v6, Landroid/view/TextureView;

    .line 14
    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/u;->h(JLandroidx/compose/foundation/i;Lkotlin/jvm/functions/Function1;Z[FLandroid/view/TextureView;)Lkotlin/Unit;

    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

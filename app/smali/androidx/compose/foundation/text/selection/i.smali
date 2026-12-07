.class public final synthetic Landroidx/compose/foundation/text/selection/i;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:Lkotlin/jvm/functions/Function0;

.field public final synthetic c:Z


# direct methods
.method public synthetic constructor <init>(JLkotlin/jvm/functions/Function0;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-wide p1, p0, Landroidx/compose/foundation/text/selection/i;->a:J

    .line 6
    iput-object p3, p0, Landroidx/compose/foundation/text/selection/i;->b:Lkotlin/jvm/functions/Function0;

    .line 8
    iput-boolean p4, p0, Landroidx/compose/foundation/text/selection/i;->c:Z

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/text/selection/i;->a:J

    .line 3
    iget-object v2, p0, Landroidx/compose/foundation/text/selection/i;->b:Lkotlin/jvm/functions/Function0;

    .line 5
    iget-boolean v3, p0, Landroidx/compose/foundation/text/selection/i;->c:Z

    .line 7
    check-cast p1, Landroidx/compose/ui/draw/k;

    .line 9
    invoke-static {v0, v1, v2, v3, p1}, Landroidx/compose/foundation/text/selection/l;->k(JLkotlin/jvm/functions/Function0;ZLandroidx/compose/ui/draw/k;)Landroidx/compose/ui/draw/r;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

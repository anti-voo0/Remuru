.class public final synthetic Landroidx/compose/foundation/text/selection/e1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/text/selection/u0;

.field public final synthetic b:I

.field public final synthetic c:I

.field public final synthetic d:Landroidx/compose/foundation/text/selection/f2;

.field public final synthetic e:Lkotlin/Lazy;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/text/selection/u0;IILandroidx/compose/foundation/text/selection/f2;Lkotlin/Lazy;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/e1;->a:Landroidx/compose/foundation/text/selection/u0;

    .line 6
    iput p2, p0, Landroidx/compose/foundation/text/selection/e1;->b:I

    .line 8
    iput p3, p0, Landroidx/compose/foundation/text/selection/e1;->c:I

    .line 10
    iput-object p4, p0, Landroidx/compose/foundation/text/selection/e1;->d:Landroidx/compose/foundation/text/selection/f2;

    .line 12
    iput-object p5, p0, Landroidx/compose/foundation/text/selection/e1;->e:Lkotlin/Lazy;

    .line 14
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e1;->a:Landroidx/compose/foundation/text/selection/u0;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/text/selection/e1;->b:I

    .line 5
    iget v2, p0, Landroidx/compose/foundation/text/selection/e1;->c:I

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/text/selection/e1;->d:Landroidx/compose/foundation/text/selection/f2;

    .line 9
    iget-object v4, p0, Landroidx/compose/foundation/text/selection/e1;->e:Lkotlin/Lazy;

    .line 11
    invoke-static {v0, v1, v2, v3, v4}, Landroidx/compose/foundation/text/selection/f1;->b(Landroidx/compose/foundation/text/selection/u0;IILandroidx/compose/foundation/text/selection/f2;Lkotlin/Lazy;)Landroidx/compose/foundation/text/selection/w0$a;

    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

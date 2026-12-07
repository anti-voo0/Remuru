.class public final synthetic Landroidx/compose/foundation/text/input/internal/selection/y;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lkotlin/jvm/internal/Ref$LongRef;

.field public final synthetic b:Landroidx/compose/foundation/text/input/internal/selection/a0;

.field public final synthetic c:Z

.field public final synthetic d:Landroidx/compose/foundation/text/m4;

.field public final synthetic e:Lkotlin/jvm/internal/Ref$LongRef;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/text/input/internal/selection/a0;ZLandroidx/compose/foundation/text/m4;Lkotlin/jvm/internal/Ref$LongRef;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/y;->a:Lkotlin/jvm/internal/Ref$LongRef;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/input/internal/selection/y;->b:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 8
    iput-boolean p3, p0, Landroidx/compose/foundation/text/input/internal/selection/y;->c:Z

    .line 10
    iput-object p4, p0, Landroidx/compose/foundation/text/input/internal/selection/y;->d:Landroidx/compose/foundation/text/m4;

    .line 12
    iput-object p5, p0, Landroidx/compose/foundation/text/input/internal/selection/y;->e:Lkotlin/jvm/internal/Ref$LongRef;

    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/y;->a:Lkotlin/jvm/internal/Ref$LongRef;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/y;->b:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 5
    iget-boolean v2, p0, Landroidx/compose/foundation/text/input/internal/selection/y;->c:Z

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/text/input/internal/selection/y;->d:Landroidx/compose/foundation/text/m4;

    .line 9
    iget-object v4, p0, Landroidx/compose/foundation/text/input/internal/selection/y;->e:Lkotlin/jvm/internal/Ref$LongRef;

    .line 11
    move-object v5, p1

    .line 12
    check-cast v5, Lo0/g;

    .line 14
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/text/input/internal/selection/a0;->i(Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/text/input/internal/selection/a0;ZLandroidx/compose/foundation/text/m4;Lkotlin/jvm/internal/Ref$LongRef;Lo0/g;)Lkotlin/Unit;

    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

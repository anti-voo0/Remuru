.class public final synthetic Landroidx/compose/foundation/text/s3;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/text/selection/s4;

.field public final synthetic b:Landroidx/compose/foundation/text/s5;

.field public final synthetic c:Z

.field public final synthetic d:Z

.field public final synthetic e:Lkotlin/jvm/functions/Function1;

.field public final synthetic f:Landroidx/compose/ui/text/input/y0;

.field public final synthetic g:Landroidx/compose/ui/text/input/m0;

.field public final synthetic h:Landroidx/compose/ui/unit/e;

.field public final synthetic i:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/foundation/text/s5;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/input/y0;Landroidx/compose/ui/text/input/m0;Landroidx/compose/ui/unit/e;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/s3;->a:Landroidx/compose/foundation/text/selection/s4;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/s3;->b:Landroidx/compose/foundation/text/s5;

    .line 8
    iput-boolean p3, p0, Landroidx/compose/foundation/text/s3;->c:Z

    .line 10
    iput-boolean p4, p0, Landroidx/compose/foundation/text/s3;->d:Z

    .line 12
    iput-object p5, p0, Landroidx/compose/foundation/text/s3;->e:Lkotlin/jvm/functions/Function1;

    .line 14
    iput-object p6, p0, Landroidx/compose/foundation/text/s3;->f:Landroidx/compose/ui/text/input/y0;

    .line 16
    iput-object p7, p0, Landroidx/compose/foundation/text/s3;->g:Landroidx/compose/ui/text/input/m0;

    .line 18
    iput-object p8, p0, Landroidx/compose/foundation/text/s3;->h:Landroidx/compose/ui/unit/e;

    .line 20
    iput p9, p0, Landroidx/compose/foundation/text/s3;->i:I

    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/s3;->a:Landroidx/compose/foundation/text/selection/s4;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/s3;->b:Landroidx/compose/foundation/text/s5;

    .line 5
    iget-boolean v2, p0, Landroidx/compose/foundation/text/s3;->c:Z

    .line 7
    iget-boolean v3, p0, Landroidx/compose/foundation/text/s3;->d:Z

    .line 9
    iget-object v4, p0, Landroidx/compose/foundation/text/s3;->e:Lkotlin/jvm/functions/Function1;

    .line 11
    iget-object v5, p0, Landroidx/compose/foundation/text/s3;->f:Landroidx/compose/ui/text/input/y0;

    .line 13
    iget-object v6, p0, Landroidx/compose/foundation/text/s3;->g:Landroidx/compose/ui/text/input/m0;

    .line 15
    iget-object v7, p0, Landroidx/compose/foundation/text/s3;->h:Landroidx/compose/ui/unit/e;

    .line 17
    iget v8, p0, Landroidx/compose/foundation/text/s3;->i:I

    .line 19
    move-object v9, p1

    .line 20
    check-cast v9, Landroidx/compose/runtime/h0;

    .line 22
    check-cast p2, Ljava/lang/Integer;

    .line 24
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 27
    move-result v10

    .line 28
    invoke-static/range {v0 .. v10}, Landroidx/compose/foundation/text/f4;->e(Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/foundation/text/s5;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/input/y0;Landroidx/compose/ui/text/input/m0;Landroidx/compose/ui/unit/e;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 31
    move-result-object p1

    .line 32
    return-object p1
.end method

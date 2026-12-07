.class public final synthetic Landroidx/compose/foundation/t;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/g0;

.field public final synthetic b:Z

.field public final synthetic c:J

.field public final synthetic d:[F

.field public final synthetic e:Lkotlin/jvm/functions/Function1;

.field public final synthetic f:I

.field public final synthetic g:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/g0;ZJ[FLkotlin/jvm/functions/Function1;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/t;->a:Landroidx/compose/ui/g0;

    .line 6
    iput-boolean p2, p0, Landroidx/compose/foundation/t;->b:Z

    .line 8
    iput-wide p3, p0, Landroidx/compose/foundation/t;->c:J

    .line 10
    iput-object p5, p0, Landroidx/compose/foundation/t;->d:[F

    .line 12
    iput-object p6, p0, Landroidx/compose/foundation/t;->e:Lkotlin/jvm/functions/Function1;

    .line 14
    iput p7, p0, Landroidx/compose/foundation/t;->f:I

    .line 16
    iput p8, p0, Landroidx/compose/foundation/t;->g:I

    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/t;->a:Landroidx/compose/ui/g0;

    .line 3
    iget-boolean v1, p0, Landroidx/compose/foundation/t;->b:Z

    .line 5
    iget-wide v2, p0, Landroidx/compose/foundation/t;->c:J

    .line 7
    iget-object v4, p0, Landroidx/compose/foundation/t;->d:[F

    .line 9
    iget-object v5, p0, Landroidx/compose/foundation/t;->e:Lkotlin/jvm/functions/Function1;

    .line 11
    iget v6, p0, Landroidx/compose/foundation/t;->f:I

    .line 13
    iget v7, p0, Landroidx/compose/foundation/t;->g:I

    .line 15
    move-object v8, p1

    .line 16
    check-cast v8, Landroidx/compose/runtime/h0;

    .line 18
    check-cast p2, Ljava/lang/Integer;

    .line 20
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 23
    move-result v9

    .line 24
    invoke-static/range {v0 .. v9}, Landroidx/compose/foundation/u;->e(Landroidx/compose/ui/g0;ZJ[FLkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

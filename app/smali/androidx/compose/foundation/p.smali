.class public final synthetic Landroidx/compose/foundation/p;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/g0;

.field public final synthetic b:Z

.field public final synthetic c:J

.field public final synthetic d:I

.field public final synthetic e:Z

.field public final synthetic f:Lkotlin/jvm/functions/Function1;

.field public final synthetic g:I

.field public final synthetic h:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/g0;ZJIZLkotlin/jvm/functions/Function1;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/p;->a:Landroidx/compose/ui/g0;

    .line 6
    iput-boolean p2, p0, Landroidx/compose/foundation/p;->b:Z

    .line 8
    iput-wide p3, p0, Landroidx/compose/foundation/p;->c:J

    .line 10
    iput p5, p0, Landroidx/compose/foundation/p;->d:I

    .line 12
    iput-boolean p6, p0, Landroidx/compose/foundation/p;->e:Z

    .line 14
    iput-object p7, p0, Landroidx/compose/foundation/p;->f:Lkotlin/jvm/functions/Function1;

    .line 16
    iput p8, p0, Landroidx/compose/foundation/p;->g:I

    .line 18
    iput p9, p0, Landroidx/compose/foundation/p;->h:I

    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/p;->a:Landroidx/compose/ui/g0;

    .line 3
    iget-boolean v1, p0, Landroidx/compose/foundation/p;->b:Z

    .line 5
    iget-wide v2, p0, Landroidx/compose/foundation/p;->c:J

    .line 7
    iget v4, p0, Landroidx/compose/foundation/p;->d:I

    .line 9
    iget-boolean v5, p0, Landroidx/compose/foundation/p;->e:Z

    .line 11
    iget-object v6, p0, Landroidx/compose/foundation/p;->f:Lkotlin/jvm/functions/Function1;

    .line 13
    iget v7, p0, Landroidx/compose/foundation/p;->g:I

    .line 15
    iget v8, p0, Landroidx/compose/foundation/p;->h:I

    .line 17
    move-object v9, p1

    .line 18
    check-cast v9, Landroidx/compose/runtime/h0;

    .line 20
    check-cast p2, Ljava/lang/Integer;

    .line 22
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 25
    move-result v10

    .line 26
    invoke-static/range {v0 .. v10}, Landroidx/compose/foundation/u;->d(Landroidx/compose/ui/g0;ZJIZLkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method

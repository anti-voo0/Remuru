.class public final synthetic Landroidx/compose/foundation/lazy/g;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/g0;

.field public final synthetic b:Landroidx/compose/foundation/lazy/o1;

.field public final synthetic c:Landroidx/compose/foundation/layout/g8;

.field public final synthetic d:Z

.field public final synthetic e:Landroidx/compose/foundation/layout/t$e;

.field public final synthetic f:Landroidx/compose/ui/e$c;

.field public final synthetic g:Landroidx/compose/foundation/gestures/y2;

.field public final synthetic h:Lkotlin/jvm/functions/Function1;

.field public final synthetic i:I

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/o1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$c;Landroidx/compose/foundation/gestures/y2;Lkotlin/jvm/functions/Function1;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/lazy/g;->a:Landroidx/compose/ui/g0;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/lazy/g;->b:Landroidx/compose/foundation/lazy/o1;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/lazy/g;->c:Landroidx/compose/foundation/layout/g8;

    .line 10
    iput-boolean p4, p0, Landroidx/compose/foundation/lazy/g;->d:Z

    .line 12
    iput-object p5, p0, Landroidx/compose/foundation/lazy/g;->e:Landroidx/compose/foundation/layout/t$e;

    .line 14
    iput-object p6, p0, Landroidx/compose/foundation/lazy/g;->f:Landroidx/compose/ui/e$c;

    .line 16
    iput-object p7, p0, Landroidx/compose/foundation/lazy/g;->g:Landroidx/compose/foundation/gestures/y2;

    .line 18
    iput-object p8, p0, Landroidx/compose/foundation/lazy/g;->h:Lkotlin/jvm/functions/Function1;

    .line 20
    iput p9, p0, Landroidx/compose/foundation/lazy/g;->i:I

    .line 22
    iput p10, p0, Landroidx/compose/foundation/lazy/g;->j:I

    .line 24
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/g;->a:Landroidx/compose/ui/g0;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/lazy/g;->b:Landroidx/compose/foundation/lazy/o1;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/lazy/g;->c:Landroidx/compose/foundation/layout/g8;

    .line 7
    iget-boolean v3, p0, Landroidx/compose/foundation/lazy/g;->d:Z

    .line 9
    iget-object v4, p0, Landroidx/compose/foundation/lazy/g;->e:Landroidx/compose/foundation/layout/t$e;

    .line 11
    iget-object v5, p0, Landroidx/compose/foundation/lazy/g;->f:Landroidx/compose/ui/e$c;

    .line 13
    iget-object v6, p0, Landroidx/compose/foundation/lazy/g;->g:Landroidx/compose/foundation/gestures/y2;

    .line 15
    iget-object v7, p0, Landroidx/compose/foundation/lazy/g;->h:Lkotlin/jvm/functions/Function1;

    .line 17
    iget v8, p0, Landroidx/compose/foundation/lazy/g;->i:I

    .line 19
    iget v9, p0, Landroidx/compose/foundation/lazy/g;->j:I

    .line 21
    move-object v10, p1

    .line 22
    check-cast v10, Landroidx/compose/runtime/h0;

    .line 24
    check-cast p2, Ljava/lang/Integer;

    .line 26
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 29
    move-result v11

    .line 30
    invoke-static/range {v0 .. v11}, Landroidx/compose/foundation/lazy/h;->a(Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/o1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$c;Landroidx/compose/foundation/gestures/y2;Lkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 33
    move-result-object p1

    .line 34
    return-object p1
.end method

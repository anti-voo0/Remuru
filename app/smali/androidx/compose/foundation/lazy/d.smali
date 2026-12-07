.class public final synthetic Landroidx/compose/foundation/lazy/d;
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

.field public final synthetic h:Z

.field public final synthetic i:Landroidx/compose/foundation/f5;

.field public final synthetic j:Lkotlin/jvm/functions/Function1;

.field public final synthetic k:I

.field public final synthetic l:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/o1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$c;Landroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function1;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/lazy/d;->a:Landroidx/compose/ui/g0;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/lazy/d;->b:Landroidx/compose/foundation/lazy/o1;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/lazy/d;->c:Landroidx/compose/foundation/layout/g8;

    .line 10
    iput-boolean p4, p0, Landroidx/compose/foundation/lazy/d;->d:Z

    .line 12
    iput-object p5, p0, Landroidx/compose/foundation/lazy/d;->e:Landroidx/compose/foundation/layout/t$e;

    .line 14
    iput-object p6, p0, Landroidx/compose/foundation/lazy/d;->f:Landroidx/compose/ui/e$c;

    .line 16
    iput-object p7, p0, Landroidx/compose/foundation/lazy/d;->g:Landroidx/compose/foundation/gestures/y2;

    .line 18
    iput-boolean p8, p0, Landroidx/compose/foundation/lazy/d;->h:Z

    .line 20
    iput-object p9, p0, Landroidx/compose/foundation/lazy/d;->i:Landroidx/compose/foundation/f5;

    .line 22
    iput-object p10, p0, Landroidx/compose/foundation/lazy/d;->j:Lkotlin/jvm/functions/Function1;

    .line 24
    iput p11, p0, Landroidx/compose/foundation/lazy/d;->k:I

    .line 26
    iput p12, p0, Landroidx/compose/foundation/lazy/d;->l:I

    .line 28
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/d;->a:Landroidx/compose/ui/g0;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/lazy/d;->b:Landroidx/compose/foundation/lazy/o1;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/lazy/d;->c:Landroidx/compose/foundation/layout/g8;

    .line 7
    iget-boolean v3, p0, Landroidx/compose/foundation/lazy/d;->d:Z

    .line 9
    iget-object v4, p0, Landroidx/compose/foundation/lazy/d;->e:Landroidx/compose/foundation/layout/t$e;

    .line 11
    iget-object v5, p0, Landroidx/compose/foundation/lazy/d;->f:Landroidx/compose/ui/e$c;

    .line 13
    iget-object v6, p0, Landroidx/compose/foundation/lazy/d;->g:Landroidx/compose/foundation/gestures/y2;

    .line 15
    iget-boolean v7, p0, Landroidx/compose/foundation/lazy/d;->h:Z

    .line 17
    iget-object v8, p0, Landroidx/compose/foundation/lazy/d;->i:Landroidx/compose/foundation/f5;

    .line 19
    iget-object v9, p0, Landroidx/compose/foundation/lazy/d;->j:Lkotlin/jvm/functions/Function1;

    .line 21
    iget v10, p0, Landroidx/compose/foundation/lazy/d;->k:I

    .line 23
    iget v11, p0, Landroidx/compose/foundation/lazy/d;->l:I

    .line 25
    move-object v12, p1

    .line 26
    check-cast v12, Landroidx/compose/runtime/h0;

    .line 28
    move-object/from16 p1, p2

    .line 30
    check-cast p1, Ljava/lang/Integer;

    .line 32
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 35
    move-result v13

    .line 36
    invoke-static/range {v0 .. v13}, Landroidx/compose/foundation/lazy/h;->f(Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/o1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$c;Landroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 39
    move-result-object p1

    .line 40
    return-object p1
.end method

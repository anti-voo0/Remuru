.class public final synthetic Landroidx/compose/foundation/text/f2;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/text/f;

.field public final synthetic b:Landroidx/compose/ui/g0;

.field public final synthetic c:Landroidx/compose/ui/text/v4;

.field public final synthetic d:Z

.field public final synthetic e:I

.field public final synthetic f:I

.field public final synthetic g:Lkotlin/jvm/functions/Function1;

.field public final synthetic h:Lkotlin/jvm/functions/Function1;

.field public final synthetic i:I

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;ZIILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/f2;->a:Landroidx/compose/ui/text/f;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/f2;->b:Landroidx/compose/ui/g0;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/text/f2;->c:Landroidx/compose/ui/text/v4;

    .line 10
    iput-boolean p4, p0, Landroidx/compose/foundation/text/f2;->d:Z

    .line 12
    iput p5, p0, Landroidx/compose/foundation/text/f2;->e:I

    .line 14
    iput p6, p0, Landroidx/compose/foundation/text/f2;->f:I

    .line 16
    iput-object p7, p0, Landroidx/compose/foundation/text/f2;->g:Lkotlin/jvm/functions/Function1;

    .line 18
    iput-object p8, p0, Landroidx/compose/foundation/text/f2;->h:Lkotlin/jvm/functions/Function1;

    .line 20
    iput p9, p0, Landroidx/compose/foundation/text/f2;->i:I

    .line 22
    iput p10, p0, Landroidx/compose/foundation/text/f2;->j:I

    .line 24
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/f2;->a:Landroidx/compose/ui/text/f;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/f2;->b:Landroidx/compose/ui/g0;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/text/f2;->c:Landroidx/compose/ui/text/v4;

    .line 7
    iget-boolean v3, p0, Landroidx/compose/foundation/text/f2;->d:Z

    .line 9
    iget v4, p0, Landroidx/compose/foundation/text/f2;->e:I

    .line 11
    iget v5, p0, Landroidx/compose/foundation/text/f2;->f:I

    .line 13
    iget-object v6, p0, Landroidx/compose/foundation/text/f2;->g:Lkotlin/jvm/functions/Function1;

    .line 15
    iget-object v7, p0, Landroidx/compose/foundation/text/f2;->h:Lkotlin/jvm/functions/Function1;

    .line 17
    iget v8, p0, Landroidx/compose/foundation/text/f2;->i:I

    .line 19
    iget v9, p0, Landroidx/compose/foundation/text/f2;->j:I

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
    invoke-static/range {v0 .. v11}, Landroidx/compose/foundation/text/h2;->b(Landroidx/compose/ui/text/f;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;ZIILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 33
    move-result-object p1

    .line 34
    return-object p1
.end method

.class public final synthetic Landroidx/compose/foundation/text/t1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Landroidx/compose/ui/g0;

.field public final synthetic c:Landroidx/compose/ui/text/v4;

.field public final synthetic d:Lkotlin/jvm/functions/Function1;

.field public final synthetic e:I

.field public final synthetic f:Z

.field public final synthetic g:I

.field public final synthetic h:I

.field public final synthetic i:Landroidx/compose/ui/graphics/o2;

.field public final synthetic j:I

.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILandroidx/compose/ui/graphics/o2;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/t1;->a:Ljava/lang/String;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/t1;->b:Landroidx/compose/ui/g0;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/text/t1;->c:Landroidx/compose/ui/text/v4;

    .line 10
    iput-object p4, p0, Landroidx/compose/foundation/text/t1;->d:Lkotlin/jvm/functions/Function1;

    .line 12
    iput p5, p0, Landroidx/compose/foundation/text/t1;->e:I

    .line 14
    iput-boolean p6, p0, Landroidx/compose/foundation/text/t1;->f:Z

    .line 16
    iput p7, p0, Landroidx/compose/foundation/text/t1;->g:I

    .line 18
    iput p8, p0, Landroidx/compose/foundation/text/t1;->h:I

    .line 20
    iput-object p9, p0, Landroidx/compose/foundation/text/t1;->i:Landroidx/compose/ui/graphics/o2;

    .line 22
    iput p10, p0, Landroidx/compose/foundation/text/t1;->j:I

    .line 24
    iput p11, p0, Landroidx/compose/foundation/text/t1;->k:I

    .line 26
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/t1;->a:Ljava/lang/String;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/t1;->b:Landroidx/compose/ui/g0;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/text/t1;->c:Landroidx/compose/ui/text/v4;

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/text/t1;->d:Lkotlin/jvm/functions/Function1;

    .line 9
    iget v4, p0, Landroidx/compose/foundation/text/t1;->e:I

    .line 11
    iget-boolean v5, p0, Landroidx/compose/foundation/text/t1;->f:Z

    .line 13
    iget v6, p0, Landroidx/compose/foundation/text/t1;->g:I

    .line 15
    iget v7, p0, Landroidx/compose/foundation/text/t1;->h:I

    .line 17
    iget-object v8, p0, Landroidx/compose/foundation/text/t1;->i:Landroidx/compose/ui/graphics/o2;

    .line 19
    iget v9, p0, Landroidx/compose/foundation/text/t1;->j:I

    .line 21
    iget v10, p0, Landroidx/compose/foundation/text/t1;->k:I

    .line 23
    move-object v11, p1

    .line 24
    check-cast v11, Landroidx/compose/runtime/h0;

    .line 26
    check-cast p2, Ljava/lang/Integer;

    .line 28
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 31
    move-result v12

    .line 32
    invoke-static/range {v0 .. v12}, Landroidx/compose/foundation/text/y1;->b(Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILandroidx/compose/ui/graphics/o2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 35
    move-result-object p1

    .line 36
    return-object p1
.end method

.class public final synthetic Landroidx/compose/foundation/text/s1;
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

.field public final synthetic j:Landroidx/compose/foundation/text/m6;

.field public final synthetic k:I

.field public final synthetic l:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILandroidx/compose/ui/graphics/o2;Landroidx/compose/foundation/text/m6;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/s1;->a:Ljava/lang/String;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/s1;->b:Landroidx/compose/ui/g0;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/text/s1;->c:Landroidx/compose/ui/text/v4;

    .line 10
    iput-object p4, p0, Landroidx/compose/foundation/text/s1;->d:Lkotlin/jvm/functions/Function1;

    .line 12
    iput p5, p0, Landroidx/compose/foundation/text/s1;->e:I

    .line 14
    iput-boolean p6, p0, Landroidx/compose/foundation/text/s1;->f:Z

    .line 16
    iput p7, p0, Landroidx/compose/foundation/text/s1;->g:I

    .line 18
    iput p8, p0, Landroidx/compose/foundation/text/s1;->h:I

    .line 20
    iput-object p9, p0, Landroidx/compose/foundation/text/s1;->i:Landroidx/compose/ui/graphics/o2;

    .line 22
    iput-object p10, p0, Landroidx/compose/foundation/text/s1;->j:Landroidx/compose/foundation/text/m6;

    .line 24
    iput p11, p0, Landroidx/compose/foundation/text/s1;->k:I

    .line 26
    iput p12, p0, Landroidx/compose/foundation/text/s1;->l:I

    .line 28
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/s1;->a:Ljava/lang/String;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/s1;->b:Landroidx/compose/ui/g0;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/text/s1;->c:Landroidx/compose/ui/text/v4;

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/text/s1;->d:Lkotlin/jvm/functions/Function1;

    .line 9
    iget v4, p0, Landroidx/compose/foundation/text/s1;->e:I

    .line 11
    iget-boolean v5, p0, Landroidx/compose/foundation/text/s1;->f:Z

    .line 13
    iget v6, p0, Landroidx/compose/foundation/text/s1;->g:I

    .line 15
    iget v7, p0, Landroidx/compose/foundation/text/s1;->h:I

    .line 17
    iget-object v8, p0, Landroidx/compose/foundation/text/s1;->i:Landroidx/compose/ui/graphics/o2;

    .line 19
    iget-object v9, p0, Landroidx/compose/foundation/text/s1;->j:Landroidx/compose/foundation/text/m6;

    .line 21
    iget v10, p0, Landroidx/compose/foundation/text/s1;->k:I

    .line 23
    iget v11, p0, Landroidx/compose/foundation/text/s1;->l:I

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
    invoke-static/range {v0 .. v13}, Landroidx/compose/foundation/text/y1;->t(Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILandroidx/compose/ui/graphics/o2;Landroidx/compose/foundation/text/m6;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 39
    move-result-object p1

    .line 40
    return-object p1
.end method

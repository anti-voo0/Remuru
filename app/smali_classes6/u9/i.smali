.class public final synthetic Lu9/i;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Lkotlin/jvm/functions/Function0;

.field public final synthetic b:Landroidx/compose/ui/g0;

.field public final synthetic c:F

.field public final synthetic d:Z

.field public final synthetic e:Landroidx/compose/ui/graphics/j5;

.field public final synthetic f:J

.field public final synthetic g:Lkotlin/jvm/functions/Function2;

.field public final synthetic h:I

.field public final synthetic i:I


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;FZLandroidx/compose/ui/graphics/j5;JLkotlin/jvm/functions/Function2;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lu9/i;->a:Lkotlin/jvm/functions/Function0;

    .line 6
    iput-object p2, p0, Lu9/i;->b:Landroidx/compose/ui/g0;

    .line 8
    iput p3, p0, Lu9/i;->c:F

    .line 10
    iput-boolean p4, p0, Lu9/i;->d:Z

    .line 12
    iput-object p5, p0, Lu9/i;->e:Landroidx/compose/ui/graphics/j5;

    .line 14
    iput-wide p6, p0, Lu9/i;->f:J

    .line 16
    iput-object p8, p0, Lu9/i;->g:Lkotlin/jvm/functions/Function2;

    .line 18
    iput p9, p0, Lu9/i;->h:I

    .line 20
    iput p10, p0, Lu9/i;->i:I

    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .prologue
    .line 1
    iget-object v0, p0, Lu9/i;->a:Lkotlin/jvm/functions/Function0;

    .line 3
    iget-object v1, p0, Lu9/i;->b:Landroidx/compose/ui/g0;

    .line 5
    iget v2, p0, Lu9/i;->c:F

    .line 7
    iget-boolean v3, p0, Lu9/i;->d:Z

    .line 9
    iget-object v4, p0, Lu9/i;->e:Landroidx/compose/ui/graphics/j5;

    .line 11
    iget-wide v5, p0, Lu9/i;->f:J

    .line 13
    iget-object v7, p0, Lu9/i;->g:Lkotlin/jvm/functions/Function2;

    .line 15
    iget v8, p0, Lu9/i;->h:I

    .line 17
    iget v9, p0, Lu9/i;->i:I

    .line 19
    move-object v10, p1

    .line 20
    check-cast v10, Landroidx/compose/runtime/h0;

    .line 22
    check-cast p2, Ljava/lang/Integer;

    .line 24
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 27
    move-result v11

    .line 28
    invoke-static/range {v0 .. v11}, Lu9/r;->h(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;FZLandroidx/compose/ui/graphics/j5;JLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 31
    move-result-object p1

    .line 32
    return-object p1
.end method

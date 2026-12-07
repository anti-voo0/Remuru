.class final Landroidx/compose/animation/h1$b;
.super Lkotlin/jvm/internal/Lambda;
.source "LookaheadAnimationVisualDebugHelper.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/animation/h1;->b(ZJJJZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Landroidx/compose/runtime/h0;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic b:Z

.field final synthetic c:J

.field final synthetic d:J

.field final synthetic e:J

.field final synthetic f:Z

.field final synthetic g:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic h:I

.field final synthetic i:I


# direct methods
.method constructor <init>(ZJJJZLkotlin/jvm/functions/Function2;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ZJJJZ",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;II)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/animation/h1$b;->b:Z

    .line 3
    iput-wide p2, p0, Landroidx/compose/animation/h1$b;->c:J

    .line 5
    iput-wide p4, p0, Landroidx/compose/animation/h1$b;->d:J

    .line 7
    iput-wide p6, p0, Landroidx/compose/animation/h1$b;->e:J

    .line 9
    iput-boolean p8, p0, Landroidx/compose/animation/h1$b;->f:Z

    .line 11
    iput-object p9, p0, Landroidx/compose/animation/h1$b;->g:Lkotlin/jvm/functions/Function2;

    .line 13
    iput p10, p0, Landroidx/compose/animation/h1$b;->h:I

    .line 15
    iput p11, p0, Landroidx/compose/animation/h1$b;->i:I

    .line 17
    const/4 p1, 0x2

    .line 18
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 21
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/runtime/h0;I)V
    .locals 12

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/animation/h1$b;->b:Z

    .line 3
    iget-wide v1, p0, Landroidx/compose/animation/h1$b;->c:J

    .line 5
    iget-wide v3, p0, Landroidx/compose/animation/h1$b;->d:J

    .line 7
    iget-wide v5, p0, Landroidx/compose/animation/h1$b;->e:J

    .line 9
    iget-boolean v7, p0, Landroidx/compose/animation/h1$b;->f:Z

    .line 11
    iget-object v8, p0, Landroidx/compose/animation/h1$b;->g:Lkotlin/jvm/functions/Function2;

    .line 13
    iget p2, p0, Landroidx/compose/animation/h1$b;->h:I

    .line 15
    or-int/lit8 p2, p2, 0x1

    .line 17
    invoke-static {p2}, Landroidx/compose/runtime/n6;->a(I)I

    .line 20
    move-result v10

    .line 21
    iget v11, p0, Landroidx/compose/animation/h1$b;->i:I

    .line 23
    move-object v9, p1

    .line 24
    invoke-static/range {v0 .. v11}, Landroidx/compose/animation/h1;->b(ZJJJZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 27
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/runtime/h0;

    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 8
    move-result p2

    .line 9
    invoke-virtual {p0, p1, p2}, Landroidx/compose/animation/h1$b;->d(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method

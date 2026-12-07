.class final Landroidx/compose/animation/g0$b;
.super Lkotlin/jvm/internal/Lambda;
.source "Crossfade.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/animation/g0;->c(Ljava/lang/Object;Landroidx/compose/ui/g0;Landroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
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
.field final synthetic b:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Object;"
        }
    .end annotation
.end field

.field final synthetic c:Landroidx/compose/ui/g0;

.field final synthetic d:Landroidx/compose/animation/core/z0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/z0<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic e:Lkotlin/jvm/functions/Function3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function3<",
            "Ljava/lang/Object;",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic f:I

.field final synthetic g:I


# direct methods
.method constructor <init>(Ljava/lang/Object;Landroidx/compose/ui/g0;Landroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function3;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/animation/core/z0<",
            "Ljava/lang/Float;",
            ">;",
            "Lkotlin/jvm/functions/Function3<",
            "Ljava/lang/Object;",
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
    iput-object p1, p0, Landroidx/compose/animation/g0$b;->b:Ljava/lang/Object;

    .line 3
    iput-object p2, p0, Landroidx/compose/animation/g0$b;->c:Landroidx/compose/ui/g0;

    .line 5
    iput-object p3, p0, Landroidx/compose/animation/g0$b;->d:Landroidx/compose/animation/core/z0;

    .line 7
    iput-object p4, p0, Landroidx/compose/animation/g0$b;->e:Lkotlin/jvm/functions/Function3;

    .line 9
    iput p5, p0, Landroidx/compose/animation/g0$b;->f:I

    .line 11
    iput p6, p0, Landroidx/compose/animation/g0$b;->g:I

    .line 13
    const/4 p1, 0x2

    .line 14
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 17
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/runtime/h0;I)V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/g0$b;->b:Ljava/lang/Object;

    .line 3
    iget-object v1, p0, Landroidx/compose/animation/g0$b;->c:Landroidx/compose/ui/g0;

    .line 5
    iget-object v2, p0, Landroidx/compose/animation/g0$b;->d:Landroidx/compose/animation/core/z0;

    .line 7
    iget-object v3, p0, Landroidx/compose/animation/g0$b;->e:Lkotlin/jvm/functions/Function3;

    .line 9
    iget p2, p0, Landroidx/compose/animation/g0$b;->f:I

    .line 11
    or-int/lit8 p2, p2, 0x1

    .line 13
    invoke-static {p2}, Landroidx/compose/runtime/n6;->a(I)I

    .line 16
    move-result v5

    .line 17
    iget v6, p0, Landroidx/compose/animation/g0$b;->g:I

    .line 19
    move-object v4, p1

    .line 20
    invoke-static/range {v0 .. v6}, Landroidx/compose/animation/g0;->c(Ljava/lang/Object;Landroidx/compose/ui/g0;Landroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 23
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/animation/g0$b;->d(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method

.class final Lcoil3/compose/g0$a;
.super Ljava/lang/Object;
.source "SubcomposeAsyncImage.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcoil3/compose/g0;->e(Lcoil3/compose/internal/a;Ljava/lang/String;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/e;Landroidx/compose/ui/layout/n;FLandroidx/compose/ui/graphics/i2;IZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function3<",
        "Landroidx/compose/foundation/layout/n0;",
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
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic a:Lcoil3/size/k;

.field final synthetic b:Lkotlin/jvm/functions/Function3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function3<",
            "Lcoil3/compose/i0;",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic c:Lcoil3/compose/g;

.field final synthetic d:Ljava/lang/String;

.field final synthetic e:Landroidx/compose/ui/e;

.field final synthetic f:Landroidx/compose/ui/layout/n;

.field final synthetic g:F

.field final synthetic h:Landroidx/compose/ui/graphics/i2;

.field final synthetic i:Z


# direct methods
.method constructor <init>(Lcoil3/size/k;Lkotlin/jvm/functions/Function3;Lcoil3/compose/g;Ljava/lang/String;Landroidx/compose/ui/e;Landroidx/compose/ui/layout/n;FLandroidx/compose/ui/graphics/i2;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcoil3/size/k;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Lcoil3/compose/i0;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lcoil3/compose/g;",
            "Ljava/lang/String;",
            "Landroidx/compose/ui/e;",
            "Landroidx/compose/ui/layout/n;",
            "F",
            "Landroidx/compose/ui/graphics/i2;",
            "Z)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcoil3/compose/g0$a;->a:Lcoil3/size/k;

    .line 3
    iput-object p2, p0, Lcoil3/compose/g0$a;->b:Lkotlin/jvm/functions/Function3;

    .line 5
    iput-object p3, p0, Lcoil3/compose/g0$a;->c:Lcoil3/compose/g;

    .line 7
    iput-object p4, p0, Lcoil3/compose/g0$a;->d:Ljava/lang/String;

    .line 9
    iput-object p5, p0, Lcoil3/compose/g0$a;->e:Landroidx/compose/ui/e;

    .line 11
    iput-object p6, p0, Lcoil3/compose/g0$a;->f:Landroidx/compose/ui/layout/n;

    .line 13
    iput p7, p0, Lcoil3/compose/g0$a;->g:F

    .line 15
    iput-object p8, p0, Lcoil3/compose/g0$a;->h:Landroidx/compose/ui/graphics/i2;

    .line 17
    iput-boolean p9, p0, Lcoil3/compose/g0$a;->i:Z

    .line 19
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 22
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/foundation/layout/n0;Landroidx/compose/runtime/h0;I)V
    .locals 9
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p3, 0x6

    .line 3
    if-nez v0, :cond_1

    .line 5
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    const/4 v0, 0x4

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x2

    .line 14
    :goto_0
    or-int/2addr p3, v0

    .line 15
    :cond_1
    and-int/lit8 v0, p3, 0x13

    .line 17
    const/16 v1, 0x12

    .line 19
    if-ne v0, v1, :cond_3

    .line 21
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->n()Z

    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_2

    .line 27
    goto :goto_1

    .line 28
    :cond_2
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->E()V

    .line 31
    return-void

    .line 32
    :cond_3
    :goto_1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_4

    .line 38
    const-string v0, "coil3.compose.SubcomposeAsyncImage.<anonymous> (SubcomposeAsyncImage.kt:216)"

    .line 40
    const v1, -0x16596474

    .line 43
    const/4 v2, -0x1

    .line 44
    invoke-static {v1, p3, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 47
    :cond_4
    iget-object p3, p0, Lcoil3/compose/g0$a;->a:Lcoil3/size/k;

    .line 49
    check-cast p3, Lcoil3/compose/m;

    .line 51
    invoke-interface {p1}, Landroidx/compose/foundation/layout/n0;->j()J

    .line 54
    move-result-wide v0

    .line 55
    invoke-virtual {p3, v0, v1}, Lcoil3/compose/m;->l(J)V

    .line 58
    iget-object p3, p0, Lcoil3/compose/g0$a;->b:Lkotlin/jvm/functions/Function3;

    .line 60
    new-instance v0, Lcoil3/compose/y;

    .line 62
    iget-object v2, p0, Lcoil3/compose/g0$a;->c:Lcoil3/compose/g;

    .line 64
    iget-object v3, p0, Lcoil3/compose/g0$a;->d:Ljava/lang/String;

    .line 66
    iget-object v4, p0, Lcoil3/compose/g0$a;->e:Landroidx/compose/ui/e;

    .line 68
    iget-object v5, p0, Lcoil3/compose/g0$a;->f:Landroidx/compose/ui/layout/n;

    .line 70
    iget v6, p0, Lcoil3/compose/g0$a;->g:F

    .line 72
    iget-object v7, p0, Lcoil3/compose/g0$a;->h:Landroidx/compose/ui/graphics/i2;

    .line 74
    iget-boolean v8, p0, Lcoil3/compose/g0$a;->i:Z

    .line 76
    move-object v1, p1

    .line 77
    invoke-direct/range {v0 .. v8}, Lcoil3/compose/y;-><init>(Landroidx/compose/foundation/layout/h0;Lcoil3/compose/g;Ljava/lang/String;Landroidx/compose/ui/e;Landroidx/compose/ui/layout/n;FLandroidx/compose/ui/graphics/i2;Z)V

    .line 80
    const/4 p1, 0x0

    .line 81
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 84
    move-result-object p1

    .line 85
    invoke-interface {p3, v0, p2, p1}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 91
    move-result p1

    .line 92
    if-eqz p1, :cond_5

    .line 94
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 97
    :cond_5
    return-void
.end method

.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/foundation/layout/n0;

    .line 3
    check-cast p2, Landroidx/compose/runtime/h0;

    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 10
    move-result p3

    .line 11
    invoke-virtual {p0, p1, p2, p3}, Lcoil3/compose/g0$a;->d(Landroidx/compose/foundation/layout/n0;Landroidx/compose/runtime/h0;I)V

    .line 14
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    return-object p1
.end method

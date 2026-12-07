.class final Lcoil3/compose/k$a;
.super Ljava/lang/Object;
.source "SubcomposeAsyncImage.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcoil3/compose/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function3<",
        "Lcoil3/compose/i0;",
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


# static fields
.field public static final a:Lcoil3/compose/k$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcoil3/compose/k$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Lcoil3/compose/k$a;->a:Lcoil3/compose/k$a;

    .line 8
    return-void
.end method

.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public final d(Lcoil3/compose/i0;Landroidx/compose/runtime/h0;I)V
    .locals 13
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
    or-int v0, p3, v0

    .line 16
    goto :goto_1

    .line 17
    :cond_1
    move/from16 v0, p3

    .line 19
    :goto_1
    and-int/lit8 v2, v0, 0x13

    .line 21
    const/16 v3, 0x12

    .line 23
    if-ne v2, v3, :cond_3

    .line 25
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->n()Z

    .line 28
    move-result v2

    .line 29
    if-nez v2, :cond_2

    .line 31
    goto :goto_2

    .line 32
    :cond_2
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->E()V

    .line 35
    return-void

    .line 36
    :cond_3
    :goto_2
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 39
    move-result v2

    .line 40
    if-eqz v2, :cond_4

    .line 42
    const/4 v2, -0x1

    .line 43
    const-string v3, "coil3.compose.ComposableSingletons$SubcomposeAsyncImageKt.lambda-1.<anonymous> (SubcomposeAsyncImage.kt:313)"

    .line 45
    const v4, 0x7384b724

    .line 48
    invoke-static {v4, v0, v2, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 51
    :cond_4
    and-int/lit8 v11, v0, 0xe

    .line 53
    const/16 v12, 0xff

    .line 55
    const/4 v2, 0x0

    .line 56
    const/4 v3, 0x0

    .line 57
    const/4 v4, 0x0

    .line 58
    const/4 v5, 0x0

    .line 59
    const/4 v6, 0x0

    .line 60
    const/4 v7, 0x0

    .line 61
    const/4 v8, 0x0

    .line 62
    const/4 v9, 0x0

    .line 63
    move-object v1, p1

    .line 64
    move-object v10, p2

    .line 65
    invoke-static/range {v1 .. v12}, Lcoil3/compose/g0;->f(Lcoil3/compose/i0;Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/painter/e;Ljava/lang/String;Landroidx/compose/ui/e;Landroidx/compose/ui/layout/n;FLandroidx/compose/ui/graphics/i2;ZLandroidx/compose/runtime/h0;II)V

    .line 68
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 71
    move-result v0

    .line 72
    if-eqz v0, :cond_5

    .line 74
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 77
    :cond_5
    return-void
.end method

.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lcoil3/compose/i0;

    .line 3
    check-cast p2, Landroidx/compose/runtime/h0;

    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 10
    move-result p3

    .line 11
    invoke-virtual {p0, p1, p2, p3}, Lcoil3/compose/k$a;->d(Lcoil3/compose/i0;Landroidx/compose/runtime/h0;I)V

    .line 14
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    return-object p1
.end method

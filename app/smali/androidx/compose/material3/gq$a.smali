.class final Landroidx/compose/material3/gq$a;
.super Ljava/lang/Object;
.source "NavigationRail.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/gq;->l(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/up;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function2<",
        "Landroidx/compose/runtime/h0;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nNavigationRail.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationRail.kt\nandroidx/compose/material3/NavigationRailKt$NavigationRailItem$1$indicator$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,838:1\n1282#2,6:839\n*S KotlinDebug\n*F\n+ 1 NavigationRail.kt\nandroidx/compose/material3/NavigationRailKt$NavigationRailItem$1$indicator$1\n*L\n309#1:839,6\n*E\n"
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

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nNavigationRail.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationRail.kt\nandroidx/compose/material3/NavigationRailKt$NavigationRailItem$1$indicator$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,838:1\n1282#2,6:839\n*S KotlinDebug\n*F\n+ 1 NavigationRail.kt\nandroidx/compose/material3/NavigationRailKt$NavigationRailItem$1$indicator$1\n*L\n309#1:839,6\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/runtime/d9;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/d9<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic b:Landroidx/compose/material3/up;

.field final synthetic c:Landroidx/compose/ui/graphics/j5;


# direct methods
.method constructor <init>(Landroidx/compose/runtime/d9;Landroidx/compose/material3/up;Landroidx/compose/ui/graphics/j5;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/d9<",
            "Ljava/lang/Float;",
            ">;",
            "Landroidx/compose/material3/up;",
            "Landroidx/compose/ui/graphics/j5;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/gq$a;->a:Landroidx/compose/runtime/d9;

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/gq$a;->b:Landroidx/compose/material3/up;

    .line 5
    iput-object p3, p0, Landroidx/compose/material3/gq$a;->c:Landroidx/compose/ui/graphics/j5;

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    return-void
.end method

.method public static synthetic d(Landroidx/compose/runtime/d9;Landroidx/compose/ui/graphics/j3;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material3/gq$a;->h(Landroidx/compose/runtime/d9;Landroidx/compose/ui/graphics/j3;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final h(Landroidx/compose/runtime/d9;Landroidx/compose/ui/graphics/j3;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Number;

    .line 7
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 10
    move-result p0

    .line 11
    invoke-interface {p1, p0}, Landroidx/compose/ui/graphics/j3;->setAlpha(F)V

    .line 14
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    return-object p0
.end method


# virtual methods
.method public final e(Landroidx/compose/runtime/h0;I)V
    .locals 4
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p2, 0x3

    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    if-eq v0, v1, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v0, v2

    .line 10
    :goto_0
    and-int/lit8 v1, p2, 0x1

    .line 12
    invoke-interface {p1, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_5

    .line 18
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 24
    const-string v0, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:306)"

    .line 26
    const v1, 0x7f694a7e

    .line 29
    const/4 v3, -0x1

    .line 30
    invoke-static {v1, p2, v3, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 33
    :cond_1
    sget-object p2, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 35
    const-string v0, "indicator"

    .line 37
    invoke-static {p2, v0}, Landroidx/compose/ui/layout/n0;->b(Landroidx/compose/ui/g0;Ljava/lang/Object;)Landroidx/compose/ui/g0;

    .line 40
    move-result-object p2

    .line 41
    iget-object v0, p0, Landroidx/compose/material3/gq$a;->a:Landroidx/compose/runtime/d9;

    .line 43
    invoke-interface {p1, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 46
    move-result v0

    .line 47
    iget-object v1, p0, Landroidx/compose/material3/gq$a;->a:Landroidx/compose/runtime/d9;

    .line 49
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 52
    move-result-object v3

    .line 53
    if-nez v0, :cond_2

    .line 55
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 57
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 60
    move-result-object v0

    .line 61
    if-ne v3, v0, :cond_3

    .line 63
    :cond_2
    new-instance v3, Landroidx/compose/material3/fq;

    .line 65
    invoke-direct {v3, v1}, Landroidx/compose/material3/fq;-><init>(Landroidx/compose/runtime/d9;)V

    .line 68
    invoke-interface {p1, v3}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 71
    :cond_3
    check-cast v3, Lkotlin/jvm/functions/Function1;

    .line 73
    invoke-static {p2, v3}, Landroidx/compose/ui/graphics/i3;->c(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 76
    move-result-object p2

    .line 77
    iget-object v0, p0, Landroidx/compose/material3/gq$a;->b:Landroidx/compose/material3/up;

    .line 79
    invoke-virtual {v0}, Landroidx/compose/material3/up;->e()J

    .line 82
    move-result-wide v0

    .line 83
    iget-object v3, p0, Landroidx/compose/material3/gq$a;->c:Landroidx/compose/ui/graphics/j5;

    .line 85
    invoke-static {p2, v0, v1, v3}, Landroidx/compose/foundation/y;->c(Landroidx/compose/ui/g0;JLandroidx/compose/ui/graphics/j5;)Landroidx/compose/ui/g0;

    .line 88
    move-result-object p2

    .line 89
    invoke-static {p2, p1, v2}, Landroidx/compose/foundation/layout/c0;->b(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)V

    .line 92
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 95
    move-result p1

    .line 96
    if-eqz p1, :cond_4

    .line 98
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 101
    :cond_4
    return-void

    .line 102
    :cond_5
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->E()V

    .line 105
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/gq$a;->e(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method

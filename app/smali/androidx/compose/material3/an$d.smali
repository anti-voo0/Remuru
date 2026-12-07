.class final Landroidx/compose/material3/an$d;
.super Ljava/lang/Object;
.source "NavigationBar.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/an;->m(Landroidx/compose/foundation/layout/f9;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/nm;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V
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
    value = "SMAP\nNavigationBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationBar.kt\nandroidx/compose/material3/NavigationBarKt$NavigationBarItem$styledLabel$1$1\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,815:1\n85#2:816\n*S KotlinDebug\n*F\n+ 1 NavigationBar.kt\nandroidx/compose/material3/NavigationBarKt$NavigationBarItem$styledLabel$1$1\n*L\n230#1:816\n*E\n"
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
        "SMAP\nNavigationBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationBar.kt\nandroidx/compose/material3/NavigationBarKt$NavigationBarItem$styledLabel$1$1\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,815:1\n85#2:816\n*S KotlinDebug\n*F\n+ 1 NavigationBar.kt\nandroidx/compose/material3/NavigationBarKt$NavigationBarItem$styledLabel$1$1\n*L\n230#1:816\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/material3/nm;

.field final synthetic b:Z

.field final synthetic c:Z

.field final synthetic d:Landroidx/compose/animation/core/z0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/z0<",
            "Landroidx/compose/ui/graphics/h2;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic e:Lkotlin/jvm/functions/Function2;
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


# direct methods
.method constructor <init>(Landroidx/compose/material3/nm;ZZLandroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function2;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/nm;",
            "ZZ",
            "Landroidx/compose/animation/core/z0<",
            "Landroidx/compose/ui/graphics/h2;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/an$d;->a:Landroidx/compose/material3/nm;

    .line 3
    iput-boolean p2, p0, Landroidx/compose/material3/an$d;->b:Z

    .line 5
    iput-boolean p3, p0, Landroidx/compose/material3/an$d;->c:Z

    .line 7
    iput-object p4, p0, Landroidx/compose/material3/an$d;->d:Landroidx/compose/animation/core/z0;

    .line 9
    iput-object p5, p0, Landroidx/compose/material3/an$d;->e:Lkotlin/jvm/functions/Function2;

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    return-void
.end method

.method private static final e(Landroidx/compose/runtime/d9;)J
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/d9<",
            "Landroidx/compose/ui/graphics/h2;",
            ">;)J"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Landroidx/compose/ui/graphics/h2;

    .line 7
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 10
    move-result-wide v0

    .line 11
    return-wide v0
.end method


# virtual methods
.method public final d(Landroidx/compose/runtime/h0;I)V
    .locals 12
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
    if-eq v0, v1, :cond_0

    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    and-int/lit8 v1, p2, 0x1

    .line 11
    invoke-interface {p1, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_3

    .line 17
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 23
    const/4 v0, -0x1

    .line 24
    const-string v1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:227)"

    .line 26
    const v2, 0x2fd0b9ce

    .line 29
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 32
    :cond_1
    sget-object p2, Lc0/k1;->a:Lc0/k1;

    .line 34
    invoke-virtual {p2}, Lc0/k1;->l()Lc0/f3;

    .line 37
    move-result-object p2

    .line 38
    const/4 v0, 0x6

    .line 39
    invoke-static {p2, p1, v0}, Landroidx/compose/material3/ma0;->e(Lc0/f3;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/text/v4;

    .line 42
    move-result-object v3

    .line 43
    iget-object p2, p0, Landroidx/compose/material3/an$d;->a:Landroidx/compose/material3/nm;

    .line 45
    iget-boolean v0, p0, Landroidx/compose/material3/an$d;->b:Z

    .line 47
    iget-boolean v1, p0, Landroidx/compose/material3/an$d;->c:Z

    .line 49
    invoke-virtual {p2, v0, v1}, Landroidx/compose/material3/nm;->l(ZZ)J

    .line 52
    move-result-wide v4

    .line 53
    iget-object v6, p0, Landroidx/compose/material3/an$d;->d:Landroidx/compose/animation/core/z0;

    .line 55
    const/4 v10, 0x0

    .line 56
    const/16 v11, 0xc

    .line 58
    const/4 v7, 0x0

    .line 59
    const/4 v8, 0x0

    .line 60
    move-object v9, p1

    .line 61
    invoke-static/range {v4 .. v11}, Landroidx/compose/animation/i2;->c(JLandroidx/compose/animation/core/n;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;

    .line 64
    move-result-object p1

    .line 65
    move-object v5, v9

    .line 66
    invoke-static {p1}, Landroidx/compose/material3/an$d;->e(Landroidx/compose/runtime/d9;)J

    .line 69
    move-result-wide v1

    .line 70
    iget-object v4, p0, Landroidx/compose/material3/an$d;->e:Lkotlin/jvm/functions/Function2;

    .line 72
    const/4 v6, 0x0

    .line 73
    invoke-static/range {v1 .. v6}, Landroidx/compose/material3/internal/k3;->b(JLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 76
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 79
    move-result p1

    .line 80
    if-eqz p1, :cond_2

    .line 82
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 85
    :cond_2
    return-void

    .line 86
    :cond_3
    move-object v5, p1

    .line 87
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->E()V

    .line 90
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/an$d;->d(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method

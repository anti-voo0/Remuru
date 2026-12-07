.class public final Landroidx/compose/material/f6;
.super Ljava/lang/Object;
.source "AppBar.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final a:Landroidx/compose/material/f6;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static b:Lkotlin/jvm/functions/Function3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function3<",
            "Landroidx/compose/foundation/layout/f9;",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private static c:Lkotlin/jvm/functions/Function3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function3<",
            "Landroidx/compose/foundation/layout/f9;",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material/f6;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/material/f6;->a:Landroidx/compose/material/f6;

    .line 8
    new-instance v0, Landroidx/compose/material/d6;

    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 13
    new-instance v1, Landroidx/compose/runtime/internal/z;

    .line 15
    const v2, 0x100c7e83

    .line 18
    const/4 v3, 0x0

    .line 19
    invoke-direct {v1, v2, v3, v0}, Landroidx/compose/runtime/internal/z;-><init>(IZLjava/lang/Object;)V

    .line 22
    sput-object v1, Landroidx/compose/material/f6;->b:Lkotlin/jvm/functions/Function3;

    .line 24
    new-instance v0, Landroidx/compose/material/e6;

    .line 26
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 29
    new-instance v1, Landroidx/compose/runtime/internal/z;

    .line 31
    const v2, 0x4b1c13bb    # 1.0228667E7f

    .line 34
    invoke-direct {v1, v2, v3, v0}, Landroidx/compose/runtime/internal/z;-><init>(IZLjava/lang/Object;)V

    .line 37
    sput-object v1, Landroidx/compose/material/f6;->c:Lkotlin/jvm/functions/Function3;

    .line 39
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static synthetic a(Landroidx/compose/foundation/layout/f9;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/material/f6;->e(Landroidx/compose/foundation/layout/f9;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Landroidx/compose/foundation/layout/f9;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/material/f6;->f(Landroidx/compose/foundation/layout/f9;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final e(Landroidx/compose/foundation/layout/f9;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 1
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1d71
        key = 0x4b1c13bb
        startOffset = 0x1d6f
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 p0, p2, 0x11

    .line 3
    const/16 v0, 0x10

    .line 5
    if-eq p0, v0, :cond_0

    .line 7
    const/4 p0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    :goto_0
    and-int/lit8 v0, p2, 0x1

    .line 12
    invoke-interface {p1, p0, v0}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 15
    move-result p0

    .line 16
    if-eqz p0, :cond_2

    .line 18
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 21
    move-result p0

    .line 22
    if-eqz p0, :cond_1

    .line 24
    const/4 p0, -0x1

    .line 25
    const-string p1, "androidx.compose.material.ComposableSingletons$AppBarKt.lambda$1260131259.<anonymous> (AppBar.kt:164)"

    .line 27
    const v0, 0x4b1c13bb    # 1.0228667E7f

    .line 30
    invoke-static {v0, p2, p0, p1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 33
    :cond_1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 36
    move-result p0

    .line 37
    if-eqz p0, :cond_3

    .line 39
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 42
    goto :goto_1

    .line 43
    :cond_2
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->E()V

    .line 46
    :cond_3
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 48
    return-object p0
.end method

.method private static final f(Landroidx/compose/foundation/layout/f9;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 1
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x10c5
        key = 0x100c7e83
        startOffset = 0x10c3
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 p0, p2, 0x11

    .line 3
    const/16 v0, 0x10

    .line 5
    if-eq p0, v0, :cond_0

    .line 7
    const/4 p0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    :goto_0
    and-int/lit8 v0, p2, 0x1

    .line 12
    invoke-interface {p1, p0, v0}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 15
    move-result p0

    .line 16
    if-eqz p0, :cond_2

    .line 18
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 21
    move-result p0

    .line 22
    if-eqz p0, :cond_1

    .line 24
    const/4 p0, -0x1

    .line 25
    const-string p1, "androidx.compose.material.ComposableSingletons$AppBarKt.lambda$269254275.<anonymous> (AppBar.kt:88)"

    .line 27
    const v0, 0x100c7e83

    .line 30
    invoke-static {v0, p2, p0, p1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 33
    :cond_1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 36
    move-result p0

    .line 37
    if-eqz p0, :cond_3

    .line 39
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 42
    goto :goto_1

    .line 43
    :cond_2
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->E()V

    .line 46
    :cond_3
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 48
    return-object p0
.end method


# virtual methods
.method public final c()Lkotlin/jvm/functions/Function3;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function3<",
            "Landroidx/compose/foundation/layout/f9;",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material/f6;->c:Lkotlin/jvm/functions/Function3;

    .line 3
    return-object v0
.end method

.method public final d()Lkotlin/jvm/functions/Function3;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function3<",
            "Landroidx/compose/foundation/layout/f9;",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material/f6;->b:Lkotlin/jvm/functions/Function3;

    .line 3
    return-object v0
.end method

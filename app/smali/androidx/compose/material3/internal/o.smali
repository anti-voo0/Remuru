.class public final Landroidx/compose/material3/internal/o;
.super Ljava/lang/Object;
.source "AccessibilityUtil.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAccessibilityUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AccessibilityUtil.kt\nandroidx/compose/material3/internal/AccessibilityUtilKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,78:1\n113#2:79\n113#2:80\n*S KotlinDebug\n*F\n+ 1 AccessibilityUtil.kt\nandroidx/compose/material3/internal/AccessibilityUtilKt\n*L\n28#1:79\n29#1:80\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\t\" \u0010\u0007\u001a\u00020\u00008\u0000X\u0081\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0001\u0010\u0002\u0012\u0004\u0008\u0005\u0010\u0006\u001a\u0004\u0008\u0003\u0010\u0004\" \u0010\u000b\u001a\u00020\u00008\u0000X\u0081\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0008\u0010\u0002\u0012\u0004\u0008\n\u0010\u0006\u001a\u0004\u0008\t\u0010\u0004\"\u001a\u0010\u0011\u001a\u00020\u000c8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\r\u0010\u000e\u001a\u0004\u0008\u000f\u0010\u0010\"\u001a\u0010\u0014\u001a\u00020\u000c8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010\u000e\u001a\u0004\u0008\u0013\u0010\u0010\u00a8\u0006\u0015"
    }
    d2 = {
        "Landroidx/compose/ui/unit/i;",
        "a",
        "F",
        "m",
        "()F",
        "n",
        "()V",
        "HorizontalSemanticsBoundsPadding",
        "b",
        "q",
        "r",
        "VerticalSemanticsBoundsPadding",
        "Landroidx/compose/ui/g0;",
        "c",
        "Landroidx/compose/ui/g0;",
        "o",
        "()Landroidx/compose/ui/g0;",
        "IncreaseHorizontalSemanticsBounds",
        "d",
        "p",
        "IncreaseVerticalSemanticsBounds",
        "material3"
    }
    k = 0x2
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nAccessibilityUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AccessibilityUtil.kt\nandroidx/compose/material3/internal/AccessibilityUtilKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,78:1\n113#2:79\n113#2:80\n*S KotlinDebug\n*F\n+ 1 AccessibilityUtil.kt\nandroidx/compose/material3/internal/AccessibilityUtilKt\n*L\n28#1:79\n29#1:80\n*E\n"
    }
.end annotation


# static fields
.field private static final a:F

.field private static final b:F

.field private static final c:Landroidx/compose/ui/g0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final d:Landroidx/compose/ui/g0;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .prologue
    .line 1
    const/16 v0, 0xa

    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, Landroidx/compose/material3/internal/o;->a:F

    .line 6
    sput v0, Landroidx/compose/material3/internal/o;->b:F

    .line 8
    sget-object v1, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 10
    new-instance v2, Landroidx/compose/material3/internal/j;

    .line 12
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 15
    invoke-static {v1, v2}, Landroidx/compose/ui/layout/v0;->a(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;)Landroidx/compose/ui/g0;

    .line 18
    move-result-object v2

    .line 19
    new-instance v3, Landroidx/compose/material3/internal/k;

    .line 21
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 24
    const/4 v4, 0x1

    .line 25
    invoke-static {v2, v4, v3}, Landroidx/compose/ui/semantics/y;->e(Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 28
    move-result-object v2

    .line 29
    const/4 v3, 0x2

    .line 30
    const/4 v5, 0x0

    .line 31
    const/4 v6, 0x0

    .line 32
    invoke-static {v2, v0, v5, v3, v6}, Landroidx/compose/foundation/layout/d8;->u(Landroidx/compose/ui/g0;FFILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 35
    move-result-object v2

    .line 36
    sput-object v2, Landroidx/compose/material3/internal/o;->c:Landroidx/compose/ui/g0;

    .line 38
    new-instance v2, Landroidx/compose/material3/internal/l;

    .line 40
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 43
    invoke-static {v1, v2}, Landroidx/compose/ui/layout/v0;->a(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;)Landroidx/compose/ui/g0;

    .line 46
    move-result-object v1

    .line 47
    new-instance v2, Landroidx/compose/material3/internal/m;

    .line 49
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 52
    invoke-static {v1, v4, v2}, Landroidx/compose/ui/semantics/y;->e(Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 55
    move-result-object v1

    .line 56
    invoke-static {v1, v5, v0, v4, v6}, Landroidx/compose/foundation/layout/d8;->u(Landroidx/compose/ui/g0;FFILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 59
    move-result-object v0

    .line 60
    sput-object v0, Landroidx/compose/material3/internal/o;->d:Landroidx/compose/ui/g0;

    .line 62
    return-void
.end method

.method public static a(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method public static synthetic b(Landroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/material3/internal/o;->h(Landroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static c(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method public static synthetic d(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;Landroidx/compose/ui/unit/c;)Landroidx/compose/ui/layout/g1;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/material3/internal/o;->j(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;Landroidx/compose/ui/unit/c;)Landroidx/compose/ui/layout/g1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(Landroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/material3/internal/o;->k(Landroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;Landroidx/compose/ui/unit/c;)Landroidx/compose/ui/layout/g1;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/material3/internal/o;->g(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;Landroidx/compose/ui/unit/c;)Landroidx/compose/ui/layout/g1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final g(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;Landroidx/compose/ui/unit/c;)Landroidx/compose/ui/layout/g1;
    .locals 8

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/internal/o;->a:F

    .line 3
    invoke-interface {p0, v0}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 6
    move-result v0

    .line 7
    invoke-virtual {p2}, Landroidx/compose/ui/unit/c;->x()J

    .line 10
    move-result-wide v1

    .line 11
    mul-int/lit8 p2, v0, 0x2

    .line 13
    const/4 v3, 0x0

    .line 14
    invoke-static {v1, v2, p2, v3}, Landroidx/compose/ui/unit/d;->q(JII)J

    .line 17
    move-result-wide v1

    .line 18
    invoke-interface {p1, v1, v2}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 25
    move-result v3

    .line 26
    invoke-virtual {p1}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 29
    move-result v1

    .line 30
    sub-int v2, v1, p2

    .line 32
    new-instance v5, Landroidx/compose/material3/internal/n;

    .line 34
    invoke-direct {v5, p1, v0}, Landroidx/compose/material3/internal/n;-><init>(Landroidx/compose/ui/layout/t2;I)V

    .line 37
    const/4 v7, 0x0

    .line 38
    const/4 v4, 0x0

    .line 39
    const/4 v6, 0x4

    .line 40
    move-object v1, p0

    .line 41
    invoke-static/range {v1 .. v7}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 44
    move-result-object p0

    .line 45
    return-object p0
.end method

.method private static final h(Landroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 7

    .prologue
    .line 1
    neg-int v2, p1

    .line 2
    const/4 v5, 0x4

    .line 3
    const/4 v6, 0x0

    .line 4
    const/4 v3, 0x0

    .line 5
    const/4 v4, 0x0

    .line 6
    move-object v1, p0

    .line 7
    move-object v0, p2

    .line 8
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/t2$a;->P(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 11
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 13
    return-object p0
.end method

.method private static final i(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method private static final j(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;Landroidx/compose/ui/unit/c;)Landroidx/compose/ui/layout/g1;
    .locals 9

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/internal/o;->b:F

    .line 3
    invoke-interface {p0, v0}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 6
    move-result v0

    .line 7
    invoke-virtual {p2}, Landroidx/compose/ui/unit/c;->x()J

    .line 10
    move-result-wide v1

    .line 11
    mul-int/lit8 p2, v0, 0x2

    .line 13
    const/4 v3, 0x0

    .line 14
    invoke-static {v1, v2, v3, p2}, Landroidx/compose/ui/unit/d;->q(JII)J

    .line 17
    move-result-wide v1

    .line 18
    invoke-interface {p1, v1, v2}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 25
    move-result v1

    .line 26
    sub-int v4, v1, p2

    .line 28
    invoke-virtual {p1}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 31
    move-result v3

    .line 32
    new-instance v6, Landroidx/compose/material3/internal/i;

    .line 34
    invoke-direct {v6, p1, v0}, Landroidx/compose/material3/internal/i;-><init>(Landroidx/compose/ui/layout/t2;I)V

    .line 37
    const/4 v8, 0x0

    .line 38
    const/4 v5, 0x0

    .line 39
    const/4 v7, 0x4

    .line 40
    move-object v2, p0

    .line 41
    invoke-static/range {v2 .. v8}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 44
    move-result-object p0

    .line 45
    return-object p0
.end method

.method private static final k(Landroidx/compose/ui/layout/t2;ILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 7

    .prologue
    .line 1
    neg-int v3, p1

    .line 2
    const/4 v5, 0x4

    .line 3
    const/4 v6, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v4, 0x0

    .line 6
    move-object v1, p0

    .line 7
    move-object v0, p2

    .line 8
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/t2$a;->P(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 11
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 13
    return-object p0
.end method

.method private static final l(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method public static final m()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/internal/o;->a:F

    .line 3
    return v0
.end method

.method public static synthetic n()V
    .locals 0
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static final o()Landroidx/compose/ui/g0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material3/internal/o;->c:Landroidx/compose/ui/g0;

    .line 3
    return-object v0
.end method

.method public static final p()Landroidx/compose/ui/g0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material3/internal/o;->d:Landroidx/compose/ui/g0;

    .line 3
    return-object v0
.end method

.method public static final q()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/internal/o;->b:F

    .line 3
    return v0
.end method

.method public static synthetic r()V
    .locals 0
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

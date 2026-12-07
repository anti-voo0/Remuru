.class public final Landroidx/compose/ui/text/p4;
.super Ljava/lang/Object;
.source "TextMeasurerHelper.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTextMeasurerHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextMeasurerHelper.kt\nandroidx/compose/ui/text/TextMeasurerHelperKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,51:1\n75#2:52\n75#2:53\n75#2:54\n1047#3,6:55\n*S KotlinDebug\n*F\n+ 1 TextMeasurerHelper.kt\nandroidx/compose/ui/text/TextMeasurerHelperKt\n*L\n43#1:52\n44#1:53\n45#1:54\n47#1:55,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u001a\u0019\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\"\u0014\u0010\u0006\u001a\u00020\u00008\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u0005\u00a8\u0006\u0007"
    }
    d2 = {
        "",
        "cacheSize",
        "Landroidx/compose/ui/text/o4;",
        "a",
        "(ILandroidx/compose/runtime/h0;II)Landroidx/compose/ui/text/o4;",
        "I",
        "DefaultCacheSize",
        "ui"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nTextMeasurerHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextMeasurerHelper.kt\nandroidx/compose/ui/text/TextMeasurerHelperKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,51:1\n75#2:52\n75#2:53\n75#2:54\n1047#3,6:55\n*S KotlinDebug\n*F\n+ 1 TextMeasurerHelper.kt\nandroidx/compose/ui/text/TextMeasurerHelperKt\n*L\n43#1:52\n44#1:53\n45#1:54\n47#1:55,6\n*E\n"
    }
.end annotation


# static fields
.field private static final a:I = 0x8


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public static final a(ILandroidx/compose/runtime/h0;II)Landroidx/compose/ui/text/o4;
    .locals 6
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x8d6
        key = 0x5bae9057
        startOffset = 0x74a
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    and-int/2addr p3, v0

    .line 3
    if-eqz p3, :cond_0

    .line 5
    sget p0, Landroidx/compose/ui/text/p4;->a:I

    .line 7
    :cond_0
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 10
    move-result p3

    .line 11
    if-eqz p3, :cond_1

    .line 13
    const-string p3, "androidx.compose.ui.text.rememberTextMeasurer (TextMeasurerHelper.kt:41)"

    .line 15
    const v1, 0x5bae9057

    .line 18
    const/4 v2, -0x1

    .line 19
    invoke-static {v1, p2, v2, p3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 22
    :cond_1
    invoke-static {}, Landroidx/compose/ui/platform/o1;->o()Landroidx/compose/runtime/g6;

    .line 25
    move-result-object p3

    .line 26
    invoke-interface {p1, p3}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 29
    move-result-object p3

    .line 30
    check-cast p3, Landroidx/compose/ui/text/font/y$b;

    .line 32
    invoke-static {}, Landroidx/compose/ui/platform/o1;->m()Landroidx/compose/runtime/g6;

    .line 35
    move-result-object v1

    .line 36
    invoke-interface {p1, v1}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 39
    move-result-object v1

    .line 40
    check-cast v1, Landroidx/compose/ui/unit/e;

    .line 42
    invoke-static {}, Landroidx/compose/ui/platform/o1;->u()Landroidx/compose/runtime/g6;

    .line 45
    move-result-object v2

    .line 46
    invoke-interface {p1, v2}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 49
    move-result-object v2

    .line 50
    check-cast v2, Landroidx/compose/ui/unit/x;

    .line 52
    invoke-interface {p1, p3}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 55
    move-result v3

    .line 56
    invoke-interface {p1, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 59
    move-result v4

    .line 60
    or-int/2addr v3, v4

    .line 61
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 64
    move-result v4

    .line 65
    invoke-interface {p1, v4}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 68
    move-result v4

    .line 69
    or-int/2addr v3, v4

    .line 70
    and-int/lit8 v4, p2, 0xe

    .line 72
    xor-int/lit8 v4, v4, 0x6

    .line 74
    const/4 v5, 0x4

    .line 75
    if-le v4, v5, :cond_2

    .line 77
    invoke-interface {p1, p0}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 80
    move-result v4

    .line 81
    if-nez v4, :cond_4

    .line 83
    :cond_2
    and-int/lit8 p2, p2, 0x6

    .line 85
    if-ne p2, v5, :cond_3

    .line 87
    goto :goto_0

    .line 88
    :cond_3
    const/4 v0, 0x0

    .line 89
    :cond_4
    :goto_0
    or-int p2, v3, v0

    .line 91
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 94
    move-result-object v0

    .line 95
    if-nez p2, :cond_5

    .line 97
    sget-object p2, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 99
    invoke-virtual {p2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 102
    move-result-object p2

    .line 103
    if-ne v0, p2, :cond_6

    .line 105
    :cond_5
    new-instance v0, Landroidx/compose/ui/text/o4;

    .line 107
    invoke-direct {v0, p3, v1, v2, p0}, Landroidx/compose/ui/text/o4;-><init>(Landroidx/compose/ui/text/font/y$b;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;I)V

    .line 110
    invoke-interface {p1, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 113
    :cond_6
    check-cast v0, Landroidx/compose/ui/text/o4;

    .line 115
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 118
    move-result p0

    .line 119
    if-eqz p0, :cond_7

    .line 121
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 124
    :cond_7
    return-object v0
.end method

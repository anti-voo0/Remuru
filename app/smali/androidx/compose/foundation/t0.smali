.class public final Landroidx/compose/foundation/t0;
.super Ljava/lang/Object;
.source "BasicTooltip.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nBasicTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicTooltip.kt\nandroidx/compose/foundation/BasicTooltipKt\n+ 2 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,423:1\n615#2:424\n612#2,6:425\n615#2:444\n612#2,6:445\n1047#3,3:431\n1050#3,3:435\n1047#3,6:438\n1047#3,3:451\n1050#3,3:455\n1047#3,6:494\n1047#3,6:500\n1047#3,6:511\n613#4:434\n613#4:454\n70#5:458\n67#5,9:459\n77#5:493\n70#5:517\n67#5,9:518\n77#5:552\n81#6,6:468\n88#6,6:483\n96#6:492\n81#6,6:527\n88#6,6:542\n96#6:551\n402#7,9:474\n411#7,3:489\n402#7,9:533\n411#7,3:548\n68#8,5:506\n*S KotlinDebug\n*F\n+ 1 BasicTooltip.kt\nandroidx/compose/foundation/BasicTooltipKt\n*L\n86#1:424\n86#1:425,6\n146#1:444\n146#1:445,6\n86#1:431,3\n86#1:435,3\n106#1:438,6\n146#1:451,3\n146#1:455,3\n171#1:494,6\n279#1:500,6\n180#1:511,6\n86#1:434\n146#1:454\n148#1:458\n148#1:459,9\n148#1:493\n178#1:517\n178#1:518,9\n178#1:552\n148#1:468,6\n148#1:483,6\n148#1:492\n178#1:527,6\n178#1:542,6\n178#1:551\n148#1:474,9\n148#1:489,3\n178#1:533,9\n178#1:548,3\n106#1:506,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u001am\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002\u00a2\u0006\u0002\u0008\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0002\u0010\u000c\u001a\u00020\n2\u0008\u0008\u0002\u0010\r\u001a\u00020\n2\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002\u00a2\u0006\u0002\u0008\u0004H\u0007\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\u001ac\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002\u00a2\u0006\u0002\u0008\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0002\u0010\u000c\u001a\u00020\n2\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002\u00a2\u0006\u0002\u0008\u0004H\u0007\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\u001aD\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u000c\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\n2\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002\u00a2\u0006\u0002\u0008\u0004H\u0003\u00a2\u0006\u0004\u0008\u0013\u0010\u0014\u001aB\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\n2\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002\u00a2\u0006\u0002\u0008\u0004H\u0003\u00a2\u0006\u0004\u0008\u0017\u0010\u0018\u001a#\u0010\u001a\u001a\u00020\u0008*\u00020\u00082\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001b\u001a3\u0010\u001e\u001a\u00020\u0008*\u00020\u00082\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001f\u001a-\u0010$\u001a\u00020\u00062\u0008\u0008\u0002\u0010 \u001a\u00020\n2\u0008\u0008\u0002\u0010!\u001a\u00020\n2\u0008\u0008\u0002\u0010#\u001a\u00020\"H\u0007\u00a2\u0006\u0004\u0008$\u0010%\u001a-\u0010&\u001a\u00020\u00062\u0008\u0008\u0002\u0010 \u001a\u00020\n2\u0008\u0008\u0002\u0010!\u001a\u00020\n2\u0008\u0008\u0002\u0010#\u001a\u00020\"H\u0007\u00a2\u0006\u0004\u0008&\u0010\'\u00a8\u0006("
    }
    d2 = {
        "Landroidx/compose/ui/window/v;",
        "positionProvider",
        "Lkotlin/Function0;",
        "",
        "Landroidx/compose/runtime/q;",
        "tooltip",
        "Landroidx/compose/foundation/u0;",
        "state",
        "Landroidx/compose/ui/g0;",
        "modifier",
        "",
        "focusable",
        "enableUserInput",
        "propagateMinConstraints",
        "content",
        "m",
        "(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/u0;Landroidx/compose/ui/g0;ZZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V",
        "l",
        "(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/u0;Landroidx/compose/ui/g0;ZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V",
        "y",
        "(ZLandroidx/compose/foundation/u0;ZLandroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V",
        "Lkotlinx/coroutines/r0;",
        "scope",
        "t",
        "(Landroidx/compose/ui/window/v;Landroidx/compose/foundation/u0;Lkotlinx/coroutines/r0;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V",
        "enabled",
        "D",
        "(Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/u0;)Landroidx/compose/ui/g0;",
        "",
        "label",
        "A",
        "(Landroidx/compose/ui/g0;Ljava/lang/String;ZLandroidx/compose/foundation/u0;Lkotlinx/coroutines/r0;)Landroidx/compose/ui/g0;",
        "initialIsVisible",
        "isPersistent",
        "Landroidx/compose/foundation/a5;",
        "mutatorMutex",
        "E",
        "(ZZLandroidx/compose/foundation/a5;Landroidx/compose/runtime/h0;II)Landroidx/compose/foundation/u0;",
        "r",
        "(ZZLandroidx/compose/foundation/a5;)Landroidx/compose/foundation/u0;",
        "foundation"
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
        "SMAP\nBasicTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicTooltip.kt\nandroidx/compose/foundation/BasicTooltipKt\n+ 2 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,423:1\n615#2:424\n612#2,6:425\n615#2:444\n612#2,6:445\n1047#3,3:431\n1050#3,3:435\n1047#3,6:438\n1047#3,3:451\n1050#3,3:455\n1047#3,6:494\n1047#3,6:500\n1047#3,6:511\n613#4:434\n613#4:454\n70#5:458\n67#5,9:459\n77#5:493\n70#5:517\n67#5,9:518\n77#5:552\n81#6,6:468\n88#6,6:483\n96#6:492\n81#6,6:527\n88#6,6:542\n96#6:551\n402#7,9:474\n411#7,3:489\n402#7,9:533\n411#7,3:548\n68#8,5:506\n*S KotlinDebug\n*F\n+ 1 BasicTooltip.kt\nandroidx/compose/foundation/BasicTooltipKt\n*L\n86#1:424\n86#1:425,6\n146#1:444\n146#1:445,6\n86#1:431,3\n86#1:435,3\n106#1:438,6\n146#1:451,3\n146#1:455,3\n171#1:494,6\n279#1:500,6\n180#1:511,6\n86#1:434\n146#1:454\n148#1:458\n148#1:459,9\n148#1:493\n178#1:517\n178#1:518,9\n178#1:552\n148#1:468,6\n148#1:483,6\n148#1:492\n178#1:527,6\n178#1:542,6\n178#1:551\n148#1:474,9\n148#1:489,3\n178#1:533,9\n178#1:548,3\n106#1:506,5\n*E\n"
    }
.end annotation


# direct methods
.method private static final A(Landroidx/compose/ui/g0;Ljava/lang/String;ZLandroidx/compose/foundation/u0;Lkotlinx/coroutines/r0;)Landroidx/compose/ui/g0;
    .locals 0

    .prologue
    .line 1
    if-eqz p2, :cond_0

    .line 3
    new-instance p2, Landroidx/compose/foundation/h0;

    .line 5
    invoke-direct {p2, p1, p4, p3}, Landroidx/compose/foundation/h0;-><init>(Ljava/lang/String;Lkotlinx/coroutines/r0;Landroidx/compose/foundation/u0;)V

    .line 8
    const/4 p1, 0x1

    .line 9
    invoke-static {p0, p1, p2}, Landroidx/compose/ui/semantics/y;->e(Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 12
    move-result-object p0

    .line 13
    :cond_0
    return-object p0
.end method

.method private static final B(Ljava/lang/String;Lkotlinx/coroutines/r0;Landroidx/compose/foundation/u0;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/f0;

    .line 3
    invoke-direct {v0, p1, p2}, Landroidx/compose/foundation/f0;-><init>(Lkotlinx/coroutines/r0;Landroidx/compose/foundation/u0;)V

    .line 6
    invoke-static {p3, p0, v0}, Landroidx/compose/ui/semantics/h0;->b1(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V

    .line 9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    return-object p0
.end method

.method private static final C(Lkotlinx/coroutines/r0;Landroidx/compose/foundation/u0;)Z
    .locals 6

    .prologue
    .line 1
    new-instance v3, Landroidx/compose/foundation/t0$c;

    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {v3, p1, v0}, Landroidx/compose/foundation/t0$c;-><init>(Landroidx/compose/foundation/u0;Lkotlin/coroutines/Continuation;)V

    .line 7
    const/4 v4, 0x3

    .line 8
    const/4 v5, 0x0

    .line 9
    const/4 v1, 0x0

    .line 10
    const/4 v2, 0x0

    .line 11
    move-object v0, p0

    .line 12
    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 15
    const/4 p0, 0x1

    .line 16
    return p0
.end method

.method private static final D(Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/u0;)Landroidx/compose/ui/g0;
    .locals 0

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    new-instance p1, Landroidx/compose/foundation/t0$d;

    .line 5
    invoke-direct {p1, p2}, Landroidx/compose/foundation/t0$d;-><init>(Landroidx/compose/foundation/u0;)V

    .line 8
    invoke-static {p0, p2, p1}, Landroidx/compose/ui/input/pointer/a1;->e(Landroidx/compose/ui/g0;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)Landroidx/compose/ui/g0;

    .line 11
    move-result-object p0

    .line 12
    new-instance p1, Landroidx/compose/foundation/t0$e;

    .line 14
    invoke-direct {p1, p2}, Landroidx/compose/foundation/t0$e;-><init>(Landroidx/compose/foundation/u0;)V

    .line 17
    invoke-static {p0, p2, p1}, Landroidx/compose/ui/input/pointer/a1;->e(Landroidx/compose/ui/g0;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)Landroidx/compose/ui/g0;

    .line 20
    move-result-object p0

    .line 21
    :cond_0
    return-object p0
.end method

.method public static final E(ZZLandroidx/compose/foundation/a5;Landroidx/compose/runtime/h0;II)Landroidx/compose/foundation/u0;
    .locals 4
    .param p2    # Landroidx/compose/foundation/a5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/foundation/w2;
    .end annotation

    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x29d9
        key = 0x42fcbc9d
        startOffset = 0x2834
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p5, 0x1

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    move p0, v1

    .line 7
    :cond_0
    and-int/lit8 v0, p5, 0x2

    .line 9
    const/4 v2, 0x1

    .line 10
    if-eqz v0, :cond_1

    .line 12
    move p1, v2

    .line 13
    :cond_1
    and-int/lit8 p5, p5, 0x4

    .line 15
    if-eqz p5, :cond_2

    .line 17
    sget-object p2, Landroidx/compose/foundation/e0;->a:Landroidx/compose/foundation/e0;

    .line 19
    invoke-virtual {p2}, Landroidx/compose/foundation/e0;->a()Landroidx/compose/foundation/a5;

    .line 22
    move-result-object p2

    .line 23
    :cond_2
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 26
    move-result p5

    .line 27
    if-eqz p5, :cond_3

    .line 29
    const-string p5, "androidx.compose.foundation.rememberBasicTooltipState (BasicTooltip.kt:278)"

    .line 31
    const v0, 0x42fcbc9d

    .line 34
    const/4 v3, -0x1

    .line 35
    invoke-static {v0, p4, v3, p5}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 38
    :cond_3
    and-int/lit8 p5, p4, 0x70

    .line 40
    xor-int/lit8 p5, p5, 0x30

    .line 42
    const/16 v0, 0x20

    .line 44
    if-le p5, v0, :cond_4

    .line 46
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 49
    move-result p5

    .line 50
    if-nez p5, :cond_5

    .line 52
    :cond_4
    and-int/lit8 p5, p4, 0x30

    .line 54
    if-ne p5, v0, :cond_6

    .line 56
    :cond_5
    move p5, v2

    .line 57
    goto :goto_0

    .line 58
    :cond_6
    move p5, v1

    .line 59
    :goto_0
    and-int/lit16 v0, p4, 0x380

    .line 61
    xor-int/lit16 v0, v0, 0x180

    .line 63
    const/16 v3, 0x100

    .line 65
    if-le v0, v3, :cond_7

    .line 67
    invoke-interface {p3, p2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 70
    move-result v0

    .line 71
    if-nez v0, :cond_8

    .line 73
    :cond_7
    and-int/lit16 p4, p4, 0x180

    .line 75
    if-ne p4, v3, :cond_9

    .line 77
    :cond_8
    move v1, v2

    .line 78
    :cond_9
    or-int p4, p5, v1

    .line 80
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 83
    move-result-object p5

    .line 84
    if-nez p4, :cond_a

    .line 86
    sget-object p4, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 88
    invoke-virtual {p4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 91
    move-result-object p4

    .line 92
    if-ne p5, p4, :cond_b

    .line 94
    :cond_a
    new-instance p5, Landroidx/compose/foundation/v0;

    .line 96
    invoke-direct {p5, p0, p1, p2}, Landroidx/compose/foundation/v0;-><init>(ZZLandroidx/compose/foundation/a5;)V

    .line 99
    invoke-interface {p3, p5}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 102
    :cond_b
    check-cast p5, Landroidx/compose/foundation/v0;

    .line 104
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 107
    move-result p0

    .line 108
    if-eqz p0, :cond_c

    .line 110
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 113
    :cond_c
    return-object p5
.end method

.method public static a(Landroidx/compose/foundation/u0;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;
    .locals 0

    .prologue
    .line 1
    new-instance p1, Landroidx/compose/foundation/t0$a;

    .line 3
    invoke-direct {p1, p0}, Landroidx/compose/foundation/t0$a;-><init>(Landroidx/compose/foundation/u0;)V

    .line 6
    return-object p1
.end method

.method public static synthetic b(Lkotlinx/coroutines/r0;Landroidx/compose/foundation/u0;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/t0;->C(Lkotlinx/coroutines/r0;Landroidx/compose/foundation/u0;)Z

    .line 4
    const/4 p0, 0x1

    .line 5
    return p0
.end method

.method public static synthetic c(Ljava/lang/String;Lkotlinx/coroutines/r0;Landroidx/compose/foundation/u0;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/foundation/t0;->B(Ljava/lang/String;Lkotlinx/coroutines/r0;Landroidx/compose/foundation/u0;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Ljava/lang/String;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/t0;->w(Ljava/lang/String;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(Landroidx/compose/ui/window/v;Landroidx/compose/foundation/u0;Lkotlinx/coroutines/r0;ZLkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p7}, Landroidx/compose/foundation/t0;->x(Landroidx/compose/ui/window/v;Landroidx/compose/foundation/u0;Lkotlinx/coroutines/r0;ZLkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f(Landroidx/compose/foundation/u0;Landroidx/compose/ui/window/v;Lkotlinx/coroutines/r0;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p7}, Landroidx/compose/foundation/t0;->n(Landroidx/compose/foundation/u0;Landroidx/compose/ui/window/v;Lkotlinx/coroutines/r0;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic g(ZLandroidx/compose/foundation/u0;ZLandroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p8}, Landroidx/compose/foundation/t0;->z(ZLandroidx/compose/foundation/u0;ZLandroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic h(Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/foundation/t0;->v(Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic i(Landroidx/compose/foundation/u0;Lkotlinx/coroutines/r0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/t0;->u(Landroidx/compose/foundation/u0;Lkotlinx/coroutines/r0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic j(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/u0;Landroidx/compose/ui/g0;ZZLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p10}, Landroidx/compose/foundation/t0;->q(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/u0;Landroidx/compose/ui/g0;ZZLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic k(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/u0;Landroidx/compose/ui/g0;ZZZLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p11}, Landroidx/compose/foundation/t0;->p(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/u0;Landroidx/compose/ui/g0;ZZZLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic l(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/u0;Landroidx/compose/ui/g0;ZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
    .locals 20
    .annotation build Landroidx/compose/foundation/w2;
    .end annotation

    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x149b
        key = 0xbafac34
        startOffset = 0x1260
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Maintained for binary compatibility. Use version with propagateMinConstraints instead."
    .end annotation

    .prologue
    .line 1
    move/from16 v8, p8

    .line 3
    const v0, 0xbafac34

    .line 6
    move-object/from16 v1, p7

    .line 8
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 11
    move-result-object v1

    .line 12
    and-int/lit8 v2, v8, 0x6

    .line 14
    move-object/from16 v9, p0

    .line 16
    if-nez v2, :cond_1

    .line 18
    invoke-interface {v1, v9}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_0

    .line 24
    const/4 v2, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v2, 0x2

    .line 27
    :goto_0
    or-int/2addr v2, v8

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move v2, v8

    .line 30
    :goto_1
    and-int/lit8 v3, v8, 0x30

    .line 32
    move-object/from16 v10, p1

    .line 34
    if-nez v3, :cond_3

    .line 36
    invoke-interface {v1, v10}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 39
    move-result v3

    .line 40
    if-eqz v3, :cond_2

    .line 42
    const/16 v3, 0x20

    .line 44
    goto :goto_2

    .line 45
    :cond_2
    const/16 v3, 0x10

    .line 47
    :goto_2
    or-int/2addr v2, v3

    .line 48
    :cond_3
    and-int/lit16 v3, v8, 0x180

    .line 50
    move-object/from16 v11, p2

    .line 52
    if-nez v3, :cond_5

    .line 54
    invoke-interface {v1, v11}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 57
    move-result v3

    .line 58
    if-eqz v3, :cond_4

    .line 60
    const/16 v3, 0x100

    .line 62
    goto :goto_3

    .line 63
    :cond_4
    const/16 v3, 0x80

    .line 65
    :goto_3
    or-int/2addr v2, v3

    .line 66
    :cond_5
    and-int/lit8 v3, p9, 0x8

    .line 68
    if-eqz v3, :cond_7

    .line 70
    or-int/lit16 v2, v2, 0xc00

    .line 72
    :cond_6
    move-object/from16 v4, p3

    .line 74
    goto :goto_5

    .line 75
    :cond_7
    and-int/lit16 v4, v8, 0xc00

    .line 77
    if-nez v4, :cond_6

    .line 79
    move-object/from16 v4, p3

    .line 81
    invoke-interface {v1, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 84
    move-result v5

    .line 85
    if-eqz v5, :cond_8

    .line 87
    const/16 v5, 0x800

    .line 89
    goto :goto_4

    .line 90
    :cond_8
    const/16 v5, 0x400

    .line 92
    :goto_4
    or-int/2addr v2, v5

    .line 93
    :goto_5
    and-int/lit8 v5, p9, 0x10

    .line 95
    if-eqz v5, :cond_a

    .line 97
    or-int/lit16 v2, v2, 0x6000

    .line 99
    :cond_9
    move/from16 v6, p4

    .line 101
    goto :goto_7

    .line 102
    :cond_a
    and-int/lit16 v6, v8, 0x6000

    .line 104
    if-nez v6, :cond_9

    .line 106
    move/from16 v6, p4

    .line 108
    invoke-interface {v1, v6}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 111
    move-result v7

    .line 112
    if-eqz v7, :cond_b

    .line 114
    const/16 v7, 0x4000

    .line 116
    goto :goto_6

    .line 117
    :cond_b
    const/16 v7, 0x2000

    .line 119
    :goto_6
    or-int/2addr v2, v7

    .line 120
    :goto_7
    and-int/lit8 v7, p9, 0x20

    .line 122
    const/high16 v12, 0x30000

    .line 124
    if-eqz v7, :cond_d

    .line 126
    or-int/2addr v2, v12

    .line 127
    :cond_c
    move/from16 v12, p5

    .line 129
    goto :goto_9

    .line 130
    :cond_d
    and-int/2addr v12, v8

    .line 131
    if-nez v12, :cond_c

    .line 133
    move/from16 v12, p5

    .line 135
    invoke-interface {v1, v12}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 138
    move-result v13

    .line 139
    if-eqz v13, :cond_e

    .line 141
    const/high16 v13, 0x20000

    .line 143
    goto :goto_8

    .line 144
    :cond_e
    const/high16 v13, 0x10000

    .line 146
    :goto_8
    or-int/2addr v2, v13

    .line 147
    :goto_9
    const/high16 v13, 0x180000

    .line 149
    and-int v14, v8, v13

    .line 151
    if-nez v14, :cond_10

    .line 153
    move-object/from16 v14, p6

    .line 155
    invoke-interface {v1, v14}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 158
    move-result v15

    .line 159
    if-eqz v15, :cond_f

    .line 161
    const/high16 v15, 0x100000

    .line 163
    goto :goto_a

    .line 164
    :cond_f
    const/high16 v15, 0x80000

    .line 166
    :goto_a
    or-int/2addr v2, v15

    .line 167
    goto :goto_b

    .line 168
    :cond_10
    move-object/from16 v14, p6

    .line 170
    :goto_b
    const v15, 0x92493

    .line 173
    and-int/2addr v15, v2

    .line 174
    move/from16 p7, v13

    .line 176
    const v13, 0x92492

    .line 179
    const/16 v16, 0x1

    .line 181
    if-eq v15, v13, :cond_11

    .line 183
    move/from16 v13, v16

    .line 185
    goto :goto_c

    .line 186
    :cond_11
    const/4 v13, 0x0

    .line 187
    :goto_c
    and-int/lit8 v15, v2, 0x1

    .line 189
    invoke-interface {v1, v13, v15}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 192
    move-result v13

    .line 193
    if-eqz v13, :cond_17

    .line 195
    if-eqz v3, :cond_12

    .line 197
    sget-object v3, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 199
    move-object v12, v3

    .line 200
    goto :goto_d

    .line 201
    :cond_12
    move-object v12, v4

    .line 202
    :goto_d
    if-eqz v5, :cond_13

    .line 204
    move/from16 v13, v16

    .line 206
    goto :goto_e

    .line 207
    :cond_13
    move v13, v6

    .line 208
    :goto_e
    if-eqz v7, :cond_14

    .line 210
    move/from16 v14, v16

    .line 212
    goto :goto_f

    .line 213
    :cond_14
    move/from16 v14, p5

    .line 215
    :goto_f
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 218
    move-result v3

    .line 219
    if-eqz v3, :cond_15

    .line 221
    const/4 v3, -0x1

    .line 222
    const-string v4, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.kt:123)"

    .line 224
    invoke-static {v0, v2, v3, v4}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 227
    :cond_15
    and-int/lit8 v0, v2, 0xe

    .line 229
    or-int v0, v0, p7

    .line 231
    and-int/lit8 v3, v2, 0x70

    .line 233
    or-int/2addr v0, v3

    .line 234
    and-int/lit16 v3, v2, 0x380

    .line 236
    or-int/2addr v0, v3

    .line 237
    and-int/lit16 v3, v2, 0x1c00

    .line 239
    or-int/2addr v0, v3

    .line 240
    const v3, 0xe000

    .line 243
    and-int/2addr v3, v2

    .line 244
    or-int/2addr v0, v3

    .line 245
    const/high16 v3, 0x70000

    .line 247
    and-int/2addr v3, v2

    .line 248
    or-int/2addr v0, v3

    .line 249
    shl-int/lit8 v2, v2, 0x3

    .line 251
    const/high16 v3, 0x1c00000

    .line 253
    and-int/2addr v2, v3

    .line 254
    or-int v18, v0, v2

    .line 256
    const/16 v19, 0x0

    .line 258
    const/4 v15, 0x0

    .line 259
    move-object/from16 v16, p6

    .line 261
    move-object/from16 v17, v1

    .line 263
    invoke-static/range {v9 .. v19}, Landroidx/compose/foundation/t0;->m(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/u0;Landroidx/compose/ui/g0;ZZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 266
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 269
    move-result v0

    .line 270
    if-eqz v0, :cond_16

    .line 272
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 275
    :cond_16
    move-object v4, v12

    .line 276
    move v5, v13

    .line 277
    move v6, v14

    .line 278
    goto :goto_10

    .line 279
    :cond_17
    move-object/from16 v17, v1

    .line 281
    invoke-interface/range {v17 .. v17}, Landroidx/compose/runtime/h0;->E()V

    .line 284
    move v5, v6

    .line 285
    move/from16 v6, p5

    .line 287
    :goto_10
    invoke-interface/range {v17 .. v17}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 290
    move-result-object v10

    .line 291
    if-eqz v10, :cond_18

    .line 293
    new-instance v0, Landroidx/compose/foundation/g0;

    .line 295
    move-object/from16 v1, p0

    .line 297
    move-object/from16 v2, p1

    .line 299
    move-object/from16 v3, p2

    .line 301
    move-object/from16 v7, p6

    .line 303
    move/from16 v9, p9

    .line 305
    invoke-direct/range {v0 .. v9}, Landroidx/compose/foundation/g0;-><init>(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/u0;Landroidx/compose/ui/g0;ZZLkotlin/jvm/functions/Function2;II)V

    .line 308
    check-cast v10, Landroidx/compose/runtime/m6;

    .line 310
    invoke-virtual {v10, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 313
    :cond_18
    return-void
.end method

.method public static final m(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/u0;Landroidx/compose/ui/g0;ZZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
    .locals 18
    .param p0    # Landroidx/compose/ui/window/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/u0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/foundation/w2;
    .end annotation

    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1193
        key = -0x2052b070
        startOffset = 0xe09
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/window/v;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/foundation/u0;",
            "Landroidx/compose/ui/g0;",
            "ZZZ",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p2

    .line 3
    move/from16 v9, p9

    .line 5
    const v0, -0x2052b070

    .line 8
    move-object/from16 v2, p8

    .line 10
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 13
    move-result-object v7

    .line 14
    and-int/lit8 v2, v9, 0x6

    .line 16
    if-nez v2, :cond_1

    .line 18
    move-object/from16 v2, p0

    .line 20
    invoke-interface {v7, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 23
    move-result v3

    .line 24
    if-eqz v3, :cond_0

    .line 26
    const/4 v3, 0x4

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v3, 0x2

    .line 29
    :goto_0
    or-int/2addr v3, v9

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move-object/from16 v2, p0

    .line 33
    move v3, v9

    .line 34
    :goto_1
    and-int/lit8 v4, v9, 0x30

    .line 36
    move-object/from16 v5, p1

    .line 38
    if-nez v4, :cond_3

    .line 40
    invoke-interface {v7, v5}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 43
    move-result v4

    .line 44
    if-eqz v4, :cond_2

    .line 46
    const/16 v4, 0x20

    .line 48
    goto :goto_2

    .line 49
    :cond_2
    const/16 v4, 0x10

    .line 51
    :goto_2
    or-int/2addr v3, v4

    .line 52
    :cond_3
    and-int/lit16 v4, v9, 0x180

    .line 54
    if-nez v4, :cond_5

    .line 56
    invoke-interface {v7, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 59
    move-result v4

    .line 60
    if-eqz v4, :cond_4

    .line 62
    const/16 v4, 0x100

    .line 64
    goto :goto_3

    .line 65
    :cond_4
    const/16 v4, 0x80

    .line 67
    :goto_3
    or-int/2addr v3, v4

    .line 68
    :cond_5
    and-int/lit8 v4, p10, 0x8

    .line 70
    if-eqz v4, :cond_7

    .line 72
    or-int/lit16 v3, v3, 0xc00

    .line 74
    :cond_6
    move-object/from16 v6, p3

    .line 76
    goto :goto_5

    .line 77
    :cond_7
    and-int/lit16 v6, v9, 0xc00

    .line 79
    if-nez v6, :cond_6

    .line 81
    move-object/from16 v6, p3

    .line 83
    invoke-interface {v7, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 86
    move-result v10

    .line 87
    if-eqz v10, :cond_8

    .line 89
    const/16 v10, 0x800

    .line 91
    goto :goto_4

    .line 92
    :cond_8
    const/16 v10, 0x400

    .line 94
    :goto_4
    or-int/2addr v3, v10

    .line 95
    :goto_5
    and-int/lit8 v10, p10, 0x10

    .line 97
    if-eqz v10, :cond_a

    .line 99
    or-int/lit16 v3, v3, 0x6000

    .line 101
    :cond_9
    move/from16 v11, p4

    .line 103
    goto :goto_7

    .line 104
    :cond_a
    and-int/lit16 v11, v9, 0x6000

    .line 106
    if-nez v11, :cond_9

    .line 108
    move/from16 v11, p4

    .line 110
    invoke-interface {v7, v11}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 113
    move-result v12

    .line 114
    if-eqz v12, :cond_b

    .line 116
    const/16 v12, 0x4000

    .line 118
    goto :goto_6

    .line 119
    :cond_b
    const/16 v12, 0x2000

    .line 121
    :goto_6
    or-int/2addr v3, v12

    .line 122
    :goto_7
    and-int/lit8 v12, p10, 0x20

    .line 124
    const/high16 v13, 0x30000

    .line 126
    if-eqz v12, :cond_d

    .line 128
    or-int/2addr v3, v13

    .line 129
    :cond_c
    move/from16 v13, p5

    .line 131
    goto :goto_9

    .line 132
    :cond_d
    and-int/2addr v13, v9

    .line 133
    if-nez v13, :cond_c

    .line 135
    move/from16 v13, p5

    .line 137
    invoke-interface {v7, v13}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 140
    move-result v14

    .line 141
    if-eqz v14, :cond_e

    .line 143
    const/high16 v14, 0x20000

    .line 145
    goto :goto_8

    .line 146
    :cond_e
    const/high16 v14, 0x10000

    .line 148
    :goto_8
    or-int/2addr v3, v14

    .line 149
    :goto_9
    and-int/lit8 v14, p10, 0x40

    .line 151
    const/high16 v15, 0x180000

    .line 153
    if-eqz v14, :cond_10

    .line 155
    or-int/2addr v3, v15

    .line 156
    :cond_f
    move/from16 v15, p6

    .line 158
    goto :goto_b

    .line 159
    :cond_10
    and-int/2addr v15, v9

    .line 160
    if-nez v15, :cond_f

    .line 162
    move/from16 v15, p6

    .line 164
    invoke-interface {v7, v15}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 167
    move-result v16

    .line 168
    if-eqz v16, :cond_11

    .line 170
    const/high16 v16, 0x100000

    .line 172
    goto :goto_a

    .line 173
    :cond_11
    const/high16 v16, 0x80000

    .line 175
    :goto_a
    or-int v3, v3, v16

    .line 177
    :goto_b
    const/high16 v16, 0xc00000

    .line 179
    and-int v16, v9, v16

    .line 181
    move-object/from16 v8, p7

    .line 183
    if-nez v16, :cond_13

    .line 185
    invoke-interface {v7, v8}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 188
    move-result v16

    .line 189
    if-eqz v16, :cond_12

    .line 191
    const/high16 v16, 0x800000

    .line 193
    goto :goto_c

    .line 194
    :cond_12
    const/high16 v16, 0x400000

    .line 196
    :goto_c
    or-int v3, v3, v16

    .line 198
    :cond_13
    const v16, 0x492493

    .line 201
    and-int v0, v3, v16

    .line 203
    const v8, 0x492492

    .line 206
    const/16 v17, 0x0

    .line 208
    if-eq v0, v8, :cond_14

    .line 210
    const/4 v0, 0x1

    .line 211
    goto :goto_d

    .line 212
    :cond_14
    move/from16 v0, v17

    .line 214
    :goto_d
    and-int/lit8 v8, v3, 0x1

    .line 216
    invoke-interface {v7, v0, v8}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 219
    move-result v0

    .line 220
    if-eqz v0, :cond_1f

    .line 222
    if-eqz v4, :cond_15

    .line 224
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 226
    move-object v8, v0

    .line 227
    goto :goto_e

    .line 228
    :cond_15
    move-object v8, v6

    .line 229
    :goto_e
    if-eqz v10, :cond_16

    .line 231
    const/4 v4, 0x1

    .line 232
    goto :goto_f

    .line 233
    :cond_16
    move v4, v11

    .line 234
    :goto_f
    if-eqz v12, :cond_17

    .line 236
    const/4 v13, 0x1

    .line 237
    :cond_17
    if-eqz v14, :cond_18

    .line 239
    move/from16 v15, v17

    .line 241
    :cond_18
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 244
    move-result v0

    .line 245
    if-eqz v0, :cond_19

    .line 247
    const/4 v0, -0x1

    .line 248
    const-string v6, "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.kt:84)"

    .line 250
    const v10, -0x2052b070

    .line 253
    invoke-static {v10, v3, v0, v6}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 256
    :cond_19
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 259
    move-result-object v0

    .line 260
    sget-object v10, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 262
    invoke-virtual {v10}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 265
    move-result-object v6

    .line 266
    if-ne v0, v6, :cond_1a

    .line 268
    sget-object v0, Lkotlin/coroutines/EmptyCoroutineContext;->a:Lkotlin/coroutines/EmptyCoroutineContext;

    .line 270
    invoke-static {v0, v7}, Landroidx/compose/runtime/y1;->o(Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/h0;)Lkotlinx/coroutines/r0;

    .line 273
    move-result-object v0

    .line 274
    invoke-interface {v7, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 277
    :cond_1a
    check-cast v0, Lkotlinx/coroutines/r0;

    .line 279
    move v6, v3

    .line 280
    move-object v3, v0

    .line 281
    new-instance v0, Landroidx/compose/foundation/j0;

    .line 283
    move v11, v6

    .line 284
    move-object/from16 v6, p7

    .line 286
    invoke-direct/range {v0 .. v6}, Landroidx/compose/foundation/j0;-><init>(Landroidx/compose/foundation/u0;Landroidx/compose/ui/window/v;Lkotlinx/coroutines/r0;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V

    .line 289
    move v12, v4

    .line 290
    const/16 v1, 0x36

    .line 292
    const v2, 0x5f2d745

    .line 295
    const/4 v14, 0x1

    .line 296
    invoke-static {v2, v14, v0, v7, v1}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 299
    move-result-object v4

    .line 300
    shr-int/lit8 v0, v11, 0xf

    .line 302
    and-int/lit8 v0, v0, 0xe

    .line 304
    or-int/lit16 v0, v0, 0x6000

    .line 306
    shr-int/lit8 v1, v11, 0x3

    .line 308
    and-int/lit8 v1, v1, 0x70

    .line 310
    or-int/2addr v0, v1

    .line 311
    shr-int/lit8 v1, v11, 0xc

    .line 313
    and-int/lit16 v1, v1, 0x380

    .line 315
    or-int/2addr v0, v1

    .line 316
    and-int/lit16 v1, v11, 0x1c00

    .line 318
    or-int v6, v0, v1

    .line 320
    move-object v5, v7

    .line 321
    const/4 v7, 0x0

    .line 322
    move-object/from16 v1, p2

    .line 324
    move-object v3, v8

    .line 325
    move v0, v13

    .line 326
    move v2, v15

    .line 327
    invoke-static/range {v0 .. v7}, Landroidx/compose/foundation/t0;->y(ZLandroidx/compose/foundation/u0;ZLandroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 330
    and-int/lit16 v4, v11, 0x380

    .line 332
    const/16 v6, 0x100

    .line 334
    if-ne v4, v6, :cond_1b

    .line 336
    move v8, v14

    .line 337
    goto :goto_10

    .line 338
    :cond_1b
    move/from16 v8, v17

    .line 340
    :goto_10
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 343
    move-result-object v4

    .line 344
    if-nez v8, :cond_1c

    .line 346
    invoke-virtual {v10}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 349
    move-result-object v6

    .line 350
    if-ne v4, v6, :cond_1d

    .line 352
    :cond_1c
    new-instance v4, Landroidx/compose/foundation/k0;

    .line 354
    invoke-direct {v4, v1}, Landroidx/compose/foundation/k0;-><init>(Landroidx/compose/foundation/u0;)V

    .line 357
    invoke-interface {v5, v4}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 360
    :cond_1d
    check-cast v4, Lkotlin/jvm/functions/Function1;

    .line 362
    shr-int/lit8 v6, v11, 0x6

    .line 364
    and-int/lit8 v6, v6, 0xe

    .line 366
    invoke-static {v1, v4, v5, v6}, Landroidx/compose/runtime/y1;->d(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V

    .line 369
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 372
    move-result v4

    .line 373
    if-eqz v4, :cond_1e

    .line 375
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 378
    :cond_1e
    move v6, v0

    .line 379
    move v7, v2

    .line 380
    move-object v4, v3

    .line 381
    move-object v0, v5

    .line 382
    move v5, v12

    .line 383
    goto :goto_11

    .line 384
    :cond_1f
    move-object v5, v7

    .line 385
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->E()V

    .line 388
    move-object v0, v5

    .line 389
    move-object v4, v6

    .line 390
    move v5, v11

    .line 391
    move v6, v13

    .line 392
    move v7, v15

    .line 393
    :goto_11
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 396
    move-result-object v11

    .line 397
    if-eqz v11, :cond_20

    .line 399
    new-instance v0, Landroidx/compose/foundation/l0;

    .line 401
    move-object/from16 v2, p1

    .line 403
    move-object/from16 v8, p7

    .line 405
    move/from16 v10, p10

    .line 407
    move-object v3, v1

    .line 408
    move-object/from16 v1, p0

    .line 410
    invoke-direct/range {v0 .. v10}, Landroidx/compose/foundation/l0;-><init>(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/u0;Landroidx/compose/ui/g0;ZZZLkotlin/jvm/functions/Function2;II)V

    .line 413
    check-cast v11, Landroidx/compose/runtime/m6;

    .line 415
    invoke-virtual {v11, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 418
    :cond_20
    return-void
.end method

.method private static final n(Landroidx/compose/foundation/u0;Landroidx/compose/ui/window/v;Lkotlinx/coroutines/r0;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 8
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1150
        key = 0x5f2d745
        startOffset = 0x1028
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v1, p7, 0x3

    .line 3
    const/4 v2, 0x2

    .line 4
    const/4 v7, 0x0

    .line 5
    if-eq v1, v2, :cond_0

    .line 7
    const/4 v1, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v1, v7

    .line 10
    :goto_0
    and-int/lit8 v2, p7, 0x1

    .line 12
    invoke-interface {p6, v1, v2}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_3

    .line 18
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_1

    .line 24
    const-string v1, "androidx.compose.foundation.BasicTooltipBox.<anonymous> (BasicTooltip.kt:92)"

    .line 26
    const v2, 0x5f2d745

    .line 29
    const/4 v3, -0x1

    .line 30
    invoke-static {v2, p7, v3, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 33
    :cond_1
    invoke-interface {p0}, Landroidx/compose/foundation/u0;->isVisible()Z

    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_2

    .line 39
    const v0, 0x3ea9bbcd

    .line 42
    invoke-interface {p6, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 45
    const/4 v6, 0x0

    .line 46
    move-object v1, p0

    .line 47
    move-object v0, p1

    .line 48
    move-object v2, p2

    .line 49
    move v3, p3

    .line 50
    move-object v4, p4

    .line 51
    move-object v5, p6

    .line 52
    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/t0;->t(Landroidx/compose/ui/window/v;Landroidx/compose/foundation/u0;Lkotlinx/coroutines/r0;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 55
    invoke-interface {p6}, Landroidx/compose/runtime/h0;->J()V

    .line 58
    goto :goto_1

    .line 59
    :cond_2
    const v0, 0x3ead40bd

    .line 62
    invoke-interface {p6, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 65
    invoke-interface {p6}, Landroidx/compose/runtime/h0;->J()V

    .line 68
    :goto_1
    invoke-static {v7, p5, p6}, Landroidx/compose/foundation/s0;->a(ILkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;)Z

    .line 71
    move-result v0

    .line 72
    if-eqz v0, :cond_4

    .line 74
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 77
    goto :goto_2

    .line 78
    :cond_3
    invoke-interface {p6}, Landroidx/compose/runtime/h0;->E()V

    .line 81
    :cond_4
    :goto_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 83
    return-object v0
.end method

.method private static final o(Landroidx/compose/foundation/u0;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;
    .locals 0

    .prologue
    .line 1
    new-instance p1, Landroidx/compose/foundation/t0$a;

    .line 3
    invoke-direct {p1, p0}, Landroidx/compose/foundation/t0$a;-><init>(Landroidx/compose/foundation/u0;)V

    .line 6
    return-object p1
.end method

.method private static final p(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/u0;Landroidx/compose/ui/g0;ZZZLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 12

    .prologue
    .line 1
    or-int/lit8 v0, p8, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v10

    .line 7
    move-object v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move-object v4, p3

    .line 11
    move/from16 v5, p4

    .line 13
    move/from16 v6, p5

    .line 15
    move/from16 v7, p6

    .line 17
    move-object/from16 v8, p7

    .line 19
    move/from16 v11, p9

    .line 21
    move-object/from16 v9, p10

    .line 23
    invoke-static/range {v1 .. v11}, Landroidx/compose/foundation/t0;->m(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/u0;Landroidx/compose/ui/g0;ZZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 26
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    return-object p0
.end method

.method private static final q(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/u0;Landroidx/compose/ui/g0;ZZLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 11

    .prologue
    .line 1
    or-int/lit8 v0, p7, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v9

    .line 7
    move-object v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move-object v4, p3

    .line 11
    move v5, p4

    .line 12
    move/from16 v6, p5

    .line 14
    move-object/from16 v7, p6

    .line 16
    move/from16 v10, p8

    .line 18
    move-object/from16 v8, p9

    .line 20
    invoke-static/range {v1 .. v10}, Landroidx/compose/foundation/t0;->l(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/u0;Landroidx/compose/ui/g0;ZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    return-object p0
.end method

.method public static final r(ZZLandroidx/compose/foundation/a5;)Landroidx/compose/foundation/u0;
    .locals 1
    .param p2    # Landroidx/compose/foundation/a5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/foundation/w2;
    .end annotation

    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/v0;

    .line 3
    invoke-direct {v0, p0, p1, p2}, Landroidx/compose/foundation/v0;-><init>(ZZLandroidx/compose/foundation/a5;)V

    .line 6
    return-object v0
.end method

.method public static s(ZZLandroidx/compose/foundation/a5;ILjava/lang/Object;)Landroidx/compose/foundation/u0;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p4, p3, 0x1

    .line 3
    if-eqz p4, :cond_0

    .line 5
    const/4 p0, 0x0

    .line 6
    :cond_0
    and-int/lit8 p4, p3, 0x2

    .line 8
    if-eqz p4, :cond_1

    .line 10
    const/4 p1, 0x1

    .line 11
    :cond_1
    and-int/lit8 p3, p3, 0x4

    .line 13
    if-eqz p3, :cond_2

    .line 15
    sget-object p2, Landroidx/compose/foundation/e0;->a:Landroidx/compose/foundation/e0;

    .line 17
    invoke-virtual {p2}, Landroidx/compose/foundation/e0;->a()Landroidx/compose/foundation/a5;

    .line 20
    move-result-object p2

    .line 21
    :cond_2
    new-instance p3, Landroidx/compose/foundation/v0;

    .line 23
    invoke-direct {p3, p0, p1, p2}, Landroidx/compose/foundation/v0;-><init>(ZZLandroidx/compose/foundation/a5;)V

    .line 26
    return-object p3
.end method

.method private static final t(Landroidx/compose/ui/window/v;Landroidx/compose/foundation/u0;Lkotlinx/coroutines/r0;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V
    .locals 20
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1a4d
        key = -0x70355053
        startOffset = 0x174e
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/window/v;",
            "Landroidx/compose/foundation/u0;",
            "Lkotlinx/coroutines/r0;",
            "Z",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "I)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v2, p1

    .line 3
    move-object/from16 v3, p2

    .line 5
    move-object/from16 v5, p4

    .line 7
    move/from16 v6, p6

    .line 9
    const v0, -0x70355053

    .line 12
    move-object/from16 v1, p5

    .line 14
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 17
    move-result-object v11

    .line 18
    and-int/lit8 v1, v6, 0x6

    .line 20
    if-nez v1, :cond_1

    .line 22
    move-object/from16 v1, p0

    .line 24
    invoke-interface {v11, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 27
    move-result v4

    .line 28
    if-eqz v4, :cond_0

    .line 30
    const/4 v4, 0x4

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 v4, 0x2

    .line 33
    :goto_0
    or-int/2addr v4, v6

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    move-object/from16 v1, p0

    .line 37
    move v4, v6

    .line 38
    :goto_1
    and-int/lit8 v7, v6, 0x30

    .line 40
    const/16 v8, 0x20

    .line 42
    if-nez v7, :cond_3

    .line 44
    invoke-interface {v11, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 47
    move-result v7

    .line 48
    if-eqz v7, :cond_2

    .line 50
    move v7, v8

    .line 51
    goto :goto_2

    .line 52
    :cond_2
    const/16 v7, 0x10

    .line 54
    :goto_2
    or-int/2addr v4, v7

    .line 55
    :cond_3
    and-int/lit16 v7, v6, 0x180

    .line 57
    if-nez v7, :cond_5

    .line 59
    invoke-interface {v11, v3}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 62
    move-result v7

    .line 63
    if-eqz v7, :cond_4

    .line 65
    const/16 v7, 0x100

    .line 67
    goto :goto_3

    .line 68
    :cond_4
    const/16 v7, 0x80

    .line 70
    :goto_3
    or-int/2addr v4, v7

    .line 71
    :cond_5
    and-int/lit16 v7, v6, 0xc00

    .line 73
    move/from16 v13, p3

    .line 75
    if-nez v7, :cond_7

    .line 77
    invoke-interface {v11, v13}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 80
    move-result v7

    .line 81
    if-eqz v7, :cond_6

    .line 83
    const/16 v7, 0x800

    .line 85
    goto :goto_4

    .line 86
    :cond_6
    const/16 v7, 0x400

    .line 88
    :goto_4
    or-int/2addr v4, v7

    .line 89
    :cond_7
    and-int/lit16 v7, v6, 0x6000

    .line 91
    if-nez v7, :cond_9

    .line 93
    invoke-interface {v11, v5}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 96
    move-result v7

    .line 97
    if-eqz v7, :cond_8

    .line 99
    const/16 v7, 0x4000

    .line 101
    goto :goto_5

    .line 102
    :cond_8
    const/16 v7, 0x2000

    .line 104
    :goto_5
    or-int/2addr v4, v7

    .line 105
    :cond_9
    and-int/lit16 v7, v4, 0x2493

    .line 107
    const/4 v9, 0x1

    .line 108
    const/16 v10, 0x2492

    .line 110
    const/4 v12, 0x0

    .line 111
    if-eq v7, v10, :cond_a

    .line 113
    move v7, v9

    .line 114
    goto :goto_6

    .line 115
    :cond_a
    move v7, v12

    .line 116
    :goto_6
    and-int/lit8 v10, v4, 0x1

    .line 118
    invoke-interface {v11, v7, v10}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 121
    move-result v7

    .line 122
    if-eqz v7, :cond_f

    .line 124
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 127
    move-result v7

    .line 128
    if-eqz v7, :cond_b

    .line 130
    const/4 v7, -0x1

    .line 131
    const-string v10, "androidx.compose.foundation.TooltipPopup (BasicTooltip.kt:166)"

    .line 133
    invoke-static {v0, v4, v7, v10}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 136
    :cond_b
    sget-object v0, Landroidx/compose/foundation/w0;->a:Landroidx/compose/foundation/w0;

    .line 138
    const/4 v7, 0x6

    .line 139
    invoke-virtual {v0, v11, v7}, Landroidx/compose/foundation/w0;->a(Landroidx/compose/runtime/h0;I)Ljava/lang/String;

    .line 142
    move-result-object v0

    .line 143
    and-int/lit8 v7, v4, 0x70

    .line 145
    if-ne v7, v8, :cond_c

    .line 147
    move v12, v9

    .line 148
    :cond_c
    invoke-interface {v11, v3}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 151
    move-result v7

    .line 152
    or-int/2addr v7, v12

    .line 153
    invoke-interface {v11}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 156
    move-result-object v8

    .line 157
    if-nez v7, :cond_d

    .line 159
    sget-object v7, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 161
    invoke-virtual {v7}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 164
    move-result-object v7

    .line 165
    if-ne v8, v7, :cond_e

    .line 167
    :cond_d
    new-instance v8, Landroidx/compose/foundation/n0;

    .line 169
    invoke-direct {v8, v2, v3}, Landroidx/compose/foundation/n0;-><init>(Landroidx/compose/foundation/u0;Lkotlinx/coroutines/r0;)V

    .line 172
    invoke-interface {v11, v8}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 175
    :cond_e
    check-cast v8, Lkotlin/jvm/functions/Function0;

    .line 177
    new-instance v12, Landroidx/compose/ui/window/w;

    .line 179
    const/16 v16, 0x0

    .line 181
    const/16 v17, 0x0

    .line 183
    const/4 v14, 0x0

    .line 184
    const/4 v15, 0x0

    .line 185
    const/16 v18, 0x1e

    .line 187
    const/16 v19, 0x0

    .line 189
    invoke-direct/range {v12 .. v19}, Landroidx/compose/ui/window/w;-><init>(ZZZZZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 192
    new-instance v7, Landroidx/compose/foundation/o0;

    .line 194
    invoke-direct {v7, v0, v5}, Landroidx/compose/foundation/o0;-><init>(Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V

    .line 197
    const/16 v0, 0x36

    .line 199
    const v10, 0x36a70dcb

    .line 202
    invoke-static {v10, v9, v7, v11, v0}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 205
    move-result-object v10

    .line 206
    and-int/lit8 v0, v4, 0xe

    .line 208
    or-int/lit16 v0, v0, 0xc00

    .line 210
    const/4 v13, 0x0

    .line 211
    move-object v7, v1

    .line 212
    move-object v9, v12

    .line 213
    move v12, v0

    .line 214
    invoke-static/range {v7 .. v13}, Landroidx/compose/ui/window/c;->a(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/w;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 217
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 220
    move-result v0

    .line 221
    if-eqz v0, :cond_10

    .line 223
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 226
    goto :goto_7

    .line 227
    :cond_f
    invoke-interface {v11}, Landroidx/compose/runtime/h0;->E()V

    .line 230
    :cond_10
    :goto_7
    invoke-interface {v11}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 233
    move-result-object v7

    .line 234
    if-eqz v7, :cond_11

    .line 236
    new-instance v0, Landroidx/compose/foundation/p0;

    .line 238
    move-object/from16 v1, p0

    .line 240
    move/from16 v4, p3

    .line 242
    invoke-direct/range {v0 .. v6}, Landroidx/compose/foundation/p0;-><init>(Landroidx/compose/ui/window/v;Landroidx/compose/foundation/u0;Lkotlinx/coroutines/r0;ZLkotlin/jvm/functions/Function2;I)V

    .line 245
    check-cast v7, Landroidx/compose/runtime/m6;

    .line 247
    invoke-virtual {v7, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 250
    :cond_11
    return-void
.end method

.method private static final u(Landroidx/compose/foundation/u0;Lkotlinx/coroutines/r0;)Lkotlin/Unit;
    .locals 7

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/foundation/u0;->isVisible()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    new-instance v4, Landroidx/compose/foundation/t0$b;

    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-direct {v4, p0, v0}, Landroidx/compose/foundation/t0$b;-><init>(Landroidx/compose/foundation/u0;Lkotlin/coroutines/Continuation;)V

    .line 13
    const/4 v5, 0x3

    .line 14
    const/4 v6, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    move-object v1, p1

    .line 18
    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 21
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 23
    return-object p0
.end method

.method private static final v(Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 7
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1a4b
        key = 0x36a70dcb
        startOffset = 0x1950
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p3, 0x3

    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x1

    .line 5
    const/4 v3, 0x0

    .line 6
    if-eq v0, v1, :cond_0

    .line 8
    move v0, v2

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move v0, v3

    .line 11
    :goto_0
    and-int/lit8 v1, p3, 0x1

    .line 13
    invoke-interface {p2, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_6

    .line 19
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 25
    const-string v0, "androidx.compose.foundation.TooltipPopup.<anonymous> (BasicTooltip.kt:177)"

    .line 27
    const v1, 0x36a70dcb

    .line 30
    const/4 v4, -0x1

    .line 31
    invoke-static {v1, p3, v4, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 34
    :cond_1
    sget-object p3, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 36
    invoke-interface {p2, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 39
    move-result v0

    .line 40
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 43
    move-result-object v1

    .line 44
    if-nez v0, :cond_2

    .line 46
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 48
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 51
    move-result-object v0

    .line 52
    if-ne v1, v0, :cond_3

    .line 54
    :cond_2
    new-instance v1, Landroidx/compose/foundation/m0;

    .line 56
    invoke-direct {v1, p0}, Landroidx/compose/foundation/m0;-><init>(Ljava/lang/String;)V

    .line 59
    invoke-interface {p2, v1}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 62
    :cond_3
    check-cast v1, Lkotlin/jvm/functions/Function1;

    .line 64
    const/4 p0, 0x0

    .line 65
    invoke-static {p3, v3, v1, v2, p0}, Landroidx/compose/ui/semantics/y;->f(Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 68
    move-result-object p3

    .line 69
    sget-object v0, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 71
    invoke-virtual {v0}, Landroidx/compose/ui/e$a;->C()Landroidx/compose/ui/e;

    .line 74
    move-result-object v0

    .line 75
    invoke-static {v0, v3}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    .line 78
    move-result-object v0

    .line 79
    invoke-static {p2, v3}, Landroidx/compose/runtime/a0;->l(Landroidx/compose/runtime/h0;I)J

    .line 82
    move-result-wide v1

    .line 83
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 86
    move-result v1

    .line 87
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 90
    move-result-object v2

    .line 91
    invoke-static {p2, p3}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 94
    move-result-object p3

    .line 95
    sget-object v4, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 97
    invoke-virtual {v4}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 100
    move-result-object v5

    .line 101
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 104
    move-result-object v6

    .line 105
    if-eqz v6, :cond_5

    .line 107
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->A()V

    .line 110
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->Y()Z

    .line 113
    move-result p0

    .line 114
    if-eqz p0, :cond_4

    .line 116
    invoke-interface {p2, v5}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 119
    goto :goto_1

    .line 120
    :cond_4
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->v()V

    .line 123
    :goto_1
    invoke-static {v4, p2, v0, p2, v2}, Landroidx/compose/animation/h0;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)V

    .line 126
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 129
    move-result-object p0

    .line 130
    invoke-static {v4, p2, p0, p2}, Landroidx/compose/foundation/q0;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Ljava/lang/Integer;Landroidx/compose/runtime/h0;)Lkotlin/jvm/functions/Function2;

    .line 133
    move-result-object p0

    .line 134
    invoke-static {p2, p3, p0}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 137
    invoke-static {v3, p1, p2}, Landroidx/compose/foundation/r0;->a(ILkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;)Z

    .line 140
    move-result p0

    .line 141
    if-eqz p0, :cond_7

    .line 143
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 146
    goto :goto_2

    .line 147
    :cond_5
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 150
    throw p0

    .line 151
    :cond_6
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->E()V

    .line 154
    :cond_7
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 156
    return-object p0
.end method

.method private static final w(Ljava/lang/String;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/semantics/k;->b:Landroidx/compose/ui/semantics/k$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/semantics/k;->a()I

    .line 9
    move-result v0

    .line 10
    invoke-static {p1, v0}, Landroidx/compose/ui/semantics/h0;->O1(Landroidx/compose/ui/semantics/k0;I)V

    .line 13
    invoke-static {p1, p0}, Landroidx/compose/ui/semantics/h0;->Q1(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;)V

    .line 16
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    return-object p0
.end method

.method private static final x(Landroidx/compose/ui/window/v;Landroidx/compose/foundation/u0;Lkotlinx/coroutines/r0;ZLkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 7

    .prologue
    .line 1
    or-int/lit8 p5, p5, 0x1

    .line 3
    invoke-static {p5}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v6

    .line 7
    move-object v0, p0

    .line 8
    move-object v1, p1

    .line 9
    move-object v2, p2

    .line 10
    move v3, p3

    .line 11
    move-object v4, p4

    .line 12
    move-object v5, p6

    .line 13
    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/t0;->t(Landroidx/compose/ui/window/v;Landroidx/compose/foundation/u0;Lkotlinx/coroutines/r0;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 16
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    return-object p0
.end method

.method private static final y(ZLandroidx/compose/foundation/u0;ZLandroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
    .locals 8
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x170f
        key = 0x194109d9
        startOffset = 0x14da
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Landroidx/compose/foundation/u0;",
            "Z",
            "Landroidx/compose/ui/g0;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    const v0, 0x194109d9

    .line 4
    invoke-interface {p5, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 7
    move-result-object p5

    .line 8
    and-int/lit8 v1, p6, 0x6

    .line 10
    if-nez v1, :cond_1

    .line 12
    invoke-interface {p5, p0}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 18
    const/4 v1, 0x4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v1, 0x2

    .line 21
    :goto_0
    or-int/2addr v1, p6

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move v1, p6

    .line 24
    :goto_1
    and-int/lit8 v2, p6, 0x30

    .line 26
    if-nez v2, :cond_3

    .line 28
    invoke-interface {p5, p1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_2

    .line 34
    const/16 v2, 0x20

    .line 36
    goto :goto_2

    .line 37
    :cond_2
    const/16 v2, 0x10

    .line 39
    :goto_2
    or-int/2addr v1, v2

    .line 40
    :cond_3
    and-int/lit16 v2, p6, 0x180

    .line 42
    if-nez v2, :cond_5

    .line 44
    invoke-interface {p5, p2}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 47
    move-result v2

    .line 48
    if-eqz v2, :cond_4

    .line 50
    const/16 v2, 0x100

    .line 52
    goto :goto_3

    .line 53
    :cond_4
    const/16 v2, 0x80

    .line 55
    :goto_3
    or-int/2addr v1, v2

    .line 56
    :cond_5
    and-int/lit8 v2, p7, 0x8

    .line 58
    if-eqz v2, :cond_6

    .line 60
    or-int/lit16 v1, v1, 0xc00

    .line 62
    goto :goto_5

    .line 63
    :cond_6
    and-int/lit16 v3, p6, 0xc00

    .line 65
    if-nez v3, :cond_8

    .line 67
    invoke-interface {p5, p3}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 70
    move-result v3

    .line 71
    if-eqz v3, :cond_7

    .line 73
    const/16 v3, 0x800

    .line 75
    goto :goto_4

    .line 76
    :cond_7
    const/16 v3, 0x400

    .line 78
    :goto_4
    or-int/2addr v1, v3

    .line 79
    :cond_8
    :goto_5
    and-int/lit16 v3, p6, 0x6000

    .line 81
    if-nez v3, :cond_a

    .line 83
    invoke-interface {p5, p4}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 86
    move-result v3

    .line 87
    if-eqz v3, :cond_9

    .line 89
    const/16 v3, 0x4000

    .line 91
    goto :goto_6

    .line 92
    :cond_9
    const/16 v3, 0x2000

    .line 94
    :goto_6
    or-int/2addr v1, v3

    .line 95
    :cond_a
    and-int/lit16 v3, v1, 0x2493

    .line 97
    const/16 v4, 0x2492

    .line 99
    const/4 v5, 0x0

    .line 100
    if-eq v3, v4, :cond_b

    .line 102
    const/4 v3, 0x1

    .line 103
    goto :goto_7

    .line 104
    :cond_b
    move v3, v5

    .line 105
    :goto_7
    and-int/lit8 v4, v1, 0x1

    .line 107
    invoke-interface {p5, v3, v4}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 110
    move-result v3

    .line 111
    if-eqz v3, :cond_12

    .line 113
    if-eqz v2, :cond_c

    .line 115
    sget-object p3, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 117
    :cond_c
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 120
    move-result v2

    .line 121
    if-eqz v2, :cond_d

    .line 123
    const/4 v2, -0x1

    .line 124
    const-string v3, "androidx.compose.foundation.WrappedAnchor (BasicTooltip.kt:144)"

    .line 126
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 129
    :cond_d
    invoke-interface {p5}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 132
    move-result-object v0

    .line 133
    sget-object v2, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 135
    invoke-virtual {v2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 138
    move-result-object v2

    .line 139
    if-ne v0, v2, :cond_e

    .line 141
    sget-object v0, Lkotlin/coroutines/EmptyCoroutineContext;->a:Lkotlin/coroutines/EmptyCoroutineContext;

    .line 143
    invoke-static {v0, p5}, Landroidx/compose/runtime/y1;->o(Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/h0;)Lkotlinx/coroutines/r0;

    .line 146
    move-result-object v0

    .line 147
    invoke-interface {p5, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 150
    :cond_e
    check-cast v0, Lkotlinx/coroutines/r0;

    .line 152
    sget-object v2, Landroidx/compose/foundation/w0;->a:Landroidx/compose/foundation/w0;

    .line 154
    const/4 v3, 0x6

    .line 155
    invoke-virtual {v2, p5, v3}, Landroidx/compose/foundation/w0;->b(Landroidx/compose/runtime/h0;I)Ljava/lang/String;

    .line 158
    move-result-object v2

    .line 159
    invoke-static {p3, p0, p1}, Landroidx/compose/foundation/t0;->D(Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/u0;)Landroidx/compose/ui/g0;

    .line 162
    move-result-object v3

    .line 163
    invoke-static {v3, v2, p0, p1, v0}, Landroidx/compose/foundation/t0;->A(Landroidx/compose/ui/g0;Ljava/lang/String;ZLandroidx/compose/foundation/u0;Lkotlinx/coroutines/r0;)Landroidx/compose/ui/g0;

    .line 166
    move-result-object v0

    .line 167
    sget-object v2, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 169
    invoke-virtual {v2}, Landroidx/compose/ui/e$a;->C()Landroidx/compose/ui/e;

    .line 172
    move-result-object v2

    .line 173
    invoke-static {v2, p2}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    .line 176
    move-result-object v2

    .line 177
    invoke-static {p5, v5}, Landroidx/compose/runtime/a0;->l(Landroidx/compose/runtime/h0;I)J

    .line 180
    move-result-wide v3

    .line 181
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    .line 184
    move-result v3

    .line 185
    invoke-interface {p5}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 188
    move-result-object v4

    .line 189
    invoke-static {p5, v0}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 192
    move-result-object v0

    .line 193
    sget-object v5, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 195
    invoke-virtual {v5}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 198
    move-result-object v6

    .line 199
    invoke-interface {p5}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 202
    move-result-object v7

    .line 203
    if-eqz v7, :cond_11

    .line 205
    invoke-interface {p5}, Landroidx/compose/runtime/h0;->A()V

    .line 208
    invoke-interface {p5}, Landroidx/compose/runtime/h0;->Y()Z

    .line 211
    move-result v7

    .line 212
    if-eqz v7, :cond_f

    .line 214
    invoke-interface {p5, v6}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 217
    goto :goto_8

    .line 218
    :cond_f
    invoke-interface {p5}, Landroidx/compose/runtime/h0;->v()V

    .line 221
    :goto_8
    invoke-static {v5, p5, v2, p5, v4}, Landroidx/compose/animation/h0;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)V

    .line 224
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 227
    move-result-object v2

    .line 228
    invoke-static {v5, p5, v2, p5}, Landroidx/compose/foundation/q0;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Ljava/lang/Integer;Landroidx/compose/runtime/h0;)Lkotlin/jvm/functions/Function2;

    .line 231
    move-result-object v2

    .line 232
    invoke-static {p5, v0, v2}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 235
    shr-int/lit8 v0, v1, 0xc

    .line 237
    and-int/lit8 v0, v0, 0xe

    .line 239
    invoke-static {v0, p4, p5}, Landroidx/compose/foundation/r0;->a(ILkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;)Z

    .line 242
    move-result v0

    .line 243
    if-eqz v0, :cond_10

    .line 245
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 248
    :cond_10
    :goto_9
    move-object v4, p3

    .line 249
    goto :goto_a

    .line 250
    :cond_11
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 253
    const/4 p0, 0x0

    .line 254
    throw p0

    .line 255
    :cond_12
    invoke-interface {p5}, Landroidx/compose/runtime/h0;->E()V

    .line 258
    goto :goto_9

    .line 259
    :goto_a
    invoke-interface {p5}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 262
    move-result-object p3

    .line 263
    if-eqz p3, :cond_13

    .line 265
    new-instance v0, Landroidx/compose/foundation/i0;

    .line 267
    move v1, p0

    .line 268
    move-object v2, p1

    .line 269
    move v3, p2

    .line 270
    move-object v5, p4

    .line 271
    move v6, p6

    .line 272
    move v7, p7

    .line 273
    invoke-direct/range {v0 .. v7}, Landroidx/compose/foundation/i0;-><init>(ZLandroidx/compose/foundation/u0;ZLandroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;II)V

    .line 276
    check-cast p3, Landroidx/compose/runtime/m6;

    .line 278
    invoke-virtual {p3, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 281
    :cond_13
    return-void
.end method

.method private static final z(ZLandroidx/compose/foundation/u0;ZLandroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 8

    .prologue
    .line 1
    or-int/lit8 p5, p5, 0x1

    .line 3
    invoke-static {p5}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v6

    .line 7
    move v0, p0

    .line 8
    move-object v1, p1

    .line 9
    move v2, p2

    .line 10
    move-object v3, p3

    .line 11
    move-object v4, p4

    .line 12
    move v7, p6

    .line 13
    move-object v5, p7

    .line 14
    invoke-static/range {v0 .. v7}, Landroidx/compose/foundation/t0;->y(ZLandroidx/compose/foundation/u0;ZLandroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 17
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    return-object p0
.end method

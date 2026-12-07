.class public final Landroidx/compose/foundation/v;
.super Ljava/lang/Object;
.source "AndroidOverscroll.android.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAndroidOverscroll.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidOverscroll.android.kt\nandroidx/compose/foundation/AndroidOverscroll_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1078:1\n75#2:1079\n75#2:1080\n75#2:1081\n75#2:1082\n75#2:1083\n1047#3,6:1084\n*S KotlinDebug\n*F\n+ 1 AndroidOverscroll.android.kt\nandroidx/compose/foundation/AndroidOverscroll_androidKt\n*L\n86#1:1079\n87#1:1080\n108#1:1081\n109#1:1082\n110#1:1083\n114#1:1084,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\u0008\u000c\u001a#\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002H\u0007\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u001a\u0015\u0010\u0008\u001a\u0004\u0018\u00010\u0004*\u00020\u0007H\u0000\u00a2\u0006\u0004\u0008\u0008\u0010\t\u001a\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0001\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u001a\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011\"\u0014\u0010\u0014\u001a\u00020\u000f8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u0013\"\u0014\u0010\u0017\u001a\u00020\u00008\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0016\"\u0014\u0010\u001a\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010\u0019\u00a8\u0006\u001b"
    }
    d2 = {
        "Landroidx/compose/ui/graphics/h2;",
        "glowColor",
        "Landroidx/compose/foundation/layout/g8;",
        "glowDrawPadding",
        "Landroidx/compose/foundation/g5;",
        "g",
        "(JLandroidx/compose/foundation/layout/g8;Landroidx/compose/runtime/h0;II)Landroidx/compose/foundation/g5;",
        "Landroidx/compose/runtime/s0;",
        "d",
        "(Landroidx/compose/runtime/s0;)Landroidx/compose/foundation/g5;",
        "Landroidx/compose/foundation/f5;",
        "f",
        "(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/f5;",
        "Landroidx/compose/ui/input/nestedscroll/g;",
        "source",
        "",
        "e",
        "(I)F",
        "a",
        "F",
        "FlingDestretchFactor",
        "b",
        "J",
        "DefaultGlowColor",
        "c",
        "Landroidx/compose/foundation/layout/g8;",
        "DefaultGlowPaddingValues",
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
        "SMAP\nAndroidOverscroll.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidOverscroll.android.kt\nandroidx/compose/foundation/AndroidOverscroll_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1078:1\n75#2:1079\n75#2:1080\n75#2:1081\n75#2:1082\n75#2:1083\n1047#3,6:1084\n*S KotlinDebug\n*F\n+ 1 AndroidOverscroll.android.kt\nandroidx/compose/foundation/AndroidOverscroll_androidKt\n*L\n86#1:1079\n87#1:1080\n108#1:1081\n109#1:1082\n110#1:1083\n114#1:1084,6\n*E\n"
    }
.end annotation


# static fields
.field private static final a:F = 4.0f

.field private static final b:J

.field private static final c:Landroidx/compose/foundation/layout/g8;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    const-wide v0, 0xff666666L

    .line 6
    invoke-static {v0, v1}, Landroidx/compose/ui/graphics/j2;->d(J)J

    .line 9
    move-result-wide v0

    .line 10
    sput-wide v0, Landroidx/compose/foundation/v;->b:J

    .line 12
    const/4 v0, 0x3

    .line 13
    const/4 v1, 0x0

    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-static {v2, v2, v0, v1}, Landroidx/compose/foundation/layout/d8;->h(FFILjava/lang/Object;)Landroidx/compose/foundation/layout/g8;

    .line 18
    move-result-object v0

    .line 19
    sput-object v0, Landroidx/compose/foundation/v;->c:Landroidx/compose/foundation/layout/g8;

    .line 21
    return-void
.end method

.method public static final synthetic a(I)F
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/v;->e(I)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic b()J
    .locals 2

    .prologue
    .line 1
    sget-wide v0, Landroidx/compose/foundation/v;->b:J

    .line 3
    return-wide v0
.end method

.method public static final synthetic c()Landroidx/compose/foundation/layout/g8;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/v;->c:Landroidx/compose/foundation/layout/g8;

    .line 3
    return-object v0
.end method

.method public static final d(Landroidx/compose/runtime/s0;)Landroidx/compose/foundation/g5;
    .locals 8
    .param p0    # Landroidx/compose/runtime/s0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->c()Landroidx/compose/runtime/g6;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {p0, v0}, Landroidx/compose/runtime/s0;->T(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    move-object v2, v0

    .line 10
    check-cast v2, Landroid/content/Context;

    .line 12
    invoke-static {}, Landroidx/compose/ui/platform/o1;->m()Landroidx/compose/runtime/g6;

    .line 15
    move-result-object v0

    .line 16
    invoke-interface {p0, v0}, Landroidx/compose/runtime/s0;->T(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 19
    move-result-object v0

    .line 20
    move-object v3, v0

    .line 21
    check-cast v3, Landroidx/compose/ui/unit/e;

    .line 23
    invoke-static {}, Landroidx/compose/foundation/e5;->c()Landroidx/compose/runtime/g6;

    .line 26
    move-result-object v0

    .line 27
    invoke-interface {p0, v0}, Landroidx/compose/runtime/s0;->T(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 30
    move-result-object p0

    .line 31
    check-cast p0, Landroidx/compose/foundation/c5;

    .line 33
    if-nez p0, :cond_0

    .line 35
    const/4 p0, 0x0

    .line 36
    return-object p0

    .line 37
    :cond_0
    new-instance v1, Landroidx/compose/foundation/g;

    .line 39
    invoke-virtual {p0}, Landroidx/compose/foundation/c5;->b()J

    .line 42
    move-result-wide v4

    .line 43
    invoke-virtual {p0}, Landroidx/compose/foundation/c5;->a()Landroidx/compose/foundation/layout/g8;

    .line 46
    move-result-object v6

    .line 47
    const/4 v7, 0x0

    .line 48
    invoke-direct/range {v1 .. v7}, Landroidx/compose/foundation/g;-><init>(Landroid/content/Context;Landroidx/compose/ui/unit/e;JLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 51
    return-object v1
.end method

.method private static final e(I)F
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/input/nestedscroll/g;->b:Landroidx/compose/ui/input/nestedscroll/g$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/input/nestedscroll/g;->d()I

    .line 9
    move-result v0

    .line 10
    if-ne p0, v0, :cond_0

    .line 12
    const/high16 p0, 0x40800000    # 4.0f

    .line 14
    return p0

    .line 15
    :cond_0
    const/high16 p0, 0x3f800000    # 1.0f

    .line 17
    return p0
.end method

.method public static final f(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/f5;
    .locals 7
    .param p0    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x140f
        key = 0x5d8d117f
        startOffset = 0x1221
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const-string v0, "androidx.compose.foundation.rememberPlatformOverscrollEffect (AndroidOverscroll.android.kt:106)"

    .line 9
    const v1, 0x5d8d117f

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p1, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    invoke-static {}, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->c()Landroidx/compose/runtime/g6;

    .line 19
    move-result-object p1

    .line 20
    invoke-interface {p0, p1}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 23
    move-result-object p1

    .line 24
    move-object v1, p1

    .line 25
    check-cast v1, Landroid/content/Context;

    .line 27
    invoke-static {}, Landroidx/compose/ui/platform/o1;->m()Landroidx/compose/runtime/g6;

    .line 30
    move-result-object p1

    .line 31
    invoke-interface {p0, p1}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 34
    move-result-object p1

    .line 35
    move-object v2, p1

    .line 36
    check-cast v2, Landroidx/compose/ui/unit/e;

    .line 38
    invoke-static {}, Landroidx/compose/foundation/e5;->c()Landroidx/compose/runtime/g6;

    .line 41
    move-result-object p1

    .line 42
    invoke-interface {p0, p1}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 45
    move-result-object p1

    .line 46
    check-cast p1, Landroidx/compose/foundation/c5;

    .line 48
    if-nez p1, :cond_1

    .line 50
    const p1, -0x5cb59351

    .line 53
    invoke-interface {p0, p1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 56
    invoke-interface {p0}, Landroidx/compose/runtime/h0;->J()V

    .line 59
    const/4 p0, 0x0

    .line 60
    goto :goto_0

    .line 61
    :cond_1
    const v0, -0x5cb51390    # -1.10005095E-17f

    .line 64
    invoke-interface {p0, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 67
    invoke-interface {p0, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 70
    move-result v0

    .line 71
    invoke-interface {p0, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 74
    move-result v3

    .line 75
    or-int/2addr v0, v3

    .line 76
    invoke-interface {p0, p1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 79
    move-result v3

    .line 80
    or-int/2addr v0, v3

    .line 81
    invoke-interface {p0}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 84
    move-result-object v3

    .line 85
    if-nez v0, :cond_2

    .line 87
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 89
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 92
    move-result-object v0

    .line 93
    if-ne v3, v0, :cond_3

    .line 95
    :cond_2
    new-instance v0, Landroidx/compose/foundation/f;

    .line 97
    invoke-virtual {p1}, Landroidx/compose/foundation/c5;->b()J

    .line 100
    move-result-wide v3

    .line 101
    invoke-virtual {p1}, Landroidx/compose/foundation/c5;->a()Landroidx/compose/foundation/layout/g8;

    .line 104
    move-result-object v5

    .line 105
    const/4 v6, 0x0

    .line 106
    invoke-direct/range {v0 .. v6}, Landroidx/compose/foundation/f;-><init>(Landroid/content/Context;Landroidx/compose/ui/unit/e;JLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 109
    invoke-interface {p0, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 112
    move-object v3, v0

    .line 113
    :cond_3
    move-object p1, v3

    .line 114
    check-cast p1, Landroidx/compose/foundation/f;

    .line 116
    invoke-interface {p0}, Landroidx/compose/runtime/h0;->J()V

    .line 119
    move-object p0, p1

    .line 120
    :goto_0
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 123
    move-result p1

    .line 124
    if-eqz p1, :cond_4

    .line 126
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 129
    :cond_4
    return-object p0
.end method

.method public static final g(JLandroidx/compose/foundation/layout/g8;Landroidx/compose/runtime/h0;II)Landroidx/compose/foundation/g5;
    .locals 7
    .param p2    # Landroidx/compose/foundation/layout/g8;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0xfe2
        key = -0x78397217
        startOffset = 0xe91
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p5, 0x1

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-wide p0, Landroidx/compose/foundation/v;->b:J

    .line 7
    :cond_0
    move-wide v3, p0

    .line 8
    and-int/lit8 p0, p5, 0x2

    .line 10
    if-eqz p0, :cond_1

    .line 12
    sget-object p2, Landroidx/compose/foundation/v;->c:Landroidx/compose/foundation/layout/g8;

    .line 14
    :cond_1
    move-object v5, p2

    .line 15
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 18
    move-result p0

    .line 19
    if-eqz p0, :cond_2

    .line 21
    const/4 p0, -0x1

    .line 22
    const-string p1, "androidx.compose.foundation.rememberPlatformOverscrollFactory (AndroidOverscroll.android.kt:84)"

    .line 24
    const p2, -0x78397217

    .line 27
    invoke-static {p2, p4, p0, p1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 30
    :cond_2
    invoke-static {}, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->c()Landroidx/compose/runtime/g6;

    .line 33
    move-result-object p0

    .line 34
    invoke-interface {p3, p0}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 37
    move-result-object p0

    .line 38
    move-object v1, p0

    .line 39
    check-cast v1, Landroid/content/Context;

    .line 41
    invoke-static {}, Landroidx/compose/ui/platform/o1;->m()Landroidx/compose/runtime/g6;

    .line 44
    move-result-object p0

    .line 45
    invoke-interface {p3, p0}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 48
    move-result-object p0

    .line 49
    move-object v2, p0

    .line 50
    check-cast v2, Landroidx/compose/ui/unit/e;

    .line 52
    new-instance v0, Landroidx/compose/foundation/g;

    .line 54
    const/4 v6, 0x0

    .line 55
    invoke-direct/range {v0 .. v6}, Landroidx/compose/foundation/g;-><init>(Landroid/content/Context;Landroidx/compose/ui/unit/e;JLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 58
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 61
    move-result p0

    .line 62
    if-eqz p0, :cond_3

    .line 64
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 67
    :cond_3
    return-object v0
.end method

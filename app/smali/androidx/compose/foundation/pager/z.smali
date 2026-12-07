.class public final Landroidx/compose/foundation/pager/z;
.super Ljava/lang/Object;
.source "Pager.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Pager.kt\nandroidx/compose/foundation/pager/PagerDefaults\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,613:1\n97#2,4:614\n75#3:618\n75#3:619\n1047#4,6:620\n1047#4,6:626\n*S KotlinDebug\n*F\n+ 1 Pager.kt\nandroidx/compose/foundation/pager/PagerDefaults\n*L\n388#1:614,4\n392#1:618\n393#1:619\n394#1:620,6\n437#1:626,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003JK\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u000e\u0008\u0002\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\t0\u00082\u000e\u0008\u0002\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\t0\u000b2\u0008\u0008\u0003\u0010\r\u001a\u00020\tH\u0007\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0007\u00a2\u0006\u0004\u0008\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00168\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0017\u00a8\u0006\u0019"
    }
    d2 = {
        "Landroidx/compose/foundation/pager/z;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/foundation/pager/o1;",
        "state",
        "Landroidx/compose/foundation/pager/g1;",
        "pagerSnapDistance",
        "Landroidx/compose/animation/core/g0;",
        "",
        "decayAnimationSpec",
        "Landroidx/compose/animation/core/n;",
        "snapAnimationSpec",
        "snapPositionalThreshold",
        "Landroidx/compose/foundation/gestures/l5;",
        "b",
        "(Landroidx/compose/foundation/pager/o1;Landroidx/compose/foundation/pager/g1;Landroidx/compose/animation/core/g0;Landroidx/compose/animation/core/n;FLandroidx/compose/runtime/h0;II)Landroidx/compose/foundation/gestures/l5;",
        "Landroidx/compose/foundation/gestures/u3;",
        "orientation",
        "Landroidx/compose/ui/input/nestedscroll/a;",
        "d",
        "(Landroidx/compose/foundation/pager/o1;Landroidx/compose/foundation/gestures/u3;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/input/nestedscroll/a;",
        "",
        "I",
        "BeyondViewportPageCount",
        "foundation"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nPager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Pager.kt\nandroidx/compose/foundation/pager/PagerDefaults\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,613:1\n97#2,4:614\n75#3:618\n75#3:619\n1047#4,6:620\n1047#4,6:626\n*S KotlinDebug\n*F\n+ 1 Pager.kt\nandroidx/compose/foundation/pager/PagerDefaults\n*L\n388#1:614,4\n392#1:618\n393#1:619\n394#1:620,6\n437#1:626,6\n*E\n"
    }
.end annotation


# static fields
.field public static final a:Landroidx/compose/foundation/pager/z;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final b:I

.field public static final c:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/pager/z;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/foundation/pager/z;->a:Landroidx/compose/foundation/pager/z;

    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static a(Landroidx/compose/foundation/pager/o1;Landroidx/compose/ui/unit/x;FFFF)F
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/compose/foundation/gestures/snapping/g;->c(Landroidx/compose/foundation/pager/o1;Landroidx/compose/ui/unit/x;FFFF)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final c(Landroidx/compose/foundation/pager/o1;Landroidx/compose/ui/unit/x;FFFF)F
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/compose/foundation/gestures/snapping/g;->c(Landroidx/compose/foundation/pager/o1;Landroidx/compose/ui/unit/x;FFFF)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method


# virtual methods
.method public final b(Landroidx/compose/foundation/pager/o1;Landroidx/compose/foundation/pager/g1;Landroidx/compose/animation/core/g0;Landroidx/compose/animation/core/n;FLandroidx/compose/runtime/h0;II)Landroidx/compose/foundation/gestures/l5;
    .locals 6
    .param p1    # Landroidx/compose/foundation/pager/o1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/pager/g1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/animation/core/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/animation/core/n;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .param p6    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x5938
        key = 0x5cf8305d
        startOffset = 0x51b4
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/pager/o1;",
            "Landroidx/compose/foundation/pager/g1;",
            "Landroidx/compose/animation/core/g0<",
            "Ljava/lang/Float;",
            ">;",
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;F",
            "Landroidx/compose/runtime/h0;",
            "II)",
            "Landroidx/compose/foundation/gestures/l5;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p8, 0x2

    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 6
    sget-object p2, Landroidx/compose/foundation/pager/g1;->a:Landroidx/compose/foundation/pager/g1$a;

    .line 8
    invoke-virtual {p2, v1}, Landroidx/compose/foundation/pager/g1$a;->a(I)Landroidx/compose/foundation/pager/g1;

    .line 11
    move-result-object p2

    .line 12
    :cond_0
    and-int/lit8 v0, p8, 0x4

    .line 14
    const/4 v2, 0x0

    .line 15
    if-eqz v0, :cond_1

    .line 17
    invoke-static {p6, v2}, Landroidx/compose/animation/v2;->b(Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/g0;

    .line 20
    move-result-object p3

    .line 21
    :cond_1
    and-int/lit8 v0, p8, 0x8

    .line 23
    const/4 v3, 0x0

    .line 24
    if-eqz v0, :cond_2

    .line 26
    sget-object p4, Lkotlin/jvm/internal/IntCompanionObject;->a:Lkotlin/jvm/internal/IntCompanionObject;

    .line 28
    invoke-static {p4}, Landroidx/compose/animation/core/l5;->b(Lkotlin/jvm/internal/IntCompanionObject;)I

    .line 31
    int-to-float p4, v1

    .line 32
    invoke-static {p4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 35
    move-result-object p4

    .line 36
    const/4 v0, 0x0

    .line 37
    const/high16 v4, 0x43c80000    # 400.0f

    .line 39
    invoke-static {v3, v4, p4, v1, v0}, Landroidx/compose/animation/core/o;->r(FFLjava/lang/Object;ILjava/lang/Object;)Landroidx/compose/animation/core/s2;

    .line 42
    move-result-object p4

    .line 43
    :cond_2
    and-int/lit8 p8, p8, 0x10

    .line 45
    if-eqz p8, :cond_3

    .line 47
    const/high16 p5, 0x3f000000    # 0.5f

    .line 49
    :cond_3
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 52
    move-result p8

    .line 53
    if-eqz p8, :cond_4

    .line 55
    const-string p8, "androidx.compose.foundation.pager.PagerDefaults.flingBehavior (Pager.kt:386)"

    .line 57
    const v0, 0x5cf8305d

    .line 60
    const/4 v4, -0x1

    .line 61
    invoke-static {v0, p7, v4, p8}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 64
    :cond_4
    cmpg-float p8, v3, p5

    .line 66
    if-gtz p8, :cond_5

    .line 68
    const/high16 p8, 0x3f800000    # 1.0f

    .line 70
    cmpg-float p8, p5, p8

    .line 72
    if-gtz p8, :cond_5

    .line 74
    goto :goto_0

    .line 75
    :cond_5
    new-instance p8, Ljava/lang/StringBuilder;

    .line 77
    const-string v0, "snapPositionalThreshold should be a number between 0 and 1. You\'ve specified "

    .line 79
    invoke-direct {p8, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 82
    invoke-virtual {p8, p5}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 85
    invoke-virtual {p8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 88
    move-result-object p8

    .line 89
    invoke-static {p8}, Landroidx/compose/foundation/internal/g;->g(Ljava/lang/String;)V

    .line 92
    :goto_0
    invoke-static {}, Landroidx/compose/ui/platform/o1;->m()Landroidx/compose/runtime/g6;

    .line 95
    move-result-object p8

    .line 96
    invoke-interface {p6, p8}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 99
    move-result-object p8

    .line 100
    check-cast p8, Landroidx/compose/ui/unit/e;

    .line 102
    invoke-static {}, Landroidx/compose/ui/platform/o1;->u()Landroidx/compose/runtime/g6;

    .line 105
    move-result-object v0

    .line 106
    invoke-interface {p6, v0}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 109
    move-result-object v0

    .line 110
    check-cast v0, Landroidx/compose/ui/unit/x;

    .line 112
    and-int/lit8 v3, p7, 0xe

    .line 114
    xor-int/lit8 v3, v3, 0x6

    .line 116
    const/4 v4, 0x4

    .line 117
    if-le v3, v4, :cond_6

    .line 119
    invoke-interface {p6, p1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 122
    move-result v3

    .line 123
    if-nez v3, :cond_7

    .line 125
    :cond_6
    and-int/lit8 v3, p7, 0x6

    .line 127
    if-ne v3, v4, :cond_8

    .line 129
    :cond_7
    move v3, v1

    .line 130
    goto :goto_1

    .line 131
    :cond_8
    move v3, v2

    .line 132
    :goto_1
    invoke-interface {p6, p3}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 135
    move-result v4

    .line 136
    or-int/2addr v3, v4

    .line 137
    invoke-interface {p6, p4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 140
    move-result v4

    .line 141
    or-int/2addr v3, v4

    .line 142
    and-int/lit8 v4, p7, 0x70

    .line 144
    xor-int/lit8 v4, v4, 0x30

    .line 146
    const/16 v5, 0x20

    .line 148
    if-le v4, v5, :cond_9

    .line 150
    invoke-interface {p6, p2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 153
    move-result v4

    .line 154
    if-nez v4, :cond_b

    .line 156
    :cond_9
    and-int/lit8 p7, p7, 0x30

    .line 158
    if-ne p7, v5, :cond_a

    .line 160
    goto :goto_2

    .line 161
    :cond_a
    move v1, v2

    .line 162
    :cond_b
    :goto_2
    or-int p7, v3, v1

    .line 164
    invoke-interface {p6, p8}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 167
    move-result p8

    .line 168
    or-int/2addr p7, p8

    .line 169
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 172
    move-result p8

    .line 173
    invoke-interface {p6, p8}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 176
    move-result p8

    .line 177
    or-int/2addr p7, p8

    .line 178
    invoke-interface {p6}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 181
    move-result-object p8

    .line 182
    if-nez p7, :cond_c

    .line 184
    sget-object p7, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 186
    invoke-virtual {p7}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 189
    move-result-object p7

    .line 190
    if-ne p8, p7, :cond_d

    .line 192
    :cond_c
    new-instance p7, Landroidx/compose/foundation/pager/y;

    .line 194
    invoke-direct {p7, p1, v0, p5}, Landroidx/compose/foundation/pager/y;-><init>(Landroidx/compose/foundation/pager/o1;Landroidx/compose/ui/unit/x;F)V

    .line 197
    invoke-static {p1, p2, p7}, Landroidx/compose/foundation/gestures/snapping/g;->a(Landroidx/compose/foundation/pager/o1;Landroidx/compose/foundation/pager/g1;Lkotlin/jvm/functions/Function3;)Landroidx/compose/foundation/gestures/snapping/n;

    .line 200
    move-result-object p1

    .line 201
    invoke-static {p1, p3, p4}, Landroidx/compose/foundation/gestures/snapping/m;->t(Landroidx/compose/foundation/gestures/snapping/n;Landroidx/compose/animation/core/g0;Landroidx/compose/animation/core/n;)Landroidx/compose/foundation/gestures/l5;

    .line 204
    move-result-object p8

    .line 205
    invoke-interface {p6, p8}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 208
    :cond_d
    check-cast p8, Landroidx/compose/foundation/gestures/l5;

    .line 210
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 213
    move-result p1

    .line 214
    if-eqz p1, :cond_e

    .line 216
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 219
    :cond_e
    return-object p8
.end method

.method public final d(Landroidx/compose/foundation/pager/o1;Landroidx/compose/foundation/gestures/u3;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/input/nestedscroll/a;
    .locals 5
    .param p1    # Landroidx/compose/foundation/pager/o1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/gestures/u3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x5b7a
        key = 0x344edb10
        startOffset = 0x5a7d
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const-string v0, "androidx.compose.foundation.pager.PagerDefaults.pageNestedScrollConnection (Pager.kt:435)"

    .line 9
    const v1, 0x344edb10

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p4, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    and-int/lit8 v0, p4, 0xe

    .line 18
    xor-int/lit8 v0, v0, 0x6

    .line 20
    const/4 v1, 0x0

    .line 21
    const/4 v2, 0x1

    .line 22
    const/4 v3, 0x4

    .line 23
    if-le v0, v3, :cond_1

    .line 25
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_2

    .line 31
    :cond_1
    and-int/lit8 v0, p4, 0x6

    .line 33
    if-ne v0, v3, :cond_3

    .line 35
    :cond_2
    move v0, v2

    .line 36
    goto :goto_0

    .line 37
    :cond_3
    move v0, v1

    .line 38
    :goto_0
    and-int/lit8 v3, p4, 0x70

    .line 40
    xor-int/lit8 v3, v3, 0x30

    .line 42
    const/16 v4, 0x20

    .line 44
    if-le v3, v4, :cond_4

    .line 46
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 49
    move-result v3

    .line 50
    invoke-interface {p3, v3}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 53
    move-result v3

    .line 54
    if-nez v3, :cond_5

    .line 56
    :cond_4
    and-int/lit8 p4, p4, 0x30

    .line 58
    if-ne p4, v4, :cond_6

    .line 60
    :cond_5
    move v1, v2

    .line 61
    :cond_6
    or-int p4, v0, v1

    .line 63
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 66
    move-result-object v0

    .line 67
    if-nez p4, :cond_7

    .line 69
    sget-object p4, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 71
    invoke-virtual {p4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 74
    move-result-object p4

    .line 75
    if-ne v0, p4, :cond_8

    .line 77
    :cond_7
    new-instance v0, Landroidx/compose/foundation/pager/a;

    .line 79
    invoke-direct {v0, p1, p2}, Landroidx/compose/foundation/pager/a;-><init>(Landroidx/compose/foundation/pager/o1;Landroidx/compose/foundation/gestures/u3;)V

    .line 82
    invoke-interface {p3, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 85
    :cond_8
    check-cast v0, Landroidx/compose/foundation/pager/a;

    .line 87
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 90
    move-result p1

    .line 91
    if-eqz p1, :cond_9

    .line 93
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 96
    :cond_9
    return-object v0
.end method

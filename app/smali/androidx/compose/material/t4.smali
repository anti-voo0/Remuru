.class public final Landroidx/compose/material/t4;
.super Ljava/lang/Object;
.source "Button.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Button.kt\nandroidx/compose/material/ButtonDefaults\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,613:1\n113#2:614\n113#2:615\n113#2:616\n113#2:617\n113#2:618\n113#2:619\n113#2:620\n113#2:621\n113#2:622\n113#2:623\n113#2:630\n113#2:631\n113#2:632\n113#2:633\n113#2:634\n113#2:635\n113#2:636\n113#2:637\n1047#3,6:624\n*S KotlinDebug\n*F\n+ 1 Button.kt\nandroidx/compose/material/ButtonDefaults\n*L\n344#1:614\n345#1:615\n346#1:616\n352#1:617\n353#1:618\n370#1:619\n371#1:620\n372#1:621\n373#1:622\n374#1:623\n294#1:630\n295#1:631\n310#1:632\n316#1:633\n323#1:634\n330#1:635\n468#1:636\n479#1:637\n376#1:624,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0010\u0007\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J-\u0010\t\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJA\u0010\r\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u000b\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\r\u0010\u000eJ7\u0010\u0015\u001a\u00020\u00142\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u000f2\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u000f2\u0008\u0008\u0002\u0010\u0012\u001a\u00020\u000f2\u0008\u0008\u0002\u0010\u0013\u001a\u00020\u000fH\u0007\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J-\u0010\u0017\u001a\u00020\u00142\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u000f2\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u000f2\u0008\u0008\u0002\u0010\u0013\u001a\u00020\u000fH\u0007\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J-\u0010\u0019\u001a\u00020\u00142\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u000f2\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u000f2\u0008\u0008\u0002\u0010\u0013\u001a\u00020\u000fH\u0007\u00a2\u0006\u0004\u0008\u0019\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010\u001aR\u0017\u0010!\u001a\u00020\u001d8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001e\u0010\u001f\u001a\u0004\u0008\u001e\u0010 R\u0017\u0010%\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\"\u0010\u001a\u001a\u0004\u0008#\u0010$R\u0017\u0010(\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008&\u0010\u001a\u001a\u0004\u0008\'\u0010$R\u0017\u0010)\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\'\u0010\u001a\u001a\u0004\u0008\"\u0010$R\u0017\u0010*\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008#\u0010\u001a\u001a\u0004\u0008&\u0010$R\u0014\u0010-\u001a\u00020+8\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008,\u0010\u001aR\u0017\u0010/\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008.\u0010\u001a\u001a\u0004\u0008.\u0010$R\u0014\u00101\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00080\u0010\u001aR\u0017\u00102\u001a\u00020\u001d8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0017\u0010\u001f\u001a\u0004\u00080\u0010 R\u0011\u00105\u001a\u0002038G\u00a2\u0006\u0006\u001a\u0004\u0008,\u00104\u00a8\u00066"
    }
    d2 = {
        "Landroidx/compose/material/t4;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/ui/unit/i;",
        "defaultElevation",
        "pressedElevation",
        "disabledElevation",
        "Landroidx/compose/material/u4;",
        "c",
        "(FFFLandroidx/compose/runtime/h0;II)Landroidx/compose/material/u4;",
        "hoveredElevation",
        "focusedElevation",
        "b",
        "(FFFFFLandroidx/compose/runtime/h0;II)Landroidx/compose/material/u4;",
        "Landroidx/compose/ui/graphics/h2;",
        "backgroundColor",
        "contentColor",
        "disabledBackgroundColor",
        "disabledContentColor",
        "Landroidx/compose/material/s4;",
        "a",
        "(JJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material/s4;",
        "l",
        "(JJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material/s4;",
        "m",
        "F",
        "ButtonHorizontalPadding",
        "ButtonVerticalPadding",
        "Landroidx/compose/foundation/layout/g8;",
        "d",
        "Landroidx/compose/foundation/layout/g8;",
        "()Landroidx/compose/foundation/layout/g8;",
        "ContentPadding",
        "e",
        "h",
        "()F",
        "MinWidth",
        "f",
        "g",
        "MinHeight",
        "IconSize",
        "IconSpacing",
        "",
        "i",
        "OutlinedBorderOpacity",
        "j",
        "OutlinedBorderSize",
        "k",
        "TextButtonHorizontalPadding",
        "TextButtonContentPadding",
        "Landroidx/compose/foundation/l1;",
        "(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/l1;",
        "outlinedBorder",
        "material"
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
        "SMAP\nButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Button.kt\nandroidx/compose/material/ButtonDefaults\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,613:1\n113#2:614\n113#2:615\n113#2:616\n113#2:617\n113#2:618\n113#2:619\n113#2:620\n113#2:621\n113#2:622\n113#2:623\n113#2:630\n113#2:631\n113#2:632\n113#2:633\n113#2:634\n113#2:635\n113#2:636\n113#2:637\n1047#3,6:624\n*S KotlinDebug\n*F\n+ 1 Button.kt\nandroidx/compose/material/ButtonDefaults\n*L\n344#1:614\n345#1:615\n346#1:616\n352#1:617\n353#1:618\n370#1:619\n371#1:620\n372#1:621\n373#1:622\n374#1:623\n294#1:630\n295#1:631\n310#1:632\n316#1:633\n323#1:634\n330#1:635\n468#1:636\n479#1:637\n376#1:624,6\n*E\n"
    }
.end annotation


# static fields
.field public static final a:Landroidx/compose/material/t4;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:F

.field private static final c:F

.field private static final d:Landroidx/compose/foundation/layout/g8;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final e:F

.field private static final f:F

.field private static final g:F

.field private static final h:F

.field public static final i:F = 0.12f

.field private static final j:F

.field private static final k:F

.field private static final l:Landroidx/compose/foundation/layout/g8;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final m:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material/t4;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/material/t4;->a:Landroidx/compose/material/t4;

    .line 8
    const/16 v0, 0x10

    .line 10
    int-to-float v0, v0

    .line 11
    sput v0, Landroidx/compose/material/t4;->b:F

    .line 13
    const/16 v1, 0x8

    .line 15
    int-to-float v1, v1

    .line 16
    sput v1, Landroidx/compose/material/t4;->c:F

    .line 18
    invoke-static {v0, v1, v0, v1}, Landroidx/compose/foundation/layout/d8;->i(FFFF)Landroidx/compose/foundation/layout/g8;

    .line 21
    move-result-object v0

    .line 22
    sput-object v0, Landroidx/compose/material/t4;->d:Landroidx/compose/foundation/layout/g8;

    .line 24
    const/16 v2, 0x40

    .line 26
    int-to-float v2, v2

    .line 27
    sput v2, Landroidx/compose/material/t4;->e:F

    .line 29
    const/16 v2, 0x24

    .line 31
    int-to-float v2, v2

    .line 32
    sput v2, Landroidx/compose/material/t4;->f:F

    .line 34
    const/16 v2, 0x12

    .line 36
    int-to-float v2, v2

    .line 37
    sput v2, Landroidx/compose/material/t4;->g:F

    .line 39
    sput v1, Landroidx/compose/material/t4;->h:F

    .line 41
    const/4 v2, 0x1

    .line 42
    int-to-float v2, v2

    .line 43
    sput v2, Landroidx/compose/material/t4;->j:F

    .line 45
    sput v1, Landroidx/compose/material/t4;->k:F

    .line 47
    invoke-interface {v0}, Landroidx/compose/foundation/layout/g8;->d()F

    .line 50
    move-result v2

    .line 51
    invoke-interface {v0}, Landroidx/compose/foundation/layout/g8;->a()F

    .line 54
    move-result v0

    .line 55
    invoke-static {v1, v2, v1, v0}, Landroidx/compose/foundation/layout/d8;->i(FFFF)Landroidx/compose/foundation/layout/g8;

    .line 58
    move-result-object v0

    .line 59
    sput-object v0, Landroidx/compose/material/t4;->l:Landroidx/compose/foundation/layout/g8;

    .line 61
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


# virtual methods
.method public final a(JJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material/s4;
    .locals 17
    .param p9    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x4528
        key = 0x6f7b993e
        startOffset = 0x425e
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p9

    .line 3
    move/from16 v1, p10

    .line 5
    and-int/lit8 v2, p11, 0x1

    .line 7
    const/4 v3, 0x6

    .line 8
    if-eqz v2, :cond_0

    .line 10
    sget-object v2, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 12
    invoke-virtual {v2, v0, v3}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v2}, Landroidx/compose/material/a6;->j()J

    .line 19
    move-result-wide v4

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move-wide/from16 v4, p1

    .line 23
    :goto_0
    and-int/lit8 v2, p11, 0x2

    .line 25
    if-eqz v2, :cond_1

    .line 27
    and-int/lit8 v2, v1, 0xe

    .line 29
    invoke-static {v4, v5, v0, v2}, Landroidx/compose/material/c6;->d(JLandroidx/compose/runtime/h0;I)J

    .line 32
    move-result-wide v6

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    move-wide/from16 v6, p3

    .line 36
    :goto_1
    and-int/lit8 v2, p11, 0x4

    .line 38
    if-eqz v2, :cond_2

    .line 40
    sget-object v2, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 42
    invoke-virtual {v2, v0, v3}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 45
    move-result-object v8

    .line 46
    invoke-virtual {v8}, Landroidx/compose/material/a6;->i()J

    .line 49
    move-result-wide v9

    .line 50
    const/16 v15, 0xe

    .line 52
    const/16 v16, 0x0

    .line 54
    const v11, 0x3df5c28f    # 0.12f

    .line 57
    const/4 v12, 0x0

    .line 58
    const/4 v13, 0x0

    .line 59
    const/4 v14, 0x0

    .line 60
    invoke-static/range {v9 .. v16}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 63
    move-result-wide v8

    .line 64
    invoke-virtual {v2, v0, v3}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 67
    move-result-object v2

    .line 68
    invoke-virtual {v2}, Landroidx/compose/material/a6;->n()J

    .line 71
    move-result-wide v10

    .line 72
    invoke-static {v8, v9, v10, v11}, Landroidx/compose/ui/graphics/j2;->j(JJ)J

    .line 75
    move-result-wide v8

    .line 76
    goto :goto_2

    .line 77
    :cond_2
    move-wide/from16 v8, p5

    .line 79
    :goto_2
    and-int/lit8 v2, p11, 0x8

    .line 81
    if-eqz v2, :cond_3

    .line 83
    sget-object v2, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 85
    invoke-virtual {v2, v0, v3}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 88
    move-result-object v2

    .line 89
    invoke-virtual {v2}, Landroidx/compose/material/a6;->i()J

    .line 92
    move-result-wide v10

    .line 93
    sget-object v2, Landroidx/compose/material/a7;->a:Landroidx/compose/material/a7;

    .line 95
    invoke-virtual {v2, v0, v3}, Landroidx/compose/material/a7;->b(Landroidx/compose/runtime/h0;I)F

    .line 98
    move-result v0

    .line 99
    const/16 v2, 0xe

    .line 101
    const/4 v3, 0x0

    .line 102
    const/4 v12, 0x0

    .line 103
    const/4 v13, 0x0

    .line 104
    const/4 v14, 0x0

    .line 105
    move/from16 p3, v0

    .line 107
    move/from16 p7, v2

    .line 109
    move-object/from16 p8, v3

    .line 111
    move-wide/from16 p1, v10

    .line 113
    move/from16 p4, v12

    .line 115
    move/from16 p5, v13

    .line 117
    move/from16 p6, v14

    .line 119
    invoke-static/range {p1 .. p8}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 122
    move-result-wide v2

    .line 123
    goto :goto_3

    .line 124
    :cond_3
    move-wide/from16 v2, p7

    .line 126
    :goto_3
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 129
    move-result v0

    .line 130
    if-eqz v0, :cond_4

    .line 132
    const/4 v0, -0x1

    .line 133
    const-string v10, "androidx.compose.material.ButtonDefaults.buttonColors (Button.kt:412)"

    .line 135
    const v11, 0x6f7b993e

    .line 138
    invoke-static {v11, v1, v0, v10}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 141
    :cond_4
    new-instance v0, Landroidx/compose/material/e7;

    .line 143
    const/4 v1, 0x0

    .line 144
    move-object/from16 p1, v0

    .line 146
    move-object/from16 p10, v1

    .line 148
    move-wide/from16 p8, v2

    .line 150
    move-wide/from16 p2, v4

    .line 152
    move-wide/from16 p4, v6

    .line 154
    move-wide/from16 p6, v8

    .line 156
    invoke-direct/range {p1 .. p10}, Landroidx/compose/material/e7;-><init>(JJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 159
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 162
    move-result v1

    .line 163
    if-eqz v1, :cond_5

    .line 165
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 168
    :cond_5
    return-object v0
.end method

.method public final b(FFFFFLandroidx/compose/runtime/h0;II)Landroidx/compose/material/u4;
    .locals 7
    .param p6    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x406c
        key = -0x2bf05456
        startOffset = 0x3d82
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p8, 0x1

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 p1, 0x2

    .line 6
    int-to-float p1, p1

    .line 7
    :cond_0
    move v1, p1

    .line 8
    and-int/lit8 p1, p8, 0x2

    .line 10
    if-eqz p1, :cond_1

    .line 12
    const/16 p1, 0x8

    .line 14
    int-to-float p2, p1

    .line 15
    :cond_1
    move v2, p2

    .line 16
    and-int/lit8 p1, p8, 0x4

    .line 18
    const/4 p2, 0x0

    .line 19
    if-eqz p1, :cond_2

    .line 21
    int-to-float p3, p2

    .line 22
    :cond_2
    move v3, p3

    .line 23
    and-int/lit8 p1, p8, 0x8

    .line 25
    const/4 p3, 0x4

    .line 26
    if-eqz p1, :cond_3

    .line 28
    int-to-float p4, p3

    .line 29
    :cond_3
    move v4, p4

    .line 30
    and-int/lit8 p1, p8, 0x10

    .line 32
    if-eqz p1, :cond_4

    .line 34
    int-to-float p5, p3

    .line 35
    :cond_4
    move v5, p5

    .line 36
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 39
    move-result p1

    .line 40
    if-eqz p1, :cond_5

    .line 42
    const-string p1, "androidx.compose.material.ButtonDefaults.elevation (Button.kt:374)"

    .line 44
    const p4, -0x2bf05456

    .line 47
    const/4 p5, -0x1

    .line 48
    invoke-static {p4, p7, p5, p1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 51
    :cond_5
    and-int/lit8 p1, p7, 0xe

    .line 53
    xor-int/lit8 p1, p1, 0x6

    .line 55
    const/4 p4, 0x1

    .line 56
    if-le p1, p3, :cond_6

    .line 58
    invoke-interface {p6, v1}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 61
    move-result p1

    .line 62
    if-nez p1, :cond_7

    .line 64
    :cond_6
    and-int/lit8 p1, p7, 0x6

    .line 66
    if-ne p1, p3, :cond_8

    .line 68
    :cond_7
    move p1, p4

    .line 69
    goto :goto_0

    .line 70
    :cond_8
    move p1, p2

    .line 71
    :goto_0
    and-int/lit8 p3, p7, 0x70

    .line 73
    xor-int/lit8 p3, p3, 0x30

    .line 75
    const/16 p5, 0x20

    .line 77
    if-le p3, p5, :cond_9

    .line 79
    invoke-interface {p6, v2}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 82
    move-result p3

    .line 83
    if-nez p3, :cond_a

    .line 85
    :cond_9
    and-int/lit8 p3, p7, 0x30

    .line 87
    if-ne p3, p5, :cond_b

    .line 89
    :cond_a
    move p3, p4

    .line 90
    goto :goto_1

    .line 91
    :cond_b
    move p3, p2

    .line 92
    :goto_1
    or-int/2addr p1, p3

    .line 93
    and-int/lit16 p3, p7, 0x380

    .line 95
    xor-int/lit16 p3, p3, 0x180

    .line 97
    const/16 p5, 0x100

    .line 99
    if-le p3, p5, :cond_c

    .line 101
    invoke-interface {p6, v3}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 104
    move-result p3

    .line 105
    if-nez p3, :cond_d

    .line 107
    :cond_c
    and-int/lit16 p3, p7, 0x180

    .line 109
    if-ne p3, p5, :cond_e

    .line 111
    :cond_d
    move p3, p4

    .line 112
    goto :goto_2

    .line 113
    :cond_e
    move p3, p2

    .line 114
    :goto_2
    or-int/2addr p1, p3

    .line 115
    and-int/lit16 p3, p7, 0x1c00

    .line 117
    xor-int/lit16 p3, p3, 0xc00

    .line 119
    const/16 p5, 0x800

    .line 121
    if-le p3, p5, :cond_f

    .line 123
    invoke-interface {p6, v4}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 126
    move-result p3

    .line 127
    if-nez p3, :cond_10

    .line 129
    :cond_f
    and-int/lit16 p3, p7, 0xc00

    .line 131
    if-ne p3, p5, :cond_11

    .line 133
    :cond_10
    move p3, p4

    .line 134
    goto :goto_3

    .line 135
    :cond_11
    move p3, p2

    .line 136
    :goto_3
    or-int/2addr p1, p3

    .line 137
    const p3, 0xe000

    .line 140
    and-int/2addr p3, p7

    .line 141
    xor-int/lit16 p3, p3, 0x6000

    .line 143
    const/16 p5, 0x4000

    .line 145
    if-le p3, p5, :cond_12

    .line 147
    invoke-interface {p6, v5}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 150
    move-result p3

    .line 151
    if-nez p3, :cond_13

    .line 153
    :cond_12
    and-int/lit16 p3, p7, 0x6000

    .line 155
    if-ne p3, p5, :cond_14

    .line 157
    :cond_13
    move p2, p4

    .line 158
    :cond_14
    or-int/2addr p1, p2

    .line 159
    invoke-interface {p6}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 162
    move-result-object p2

    .line 163
    if-nez p1, :cond_15

    .line 165
    sget-object p1, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 167
    invoke-virtual {p1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 170
    move-result-object p1

    .line 171
    if-ne p2, p1, :cond_16

    .line 173
    :cond_15
    new-instance v0, Landroidx/compose/material/f7;

    .line 175
    const/4 v6, 0x0

    .line 176
    invoke-direct/range {v0 .. v6}, Landroidx/compose/material/f7;-><init>(FFFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 179
    invoke-interface {p6, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 182
    move-object p2, v0

    .line 183
    :cond_16
    check-cast p2, Landroidx/compose/material/f7;

    .line 185
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 188
    move-result p1

    .line 189
    if-eqz p1, :cond_17

    .line 191
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 194
    :cond_17
    return-object p2
.end method

.method public final c(FFFLandroidx/compose/runtime/h0;II)Landroidx/compose/material/u4;
    .locals 9
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x3aad
        key = 0x55265a6a
        startOffset = 0x3954
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Use another overload of elevation"
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p6, 0x1

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 p1, 0x2

    .line 6
    int-to-float p1, p1

    .line 7
    :cond_0
    move v1, p1

    .line 8
    and-int/lit8 p1, p6, 0x2

    .line 10
    if-eqz p1, :cond_1

    .line 12
    const/16 p1, 0x8

    .line 14
    int-to-float p2, p1

    .line 15
    :cond_1
    move v2, p2

    .line 16
    const/4 p1, 0x4

    .line 17
    and-int/lit8 p2, p6, 0x4

    .line 19
    if-eqz p2, :cond_2

    .line 21
    const/4 p2, 0x0

    .line 22
    int-to-float p3, p2

    .line 23
    :cond_2
    move v3, p3

    .line 24
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 27
    move-result p2

    .line 28
    if-eqz p2, :cond_3

    .line 30
    const/4 p2, -0x1

    .line 31
    const-string p3, "androidx.compose.material.ButtonDefaults.elevation (Button.kt:347)"

    .line 33
    const p6, 0x55265a6a

    .line 36
    invoke-static {p6, p5, p2, p3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 39
    :cond_3
    int-to-float v4, p1

    .line 40
    and-int/lit8 p1, p5, 0xe

    .line 42
    or-int/lit16 p1, p1, 0x6c00

    .line 44
    and-int/lit8 p2, p5, 0x70

    .line 46
    or-int/2addr p1, p2

    .line 47
    and-int/lit16 p2, p5, 0x380

    .line 49
    or-int/2addr p1, p2

    .line 50
    shl-int/lit8 p2, p5, 0x6

    .line 52
    const/high16 p3, 0x70000

    .line 54
    and-int/2addr p2, p3

    .line 55
    or-int v7, p1, p2

    .line 57
    const/4 v8, 0x0

    .line 58
    move v5, v4

    .line 59
    move-object v0, p0

    .line 60
    move-object v6, p4

    .line 61
    invoke-virtual/range {v0 .. v8}, Landroidx/compose/material/t4;->b(FFFFFLandroidx/compose/runtime/h0;II)Landroidx/compose/material/u4;

    .line 64
    move-result-object p1

    .line 65
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 68
    move-result p2

    .line 69
    if-eqz p2, :cond_4

    .line 71
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 74
    :cond_4
    return-object p1
.end method

.method public final d()Landroidx/compose/foundation/layout/g8;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material/t4;->d:Landroidx/compose/foundation/layout/g8;

    .line 3
    return-object v0
.end method

.method public final e()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material/t4;->g:F

    .line 3
    return v0
.end method

.method public final f()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material/t4;->h:F

    .line 3
    return v0
.end method

.method public final g()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material/t4;->f:F

    .line 3
    return v0
.end method

.method public final h()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material/t4;->e:F

    .line 3
    return v0
.end method

.method public final i(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/l1;
    .locals 8
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x4e86
        key = -0x7ca6e789
        startOffset = 0x4dcb
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getOutlinedBorder"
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
    const/4 v0, -0x1

    .line 8
    const-string v1, "androidx.compose.material.ButtonDefaults.<get-outlinedBorder> (Button.kt:473)"

    .line 10
    const v2, -0x7ca6e789

    .line 13
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget p2, Landroidx/compose/material/t4;->j:F

    .line 18
    sget-object v0, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 20
    const/4 v1, 0x6

    .line 21
    invoke-virtual {v0, p1, v1}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p1}, Landroidx/compose/material/a6;->i()J

    .line 28
    move-result-wide v0

    .line 29
    const/16 v6, 0xe

    .line 31
    const/4 v7, 0x0

    .line 32
    const v2, 0x3df5c28f    # 0.12f

    .line 35
    const/4 v3, 0x0

    .line 36
    const/4 v4, 0x0

    .line 37
    const/4 v5, 0x0

    .line 38
    invoke-static/range {v0 .. v7}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 41
    move-result-wide v0

    .line 42
    invoke-static {p2, v0, v1}, Landroidx/compose/foundation/m1;->a(FJ)Landroidx/compose/foundation/l1;

    .line 45
    move-result-object p1

    .line 46
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 49
    move-result p2

    .line 50
    if-eqz p2, :cond_1

    .line 52
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 55
    :cond_1
    return-object p1
.end method

.method public final j()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material/t4;->j:F

    .line 3
    return v0
.end method

.method public final k()Landroidx/compose/foundation/layout/g8;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material/t4;->l:Landroidx/compose/foundation/layout/g8;

    .line 3
    return-object v0
.end method

.method public final l(JJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material/s4;
    .locals 18
    .param p7    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x48e0
        key = -0x7e9fdd4d
        startOffset = 0x46d1
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p7

    .line 3
    and-int/lit8 v1, p9, 0x1

    .line 5
    const/4 v2, 0x6

    .line 6
    if-eqz v1, :cond_0

    .line 8
    sget-object v1, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 10
    invoke-virtual {v1, v0, v2}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1}, Landroidx/compose/material/a6;->n()J

    .line 17
    move-result-wide v3

    .line 18
    move-wide v6, v3

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-wide/from16 v6, p1

    .line 22
    :goto_0
    and-int/lit8 v1, p9, 0x2

    .line 24
    if-eqz v1, :cond_1

    .line 26
    sget-object v1, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 28
    invoke-virtual {v1, v0, v2}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v1}, Landroidx/compose/material/a6;->j()J

    .line 35
    move-result-wide v3

    .line 36
    move-wide v8, v3

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    move-wide/from16 v8, p3

    .line 40
    :goto_1
    and-int/lit8 v1, p9, 0x4

    .line 42
    if-eqz v1, :cond_2

    .line 44
    sget-object v1, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 46
    invoke-virtual {v1, v0, v2}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {v1}, Landroidx/compose/material/a6;->i()J

    .line 53
    move-result-wide v10

    .line 54
    sget-object v1, Landroidx/compose/material/a7;->a:Landroidx/compose/material/a7;

    .line 56
    invoke-virtual {v1, v0, v2}, Landroidx/compose/material/a7;->b(Landroidx/compose/runtime/h0;I)F

    .line 59
    move-result v12

    .line 60
    const/16 v16, 0xe

    .line 62
    const/16 v17, 0x0

    .line 64
    const/4 v13, 0x0

    .line 65
    const/4 v14, 0x0

    .line 66
    const/4 v15, 0x0

    .line 67
    invoke-static/range {v10 .. v17}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 70
    move-result-wide v0

    .line 71
    move-wide v12, v0

    .line 72
    goto :goto_2

    .line 73
    :cond_2
    move-wide/from16 v12, p5

    .line 75
    :goto_2
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 78
    move-result v0

    .line 79
    if-eqz v0, :cond_3

    .line 81
    const/4 v0, -0x1

    .line 82
    const-string v1, "androidx.compose.material.ButtonDefaults.outlinedButtonColors (Button.kt:434)"

    .line 84
    const v2, -0x7e9fdd4d

    .line 87
    move/from16 v3, p8

    .line 89
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 92
    :cond_3
    new-instance v5, Landroidx/compose/material/e7;

    .line 94
    const/4 v14, 0x0

    .line 95
    move-wide v10, v6

    .line 96
    invoke-direct/range {v5 .. v14}, Landroidx/compose/material/e7;-><init>(JJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 99
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 102
    move-result v0

    .line 103
    if-eqz v0, :cond_4

    .line 105
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 108
    :cond_4
    return-object v5
.end method

.method public final m(JJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material/s4;
    .locals 16
    .param p7    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x4c78
        key = 0xae46cc8
        startOffset = 0x4a78
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p7

    .line 3
    and-int/lit8 v1, p9, 0x1

    .line 5
    if-eqz v1, :cond_0

    .line 7
    sget-object v1, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 9
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->j()J

    .line 15
    move-result-wide v1

    .line 16
    move-wide v4, v1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move-wide/from16 v4, p1

    .line 20
    :goto_0
    and-int/lit8 v1, p9, 0x2

    .line 22
    const/4 v2, 0x6

    .line 23
    if-eqz v1, :cond_1

    .line 25
    sget-object v1, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 27
    invoke-virtual {v1, v0, v2}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v1}, Landroidx/compose/material/a6;->j()J

    .line 34
    move-result-wide v6

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    move-wide/from16 v6, p3

    .line 38
    :goto_1
    and-int/lit8 v1, p9, 0x4

    .line 40
    if-eqz v1, :cond_2

    .line 42
    sget-object v1, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 44
    invoke-virtual {v1, v0, v2}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {v1}, Landroidx/compose/material/a6;->i()J

    .line 51
    move-result-wide v8

    .line 52
    sget-object v1, Landroidx/compose/material/a7;->a:Landroidx/compose/material/a7;

    .line 54
    invoke-virtual {v1, v0, v2}, Landroidx/compose/material/a7;->b(Landroidx/compose/runtime/h0;I)F

    .line 57
    move-result v10

    .line 58
    const/16 v14, 0xe

    .line 60
    const/4 v15, 0x0

    .line 61
    const/4 v11, 0x0

    .line 62
    const/4 v12, 0x0

    .line 63
    const/4 v13, 0x0

    .line 64
    invoke-static/range {v8 .. v15}, Landroidx/compose/ui/graphics/h2;->w(JFFFFILjava/lang/Object;)J

    .line 67
    move-result-wide v0

    .line 68
    move-wide v10, v0

    .line 69
    goto :goto_2

    .line 70
    :cond_2
    move-wide/from16 v10, p5

    .line 72
    :goto_2
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 75
    move-result v0

    .line 76
    if-eqz v0, :cond_3

    .line 78
    const/4 v0, -0x1

    .line 79
    const-string v1, "androidx.compose.material.ButtonDefaults.textButtonColors (Button.kt:456)"

    .line 81
    const v2, 0xae46cc8

    .line 84
    move/from16 v3, p8

    .line 86
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 89
    :cond_3
    new-instance v3, Landroidx/compose/material/e7;

    .line 91
    const/4 v12, 0x0

    .line 92
    move-wide v8, v4

    .line 93
    invoke-direct/range {v3 .. v12}, Landroidx/compose/material/e7;-><init>(JJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 96
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 99
    move-result v0

    .line 100
    if-eqz v0, :cond_4

    .line 102
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 105
    :cond_4
    return-object v3
.end method

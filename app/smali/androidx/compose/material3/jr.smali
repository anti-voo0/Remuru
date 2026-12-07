.class public final Landroidx/compose/material3/jr;
.super Ljava/lang/Object;
.source "ProgressIndicator.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nProgressIndicator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProgressIndicator.kt\nandroidx/compose/material3/ProgressIndicatorDefaults\n+ 2 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 6 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 8 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n1#1,1075:1\n61#2:1076\n61#2:1079\n57#2:1103\n61#2:1106\n57#2:1113\n61#2:1116\n70#3:1077\n70#3:1080\n60#3:1104\n70#3:1107\n53#3,3:1110\n60#3:1114\n70#3:1117\n53#3,3:1120\n53#3,3:1124\n22#4:1078\n22#4:1081\n22#4:1105\n22#4:1108\n22#4:1115\n22#4:1118\n74#5:1082\n167#6,6:1083\n249#6,14:1089\n30#7:1109\n30#7:1119\n33#8:1123\n*S KotlinDebug\n*F\n+ 1 ProgressIndicator.kt\nandroidx/compose/material3/ProgressIndicatorDefaults\n*L\n915#1:1076\n920#1:1079\n896#1:1103\n897#1:1106\n905#1:1113\n906#1:1116\n915#1:1077\n920#1:1080\n896#1:1104\n897#1:1107\n895#1:1110,3\n905#1:1114\n906#1:1117\n904#1:1120,3\n908#1:1124,3\n915#1:1078\n920#1:1081\n896#1:1105\n897#1:1108\n905#1:1115\n906#1:1118\n920#1:1082\n923#1:1083,6\n923#1:1089,14\n895#1:1109\n904#1:1119\n908#1:1123\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u001b\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0010\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J-\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u0017\u0010\u0013\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u0010\u001a\u0004\u0008\u0011\u0010\u0012R\u0017\u0010\u0018\u001a\u00020\n8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0017R\u0017\u0010\u001a\u001a\u00020\n8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0019\u0010\u0015\u001a\u0004\u0008\u0019\u0010\u0017R\u0017\u0010\u001d\u001a\u00020\n8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001b\u0010\u0015\u001a\u0004\u0008\u001c\u0010\u0017R \u0010 \u001a\u00020\u00068\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u001c\u0010\u0010\u0012\u0004\u0008\u001f\u0010\u0003\u001a\u0004\u0008\u001e\u0010\u0012R \u0010$\u001a\u00020\u00068\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008!\u0010\u0010\u0012\u0004\u0008#\u0010\u0003\u001a\u0004\u0008\"\u0010\u0012R \u0010\'\u001a\u00020\u00068\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008%\u0010\u0010\u0012\u0004\u0008&\u0010\u0003\u001a\u0004\u0008%\u0010\u0012R\u001d\u0010-\u001a\u0008\u0012\u0004\u0012\u00020)0(8\u0006\u00a2\u0006\u000c\n\u0004\u0008&\u0010*\u001a\u0004\u0008+\u0010,R\u001a\u00101\u001a\u00020\u00088GX\u0087\u0004\u00a2\u0006\u000c\u0012\u0004\u00080\u0010\u0003\u001a\u0004\u0008.\u0010/R\u0011\u00103\u001a\u00020\u00088G\u00a2\u0006\u0006\u001a\u0004\u00082\u0010/R\u0011\u00104\u001a\u00020\u00088G\u00a2\u0006\u0006\u001a\u0004\u0008\u0014\u0010/R\u0011\u00106\u001a\u00020\u00088G\u00a2\u0006\u0006\u001a\u0004\u00085\u0010/R\u0011\u00107\u001a\u00020\u00088G\u00a2\u0006\u0006\u001a\u0004\u0008\u001b\u0010/R\u0011\u00108\u001a\u00020\u00088G\u00a2\u0006\u0006\u001a\u0004\u0008!\u0010/\u00a8\u00069"
    }
    d2 = {
        "Landroidx/compose/material3/jr;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/ui/graphics/drawscope/f;",
        "drawScope",
        "Landroidx/compose/ui/unit/i;",
        "stopSize",
        "Landroidx/compose/ui/graphics/h2;",
        "color",
        "Landroidx/compose/ui/graphics/n5;",
        "strokeCap",
        "",
        "a",
        "(Landroidx/compose/ui/graphics/drawscope/f;FJI)V",
        "b",
        "F",
        "j",
        "()F",
        "CircularStrokeWidth",
        "c",
        "I",
        "p",
        "()I",
        "LinearStrokeCap",
        "d",
        "CircularDeterminateStrokeCap",
        "e",
        "f",
        "CircularIndeterminateStrokeCap",
        "r",
        "s",
        "LinearTrackStopIndicatorSize",
        "g",
        "n",
        "o",
        "LinearIndicatorTrackGapSize",
        "h",
        "i",
        "CircularIndicatorTrackGapSize",
        "Landroidx/compose/animation/core/s2;",
        "",
        "Landroidx/compose/animation/core/s2;",
        "t",
        "()Landroidx/compose/animation/core/s2;",
        "ProgressAnimationSpec",
        "k",
        "(Landroidx/compose/runtime/h0;I)J",
        "l",
        "circularTrackColor",
        "m",
        "linearColor",
        "circularColor",
        "q",
        "linearTrackColor",
        "circularDeterminateTrackColor",
        "circularIndeterminateTrackColor",
        "material3"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nProgressIndicator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProgressIndicator.kt\nandroidx/compose/material3/ProgressIndicatorDefaults\n+ 2 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 6 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 8 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n1#1,1075:1\n61#2:1076\n61#2:1079\n57#2:1103\n61#2:1106\n57#2:1113\n61#2:1116\n70#3:1077\n70#3:1080\n60#3:1104\n70#3:1107\n53#3,3:1110\n60#3:1114\n70#3:1117\n53#3,3:1120\n53#3,3:1124\n22#4:1078\n22#4:1081\n22#4:1105\n22#4:1108\n22#4:1115\n22#4:1118\n74#5:1082\n167#6,6:1083\n249#6,14:1089\n30#7:1109\n30#7:1119\n33#8:1123\n*S KotlinDebug\n*F\n+ 1 ProgressIndicator.kt\nandroidx/compose/material3/ProgressIndicatorDefaults\n*L\n915#1:1076\n920#1:1079\n896#1:1103\n897#1:1106\n905#1:1113\n906#1:1116\n915#1:1077\n920#1:1080\n896#1:1104\n897#1:1107\n895#1:1110,3\n905#1:1114\n906#1:1117\n904#1:1120,3\n908#1:1124,3\n915#1:1078\n920#1:1081\n896#1:1105\n897#1:1108\n905#1:1115\n906#1:1118\n920#1:1082\n923#1:1083,6\n923#1:1089,14\n895#1:1109\n904#1:1119\n908#1:1123\n*E\n"
    }
.end annotation


# static fields
.field public static final a:Landroidx/compose/material3/jr;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:F

.field private static final c:I

.field private static final d:I

.field private static final e:I

.field private static final f:F

.field private static final g:F

.field private static final h:F

.field private static final i:Landroidx/compose/animation/core/s2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/s2<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final j:I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/jr;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/material3/jr;->a:Landroidx/compose/material3/jr;

    .line 8
    sget-object v0, Lc0/r;->a:Lc0/r;

    .line 10
    invoke-virtual {v0}, Lc0/r;->f()F

    .line 13
    move-result v1

    .line 14
    sput v1, Landroidx/compose/material3/jr;->b:F

    .line 16
    sget-object v1, Landroidx/compose/ui/graphics/n5;->b:Landroidx/compose/ui/graphics/n5$a;

    .line 18
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    invoke-static {}, Landroidx/compose/ui/graphics/n5;->b()I

    .line 24
    move-result v2

    .line 25
    sput v2, Landroidx/compose/material3/jr;->c:I

    .line 27
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    invoke-static {}, Landroidx/compose/ui/graphics/n5;->b()I

    .line 33
    move-result v2

    .line 34
    sput v2, Landroidx/compose/material3/jr;->d:I

    .line 36
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    invoke-static {}, Landroidx/compose/ui/graphics/n5;->b()I

    .line 42
    move-result v1

    .line 43
    sput v1, Landroidx/compose/material3/jr;->e:I

    .line 45
    sget-object v1, Lc0/c1;->a:Lc0/c1;

    .line 47
    invoke-virtual {v1}, Lc0/c1;->f()F

    .line 50
    move-result v2

    .line 51
    sput v2, Landroidx/compose/material3/jr;->f:F

    .line 53
    invoke-virtual {v1}, Lc0/c1;->h()F

    .line 56
    move-result v1

    .line 57
    sput v1, Landroidx/compose/material3/jr;->g:F

    .line 59
    invoke-virtual {v0}, Lc0/r;->e()F

    .line 62
    move-result v0

    .line 63
    sput v0, Landroidx/compose/material3/jr;->h:F

    .line 65
    new-instance v0, Landroidx/compose/animation/core/s2;

    .line 67
    const v1, 0x3a83126f    # 0.001f

    .line 70
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 73
    move-result-object v1

    .line 74
    const/high16 v2, 0x3f800000    # 1.0f

    .line 76
    const/high16 v3, 0x42480000    # 50.0f

    .line 78
    invoke-direct {v0, v2, v3, v1}, Landroidx/compose/animation/core/s2;-><init>(FFLjava/lang/Object;)V

    .line 81
    sput-object v0, Landroidx/compose/material3/jr;->i:Landroidx/compose/animation/core/s2;

    .line 83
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

.method private static final b(Landroidx/compose/ui/graphics/drawscope/f;IJFF)V
    .locals 30

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/graphics/n5;->b:Landroidx/compose/ui/graphics/n5$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/graphics/n5;->b()I

    .line 9
    move-result v0

    .line 10
    const/high16 v1, 0x40000000    # 2.0f

    .line 12
    const-wide v2, 0xffffffffL

    .line 17
    const/16 v4, 0x20

    .line 19
    move/from16 v5, p1

    .line 21
    if-ne v5, v0, :cond_0

    .line 23
    div-float v8, p4, v1

    .line 25
    invoke-interface/range {p0 .. p0}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 28
    move-result-wide v5

    .line 29
    shr-long/2addr v5, v4

    .line 30
    long-to-int v0, v5

    .line 31
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 34
    move-result v0

    .line 35
    sub-float/2addr v0, v8

    .line 36
    sub-float v0, v0, p5

    .line 38
    invoke-interface/range {p0 .. p0}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 41
    move-result-wide v5

    .line 42
    and-long/2addr v5, v2

    .line 43
    long-to-int v5, v5

    .line 44
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 47
    move-result v5

    .line 48
    div-float/2addr v5, v1

    .line 49
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 52
    move-result v0

    .line 53
    int-to-long v0, v0

    .line 54
    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 57
    move-result v5

    .line 58
    int-to-long v5, v5

    .line 59
    shl-long/2addr v0, v4

    .line 60
    and-long/2addr v2, v5

    .line 61
    or-long v9, v0, v2

    .line 63
    const/16 v15, 0x78

    .line 65
    const/16 v16, 0x0

    .line 67
    const/4 v11, 0x0

    .line 68
    const/4 v12, 0x0

    .line 69
    const/4 v13, 0x0

    .line 70
    const/4 v14, 0x0

    .line 71
    move-object/from16 v5, p0

    .line 73
    move-wide/from16 v6, p2

    .line 75
    invoke-static/range {v5 .. v16}, Landroidx/compose/ui/graphics/drawscope/f;->X5(Landroidx/compose/ui/graphics/drawscope/f;JFJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 78
    return-void

    .line 79
    :cond_0
    invoke-interface/range {p0 .. p0}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 82
    move-result-wide v5

    .line 83
    shr-long/2addr v5, v4

    .line 84
    long-to-int v0, v5

    .line 85
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 88
    move-result v0

    .line 89
    sub-float v0, v0, p4

    .line 91
    sub-float v0, v0, p5

    .line 93
    invoke-interface/range {p0 .. p0}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 96
    move-result-wide v5

    .line 97
    and-long/2addr v5, v2

    .line 98
    long-to-int v5, v5

    .line 99
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 102
    move-result v5

    .line 103
    sub-float v5, v5, p4

    .line 105
    div-float/2addr v5, v1

    .line 106
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 109
    move-result v0

    .line 110
    int-to-long v0, v0

    .line 111
    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 114
    move-result v5

    .line 115
    int-to-long v5, v5

    .line 116
    shl-long/2addr v0, v4

    .line 117
    and-long/2addr v5, v2

    .line 118
    or-long v20, v0, v5

    .line 120
    invoke-static/range {p4 .. p4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 123
    move-result v0

    .line 124
    int-to-long v0, v0

    .line 125
    invoke-static/range {p4 .. p4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 128
    move-result v5

    .line 129
    int-to-long v5, v5

    .line 130
    shl-long/2addr v0, v4

    .line 131
    and-long/2addr v2, v5

    .line 132
    or-long v22, v0, v2

    .line 134
    const/16 v28, 0x78

    .line 136
    const/16 v29, 0x0

    .line 138
    const/16 v24, 0x0

    .line 140
    const/16 v25, 0x0

    .line 142
    const/16 v26, 0x0

    .line 144
    const/16 v27, 0x0

    .line 146
    move-object/from16 v17, p0

    .line 148
    move-wide/from16 v18, p2

    .line 150
    invoke-static/range {v17 .. v29}, Landroidx/compose/ui/graphics/drawscope/f;->e5(Landroidx/compose/ui/graphics/drawscope/f;JJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 153
    return-void
.end method

.method public static synthetic i()V
    .locals 0
    .annotation build Landroidx/compose/material3/af;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic l()V
    .locals 0
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->WARNING:Lkotlin/DeprecationLevel;
        message = "Renamed to circularDeterminateTrackColor or circularIndeterminateTrackColor"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "ProgressIndicatorDefaults.circularIndeterminateTrackColor"
            imports = {}
        .end subannotation
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic o()V
    .locals 0
    .annotation build Landroidx/compose/material3/af;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic s()V
    .locals 0
    .annotation build Landroidx/compose/material3/af;
    .end annotation

    .prologue
    .line 1
    return-void
.end method


# virtual methods
.method public final a(Landroidx/compose/ui/graphics/drawscope/f;FJI)V
    .locals 10
    .param p1    # Landroidx/compose/ui/graphics/drawscope/f;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-interface {p1, p2}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 4
    move-result p2

    .line 5
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 8
    move-result-wide v0

    .line 9
    const-wide v2, 0xffffffffL

    .line 14
    and-long/2addr v0, v2

    .line 15
    long-to-int v0, v0

    .line 16
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 19
    move-result v0

    .line 20
    invoke-static {p2, v0}, Ljava/lang/Math;->min(FF)F

    .line 23
    move-result v8

    .line 24
    invoke-static {}, Landroidx/compose/material3/ps;->P0()F

    .line 27
    move-result p2

    .line 28
    invoke-interface {p1, p2}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 31
    move-result p2

    .line 32
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 35
    move-result-wide v0

    .line 36
    and-long/2addr v0, v2

    .line 37
    long-to-int v0, v0

    .line 38
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 41
    move-result v0

    .line 42
    sub-float/2addr v0, v8

    .line 43
    const/4 v1, 0x2

    .line 44
    int-to-float v1, v1

    .line 45
    div-float/2addr v0, v1

    .line 46
    cmpl-float v1, v0, p2

    .line 48
    if-lez v1, :cond_0

    .line 50
    move v9, p2

    .line 51
    goto :goto_0

    .line 52
    :cond_0
    move v9, v0

    .line 53
    :goto_0
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 56
    move-result-object p2

    .line 57
    sget-object v0, Landroidx/compose/ui/unit/x;->Rtl:Landroidx/compose/ui/unit/x;

    .line 59
    if-ne p2, v0, :cond_1

    .line 61
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->d0()J

    .line 64
    move-result-wide v0

    .line 65
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 68
    move-result-object p2

    .line 69
    invoke-interface {p2}, Landroidx/compose/ui/graphics/drawscope/d;->e()J

    .line 72
    move-result-wide v2

    .line 73
    invoke-interface {p2}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 76
    move-result-object v4

    .line 77
    invoke-interface {v4}, Landroidx/compose/ui/graphics/z1;->I()V

    .line 80
    :try_start_0
    invoke-interface {p2}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 83
    move-result-object v4

    .line 84
    const/high16 v5, -0x40800000    # -1.0f

    .line 86
    const/high16 v6, 0x3f800000    # 1.0f

    .line 88
    invoke-interface {v4, v5, v6, v0, v1}, Landroidx/compose/ui/graphics/drawscope/j;->g(FFJ)V

    .line 91
    move-object v4, p1

    .line 92
    move-wide v6, p3

    .line 93
    move v5, p5

    .line 94
    invoke-static/range {v4 .. v9}, Landroidx/compose/material3/jr;->b(Landroidx/compose/ui/graphics/drawscope/f;IJFF)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 97
    invoke-static {p2, v2, v3}, Landroidx/compose/animation/f1;->a(Landroidx/compose/ui/graphics/drawscope/d;J)V

    .line 100
    return-void

    .line 101
    :catchall_0
    move-exception v0

    .line 102
    move-object p1, v0

    .line 103
    invoke-static {p2, v2, v3}, Landroidx/compose/animation/f1;->a(Landroidx/compose/ui/graphics/drawscope/d;J)V

    .line 106
    throw p1

    .line 107
    :cond_1
    move-object v4, p1

    .line 108
    move-wide v6, p3

    .line 109
    move v5, p5

    .line 110
    invoke-static/range {v4 .. v9}, Landroidx/compose/material3/jr;->b(Landroidx/compose/ui/graphics/drawscope/f;IJFF)V

    .line 113
    return-void
.end method

.method public final c(Landroidx/compose/runtime/h0;I)J
    .locals 3
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getCircularColor"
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
    const-string v1, "androidx.compose.material3.ProgressIndicatorDefaults.<get-circularColor> (ProgressIndicator.kt:817)"

    .line 10
    const v2, 0x6b7ceedd

    .line 13
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p2, Lc0/c2;->a:Lc0/c2;

    .line 18
    invoke-virtual {p2}, Lc0/c2;->a()Lc0/u;

    .line 21
    move-result-object p2

    .line 22
    const/4 v0, 0x6

    .line 23
    invoke-static {p2, p1, v0}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 26
    move-result-wide p1

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-wide p1
.end method

.method public final d()I
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/jr;->d:I

    .line 3
    return v0
.end method

.method public final e(Landroidx/compose/runtime/h0;I)J
    .locals 3
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getCircularDeterminateTrackColor"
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
    const-string v1, "androidx.compose.material3.ProgressIndicatorDefaults.<get-circularDeterminateTrackColor> (ProgressIndicator.kt:834)"

    .line 10
    const v2, -0x7fc7764d

    .line 13
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p2, Lc0/c2;->a:Lc0/c2;

    .line 18
    invoke-virtual {p2}, Lc0/c2;->e()Lc0/u;

    .line 21
    move-result-object p2

    .line 22
    const/4 v0, 0x6

    .line 23
    invoke-static {p2, p1, v0}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 26
    move-result-wide p1

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-wide p1
.end method

.method public final f()I
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/jr;->e:I

    .line 3
    return v0
.end method

.method public final g(Landroidx/compose/runtime/h0;I)J
    .locals 2
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getCircularIndeterminateTrackColor"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    const/4 p1, -0x1

    .line 8
    const-string v0, "androidx.compose.material3.ProgressIndicatorDefaults.<get-circularIndeterminateTrackColor> (ProgressIndicator.kt:838)"

    .line 10
    const v1, -0x741a9cc3

    .line 13
    invoke-static {v1, p2, p1, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p1, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 18
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->j()J

    .line 24
    move-result-wide p1

    .line 25
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_1

    .line 31
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 34
    :cond_1
    return-wide p1
.end method

.method public final h()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/jr;->h:F

    .line 3
    return v0
.end method

.method public final j()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/jr;->b:F

    .line 3
    return v0
.end method

.method public final k(Landroidx/compose/runtime/h0;I)J
    .locals 2
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getCircularTrackColor"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    const/4 p1, -0x1

    .line 8
    const-string v0, "androidx.compose.material3.ProgressIndicatorDefaults.<get-circularTrackColor> (ProgressIndicator.kt:830)"

    .line 10
    const v1, -0x1817f127

    .line 13
    invoke-static {v1, p2, p1, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p1, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 18
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->j()J

    .line 24
    move-result-wide p1

    .line 25
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_1

    .line 31
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 34
    :cond_1
    return-wide p1
.end method

.method public final m(Landroidx/compose/runtime/h0;I)J
    .locals 3
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getLinearColor"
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
    const-string v1, "androidx.compose.material3.ProgressIndicatorDefaults.<get-linearColor> (ProgressIndicator.kt:813)"

    .line 10
    const v2, -0x367f4f17

    .line 13
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p2, Lc0/c2;->a:Lc0/c2;

    .line 18
    invoke-virtual {p2}, Lc0/c2;->a()Lc0/u;

    .line 21
    move-result-object p2

    .line 22
    const/4 v0, 0x6

    .line 23
    invoke-static {p2, p1, v0}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 26
    move-result-wide p1

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-wide p1
.end method

.method public final n()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/jr;->g:F

    .line 3
    return v0
.end method

.method public final p()I
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/jr;->c:I

    .line 3
    return v0
.end method

.method public final q(Landroidx/compose/runtime/h0;I)J
    .locals 3
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getLinearTrackColor"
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
    const-string v1, "androidx.compose.material3.ProgressIndicatorDefaults.<get-linearTrackColor> (ProgressIndicator.kt:821)"

    .line 10
    const v2, 0x63fd40d9

    .line 13
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p2, Lc0/c2;->a:Lc0/c2;

    .line 18
    invoke-virtual {p2}, Lc0/c2;->e()Lc0/u;

    .line 21
    move-result-object p2

    .line 22
    const/4 v0, 0x6

    .line 23
    invoke-static {p2, p1, v0}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 26
    move-result-wide p1

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-wide p1
.end method

.method public final r()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/jr;->f:F

    .line 3
    return v0
.end method

.method public final t()Landroidx/compose/animation/core/s2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/animation/core/s2<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material3/jr;->i:Landroidx/compose/animation/core/s2;

    .line 3
    return-object v0
.end method

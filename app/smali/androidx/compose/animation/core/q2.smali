.class public final Landroidx/compose/animation/core/q2;
.super Ljava/lang/Object;
.source "SpringSimulation.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSpringSimulation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpringSimulation.kt\nandroidx/compose/animation/core/SpringSimulation\n+ 2 SpringSimulation.kt\nandroidx/compose/animation/core/SpringSimulationKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,152:1\n38#2:153\n53#3,3:154\n*S KotlinDebug\n*F\n+ 1 SpringSimulation.kt\nandroidx/compose/animation/core/SpringSimulation\n*L\n149#1:153\n149#1:154,3\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\u0008\u0007\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0006\n\u0002\u0008\n\u0008\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u001d\u0010\u0008\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\'\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0000\u00a2\u0006\u0004\u0008\r\u0010\u000eR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0008\u0010\u000f\u001a\u0004\u0008\u0010\u0010\u0011\"\u0004\u0008\u0012\u0010\u0005R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015R*\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00028\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0010\u0010\u000f\u001a\u0004\u0008\u0014\u0010\u0011\"\u0004\u0008\u0018\u0010\u0005R$\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00028F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u001a\u0010\u0011\"\u0004\u0008\u001b\u0010\u0005\u00a8\u0006\u001d"
    }
    d2 = {
        "Landroidx/compose/animation/core/q2;",
        "",
        "",
        "finalPosition",
        "<init>",
        "(F)V",
        "lastDisplacement",
        "lastVelocity",
        "a",
        "(FF)F",
        "",
        "timeElapsed",
        "Landroidx/compose/animation/core/x1;",
        "h",
        "(FFJ)J",
        "F",
        "c",
        "()F",
        "f",
        "",
        "b",
        "D",
        "naturalFreq",
        "value",
        "e",
        "dampingRatio",
        "d",
        "g",
        "stiffness",
        "animation-core"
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
        "SMAP\nSpringSimulation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpringSimulation.kt\nandroidx/compose/animation/core/SpringSimulation\n+ 2 SpringSimulation.kt\nandroidx/compose/animation/core/SpringSimulationKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,152:1\n38#2:153\n53#3,3:154\n*S KotlinDebug\n*F\n+ 1 SpringSimulation.kt\nandroidx/compose/animation/core/SpringSimulation\n*L\n149#1:153\n149#1:154,3\n*E\n"
    }
.end annotation


# static fields
.field public static final d:I = 0x8


# instance fields
.field private a:F

.field private b:D

.field private c:F


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(F)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/animation/core/q2;->a:F

    .line 6
    const-wide/high16 v0, 0x4049000000000000L    # 50.0

    .line 8
    invoke-static {v0, v1}, Ljava/lang/Math;->sqrt(D)D

    .line 11
    move-result-wide v0

    .line 12
    iput-wide v0, p0, Landroidx/compose/animation/core/q2;->b:D

    .line 14
    const/high16 p1, 0x3f800000    # 1.0f

    .line 16
    iput p1, p0, Landroidx/compose/animation/core/q2;->c:F

    .line 18
    return-void
.end method


# virtual methods
.method public final a(FF)F
    .locals 6

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/animation/core/q2;->a:F

    .line 3
    sub-float/2addr p1, v0

    .line 4
    iget-wide v0, p0, Landroidx/compose/animation/core/q2;->b:D

    .line 6
    mul-double v2, v0, v0

    .line 8
    const-wide/high16 v4, 0x4000000000000000L    # 2.0

    .line 10
    mul-double/2addr v0, v4

    .line 11
    iget v4, p0, Landroidx/compose/animation/core/q2;->c:F

    .line 13
    float-to-double v4, v4

    .line 14
    mul-double/2addr v0, v4

    .line 15
    neg-double v2, v2

    .line 16
    float-to-double v4, p1

    .line 17
    mul-double/2addr v2, v4

    .line 18
    float-to-double p1, p2

    .line 19
    mul-double/2addr v0, p1

    .line 20
    sub-double/2addr v2, v0

    .line 21
    double-to-float p1, v2

    .line 22
    return p1
.end method

.method public final b()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/animation/core/q2;->c:F

    .line 3
    return v0
.end method

.method public final c()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/animation/core/q2;->a:F

    .line 3
    return v0
.end method

.method public final d()F
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/animation/core/q2;->b:D

    .line 3
    mul-double/2addr v0, v0

    .line 4
    double-to-float v0, v0

    .line 5
    return v0
.end method

.method public final e(F)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v0, p1, v0

    .line 4
    if-gez v0, :cond_0

    .line 6
    const-string v0, "Damping ratio must be non-negative"

    .line 8
    invoke-static {v0}, Landroidx/compose/animation/core/d2;->d(Ljava/lang/String;)V

    .line 11
    :cond_0
    iput p1, p0, Landroidx/compose/animation/core/q2;->c:F

    .line 13
    return-void
.end method

.method public final f(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/animation/core/q2;->a:F

    .line 3
    return-void
.end method

.method public final g(F)V
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/animation/core/q2;->b:D

    .line 3
    mul-double/2addr v0, v0

    .line 4
    double-to-float v0, v0

    .line 5
    const/4 v1, 0x0

    .line 6
    cmpg-float v0, v0, v1

    .line 8
    if-gtz v0, :cond_0

    .line 10
    const-string v0, "Spring stiffness constant must be positive."

    .line 12
    invoke-static {v0}, Landroidx/compose/animation/core/d2;->d(Ljava/lang/String;)V

    .line 15
    :cond_0
    float-to-double v0, p1

    .line 16
    invoke-static {v0, v1}, Ljava/lang/Math;->sqrt(D)D

    .line 19
    move-result-wide v0

    .line 20
    iput-wide v0, p0, Landroidx/compose/animation/core/q2;->b:D

    .line 22
    return-void
.end method

.method public final h(FFJ)J
    .locals 20

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v1, p2

    .line 5
    iget v2, v0, Landroidx/compose/animation/core/q2;->a:F

    .line 7
    sub-float v2, p1, v2

    .line 9
    move-wide/from16 v3, p3

    .line 11
    long-to-double v3, v3

    .line 12
    const-wide v5, 0x408f400000000000L    # 1000.0

    .line 17
    div-double/2addr v3, v5

    .line 18
    iget v5, v0, Landroidx/compose/animation/core/q2;->c:F

    .line 20
    float-to-double v6, v5

    .line 21
    float-to-double v8, v5

    .line 22
    mul-double/2addr v6, v8

    .line 23
    neg-float v8, v5

    .line 24
    float-to-double v8, v8

    .line 25
    iget-wide v10, v0, Landroidx/compose/animation/core/q2;->b:D

    .line 27
    mul-double/2addr v8, v10

    .line 28
    const/high16 v12, 0x3f800000    # 1.0f

    .line 30
    cmpl-float v13, v5, v12

    .line 32
    const/4 v14, 0x1

    .line 33
    if-lez v13, :cond_0

    .line 35
    int-to-double v12, v14

    .line 36
    sub-double/2addr v6, v12

    .line 37
    invoke-static {v6, v7}, Ljava/lang/Math;->sqrt(D)D

    .line 40
    move-result-wide v5

    .line 41
    mul-double/2addr v5, v10

    .line 42
    add-double v10, v8, v5

    .line 44
    sub-double/2addr v8, v5

    .line 45
    float-to-double v5, v2

    .line 46
    mul-double v12, v8, v5

    .line 48
    float-to-double v1, v1

    .line 49
    sub-double/2addr v12, v1

    .line 50
    sub-double v1, v8, v10

    .line 52
    div-double/2addr v12, v1

    .line 53
    sub-double/2addr v5, v12

    .line 54
    mul-double v1, v8, v3

    .line 56
    invoke-static {v1, v2}, Ljava/lang/Math;->exp(D)D

    .line 59
    move-result-wide v14

    .line 60
    mul-double/2addr v14, v5

    .line 61
    mul-double/2addr v3, v10

    .line 62
    invoke-static {v3, v4}, Ljava/lang/Math;->exp(D)D

    .line 65
    move-result-wide v16

    .line 66
    mul-double v16, v16, v12

    .line 68
    add-double v16, v16, v14

    .line 70
    mul-double/2addr v5, v8

    .line 71
    invoke-static {v1, v2}, Ljava/lang/Math;->exp(D)D

    .line 74
    move-result-wide v1

    .line 75
    mul-double/2addr v1, v5

    .line 76
    mul-double/2addr v12, v10

    .line 77
    invoke-static {v3, v4}, Ljava/lang/Math;->exp(D)D

    .line 80
    move-result-wide v3

    .line 81
    mul-double/2addr v3, v12

    .line 82
    :goto_0
    add-double/2addr v3, v1

    .line 83
    goto :goto_1

    .line 84
    :cond_0
    cmpg-float v5, v5, v12

    .line 86
    if-nez v5, :cond_1

    .line 88
    float-to-double v5, v1

    .line 89
    float-to-double v1, v2

    .line 90
    mul-double v7, v10, v1

    .line 92
    add-double/2addr v7, v5

    .line 93
    neg-double v5, v10

    .line 94
    mul-double/2addr v5, v3

    .line 95
    mul-double/2addr v3, v7

    .line 96
    add-double/2addr v3, v1

    .line 97
    invoke-static {v5, v6}, Ljava/lang/Math;->exp(D)D

    .line 100
    move-result-wide v1

    .line 101
    mul-double v16, v1, v3

    .line 103
    invoke-static {v5, v6}, Ljava/lang/Math;->exp(D)D

    .line 106
    move-result-wide v1

    .line 107
    mul-double/2addr v1, v3

    .line 108
    iget-wide v3, v0, Landroidx/compose/animation/core/q2;->b:D

    .line 110
    neg-double v3, v3

    .line 111
    mul-double/2addr v1, v3

    .line 112
    invoke-static {v5, v6}, Ljava/lang/Math;->exp(D)D

    .line 115
    move-result-wide v3

    .line 116
    mul-double/2addr v3, v7

    .line 117
    goto :goto_0

    .line 118
    :cond_1
    int-to-double v12, v14

    .line 119
    sub-double v5, v12, v6

    .line 121
    invoke-static {v5, v6}, Ljava/lang/Math;->sqrt(D)D

    .line 124
    move-result-wide v5

    .line 125
    mul-double/2addr v5, v10

    .line 126
    div-double/2addr v12, v5

    .line 127
    neg-double v10, v8

    .line 128
    float-to-double v14, v2

    .line 129
    mul-double/2addr v10, v14

    .line 130
    float-to-double v1, v1

    .line 131
    add-double/2addr v10, v1

    .line 132
    mul-double/2addr v10, v12

    .line 133
    mul-double v1, v5, v3

    .line 135
    mul-double/2addr v3, v8

    .line 136
    invoke-static {v3, v4}, Ljava/lang/Math;->exp(D)D

    .line 139
    move-result-wide v12

    .line 140
    invoke-static {v1, v2}, Ljava/lang/Math;->cos(D)D

    .line 143
    move-result-wide v16

    .line 144
    mul-double v16, v16, v14

    .line 146
    invoke-static {v1, v2}, Ljava/lang/Math;->sin(D)D

    .line 149
    move-result-wide v18

    .line 150
    mul-double v18, v18, v10

    .line 152
    add-double v18, v18, v16

    .line 154
    mul-double v16, v18, v12

    .line 156
    mul-double v8, v8, v16

    .line 158
    invoke-static {v3, v4}, Ljava/lang/Math;->exp(D)D

    .line 161
    move-result-wide v3

    .line 162
    neg-double v12, v5

    .line 163
    mul-double/2addr v12, v14

    .line 164
    invoke-static {v1, v2}, Ljava/lang/Math;->sin(D)D

    .line 167
    move-result-wide v14

    .line 168
    mul-double/2addr v14, v12

    .line 169
    mul-double/2addr v5, v10

    .line 170
    invoke-static {v1, v2}, Ljava/lang/Math;->cos(D)D

    .line 173
    move-result-wide v1

    .line 174
    mul-double/2addr v1, v5

    .line 175
    add-double/2addr v1, v14

    .line 176
    mul-double/2addr v1, v3

    .line 177
    add-double v3, v1, v8

    .line 179
    :goto_1
    iget v1, v0, Landroidx/compose/animation/core/q2;->a:F

    .line 181
    float-to-double v1, v1

    .line 182
    add-double v1, v16, v1

    .line 184
    double-to-float v1, v1

    .line 185
    double-to-float v2, v3

    .line 186
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 189
    move-result v1

    .line 190
    int-to-long v3, v1

    .line 191
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 194
    move-result v1

    .line 195
    int-to-long v1, v1

    .line 196
    const/16 v5, 0x20

    .line 198
    shl-long/2addr v3, v5

    .line 199
    const-wide v5, 0xffffffffL

    .line 204
    and-long/2addr v1, v5

    .line 205
    or-long/2addr v1, v3

    .line 206
    return-wide v1
.end method

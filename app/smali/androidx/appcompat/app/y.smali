.class Landroidx/appcompat/app/y;
.super Ljava/lang/Object;
.source "TwilightCalculator.java"


# static fields
.field private static d:Landroidx/appcompat/app/y; = null

.field public static final e:I = 0x0

.field public static final f:I = 0x1

.field private static final g:F = 0.017453292f

.field private static final h:F = 9.0E-4f

.field private static final i:F = -0.10471976f

.field private static final j:F = 0.0334196f

.field private static final k:F = 3.49066E-4f

.field private static final l:F = 5.236E-6f

.field private static final m:F = 0.4092797f

.field private static final n:J = 0xdc6d62da00L


# instance fields
.field public a:J

.field public b:J

.field public c:I


# direct methods
.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method static b()Landroidx/appcompat/app/y;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/appcompat/app/y;->d:Landroidx/appcompat/app/y;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroidx/appcompat/app/y;

    .line 7
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 10
    sput-object v0, Landroidx/appcompat/app/y;->d:Landroidx/appcompat/app/y;

    .line 12
    :cond_0
    sget-object v0, Landroidx/appcompat/app/y;->d:Landroidx/appcompat/app/y;

    .line 14
    return-object v0
.end method


# virtual methods
.method public a(JDD)V
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    const-wide v1, 0xdc6d62da00L

    .line 8
    sub-long v3, p1, v1

    .line 10
    long-to-float v3, v3

    .line 11
    const v4, 0x4ca4cb80    # 8.64E7f

    .line 14
    div-float/2addr v3, v4

    .line 15
    const v4, 0x3c8ceb25

    .line 18
    mul-float/2addr v4, v3

    .line 19
    const v5, 0x40c7ae92

    .line 22
    add-float/2addr v4, v5

    .line 23
    float-to-double v5, v4

    .line 24
    const-wide v7, 0x3fa11c5fc0000000L    # 0.03341960161924362

    .line 29
    move-wide v9, v5

    .line 30
    invoke-static/range {v5 .. v10}, Landroidx/appcompat/app/x;->a(DDD)D

    .line 33
    move-result-wide v15

    .line 34
    const/high16 v7, 0x40000000    # 2.0f

    .line 36
    mul-float/2addr v7, v4

    .line 37
    float-to-double v11, v7

    .line 38
    const-wide v13, 0x3f36e05b00000000L    # 3.4906598739326E-4

    .line 43
    invoke-static/range {v11 .. v16}, Landroidx/appcompat/app/x;->a(DDD)D

    .line 46
    move-result-wide v7

    .line 47
    const/high16 v9, 0x40400000    # 3.0f

    .line 49
    mul-float/2addr v4, v9

    .line 50
    float-to-double v9, v4

    .line 51
    invoke-static {v9, v10}, Ljava/lang/Math;->sin(D)D

    .line 54
    move-result-wide v9

    .line 55
    const-wide v11, 0x3ed5f61cc0000000L    # 5.236000106378924E-6

    .line 60
    mul-double/2addr v9, v11

    .line 61
    add-double/2addr v9, v7

    .line 62
    const-wide v7, 0x3ffcbed85e1ce332L    # 1.796593063

    .line 67
    add-double/2addr v9, v7

    .line 68
    const-wide v7, 0x400921fb54442d18L    # Math.PI

    .line 73
    add-double v11, v9, v7

    .line 75
    move-wide/from16 v7, p5

    .line 77
    neg-double v7, v7

    .line 78
    const-wide v9, 0x4076800000000000L    # 360.0

    .line 83
    div-double/2addr v7, v9

    .line 84
    const v4, 0x3a6bedfa    # 9.0E-4f

    .line 87
    sub-float/2addr v3, v4

    .line 88
    float-to-double v9, v3

    .line 89
    sub-double/2addr v9, v7

    .line 90
    invoke-static {v9, v10}, Ljava/lang/Math;->round(D)J

    .line 93
    move-result-wide v9

    .line 94
    long-to-float v3, v9

    .line 95
    add-float/2addr v3, v4

    .line 96
    float-to-double v3, v3

    .line 97
    add-double v9, v3, v7

    .line 99
    const-wide v7, 0x3f75b573eab367a1L    # 0.0053

    .line 104
    invoke-static/range {v5 .. v10}, Landroidx/appcompat/app/x;->a(DDD)D

    .line 107
    move-result-wide v3

    .line 108
    const-wide/high16 v5, 0x4000000000000000L    # 2.0

    .line 110
    mul-double/2addr v5, v11

    .line 111
    invoke-static {v5, v6}, Ljava/lang/Math;->sin(D)D

    .line 114
    move-result-wide v5

    .line 115
    const-wide v7, -0x4083bcd35a858794L    # -0.0069

    .line 120
    mul-double/2addr v5, v7

    .line 121
    add-double/2addr v5, v3

    .line 122
    invoke-static {v11, v12}, Ljava/lang/Math;->sin(D)D

    .line 125
    move-result-wide v3

    .line 126
    const-wide v7, 0x3fda31a380000000L    # 0.4092797040939331

    .line 131
    invoke-static {v7, v8}, Ljava/lang/Math;->sin(D)D

    .line 134
    move-result-wide v7

    .line 135
    mul-double/2addr v7, v3

    .line 136
    invoke-static {v7, v8}, Ljava/lang/Math;->asin(D)D

    .line 139
    move-result-wide v3

    .line 140
    const-wide v7, 0x3f91df46a0000000L    # 0.01745329238474369

    .line 145
    mul-double v7, v7, p3

    .line 147
    const-wide v9, -0x4045311600000000L    # -0.10471975803375244

    .line 152
    invoke-static {v9, v10}, Ljava/lang/Math;->sin(D)D

    .line 155
    move-result-wide v9

    .line 156
    invoke-static {v7, v8}, Ljava/lang/Math;->sin(D)D

    .line 159
    move-result-wide v11

    .line 160
    invoke-static {v3, v4}, Ljava/lang/Math;->sin(D)D

    .line 163
    move-result-wide v13

    .line 164
    mul-double/2addr v13, v11

    .line 165
    sub-double/2addr v9, v13

    .line 166
    invoke-static {v7, v8}, Ljava/lang/Math;->cos(D)D

    .line 169
    move-result-wide v7

    .line 170
    invoke-static {v3, v4}, Ljava/lang/Math;->cos(D)D

    .line 173
    move-result-wide v3

    .line 174
    mul-double/2addr v3, v7

    .line 175
    div-double/2addr v9, v3

    .line 176
    const-wide/high16 v3, 0x3ff0000000000000L    # 1.0

    .line 178
    cmpl-double v3, v9, v3

    .line 180
    const/4 v4, 0x1

    .line 181
    const-wide/16 v7, -0x1

    .line 183
    if-ltz v3, :cond_0

    .line 185
    iput v4, v0, Landroidx/appcompat/app/y;->c:I

    .line 187
    iput-wide v7, v0, Landroidx/appcompat/app/y;->a:J

    .line 189
    iput-wide v7, v0, Landroidx/appcompat/app/y;->b:J

    .line 191
    return-void

    .line 192
    :cond_0
    const-wide/high16 v11, -0x4010000000000000L    # -1.0

    .line 194
    cmpg-double v3, v9, v11

    .line 196
    const/4 v11, 0x0

    .line 197
    if-gtz v3, :cond_1

    .line 199
    iput v11, v0, Landroidx/appcompat/app/y;->c:I

    .line 201
    iput-wide v7, v0, Landroidx/appcompat/app/y;->a:J

    .line 203
    iput-wide v7, v0, Landroidx/appcompat/app/y;->b:J

    .line 205
    return-void

    .line 206
    :cond_1
    invoke-static {v9, v10}, Ljava/lang/Math;->acos(D)D

    .line 209
    move-result-wide v7

    .line 210
    const-wide v9, 0x401921fb54442d18L    # 6.283185307179586

    .line 215
    div-double/2addr v7, v9

    .line 216
    double-to-float v3, v7

    .line 217
    float-to-double v7, v3

    .line 218
    add-double v9, v5, v7

    .line 220
    const-wide v12, 0x4194997000000000L    # 8.64E7

    .line 225
    mul-double/2addr v9, v12

    .line 226
    invoke-static {v9, v10}, Ljava/lang/Math;->round(D)J

    .line 229
    move-result-wide v9

    .line 230
    add-long/2addr v9, v1

    .line 231
    iput-wide v9, v0, Landroidx/appcompat/app/y;->a:J

    .line 233
    sub-double/2addr v5, v7

    .line 234
    mul-double/2addr v5, v12

    .line 235
    invoke-static {v5, v6}, Ljava/lang/Math;->round(D)J

    .line 238
    move-result-wide v5

    .line 239
    add-long/2addr v5, v1

    .line 240
    iput-wide v5, v0, Landroidx/appcompat/app/y;->b:J

    .line 242
    cmp-long v1, v5, p1

    .line 244
    if-gez v1, :cond_2

    .line 246
    iget-wide v1, v0, Landroidx/appcompat/app/y;->a:J

    .line 248
    cmp-long v1, v1, p1

    .line 250
    if-lez v1, :cond_2

    .line 252
    iput v11, v0, Landroidx/appcompat/app/y;->c:I

    .line 254
    return-void

    .line 255
    :cond_2
    iput v4, v0, Landroidx/appcompat/app/y;->c:I

    .line 257
    return-void
.end method

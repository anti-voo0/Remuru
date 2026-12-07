.class public final Lb0/a;
.super Ljava/lang/Object;
.source "Cam.android.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb0/a$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\u0008\r\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000f\u0008\u0001\u0018\u0000 \u001f2\u00020\u0001:\u0001\u000eBG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\u0008\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0015\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0000\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013\u00a2\u0006\u0004\u0008\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010\u0017\u001a\u0004\u0008\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001a\u0010\u0017\u001a\u0004\u0008\u001b\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001c\u0010\u0017\u001a\u0004\u0008\u001d\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001b\u0010\u0017\u001a\u0004\u0008\u001e\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0018\u0010\u0017\u001a\u0004\u0008\u001f\u0010\u0019R\"\u0010\u0008\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001d\u0010\u0017\u001a\u0004\u0008 \u0010\u0019\"\u0004\u0008\u0005\u0010!R\u0017\u0010\t\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008 \u0010\u0017\u001a\u0004\u0008\u001a\u0010\u0019R\u0017\u0010\n\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001e\u0010\u0017\u001a\u0004\u0008\u001c\u0010\u0019\u00a8\u0006\""
    }
    d2 = {
        "Lb0/a;",
        "",
        "",
        "hue",
        "chroma",
        "j",
        "m",
        "s",
        "jstar",
        "astar",
        "bstar",
        "<init>",
        "(FFFFFFFF)V",
        "other",
        "a",
        "(Lb0/a;)F",
        "",
        "l",
        "()I",
        "Lb0/d;",
        "frame",
        "k",
        "(Lb0/d;)I",
        "F",
        "e",
        "()F",
        "b",
        "d",
        "c",
        "f",
        "h",
        "i",
        "g",
        "(F)V",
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


# static fields
.field public static final i:Lb0/a$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final j:I = 0x8

.field private static final k:F = 0.2f

.field private static final l:F = 1.0f

.field private static final m:F = 0.4f

.field private static final n:F = 0.01f


# instance fields
.field private final a:F

.field private final b:F

.field private final c:F

.field private final d:F

.field private final e:F

.field private f:F

.field private final g:F

.field private final h:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lb0/a$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Lb0/a;->i:Lb0/a$a;

    .line 8
    return-void
.end method

.method public constructor <init>(FFFFFFFF)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Lb0/a;->a:F

    .line 6
    iput p2, p0, Lb0/a;->b:F

    .line 8
    iput p3, p0, Lb0/a;->c:F

    .line 10
    iput p4, p0, Lb0/a;->d:F

    .line 12
    iput p5, p0, Lb0/a;->e:F

    .line 14
    iput p6, p0, Lb0/a;->f:F

    .line 16
    iput p7, p0, Lb0/a;->g:F

    .line 18
    iput p8, p0, Lb0/a;->h:F

    .line 20
    return-void
.end method


# virtual methods
.method public final a(Lb0/a;)F
    .locals 4
    .param p1    # Lb0/a;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget v0, p0, Lb0/a;->f:F

    .line 3
    iget v1, p1, Lb0/a;->f:F

    .line 5
    sub-float/2addr v0, v1

    .line 6
    iget v1, p0, Lb0/a;->g:F

    .line 8
    iget v2, p1, Lb0/a;->g:F

    .line 10
    sub-float/2addr v1, v2

    .line 11
    iget v2, p0, Lb0/a;->h:F

    .line 13
    iget p1, p1, Lb0/a;->h:F

    .line 15
    sub-float/2addr v2, p1

    .line 16
    mul-float/2addr v0, v0

    .line 17
    mul-float/2addr v1, v1

    .line 18
    add-float/2addr v1, v0

    .line 19
    mul-float/2addr v2, v2

    .line 20
    add-float/2addr v2, v1

    .line 21
    float-to-double v0, v2

    .line 22
    invoke-static {v0, v1}, Ljava/lang/Math;->sqrt(D)D

    .line 25
    move-result-wide v0

    .line 26
    const-wide v2, 0x3fe428f5c28f5c29L    # 0.63

    .line 31
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->pow(DD)D

    .line 34
    move-result-wide v0

    .line 35
    const-wide v2, 0x3ff68f5c28f5c28fL    # 1.41

    .line 40
    mul-double/2addr v0, v2

    .line 41
    double-to-float p1, v0

    .line 42
    return p1
.end method

.method public final b()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lb0/a;->g:F

    .line 3
    return v0
.end method

.method public final c()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lb0/a;->h:F

    .line 3
    return v0
.end method

.method public final d()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lb0/a;->b:F

    .line 3
    return v0
.end method

.method public final e()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lb0/a;->a:F

    .line 3
    return v0
.end method

.method public final f()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lb0/a;->c:F

    .line 3
    return v0
.end method

.method public final g()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lb0/a;->f:F

    .line 3
    return v0
.end method

.method public final h()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lb0/a;->d:F

    .line 3
    return v0
.end method

.method public final i()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lb0/a;->e:F

    .line 3
    return v0
.end method

.method public final j(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lb0/a;->f:F

    .line 3
    return-void
.end method

.method public final k(Lb0/d;)I
    .locals 13
    .param p1    # Lb0/d;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget v0, p0, Lb0/a;->b:F

    .line 3
    const/4 v1, 0x0

    .line 4
    cmpg-float v2, v0, v1

    .line 6
    const/high16 v3, 0x42c80000    # 100.0f

    .line 8
    if-nez v2, :cond_0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget v2, p0, Lb0/a;->c:F

    .line 13
    cmpg-float v4, v2, v1

    .line 15
    if-nez v4, :cond_1

    .line 17
    :goto_0
    move v0, v1

    .line 18
    goto :goto_1

    .line 19
    :cond_1
    div-float/2addr v2, v3

    .line 20
    float-to-double v4, v2

    .line 21
    invoke-static {v4, v5}, Ljava/lang/Math;->sqrt(D)D

    .line 24
    move-result-wide v4

    .line 25
    double-to-float v2, v4

    .line 26
    div-float/2addr v0, v2

    .line 27
    :goto_1
    const v2, 0x3e947ae1    # 0.29f

    .line 30
    float-to-double v4, v2

    .line 31
    invoke-virtual {p1}, Lb0/d;->f()F

    .line 34
    move-result v2

    .line 35
    float-to-double v6, v2

    .line 36
    invoke-static {v4, v5, v6, v7}, Ljava/lang/Math;->pow(DD)D

    .line 39
    move-result-wide v4

    .line 40
    double-to-float v2, v4

    .line 41
    float-to-double v4, v2

    .line 42
    const v2, 0x3f3ae148    # 0.73f

    .line 45
    float-to-double v6, v2

    .line 46
    invoke-static {v4, v5, v6, v7}, Ljava/lang/Math;->pow(DD)D

    .line 49
    move-result-wide v4

    .line 50
    double-to-float v2, v4

    .line 51
    const v4, 0x3fd1eb85    # 1.64f

    .line 54
    sub-float/2addr v4, v2

    .line 55
    float-to-double v4, v4

    .line 56
    const v2, 0x3f8e38e4

    .line 59
    float-to-double v6, v2

    .line 60
    invoke-static {v4, v5, v6, v7}, Ljava/lang/Math;->pow(DD)D

    .line 63
    move-result-wide v4

    .line 64
    double-to-float v2, v4

    .line 65
    div-float/2addr v0, v2

    .line 66
    iget v2, p0, Lb0/a;->a:F

    .line 68
    const v4, 0x40490fdb    # (float)Math.PI

    .line 71
    mul-float/2addr v2, v4

    .line 72
    const/high16 v4, 0x43340000    # 180.0f

    .line 74
    div-float/2addr v2, v4

    .line 75
    const/high16 v4, 0x40000000    # 2.0f

    .line 77
    add-float/2addr v4, v2

    .line 78
    float-to-double v4, v4

    .line 79
    invoke-static {v4, v5}, Ljava/lang/Math;->cos(D)D

    .line 82
    move-result-wide v4

    .line 83
    double-to-float v4, v4

    .line 84
    const v5, 0x40733333    # 3.8f

    .line 87
    add-float/2addr v4, v5

    .line 88
    const/high16 v5, 0x3e800000    # 0.25f

    .line 90
    mul-float/2addr v4, v5

    .line 91
    invoke-virtual {p1}, Lb0/d;->b()F

    .line 94
    move-result v5

    .line 95
    iget v6, p0, Lb0/a;->c:F

    .line 97
    div-float/2addr v6, v3

    .line 98
    float-to-double v6, v6

    .line 99
    const/high16 v8, 0x3f800000    # 1.0f

    .line 101
    invoke-virtual {p1}, Lb0/d;->c()F

    .line 104
    move-result v9

    .line 105
    div-float/2addr v8, v9

    .line 106
    invoke-virtual {p1}, Lb0/d;->k()F

    .line 109
    move-result v9

    .line 110
    div-float/2addr v8, v9

    .line 111
    float-to-double v8, v8

    .line 112
    invoke-static {v6, v7, v8, v9}, Ljava/lang/Math;->pow(DD)D

    .line 115
    move-result-wide v6

    .line 116
    double-to-float v6, v6

    .line 117
    mul-float/2addr v5, v6

    .line 118
    const v6, 0x45706276

    .line 121
    mul-float/2addr v4, v6

    .line 122
    invoke-virtual {p1}, Lb0/d;->h()F

    .line 125
    move-result v6

    .line 126
    mul-float/2addr v6, v4

    .line 127
    invoke-virtual {p1}, Lb0/d;->i()F

    .line 130
    move-result v4

    .line 131
    mul-float/2addr v4, v6

    .line 132
    invoke-virtual {p1}, Lb0/d;->g()F

    .line 135
    move-result v6

    .line 136
    div-float/2addr v5, v6

    .line 137
    float-to-double v6, v2

    .line 138
    invoke-static {v6, v7}, Ljava/lang/Math;->sin(D)D

    .line 141
    move-result-wide v8

    .line 142
    double-to-float v2, v8

    .line 143
    invoke-static {v6, v7}, Ljava/lang/Math;->cos(D)D

    .line 146
    move-result-wide v6

    .line 147
    double-to-float v6, v6

    .line 148
    const v7, 0x3e9c28f6    # 0.305f

    .line 151
    add-float/2addr v7, v5

    .line 152
    const/high16 v8, 0x41b80000    # 23.0f

    .line 154
    mul-float/2addr v7, v8

    .line 155
    mul-float/2addr v7, v0

    .line 156
    mul-float/2addr v4, v8

    .line 157
    const/high16 v8, 0x41300000    # 11.0f

    .line 159
    mul-float/2addr v8, v0

    .line 160
    mul-float/2addr v8, v6

    .line 161
    add-float/2addr v8, v4

    .line 162
    const/high16 v4, 0x42d80000    # 108.0f

    .line 164
    mul-float/2addr v0, v4

    .line 165
    mul-float/2addr v0, v2

    .line 166
    add-float/2addr v0, v8

    .line 167
    div-float/2addr v7, v0

    .line 168
    mul-float/2addr v6, v7

    .line 169
    mul-float/2addr v7, v2

    .line 170
    const/high16 v0, 0x43e60000    # 460.0f

    .line 172
    mul-float/2addr v5, v0

    .line 173
    const v0, 0x43e18000    # 451.0f

    .line 176
    mul-float/2addr v0, v6

    .line 177
    add-float/2addr v0, v5

    .line 178
    const/high16 v2, 0x43900000    # 288.0f

    .line 180
    mul-float/2addr v2, v7

    .line 181
    add-float/2addr v2, v0

    .line 182
    const v0, 0x44af6000    # 1403.0f

    .line 185
    div-float/2addr v2, v0

    .line 186
    const v4, 0x445ec000    # 891.0f

    .line 189
    mul-float/2addr v4, v6

    .line 190
    sub-float v4, v5, v4

    .line 192
    const v8, 0x43828000    # 261.0f

    .line 195
    invoke-static {v7, v8, v4, v0}, Landroidx/compose/material3/bb;->a(FFFF)F

    .line 198
    move-result v4

    .line 199
    const/high16 v8, 0x435c0000    # 220.0f

    .line 201
    mul-float/2addr v6, v8

    .line 202
    sub-float/2addr v5, v6

    .line 203
    const v6, 0x45c4e000    # 6300.0f

    .line 206
    invoke-static {v7, v6, v5, v0}, Landroidx/compose/material3/bb;->a(FFFF)F

    .line 209
    move-result v0

    .line 210
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 213
    move-result v5

    .line 214
    const v6, 0x41d90a3d    # 27.13f

    .line 217
    mul-float/2addr v5, v6

    .line 218
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 221
    move-result v7

    .line 222
    const/high16 v8, 0x43c80000    # 400.0f

    .line 224
    sub-float v7, v8, v7

    .line 226
    div-float/2addr v5, v7

    .line 227
    invoke-static {v1, v5}, Ljava/lang/Math;->max(FF)F

    .line 230
    move-result v5

    .line 231
    invoke-static {v2}, Ljava/lang/Math;->signum(F)F

    .line 234
    move-result v2

    .line 235
    invoke-virtual {p1}, Lb0/d;->d()F

    .line 238
    move-result v7

    .line 239
    div-float v7, v3, v7

    .line 241
    mul-float/2addr v7, v2

    .line 242
    float-to-double v9, v5

    .line 243
    const v2, 0x40186186

    .line 246
    float-to-double v11, v2

    .line 247
    invoke-static {v9, v10, v11, v12}, Ljava/lang/Math;->pow(DD)D

    .line 250
    move-result-wide v9

    .line 251
    double-to-float v2, v9

    .line 252
    mul-float/2addr v7, v2

    .line 253
    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    .line 256
    move-result v2

    .line 257
    mul-float/2addr v2, v6

    .line 258
    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    .line 261
    move-result v5

    .line 262
    sub-float v5, v8, v5

    .line 264
    div-float/2addr v2, v5

    .line 265
    invoke-static {v1, v2}, Ljava/lang/Math;->max(FF)F

    .line 268
    move-result v2

    .line 269
    invoke-static {v4}, Ljava/lang/Math;->signum(F)F

    .line 272
    move-result v4

    .line 273
    invoke-virtual {p1}, Lb0/d;->d()F

    .line 276
    move-result v5

    .line 277
    div-float v5, v3, v5

    .line 279
    mul-float/2addr v5, v4

    .line 280
    float-to-double v9, v2

    .line 281
    invoke-static {v9, v10, v11, v12}, Ljava/lang/Math;->pow(DD)D

    .line 284
    move-result-wide v9

    .line 285
    double-to-float v2, v9

    .line 286
    mul-float/2addr v5, v2

    .line 287
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 290
    move-result v2

    .line 291
    mul-float/2addr v2, v6

    .line 292
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 295
    move-result v4

    .line 296
    sub-float/2addr v8, v4

    .line 297
    div-float/2addr v2, v8

    .line 298
    invoke-static {v1, v2}, Ljava/lang/Math;->max(FF)F

    .line 301
    move-result v1

    .line 302
    invoke-static {v0}, Ljava/lang/Math;->signum(F)F

    .line 305
    move-result v0

    .line 306
    invoke-virtual {p1}, Lb0/d;->d()F

    .line 309
    move-result v2

    .line 310
    div-float/2addr v3, v2

    .line 311
    mul-float/2addr v3, v0

    .line 312
    float-to-double v0, v1

    .line 313
    invoke-static {v0, v1, v11, v12}, Ljava/lang/Math;->pow(DD)D

    .line 316
    move-result-wide v0

    .line 317
    double-to-float v0, v0

    .line 318
    mul-float/2addr v3, v0

    .line 319
    invoke-virtual {p1}, Lb0/d;->j()[F

    .line 322
    move-result-object v0

    .line 323
    const/4 v1, 0x0

    .line 324
    aget v0, v0, v1

    .line 326
    div-float/2addr v7, v0

    .line 327
    invoke-virtual {p1}, Lb0/d;->j()[F

    .line 330
    move-result-object v0

    .line 331
    const/4 v2, 0x1

    .line 332
    aget v0, v0, v2

    .line 334
    div-float/2addr v5, v0

    .line 335
    invoke-virtual {p1}, Lb0/d;->j()[F

    .line 338
    move-result-object p1

    .line 339
    const/4 v0, 0x2

    .line 340
    aget p1, p1, v0

    .line 342
    div-float/2addr v3, p1

    .line 343
    sget-object p1, Lb0/b;->a:Lb0/b;

    .line 345
    invoke-virtual {p1}, Lb0/b;->g()[[F

    .line 348
    move-result-object p1

    .line 349
    aget-object v4, p1, v1

    .line 351
    aget v6, v4, v1

    .line 353
    mul-float/2addr v6, v7

    .line 354
    aget v8, v4, v2

    .line 356
    mul-float/2addr v8, v5

    .line 357
    add-float/2addr v8, v6

    .line 358
    aget v4, v4, v0

    .line 360
    mul-float/2addr v4, v3

    .line 361
    add-float/2addr v4, v8

    .line 362
    aget-object v6, p1, v2

    .line 364
    aget v8, v6, v1

    .line 366
    mul-float/2addr v8, v7

    .line 367
    aget v9, v6, v2

    .line 369
    mul-float/2addr v9, v5

    .line 370
    add-float/2addr v9, v8

    .line 371
    aget v6, v6, v0

    .line 373
    mul-float/2addr v6, v3

    .line 374
    add-float/2addr v6, v9

    .line 375
    aget-object p1, p1, v0

    .line 377
    aget v1, p1, v1

    .line 379
    mul-float/2addr v7, v1

    .line 380
    aget v1, p1, v2

    .line 382
    mul-float/2addr v5, v1

    .line 383
    add-float/2addr v5, v7

    .line 384
    aget p1, p1, v0

    .line 386
    mul-float/2addr v3, p1

    .line 387
    add-float/2addr v3, v5

    .line 388
    float-to-double v7, v4

    .line 389
    float-to-double v9, v6

    .line 390
    float-to-double v11, v3

    .line 391
    invoke-static/range {v7 .. v12}, Landroidx/core/graphics/h;->h(DDD)I

    .line 394
    move-result p1

    .line 395
    return p1
.end method

.method public final l()I
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lb0/d;->k:Lb0/d$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Lb0/d;->a()Lb0/d;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lb0/a;->k(Lb0/d;)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

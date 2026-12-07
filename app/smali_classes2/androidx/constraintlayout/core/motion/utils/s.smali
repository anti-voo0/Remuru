.class public Landroidx/constraintlayout/core/motion/utils/s;
.super Ljava/lang/Object;
.source "StopLogicEngine.java"

# interfaces
.implements Landroidx/constraintlayout/core/motion/utils/r;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/constraintlayout/core/motion/utils/s$a;
    }
.end annotation


# static fields
.field private static final q:F = 1.0E-5f


# instance fields
.field private a:F

.field private b:F

.field private c:F

.field private d:F

.field private e:F

.field private f:F

.field private g:F

.field private h:F

.field private i:F

.field private j:I

.field private k:Ljava/lang/String;

.field private l:Z

.field private m:F

.field private n:F

.field private o:F

.field private p:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Landroidx/constraintlayout/core/motion/utils/s;->l:Z

    .line 7
    iput-boolean v0, p0, Landroidx/constraintlayout/core/motion/utils/s;->p:Z

    .line 9
    return-void
.end method

.method private b(F)F
    .locals 5

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/constraintlayout/core/motion/utils/s;->p:Z

    .line 4
    iget v0, p0, Landroidx/constraintlayout/core/motion/utils/s;->d:F

    .line 6
    cmpg-float v1, p1, v0

    .line 8
    const/high16 v2, 0x40000000    # 2.0f

    .line 10
    if-gtz v1, :cond_0

    .line 12
    iget v1, p0, Landroidx/constraintlayout/core/motion/utils/s;->a:F

    .line 14
    mul-float v3, v1, p1

    .line 16
    iget v4, p0, Landroidx/constraintlayout/core/motion/utils/s;->b:F

    .line 18
    sub-float/2addr v4, v1

    .line 19
    mul-float/2addr v4, p1

    .line 20
    mul-float/2addr v4, p1

    .line 21
    mul-float/2addr v0, v2

    .line 22
    div-float/2addr v4, v0

    .line 23
    add-float/2addr v4, v3

    .line 24
    return v4

    .line 25
    :cond_0
    iget v1, p0, Landroidx/constraintlayout/core/motion/utils/s;->j:I

    .line 27
    const/4 v3, 0x1

    .line 28
    if-ne v1, v3, :cond_1

    .line 30
    iget p1, p0, Landroidx/constraintlayout/core/motion/utils/s;->g:F

    .line 32
    return p1

    .line 33
    :cond_1
    sub-float/2addr p1, v0

    .line 34
    iget v0, p0, Landroidx/constraintlayout/core/motion/utils/s;->e:F

    .line 36
    cmpg-float v4, p1, v0

    .line 38
    if-gez v4, :cond_2

    .line 40
    iget v1, p0, Landroidx/constraintlayout/core/motion/utils/s;->g:F

    .line 42
    iget v3, p0, Landroidx/constraintlayout/core/motion/utils/s;->b:F

    .line 44
    mul-float v4, v3, p1

    .line 46
    add-float/2addr v4, v1

    .line 47
    iget v1, p0, Landroidx/constraintlayout/core/motion/utils/s;->c:F

    .line 49
    sub-float/2addr v1, v3

    .line 50
    mul-float/2addr v1, p1

    .line 51
    mul-float/2addr v1, p1

    .line 52
    mul-float/2addr v0, v2

    .line 53
    div-float/2addr v1, v0

    .line 54
    add-float/2addr v1, v4

    .line 55
    return v1

    .line 56
    :cond_2
    const/4 v4, 0x2

    .line 57
    if-ne v1, v4, :cond_3

    .line 59
    iget p1, p0, Landroidx/constraintlayout/core/motion/utils/s;->h:F

    .line 61
    return p1

    .line 62
    :cond_3
    sub-float/2addr p1, v0

    .line 63
    iget v0, p0, Landroidx/constraintlayout/core/motion/utils/s;->f:F

    .line 65
    cmpg-float v1, p1, v0

    .line 67
    if-gtz v1, :cond_4

    .line 69
    iget v1, p0, Landroidx/constraintlayout/core/motion/utils/s;->h:F

    .line 71
    iget v3, p0, Landroidx/constraintlayout/core/motion/utils/s;->c:F

    .line 73
    mul-float v4, v3, p1

    .line 75
    add-float/2addr v4, v1

    .line 76
    mul-float/2addr v3, p1

    .line 77
    mul-float/2addr v3, p1

    .line 78
    mul-float/2addr v0, v2

    .line 79
    div-float/2addr v3, v0

    .line 80
    sub-float/2addr v4, v3

    .line 81
    return v4

    .line 82
    :cond_4
    iput-boolean v3, p0, Landroidx/constraintlayout/core/motion/utils/s;->p:Z

    .line 84
    iget p1, p0, Landroidx/constraintlayout/core/motion/utils/s;->i:F

    .line 86
    return p1
.end method

.method private d(FFFFF)V
    .locals 8

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/constraintlayout/core/motion/utils/s;->p:Z

    .line 4
    iput p2, p0, Landroidx/constraintlayout/core/motion/utils/s;->i:F

    .line 6
    const/4 v0, 0x0

    .line 7
    cmpl-float v1, p1, v0

    .line 9
    if-nez v1, :cond_0

    .line 11
    const p1, 0x38d1b717    # 1.0E-4f

    .line 14
    :cond_0
    div-float v1, p1, p3

    .line 16
    mul-float v2, v1, p1

    .line 18
    const/high16 v3, 0x40000000    # 2.0f

    .line 20
    div-float/2addr v2, v3

    .line 21
    cmpg-float v4, p1, v0

    .line 23
    const/4 v5, 0x3

    .line 24
    const/4 v6, 0x2

    .line 25
    if-gez v4, :cond_2

    .line 27
    neg-float p5, p1

    .line 28
    div-float/2addr p5, p3

    .line 29
    mul-float/2addr p5, p1

    .line 30
    div-float/2addr p5, v3

    .line 31
    sub-float p5, p2, p5

    .line 33
    mul-float/2addr p5, p3

    .line 34
    float-to-double v1, p5

    .line 35
    invoke-static {v1, v2}, Ljava/lang/Math;->sqrt(D)D

    .line 38
    move-result-wide v1

    .line 39
    double-to-float p5, v1

    .line 40
    cmpg-float v1, p5, p4

    .line 42
    if-gez v1, :cond_1

    .line 44
    const-string p4, "backward accelerate, decelerate"

    .line 46
    iput-object p4, p0, Landroidx/constraintlayout/core/motion/utils/s;->k:Ljava/lang/String;

    .line 48
    iput v6, p0, Landroidx/constraintlayout/core/motion/utils/s;->j:I

    .line 50
    iput p1, p0, Landroidx/constraintlayout/core/motion/utils/s;->a:F

    .line 52
    iput p5, p0, Landroidx/constraintlayout/core/motion/utils/s;->b:F

    .line 54
    iput v0, p0, Landroidx/constraintlayout/core/motion/utils/s;->c:F

    .line 56
    sub-float p4, p5, p1

    .line 58
    div-float/2addr p4, p3

    .line 59
    iput p4, p0, Landroidx/constraintlayout/core/motion/utils/s;->d:F

    .line 61
    div-float p3, p5, p3

    .line 63
    iput p3, p0, Landroidx/constraintlayout/core/motion/utils/s;->e:F

    .line 65
    add-float/2addr p1, p5

    .line 66
    mul-float/2addr p1, p4

    .line 67
    div-float/2addr p1, v3

    .line 68
    iput p1, p0, Landroidx/constraintlayout/core/motion/utils/s;->g:F

    .line 70
    iput p2, p0, Landroidx/constraintlayout/core/motion/utils/s;->h:F

    .line 72
    iput p2, p0, Landroidx/constraintlayout/core/motion/utils/s;->i:F

    .line 74
    return-void

    .line 75
    :cond_1
    const-string p5, "backward accelerate cruse decelerate"

    .line 77
    iput-object p5, p0, Landroidx/constraintlayout/core/motion/utils/s;->k:Ljava/lang/String;

    .line 79
    iput v5, p0, Landroidx/constraintlayout/core/motion/utils/s;->j:I

    .line 81
    iput p1, p0, Landroidx/constraintlayout/core/motion/utils/s;->a:F

    .line 83
    iput p4, p0, Landroidx/constraintlayout/core/motion/utils/s;->b:F

    .line 85
    iput p4, p0, Landroidx/constraintlayout/core/motion/utils/s;->c:F

    .line 87
    sub-float p5, p4, p1

    .line 89
    div-float/2addr p5, p3

    .line 90
    iput p5, p0, Landroidx/constraintlayout/core/motion/utils/s;->d:F

    .line 92
    div-float p3, p4, p3

    .line 94
    iput p3, p0, Landroidx/constraintlayout/core/motion/utils/s;->f:F

    .line 96
    add-float/2addr p1, p4

    .line 97
    mul-float/2addr p1, p5

    .line 98
    div-float/2addr p1, v3

    .line 99
    mul-float/2addr p3, p4

    .line 100
    div-float/2addr p3, v3

    .line 101
    sub-float p5, p2, p1

    .line 103
    sub-float/2addr p5, p3

    .line 104
    div-float/2addr p5, p4

    .line 105
    iput p5, p0, Landroidx/constraintlayout/core/motion/utils/s;->e:F

    .line 107
    iput p1, p0, Landroidx/constraintlayout/core/motion/utils/s;->g:F

    .line 109
    sub-float p1, p2, p3

    .line 111
    iput p1, p0, Landroidx/constraintlayout/core/motion/utils/s;->h:F

    .line 113
    iput p2, p0, Landroidx/constraintlayout/core/motion/utils/s;->i:F

    .line 115
    return-void

    .line 116
    :cond_2
    cmpl-float v4, v2, p2

    .line 118
    if-ltz v4, :cond_3

    .line 120
    const-string p3, "hard stop"

    .line 122
    iput-object p3, p0, Landroidx/constraintlayout/core/motion/utils/s;->k:Ljava/lang/String;

    .line 124
    mul-float/2addr v3, p2

    .line 125
    div-float/2addr v3, p1

    .line 126
    const/4 p3, 0x1

    .line 127
    iput p3, p0, Landroidx/constraintlayout/core/motion/utils/s;->j:I

    .line 129
    iput p1, p0, Landroidx/constraintlayout/core/motion/utils/s;->a:F

    .line 131
    iput v0, p0, Landroidx/constraintlayout/core/motion/utils/s;->b:F

    .line 133
    iput p2, p0, Landroidx/constraintlayout/core/motion/utils/s;->g:F

    .line 135
    iput v3, p0, Landroidx/constraintlayout/core/motion/utils/s;->d:F

    .line 137
    return-void

    .line 138
    :cond_3
    sub-float v2, p2, v2

    .line 140
    div-float v4, v2, p1

    .line 142
    add-float v7, v4, v1

    .line 144
    cmpg-float p5, v7, p5

    .line 146
    if-gez p5, :cond_4

    .line 148
    const-string p3, "cruse decelerate"

    .line 150
    iput-object p3, p0, Landroidx/constraintlayout/core/motion/utils/s;->k:Ljava/lang/String;

    .line 152
    iput v6, p0, Landroidx/constraintlayout/core/motion/utils/s;->j:I

    .line 154
    iput p1, p0, Landroidx/constraintlayout/core/motion/utils/s;->a:F

    .line 156
    iput p1, p0, Landroidx/constraintlayout/core/motion/utils/s;->b:F

    .line 158
    iput v0, p0, Landroidx/constraintlayout/core/motion/utils/s;->c:F

    .line 160
    iput v2, p0, Landroidx/constraintlayout/core/motion/utils/s;->g:F

    .line 162
    iput p2, p0, Landroidx/constraintlayout/core/motion/utils/s;->h:F

    .line 164
    iput v4, p0, Landroidx/constraintlayout/core/motion/utils/s;->d:F

    .line 166
    iput v1, p0, Landroidx/constraintlayout/core/motion/utils/s;->e:F

    .line 168
    return-void

    .line 169
    :cond_4
    mul-float p5, p3, p2

    .line 171
    mul-float v1, p1, p1

    .line 173
    div-float/2addr v1, v3

    .line 174
    add-float/2addr v1, p5

    .line 175
    float-to-double v1, v1

    .line 176
    invoke-static {v1, v2}, Ljava/lang/Math;->sqrt(D)D

    .line 179
    move-result-wide v1

    .line 180
    double-to-float p5, v1

    .line 181
    sub-float v1, p5, p1

    .line 183
    div-float/2addr v1, p3

    .line 184
    iput v1, p0, Landroidx/constraintlayout/core/motion/utils/s;->d:F

    .line 186
    div-float v2, p5, p3

    .line 188
    iput v2, p0, Landroidx/constraintlayout/core/motion/utils/s;->e:F

    .line 190
    cmpg-float v4, p5, p4

    .line 192
    if-gez v4, :cond_5

    .line 194
    const-string p3, "accelerate decelerate"

    .line 196
    iput-object p3, p0, Landroidx/constraintlayout/core/motion/utils/s;->k:Ljava/lang/String;

    .line 198
    iput v6, p0, Landroidx/constraintlayout/core/motion/utils/s;->j:I

    .line 200
    iput p1, p0, Landroidx/constraintlayout/core/motion/utils/s;->a:F

    .line 202
    iput p5, p0, Landroidx/constraintlayout/core/motion/utils/s;->b:F

    .line 204
    iput v0, p0, Landroidx/constraintlayout/core/motion/utils/s;->c:F

    .line 206
    iput v1, p0, Landroidx/constraintlayout/core/motion/utils/s;->d:F

    .line 208
    iput v2, p0, Landroidx/constraintlayout/core/motion/utils/s;->e:F

    .line 210
    add-float/2addr p1, p5

    .line 211
    mul-float/2addr p1, v1

    .line 212
    div-float/2addr p1, v3

    .line 213
    iput p1, p0, Landroidx/constraintlayout/core/motion/utils/s;->g:F

    .line 215
    iput p2, p0, Landroidx/constraintlayout/core/motion/utils/s;->h:F

    .line 217
    return-void

    .line 218
    :cond_5
    const-string p5, "accelerate cruse decelerate"

    .line 220
    iput-object p5, p0, Landroidx/constraintlayout/core/motion/utils/s;->k:Ljava/lang/String;

    .line 222
    iput v5, p0, Landroidx/constraintlayout/core/motion/utils/s;->j:I

    .line 224
    iput p1, p0, Landroidx/constraintlayout/core/motion/utils/s;->a:F

    .line 226
    iput p4, p0, Landroidx/constraintlayout/core/motion/utils/s;->b:F

    .line 228
    iput p4, p0, Landroidx/constraintlayout/core/motion/utils/s;->c:F

    .line 230
    sub-float p5, p4, p1

    .line 232
    div-float/2addr p5, p3

    .line 233
    iput p5, p0, Landroidx/constraintlayout/core/motion/utils/s;->d:F

    .line 235
    div-float p3, p4, p3

    .line 237
    iput p3, p0, Landroidx/constraintlayout/core/motion/utils/s;->f:F

    .line 239
    add-float/2addr p1, p4

    .line 240
    mul-float/2addr p1, p5

    .line 241
    div-float/2addr p1, v3

    .line 242
    mul-float/2addr p3, p4

    .line 243
    div-float/2addr p3, v3

    .line 244
    sub-float p5, p2, p1

    .line 246
    sub-float/2addr p5, p3

    .line 247
    div-float/2addr p5, p4

    .line 248
    iput p5, p0, Landroidx/constraintlayout/core/motion/utils/s;->e:F

    .line 250
    iput p1, p0, Landroidx/constraintlayout/core/motion/utils/s;->g:F

    .line 252
    sub-float p1, p2, p3

    .line 254
    iput p1, p0, Landroidx/constraintlayout/core/motion/utils/s;->h:F

    .line 256
    iput p2, p0, Landroidx/constraintlayout/core/motion/utils/s;->i:F

    .line 258
    return-void
.end method


# virtual methods
.method public A(Ljava/lang/String;F)Ljava/lang/String;
    .locals 8

    .prologue
    .line 1
    const-string v0, " ===== "

    .line 3
    invoke-static {p1, v0}, Landroidx/camera/core/processing/util/e;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Landroidx/constraintlayout/core/motion/utils/s;->k:Ljava/lang/String;

    .line 9
    const-string v2, "\n"

    .line 11
    invoke-static {v0, v1, v2}, Landroid/support/v4/media/c;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0, p1}, Landroidx/camera/core/processing/util/e;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    move-result-object v0

    .line 19
    iget-boolean v1, p0, Landroidx/constraintlayout/core/motion/utils/s;->l:Z

    .line 21
    if-eqz v1, :cond_0

    .line 23
    const-string v1, "backwards"

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const-string v1, "forward "

    .line 28
    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    const-string v1, " time = "

    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 39
    const-string v1, "  stages "

    .line 41
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    iget v1, p0, Landroidx/constraintlayout/core/motion/utils/s;->j:I

    .line 46
    invoke-static {v0, v1, v2}, Landroid/support/v4/media/b;->a(Ljava/lang/StringBuilder;ILjava/lang/String;)Ljava/lang/String;

    .line 49
    move-result-object v0

    .line 50
    new-instance v1, Ljava/lang/StringBuilder;

    .line 52
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 55
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    const-string v0, " dur "

    .line 63
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    iget v3, p0, Landroidx/constraintlayout/core/motion/utils/s;->d:F

    .line 68
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 71
    const-string v3, " vel "

    .line 73
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    iget v4, p0, Landroidx/constraintlayout/core/motion/utils/s;->a:F

    .line 78
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 81
    const-string v4, " pos "

    .line 83
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    iget v5, p0, Landroidx/constraintlayout/core/motion/utils/s;->g:F

    .line 88
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 91
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 97
    move-result-object v1

    .line 98
    iget v5, p0, Landroidx/constraintlayout/core/motion/utils/s;->j:I

    .line 100
    const/4 v6, 0x1

    .line 101
    if-le v5, v6, :cond_1

    .line 103
    new-instance v5, Ljava/lang/StringBuilder;

    .line 105
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 108
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    iget v1, p0, Landroidx/constraintlayout/core/motion/utils/s;->e:F

    .line 119
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 122
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 125
    iget v1, p0, Landroidx/constraintlayout/core/motion/utils/s;->b:F

    .line 127
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 130
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    iget v1, p0, Landroidx/constraintlayout/core/motion/utils/s;->h:F

    .line 135
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 138
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 144
    move-result-object v1

    .line 145
    :cond_1
    iget v5, p0, Landroidx/constraintlayout/core/motion/utils/s;->j:I

    .line 147
    const/4 v7, 0x2

    .line 148
    if-le v5, v7, :cond_2

    .line 150
    new-instance v5, Ljava/lang/StringBuilder;

    .line 152
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 155
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 158
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 164
    iget v0, p0, Landroidx/constraintlayout/core/motion/utils/s;->f:F

    .line 166
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 169
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 172
    iget v0, p0, Landroidx/constraintlayout/core/motion/utils/s;->c:F

    .line 174
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 177
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 180
    iget v0, p0, Landroidx/constraintlayout/core/motion/utils/s;->i:F

    .line 182
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 185
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 188
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 191
    move-result-object v1

    .line 192
    :cond_2
    iget v0, p0, Landroidx/constraintlayout/core/motion/utils/s;->d:F

    .line 194
    cmpg-float v2, p2, v0

    .line 196
    if-gtz v2, :cond_3

    .line 198
    const-string p2, "stage 0\n"

    .line 200
    invoke-static {v1, p1, p2}, Landroidx/camera/core/impl/utils/i;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 203
    move-result-object p1

    .line 204
    return-object p1

    .line 205
    :cond_3
    iget v2, p0, Landroidx/constraintlayout/core/motion/utils/s;->j:I

    .line 207
    if-ne v2, v6, :cond_4

    .line 209
    const-string p2, "end stage 0\n"

    .line 211
    invoke-static {v1, p1, p2}, Landroidx/camera/core/impl/utils/i;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 214
    move-result-object p1

    .line 215
    return-object p1

    .line 216
    :cond_4
    sub-float/2addr p2, v0

    .line 217
    iget v0, p0, Landroidx/constraintlayout/core/motion/utils/s;->e:F

    .line 219
    cmpg-float v3, p2, v0

    .line 221
    if-gez v3, :cond_5

    .line 223
    const-string p2, " stage 1\n"

    .line 225
    invoke-static {v1, p1, p2}, Landroidx/camera/core/impl/utils/i;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 228
    move-result-object p1

    .line 229
    return-object p1

    .line 230
    :cond_5
    if-ne v2, v7, :cond_6

    .line 232
    const-string p2, "end stage 1\n"

    .line 234
    invoke-static {v1, p1, p2}, Landroidx/camera/core/impl/utils/i;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 237
    move-result-object p1

    .line 238
    return-object p1

    .line 239
    :cond_6
    sub-float/2addr p2, v0

    .line 240
    iget v0, p0, Landroidx/constraintlayout/core/motion/utils/s;->f:F

    .line 242
    cmpg-float p2, p2, v0

    .line 244
    if-gez p2, :cond_7

    .line 246
    const-string p2, " stage 2\n"

    .line 248
    invoke-static {v1, p1, p2}, Landroidx/camera/core/impl/utils/i;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 251
    move-result-object p1

    .line 252
    return-object p1

    .line 253
    :cond_7
    const-string p2, " end stage 2\n"

    .line 255
    invoke-static {v1, p1, p2}, Landroidx/camera/core/impl/utils/i;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 258
    move-result-object p1

    .line 259
    return-object p1
.end method

.method public a()F
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/constraintlayout/core/motion/utils/s;->l:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget v0, p0, Landroidx/constraintlayout/core/motion/utils/s;->o:F

    .line 7
    invoke-virtual {p0, v0}, Landroidx/constraintlayout/core/motion/utils/s;->z(F)F

    .line 10
    move-result v0

    .line 11
    neg-float v0, v0

    .line 12
    return v0

    .line 13
    :cond_0
    iget v0, p0, Landroidx/constraintlayout/core/motion/utils/s;->o:F

    .line 15
    invoke-virtual {p0, v0}, Landroidx/constraintlayout/core/motion/utils/s;->z(F)F

    .line 18
    move-result v0

    .line 19
    return v0
.end method

.method public c(FFFFFF)V
    .locals 6

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/constraintlayout/core/motion/utils/s;->p:Z

    .line 4
    iput p1, p0, Landroidx/constraintlayout/core/motion/utils/s;->m:F

    .line 6
    cmpl-float v1, p1, p2

    .line 8
    if-lez v1, :cond_0

    .line 10
    const/4 v0, 0x1

    .line 11
    :cond_0
    iput-boolean v0, p0, Landroidx/constraintlayout/core/motion/utils/s;->l:Z

    .line 13
    if-eqz v0, :cond_1

    .line 15
    move v0, p2

    .line 16
    neg-float p2, p3

    .line 17
    sub-float p3, p1, v0

    .line 19
    move p1, p6

    .line 20
    move p6, p4

    .line 21
    move p4, p5

    .line 22
    move p5, p1

    .line 23
    move-object p1, p0

    .line 24
    invoke-direct/range {p1 .. p6}, Landroidx/constraintlayout/core/motion/utils/s;->d(FFFFF)V

    .line 27
    return-void

    .line 28
    :cond_1
    move v0, p6

    .line 29
    move p6, p4

    .line 30
    move p4, p5

    .line 31
    move p5, v0

    .line 32
    move v0, p2

    .line 33
    sub-float v2, v0, p1

    .line 35
    move-object v0, p0

    .line 36
    move v1, p3

    .line 37
    move v3, p4

    .line 38
    move v4, p5

    .line 39
    move v5, p6

    .line 40
    invoke-direct/range {v0 .. v5}, Landroidx/constraintlayout/core/motion/utils/s;->d(FFFFF)V

    .line 43
    return-void
.end method

.method public getInterpolation(F)F
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/constraintlayout/core/motion/utils/s;->b(F)F

    .line 4
    move-result v0

    .line 5
    iput v0, p0, Landroidx/constraintlayout/core/motion/utils/s;->n:F

    .line 7
    iput p1, p0, Landroidx/constraintlayout/core/motion/utils/s;->o:F

    .line 9
    iget-boolean p1, p0, Landroidx/constraintlayout/core/motion/utils/s;->l:Z

    .line 11
    if-eqz p1, :cond_0

    .line 13
    iget p1, p0, Landroidx/constraintlayout/core/motion/utils/s;->m:F

    .line 15
    sub-float/2addr p1, v0

    .line 16
    return p1

    .line 17
    :cond_0
    iget p1, p0, Landroidx/constraintlayout/core/motion/utils/s;->m:F

    .line 19
    add-float/2addr p1, v0

    .line 20
    return p1
.end method

.method public y()Z
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/constraintlayout/core/motion/utils/s;->a()F

    .line 4
    move-result v0

    .line 5
    const v1, 0x3727c5ac    # 1.0E-5f

    .line 8
    cmpg-float v0, v0, v1

    .line 10
    if-gez v0, :cond_0

    .line 12
    iget v0, p0, Landroidx/constraintlayout/core/motion/utils/s;->i:F

    .line 14
    iget v2, p0, Landroidx/constraintlayout/core/motion/utils/s;->n:F

    .line 16
    sub-float/2addr v0, v2

    .line 17
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 20
    move-result v0

    .line 21
    cmpg-float v0, v0, v1

    .line 23
    if-gez v0, :cond_0

    .line 25
    const/4 v0, 0x1

    .line 26
    return v0

    .line 27
    :cond_0
    const/4 v0, 0x0

    .line 28
    return v0
.end method

.method public z(F)F
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/motion/utils/s;->d:F

    .line 3
    cmpg-float v1, p1, v0

    .line 5
    if-gtz v1, :cond_0

    .line 7
    iget v1, p0, Landroidx/constraintlayout/core/motion/utils/s;->a:F

    .line 9
    iget v2, p0, Landroidx/constraintlayout/core/motion/utils/s;->b:F

    .line 11
    :goto_0
    sub-float/2addr v2, v1

    .line 12
    mul-float/2addr v2, p1

    .line 13
    div-float/2addr v2, v0

    .line 14
    add-float/2addr v2, v1

    .line 15
    return v2

    .line 16
    :cond_0
    iget v1, p0, Landroidx/constraintlayout/core/motion/utils/s;->j:I

    .line 18
    const/4 v2, 0x1

    .line 19
    const/4 v3, 0x0

    .line 20
    if-ne v1, v2, :cond_1

    .line 22
    return v3

    .line 23
    :cond_1
    sub-float/2addr p1, v0

    .line 24
    iget v0, p0, Landroidx/constraintlayout/core/motion/utils/s;->e:F

    .line 26
    cmpg-float v2, p1, v0

    .line 28
    if-gez v2, :cond_2

    .line 30
    iget v1, p0, Landroidx/constraintlayout/core/motion/utils/s;->b:F

    .line 32
    iget v2, p0, Landroidx/constraintlayout/core/motion/utils/s;->c:F

    .line 34
    goto :goto_0

    .line 35
    :cond_2
    const/4 v2, 0x2

    .line 36
    if-ne v1, v2, :cond_3

    .line 38
    return v3

    .line 39
    :cond_3
    sub-float/2addr p1, v0

    .line 40
    iget v0, p0, Landroidx/constraintlayout/core/motion/utils/s;->f:F

    .line 42
    cmpg-float v1, p1, v0

    .line 44
    if-gez v1, :cond_4

    .line 46
    iget v1, p0, Landroidx/constraintlayout/core/motion/utils/s;->c:F

    .line 48
    mul-float/2addr p1, v1

    .line 49
    div-float/2addr p1, v0

    .line 50
    sub-float/2addr v1, p1

    .line 51
    return v1

    .line 52
    :cond_4
    return v3
.end method

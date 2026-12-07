.class public Landroidx/constraintlayout/core/state/v;
.super Ljava/lang/Object;
.source "WidgetFrame.java"


# static fields
.field public static v:F = NaNf


# instance fields
.field public a:Landroidx/constraintlayout/core/widgets/e;

.field public b:I

.field public c:I

.field public d:I

.field public e:I

.field public f:F

.field public g:F

.field public h:F

.field public i:F

.field public j:F

.field public k:F

.field public l:F

.field public m:F

.field public n:F

.field public o:F

.field public p:F

.field public q:F

.field public r:I

.field private final s:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Landroidx/constraintlayout/core/motion/b;",
            ">;"
        }
    .end annotation
.end field

.field public t:Ljava/lang/String;

.field u:Landroidx/constraintlayout/core/motion/utils/u;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/constraintlayout/core/state/v;->a:Landroidx/constraintlayout/core/widgets/e;

    const/4 v1, 0x0

    .line 3
    iput v1, p0, Landroidx/constraintlayout/core/state/v;->b:I

    .line 4
    iput v1, p0, Landroidx/constraintlayout/core/state/v;->c:I

    .line 5
    iput v1, p0, Landroidx/constraintlayout/core/state/v;->d:I

    .line 6
    iput v1, p0, Landroidx/constraintlayout/core/state/v;->e:I

    const/high16 v2, 0x7fc00000    # Float.NaN

    .line 7
    iput v2, p0, Landroidx/constraintlayout/core/state/v;->f:F

    .line 8
    iput v2, p0, Landroidx/constraintlayout/core/state/v;->g:F

    .line 9
    iput v2, p0, Landroidx/constraintlayout/core/state/v;->h:F

    .line 10
    iput v2, p0, Landroidx/constraintlayout/core/state/v;->i:F

    .line 11
    iput v2, p0, Landroidx/constraintlayout/core/state/v;->j:F

    .line 12
    iput v2, p0, Landroidx/constraintlayout/core/state/v;->k:F

    .line 13
    iput v2, p0, Landroidx/constraintlayout/core/state/v;->l:F

    .line 14
    iput v2, p0, Landroidx/constraintlayout/core/state/v;->m:F

    .line 15
    iput v2, p0, Landroidx/constraintlayout/core/state/v;->n:F

    .line 16
    iput v2, p0, Landroidx/constraintlayout/core/state/v;->o:F

    .line 17
    iput v2, p0, Landroidx/constraintlayout/core/state/v;->p:F

    .line 18
    iput v2, p0, Landroidx/constraintlayout/core/state/v;->q:F

    .line 19
    iput v1, p0, Landroidx/constraintlayout/core/state/v;->r:I

    .line 20
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    iput-object v1, p0, Landroidx/constraintlayout/core/state/v;->s:Ljava/util/HashMap;

    .line 21
    iput-object v0, p0, Landroidx/constraintlayout/core/state/v;->t:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroidx/constraintlayout/core/state/v;)V
    .locals 3

    .prologue
    .line 44
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 45
    iput-object v0, p0, Landroidx/constraintlayout/core/state/v;->a:Landroidx/constraintlayout/core/widgets/e;

    const/4 v1, 0x0

    .line 46
    iput v1, p0, Landroidx/constraintlayout/core/state/v;->b:I

    .line 47
    iput v1, p0, Landroidx/constraintlayout/core/state/v;->c:I

    .line 48
    iput v1, p0, Landroidx/constraintlayout/core/state/v;->d:I

    .line 49
    iput v1, p0, Landroidx/constraintlayout/core/state/v;->e:I

    const/high16 v2, 0x7fc00000    # Float.NaN

    .line 50
    iput v2, p0, Landroidx/constraintlayout/core/state/v;->f:F

    .line 51
    iput v2, p0, Landroidx/constraintlayout/core/state/v;->g:F

    .line 52
    iput v2, p0, Landroidx/constraintlayout/core/state/v;->h:F

    .line 53
    iput v2, p0, Landroidx/constraintlayout/core/state/v;->i:F

    .line 54
    iput v2, p0, Landroidx/constraintlayout/core/state/v;->j:F

    .line 55
    iput v2, p0, Landroidx/constraintlayout/core/state/v;->k:F

    .line 56
    iput v2, p0, Landroidx/constraintlayout/core/state/v;->l:F

    .line 57
    iput v2, p0, Landroidx/constraintlayout/core/state/v;->m:F

    .line 58
    iput v2, p0, Landroidx/constraintlayout/core/state/v;->n:F

    .line 59
    iput v2, p0, Landroidx/constraintlayout/core/state/v;->o:F

    .line 60
    iput v2, p0, Landroidx/constraintlayout/core/state/v;->p:F

    .line 61
    iput v2, p0, Landroidx/constraintlayout/core/state/v;->q:F

    .line 62
    iput v1, p0, Landroidx/constraintlayout/core/state/v;->r:I

    .line 63
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    iput-object v1, p0, Landroidx/constraintlayout/core/state/v;->s:Ljava/util/HashMap;

    .line 64
    iput-object v0, p0, Landroidx/constraintlayout/core/state/v;->t:Ljava/lang/String;

    .line 65
    iget-object v0, p1, Landroidx/constraintlayout/core/state/v;->a:Landroidx/constraintlayout/core/widgets/e;

    iput-object v0, p0, Landroidx/constraintlayout/core/state/v;->a:Landroidx/constraintlayout/core/widgets/e;

    .line 66
    iget v0, p1, Landroidx/constraintlayout/core/state/v;->b:I

    iput v0, p0, Landroidx/constraintlayout/core/state/v;->b:I

    .line 67
    iget v0, p1, Landroidx/constraintlayout/core/state/v;->c:I

    iput v0, p0, Landroidx/constraintlayout/core/state/v;->c:I

    .line 68
    iget v0, p1, Landroidx/constraintlayout/core/state/v;->d:I

    iput v0, p0, Landroidx/constraintlayout/core/state/v;->d:I

    .line 69
    iget v0, p1, Landroidx/constraintlayout/core/state/v;->e:I

    iput v0, p0, Landroidx/constraintlayout/core/state/v;->e:I

    .line 70
    invoke-virtual {p0, p1}, Landroidx/constraintlayout/core/state/v;->G(Landroidx/constraintlayout/core/state/v;)V

    return-void
.end method

.method public constructor <init>(Landroidx/constraintlayout/core/widgets/e;)V
    .locals 3

    .prologue
    .line 22
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 23
    iput-object v0, p0, Landroidx/constraintlayout/core/state/v;->a:Landroidx/constraintlayout/core/widgets/e;

    const/4 v1, 0x0

    .line 24
    iput v1, p0, Landroidx/constraintlayout/core/state/v;->b:I

    .line 25
    iput v1, p0, Landroidx/constraintlayout/core/state/v;->c:I

    .line 26
    iput v1, p0, Landroidx/constraintlayout/core/state/v;->d:I

    .line 27
    iput v1, p0, Landroidx/constraintlayout/core/state/v;->e:I

    const/high16 v2, 0x7fc00000    # Float.NaN

    .line 28
    iput v2, p0, Landroidx/constraintlayout/core/state/v;->f:F

    .line 29
    iput v2, p0, Landroidx/constraintlayout/core/state/v;->g:F

    .line 30
    iput v2, p0, Landroidx/constraintlayout/core/state/v;->h:F

    .line 31
    iput v2, p0, Landroidx/constraintlayout/core/state/v;->i:F

    .line 32
    iput v2, p0, Landroidx/constraintlayout/core/state/v;->j:F

    .line 33
    iput v2, p0, Landroidx/constraintlayout/core/state/v;->k:F

    .line 34
    iput v2, p0, Landroidx/constraintlayout/core/state/v;->l:F

    .line 35
    iput v2, p0, Landroidx/constraintlayout/core/state/v;->m:F

    .line 36
    iput v2, p0, Landroidx/constraintlayout/core/state/v;->n:F

    .line 37
    iput v2, p0, Landroidx/constraintlayout/core/state/v;->o:F

    .line 38
    iput v2, p0, Landroidx/constraintlayout/core/state/v;->p:F

    .line 39
    iput v2, p0, Landroidx/constraintlayout/core/state/v;->q:F

    .line 40
    iput v1, p0, Landroidx/constraintlayout/core/state/v;->r:I

    .line 41
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    iput-object v1, p0, Landroidx/constraintlayout/core/state/v;->s:Ljava/util/HashMap;

    .line 42
    iput-object v0, p0, Landroidx/constraintlayout/core/state/v;->t:Ljava/lang/String;

    .line 43
    iput-object p1, p0, Landroidx/constraintlayout/core/state/v;->a:Landroidx/constraintlayout/core/widgets/e;

    return-void
.end method

.method private static a(Ljava/lang/StringBuilder;Ljava/lang/String;F)V
    .locals 1

    .prologue
    .line 1
    invoke-static {p2}, Ljava/lang/Float;->isNaN(F)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    const-string p1, ": "

    .line 13
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 19
    const-string p1, ",\n"

    .line 21
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    return-void
.end method

.method private static b(Ljava/lang/StringBuilder;Ljava/lang/String;I)V
    .locals 2

    .prologue
    .line 1
    const-string v0, ": "

    .line 3
    const-string v1, ",\n"

    .line 5
    invoke-static {p0, p1, v0, p2, v1}, Landroidx/compose/runtime/composer/gapbuffer/changelist/l;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V

    .line 8
    return-void
.end method

.method private static o(FFFF)F
    .locals 2

    .prologue
    .line 1
    invoke-static {p0}, Ljava/lang/Float;->isNaN(F)Z

    .line 4
    move-result v0

    .line 5
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    .line 8
    move-result v1

    .line 9
    if-eqz v0, :cond_0

    .line 11
    if-eqz v1, :cond_0

    .line 13
    const/high16 p0, 0x7fc00000    # Float.NaN

    .line 15
    return p0

    .line 16
    :cond_0
    if-eqz v0, :cond_1

    .line 18
    move p0, p2

    .line 19
    :cond_1
    if-eqz v1, :cond_2

    .line 21
    move p1, p2

    .line 22
    :cond_2
    invoke-static {p1, p0, p3, p0}, Landroidx/appcompat/graphics/drawable/d;->a(FFFF)F

    .line 25
    move-result p0

    .line 26
    return p0
.end method

.method public static p(IILandroidx/constraintlayout/core/state/v;Landroidx/constraintlayout/core/state/v;Landroidx/constraintlayout/core/state/v;Landroidx/constraintlayout/core/state/t;F)V
    .locals 24

    .prologue
    .line 1
    move/from16 v0, p0

    .line 3
    move/from16 v1, p1

    .line 5
    move-object/from16 v2, p2

    .line 7
    move-object/from16 v3, p3

    .line 9
    move-object/from16 v4, p4

    .line 11
    move-object/from16 v5, p5

    .line 13
    move/from16 v6, p6

    .line 15
    const/high16 v7, 0x42c80000    # 100.0f

    .line 17
    mul-float/2addr v7, v6

    .line 18
    float-to-int v8, v7

    .line 19
    iget v9, v3, Landroidx/constraintlayout/core/state/v;->b:I

    .line 21
    iget v10, v3, Landroidx/constraintlayout/core/state/v;->c:I

    .line 23
    iget v11, v4, Landroidx/constraintlayout/core/state/v;->b:I

    .line 25
    iget v12, v4, Landroidx/constraintlayout/core/state/v;->c:I

    .line 27
    iget v13, v3, Landroidx/constraintlayout/core/state/v;->d:I

    .line 29
    sub-int/2addr v13, v9

    .line 30
    iget v14, v3, Landroidx/constraintlayout/core/state/v;->e:I

    .line 32
    sub-int/2addr v14, v10

    .line 33
    iget v15, v4, Landroidx/constraintlayout/core/state/v;->d:I

    .line 35
    sub-int/2addr v15, v11

    .line 36
    move/from16 v16, v7

    .line 38
    iget v7, v4, Landroidx/constraintlayout/core/state/v;->e:I

    .line 40
    sub-int/2addr v7, v12

    .line 41
    move/from16 v17, v9

    .line 43
    iget v9, v3, Landroidx/constraintlayout/core/state/v;->p:F

    .line 45
    move/from16 v18, v9

    .line 47
    iget v9, v4, Landroidx/constraintlayout/core/state/v;->p:F

    .line 49
    move/from16 v19, v9

    .line 51
    iget v9, v3, Landroidx/constraintlayout/core/state/v;->r:I

    .line 53
    const/high16 v20, 0x40000000    # 2.0f

    .line 55
    move/from16 v21, v10

    .line 57
    const/16 v10, 0x8

    .line 59
    if-ne v9, v10, :cond_1

    .line 61
    int-to-float v9, v15

    .line 62
    div-float v9, v9, v20

    .line 64
    float-to-int v9, v9

    .line 65
    sub-int v9, v17, v9

    .line 67
    int-to-float v13, v7

    .line 68
    div-float v13, v13, v20

    .line 70
    float-to-int v13, v13

    .line 71
    sub-int v13, v21, v13

    .line 73
    invoke-static/range {v18 .. v18}, Ljava/lang/Float;->isNaN(F)Z

    .line 76
    move-result v14

    .line 77
    if-eqz v14, :cond_0

    .line 79
    move/from16 v18, v7

    .line 81
    move/from16 v17, v9

    .line 83
    move v14, v15

    .line 84
    const/16 v21, 0x0

    .line 86
    goto :goto_0

    .line 87
    :cond_0
    move/from16 v17, v9

    .line 89
    move v14, v15

    .line 90
    move/from16 v21, v18

    .line 92
    move/from16 v18, v7

    .line 94
    goto :goto_0

    .line 95
    :cond_1
    move/from16 v23, v18

    .line 97
    move/from16 v18, v7

    .line 99
    move v7, v14

    .line 100
    move v14, v13

    .line 101
    move/from16 v13, v21

    .line 103
    move/from16 v21, v23

    .line 105
    :goto_0
    iget v9, v4, Landroidx/constraintlayout/core/state/v;->r:I

    .line 107
    if-ne v9, v10, :cond_3

    .line 109
    int-to-float v9, v14

    .line 110
    div-float v9, v9, v20

    .line 112
    float-to-int v9, v9

    .line 113
    sub-int/2addr v11, v9

    .line 114
    int-to-float v9, v7

    .line 115
    div-float v9, v9, v20

    .line 117
    float-to-int v9, v9

    .line 118
    sub-int/2addr v12, v9

    .line 119
    invoke-static/range {v19 .. v19}, Ljava/lang/Float;->isNaN(F)Z

    .line 122
    move-result v9

    .line 123
    if-eqz v9, :cond_2

    .line 125
    move v9, v7

    .line 126
    move v15, v14

    .line 127
    const/16 v19, 0x0

    .line 129
    goto :goto_1

    .line 130
    :cond_2
    move v9, v7

    .line 131
    move v15, v14

    .line 132
    goto :goto_1

    .line 133
    :cond_3
    move/from16 v9, v18

    .line 135
    :goto_1
    invoke-static/range {v21 .. v21}, Ljava/lang/Float;->isNaN(F)Z

    .line 138
    move-result v10

    .line 139
    move/from16 v18, v10

    .line 141
    if-eqz v18, :cond_4

    .line 143
    invoke-static/range {v19 .. v19}, Ljava/lang/Float;->isNaN(F)Z

    .line 146
    move-result v18

    .line 147
    if-nez v18, :cond_4

    .line 149
    const/high16 v21, 0x3f800000    # 1.0f

    .line 151
    :cond_4
    invoke-static/range {v21 .. v21}, Ljava/lang/Float;->isNaN(F)Z

    .line 154
    move-result v18

    .line 155
    if-nez v18, :cond_5

    .line 157
    invoke-static/range {v19 .. v19}, Ljava/lang/Float;->isNaN(F)Z

    .line 160
    move-result v18

    .line 161
    if-eqz v18, :cond_5

    .line 163
    const/high16 v19, 0x3f800000    # 1.0f

    .line 165
    :cond_5
    const/high16 v18, 0x3f800000    # 1.0f

    .line 167
    iget v10, v3, Landroidx/constraintlayout/core/state/v;->r:I

    .line 169
    move/from16 v20, v11

    .line 171
    const/4 v11, 0x4

    .line 172
    if-ne v10, v11, :cond_6

    .line 174
    const/4 v10, 0x0

    .line 175
    :goto_2
    move/from16 v21, v12

    .line 177
    goto :goto_3

    .line 178
    :cond_6
    move/from16 v10, v21

    .line 180
    goto :goto_2

    .line 181
    :goto_3
    iget v12, v4, Landroidx/constraintlayout/core/state/v;->r:I

    .line 183
    if-ne v12, v11, :cond_7

    .line 185
    const/4 v11, 0x0

    .line 186
    goto :goto_4

    .line 187
    :cond_7
    move/from16 v11, v19

    .line 189
    :goto_4
    iget-object v12, v2, Landroidx/constraintlayout/core/state/v;->a:Landroidx/constraintlayout/core/widgets/e;

    .line 191
    const/16 v19, 0x0

    .line 193
    if-eqz v12, :cond_b

    .line 195
    invoke-virtual {v5}, Landroidx/constraintlayout/core/state/t;->W()Z

    .line 198
    move-result v12

    .line 199
    if-eqz v12, :cond_b

    .line 201
    iget-object v12, v2, Landroidx/constraintlayout/core/state/v;->a:Landroidx/constraintlayout/core/widgets/e;

    .line 203
    iget-object v12, v12, Landroidx/constraintlayout/core/widgets/e;->o:Ljava/lang/String;

    .line 205
    invoke-virtual {v5, v12, v8}, Landroidx/constraintlayout/core/state/t;->C(Ljava/lang/String;I)Landroidx/constraintlayout/core/state/t$a;

    .line 208
    move-result-object v12

    .line 209
    move/from16 v22, v13

    .line 211
    iget-object v13, v2, Landroidx/constraintlayout/core/state/v;->a:Landroidx/constraintlayout/core/widgets/e;

    .line 213
    iget-object v13, v13, Landroidx/constraintlayout/core/widgets/e;->o:Ljava/lang/String;

    .line 215
    invoke-virtual {v5, v13, v8}, Landroidx/constraintlayout/core/state/t;->B(Ljava/lang/String;I)Landroidx/constraintlayout/core/state/t$a;

    .line 218
    move-result-object v5

    .line 219
    if-ne v12, v5, :cond_8

    .line 221
    const/4 v5, 0x0

    .line 222
    :cond_8
    if-eqz v12, :cond_9

    .line 224
    iget v8, v12, Landroidx/constraintlayout/core/state/t$a;->d:F

    .line 226
    int-to-float v13, v0

    .line 227
    mul-float/2addr v8, v13

    .line 228
    float-to-int v8, v8

    .line 229
    iget v13, v12, Landroidx/constraintlayout/core/state/t$a;->e:F

    .line 231
    move/from16 v17, v8

    .line 233
    int-to-float v8, v1

    .line 234
    mul-float/2addr v13, v8

    .line 235
    float-to-int v13, v13

    .line 236
    iget v8, v12, Landroidx/constraintlayout/core/state/t$a;->a:I

    .line 238
    goto :goto_5

    .line 239
    :cond_9
    move/from16 v8, v19

    .line 241
    move/from16 v13, v22

    .line 243
    :goto_5
    if-eqz v5, :cond_a

    .line 245
    iget v12, v5, Landroidx/constraintlayout/core/state/t$a;->d:F

    .line 247
    int-to-float v0, v0

    .line 248
    mul-float/2addr v12, v0

    .line 249
    float-to-int v0, v12

    .line 250
    iget v12, v5, Landroidx/constraintlayout/core/state/t$a;->e:F

    .line 252
    int-to-float v1, v1

    .line 253
    mul-float/2addr v12, v1

    .line 254
    float-to-int v12, v12

    .line 255
    iget v1, v5, Landroidx/constraintlayout/core/state/t$a;->a:I

    .line 257
    goto :goto_6

    .line 258
    :cond_a
    const/16 v1, 0x64

    .line 260
    move/from16 v0, v20

    .line 262
    move/from16 v12, v21

    .line 264
    :goto_6
    int-to-float v5, v8

    .line 265
    sub-float v5, v16, v5

    .line 267
    sub-int/2addr v1, v8

    .line 268
    int-to-float v1, v1

    .line 269
    div-float/2addr v5, v1

    .line 270
    :goto_7
    move/from16 v1, v17

    .line 272
    goto :goto_8

    .line 273
    :cond_b
    move/from16 v22, v13

    .line 275
    move v5, v6

    .line 276
    move/from16 v0, v20

    .line 278
    move/from16 v12, v21

    .line 280
    move/from16 v13, v22

    .line 282
    goto :goto_7

    .line 283
    :goto_8
    iget-object v8, v3, Landroidx/constraintlayout/core/state/v;->a:Landroidx/constraintlayout/core/widgets/e;

    .line 285
    iput-object v8, v2, Landroidx/constraintlayout/core/state/v;->a:Landroidx/constraintlayout/core/widgets/e;

    .line 287
    int-to-float v8, v1

    .line 288
    sub-int/2addr v0, v1

    .line 289
    int-to-float v0, v0

    .line 290
    mul-float/2addr v0, v5

    .line 291
    add-float/2addr v0, v8

    .line 292
    float-to-int v0, v0

    .line 293
    iput v0, v2, Landroidx/constraintlayout/core/state/v;->b:I

    .line 295
    int-to-float v1, v13

    .line 296
    sub-int/2addr v12, v13

    .line 297
    int-to-float v8, v12

    .line 298
    mul-float/2addr v5, v8

    .line 299
    add-float/2addr v5, v1

    .line 300
    float-to-int v1, v5

    .line 301
    iput v1, v2, Landroidx/constraintlayout/core/state/v;->c:I

    .line 303
    sub-float v5, v18, v6

    .line 305
    int-to-float v8, v14

    .line 306
    mul-float/2addr v8, v5

    .line 307
    int-to-float v12, v15

    .line 308
    mul-float/2addr v12, v6

    .line 309
    add-float/2addr v12, v8

    .line 310
    float-to-int v8, v12

    .line 311
    int-to-float v7, v7

    .line 312
    mul-float/2addr v5, v7

    .line 313
    int-to-float v7, v9

    .line 314
    mul-float/2addr v7, v6

    .line 315
    add-float/2addr v7, v5

    .line 316
    float-to-int v5, v7

    .line 317
    add-int/2addr v0, v8

    .line 318
    iput v0, v2, Landroidx/constraintlayout/core/state/v;->d:I

    .line 320
    add-int/2addr v1, v5

    .line 321
    iput v1, v2, Landroidx/constraintlayout/core/state/v;->e:I

    .line 323
    iget v0, v3, Landroidx/constraintlayout/core/state/v;->f:F

    .line 325
    iget v1, v4, Landroidx/constraintlayout/core/state/v;->f:F

    .line 327
    const/high16 v5, 0x3f000000    # 0.5f

    .line 329
    invoke-static {v0, v1, v5, v6}, Landroidx/constraintlayout/core/state/v;->o(FFFF)F

    .line 332
    move-result v0

    .line 333
    iput v0, v2, Landroidx/constraintlayout/core/state/v;->f:F

    .line 335
    iget v0, v3, Landroidx/constraintlayout/core/state/v;->g:F

    .line 337
    iget v1, v4, Landroidx/constraintlayout/core/state/v;->g:F

    .line 339
    invoke-static {v0, v1, v5, v6}, Landroidx/constraintlayout/core/state/v;->o(FFFF)F

    .line 342
    move-result v0

    .line 343
    iput v0, v2, Landroidx/constraintlayout/core/state/v;->g:F

    .line 345
    iget v0, v3, Landroidx/constraintlayout/core/state/v;->h:F

    .line 347
    iget v1, v4, Landroidx/constraintlayout/core/state/v;->h:F

    .line 349
    const/4 v5, 0x0

    .line 350
    invoke-static {v0, v1, v5, v6}, Landroidx/constraintlayout/core/state/v;->o(FFFF)F

    .line 353
    move-result v0

    .line 354
    iput v0, v2, Landroidx/constraintlayout/core/state/v;->h:F

    .line 356
    iget v0, v3, Landroidx/constraintlayout/core/state/v;->i:F

    .line 358
    iget v1, v4, Landroidx/constraintlayout/core/state/v;->i:F

    .line 360
    invoke-static {v0, v1, v5, v6}, Landroidx/constraintlayout/core/state/v;->o(FFFF)F

    .line 363
    move-result v0

    .line 364
    iput v0, v2, Landroidx/constraintlayout/core/state/v;->i:F

    .line 366
    iget v0, v3, Landroidx/constraintlayout/core/state/v;->j:F

    .line 368
    iget v1, v4, Landroidx/constraintlayout/core/state/v;->j:F

    .line 370
    invoke-static {v0, v1, v5, v6}, Landroidx/constraintlayout/core/state/v;->o(FFFF)F

    .line 373
    move-result v0

    .line 374
    iput v0, v2, Landroidx/constraintlayout/core/state/v;->j:F

    .line 376
    iget v0, v3, Landroidx/constraintlayout/core/state/v;->n:F

    .line 378
    iget v1, v4, Landroidx/constraintlayout/core/state/v;->n:F

    .line 380
    move/from16 v5, v18

    .line 382
    invoke-static {v0, v1, v5, v6}, Landroidx/constraintlayout/core/state/v;->o(FFFF)F

    .line 385
    move-result v0

    .line 386
    iput v0, v2, Landroidx/constraintlayout/core/state/v;->n:F

    .line 388
    iget v0, v3, Landroidx/constraintlayout/core/state/v;->o:F

    .line 390
    iget v1, v4, Landroidx/constraintlayout/core/state/v;->o:F

    .line 392
    invoke-static {v0, v1, v5, v6}, Landroidx/constraintlayout/core/state/v;->o(FFFF)F

    .line 395
    move-result v0

    .line 396
    iput v0, v2, Landroidx/constraintlayout/core/state/v;->o:F

    .line 398
    iget v0, v3, Landroidx/constraintlayout/core/state/v;->k:F

    .line 400
    iget v1, v4, Landroidx/constraintlayout/core/state/v;->k:F

    .line 402
    const/4 v5, 0x0

    .line 403
    invoke-static {v0, v1, v5, v6}, Landroidx/constraintlayout/core/state/v;->o(FFFF)F

    .line 406
    move-result v0

    .line 407
    iput v0, v2, Landroidx/constraintlayout/core/state/v;->k:F

    .line 409
    iget v0, v3, Landroidx/constraintlayout/core/state/v;->l:F

    .line 411
    iget v1, v4, Landroidx/constraintlayout/core/state/v;->l:F

    .line 413
    invoke-static {v0, v1, v5, v6}, Landroidx/constraintlayout/core/state/v;->o(FFFF)F

    .line 416
    move-result v0

    .line 417
    iput v0, v2, Landroidx/constraintlayout/core/state/v;->l:F

    .line 419
    iget v0, v3, Landroidx/constraintlayout/core/state/v;->m:F

    .line 421
    iget v1, v4, Landroidx/constraintlayout/core/state/v;->m:F

    .line 423
    invoke-static {v0, v1, v5, v6}, Landroidx/constraintlayout/core/state/v;->o(FFFF)F

    .line 426
    move-result v0

    .line 427
    iput v0, v2, Landroidx/constraintlayout/core/state/v;->m:F

    .line 429
    const/high16 v5, 0x3f800000    # 1.0f

    .line 431
    invoke-static {v10, v11, v5, v6}, Landroidx/constraintlayout/core/state/v;->o(FFFF)F

    .line 434
    move-result v0

    .line 435
    iput v0, v2, Landroidx/constraintlayout/core/state/v;->p:F

    .line 437
    iget-object v0, v4, Landroidx/constraintlayout/core/state/v;->s:Ljava/util/HashMap;

    .line 439
    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 442
    move-result-object v0

    .line 443
    iget-object v1, v2, Landroidx/constraintlayout/core/state/v;->s:Ljava/util/HashMap;

    .line 445
    invoke-virtual {v1}, Ljava/util/HashMap;->clear()V

    .line 448
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 451
    move-result-object v0

    .line 452
    :goto_9
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 455
    move-result v1

    .line 456
    if-eqz v1, :cond_e

    .line 458
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 461
    move-result-object v1

    .line 462
    check-cast v1, Ljava/lang/String;

    .line 464
    iget-object v5, v3, Landroidx/constraintlayout/core/state/v;->s:Ljava/util/HashMap;

    .line 466
    invoke-virtual {v5, v1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 469
    move-result v5

    .line 470
    if-eqz v5, :cond_c

    .line 472
    iget-object v5, v3, Landroidx/constraintlayout/core/state/v;->s:Ljava/util/HashMap;

    .line 474
    invoke-virtual {v5, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 477
    move-result-object v5

    .line 478
    check-cast v5, Landroidx/constraintlayout/core/motion/b;

    .line 480
    iget-object v7, v4, Landroidx/constraintlayout/core/state/v;->s:Ljava/util/HashMap;

    .line 482
    invoke-virtual {v7, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 485
    move-result-object v7

    .line 486
    check-cast v7, Landroidx/constraintlayout/core/motion/b;

    .line 488
    new-instance v8, Landroidx/constraintlayout/core/motion/b;

    .line 490
    invoke-direct {v8, v5}, Landroidx/constraintlayout/core/motion/b;-><init>(Landroidx/constraintlayout/core/motion/b;)V

    .line 493
    iget-object v9, v2, Landroidx/constraintlayout/core/state/v;->s:Ljava/util/HashMap;

    .line 495
    invoke-virtual {v9, v1, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 498
    invoke-virtual {v5}, Landroidx/constraintlayout/core/motion/b;->r()I

    .line 501
    move-result v1

    .line 502
    const/4 v9, 0x1

    .line 503
    if-ne v1, v9, :cond_d

    .line 505
    invoke-virtual {v5}, Landroidx/constraintlayout/core/motion/b;->n()F

    .line 508
    move-result v1

    .line 509
    invoke-virtual {v7}, Landroidx/constraintlayout/core/motion/b;->n()F

    .line 512
    move-result v5

    .line 513
    const/4 v7, 0x0

    .line 514
    invoke-static {v1, v5, v7, v6}, Landroidx/constraintlayout/core/state/v;->o(FFFF)F

    .line 517
    move-result v1

    .line 518
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 521
    move-result-object v1

    .line 522
    invoke-virtual {v8, v1}, Landroidx/constraintlayout/core/motion/b;->y(Ljava/lang/Object;)V

    .line 525
    :cond_c
    const/4 v12, 0x0

    .line 526
    goto :goto_9

    .line 527
    :cond_d
    invoke-virtual {v5}, Landroidx/constraintlayout/core/motion/b;->r()I

    .line 530
    move-result v1

    .line 531
    new-array v9, v1, [F

    .line 533
    new-array v10, v1, [F

    .line 535
    invoke-virtual {v5, v9}, Landroidx/constraintlayout/core/motion/b;->o([F)V

    .line 538
    invoke-virtual {v7, v10}, Landroidx/constraintlayout/core/motion/b;->o([F)V

    .line 541
    move/from16 v5, v19

    .line 543
    :goto_a
    if-ge v5, v1, :cond_c

    .line 545
    aget v7, v9, v5

    .line 547
    aget v11, v10, v5

    .line 549
    const/4 v12, 0x0

    .line 550
    invoke-static {v7, v11, v12, v6}, Landroidx/constraintlayout/core/state/v;->o(FFFF)F

    .line 553
    move-result v7

    .line 554
    aput v7, v9, v5

    .line 556
    invoke-virtual {v8, v9}, Landroidx/constraintlayout/core/motion/b;->z([F)V

    .line 559
    add-int/lit8 v5, v5, 0x1

    .line 561
    goto :goto_a

    .line 562
    :cond_e
    return-void
.end method

.method private w(Ljava/lang/StringBuilder;Landroidx/constraintlayout/core/widgets/d$a;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/v;->a:Landroidx/constraintlayout/core/widgets/e;

    .line 3
    invoke-virtual {v0, p2}, Landroidx/constraintlayout/core/widgets/e;->r(Landroidx/constraintlayout/core/widgets/d$a;)Landroidx/constraintlayout/core/widgets/d;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_2

    .line 9
    iget-object v1, v0, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 11
    if-nez v1, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const-string v1, "Anchor"

    .line 16
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    invoke-virtual {p2}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 22
    move-result-object p2

    .line 23
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    const-string p2, ": [\'"

    .line 28
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    iget-object p2, v0, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 33
    invoke-virtual {p2}, Landroidx/constraintlayout/core/widgets/d;->i()Landroidx/constraintlayout/core/widgets/e;

    .line 36
    move-result-object p2

    .line 37
    iget-object p2, p2, Landroidx/constraintlayout/core/widgets/e;->o:Ljava/lang/String;

    .line 39
    if-nez p2, :cond_1

    .line 41
    const-string p2, "#PARENT"

    .line 43
    :cond_1
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    const-string p2, "\', \'"

    .line 48
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    iget-object v1, v0, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 53
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/d;->l()Landroidx/constraintlayout/core/widgets/d$a;

    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {v1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 60
    move-result-object v1

    .line 61
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    iget p2, v0, Landroidx/constraintlayout/core/widgets/d;->g:I

    .line 69
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 72
    const-string p2, "\'],\n"

    .line 74
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    :cond_2
    :goto_0
    return-void
.end method


# virtual methods
.method public A(Ljava/lang/String;IZ)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/v;->s:Ljava/util/HashMap;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object p2, p0, Landroidx/constraintlayout/core/state/v;->s:Ljava/util/HashMap;

    .line 11
    invoke-virtual {p2, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Landroidx/constraintlayout/core/motion/b;

    .line 17
    invoke-virtual {p1, p3}, Landroidx/constraintlayout/core/motion/b;->t(Z)V

    .line 20
    return-void

    .line 21
    :cond_0
    iget-object v0, p0, Landroidx/constraintlayout/core/state/v;->s:Ljava/util/HashMap;

    .line 23
    new-instance v1, Landroidx/constraintlayout/core/motion/b;

    .line 25
    invoke-direct {v1, p1, p2, p3}, Landroidx/constraintlayout/core/motion/b;-><init>(Ljava/lang/String;IZ)V

    .line 28
    invoke-virtual {v0, p1, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    return-void
.end method

.method public B(Landroidx/constraintlayout/core/motion/a;[F)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method C(Landroidx/constraintlayout/core/motion/utils/u;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/state/v;->u:Landroidx/constraintlayout/core/motion/utils/u;

    .line 3
    return-void
.end method

.method public D(Ljava/lang/String;Landroidx/constraintlayout/core/parser/e;)Z
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/constraintlayout/core/parser/CLParsingException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    const/4 v2, -0x1

    .line 7
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 10
    move-result v3

    .line 11
    sparse-switch v3, :sswitch_data_0

    .line 14
    goto/16 :goto_0

    .line 16
    :sswitch_0
    const-string v3, "interpolatedPos"

    .line 18
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    move-result p1

    .line 22
    if-nez p1, :cond_0

    .line 24
    goto/16 :goto_0

    .line 26
    :cond_0
    const/16 v2, 0x11

    .line 28
    goto/16 :goto_0

    .line 30
    :sswitch_1
    const-string v3, "right"

    .line 32
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 35
    move-result p1

    .line 36
    if-nez p1, :cond_1

    .line 38
    goto/16 :goto_0

    .line 40
    :cond_1
    const/16 v2, 0x10

    .line 42
    goto/16 :goto_0

    .line 44
    :sswitch_2
    const-string v3, "alpha"

    .line 46
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    move-result p1

    .line 50
    if-nez p1, :cond_2

    .line 52
    goto/16 :goto_0

    .line 54
    :cond_2
    const/16 v2, 0xf

    .line 56
    goto/16 :goto_0

    .line 58
    :sswitch_3
    const-string v3, "left"

    .line 60
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 63
    move-result p1

    .line 64
    if-nez p1, :cond_3

    .line 66
    goto/16 :goto_0

    .line 68
    :cond_3
    const/16 v2, 0xe

    .line 70
    goto/16 :goto_0

    .line 72
    :sswitch_4
    const-string v3, "top"

    .line 74
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 77
    move-result p1

    .line 78
    if-nez p1, :cond_4

    .line 80
    goto/16 :goto_0

    .line 82
    :cond_4
    const/16 v2, 0xd

    .line 84
    goto/16 :goto_0

    .line 86
    :sswitch_5
    const-string v3, "scaleY"

    .line 88
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 91
    move-result p1

    .line 92
    if-nez p1, :cond_5

    .line 94
    goto/16 :goto_0

    .line 96
    :cond_5
    const/16 v2, 0xc

    .line 98
    goto/16 :goto_0

    .line 100
    :sswitch_6
    const-string v3, "scaleX"

    .line 102
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 105
    move-result p1

    .line 106
    if-nez p1, :cond_6

    .line 108
    goto/16 :goto_0

    .line 110
    :cond_6
    const/16 v2, 0xb

    .line 112
    goto/16 :goto_0

    .line 114
    :sswitch_7
    const-string v3, "pivotY"

    .line 116
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 119
    move-result p1

    .line 120
    if-nez p1, :cond_7

    .line 122
    goto/16 :goto_0

    .line 124
    :cond_7
    const/16 v2, 0xa

    .line 126
    goto/16 :goto_0

    .line 128
    :sswitch_8
    const-string v3, "pivotX"

    .line 130
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 133
    move-result p1

    .line 134
    if-nez p1, :cond_8

    .line 136
    goto/16 :goto_0

    .line 138
    :cond_8
    const/16 v2, 0x9

    .line 140
    goto/16 :goto_0

    .line 142
    :sswitch_9
    const-string v3, "translationZ"

    .line 144
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 147
    move-result p1

    .line 148
    if-nez p1, :cond_9

    .line 150
    goto/16 :goto_0

    .line 152
    :cond_9
    const/16 v2, 0x8

    .line 154
    goto/16 :goto_0

    .line 156
    :sswitch_a
    const-string v3, "translationY"

    .line 158
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 161
    move-result p1

    .line 162
    if-nez p1, :cond_a

    .line 164
    goto :goto_0

    .line 165
    :cond_a
    const/4 v2, 0x7

    .line 166
    goto :goto_0

    .line 167
    :sswitch_b
    const-string v3, "translationX"

    .line 169
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 172
    move-result p1

    .line 173
    if-nez p1, :cond_b

    .line 175
    goto :goto_0

    .line 176
    :cond_b
    const/4 v2, 0x6

    .line 177
    goto :goto_0

    .line 178
    :sswitch_c
    const-string v3, "rotationZ"

    .line 180
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 183
    move-result p1

    .line 184
    if-nez p1, :cond_c

    .line 186
    goto :goto_0

    .line 187
    :cond_c
    const/4 v2, 0x5

    .line 188
    goto :goto_0

    .line 189
    :sswitch_d
    const-string v3, "rotationY"

    .line 191
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 194
    move-result p1

    .line 195
    if-nez p1, :cond_d

    .line 197
    goto :goto_0

    .line 198
    :cond_d
    const/4 v2, 0x4

    .line 199
    goto :goto_0

    .line 200
    :sswitch_e
    const-string v3, "rotationX"

    .line 202
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 205
    move-result p1

    .line 206
    if-nez p1, :cond_e

    .line 208
    goto :goto_0

    .line 209
    :cond_e
    const/4 v2, 0x3

    .line 210
    goto :goto_0

    .line 211
    :sswitch_f
    const-string v3, "custom"

    .line 213
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 216
    move-result p1

    .line 217
    if-nez p1, :cond_f

    .line 219
    goto :goto_0

    .line 220
    :cond_f
    const/4 v2, 0x2

    .line 221
    goto :goto_0

    .line 222
    :sswitch_10
    const-string v3, "bottom"

    .line 224
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 227
    move-result p1

    .line 228
    if-nez p1, :cond_10

    .line 230
    goto :goto_0

    .line 231
    :cond_10
    move v2, v0

    .line 232
    goto :goto_0

    .line 233
    :sswitch_11
    const-string v3, "phone_orientation"

    .line 235
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 238
    move-result p1

    .line 239
    if-nez p1, :cond_11

    .line 241
    goto :goto_0

    .line 242
    :cond_11
    move v2, v1

    .line 243
    :goto_0
    packed-switch v2, :pswitch_data_0

    .line 246
    return v1

    .line 247
    :pswitch_0
    invoke-virtual {p2}, Landroidx/constraintlayout/core/parser/e;->l()F

    .line 250
    move-result p1

    .line 251
    iput p1, p0, Landroidx/constraintlayout/core/state/v;->q:F

    .line 253
    goto/16 :goto_1

    .line 255
    :pswitch_1
    invoke-virtual {p2}, Landroidx/constraintlayout/core/parser/e;->m()I

    .line 258
    move-result p1

    .line 259
    iput p1, p0, Landroidx/constraintlayout/core/state/v;->d:I

    .line 261
    goto/16 :goto_1

    .line 263
    :pswitch_2
    invoke-virtual {p2}, Landroidx/constraintlayout/core/parser/e;->l()F

    .line 266
    move-result p1

    .line 267
    iput p1, p0, Landroidx/constraintlayout/core/state/v;->p:F

    .line 269
    goto/16 :goto_1

    .line 271
    :pswitch_3
    invoke-virtual {p2}, Landroidx/constraintlayout/core/parser/e;->m()I

    .line 274
    move-result p1

    .line 275
    iput p1, p0, Landroidx/constraintlayout/core/state/v;->b:I

    .line 277
    goto :goto_1

    .line 278
    :pswitch_4
    invoke-virtual {p2}, Landroidx/constraintlayout/core/parser/e;->m()I

    .line 281
    move-result p1

    .line 282
    iput p1, p0, Landroidx/constraintlayout/core/state/v;->c:I

    .line 284
    goto :goto_1

    .line 285
    :pswitch_5
    invoke-virtual {p2}, Landroidx/constraintlayout/core/parser/e;->l()F

    .line 288
    move-result p1

    .line 289
    iput p1, p0, Landroidx/constraintlayout/core/state/v;->o:F

    .line 291
    goto :goto_1

    .line 292
    :pswitch_6
    invoke-virtual {p2}, Landroidx/constraintlayout/core/parser/e;->l()F

    .line 295
    move-result p1

    .line 296
    iput p1, p0, Landroidx/constraintlayout/core/state/v;->n:F

    .line 298
    goto :goto_1

    .line 299
    :pswitch_7
    invoke-virtual {p2}, Landroidx/constraintlayout/core/parser/e;->l()F

    .line 302
    move-result p1

    .line 303
    iput p1, p0, Landroidx/constraintlayout/core/state/v;->g:F

    .line 305
    goto :goto_1

    .line 306
    :pswitch_8
    invoke-virtual {p2}, Landroidx/constraintlayout/core/parser/e;->l()F

    .line 309
    move-result p1

    .line 310
    iput p1, p0, Landroidx/constraintlayout/core/state/v;->f:F

    .line 312
    goto :goto_1

    .line 313
    :pswitch_9
    invoke-virtual {p2}, Landroidx/constraintlayout/core/parser/e;->l()F

    .line 316
    move-result p1

    .line 317
    iput p1, p0, Landroidx/constraintlayout/core/state/v;->m:F

    .line 319
    goto :goto_1

    .line 320
    :pswitch_a
    invoke-virtual {p2}, Landroidx/constraintlayout/core/parser/e;->l()F

    .line 323
    move-result p1

    .line 324
    iput p1, p0, Landroidx/constraintlayout/core/state/v;->l:F

    .line 326
    goto :goto_1

    .line 327
    :pswitch_b
    invoke-virtual {p2}, Landroidx/constraintlayout/core/parser/e;->l()F

    .line 330
    move-result p1

    .line 331
    iput p1, p0, Landroidx/constraintlayout/core/state/v;->k:F

    .line 333
    goto :goto_1

    .line 334
    :pswitch_c
    invoke-virtual {p2}, Landroidx/constraintlayout/core/parser/e;->l()F

    .line 337
    move-result p1

    .line 338
    iput p1, p0, Landroidx/constraintlayout/core/state/v;->j:F

    .line 340
    goto :goto_1

    .line 341
    :pswitch_d
    invoke-virtual {p2}, Landroidx/constraintlayout/core/parser/e;->l()F

    .line 344
    move-result p1

    .line 345
    iput p1, p0, Landroidx/constraintlayout/core/state/v;->i:F

    .line 347
    goto :goto_1

    .line 348
    :pswitch_e
    invoke-virtual {p2}, Landroidx/constraintlayout/core/parser/e;->l()F

    .line 351
    move-result p1

    .line 352
    iput p1, p0, Landroidx/constraintlayout/core/state/v;->h:F

    .line 354
    goto :goto_1

    .line 355
    :pswitch_f
    invoke-virtual {p0, p2}, Landroidx/constraintlayout/core/state/v;->s(Landroidx/constraintlayout/core/parser/e;)V

    .line 358
    goto :goto_1

    .line 359
    :pswitch_10
    invoke-virtual {p2}, Landroidx/constraintlayout/core/parser/e;->m()I

    .line 362
    move-result p1

    .line 363
    iput p1, p0, Landroidx/constraintlayout/core/state/v;->e:I

    .line 365
    goto :goto_1

    .line 366
    :pswitch_11
    invoke-virtual {p2}, Landroidx/constraintlayout/core/parser/e;->l()F

    .line 369
    move-result p1

    .line 370
    sput p1, Landroidx/constraintlayout/core/state/v;->v:F

    .line 372
    :goto_1
    return v0

    .line 11
    :sswitch_data_0
    .sparse-switch
        -0x702c2381 -> :sswitch_11
        -0x527265d5 -> :sswitch_10
        -0x5069748f -> :sswitch_f
        -0x4a771f66 -> :sswitch_e
        -0x4a771f65 -> :sswitch_d
        -0x4a771f64 -> :sswitch_c
        -0x490b9c39 -> :sswitch_b
        -0x490b9c38 -> :sswitch_a
        -0x490b9c37 -> :sswitch_9
        -0x3ae243aa -> :sswitch_8
        -0x3ae243a9 -> :sswitch_7
        -0x3621dfb2 -> :sswitch_6
        -0x3621dfb1 -> :sswitch_5
        0x1c155 -> :sswitch_4
        0x32a007 -> :sswitch_3
        0x589b15e -> :sswitch_2
        0x677c21c -> :sswitch_1
        0x26511fd1 -> :sswitch_0
    .end sparse-switch

    .line 243
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public E()Landroidx/constraintlayout/core/state/v;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/v;->a:Landroidx/constraintlayout/core/widgets/e;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->L()I

    .line 8
    move-result v0

    .line 9
    iput v0, p0, Landroidx/constraintlayout/core/state/v;->b:I

    .line 11
    iget-object v0, p0, Landroidx/constraintlayout/core/state/v;->a:Landroidx/constraintlayout/core/widgets/e;

    .line 13
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->e0()I

    .line 16
    move-result v0

    .line 17
    iput v0, p0, Landroidx/constraintlayout/core/state/v;->c:I

    .line 19
    iget-object v0, p0, Landroidx/constraintlayout/core/state/v;->a:Landroidx/constraintlayout/core/widgets/e;

    .line 21
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->X()I

    .line 24
    move-result v0

    .line 25
    iput v0, p0, Landroidx/constraintlayout/core/state/v;->d:I

    .line 27
    iget-object v0, p0, Landroidx/constraintlayout/core/state/v;->a:Landroidx/constraintlayout/core/widgets/e;

    .line 29
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->v()I

    .line 32
    move-result v0

    .line 33
    iput v0, p0, Landroidx/constraintlayout/core/state/v;->e:I

    .line 35
    iget-object v0, p0, Landroidx/constraintlayout/core/state/v;->a:Landroidx/constraintlayout/core/widgets/e;

    .line 37
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/e;->n:Landroidx/constraintlayout/core/state/v;

    .line 39
    invoke-virtual {p0, v0}, Landroidx/constraintlayout/core/state/v;->G(Landroidx/constraintlayout/core/state/v;)V

    .line 42
    :cond_0
    return-object p0
.end method

.method public F(Landroidx/constraintlayout/core/widgets/e;)Landroidx/constraintlayout/core/state/v;
    .locals 0

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    return-object p0

    .line 4
    :cond_0
    iput-object p1, p0, Landroidx/constraintlayout/core/state/v;->a:Landroidx/constraintlayout/core/widgets/e;

    .line 6
    invoke-virtual {p0}, Landroidx/constraintlayout/core/state/v;->E()Landroidx/constraintlayout/core/state/v;

    .line 9
    return-object p0
.end method

.method public G(Landroidx/constraintlayout/core/state/v;)V
    .locals 3

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    goto :goto_1

    .line 4
    :cond_0
    iget v0, p1, Landroidx/constraintlayout/core/state/v;->f:F

    .line 6
    iput v0, p0, Landroidx/constraintlayout/core/state/v;->f:F

    .line 8
    iget v0, p1, Landroidx/constraintlayout/core/state/v;->g:F

    .line 10
    iput v0, p0, Landroidx/constraintlayout/core/state/v;->g:F

    .line 12
    iget v0, p1, Landroidx/constraintlayout/core/state/v;->h:F

    .line 14
    iput v0, p0, Landroidx/constraintlayout/core/state/v;->h:F

    .line 16
    iget v0, p1, Landroidx/constraintlayout/core/state/v;->i:F

    .line 18
    iput v0, p0, Landroidx/constraintlayout/core/state/v;->i:F

    .line 20
    iget v0, p1, Landroidx/constraintlayout/core/state/v;->j:F

    .line 22
    iput v0, p0, Landroidx/constraintlayout/core/state/v;->j:F

    .line 24
    iget v0, p1, Landroidx/constraintlayout/core/state/v;->k:F

    .line 26
    iput v0, p0, Landroidx/constraintlayout/core/state/v;->k:F

    .line 28
    iget v0, p1, Landroidx/constraintlayout/core/state/v;->l:F

    .line 30
    iput v0, p0, Landroidx/constraintlayout/core/state/v;->l:F

    .line 32
    iget v0, p1, Landroidx/constraintlayout/core/state/v;->m:F

    .line 34
    iput v0, p0, Landroidx/constraintlayout/core/state/v;->m:F

    .line 36
    iget v0, p1, Landroidx/constraintlayout/core/state/v;->n:F

    .line 38
    iput v0, p0, Landroidx/constraintlayout/core/state/v;->n:F

    .line 40
    iget v0, p1, Landroidx/constraintlayout/core/state/v;->o:F

    .line 42
    iput v0, p0, Landroidx/constraintlayout/core/state/v;->o:F

    .line 44
    iget v0, p1, Landroidx/constraintlayout/core/state/v;->p:F

    .line 46
    iput v0, p0, Landroidx/constraintlayout/core/state/v;->p:F

    .line 48
    iget v0, p1, Landroidx/constraintlayout/core/state/v;->r:I

    .line 50
    iput v0, p0, Landroidx/constraintlayout/core/state/v;->r:I

    .line 52
    iget-object v0, p1, Landroidx/constraintlayout/core/state/v;->u:Landroidx/constraintlayout/core/motion/utils/u;

    .line 54
    invoke-virtual {p0, v0}, Landroidx/constraintlayout/core/state/v;->C(Landroidx/constraintlayout/core/motion/utils/u;)V

    .line 57
    iget-object v0, p0, Landroidx/constraintlayout/core/state/v;->s:Ljava/util/HashMap;

    .line 59
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 62
    iget-object p1, p1, Landroidx/constraintlayout/core/state/v;->s:Ljava/util/HashMap;

    .line 64
    invoke-virtual {p1}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 67
    move-result-object p1

    .line 68
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 71
    move-result-object p1

    .line 72
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 75
    move-result v0

    .line 76
    if-eqz v0, :cond_1

    .line 78
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 81
    move-result-object v0

    .line 82
    check-cast v0, Landroidx/constraintlayout/core/motion/b;

    .line 84
    iget-object v1, p0, Landroidx/constraintlayout/core/state/v;->s:Ljava/util/HashMap;

    .line 86
    invoke-virtual {v0}, Landroidx/constraintlayout/core/motion/b;->k()Ljava/lang/String;

    .line 89
    move-result-object v2

    .line 90
    invoke-virtual {v0}, Landroidx/constraintlayout/core/motion/b;->d()Landroidx/constraintlayout/core/motion/b;

    .line 93
    move-result-object v0

    .line 94
    invoke-virtual {v1, v2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 97
    goto :goto_0

    .line 98
    :cond_1
    :goto_1
    return-void
.end method

.method public H()I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/state/v;->d:I

    .line 3
    iget v1, p0, Landroidx/constraintlayout/core/state/v;->b:I

    .line 5
    sub-int/2addr v0, v1

    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public c(Ljava/lang/String;I)V
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x386

    .line 3
    invoke-virtual {p0, p1, v0, p2}, Landroidx/constraintlayout/core/state/v;->y(Ljava/lang/String;II)V

    .line 6
    return-void
.end method

.method public d(Ljava/lang/String;F)V
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x385

    .line 3
    invoke-virtual {p0, p1, v0, p2}, Landroidx/constraintlayout/core/state/v;->x(Ljava/lang/String;IF)V

    .line 6
    return-void
.end method

.method public e()F
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/state/v;->b:I

    .line 3
    int-to-float v1, v0

    .line 4
    iget v2, p0, Landroidx/constraintlayout/core/state/v;->d:I

    .line 6
    sub-int/2addr v2, v0

    .line 7
    int-to-float v0, v2

    .line 8
    const/high16 v2, 0x40000000    # 2.0f

    .line 10
    div-float/2addr v0, v2

    .line 11
    add-float/2addr v0, v1

    .line 12
    return v0
.end method

.method public f()F
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/state/v;->c:I

    .line 3
    int-to-float v1, v0

    .line 4
    iget v2, p0, Landroidx/constraintlayout/core/state/v;->e:I

    .line 6
    sub-int/2addr v2, v0

    .line 7
    int-to-float v0, v2

    .line 8
    const/high16 v2, 0x40000000    # 2.0f

    .line 10
    div-float/2addr v0, v2

    .line 11
    add-float/2addr v0, v1

    .line 12
    return v0
.end method

.method public g(Ljava/lang/String;)Z
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/v;->s:Ljava/util/HashMap;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public h(Ljava/lang/String;)Landroidx/constraintlayout/core/motion/b;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/v;->s:Ljava/util/HashMap;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroidx/constraintlayout/core/motion/b;

    .line 9
    return-object p1
.end method

.method public i()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/v;->s:Ljava/util/HashMap;

    .line 3
    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public j(Ljava/lang/String;)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/v;->s:Ljava/util/HashMap;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/constraintlayout/core/state/v;->s:Ljava/util/HashMap;

    .line 11
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Landroidx/constraintlayout/core/motion/b;

    .line 17
    invoke-virtual {p1}, Landroidx/constraintlayout/core/motion/b;->g()I

    .line 20
    move-result p1

    .line 21
    return p1

    .line 22
    :cond_0
    const/16 p1, -0x5578

    .line 24
    return p1
.end method

.method public k(Ljava/lang/String;)F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/v;->s:Ljava/util/HashMap;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/constraintlayout/core/state/v;->s:Ljava/util/HashMap;

    .line 11
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Landroidx/constraintlayout/core/motion/b;

    .line 17
    invoke-virtual {p1}, Landroidx/constraintlayout/core/motion/b;->h()F

    .line 20
    move-result p1

    .line 21
    return p1

    .line 22
    :cond_0
    const/high16 p1, 0x7fc00000    # Float.NaN

    .line 24
    return p1
.end method

.method public l()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/v;->a:Landroidx/constraintlayout/core/widgets/e;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const-string v0, "unknown"

    .line 7
    return-object v0

    .line 8
    :cond_0
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/e;->o:Ljava/lang/String;

    .line 10
    return-object v0
.end method

.method public m()Landroidx/constraintlayout/core/motion/utils/u;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/v;->u:Landroidx/constraintlayout/core/motion/utils/u;

    .line 3
    return-object v0
.end method

.method public n()I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/state/v;->e:I

    .line 3
    iget v1, p0, Landroidx/constraintlayout/core/state/v;->c:I

    .line 5
    sub-int/2addr v0, v1

    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public q()Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/state/v;->h:F

    .line 3
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget v0, p0, Landroidx/constraintlayout/core/state/v;->i:F

    .line 11
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    iget v0, p0, Landroidx/constraintlayout/core/state/v;->j:F

    .line 19
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 25
    iget v0, p0, Landroidx/constraintlayout/core/state/v;->k:F

    .line 27
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_0

    .line 33
    iget v0, p0, Landroidx/constraintlayout/core/state/v;->l:F

    .line 35
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_0

    .line 41
    iget v0, p0, Landroidx/constraintlayout/core/state/v;->m:F

    .line 43
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_0

    .line 49
    iget v0, p0, Landroidx/constraintlayout/core/state/v;->n:F

    .line 51
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 54
    move-result v0

    .line 55
    if-eqz v0, :cond_0

    .line 57
    iget v0, p0, Landroidx/constraintlayout/core/state/v;->o:F

    .line 59
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 62
    move-result v0

    .line 63
    if-eqz v0, :cond_0

    .line 65
    iget v0, p0, Landroidx/constraintlayout/core/state/v;->p:F

    .line 67
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 70
    move-result v0

    .line 71
    if-eqz v0, :cond_0

    .line 73
    const/4 v0, 0x1

    .line 74
    return v0

    .line 75
    :cond_0
    const/4 v0, 0x0

    .line 76
    return v0
.end method

.method r(Ljava/lang/String;)V
    .locals 4

    .prologue
    .line 1
    new-instance v0, Ljava/lang/Throwable;

    .line 3
    invoke-direct {v0}, Ljava/lang/Throwable;-><init>()V

    .line 6
    invoke-virtual {v0}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x1

    .line 11
    aget-object v0, v0, v1

    .line 13
    new-instance v1, Ljava/lang/StringBuilder;

    .line 15
    const-string v2, ".("

    .line 17
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 20
    invoke-virtual {v0}, Ljava/lang/StackTraceElement;->getFileName()Ljava/lang/String;

    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    const-string v2, ":"

    .line 29
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    invoke-virtual {v0}, Ljava/lang/StackTraceElement;->getLineNumber()I

    .line 35
    move-result v2

    .line 36
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 39
    const-string v2, ") "

    .line 41
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    invoke-virtual {v0}, Ljava/lang/StackTraceElement;->getMethodName()Ljava/lang/String;

    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    move-result-object v0

    .line 55
    const-string v1, " "

    .line 57
    invoke-static {v0, v1}, Landroidx/camera/core/processing/util/e;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    move-result-object v0

    .line 61
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 64
    move-result v2

    .line 65
    rem-int/lit16 v2, v2, 0x3e8

    .line 67
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 70
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    move-result-object v0

    .line 74
    iget-object v2, p0, Landroidx/constraintlayout/core/state/v;->a:Landroidx/constraintlayout/core/widgets/e;

    .line 76
    if-eqz v2, :cond_0

    .line 78
    const-string v2, "/"

    .line 80
    invoke-static {v0, v2}, Landroidx/camera/core/processing/util/e;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    move-result-object v0

    .line 84
    iget-object v2, p0, Landroidx/constraintlayout/core/state/v;->a:Landroidx/constraintlayout/core/widgets/e;

    .line 86
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 89
    move-result v2

    .line 90
    rem-int/lit16 v2, v2, 0x3e8

    .line 92
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 95
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 98
    move-result-object v0

    .line 99
    goto :goto_0

    .line 100
    :cond_0
    const-string v2, "/NULL"

    .line 102
    invoke-static {v0, v2}, Landroidx/camera/core/k;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 105
    move-result-object v0

    .line 106
    :goto_0
    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 108
    new-instance v3, Ljava/lang/StringBuilder;

    .line 110
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 113
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 122
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 125
    move-result-object p1

    .line 126
    invoke-virtual {v2, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 129
    return-void
.end method

.method s(Landroidx/constraintlayout/core/parser/e;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/constraintlayout/core/parser/CLParsingException;
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Landroidx/constraintlayout/core/parser/h;

    .line 3
    invoke-virtual {p1}, Landroidx/constraintlayout/core/parser/c;->size()I

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    :goto_0
    if-ge v1, v0, :cond_2

    .line 10
    invoke-virtual {p1, v1}, Landroidx/constraintlayout/core/parser/c;->U(I)Landroidx/constraintlayout/core/parser/e;

    .line 13
    move-result-object v2

    .line 14
    check-cast v2, Landroidx/constraintlayout/core/parser/f;

    .line 16
    invoke-virtual {v2}, Landroidx/constraintlayout/core/parser/f;->D0()Landroidx/constraintlayout/core/parser/e;

    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v2}, Landroidx/constraintlayout/core/parser/e;->e()Ljava/lang/String;

    .line 23
    move-result-object v3

    .line 24
    const-string v4, "#[0-9a-fA-F]+"

    .line 26
    invoke-virtual {v3, v4}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    .line 29
    move-result v4

    .line 30
    if-eqz v4, :cond_0

    .line 32
    const/4 v2, 0x1

    .line 33
    invoke-virtual {v3, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 36
    move-result-object v2

    .line 37
    const/16 v3, 0x10

    .line 39
    invoke-static {v2, v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 42
    move-result v2

    .line 43
    iget-object v3, p0, Landroidx/constraintlayout/core/state/v;->t:Ljava/lang/String;

    .line 45
    const/16 v4, 0x386

    .line 47
    invoke-virtual {p0, v3, v4, v2}, Landroidx/constraintlayout/core/state/v;->y(Ljava/lang/String;II)V

    .line 50
    goto :goto_1

    .line 51
    :cond_0
    instance-of v4, v2, Landroidx/constraintlayout/core/parser/g;

    .line 53
    if-eqz v4, :cond_1

    .line 55
    iget-object v3, p0, Landroidx/constraintlayout/core/state/v;->t:Ljava/lang/String;

    .line 57
    const/16 v4, 0x385

    .line 59
    invoke-virtual {v2}, Landroidx/constraintlayout/core/parser/e;->l()F

    .line 62
    move-result v2

    .line 63
    invoke-virtual {p0, v3, v4, v2}, Landroidx/constraintlayout/core/state/v;->x(Ljava/lang/String;IF)V

    .line 66
    goto :goto_1

    .line 67
    :cond_1
    iget-object v2, p0, Landroidx/constraintlayout/core/state/v;->t:Ljava/lang/String;

    .line 69
    const/16 v4, 0x387

    .line 71
    invoke-virtual {p0, v2, v4, v3}, Landroidx/constraintlayout/core/state/v;->z(Ljava/lang/String;ILjava/lang/String;)V

    .line 74
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 76
    goto :goto_0

    .line 77
    :cond_2
    return-void
.end method

.method t()V
    .locals 6

    .prologue
    .line 1
    new-instance v0, Ljava/lang/Throwable;

    .line 3
    invoke-direct {v0}, Ljava/lang/Throwable;-><init>()V

    .line 6
    invoke-virtual {v0}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x1

    .line 11
    aget-object v0, v0, v1

    .line 13
    new-instance v1, Ljava/lang/StringBuilder;

    .line 15
    const-string v2, ".("

    .line 17
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 20
    invoke-virtual {v0}, Ljava/lang/StackTraceElement;->getFileName()Ljava/lang/String;

    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    const-string v2, ":"

    .line 29
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    invoke-virtual {v0}, Ljava/lang/StackTraceElement;->getLineNumber()I

    .line 35
    move-result v2

    .line 36
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 39
    const-string v2, ") "

    .line 41
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    invoke-virtual {v0}, Ljava/lang/StackTraceElement;->getMethodName()Ljava/lang/String;

    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    move-result-object v0

    .line 55
    const-string v1, " "

    .line 57
    invoke-static {v0, v1}, Landroidx/camera/core/processing/util/e;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    move-result-object v0

    .line 61
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 64
    move-result v2

    .line 65
    rem-int/lit16 v2, v2, 0x3e8

    .line 67
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 70
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    move-result-object v0

    .line 74
    iget-object v2, p0, Landroidx/constraintlayout/core/state/v;->a:Landroidx/constraintlayout/core/widgets/e;

    .line 76
    if-eqz v2, :cond_0

    .line 78
    const-string v2, "/"

    .line 80
    invoke-static {v0, v2}, Landroidx/camera/core/processing/util/e;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    move-result-object v0

    .line 84
    iget-object v2, p0, Landroidx/constraintlayout/core/state/v;->a:Landroidx/constraintlayout/core/widgets/e;

    .line 86
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 89
    move-result v2

    .line 90
    rem-int/lit16 v2, v2, 0x3e8

    .line 92
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 95
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 101
    move-result-object v0

    .line 102
    goto :goto_0

    .line 103
    :cond_0
    const-string v1, "/NULL "

    .line 105
    invoke-static {v0, v1}, Landroidx/camera/core/k;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 108
    move-result-object v0

    .line 109
    :goto_0
    iget-object v1, p0, Landroidx/constraintlayout/core/state/v;->s:Ljava/util/HashMap;

    .line 111
    if-eqz v1, :cond_1

    .line 113
    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 116
    move-result-object v1

    .line 117
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 120
    move-result-object v1

    .line 121
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 124
    move-result v2

    .line 125
    if-eqz v2, :cond_1

    .line 127
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 130
    move-result-object v2

    .line 131
    check-cast v2, Ljava/lang/String;

    .line 133
    sget-object v3, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 135
    invoke-static {v0}, Landroidx/compose/material3/ob;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    move-result-object v4

    .line 139
    iget-object v5, p0, Landroidx/constraintlayout/core/state/v;->s:Ljava/util/HashMap;

    .line 141
    invoke-virtual {v5, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 144
    move-result-object v2

    .line 145
    check-cast v2, Landroidx/constraintlayout/core/motion/b;

    .line 147
    invoke-virtual {v2}, Landroidx/constraintlayout/core/motion/b;->toString()Ljava/lang/String;

    .line 150
    move-result-object v2

    .line 151
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 154
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 157
    move-result-object v2

    .line 158
    invoke-virtual {v3, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 161
    goto :goto_1

    .line 162
    :cond_1
    return-void
.end method

.method public u(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Landroidx/constraintlayout/core/state/v;->v(Ljava/lang/StringBuilder;Z)Ljava/lang/StringBuilder;

    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public v(Ljava/lang/StringBuilder;Z)Ljava/lang/StringBuilder;
    .locals 6

    .prologue
    .line 1
    const-string v0, "{\n"

    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 6
    const-string v0, "left"

    .line 8
    iget v1, p0, Landroidx/constraintlayout/core/state/v;->b:I

    .line 10
    invoke-static {p1, v0, v1}, Landroidx/constraintlayout/core/state/v;->b(Ljava/lang/StringBuilder;Ljava/lang/String;I)V

    .line 13
    const-string v0, "top"

    .line 15
    iget v1, p0, Landroidx/constraintlayout/core/state/v;->c:I

    .line 17
    invoke-static {p1, v0, v1}, Landroidx/constraintlayout/core/state/v;->b(Ljava/lang/StringBuilder;Ljava/lang/String;I)V

    .line 20
    const-string v0, "right"

    .line 22
    iget v1, p0, Landroidx/constraintlayout/core/state/v;->d:I

    .line 24
    invoke-static {p1, v0, v1}, Landroidx/constraintlayout/core/state/v;->b(Ljava/lang/StringBuilder;Ljava/lang/String;I)V

    .line 27
    const-string v0, "bottom"

    .line 29
    iget v1, p0, Landroidx/constraintlayout/core/state/v;->e:I

    .line 31
    invoke-static {p1, v0, v1}, Landroidx/constraintlayout/core/state/v;->b(Ljava/lang/StringBuilder;Ljava/lang/String;I)V

    .line 34
    const-string v0, "pivotX"

    .line 36
    iget v1, p0, Landroidx/constraintlayout/core/state/v;->f:F

    .line 38
    invoke-static {p1, v0, v1}, Landroidx/constraintlayout/core/state/v;->a(Ljava/lang/StringBuilder;Ljava/lang/String;F)V

    .line 41
    const-string v0, "pivotY"

    .line 43
    iget v1, p0, Landroidx/constraintlayout/core/state/v;->g:F

    .line 45
    invoke-static {p1, v0, v1}, Landroidx/constraintlayout/core/state/v;->a(Ljava/lang/StringBuilder;Ljava/lang/String;F)V

    .line 48
    const-string v0, "rotationX"

    .line 50
    iget v1, p0, Landroidx/constraintlayout/core/state/v;->h:F

    .line 52
    invoke-static {p1, v0, v1}, Landroidx/constraintlayout/core/state/v;->a(Ljava/lang/StringBuilder;Ljava/lang/String;F)V

    .line 55
    const-string v0, "rotationY"

    .line 57
    iget v1, p0, Landroidx/constraintlayout/core/state/v;->i:F

    .line 59
    invoke-static {p1, v0, v1}, Landroidx/constraintlayout/core/state/v;->a(Ljava/lang/StringBuilder;Ljava/lang/String;F)V

    .line 62
    const-string v0, "rotationZ"

    .line 64
    iget v1, p0, Landroidx/constraintlayout/core/state/v;->j:F

    .line 66
    invoke-static {p1, v0, v1}, Landroidx/constraintlayout/core/state/v;->a(Ljava/lang/StringBuilder;Ljava/lang/String;F)V

    .line 69
    const-string v0, "translationX"

    .line 71
    iget v1, p0, Landroidx/constraintlayout/core/state/v;->k:F

    .line 73
    invoke-static {p1, v0, v1}, Landroidx/constraintlayout/core/state/v;->a(Ljava/lang/StringBuilder;Ljava/lang/String;F)V

    .line 76
    const-string v0, "translationY"

    .line 78
    iget v1, p0, Landroidx/constraintlayout/core/state/v;->l:F

    .line 80
    invoke-static {p1, v0, v1}, Landroidx/constraintlayout/core/state/v;->a(Ljava/lang/StringBuilder;Ljava/lang/String;F)V

    .line 83
    const-string v0, "translationZ"

    .line 85
    iget v1, p0, Landroidx/constraintlayout/core/state/v;->m:F

    .line 87
    invoke-static {p1, v0, v1}, Landroidx/constraintlayout/core/state/v;->a(Ljava/lang/StringBuilder;Ljava/lang/String;F)V

    .line 90
    const-string v0, "scaleX"

    .line 92
    iget v1, p0, Landroidx/constraintlayout/core/state/v;->n:F

    .line 94
    invoke-static {p1, v0, v1}, Landroidx/constraintlayout/core/state/v;->a(Ljava/lang/StringBuilder;Ljava/lang/String;F)V

    .line 97
    const-string v0, "scaleY"

    .line 99
    iget v1, p0, Landroidx/constraintlayout/core/state/v;->o:F

    .line 101
    invoke-static {p1, v0, v1}, Landroidx/constraintlayout/core/state/v;->a(Ljava/lang/StringBuilder;Ljava/lang/String;F)V

    .line 104
    const-string v0, "alpha"

    .line 106
    iget v1, p0, Landroidx/constraintlayout/core/state/v;->p:F

    .line 108
    invoke-static {p1, v0, v1}, Landroidx/constraintlayout/core/state/v;->a(Ljava/lang/StringBuilder;Ljava/lang/String;F)V

    .line 111
    const-string v0, "visibility"

    .line 113
    iget v1, p0, Landroidx/constraintlayout/core/state/v;->r:I

    .line 115
    invoke-static {p1, v0, v1}, Landroidx/constraintlayout/core/state/v;->b(Ljava/lang/StringBuilder;Ljava/lang/String;I)V

    .line 118
    const-string v0, "interpolatedPos"

    .line 120
    iget v1, p0, Landroidx/constraintlayout/core/state/v;->q:F

    .line 122
    invoke-static {p1, v0, v1}, Landroidx/constraintlayout/core/state/v;->a(Ljava/lang/StringBuilder;Ljava/lang/String;F)V

    .line 125
    iget-object v0, p0, Landroidx/constraintlayout/core/state/v;->a:Landroidx/constraintlayout/core/widgets/e;

    .line 127
    if-eqz v0, :cond_0

    .line 129
    invoke-static {}, Landroidx/constraintlayout/core/widgets/d$a;->values()[Landroidx/constraintlayout/core/widgets/d$a;

    .line 132
    move-result-object v0

    .line 133
    array-length v1, v0

    .line 134
    const/4 v2, 0x0

    .line 135
    :goto_0
    if-ge v2, v1, :cond_0

    .line 137
    aget-object v3, v0, v2

    .line 139
    invoke-direct {p0, p1, v3}, Landroidx/constraintlayout/core/state/v;->w(Ljava/lang/StringBuilder;Landroidx/constraintlayout/core/widgets/d$a;)V

    .line 142
    add-int/lit8 v2, v2, 0x1

    .line 144
    goto :goto_0

    .line 145
    :cond_0
    const-string v0, "phone_orientation"

    .line 147
    if-eqz p2, :cond_1

    .line 149
    sget v1, Landroidx/constraintlayout/core/state/v;->v:F

    .line 151
    invoke-static {p1, v0, v1}, Landroidx/constraintlayout/core/state/v;->a(Ljava/lang/StringBuilder;Ljava/lang/String;F)V

    .line 154
    :cond_1
    if-eqz p2, :cond_2

    .line 156
    sget p2, Landroidx/constraintlayout/core/state/v;->v:F

    .line 158
    invoke-static {p1, v0, p2}, Landroidx/constraintlayout/core/state/v;->a(Ljava/lang/StringBuilder;Ljava/lang/String;F)V

    .line 161
    :cond_2
    iget-object p2, p0, Landroidx/constraintlayout/core/state/v;->s:Ljava/util/HashMap;

    .line 163
    invoke-virtual {p2}, Ljava/util/HashMap;->size()I

    .line 166
    move-result p2

    .line 167
    const-string v0, "}\n"

    .line 169
    if-eqz p2, :cond_4

    .line 171
    const-string p2, "custom : {\n"

    .line 173
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 176
    iget-object p2, p0, Landroidx/constraintlayout/core/state/v;->s:Ljava/util/HashMap;

    .line 178
    invoke-virtual {p2}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 181
    move-result-object p2

    .line 182
    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 185
    move-result-object p2

    .line 186
    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 189
    move-result v1

    .line 190
    if-eqz v1, :cond_3

    .line 192
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 195
    move-result-object v1

    .line 196
    check-cast v1, Ljava/lang/String;

    .line 198
    iget-object v2, p0, Landroidx/constraintlayout/core/state/v;->s:Ljava/util/HashMap;

    .line 200
    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 203
    move-result-object v2

    .line 204
    check-cast v2, Landroidx/constraintlayout/core/motion/b;

    .line 206
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 209
    const-string v1, ": "

    .line 211
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 214
    invoke-virtual {v2}, Landroidx/constraintlayout/core/motion/b;->m()I

    .line 217
    move-result v1

    .line 218
    const-string v3, ",\n"

    .line 220
    const-string v4, "\',\n"

    .line 222
    const-string v5, "\'"

    .line 224
    packed-switch v1, :pswitch_data_0

    .line 227
    goto :goto_1

    .line 228
    :pswitch_0
    invoke-virtual {p1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 231
    invoke-virtual {v2}, Landroidx/constraintlayout/core/motion/b;->f()Z

    .line 234
    move-result v1

    .line 235
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 238
    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 241
    goto :goto_1

    .line 242
    :pswitch_1
    invoke-virtual {p1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 245
    invoke-virtual {v2}, Landroidx/constraintlayout/core/motion/b;->l()Ljava/lang/String;

    .line 248
    move-result-object v1

    .line 249
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 252
    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 255
    goto :goto_1

    .line 256
    :pswitch_2
    invoke-virtual {p1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 259
    invoke-virtual {v2}, Landroidx/constraintlayout/core/motion/b;->i()I

    .line 262
    move-result v1

    .line 263
    invoke-static {v1}, Landroidx/constraintlayout/core/motion/b;->c(I)Ljava/lang/String;

    .line 266
    move-result-object v1

    .line 267
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 270
    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 273
    goto :goto_1

    .line 274
    :pswitch_3
    invoke-virtual {v2}, Landroidx/constraintlayout/core/motion/b;->h()F

    .line 277
    move-result v1

    .line 278
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 281
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 284
    goto :goto_1

    .line 285
    :pswitch_4
    invoke-virtual {v2}, Landroidx/constraintlayout/core/motion/b;->i()I

    .line 288
    move-result v1

    .line 289
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 292
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 295
    goto :goto_1

    .line 296
    :cond_3
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 299
    :cond_4
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 302
    return-object p1

    .line 224
    :pswitch_data_0
    .packed-switch 0x384
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_3
    .end packed-switch
.end method

.method public x(Ljava/lang/String;IF)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/v;->s:Ljava/util/HashMap;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object p2, p0, Landroidx/constraintlayout/core/state/v;->s:Ljava/util/HashMap;

    .line 11
    invoke-virtual {p2, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Landroidx/constraintlayout/core/motion/b;

    .line 17
    invoke-virtual {p1, p3}, Landroidx/constraintlayout/core/motion/b;->u(F)V

    .line 20
    return-void

    .line 21
    :cond_0
    iget-object v0, p0, Landroidx/constraintlayout/core/state/v;->s:Ljava/util/HashMap;

    .line 23
    new-instance v1, Landroidx/constraintlayout/core/motion/b;

    .line 25
    invoke-direct {v1, p1, p2, p3}, Landroidx/constraintlayout/core/motion/b;-><init>(Ljava/lang/String;IF)V

    .line 28
    invoke-virtual {v0, p1, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    return-void
.end method

.method public y(Ljava/lang/String;II)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/v;->s:Ljava/util/HashMap;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object p2, p0, Landroidx/constraintlayout/core/state/v;->s:Ljava/util/HashMap;

    .line 11
    invoke-virtual {p2, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Landroidx/constraintlayout/core/motion/b;

    .line 17
    invoke-virtual {p1, p3}, Landroidx/constraintlayout/core/motion/b;->v(I)V

    .line 20
    return-void

    .line 21
    :cond_0
    iget-object v0, p0, Landroidx/constraintlayout/core/state/v;->s:Ljava/util/HashMap;

    .line 23
    new-instance v1, Landroidx/constraintlayout/core/motion/b;

    .line 25
    invoke-direct {v1, p1, p2, p3}, Landroidx/constraintlayout/core/motion/b;-><init>(Ljava/lang/String;II)V

    .line 28
    invoke-virtual {v0, p1, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    return-void
.end method

.method public z(Ljava/lang/String;ILjava/lang/String;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/v;->s:Ljava/util/HashMap;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object p2, p0, Landroidx/constraintlayout/core/state/v;->s:Ljava/util/HashMap;

    .line 11
    invoke-virtual {p2, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Landroidx/constraintlayout/core/motion/b;

    .line 17
    invoke-virtual {p1, p3}, Landroidx/constraintlayout/core/motion/b;->x(Ljava/lang/String;)V

    .line 20
    return-void

    .line 21
    :cond_0
    iget-object v0, p0, Landroidx/constraintlayout/core/state/v;->s:Ljava/util/HashMap;

    .line 23
    new-instance v1, Landroidx/constraintlayout/core/motion/b;

    .line 25
    invoke-direct {v1, p1, p2, p3}, Landroidx/constraintlayout/core/motion/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 28
    invoke-virtual {v0, p1, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    return-void
.end method

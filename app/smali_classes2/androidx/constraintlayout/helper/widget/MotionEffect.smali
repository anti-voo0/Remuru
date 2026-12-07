.class public Landroidx/constraintlayout/helper/widget/MotionEffect;
.super Landroidx/constraintlayout/motion/widget/MotionHelper;
.source "MotionEffect.java"


# static fields
.field public static final A:I = 0x2

.field public static final B:I = 0x3

.field private static final C:I = -0x1

.field public static final w:Ljava/lang/String;

.field public static final x:I = -0x1

.field public static final y:I = 0x0

.field public static final z:I = 0x1


# instance fields
.field private o:F

.field private p:I

.field private q:I

.field private r:I

.field private s:I

.field private t:Z

.field private u:I

.field private v:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "FadeMove"

    sput-object v0, Landroidx/constraintlayout/helper/widget/MotionEffect;->w:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/constraintlayout/motion/widget/MotionHelper;-><init>(Landroid/content/Context;)V

    const p1, 0x3dcccccd    # 0.1f

    .line 2
    iput p1, p0, Landroidx/constraintlayout/helper/widget/MotionEffect;->o:F

    const/16 p1, 0x31

    .line 3
    iput p1, p0, Landroidx/constraintlayout/helper/widget/MotionEffect;->p:I

    const/16 p1, 0x32

    .line 4
    iput p1, p0, Landroidx/constraintlayout/helper/widget/MotionEffect;->q:I

    const/4 p1, 0x0

    .line 5
    iput p1, p0, Landroidx/constraintlayout/helper/widget/MotionEffect;->r:I

    .line 6
    iput p1, p0, Landroidx/constraintlayout/helper/widget/MotionEffect;->s:I

    const/4 p1, 0x1

    .line 7
    iput-boolean p1, p0, Landroidx/constraintlayout/helper/widget/MotionEffect;->t:Z

    const/4 p1, -0x1

    .line 8
    iput p1, p0, Landroidx/constraintlayout/helper/widget/MotionEffect;->u:I

    .line 9
    iput p1, p0, Landroidx/constraintlayout/helper/widget/MotionEffect;->v:I

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    .prologue
    .line 10
    invoke-direct {p0, p1, p2}, Landroidx/constraintlayout/motion/widget/MotionHelper;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const v0, 0x3dcccccd    # 0.1f

    .line 11
    iput v0, p0, Landroidx/constraintlayout/helper/widget/MotionEffect;->o:F

    const/16 v0, 0x31

    .line 12
    iput v0, p0, Landroidx/constraintlayout/helper/widget/MotionEffect;->p:I

    const/16 v0, 0x32

    .line 13
    iput v0, p0, Landroidx/constraintlayout/helper/widget/MotionEffect;->q:I

    const/4 v0, 0x0

    .line 14
    iput v0, p0, Landroidx/constraintlayout/helper/widget/MotionEffect;->r:I

    .line 15
    iput v0, p0, Landroidx/constraintlayout/helper/widget/MotionEffect;->s:I

    const/4 v0, 0x1

    .line 16
    iput-boolean v0, p0, Landroidx/constraintlayout/helper/widget/MotionEffect;->t:Z

    const/4 v0, -0x1

    .line 17
    iput v0, p0, Landroidx/constraintlayout/helper/widget/MotionEffect;->u:I

    .line 18
    iput v0, p0, Landroidx/constraintlayout/helper/widget/MotionEffect;->v:I

    .line 19
    invoke-direct {p0, p1, p2}, Landroidx/constraintlayout/helper/widget/MotionEffect;->S(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    .prologue
    .line 20
    invoke-direct {p0, p1, p2, p3}, Landroidx/constraintlayout/motion/widget/MotionHelper;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const p3, 0x3dcccccd    # 0.1f

    .line 21
    iput p3, p0, Landroidx/constraintlayout/helper/widget/MotionEffect;->o:F

    const/16 p3, 0x31

    .line 22
    iput p3, p0, Landroidx/constraintlayout/helper/widget/MotionEffect;->p:I

    const/16 p3, 0x32

    .line 23
    iput p3, p0, Landroidx/constraintlayout/helper/widget/MotionEffect;->q:I

    const/4 p3, 0x0

    .line 24
    iput p3, p0, Landroidx/constraintlayout/helper/widget/MotionEffect;->r:I

    .line 25
    iput p3, p0, Landroidx/constraintlayout/helper/widget/MotionEffect;->s:I

    const/4 p3, 0x1

    .line 26
    iput-boolean p3, p0, Landroidx/constraintlayout/helper/widget/MotionEffect;->t:Z

    const/4 p3, -0x1

    .line 27
    iput p3, p0, Landroidx/constraintlayout/helper/widget/MotionEffect;->u:I

    .line 28
    iput p3, p0, Landroidx/constraintlayout/helper/widget/MotionEffect;->v:I

    .line 29
    invoke-direct {p0, p1, p2}, Landroidx/constraintlayout/helper/widget/MotionEffect;->S(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method private S(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 5

    .prologue
    .line 1
    if-eqz p2, :cond_b

    .line 3
    sget-object v0, Landroidx/constraintlayout/widget/h$c;->Uc:[I

    .line 5
    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->getIndexCount()I

    .line 12
    move-result p2

    .line 13
    const/4 v0, 0x0

    .line 14
    move v1, v0

    .line 15
    :goto_0
    if-ge v1, p2, :cond_8

    .line 17
    invoke-virtual {p1, v1}, Landroid/content/res/TypedArray;->getIndex(I)I

    .line 20
    move-result v2

    .line 21
    sget v3, Landroidx/constraintlayout/widget/h$c;->Yc:I

    .line 23
    const/16 v4, 0x63

    .line 25
    if-ne v2, v3, :cond_0

    .line 27
    iget v3, p0, Landroidx/constraintlayout/helper/widget/MotionEffect;->p:I

    .line 29
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 32
    move-result v2

    .line 33
    iput v2, p0, Landroidx/constraintlayout/helper/widget/MotionEffect;->p:I

    .line 35
    invoke-static {v2, v4}, Ljava/lang/Math;->min(II)I

    .line 38
    move-result v2

    .line 39
    invoke-static {v2, v0}, Ljava/lang/Math;->max(II)I

    .line 42
    move-result v2

    .line 43
    iput v2, p0, Landroidx/constraintlayout/helper/widget/MotionEffect;->p:I

    .line 45
    goto :goto_1

    .line 46
    :cond_0
    sget v3, Landroidx/constraintlayout/widget/h$c;->Wc:I

    .line 48
    if-ne v2, v3, :cond_1

    .line 50
    iget v3, p0, Landroidx/constraintlayout/helper/widget/MotionEffect;->q:I

    .line 52
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 55
    move-result v2

    .line 56
    iput v2, p0, Landroidx/constraintlayout/helper/widget/MotionEffect;->q:I

    .line 58
    invoke-static {v2, v4}, Ljava/lang/Math;->min(II)I

    .line 61
    move-result v2

    .line 62
    invoke-static {v2, v0}, Ljava/lang/Math;->max(II)I

    .line 65
    move-result v2

    .line 66
    iput v2, p0, Landroidx/constraintlayout/helper/widget/MotionEffect;->q:I

    .line 68
    goto :goto_1

    .line 69
    :cond_1
    sget v3, Landroidx/constraintlayout/widget/h$c;->ad:I

    .line 71
    if-ne v2, v3, :cond_2

    .line 73
    iget v3, p0, Landroidx/constraintlayout/helper/widget/MotionEffect;->r:I

    .line 75
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 78
    move-result v2

    .line 79
    iput v2, p0, Landroidx/constraintlayout/helper/widget/MotionEffect;->r:I

    .line 81
    goto :goto_1

    .line 82
    :cond_2
    sget v3, Landroidx/constraintlayout/widget/h$c;->bd:I

    .line 84
    if-ne v2, v3, :cond_3

    .line 86
    iget v3, p0, Landroidx/constraintlayout/helper/widget/MotionEffect;->s:I

    .line 88
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 91
    move-result v2

    .line 92
    iput v2, p0, Landroidx/constraintlayout/helper/widget/MotionEffect;->s:I

    .line 94
    goto :goto_1

    .line 95
    :cond_3
    sget v3, Landroidx/constraintlayout/widget/h$c;->Vc:I

    .line 97
    if-ne v2, v3, :cond_4

    .line 99
    iget v3, p0, Landroidx/constraintlayout/helper/widget/MotionEffect;->o:F

    .line 101
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 104
    move-result v2

    .line 105
    iput v2, p0, Landroidx/constraintlayout/helper/widget/MotionEffect;->o:F

    .line 107
    goto :goto_1

    .line 108
    :cond_4
    sget v3, Landroidx/constraintlayout/widget/h$c;->Xc:I

    .line 110
    if-ne v2, v3, :cond_5

    .line 112
    iget v3, p0, Landroidx/constraintlayout/helper/widget/MotionEffect;->v:I

    .line 114
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 117
    move-result v2

    .line 118
    iput v2, p0, Landroidx/constraintlayout/helper/widget/MotionEffect;->v:I

    .line 120
    goto :goto_1

    .line 121
    :cond_5
    sget v3, Landroidx/constraintlayout/widget/h$c;->Zc:I

    .line 123
    if-ne v2, v3, :cond_6

    .line 125
    iget-boolean v3, p0, Landroidx/constraintlayout/helper/widget/MotionEffect;->t:Z

    .line 127
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 130
    move-result v2

    .line 131
    iput-boolean v2, p0, Landroidx/constraintlayout/helper/widget/MotionEffect;->t:Z

    .line 133
    goto :goto_1

    .line 134
    :cond_6
    sget v3, Landroidx/constraintlayout/widget/h$c;->cd:I

    .line 136
    if-ne v2, v3, :cond_7

    .line 138
    iget v3, p0, Landroidx/constraintlayout/helper/widget/MotionEffect;->u:I

    .line 140
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 143
    move-result v2

    .line 144
    iput v2, p0, Landroidx/constraintlayout/helper/widget/MotionEffect;->u:I

    .line 146
    :cond_7
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 148
    goto/16 :goto_0

    .line 150
    :cond_8
    iget p2, p0, Landroidx/constraintlayout/helper/widget/MotionEffect;->p:I

    .line 152
    iget v0, p0, Landroidx/constraintlayout/helper/widget/MotionEffect;->q:I

    .line 154
    if-ne p2, v0, :cond_a

    .line 156
    if-lez p2, :cond_9

    .line 158
    add-int/lit8 p2, p2, -0x1

    .line 160
    iput p2, p0, Landroidx/constraintlayout/helper/widget/MotionEffect;->p:I

    .line 162
    goto :goto_2

    .line 163
    :cond_9
    add-int/lit8 v0, v0, 0x1

    .line 165
    iput v0, p0, Landroidx/constraintlayout/helper/widget/MotionEffect;->q:I

    .line 167
    :cond_a
    :goto_2
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 170
    :cond_b
    return-void
.end method


# virtual methods
.method public b(Landroidx/constraintlayout/motion/widget/MotionLayout;Ljava/util/HashMap;)V
    .locals 22
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/constraintlayout/motion/widget/MotionLayout;",
            "Ljava/util/HashMap<",
            "Landroid/view/View;",
            "Landroidx/constraintlayout/motion/widget/o;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p2

    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 8
    move-result-object v2

    .line 9
    check-cast v2, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 11
    invoke-virtual {v0, v2}, Landroidx/constraintlayout/widget/ConstraintHelper;->A(Landroidx/constraintlayout/widget/ConstraintLayout;)[Landroid/view/View;

    .line 14
    move-result-object v2

    .line 15
    if-nez v2, :cond_0

    .line 17
    invoke-static {}, Landroidx/constraintlayout/motion/widget/c;->f()Ljava/lang/String;

    .line 20
    return-void

    .line 21
    :cond_0
    new-instance v3, Landroidx/constraintlayout/motion/widget/g;

    .line 23
    invoke-direct {v3}, Landroidx/constraintlayout/motion/widget/g;-><init>()V

    .line 26
    new-instance v4, Landroidx/constraintlayout/motion/widget/g;

    .line 28
    invoke-direct {v4}, Landroidx/constraintlayout/motion/widget/g;-><init>()V

    .line 31
    iget v5, v0, Landroidx/constraintlayout/helper/widget/MotionEffect;->o:F

    .line 33
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 36
    move-result-object v5

    .line 37
    const-string v6, "alpha"

    .line 39
    invoke-virtual {v3, v6, v5}, Landroidx/constraintlayout/motion/widget/g;->j(Ljava/lang/String;Ljava/lang/Object;)V

    .line 42
    iget v5, v0, Landroidx/constraintlayout/helper/widget/MotionEffect;->o:F

    .line 44
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 47
    move-result-object v5

    .line 48
    invoke-virtual {v4, v6, v5}, Landroidx/constraintlayout/motion/widget/g;->j(Ljava/lang/String;Ljava/lang/Object;)V

    .line 51
    iget v5, v0, Landroidx/constraintlayout/helper/widget/MotionEffect;->p:I

    .line 53
    invoke-virtual {v3, v5}, Landroidx/constraintlayout/motion/widget/f;->h(I)V

    .line 56
    iget v5, v0, Landroidx/constraintlayout/helper/widget/MotionEffect;->q:I

    .line 58
    invoke-virtual {v4, v5}, Landroidx/constraintlayout/motion/widget/f;->h(I)V

    .line 61
    new-instance v5, Landroidx/constraintlayout/motion/widget/j;

    .line 63
    invoke-direct {v5}, Landroidx/constraintlayout/motion/widget/j;-><init>()V

    .line 66
    iget v6, v0, Landroidx/constraintlayout/helper/widget/MotionEffect;->p:I

    .line 68
    invoke-virtual {v5, v6}, Landroidx/constraintlayout/motion/widget/f;->h(I)V

    .line 71
    const/4 v6, 0x0

    .line 72
    invoke-virtual {v5, v6}, Landroidx/constraintlayout/motion/widget/j;->A(I)V

    .line 75
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 78
    move-result-object v7

    .line 79
    const-string v8, "percentX"

    .line 81
    invoke-virtual {v5, v8, v7}, Landroidx/constraintlayout/motion/widget/j;->j(Ljava/lang/String;Ljava/lang/Object;)V

    .line 84
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 87
    move-result-object v7

    .line 88
    const-string v9, "percentY"

    .line 90
    invoke-virtual {v5, v9, v7}, Landroidx/constraintlayout/motion/widget/j;->j(Ljava/lang/String;Ljava/lang/Object;)V

    .line 93
    new-instance v7, Landroidx/constraintlayout/motion/widget/j;

    .line 95
    invoke-direct {v7}, Landroidx/constraintlayout/motion/widget/j;-><init>()V

    .line 98
    iget v10, v0, Landroidx/constraintlayout/helper/widget/MotionEffect;->q:I

    .line 100
    invoke-virtual {v7, v10}, Landroidx/constraintlayout/motion/widget/f;->h(I)V

    .line 103
    invoke-virtual {v7, v6}, Landroidx/constraintlayout/motion/widget/j;->A(I)V

    .line 106
    const/4 v10, 0x1

    .line 107
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 110
    move-result-object v11

    .line 111
    invoke-virtual {v7, v8, v11}, Landroidx/constraintlayout/motion/widget/j;->j(Ljava/lang/String;Ljava/lang/Object;)V

    .line 114
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 117
    move-result-object v8

    .line 118
    invoke-virtual {v7, v9, v8}, Landroidx/constraintlayout/motion/widget/j;->j(Ljava/lang/String;Ljava/lang/Object;)V

    .line 121
    iget v8, v0, Landroidx/constraintlayout/helper/widget/MotionEffect;->r:I

    .line 123
    const/4 v9, 0x0

    .line 124
    if-lez v8, :cond_1

    .line 126
    new-instance v8, Landroidx/constraintlayout/motion/widget/g;

    .line 128
    invoke-direct {v8}, Landroidx/constraintlayout/motion/widget/g;-><init>()V

    .line 131
    new-instance v11, Landroidx/constraintlayout/motion/widget/g;

    .line 133
    invoke-direct {v11}, Landroidx/constraintlayout/motion/widget/g;-><init>()V

    .line 136
    iget v12, v0, Landroidx/constraintlayout/helper/widget/MotionEffect;->r:I

    .line 138
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 141
    move-result-object v12

    .line 142
    const-string v13, "translationX"

    .line 144
    invoke-virtual {v8, v13, v12}, Landroidx/constraintlayout/motion/widget/g;->j(Ljava/lang/String;Ljava/lang/Object;)V

    .line 147
    iget v12, v0, Landroidx/constraintlayout/helper/widget/MotionEffect;->q:I

    .line 149
    invoke-virtual {v8, v12}, Landroidx/constraintlayout/motion/widget/f;->h(I)V

    .line 152
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 155
    move-result-object v12

    .line 156
    invoke-virtual {v11, v13, v12}, Landroidx/constraintlayout/motion/widget/g;->j(Ljava/lang/String;Ljava/lang/Object;)V

    .line 159
    iget v12, v0, Landroidx/constraintlayout/helper/widget/MotionEffect;->q:I

    .line 161
    sub-int/2addr v12, v10

    .line 162
    invoke-virtual {v11, v12}, Landroidx/constraintlayout/motion/widget/f;->h(I)V

    .line 165
    goto :goto_0

    .line 166
    :cond_1
    move-object v8, v9

    .line 167
    move-object v11, v8

    .line 168
    :goto_0
    iget v12, v0, Landroidx/constraintlayout/helper/widget/MotionEffect;->s:I

    .line 170
    if-lez v12, :cond_2

    .line 172
    new-instance v9, Landroidx/constraintlayout/motion/widget/g;

    .line 174
    invoke-direct {v9}, Landroidx/constraintlayout/motion/widget/g;-><init>()V

    .line 177
    new-instance v12, Landroidx/constraintlayout/motion/widget/g;

    .line 179
    invoke-direct {v12}, Landroidx/constraintlayout/motion/widget/g;-><init>()V

    .line 182
    iget v13, v0, Landroidx/constraintlayout/helper/widget/MotionEffect;->s:I

    .line 184
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 187
    move-result-object v13

    .line 188
    const-string v14, "translationY"

    .line 190
    invoke-virtual {v9, v14, v13}, Landroidx/constraintlayout/motion/widget/g;->j(Ljava/lang/String;Ljava/lang/Object;)V

    .line 193
    iget v13, v0, Landroidx/constraintlayout/helper/widget/MotionEffect;->q:I

    .line 195
    invoke-virtual {v9, v13}, Landroidx/constraintlayout/motion/widget/f;->h(I)V

    .line 198
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 201
    move-result-object v13

    .line 202
    invoke-virtual {v12, v14, v13}, Landroidx/constraintlayout/motion/widget/g;->j(Ljava/lang/String;Ljava/lang/Object;)V

    .line 205
    iget v13, v0, Landroidx/constraintlayout/helper/widget/MotionEffect;->q:I

    .line 207
    sub-int/2addr v13, v10

    .line 208
    invoke-virtual {v12, v13}, Landroidx/constraintlayout/motion/widget/f;->h(I)V

    .line 211
    goto :goto_1

    .line 212
    :cond_2
    move-object v12, v9

    .line 213
    :goto_1
    iget v13, v0, Landroidx/constraintlayout/helper/widget/MotionEffect;->v:I

    .line 215
    move/from16 v16, v6

    .line 217
    const/4 v6, -0x1

    .line 218
    const/16 v17, 0x0

    .line 220
    if-ne v13, v6, :cond_b

    .line 222
    const/4 v13, 0x4

    .line 223
    new-array v6, v13, [I

    .line 225
    move/from16 v15, v16

    .line 227
    const/16 v18, 0x3

    .line 229
    const/16 v19, 0x2

    .line 231
    :goto_2
    array-length v14, v2

    .line 232
    if-ge v15, v14, :cond_8

    .line 234
    aget-object v14, v2, v15

    .line 236
    invoke-virtual {v1, v14}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 239
    move-result-object v14

    .line 240
    check-cast v14, Landroidx/constraintlayout/motion/widget/o;

    .line 242
    if-nez v14, :cond_3

    .line 244
    goto :goto_3

    .line 245
    :cond_3
    invoke-virtual {v14}, Landroidx/constraintlayout/motion/widget/o;->t()F

    .line 248
    move-result v20

    .line 249
    invoke-virtual {v14}, Landroidx/constraintlayout/motion/widget/o;->G()F

    .line 252
    move-result v21

    .line 253
    sub-float v20, v20, v21

    .line 255
    invoke-virtual {v14}, Landroidx/constraintlayout/motion/widget/o;->u()F

    .line 258
    move-result v21

    .line 259
    invoke-virtual {v14}, Landroidx/constraintlayout/motion/widget/o;->H()F

    .line 262
    move-result v14

    .line 263
    sub-float v21, v21, v14

    .line 265
    cmpg-float v14, v21, v17

    .line 267
    if-gez v14, :cond_4

    .line 269
    aget v14, v6, v10

    .line 271
    add-int/2addr v14, v10

    .line 272
    aput v14, v6, v10

    .line 274
    :cond_4
    cmpl-float v14, v21, v17

    .line 276
    if-lez v14, :cond_5

    .line 278
    aget v14, v6, v16

    .line 280
    add-int/2addr v14, v10

    .line 281
    aput v14, v6, v16

    .line 283
    :cond_5
    cmpl-float v14, v20, v17

    .line 285
    if-lez v14, :cond_6

    .line 287
    aget v14, v6, v18

    .line 289
    add-int/2addr v14, v10

    .line 290
    aput v14, v6, v18

    .line 292
    :cond_6
    cmpg-float v14, v20, v17

    .line 294
    if-gez v14, :cond_7

    .line 296
    aget v14, v6, v19

    .line 298
    add-int/2addr v14, v10

    .line 299
    aput v14, v6, v19

    .line 301
    :cond_7
    :goto_3
    add-int/lit8 v15, v15, 0x1

    .line 303
    goto :goto_2

    .line 304
    :cond_8
    aget v14, v6, v16

    .line 306
    move v15, v14

    .line 307
    move/from16 v14, v16

    .line 309
    :goto_4
    if-ge v10, v13, :cond_a

    .line 311
    aget v13, v6, v10

    .line 313
    if-ge v15, v13, :cond_9

    .line 315
    move v14, v10

    .line 316
    move v15, v13

    .line 317
    :cond_9
    add-int/lit8 v10, v10, 0x1

    .line 319
    const/4 v13, 0x4

    .line 320
    goto :goto_4

    .line 321
    :cond_a
    move v13, v14

    .line 322
    goto :goto_5

    .line 323
    :cond_b
    const/16 v18, 0x3

    .line 325
    const/16 v19, 0x2

    .line 327
    :goto_5
    move/from16 v6, v16

    .line 329
    :goto_6
    array-length v10, v2

    .line 330
    if-ge v6, v10, :cond_17

    .line 332
    aget-object v10, v2, v6

    .line 334
    invoke-virtual {v1, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 337
    move-result-object v10

    .line 338
    check-cast v10, Landroidx/constraintlayout/motion/widget/o;

    .line 340
    if-nez v10, :cond_d

    .line 342
    :cond_c
    :goto_7
    move-object/from16 v1, p1

    .line 344
    const/4 v15, -0x1

    .line 345
    goto/16 :goto_b

    .line 347
    :cond_d
    invoke-virtual {v10}, Landroidx/constraintlayout/motion/widget/o;->t()F

    .line 350
    move-result v14

    .line 351
    invoke-virtual {v10}, Landroidx/constraintlayout/motion/widget/o;->G()F

    .line 354
    move-result v15

    .line 355
    sub-float/2addr v14, v15

    .line 356
    invoke-virtual {v10}, Landroidx/constraintlayout/motion/widget/o;->u()F

    .line 359
    move-result v15

    .line 360
    invoke-virtual {v10}, Landroidx/constraintlayout/motion/widget/o;->H()F

    .line 363
    move-result v16

    .line 364
    sub-float v15, v15, v16

    .line 366
    if-nez v13, :cond_10

    .line 368
    cmpl-float v15, v15, v17

    .line 370
    if-lez v15, :cond_e

    .line 372
    iget-boolean v15, v0, Landroidx/constraintlayout/helper/widget/MotionEffect;->t:Z

    .line 374
    if-eqz v15, :cond_f

    .line 376
    cmpl-float v14, v14, v17

    .line 378
    if-nez v14, :cond_e

    .line 380
    goto :goto_8

    .line 381
    :cond_e
    move/from16 v1, v18

    .line 383
    goto :goto_a

    .line 384
    :cond_f
    :goto_8
    move/from16 v1, v18

    .line 386
    goto :goto_9

    .line 387
    :cond_10
    const/4 v1, 0x1

    .line 388
    if-ne v13, v1, :cond_11

    .line 390
    cmpg-float v15, v15, v17

    .line 392
    if-gez v15, :cond_e

    .line 394
    iget-boolean v15, v0, Landroidx/constraintlayout/helper/widget/MotionEffect;->t:Z

    .line 396
    if-eqz v15, :cond_f

    .line 398
    cmpl-float v14, v14, v17

    .line 400
    if-nez v14, :cond_e

    .line 402
    goto :goto_8

    .line 403
    :cond_11
    move/from16 v1, v19

    .line 405
    if-ne v13, v1, :cond_12

    .line 407
    cmpg-float v14, v14, v17

    .line 409
    if-gez v14, :cond_e

    .line 411
    iget-boolean v14, v0, Landroidx/constraintlayout/helper/widget/MotionEffect;->t:Z

    .line 413
    if-eqz v14, :cond_f

    .line 415
    cmpl-float v14, v15, v17

    .line 417
    if-nez v14, :cond_e

    .line 419
    goto :goto_8

    .line 420
    :cond_12
    move/from16 v1, v18

    .line 422
    if-ne v13, v1, :cond_13

    .line 424
    cmpl-float v14, v14, v17

    .line 426
    if-lez v14, :cond_13

    .line 428
    iget-boolean v14, v0, Landroidx/constraintlayout/helper/widget/MotionEffect;->t:Z

    .line 430
    if-eqz v14, :cond_c

    .line 432
    cmpl-float v14, v15, v17

    .line 434
    if-nez v14, :cond_13

    .line 436
    :goto_9
    goto :goto_7

    .line 437
    :cond_13
    :goto_a
    iget v14, v0, Landroidx/constraintlayout/helper/widget/MotionEffect;->u:I

    .line 439
    const/4 v15, -0x1

    .line 440
    if-ne v14, v15, :cond_16

    .line 442
    invoke-virtual {v10, v3}, Landroidx/constraintlayout/motion/widget/o;->a(Landroidx/constraintlayout/motion/widget/f;)V

    .line 445
    invoke-virtual {v10, v4}, Landroidx/constraintlayout/motion/widget/o;->a(Landroidx/constraintlayout/motion/widget/f;)V

    .line 448
    invoke-virtual {v10, v5}, Landroidx/constraintlayout/motion/widget/o;->a(Landroidx/constraintlayout/motion/widget/f;)V

    .line 451
    invoke-virtual {v10, v7}, Landroidx/constraintlayout/motion/widget/o;->a(Landroidx/constraintlayout/motion/widget/f;)V

    .line 454
    iget v14, v0, Landroidx/constraintlayout/helper/widget/MotionEffect;->r:I

    .line 456
    if-lez v14, :cond_14

    .line 458
    invoke-virtual {v10, v8}, Landroidx/constraintlayout/motion/widget/o;->a(Landroidx/constraintlayout/motion/widget/f;)V

    .line 461
    invoke-virtual {v10, v11}, Landroidx/constraintlayout/motion/widget/o;->a(Landroidx/constraintlayout/motion/widget/f;)V

    .line 464
    :cond_14
    iget v14, v0, Landroidx/constraintlayout/helper/widget/MotionEffect;->s:I

    .line 466
    if-lez v14, :cond_15

    .line 468
    invoke-virtual {v10, v9}, Landroidx/constraintlayout/motion/widget/o;->a(Landroidx/constraintlayout/motion/widget/f;)V

    .line 471
    invoke-virtual {v10, v12}, Landroidx/constraintlayout/motion/widget/o;->a(Landroidx/constraintlayout/motion/widget/f;)V

    .line 474
    :cond_15
    move-object/from16 v1, p1

    .line 476
    goto :goto_b

    .line 477
    :cond_16
    move-object/from16 v1, p1

    .line 479
    invoke-virtual {v1, v14, v10}, Landroidx/constraintlayout/motion/widget/MotionLayout;->B0(ILandroidx/constraintlayout/motion/widget/o;)Z

    .line 482
    :goto_b
    add-int/lit8 v6, v6, 0x1

    .line 484
    move-object/from16 v1, p2

    .line 486
    const/16 v18, 0x3

    .line 488
    const/16 v19, 0x2

    .line 490
    goto/16 :goto_6

    .line 492
    :cond_17
    return-void
.end method

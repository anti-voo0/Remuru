.class public Landroidx/transition/ChangeBounds;
.super Landroidx/transition/Transition;
.source "ChangeBounds.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/transition/ChangeBounds$i;,
        Landroidx/transition/ChangeBounds$g;,
        Landroidx/transition/ChangeBounds$h;
    }
.end annotation


# static fields
.field private static final G2:Ljava/lang/String;

.field private static final H2:Ljava/lang/String;

.field private static final I2:Ljava/lang/String;

.field private static final J2:Ljava/lang/String;

.field private static final K2:Ljava/lang/String;

.field private static final L2:[Ljava/lang/String;

.field private static final M2:Landroid/util/Property;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/Property<",
            "Landroidx/transition/ChangeBounds$i;",
            "Landroid/graphics/PointF;",
            ">;"
        }
    .end annotation
.end field

.field private static final N2:Landroid/util/Property;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/Property<",
            "Landroidx/transition/ChangeBounds$i;",
            "Landroid/graphics/PointF;",
            ">;"
        }
    .end annotation
.end field

.field private static final O2:Landroid/util/Property;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/Property<",
            "Landroid/view/View;",
            "Landroid/graphics/PointF;",
            ">;"
        }
    .end annotation
.end field

.field private static final P2:Landroid/util/Property;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/Property<",
            "Landroid/view/View;",
            "Landroid/graphics/PointF;",
            ">;"
        }
    .end annotation
.end field

.field private static final Q2:Landroid/util/Property;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/Property<",
            "Landroid/view/View;",
            "Landroid/graphics/PointF;",
            ">;"
        }
    .end annotation
.end field

.field private static final R2:Landroidx/transition/q;


# instance fields
.field private F2:Z


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .prologue
    const-string v0, "android:changeBounds:windowY"

    sput-object v0, Landroidx/transition/ChangeBounds;->K2:Ljava/lang/String;

    const-string v0, "android:changeBounds:windowX"

    sput-object v0, Landroidx/transition/ChangeBounds;->J2:Ljava/lang/String;

    const-string v0, "android:changeBounds:parent"

    sput-object v0, Landroidx/transition/ChangeBounds;->I2:Ljava/lang/String;

    const-string v0, "android:changeBounds:clip"

    sput-object v0, Landroidx/transition/ChangeBounds;->H2:Ljava/lang/String;

    const-string v0, "android:changeBounds:bounds"

    sput-object v0, Landroidx/transition/ChangeBounds;->G2:Ljava/lang/String;

    .line 1
    const-string v0, "android:changeBounds:windowX"

    .line 3
    const-string v1, "android:changeBounds:windowY"

    .line 5
    const-string v2, "android:changeBounds:bounds"

    .line 7
    const-string v3, "android:changeBounds:clip"

    .line 9
    const-string v4, "android:changeBounds:parent"

    .line 11
    filled-new-array {v2, v3, v4, v0, v1}, [Ljava/lang/String;

    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Landroidx/transition/ChangeBounds;->L2:[Ljava/lang/String;

    .line 17
    new-instance v0, Landroidx/transition/ChangeBounds$a;

    .line 19
    const-class v1, Landroid/graphics/PointF;

    .line 21
    const-string v2, "topLeft"

    .line 23
    invoke-direct {v0, v1, v2}, Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    .line 26
    sput-object v0, Landroidx/transition/ChangeBounds;->M2:Landroid/util/Property;

    .line 28
    new-instance v0, Landroidx/transition/ChangeBounds$b;

    .line 30
    const-string v3, "bottomRight"

    .line 32
    invoke-direct {v0, v1, v3}, Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    .line 35
    sput-object v0, Landroidx/transition/ChangeBounds;->N2:Landroid/util/Property;

    .line 37
    new-instance v0, Landroidx/transition/ChangeBounds$c;

    .line 39
    invoke-direct {v0, v1, v3}, Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    .line 42
    sput-object v0, Landroidx/transition/ChangeBounds;->O2:Landroid/util/Property;

    .line 44
    new-instance v0, Landroidx/transition/ChangeBounds$d;

    .line 46
    invoke-direct {v0, v1, v2}, Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    .line 49
    sput-object v0, Landroidx/transition/ChangeBounds;->P2:Landroid/util/Property;

    .line 51
    new-instance v0, Landroidx/transition/ChangeBounds$e;

    .line 53
    const-string v2, "position"

    .line 55
    invoke-direct {v0, v1, v2}, Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    .line 58
    sput-object v0, Landroidx/transition/ChangeBounds;->Q2:Landroid/util/Property;

    .line 60
    new-instance v0, Landroidx/transition/q;

    .line 62
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 65
    sput-object v0, Landroidx/transition/ChangeBounds;->R2:Landroidx/transition/q;

    .line 67
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/transition/Transition;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/transition/ChangeBounds;->F2:Z

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2

    .prologue
    .line 3
    invoke-direct {p0, p1, p2}, Landroidx/transition/Transition;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 v0, 0x0

    .line 4
    iput-boolean v0, p0, Landroidx/transition/ChangeBounds;->F2:Z

    .line 5
    sget-object v1, Landroidx/transition/t;->d:[I

    invoke-virtual {p1, p2, v1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    .line 6
    check-cast p2, Landroid/content/res/XmlResourceParser;

    const-string v1, "resizeClip"

    invoke-static {p1, p2, v1, v0, v0}, Landroidx/core/content/res/n;->e(Landroid/content/res/TypedArray;Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;IZ)Z

    move-result p2

    .line 7
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 8
    invoke-virtual {p0, p2}, Landroidx/transition/ChangeBounds;->Q0(Z)V

    return-void
.end method

.method private O0(Landroidx/transition/g0;)V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/transition/g0;->b:Landroid/view/View;

    .line 3
    invoke-virtual {v0}, Landroid/view/View;->isLaidOut()Z

    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_0

    .line 9
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_0

    .line 15
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_1

    .line 21
    :cond_0
    iget-object v1, p1, Landroidx/transition/g0;->a:Ljava/util/Map;

    .line 23
    new-instance v2, Landroid/graphics/Rect;

    .line 25
    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    .line 28
    move-result v3

    .line 29
    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    .line 32
    move-result v4

    .line 33
    invoke-virtual {v0}, Landroid/view/View;->getRight()I

    .line 36
    move-result v5

    .line 37
    invoke-virtual {v0}, Landroid/view/View;->getBottom()I

    .line 40
    move-result v6

    .line 41
    invoke-direct {v2, v3, v4, v5, v6}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 44
    const-string v3, "android:changeBounds:bounds"

    .line 46
    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    iget-object v1, p1, Landroidx/transition/g0;->a:Ljava/util/Map;

    .line 51
    iget-object v2, p1, Landroidx/transition/g0;->b:Landroid/view/View;

    .line 53
    invoke-virtual {v2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 56
    move-result-object v2

    .line 57
    const-string v3, "android:changeBounds:parent"

    .line 59
    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    iget-boolean v1, p0, Landroidx/transition/ChangeBounds;->F2:Z

    .line 64
    if-eqz v1, :cond_1

    .line 66
    iget-object p1, p1, Landroidx/transition/g0;->a:Ljava/util/Map;

    .line 68
    const-string v1, "android:changeBounds:clip"

    .line 70
    invoke-virtual {v0}, Landroid/view/View;->getClipBounds()Landroid/graphics/Rect;

    .line 73
    move-result-object v0

    .line 74
    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    :cond_1
    return-void
.end method


# virtual methods
.method public P0()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/transition/ChangeBounds;->F2:Z

    .line 3
    return v0
.end method

.method public Q0(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/transition/ChangeBounds;->F2:Z

    .line 3
    return-void
.end method

.method public b0()[Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/transition/ChangeBounds;->L2:[Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public l(Landroidx/transition/g0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/transition/ChangeBounds;->O0(Landroidx/transition/g0;)V

    .line 4
    return-void
.end method

.method public o(Landroidx/transition/g0;)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/transition/ChangeBounds;->O0(Landroidx/transition/g0;)V

    .line 4
    iget-boolean v0, p0, Landroidx/transition/ChangeBounds;->F2:Z

    .line 6
    if-eqz v0, :cond_0

    .line 8
    iget-object v0, p1, Landroidx/transition/g0;->b:Landroid/view/View;

    .line 10
    sget v1, Landroidx/transition/p$a;->f:I

    .line 12
    invoke-virtual {v0, v1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Landroid/graphics/Rect;

    .line 18
    if-eqz v0, :cond_0

    .line 20
    iget-object p1, p1, Landroidx/transition/g0;->a:Ljava/util/Map;

    .line 22
    const-string v1, "android:changeBounds:clip"

    .line 24
    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    :cond_0
    return-void
.end method

.method public s(Landroid/view/ViewGroup;Landroidx/transition/g0;Landroidx/transition/g0;)Landroid/animation/Animator;
    .locals 23

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p2

    .line 5
    move-object/from16 v2, p3

    .line 7
    if-eqz v1, :cond_0

    .line 9
    if-nez v2, :cond_1

    .line 11
    :cond_0
    :goto_0
    const/16 v17, 0x0

    .line 13
    goto/16 :goto_d

    .line 15
    :cond_1
    iget-object v7, v1, Landroidx/transition/g0;->a:Ljava/util/Map;

    .line 17
    iget-object v8, v2, Landroidx/transition/g0;->a:Ljava/util/Map;

    .line 19
    const-string v9, "android:changeBounds:parent"

    .line 21
    invoke-interface {v7, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    move-result-object v7

    .line 25
    check-cast v7, Landroid/view/ViewGroup;

    .line 27
    invoke-interface {v8, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    move-result-object v8

    .line 31
    check-cast v8, Landroid/view/ViewGroup;

    .line 33
    if-eqz v7, :cond_0

    .line 35
    if-nez v8, :cond_2

    .line 37
    goto :goto_0

    .line 38
    :cond_2
    iget-object v10, v2, Landroidx/transition/g0;->b:Landroid/view/View;

    .line 40
    iget-object v7, v1, Landroidx/transition/g0;->a:Ljava/util/Map;

    .line 42
    const-string v8, "android:changeBounds:bounds"

    .line 44
    invoke-interface {v7, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    move-result-object v7

    .line 48
    check-cast v7, Landroid/graphics/Rect;

    .line 50
    iget-object v9, v2, Landroidx/transition/g0;->a:Ljava/util/Map;

    .line 52
    invoke-interface {v9, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    move-result-object v8

    .line 56
    check-cast v8, Landroid/graphics/Rect;

    .line 58
    iget v15, v7, Landroid/graphics/Rect;->left:I

    .line 60
    iget v9, v8, Landroid/graphics/Rect;->left:I

    .line 62
    iget v11, v7, Landroid/graphics/Rect;->top:I

    .line 64
    iget v12, v8, Landroid/graphics/Rect;->top:I

    .line 66
    iget v13, v7, Landroid/graphics/Rect;->right:I

    .line 68
    iget v14, v8, Landroid/graphics/Rect;->right:I

    .line 70
    iget v7, v7, Landroid/graphics/Rect;->bottom:I

    .line 72
    iget v8, v8, Landroid/graphics/Rect;->bottom:I

    .line 74
    const/16 p1, 0x1

    .line 76
    sub-int v5, v13, v15

    .line 78
    const/16 v16, 0x0

    .line 80
    sub-int v4, v7, v11

    .line 82
    sub-int v6, v14, v9

    .line 84
    sub-int v3, v8, v12

    .line 86
    iget-object v1, v1, Landroidx/transition/g0;->a:Ljava/util/Map;

    .line 88
    move/from16 v19, v3

    .line 90
    const-string v3, "android:changeBounds:clip"

    .line 92
    invoke-interface {v1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 95
    move-result-object v1

    .line 96
    check-cast v1, Landroid/graphics/Rect;

    .line 98
    iget-object v2, v2, Landroidx/transition/g0;->a:Ljava/util/Map;

    .line 100
    invoke-interface {v2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 103
    move-result-object v2

    .line 104
    check-cast v2, Landroid/graphics/Rect;

    .line 106
    if-eqz v5, :cond_3

    .line 108
    if-nez v4, :cond_4

    .line 110
    :cond_3
    if-eqz v6, :cond_8

    .line 112
    if-eqz v19, :cond_8

    .line 114
    :cond_4
    if-ne v15, v9, :cond_6

    .line 116
    if-eq v11, v12, :cond_5

    .line 118
    goto :goto_1

    .line 119
    :cond_5
    move/from16 v3, v16

    .line 121
    goto :goto_2

    .line 122
    :cond_6
    :goto_1
    move/from16 v3, p1

    .line 124
    :goto_2
    if-ne v13, v14, :cond_7

    .line 126
    if-eq v7, v8, :cond_9

    .line 128
    :cond_7
    add-int/lit8 v3, v3, 0x1

    .line 130
    goto :goto_3

    .line 131
    :cond_8
    move/from16 v3, v16

    .line 133
    :cond_9
    :goto_3
    if-eqz v1, :cond_a

    .line 135
    invoke-virtual {v1, v2}, Landroid/graphics/Rect;->equals(Ljava/lang/Object;)Z

    .line 138
    move-result v20

    .line 139
    if-eqz v20, :cond_b

    .line 141
    :cond_a
    if-nez v1, :cond_c

    .line 143
    if-eqz v2, :cond_c

    .line 145
    :cond_b
    add-int/lit8 v3, v3, 0x1

    .line 147
    :cond_c
    if-lez v3, :cond_0

    .line 149
    move-object/from16 p2, v1

    .line 151
    iget-boolean v1, v0, Landroidx/transition/ChangeBounds;->F2:Z

    .line 153
    if-nez v1, :cond_11

    .line 155
    invoke-static {v10, v15, v11, v13, v7}, Landroidx/transition/l0;->e(Landroid/view/View;IIII)V

    .line 158
    const/4 v1, 0x2

    .line 159
    if-ne v3, v1, :cond_e

    .line 161
    if-ne v5, v6, :cond_d

    .line 163
    move/from16 v1, v19

    .line 165
    if-ne v4, v1, :cond_d

    .line 167
    invoke-virtual {v0}, Landroidx/transition/Transition;->R()Landroidx/transition/PathMotion;

    .line 170
    move-result-object v1

    .line 171
    int-to-float v2, v15

    .line 172
    int-to-float v3, v11

    .line 173
    int-to-float v4, v9

    .line 174
    int-to-float v5, v12

    .line 175
    invoke-virtual {v1, v2, v3, v4, v5}, Landroidx/transition/PathMotion;->a(FFFF)Landroid/graphics/Path;

    .line 178
    move-result-object v1

    .line 179
    sget-object v2, Landroidx/transition/ChangeBounds;->Q2:Landroid/util/Property;

    .line 181
    const/4 v3, 0x0

    .line 182
    invoke-static {v10, v2, v3, v1}, Landroid/animation/ObjectAnimator;->ofObject(Ljava/lang/Object;Landroid/util/Property;Landroid/animation/TypeConverter;Landroid/graphics/Path;)Landroid/animation/ObjectAnimator;

    .line 185
    move-result-object v1

    .line 186
    goto/16 :goto_c

    .line 188
    :cond_d
    new-instance v1, Landroidx/transition/ChangeBounds$i;

    .line 190
    invoke-direct {v1, v10}, Landroidx/transition/ChangeBounds$i;-><init>(Landroid/view/View;)V

    .line 193
    invoke-virtual {v0}, Landroidx/transition/Transition;->R()Landroidx/transition/PathMotion;

    .line 196
    move-result-object v2

    .line 197
    int-to-float v3, v15

    .line 198
    int-to-float v4, v11

    .line 199
    int-to-float v5, v9

    .line 200
    int-to-float v6, v12

    .line 201
    invoke-virtual {v2, v3, v4, v5, v6}, Landroidx/transition/PathMotion;->a(FFFF)Landroid/graphics/Path;

    .line 204
    move-result-object v2

    .line 205
    sget-object v3, Landroidx/transition/ChangeBounds;->M2:Landroid/util/Property;

    .line 207
    const/4 v4, 0x0

    .line 208
    invoke-static {v1, v3, v4, v2}, Landroid/animation/ObjectAnimator;->ofObject(Ljava/lang/Object;Landroid/util/Property;Landroid/animation/TypeConverter;Landroid/graphics/Path;)Landroid/animation/ObjectAnimator;

    .line 211
    move-result-object v2

    .line 212
    invoke-virtual {v0}, Landroidx/transition/Transition;->R()Landroidx/transition/PathMotion;

    .line 215
    move-result-object v3

    .line 216
    int-to-float v5, v13

    .line 217
    int-to-float v6, v7

    .line 218
    int-to-float v7, v14

    .line 219
    int-to-float v8, v8

    .line 220
    invoke-virtual {v3, v5, v6, v7, v8}, Landroidx/transition/PathMotion;->a(FFFF)Landroid/graphics/Path;

    .line 223
    move-result-object v3

    .line 224
    sget-object v5, Landroidx/transition/ChangeBounds;->N2:Landroid/util/Property;

    .line 226
    invoke-static {v1, v5, v4, v3}, Landroid/animation/ObjectAnimator;->ofObject(Ljava/lang/Object;Landroid/util/Property;Landroid/animation/TypeConverter;Landroid/graphics/Path;)Landroid/animation/ObjectAnimator;

    .line 229
    move-result-object v3

    .line 230
    new-instance v4, Landroid/animation/AnimatorSet;

    .line 232
    invoke-direct {v4}, Landroid/animation/AnimatorSet;-><init>()V

    .line 235
    const/4 v5, 0x2

    .line 236
    new-array v5, v5, [Landroid/animation/Animator;

    .line 238
    aput-object v2, v5, v16

    .line 240
    aput-object v3, v5, p1

    .line 242
    invoke-virtual {v4, v5}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 245
    new-instance v2, Landroidx/transition/ChangeBounds$f;

    .line 247
    invoke-direct {v2, v0, v1}, Landroidx/transition/ChangeBounds$f;-><init>(Landroidx/transition/ChangeBounds;Landroidx/transition/ChangeBounds$i;)V

    .line 250
    invoke-virtual {v4, v2}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 253
    move-object v1, v4

    .line 254
    goto/16 :goto_c

    .line 256
    :cond_e
    if-ne v15, v9, :cond_10

    .line 258
    if-eq v11, v12, :cond_f

    .line 260
    goto :goto_4

    .line 261
    :cond_f
    invoke-virtual {v0}, Landroidx/transition/Transition;->R()Landroidx/transition/PathMotion;

    .line 264
    move-result-object v1

    .line 265
    int-to-float v2, v13

    .line 266
    int-to-float v3, v7

    .line 267
    int-to-float v4, v14

    .line 268
    int-to-float v5, v8

    .line 269
    invoke-virtual {v1, v2, v3, v4, v5}, Landroidx/transition/PathMotion;->a(FFFF)Landroid/graphics/Path;

    .line 272
    move-result-object v1

    .line 273
    sget-object v2, Landroidx/transition/ChangeBounds;->O2:Landroid/util/Property;

    .line 275
    const/4 v3, 0x0

    .line 276
    invoke-static {v10, v2, v3, v1}, Landroid/animation/ObjectAnimator;->ofObject(Ljava/lang/Object;Landroid/util/Property;Landroid/animation/TypeConverter;Landroid/graphics/Path;)Landroid/animation/ObjectAnimator;

    .line 279
    move-result-object v1

    .line 280
    goto/16 :goto_c

    .line 282
    :cond_10
    :goto_4
    invoke-virtual {v0}, Landroidx/transition/Transition;->R()Landroidx/transition/PathMotion;

    .line 285
    move-result-object v1

    .line 286
    int-to-float v2, v15

    .line 287
    int-to-float v3, v11

    .line 288
    int-to-float v4, v9

    .line 289
    int-to-float v5, v12

    .line 290
    invoke-virtual {v1, v2, v3, v4, v5}, Landroidx/transition/PathMotion;->a(FFFF)Landroid/graphics/Path;

    .line 293
    move-result-object v1

    .line 294
    sget-object v2, Landroidx/transition/ChangeBounds;->P2:Landroid/util/Property;

    .line 296
    const/4 v3, 0x0

    .line 297
    invoke-static {v10, v2, v3, v1}, Landroid/animation/ObjectAnimator;->ofObject(Ljava/lang/Object;Landroid/util/Property;Landroid/animation/TypeConverter;Landroid/graphics/Path;)Landroid/animation/ObjectAnimator;

    .line 300
    move-result-object v1

    .line 301
    goto/16 :goto_c

    .line 303
    :cond_11
    move/from16 v1, v19

    .line 305
    invoke-static {v5, v6}, Ljava/lang/Math;->max(II)I

    .line 308
    move-result v3

    .line 309
    invoke-static {v4, v1}, Ljava/lang/Math;->max(II)I

    .line 312
    move-result v18

    .line 313
    add-int/2addr v3, v15

    .line 314
    move-object/from16 p3, v2

    .line 316
    add-int v2, v11, v18

    .line 318
    invoke-static {v10, v15, v11, v3, v2}, Landroidx/transition/l0;->e(Landroid/view/View;IIII)V

    .line 321
    if-ne v15, v9, :cond_13

    .line 323
    if-eq v11, v12, :cond_12

    .line 325
    goto :goto_5

    .line 326
    :cond_12
    move/from16 v18, v7

    .line 328
    move/from16 v22, v8

    .line 330
    move/from16 v19, v9

    .line 332
    const/4 v3, 0x0

    .line 333
    goto :goto_6

    .line 334
    :cond_13
    :goto_5
    invoke-virtual {v0}, Landroidx/transition/Transition;->R()Landroidx/transition/PathMotion;

    .line 337
    move-result-object v2

    .line 338
    int-to-float v3, v15

    .line 339
    move/from16 v18, v7

    .line 341
    int-to-float v7, v11

    .line 342
    move/from16 v22, v8

    .line 344
    int-to-float v8, v9

    .line 345
    move/from16 v19, v9

    .line 347
    int-to-float v9, v12

    .line 348
    invoke-virtual {v2, v3, v7, v8, v9}, Landroidx/transition/PathMotion;->a(FFFF)Landroid/graphics/Path;

    .line 351
    move-result-object v2

    .line 352
    sget-object v3, Landroidx/transition/ChangeBounds;->Q2:Landroid/util/Property;

    .line 354
    const/4 v7, 0x0

    .line 355
    invoke-static {v10, v3, v7, v2}, Landroid/animation/ObjectAnimator;->ofObject(Ljava/lang/Object;Landroid/util/Property;Landroid/animation/TypeConverter;Landroid/graphics/Path;)Landroid/animation/ObjectAnimator;

    .line 358
    move-result-object v3

    .line 359
    :goto_6
    move/from16 v20, v12

    .line 361
    if-nez p2, :cond_14

    .line 363
    move/from16 v12, p1

    .line 365
    goto :goto_7

    .line 366
    :cond_14
    move/from16 v12, v16

    .line 368
    :goto_7
    if-eqz v12, :cond_15

    .line 370
    new-instance v2, Landroid/graphics/Rect;

    .line 372
    move/from16 v7, v16

    .line 374
    invoke-direct {v2, v7, v7, v5, v4}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 377
    goto :goto_8

    .line 378
    :cond_15
    move/from16 v7, v16

    .line 380
    move-object/from16 v2, p2

    .line 382
    :goto_8
    move/from16 v21, v14

    .line 384
    if-nez p3, :cond_16

    .line 386
    move/from16 v14, p1

    .line 388
    goto :goto_9

    .line 389
    :cond_16
    move v14, v7

    .line 390
    :goto_9
    if-eqz v14, :cond_17

    .line 392
    new-instance v4, Landroid/graphics/Rect;

    .line 394
    invoke-direct {v4, v7, v7, v6, v1}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 397
    goto :goto_a

    .line 398
    :cond_17
    move-object/from16 v4, p3

    .line 400
    :goto_a
    invoke-virtual {v2, v4}, Landroid/graphics/Rect;->equals(Ljava/lang/Object;)Z

    .line 403
    move-result v1

    .line 404
    if-nez v1, :cond_18

    .line 406
    invoke-virtual {v10, v2}, Landroid/view/View;->setClipBounds(Landroid/graphics/Rect;)V

    .line 409
    sget-object v1, Landroidx/transition/ChangeBounds;->R2:Landroidx/transition/q;

    .line 411
    filled-new-array {v2, v4}, [Ljava/lang/Object;

    .line 414
    move-result-object v5

    .line 415
    const-string v6, "clipBounds"

    .line 417
    invoke-static {v10, v6, v1, v5}, Landroid/animation/ObjectAnimator;->ofObject(Ljava/lang/Object;Ljava/lang/String;Landroid/animation/TypeEvaluator;[Ljava/lang/Object;)Landroid/animation/ObjectAnimator;

    .line 420
    move-result-object v6

    .line 421
    new-instance v9, Landroidx/transition/ChangeBounds$g;

    .line 423
    move/from16 v16, v11

    .line 425
    move/from16 v17, v13

    .line 427
    move-object v11, v2

    .line 428
    move-object v13, v4

    .line 429
    invoke-direct/range {v9 .. v22}, Landroidx/transition/ChangeBounds$g;-><init>(Landroid/view/View;Landroid/graphics/Rect;ZLandroid/graphics/Rect;ZIIIIIIII)V

    .line 432
    invoke-virtual {v6, v9}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 435
    invoke-virtual {v0, v9}, Landroidx/transition/Transition;->c(Landroidx/transition/Transition$j;)Landroidx/transition/Transition;

    .line 438
    goto :goto_b

    .line 439
    :cond_18
    const/4 v6, 0x0

    .line 440
    :goto_b
    invoke-static {v3, v6}, Landroidx/transition/f0;->c(Landroid/animation/Animator;Landroid/animation/Animator;)Landroid/animation/Animator;

    .line 443
    move-result-object v1

    .line 444
    :goto_c
    invoke-virtual {v10}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 447
    move-result-object v2

    .line 448
    instance-of v2, v2, Landroid/view/ViewGroup;

    .line 450
    if-eqz v2, :cond_19

    .line 452
    invoke-virtual {v10}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 455
    move-result-object v2

    .line 456
    check-cast v2, Landroid/view/ViewGroup;

    .line 458
    move/from16 v3, p1

    .line 460
    invoke-static {v2, v3}, Landroidx/transition/k0;->c(Landroid/view/ViewGroup;Z)V

    .line 463
    invoke-virtual {v0}, Landroidx/transition/Transition;->T()Landroidx/transition/Transition;

    .line 466
    move-result-object v3

    .line 467
    new-instance v4, Landroidx/transition/ChangeBounds$h;

    .line 469
    invoke-direct {v4, v2}, Landroidx/transition/ChangeBounds$h;-><init>(Landroid/view/ViewGroup;)V

    .line 472
    invoke-virtual {v3, v4}, Landroidx/transition/Transition;->c(Landroidx/transition/Transition$j;)Landroidx/transition/Transition;

    .line 475
    :cond_19
    return-object v1

    .line 476
    :goto_d
    return-object v17
.end method

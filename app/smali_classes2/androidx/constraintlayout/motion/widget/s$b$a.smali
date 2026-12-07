.class public Landroidx/constraintlayout/motion/widget/s$b$a;
.super Ljava/lang/Object;
.source "MotionScene.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/constraintlayout/motion/widget/s$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# static fields
.field public static final d:I = 0x1

.field public static final e:I = 0x11

.field public static final f:I = 0x10

.field public static final g:I = 0x100

.field public static final h:I = 0x1000


# instance fields
.field private final a:Landroidx/constraintlayout/motion/widget/s$b;

.field b:I

.field c:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroidx/constraintlayout/motion/widget/s$b;Lorg/xmlpull/v1/XmlPullParser;)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 2
    iput v0, p0, Landroidx/constraintlayout/motion/widget/s$b$a;->b:I

    const/16 v0, 0x11

    .line 3
    iput v0, p0, Landroidx/constraintlayout/motion/widget/s$b$a;->c:I

    .line 4
    iput-object p2, p0, Landroidx/constraintlayout/motion/widget/s$b$a;->a:Landroidx/constraintlayout/motion/widget/s$b;

    .line 5
    invoke-static {p3}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    move-result-object p2

    sget-object p3, Landroidx/constraintlayout/widget/h$c;->Ud:[I

    invoke-virtual {p1, p2, p3}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    .line 6
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->getIndexCount()I

    move-result p2

    const/4 p3, 0x0

    :goto_0
    if-ge p3, p2, :cond_2

    .line 7
    invoke-virtual {p1, p3}, Landroid/content/res/TypedArray;->getIndex(I)I

    move-result v0

    .line 8
    sget v1, Landroidx/constraintlayout/widget/h$c;->Wd:I

    if-ne v0, v1, :cond_0

    .line 9
    iget v1, p0, Landroidx/constraintlayout/motion/widget/s$b$a;->b:I

    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v0

    iput v0, p0, Landroidx/constraintlayout/motion/widget/s$b$a;->b:I

    goto :goto_1

    .line 10
    :cond_0
    sget v1, Landroidx/constraintlayout/widget/h$c;->Vd:I

    if-ne v0, v1, :cond_1

    .line 11
    iget v1, p0, Landroidx/constraintlayout/motion/widget/s$b$a;->c:I

    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v0

    iput v0, p0, Landroidx/constraintlayout/motion/widget/s$b$a;->c:I

    :cond_1
    :goto_1
    add-int/lit8 p3, p3, 0x1

    goto :goto_0

    .line 12
    :cond_2
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    return-void
.end method

.method public constructor <init>(Landroidx/constraintlayout/motion/widget/s$b;II)V
    .locals 0

    .prologue
    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    iput-object p1, p0, Landroidx/constraintlayout/motion/widget/s$b$a;->a:Landroidx/constraintlayout/motion/widget/s$b;

    .line 15
    iput p2, p0, Landroidx/constraintlayout/motion/widget/s$b$a;->b:I

    .line 16
    iput p3, p0, Landroidx/constraintlayout/motion/widget/s$b$a;->c:I

    return-void
.end method


# virtual methods
.method public a(Landroidx/constraintlayout/motion/widget/MotionLayout;ILandroidx/constraintlayout/motion/widget/s$b;)V
    .locals 6

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/motion/widget/s$b$a;->b:I

    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 10
    move-result-object p1

    .line 11
    :goto_0
    if-nez p1, :cond_1

    .line 13
    return-void

    .line 14
    :cond_1
    invoke-static {p3}, Landroidx/constraintlayout/motion/widget/s$b;->c(Landroidx/constraintlayout/motion/widget/s$b;)I

    .line 17
    move-result v0

    .line 18
    invoke-static {p3}, Landroidx/constraintlayout/motion/widget/s$b;->a(Landroidx/constraintlayout/motion/widget/s$b;)I

    .line 21
    move-result p3

    .line 22
    if-ne v0, v1, :cond_2

    .line 24
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 27
    return-void

    .line 28
    :cond_2
    iget v1, p0, Landroidx/constraintlayout/motion/widget/s$b$a;->c:I

    .line 30
    and-int/lit8 v2, v1, 0x1

    .line 32
    const/4 v3, 0x0

    .line 33
    const/4 v4, 0x1

    .line 34
    if-eqz v2, :cond_3

    .line 36
    if-ne p2, v0, :cond_3

    .line 38
    move v2, v4

    .line 39
    goto :goto_1

    .line 40
    :cond_3
    move v2, v3

    .line 41
    :goto_1
    and-int/lit16 v5, v1, 0x100

    .line 43
    if-eqz v5, :cond_4

    .line 45
    if-ne p2, v0, :cond_4

    .line 47
    move v5, v4

    .line 48
    goto :goto_2

    .line 49
    :cond_4
    move v5, v3

    .line 50
    :goto_2
    or-int/2addr v2, v5

    .line 51
    and-int/lit8 v5, v1, 0x1

    .line 53
    if-eqz v5, :cond_5

    .line 55
    if-ne p2, v0, :cond_5

    .line 57
    move v0, v4

    .line 58
    goto :goto_3

    .line 59
    :cond_5
    move v0, v3

    .line 60
    :goto_3
    or-int/2addr v0, v2

    .line 61
    and-int/lit8 v2, v1, 0x10

    .line 63
    if-eqz v2, :cond_6

    .line 65
    if-ne p2, p3, :cond_6

    .line 67
    move v2, v4

    .line 68
    goto :goto_4

    .line 69
    :cond_6
    move v2, v3

    .line 70
    :goto_4
    or-int/2addr v0, v2

    .line 71
    and-int/lit16 v1, v1, 0x1000

    .line 73
    if-eqz v1, :cond_7

    .line 75
    if-ne p2, p3, :cond_7

    .line 77
    move v3, v4

    .line 78
    :cond_7
    or-int p2, v0, v3

    .line 80
    if-eqz p2, :cond_8

    .line 82
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 85
    :cond_8
    return-void
.end method

.method b(Landroidx/constraintlayout/motion/widget/s$b;Landroidx/constraintlayout/motion/widget/MotionLayout;)Z
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s$b$a;->a:Landroidx/constraintlayout/motion/widget/s$b;

    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, p1, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    invoke-static {v0}, Landroidx/constraintlayout/motion/widget/s$b;->a(Landroidx/constraintlayout/motion/widget/s$b;)I

    .line 10
    move-result p1

    .line 11
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s$b$a;->a:Landroidx/constraintlayout/motion/widget/s$b;

    .line 13
    invoke-static {v0}, Landroidx/constraintlayout/motion/widget/s$b;->c(Landroidx/constraintlayout/motion/widget/s$b;)I

    .line 16
    move-result v0

    .line 17
    const/4 v2, -0x1

    .line 18
    const/4 v3, 0x0

    .line 19
    if-ne v0, v2, :cond_2

    .line 21
    iget p2, p2, Landroidx/constraintlayout/motion/widget/MotionLayout;->p0:I

    .line 23
    if-eq p2, p1, :cond_1

    .line 25
    return v1

    .line 26
    :cond_1
    return v3

    .line 27
    :cond_2
    iget p2, p2, Landroidx/constraintlayout/motion/widget/MotionLayout;->p0:I

    .line 29
    if-eq p2, v0, :cond_4

    .line 31
    if-ne p2, p1, :cond_3

    .line 33
    goto :goto_0

    .line 34
    :cond_3
    return v3

    .line 35
    :cond_4
    :goto_0
    return v1
.end method

.method public c(Landroidx/constraintlayout/motion/widget/MotionLayout;)V
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/motion/widget/s$b$a;->b:I

    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 6
    return-void

    .line 7
    :cond_0
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 10
    move-result-object p1

    .line 11
    if-nez p1, :cond_1

    .line 13
    return-void

    .line 14
    :cond_1
    const/4 v0, 0x0

    .line 15
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 18
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 7

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/constraintlayout/motion/widget/s$b$a;->a:Landroidx/constraintlayout/motion/widget/s$b;

    .line 3
    invoke-static {p1}, Landroidx/constraintlayout/motion/widget/s$b;->s(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/s;

    .line 6
    move-result-object p1

    .line 7
    invoke-static {p1}, Landroidx/constraintlayout/motion/widget/s;->d(Landroidx/constraintlayout/motion/widget/s;)Landroidx/constraintlayout/motion/widget/MotionLayout;

    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, Landroidx/constraintlayout/motion/widget/MotionLayout;->r1()Z

    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 17
    goto/16 :goto_5

    .line 19
    :cond_0
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s$b$a;->a:Landroidx/constraintlayout/motion/widget/s$b;

    .line 21
    invoke-static {v0}, Landroidx/constraintlayout/motion/widget/s$b;->c(Landroidx/constraintlayout/motion/widget/s$b;)I

    .line 24
    move-result v0

    .line 25
    const/4 v1, -0x1

    .line 26
    if-ne v0, v1, :cond_2

    .line 28
    invoke-virtual {p1}, Landroidx/constraintlayout/motion/widget/MotionLayout;->X0()I

    .line 31
    move-result v0

    .line 32
    if-ne v0, v1, :cond_1

    .line 34
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s$b$a;->a:Landroidx/constraintlayout/motion/widget/s$b;

    .line 36
    invoke-static {v0}, Landroidx/constraintlayout/motion/widget/s$b;->a(Landroidx/constraintlayout/motion/widget/s$b;)I

    .line 39
    move-result v0

    .line 40
    invoke-virtual {p1, v0}, Landroidx/constraintlayout/motion/widget/MotionLayout;->c2(I)V

    .line 43
    return-void

    .line 44
    :cond_1
    new-instance v1, Landroidx/constraintlayout/motion/widget/s$b;

    .line 46
    iget-object v2, p0, Landroidx/constraintlayout/motion/widget/s$b$a;->a:Landroidx/constraintlayout/motion/widget/s$b;

    .line 48
    invoke-static {v2}, Landroidx/constraintlayout/motion/widget/s$b;->s(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/s;

    .line 51
    move-result-object v2

    .line 52
    iget-object v3, p0, Landroidx/constraintlayout/motion/widget/s$b$a;->a:Landroidx/constraintlayout/motion/widget/s$b;

    .line 54
    invoke-direct {v1, v2, v3}, Landroidx/constraintlayout/motion/widget/s$b;-><init>(Landroidx/constraintlayout/motion/widget/s;Landroidx/constraintlayout/motion/widget/s$b;)V

    .line 57
    invoke-static {v1, v0}, Landroidx/constraintlayout/motion/widget/s$b;->d(Landroidx/constraintlayout/motion/widget/s$b;I)I

    .line 60
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s$b$a;->a:Landroidx/constraintlayout/motion/widget/s$b;

    .line 62
    invoke-static {v0}, Landroidx/constraintlayout/motion/widget/s$b;->a(Landroidx/constraintlayout/motion/widget/s$b;)I

    .line 65
    move-result v0

    .line 66
    invoke-static {v1, v0}, Landroidx/constraintlayout/motion/widget/s$b;->b(Landroidx/constraintlayout/motion/widget/s$b;I)I

    .line 69
    invoke-virtual {p1, v1}, Landroidx/constraintlayout/motion/widget/MotionLayout;->Q1(Landroidx/constraintlayout/motion/widget/s$b;)V

    .line 72
    invoke-virtual {p1}, Landroidx/constraintlayout/motion/widget/MotionLayout;->Y1()V

    .line 75
    return-void

    .line 76
    :cond_2
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s$b$a;->a:Landroidx/constraintlayout/motion/widget/s$b;

    .line 78
    invoke-static {v0}, Landroidx/constraintlayout/motion/widget/s$b;->s(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/s;

    .line 81
    move-result-object v0

    .line 82
    iget-object v0, v0, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 84
    iget v1, p0, Landroidx/constraintlayout/motion/widget/s$b$a;->c:I

    .line 86
    and-int/lit8 v2, v1, 0x1

    .line 88
    const/4 v3, 0x1

    .line 89
    const/4 v4, 0x0

    .line 90
    if-nez v2, :cond_4

    .line 92
    and-int/lit16 v2, v1, 0x100

    .line 94
    if-eqz v2, :cond_3

    .line 96
    goto :goto_0

    .line 97
    :cond_3
    move v2, v4

    .line 98
    goto :goto_1

    .line 99
    :cond_4
    :goto_0
    move v2, v3

    .line 100
    :goto_1
    and-int/lit8 v5, v1, 0x10

    .line 102
    if-nez v5, :cond_6

    .line 104
    and-int/lit16 v1, v1, 0x1000

    .line 106
    if-eqz v1, :cond_5

    .line 108
    goto :goto_2

    .line 109
    :cond_5
    move v1, v4

    .line 110
    goto :goto_3

    .line 111
    :cond_6
    :goto_2
    move v1, v3

    .line 112
    :goto_3
    if-eqz v2, :cond_9

    .line 114
    if-eqz v1, :cond_9

    .line 116
    iget-object v5, p0, Landroidx/constraintlayout/motion/widget/s$b$a;->a:Landroidx/constraintlayout/motion/widget/s$b;

    .line 118
    invoke-static {v5}, Landroidx/constraintlayout/motion/widget/s$b;->s(Landroidx/constraintlayout/motion/widget/s$b;)Landroidx/constraintlayout/motion/widget/s;

    .line 121
    move-result-object v5

    .line 122
    iget-object v5, v5, Landroidx/constraintlayout/motion/widget/s;->c:Landroidx/constraintlayout/motion/widget/s$b;

    .line 124
    iget-object v6, p0, Landroidx/constraintlayout/motion/widget/s$b$a;->a:Landroidx/constraintlayout/motion/widget/s$b;

    .line 126
    if-eq v5, v6, :cond_7

    .line 128
    invoke-virtual {p1, v6}, Landroidx/constraintlayout/motion/widget/MotionLayout;->Q1(Landroidx/constraintlayout/motion/widget/s$b;)V

    .line 131
    :cond_7
    invoke-virtual {p1}, Landroidx/constraintlayout/motion/widget/MotionLayout;->X0()I

    .line 134
    move-result v5

    .line 135
    invoke-virtual {p1}, Landroidx/constraintlayout/motion/widget/MotionLayout;->a1()I

    .line 138
    move-result v6

    .line 139
    if-eq v5, v6, :cond_a

    .line 141
    invoke-virtual {p1}, Landroidx/constraintlayout/motion/widget/MotionLayout;->e1()F

    .line 144
    move-result v5

    .line 145
    const/high16 v6, 0x3f000000    # 0.5f

    .line 147
    cmpl-float v5, v5, v6

    .line 149
    if-lez v5, :cond_8

    .line 151
    goto :goto_4

    .line 152
    :cond_8
    move v1, v4

    .line 153
    :cond_9
    move v4, v2

    .line 154
    :cond_a
    :goto_4
    invoke-virtual {p0, v0, p1}, Landroidx/constraintlayout/motion/widget/s$b$a;->b(Landroidx/constraintlayout/motion/widget/s$b;Landroidx/constraintlayout/motion/widget/MotionLayout;)Z

    .line 157
    move-result v0

    .line 158
    if-eqz v0, :cond_e

    .line 160
    if-eqz v4, :cond_b

    .line 162
    iget v0, p0, Landroidx/constraintlayout/motion/widget/s$b$a;->c:I

    .line 164
    and-int/2addr v0, v3

    .line 165
    if-eqz v0, :cond_b

    .line 167
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s$b$a;->a:Landroidx/constraintlayout/motion/widget/s$b;

    .line 169
    invoke-virtual {p1, v0}, Landroidx/constraintlayout/motion/widget/MotionLayout;->Q1(Landroidx/constraintlayout/motion/widget/s$b;)V

    .line 172
    invoke-virtual {p1}, Landroidx/constraintlayout/motion/widget/MotionLayout;->Y1()V

    .line 175
    return-void

    .line 176
    :cond_b
    if-eqz v1, :cond_c

    .line 178
    iget v0, p0, Landroidx/constraintlayout/motion/widget/s$b$a;->c:I

    .line 180
    and-int/lit8 v0, v0, 0x10

    .line 182
    if-eqz v0, :cond_c

    .line 184
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s$b$a;->a:Landroidx/constraintlayout/motion/widget/s$b;

    .line 186
    invoke-virtual {p1, v0}, Landroidx/constraintlayout/motion/widget/MotionLayout;->Q1(Landroidx/constraintlayout/motion/widget/s$b;)V

    .line 189
    invoke-virtual {p1}, Landroidx/constraintlayout/motion/widget/MotionLayout;->a2()V

    .line 192
    return-void

    .line 193
    :cond_c
    if-eqz v4, :cond_d

    .line 195
    iget v0, p0, Landroidx/constraintlayout/motion/widget/s$b$a;->c:I

    .line 197
    and-int/lit16 v0, v0, 0x100

    .line 199
    if-eqz v0, :cond_d

    .line 201
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s$b$a;->a:Landroidx/constraintlayout/motion/widget/s$b;

    .line 203
    invoke-virtual {p1, v0}, Landroidx/constraintlayout/motion/widget/MotionLayout;->Q1(Landroidx/constraintlayout/motion/widget/s$b;)V

    .line 206
    const/high16 v0, 0x3f800000    # 1.0f

    .line 208
    invoke-virtual {p1, v0}, Landroidx/constraintlayout/motion/widget/MotionLayout;->J1(F)V

    .line 211
    return-void

    .line 212
    :cond_d
    if-eqz v1, :cond_e

    .line 214
    iget v0, p0, Landroidx/constraintlayout/motion/widget/s$b$a;->c:I

    .line 216
    and-int/lit16 v0, v0, 0x1000

    .line 218
    if-eqz v0, :cond_e

    .line 220
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/s$b$a;->a:Landroidx/constraintlayout/motion/widget/s$b;

    .line 222
    invoke-virtual {p1, v0}, Landroidx/constraintlayout/motion/widget/MotionLayout;->Q1(Landroidx/constraintlayout/motion/widget/s$b;)V

    .line 225
    const/4 v0, 0x0

    .line 226
    invoke-virtual {p1, v0}, Landroidx/constraintlayout/motion/widget/MotionLayout;->J1(F)V

    .line 229
    :cond_e
    :goto_5
    return-void
.end method

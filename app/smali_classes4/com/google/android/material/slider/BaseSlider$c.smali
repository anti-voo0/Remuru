.class public Lcom/google/android/material/slider/BaseSlider$c;
.super Landroidx/customview/widget/a;
.source "BaseSlider.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/material/slider/BaseSlider;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation


# instance fields
.field private final q:Lcom/google/android/material/slider/BaseSlider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/android/material/slider/BaseSlider<",
            "***>;"
        }
    .end annotation
.end field

.field final r:Landroid/graphics/Rect;


# direct methods
.method constructor <init>(Lcom/google/android/material/slider/BaseSlider;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/material/slider/BaseSlider<",
            "***>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/customview/widget/a;-><init>(Landroid/view/View;)V

    .line 4
    new-instance v0, Landroid/graphics/Rect;

    .line 6
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 9
    iput-object v0, p0, Lcom/google/android/material/slider/BaseSlider$c;->r:Landroid/graphics/Rect;

    .line 11
    iput-object p1, p0, Lcom/google/android/material/slider/BaseSlider$c;->q:Lcom/google/android/material/slider/BaseSlider;

    .line 13
    return-void
.end method

.method private O(I)Ljava/lang/String;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/slider/BaseSlider$c;->q:Lcom/google/android/material/slider/BaseSlider;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/slider/BaseSlider;->a1()Ljava/util/List;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/util/ArrayList;

    .line 9
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 12
    move-result v0

    .line 13
    add-int/lit8 v0, v0, -0x1

    .line 15
    if-ne p1, v0, :cond_0

    .line 17
    iget-object p1, p0, Lcom/google/android/material/slider/BaseSlider$c;->q:Lcom/google/android/material/slider/BaseSlider;

    .line 19
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 22
    move-result-object p1

    .line 23
    sget v0, Lk5/a$m;->d0:I

    .line 25
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 28
    move-result-object p1

    .line 29
    return-object p1

    .line 30
    :cond_0
    if-nez p1, :cond_1

    .line 32
    iget-object p1, p0, Lcom/google/android/material/slider/BaseSlider$c;->q:Lcom/google/android/material/slider/BaseSlider;

    .line 34
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 37
    move-result-object p1

    .line 38
    sget v0, Lk5/a$m;->e0:I

    .line 40
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 43
    move-result-object p1

    .line 44
    return-object p1

    .line 45
    :cond_1
    const-string p1, ""

    .line 47
    return-object p1
.end method


# virtual methods
.method protected A(IILandroid/os/Bundle;)Z
    .locals 3
    .param p3    # Landroid/os/Bundle;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/slider/BaseSlider$c;->q:Lcom/google/android/material/slider/BaseSlider;

    .line 3
    invoke-virtual {v0}, Landroid/view/View;->isEnabled()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    goto/16 :goto_0

    .line 11
    :cond_0
    const/16 v0, 0x1000

    .line 13
    const/4 v1, 0x1

    .line 14
    const/16 v2, 0x2000

    .line 16
    if-eq p2, v0, :cond_3

    .line 18
    if-eq p2, v2, :cond_3

    .line 20
    const v0, 0x102003d

    .line 23
    if-eq p2, v0, :cond_1

    .line 25
    goto/16 :goto_0

    .line 27
    :cond_1
    if-eqz p3, :cond_6

    .line 29
    const-string p2, "android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE"

    .line 31
    invoke-virtual {p3, p2}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 34
    move-result v0

    .line 35
    if-nez v0, :cond_2

    .line 37
    goto :goto_0

    .line 38
    :cond_2
    invoke-virtual {p3, p2}, Landroid/os/Bundle;->getFloat(Ljava/lang/String;)F

    .line 41
    move-result p2

    .line 42
    iget-object p3, p0, Lcom/google/android/material/slider/BaseSlider$c;->q:Lcom/google/android/material/slider/BaseSlider;

    .line 44
    invoke-static {p3, p1, p2}, Lcom/google/android/material/slider/BaseSlider;->j(Lcom/google/android/material/slider/BaseSlider;IF)Z

    .line 47
    move-result p1

    .line 48
    if-eqz p1, :cond_6

    .line 50
    iget-object p1, p0, Lcom/google/android/material/slider/BaseSlider$c;->q:Lcom/google/android/material/slider/BaseSlider;

    .line 52
    invoke-static {p1}, Lcom/google/android/material/slider/BaseSlider;->k(Lcom/google/android/material/slider/BaseSlider;)V

    .line 55
    iget-object p1, p0, Lcom/google/android/material/slider/BaseSlider$c;->q:Lcom/google/android/material/slider/BaseSlider;

    .line 57
    invoke-virtual {p1}, Landroid/view/View;->postInvalidate()V

    .line 60
    return v1

    .line 61
    :cond_3
    iget-object p3, p0, Lcom/google/android/material/slider/BaseSlider$c;->q:Lcom/google/android/material/slider/BaseSlider;

    .line 63
    const/16 v0, 0x14

    .line 65
    invoke-static {p3, v0}, Lcom/google/android/material/slider/BaseSlider;->l(Lcom/google/android/material/slider/BaseSlider;I)F

    .line 68
    move-result p3

    .line 69
    if-ne p2, v2, :cond_4

    .line 71
    neg-float p3, p3

    .line 72
    :cond_4
    iget-object p2, p0, Lcom/google/android/material/slider/BaseSlider$c;->q:Lcom/google/android/material/slider/BaseSlider;

    .line 74
    invoke-virtual {p2}, Lcom/google/android/material/slider/BaseSlider;->q1()Z

    .line 77
    move-result p2

    .line 78
    if-eqz p2, :cond_5

    .line 80
    neg-float p3, p3

    .line 81
    :cond_5
    iget-object p2, p0, Lcom/google/android/material/slider/BaseSlider$c;->q:Lcom/google/android/material/slider/BaseSlider;

    .line 83
    invoke-virtual {p2}, Lcom/google/android/material/slider/BaseSlider;->a1()Ljava/util/List;

    .line 86
    move-result-object p2

    .line 87
    check-cast p2, Ljava/util/ArrayList;

    .line 89
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 92
    move-result-object p2

    .line 93
    check-cast p2, Ljava/lang/Float;

    .line 95
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 98
    move-result p2

    .line 99
    add-float/2addr p2, p3

    .line 100
    iget-object p3, p0, Lcom/google/android/material/slider/BaseSlider$c;->q:Lcom/google/android/material/slider/BaseSlider;

    .line 102
    invoke-virtual {p3}, Lcom/google/android/material/slider/BaseSlider;->W0()F

    .line 105
    move-result p3

    .line 106
    iget-object v0, p0, Lcom/google/android/material/slider/BaseSlider$c;->q:Lcom/google/android/material/slider/BaseSlider;

    .line 108
    invoke-virtual {v0}, Lcom/google/android/material/slider/BaseSlider;->Z0()F

    .line 111
    move-result v0

    .line 112
    invoke-static {p2, p3, v0}, Lo1/a;->d(FFF)F

    .line 115
    move-result p2

    .line 116
    iget-object p3, p0, Lcom/google/android/material/slider/BaseSlider$c;->q:Lcom/google/android/material/slider/BaseSlider;

    .line 118
    invoke-static {p3, p1, p2}, Lcom/google/android/material/slider/BaseSlider;->j(Lcom/google/android/material/slider/BaseSlider;IF)Z

    .line 121
    move-result p2

    .line 122
    if-eqz p2, :cond_6

    .line 124
    iget-object p2, p0, Lcom/google/android/material/slider/BaseSlider$c;->q:Lcom/google/android/material/slider/BaseSlider;

    .line 126
    invoke-virtual {p2, p1}, Lcom/google/android/material/slider/BaseSlider;->O1(I)V

    .line 129
    iget-object p1, p0, Lcom/google/android/material/slider/BaseSlider$c;->q:Lcom/google/android/material/slider/BaseSlider;

    .line 131
    invoke-virtual {p1}, Lcom/google/android/material/slider/BaseSlider;->N1()V

    .line 134
    iget-object p1, p0, Lcom/google/android/material/slider/BaseSlider$c;->q:Lcom/google/android/material/slider/BaseSlider;

    .line 136
    invoke-static {p1}, Lcom/google/android/material/slider/BaseSlider;->k(Lcom/google/android/material/slider/BaseSlider;)V

    .line 139
    iget-object p1, p0, Lcom/google/android/material/slider/BaseSlider$c;->q:Lcom/google/android/material/slider/BaseSlider;

    .line 141
    invoke-virtual {p1}, Landroid/view/View;->postInvalidate()V

    .line 144
    return v1

    .line 145
    :cond_6
    :goto_0
    const/4 p1, 0x0

    .line 146
    return p1
.end method

.method protected E(ILandroidx/core/view/accessibility/b0;)V
    .locals 8
    .param p2    # Landroidx/core/view/accessibility/b0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    sget-object v0, Landroidx/core/view/accessibility/b0$a;->M:Landroidx/core/view/accessibility/b0$a;

    .line 3
    invoke-virtual {p2, v0}, Landroidx/core/view/accessibility/b0;->b(Landroidx/core/view/accessibility/b0$a;)V

    .line 6
    iget-object v0, p0, Lcom/google/android/material/slider/BaseSlider$c;->q:Lcom/google/android/material/slider/BaseSlider;

    .line 8
    invoke-virtual {v0}, Lcom/google/android/material/slider/BaseSlider;->a1()Ljava/util/List;

    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Ljava/util/ArrayList;

    .line 14
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 17
    move-result-object v1

    .line 18
    check-cast v1, Ljava/lang/Float;

    .line 20
    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    .line 23
    move-result v2

    .line 24
    iget-object v3, p0, Lcom/google/android/material/slider/BaseSlider$c;->q:Lcom/google/android/material/slider/BaseSlider;

    .line 26
    invoke-virtual {v3}, Lcom/google/android/material/slider/BaseSlider;->W0()F

    .line 29
    move-result v3

    .line 30
    iget-object v4, p0, Lcom/google/android/material/slider/BaseSlider$c;->q:Lcom/google/android/material/slider/BaseSlider;

    .line 32
    invoke-virtual {v4}, Lcom/google/android/material/slider/BaseSlider;->Z0()F

    .line 35
    move-result v4

    .line 36
    iget-object v5, p0, Lcom/google/android/material/slider/BaseSlider$c;->q:Lcom/google/android/material/slider/BaseSlider;

    .line 38
    invoke-virtual {v5}, Landroid/view/View;->isEnabled()Z

    .line 41
    move-result v5

    .line 42
    if-eqz v5, :cond_1

    .line 44
    cmpl-float v5, v2, v3

    .line 46
    if-lez v5, :cond_0

    .line 48
    const/16 v5, 0x2000

    .line 50
    invoke-virtual {p2, v5}, Landroidx/core/view/accessibility/b0;->a(I)V

    .line 53
    :cond_0
    cmpg-float v5, v2, v4

    .line 55
    if-gez v5, :cond_1

    .line 57
    const/16 v5, 0x1000

    .line 59
    invoke-virtual {p2, v5}, Landroidx/core/view/accessibility/b0;->a(I)V

    .line 62
    :cond_1
    invoke-static {}, Ljava/text/NumberFormat;->getNumberInstance()Ljava/text/NumberFormat;

    .line 65
    move-result-object v5

    .line 66
    const/4 v6, 0x2

    .line 67
    invoke-virtual {v5, v6}, Ljava/text/NumberFormat;->setMaximumFractionDigits(I)V

    .line 70
    float-to-double v6, v3

    .line 71
    :try_start_0
    invoke-virtual {v5, v6, v7}, Ljava/text/NumberFormat;->format(D)Ljava/lang/String;

    .line 74
    move-result-object v6

    .line 75
    invoke-virtual {v5, v6}, Ljava/text/NumberFormat;->parse(Ljava/lang/String;)Ljava/lang/Number;

    .line 78
    move-result-object v6

    .line 79
    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    .line 82
    move-result v3

    .line 83
    float-to-double v6, v4

    .line 84
    invoke-virtual {v5, v6, v7}, Ljava/text/NumberFormat;->format(D)Ljava/lang/String;

    .line 87
    move-result-object v6

    .line 88
    invoke-virtual {v5, v6}, Ljava/text/NumberFormat;->parse(Ljava/lang/String;)Ljava/lang/Number;

    .line 91
    move-result-object v6

    .line 92
    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    .line 95
    move-result v4

    .line 96
    float-to-double v6, v2

    .line 97
    invoke-virtual {v5, v6, v7}, Ljava/text/NumberFormat;->format(D)Ljava/lang/String;

    .line 100
    move-result-object v6

    .line 101
    invoke-virtual {v5, v6}, Ljava/text/NumberFormat;->parse(Ljava/lang/String;)Ljava/lang/Number;

    .line 104
    move-result-object v5

    .line 105
    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    .line 108
    move-result v2
    :try_end_0
    .catch Ljava/text/ParseException; {:try_start_0 .. :try_end_0} :catch_0

    .line 109
    goto :goto_0

    .line 110
    :catch_0
    invoke-static {}, Lcom/google/android/material/slider/BaseSlider;->h()Ljava/lang/String;

    .line 113
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 116
    move-result-object v5

    .line 117
    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 120
    move-result-object v6

    .line 121
    filled-new-array {v1, v5, v6}, [Ljava/lang/Object;

    .line 124
    move-result-object v1

    .line 125
    const-string v5, "Error parsing value(%s), valueFrom(%s), and valueTo(%s) into a float."

    .line 127
    invoke-static {v5, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 130
    :goto_0
    const/4 v1, 0x1

    .line 131
    invoke-static {v1, v3, v4, v2}, Landroidx/core/view/accessibility/b0$h;->e(IFFF)Landroidx/core/view/accessibility/b0$h;

    .line 134
    move-result-object v3

    .line 135
    invoke-virtual {p2, v3}, Landroidx/core/view/accessibility/b0;->V1(Landroidx/core/view/accessibility/b0$h;)V

    .line 138
    const-class v3, Landroid/widget/SeekBar;

    .line 140
    invoke-virtual {v3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 143
    move-result-object v3

    .line 144
    invoke-virtual {p2, v3}, Landroidx/core/view/accessibility/b0;->k1(Ljava/lang/CharSequence;)V

    .line 147
    new-instance v3, Ljava/lang/StringBuilder;

    .line 149
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 152
    iget-object v4, p0, Lcom/google/android/material/slider/BaseSlider$c;->q:Lcom/google/android/material/slider/BaseSlider;

    .line 154
    invoke-virtual {v4}, Landroid/view/View;->getContentDescription()Ljava/lang/CharSequence;

    .line 157
    move-result-object v4

    .line 158
    if-eqz v4, :cond_2

    .line 160
    iget-object v4, p0, Lcom/google/android/material/slider/BaseSlider$c;->q:Lcom/google/android/material/slider/BaseSlider;

    .line 162
    invoke-virtual {v4}, Landroid/view/View;->getContentDescription()Ljava/lang/CharSequence;

    .line 165
    move-result-object v4

    .line 166
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 169
    const-string v4, ","

    .line 171
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 174
    :cond_2
    iget-object v4, p0, Lcom/google/android/material/slider/BaseSlider$c;->q:Lcom/google/android/material/slider/BaseSlider;

    .line 176
    invoke-static {v4, v2}, Lcom/google/android/material/slider/BaseSlider;->i(Lcom/google/android/material/slider/BaseSlider;F)Ljava/lang/String;

    .line 179
    move-result-object v2

    .line 180
    iget-object v4, p0, Lcom/google/android/material/slider/BaseSlider$c;->q:Lcom/google/android/material/slider/BaseSlider;

    .line 182
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 185
    move-result-object v4

    .line 186
    sget v5, Lk5/a$m;->f0:I

    .line 188
    invoke-virtual {v4, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 191
    move-result-object v4

    .line 192
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 195
    move-result v0

    .line 196
    if-le v0, v1, :cond_3

    .line 198
    invoke-direct {p0, p1}, Lcom/google/android/material/slider/BaseSlider$c;->O(I)Ljava/lang/String;

    .line 201
    move-result-object v4

    .line 202
    :cond_3
    iget-object v0, p0, Lcom/google/android/material/slider/BaseSlider$c;->q:Lcom/google/android/material/slider/BaseSlider;

    .line 204
    invoke-static {v0}, Landroidx/core/view/y1;->A0(Landroid/view/View;)Ljava/lang/CharSequence;

    .line 207
    move-result-object v0

    .line 208
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 211
    move-result v1

    .line 212
    if-nez v1, :cond_4

    .line 214
    invoke-virtual {p2, v0}, Landroidx/core/view/accessibility/b0;->e2(Ljava/lang/CharSequence;)V

    .line 217
    goto :goto_1

    .line 218
    :cond_4
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 221
    move-result-object v0

    .line 222
    const-string v1, "%s, %s"

    .line 224
    filled-new-array {v4, v2}, [Ljava/lang/Object;

    .line 227
    move-result-object v2

    .line 228
    invoke-static {v0, v1, v2}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 231
    move-result-object v0

    .line 232
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 235
    :goto_1
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 238
    move-result-object v0

    .line 239
    invoke-virtual {p2, v0}, Landroidx/core/view/accessibility/b0;->p1(Ljava/lang/CharSequence;)V

    .line 242
    iget-object v0, p0, Lcom/google/android/material/slider/BaseSlider$c;->q:Lcom/google/android/material/slider/BaseSlider;

    .line 244
    iget-object v1, p0, Lcom/google/android/material/slider/BaseSlider$c;->r:Landroid/graphics/Rect;

    .line 246
    invoke-virtual {v0, p1, v1}, Lcom/google/android/material/slider/BaseSlider;->f3(ILandroid/graphics/Rect;)V

    .line 249
    iget-object p1, p0, Lcom/google/android/material/slider/BaseSlider$c;->r:Landroid/graphics/Rect;

    .line 251
    invoke-virtual {p2, p1}, Landroidx/core/view/accessibility/b0;->e1(Landroid/graphics/Rect;)V

    .line 254
    return-void
.end method

.method protected p(FF)I
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/google/android/material/slider/BaseSlider$c;->q:Lcom/google/android/material/slider/BaseSlider;

    .line 4
    invoke-virtual {v1}, Lcom/google/android/material/slider/BaseSlider;->a1()Ljava/util/List;

    .line 7
    move-result-object v1

    .line 8
    check-cast v1, Ljava/util/ArrayList;

    .line 10
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 13
    move-result v1

    .line 14
    if-ge v0, v1, :cond_1

    .line 16
    iget-object v1, p0, Lcom/google/android/material/slider/BaseSlider$c;->q:Lcom/google/android/material/slider/BaseSlider;

    .line 18
    iget-object v2, p0, Lcom/google/android/material/slider/BaseSlider$c;->r:Landroid/graphics/Rect;

    .line 20
    invoke-virtual {v1, v0, v2}, Lcom/google/android/material/slider/BaseSlider;->f3(ILandroid/graphics/Rect;)V

    .line 23
    iget-object v1, p0, Lcom/google/android/material/slider/BaseSlider$c;->r:Landroid/graphics/Rect;

    .line 25
    float-to-int v2, p1

    .line 26
    float-to-int v3, p2

    .line 27
    invoke-virtual {v1, v2, v3}, Landroid/graphics/Rect;->contains(II)Z

    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_0

    .line 33
    return v0

    .line 34
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const/4 p1, -0x1

    .line 38
    return p1
.end method

.method protected q(Ljava/util/List;)V
    .locals 2
    .param p1    # Ljava/util/List;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/google/android/material/slider/BaseSlider$c;->q:Lcom/google/android/material/slider/BaseSlider;

    .line 4
    invoke-virtual {v1}, Lcom/google/android/material/slider/BaseSlider;->a1()Ljava/util/List;

    .line 7
    move-result-object v1

    .line 8
    check-cast v1, Ljava/util/ArrayList;

    .line 10
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 13
    move-result v1

    .line 14
    if-ge v0, v1, :cond_0

    .line 16
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 19
    move-result-object v1

    .line 20
    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 23
    add-int/lit8 v0, v0, 0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    return-void
.end method

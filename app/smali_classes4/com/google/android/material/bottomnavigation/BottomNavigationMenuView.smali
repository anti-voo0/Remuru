.class public Lcom/google/android/material/bottomnavigation/BottomNavigationMenuView;
.super Lcom/google/android/material/navigation/NavigationBarMenuView;
.source "BottomNavigationMenuView.java"


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation


# instance fields
.field private final H2:I

.field private final I2:I

.field private final J2:I

.field private final K2:I

.field private L2:Z

.field private final M2:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/material/navigation/NavigationBarMenuView;-><init>(Landroid/content/Context;)V

    .line 4
    new-instance p1, Ljava/util/ArrayList;

    .line 6
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 9
    iput-object p1, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationMenuView;->M2:Ljava/util/List;

    .line 11
    new-instance p1, Landroid/widget/FrameLayout$LayoutParams;

    .line 13
    const/4 v0, -0x2

    .line 14
    invoke-direct {p1, v0, v0}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 17
    const/16 v0, 0x11

    .line 19
    iput v0, p1, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 21
    invoke-virtual {p0, p1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 24
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 27
    move-result-object p1

    .line 28
    sget v0, Lk5/a$f;->l:I

    .line 30
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 33
    move-result v0

    .line 34
    iput v0, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationMenuView;->H2:I

    .line 36
    sget v0, Lk5/a$f;->m:I

    .line 38
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 41
    move-result v0

    .line 42
    iput v0, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationMenuView;->I2:I

    .line 44
    sget v0, Lk5/a$f;->f:I

    .line 46
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 49
    move-result v0

    .line 50
    iput v0, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationMenuView;->J2:I

    .line 52
    sget v0, Lk5/a$f;->g:I

    .line 54
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 57
    move-result p1

    .line 58
    iput p1, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationMenuView;->K2:I

    .line 60
    return-void
.end method


# virtual methods
.method public V0()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationMenuView;->L2:Z

    .line 3
    return v0
.end method

.method public W0(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationMenuView;->L2:Z

    .line 3
    return-void
.end method

.method protected i(Landroid/content/Context;)Lcom/google/android/material/navigation/NavigationBarItemView;
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/bottomnavigation/BottomNavigationItemView;

    .line 3
    invoke-direct {v0, p1}, Lcom/google/android/material/navigation/NavigationBarItemView;-><init>(Landroid/content/Context;)V

    .line 6
    return-object v0
.end method

.method protected onLayout(ZIIII)V
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 4
    move-result p1

    .line 5
    sub-int/2addr p4, p2

    .line 6
    sub-int/2addr p5, p3

    .line 7
    const/4 p2, 0x0

    .line 8
    move p3, p2

    .line 9
    move v0, p3

    .line 10
    :goto_0
    if-ge p3, p1, :cond_2

    .line 12
    invoke-virtual {p0, p3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    .line 19
    move-result v2

    .line 20
    const/16 v3, 0x8

    .line 22
    if-ne v2, v3, :cond_0

    .line 24
    goto :goto_2

    .line 25
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getLayoutDirection()I

    .line 28
    move-result v2

    .line 29
    const/4 v3, 0x1

    .line 30
    if-ne v2, v3, :cond_1

    .line 32
    sub-int v2, p4, v0

    .line 34
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredWidth()I

    .line 37
    move-result v3

    .line 38
    sub-int v3, v2, v3

    .line 40
    invoke-virtual {v1, v3, p2, v2, p5}, Landroid/view/View;->layout(IIII)V

    .line 43
    goto :goto_1

    .line 44
    :cond_1
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredWidth()I

    .line 47
    move-result v2

    .line 48
    add-int/2addr v2, v0

    .line 49
    invoke-virtual {v1, v0, p2, v2, p5}, Landroid/view/View;->layout(IIII)V

    .line 52
    :goto_1
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredWidth()I

    .line 55
    move-result v1

    .line 56
    add-int/2addr v0, v1

    .line 57
    :goto_2
    add-int/lit8 p3, p3, 0x1

    .line 59
    goto :goto_0

    .line 60
    :cond_2
    return-void
.end method

.method protected onMeasure(II)V
    .locals 10

    .prologue
    .line 1
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 4
    move-result p1

    .line 5
    invoke-virtual {p0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->o()I

    .line 8
    move-result v0

    .line 9
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 12
    move-result v1

    .line 13
    iget-object v2, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationMenuView;->M2:Ljava/util/List;

    .line 15
    invoke-interface {v2}, Ljava/util/List;->clear()V

    .line 18
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 21
    move-result p2

    .line 22
    const/high16 v2, -0x80000000

    .line 24
    invoke-static {p2, v2}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 27
    move-result p2

    .line 28
    invoke-virtual {p0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->F()I

    .line 31
    move-result v3

    .line 32
    const/high16 v4, 0x40000000    # 2.0f

    .line 34
    const/16 v5, 0x8

    .line 36
    const/4 v6, 0x1

    .line 37
    const/4 v7, 0x0

    .line 38
    if-nez v3, :cond_c

    .line 40
    invoke-virtual {p0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->O()I

    .line 43
    move-result v3

    .line 44
    invoke-virtual {p0, v3, v0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->Y(II)Z

    .line 47
    move-result v3

    .line 48
    if-eqz v3, :cond_6

    .line 50
    invoke-virtual {p0}, Lcom/google/android/material/bottomnavigation/BottomNavigationMenuView;->V0()Z

    .line 53
    move-result v3

    .line 54
    if-eqz v3, :cond_6

    .line 56
    invoke-virtual {p0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->U()I

    .line 59
    move-result v3

    .line 60
    invoke-virtual {p0, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 63
    move-result-object v3

    .line 64
    iget v8, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationMenuView;->K2:I

    .line 66
    invoke-virtual {v3}, Landroid/view/View;->getVisibility()I

    .line 69
    move-result v9

    .line 70
    if-eq v9, v5, :cond_0

    .line 72
    iget v9, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationMenuView;->J2:I

    .line 74
    invoke-static {v9, v2}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 77
    move-result v2

    .line 78
    invoke-virtual {v3, v2, p2}, Landroid/view/View;->measure(II)V

    .line 81
    invoke-virtual {v3}, Landroid/view/View;->getMeasuredWidth()I

    .line 84
    move-result v2

    .line 85
    invoke-static {v8, v2}, Ljava/lang/Math;->max(II)I

    .line 88
    move-result v8

    .line 89
    :cond_0
    invoke-virtual {v3}, Landroid/view/View;->getVisibility()I

    .line 92
    move-result v2

    .line 93
    if-eq v2, v5, :cond_1

    .line 95
    move v2, v6

    .line 96
    goto :goto_0

    .line 97
    :cond_1
    move v2, v7

    .line 98
    :goto_0
    sub-int/2addr v0, v2

    .line 99
    iget v2, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationMenuView;->I2:I

    .line 101
    mul-int/2addr v2, v0

    .line 102
    sub-int v2, p1, v2

    .line 104
    iget v3, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationMenuView;->J2:I

    .line 106
    invoke-static {v8, v3}, Ljava/lang/Math;->min(II)I

    .line 109
    move-result v3

    .line 110
    invoke-static {v2, v3}, Ljava/lang/Math;->min(II)I

    .line 113
    move-result v2

    .line 114
    sub-int/2addr p1, v2

    .line 115
    if-nez v0, :cond_2

    .line 117
    goto :goto_1

    .line 118
    :cond_2
    move v6, v0

    .line 119
    :goto_1
    div-int v3, p1, v6

    .line 121
    iget v6, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationMenuView;->H2:I

    .line 123
    invoke-static {v3, v6}, Ljava/lang/Math;->min(II)I

    .line 126
    move-result v3

    .line 127
    mul-int/2addr v0, v3

    .line 128
    sub-int/2addr p1, v0

    .line 129
    move v0, v7

    .line 130
    :goto_2
    if-ge v0, v1, :cond_a

    .line 132
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 135
    move-result-object v6

    .line 136
    invoke-virtual {v6}, Landroid/view/View;->getVisibility()I

    .line 139
    move-result v6

    .line 140
    if-eq v6, v5, :cond_4

    .line 142
    invoke-virtual {p0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->U()I

    .line 145
    move-result v6

    .line 146
    if-ne v0, v6, :cond_3

    .line 148
    move v6, v2

    .line 149
    goto :goto_3

    .line 150
    :cond_3
    move v6, v3

    .line 151
    :goto_3
    if-lez p1, :cond_5

    .line 153
    add-int/lit8 v6, v6, 0x1

    .line 155
    add-int/lit8 p1, p1, -0x1

    .line 157
    goto :goto_4

    .line 158
    :cond_4
    move v6, v7

    .line 159
    :cond_5
    :goto_4
    iget-object v8, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationMenuView;->M2:Ljava/util/List;

    .line 161
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 164
    move-result-object v6

    .line 165
    invoke-interface {v8, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 168
    add-int/lit8 v0, v0, 0x1

    .line 170
    goto :goto_2

    .line 171
    :cond_6
    if-nez v0, :cond_7

    .line 173
    goto :goto_5

    .line 174
    :cond_7
    move v6, v0

    .line 175
    :goto_5
    div-int v2, p1, v6

    .line 177
    iget v3, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationMenuView;->J2:I

    .line 179
    invoke-static {v2, v3}, Ljava/lang/Math;->min(II)I

    .line 182
    move-result v2

    .line 183
    mul-int/2addr v0, v2

    .line 184
    sub-int/2addr p1, v0

    .line 185
    move v0, v7

    .line 186
    :goto_6
    if-ge v0, v1, :cond_a

    .line 188
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 191
    move-result-object v3

    .line 192
    invoke-virtual {v3}, Landroid/view/View;->getVisibility()I

    .line 195
    move-result v3

    .line 196
    if-eq v3, v5, :cond_9

    .line 198
    if-lez p1, :cond_8

    .line 200
    add-int/lit8 v3, v2, 0x1

    .line 202
    add-int/lit8 p1, p1, -0x1

    .line 204
    goto :goto_7

    .line 205
    :cond_8
    move v3, v2

    .line 206
    goto :goto_7

    .line 207
    :cond_9
    move v3, v7

    .line 208
    :goto_7
    iget-object v6, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationMenuView;->M2:Ljava/util/List;

    .line 210
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 213
    move-result-object v3

    .line 214
    invoke-interface {v6, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 217
    add-int/lit8 v0, v0, 0x1

    .line 219
    goto :goto_6

    .line 220
    :cond_a
    move p1, v7

    .line 221
    move v0, p1

    .line 222
    :goto_8
    if-ge v7, v1, :cond_11

    .line 224
    invoke-virtual {p0, v7}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 227
    move-result-object v2

    .line 228
    invoke-virtual {v2}, Landroid/view/View;->getVisibility()I

    .line 231
    move-result v3

    .line 232
    if-ne v3, v5, :cond_b

    .line 234
    goto :goto_9

    .line 235
    :cond_b
    iget-object v3, p0, Lcom/google/android/material/bottomnavigation/BottomNavigationMenuView;->M2:Ljava/util/List;

    .line 237
    invoke-interface {v3, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 240
    move-result-object v3

    .line 241
    check-cast v3, Ljava/lang/Integer;

    .line 243
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 246
    move-result v3

    .line 247
    invoke-static {v3, v4}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 250
    move-result v3

    .line 251
    invoke-virtual {v2, v3, p2}, Landroid/view/View;->measure(II)V

    .line 254
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 257
    move-result-object v3

    .line 258
    invoke-virtual {v2}, Landroid/view/View;->getMeasuredWidth()I

    .line 261
    move-result v6

    .line 262
    iput v6, v3, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 264
    invoke-virtual {v2}, Landroid/view/View;->getMeasuredWidth()I

    .line 267
    move-result v3

    .line 268
    add-int/2addr v3, p1

    .line 269
    invoke-virtual {v2}, Landroid/view/View;->getMeasuredHeight()I

    .line 272
    move-result p1

    .line 273
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 276
    move-result p1

    .line 277
    move v0, p1

    .line 278
    move p1, v3

    .line 279
    :goto_9
    add-int/lit8 v7, v7, 0x1

    .line 281
    goto :goto_8

    .line 282
    :cond_c
    if-nez v0, :cond_d

    .line 284
    move v0, v6

    .line 285
    :cond_d
    add-int/lit8 v3, v0, 0x3

    .line 287
    int-to-float v3, v3

    .line 288
    const/high16 v6, 0x41200000    # 10.0f

    .line 290
    div-float/2addr v3, v6

    .line 291
    const v6, 0x3f666666    # 0.9f

    .line 294
    invoke-static {v3, v6}, Ljava/lang/Math;->min(FF)F

    .line 297
    move-result v3

    .line 298
    int-to-float p1, p1

    .line 299
    mul-float/2addr v3, p1

    .line 300
    int-to-float v0, v0

    .line 301
    div-float/2addr v3, v0

    .line 302
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 305
    move-result v3

    .line 306
    div-float/2addr p1, v0

    .line 307
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 310
    move-result p1

    .line 311
    move v0, v7

    .line 312
    move v6, v0

    .line 313
    :goto_a
    if-ge v7, v1, :cond_10

    .line 315
    invoke-virtual {p0, v7}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 318
    move-result-object v8

    .line 319
    invoke-virtual {v8}, Landroid/view/View;->getVisibility()I

    .line 322
    move-result v9

    .line 323
    if-eq v9, v5, :cond_f

    .line 325
    invoke-static {p1, v2}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 328
    move-result v9

    .line 329
    invoke-virtual {v8, v9, p2}, Landroid/view/View;->measure(II)V

    .line 332
    invoke-virtual {v8}, Landroid/view/View;->getMeasuredWidth()I

    .line 335
    move-result v9

    .line 336
    if-ge v9, v3, :cond_e

    .line 338
    invoke-static {v3, v4}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 341
    move-result v9

    .line 342
    invoke-virtual {v8, v9, p2}, Landroid/view/View;->measure(II)V

    .line 345
    :cond_e
    invoke-virtual {v8}, Landroid/view/View;->getMeasuredWidth()I

    .line 348
    move-result v9

    .line 349
    add-int/2addr v9, v0

    .line 350
    invoke-virtual {v8}, Landroid/view/View;->getMeasuredHeight()I

    .line 353
    move-result v0

    .line 354
    invoke-static {v6, v0}, Ljava/lang/Math;->max(II)I

    .line 357
    move-result v0

    .line 358
    move v6, v0

    .line 359
    move v0, v9

    .line 360
    :cond_f
    add-int/lit8 v7, v7, 0x1

    .line 362
    goto :goto_a

    .line 363
    :cond_10
    move p1, v0

    .line 364
    move v0, v6

    .line 365
    :cond_11
    invoke-virtual {p0}, Landroid/view/View;->getSuggestedMinimumHeight()I

    .line 368
    move-result p2

    .line 369
    invoke-static {v0, p2}, Ljava/lang/Math;->max(II)I

    .line 372
    move-result p2

    .line 373
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 376
    return-void
.end method

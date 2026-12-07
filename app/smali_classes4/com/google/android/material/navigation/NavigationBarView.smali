.class public abstract Lcom/google/android/material/navigation/NavigationBarView;
.super Landroid/widget/FrameLayout;
.source "NavigationBarView.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/navigation/NavigationBarView$f;,
        Lcom/google/android/material/navigation/NavigationBarView$e;,
        Lcom/google/android/material/navigation/NavigationBarView$SavedState;,
        Lcom/google/android/material/navigation/NavigationBarView$c;,
        Lcom/google/android/material/navigation/NavigationBarView$b;,
        Lcom/google/android/material/navigation/NavigationBarView$d;
    }
.end annotation


# static fields
.field public static final g:I = -0x1

.field public static final h:I = 0x0

.field public static final i:I = 0x1

.field public static final j:I = 0x2

.field public static final k:I = -0x1

.field public static final l:I = -0x2

.field public static final m:I = 0x0

.field public static final n:I = 0x1

.field public static final o:I = 0x31

.field public static final p:I = 0x11

.field public static final q:I = 0x800013

.field private static final r:I = 0x1


# instance fields
.field private final a:Lcom/google/android/material/navigation/e;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private final b:Lcom/google/android/material/navigation/NavigationBarMenuView;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private final c:Lcom/google/android/material/navigation/NavigationBarPresenter;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private d:Landroid/view/MenuInflater;

.field private e:Lcom/google/android/material/navigation/NavigationBarView$f;

.field private f:Lcom/google/android/material/navigation/NavigationBarView$e;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 9
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p3    # I
        .annotation build Landroidx/annotation/f;
        .end annotation
    .end param
    .param p4    # I
        .annotation build Landroidx/annotation/h1;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p1, p2, p3, p4}, Lq5/a;->d(Landroid/content/Context;Landroid/util/AttributeSet;II)Landroid/content/Context;

    .line 4
    move-result-object p1

    .line 5
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 8
    new-instance p1, Lcom/google/android/material/navigation/NavigationBarPresenter;

    .line 10
    invoke-direct {p1}, Lcom/google/android/material/navigation/NavigationBarPresenter;-><init>()V

    .line 13
    iput-object p1, p0, Lcom/google/android/material/navigation/NavigationBarView;->c:Lcom/google/android/material/navigation/NavigationBarPresenter;

    .line 15
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 18
    move-result-object v0

    .line 19
    sget-object v2, Lk5/a$o;->M8:[I

    .line 21
    sget v1, Lk5/a$o;->e9:I

    .line 23
    sget v3, Lk5/a$o;->c9:I

    .line 25
    filled-new-array {v1, v3}, [I

    .line 28
    move-result-object v5

    .line 29
    move-object v1, p2

    .line 30
    move v3, p3

    .line 31
    move v4, p4

    .line 32
    invoke-static/range {v0 .. v5}, Lcom/google/android/material/internal/c0;->l(Landroid/content/Context;Landroid/util/AttributeSet;[III[I)Landroidx/appcompat/widget/w1;

    .line 35
    move-result-object p2

    .line 36
    new-instance p3, Lcom/google/android/material/navigation/e;

    .line 38
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    move-result-object p4

    .line 42
    invoke-virtual {p0}, Lcom/google/android/material/navigation/NavigationBarView;->F()I

    .line 45
    move-result v2

    .line 46
    invoke-virtual {p0}, Lcom/google/android/material/navigation/NavigationBarView;->Q()Z

    .line 49
    move-result v5

    .line 50
    invoke-direct {p3, v0, p4, v2, v5}, Lcom/google/android/material/navigation/e;-><init>(Landroid/content/Context;Ljava/lang/Class;IZ)V

    .line 53
    iput-object p3, p0, Lcom/google/android/material/navigation/NavigationBarView;->a:Lcom/google/android/material/navigation/e;

    .line 55
    invoke-virtual {p0, v0}, Lcom/google/android/material/navigation/NavigationBarView;->c(Landroid/content/Context;)Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 58
    move-result-object p4

    .line 59
    iput-object p4, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 61
    invoke-virtual {p0}, Landroid/view/View;->getSuggestedMinimumHeight()I

    .line 64
    move-result v2

    .line 65
    invoke-virtual {p4, v2}, Landroid/view/View;->setMinimumHeight(I)V

    .line 68
    invoke-virtual {p0}, Lcom/google/android/material/navigation/NavigationBarView;->f()I

    .line 71
    move-result v2

    .line 72
    invoke-virtual {p4, v2}, Lcom/google/android/material/navigation/NavigationBarMenuView;->h0(I)V

    .line 75
    invoke-virtual {p1, p4}, Lcom/google/android/material/navigation/NavigationBarPresenter;->c(Lcom/google/android/material/navigation/NavigationBarMenuView;)V

    .line 78
    const/4 v2, 0x1

    .line 79
    invoke-virtual {p1, v2}, Lcom/google/android/material/navigation/NavigationBarPresenter;->a(I)V

    .line 82
    invoke-virtual {p4, p1}, Lcom/google/android/material/navigation/NavigationBarMenuView;->P0(Lcom/google/android/material/navigation/NavigationBarPresenter;)V

    .line 85
    invoke-virtual {p3, p1}, Landroidx/appcompat/view/menu/h;->b(Landroidx/appcompat/view/menu/o;)V

    .line 88
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 91
    move-result-object v5

    .line 92
    invoke-virtual {p1, v5, p3}, Lcom/google/android/material/navigation/NavigationBarPresenter;->i(Landroid/content/Context;Landroidx/appcompat/view/menu/h;)V

    .line 95
    sget p1, Lk5/a$o;->Y8:I

    .line 97
    invoke-virtual {p2, p1}, Landroidx/appcompat/widget/w1;->C(I)Z

    .line 100
    move-result p1

    .line 101
    if-eqz p1, :cond_0

    .line 103
    sget p1, Lk5/a$o;->Y8:I

    .line 105
    invoke-virtual {p2, p1}, Landroidx/appcompat/widget/w1;->d(I)Landroid/content/res/ColorStateList;

    .line 108
    move-result-object p1

    .line 109
    invoke-virtual {p4, p1}, Lcom/google/android/material/navigation/NavigationBarMenuView;->m0(Landroid/content/res/ColorStateList;)V

    .line 112
    goto :goto_0

    .line 113
    :cond_0
    const p1, 0x1010038

    .line 116
    invoke-virtual {p4, p1}, Lcom/google/android/material/navigation/NavigationBarMenuView;->f(I)Landroid/content/res/ColorStateList;

    .line 119
    move-result-object p1

    .line 120
    invoke-virtual {p4, p1}, Lcom/google/android/material/navigation/NavigationBarMenuView;->m0(Landroid/content/res/ColorStateList;)V

    .line 123
    :goto_0
    sget p1, Lk5/a$o;->X8:I

    .line 125
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 128
    move-result-object v5

    .line 129
    sget v6, Lk5/a$f;->Lg:I

    .line 131
    invoke-virtual {v5, v6}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 134
    move-result v5

    .line 135
    invoke-virtual {p2, p1, v5}, Landroidx/appcompat/widget/w1;->g(II)I

    .line 138
    move-result p1

    .line 139
    invoke-virtual {p0, p1}, Lcom/google/android/material/navigation/NavigationBarView;->k0(I)V

    .line 142
    sget p1, Lk5/a$o;->e9:I

    .line 144
    invoke-virtual {p2, p1}, Landroidx/appcompat/widget/w1;->C(I)Z

    .line 147
    move-result p1

    .line 148
    const/4 v5, 0x0

    .line 149
    if-eqz p1, :cond_1

    .line 151
    sget p1, Lk5/a$o;->e9:I

    .line 153
    invoke-virtual {p2, p1, v5}, Landroidx/appcompat/widget/w1;->u(II)I

    .line 156
    move-result p1

    .line 157
    invoke-virtual {p0, p1}, Lcom/google/android/material/navigation/NavigationBarView;->t0(I)V

    .line 160
    :cond_1
    sget p1, Lk5/a$o;->c9:I

    .line 162
    invoke-virtual {p2, p1}, Landroidx/appcompat/widget/w1;->C(I)Z

    .line 165
    move-result p1

    .line 166
    if-eqz p1, :cond_2

    .line 168
    sget p1, Lk5/a$o;->c9:I

    .line 170
    invoke-virtual {p2, p1, v5}, Landroidx/appcompat/widget/w1;->u(II)I

    .line 173
    move-result p1

    .line 174
    invoke-virtual {p0, p1}, Lcom/google/android/material/navigation/NavigationBarView;->r0(I)V

    .line 177
    :cond_2
    sget p1, Lk5/a$o;->R8:I

    .line 179
    invoke-virtual {p2, p1}, Landroidx/appcompat/widget/w1;->C(I)Z

    .line 182
    move-result p1

    .line 183
    if-eqz p1, :cond_3

    .line 185
    sget p1, Lk5/a$o;->R8:I

    .line 187
    invoke-virtual {p2, p1, v5}, Landroidx/appcompat/widget/w1;->u(II)I

    .line 190
    move-result p1

    .line 191
    invoke-virtual {p0, p1}, Lcom/google/android/material/navigation/NavigationBarView;->U(I)V

    .line 194
    :cond_3
    sget p1, Lk5/a$o;->Q8:I

    .line 196
    invoke-virtual {p2, p1}, Landroidx/appcompat/widget/w1;->C(I)Z

    .line 199
    move-result p1

    .line 200
    if-eqz p1, :cond_4

    .line 202
    sget p1, Lk5/a$o;->Q8:I

    .line 204
    invoke-virtual {p2, p1, v5}, Landroidx/appcompat/widget/w1;->u(II)I

    .line 207
    move-result p1

    .line 208
    invoke-virtual {p0, p1}, Lcom/google/android/material/navigation/NavigationBarView;->T(I)V

    .line 211
    :cond_4
    sget p1, Lk5/a$o;->d9:I

    .line 213
    invoke-virtual {p2, p1, v2}, Landroidx/appcompat/widget/w1;->a(IZ)Z

    .line 216
    move-result p1

    .line 217
    invoke-virtual {p0, p1}, Lcom/google/android/material/navigation/NavigationBarView;->s0(Z)V

    .line 220
    sget p1, Lk5/a$o;->f9:I

    .line 222
    invoke-virtual {p2, p1}, Landroidx/appcompat/widget/w1;->C(I)Z

    .line 225
    move-result p1

    .line 226
    if-eqz p1, :cond_5

    .line 228
    sget p1, Lk5/a$o;->f9:I

    .line 230
    invoke-virtual {p2, p1}, Landroidx/appcompat/widget/w1;->d(I)Landroid/content/res/ColorStateList;

    .line 233
    move-result-object p1

    .line 234
    invoke-virtual {p0, p1}, Lcom/google/android/material/navigation/NavigationBarView;->u0(Landroid/content/res/ColorStateList;)V

    .line 237
    :cond_5
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 240
    move-result-object p1

    .line 241
    invoke-static {p1}, Lcom/google/android/material/drawable/d;->g(Landroid/graphics/drawable/Drawable;)Landroid/content/res/ColorStateList;

    .line 244
    move-result-object v6

    .line 245
    if-eqz p1, :cond_6

    .line 247
    if-eqz v6, :cond_8

    .line 249
    :cond_6
    invoke-static {v0, v1, v3, v4, v5}, Lcom/google/android/material/shape/r;->l(Landroid/content/Context;Landroid/util/AttributeSet;III)Lcom/google/android/material/shape/r$b;

    .line 252
    move-result-object p1

    .line 253
    invoke-virtual {p1}, Lcom/google/android/material/shape/r$b;->m()Lcom/google/android/material/shape/r;

    .line 256
    move-result-object p1

    .line 257
    new-instance v1, Lcom/google/android/material/shape/k;

    .line 259
    invoke-direct {v1, p1}, Lcom/google/android/material/shape/k;-><init>(Lcom/google/android/material/shape/r;)V

    .line 262
    if-eqz v6, :cond_7

    .line 264
    invoke-virtual {v1, v6}, Lcom/google/android/material/shape/k;->D0(Landroid/content/res/ColorStateList;)V

    .line 267
    :cond_7
    invoke-virtual {v1, v0}, Lcom/google/android/material/shape/k;->m0(Landroid/content/Context;)V

    .line 270
    invoke-virtual {p0, v1}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 273
    :cond_8
    sget p1, Lk5/a$o;->a9:I

    .line 275
    invoke-virtual {p2, p1}, Landroidx/appcompat/widget/w1;->C(I)Z

    .line 278
    move-result p1

    .line 279
    if-eqz p1, :cond_9

    .line 281
    sget p1, Lk5/a$o;->a9:I

    .line 283
    invoke-virtual {p2, p1, v5}, Landroidx/appcompat/widget/w1;->g(II)I

    .line 286
    move-result p1

    .line 287
    invoke-virtual {p0, p1}, Lcom/google/android/material/navigation/NavigationBarView;->p0(I)V

    .line 290
    :cond_9
    sget p1, Lk5/a$o;->Z8:I

    .line 292
    invoke-virtual {p2, p1}, Landroidx/appcompat/widget/w1;->C(I)Z

    .line 295
    move-result p1

    .line 296
    if-eqz p1, :cond_a

    .line 298
    sget p1, Lk5/a$o;->Z8:I

    .line 300
    invoke-virtual {p2, p1, v5}, Landroidx/appcompat/widget/w1;->g(II)I

    .line 303
    move-result p1

    .line 304
    invoke-virtual {p0, p1}, Lcom/google/android/material/navigation/NavigationBarView;->o0(I)V

    .line 307
    :cond_a
    sget p1, Lk5/a$o;->N8:I

    .line 309
    invoke-virtual {p2, p1}, Landroidx/appcompat/widget/w1;->C(I)Z

    .line 312
    move-result p1

    .line 313
    if-eqz p1, :cond_b

    .line 315
    sget p1, Lk5/a$o;->N8:I

    .line 317
    invoke-virtual {p2, p1, v5}, Landroidx/appcompat/widget/w1;->g(II)I

    .line 320
    move-result p1

    .line 321
    invoke-virtual {p0, p1}, Lcom/google/android/material/navigation/NavigationBarView;->S(I)V

    .line 324
    :cond_b
    sget p1, Lk5/a$o;->S8:I

    .line 326
    invoke-virtual {p2, p1}, Landroidx/appcompat/widget/w1;->C(I)Z

    .line 329
    move-result p1

    .line 330
    if-eqz p1, :cond_c

    .line 332
    sget p1, Lk5/a$o;->S8:I

    .line 334
    invoke-virtual {p2, p1, v5}, Landroidx/appcompat/widget/w1;->g(II)I

    .line 337
    move-result p1

    .line 338
    invoke-virtual {p0, p1}, Lcom/google/android/material/navigation/NavigationBarView;->V(I)V

    .line 341
    :cond_c
    sget p1, Lk5/a$o;->P8:I

    .line 343
    invoke-virtual {p2, p1}, Landroidx/appcompat/widget/w1;->C(I)Z

    .line 346
    move-result p1

    .line 347
    if-eqz p1, :cond_d

    .line 349
    sget p1, Lk5/a$o;->P8:I

    .line 351
    invoke-virtual {p2, p1, v5}, Landroidx/appcompat/widget/w1;->g(II)I

    .line 354
    move-result p1

    .line 355
    int-to-float p1, p1

    .line 356
    invoke-virtual {p0, p1}, Lcom/google/android/material/navigation/NavigationBarView;->setElevation(F)V

    .line 359
    :cond_d
    sget p1, Lk5/a$o;->O8:I

    .line 361
    invoke-static {v0, p2, p1}, Lcom/google/android/material/resources/c;->b(Landroid/content/Context;Landroidx/appcompat/widget/w1;I)Landroid/content/res/ColorStateList;

    .line 364
    move-result-object p1

    .line 365
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 368
    move-result-object v1

    .line 369
    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 372
    move-result-object v1

    .line 373
    invoke-virtual {v1, p1}, Landroid/graphics/drawable/Drawable;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 376
    sget p1, Lk5/a$o;->i9:I

    .line 378
    const/4 v1, -0x1

    .line 379
    invoke-virtual {p2, p1, v1}, Landroidx/appcompat/widget/w1;->p(II)I

    .line 382
    move-result p1

    .line 383
    invoke-virtual {p0, p1}, Lcom/google/android/material/navigation/NavigationBarView;->x0(I)V

    .line 386
    sget p1, Lk5/a$o;->W8:I

    .line 388
    invoke-virtual {p2, p1, v5}, Landroidx/appcompat/widget/w1;->p(II)I

    .line 391
    move-result p1

    .line 392
    invoke-virtual {p0, p1}, Lcom/google/android/material/navigation/NavigationBarView;->j0(I)V

    .line 395
    sget p1, Lk5/a$o;->V8:I

    .line 397
    const/16 v3, 0x31

    .line 399
    invoke-virtual {p2, p1, v3}, Landroidx/appcompat/widget/w1;->p(II)I

    .line 402
    move-result p1

    .line 403
    invoke-virtual {p0, p1}, Lcom/google/android/material/navigation/NavigationBarView;->i0(I)V

    .line 406
    sget p1, Lk5/a$o;->U8:I

    .line 408
    invoke-virtual {p2, p1, v5}, Landroidx/appcompat/widget/w1;->u(II)I

    .line 411
    move-result p1

    .line 412
    if-eqz p1, :cond_e

    .line 414
    invoke-virtual {p4, p1}, Lcom/google/android/material/navigation/NavigationBarMenuView;->z0(I)V

    .line 417
    goto :goto_1

    .line 418
    :cond_e
    sget p1, Lk5/a$o;->b9:I

    .line 420
    invoke-static {v0, p2, p1}, Lcom/google/android/material/resources/c;->b(Landroid/content/Context;Landroidx/appcompat/widget/w1;I)Landroid/content/res/ColorStateList;

    .line 423
    move-result-object p1

    .line 424
    invoke-virtual {p0, p1}, Lcom/google/android/material/navigation/NavigationBarView;->q0(Landroid/content/res/ColorStateList;)V

    .line 427
    :goto_1
    sget p1, Lk5/a$o;->j9:I

    .line 429
    invoke-virtual {p2, p1, v2}, Landroidx/appcompat/widget/w1;->a(IZ)Z

    .line 432
    move-result p1

    .line 433
    invoke-direct {p0, p1}, Lcom/google/android/material/navigation/NavigationBarView;->y0(Z)V

    .line 436
    sget p1, Lk5/a$o;->g9:I

    .line 438
    invoke-virtual {p2, p1, v5}, Landroidx/appcompat/widget/w1;->a(IZ)Z

    .line 441
    move-result p1

    .line 442
    invoke-virtual {p0, p1}, Lcom/google/android/material/navigation/NavigationBarView;->v0(Z)V

    .line 445
    sget p1, Lk5/a$o;->h9:I

    .line 447
    invoke-virtual {p2, p1, v2}, Landroidx/appcompat/widget/w1;->p(II)I

    .line 450
    move-result p1

    .line 451
    invoke-virtual {p0, p1}, Lcom/google/android/material/navigation/NavigationBarView;->w0(I)V

    .line 454
    sget p1, Lk5/a$o;->T8:I

    .line 456
    invoke-virtual {p2, p1, v5}, Landroidx/appcompat/widget/w1;->u(II)I

    .line 459
    move-result p1

    .line 460
    if-eqz p1, :cond_14

    .line 462
    invoke-virtual {p0, v2}, Lcom/google/android/material/navigation/NavigationBarView;->X(Z)V

    .line 465
    sget-object v3, Lk5/a$o;->z8:[I

    .line 467
    invoke-virtual {v0, p1, v3}, Landroid/content/Context;->obtainStyledAttributes(I[I)Landroid/content/res/TypedArray;

    .line 470
    move-result-object p1

    .line 471
    sget v3, Lk5/a$o;->B8:I

    .line 473
    invoke-virtual {p1, v3, v5}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 476
    move-result v3

    .line 477
    invoke-virtual {p0, v3}, Lcom/google/android/material/navigation/NavigationBarView;->f0(I)V

    .line 480
    sget v4, Lk5/a$o;->A8:I

    .line 482
    invoke-virtual {p1, v4, v5}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 485
    move-result v4

    .line 486
    invoke-virtual {p0, v4}, Lcom/google/android/material/navigation/NavigationBarView;->c0(I)V

    .line 489
    sget v4, Lk5/a$o;->K8:I

    .line 491
    invoke-virtual {p1, v4, v5}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 494
    move-result v4

    .line 495
    invoke-virtual {p0, v4}, Lcom/google/android/material/navigation/NavigationBarView;->d0(I)V

    .line 498
    sget v6, Lk5/a$o;->J8:I

    .line 500
    invoke-virtual {p1, v6}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 503
    move-result-object v6

    .line 504
    const/4 v7, -0x2

    .line 505
    if-eqz v6, :cond_10

    .line 507
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 510
    move-result-object v8

    .line 511
    invoke-virtual {v8, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 514
    move-result v8

    .line 515
    if-eqz v8, :cond_f

    .line 517
    goto :goto_2

    .line 518
    :cond_f
    invoke-static {v7}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 521
    move-result-object v1

    .line 522
    invoke-virtual {v1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 525
    move-result v1

    .line 526
    if-eqz v1, :cond_11

    .line 528
    :cond_10
    move v1, v7

    .line 529
    goto :goto_2

    .line 530
    :cond_11
    sget v1, Lk5/a$o;->J8:I

    .line 532
    invoke-virtual {p1, v1, v7}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 535
    move-result v1

    .line 536
    :goto_2
    invoke-virtual {p0, v1}, Lcom/google/android/material/navigation/NavigationBarView;->b0(I)V

    .line 539
    sget v1, Lk5/a$o;->H8:I

    .line 541
    invoke-virtual {p1, v1, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 544
    move-result v1

    .line 545
    invoke-virtual {p0, v1}, Lcom/google/android/material/navigation/NavigationBarView;->Y(I)V

    .line 548
    sget v1, Lk5/a$o;->I8:I

    .line 550
    invoke-virtual {p1, v1, v4}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 553
    move-result v1

    .line 554
    invoke-virtual {p0, v1}, Lcom/google/android/material/navigation/NavigationBarView;->Z(I)V

    .line 557
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 560
    move-result-object v1

    .line 561
    sget v3, Lk5/a$f;->Aa:I

    .line 563
    invoke-virtual {v1, v3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 566
    move-result v1

    .line 567
    sget v3, Lk5/a$o;->F8:I

    .line 569
    invoke-virtual {p1, v3, v1}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 572
    move-result v3

    .line 573
    sget v4, Lk5/a$o;->E8:I

    .line 575
    invoke-virtual {p1, v4, v1}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 578
    move-result v1

    .line 579
    invoke-virtual {p0}, Landroid/view/View;->getLayoutDirection()I

    .line 582
    move-result v4

    .line 583
    if-ne v4, v2, :cond_12

    .line 585
    move v4, v1

    .line 586
    goto :goto_3

    .line 587
    :cond_12
    move v4, v3

    .line 588
    :goto_3
    sget v6, Lk5/a$o;->G8:I

    .line 590
    invoke-virtual {p1, v6, v5}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 593
    move-result v6

    .line 594
    invoke-virtual {p0}, Landroid/view/View;->getLayoutDirection()I

    .line 597
    move-result v7

    .line 598
    if-ne v7, v2, :cond_13

    .line 600
    goto :goto_4

    .line 601
    :cond_13
    move v3, v1

    .line 602
    :goto_4
    sget v1, Lk5/a$o;->D8:I

    .line 604
    invoke-virtual {p1, v1, v5}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 607
    move-result v1

    .line 608
    invoke-virtual {p0, v4, v6, v3, v1}, Lcom/google/android/material/navigation/NavigationBarView;->a0(IIII)V

    .line 611
    sget v1, Lk5/a$o;->C8:I

    .line 613
    invoke-static {v0, p1, v1}, Lcom/google/android/material/resources/c;->a(Landroid/content/Context;Landroid/content/res/TypedArray;I)Landroid/content/res/ColorStateList;

    .line 616
    move-result-object v1

    .line 617
    invoke-virtual {p0, v1}, Lcom/google/android/material/navigation/NavigationBarView;->W(Landroid/content/res/ColorStateList;)V

    .line 620
    sget v1, Lk5/a$o;->L8:I

    .line 622
    invoke-virtual {p1, v1, v5}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 625
    move-result v1

    .line 626
    invoke-static {v0, v1, v5}, Lcom/google/android/material/shape/r;->h(Landroid/content/Context;II)Lcom/google/android/material/shape/r$b;

    .line 629
    move-result-object v0

    .line 630
    invoke-virtual {v0}, Lcom/google/android/material/shape/r$b;->m()Lcom/google/android/material/shape/r;

    .line 633
    move-result-object v0

    .line 634
    invoke-virtual {p0, v0}, Lcom/google/android/material/navigation/NavigationBarView;->e0(Lcom/google/android/material/shape/r;)V

    .line 637
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 640
    :cond_14
    sget p1, Lk5/a$o;->k9:I

    .line 642
    invoke-virtual {p2, p1}, Landroidx/appcompat/widget/w1;->C(I)Z

    .line 645
    move-result p1

    .line 646
    if-eqz p1, :cond_15

    .line 648
    sget p1, Lk5/a$o;->k9:I

    .line 650
    invoke-virtual {p2, p1, v5}, Landroidx/appcompat/widget/w1;->u(II)I

    .line 653
    move-result p1

    .line 654
    invoke-virtual {p0, p1}, Lcom/google/android/material/navigation/NavigationBarView;->O(I)V

    .line 657
    :cond_15
    invoke-virtual {p2}, Landroidx/appcompat/widget/w1;->I()V

    .line 660
    invoke-virtual {p0}, Lcom/google/android/material/navigation/NavigationBarView;->C0()Z

    .line 663
    move-result p1

    .line 664
    if-nez p1, :cond_16

    .line 666
    invoke-virtual {p0, p4}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 669
    :cond_16
    new-instance p1, Lcom/google/android/material/navigation/NavigationBarView$a;

    .line 671
    invoke-direct {p1, p0}, Lcom/google/android/material/navigation/NavigationBarView$a;-><init>(Lcom/google/android/material/navigation/NavigationBarView;)V

    .line 674
    invoke-virtual {p3, p1}, Landroidx/appcompat/view/menu/h;->Y(Landroidx/appcompat/view/menu/h$a;)V

    .line 677
    return-void
.end method

.method private H()Landroid/view/MenuInflater;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->d:Landroid/view/MenuInflater;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroidx/appcompat/view/h;

    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 10
    move-result-object v1

    .line 11
    invoke-direct {v0, v1}, Landroidx/appcompat/view/h;-><init>(Landroid/content/Context;)V

    .line 14
    iput-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->d:Landroid/view/MenuInflater;

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->d:Landroid/view/MenuInflater;

    .line 18
    return-object v0
.end method

.method static synthetic a(Lcom/google/android/material/navigation/NavigationBarView;)Lcom/google/android/material/navigation/NavigationBarView$e;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/navigation/NavigationBarView;->f:Lcom/google/android/material/navigation/NavigationBarView$e;

    .line 3
    return-object p0
.end method

.method static synthetic b(Lcom/google/android/material/navigation/NavigationBarView;)Lcom/google/android/material/navigation/NavigationBarView$f;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/android/material/navigation/NavigationBarView;->e:Lcom/google/android/material/navigation/NavigationBarView$f;

    .line 3
    return-object p0
.end method

.method private y0(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/navigation/NavigationBarMenuView;->O0(Z)V

    .line 6
    return-void
.end method


# virtual methods
.method public A()I
    .locals 1
    .annotation build Landroidx/annotation/h1;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->K()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public A0(Lcom/google/android/material/navigation/NavigationBarView$f;)V
    .locals 0
    .param p1    # Lcom/google/android/material/navigation/NavigationBarView$f;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/navigation/NavigationBarView;->e:Lcom/google/android/material/navigation/NavigationBarView$f;

    .line 3
    return-void
.end method

.method public B()I
    .locals 1
    .annotation build Landroidx/annotation/h1;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->L()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public B0(I)V
    .locals 3
    .param p1    # I
        .annotation build Landroidx/annotation/d0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->a:Lcom/google/android/material/navigation/e;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/appcompat/view/menu/h;->findItem(I)Landroid/view/MenuItem;

    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_1

    .line 9
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->a:Lcom/google/android/material/navigation/e;

    .line 11
    iget-object v1, p0, Lcom/google/android/material/navigation/NavigationBarView;->c:Lcom/google/android/material/navigation/NavigationBarPresenter;

    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-virtual {v0, p1, v1, v2}, Landroidx/appcompat/view/menu/h;->Q(Landroid/view/MenuItem;Landroidx/appcompat/view/menu/o;I)Z

    .line 17
    move-result v0

    .line 18
    invoke-interface {p1}, Landroid/view/MenuItem;->isCheckable()Z

    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_1

    .line 24
    if-eqz v0, :cond_0

    .line 26
    invoke-interface {p1}, Landroid/view/MenuItem;->isChecked()Z

    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_1

    .line 32
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 34
    invoke-virtual {v0, p1}, Lcom/google/android/material/navigation/NavigationBarMenuView;->g0(Landroid/view/MenuItem;)V

    .line 37
    :cond_1
    return-void
.end method

.method public C()Landroid/content/res/ColorStateList;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->M()Landroid/content/res/ColorStateList;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public C0()Z
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p0, Lcom/google/android/material/navigationrail/NavigationRailView;

    .line 3
    return v0
.end method

.method public D(I)I
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {p1}, Lcom/google/android/material/navigation/NavigationBarMenuView;->N()I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public E()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->O()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public abstract F()I
.end method

.method public G()Landroid/view/Menu;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->a:Lcom/google/android/material/navigation/e;

    .line 3
    return-object v0
.end method

.method public I()Landroidx/appcompat/view/menu/p;
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    return-object v0
.end method

.method public J()Landroid/view/ViewGroup;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    return-object v0
.end method

.method public K(I)Lcom/google/android/material/badge/a;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/navigation/NavigationBarMenuView;->R(I)Lcom/google/android/material/badge/a;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public L()Lcom/google/android/material/navigation/NavigationBarPresenter;
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->c:Lcom/google/android/material/navigation/NavigationBarPresenter;

    .line 3
    return-object v0
.end method

.method public M()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->S()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public N()I
    .locals 1
    .annotation build Landroidx/annotation/d0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->T()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public O(I)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->c:Lcom/google/android/material/navigation/NavigationBarPresenter;

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Lcom/google/android/material/navigation/NavigationBarPresenter;->k(Z)V

    .line 7
    invoke-direct {p0}, Lcom/google/android/material/navigation/NavigationBarView;->H()Landroid/view/MenuInflater;

    .line 10
    move-result-object v0

    .line 11
    iget-object v2, p0, Lcom/google/android/material/navigation/NavigationBarView;->a:Lcom/google/android/material/navigation/e;

    .line 13
    invoke-virtual {v0, p1, v2}, Landroid/view/MenuInflater;->inflate(ILandroid/view/Menu;)V

    .line 16
    iget-object p1, p0, Lcom/google/android/material/navigation/NavigationBarView;->c:Lcom/google/android/material/navigation/NavigationBarPresenter;

    .line 18
    const/4 v0, 0x0

    .line 19
    invoke-virtual {p1, v0}, Lcom/google/android/material/navigation/NavigationBarPresenter;->k(Z)V

    .line 22
    iget-object p1, p0, Lcom/google/android/material/navigation/NavigationBarView;->c:Lcom/google/android/material/navigation/NavigationBarPresenter;

    .line 24
    invoke-virtual {p1, v1}, Lcom/google/android/material/navigation/NavigationBarPresenter;->f(Z)V

    .line 27
    return-void
.end method

.method public P()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->u()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method protected Q()Z
    .locals 1

    .prologue
    .line 1
    instance-of v0, p0, Lcom/google/android/material/navigationrail/NavigationRailView;

    .line 3
    return v0
.end method

.method public R(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/navigation/NavigationBarMenuView;->b0(I)V

    .line 6
    return-void
.end method

.method public S(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/navigation/NavigationBarMenuView;->e0(I)V

    .line 6
    return-void
.end method

.method public T(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/h1;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/navigation/NavigationBarMenuView;->j0(I)V

    .line 6
    return-void
.end method

.method public U(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/h1;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/navigation/NavigationBarMenuView;->k0(I)V

    .line 6
    return-void
.end method

.method public V(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/navigation/NavigationBarMenuView;->l0(I)V

    .line 6
    return-void
.end method

.method public W(Landroid/content/res/ColorStateList;)V
    .locals 1
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/navigation/NavigationBarMenuView;->n0(Landroid/content/res/ColorStateList;)V

    .line 6
    return-void
.end method

.method public X(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/navigation/NavigationBarMenuView;->o0(Z)V

    .line 6
    return-void
.end method

.method public Y(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/navigation/NavigationBarMenuView;->p0(I)V

    .line 6
    return-void
.end method

.method public Z(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/navigation/NavigationBarMenuView;->q0(I)V

    .line 6
    return-void
.end method

.method public a0(IIII)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param
    .param p3    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param
    .param p4    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/google/android/material/navigation/NavigationBarMenuView;->r0(IIII)V

    .line 6
    return-void
.end method

.method public b0(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/navigation/NavigationBarMenuView;->s0(I)V

    .line 6
    return-void
.end method

.method protected abstract c(Landroid/content/Context;)Lcom/google/android/material/navigation/NavigationBarMenuView;
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Landroidx/annotation/o0;
    .end annotation
.end method

.method public c0(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/navigation/NavigationBarMenuView;->t0(I)V

    .line 6
    return-void
.end method

.method public d()I
    .locals 1
    .annotation build Landroidx/annotation/u0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->k()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public d0(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/navigation/NavigationBarMenuView;->u0(I)V

    .line 6
    return-void
.end method

.method public e(I)Lcom/google/android/material/badge/a;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/navigation/NavigationBarMenuView;->l(I)Lcom/google/android/material/badge/a;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public e0(Lcom/google/android/material/shape/r;)V
    .locals 1
    .param p1    # Lcom/google/android/material/shape/r;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/navigation/NavigationBarMenuView;->w0(Lcom/google/android/material/shape/r;)V

    .line 6
    return-void
.end method

.method public f()I
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/navigation/NavigationBarView;->F()I

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public f0(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/navigation/NavigationBarMenuView;->x0(I)V

    .line 6
    return-void
.end method

.method public g()I
    .locals 1
    .annotation build Landroidx/annotation/h1;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->p()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public g0(Landroid/graphics/drawable/Drawable;)V
    .locals 1
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/navigation/NavigationBarMenuView;->y0(Landroid/graphics/drawable/Drawable;)V

    .line 6
    return-void
.end method

.method public h()I
    .locals 1
    .annotation build Landroidx/annotation/h1;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->q()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public h0(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/v;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/navigation/NavigationBarMenuView;->z0(I)V

    .line 6
    return-void
.end method

.method public i()I
    .locals 1
    .annotation build Landroidx/annotation/u0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->r()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public i0(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->E()I

    .line 6
    move-result v0

    .line 7
    if-eq v0, p1, :cond_0

    .line 9
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 11
    invoke-virtual {v0, p1}, Lcom/google/android/material/navigation/NavigationBarMenuView;->A0(I)V

    .line 14
    iget-object p1, p0, Lcom/google/android/material/navigation/NavigationBarView;->c:Lcom/google/android/material/navigation/NavigationBarPresenter;

    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-virtual {p1, v0}, Lcom/google/android/material/navigation/NavigationBarPresenter;->f(Z)V

    .line 20
    :cond_0
    return-void
.end method

.method public j()Landroid/content/res/ColorStateList;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->t()Landroid/content/res/ColorStateList;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public j0(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->F()I

    .line 6
    move-result v0

    .line 7
    if-eq v0, p1, :cond_0

    .line 9
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 11
    invoke-virtual {v0, p1}, Lcom/google/android/material/navigation/NavigationBarMenuView;->B0(I)V

    .line 14
    iget-object p1, p0, Lcom/google/android/material/navigation/NavigationBarView;->c:Lcom/google/android/material/navigation/NavigationBarPresenter;

    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-virtual {p1, v0}, Lcom/google/android/material/navigation/NavigationBarPresenter;->f(Z)V

    .line 20
    :cond_0
    return-void
.end method

.method public k()I
    .locals 1
    .annotation build Landroidx/annotation/u0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->v()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public k0(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/r;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/navigation/NavigationBarMenuView;->C0(I)V

    .line 6
    return-void
.end method

.method public l()I
    .locals 1
    .annotation build Landroidx/annotation/u0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->w()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public l0(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/q;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 8
    move-result p1

    .line 9
    invoke-virtual {p0, p1}, Lcom/google/android/material/navigation/NavigationBarView;->k0(I)V

    .line 12
    return-void
.end method

.method public m()I
    .locals 1
    .annotation build Landroidx/annotation/u0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->x()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public m0(Landroid/content/res/ColorStateList;)V
    .locals 1
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/navigation/NavigationBarMenuView;->m0(Landroid/content/res/ColorStateList;)V

    .line 6
    return-void
.end method

.method public n()I
    .locals 1
    .annotation build Landroidx/annotation/u0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->y()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public n0(ILandroid/view/View$OnTouchListener;)V
    .locals 1
    .param p2    # Landroid/view/View$OnTouchListener;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/google/android/material/navigation/NavigationBarMenuView;->D0(ILandroid/view/View$OnTouchListener;)V

    .line 6
    return-void
.end method

.method public o()I
    .locals 1
    .annotation build Landroidx/annotation/u0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->z()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public o0(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/navigation/NavigationBarMenuView;->E0(I)V

    .line 6
    return-void
.end method

.method protected onAttachedToWindow()V
    .locals 0

    .prologue
    .line 1
    invoke-super {p0}, Landroid/view/View;->onAttachedToWindow()V

    .line 4
    invoke-static {p0}, Lcom/google/android/material/shape/l;->e(Landroid/view/View;)V

    .line 7
    return-void
.end method

.method protected onRestoreInstanceState(Landroid/os/Parcelable;)V
    .locals 1
    .param p1    # Landroid/os/Parcelable;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    instance-of v0, p1, Lcom/google/android/material/navigation/NavigationBarView$SavedState;

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-super {p0, p1}, Landroid/view/View;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    .line 8
    return-void

    .line 9
    :cond_0
    check-cast p1, Lcom/google/android/material/navigation/NavigationBarView$SavedState;

    .line 11
    invoke-virtual {p1}, Landroidx/customview/view/AbsSavedState;->a()Landroid/os/Parcelable;

    .line 14
    move-result-object v0

    .line 15
    invoke-super {p0, v0}, Landroid/view/View;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    .line 18
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->a:Lcom/google/android/material/navigation/e;

    .line 20
    iget-object p1, p1, Lcom/google/android/material/navigation/NavigationBarView$SavedState;->c:Landroid/os/Bundle;

    .line 22
    invoke-virtual {v0, p1}, Landroidx/appcompat/view/menu/h;->V(Landroid/os/Bundle;)V

    .line 25
    return-void
.end method

.method protected onSaveInstanceState()Landroid/os/Parcelable;
    .locals 3
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0}, Landroid/view/View;->onSaveInstanceState()Landroid/os/Parcelable;

    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/google/android/material/navigation/NavigationBarView$SavedState;

    .line 7
    invoke-direct {v1, v0}, Lcom/google/android/material/navigation/NavigationBarView$SavedState;-><init>(Landroid/os/Parcelable;)V

    .line 10
    new-instance v0, Landroid/os/Bundle;

    .line 12
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 15
    iput-object v0, v1, Lcom/google/android/material/navigation/NavigationBarView$SavedState;->c:Landroid/os/Bundle;

    .line 17
    iget-object v2, p0, Lcom/google/android/material/navigation/NavigationBarView;->a:Lcom/google/android/material/navigation/e;

    .line 19
    invoke-virtual {v2, v0}, Landroidx/appcompat/view/menu/h;->X(Landroid/os/Bundle;)V

    .line 22
    return-object v1
.end method

.method public p()Lcom/google/android/material/shape/r;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->A()Lcom/google/android/material/shape/r;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public p0(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/u0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/navigation/NavigationBarMenuView;->F0(I)V

    .line 6
    return-void
.end method

.method public q()I
    .locals 1
    .annotation build Landroidx/annotation/u0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->B()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public q0(Landroid/content/res/ColorStateList;)V
    .locals 1
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/navigation/NavigationBarMenuView;->G0(Landroid/content/res/ColorStateList;)V

    .line 6
    return-void
.end method

.method public r()Landroid/graphics/drawable/Drawable;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->C()Landroid/graphics/drawable/Drawable;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public r0(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/h1;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/navigation/NavigationBarMenuView;->H0(I)V

    .line 6
    return-void
.end method

.method public s()I
    .locals 1
    .annotation build Landroidx/annotation/v;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->D()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public s0(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/navigation/NavigationBarMenuView;->I0(Z)V

    .line 6
    return-void
.end method

.method public setElevation(F)V
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->setElevation(F)V

    .line 4
    invoke-static {p0, p1}, Lcom/google/android/material/shape/l;->d(Landroid/view/View;F)V

    .line 7
    return-void
.end method

.method public t()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->E()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public t0(I)V
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/h1;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/navigation/NavigationBarMenuView;->J0(I)V

    .line 6
    return-void
.end method

.method public u()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->F()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public u0(Landroid/content/res/ColorStateList;)V
    .locals 1
    .param p1    # Landroid/content/res/ColorStateList;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/navigation/NavigationBarMenuView;->K0(Landroid/content/res/ColorStateList;)V

    .line 6
    return-void
.end method

.method public v()I
    .locals 1
    .annotation build Landroidx/annotation/r;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->G()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public v0(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/navigation/NavigationBarMenuView;->L0(Z)V

    .line 6
    return-void
.end method

.method public w()Landroid/content/res/ColorStateList;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->s()Landroid/content/res/ColorStateList;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public w0(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/navigation/NavigationBarMenuView;->M0(I)V

    .line 6
    return-void
.end method

.method public x()I
    .locals 1
    .annotation build Landroidx/annotation/u0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->H()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public x0(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->O()I

    .line 6
    move-result v0

    .line 7
    if-eq v0, p1, :cond_0

    .line 9
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 11
    invoke-virtual {v0, p1}, Lcom/google/android/material/navigation/NavigationBarMenuView;->N0(I)V

    .line 14
    iget-object p1, p0, Lcom/google/android/material/navigation/NavigationBarView;->c:Lcom/google/android/material/navigation/NavigationBarPresenter;

    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-virtual {p1, v0}, Lcom/google/android/material/navigation/NavigationBarPresenter;->f(Z)V

    .line 20
    :cond_0
    return-void
.end method

.method public y()I
    .locals 1
    .annotation build Landroidx/annotation/u0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->I()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public z()Landroid/content/res/ColorStateList;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationBarView;->b:Lcom/google/android/material/navigation/NavigationBarMenuView;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/navigation/NavigationBarMenuView;->J()Landroid/content/res/ColorStateList;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public z0(Lcom/google/android/material/navigation/NavigationBarView$e;)V
    .locals 0
    .param p1    # Lcom/google/android/material/navigation/NavigationBarView$e;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/navigation/NavigationBarView;->f:Lcom/google/android/material/navigation/NavigationBarView$e;

    .line 3
    return-void
.end method

.class public final Landroidx/compose/ui/text/font/f1;
.super Ljava/lang/Object;
.source "PlatformFontVariationSettings.android.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPlatformFontVariationSettings.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformFontVariationSettings.android.kt\nandroidx/compose/ui/text/font/PlatformFontVariationSettings_androidKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,130:1\n71#2,5:131\n*S KotlinDebug\n*F\n+ 1 PlatformFontVariationSettings.android.kt\nandroidx/compose/ui/text/font/PlatformFontVariationSettings_androidKt\n*L\n41#1:131,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0007\n\u0002\u0008\u0003\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0001\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u001a)\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\t0\u0008*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0001\u00a2\u0006\u0004\u0008\n\u0010\u000b\u001a\u0019\u0010\u000e\u001a\u00020\u00032\u0008\u0010\r\u001a\u0004\u0018\u00010\u000cH\u0000\u00a2\u0006\u0004\u0008\u000e\u0010\u000f\u001a\u001b\u0010\u0010\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\r\u001a\u00020\u000cH\u0000\u00a2\u0006\u0004\u0008\u0010\u0010\u0011\u001a\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\u0012H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014\u00a8\u0006\u0015"
    }
    d2 = {
        "Landroidx/compose/ui/text/font/u0$e;",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "",
        "weightAdjustment",
        "",
        "f",
        "(Landroidx/compose/ui/text/font/u0$e;Landroidx/compose/ui/unit/e;I)Ljava/lang/String;",
        "",
        "Landroid/graphics/fonts/FontVariationAxis;",
        "d",
        "(Landroidx/compose/ui/text/font/u0$e;Landroidx/compose/ui/unit/e;I)[Landroid/graphics/fonts/FontVariationAxis;",
        "Landroid/content/Context;",
        "context",
        "c",
        "(Landroid/content/Context;)I",
        "e",
        "(Landroidx/compose/ui/text/font/u0$e;Landroid/content/Context;)Ljava/lang/String;",
        "",
        "b",
        "(F)F",
        "ui-text"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nPlatformFontVariationSettings.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformFontVariationSettings.android.kt\nandroidx/compose/ui/text/font/PlatformFontVariationSettings_androidKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,130:1\n71#2,5:131\n*S KotlinDebug\n*F\n+ 1 PlatformFontVariationSettings.android.kt\nandroidx/compose/ui/text/font/PlatformFontVariationSettings_androidKt\n*L\n41#1:131,5\n*E\n"
    }
.end annotation


# direct methods
.method public static synthetic a(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/u0$a;)Ljava/lang/CharSequence;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/ui/text/font/f1;->g(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/u0$a;)Ljava/lang/CharSequence;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final b(F)F
    .locals 2

    .prologue
    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 3
    const/high16 v1, 0x447a0000    # 1000.0f

    .line 5
    invoke-static {p0, v0, v1}, Lkotlin/ranges/RangesKt;->H(FFF)F

    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public static final c(Landroid/content/Context;)I
    .locals 3
    .param p0    # Landroid/content/Context;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_1

    .line 4
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 6
    const/16 v2, 0x1f

    .line 8
    if-lt v1, v2, :cond_1

    .line 10
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 17
    move-result-object v1

    .line 18
    invoke-static {v1}, Landroidx/compose/ui/platform/h;->a(Landroid/content/res/Configuration;)I

    .line 21
    move-result v1

    .line 22
    const v2, 0x7fffffff

    .line 25
    if-ne v1, v2, :cond_0

    .line 27
    return v0

    .line 28
    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 31
    move-result-object p0

    .line 32
    invoke-virtual {p0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 35
    move-result-object p0

    .line 36
    invoke-static {p0}, Landroidx/compose/ui/platform/h;->a(Landroid/content/res/Configuration;)I

    .line 39
    move-result p0

    .line 40
    return p0

    .line 41
    :cond_1
    return v0
.end method

.method public static final d(Landroidx/compose/ui/text/font/u0$e;Landroidx/compose/ui/unit/e;I)[Landroid/graphics/fonts/FontVariationAxis;
    .locals 7
    .param p0    # Landroidx/compose/ui/text/font/u0$e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p2, :cond_1

    .line 4
    invoke-virtual {p0}, Landroidx/compose/ui/text/font/u0$e;->b()Ljava/util/List;

    .line 7
    move-result-object p2

    .line 8
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 11
    move-result p2

    .line 12
    new-array v1, p2, [Landroid/graphics/fonts/FontVariationAxis;

    .line 14
    :goto_0
    if-ge v0, p2, :cond_0

    .line 16
    new-instance v2, Landroid/graphics/fonts/FontVariationAxis;

    .line 18
    invoke-virtual {p0}, Landroidx/compose/ui/text/font/u0$e;->b()Ljava/util/List;

    .line 21
    move-result-object v3

    .line 22
    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    move-result-object v3

    .line 26
    check-cast v3, Landroidx/compose/ui/text/font/u0$a;

    .line 28
    invoke-interface {v3}, Landroidx/compose/ui/text/font/u0$a;->a()Ljava/lang/String;

    .line 31
    move-result-object v3

    .line 32
    invoke-virtual {p0}, Landroidx/compose/ui/text/font/u0$e;->b()Ljava/util/List;

    .line 35
    move-result-object v4

    .line 36
    invoke-interface {v4, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 39
    move-result-object v4

    .line 40
    check-cast v4, Landroidx/compose/ui/text/font/u0$a;

    .line 42
    invoke-interface {v4, p1}, Landroidx/compose/ui/text/font/u0$a;->c(Landroidx/compose/ui/unit/e;)F

    .line 45
    move-result v4

    .line 46
    invoke-direct {v2, v3, v4}, Landroid/graphics/fonts/FontVariationAxis;-><init>(Ljava/lang/String;F)V

    .line 49
    aput-object v2, v1, v0

    .line 51
    add-int/lit8 v0, v0, 0x1

    .line 53
    goto :goto_0

    .line 54
    :cond_0
    return-object v1

    .line 55
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/ui/text/font/u0$e;->b()Ljava/util/List;

    .line 58
    move-result-object v1

    .line 59
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 62
    move-result v1

    .line 63
    move v2, v0

    .line 64
    :goto_1
    const-string v3, "wght"

    .line 66
    if-ge v2, v1, :cond_3

    .line 68
    invoke-virtual {p0}, Landroidx/compose/ui/text/font/u0$e;->b()Ljava/util/List;

    .line 71
    move-result-object v4

    .line 72
    invoke-interface {v4, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 75
    move-result-object v4

    .line 76
    check-cast v4, Landroidx/compose/ui/text/font/u0$a;

    .line 78
    invoke-interface {v4}, Landroidx/compose/ui/text/font/u0$a;->a()Ljava/lang/String;

    .line 81
    move-result-object v4

    .line 82
    invoke-static {v4, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 85
    move-result v4

    .line 86
    if-eqz v4, :cond_2

    .line 88
    invoke-virtual {p0}, Landroidx/compose/ui/text/font/u0$e;->b()Ljava/util/List;

    .line 91
    move-result-object v1

    .line 92
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 95
    move-result v1

    .line 96
    goto :goto_2

    .line 97
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 99
    goto :goto_1

    .line 100
    :cond_3
    invoke-virtual {p0}, Landroidx/compose/ui/text/font/u0$e;->b()Ljava/util/List;

    .line 103
    move-result-object v1

    .line 104
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 107
    move-result v1

    .line 108
    add-int/lit8 v1, v1, 0x1

    .line 110
    :goto_2
    new-array v2, v1, [Landroid/graphics/fonts/FontVariationAxis;

    .line 112
    :goto_3
    if-ge v0, v1, :cond_6

    .line 114
    invoke-virtual {p0}, Landroidx/compose/ui/text/font/u0$e;->b()Ljava/util/List;

    .line 117
    move-result-object v4

    .line 118
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 121
    move-result v4

    .line 122
    if-ne v0, v4, :cond_4

    .line 124
    new-instance v4, Landroid/graphics/fonts/FontVariationAxis;

    .line 126
    const/high16 v5, 0x43c80000    # 400.0f

    .line 128
    int-to-float v6, p2

    .line 129
    add-float/2addr v6, v5

    .line 130
    invoke-static {v6}, Landroidx/compose/ui/text/font/f1;->b(F)F

    .line 133
    move-result v5

    .line 134
    invoke-direct {v4, v3, v5}, Landroid/graphics/fonts/FontVariationAxis;-><init>(Ljava/lang/String;F)V

    .line 137
    goto :goto_4

    .line 138
    :cond_4
    invoke-virtual {p0}, Landroidx/compose/ui/text/font/u0$e;->b()Ljava/util/List;

    .line 141
    move-result-object v4

    .line 142
    invoke-interface {v4, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 145
    move-result-object v4

    .line 146
    check-cast v4, Landroidx/compose/ui/text/font/u0$a;

    .line 148
    invoke-interface {v4}, Landroidx/compose/ui/text/font/u0$a;->a()Ljava/lang/String;

    .line 151
    move-result-object v4

    .line 152
    invoke-static {v4, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 155
    move-result v4

    .line 156
    if-eqz v4, :cond_5

    .line 158
    new-instance v4, Landroid/graphics/fonts/FontVariationAxis;

    .line 160
    invoke-virtual {p0}, Landroidx/compose/ui/text/font/u0$e;->b()Ljava/util/List;

    .line 163
    move-result-object v5

    .line 164
    invoke-interface {v5, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 167
    move-result-object v5

    .line 168
    check-cast v5, Landroidx/compose/ui/text/font/u0$a;

    .line 170
    invoke-interface {v5, p1}, Landroidx/compose/ui/text/font/u0$a;->c(Landroidx/compose/ui/unit/e;)F

    .line 173
    move-result v5

    .line 174
    int-to-float v6, p2

    .line 175
    add-float/2addr v5, v6

    .line 176
    invoke-static {v5}, Landroidx/compose/ui/text/font/f1;->b(F)F

    .line 179
    move-result v5

    .line 180
    invoke-direct {v4, v3, v5}, Landroid/graphics/fonts/FontVariationAxis;-><init>(Ljava/lang/String;F)V

    .line 183
    goto :goto_4

    .line 184
    :cond_5
    new-instance v4, Landroid/graphics/fonts/FontVariationAxis;

    .line 186
    invoke-virtual {p0}, Landroidx/compose/ui/text/font/u0$e;->b()Ljava/util/List;

    .line 189
    move-result-object v5

    .line 190
    invoke-interface {v5, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 193
    move-result-object v5

    .line 194
    check-cast v5, Landroidx/compose/ui/text/font/u0$a;

    .line 196
    invoke-interface {v5}, Landroidx/compose/ui/text/font/u0$a;->a()Ljava/lang/String;

    .line 199
    move-result-object v5

    .line 200
    invoke-virtual {p0}, Landroidx/compose/ui/text/font/u0$e;->b()Ljava/util/List;

    .line 203
    move-result-object v6

    .line 204
    invoke-interface {v6, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 207
    move-result-object v6

    .line 208
    check-cast v6, Landroidx/compose/ui/text/font/u0$a;

    .line 210
    invoke-interface {v6, p1}, Landroidx/compose/ui/text/font/u0$a;->c(Landroidx/compose/ui/unit/e;)F

    .line 213
    move-result v6

    .line 214
    invoke-direct {v4, v5, v6}, Landroid/graphics/fonts/FontVariationAxis;-><init>(Ljava/lang/String;F)V

    .line 217
    :goto_4
    aput-object v4, v2, v0

    .line 219
    add-int/lit8 v0, v0, 0x1

    .line 221
    goto :goto_3

    .line 222
    :cond_6
    return-object v2
.end method

.method public static final e(Landroidx/compose/ui/text/font/u0$e;Landroid/content/Context;)Ljava/lang/String;
    .locals 1
    .param p0    # Landroidx/compose/ui/text/font/u0$e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/compose/ui/unit/a;->a(Landroid/content/Context;)Landroidx/compose/ui/unit/e;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {p1}, Landroidx/compose/ui/text/font/f1;->c(Landroid/content/Context;)I

    .line 8
    move-result p1

    .line 9
    invoke-static {p0, v0, p1}, Landroidx/compose/ui/text/font/f1;->f(Landroidx/compose/ui/text/font/u0$e;Landroidx/compose/ui/unit/e;I)Ljava/lang/String;

    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static final f(Landroidx/compose/ui/text/font/u0$e;Landroidx/compose/ui/unit/e;I)Ljava/lang/String;
    .locals 10
    .param p0    # Landroidx/compose/ui/text/font/u0$e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    if-nez p2, :cond_0

    .line 3
    invoke-virtual {p0}, Landroidx/compose/ui/text/font/u0$e;->b()Ljava/util/List;

    .line 6
    move-result-object v0

    .line 7
    new-instance v6, Landroidx/compose/ui/text/font/e1;

    .line 9
    invoke-direct {v6, p1}, Landroidx/compose/ui/text/font/e1;-><init>(Landroidx/compose/ui/unit/e;)V

    .line 12
    const/4 v4, 0x0

    .line 13
    const/4 v5, 0x0

    .line 14
    const/4 v1, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    const/16 v7, 0x1f

    .line 19
    const/4 v8, 0x0

    .line 20
    invoke-static/range {v0 .. v8}, Landroidx/compose/ui/util/e;->r(Ljava/util/List;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/text/font/u0$e;->b()Ljava/util/List;

    .line 28
    move-result-object v0

    .line 29
    move-object v1, v0

    .line 30
    check-cast v1, Ljava/util/Collection;

    .line 32
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 35
    move-result v1

    .line 36
    const/4 v2, 0x0

    .line 37
    const-string v3, ""

    .line 39
    move-object v4, v3

    .line 40
    move v3, v2

    .line 41
    :goto_0
    const/16 v5, 0x2c

    .line 43
    if-ge v2, v1, :cond_3

    .line 45
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 48
    move-result-object v6

    .line 49
    check-cast v6, Landroidx/compose/ui/text/font/u0$a;

    .line 51
    invoke-interface {v6}, Landroidx/compose/ui/text/font/u0$a;->a()Ljava/lang/String;

    .line 54
    move-result-object v7

    .line 55
    const-string v8, "wght"

    .line 57
    invoke-static {v7, v8}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 60
    move-result v7

    .line 61
    if-eqz v7, :cond_1

    .line 63
    invoke-interface {v6, p1}, Landroidx/compose/ui/text/font/u0$a;->c(Landroidx/compose/ui/unit/e;)F

    .line 66
    move-result v3

    .line 67
    int-to-float v7, p2

    .line 68
    add-float/2addr v3, v7

    .line 69
    invoke-static {v3}, Landroidx/compose/ui/text/font/f1;->b(F)F

    .line 72
    move-result v3

    .line 73
    const/4 v7, 0x1

    .line 74
    goto :goto_1

    .line 75
    :cond_1
    invoke-interface {v6, p1}, Landroidx/compose/ui/text/font/u0$a;->c(Landroidx/compose/ui/unit/e;)F

    .line 78
    move-result v7

    .line 79
    move v9, v7

    .line 80
    move v7, v3

    .line 81
    move v3, v9

    .line 82
    :goto_1
    if-eqz v2, :cond_2

    .line 84
    new-instance v8, Ljava/lang/StringBuilder;

    .line 86
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 89
    invoke-virtual {v8, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 95
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 98
    move-result-object v4

    .line 99
    :cond_2
    new-instance v5, Ljava/lang/StringBuilder;

    .line 101
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 104
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    const/16 v4, 0x27

    .line 109
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 112
    invoke-interface {v6}, Landroidx/compose/ui/text/font/u0$a;->a()Ljava/lang/String;

    .line 115
    move-result-object v4

    .line 116
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    const-string v4, "\' "

    .line 121
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 127
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 130
    move-result-object v4

    .line 131
    add-int/lit8 v2, v2, 0x1

    .line 133
    move v3, v7

    .line 134
    goto :goto_0

    .line 135
    :cond_3
    if-nez v3, :cond_5

    .line 137
    const/high16 p1, 0x43c80000    # 400.0f

    .line 139
    int-to-float p2, p2

    .line 140
    add-float/2addr p2, p1

    .line 141
    invoke-static {p2}, Landroidx/compose/ui/text/font/f1;->b(F)F

    .line 144
    move-result p1

    .line 145
    invoke-virtual {p0}, Landroidx/compose/ui/text/font/u0$e;->b()Ljava/util/List;

    .line 148
    move-result-object p0

    .line 149
    check-cast p0, Ljava/util/Collection;

    .line 151
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 154
    move-result p0

    .line 155
    if-nez p0, :cond_4

    .line 157
    new-instance p0, Ljava/lang/StringBuilder;

    .line 159
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 162
    invoke-virtual {p0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 165
    invoke-virtual {p0, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 168
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 171
    move-result-object v4

    .line 172
    :cond_4
    new-instance p0, Ljava/lang/StringBuilder;

    .line 174
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 177
    invoke-virtual {p0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 180
    const-string p2, "\'wght\' "

    .line 182
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 185
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 188
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 191
    move-result-object p0

    .line 192
    return-object p0

    .line 193
    :cond_5
    return-object v4
.end method

.method private static final g(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/u0$a;)Ljava/lang/CharSequence;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "\'"

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    invoke-interface {p1}, Landroidx/compose/ui/text/font/u0$a;->a()Ljava/lang/String;

    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    const-string v1, "\' "

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    invoke-interface {p1, p0}, Landroidx/compose/ui/text/font/u0$a;->c(Landroidx/compose/ui/unit/e;)F

    .line 23
    move-result p0

    .line 24
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 27
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    move-result-object p0

    .line 31
    return-object p0
.end method

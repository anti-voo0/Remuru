.class public final Landroidx/graphics/shapes/j;
.super Ljava/lang/Object;
.source "FloatMapping.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nFloatMapping.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatMapping.kt\nandroidx/graphics/shapes/FloatMappingKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 FloatList.kt\nandroidx/collection/FloatList\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,99:1\n1#2:100\n75#3:101\n190#3,3:104\n253#3,4:107\n193#3,2:111\n258#3:113\n195#3:114\n223#4,2:102\n1774#4,4:115\n*S KotlinDebug\n*F\n+ 1 FloatMapping.kt\nandroidx/graphics/shapes/FloatMappingKt\n*L\n42#1:101\n93#1:104,3\n93#1:107,4\n93#1:111,2\n93#1:113\n93#1:114\n42#1:102,2\n96#1:115,4\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0010\u0007\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u001a\'\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u001a\'\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u001a\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0007H\u0000\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\u00a8\u0006\u0011"
    }
    d2 = {
        "",
        "progress",
        "progressFrom",
        "progressTo",
        "",
        "b",
        "(FFF)Z",
        "Landroidx/collection/w;",
        "xValues",
        "yValues",
        "x",
        "a",
        "(Landroidx/collection/w;Landroidx/collection/w;F)F",
        "p",
        "",
        "c",
        "(Landroidx/collection/w;)V",
        "graphics-shapes_release"
    }
    k = 0x2
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nFloatMapping.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatMapping.kt\nandroidx/graphics/shapes/FloatMappingKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 FloatList.kt\nandroidx/collection/FloatList\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,99:1\n1#2:100\n75#3:101\n190#3,3:104\n253#3,4:107\n193#3,2:111\n258#3:113\n195#3:114\n223#4,2:102\n1774#4,4:115\n*S KotlinDebug\n*F\n+ 1 FloatMapping.kt\nandroidx/graphics/shapes/FloatMappingKt\n*L\n42#1:101\n93#1:104,3\n93#1:107,4\n93#1:111,2\n93#1:113\n93#1:114\n42#1:102,2\n96#1:115,4\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(Landroidx/collection/w;Landroidx/collection/w;F)F
    .locals 6
    .param p0    # Landroidx/collection/w;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/collection/w;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "xValues"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "yValues"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const/4 v0, 0x0

    .line 12
    cmpg-float v0, v0, p2

    .line 14
    if-gtz v0, :cond_3

    .line 16
    const/high16 v0, 0x3f800000    # 1.0f

    .line 18
    cmpg-float v1, p2, v0

    .line 20
    if-gtz v1, :cond_3

    .line 22
    const/4 v1, 0x0

    .line 23
    iget v2, p0, Landroidx/collection/w;->b:I

    .line 25
    invoke-static {v1, v2}, Lkotlin/ranges/RangesKt;->W1(II)Lkotlin/ranges/IntRange;

    .line 28
    move-result-object v1

    .line 29
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 32
    move-result-object v1

    .line 33
    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 36
    move-result v2

    .line 37
    if-eqz v2, :cond_2

    .line 39
    move-object v2, v1

    .line 40
    check-cast v2, Lkotlin/collections/IntIterator;

    .line 42
    invoke-virtual {v2}, Lkotlin/collections/IntIterator;->b()I

    .line 45
    move-result v2

    .line 46
    invoke-virtual {p0, v2}, Landroidx/collection/w;->w(I)F

    .line 49
    move-result v3

    .line 50
    add-int/lit8 v4, v2, 0x1

    .line 52
    iget v5, p0, Landroidx/collection/w;->b:I

    .line 54
    rem-int v5, v4, v5

    .line 56
    invoke-virtual {p0, v5}, Landroidx/collection/w;->w(I)F

    .line 59
    move-result v5

    .line 60
    invoke-static {p2, v3, v5}, Landroidx/graphics/shapes/j;->b(FFF)Z

    .line 63
    move-result v3

    .line 64
    if-eqz v3, :cond_0

    .line 66
    iget v1, p0, Landroidx/collection/w;->b:I

    .line 68
    rem-int/2addr v4, v1

    .line 69
    invoke-virtual {p0, v4}, Landroidx/collection/w;->w(I)F

    .line 72
    move-result v1

    .line 73
    invoke-virtual {p0, v2}, Landroidx/collection/w;->w(I)F

    .line 76
    move-result v3

    .line 77
    sub-float/2addr v1, v3

    .line 78
    invoke-static {v1, v0}, Landroidx/graphics/shapes/b0;->m(FF)F

    .line 81
    move-result v1

    .line 82
    invoke-virtual {p1, v4}, Landroidx/collection/w;->w(I)F

    .line 85
    move-result v3

    .line 86
    invoke-virtual {p1, v2}, Landroidx/collection/w;->w(I)F

    .line 89
    move-result v4

    .line 90
    sub-float/2addr v3, v4

    .line 91
    invoke-static {v3, v0}, Landroidx/graphics/shapes/b0;->m(FF)F

    .line 94
    move-result v3

    .line 95
    const v4, 0x3a83126f    # 0.001f

    .line 98
    cmpg-float v4, v1, v4

    .line 100
    if-gez v4, :cond_1

    .line 102
    const/high16 p0, 0x3f000000    # 0.5f

    .line 104
    goto :goto_0

    .line 105
    :cond_1
    invoke-virtual {p0, v2}, Landroidx/collection/w;->w(I)F

    .line 108
    move-result p0

    .line 109
    sub-float/2addr p2, p0

    .line 110
    invoke-static {p2, v0}, Landroidx/graphics/shapes/b0;->m(FF)F

    .line 113
    move-result p0

    .line 114
    div-float/2addr p0, v1

    .line 115
    :goto_0
    invoke-virtual {p1, v2}, Landroidx/collection/w;->w(I)F

    .line 118
    move-result p1

    .line 119
    mul-float/2addr v3, p0

    .line 120
    add-float/2addr v3, p1

    .line 121
    invoke-static {v3, v0}, Landroidx/graphics/shapes/b0;->m(FF)F

    .line 124
    move-result p0

    .line 125
    return p0

    .line 126
    :cond_2
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 128
    const-string p1, "Collection contains no element matching the predicate."

    .line 130
    invoke-direct {p0, p1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 133
    throw p0

    .line 134
    :cond_3
    new-instance p0, Ljava/lang/StringBuilder;

    .line 136
    const-string p1, "Invalid progress: "

    .line 138
    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 141
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 144
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 147
    move-result-object p0

    .line 148
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 150
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 153
    move-result-object p0

    .line 154
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 157
    throw p1
.end method

.method public static final b(FFF)Z
    .locals 3

    .prologue
    .line 1
    cmpl-float v0, p2, p1

    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    if-ltz v0, :cond_1

    .line 7
    cmpg-float p1, p1, p0

    .line 9
    if-gtz p1, :cond_0

    .line 11
    cmpg-float p0, p0, p2

    .line 13
    if-gtz p0, :cond_0

    .line 15
    return v1

    .line 16
    :cond_0
    return v2

    .line 17
    :cond_1
    cmpl-float p1, p0, p1

    .line 19
    if-gez p1, :cond_3

    .line 21
    cmpg-float p0, p0, p2

    .line 23
    if-gtz p0, :cond_2

    .line 25
    goto :goto_0

    .line 26
    :cond_2
    return v2

    .line 27
    :cond_3
    :goto_0
    return v1
.end method

.method public static final c(Landroidx/collection/w;)V
    .locals 12
    .param p0    # Landroidx/collection/w;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "p"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 8
    iget-object v1, p0, Landroidx/collection/w;->a:[F

    .line 10
    iget v2, p0, Landroidx/collection/w;->b:I

    .line 12
    const/4 v3, 0x0

    .line 13
    move v4, v3

    .line 14
    :goto_0
    const/4 v5, 0x1

    .line 15
    if-ge v4, v2, :cond_1

    .line 17
    aget v6, v1, v4

    .line 19
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 25
    const/4 v0, 0x0

    .line 26
    cmpg-float v0, v0, v6

    .line 28
    if-gtz v0, :cond_0

    .line 30
    const/high16 v0, 0x3f800000    # 1.0f

    .line 32
    cmpg-float v0, v6, v0

    .line 34
    if-gtz v0, :cond_0

    .line 36
    goto :goto_1

    .line 37
    :cond_0
    move v5, v3

    .line 38
    :goto_1
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 41
    move-result-object v0

    .line 42
    add-int/lit8 v4, v4, 0x1

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_8

    .line 51
    iget v0, p0, Landroidx/collection/w;->b:I

    .line 53
    invoke-static {v5, v0}, Lkotlin/ranges/RangesKt;->W1(II)Lkotlin/ranges/IntRange;

    .line 56
    move-result-object v0

    .line 57
    instance-of v1, v0, Ljava/util/Collection;

    .line 59
    if-eqz v1, :cond_2

    .line 61
    move-object v1, v0

    .line 62
    check-cast v1, Ljava/util/Collection;

    .line 64
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 67
    move-result v1

    .line 68
    if-eqz v1, :cond_2

    .line 70
    move v1, v3

    .line 71
    goto :goto_3

    .line 72
    :cond_2
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 75
    move-result-object v0

    .line 76
    move v1, v3

    .line 77
    :cond_3
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 80
    move-result v2

    .line 81
    if-eqz v2, :cond_5

    .line 83
    move-object v2, v0

    .line 84
    check-cast v2, Lkotlin/collections/IntIterator;

    .line 86
    invoke-virtual {v2}, Lkotlin/collections/IntIterator;->b()I

    .line 89
    move-result v2

    .line 90
    invoke-virtual {p0, v2}, Landroidx/collection/w;->w(I)F

    .line 93
    move-result v4

    .line 94
    sub-int/2addr v2, v5

    .line 95
    invoke-virtual {p0, v2}, Landroidx/collection/w;->w(I)F

    .line 98
    move-result v2

    .line 99
    cmpg-float v2, v4, v2

    .line 101
    if-gez v2, :cond_3

    .line 103
    add-int/lit8 v1, v1, 0x1

    .line 105
    if-ltz v1, :cond_4

    .line 107
    goto :goto_2

    .line 108
    :cond_4
    invoke-static {}, Lkotlin/collections/CollectionsKt;->a0()V

    .line 111
    const/4 p0, 0x0

    .line 112
    throw p0

    .line 113
    :cond_5
    :goto_3
    if-gt v1, v5, :cond_6

    .line 115
    move v3, v5

    .line 116
    :cond_6
    if-eqz v3, :cond_7

    .line 118
    return-void

    .line 119
    :cond_7
    const/16 v10, 0x1f

    .line 121
    const/4 v11, 0x0

    .line 122
    const/4 v5, 0x0

    .line 123
    const/4 v6, 0x0

    .line 124
    const/4 v7, 0x0

    .line 125
    const/4 v8, 0x0

    .line 126
    const/4 v9, 0x0

    .line 127
    move-object v4, p0

    .line 128
    invoke-static/range {v4 .. v11}, Landroidx/collection/w;->T(Landroidx/collection/w;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;ILjava/lang/Object;)Ljava/lang/String;

    .line 131
    move-result-object p0

    .line 132
    const-string v0, "FloatMapping - Progress wraps more than once: "

    .line 134
    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 137
    move-result-object p0

    .line 138
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 140
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 143
    move-result-object p0

    .line 144
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 147
    throw v0

    .line 148
    :cond_8
    move-object v1, p0

    .line 149
    const/16 v7, 0x1f

    .line 151
    const/4 v8, 0x0

    .line 152
    const/4 v2, 0x0

    .line 153
    const/4 v3, 0x0

    .line 154
    const/4 v4, 0x0

    .line 155
    const/4 v5, 0x0

    .line 156
    const/4 v6, 0x0

    .line 157
    invoke-static/range {v1 .. v8}, Landroidx/collection/w;->T(Landroidx/collection/w;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;ILjava/lang/Object;)Ljava/lang/String;

    .line 160
    move-result-object p0

    .line 161
    const-string v0, "FloatMapping - Progress outside of range: "

    .line 163
    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 166
    move-result-object p0

    .line 167
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 169
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 172
    move-result-object p0

    .line 173
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 176
    throw v0
.end method

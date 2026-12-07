.class public final Landroidx/compose/material3/carousel/t0;
.super Ljava/lang/Object;
.source "KeylineSnapPosition.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\'\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0000\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u001a\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0008\u001a\u00020\u0007H\u0000\u00a2\u0006\u0004\u0008\n\u0010\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "Landroidx/compose/material3/carousel/y0;",
        "strategy",
        "",
        "itemIndex",
        "itemCount",
        "b",
        "(Landroidx/compose/material3/carousel/y0;II)I",
        "Landroidx/compose/material3/carousel/b0;",
        "pageSize",
        "Landroidx/compose/foundation/gestures/snapping/o;",
        "a",
        "(Landroidx/compose/material3/carousel/b0;)Landroidx/compose/foundation/gestures/snapping/o;",
        "material3"
    }
    k = 0x2
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final a(Landroidx/compose/material3/carousel/b0;)Landroidx/compose/foundation/gestures/snapping/o;
    .locals 1
    .param p0    # Landroidx/compose/material3/carousel/b0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/carousel/t0$a;

    .line 3
    invoke-direct {v0, p0}, Landroidx/compose/material3/carousel/t0$a;-><init>(Landroidx/compose/material3/carousel/b0;)V

    .line 6
    return-object v0
.end method

.method public static final b(Landroidx/compose/material3/carousel/y0;II)I
    .locals 5
    .param p0    # Landroidx/compose/material3/carousel/y0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/material3/carousel/y0;->l()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 8
    return v1

    .line 9
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/material3/carousel/y0;->e()Landroidx/compose/material3/carousel/p0;

    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Landroidx/compose/material3/carousel/p0;->o()Landroidx/compose/material3/carousel/o0;

    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Landroidx/compose/material3/carousel/o0;->m()F

    .line 20
    move-result v0

    .line 21
    invoke-virtual {p0}, Landroidx/compose/material3/carousel/y0;->g()F

    .line 24
    move-result v2

    .line 25
    const/high16 v3, 0x40000000    # 2.0f

    .line 27
    div-float/2addr v2, v3

    .line 28
    sub-float/2addr v0, v2

    .line 29
    invoke-static {v0}, Lkotlin/math/MathKt;->L0(F)I

    .line 32
    move-result v0

    .line 33
    invoke-virtual {p0}, Landroidx/compose/material3/carousel/y0;->k()Ljava/util/List;

    .line 36
    move-result-object v2

    .line 37
    invoke-static {v2}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 40
    move-result v2

    .line 41
    if-gt p1, v2, :cond_1

    .line 43
    invoke-virtual {p0}, Landroidx/compose/material3/carousel/y0;->k()Ljava/util/List;

    .line 46
    move-result-object v0

    .line 47
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 50
    move-result v0

    .line 51
    sub-int/2addr v0, p1

    .line 52
    invoke-virtual {p0}, Landroidx/compose/material3/carousel/y0;->k()Ljava/util/List;

    .line 55
    move-result-object v2

    .line 56
    invoke-static {v2}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 59
    move-result v2

    .line 60
    invoke-static {v0, v1, v2}, Lkotlin/ranges/RangesKt;->I(III)I

    .line 63
    move-result v0

    .line 64
    invoke-virtual {p0}, Landroidx/compose/material3/carousel/y0;->k()Ljava/util/List;

    .line 67
    move-result-object v2

    .line 68
    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 71
    move-result-object v0

    .line 72
    check-cast v0, Landroidx/compose/material3/carousel/p0;

    .line 74
    invoke-virtual {v0}, Landroidx/compose/material3/carousel/p0;->o()Landroidx/compose/material3/carousel/o0;

    .line 77
    move-result-object v0

    .line 78
    invoke-virtual {v0}, Landroidx/compose/material3/carousel/o0;->m()F

    .line 81
    move-result v0

    .line 82
    invoke-virtual {p0}, Landroidx/compose/material3/carousel/y0;->g()F

    .line 85
    move-result v2

    .line 86
    div-float/2addr v2, v3

    .line 87
    sub-float/2addr v0, v2

    .line 88
    invoke-static {v0}, Lkotlin/math/MathKt;->L0(F)I

    .line 91
    move-result v0

    .line 92
    :cond_1
    add-int/lit8 v2, p2, -0x1

    .line 94
    invoke-virtual {p0}, Landroidx/compose/material3/carousel/y0;->f()Ljava/util/List;

    .line 97
    move-result-object v4

    .line 98
    invoke-static {v4}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 101
    move-result v4

    .line 102
    sub-int v4, v2, v4

    .line 104
    if-lt p1, v4, :cond_2

    .line 106
    invoke-virtual {p0}, Landroidx/compose/material3/carousel/y0;->e()Landroidx/compose/material3/carousel/p0;

    .line 109
    move-result-object v4

    .line 110
    invoke-virtual {v4}, Landroidx/compose/material3/carousel/p0;->w()I

    .line 113
    move-result v4

    .line 114
    if-le p2, v4, :cond_2

    .line 116
    invoke-virtual {p0}, Landroidx/compose/material3/carousel/y0;->f()Ljava/util/List;

    .line 119
    move-result-object p2

    .line 120
    invoke-static {p2}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 123
    move-result p2

    .line 124
    sub-int/2addr v2, p1

    .line 125
    sub-int/2addr p2, v2

    .line 126
    invoke-virtual {p0}, Landroidx/compose/material3/carousel/y0;->f()Ljava/util/List;

    .line 129
    move-result-object p1

    .line 130
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 133
    move-result p1

    .line 134
    invoke-static {p2, v1, p1}, Lkotlin/ranges/RangesKt;->I(III)I

    .line 137
    move-result p1

    .line 138
    invoke-virtual {p0}, Landroidx/compose/material3/carousel/y0;->f()Ljava/util/List;

    .line 141
    move-result-object p2

    .line 142
    invoke-interface {p2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 145
    move-result-object p1

    .line 146
    check-cast p1, Landroidx/compose/material3/carousel/p0;

    .line 148
    invoke-virtual {p1}, Landroidx/compose/material3/carousel/p0;->o()Landroidx/compose/material3/carousel/o0;

    .line 151
    move-result-object p1

    .line 152
    invoke-virtual {p1}, Landroidx/compose/material3/carousel/o0;->m()F

    .line 155
    move-result p1

    .line 156
    invoke-virtual {p0}, Landroidx/compose/material3/carousel/y0;->g()F

    .line 159
    move-result p0

    .line 160
    div-float/2addr p0, v3

    .line 161
    sub-float/2addr p1, p0

    .line 162
    invoke-static {p1}, Lkotlin/math/MathKt;->L0(F)I

    .line 165
    move-result p0

    .line 166
    return p0

    .line 167
    :cond_2
    return v0
.end method

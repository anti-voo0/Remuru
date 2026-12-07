.class public final Landroidx/graphics/shapes/l$a;
.super Ljava/lang/Object;
.source "PolygonMeasure.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/graphics/shapes/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPolygonMeasure.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PolygonMeasure.kt\nandroidx/graphics/shapes/MeasuredPolygon$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Utils.kt\nandroidx/graphics/shapes/Utils\n*L\n1#1,353:1\n2949#2:354\n2847#2,3:355\n2850#2,6:359\n1#3:358\n108#4,4:365\n*S KotlinDebug\n*F\n+ 1 PolygonMeasure.kt\nandroidx/graphics/shapes/MeasuredPolygon$Companion\n*L\n259#1:354\n259#1:355,3\n259#1:359,6\n259#1:358\n275#1:365,4\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000\u00a2\u0006\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "Landroidx/graphics/shapes/l$a;",
        "",
        "<init>",
        "()V",
        "Landroidx/graphics/shapes/m;",
        "measurer",
        "Landroidx/graphics/shapes/x;",
        "polygon",
        "Landroidx/graphics/shapes/l;",
        "a",
        "(Landroidx/graphics/shapes/m;Landroidx/graphics/shapes/x;)Landroidx/graphics/shapes/l;",
        "graphics-shapes_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nPolygonMeasure.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PolygonMeasure.kt\nandroidx/graphics/shapes/MeasuredPolygon$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Utils.kt\nandroidx/graphics/shapes/Utils\n*L\n1#1,353:1\n2949#2:354\n2847#2,3:355\n2850#2,6:359\n1#3:358\n108#4,4:365\n*S KotlinDebug\n*F\n+ 1 PolygonMeasure.kt\nandroidx/graphics/shapes/MeasuredPolygon$Companion\n*L\n259#1:354\n259#1:355,3\n259#1:359,6\n259#1:358\n275#1:365,4\n*E\n"
    }
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Landroidx/graphics/shapes/m;Landroidx/graphics/shapes/x;)Landroidx/graphics/shapes/l;
    .locals 11
    .param p1    # Landroidx/graphics/shapes/m;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/graphics/shapes/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "measurer"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "polygon"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    new-instance v4, Ljava/util/ArrayList;

    .line 13
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 16
    new-instance v0, Ljava/util/ArrayList;

    .line 18
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 21
    invoke-virtual {p2}, Landroidx/graphics/shapes/x;->j()Ljava/util/List;

    .line 24
    move-result-object v1

    .line 25
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 28
    move-result v1

    .line 29
    const/4 v2, 0x0

    .line 30
    move v3, v2

    .line 31
    :goto_0
    const/4 v5, 0x2

    .line 32
    if-ge v3, v1, :cond_2

    .line 34
    invoke-virtual {p2}, Landroidx/graphics/shapes/x;->j()Ljava/util/List;

    .line 37
    move-result-object v6

    .line 38
    invoke-interface {v6, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 41
    move-result-object v6

    .line 42
    check-cast v6, Landroidx/graphics/shapes/g;

    .line 44
    invoke-virtual {v6}, Landroidx/graphics/shapes/g;->a()Ljava/util/List;

    .line 47
    move-result-object v7

    .line 48
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 51
    move-result v7

    .line 52
    move v8, v2

    .line 53
    :goto_1
    if-ge v8, v7, :cond_1

    .line 55
    instance-of v9, v6, Landroidx/graphics/shapes/g$a;

    .line 57
    if-eqz v9, :cond_0

    .line 59
    invoke-virtual {v6}, Landroidx/graphics/shapes/g;->a()Ljava/util/List;

    .line 62
    move-result-object v9

    .line 63
    invoke-interface {v9}, Ljava/util/List;->size()I

    .line 66
    move-result v9

    .line 67
    div-int/2addr v9, v5

    .line 68
    if-ne v8, v9, :cond_0

    .line 70
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 73
    move-result v9

    .line 74
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 77
    move-result-object v9

    .line 78
    new-instance v10, Lkotlin/Pair;

    .line 80
    invoke-direct {v10, v6, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 83
    invoke-virtual {v0, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 86
    :cond_0
    invoke-virtual {v6}, Landroidx/graphics/shapes/g;->a()Ljava/util/List;

    .line 89
    move-result-object v9

    .line 90
    invoke-interface {v9, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 93
    move-result-object v9

    .line 94
    invoke-virtual {v4, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 97
    add-int/lit8 v8, v8, 0x1

    .line 99
    goto :goto_1

    .line 100
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 102
    goto :goto_0

    .line 103
    :cond_2
    const/4 p2, 0x0

    .line 104
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 107
    move-result-object v1

    .line 108
    const/16 v3, 0x9

    .line 110
    invoke-static {v4, v3}, Lkotlin/collections/CollectionsKt;->d0(Ljava/lang/Iterable;I)I

    .line 113
    move-result v3

    .line 114
    if-nez v3, :cond_3

    .line 116
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 119
    move-result-object p2

    .line 120
    goto :goto_3

    .line 121
    :cond_3
    new-instance v6, Ljava/util/ArrayList;

    .line 123
    add-int/lit8 v3, v3, 0x1

    .line 125
    invoke-direct {v6, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 128
    invoke-virtual {v6, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 131
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 134
    move-result v3

    .line 135
    move v7, v2

    .line 136
    :goto_2
    if-ge v7, v3, :cond_5

    .line 138
    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 141
    move-result-object v8

    .line 142
    add-int/lit8 v7, v7, 0x1

    .line 144
    check-cast v8, Landroidx/graphics/shapes/d;

    .line 146
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 149
    move-result v1

    .line 150
    invoke-interface {p1, v8}, Landroidx/graphics/shapes/m;->b(Landroidx/graphics/shapes/d;)F

    .line 153
    move-result v8

    .line 154
    cmpl-float v9, v8, p2

    .line 156
    if-ltz v9, :cond_4

    .line 158
    sget-object v9, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 160
    add-float/2addr v1, v8

    .line 161
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 164
    move-result-object v1

    .line 165
    invoke-virtual {v6, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 168
    goto :goto_2

    .line 169
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 171
    const-string p2, "Measured cubic is expected to be greater or equal to zero"

    .line 173
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 176
    throw p1

    .line 177
    :cond_5
    move-object p2, v6

    .line 178
    :goto_3
    invoke-static {p2}, Lkotlin/collections/CollectionsKt;->u3(Ljava/util/List;)Ljava/lang/Object;

    .line 181
    move-result-object v1

    .line 182
    check-cast v1, Ljava/lang/Number;

    .line 184
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 187
    move-result v1

    .line 188
    move v3, v5

    .line 189
    new-instance v5, Landroidx/collection/s1;

    .line 191
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 194
    move-result v6

    .line 195
    const/4 v7, 0x0

    .line 196
    invoke-direct {v5, v6, v7}, Landroidx/collection/w;-><init>(ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 199
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 202
    move-result v6

    .line 203
    move v7, v2

    .line 204
    :goto_4
    if-ge v7, v6, :cond_6

    .line 206
    invoke-interface {p2, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 209
    move-result-object v8

    .line 210
    check-cast v8, Ljava/lang/Number;

    .line 212
    invoke-virtual {v8}, Ljava/lang/Number;->floatValue()F

    .line 215
    move-result v8

    .line 216
    div-float/2addr v8, v1

    .line 217
    invoke-virtual {v5, v8}, Landroidx/collection/s1;->b0(F)Z

    .line 220
    add-int/lit8 v7, v7, 0x1

    .line 222
    goto :goto_4

    .line 223
    :cond_6
    invoke-static {}, Lkotlin/collections/CollectionsKt;->j()Ljava/util/List;

    .line 226
    move-result-object p2

    .line 227
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 230
    move-result v1

    .line 231
    :goto_5
    if-ge v2, v1, :cond_7

    .line 233
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 236
    move-result-object v6

    .line 237
    check-cast v6, Lkotlin/Pair;

    .line 239
    invoke-virtual {v6}, Lkotlin/Pair;->f()Ljava/lang/Object;

    .line 242
    move-result-object v6

    .line 243
    check-cast v6, Ljava/lang/Number;

    .line 245
    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    .line 248
    move-result v6

    .line 249
    new-instance v7, Landroidx/graphics/shapes/u;

    .line 251
    invoke-virtual {v5, v6}, Landroidx/collection/w;->w(I)F

    .line 254
    move-result v8

    .line 255
    add-int/lit8 v6, v6, 0x1

    .line 257
    invoke-virtual {v5, v6}, Landroidx/collection/w;->w(I)F

    .line 260
    move-result v6

    .line 261
    add-float/2addr v6, v8

    .line 262
    int-to-float v8, v3

    .line 263
    div-float/2addr v6, v8

    .line 264
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 267
    move-result-object v8

    .line 268
    check-cast v8, Lkotlin/Pair;

    .line 270
    invoke-virtual {v8}, Lkotlin/Pair;->e()Ljava/lang/Object;

    .line 273
    move-result-object v8

    .line 274
    check-cast v8, Landroidx/graphics/shapes/g;

    .line 276
    invoke-direct {v7, v6, v8}, Landroidx/graphics/shapes/u;-><init>(FLandroidx/graphics/shapes/g;)V

    .line 279
    move-object v6, p2

    .line 280
    check-cast v6, Lkotlin/collections/builders/ListBuilder;

    .line 282
    invoke-virtual {v6, v7}, Lkotlin/collections/builders/ListBuilder;->add(Ljava/lang/Object;)Z

    .line 285
    add-int/lit8 v2, v2, 0x1

    .line 287
    goto :goto_5

    .line 288
    :cond_7
    invoke-static {p2}, Lkotlin/collections/CollectionsKt;->b(Ljava/util/List;)Ljava/util/List;

    .line 291
    move-result-object v3

    .line 292
    new-instance v1, Landroidx/graphics/shapes/l;

    .line 294
    const/4 v6, 0x0

    .line 295
    move-object v2, p1

    .line 296
    invoke-direct/range {v1 .. v6}, Landroidx/graphics/shapes/l;-><init>(Landroidx/graphics/shapes/m;Ljava/util/List;Ljava/util/List;Landroidx/collection/w;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 299
    return-object v1
.end method

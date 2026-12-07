.class public final Landroidx/graphics/shapes/n$a;
.super Ljava/lang/Object;
.source "Morph.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/graphics/shapes/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nMorph.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Morph.kt\nandroidx/graphics/shapes/Morph$Companion\n+ 2 Utils.kt\nandroidx/graphics/shapes/Utils\n*L\n1#1,342:1\n108#2,4:343\n108#2,4:347\n108#2,4:351\n108#2,4:355\n108#2,4:359\n*S KotlinDebug\n*F\n+ 1 Morph.kt\nandroidx/graphics/shapes/Morph$Companion\n*L\n239#1:343,4\n284#1:347,4\n290#1:351,4\n297#1:355,4\n304#1:359,4\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0080\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J1\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u00080\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0001\u00a2\u0006\u0004\u0008\n\u0010\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "Landroidx/graphics/shapes/n$a;",
        "",
        "<init>",
        "()V",
        "Landroidx/graphics/shapes/x;",
        "p1",
        "p2",
        "",
        "Lkotlin/Pair;",
        "Landroidx/graphics/shapes/d;",
        "a",
        "(Landroidx/graphics/shapes/x;Landroidx/graphics/shapes/x;)Ljava/util/List;",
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
        "SMAP\nMorph.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Morph.kt\nandroidx/graphics/shapes/Morph$Companion\n+ 2 Utils.kt\nandroidx/graphics/shapes/Utils\n*L\n1#1,342:1\n108#2,4:343\n108#2,4:347\n108#2,4:351\n108#2,4:355\n108#2,4:359\n*S KotlinDebug\n*F\n+ 1 Morph.kt\nandroidx/graphics/shapes/Morph$Companion\n*L\n239#1:343,4\n284#1:347,4\n290#1:351,4\n297#1:355,4\n304#1:359,4\n*E\n"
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
.method public final a(Landroidx/graphics/shapes/x;Landroidx/graphics/shapes/x;)Ljava/util/List;
    .locals 13
    .param p1    # Landroidx/graphics/shapes/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/graphics/shapes/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/graphics/shapes/x;",
            "Landroidx/graphics/shapes/x;",
            ")",
            "Ljava/util/List<",
            "Lkotlin/Pair<",
            "Landroidx/graphics/shapes/d;",
            "Landroidx/graphics/shapes/d;",
            ">;>;"
        }
    .end annotation

    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "p1"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "p2"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    sget-object v0, Landroidx/graphics/shapes/l;->f:Landroidx/graphics/shapes/l$a;

    .line 13
    new-instance v1, Landroidx/graphics/shapes/b;

    .line 15
    invoke-virtual {p1}, Landroidx/graphics/shapes/x;->g()F

    .line 18
    move-result v2

    .line 19
    invoke-virtual {p1}, Landroidx/graphics/shapes/x;->h()F

    .line 22
    move-result v3

    .line 23
    invoke-direct {v1, v2, v3}, Landroidx/graphics/shapes/b;-><init>(FF)V

    .line 26
    invoke-virtual {v0, v1, p1}, Landroidx/graphics/shapes/l$a;->a(Landroidx/graphics/shapes/m;Landroidx/graphics/shapes/x;)Landroidx/graphics/shapes/l;

    .line 29
    move-result-object p1

    .line 30
    new-instance v1, Landroidx/graphics/shapes/b;

    .line 32
    invoke-virtual {p2}, Landroidx/graphics/shapes/x;->g()F

    .line 35
    move-result v2

    .line 36
    invoke-virtual {p2}, Landroidx/graphics/shapes/x;->h()F

    .line 39
    move-result v3

    .line 40
    invoke-direct {v1, v2, v3}, Landroidx/graphics/shapes/b;-><init>(FF)V

    .line 43
    invoke-virtual {v0, v1, p2}, Landroidx/graphics/shapes/l$a;->a(Landroidx/graphics/shapes/m;Landroidx/graphics/shapes/x;)Landroidx/graphics/shapes/l;

    .line 46
    move-result-object p2

    .line 47
    invoke-virtual {p1}, Landroidx/graphics/shapes/l;->n()Ljava/util/List;

    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {p2}, Landroidx/graphics/shapes/l;->n()Ljava/util/List;

    .line 54
    move-result-object v1

    .line 55
    invoke-static {v0, v1}, Landroidx/graphics/shapes/h;->c(Ljava/util/List;Ljava/util/List;)Landroidx/graphics/shapes/f;

    .line 58
    move-result-object v0

    .line 59
    const/4 v1, 0x0

    .line 60
    invoke-virtual {v0, v1}, Landroidx/graphics/shapes/f;->a(F)F

    .line 63
    move-result v1

    .line 64
    invoke-virtual {p2, v1}, Landroidx/graphics/shapes/l;->l(F)Landroidx/graphics/shapes/l;

    .line 67
    move-result-object p2

    .line 68
    new-instance v2, Ljava/util/ArrayList;

    .line 70
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 73
    const/4 v3, 0x0

    .line 74
    invoke-static {p1, v3}, Lkotlin/collections/CollectionsKt;->b3(Ljava/util/List;I)Ljava/lang/Object;

    .line 77
    move-result-object v4

    .line 78
    check-cast v4, Landroidx/graphics/shapes/l$b;

    .line 80
    invoke-static {p2, v3}, Lkotlin/collections/CollectionsKt;->b3(Ljava/util/List;I)Ljava/lang/Object;

    .line 83
    move-result-object v3

    .line 84
    check-cast v3, Landroidx/graphics/shapes/l$b;

    .line 86
    const/4 v5, 0x1

    .line 87
    move v6, v5

    .line 88
    :goto_0
    if-eqz v4, :cond_4

    .line 90
    if-eqz v3, :cond_4

    .line 92
    invoke-virtual {p1}, Landroidx/graphics/shapes/l;->c()I

    .line 95
    move-result v7

    .line 96
    const/high16 v8, 0x3f800000    # 1.0f

    .line 98
    if-ne v5, v7, :cond_0

    .line 100
    move v7, v8

    .line 101
    goto :goto_1

    .line 102
    :cond_0
    invoke-virtual {v4}, Landroidx/graphics/shapes/l$b;->c()F

    .line 105
    move-result v7

    .line 106
    :goto_1
    invoke-virtual {p2}, Landroidx/graphics/shapes/l;->c()I

    .line 109
    move-result v9

    .line 110
    if-ne v6, v9, :cond_1

    .line 112
    move v9, v8

    .line 113
    goto :goto_2

    .line 114
    :cond_1
    invoke-virtual {v3}, Landroidx/graphics/shapes/l$b;->c()F

    .line 117
    move-result v9

    .line 118
    add-float/2addr v9, v1

    .line 119
    invoke-static {v9, v8}, Landroidx/graphics/shapes/b0;->m(FF)F

    .line 122
    move-result v9

    .line 123
    invoke-virtual {v0, v9}, Landroidx/graphics/shapes/f;->b(F)F

    .line 126
    move-result v9

    .line 127
    :goto_2
    invoke-static {v7, v9}, Ljava/lang/Math;->min(FF)F

    .line 130
    move-result v10

    .line 131
    const v11, 0x358637bd    # 1.0E-6f

    .line 134
    add-float/2addr v11, v10

    .line 135
    cmpl-float v7, v7, v11

    .line 137
    if-lez v7, :cond_2

    .line 139
    invoke-virtual {v4, v10}, Landroidx/graphics/shapes/l$b;->a(F)Lkotlin/Pair;

    .line 142
    move-result-object v4

    .line 143
    goto :goto_3

    .line 144
    :cond_2
    add-int/lit8 v7, v5, 0x1

    .line 146
    invoke-static {p1, v5}, Lkotlin/collections/CollectionsKt;->b3(Ljava/util/List;I)Ljava/lang/Object;

    .line 149
    move-result-object v5

    .line 150
    new-instance v12, Lkotlin/Pair;

    .line 152
    invoke-direct {v12, v4, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 155
    move v5, v7

    .line 156
    move-object v4, v12

    .line 157
    :goto_3
    invoke-virtual {v4}, Lkotlin/Pair;->a()Ljava/lang/Object;

    .line 160
    move-result-object v7

    .line 161
    check-cast v7, Landroidx/graphics/shapes/l$b;

    .line 163
    invoke-virtual {v4}, Lkotlin/Pair;->b()Ljava/lang/Object;

    .line 166
    move-result-object v4

    .line 167
    check-cast v4, Landroidx/graphics/shapes/l$b;

    .line 169
    cmpl-float v9, v9, v11

    .line 171
    if-lez v9, :cond_3

    .line 173
    invoke-virtual {v0, v10}, Landroidx/graphics/shapes/f;->a(F)F

    .line 176
    move-result v9

    .line 177
    sub-float/2addr v9, v1

    .line 178
    invoke-static {v9, v8}, Landroidx/graphics/shapes/b0;->m(FF)F

    .line 181
    move-result v8

    .line 182
    invoke-virtual {v3, v8}, Landroidx/graphics/shapes/l$b;->a(F)Lkotlin/Pair;

    .line 185
    move-result-object v3

    .line 186
    goto :goto_4

    .line 187
    :cond_3
    add-int/lit8 v8, v6, 0x1

    .line 189
    invoke-static {p2, v6}, Lkotlin/collections/CollectionsKt;->b3(Ljava/util/List;I)Ljava/lang/Object;

    .line 192
    move-result-object v6

    .line 193
    new-instance v9, Lkotlin/Pair;

    .line 195
    invoke-direct {v9, v3, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 198
    move v6, v8

    .line 199
    move-object v3, v9

    .line 200
    :goto_4
    invoke-virtual {v3}, Lkotlin/Pair;->a()Ljava/lang/Object;

    .line 203
    move-result-object v8

    .line 204
    check-cast v8, Landroidx/graphics/shapes/l$b;

    .line 206
    invoke-virtual {v3}, Lkotlin/Pair;->b()Ljava/lang/Object;

    .line 209
    move-result-object v3

    .line 210
    check-cast v3, Landroidx/graphics/shapes/l$b;

    .line 212
    invoke-virtual {v7}, Landroidx/graphics/shapes/l$b;->b()Landroidx/graphics/shapes/d;

    .line 215
    move-result-object v7

    .line 216
    invoke-virtual {v8}, Landroidx/graphics/shapes/l$b;->b()Landroidx/graphics/shapes/d;

    .line 219
    move-result-object v8

    .line 220
    new-instance v9, Lkotlin/Pair;

    .line 222
    invoke-direct {v9, v7, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 225
    invoke-interface {v2, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 228
    goto/16 :goto_0

    .line 230
    :cond_4
    if-nez v4, :cond_5

    .line 232
    if-nez v3, :cond_5

    .line 234
    return-object v2

    .line 235
    :cond_5
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 237
    const-string p2, "Expected both Polygon\'s Cubic to be fully matched"

    .line 239
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 242
    throw p1
.end method

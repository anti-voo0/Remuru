.class final Landroidx/compose/material3/k2$b;
.super Ljava/lang/Object;
.source "Badge.kt"

# interfaces
.implements Landroidx/compose/ui/layout/f1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/k2;->h(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nBadge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Badge.kt\nandroidx/compose/material3/BadgeKt$BadgedBox$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,235:1\n563#2,2:236\n34#2,6:238\n565#2:244\n563#2,2:245\n34#2,6:247\n565#2:253\n*S KotlinDebug\n*F\n+ 1 Badge.kt\nandroidx/compose/material3/BadgeKt$BadgedBox$1$1\n*L\n82#1:236,2\n82#1:238,6\n82#1:244\n90#1:245,2\n90#1:247,6\n90#1:253\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nBadge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Badge.kt\nandroidx/compose/material3/BadgeKt$BadgedBox$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,235:1\n563#2,2:236\n34#2,6:238\n565#2:244\n563#2,2:245\n34#2,6:247\n565#2:253\n*S KotlinDebug\n*F\n+ 1 Badge.kt\nandroidx/compose/material3/BadgeKt$BadgedBox$1$1\n*L\n82#1:236,2\n82#1:238,6\n82#1:244\n90#1:245,2\n90#1:247,6\n90#1:253\n*E\n"
    }
.end annotation


# static fields
.field public static final a:Landroidx/compose/material3/k2$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/k2$b;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/material3/k2$b;->a:Landroidx/compose/material3/k2$b;

    .line 8
    return-void
.end method

.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static synthetic f(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material3/k2$b;->g(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final g(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 9

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 4
    move-result v0

    .line 5
    sget-object v1, Lc0/h;->a:Lc0/h;

    .line 7
    invoke-virtual {v1}, Lc0/h;->h()F

    .line 10
    move-result v1

    .line 11
    invoke-interface {p1, v1}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 14
    move-result v1

    .line 15
    if-le v0, v1, :cond_0

    .line 17
    const/4 v0, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    :goto_0
    if-eqz v0, :cond_1

    .line 22
    invoke-static {}, Landroidx/compose/material3/k2;->q()F

    .line 25
    move-result v1

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    invoke-static {}, Landroidx/compose/material3/k2;->o()F

    .line 30
    move-result v1

    .line 31
    :goto_1
    if-eqz v0, :cond_2

    .line 33
    invoke-static {}, Landroidx/compose/material3/k2;->s()F

    .line 36
    move-result v0

    .line 37
    goto :goto_2

    .line 38
    :cond_2
    invoke-static {}, Landroidx/compose/material3/k2;->o()F

    .line 41
    move-result v0

    .line 42
    :goto_2
    const/4 v7, 0x4

    .line 43
    const/4 v8, 0x0

    .line 44
    const/4 v4, 0x0

    .line 45
    const/4 v5, 0x0

    .line 46
    const/4 v6, 0x0

    .line 47
    move-object v3, p2

    .line 48
    move-object v2, p3

    .line 49
    invoke-static/range {v2 .. v8}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 52
    invoke-virtual {v3}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 55
    move-result p2

    .line 56
    invoke-interface {p1, v1}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 59
    move-result p3

    .line 60
    sub-int/2addr p2, p3

    .line 61
    invoke-static {}, Landroidx/compose/material3/k2;->n()Landroidx/compose/ui/layout/u3;

    .line 64
    move-result-object p3

    .line 65
    const/high16 v1, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 67
    invoke-virtual {v2, p3, v1}, Landroidx/compose/ui/layout/t2$a;->z(Landroidx/compose/ui/layout/d3;F)F

    .line 70
    move-result p3

    .line 71
    float-to-int p3, p3

    .line 72
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 75
    move-result v1

    .line 76
    sub-int/2addr p3, v1

    .line 77
    invoke-static {p2, p3}, Ljava/lang/Math;->min(II)I

    .line 80
    move-result v4

    .line 81
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 84
    move-result p2

    .line 85
    neg-int p2, p2

    .line 86
    invoke-interface {p1, v0}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 89
    move-result p1

    .line 90
    add-int/2addr p1, p2

    .line 91
    invoke-static {}, Landroidx/compose/material3/k2;->p()Landroidx/compose/ui/layout/v;

    .line 94
    move-result-object p2

    .line 95
    const/high16 p3, -0x800000    # Float.NEGATIVE_INFINITY

    .line 97
    invoke-virtual {v2, p2, p3}, Landroidx/compose/ui/layout/t2$a;->z(Landroidx/compose/ui/layout/d3;F)F

    .line 100
    move-result p2

    .line 101
    float-to-int p2, p2

    .line 102
    invoke-static {p1, p2}, Ljava/lang/Math;->max(II)I

    .line 105
    move-result v5

    .line 106
    move-object v3, p0

    .line 107
    invoke-static/range {v2 .. v8}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 110
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 112
    return-object p0
.end method


# virtual methods
.method public final a(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/layout/h1;",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/e1;",
            ">;J)",
            "Landroidx/compose/ui/layout/g1;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    move-object/from16 v1, p2

    .line 5
    move-object v2, v1

    .line 6
    check-cast v2, Ljava/util/Collection;

    .line 8
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 11
    move-result v2

    .line 12
    const/4 v3, 0x0

    .line 13
    move v4, v3

    .line 14
    :goto_0
    const-string v5, "Collection contains no element matching the predicate."

    .line 16
    if-ge v4, v2, :cond_3

    .line 18
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    move-result-object v6

    .line 22
    check-cast v6, Landroidx/compose/ui/layout/e1;

    .line 24
    invoke-static {v6}, Landroidx/compose/ui/layout/n0;->a(Landroidx/compose/ui/layout/e1;)Ljava/lang/Object;

    .line 27
    move-result-object v7

    .line 28
    const-string v8, "badge"

    .line 30
    invoke-static {v7, v8}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 33
    move-result v7

    .line 34
    if-eqz v7, :cond_2

    .line 36
    const/4 v12, 0x0

    .line 37
    const/4 v13, 0x0

    .line 38
    const/4 v10, 0x0

    .line 39
    const/4 v11, 0x0

    .line 40
    const/16 v14, 0xb

    .line 42
    const/4 v15, 0x0

    .line 43
    move-wide/from16 v8, p3

    .line 45
    invoke-static/range {v8 .. v15}, Landroidx/compose/ui/unit/c;->d(JIIIIILjava/lang/Object;)J

    .line 48
    move-result-wide v10

    .line 49
    invoke-interface {v6, v10, v11}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 52
    move-result-object v2

    .line 53
    move-object v4, v1

    .line 54
    check-cast v4, Ljava/util/Collection;

    .line 56
    invoke-interface {v4}, Ljava/util/Collection;->size()I

    .line 59
    move-result v4

    .line 60
    :goto_1
    if-ge v3, v4, :cond_1

    .line 62
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 65
    move-result-object v6

    .line 66
    check-cast v6, Landroidx/compose/ui/layout/e1;

    .line 68
    invoke-static {v6}, Landroidx/compose/ui/layout/n0;->a(Landroidx/compose/ui/layout/e1;)Ljava/lang/Object;

    .line 71
    move-result-object v7

    .line 72
    const-string v8, "anchor"

    .line 74
    invoke-static {v7, v8}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 77
    move-result v7

    .line 78
    if-eqz v7, :cond_0

    .line 80
    move-wide/from16 v8, p3

    .line 82
    invoke-interface {v6, v8, v9}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 85
    move-result-object v1

    .line 86
    invoke-static {}, Landroidx/compose/ui/layout/b;->a()Landroidx/compose/ui/layout/u;

    .line 89
    move-result-object v3

    .line 90
    invoke-interface {v1, v3}, Landroidx/compose/ui/layout/j1;->L(Landroidx/compose/ui/layout/a;)I

    .line 93
    move-result v3

    .line 94
    invoke-static {}, Landroidx/compose/ui/layout/b;->b()Landroidx/compose/ui/layout/u;

    .line 97
    move-result-object v4

    .line 98
    invoke-interface {v1, v4}, Landroidx/compose/ui/layout/j1;->L(Landroidx/compose/ui/layout/a;)I

    .line 101
    move-result v4

    .line 102
    invoke-virtual {v1}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 105
    move-result v5

    .line 106
    invoke-virtual {v1}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 109
    move-result v6

    .line 110
    invoke-static {}, Landroidx/compose/ui/layout/b;->a()Landroidx/compose/ui/layout/u;

    .line 113
    move-result-object v7

    .line 114
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 117
    move-result-object v3

    .line 118
    new-instance v8, Lkotlin/Pair;

    .line 120
    invoke-direct {v8, v7, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 123
    invoke-static {}, Landroidx/compose/ui/layout/b;->b()Landroidx/compose/ui/layout/u;

    .line 126
    move-result-object v3

    .line 127
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 130
    move-result-object v4

    .line 131
    new-instance v7, Lkotlin/Pair;

    .line 133
    invoke-direct {v7, v3, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 136
    filled-new-array {v8, v7}, [Lkotlin/Pair;

    .line 139
    move-result-object v3

    .line 140
    invoke-static {v3}, Lkotlin/collections/MapsKt;->W([Lkotlin/Pair;)Ljava/util/Map;

    .line 143
    move-result-object v3

    .line 144
    new-instance v4, Landroidx/compose/material3/l2;

    .line 146
    invoke-direct {v4, v2, v0, v1}, Landroidx/compose/material3/l2;-><init>(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;)V

    .line 149
    invoke-interface {v0, v5, v6, v3, v4}, Landroidx/compose/ui/layout/h1;->k9(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/layout/g1;

    .line 152
    move-result-object v0

    .line 153
    return-object v0

    .line 154
    :cond_0
    move-wide/from16 v8, p3

    .line 156
    add-int/lit8 v3, v3, 0x1

    .line 158
    goto :goto_1

    .line 159
    :cond_1
    invoke-static {v5}, Landroidx/compose/material/s2;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 162
    move-result-object v0

    .line 163
    throw v0

    .line 164
    :cond_2
    move-wide/from16 v8, p3

    .line 166
    add-int/lit8 v4, v4, 0x1

    .line 168
    goto/16 :goto_0

    .line 170
    :cond_3
    invoke-static {v5}, Landroidx/compose/material/s2;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 173
    move-result-object v0

    .line 174
    throw v0
.end method

.class final Landroidx/compose/material/t2$a;
.super Ljava/lang/Object;
.source "Badge.kt"

# interfaces
.implements Landroidx/compose/ui/layout/f1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material/t2;->i(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nBadge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Badge.kt\nandroidx/compose/material/BadgeKt$BadgedBox$2$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,173:1\n563#2,2:174\n34#2,6:176\n565#2:182\n563#2,2:183\n34#2,6:185\n565#2:191\n*S KotlinDebug\n*F\n+ 1 Badge.kt\nandroidx/compose/material/BadgeKt$BadgedBox$2$1\n*L\n76#1:174,2\n76#1:176,6\n76#1:182\n84#1:183,2\n84#1:185,6\n84#1:191\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nBadge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Badge.kt\nandroidx/compose/material/BadgeKt$BadgedBox$2$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,173:1\n563#2,2:174\n34#2,6:176\n565#2:182\n563#2,2:183\n34#2,6:185\n565#2:191\n*S KotlinDebug\n*F\n+ 1 Badge.kt\nandroidx/compose/material/BadgeKt$BadgedBox$2$1\n*L\n76#1:174,2\n76#1:176,6\n76#1:182\n84#1:183,2\n84#1:185,6\n84#1:191\n*E\n"
    }
.end annotation


# static fields
.field public static final a:Landroidx/compose/material/t2$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material/t2$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/material/t2$a;->a:Landroidx/compose/material/t2$a;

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
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material/t2$a;->g(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final g(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 8

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 4
    move-result v0

    .line 5
    invoke-static {}, Landroidx/compose/material/t2;->l()F

    .line 8
    move-result v1

    .line 9
    invoke-interface {p1, v1}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 12
    move-result v1

    .line 13
    mul-int/lit8 v1, v1, 0x2

    .line 15
    if-le v0, v1, :cond_0

    .line 17
    invoke-static {}, Landroidx/compose/material/t2;->m()F

    .line 20
    move-result v0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-static {}, Landroidx/compose/material/t2;->k()F

    .line 25
    move-result v0

    .line 26
    :goto_0
    const/4 v6, 0x4

    .line 27
    const/4 v7, 0x0

    .line 28
    const/4 v3, 0x0

    .line 29
    const/4 v4, 0x0

    .line 30
    const/4 v5, 0x0

    .line 31
    move-object v2, p2

    .line 32
    move-object v1, p3

    .line 33
    invoke-static/range {v1 .. v7}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 36
    invoke-virtual {v2}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 39
    move-result p2

    .line 40
    invoke-interface {p1, v0}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 43
    move-result p1

    .line 44
    add-int v3, p1, p2

    .line 46
    invoke-virtual {p0}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 49
    move-result p1

    .line 50
    neg-int p1, p1

    .line 51
    div-int/lit8 v4, p1, 0x2

    .line 53
    move-object v2, p0

    .line 54
    invoke-static/range {v1 .. v7}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 57
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 59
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
    new-instance v4, Landroidx/compose/material/r2;

    .line 146
    invoke-direct {v4, v2, v0, v1}, Landroidx/compose/material/r2;-><init>(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;)V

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

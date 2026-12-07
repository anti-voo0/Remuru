.class final Landroidx/compose/material/uk$b;
.super Ljava/lang/Object;
.source "Snackbar.kt"

# interfaces
.implements Landroidx/compose/ui/layout/f1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material/uk;->B(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSnackbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material/SnackbarKt$TextOnlySnackbar$2$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,381:1\n34#2,6:382\n34#2,6:388\n*S KotlinDebug\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material/SnackbarKt$TextOnlySnackbar$2$1\n*L\n250#1:382,6\n281#1:388,6\n*E\n"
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
        "SMAP\nSnackbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material/SnackbarKt$TextOnlySnackbar$2$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,381:1\n34#2,6:382\n34#2,6:388\n*S KotlinDebug\n*F\n+ 1 Snackbar.kt\nandroidx/compose/material/SnackbarKt$TextOnlySnackbar$2$1\n*L\n250#1:382,6\n281#1:388,6\n*E\n"
    }
.end annotation


# static fields
.field public static final a:Landroidx/compose/material/uk$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material/uk$b;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/material/uk$b;->a:Landroidx/compose/material/uk$b;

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

.method public static synthetic f(Ljava/util/ArrayList;ILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/material/uk$b;->g(Ljava/util/ArrayList;ILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final g(Ljava/util/ArrayList;ILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 10

    .prologue
    .line 1
    invoke-interface {p0}, Ljava/util/Collection;->size()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, v0, :cond_0

    .line 8
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 11
    move-result-object v2

    .line 12
    move-object v4, v2

    .line 13
    check-cast v4, Landroidx/compose/ui/layout/t2;

    .line 15
    const/4 v2, 0x2

    .line 16
    invoke-static {v4, p1, v2}, Landroidx/compose/material/p3;->a(Landroidx/compose/ui/layout/t2;II)I

    .line 19
    move-result v6

    .line 20
    const/4 v8, 0x4

    .line 21
    const/4 v9, 0x0

    .line 22
    const/4 v5, 0x0

    .line 23
    const/4 v7, 0x0

    .line 24
    move-object v3, p2

    .line 25
    invoke-static/range {v3 .. v9}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 28
    add-int/lit8 v1, v1, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 33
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
    move-object/from16 v0, p2

    .line 3
    new-instance v1, Ljava/util/ArrayList;

    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 8
    move-result v2

    .line 9
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 12
    move-object v2, v0

    .line 13
    check-cast v2, Ljava/util/Collection;

    .line 15
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 18
    move-result v2

    .line 19
    const/high16 v3, -0x80000000

    .line 21
    const/4 v4, 0x0

    .line 22
    move v6, v3

    .line 23
    move v7, v6

    .line 24
    move v5, v4

    .line 25
    move v8, v5

    .line 26
    :goto_0
    if-ge v5, v2, :cond_4

    .line 28
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 31
    move-result-object v9

    .line 32
    check-cast v9, Landroidx/compose/ui/layout/e1;

    .line 34
    move-wide/from16 v10, p3

    .line 36
    invoke-interface {v9, v10, v11}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 39
    move-result-object v9

    .line 40
    invoke-virtual {v1, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 43
    invoke-static {}, Landroidx/compose/ui/layout/b;->a()Landroidx/compose/ui/layout/u;

    .line 46
    move-result-object v12

    .line 47
    invoke-interface {v9, v12}, Landroidx/compose/ui/layout/j1;->L(Landroidx/compose/ui/layout/a;)I

    .line 50
    move-result v12

    .line 51
    if-eq v12, v3, :cond_1

    .line 53
    if-eq v6, v3, :cond_0

    .line 55
    invoke-static {}, Landroidx/compose/ui/layout/b;->a()Landroidx/compose/ui/layout/u;

    .line 58
    move-result-object v12

    .line 59
    invoke-interface {v9, v12}, Landroidx/compose/ui/layout/j1;->L(Landroidx/compose/ui/layout/a;)I

    .line 62
    move-result v12

    .line 63
    if-ge v12, v6, :cond_1

    .line 65
    :cond_0
    invoke-static {}, Landroidx/compose/ui/layout/b;->a()Landroidx/compose/ui/layout/u;

    .line 68
    move-result-object v6

    .line 69
    invoke-interface {v9, v6}, Landroidx/compose/ui/layout/j1;->L(Landroidx/compose/ui/layout/a;)I

    .line 72
    move-result v6

    .line 73
    :cond_1
    invoke-static {}, Landroidx/compose/ui/layout/b;->b()Landroidx/compose/ui/layout/u;

    .line 76
    move-result-object v12

    .line 77
    invoke-interface {v9, v12}, Landroidx/compose/ui/layout/j1;->L(Landroidx/compose/ui/layout/a;)I

    .line 80
    move-result v12

    .line 81
    if-eq v12, v3, :cond_3

    .line 83
    if-eq v7, v3, :cond_2

    .line 85
    invoke-static {}, Landroidx/compose/ui/layout/b;->b()Landroidx/compose/ui/layout/u;

    .line 88
    move-result-object v12

    .line 89
    invoke-interface {v9, v12}, Landroidx/compose/ui/layout/j1;->L(Landroidx/compose/ui/layout/a;)I

    .line 92
    move-result v12

    .line 93
    if-le v12, v7, :cond_3

    .line 95
    :cond_2
    invoke-static {}, Landroidx/compose/ui/layout/b;->b()Landroidx/compose/ui/layout/u;

    .line 98
    move-result-object v7

    .line 99
    invoke-interface {v9, v7}, Landroidx/compose/ui/layout/j1;->L(Landroidx/compose/ui/layout/a;)I

    .line 102
    move-result v7

    .line 103
    :cond_3
    invoke-virtual {v9}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 106
    move-result v9

    .line 107
    invoke-static {v8, v9}, Ljava/lang/Math;->max(II)I

    .line 110
    move-result v8

    .line 111
    add-int/lit8 v5, v5, 0x1

    .line 113
    goto :goto_0

    .line 114
    :cond_4
    move-wide/from16 v10, p3

    .line 116
    if-eq v6, v3, :cond_5

    .line 118
    if-eq v7, v3, :cond_5

    .line 120
    const/4 v4, 0x1

    .line 121
    :cond_5
    if-eq v6, v7, :cond_7

    .line 123
    if-nez v4, :cond_6

    .line 125
    goto :goto_2

    .line 126
    :cond_6
    invoke-static {}, Landroidx/compose/material/uk;->F()F

    .line 129
    move-result v0

    .line 130
    :goto_1
    move-object/from16 v9, p1

    .line 132
    goto :goto_3

    .line 133
    :cond_7
    :goto_2
    invoke-static {}, Landroidx/compose/material/uk;->E()F

    .line 136
    move-result v0

    .line 137
    goto :goto_1

    .line 138
    :goto_3
    invoke-interface {v9, v0}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 141
    move-result v0

    .line 142
    invoke-static {v0, v8}, Ljava/lang/Math;->max(II)I

    .line 145
    move-result v0

    .line 146
    invoke-static {v10, v11}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 149
    move-result v10

    .line 150
    new-instance v13, Landroidx/compose/material/vk;

    .line 152
    invoke-direct {v13, v1, v0}, Landroidx/compose/material/vk;-><init>(Ljava/util/ArrayList;I)V

    .line 155
    const/4 v15, 0x0

    .line 156
    const/4 v12, 0x0

    .line 157
    const/4 v14, 0x4

    .line 158
    move v11, v0

    .line 159
    invoke-static/range {v9 .. v15}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 162
    move-result-object v0

    .line 163
    return-object v0
.end method

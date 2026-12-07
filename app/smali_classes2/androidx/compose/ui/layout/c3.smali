.class public final Landroidx/compose/ui/layout/c3;
.super Landroidx/compose/ui/node/l0$f;
.source "RootMeasurePolicy.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nRootMeasurePolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RootMeasurePolicy.kt\nandroidx/compose/ui/layout/RootMeasurePolicy\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,65:1\n151#2,2:66\n35#2,5:68\n153#2:73\n*S KotlinDebug\n*F\n+ 1 RootMeasurePolicy.kt\nandroidx/compose/ui/layout/RootMeasurePolicy\n*L\n49#1:66,2\n49#1:68,5\n49#1:73\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u00c1\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n*\u00020\u00042\u000c\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "Landroidx/compose/ui/layout/c3;",
        "Landroidx/compose/ui/node/l0$f;",
        "<init>",
        "()V",
        "Landroidx/compose/ui/layout/h1;",
        "",
        "Landroidx/compose/ui/layout/e1;",
        "measurables",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "Landroidx/compose/ui/layout/g1;",
        "a",
        "(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;",
        "ui"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nRootMeasurePolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RootMeasurePolicy.kt\nandroidx/compose/ui/layout/RootMeasurePolicy\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,65:1\n151#2,2:66\n35#2,5:68\n153#2:73\n*S KotlinDebug\n*F\n+ 1 RootMeasurePolicy.kt\nandroidx/compose/ui/layout/RootMeasurePolicy\n*L\n49#1:66,2\n49#1:68,5\n49#1:73\n*E\n"
    }
.end annotation


# static fields
.field public static final c:Landroidx/compose/ui/layout/c3;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final d:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/layout/c3;

    .line 3
    invoke-direct {v0}, Landroidx/compose/ui/layout/c3;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/ui/layout/c3;->c:Landroidx/compose/ui/layout/c3;

    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 1

    .prologue
    .line 1
    const-string v0, "Undefined intrinsics block and it is required"

    .line 3
    invoke-direct {p0, v0}, Landroidx/compose/ui/node/l0$f;-><init>(Ljava/lang/String;)V

    .line 6
    return-void
.end method


# virtual methods
.method public a(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;
    .locals 15
    .param p1    # Landroidx/compose/ui/layout/h1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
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

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p2

    .line 3
    move-wide/from16 v1, p3

    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 8
    move-result v3

    .line 9
    if-eqz v3, :cond_2

    .line 11
    const/4 v4, 0x1

    .line 12
    const/4 v5, 0x0

    .line 13
    if-eq v3, v4, :cond_1

    .line 15
    new-instance v3, Ljava/util/ArrayList;

    .line 17
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 20
    move-result v4

    .line 21
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 24
    move-object v4, v0

    .line 25
    check-cast v4, Ljava/util/Collection;

    .line 27
    invoke-interface {v4}, Ljava/util/Collection;->size()I

    .line 30
    move-result v4

    .line 31
    move v6, v5

    .line 32
    move v7, v6

    .line 33
    :goto_0
    if-ge v5, v4, :cond_0

    .line 35
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 38
    move-result-object v8

    .line 39
    check-cast v8, Landroidx/compose/ui/layout/e1;

    .line 41
    invoke-interface {v8, v1, v2}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 44
    move-result-object v8

    .line 45
    invoke-virtual {v8}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 48
    move-result v9

    .line 49
    invoke-static {v9, v6}, Ljava/lang/Math;->max(II)I

    .line 52
    move-result v6

    .line 53
    invoke-virtual {v8}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 56
    move-result v9

    .line 57
    invoke-static {v9, v7}, Ljava/lang/Math;->max(II)I

    .line 60
    move-result v7

    .line 61
    invoke-virtual {v3, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 64
    add-int/lit8 v5, v5, 0x1

    .line 66
    goto :goto_0

    .line 67
    :cond_0
    invoke-static {v1, v2, v6}, Landroidx/compose/ui/unit/d;->i(JI)I

    .line 70
    move-result v9

    .line 71
    invoke-static {v1, v2, v7}, Landroidx/compose/ui/unit/d;->h(JI)I

    .line 74
    move-result v10

    .line 75
    new-instance v12, Landroidx/compose/ui/layout/c3$c;

    .line 77
    invoke-direct {v12, v3}, Landroidx/compose/ui/layout/c3$c;-><init>(Ljava/util/List;)V

    .line 80
    const/4 v14, 0x0

    .line 81
    const/4 v11, 0x0

    .line 82
    const/4 v13, 0x4

    .line 83
    move-object/from16 v8, p1

    .line 85
    invoke-static/range {v8 .. v14}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 88
    move-result-object v0

    .line 89
    return-object v0

    .line 90
    :cond_1
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 93
    move-result-object v0

    .line 94
    check-cast v0, Landroidx/compose/ui/layout/e1;

    .line 96
    invoke-interface {v0, v1, v2}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 99
    move-result-object v0

    .line 100
    invoke-virtual {v0}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 103
    move-result v3

    .line 104
    invoke-static {v1, v2, v3}, Landroidx/compose/ui/unit/d;->i(JI)I

    .line 107
    move-result v3

    .line 108
    invoke-virtual {v0}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 111
    move-result v4

    .line 112
    invoke-static {v1, v2, v4}, Landroidx/compose/ui/unit/d;->h(JI)I

    .line 115
    move-result v1

    .line 116
    new-instance v5, Landroidx/compose/ui/layout/c3$b;

    .line 118
    invoke-direct {v5, v0}, Landroidx/compose/ui/layout/c3$b;-><init>(Landroidx/compose/ui/layout/t2;)V

    .line 121
    const/4 v7, 0x0

    .line 122
    const/4 v4, 0x0

    .line 123
    const/4 v6, 0x4

    .line 124
    move v2, v3

    .line 125
    move v3, v1

    .line 126
    move-object/from16 v1, p1

    .line 128
    invoke-static/range {v1 .. v7}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 131
    move-result-object v0

    .line 132
    return-object v0

    .line 133
    :cond_2
    invoke-static/range {p3 .. p4}, Landroidx/compose/ui/unit/c;->r(J)I

    .line 136
    move-result v2

    .line 137
    invoke-static/range {p3 .. p4}, Landroidx/compose/ui/unit/c;->q(J)I

    .line 140
    move-result v3

    .line 141
    sget-object v5, Landroidx/compose/ui/layout/c3$a;->b:Landroidx/compose/ui/layout/c3$a;

    .line 143
    const/4 v7, 0x0

    .line 144
    const/4 v4, 0x0

    .line 145
    const/4 v6, 0x4

    .line 146
    move-object/from16 v1, p1

    .line 148
    invoke-static/range {v1 .. v7}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 151
    move-result-object v0

    .line 152
    return-object v0
.end method

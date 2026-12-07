.class public final Landroidx/compose/material/internal/n$d;
.super Ljava/lang/Object;
.source "ExposedDropdownMenuPopup.android.kt"

# interfaces
.implements Landroidx/compose/ui/layout/f1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material/internal/n;->w(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nExposedDropdownMenuPopup.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExposedDropdownMenuPopup.android.kt\nandroidx/compose/material/internal/ExposedDropdownMenuPopup_androidKt$SimpleStack$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,460:1\n150#2,3:461\n34#2,6:464\n153#2:470\n*S KotlinDebug\n*F\n+ 1 ExposedDropdownMenuPopup.android.kt\nandroidx/compose/material/internal/ExposedDropdownMenuPopup_androidKt$SimpleStack$1$1\n*L\n184#1:461,3\n184#1:464,6\n184#1:470\n*E\n"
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
        "SMAP\nExposedDropdownMenuPopup.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExposedDropdownMenuPopup.android.kt\nandroidx/compose/material/internal/ExposedDropdownMenuPopup_androidKt$SimpleStack$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,460:1\n150#2,3:461\n34#2,6:464\n153#2:470\n*S KotlinDebug\n*F\n+ 1 ExposedDropdownMenuPopup.android.kt\nandroidx/compose/material/internal/ExposedDropdownMenuPopup_androidKt$SimpleStack$1$1\n*L\n184#1:461,3\n184#1:464,6\n184#1:470\n*E\n"
    }
.end annotation


# static fields
.field public static final a:Landroidx/compose/material/internal/n$d;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material/internal/n$d;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/material/internal/n$d;->a:Landroidx/compose/material/internal/n$d;

    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public final a(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;
    .locals 15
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
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_4

    .line 9
    const/4 v2, 0x1

    .line 10
    const/4 v3, 0x0

    .line 11
    if-eq v1, v2, :cond_3

    .line 13
    new-instance v7, Ljava/util/ArrayList;

    .line 15
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 18
    move-result v1

    .line 19
    invoke-direct {v7, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 22
    move-object v1, v0

    .line 23
    check-cast v1, Ljava/util/Collection;

    .line 25
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 28
    move-result v1

    .line 29
    move v8, v3

    .line 30
    :goto_0
    if-ge v8, v1, :cond_0

    .line 32
    invoke-interface {v0, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 35
    move-result-object v2

    .line 36
    move-object v4, v2

    .line 37
    check-cast v4, Landroidx/compose/ui/layout/e1;

    .line 39
    const/4 v9, 0x1

    .line 40
    move-wide/from16 v5, p3

    .line 42
    invoke-static/range {v4 .. v9}, Landroidx/compose/foundation/lazy/layout/h1;->a(Landroidx/compose/ui/layout/e1;JLjava/util/ArrayList;II)I

    .line 45
    move-result v8

    .line 46
    goto :goto_0

    .line 47
    :cond_0
    invoke-static {v7}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 50
    move-result v0

    .line 51
    if-ltz v0, :cond_2

    .line 53
    move v1, v3

    .line 54
    move v2, v1

    .line 55
    :goto_1
    invoke-virtual {v7, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 58
    move-result-object v4

    .line 59
    check-cast v4, Landroidx/compose/ui/layout/t2;

    .line 61
    invoke-virtual {v4}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 64
    move-result v5

    .line 65
    invoke-static {v1, v5}, Ljava/lang/Math;->max(II)I

    .line 68
    move-result v1

    .line 69
    invoke-virtual {v4}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 72
    move-result v4

    .line 73
    invoke-static {v2, v4}, Ljava/lang/Math;->max(II)I

    .line 76
    move-result v2

    .line 77
    if-eq v3, v0, :cond_1

    .line 79
    add-int/lit8 v3, v3, 0x1

    .line 81
    goto :goto_1

    .line 82
    :cond_1
    move v9, v1

    .line 83
    move v10, v2

    .line 84
    goto :goto_2

    .line 85
    :cond_2
    move v9, v3

    .line 86
    move v10, v9

    .line 87
    :goto_2
    new-instance v12, Landroidx/compose/material/internal/n$d$c;

    .line 89
    invoke-direct {v12, v7}, Landroidx/compose/material/internal/n$d$c;-><init>(Ljava/util/List;)V

    .line 92
    const/4 v14, 0x0

    .line 93
    const/4 v11, 0x0

    .line 94
    const/4 v13, 0x4

    .line 95
    move-object/from16 v8, p1

    .line 97
    invoke-static/range {v8 .. v14}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 100
    move-result-object v0

    .line 101
    return-object v0

    .line 102
    :cond_3
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 105
    move-result-object v0

    .line 106
    check-cast v0, Landroidx/compose/ui/layout/e1;

    .line 108
    move-wide/from16 v5, p3

    .line 110
    invoke-interface {v0, v5, v6}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 113
    move-result-object v0

    .line 114
    invoke-virtual {v0}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 117
    move-result v2

    .line 118
    invoke-virtual {v0}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 121
    move-result v3

    .line 122
    new-instance v5, Landroidx/compose/material/internal/n$d$b;

    .line 124
    invoke-direct {v5, v0}, Landroidx/compose/material/internal/n$d$b;-><init>(Landroidx/compose/ui/layout/t2;)V

    .line 127
    const/4 v7, 0x0

    .line 128
    const/4 v4, 0x0

    .line 129
    const/4 v6, 0x4

    .line 130
    move-object/from16 v1, p1

    .line 132
    invoke-static/range {v1 .. v7}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 135
    move-result-object v0

    .line 136
    return-object v0

    .line 137
    :cond_4
    sget-object v5, Landroidx/compose/material/internal/n$d$a;->a:Landroidx/compose/material/internal/n$d$a;

    .line 139
    const/4 v3, 0x0

    .line 140
    const/4 v4, 0x0

    .line 141
    const/4 v2, 0x0

    .line 142
    const/4 v6, 0x4

    .line 143
    const/4 v7, 0x0

    .line 144
    move-object/from16 v1, p1

    .line 146
    invoke-static/range {v1 .. v7}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 149
    move-result-object v0

    .line 150
    return-object v0
.end method

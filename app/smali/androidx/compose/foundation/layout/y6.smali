.class public final Landroidx/compose/foundation/layout/y6;
.super Ljava/lang/Object;
.source "RowColumnImpl.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nRowColumnImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RowColumnImpl.kt\nandroidx/compose/foundation/layout/IntrinsicMeasureBlocks\n+ 2 RowColumnImpl.kt\nandroidx/compose/foundation/layout/RowColumnImplKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,659:1\n377#2,5:660\n382#2,7:668\n390#2:676\n391#2,3:678\n403#2,5:681\n408#2,15:689\n426#2,6:705\n425#2,27:712\n403#2,5:739\n408#2,15:747\n426#2,6:763\n425#2,27:770\n377#2,5:797\n382#2,7:805\n390#2:813\n391#2,3:815\n377#2,5:818\n382#2,7:826\n390#2:834\n391#2,3:836\n403#2,5:839\n408#2,15:847\n426#2,6:863\n425#2,27:870\n403#2,5:897\n408#2,15:905\n426#2,6:921\n425#2,27:928\n377#2,5:955\n382#2,7:963\n390#2:971\n391#2,3:973\n35#3,3:665\n39#3:677\n35#3,3:686\n39#3:704\n35#3,3:744\n39#3:762\n35#3,3:802\n39#3:814\n35#3,3:823\n39#3:835\n35#3,3:844\n39#3:862\n35#3,3:902\n39#3:920\n35#3,3:960\n39#3:972\n27#4:675\n27#4:711\n27#4:769\n27#4:812\n27#4:833\n27#4:869\n27#4:927\n27#4:970\n*S KotlinDebug\n*F\n+ 1 RowColumnImpl.kt\nandroidx/compose/foundation/layout/IntrinsicMeasureBlocks\n*L\n267#1:660,5\n267#1:668,7\n267#1:676\n267#1:678,3\n280#1:681,5\n280#1:689,15\n280#1:705,6\n280#1:712,27\n294#1:739,5\n294#1:747,15\n294#1:763,6\n294#1:770,27\n308#1:797,5\n308#1:805,7\n308#1:813\n308#1:815,3\n321#1:818,5\n321#1:826,7\n321#1:834\n321#1:836,3\n334#1:839,5\n334#1:847,15\n334#1:863,6\n334#1:870,27\n348#1:897,5\n348#1:905,15\n348#1:921,6\n348#1:928,27\n362#1:955,5\n362#1:963,7\n362#1:971\n362#1:973,3\n267#1:665,3\n267#1:677\n280#1:686,3\n280#1:704\n294#1:744,3\n294#1:762\n308#1:802,3\n308#1:814\n321#1:823,3\n321#1:835\n334#1:844,3\n334#1:862\n348#1:902,3\n348#1:920\n362#1:960,3\n362#1:972\n267#1:675\n280#1:711\n294#1:769\n308#1:812\n321#1:833\n334#1:869\n348#1:927\n362#1:970\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\r\u0008\u00c1\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J+\u0010\n\u001a\u00020\u00072\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\n\u0010\u000bJ+\u0010\u000c\u001a\u00020\u00072\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u000c\u0010\u000bJ+\u0010\u000e\u001a\u00020\u00072\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u000e\u0010\u000bJ+\u0010\u000f\u001a\u00020\u00072\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u000f\u0010\u000bJ+\u0010\u0010\u001a\u00020\u00072\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0010\u0010\u000bJ+\u0010\u0011\u001a\u00020\u00072\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0011\u0010\u000bJ+\u0010\u0012\u001a\u00020\u00072\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0012\u0010\u000bJ+\u0010\u0013\u001a\u00020\u00072\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0013\u0010\u000b\u00a8\u0006\u0014"
    }
    d2 = {
        "Landroidx/compose/foundation/layout/y6;",
        "",
        "<init>",
        "()V",
        "",
        "Landroidx/compose/ui/layout/a0;",
        "measurables",
        "",
        "availableHeight",
        "mainAxisSpacing",
        "d",
        "(Ljava/util/List;II)I",
        "h",
        "availableWidth",
        "c",
        "g",
        "b",
        "f",
        "a",
        "e",
        "foundation-layout"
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
        "SMAP\nRowColumnImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RowColumnImpl.kt\nandroidx/compose/foundation/layout/IntrinsicMeasureBlocks\n+ 2 RowColumnImpl.kt\nandroidx/compose/foundation/layout/RowColumnImplKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,659:1\n377#2,5:660\n382#2,7:668\n390#2:676\n391#2,3:678\n403#2,5:681\n408#2,15:689\n426#2,6:705\n425#2,27:712\n403#2,5:739\n408#2,15:747\n426#2,6:763\n425#2,27:770\n377#2,5:797\n382#2,7:805\n390#2:813\n391#2,3:815\n377#2,5:818\n382#2,7:826\n390#2:834\n391#2,3:836\n403#2,5:839\n408#2,15:847\n426#2,6:863\n425#2,27:870\n403#2,5:897\n408#2,15:905\n426#2,6:921\n425#2,27:928\n377#2,5:955\n382#2,7:963\n390#2:971\n391#2,3:973\n35#3,3:665\n39#3:677\n35#3,3:686\n39#3:704\n35#3,3:744\n39#3:762\n35#3,3:802\n39#3:814\n35#3,3:823\n39#3:835\n35#3,3:844\n39#3:862\n35#3,3:902\n39#3:920\n35#3,3:960\n39#3:972\n27#4:675\n27#4:711\n27#4:769\n27#4:812\n27#4:833\n27#4:869\n27#4:927\n27#4:970\n*S KotlinDebug\n*F\n+ 1 RowColumnImpl.kt\nandroidx/compose/foundation/layout/IntrinsicMeasureBlocks\n*L\n267#1:660,5\n267#1:668,7\n267#1:676\n267#1:678,3\n280#1:681,5\n280#1:689,15\n280#1:705,6\n280#1:712,27\n294#1:739,5\n294#1:747,15\n294#1:763,6\n294#1:770,27\n308#1:797,5\n308#1:805,7\n308#1:813\n308#1:815,3\n321#1:818,5\n321#1:826,7\n321#1:834\n321#1:836,3\n334#1:839,5\n334#1:847,15\n334#1:863,6\n334#1:870,27\n348#1:897,5\n348#1:905,15\n348#1:921,6\n348#1:928,27\n362#1:955,5\n362#1:963,7\n362#1:971\n362#1:973,3\n267#1:665,3\n267#1:677\n280#1:686,3\n280#1:704\n294#1:744,3\n294#1:762\n308#1:802,3\n308#1:814\n321#1:823,3\n321#1:835\n334#1:844,3\n334#1:862\n348#1:902,3\n348#1:920\n362#1:960,3\n362#1:972\n267#1:675\n280#1:711\n294#1:769\n308#1:812\n321#1:833\n334#1:869\n348#1:927\n362#1:970\n*E\n"
    }
.end annotation


# static fields
.field public static final a:Landroidx/compose/foundation/layout/y6;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final b:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/layout/y6;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/foundation/layout/y6;->a:Landroidx/compose/foundation/layout/y6;

    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public final a(Ljava/util/List;II)I
    .locals 11
    .param p1    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/a0;",
            ">;II)I"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 8
    return v1

    .line 9
    :cond_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 12
    move-result v0

    .line 13
    add-int/lit8 v0, v0, -0x1

    .line 15
    mul-int/2addr v0, p3

    .line 16
    invoke-static {v0, p2}, Ljava/lang/Math;->min(II)I

    .line 19
    move-result p3

    .line 20
    move-object v0, p1

    .line 21
    check-cast v0, Ljava/util/Collection;

    .line 23
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 26
    move-result v2

    .line 27
    const/4 v3, 0x0

    .line 28
    move v4, v1

    .line 29
    move v6, v4

    .line 30
    move v5, v3

    .line 31
    :goto_0
    const v7, 0x7fffffff

    .line 34
    if-ge v4, v2, :cond_4

    .line 36
    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 39
    move-result-object v8

    .line 40
    check-cast v8, Landroidx/compose/ui/layout/a0;

    .line 42
    invoke-static {v8}, Landroidx/compose/foundation/layout/y8;->c(Landroidx/compose/ui/layout/a0;)Landroidx/compose/foundation/layout/b9;

    .line 45
    move-result-object v9

    .line 46
    invoke-static {v9}, Landroidx/compose/foundation/layout/y8;->e(Landroidx/compose/foundation/layout/b9;)F

    .line 49
    move-result v9

    .line 50
    cmpg-float v10, v9, v3

    .line 52
    if-nez v10, :cond_2

    .line 54
    if-ne p2, v7, :cond_1

    .line 56
    move v9, v7

    .line 57
    goto :goto_1

    .line 58
    :cond_1
    sub-int v9, p2, p3

    .line 60
    :goto_1
    invoke-interface {v8, v7}, Landroidx/compose/ui/layout/a0;->Y0(I)I

    .line 63
    move-result v7

    .line 64
    invoke-static {v7, v9}, Ljava/lang/Math;->min(II)I

    .line 67
    move-result v7

    .line 68
    add-int/2addr p3, v7

    .line 69
    invoke-interface {v8, v7}, Landroidx/compose/ui/layout/a0;->r0(I)I

    .line 72
    move-result v7

    .line 73
    invoke-static {v6, v7}, Ljava/lang/Math;->max(II)I

    .line 76
    move-result v6

    .line 77
    goto :goto_2

    .line 78
    :cond_2
    cmpl-float v7, v9, v3

    .line 80
    if-lez v7, :cond_3

    .line 82
    add-float/2addr v5, v9

    .line 83
    :cond_3
    :goto_2
    add-int/lit8 v4, v4, 0x1

    .line 85
    goto :goto_0

    .line 86
    :cond_4
    cmpg-float v2, v5, v3

    .line 88
    if-nez v2, :cond_5

    .line 90
    move p2, v1

    .line 91
    goto :goto_3

    .line 92
    :cond_5
    if-ne p2, v7, :cond_6

    .line 94
    move p2, v7

    .line 95
    goto :goto_3

    .line 96
    :cond_6
    sub-int/2addr p2, p3

    .line 97
    invoke-static {p2, v1}, Ljava/lang/Math;->max(II)I

    .line 100
    move-result p2

    .line 101
    int-to-float p2, p2

    .line 102
    div-float/2addr p2, v5

    .line 103
    invoke-static {p2}, Ljava/lang/Math;->round(F)I

    .line 106
    move-result p2

    .line 107
    :goto_3
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 110
    move-result p3

    .line 111
    :goto_4
    if-ge v1, p3, :cond_9

    .line 113
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 116
    move-result-object v0

    .line 117
    check-cast v0, Landroidx/compose/ui/layout/a0;

    .line 119
    invoke-static {v0}, Landroidx/compose/foundation/layout/y8;->c(Landroidx/compose/ui/layout/a0;)Landroidx/compose/foundation/layout/b9;

    .line 122
    move-result-object v2

    .line 123
    invoke-static {v2}, Landroidx/compose/foundation/layout/y8;->e(Landroidx/compose/foundation/layout/b9;)F

    .line 126
    move-result v2

    .line 127
    cmpl-float v4, v2, v3

    .line 129
    if-lez v4, :cond_8

    .line 131
    if-eq p2, v7, :cond_7

    .line 133
    int-to-float v4, p2

    .line 134
    mul-float/2addr v4, v2

    .line 135
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 138
    move-result v2

    .line 139
    goto :goto_5

    .line 140
    :cond_7
    move v2, v7

    .line 141
    :goto_5
    invoke-interface {v0, v2}, Landroidx/compose/ui/layout/a0;->r0(I)I

    .line 144
    move-result v0

    .line 145
    invoke-static {v6, v0}, Ljava/lang/Math;->max(II)I

    .line 148
    move-result v0

    .line 149
    move v6, v0

    .line 150
    :cond_8
    add-int/lit8 v1, v1, 0x1

    .line 152
    goto :goto_4

    .line 153
    :cond_9
    return v6
.end method

.method public final b(Ljava/util/List;II)I
    .locals 9
    .param p1    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/a0;",
            ">;II)I"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 8
    return v1

    .line 9
    :cond_0
    move-object v0, p1

    .line 10
    check-cast v0, Ljava/util/Collection;

    .line 12
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 15
    move-result v0

    .line 16
    const/4 v2, 0x0

    .line 17
    move v3, v1

    .line 18
    move v4, v3

    .line 19
    move v5, v2

    .line 20
    :goto_0
    if-ge v1, v0, :cond_3

    .line 22
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    move-result-object v6

    .line 26
    check-cast v6, Landroidx/compose/ui/layout/a0;

    .line 28
    invoke-static {v6}, Landroidx/compose/foundation/layout/y8;->c(Landroidx/compose/ui/layout/a0;)Landroidx/compose/foundation/layout/b9;

    .line 31
    move-result-object v7

    .line 32
    invoke-static {v7}, Landroidx/compose/foundation/layout/y8;->e(Landroidx/compose/foundation/layout/b9;)F

    .line 35
    move-result v7

    .line 36
    invoke-interface {v6, p2}, Landroidx/compose/ui/layout/a0;->Y0(I)I

    .line 39
    move-result v6

    .line 40
    cmpg-float v8, v7, v2

    .line 42
    if-nez v8, :cond_1

    .line 44
    add-int/2addr v4, v6

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    cmpl-float v8, v7, v2

    .line 48
    if-lez v8, :cond_2

    .line 50
    add-float/2addr v5, v7

    .line 51
    int-to-float v6, v6

    .line 52
    div-float/2addr v6, v7

    .line 53
    invoke-static {v6}, Ljava/lang/Math;->round(F)I

    .line 56
    move-result v6

    .line 57
    invoke-static {v3, v6}, Ljava/lang/Math;->max(II)I

    .line 60
    move-result v3

    .line 61
    :cond_2
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 63
    goto :goto_0

    .line 64
    :cond_3
    int-to-float p2, v3

    .line 65
    mul-float/2addr p2, v5

    .line 66
    invoke-static {p2}, Ljava/lang/Math;->round(F)I

    .line 69
    move-result p2

    .line 70
    add-int/2addr p2, v4

    .line 71
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 74
    move-result p1

    .line 75
    add-int/lit8 p1, p1, -0x1

    .line 77
    mul-int/2addr p1, p3

    .line 78
    add-int/2addr p1, p2

    .line 79
    return p1
.end method

.method public final c(Ljava/util/List;II)I
    .locals 11
    .param p1    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/a0;",
            ">;II)I"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 8
    return v1

    .line 9
    :cond_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 12
    move-result v0

    .line 13
    add-int/lit8 v0, v0, -0x1

    .line 15
    mul-int/2addr v0, p3

    .line 16
    invoke-static {v0, p2}, Ljava/lang/Math;->min(II)I

    .line 19
    move-result p3

    .line 20
    move-object v0, p1

    .line 21
    check-cast v0, Ljava/util/Collection;

    .line 23
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 26
    move-result v2

    .line 27
    const/4 v3, 0x0

    .line 28
    move v4, v1

    .line 29
    move v6, v4

    .line 30
    move v5, v3

    .line 31
    :goto_0
    const v7, 0x7fffffff

    .line 34
    if-ge v4, v2, :cond_4

    .line 36
    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 39
    move-result-object v8

    .line 40
    check-cast v8, Landroidx/compose/ui/layout/a0;

    .line 42
    invoke-static {v8}, Landroidx/compose/foundation/layout/y8;->c(Landroidx/compose/ui/layout/a0;)Landroidx/compose/foundation/layout/b9;

    .line 45
    move-result-object v9

    .line 46
    invoke-static {v9}, Landroidx/compose/foundation/layout/y8;->e(Landroidx/compose/foundation/layout/b9;)F

    .line 49
    move-result v9

    .line 50
    cmpg-float v10, v9, v3

    .line 52
    if-nez v10, :cond_2

    .line 54
    if-ne p2, v7, :cond_1

    .line 56
    move v9, v7

    .line 57
    goto :goto_1

    .line 58
    :cond_1
    sub-int v9, p2, p3

    .line 60
    :goto_1
    invoke-interface {v8, v7}, Landroidx/compose/ui/layout/a0;->Y0(I)I

    .line 63
    move-result v7

    .line 64
    invoke-static {v7, v9}, Ljava/lang/Math;->min(II)I

    .line 67
    move-result v7

    .line 68
    add-int/2addr p3, v7

    .line 69
    invoke-interface {v8, v7}, Landroidx/compose/ui/layout/a0;->K0(I)I

    .line 72
    move-result v7

    .line 73
    invoke-static {v6, v7}, Ljava/lang/Math;->max(II)I

    .line 76
    move-result v6

    .line 77
    goto :goto_2

    .line 78
    :cond_2
    cmpl-float v7, v9, v3

    .line 80
    if-lez v7, :cond_3

    .line 82
    add-float/2addr v5, v9

    .line 83
    :cond_3
    :goto_2
    add-int/lit8 v4, v4, 0x1

    .line 85
    goto :goto_0

    .line 86
    :cond_4
    cmpg-float v2, v5, v3

    .line 88
    if-nez v2, :cond_5

    .line 90
    move p2, v1

    .line 91
    goto :goto_3

    .line 92
    :cond_5
    if-ne p2, v7, :cond_6

    .line 94
    move p2, v7

    .line 95
    goto :goto_3

    .line 96
    :cond_6
    sub-int/2addr p2, p3

    .line 97
    invoke-static {p2, v1}, Ljava/lang/Math;->max(II)I

    .line 100
    move-result p2

    .line 101
    int-to-float p2, p2

    .line 102
    div-float/2addr p2, v5

    .line 103
    invoke-static {p2}, Ljava/lang/Math;->round(F)I

    .line 106
    move-result p2

    .line 107
    :goto_3
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 110
    move-result p3

    .line 111
    :goto_4
    if-ge v1, p3, :cond_9

    .line 113
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 116
    move-result-object v0

    .line 117
    check-cast v0, Landroidx/compose/ui/layout/a0;

    .line 119
    invoke-static {v0}, Landroidx/compose/foundation/layout/y8;->c(Landroidx/compose/ui/layout/a0;)Landroidx/compose/foundation/layout/b9;

    .line 122
    move-result-object v2

    .line 123
    invoke-static {v2}, Landroidx/compose/foundation/layout/y8;->e(Landroidx/compose/foundation/layout/b9;)F

    .line 126
    move-result v2

    .line 127
    cmpl-float v4, v2, v3

    .line 129
    if-lez v4, :cond_8

    .line 131
    if-eq p2, v7, :cond_7

    .line 133
    int-to-float v4, p2

    .line 134
    mul-float/2addr v4, v2

    .line 135
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 138
    move-result v2

    .line 139
    goto :goto_5

    .line 140
    :cond_7
    move v2, v7

    .line 141
    :goto_5
    invoke-interface {v0, v2}, Landroidx/compose/ui/layout/a0;->K0(I)I

    .line 144
    move-result v0

    .line 145
    invoke-static {v6, v0}, Ljava/lang/Math;->max(II)I

    .line 148
    move-result v0

    .line 149
    move v6, v0

    .line 150
    :cond_8
    add-int/lit8 v1, v1, 0x1

    .line 152
    goto :goto_4

    .line 153
    :cond_9
    return v6
.end method

.method public final d(Ljava/util/List;II)I
    .locals 9
    .param p1    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/a0;",
            ">;II)I"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 8
    return v1

    .line 9
    :cond_0
    move-object v0, p1

    .line 10
    check-cast v0, Ljava/util/Collection;

    .line 12
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 15
    move-result v0

    .line 16
    const/4 v2, 0x0

    .line 17
    move v3, v1

    .line 18
    move v4, v3

    .line 19
    move v5, v2

    .line 20
    :goto_0
    if-ge v1, v0, :cond_3

    .line 22
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    move-result-object v6

    .line 26
    check-cast v6, Landroidx/compose/ui/layout/a0;

    .line 28
    invoke-static {v6}, Landroidx/compose/foundation/layout/y8;->c(Landroidx/compose/ui/layout/a0;)Landroidx/compose/foundation/layout/b9;

    .line 31
    move-result-object v7

    .line 32
    invoke-static {v7}, Landroidx/compose/foundation/layout/y8;->e(Landroidx/compose/foundation/layout/b9;)F

    .line 35
    move-result v7

    .line 36
    invoke-interface {v6, p2}, Landroidx/compose/ui/layout/a0;->U0(I)I

    .line 39
    move-result v6

    .line 40
    cmpg-float v8, v7, v2

    .line 42
    if-nez v8, :cond_1

    .line 44
    add-int/2addr v4, v6

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    cmpl-float v8, v7, v2

    .line 48
    if-lez v8, :cond_2

    .line 50
    add-float/2addr v5, v7

    .line 51
    int-to-float v6, v6

    .line 52
    div-float/2addr v6, v7

    .line 53
    invoke-static {v6}, Ljava/lang/Math;->round(F)I

    .line 56
    move-result v6

    .line 57
    invoke-static {v3, v6}, Ljava/lang/Math;->max(II)I

    .line 60
    move-result v3

    .line 61
    :cond_2
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 63
    goto :goto_0

    .line 64
    :cond_3
    int-to-float p2, v3

    .line 65
    mul-float/2addr p2, v5

    .line 66
    invoke-static {p2}, Ljava/lang/Math;->round(F)I

    .line 69
    move-result p2

    .line 70
    add-int/2addr p2, v4

    .line 71
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 74
    move-result p1

    .line 75
    add-int/lit8 p1, p1, -0x1

    .line 77
    mul-int/2addr p1, p3

    .line 78
    add-int/2addr p1, p2

    .line 79
    return p1
.end method

.method public final e(Ljava/util/List;II)I
    .locals 9
    .param p1    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/a0;",
            ">;II)I"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 8
    return v1

    .line 9
    :cond_0
    move-object v0, p1

    .line 10
    check-cast v0, Ljava/util/Collection;

    .line 12
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 15
    move-result v0

    .line 16
    const/4 v2, 0x0

    .line 17
    move v3, v1

    .line 18
    move v4, v3

    .line 19
    move v5, v2

    .line 20
    :goto_0
    if-ge v1, v0, :cond_3

    .line 22
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    move-result-object v6

    .line 26
    check-cast v6, Landroidx/compose/ui/layout/a0;

    .line 28
    invoke-static {v6}, Landroidx/compose/foundation/layout/y8;->c(Landroidx/compose/ui/layout/a0;)Landroidx/compose/foundation/layout/b9;

    .line 31
    move-result-object v7

    .line 32
    invoke-static {v7}, Landroidx/compose/foundation/layout/y8;->e(Landroidx/compose/foundation/layout/b9;)F

    .line 35
    move-result v7

    .line 36
    invoke-interface {v6, p2}, Landroidx/compose/ui/layout/a0;->r0(I)I

    .line 39
    move-result v6

    .line 40
    cmpg-float v8, v7, v2

    .line 42
    if-nez v8, :cond_1

    .line 44
    add-int/2addr v4, v6

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    cmpl-float v8, v7, v2

    .line 48
    if-lez v8, :cond_2

    .line 50
    add-float/2addr v5, v7

    .line 51
    int-to-float v6, v6

    .line 52
    div-float/2addr v6, v7

    .line 53
    invoke-static {v6}, Ljava/lang/Math;->round(F)I

    .line 56
    move-result v6

    .line 57
    invoke-static {v3, v6}, Ljava/lang/Math;->max(II)I

    .line 60
    move-result v3

    .line 61
    :cond_2
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 63
    goto :goto_0

    .line 64
    :cond_3
    int-to-float p2, v3

    .line 65
    mul-float/2addr p2, v5

    .line 66
    invoke-static {p2}, Ljava/lang/Math;->round(F)I

    .line 69
    move-result p2

    .line 70
    add-int/2addr p2, v4

    .line 71
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 74
    move-result p1

    .line 75
    add-int/lit8 p1, p1, -0x1

    .line 77
    mul-int/2addr p1, p3

    .line 78
    add-int/2addr p1, p2

    .line 79
    return p1
.end method

.method public final f(Ljava/util/List;II)I
    .locals 11
    .param p1    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/a0;",
            ">;II)I"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 8
    return v1

    .line 9
    :cond_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 12
    move-result v0

    .line 13
    add-int/lit8 v0, v0, -0x1

    .line 15
    mul-int/2addr v0, p3

    .line 16
    invoke-static {v0, p2}, Ljava/lang/Math;->min(II)I

    .line 19
    move-result p3

    .line 20
    move-object v0, p1

    .line 21
    check-cast v0, Ljava/util/Collection;

    .line 23
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 26
    move-result v2

    .line 27
    const/4 v3, 0x0

    .line 28
    move v4, v1

    .line 29
    move v6, v4

    .line 30
    move v5, v3

    .line 31
    :goto_0
    const v7, 0x7fffffff

    .line 34
    if-ge v4, v2, :cond_4

    .line 36
    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 39
    move-result-object v8

    .line 40
    check-cast v8, Landroidx/compose/ui/layout/a0;

    .line 42
    invoke-static {v8}, Landroidx/compose/foundation/layout/y8;->c(Landroidx/compose/ui/layout/a0;)Landroidx/compose/foundation/layout/b9;

    .line 45
    move-result-object v9

    .line 46
    invoke-static {v9}, Landroidx/compose/foundation/layout/y8;->e(Landroidx/compose/foundation/layout/b9;)F

    .line 49
    move-result v9

    .line 50
    cmpg-float v10, v9, v3

    .line 52
    if-nez v10, :cond_2

    .line 54
    if-ne p2, v7, :cond_1

    .line 56
    move v9, v7

    .line 57
    goto :goto_1

    .line 58
    :cond_1
    sub-int v9, p2, p3

    .line 60
    :goto_1
    invoke-interface {v8, v7}, Landroidx/compose/ui/layout/a0;->r0(I)I

    .line 63
    move-result v7

    .line 64
    invoke-static {v7, v9}, Ljava/lang/Math;->min(II)I

    .line 67
    move-result v7

    .line 68
    add-int/2addr p3, v7

    .line 69
    invoke-interface {v8, v7}, Landroidx/compose/ui/layout/a0;->Y0(I)I

    .line 72
    move-result v7

    .line 73
    invoke-static {v6, v7}, Ljava/lang/Math;->max(II)I

    .line 76
    move-result v6

    .line 77
    goto :goto_2

    .line 78
    :cond_2
    cmpl-float v7, v9, v3

    .line 80
    if-lez v7, :cond_3

    .line 82
    add-float/2addr v5, v9

    .line 83
    :cond_3
    :goto_2
    add-int/lit8 v4, v4, 0x1

    .line 85
    goto :goto_0

    .line 86
    :cond_4
    cmpg-float v2, v5, v3

    .line 88
    if-nez v2, :cond_5

    .line 90
    move p2, v1

    .line 91
    goto :goto_3

    .line 92
    :cond_5
    if-ne p2, v7, :cond_6

    .line 94
    move p2, v7

    .line 95
    goto :goto_3

    .line 96
    :cond_6
    sub-int/2addr p2, p3

    .line 97
    invoke-static {p2, v1}, Ljava/lang/Math;->max(II)I

    .line 100
    move-result p2

    .line 101
    int-to-float p2, p2

    .line 102
    div-float/2addr p2, v5

    .line 103
    invoke-static {p2}, Ljava/lang/Math;->round(F)I

    .line 106
    move-result p2

    .line 107
    :goto_3
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 110
    move-result p3

    .line 111
    :goto_4
    if-ge v1, p3, :cond_9

    .line 113
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 116
    move-result-object v0

    .line 117
    check-cast v0, Landroidx/compose/ui/layout/a0;

    .line 119
    invoke-static {v0}, Landroidx/compose/foundation/layout/y8;->c(Landroidx/compose/ui/layout/a0;)Landroidx/compose/foundation/layout/b9;

    .line 122
    move-result-object v2

    .line 123
    invoke-static {v2}, Landroidx/compose/foundation/layout/y8;->e(Landroidx/compose/foundation/layout/b9;)F

    .line 126
    move-result v2

    .line 127
    cmpl-float v4, v2, v3

    .line 129
    if-lez v4, :cond_8

    .line 131
    if-eq p2, v7, :cond_7

    .line 133
    int-to-float v4, p2

    .line 134
    mul-float/2addr v4, v2

    .line 135
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 138
    move-result v2

    .line 139
    goto :goto_5

    .line 140
    :cond_7
    move v2, v7

    .line 141
    :goto_5
    invoke-interface {v0, v2}, Landroidx/compose/ui/layout/a0;->Y0(I)I

    .line 144
    move-result v0

    .line 145
    invoke-static {v6, v0}, Ljava/lang/Math;->max(II)I

    .line 148
    move-result v0

    .line 149
    move v6, v0

    .line 150
    :cond_8
    add-int/lit8 v1, v1, 0x1

    .line 152
    goto :goto_4

    .line 153
    :cond_9
    return v6
.end method

.method public final g(Ljava/util/List;II)I
    .locals 9
    .param p1    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/a0;",
            ">;II)I"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 8
    return v1

    .line 9
    :cond_0
    move-object v0, p1

    .line 10
    check-cast v0, Ljava/util/Collection;

    .line 12
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 15
    move-result v0

    .line 16
    const/4 v2, 0x0

    .line 17
    move v3, v1

    .line 18
    move v4, v3

    .line 19
    move v5, v2

    .line 20
    :goto_0
    if-ge v1, v0, :cond_3

    .line 22
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    move-result-object v6

    .line 26
    check-cast v6, Landroidx/compose/ui/layout/a0;

    .line 28
    invoke-static {v6}, Landroidx/compose/foundation/layout/y8;->c(Landroidx/compose/ui/layout/a0;)Landroidx/compose/foundation/layout/b9;

    .line 31
    move-result-object v7

    .line 32
    invoke-static {v7}, Landroidx/compose/foundation/layout/y8;->e(Landroidx/compose/foundation/layout/b9;)F

    .line 35
    move-result v7

    .line 36
    invoke-interface {v6, p2}, Landroidx/compose/ui/layout/a0;->K0(I)I

    .line 39
    move-result v6

    .line 40
    cmpg-float v8, v7, v2

    .line 42
    if-nez v8, :cond_1

    .line 44
    add-int/2addr v4, v6

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    cmpl-float v8, v7, v2

    .line 48
    if-lez v8, :cond_2

    .line 50
    add-float/2addr v5, v7

    .line 51
    int-to-float v6, v6

    .line 52
    div-float/2addr v6, v7

    .line 53
    invoke-static {v6}, Ljava/lang/Math;->round(F)I

    .line 56
    move-result v6

    .line 57
    invoke-static {v3, v6}, Ljava/lang/Math;->max(II)I

    .line 60
    move-result v3

    .line 61
    :cond_2
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 63
    goto :goto_0

    .line 64
    :cond_3
    int-to-float p2, v3

    .line 65
    mul-float/2addr p2, v5

    .line 66
    invoke-static {p2}, Ljava/lang/Math;->round(F)I

    .line 69
    move-result p2

    .line 70
    add-int/2addr p2, v4

    .line 71
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 74
    move-result p1

    .line 75
    add-int/lit8 p1, p1, -0x1

    .line 77
    mul-int/2addr p1, p3

    .line 78
    add-int/2addr p1, p2

    .line 79
    return p1
.end method

.method public final h(Ljava/util/List;II)I
    .locals 11
    .param p1    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/layout/a0;",
            ">;II)I"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 8
    return v1

    .line 9
    :cond_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 12
    move-result v0

    .line 13
    add-int/lit8 v0, v0, -0x1

    .line 15
    mul-int/2addr v0, p3

    .line 16
    invoke-static {v0, p2}, Ljava/lang/Math;->min(II)I

    .line 19
    move-result p3

    .line 20
    move-object v0, p1

    .line 21
    check-cast v0, Ljava/util/Collection;

    .line 23
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 26
    move-result v2

    .line 27
    const/4 v3, 0x0

    .line 28
    move v4, v1

    .line 29
    move v6, v4

    .line 30
    move v5, v3

    .line 31
    :goto_0
    const v7, 0x7fffffff

    .line 34
    if-ge v4, v2, :cond_4

    .line 36
    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 39
    move-result-object v8

    .line 40
    check-cast v8, Landroidx/compose/ui/layout/a0;

    .line 42
    invoke-static {v8}, Landroidx/compose/foundation/layout/y8;->c(Landroidx/compose/ui/layout/a0;)Landroidx/compose/foundation/layout/b9;

    .line 45
    move-result-object v9

    .line 46
    invoke-static {v9}, Landroidx/compose/foundation/layout/y8;->e(Landroidx/compose/foundation/layout/b9;)F

    .line 49
    move-result v9

    .line 50
    cmpg-float v10, v9, v3

    .line 52
    if-nez v10, :cond_2

    .line 54
    if-ne p2, v7, :cond_1

    .line 56
    move v9, v7

    .line 57
    goto :goto_1

    .line 58
    :cond_1
    sub-int v9, p2, p3

    .line 60
    :goto_1
    invoke-interface {v8, v7}, Landroidx/compose/ui/layout/a0;->r0(I)I

    .line 63
    move-result v7

    .line 64
    invoke-static {v7, v9}, Ljava/lang/Math;->min(II)I

    .line 67
    move-result v7

    .line 68
    add-int/2addr p3, v7

    .line 69
    invoke-interface {v8, v7}, Landroidx/compose/ui/layout/a0;->U0(I)I

    .line 72
    move-result v7

    .line 73
    invoke-static {v6, v7}, Ljava/lang/Math;->max(II)I

    .line 76
    move-result v6

    .line 77
    goto :goto_2

    .line 78
    :cond_2
    cmpl-float v7, v9, v3

    .line 80
    if-lez v7, :cond_3

    .line 82
    add-float/2addr v5, v9

    .line 83
    :cond_3
    :goto_2
    add-int/lit8 v4, v4, 0x1

    .line 85
    goto :goto_0

    .line 86
    :cond_4
    cmpg-float v2, v5, v3

    .line 88
    if-nez v2, :cond_5

    .line 90
    move p2, v1

    .line 91
    goto :goto_3

    .line 92
    :cond_5
    if-ne p2, v7, :cond_6

    .line 94
    move p2, v7

    .line 95
    goto :goto_3

    .line 96
    :cond_6
    sub-int/2addr p2, p3

    .line 97
    invoke-static {p2, v1}, Ljava/lang/Math;->max(II)I

    .line 100
    move-result p2

    .line 101
    int-to-float p2, p2

    .line 102
    div-float/2addr p2, v5

    .line 103
    invoke-static {p2}, Ljava/lang/Math;->round(F)I

    .line 106
    move-result p2

    .line 107
    :goto_3
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 110
    move-result p3

    .line 111
    :goto_4
    if-ge v1, p3, :cond_9

    .line 113
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 116
    move-result-object v0

    .line 117
    check-cast v0, Landroidx/compose/ui/layout/a0;

    .line 119
    invoke-static {v0}, Landroidx/compose/foundation/layout/y8;->c(Landroidx/compose/ui/layout/a0;)Landroidx/compose/foundation/layout/b9;

    .line 122
    move-result-object v2

    .line 123
    invoke-static {v2}, Landroidx/compose/foundation/layout/y8;->e(Landroidx/compose/foundation/layout/b9;)F

    .line 126
    move-result v2

    .line 127
    cmpl-float v4, v2, v3

    .line 129
    if-lez v4, :cond_8

    .line 131
    if-eq p2, v7, :cond_7

    .line 133
    int-to-float v4, p2

    .line 134
    mul-float/2addr v4, v2

    .line 135
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 138
    move-result v2

    .line 139
    goto :goto_5

    .line 140
    :cond_7
    move v2, v7

    .line 141
    :goto_5
    invoke-interface {v0, v2}, Landroidx/compose/ui/layout/a0;->U0(I)I

    .line 144
    move-result v0

    .line 145
    invoke-static {v6, v0}, Ljava/lang/Math;->max(II)I

    .line 148
    move-result v0

    .line 149
    move v6, v0

    .line 150
    :cond_8
    add-int/lit8 v1, v1, 0x1

    .line 152
    goto :goto_4

    .line 153
    :cond_9
    return v6
.end method

.class public final Landroidx/compose/foundation/gestures/snapping/e$a;
.super Ljava/lang/Object;
.source "LazyGridSnapLayoutInfoProvider.kt"

# interfaces
.implements Landroidx/compose/foundation/gestures/snapping/n;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/gestures/snapping/e;->a(Landroidx/compose/foundation/lazy/grid/y1;Landroidx/compose/foundation/gestures/snapping/o;)Landroidx/compose/foundation/gestures/snapping/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLazyGridSnapLayoutInfoProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridSnapLayoutInfoProvider.kt\nandroidx/compose/foundation/gestures/snapping/LazyGridSnapLayoutInfoProviderKt$SnapLayoutInfoProvider$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,145:1\n134#2,2:146\n35#2,5:148\n136#2:153\n35#2,5:154\n1#3:159\n*S KotlinDebug\n*F\n+ 1 LazyGridSnapLayoutInfoProvider.kt\nandroidx/compose/foundation/gestures/snapping/LazyGridSnapLayoutInfoProviderKt$SnapLayoutInfoProvider$1\n*L\n55#1:146,2\n55#1:148,5\n55#1:153\n70#1:154,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0004*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008R\u0014\u0010\u000c\u001a\u00020\t8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\n\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u000e\u0010\u000f\u00a8\u0006\u0011"
    }
    d2 = {
        "androidx/compose/foundation/gestures/snapping/e$a",
        "Landroidx/compose/foundation/gestures/snapping/n;",
        "",
        "velocity",
        "decayOffset",
        "b",
        "(FF)F",
        "a",
        "(F)F",
        "Landroidx/compose/foundation/lazy/grid/o0;",
        "d",
        "()Landroidx/compose/foundation/lazy/grid/o0;",
        "layoutInfo",
        "",
        "c",
        "()I",
        "averageItemSize",
        "foundation"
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
        "SMAP\nLazyGridSnapLayoutInfoProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridSnapLayoutInfoProvider.kt\nandroidx/compose/foundation/gestures/snapping/LazyGridSnapLayoutInfoProviderKt$SnapLayoutInfoProvider$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,145:1\n134#2,2:146\n35#2,5:148\n136#2:153\n35#2,5:154\n1#3:159\n*S KotlinDebug\n*F\n+ 1 LazyGridSnapLayoutInfoProvider.kt\nandroidx/compose/foundation/gestures/snapping/LazyGridSnapLayoutInfoProviderKt$SnapLayoutInfoProvider$1\n*L\n55#1:146,2\n55#1:148,5\n55#1:153\n70#1:154,5\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/foundation/lazy/grid/y1;

.field final synthetic b:Landroidx/compose/foundation/gestures/snapping/o;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/lazy/grid/y1;Landroidx/compose/foundation/gestures/snapping/o;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/snapping/e$a;->a:Landroidx/compose/foundation/lazy/grid/y1;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/gestures/snapping/e$a;->b:Landroidx/compose/foundation/gestures/snapping/o;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method

.method private final c()I
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/snapping/e$a;->a:Landroidx/compose/foundation/lazy/grid/y1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/grid/y1;->P()Landroidx/compose/foundation/lazy/grid/o0;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/grid/o0;->i()Ljava/util/List;

    .line 10
    move-result-object v1

    .line 11
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x0

    .line 16
    if-eqz v1, :cond_0

    .line 18
    return v2

    .line 19
    :cond_0
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/grid/o0;->i()Ljava/util/List;

    .line 22
    move-result-object v1

    .line 23
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 26
    move-result v1

    .line 27
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/grid/o0;->i()Ljava/util/List;

    .line 30
    move-result-object v3

    .line 31
    move-object v4, v3

    .line 32
    check-cast v4, Ljava/util/Collection;

    .line 34
    invoke-interface {v4}, Ljava/util/Collection;->size()I

    .line 37
    move-result v4

    .line 38
    move v5, v2

    .line 39
    :goto_0
    if-ge v2, v4, :cond_1

    .line 41
    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 44
    move-result-object v6

    .line 45
    check-cast v6, Landroidx/compose/foundation/lazy/grid/x;

    .line 47
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/grid/o0;->a()Landroidx/compose/foundation/gestures/u3;

    .line 50
    move-result-object v7

    .line 51
    invoke-static {v6, v7}, Landroidx/compose/foundation/gestures/snapping/e;->f(Landroidx/compose/foundation/lazy/grid/x;Landroidx/compose/foundation/gestures/u3;)I

    .line 54
    move-result v6

    .line 55
    add-int/2addr v5, v6

    .line 56
    add-int/lit8 v2, v2, 0x1

    .line 58
    goto :goto_0

    .line 59
    :cond_1
    div-int/2addr v5, v1

    .line 60
    return v5
.end method

.method private final d()Landroidx/compose/foundation/lazy/grid/o0;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/snapping/e$a;->a:Landroidx/compose/foundation/lazy/grid/y1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/grid/y1;->P()Landroidx/compose/foundation/lazy/grid/o0;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method


# virtual methods
.method public a(F)F
    .locals 14

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/snapping/e$a;->a:Landroidx/compose/foundation/lazy/grid/y1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/grid/y1;->P()Landroidx/compose/foundation/lazy/grid/o0;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/grid/o0;->i()Ljava/util/List;

    .line 10
    move-result-object v0

    .line 11
    iget-object v7, p0, Landroidx/compose/foundation/gestures/snapping/e$a;->b:Landroidx/compose/foundation/gestures/snapping/o;

    .line 13
    move-object v1, v0

    .line 14
    check-cast v1, Ljava/util/Collection;

    .line 16
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 19
    move-result v9

    .line 20
    const/high16 v1, -0x800000    # Float.NEGATIVE_INFINITY

    .line 22
    const/high16 v2, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 24
    const/4 v3, 0x0

    .line 25
    move v10, v1

    .line 26
    move v11, v2

    .line 27
    move v12, v3

    .line 28
    :goto_0
    if-ge v12, v9, :cond_2

    .line 30
    invoke-interface {v0, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 33
    move-result-object v1

    .line 34
    check-cast v1, Landroidx/compose/foundation/lazy/grid/x;

    .line 36
    iget-object v2, p0, Landroidx/compose/foundation/gestures/snapping/e$a;->a:Landroidx/compose/foundation/lazy/grid/y1;

    .line 38
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/grid/y1;->P()Landroidx/compose/foundation/lazy/grid/o0;

    .line 41
    move-result-object v2

    .line 42
    invoke-static {v2}, Landroidx/compose/foundation/gestures/snapping/e;->c(Landroidx/compose/foundation/lazy/grid/o0;)I

    .line 45
    move-result v2

    .line 46
    iget-object v3, p0, Landroidx/compose/foundation/gestures/snapping/e$a;->a:Landroidx/compose/foundation/lazy/grid/y1;

    .line 48
    invoke-virtual {v3}, Landroidx/compose/foundation/lazy/grid/y1;->P()Landroidx/compose/foundation/lazy/grid/o0;

    .line 51
    move-result-object v3

    .line 52
    invoke-interface {v3}, Landroidx/compose/foundation/lazy/grid/o0;->g()I

    .line 55
    move-result v3

    .line 56
    iget-object v4, p0, Landroidx/compose/foundation/gestures/snapping/e$a;->a:Landroidx/compose/foundation/lazy/grid/y1;

    .line 58
    invoke-virtual {v4}, Landroidx/compose/foundation/lazy/grid/y1;->P()Landroidx/compose/foundation/lazy/grid/o0;

    .line 61
    move-result-object v4

    .line 62
    invoke-interface {v4}, Landroidx/compose/foundation/lazy/grid/o0;->c()I

    .line 65
    move-result v4

    .line 66
    iget-object v5, p0, Landroidx/compose/foundation/gestures/snapping/e$a;->a:Landroidx/compose/foundation/lazy/grid/y1;

    .line 68
    invoke-virtual {v5}, Landroidx/compose/foundation/lazy/grid/y1;->P()Landroidx/compose/foundation/lazy/grid/o0;

    .line 71
    move-result-object v5

    .line 72
    invoke-interface {v5}, Landroidx/compose/foundation/lazy/grid/o0;->a()Landroidx/compose/foundation/gestures/u3;

    .line 75
    move-result-object v5

    .line 76
    invoke-static {v1, v5}, Landroidx/compose/foundation/gestures/snapping/e;->f(Landroidx/compose/foundation/lazy/grid/x;Landroidx/compose/foundation/gestures/u3;)I

    .line 79
    move-result v5

    .line 80
    iget-object v6, p0, Landroidx/compose/foundation/gestures/snapping/e$a;->a:Landroidx/compose/foundation/lazy/grid/y1;

    .line 82
    invoke-virtual {v6}, Landroidx/compose/foundation/lazy/grid/y1;->P()Landroidx/compose/foundation/lazy/grid/o0;

    .line 85
    move-result-object v6

    .line 86
    invoke-interface {v6}, Landroidx/compose/foundation/lazy/grid/o0;->a()Landroidx/compose/foundation/gestures/u3;

    .line 89
    move-result-object v6

    .line 90
    invoke-static {v1, v6}, Landroidx/compose/foundation/gestures/snapping/e;->d(Landroidx/compose/foundation/lazy/grid/x;Landroidx/compose/foundation/gestures/u3;)I

    .line 93
    move-result v6

    .line 94
    invoke-interface {v1}, Landroidx/compose/foundation/lazy/grid/x;->getIndex()I

    .line 97
    move-result v1

    .line 98
    iget-object v8, p0, Landroidx/compose/foundation/gestures/snapping/e$a;->a:Landroidx/compose/foundation/lazy/grid/y1;

    .line 100
    invoke-virtual {v8}, Landroidx/compose/foundation/lazy/grid/y1;->P()Landroidx/compose/foundation/lazy/grid/o0;

    .line 103
    move-result-object v8

    .line 104
    invoke-interface {v8}, Landroidx/compose/foundation/lazy/grid/o0;->d()I

    .line 107
    move-result v8

    .line 108
    move v13, v6

    .line 109
    move v6, v1

    .line 110
    move v1, v2

    .line 111
    move v2, v3

    .line 112
    move v3, v4

    .line 113
    move v4, v5

    .line 114
    move v5, v13

    .line 115
    invoke-static/range {v1 .. v8}, Landroidx/compose/foundation/gestures/snapping/p;->a(IIIIIILandroidx/compose/foundation/gestures/snapping/o;I)F

    .line 118
    move-result v1

    .line 119
    const/4 v2, 0x0

    .line 120
    cmpg-float v3, v1, v2

    .line 122
    if-gtz v3, :cond_0

    .line 124
    cmpl-float v3, v1, v10

    .line 126
    if-lez v3, :cond_0

    .line 128
    move v10, v1

    .line 129
    :cond_0
    cmpl-float v2, v1, v2

    .line 131
    if-ltz v2, :cond_1

    .line 133
    cmpg-float v2, v1, v11

    .line 135
    if-gez v2, :cond_1

    .line 137
    move v11, v1

    .line 138
    :cond_1
    add-int/lit8 v12, v12, 0x1

    .line 140
    goto :goto_0

    .line 141
    :cond_2
    iget-object v0, p0, Landroidx/compose/foundation/gestures/snapping/e$a;->a:Landroidx/compose/foundation/lazy/grid/y1;

    .line 143
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/grid/y1;->I()Landroidx/compose/ui/unit/e;

    .line 146
    move-result-object v0

    .line 147
    invoke-static {v0, p1}, Landroidx/compose/foundation/gestures/snapping/f;->c(Landroidx/compose/ui/unit/e;F)I

    .line 150
    move-result p1

    .line 151
    invoke-static {p1, v10, v11}, Landroidx/compose/foundation/gestures/snapping/m;->l(IFF)F

    .line 154
    move-result p1

    .line 155
    return p1
.end method

.method public b(FF)F
    .locals 2

    .prologue
    .line 1
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 4
    move-result p1

    .line 5
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/snapping/e$a;->c()I

    .line 8
    move-result v0

    .line 9
    int-to-float v0, v0

    .line 10
    sub-float/2addr p1, v0

    .line 11
    const/4 v0, 0x0

    .line 12
    cmpg-float v1, p1, v0

    .line 14
    if-gez v1, :cond_0

    .line 16
    move p1, v0

    .line 17
    :cond_0
    invoke-static {p2}, Ljava/lang/Math;->signum(F)F

    .line 20
    move-result p2

    .line 21
    mul-float/2addr p2, p1

    .line 22
    return p2
.end method

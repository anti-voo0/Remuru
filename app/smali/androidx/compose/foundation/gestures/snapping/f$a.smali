.class public final Landroidx/compose/foundation/gestures/snapping/f$a;
.super Ljava/lang/Object;
.source "LazyListSnapLayoutInfoProvider.kt"

# interfaces
.implements Landroidx/compose/foundation/gestures/snapping/n;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/gestures/snapping/f;->a(Landroidx/compose/foundation/lazy/o1;Landroidx/compose/foundation/gestures/snapping/o;)Landroidx/compose/foundation/gestures/snapping/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLazyListSnapLayoutInfoProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListSnapLayoutInfoProvider.kt\nandroidx/compose/foundation/gestures/snapping/LazyListSnapLayoutInfoProviderKt$SnapLayoutInfoProvider$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,146:1\n134#2,2:147\n35#2,5:149\n136#2:154\n35#2,5:155\n1#3:160\n*S KotlinDebug\n*F\n+ 1 LazyListSnapLayoutInfoProvider.kt\nandroidx/compose/foundation/gestures/snapping/LazyListSnapLayoutInfoProviderKt$SnapLayoutInfoProvider$1\n*L\n57#1:147,2\n57#1:149,5\n57#1:154\n70#1:155,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0004*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008R\u0014\u0010\u000c\u001a\u00020\t8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\n\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u000e\u0010\u000f\u00a8\u0006\u0011"
    }
    d2 = {
        "androidx/compose/foundation/gestures/snapping/f$a",
        "Landroidx/compose/foundation/gestures/snapping/n;",
        "",
        "velocity",
        "decayOffset",
        "b",
        "(FF)F",
        "a",
        "(F)F",
        "Landroidx/compose/foundation/lazy/i0;",
        "d",
        "()Landroidx/compose/foundation/lazy/i0;",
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
        "SMAP\nLazyListSnapLayoutInfoProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListSnapLayoutInfoProvider.kt\nandroidx/compose/foundation/gestures/snapping/LazyListSnapLayoutInfoProviderKt$SnapLayoutInfoProvider$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,146:1\n134#2,2:147\n35#2,5:149\n136#2:154\n35#2,5:155\n1#3:160\n*S KotlinDebug\n*F\n+ 1 LazyListSnapLayoutInfoProvider.kt\nandroidx/compose/foundation/gestures/snapping/LazyListSnapLayoutInfoProviderKt$SnapLayoutInfoProvider$1\n*L\n57#1:147,2\n57#1:149,5\n57#1:154\n70#1:155,5\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/foundation/lazy/o1;

.field final synthetic b:Landroidx/compose/foundation/gestures/snapping/o;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/lazy/o1;Landroidx/compose/foundation/gestures/snapping/o;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/snapping/f$a;->a:Landroidx/compose/foundation/lazy/o1;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/gestures/snapping/f$a;->b:Landroidx/compose/foundation/gestures/snapping/o;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method

.method private final c()I
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/snapping/f$a;->a:Landroidx/compose/foundation/lazy/o1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/o1;->O()Landroidx/compose/foundation/lazy/i0;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/i0;->i()Ljava/util/List;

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
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/i0;->i()Ljava/util/List;

    .line 22
    move-result-object v1

    .line 23
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 26
    move-result v1

    .line 27
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/i0;->i()Ljava/util/List;

    .line 30
    move-result-object v0

    .line 31
    move-object v3, v0

    .line 32
    check-cast v3, Ljava/util/Collection;

    .line 34
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 37
    move-result v3

    .line 38
    move v4, v2

    .line 39
    :goto_0
    if-ge v2, v3, :cond_1

    .line 41
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 44
    move-result-object v5

    .line 45
    check-cast v5, Landroidx/compose/foundation/lazy/x;

    .line 47
    invoke-interface {v5}, Landroidx/compose/foundation/lazy/x;->m()I

    .line 50
    move-result v5

    .line 51
    add-int/2addr v4, v5

    .line 52
    add-int/lit8 v2, v2, 0x1

    .line 54
    goto :goto_0

    .line 55
    :cond_1
    div-int/2addr v4, v1

    .line 56
    return v4
.end method

.method private final d()Landroidx/compose/foundation/lazy/i0;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/snapping/f$a;->a:Landroidx/compose/foundation/lazy/o1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/o1;->O()Landroidx/compose/foundation/lazy/i0;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method


# virtual methods
.method public a(F)F
    .locals 13

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/snapping/f$a;->a:Landroidx/compose/foundation/lazy/o1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/o1;->O()Landroidx/compose/foundation/lazy/i0;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/i0;->i()Ljava/util/List;

    .line 10
    move-result-object v0

    .line 11
    iget-object v7, p0, Landroidx/compose/foundation/gestures/snapping/f$a;->b:Landroidx/compose/foundation/gestures/snapping/o;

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
    if-ge v12, v9, :cond_4

    .line 30
    invoke-interface {v0, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 33
    move-result-object v1

    .line 34
    check-cast v1, Landroidx/compose/foundation/lazy/x;

    .line 36
    instance-of v2, v1, Landroidx/compose/foundation/lazy/layout/j1;

    .line 38
    if-eqz v2, :cond_0

    .line 40
    move-object v2, v1

    .line 41
    check-cast v2, Landroidx/compose/foundation/lazy/layout/j1;

    .line 43
    goto :goto_1

    .line 44
    :cond_0
    const/4 v2, 0x0

    .line 45
    :goto_1
    if-eqz v2, :cond_1

    .line 47
    invoke-interface {v2}, Landroidx/compose/foundation/lazy/layout/j1;->g()Z

    .line 50
    move-result v2

    .line 51
    const/4 v3, 0x1

    .line 52
    if-ne v2, v3, :cond_1

    .line 54
    goto :goto_2

    .line 55
    :cond_1
    iget-object v2, p0, Landroidx/compose/foundation/gestures/snapping/f$a;->a:Landroidx/compose/foundation/lazy/o1;

    .line 57
    invoke-virtual {v2}, Landroidx/compose/foundation/lazy/o1;->O()Landroidx/compose/foundation/lazy/i0;

    .line 60
    move-result-object v2

    .line 61
    invoke-static {v2}, Landroidx/compose/foundation/gestures/snapping/f;->d(Landroidx/compose/foundation/lazy/i0;)I

    .line 64
    move-result v2

    .line 65
    iget-object v3, p0, Landroidx/compose/foundation/gestures/snapping/f$a;->a:Landroidx/compose/foundation/lazy/o1;

    .line 67
    invoke-virtual {v3}, Landroidx/compose/foundation/lazy/o1;->O()Landroidx/compose/foundation/lazy/i0;

    .line 70
    move-result-object v3

    .line 71
    invoke-interface {v3}, Landroidx/compose/foundation/lazy/i0;->g()I

    .line 74
    move-result v3

    .line 75
    iget-object v4, p0, Landroidx/compose/foundation/gestures/snapping/f$a;->a:Landroidx/compose/foundation/lazy/o1;

    .line 77
    invoke-virtual {v4}, Landroidx/compose/foundation/lazy/o1;->O()Landroidx/compose/foundation/lazy/i0;

    .line 80
    move-result-object v4

    .line 81
    invoke-interface {v4}, Landroidx/compose/foundation/lazy/i0;->c()I

    .line 84
    move-result v4

    .line 85
    move-object v5, v1

    .line 86
    move v1, v2

    .line 87
    move v2, v3

    .line 88
    move v3, v4

    .line 89
    invoke-interface {v5}, Landroidx/compose/foundation/lazy/x;->m()I

    .line 92
    move-result v4

    .line 93
    move-object v6, v5

    .line 94
    invoke-interface {v6}, Landroidx/compose/foundation/lazy/x;->b()I

    .line 97
    move-result v5

    .line 98
    invoke-interface {v6}, Landroidx/compose/foundation/lazy/x;->getIndex()I

    .line 101
    move-result v6

    .line 102
    iget-object v8, p0, Landroidx/compose/foundation/gestures/snapping/f$a;->a:Landroidx/compose/foundation/lazy/o1;

    .line 104
    invoke-virtual {v8}, Landroidx/compose/foundation/lazy/o1;->O()Landroidx/compose/foundation/lazy/i0;

    .line 107
    move-result-object v8

    .line 108
    invoke-interface {v8}, Landroidx/compose/foundation/lazy/i0;->d()I

    .line 111
    move-result v8

    .line 112
    invoke-static/range {v1 .. v8}, Landroidx/compose/foundation/gestures/snapping/p;->a(IIIIIILandroidx/compose/foundation/gestures/snapping/o;I)F

    .line 115
    move-result v1

    .line 116
    const/4 v2, 0x0

    .line 117
    cmpg-float v3, v1, v2

    .line 119
    if-gtz v3, :cond_2

    .line 121
    cmpl-float v3, v1, v10

    .line 123
    if-lez v3, :cond_2

    .line 125
    move v10, v1

    .line 126
    :cond_2
    cmpl-float v2, v1, v2

    .line 128
    if-ltz v2, :cond_3

    .line 130
    cmpg-float v2, v1, v11

    .line 132
    if-gez v2, :cond_3

    .line 134
    move v11, v1

    .line 135
    :cond_3
    :goto_2
    add-int/lit8 v12, v12, 0x1

    .line 137
    goto :goto_0

    .line 138
    :cond_4
    iget-object v0, p0, Landroidx/compose/foundation/gestures/snapping/f$a;->a:Landroidx/compose/foundation/lazy/o1;

    .line 140
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/o1;->H()Landroidx/compose/ui/unit/e;

    .line 143
    move-result-object v0

    .line 144
    invoke-static {v0, p1}, Landroidx/compose/foundation/gestures/snapping/f;->c(Landroidx/compose/ui/unit/e;F)I

    .line 147
    move-result p1

    .line 148
    invoke-static {p1, v10, v11}, Landroidx/compose/foundation/gestures/snapping/m;->l(IFF)F

    .line 151
    move-result p1

    .line 152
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
    invoke-direct {p0}, Landroidx/compose/foundation/gestures/snapping/f$a;->c()I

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

.class public final Landroidx/compose/ui/node/i0;
.super Ljava/lang/Object;
.source "LayoutModifierNodeCoordinator.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLayoutModifierNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutModifierNodeCoordinator.kt\nandroidx/compose/ui/node/LayoutModifierNodeCoordinatorKt\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,319:1\n57#2,4:320\n*S KotlinDebug\n*F\n+ 1 LayoutModifierNodeCoordinator.kt\nandroidx/compose/ui/node/LayoutModifierNodeCoordinatorKt\n*L\n297#1:320,4\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u00a8\u0006\u0006"
    }
    d2 = {
        "Landroidx/compose/ui/node/u0;",
        "Landroidx/compose/ui/layout/a;",
        "alignmentLine",
        "",
        "b",
        "(Landroidx/compose/ui/node/u0;Landroidx/compose/ui/layout/a;)I",
        "ui"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nLayoutModifierNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutModifierNodeCoordinator.kt\nandroidx/compose/ui/node/LayoutModifierNodeCoordinatorKt\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,319:1\n57#2,4:320\n*S KotlinDebug\n*F\n+ 1 LayoutModifierNodeCoordinator.kt\nandroidx/compose/ui/node/LayoutModifierNodeCoordinatorKt\n*L\n297#1:320,4\n*E\n"
    }
.end annotation


# direct methods
.method public static final synthetic a(Landroidx/compose/ui/node/u0;Landroidx/compose/ui/layout/a;)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/ui/node/i0;->b(Landroidx/compose/ui/node/u0;Landroidx/compose/ui/layout/a;)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final b(Landroidx/compose/ui/node/u0;Landroidx/compose/ui/layout/a;)I
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/node/u0;->q2()Landroidx/compose/ui/node/u0;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 10
    const-string v2, "Child of "

    .line 12
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 15
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 18
    const-string v2, " cannot be null when calculating alignment line"

    .line 20
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    move-result-object v1

    .line 27
    invoke-static {v1}, Lu0/a;->i(Ljava/lang/String;)V

    .line 30
    :goto_0
    invoke-virtual {p0}, Landroidx/compose/ui/node/u0;->z2()Landroidx/compose/ui/layout/g1;

    .line 33
    move-result-object v1

    .line 34
    invoke-interface {v1}, Landroidx/compose/ui/layout/g1;->w()Ljava/util/Map;

    .line 37
    move-result-object v1

    .line 38
    invoke-interface {v1, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 41
    move-result v1

    .line 42
    const/high16 v2, -0x80000000

    .line 44
    if-eqz v1, :cond_1

    .line 46
    invoke-virtual {p0}, Landroidx/compose/ui/node/u0;->z2()Landroidx/compose/ui/layout/g1;

    .line 49
    move-result-object p0

    .line 50
    invoke-interface {p0}, Landroidx/compose/ui/layout/g1;->w()Ljava/util/Map;

    .line 53
    move-result-object p0

    .line 54
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    move-result-object p0

    .line 58
    check-cast p0, Ljava/lang/Integer;

    .line 60
    if-eqz p0, :cond_2

    .line 62
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 65
    move-result p0

    .line 66
    return p0

    .line 67
    :cond_1
    invoke-virtual {v0, p1}, Landroidx/compose/ui/node/u0;->L(Landroidx/compose/ui/layout/a;)I

    .line 70
    move-result v1

    .line 71
    if-ne v1, v2, :cond_3

    .line 73
    :cond_2
    return v2

    .line 74
    :cond_3
    const/4 v2, 0x1

    .line 75
    invoke-virtual {v0, v2}, Landroidx/compose/ui/node/u0;->W3(Z)V

    .line 78
    invoke-virtual {p0, v2}, Landroidx/compose/ui/node/u0;->L3(Z)V

    .line 81
    invoke-virtual {p0}, Landroidx/compose/ui/node/u0;->C3()V

    .line 84
    const/4 v2, 0x0

    .line 85
    invoke-virtual {v0, v2}, Landroidx/compose/ui/node/u0;->W3(Z)V

    .line 88
    invoke-virtual {p0, v2}, Landroidx/compose/ui/node/u0;->L3(Z)V

    .line 91
    instance-of p0, p1, Landroidx/compose/ui/layout/u;

    .line 93
    if-eqz p0, :cond_4

    .line 95
    invoke-virtual {v0}, Landroidx/compose/ui/node/u0;->L2()J

    .line 98
    move-result-wide p0

    .line 99
    const-wide v2, 0xffffffffL

    .line 104
    and-long/2addr p0, v2

    .line 105
    long-to-int p0, p0

    .line 106
    add-int/2addr v1, p0

    .line 107
    return v1

    .line 108
    :cond_4
    invoke-virtual {v0}, Landroidx/compose/ui/node/u0;->L2()J

    .line 111
    move-result-wide p0

    .line 112
    const/16 v0, 0x20

    .line 114
    shr-long/2addr p0, v0

    .line 115
    long-to-int p0, p0

    .line 116
    add-int/2addr v1, p0

    .line 117
    return v1
.end method

.class final Landroidx/compose/material/q3$a;
.super Ljava/lang/Object;
.source "BottomNavigation.kt"

# interfaces
.implements Landroidx/compose/ui/layout/f1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material/q3;->o(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;FLandroidx/compose/runtime/h0;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nBottomNavigation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BottomNavigation.kt\nandroidx/compose/material/BottomNavigationKt$BottomNavigationItemBaselineLayout$2$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,445:1\n563#2,2:446\n34#2,6:448\n565#2:454\n563#2,2:455\n34#2,6:457\n565#2:463\n*S KotlinDebug\n*F\n+ 1 BottomNavigation.kt\nandroidx/compose/material/BottomNavigationKt$BottomNavigationItemBaselineLayout$2$1\n*L\n325#1:446,2\n325#1:448,6\n325#1:454\n330#1:455,2\n330#1:457,6\n330#1:463\n*E\n"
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
        "SMAP\nBottomNavigation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BottomNavigation.kt\nandroidx/compose/material/BottomNavigationKt$BottomNavigationItemBaselineLayout$2$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,445:1\n563#2,2:446\n34#2,6:448\n565#2:454\n563#2,2:455\n34#2,6:457\n565#2:463\n*S KotlinDebug\n*F\n+ 1 BottomNavigation.kt\nandroidx/compose/material/BottomNavigationKt$BottomNavigationItemBaselineLayout$2$1\n*L\n325#1:446,2\n325#1:448,6\n325#1:454\n330#1:455,2\n330#1:457,6\n330#1:463\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic b:F


# direct methods
.method constructor <init>(Lkotlin/jvm/functions/Function2;F)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;F)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material/q3$a;->a:Lkotlin/jvm/functions/Function2;

    .line 3
    iput p2, p0, Landroidx/compose/material/q3$a;->b:F

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public final a(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;
    .locals 10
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
    move-object v1, p2

    .line 2
    check-cast v1, Ljava/util/Collection;

    .line 4
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 7
    move-result v1

    .line 8
    const/4 v2, 0x0

    .line 9
    move v5, v2

    .line 10
    :goto_0
    const-string v6, "Collection contains no element matching the predicate."

    .line 12
    if-ge v5, v1, :cond_5

    .line 14
    invoke-interface {p2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 17
    move-result-object v7

    .line 18
    check-cast v7, Landroidx/compose/ui/layout/e1;

    .line 20
    invoke-static {v7}, Landroidx/compose/ui/layout/n0;->a(Landroidx/compose/ui/layout/e1;)Ljava/lang/Object;

    .line 23
    move-result-object v8

    .line 24
    const-string v9, "icon"

    .line 26
    invoke-static {v8, v9}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    move-result v8

    .line 30
    if-eqz v8, :cond_4

    .line 32
    invoke-interface {v7, p3, p4}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 35
    move-result-object v8

    .line 36
    iget-object v1, p0, Landroidx/compose/material/q3$a;->a:Lkotlin/jvm/functions/Function2;

    .line 38
    if-eqz v1, :cond_2

    .line 40
    move-object v1, p2

    .line 41
    check-cast v1, Ljava/util/Collection;

    .line 43
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 46
    move-result v1

    .line 47
    :goto_1
    if-ge v2, v1, :cond_1

    .line 49
    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 52
    move-result-object v5

    .line 53
    move-object v9, v5

    .line 54
    check-cast v9, Landroidx/compose/ui/layout/e1;

    .line 56
    invoke-static {v9}, Landroidx/compose/ui/layout/n0;->a(Landroidx/compose/ui/layout/e1;)Ljava/lang/Object;

    .line 59
    move-result-object v5

    .line 60
    const-string v7, "label"

    .line 62
    invoke-static {v5, v7}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 65
    move-result v5

    .line 66
    if-eqz v5, :cond_0

    .line 68
    const/4 v4, 0x0

    .line 69
    const/4 v5, 0x0

    .line 70
    const/4 v2, 0x0

    .line 71
    const/4 v3, 0x0

    .line 72
    const/16 v6, 0xb

    .line 74
    const/4 v7, 0x0

    .line 75
    move-wide v0, p3

    .line 76
    invoke-static/range {v0 .. v7}, Landroidx/compose/ui/unit/c;->d(JIIIIILjava/lang/Object;)J

    .line 79
    move-result-wide v2

    .line 80
    invoke-interface {v9, v2, v3}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 83
    move-result-object v0

    .line 84
    :goto_2
    move-object v1, v0

    .line 85
    goto :goto_3

    .line 86
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 88
    goto :goto_1

    .line 89
    :cond_1
    invoke-static {v6}, Landroidx/compose/material/s2;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 92
    move-result-object v0

    .line 93
    throw v0

    .line 94
    :cond_2
    const/4 v0, 0x0

    .line 95
    goto :goto_2

    .line 96
    :goto_3
    iget-object v0, p0, Landroidx/compose/material/q3$a;->a:Lkotlin/jvm/functions/Function2;

    .line 98
    if-nez v0, :cond_3

    .line 100
    invoke-static {p1, v8, p3, p4}, Landroidx/compose/material/q3;->A(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;J)Landroidx/compose/ui/layout/g1;

    .line 103
    move-result-object v0

    .line 104
    return-object v0

    .line 105
    :cond_3
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 108
    iget v5, p0, Landroidx/compose/material/q3$a;->b:F

    .line 110
    move-object v0, p1

    .line 111
    move-wide v3, p3

    .line 112
    move-object v2, v8

    .line 113
    invoke-static/range {v0 .. v5}, Landroidx/compose/material/q3;->B(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;JF)Landroidx/compose/ui/layout/g1;

    .line 116
    move-result-object v0

    .line 117
    return-object v0

    .line 118
    :cond_4
    add-int/lit8 v5, v5, 0x1

    .line 120
    goto :goto_0

    .line 121
    :cond_5
    invoke-static {v6}, Landroidx/compose/material/s2;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 124
    move-result-object v0

    .line 125
    throw v0
.end method

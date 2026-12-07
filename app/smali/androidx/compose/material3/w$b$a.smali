.class final Landroidx/compose/material3/w$b$a;
.super Ljava/lang/Object;
.source "AppBarColumn.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/w$b;->e(Landroidx/compose/runtime/h0;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function3<",
        "Landroidx/compose/foundation/layout/s0;",
        "Landroidx/compose/runtime/h0;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAppBarColumn.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBarColumn.kt\nandroidx/compose/material3/AppBarColumnKt$AppBarColumn$2$1$2\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,98:1\n34#2,6:99\n*S KotlinDebug\n*F\n+ 1 AppBarColumn.kt\nandroidx/compose/material3/AppBarColumnKt$AppBarColumn$2$1$2\n*L\n83#1:99,6\n*E\n"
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
        "SMAP\nAppBarColumn.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBarColumn.kt\nandroidx/compose/material3/AppBarColumnKt$AppBarColumn$2$1$2\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,98:1\n34#2,6:99\n*S KotlinDebug\n*F\n+ 1 AppBarColumn.kt\nandroidx/compose/material3/AppBarColumnKt$AppBarColumn$2$1$2\n*L\n83#1:99,6\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/material3/r1;

.field final synthetic b:Landroidx/compose/runtime/d9;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/d9<",
            "Landroidx/compose/material3/z;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic c:Landroidx/compose/material3/q1;


# direct methods
.method constructor <init>(Landroidx/compose/material3/r1;Landroidx/compose/runtime/d9;Landroidx/compose/material3/q1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/r1;",
            "Landroidx/compose/runtime/d9<",
            "Landroidx/compose/material3/z;",
            ">;",
            "Landroidx/compose/material3/q1;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/w$b$a;->a:Landroidx/compose/material3/r1;

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/w$b$a;->b:Landroidx/compose/runtime/d9;

    .line 5
    iput-object p3, p0, Landroidx/compose/material3/w$b$a;->c:Landroidx/compose/material3/q1;

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/foundation/layout/s0;Landroidx/compose/runtime/h0;I)V
    .locals 4
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    and-int/lit8 p1, p3, 0x11

    .line 3
    const/16 v0, 0x10

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eq p1, v0, :cond_0

    .line 8
    const/4 p1, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move p1, v1

    .line 11
    :goto_0
    and-int/lit8 v0, p3, 0x1

    .line 13
    invoke-interface {p2, p1, v0}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_4

    .line 19
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_1

    .line 25
    const-string p1, "androidx.compose.material3.AppBarColumn.<anonymous>.<anonymous>.<anonymous> (AppBarColumn.kt:77)"

    .line 27
    const v0, 0x29f1aca3

    .line 30
    const/4 v2, -0x1

    .line 31
    invoke-static {v0, p3, v2, p1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 34
    :cond_1
    iget-object p1, p0, Landroidx/compose/material3/w$b$a;->b:Landroidx/compose/runtime/d9;

    .line 36
    invoke-interface {p1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 39
    move-result-object p1

    .line 40
    check-cast p1, Landroidx/compose/material3/z;

    .line 42
    invoke-virtual {p1}, Landroidx/compose/material3/z;->d()Ljava/util/List;

    .line 45
    move-result-object p1

    .line 46
    iget-object p3, p0, Landroidx/compose/material3/w$b$a;->a:Landroidx/compose/material3/r1;

    .line 48
    invoke-interface {p3}, Landroidx/compose/material3/r1;->d()I

    .line 51
    move-result p3

    .line 52
    iget-object v0, p0, Landroidx/compose/material3/w$b$a;->a:Landroidx/compose/material3/r1;

    .line 54
    invoke-interface {v0}, Landroidx/compose/material3/r1;->a()I

    .line 57
    move-result v0

    .line 58
    invoke-interface {p1, p3, v0}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 61
    move-result-object p1

    .line 62
    iget-object p3, p0, Landroidx/compose/material3/w$b$a;->c:Landroidx/compose/material3/q1;

    .line 64
    move-object v0, p1

    .line 65
    check-cast v0, Ljava/util/Collection;

    .line 67
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 70
    move-result v0

    .line 71
    :goto_1
    if-ge v1, v0, :cond_2

    .line 73
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 76
    move-result-object v2

    .line 77
    check-cast v2, Landroidx/compose/material3/c0;

    .line 79
    const/4 v3, 0x6

    .line 80
    invoke-interface {v2, p3, p2, v3}, Landroidx/compose/material3/c0;->a(Landroidx/compose/material3/q1;Landroidx/compose/runtime/h0;I)V

    .line 83
    add-int/lit8 v1, v1, 0x1

    .line 85
    goto :goto_1

    .line 86
    :cond_2
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 89
    move-result p1

    .line 90
    if-eqz p1, :cond_3

    .line 92
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 95
    :cond_3
    return-void

    .line 96
    :cond_4
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->E()V

    .line 99
    return-void
.end method

.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/foundation/layout/s0;

    .line 3
    check-cast p2, Landroidx/compose/runtime/h0;

    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 10
    move-result p3

    .line 11
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/material3/w$b$a;->d(Landroidx/compose/foundation/layout/s0;Landroidx/compose/runtime/h0;I)V

    .line 14
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    return-object p1
.end method

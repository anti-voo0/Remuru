.class final Landroidx/navigation/compose/e1$d;
.super Ljava/lang/Object;
.source "NavHost.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function4;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/navigation/compose/e1;->G(Landroidx/navigation/t2;Landroidx/navigation/g2;Landroidx/compose/ui/g0;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function4<",
        "Landroidx/compose/animation/k;",
        "Landroidx/navigation/p0;",
        "Landroidx/compose/runtime/h0;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nNavHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavHost.kt\nandroidx/navigation/compose/NavHostKt$NavHost$32\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,786:1\n543#2,6:787\n*S KotlinDebug\n*F\n+ 1 NavHost.kt\nandroidx/navigation/compose/NavHostKt$NavHost$32\n*L\n706#1:787,6\n*E\n"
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
        "SMAP\nNavHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavHost.kt\nandroidx/navigation/compose/NavHostKt$NavHost$32\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,786:1\n543#2,6:787\n*S KotlinDebug\n*F\n+ 1 NavHost.kt\nandroidx/navigation/compose/NavHostKt$NavHost$32\n*L\n706#1:787,6\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/animation/core/l2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/l2<",
            "Landroidx/navigation/p0;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic b:Landroidx/navigation/p0;

.field final synthetic c:Landroidx/compose/runtime/saveable/n;

.field final synthetic d:Landroidx/compose/runtime/e5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/e5<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic e:Landroidx/compose/runtime/d9;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/d9<",
            "Ljava/util/List<",
            "Landroidx/navigation/p0;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/compose/animation/core/l2;Landroidx/navigation/p0;Landroidx/compose/runtime/saveable/n;Landroidx/compose/runtime/e5;Landroidx/compose/runtime/d9;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/l2<",
            "Landroidx/navigation/p0;",
            ">;",
            "Landroidx/navigation/p0;",
            "Landroidx/compose/runtime/saveable/n;",
            "Landroidx/compose/runtime/e5<",
            "Ljava/lang/Boolean;",
            ">;",
            "Landroidx/compose/runtime/d9<",
            "+",
            "Ljava/util/List<",
            "Landroidx/navigation/p0;",
            ">;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/navigation/compose/e1$d;->a:Landroidx/compose/animation/core/l2;

    .line 3
    iput-object p2, p0, Landroidx/navigation/compose/e1$d;->b:Landroidx/navigation/p0;

    .line 5
    iput-object p3, p0, Landroidx/navigation/compose/e1$d;->c:Landroidx/compose/runtime/saveable/n;

    .line 7
    iput-object p4, p0, Landroidx/navigation/compose/e1$d;->d:Landroidx/compose/runtime/e5;

    .line 9
    iput-object p5, p0, Landroidx/navigation/compose/e1$d;->e:Landroidx/compose/runtime/d9;

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    return-void
.end method


# virtual methods
.method public bridge synthetic H(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/animation/k;

    .line 3
    check-cast p2, Landroidx/navigation/p0;

    .line 5
    check-cast p3, Landroidx/compose/runtime/h0;

    .line 7
    check-cast p4, Ljava/lang/Number;

    .line 9
    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    .line 12
    move-result p4

    .line 13
    invoke-virtual {p0, p1, p2, p3, p4}, Landroidx/navigation/compose/e1$d;->d(Landroidx/compose/animation/k;Landroidx/navigation/p0;Landroidx/compose/runtime/h0;I)V

    .line 16
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    return-object p1
.end method

.method public final d(Landroidx/compose/animation/k;Landroidx/navigation/p0;Landroidx/compose/runtime/h0;I)V
    .locals 3
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const-string v0, "androidx.navigation.compose.NavHost.<anonymous> (NavHost.kt:697)"

    .line 9
    const v1, 0x30ebd9dc

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p4, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    iget-object p4, p0, Landroidx/navigation/compose/e1$d;->a:Landroidx/compose/animation/core/l2;

    .line 18
    invoke-virtual {p4}, Landroidx/compose/animation/core/l2;->a()Ljava/lang/Object;

    .line 21
    move-result-object p4

    .line 22
    iget-object v0, p0, Landroidx/navigation/compose/e1$d;->b:Landroidx/navigation/p0;

    .line 24
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 27
    move-result p4

    .line 28
    iget-object v0, p0, Landroidx/navigation/compose/e1$d;->d:Landroidx/compose/runtime/e5;

    .line 30
    invoke-static {v0}, Landroidx/navigation/compose/e1;->A0(Landroidx/compose/runtime/e5;)Z

    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_4

    .line 36
    if-eqz p4, :cond_1

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    iget-object p4, p0, Landroidx/navigation/compose/e1$d;->e:Landroidx/compose/runtime/d9;

    .line 41
    invoke-interface {p4}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 44
    move-result-object p4

    .line 45
    check-cast p4, Ljava/util/List;

    .line 47
    invoke-interface {p4}, Ljava/util/List;->size()I

    .line 50
    move-result v0

    .line 51
    invoke-interface {p4, v0}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 54
    move-result-object p4

    .line 55
    :cond_2
    invoke-interface {p4}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_3

    .line 61
    invoke-interface {p4}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 64
    move-result-object v0

    .line 65
    move-object v1, v0

    .line 66
    check-cast v1, Landroidx/navigation/p0;

    .line 68
    invoke-static {p2, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 71
    move-result v1

    .line 72
    if-eqz v1, :cond_2

    .line 74
    goto :goto_0

    .line 75
    :cond_3
    const/4 v0, 0x0

    .line 76
    :goto_0
    move-object p2, v0

    .line 77
    check-cast p2, Landroidx/navigation/p0;

    .line 79
    :cond_4
    :goto_1
    if-nez p2, :cond_5

    .line 81
    const p1, 0x650602c

    .line 84
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 87
    :goto_2
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->J()V

    .line 90
    goto :goto_3

    .line 91
    :cond_5
    const p4, -0x5aa2918b

    .line 94
    invoke-interface {p3, p4}, Landroidx/compose/runtime/h0;->N(I)V

    .line 97
    iget-object p4, p0, Landroidx/navigation/compose/e1$d;->c:Landroidx/compose/runtime/saveable/n;

    .line 99
    new-instance v0, Landroidx/navigation/compose/e1$d$a;

    .line 101
    invoke-direct {v0, p2, p1}, Landroidx/navigation/compose/e1$d$a;-><init>(Landroidx/navigation/p0;Landroidx/compose/animation/k;)V

    .line 104
    const p1, -0x4b4ff5b3

    .line 107
    const/4 v1, 0x1

    .line 108
    const/16 v2, 0x36

    .line 110
    invoke-static {p1, v1, v0, p3, v2}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 113
    move-result-object p1

    .line 114
    const/16 v0, 0x180

    .line 116
    invoke-static {p2, p4, p1, p3, v0}, Landroidx/navigation/compose/s;->d(Landroidx/navigation/p0;Landroidx/compose/runtime/saveable/n;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 119
    goto :goto_2

    .line 120
    :goto_3
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 123
    move-result p1

    .line 124
    if-eqz p1, :cond_6

    .line 126
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 129
    :cond_6
    return-void
.end method

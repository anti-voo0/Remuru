.class final Landroidx/fragment/app/f$g$b$a;
.super Lkotlin/jvm/internal/Lambda;
.source "DefaultSpecialEffectsController.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/fragment/app/f$g$b;->d()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function0<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nDefaultSpecialEffectsController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultSpecialEffectsController.kt\nandroidx/fragment/app/DefaultSpecialEffectsController$TransitionEffect$onStart$4$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1176:1\n1726#2,3:1177\n1855#2,2:1180\n1855#2,2:1182\n*S KotlinDebug\n*F\n+ 1 DefaultSpecialEffectsController.kt\nandroidx/fragment/app/DefaultSpecialEffectsController$TransitionEffect$onStart$4$1\n*L\n806#1:1177,3\n811#1:1180,2\n836#1:1182,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "",
        "h",
        "()V"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nDefaultSpecialEffectsController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultSpecialEffectsController.kt\nandroidx/fragment/app/DefaultSpecialEffectsController$TransitionEffect$onStart$4$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1176:1\n1726#2,3:1177\n1855#2,2:1180\n1855#2,2:1182\n*S KotlinDebug\n*F\n+ 1 DefaultSpecialEffectsController.kt\nandroidx/fragment/app/DefaultSpecialEffectsController$TransitionEffect$onStart$4$1\n*L\n806#1:1177,3\n811#1:1180,2\n836#1:1182,2\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/fragment/app/f$g;

.field final synthetic c:Ljava/lang/Object;

.field final synthetic d:Landroid/view/ViewGroup;


# direct methods
.method constructor <init>(Landroidx/fragment/app/f$g;Ljava/lang/Object;Landroid/view/ViewGroup;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/fragment/app/f$g$b$a;->b:Landroidx/fragment/app/f$g;

    .line 3
    iput-object p2, p0, Landroidx/fragment/app/f$g$b$a;->c:Ljava/lang/Object;

    .line 5
    iput-object p3, p0, Landroidx/fragment/app/f$g$b$a;->d:Landroid/view/ViewGroup;

    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 11
    return-void
.end method

.method public static synthetic d(Landroidx/fragment/app/f$g;Landroid/view/ViewGroup;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/fragment/app/f$g$b$a;->i(Landroidx/fragment/app/f$g;Landroid/view/ViewGroup;)V

    .line 4
    return-void
.end method

.method public static synthetic e(Landroidx/fragment/app/f$g;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/fragment/app/f$g$b$a;->j(Landroidx/fragment/app/f$g;)V

    .line 4
    return-void
.end method

.method private static final i(Landroidx/fragment/app/f$g;Landroid/view/ViewGroup;)V
    .locals 2

    .prologue
    .line 1
    const-string v0, "this$0"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "$container"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-virtual {p0}, Landroidx/fragment/app/f$g;->F()Ljava/util/List;

    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Ljava/lang/Iterable;

    .line 17
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 20
    move-result-object p0

    .line 21
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 27
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Landroidx/fragment/app/f$h;

    .line 33
    invoke-virtual {v0}, Landroidx/fragment/app/f$f;->a()Landroidx/fragment/app/i1$d;

    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0}, Landroidx/fragment/app/i1$d;->h()Landroidx/fragment/app/Fragment;

    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {v1}, Landroidx/fragment/app/Fragment;->getView()Landroid/view/View;

    .line 44
    move-result-object v1

    .line 45
    if-eqz v1, :cond_0

    .line 47
    invoke-virtual {v0}, Landroidx/fragment/app/i1$d;->g()Landroidx/fragment/app/i1$d$b;

    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {v0, v1, p1}, Landroidx/fragment/app/i1$d$b;->b(Landroid/view/View;Landroid/view/ViewGroup;)V

    .line 54
    goto :goto_0

    .line 55
    :cond_1
    return-void
.end method

.method private static final j(Landroidx/fragment/app/f$g;)V
    .locals 2

    .prologue
    .line 1
    const-string v0, "this$0"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const/4 v0, 0x2

    .line 7
    invoke-static {v0}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 10
    invoke-virtual {p0}, Landroidx/fragment/app/f$g;->F()Ljava/util/List;

    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Ljava/lang/Iterable;

    .line 16
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 19
    move-result-object v0

    .line 20
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_0

    .line 26
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    move-result-object v1

    .line 30
    check-cast v1, Landroidx/fragment/app/f$h;

    .line 32
    invoke-virtual {v1}, Landroidx/fragment/app/f$f;->a()Landroidx/fragment/app/i1$d;

    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {v1, p0}, Landroidx/fragment/app/i1$d;->e(Landroidx/fragment/app/i1$b;)V

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    return-void
.end method


# virtual methods
.method public final h()V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/f$g$b$a;->b:Landroidx/fragment/app/f$g;

    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/f$g;->F()Ljava/util/List;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Iterable;

    .line 9
    instance-of v1, v0, Ljava/util/Collection;

    .line 11
    const/4 v2, 0x2

    .line 12
    if-eqz v1, :cond_0

    .line 14
    move-object v1, v0

    .line 15
    check-cast v1, Ljava/util/Collection;

    .line 17
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 27
    move-result-object v0

    .line 28
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_2

    .line 34
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 37
    move-result-object v1

    .line 38
    check-cast v1, Landroidx/fragment/app/f$h;

    .line 40
    invoke-virtual {v1}, Landroidx/fragment/app/f$f;->a()Landroidx/fragment/app/i1$d;

    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v1}, Landroidx/fragment/app/i1$d;->m()Z

    .line 47
    move-result v1

    .line 48
    if-nez v1, :cond_1

    .line 50
    invoke-static {v2}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 53
    new-instance v0, Landroidx/core/os/f;

    .line 55
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 58
    iget-object v1, p0, Landroidx/fragment/app/f$g$b$a;->b:Landroidx/fragment/app/f$g;

    .line 60
    invoke-virtual {v1}, Landroidx/fragment/app/f$g;->E()Landroidx/fragment/app/a1;

    .line 63
    move-result-object v1

    .line 64
    iget-object v2, p0, Landroidx/fragment/app/f$g$b$a;->b:Landroidx/fragment/app/f$g;

    .line 66
    invoke-virtual {v2}, Landroidx/fragment/app/f$g;->F()Ljava/util/List;

    .line 69
    move-result-object v2

    .line 70
    const/4 v3, 0x0

    .line 71
    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 74
    move-result-object v2

    .line 75
    check-cast v2, Landroidx/fragment/app/f$h;

    .line 77
    invoke-virtual {v2}, Landroidx/fragment/app/f$f;->a()Landroidx/fragment/app/i1$d;

    .line 80
    move-result-object v2

    .line 81
    invoke-virtual {v2}, Landroidx/fragment/app/i1$d;->h()Landroidx/fragment/app/Fragment;

    .line 84
    move-result-object v2

    .line 85
    iget-object v3, p0, Landroidx/fragment/app/f$g$b$a;->c:Ljava/lang/Object;

    .line 87
    iget-object v4, p0, Landroidx/fragment/app/f$g$b$a;->b:Landroidx/fragment/app/f$g;

    .line 89
    new-instance v5, Landroidx/fragment/app/n;

    .line 91
    invoke-direct {v5, v4}, Landroidx/fragment/app/n;-><init>(Landroidx/fragment/app/f$g;)V

    .line 94
    invoke-virtual {v1, v2, v3, v0, v5}, Landroidx/fragment/app/a1;->y(Landroidx/fragment/app/Fragment;Ljava/lang/Object;Landroidx/core/os/f;Ljava/lang/Runnable;)V

    .line 97
    invoke-virtual {v0}, Landroidx/core/os/f;->a()V

    .line 100
    return-void

    .line 101
    :cond_2
    :goto_0
    invoke-static {v2}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 104
    iget-object v0, p0, Landroidx/fragment/app/f$g$b$a;->b:Landroidx/fragment/app/f$g;

    .line 106
    invoke-virtual {v0}, Landroidx/fragment/app/f$g;->E()Landroidx/fragment/app/a1;

    .line 109
    move-result-object v0

    .line 110
    iget-object v1, p0, Landroidx/fragment/app/f$g$b$a;->b:Landroidx/fragment/app/f$g;

    .line 112
    invoke-virtual {v1}, Landroidx/fragment/app/f$g;->s()Ljava/lang/Object;

    .line 115
    move-result-object v1

    .line 116
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 119
    iget-object v2, p0, Landroidx/fragment/app/f$g$b$a;->b:Landroidx/fragment/app/f$g;

    .line 121
    iget-object v3, p0, Landroidx/fragment/app/f$g$b$a;->d:Landroid/view/ViewGroup;

    .line 123
    new-instance v4, Landroidx/fragment/app/m;

    .line 125
    invoke-direct {v4, v2, v3}, Landroidx/fragment/app/m;-><init>(Landroidx/fragment/app/f$g;Landroid/view/ViewGroup;)V

    .line 128
    invoke-virtual {v0, v1, v4}, Landroidx/fragment/app/a1;->d(Ljava/lang/Object;Ljava/lang/Runnable;)V

    .line 131
    return-void
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/f$g$b$a;->h()V

    .line 4
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object v0
.end method

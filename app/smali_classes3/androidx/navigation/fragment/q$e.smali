.class public final Landroidx/navigation/fragment/q$e;
.super Ljava/lang/Object;
.source "FragmentNavigator.kt"

# interfaces
.implements Landroidx/fragment/app/FragmentManager$p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/navigation/fragment/q;->j(Landroidx/navigation/y3;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nFragmentNavigator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentNavigator.kt\nandroidx/navigation/fragment/FragmentNavigator$onAttach$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,712:1\n543#2,6:713\n543#2,6:720\n295#2,2:726\n1#3:719\n*S KotlinDebug\n*F\n+ 1 FragmentNavigator.kt\nandroidx/navigation/fragment/FragmentNavigator$onAttach$2\n*L\n174#1:713,6\n188#1:720,6\n195#1:726,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0005*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\n\u00a8\u0006\u000c"
    }
    d2 = {
        "androidx/navigation/fragment/q$e",
        "Landroidx/fragment/app/FragmentManager$p;",
        "",
        "c",
        "()V",
        "Landroidx/fragment/app/Fragment;",
        "fragment",
        "",
        "pop",
        "a",
        "(Landroidx/fragment/app/Fragment;Z)V",
        "e",
        "navigation-fragment_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nFragmentNavigator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentNavigator.kt\nandroidx/navigation/fragment/FragmentNavigator$onAttach$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,712:1\n543#2,6:713\n543#2,6:720\n295#2,2:726\n1#3:719\n*S KotlinDebug\n*F\n+ 1 FragmentNavigator.kt\nandroidx/navigation/fragment/FragmentNavigator$onAttach$2\n*L\n174#1:713,6\n188#1:720,6\n195#1:726,2\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/navigation/y3;

.field final synthetic b:Landroidx/navigation/fragment/q;


# direct methods
.method constructor <init>(Landroidx/navigation/y3;Landroidx/navigation/fragment/q;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/navigation/fragment/q$e;->a:Landroidx/navigation/y3;

    .line 3
    iput-object p2, p0, Landroidx/navigation/fragment/q$e;->b:Landroidx/navigation/fragment/q;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public a(Landroidx/fragment/app/Fragment;Z)V
    .locals 3

    .prologue
    .line 1
    const-string v0, "fragment"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    if-eqz p2, :cond_3

    .line 8
    iget-object p2, p0, Landroidx/navigation/fragment/q$e;->a:Landroidx/navigation/y3;

    .line 10
    invoke-virtual {p2}, Landroidx/navigation/y3;->c()Lkotlinx/coroutines/flow/x0;

    .line 13
    move-result-object p2

    .line 14
    invoke-interface {p2}, Lkotlinx/coroutines/flow/x0;->getValue()Ljava/lang/Object;

    .line 17
    move-result-object p2

    .line 18
    check-cast p2, Ljava/util/List;

    .line 20
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 23
    move-result v0

    .line 24
    invoke-interface {p2, v0}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 27
    move-result-object p2

    .line 28
    :cond_0
    invoke-interface {p2}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_1

    .line 34
    invoke-interface {p2}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 37
    move-result-object v0

    .line 38
    move-object v1, v0

    .line 39
    check-cast v1, Landroidx/navigation/p0;

    .line 41
    invoke-virtual {v1}, Landroidx/navigation/p0;->h()Ljava/lang/String;

    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getTag()Ljava/lang/String;

    .line 48
    move-result-object v2

    .line 49
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 52
    move-result v1

    .line 53
    if-eqz v1, :cond_0

    .line 55
    goto :goto_0

    .line 56
    :cond_1
    const/4 v0, 0x0

    .line 57
    :goto_0
    check-cast v0, Landroidx/navigation/p0;

    .line 59
    iget-object p2, p0, Landroidx/navigation/fragment/q$e;->b:Landroidx/navigation/fragment/q;

    .line 61
    const/4 v1, 0x2

    .line 62
    invoke-static {p2, v1}, Landroidx/navigation/fragment/q;->z(Landroidx/navigation/fragment/q;I)Z

    .line 65
    move-result p2

    .line 66
    if-eqz p2, :cond_2

    .line 68
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->toString()Ljava/lang/String;

    .line 71
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 74
    :cond_2
    if-eqz v0, :cond_3

    .line 76
    iget-object p1, p0, Landroidx/navigation/fragment/q$e;->a:Landroidx/navigation/y3;

    .line 78
    invoke-virtual {p1, v0}, Landroidx/navigation/y3;->k(Landroidx/navigation/p0;)V

    .line 81
    :cond_3
    return-void
.end method

.method public c()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public e(Landroidx/fragment/app/Fragment;Z)V
    .locals 9

    .prologue
    .line 1
    const-string v0, "fragment"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/navigation/fragment/q$e;->a:Landroidx/navigation/y3;

    .line 8
    invoke-virtual {v0}, Landroidx/navigation/y3;->c()Lkotlinx/coroutines/flow/x0;

    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0}, Lkotlinx/coroutines/flow/x0;->getValue()Ljava/lang/Object;

    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/util/Collection;

    .line 18
    iget-object v1, p0, Landroidx/navigation/fragment/q$e;->a:Landroidx/navigation/y3;

    .line 20
    invoke-virtual {v1}, Landroidx/navigation/y3;->d()Lkotlinx/coroutines/flow/x0;

    .line 23
    move-result-object v1

    .line 24
    invoke-interface {v1}, Lkotlinx/coroutines/flow/x0;->getValue()Ljava/lang/Object;

    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Ljava/lang/Iterable;

    .line 30
    invoke-static {v0, v1}, Lkotlin/collections/CollectionsKt;->I4(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;

    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Ljava/util/ArrayList;

    .line 36
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 39
    move-result v1

    .line 40
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->listIterator(I)Ljava/util/ListIterator;

    .line 43
    move-result-object v0

    .line 44
    :cond_0
    invoke-interface {v0}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 47
    move-result v1

    .line 48
    const/4 v2, 0x0

    .line 49
    if-eqz v1, :cond_1

    .line 51
    invoke-interface {v0}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 54
    move-result-object v1

    .line 55
    move-object v3, v1

    .line 56
    check-cast v3, Landroidx/navigation/p0;

    .line 58
    invoke-virtual {v3}, Landroidx/navigation/p0;->h()Ljava/lang/String;

    .line 61
    move-result-object v3

    .line 62
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getTag()Ljava/lang/String;

    .line 65
    move-result-object v4

    .line 66
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 69
    move-result v3

    .line 70
    if-eqz v3, :cond_0

    .line 72
    goto :goto_0

    .line 73
    :cond_1
    move-object v1, v2

    .line 74
    :goto_0
    check-cast v1, Landroidx/navigation/p0;

    .line 76
    const/4 v0, 0x1

    .line 77
    const/4 v3, 0x0

    .line 78
    if-eqz p2, :cond_2

    .line 80
    iget-object v4, p0, Landroidx/navigation/fragment/q$e;->b:Landroidx/navigation/fragment/q;

    .line 82
    invoke-virtual {v4}, Landroidx/navigation/fragment/q;->O()Ljava/util/List;

    .line 85
    move-result-object v4

    .line 86
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    .line 89
    move-result v4

    .line 90
    if-eqz v4, :cond_2

    .line 92
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->isRemoving()Z

    .line 95
    move-result v4

    .line 96
    if-eqz v4, :cond_2

    .line 98
    move v4, v0

    .line 99
    goto :goto_1

    .line 100
    :cond_2
    move v4, v3

    .line 101
    :goto_1
    iget-object v5, p0, Landroidx/navigation/fragment/q$e;->b:Landroidx/navigation/fragment/q;

    .line 103
    invoke-virtual {v5}, Landroidx/navigation/fragment/q;->O()Ljava/util/List;

    .line 106
    move-result-object v5

    .line 107
    check-cast v5, Ljava/lang/Iterable;

    .line 109
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 112
    move-result-object v5

    .line 113
    :cond_3
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 116
    move-result v6

    .line 117
    if-eqz v6, :cond_4

    .line 119
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 122
    move-result-object v6

    .line 123
    move-object v7, v6

    .line 124
    check-cast v7, Lkotlin/Pair;

    .line 126
    invoke-virtual {v7}, Lkotlin/Pair;->e()Ljava/lang/Object;

    .line 129
    move-result-object v7

    .line 130
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getTag()Ljava/lang/String;

    .line 133
    move-result-object v8

    .line 134
    invoke-static {v7, v8}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 137
    move-result v7

    .line 138
    if-eqz v7, :cond_3

    .line 140
    move-object v2, v6

    .line 141
    :cond_4
    check-cast v2, Lkotlin/Pair;

    .line 143
    if-eqz v2, :cond_5

    .line 145
    iget-object v5, p0, Landroidx/navigation/fragment/q$e;->b:Landroidx/navigation/fragment/q;

    .line 147
    invoke-virtual {v5}, Landroidx/navigation/fragment/q;->O()Ljava/util/List;

    .line 150
    move-result-object v5

    .line 151
    invoke-interface {v5, v2}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 154
    :cond_5
    const/4 v5, 0x2

    .line 155
    if-nez v4, :cond_6

    .line 157
    iget-object v6, p0, Landroidx/navigation/fragment/q$e;->b:Landroidx/navigation/fragment/q;

    .line 159
    invoke-static {v6, v5}, Landroidx/navigation/fragment/q;->z(Landroidx/navigation/fragment/q;I)Z

    .line 162
    move-result v6

    .line 163
    if-eqz v6, :cond_6

    .line 165
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->toString()Ljava/lang/String;

    .line 168
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 171
    :cond_6
    if-eqz v2, :cond_7

    .line 173
    invoke-virtual {v2}, Lkotlin/Pair;->f()Ljava/lang/Object;

    .line 176
    move-result-object v2

    .line 177
    check-cast v2, Ljava/lang/Boolean;

    .line 179
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 182
    move-result v2

    .line 183
    if-ne v2, v0, :cond_7

    .line 185
    goto :goto_2

    .line 186
    :cond_7
    move v0, v3

    .line 187
    :goto_2
    if-nez p2, :cond_9

    .line 189
    if-nez v0, :cond_9

    .line 191
    if-eqz v1, :cond_8

    .line 193
    goto :goto_3

    .line 194
    :cond_8
    const-string p2, "The fragment "

    .line 196
    const-string v0, " is unknown to the FragmentNavigator. Please use the navigate() function to add fragments to the FragmentNavigator managed FragmentManager."

    .line 198
    invoke-static {p2, p1, v0}, Landroidx/fragment/app/q;->a(Ljava/lang/String;Landroidx/fragment/app/Fragment;Ljava/lang/String;)Ljava/lang/String;

    .line 201
    move-result-object p1

    .line 202
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 204
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 207
    move-result-object p1

    .line 208
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 211
    throw p2

    .line 212
    :cond_9
    :goto_3
    if-eqz v1, :cond_b

    .line 214
    iget-object p2, p0, Landroidx/navigation/fragment/q$e;->b:Landroidx/navigation/fragment/q;

    .line 216
    iget-object v0, p0, Landroidx/navigation/fragment/q$e;->a:Landroidx/navigation/y3;

    .line 218
    invoke-virtual {p2, p1, v1, v0}, Landroidx/navigation/fragment/q;->F(Landroidx/fragment/app/Fragment;Landroidx/navigation/p0;Landroidx/navigation/y3;)V

    .line 221
    if-eqz v4, :cond_b

    .line 223
    iget-object p2, p0, Landroidx/navigation/fragment/q$e;->b:Landroidx/navigation/fragment/q;

    .line 225
    invoke-static {p2, v5}, Landroidx/navigation/fragment/q;->z(Landroidx/navigation/fragment/q;I)Z

    .line 228
    move-result p2

    .line 229
    if-eqz p2, :cond_a

    .line 231
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->toString()Ljava/lang/String;

    .line 234
    invoke-virtual {v1}, Landroidx/navigation/p0;->toString()Ljava/lang/String;

    .line 237
    :cond_a
    iget-object p1, p0, Landroidx/navigation/fragment/q$e;->a:Landroidx/navigation/y3;

    .line 239
    invoke-virtual {p1, v1, v3}, Landroidx/navigation/y3;->j(Landroidx/navigation/p0;Z)V

    .line 242
    :cond_b
    return-void
.end method

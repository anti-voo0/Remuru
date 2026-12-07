.class public final Landroidx/room/d$c$a;
.super Ljava/lang/Object;
.source "AmbiguousColumnResolver.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/room/d$c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAmbiguousColumnResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AmbiguousColumnResolver.kt\nandroidx/room/AmbiguousColumnResolver$Solution$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,270:1\n1#2:271\n1788#3,3:272\n1869#3,2:275\n1791#3:277\n*S KotlinDebug\n*F\n+ 1 AmbiguousColumnResolver.kt\nandroidx/room/AmbiguousColumnResolver$Solution$Companion\n*L\n249#1:272,3\n251#1:275,2\n249#1:277\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001b\u0010\u0008\u001a\u00020\u00072\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\u0004\u0008\u0008\u0010\tR\u0017\u0010\n\u001a\u00020\u00078\u0006\u00a2\u0006\u000c\n\u0004\u0008\n\u0010\u000b\u001a\u0004\u0008\u000c\u0010\r\u00a8\u0006\u000e"
    }
    d2 = {
        "Landroidx/room/d$c$a;",
        "",
        "<init>",
        "()V",
        "",
        "Landroidx/room/d$a;",
        "matches",
        "Landroidx/room/d$c;",
        "a",
        "(Ljava/util/List;)Landroidx/room/d$c;",
        "NO_SOLUTION",
        "Landroidx/room/d$c;",
        "b",
        "()Landroidx/room/d$c;",
        "room-common"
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
        "SMAP\nAmbiguousColumnResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AmbiguousColumnResolver.kt\nandroidx/room/AmbiguousColumnResolver$Solution$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,270:1\n1#2:271\n1788#3,3:272\n1869#3,2:275\n1791#3:277\n*S KotlinDebug\n*F\n+ 1 AmbiguousColumnResolver.kt\nandroidx/room/AmbiguousColumnResolver$Solution$Companion\n*L\n249#1:272,3\n251#1:275,2\n249#1:277\n*E\n"
    }
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/util/List;)Landroidx/room/d$c;
    .locals 10
    .param p1    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/room/d$a;",
            ">;)",
            "Landroidx/room/d$c;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "matches"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    move-object v0, p1

    .line 7
    check-cast v0, Ljava/lang/Iterable;

    .line 9
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 12
    move-result-object v1

    .line 13
    const/4 v2, 0x0

    .line 14
    move v3, v2

    .line 15
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    move-result v4

    .line 19
    const/4 v5, 0x1

    .line 20
    if-eqz v4, :cond_0

    .line 22
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    move-result-object v4

    .line 26
    check-cast v4, Landroidx/room/d$a;

    .line 28
    invoke-virtual {v4}, Landroidx/room/d$a;->b()Lkotlin/ranges/IntRange;

    .line 31
    move-result-object v6

    .line 32
    invoke-virtual {v6}, Lkotlin/ranges/IntProgression;->l()I

    .line 35
    move-result v6

    .line 36
    invoke-virtual {v4}, Landroidx/room/d$a;->b()Lkotlin/ranges/IntRange;

    .line 39
    move-result-object v7

    .line 40
    invoke-virtual {v7}, Lkotlin/ranges/IntProgression;->j()I

    .line 43
    move-result v7

    .line 44
    sub-int/2addr v6, v7

    .line 45
    add-int/2addr v6, v5

    .line 46
    invoke-virtual {v4}, Landroidx/room/d$a;->a()Ljava/util/List;

    .line 49
    move-result-object v4

    .line 50
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 53
    move-result v4

    .line 54
    sub-int/2addr v6, v4

    .line 55
    add-int/2addr v3, v6

    .line 56
    goto :goto_0

    .line 57
    :cond_0
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 60
    move-result-object v1

    .line 61
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 64
    move-result v4

    .line 65
    if-eqz v4, :cond_c

    .line 67
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 70
    move-result-object v4

    .line 71
    check-cast v4, Landroidx/room/d$a;

    .line 73
    invoke-virtual {v4}, Landroidx/room/d$a;->b()Lkotlin/ranges/IntRange;

    .line 76
    move-result-object v4

    .line 77
    invoke-virtual {v4}, Lkotlin/ranges/IntProgression;->j()I

    .line 80
    move-result v4

    .line 81
    :cond_1
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 84
    move-result v6

    .line 85
    if-eqz v6, :cond_2

    .line 87
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 90
    move-result-object v6

    .line 91
    check-cast v6, Landroidx/room/d$a;

    .line 93
    invoke-virtual {v6}, Landroidx/room/d$a;->b()Lkotlin/ranges/IntRange;

    .line 96
    move-result-object v6

    .line 97
    invoke-virtual {v6}, Lkotlin/ranges/IntProgression;->j()I

    .line 100
    move-result v6

    .line 101
    if-le v4, v6, :cond_1

    .line 103
    move v4, v6

    .line 104
    goto :goto_1

    .line 105
    :cond_2
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 108
    move-result-object v1

    .line 109
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 112
    move-result v6

    .line 113
    if-eqz v6, :cond_b

    .line 115
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 118
    move-result-object v6

    .line 119
    check-cast v6, Landroidx/room/d$a;

    .line 121
    invoke-virtual {v6}, Landroidx/room/d$a;->b()Lkotlin/ranges/IntRange;

    .line 124
    move-result-object v6

    .line 125
    invoke-virtual {v6}, Lkotlin/ranges/IntProgression;->l()I

    .line 128
    move-result v6

    .line 129
    :cond_3
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 132
    move-result v7

    .line 133
    if-eqz v7, :cond_4

    .line 135
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 138
    move-result-object v7

    .line 139
    check-cast v7, Landroidx/room/d$a;

    .line 141
    invoke-virtual {v7}, Landroidx/room/d$a;->b()Lkotlin/ranges/IntRange;

    .line 144
    move-result-object v7

    .line 145
    invoke-virtual {v7}, Lkotlin/ranges/IntProgression;->l()I

    .line 148
    move-result v7

    .line 149
    if-ge v6, v7, :cond_3

    .line 151
    move v6, v7

    .line 152
    goto :goto_2

    .line 153
    :cond_4
    new-instance v1, Lkotlin/ranges/IntRange;

    .line 155
    invoke-direct {v1, v4, v6, v5}, Lkotlin/ranges/IntProgression;-><init>(III)V

    .line 158
    instance-of v4, v1, Ljava/util/Collection;

    .line 160
    if-eqz v4, :cond_5

    .line 162
    move-object v4, v1

    .line 163
    check-cast v4, Ljava/util/Collection;

    .line 165
    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    .line 168
    move-result v4

    .line 169
    if-eqz v4, :cond_5

    .line 171
    goto :goto_4

    .line 172
    :cond_5
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 175
    move-result-object v1

    .line 176
    move v4, v2

    .line 177
    :cond_6
    :goto_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 180
    move-result v6

    .line 181
    if-eqz v6, :cond_a

    .line 183
    move-object v6, v1

    .line 184
    check-cast v6, Lkotlin/collections/IntIterator;

    .line 186
    invoke-virtual {v6}, Lkotlin/collections/IntIterator;->b()I

    .line 189
    move-result v6

    .line 190
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 193
    move-result-object v7

    .line 194
    move v8, v2

    .line 195
    :cond_7
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 198
    move-result v9

    .line 199
    if-eqz v9, :cond_6

    .line 201
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 204
    move-result-object v9

    .line 205
    check-cast v9, Landroidx/room/d$a;

    .line 207
    invoke-virtual {v9}, Landroidx/room/d$a;->b()Lkotlin/ranges/IntRange;

    .line 210
    move-result-object v9

    .line 211
    invoke-virtual {v9, v6}, Lkotlin/ranges/IntRange;->q(I)Z

    .line 214
    move-result v9

    .line 215
    if-eqz v9, :cond_8

    .line 217
    add-int/lit8 v8, v8, 0x1

    .line 219
    :cond_8
    if-le v8, v5, :cond_7

    .line 221
    add-int/lit8 v4, v4, 0x1

    .line 223
    if-ltz v4, :cond_9

    .line 225
    goto :goto_3

    .line 226
    :cond_9
    invoke-static {}, Lkotlin/collections/CollectionsKt;->a0()V

    .line 229
    const/4 p1, 0x0

    .line 230
    throw p1

    .line 231
    :cond_a
    move v2, v4

    .line 232
    :goto_4
    new-instance v0, Landroidx/room/d$c;

    .line 234
    invoke-direct {v0, p1, v3, v2}, Landroidx/room/d$c;-><init>(Ljava/util/List;II)V

    .line 237
    return-object v0

    .line 238
    :cond_b
    new-instance p1, Ljava/util/NoSuchElementException;

    .line 240
    invoke-direct {p1}, Ljava/util/NoSuchElementException;-><init>()V

    .line 243
    throw p1

    .line 244
    :cond_c
    new-instance p1, Ljava/util/NoSuchElementException;

    .line 246
    invoke-direct {p1}, Ljava/util/NoSuchElementException;-><init>()V

    .line 249
    throw p1
.end method

.method public final b()Landroidx/room/d$c;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/room/d$c;->a()Landroidx/room/d$c;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

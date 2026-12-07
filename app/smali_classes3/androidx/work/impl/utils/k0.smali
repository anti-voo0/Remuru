.class public final Landroidx/work/impl/utils/k0;
.super Ljava/lang/Object;
.source "RawQueries.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nRawQueries.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RawQueries.kt\nandroidx/work/impl/utils/RawQueries\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,73:1\n1549#2:74\n1620#2,3:75\n1549#2:78\n1620#2,3:79\n37#3,2:82\n1#4:84\n*S KotlinDebug\n*F\n+ 1 RawQueries.kt\nandroidx/work/impl/utils/RawQueries\n*L\n35#1:74\n35#1:75,3\n43#1:78\n43#1:79,3\n64#1:82,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u001a#\u0010\n\u001a\u00020\t2\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u00052\u0006\u0010\u0008\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "Landroidx/work/b1;",
        "Lv3/g;",
        "b",
        "(Landroidx/work/b1;)Lv3/g;",
        "Ljava/lang/StringBuilder;",
        "Lkotlin/text/StringBuilder;",
        "builder",
        "",
        "count",
        "",
        "a",
        "(Ljava/lang/StringBuilder;I)V",
        "work-runtime_release"
    }
    k = 0x2
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/JvmName;
    name = "RawQueries"
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nRawQueries.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RawQueries.kt\nandroidx/work/impl/utils/RawQueries\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,73:1\n1549#2:74\n1620#2,3:75\n1549#2:78\n1620#2,3:79\n37#3,2:82\n1#4:84\n*S KotlinDebug\n*F\n+ 1 RawQueries.kt\nandroidx/work/impl/utils/RawQueries\n*L\n35#1:74\n35#1:75,3\n43#1:78\n43#1:79,3\n64#1:82,2\n*E\n"
    }
.end annotation


# direct methods
.method private static final a(Ljava/lang/StringBuilder;I)V
    .locals 9

    .prologue
    .line 1
    if-gtz p1, :cond_0

    .line 3
    return-void

    .line 4
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(I)V

    .line 9
    const/4 v1, 0x0

    .line 10
    :goto_0
    if-ge v1, p1, :cond_1

    .line 12
    const-string v2, "?"

    .line 14
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 17
    add-int/lit8 v1, v1, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    const/16 v7, 0x3e

    .line 22
    const/4 v8, 0x0

    .line 23
    const-string v1, ","

    .line 25
    const/4 v2, 0x0

    .line 26
    const/4 v3, 0x0

    .line 27
    const/4 v4, 0x0

    .line 28
    const/4 v5, 0x0

    .line 29
    const/4 v6, 0x0

    .line 30
    invoke-static/range {v0 .. v8}, Lkotlin/collections/CollectionsKt;->r3(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    return-void
.end method

.method public static final b(Landroidx/work/b1;)Lv3/g;
    .locals 8
    .param p0    # Landroidx/work/b1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 11
    new-instance v1, Ljava/lang/StringBuilder;

    .line 13
    const-string v2, "SELECT * FROM workspec"

    .line 15
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 18
    invoke-virtual {p0}, Landroidx/work/b1;->j()Ljava/util/List;

    .line 21
    move-result-object v2

    .line 22
    check-cast v2, Ljava/util/Collection;

    .line 24
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 27
    move-result v2

    .line 28
    const-string v3, ")"

    .line 30
    const/16 v4, 0xa

    .line 32
    const-string v5, " AND"

    .line 34
    if-nez v2, :cond_1

    .line 36
    invoke-virtual {p0}, Landroidx/work/b1;->j()Ljava/util/List;

    .line 39
    move-result-object v2

    .line 40
    check-cast v2, Ljava/lang/Iterable;

    .line 42
    new-instance v6, Ljava/util/ArrayList;

    .line 44
    invoke-static {v2, v4}, Lkotlin/collections/CollectionsKt;->d0(Ljava/lang/Iterable;I)I

    .line 47
    move-result v7

    .line 48
    invoke-direct {v6, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 51
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 54
    move-result-object v2

    .line 55
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 58
    move-result v7

    .line 59
    if-eqz v7, :cond_0

    .line 61
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 64
    move-result-object v7

    .line 65
    check-cast v7, Landroidx/work/z0$c;

    .line 67
    invoke-static {v7}, Landroidx/work/impl/model/h0;->k(Landroidx/work/z0$c;)I

    .line 70
    move-result v7

    .line 71
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 74
    move-result-object v7

    .line 75
    invoke-interface {v6, v7}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 78
    goto :goto_0

    .line 79
    :cond_0
    const-string v2, " WHERE state IN ("

    .line 81
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 87
    move-result v2

    .line 88
    invoke-static {v1, v2}, Landroidx/work/impl/utils/k0;->a(Ljava/lang/StringBuilder;I)V

    .line 91
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    invoke-interface {v0, v6}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 97
    move-object v2, v5

    .line 98
    goto :goto_1

    .line 99
    :cond_1
    const-string v2, " WHERE"

    .line 101
    :goto_1
    invoke-virtual {p0}, Landroidx/work/b1;->i()Ljava/util/List;

    .line 104
    move-result-object v6

    .line 105
    check-cast v6, Ljava/util/Collection;

    .line 107
    invoke-interface {v6}, Ljava/util/Collection;->isEmpty()Z

    .line 110
    move-result v6

    .line 111
    if-nez v6, :cond_3

    .line 113
    invoke-virtual {p0}, Landroidx/work/b1;->i()Ljava/util/List;

    .line 116
    move-result-object v6

    .line 117
    check-cast v6, Ljava/lang/Iterable;

    .line 119
    new-instance v7, Ljava/util/ArrayList;

    .line 121
    invoke-static {v6, v4}, Lkotlin/collections/CollectionsKt;->d0(Ljava/lang/Iterable;I)I

    .line 124
    move-result v4

    .line 125
    invoke-direct {v7, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 128
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 131
    move-result-object v4

    .line 132
    :goto_2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 135
    move-result v6

    .line 136
    if-eqz v6, :cond_2

    .line 138
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 141
    move-result-object v6

    .line 142
    check-cast v6, Ljava/util/UUID;

    .line 144
    invoke-virtual {v6}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 147
    move-result-object v6

    .line 148
    invoke-interface {v7, v6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 151
    goto :goto_2

    .line 152
    :cond_2
    const-string v4, " id IN ("

    .line 154
    invoke-virtual {v2, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 157
    move-result-object v2

    .line 158
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    invoke-virtual {p0}, Landroidx/work/b1;->i()Ljava/util/List;

    .line 164
    move-result-object v2

    .line 165
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 168
    move-result v2

    .line 169
    invoke-static {v1, v2}, Landroidx/work/impl/utils/k0;->a(Ljava/lang/StringBuilder;I)V

    .line 172
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 175
    invoke-interface {v0, v7}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 178
    move-object v2, v5

    .line 179
    :cond_3
    invoke-virtual {p0}, Landroidx/work/b1;->k()Ljava/util/List;

    .line 182
    move-result-object v3

    .line 183
    check-cast v3, Ljava/util/Collection;

    .line 185
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    .line 188
    move-result v3

    .line 189
    const-string v4, "))"

    .line 191
    if-nez v3, :cond_4

    .line 193
    const-string v3, " id IN (SELECT work_spec_id FROM worktag WHERE tag IN ("

    .line 195
    invoke-virtual {v2, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 198
    move-result-object v2

    .line 199
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 202
    invoke-virtual {p0}, Landroidx/work/b1;->k()Ljava/util/List;

    .line 205
    move-result-object v2

    .line 206
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 209
    move-result v2

    .line 210
    invoke-static {v1, v2}, Landroidx/work/impl/utils/k0;->a(Ljava/lang/StringBuilder;I)V

    .line 213
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 216
    invoke-virtual {p0}, Landroidx/work/b1;->k()Ljava/util/List;

    .line 219
    move-result-object v2

    .line 220
    check-cast v2, Ljava/util/Collection;

    .line 222
    invoke-interface {v0, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 225
    goto :goto_3

    .line 226
    :cond_4
    move-object v5, v2

    .line 227
    :goto_3
    invoke-virtual {p0}, Landroidx/work/b1;->l()Ljava/util/List;

    .line 230
    move-result-object v2

    .line 231
    check-cast v2, Ljava/util/Collection;

    .line 233
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 236
    move-result v2

    .line 237
    if-nez v2, :cond_5

    .line 239
    const-string v2, " id IN (SELECT work_spec_id FROM workname WHERE name IN ("

    .line 241
    invoke-virtual {v5, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 244
    move-result-object v2

    .line 245
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 248
    invoke-virtual {p0}, Landroidx/work/b1;->l()Ljava/util/List;

    .line 251
    move-result-object v2

    .line 252
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 255
    move-result v2

    .line 256
    invoke-static {v1, v2}, Landroidx/work/impl/utils/k0;->a(Ljava/lang/StringBuilder;I)V

    .line 259
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 262
    invoke-virtual {p0}, Landroidx/work/b1;->l()Ljava/util/List;

    .line 265
    move-result-object p0

    .line 266
    check-cast p0, Ljava/util/Collection;

    .line 268
    invoke-interface {v0, p0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 271
    :cond_5
    const-string p0, ";"

    .line 273
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 276
    new-instance p0, Lv3/b;

    .line 278
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 281
    move-result-object v1

    .line 282
    const-string v2, "builder.toString()"

    .line 284
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 287
    const/4 v2, 0x0

    .line 288
    new-array v2, v2, [Ljava/lang/Object;

    .line 290
    invoke-interface {v0, v2}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 293
    move-result-object v0

    .line 294
    invoke-direct {p0, v1, v0}, Lv3/b;-><init>(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 297
    return-object p0
.end method

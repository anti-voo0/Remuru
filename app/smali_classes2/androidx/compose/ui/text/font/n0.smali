.class public final Landroidx/compose/ui/text/font/n0;
.super Ljava/lang/Object;
.source "FontListFontFamilyTypefaceAdapter.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nFontListFontFamilyTypefaceAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FontListFontFamilyTypefaceAdapter.kt\nandroidx/compose/ui/text/font/FontListFontFamilyTypefaceAdapterKt\n+ 2 FontListFontFamilyTypefaceAdapter.kt\nandroidx/compose/ui/text/font/AsyncTypefaceCache\n+ 3 Synchronization.android.kt\nandroidx/compose/ui/text/platform/Synchronization_jvmKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,444:1\n434#2:445\n435#2,7:447\n434#2:455\n435#2,7:457\n35#3:446\n35#3:456\n1#4:454\n1#4:464\n1#4:465\n*S KotlinDebug\n*F\n+ 1 FontListFontFamilyTypefaceAdapter.kt\nandroidx/compose/ui/text/font/FontListFontFamilyTypefaceAdapterKt\n*L\n196#1:445\n196#1:447,7\n213#1:455\n213#1:457,7\n196#1:446\n213#1:456\n196#1:454\n213#1:465\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001aY\u0010\u000c\u001a\u0016\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000\u0012\u0004\u0012\u00020\t0\u000b*\u0008\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\u0008H\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\r\u00a8\u0006\u000e"
    }
    d2 = {
        "",
        "Landroidx/compose/ui/text/font/x;",
        "Landroidx/compose/ui/text/font/s1;",
        "typefaceRequest",
        "Landroidx/compose/ui/text/font/o;",
        "asyncTypefaceCache",
        "Landroidx/compose/ui/text/font/d1;",
        "platformFontLoader",
        "Lkotlin/Function1;",
        "",
        "createDefaultTypeface",
        "Lkotlin/Pair;",
        "b",
        "(Ljava/util/List;Landroidx/compose/ui/text/font/s1;Landroidx/compose/ui/text/font/o;Landroidx/compose/ui/text/font/d1;Lkotlin/jvm/functions/Function1;)Lkotlin/Pair;",
        "ui-text"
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
        "SMAP\nFontListFontFamilyTypefaceAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FontListFontFamilyTypefaceAdapter.kt\nandroidx/compose/ui/text/font/FontListFontFamilyTypefaceAdapterKt\n+ 2 FontListFontFamilyTypefaceAdapter.kt\nandroidx/compose/ui/text/font/AsyncTypefaceCache\n+ 3 Synchronization.android.kt\nandroidx/compose/ui/text/platform/Synchronization_jvmKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,444:1\n434#2:445\n435#2,7:447\n434#2:455\n435#2,7:457\n35#3:446\n35#3:456\n1#4:454\n1#4:464\n1#4:465\n*S KotlinDebug\n*F\n+ 1 FontListFontFamilyTypefaceAdapter.kt\nandroidx/compose/ui/text/font/FontListFontFamilyTypefaceAdapterKt\n*L\n196#1:445\n196#1:447,7\n213#1:455\n213#1:457,7\n196#1:446\n213#1:456\n196#1:454\n213#1:465\n*E\n"
    }
.end annotation


# direct methods
.method public static final synthetic a(Ljava/util/List;Landroidx/compose/ui/text/font/s1;Landroidx/compose/ui/text/font/o;Landroidx/compose/ui/text/font/d1;Lkotlin/jvm/functions/Function1;)Lkotlin/Pair;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/ui/text/font/n0;->b(Ljava/util/List;Landroidx/compose/ui/text/font/s1;Landroidx/compose/ui/text/font/o;Landroidx/compose/ui/text/font/d1;Lkotlin/jvm/functions/Function1;)Lkotlin/Pair;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final b(Ljava/util/List;Landroidx/compose/ui/text/font/s1;Landroidx/compose/ui/text/font/o;Landroidx/compose/ui/text/font/d1;Lkotlin/jvm/functions/Function1;)Lkotlin/Pair;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/text/font/x;",
            ">;",
            "Landroidx/compose/ui/text/font/s1;",
            "Landroidx/compose/ui/text/font/o;",
            "Landroidx/compose/ui/text/font/d1;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/text/font/s1;",
            "+",
            "Ljava/lang/Object;",
            ">;)",
            "Lkotlin/Pair<",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/font/x;",
            ">;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    move-object v1, p0

    .line 3
    check-cast v1, Ljava/util/Collection;

    .line 5
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x0

    .line 11
    move-object v5, v2

    .line 12
    move v4, v3

    .line 13
    :goto_0
    if-ge v4, v1, :cond_d

    .line 15
    invoke-interface {p0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    move-result-object v6

    .line 19
    check-cast v6, Landroidx/compose/ui/text/font/x;

    .line 21
    invoke-interface {v6}, Landroidx/compose/ui/text/font/x;->c()I

    .line 24
    move-result v7

    .line 25
    sget-object v8, Landroidx/compose/ui/text/font/o0;->b:Landroidx/compose/ui/text/font/o0$a;

    .line 27
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    invoke-static {}, Landroidx/compose/ui/text/font/o0;->b()I

    .line 33
    move-result v8

    .line 34
    if-ne v7, v8, :cond_3

    .line 36
    invoke-static {p2}, Landroidx/compose/ui/text/font/o;->a(Landroidx/compose/ui/text/font/o;)Landroidx/compose/ui/text/platform/c0;

    .line 39
    move-result-object p0

    .line 40
    monitor-enter p0

    .line 41
    :try_start_0
    new-instance v0, Landroidx/compose/ui/text/font/o$b;

    .line 43
    invoke-interface {p3}, Landroidx/compose/ui/text/font/d1;->a()Ljava/lang/Object;

    .line 46
    move-result-object v1

    .line 47
    invoke-direct {v0, v6, v1}, Landroidx/compose/ui/text/font/o$b;-><init>(Landroidx/compose/ui/text/font/x;Ljava/lang/Object;)V

    .line 50
    invoke-static {p2}, Landroidx/compose/ui/text/font/o;->c(Landroidx/compose/ui/text/font/o;)Landroidx/collection/k1;

    .line 53
    move-result-object v1

    .line 54
    invoke-virtual {v1, v0}, Landroidx/collection/k1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    move-result-object v1

    .line 58
    check-cast v1, Landroidx/compose/ui/text/font/o$a;

    .line 60
    if-nez v1, :cond_0

    .line 62
    invoke-static {p2}, Landroidx/compose/ui/text/font/o;->b(Landroidx/compose/ui/text/font/o;)Landroidx/collection/r2;

    .line 65
    move-result-object v1

    .line 66
    invoke-virtual {v1, v0}, Landroidx/collection/h3;->p(Ljava/lang/Object;)Ljava/lang/Object;

    .line 69
    move-result-object v0

    .line 70
    move-object v1, v0

    .line 71
    check-cast v1, Landroidx/compose/ui/text/font/o$a;

    .line 73
    goto :goto_1

    .line 74
    :catchall_0
    move-exception p1

    .line 75
    goto :goto_4

    .line 76
    :cond_0
    :goto_1
    if-eqz v1, :cond_1

    .line 78
    invoke-virtual {v1}, Landroidx/compose/ui/text/font/o$a;->i()Ljava/lang/Object;

    .line 81
    move-result-object p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 82
    monitor-exit p0

    .line 83
    goto :goto_3

    .line 84
    :cond_1
    :try_start_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 86
    monitor-exit p0

    .line 87
    :try_start_2
    invoke-interface {p3, v6}, Landroidx/compose/ui/text/font/d1;->c(Landroidx/compose/ui/text/font/x;)Ljava/lang/Object;

    .line 90
    move-result-object p0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 91
    goto :goto_2

    .line 92
    :catch_0
    invoke-interface {p4, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 95
    move-result-object p0

    .line 96
    :goto_2
    invoke-virtual {p2, v6, p3, p0, v3}, Landroidx/compose/ui/text/font/o;->e(Landroidx/compose/ui/text/font/x;Landroidx/compose/ui/text/font/d1;Ljava/lang/Object;Z)V

    .line 99
    move-object p2, p0

    .line 100
    :goto_3
    if-nez p2, :cond_2

    .line 102
    invoke-interface {p4, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 105
    move-result-object p2

    .line 106
    :cond_2
    invoke-virtual {p1}, Landroidx/compose/ui/text/font/s1;->j()I

    .line 109
    move-result p0

    .line 110
    invoke-virtual {p1}, Landroidx/compose/ui/text/font/s1;->k()Landroidx/compose/ui/text/font/v0;

    .line 113
    move-result-object p3

    .line 114
    invoke-virtual {p1}, Landroidx/compose/ui/text/font/s1;->i()I

    .line 117
    move-result p1

    .line 118
    invoke-static {p0, p2, v6, p3, p1}, Landroidx/compose/ui/text/font/t0;->a(ILjava/lang/Object;Landroidx/compose/ui/text/font/x;Landroidx/compose/ui/text/font/v0;I)Ljava/lang/Object;

    .line 121
    move-result-object p0

    .line 122
    new-instance p1, Lkotlin/Pair;

    .line 124
    invoke-direct {p1, v5, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 127
    return-object p1

    .line 128
    :goto_4
    monitor-exit p0

    .line 129
    throw p1

    .line 130
    :cond_3
    invoke-static {}, Landroidx/compose/ui/text/font/o0;->c()I

    .line 133
    move-result v8

    .line 134
    if-ne v7, v8, :cond_7

    .line 136
    invoke-static {p2}, Landroidx/compose/ui/text/font/o;->a(Landroidx/compose/ui/text/font/o;)Landroidx/compose/ui/text/platform/c0;

    .line 139
    move-result-object v7

    .line 140
    monitor-enter v7

    .line 141
    :try_start_3
    new-instance v8, Landroidx/compose/ui/text/font/o$b;

    .line 143
    invoke-interface {p3}, Landroidx/compose/ui/text/font/d1;->a()Ljava/lang/Object;

    .line 146
    move-result-object v9

    .line 147
    invoke-direct {v8, v6, v9}, Landroidx/compose/ui/text/font/o$b;-><init>(Landroidx/compose/ui/text/font/x;Ljava/lang/Object;)V

    .line 150
    invoke-static {p2}, Landroidx/compose/ui/text/font/o;->c(Landroidx/compose/ui/text/font/o;)Landroidx/collection/k1;

    .line 153
    move-result-object v9

    .line 154
    invoke-virtual {v9, v8}, Landroidx/collection/k1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 157
    move-result-object v9

    .line 158
    check-cast v9, Landroidx/compose/ui/text/font/o$a;

    .line 160
    if-nez v9, :cond_4

    .line 162
    invoke-static {p2}, Landroidx/compose/ui/text/font/o;->b(Landroidx/compose/ui/text/font/o;)Landroidx/collection/r2;

    .line 165
    move-result-object v9

    .line 166
    invoke-virtual {v9, v8}, Landroidx/collection/h3;->p(Ljava/lang/Object;)Ljava/lang/Object;

    .line 169
    move-result-object v8

    .line 170
    move-object v9, v8

    .line 171
    check-cast v9, Landroidx/compose/ui/text/font/o$a;

    .line 173
    goto :goto_5

    .line 174
    :catchall_1
    move-exception p0

    .line 175
    goto :goto_9

    .line 176
    :cond_4
    :goto_5
    if-eqz v9, :cond_5

    .line 178
    invoke-virtual {v9}, Landroidx/compose/ui/text/font/o$a;->i()Ljava/lang/Object;

    .line 181
    move-result-object v8
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 182
    monitor-exit v7

    .line 183
    goto :goto_8

    .line 184
    :cond_5
    :try_start_4
    sget-object v8, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 186
    monitor-exit v7

    .line 187
    :try_start_5
    sget-object v7, Lkotlin/Result;->b:Lkotlin/Result$Companion;

    .line 189
    invoke-interface {p3, v6}, Landroidx/compose/ui/text/font/d1;->c(Landroidx/compose/ui/text/font/x;)Ljava/lang/Object;

    .line 192
    move-result-object v7

    .line 193
    invoke-static {v7}, Lkotlin/Result;->b(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 196
    goto :goto_6

    .line 197
    :catchall_2
    move-exception v7

    .line 198
    sget-object v8, Lkotlin/Result;->b:Lkotlin/Result$Companion;

    .line 200
    invoke-static {v7}, Lkotlin/ResultKt;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 203
    move-result-object v7

    .line 204
    :goto_6
    invoke-static {v7}, Lkotlin/Result;->i(Ljava/lang/Object;)Z

    .line 207
    move-result v8

    .line 208
    if-eqz v8, :cond_6

    .line 210
    move-object v8, v2

    .line 211
    goto :goto_7

    .line 212
    :cond_6
    move-object v8, v7

    .line 213
    :goto_7
    invoke-virtual {p2, v6, p3, v8, v3}, Landroidx/compose/ui/text/font/o;->e(Landroidx/compose/ui/text/font/x;Landroidx/compose/ui/text/font/d1;Ljava/lang/Object;Z)V

    .line 216
    :goto_8
    if-eqz v8, :cond_b

    .line 218
    invoke-virtual {p1}, Landroidx/compose/ui/text/font/s1;->j()I

    .line 221
    move-result p0

    .line 222
    invoke-virtual {p1}, Landroidx/compose/ui/text/font/s1;->k()Landroidx/compose/ui/text/font/v0;

    .line 225
    move-result-object p2

    .line 226
    invoke-virtual {p1}, Landroidx/compose/ui/text/font/s1;->i()I

    .line 229
    move-result p1

    .line 230
    invoke-static {p0, v8, v6, p2, p1}, Landroidx/compose/ui/text/font/t0;->a(ILjava/lang/Object;Landroidx/compose/ui/text/font/x;Landroidx/compose/ui/text/font/v0;I)Ljava/lang/Object;

    .line 233
    move-result-object p0

    .line 234
    new-instance p1, Lkotlin/Pair;

    .line 236
    invoke-direct {p1, v5, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 239
    return-object p1

    .line 240
    :goto_9
    monitor-exit v7

    .line 241
    throw p0

    .line 242
    :cond_7
    invoke-static {}, Landroidx/compose/ui/text/font/o0;->a()I

    .line 245
    move-result v8

    .line 246
    if-ne v7, v8, :cond_c

    .line 248
    invoke-virtual {p2, v6, p3}, Landroidx/compose/ui/text/font/o;->d(Landroidx/compose/ui/text/font/x;Landroidx/compose/ui/text/font/d1;)Landroidx/compose/ui/text/font/o$a;

    .line 251
    move-result-object v7

    .line 252
    if-nez v7, :cond_9

    .line 254
    if-nez v5, :cond_8

    .line 256
    new-array v5, v0, [Landroidx/compose/ui/text/font/x;

    .line 258
    aput-object v6, v5, v3

    .line 260
    invoke-static {v5}, Lkotlin/collections/CollectionsKt;->U([Ljava/lang/Object;)Ljava/util/List;

    .line 263
    move-result-object v5

    .line 264
    goto :goto_a

    .line 265
    :cond_8
    invoke-interface {v5, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 268
    goto :goto_a

    .line 269
    :cond_9
    invoke-virtual {v7}, Landroidx/compose/ui/text/font/o$a;->i()Ljava/lang/Object;

    .line 272
    move-result-object v8

    .line 273
    if-nez v8, :cond_a

    .line 275
    goto :goto_a

    .line 276
    :cond_a
    invoke-virtual {v7}, Landroidx/compose/ui/text/font/o$a;->i()Ljava/lang/Object;

    .line 279
    move-result-object v8

    .line 280
    if-eqz v8, :cond_b

    .line 282
    invoke-virtual {p1}, Landroidx/compose/ui/text/font/s1;->j()I

    .line 285
    move-result p0

    .line 286
    invoke-virtual {v7}, Landroidx/compose/ui/text/font/o$a;->i()Ljava/lang/Object;

    .line 289
    move-result-object p2

    .line 290
    invoke-virtual {p1}, Landroidx/compose/ui/text/font/s1;->k()Landroidx/compose/ui/text/font/v0;

    .line 293
    move-result-object p3

    .line 294
    invoke-virtual {p1}, Landroidx/compose/ui/text/font/s1;->i()I

    .line 297
    move-result p1

    .line 298
    invoke-static {p0, p2, v6, p3, p1}, Landroidx/compose/ui/text/font/t0;->a(ILjava/lang/Object;Landroidx/compose/ui/text/font/x;Landroidx/compose/ui/text/font/v0;I)Ljava/lang/Object;

    .line 301
    move-result-object p0

    .line 302
    new-instance p1, Lkotlin/Pair;

    .line 304
    invoke-direct {p1, v5, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 307
    return-object p1

    .line 308
    :cond_b
    :goto_a
    add-int/2addr v4, v0

    .line 309
    goto/16 :goto_0

    .line 311
    :cond_c
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 313
    new-instance p1, Ljava/lang/StringBuilder;

    .line 315
    const-string p2, "Unknown font type "

    .line 317
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 320
    invoke-virtual {p1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 323
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 326
    move-result-object p1

    .line 327
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 330
    throw p0

    .line 331
    :cond_d
    invoke-interface {p4, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 334
    move-result-object p0

    .line 335
    new-instance p1, Lkotlin/Pair;

    .line 337
    invoke-direct {p1, v5, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 340
    return-object p1
.end method

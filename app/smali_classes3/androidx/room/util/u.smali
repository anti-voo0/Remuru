.class public final Landroidx/room/util/u;
.super Ljava/lang/Object;
.source "SchemaInfoUtil.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSchemaInfoUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SchemaInfoUtil.kt\nandroidx/room/util/SchemaInfoUtilKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 4 Strings.kt\nkotlin/text/StringsKt__StringsKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,378:1\n774#2:379\n865#2,2:380\n1869#2,2:382\n1056#2:384\n1563#2:385\n1634#2,3:386\n1056#2:389\n1563#2:390\n1634#2,3:391\n774#2:420\n865#2:421\n866#2:424\n1188#3,2:394\n1190#3:419\n108#4:396\n80#4,22:397\n12637#5,2:422\n*S KotlinDebug\n*F\n+ 1 SchemaInfoUtil.kt\nandroidx/room/util/SchemaInfoUtilKt\n*L\n94#1:379\n94#1:380,2\n95#1:382,2\n256#1:384\n256#1:385\n256#1:386,3\n257#1:389\n257#1:390\n257#1:391,3\n360#1:420\n360#1:421\n360#1:424\n328#1:394,2\n328#1:419\n348#1:396\n348#1:397,22\n360#1:422,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000h\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0011\n\u0002\u0008\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\u0008\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0001\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u001a\u001f\u0010\t\u001a\u00020\u00082\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\t\u0010\n\u001a%\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0000H\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000e\u001a\u001d\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014\u001a+\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0000H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018\u001a\'\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0000H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u000e\u001a)\u0010\u001e\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001cH\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001f\u001a%\u0010 \u001a\u0008\u0012\u0004\u0012\u00020\u00000\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008 \u0010\u000e\u001a%\u0010!\u001a\u0008\u0012\u0004\u0012\u00020\u00000\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008!\u0010\u000e\u001a\u001d\u0010#\u001a\u0008\u0012\u0004\u0012\u00020\u00000\u000b2\u0006\u0010\"\u001a\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008#\u0010$\u001a\u001f\u0010\'\u001a\u00020&2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\'\u0010(\"\u001a\u0010+\u001a\u0008\u0012\u0004\u0012\u00020\u00000)8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010*\u00a8\u0006,"
    }
    d2 = {
        "",
        "type",
        "",
        "a",
        "(Ljava/lang/String;)I",
        "Lu3/c;",
        "connection",
        "tableName",
        "Landroidx/room/util/w;",
        "j",
        "(Lu3/c;Ljava/lang/String;)Landroidx/room/util/w;",
        "",
        "Landroidx/room/util/w$d;",
        "e",
        "(Lu3/c;Ljava/lang/String;)Ljava/util/Set;",
        "Lu3/f;",
        "stmt",
        "",
        "Landroidx/room/util/g;",
        "d",
        "(Lu3/f;)Ljava/util/List;",
        "",
        "Landroidx/room/util/w$a;",
        "c",
        "(Lu3/c;Ljava/lang/String;)Ljava/util/Map;",
        "Landroidx/room/util/w$e;",
        "i",
        "name",
        "",
        "unique",
        "h",
        "(Lu3/c;Ljava/lang/String;Z)Landroidx/room/util/w$e;",
        "f",
        "g",
        "createStatement",
        "b",
        "(Ljava/lang/String;)Ljava/util/Set;",
        "viewName",
        "Landroidx/room/util/z;",
        "k",
        "(Lu3/c;Ljava/lang/String;)Landroidx/room/util/z;",
        "",
        "[Ljava/lang/String;",
        "FTS_OPTIONS",
        "room-runtime"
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
        "SMAP\nSchemaInfoUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SchemaInfoUtil.kt\nandroidx/room/util/SchemaInfoUtilKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 4 Strings.kt\nkotlin/text/StringsKt__StringsKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,378:1\n774#2:379\n865#2,2:380\n1869#2,2:382\n1056#2:384\n1563#2:385\n1634#2,3:386\n1056#2:389\n1563#2:390\n1634#2,3:391\n774#2:420\n865#2:421\n866#2:424\n1188#3,2:394\n1190#3:419\n108#4:396\n80#4,22:397\n12637#5,2:422\n*S KotlinDebug\n*F\n+ 1 SchemaInfoUtil.kt\nandroidx/room/util/SchemaInfoUtilKt\n*L\n94#1:379\n94#1:380,2\n95#1:382,2\n256#1:384\n256#1:385\n256#1:386,3\n257#1:389\n257#1:390\n257#1:391,3\n360#1:420\n360#1:421\n360#1:424\n328#1:394,2\n328#1:419\n348#1:396\n348#1:397,22\n360#1:422,2\n*E\n"
    }
.end annotation


# static fields
.field private static final a:[Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .prologue
    .line 1
    const-string v7, "prefix="

    .line 3
    const-string v8, "uncompress="

    .line 5
    const-string v0, "tokenize="

    .line 7
    const-string v1, "compress="

    .line 9
    const-string v2, "content="

    .line 11
    const-string v3, "languageid="

    .line 13
    const-string v4, "matchinfo="

    .line 15
    const-string v5, "notindexed="

    .line 17
    const-string v6, "order="

    .line 19
    filled-new-array/range {v0 .. v8}, [Ljava/lang/String;

    .line 22
    move-result-object v0

    .line 23
    sput-object v0, Landroidx/room/util/u;->a:[Ljava/lang/String;

    .line 25
    return-void
.end method

.method public static final a(Ljava/lang/String;)I
    .locals 5
    .param p0    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/room/j$c;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x5

    .line 2
    if-nez p0, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 7
    invoke-virtual {p0, v1}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 10
    move-result-object p0

    .line 11
    const-string v1, "toUpperCase(...)"

    .line 13
    invoke-static {p0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    const-string v1, "INT"

    .line 18
    const/4 v2, 0x0

    .line 19
    const/4 v3, 0x2

    .line 20
    const/4 v4, 0x0

    .line 21
    invoke-static {p0, v1, v2, v3, v4}, Lkotlin/text/StringsKt;->n3(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_1

    .line 27
    const/4 p0, 0x3

    .line 28
    return p0

    .line 29
    :cond_1
    const-string v1, "CHAR"

    .line 31
    invoke-static {p0, v1, v2, v3, v4}, Lkotlin/text/StringsKt;->n3(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    .line 34
    move-result v1

    .line 35
    if-nez v1, :cond_6

    .line 37
    const-string v1, "CLOB"

    .line 39
    invoke-static {p0, v1, v2, v3, v4}, Lkotlin/text/StringsKt;->n3(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    .line 42
    move-result v1

    .line 43
    if-nez v1, :cond_6

    .line 45
    const-string v1, "TEXT"

    .line 47
    invoke-static {p0, v1, v2, v3, v4}, Lkotlin/text/StringsKt;->n3(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    .line 50
    move-result v1

    .line 51
    if-eqz v1, :cond_2

    .line 53
    goto :goto_1

    .line 54
    :cond_2
    const-string v1, "BLOB"

    .line 56
    invoke-static {p0, v1, v2, v3, v4}, Lkotlin/text/StringsKt;->n3(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    .line 59
    move-result v1

    .line 60
    if-eqz v1, :cond_3

    .line 62
    return v0

    .line 63
    :cond_3
    const-string v0, "REAL"

    .line 65
    invoke-static {p0, v0, v2, v3, v4}, Lkotlin/text/StringsKt;->n3(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    .line 68
    move-result v0

    .line 69
    if-nez v0, :cond_5

    .line 71
    const-string v0, "FLOA"

    .line 73
    invoke-static {p0, v0, v2, v3, v4}, Lkotlin/text/StringsKt;->n3(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    .line 76
    move-result v0

    .line 77
    if-nez v0, :cond_5

    .line 79
    const-string v0, "DOUB"

    .line 81
    invoke-static {p0, v0, v2, v3, v4}, Lkotlin/text/StringsKt;->n3(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    .line 84
    move-result p0

    .line 85
    if-eqz p0, :cond_4

    .line 87
    goto :goto_0

    .line 88
    :cond_4
    const/4 p0, 0x1

    .line 89
    return p0

    .line 90
    :cond_5
    :goto_0
    const/4 p0, 0x4

    .line 91
    return p0

    .line 92
    :cond_6
    :goto_1
    return v3
.end method

.method public static final b(Ljava/lang/String;)Ljava/util/Set;
    .locals 14
    .param p0    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "createStatement"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 12
    sget-object p0, Lkotlin/collections/EmptySet;->a:Lkotlin/collections/EmptySet;

    .line 14
    return-object p0

    .line 15
    :cond_0
    const/4 v4, 0x6

    .line 16
    const/4 v5, 0x0

    .line 17
    const/16 v1, 0x28

    .line 19
    const/4 v2, 0x0

    .line 20
    const/4 v3, 0x0

    .line 21
    move-object v0, p0

    .line 22
    invoke-static/range {v0 .. v5}, Lkotlin/text/StringsKt;->I3(Ljava/lang/CharSequence;CIZILjava/lang/Object;)I

    .line 25
    move-result p0

    .line 26
    const/4 v6, 0x1

    .line 27
    add-int/2addr p0, v6

    .line 28
    const/16 v1, 0x29

    .line 30
    invoke-static/range {v0 .. v5}, Lkotlin/text/StringsKt;->X3(Ljava/lang/CharSequence;CIZILjava/lang/Object;)I

    .line 33
    move-result v1

    .line 34
    invoke-virtual {v0, p0, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 37
    move-result-object p0

    .line 38
    const-string v0, "substring(...)"

    .line 40
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    new-instance v1, Ljava/util/ArrayList;

    .line 45
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 48
    new-instance v2, Lkotlin/collections/ArrayDeque;

    .line 50
    invoke-direct {v2}, Lkotlin/collections/ArrayDeque;-><init>()V

    .line 53
    const/4 v3, -0x1

    .line 54
    const/4 v4, 0x0

    .line 55
    move v5, v4

    .line 56
    move v7, v5

    .line 57
    :goto_0
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 60
    move-result v8

    .line 61
    if-ge v5, v8, :cond_f

    .line 63
    invoke-interface {p0, v5}, Ljava/lang/CharSequence;->charAt(I)C

    .line 66
    move-result v8

    .line 67
    add-int/lit8 v9, v7, 0x1

    .line 69
    const/16 v10, 0x22

    .line 71
    if-eq v8, v10, :cond_b

    .line 73
    const/16 v10, 0x27

    .line 75
    if-eq v8, v10, :cond_b

    .line 77
    const/16 v10, 0x2c

    .line 79
    if-eq v8, v10, :cond_4

    .line 81
    const/16 v7, 0x5b

    .line 83
    if-eq v8, v7, :cond_3

    .line 85
    const/16 v10, 0x5d

    .line 87
    if-eq v8, v10, :cond_1

    .line 89
    const/16 v7, 0x60

    .line 91
    if-eq v8, v7, :cond_b

    .line 93
    goto/16 :goto_5

    .line 95
    :cond_1
    invoke-virtual {v2}, Lkotlin/collections/ArrayDeque;->isEmpty()Z

    .line 98
    move-result v8

    .line 99
    if-nez v8, :cond_e

    .line 101
    invoke-virtual {v2}, Lkotlin/collections/ArrayDeque;->n()Ljava/lang/Object;

    .line 104
    move-result-object v8

    .line 105
    check-cast v8, Ljava/lang/Character;

    .line 107
    if-nez v8, :cond_2

    .line 109
    goto/16 :goto_5

    .line 111
    :cond_2
    invoke-virtual {v8}, Ljava/lang/Character;->charValue()C

    .line 114
    move-result v8

    .line 115
    if-ne v8, v7, :cond_e

    .line 117
    invoke-static {v2}, Lkotlin/collections/CollectionsKt;->Q0(Ljava/util/List;)Ljava/lang/Object;

    .line 120
    goto/16 :goto_5

    .line 122
    :cond_3
    invoke-virtual {v2}, Lkotlin/collections/ArrayDeque;->isEmpty()Z

    .line 125
    move-result v7

    .line 126
    if-eqz v7, :cond_e

    .line 128
    invoke-static {v8}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 131
    move-result-object v7

    .line 132
    invoke-virtual {v2, v7}, Lkotlin/collections/ArrayDeque;->addFirst(Ljava/lang/Object;)V

    .line 135
    goto/16 :goto_5

    .line 137
    :cond_4
    invoke-virtual {v2}, Lkotlin/collections/ArrayDeque;->isEmpty()Z

    .line 140
    move-result v8

    .line 141
    if-eqz v8, :cond_e

    .line 143
    add-int/lit8 v3, v3, 0x1

    .line 145
    invoke-virtual {p0, v3, v7}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 148
    move-result-object v3

    .line 149
    invoke-static {v3, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 152
    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    .line 155
    move-result v8

    .line 156
    sub-int/2addr v8, v6

    .line 157
    move v10, v4

    .line 158
    move v11, v10

    .line 159
    :goto_1
    if-gt v10, v8, :cond_a

    .line 161
    if-nez v11, :cond_5

    .line 163
    move v12, v10

    .line 164
    goto :goto_2

    .line 165
    :cond_5
    move v12, v8

    .line 166
    :goto_2
    invoke-interface {v3, v12}, Ljava/lang/CharSequence;->charAt(I)C

    .line 169
    move-result v12

    .line 170
    const/16 v13, 0x20

    .line 172
    invoke-static {v12, v13}, Lkotlin/jvm/internal/Intrinsics;->t(II)I

    .line 175
    move-result v12

    .line 176
    if-gtz v12, :cond_6

    .line 178
    move v12, v6

    .line 179
    goto :goto_3

    .line 180
    :cond_6
    move v12, v4

    .line 181
    :goto_3
    if-nez v11, :cond_8

    .line 183
    if-nez v12, :cond_7

    .line 185
    move v11, v6

    .line 186
    goto :goto_1

    .line 187
    :cond_7
    add-int/lit8 v10, v10, 0x1

    .line 189
    goto :goto_1

    .line 190
    :cond_8
    if-nez v12, :cond_9

    .line 192
    goto :goto_4

    .line 193
    :cond_9
    add-int/lit8 v8, v8, -0x1

    .line 195
    goto :goto_1

    .line 196
    :cond_a
    :goto_4
    add-int/lit8 v8, v8, 0x1

    .line 198
    invoke-interface {v3, v10, v8}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    .line 201
    move-result-object v3

    .line 202
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 205
    move-result-object v3

    .line 206
    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 209
    move v3, v7

    .line 210
    goto :goto_5

    .line 211
    :cond_b
    invoke-virtual {v2}, Lkotlin/collections/ArrayDeque;->isEmpty()Z

    .line 214
    move-result v7

    .line 215
    if-eqz v7, :cond_c

    .line 217
    invoke-static {v8}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 220
    move-result-object v7

    .line 221
    invoke-virtual {v2, v7}, Lkotlin/collections/ArrayDeque;->addFirst(Ljava/lang/Object;)V

    .line 224
    goto :goto_5

    .line 225
    :cond_c
    invoke-virtual {v2}, Lkotlin/collections/ArrayDeque;->n()Ljava/lang/Object;

    .line 228
    move-result-object v7

    .line 229
    check-cast v7, Ljava/lang/Character;

    .line 231
    if-nez v7, :cond_d

    .line 233
    goto :goto_5

    .line 234
    :cond_d
    invoke-virtual {v7}, Ljava/lang/Character;->charValue()C

    .line 237
    move-result v7

    .line 238
    if-ne v7, v8, :cond_e

    .line 240
    invoke-static {v2}, Lkotlin/collections/CollectionsKt;->Q0(Ljava/util/List;)Ljava/lang/Object;

    .line 243
    :cond_e
    :goto_5
    add-int/lit8 v5, v5, 0x1

    .line 245
    move v7, v9

    .line 246
    goto/16 :goto_0

    .line 248
    :cond_f
    add-int/2addr v3, v6

    .line 249
    invoke-virtual {p0, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 252
    move-result-object p0

    .line 253
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 256
    invoke-static {p0}, Lkotlin/text/StringsKt;->b6(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 259
    move-result-object p0

    .line 260
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 263
    move-result-object p0

    .line 264
    invoke-interface {v1, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 267
    new-instance p0, Ljava/util/ArrayList;

    .line 269
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 272
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 275
    move-result v0

    .line 276
    move v2, v4

    .line 277
    :cond_10
    :goto_6
    if-ge v2, v0, :cond_12

    .line 279
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 282
    move-result-object v3

    .line 283
    add-int/lit8 v2, v2, 0x1

    .line 285
    move-object v5, v3

    .line 286
    check-cast v5, Ljava/lang/String;

    .line 288
    sget-object v6, Landroidx/room/util/u;->a:[Ljava/lang/String;

    .line 290
    array-length v7, v6

    .line 291
    move v8, v4

    .line 292
    :goto_7
    if-ge v8, v7, :cond_10

    .line 294
    aget-object v9, v6, v8

    .line 296
    const/4 v10, 0x2

    .line 297
    const/4 v11, 0x0

    .line 298
    invoke-static {v5, v9, v4, v10, v11}, Lkotlin/text/StringsKt;->J2(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    .line 301
    move-result v9

    .line 302
    if-eqz v9, :cond_11

    .line 304
    invoke-interface {p0, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 307
    goto :goto_6

    .line 308
    :cond_11
    add-int/lit8 v8, v8, 0x1

    .line 310
    goto :goto_7

    .line 311
    :cond_12
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->f6(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 314
    move-result-object p0

    .line 315
    return-object p0
.end method

.method private static final c(Lu3/c;Ljava/lang/String;)Ljava/util/Map;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lu3/c;",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Landroidx/room/util/w$a;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "PRAGMA table_info(`"

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    const-string p1, "`)"

    .line 13
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    move-result-object p1

    .line 20
    invoke-interface {p0, p1}, Lu3/c;->F2(Ljava/lang/String;)Lu3/f;

    .line 23
    move-result-object p0

    .line 24
    :try_start_0
    invoke-interface {p0}, Lu3/f;->y2()Z

    .line 27
    move-result p1

    .line 28
    if-nez p1, :cond_0

    .line 30
    invoke-static {}, Lkotlin/collections/MapsKt;->z()Ljava/util/Map;

    .line 33
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    invoke-static {p0}, Landroidx/activity/c1;->a(Ljava/lang/Object;)V

    .line 37
    return-object p1

    .line 38
    :catchall_0
    move-exception v0

    .line 39
    move-object p1, v0

    .line 40
    goto :goto_4

    .line 41
    :cond_0
    :try_start_1
    const-string p1, "name"

    .line 43
    invoke-static {p0, p1}, Landroidx/room/util/t;->a(Lu3/f;Ljava/lang/String;)I

    .line 46
    move-result p1

    .line 47
    const-string v0, "type"

    .line 49
    invoke-static {p0, v0}, Landroidx/room/util/t;->a(Lu3/f;Ljava/lang/String;)I

    .line 52
    move-result v0

    .line 53
    const-string v1, "notnull"

    .line 55
    invoke-static {p0, v1}, Landroidx/room/util/t;->a(Lu3/f;Ljava/lang/String;)I

    .line 58
    move-result v1

    .line 59
    const-string v2, "pk"

    .line 61
    invoke-static {p0, v2}, Landroidx/room/util/t;->a(Lu3/f;Ljava/lang/String;)I

    .line 64
    move-result v2

    .line 65
    const-string v3, "dflt_value"

    .line 67
    invoke-static {p0, v3}, Landroidx/room/util/t;->a(Lu3/f;Ljava/lang/String;)I

    .line 70
    move-result v3

    .line 71
    new-instance v4, Lkotlin/collections/builders/MapBuilder;

    .line 73
    invoke-direct {v4}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 76
    :cond_1
    invoke-interface {p0, p1}, Lu3/f;->r4(I)Ljava/lang/String;

    .line 79
    move-result-object v6

    .line 80
    invoke-interface {p0, v0}, Lu3/f;->r4(I)Ljava/lang/String;

    .line 83
    move-result-object v7

    .line 84
    invoke-interface {p0, v1}, Lu3/f;->getLong(I)J

    .line 87
    move-result-wide v8

    .line 88
    const-wide/16 v10, 0x0

    .line 90
    cmp-long v5, v8, v10

    .line 92
    if-eqz v5, :cond_2

    .line 94
    const/4 v5, 0x1

    .line 95
    :goto_0
    move v8, v5

    .line 96
    goto :goto_1

    .line 97
    :cond_2
    const/4 v5, 0x0

    .line 98
    goto :goto_0

    .line 99
    :goto_1
    invoke-interface {p0, v2}, Lu3/f;->getLong(I)J

    .line 102
    move-result-wide v9

    .line 103
    long-to-int v9, v9

    .line 104
    invoke-interface {p0, v3}, Lu3/f;->isNull(I)Z

    .line 107
    move-result v5

    .line 108
    if-eqz v5, :cond_3

    .line 110
    const/4 v5, 0x0

    .line 111
    :goto_2
    move-object v10, v5

    .line 112
    goto :goto_3

    .line 113
    :cond_3
    invoke-interface {p0, v3}, Lu3/f;->r4(I)Ljava/lang/String;

    .line 116
    move-result-object v5

    .line 117
    goto :goto_2

    .line 118
    :goto_3
    new-instance v5, Landroidx/room/util/w$a;

    .line 120
    const/4 v11, 0x2

    .line 121
    invoke-direct/range {v5 .. v11}, Landroidx/room/util/w$a;-><init>(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V

    .line 124
    invoke-virtual {v4, v6, v5}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 127
    invoke-interface {p0}, Lu3/f;->y2()Z

    .line 130
    move-result v5

    .line 131
    if-nez v5, :cond_1

    .line 133
    invoke-static {v4}, Lkotlin/collections/MapsKt;->d(Ljava/util/Map;)Ljava/util/Map;

    .line 136
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 137
    invoke-static {p0}, Landroidx/activity/c1;->a(Ljava/lang/Object;)V

    .line 140
    return-object p1

    .line 141
    :goto_4
    :try_start_2
    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 142
    :catchall_1
    move-exception v0

    .line 143
    invoke-static {p0, p1}, Lkotlin/jdk7/AutoCloseableKt;->c(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 146
    throw v0
.end method

.method private static final d(Lu3/f;)Ljava/util/List;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lu3/f;",
            ")",
            "Ljava/util/List<",
            "Landroidx/room/util/g;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "id"

    .line 3
    invoke-static {p0, v0}, Landroidx/room/util/t;->a(Lu3/f;Ljava/lang/String;)I

    .line 6
    move-result v0

    .line 7
    const-string v1, "seq"

    .line 9
    invoke-static {p0, v1}, Landroidx/room/util/t;->a(Lu3/f;Ljava/lang/String;)I

    .line 12
    move-result v1

    .line 13
    const-string v2, "from"

    .line 15
    invoke-static {p0, v2}, Landroidx/room/util/t;->a(Lu3/f;Ljava/lang/String;)I

    .line 18
    move-result v2

    .line 19
    const-string v3, "to"

    .line 21
    invoke-static {p0, v3}, Landroidx/room/util/t;->a(Lu3/f;Ljava/lang/String;)I

    .line 24
    move-result v3

    .line 25
    invoke-static {}, Lkotlin/collections/CollectionsKt;->j()Ljava/util/List;

    .line 28
    move-result-object v4

    .line 29
    :goto_0
    invoke-interface {p0}, Lu3/f;->y2()Z

    .line 32
    move-result v5

    .line 33
    if-eqz v5, :cond_0

    .line 35
    new-instance v5, Landroidx/room/util/g;

    .line 37
    invoke-interface {p0, v0}, Lu3/f;->getLong(I)J

    .line 40
    move-result-wide v6

    .line 41
    long-to-int v6, v6

    .line 42
    invoke-interface {p0, v1}, Lu3/f;->getLong(I)J

    .line 45
    move-result-wide v7

    .line 46
    long-to-int v7, v7

    .line 47
    invoke-interface {p0, v2}, Lu3/f;->r4(I)Ljava/lang/String;

    .line 50
    move-result-object v8

    .line 51
    invoke-interface {p0, v3}, Lu3/f;->r4(I)Ljava/lang/String;

    .line 54
    move-result-object v9

    .line 55
    invoke-direct {v5, v6, v7, v8, v9}, Landroidx/room/util/g;-><init>(IILjava/lang/String;Ljava/lang/String;)V

    .line 58
    move-object v6, v4

    .line 59
    check-cast v6, Lkotlin/collections/builders/ListBuilder;

    .line 61
    invoke-virtual {v6, v5}, Lkotlin/collections/builders/ListBuilder;->add(Ljava/lang/Object;)Z

    .line 64
    goto :goto_0

    .line 65
    :cond_0
    invoke-static {v4}, Lkotlin/collections/CollectionsKt;->b(Ljava/util/List;)Ljava/util/List;

    .line 68
    move-result-object p0

    .line 69
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->v5(Ljava/lang/Iterable;)Ljava/util/List;

    .line 72
    move-result-object p0

    .line 73
    return-object p0
.end method

.method private static final e(Lu3/c;Ljava/lang/String;)Ljava/util/Set;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lu3/c;",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/Set<",
            "Landroidx/room/util/w$d;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "PRAGMA foreign_key_list(`"

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    const-string p1, "`)"

    .line 13
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    move-result-object p1

    .line 20
    invoke-interface {p0, p1}, Lu3/c;->F2(Ljava/lang/String;)Lu3/f;

    .line 23
    move-result-object p0

    .line 24
    :try_start_0
    const-string p1, "id"

    .line 26
    invoke-static {p0, p1}, Landroidx/room/util/t;->a(Lu3/f;Ljava/lang/String;)I

    .line 29
    move-result p1

    .line 30
    const-string v0, "seq"

    .line 32
    invoke-static {p0, v0}, Landroidx/room/util/t;->a(Lu3/f;Ljava/lang/String;)I

    .line 35
    move-result v0

    .line 36
    const-string v1, "table"

    .line 38
    invoke-static {p0, v1}, Landroidx/room/util/t;->a(Lu3/f;Ljava/lang/String;)I

    .line 41
    move-result v1

    .line 42
    const-string v2, "on_delete"

    .line 44
    invoke-static {p0, v2}, Landroidx/room/util/t;->a(Lu3/f;Ljava/lang/String;)I

    .line 47
    move-result v2

    .line 48
    const-string v3, "on_update"

    .line 50
    invoke-static {p0, v3}, Landroidx/room/util/t;->a(Lu3/f;Ljava/lang/String;)I

    .line 53
    move-result v3

    .line 54
    invoke-static {p0}, Landroidx/room/util/u;->d(Lu3/f;)Ljava/util/List;

    .line 57
    move-result-object v4

    .line 58
    invoke-interface {p0}, Lu3/f;->reset()V

    .line 61
    new-instance v5, Lkotlin/collections/builders/SetBuilder;

    .line 63
    invoke-direct {v5}, Lkotlin/collections/builders/SetBuilder;-><init>()V

    .line 66
    :goto_0
    invoke-interface {p0}, Lu3/f;->y2()Z

    .line 69
    move-result v6

    .line 70
    if-eqz v6, :cond_4

    .line 72
    invoke-interface {p0, v0}, Lu3/f;->getLong(I)J

    .line 75
    move-result-wide v6

    .line 76
    const-wide/16 v8, 0x0

    .line 78
    cmp-long v6, v6, v8

    .line 80
    if-eqz v6, :cond_0

    .line 82
    goto :goto_0

    .line 83
    :cond_0
    invoke-interface {p0, p1}, Lu3/f;->getLong(I)J

    .line 86
    move-result-wide v6

    .line 87
    long-to-int v6, v6

    .line 88
    new-instance v11, Ljava/util/ArrayList;

    .line 90
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 93
    new-instance v12, Ljava/util/ArrayList;

    .line 95
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 98
    move-object v7, v4

    .line 99
    check-cast v7, Ljava/lang/Iterable;

    .line 101
    new-instance v8, Ljava/util/ArrayList;

    .line 103
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 106
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 109
    move-result-object v7

    .line 110
    :cond_1
    :goto_1
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 113
    move-result v9

    .line 114
    if-eqz v9, :cond_2

    .line 116
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 119
    move-result-object v9

    .line 120
    move-object v10, v9

    .line 121
    check-cast v10, Landroidx/room/util/g;

    .line 123
    invoke-virtual {v10}, Landroidx/room/util/g;->c()I

    .line 126
    move-result v10

    .line 127
    if-ne v10, v6, :cond_1

    .line 129
    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 132
    goto :goto_1

    .line 133
    :catchall_0
    move-exception v0

    .line 134
    move-object p1, v0

    .line 135
    goto :goto_3

    .line 136
    :cond_2
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 139
    move-result v6

    .line 140
    const/4 v7, 0x0

    .line 141
    :goto_2
    if-ge v7, v6, :cond_3

    .line 143
    invoke-virtual {v8, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 146
    move-result-object v9

    .line 147
    add-int/lit8 v7, v7, 0x1

    .line 149
    check-cast v9, Landroidx/room/util/g;

    .line 151
    invoke-virtual {v9}, Landroidx/room/util/g;->b()Ljava/lang/String;

    .line 154
    move-result-object v10

    .line 155
    invoke-virtual {v11, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 158
    invoke-virtual {v9}, Landroidx/room/util/g;->e()Ljava/lang/String;

    .line 161
    move-result-object v9

    .line 162
    invoke-virtual {v12, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 165
    goto :goto_2

    .line 166
    :cond_3
    new-instance v7, Landroidx/room/util/w$d;

    .line 168
    invoke-interface {p0, v1}, Lu3/f;->r4(I)Ljava/lang/String;

    .line 171
    move-result-object v8

    .line 172
    invoke-interface {p0, v2}, Lu3/f;->r4(I)Ljava/lang/String;

    .line 175
    move-result-object v9

    .line 176
    invoke-interface {p0, v3}, Lu3/f;->r4(I)Ljava/lang/String;

    .line 179
    move-result-object v10

    .line 180
    invoke-direct/range {v7 .. v12}, Landroidx/room/util/w$d;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V

    .line 183
    invoke-virtual {v5, v7}, Lkotlin/collections/builders/SetBuilder;->add(Ljava/lang/Object;)Z

    .line 186
    goto :goto_0

    .line 187
    :cond_4
    invoke-static {v5}, Lkotlin/collections/SetsKt;->a(Ljava/util/Set;)Ljava/util/Set;

    .line 190
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 191
    invoke-static {p0}, Landroidx/activity/c1;->a(Ljava/lang/Object;)V

    .line 194
    return-object p1

    .line 195
    :goto_3
    :try_start_1
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 196
    :catchall_1
    move-exception v0

    .line 197
    invoke-static {p0, p1}, Lkotlin/jdk7/AutoCloseableKt;->c(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 200
    throw v0
.end method

.method public static final f(Lu3/c;Ljava/lang/String;)Ljava/util/Set;
    .locals 3
    .param p0    # Lu3/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lu3/c;",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "connection"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "tableName"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    new-instance v0, Lkotlin/collections/builders/SetBuilder;

    .line 13
    invoke-direct {v0}, Lkotlin/collections/builders/SetBuilder;-><init>()V

    .line 16
    new-instance v1, Ljava/lang/StringBuilder;

    .line 18
    const-string v2, "PRAGMA table_info(`"

    .line 20
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 23
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    const-string p1, "`)"

    .line 28
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    move-result-object p1

    .line 35
    invoke-interface {p0, p1}, Lu3/c;->F2(Ljava/lang/String;)Lu3/f;

    .line 38
    move-result-object p0

    .line 39
    :try_start_0
    invoke-interface {p0}, Lu3/f;->y2()Z

    .line 42
    move-result p1

    .line 43
    if-eqz p1, :cond_1

    .line 45
    const-string p1, "name"

    .line 47
    invoke-static {p0, p1}, Landroidx/room/util/t;->a(Lu3/f;Ljava/lang/String;)I

    .line 50
    move-result p1

    .line 51
    :cond_0
    invoke-interface {p0, p1}, Lu3/f;->r4(I)Ljava/lang/String;

    .line 54
    move-result-object v1

    .line 55
    invoke-virtual {v0, v1}, Lkotlin/collections/builders/SetBuilder;->add(Ljava/lang/Object;)Z

    .line 58
    invoke-interface {p0}, Lu3/f;->y2()Z

    .line 61
    move-result v1

    .line 62
    if-nez v1, :cond_0

    .line 64
    goto :goto_0

    .line 65
    :catchall_0
    move-exception p1

    .line 66
    goto :goto_1

    .line 67
    :cond_1
    :goto_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 69
    invoke-static {p0}, Landroidx/activity/c1;->a(Ljava/lang/Object;)V

    .line 72
    invoke-static {v0}, Lkotlin/collections/SetsKt;->a(Ljava/util/Set;)Ljava/util/Set;

    .line 75
    move-result-object p0

    .line 76
    return-object p0

    .line 77
    :goto_1
    :try_start_1
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 78
    :catchall_1
    move-exception v0

    .line 79
    invoke-static {p0, p1}, Lkotlin/jdk7/AutoCloseableKt;->c(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 82
    throw v0
.end method

.method public static final g(Lu3/c;Ljava/lang/String;)Ljava/util/Set;
    .locals 2
    .param p0    # Lu3/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lu3/c;",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "connection"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "tableName"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    new-instance v0, Ljava/lang/StringBuilder;

    .line 13
    const-string v1, "SELECT * FROM sqlite_master WHERE `name` = \'"

    .line 15
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 18
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    const/16 p1, 0x27

    .line 23
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 26
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    move-result-object p1

    .line 30
    invoke-interface {p0, p1}, Lu3/c;->F2(Ljava/lang/String;)Lu3/f;

    .line 33
    move-result-object p0

    .line 34
    :try_start_0
    invoke-interface {p0}, Lu3/f;->y2()Z

    .line 37
    move-result p1

    .line 38
    if-eqz p1, :cond_0

    .line 40
    const-string p1, "sql"

    .line 42
    invoke-static {p0, p1}, Landroidx/room/util/t;->a(Lu3/f;Ljava/lang/String;)I

    .line 45
    move-result p1

    .line 46
    invoke-interface {p0, p1}, Lu3/f;->r4(I)Ljava/lang/String;

    .line 49
    move-result-object p1

    .line 50
    goto :goto_0

    .line 51
    :catchall_0
    move-exception p1

    .line 52
    goto :goto_1

    .line 53
    :cond_0
    const-string p1, ""
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 55
    :goto_0
    invoke-static {p0}, Landroidx/activity/c1;->a(Ljava/lang/Object;)V

    .line 58
    invoke-static {p1}, Landroidx/room/util/u;->b(Ljava/lang/String;)Ljava/util/Set;

    .line 61
    move-result-object p0

    .line 62
    return-object p0

    .line 63
    :goto_1
    :try_start_1
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 64
    :catchall_1
    move-exception v0

    .line 65
    invoke-static {p0, p1}, Lkotlin/jdk7/AutoCloseableKt;->c(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 68
    throw v0
.end method

.method private static final h(Lu3/c;Ljava/lang/String;Z)Landroidx/room/util/w$e;
    .locals 12

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "PRAGMA index_xinfo(`"

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    const-string v1, "`)"

    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    move-result-object v0

    .line 20
    invoke-interface {p0, v0}, Lu3/c;->F2(Ljava/lang/String;)Lu3/f;

    .line 23
    move-result-object p0

    .line 24
    :try_start_0
    const-string v0, "seqno"

    .line 26
    invoke-static {p0, v0}, Landroidx/room/util/t;->a(Lu3/f;Ljava/lang/String;)I

    .line 29
    move-result v0

    .line 30
    const-string v1, "cid"

    .line 32
    invoke-static {p0, v1}, Landroidx/room/util/t;->a(Lu3/f;Ljava/lang/String;)I

    .line 35
    move-result v1

    .line 36
    const-string v2, "name"

    .line 38
    invoke-static {p0, v2}, Landroidx/room/util/t;->a(Lu3/f;Ljava/lang/String;)I

    .line 41
    move-result v2

    .line 42
    const-string v3, "desc"

    .line 44
    invoke-static {p0, v3}, Landroidx/room/util/t;->a(Lu3/f;Ljava/lang/String;)I

    .line 47
    move-result v3

    .line 48
    const/4 v4, -0x1

    .line 49
    if-eq v0, v4, :cond_6

    .line 51
    if-eq v1, v4, :cond_6

    .line 53
    if-eq v2, v4, :cond_6

    .line 55
    if-ne v3, v4, :cond_0

    .line 57
    goto/16 :goto_4

    .line 59
    :cond_0
    new-instance v4, Ljava/util/LinkedHashMap;

    .line 61
    invoke-direct {v4}, Ljava/util/LinkedHashMap;-><init>()V

    .line 64
    new-instance v5, Ljava/util/LinkedHashMap;

    .line 66
    invoke-direct {v5}, Ljava/util/LinkedHashMap;-><init>()V

    .line 69
    :goto_0
    invoke-interface {p0}, Lu3/f;->y2()Z

    .line 72
    move-result v6

    .line 73
    if-eqz v6, :cond_3

    .line 75
    invoke-interface {p0, v1}, Lu3/f;->getLong(I)J

    .line 78
    move-result-wide v6

    .line 79
    long-to-int v6, v6

    .line 80
    if-gez v6, :cond_1

    .line 82
    goto :goto_0

    .line 83
    :cond_1
    invoke-interface {p0, v0}, Lu3/f;->getLong(I)J

    .line 86
    move-result-wide v6

    .line 87
    long-to-int v6, v6

    .line 88
    invoke-interface {p0, v2}, Lu3/f;->r4(I)Ljava/lang/String;

    .line 91
    move-result-object v7

    .line 92
    invoke-interface {p0, v3}, Lu3/f;->getLong(I)J

    .line 95
    move-result-wide v8

    .line 96
    const-wide/16 v10, 0x0

    .line 98
    cmp-long v8, v8, v10

    .line 100
    if-lez v8, :cond_2

    .line 102
    const-string v8, "DESC"

    .line 104
    goto :goto_1

    .line 105
    :catchall_0
    move-exception p1

    .line 106
    goto/16 :goto_5

    .line 108
    :cond_2
    const-string v8, "ASC"

    .line 110
    :goto_1
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 113
    move-result-object v9

    .line 114
    invoke-interface {v4, v9, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 117
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 120
    move-result-object v6

    .line 121
    invoke-interface {v5, v6, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 124
    goto :goto_0

    .line 125
    :cond_3
    invoke-virtual {v4}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 128
    move-result-object v0

    .line 129
    check-cast v0, Ljava/lang/Iterable;

    .line 131
    new-instance v1, Landroidx/room/util/u$a;

    .line 133
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 136
    invoke-static {v0, v1}, Lkotlin/collections/CollectionsKt;->z5(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    .line 139
    move-result-object v0

    .line 140
    check-cast v0, Ljava/lang/Iterable;

    .line 142
    new-instance v1, Ljava/util/ArrayList;

    .line 144
    const/16 v2, 0xa

    .line 146
    invoke-static {v0, v2}, Lkotlin/collections/CollectionsKt;->d0(Ljava/lang/Iterable;I)I

    .line 149
    move-result v3

    .line 150
    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 153
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 156
    move-result-object v0

    .line 157
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 160
    move-result v3

    .line 161
    if-eqz v3, :cond_4

    .line 163
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 166
    move-result-object v3

    .line 167
    check-cast v3, Ljava/util/Map$Entry;

    .line 169
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 172
    move-result-object v3

    .line 173
    check-cast v3, Ljava/lang/String;

    .line 175
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 178
    goto :goto_2

    .line 179
    :cond_4
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->a6(Ljava/lang/Iterable;)Ljava/util/List;

    .line 182
    move-result-object v0

    .line 183
    invoke-virtual {v5}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 186
    move-result-object v1

    .line 187
    check-cast v1, Ljava/lang/Iterable;

    .line 189
    new-instance v3, Landroidx/room/util/u$b;

    .line 191
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 194
    invoke-static {v1, v3}, Lkotlin/collections/CollectionsKt;->z5(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    .line 197
    move-result-object v1

    .line 198
    check-cast v1, Ljava/lang/Iterable;

    .line 200
    new-instance v3, Ljava/util/ArrayList;

    .line 202
    invoke-static {v1, v2}, Lkotlin/collections/CollectionsKt;->d0(Ljava/lang/Iterable;I)I

    .line 205
    move-result v2

    .line 206
    invoke-direct {v3, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 209
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 212
    move-result-object v1

    .line 213
    :goto_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 216
    move-result v2

    .line 217
    if-eqz v2, :cond_5

    .line 219
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 222
    move-result-object v2

    .line 223
    check-cast v2, Ljava/util/Map$Entry;

    .line 225
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 228
    move-result-object v2

    .line 229
    check-cast v2, Ljava/lang/String;

    .line 231
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 234
    goto :goto_3

    .line 235
    :cond_5
    invoke-static {v3}, Lkotlin/collections/CollectionsKt;->a6(Ljava/lang/Iterable;)Ljava/util/List;

    .line 238
    move-result-object v1

    .line 239
    new-instance v2, Landroidx/room/util/w$e;

    .line 241
    invoke-direct {v2, p1, p2, v0, v1}, Landroidx/room/util/w$e;-><init>(Ljava/lang/String;ZLjava/util/List;Ljava/util/List;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 244
    invoke-static {p0}, Landroidx/activity/c1;->a(Ljava/lang/Object;)V

    .line 247
    return-object v2

    .line 248
    :cond_6
    :goto_4
    invoke-static {p0}, Landroidx/activity/c1;->a(Ljava/lang/Object;)V

    .line 251
    const/4 p0, 0x0

    .line 252
    return-object p0

    .line 253
    :goto_5
    :try_start_1
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 254
    :catchall_1
    move-exception p2

    .line 255
    invoke-static {p0, p1}, Lkotlin/jdk7/AutoCloseableKt;->c(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 258
    throw p2
.end method

.method private static final i(Lu3/c;Ljava/lang/String;)Ljava/util/Set;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lu3/c;",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/Set<",
            "Landroidx/room/util/w$e;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "PRAGMA index_list(`"

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    const-string p1, "`)"

    .line 13
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    move-result-object p1

    .line 20
    invoke-interface {p0, p1}, Lu3/c;->F2(Ljava/lang/String;)Lu3/f;

    .line 23
    move-result-object p1

    .line 24
    :try_start_0
    const-string v0, "name"

    .line 26
    invoke-static {p1, v0}, Landroidx/room/util/t;->a(Lu3/f;Ljava/lang/String;)I

    .line 29
    move-result v0

    .line 30
    const-string v1, "origin"

    .line 32
    invoke-static {p1, v1}, Landroidx/room/util/t;->a(Lu3/f;Ljava/lang/String;)I

    .line 35
    move-result v1

    .line 36
    const-string v2, "unique"

    .line 38
    invoke-static {p1, v2}, Landroidx/room/util/t;->a(Lu3/f;Ljava/lang/String;)I

    .line 41
    move-result v2

    .line 42
    const/4 v3, -0x1

    .line 43
    const/4 v4, 0x0

    .line 44
    if-eq v0, v3, :cond_5

    .line 46
    if-eq v1, v3, :cond_5

    .line 48
    if-ne v2, v3, :cond_0

    .line 50
    goto :goto_2

    .line 51
    :cond_0
    new-instance v3, Lkotlin/collections/builders/SetBuilder;

    .line 53
    invoke-direct {v3}, Lkotlin/collections/builders/SetBuilder;-><init>()V

    .line 56
    :goto_0
    invoke-interface {p1}, Lu3/f;->y2()Z

    .line 59
    move-result v5

    .line 60
    if-eqz v5, :cond_4

    .line 62
    invoke-interface {p1, v1}, Lu3/f;->r4(I)Ljava/lang/String;

    .line 65
    move-result-object v5

    .line 66
    const-string v6, "c"

    .line 68
    invoke-virtual {v6, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 71
    move-result v5

    .line 72
    if-nez v5, :cond_1

    .line 74
    goto :goto_0

    .line 75
    :cond_1
    invoke-interface {p1, v0}, Lu3/f;->r4(I)Ljava/lang/String;

    .line 78
    move-result-object v5

    .line 79
    invoke-interface {p1, v2}, Lu3/f;->getLong(I)J

    .line 82
    move-result-wide v6

    .line 83
    const-wide/16 v8, 0x1

    .line 85
    cmp-long v6, v6, v8

    .line 87
    if-nez v6, :cond_2

    .line 89
    const/4 v6, 0x1

    .line 90
    goto :goto_1

    .line 91
    :cond_2
    const/4 v6, 0x0

    .line 92
    :goto_1
    invoke-static {p0, v5, v6}, Landroidx/room/util/u;->h(Lu3/c;Ljava/lang/String;Z)Landroidx/room/util/w$e;

    .line 95
    move-result-object v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 96
    if-nez v5, :cond_3

    .line 98
    invoke-static {p1}, Landroidx/activity/c1;->a(Ljava/lang/Object;)V

    .line 101
    return-object v4

    .line 102
    :cond_3
    :try_start_1
    invoke-virtual {v3, v5}, Lkotlin/collections/builders/SetBuilder;->add(Ljava/lang/Object;)Z

    .line 105
    goto :goto_0

    .line 106
    :catchall_0
    move-exception p0

    .line 107
    goto :goto_3

    .line 108
    :cond_4
    invoke-static {v3}, Lkotlin/collections/SetsKt;->a(Ljava/util/Set;)Ljava/util/Set;

    .line 111
    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 112
    invoke-static {p1}, Landroidx/activity/c1;->a(Ljava/lang/Object;)V

    .line 115
    return-object p0

    .line 116
    :cond_5
    :goto_2
    invoke-static {p1}, Landroidx/activity/c1;->a(Ljava/lang/Object;)V

    .line 119
    return-object v4

    .line 120
    :goto_3
    :try_start_2
    throw p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 121
    :catchall_1
    move-exception v0

    .line 122
    invoke-static {p1, p0}, Lkotlin/jdk7/AutoCloseableKt;->c(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 125
    throw v0
.end method

.method public static final j(Lu3/c;Ljava/lang/String;)Landroidx/room/util/w;
    .locals 3
    .param p0    # Lu3/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "connection"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "tableName"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-static {p0, p1}, Landroidx/room/util/u;->c(Lu3/c;Ljava/lang/String;)Ljava/util/Map;

    .line 14
    move-result-object v0

    .line 15
    invoke-static {p0, p1}, Landroidx/room/util/u;->e(Lu3/c;Ljava/lang/String;)Ljava/util/Set;

    .line 18
    move-result-object v1

    .line 19
    invoke-static {p0, p1}, Landroidx/room/util/u;->i(Lu3/c;Ljava/lang/String;)Ljava/util/Set;

    .line 22
    move-result-object p0

    .line 23
    new-instance v2, Landroidx/room/util/w;

    .line 25
    invoke-direct {v2, p1, v0, v1, p0}, Landroidx/room/util/w;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;Ljava/util/Set;)V

    .line 28
    return-object v2
.end method

.method public static final k(Lu3/c;Ljava/lang/String;)Landroidx/room/util/z;
    .locals 2
    .param p0    # Lu3/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "connection"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "viewName"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    new-instance v0, Ljava/lang/StringBuilder;

    .line 13
    const-string v1, "SELECT name, sql FROM sqlite_master WHERE type = \'view\' AND name = \'"

    .line 15
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 18
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    const/16 v1, 0x27

    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 26
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    move-result-object v0

    .line 30
    invoke-interface {p0, v0}, Lu3/c;->F2(Ljava/lang/String;)Lu3/f;

    .line 33
    move-result-object p0

    .line 34
    :try_start_0
    invoke-interface {p0}, Lu3/f;->y2()Z

    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_0

    .line 40
    new-instance p1, Landroidx/room/util/z;

    .line 42
    const/4 v0, 0x0

    .line 43
    invoke-interface {p0, v0}, Lu3/f;->r4(I)Ljava/lang/String;

    .line 46
    move-result-object v0

    .line 47
    const/4 v1, 0x1

    .line 48
    invoke-interface {p0, v1}, Lu3/f;->r4(I)Ljava/lang/String;

    .line 51
    move-result-object v1

    .line 52
    invoke-direct {p1, v0, v1}, Landroidx/room/util/z;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 55
    goto :goto_0

    .line 56
    :catchall_0
    move-exception p1

    .line 57
    goto :goto_1

    .line 58
    :cond_0
    new-instance v0, Landroidx/room/util/z;

    .line 60
    const/4 v1, 0x0

    .line 61
    invoke-direct {v0, p1, v1}, Landroidx/room/util/z;-><init>(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 64
    move-object p1, v0

    .line 65
    :goto_0
    invoke-static {p0}, Landroidx/activity/c1;->a(Ljava/lang/Object;)V

    .line 68
    return-object p1

    .line 69
    :goto_1
    :try_start_1
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 70
    :catchall_1
    move-exception v0

    .line 71
    invoke-static {p0, p1}, Lkotlin/jdk7/AutoCloseableKt;->c(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 74
    throw v0
.end method

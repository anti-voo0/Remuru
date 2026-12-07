.class final Landroidx/compose/runtime/saveable/x;
.super Ljava/lang/Object;
.source "SaveableStateRegistry.kt"

# interfaces
.implements Landroidx/compose/runtime/saveable/w;


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSaveableStateRegistry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SaveableStateRegistry.kt\nandroidx/compose/runtime/saveable/SaveableStateRegistryImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ScatterMap.kt\nandroidx/collection/MutableScatterMap\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 5 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,186:1\n1#2:187\n1#2:189\n683#3:188\n357#4,4:190\n329#4,6:194\n339#4,3:201\n342#4,9:205\n361#4:214\n357#4,4:215\n329#4,6:219\n339#4,3:226\n342#4,9:230\n361#4:239\n1399#5:200\n1270#5:204\n1399#5:225\n1270#5:229\n*S KotlinDebug\n*F\n+ 1 SaveableStateRegistry.kt\nandroidx/compose/runtime/saveable/SaveableStateRegistryImpl\n*L\n136#1:189\n136#1:188\n158#1:190,4\n158#1:194,6\n158#1:201,3\n158#1:205,9\n158#1:214\n160#1:215,4\n160#1:219,6\n160#1:226,3\n160#1:230,9\n160#1:239\n158#1:200\n158#1:204\n160#1:225\n160#1:229\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0008\u0002\u0008\u0002\u0018\u00002\u00020\u0001B9\u0012\u001c\u0010\u0006\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u000c\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0018\u00010\u0002\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00080\u0007\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00082\u0006\u0010\u000c\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00032\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0012H\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J#\u0010\u0017\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u000c\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u0002H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00080\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u0019R*\u0010\u0006\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u000c\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0018\u00010\u001a8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u001bR2\u0010\u001d\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0012\u0012\u0010\u0012\u000c\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00120\u001c\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u001b\u00a8\u0006\u001e"
    }
    d2 = {
        "Landroidx/compose/runtime/saveable/x;",
        "Landroidx/compose/runtime/saveable/w;",
        "",
        "",
        "",
        "",
        "restored",
        "Lkotlin/Function1;",
        "",
        "canBeSaved",
        "<init>",
        "(Ljava/util/Map;Lkotlin/jvm/functions/Function1;)V",
        "value",
        "a",
        "(Ljava/lang/Object;)Z",
        "key",
        "f",
        "(Ljava/lang/String;)Ljava/lang/Object;",
        "Lkotlin/Function0;",
        "valueProvider",
        "Landroidx/compose/runtime/saveable/w$a;",
        "b",
        "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/saveable/w$a;",
        "c",
        "()Ljava/util/Map;",
        "Lkotlin/jvm/functions/Function1;",
        "Landroidx/collection/r2;",
        "Landroidx/collection/r2;",
        "",
        "valueProviders",
        "runtime-saveable"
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
        "SMAP\nSaveableStateRegistry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SaveableStateRegistry.kt\nandroidx/compose/runtime/saveable/SaveableStateRegistryImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ScatterMap.kt\nandroidx/collection/MutableScatterMap\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 5 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,186:1\n1#2:187\n1#2:189\n683#3:188\n357#4,4:190\n329#4,6:194\n339#4,3:201\n342#4,9:205\n361#4:214\n357#4,4:215\n329#4,6:219\n339#4,3:226\n342#4,9:230\n361#4:239\n1399#5:200\n1270#5:204\n1399#5:225\n1270#5:229\n*S KotlinDebug\n*F\n+ 1 SaveableStateRegistry.kt\nandroidx/compose/runtime/saveable/SaveableStateRegistryImpl\n*L\n136#1:189\n136#1:188\n158#1:190,4\n158#1:194,6\n158#1:201,3\n158#1:205,9\n158#1:214\n160#1:215,4\n160#1:219,6\n160#1:226,3\n160#1:230,9\n160#1:239\n158#1:200\n158#1:204\n160#1:225\n160#1:229\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Object;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/collection/r2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/r2<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private c:Landroidx/collection/r2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/r2<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Object;",
            ">;>;>;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/util/Map;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .param p1    # Ljava/util/Map;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/util/List<",
            "+",
            "Ljava/lang/Object;",
            ">;>;",
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Object;",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p2, p0, Landroidx/compose/runtime/saveable/x;->a:Lkotlin/jvm/functions/Function1;

    .line 6
    if-eqz p1, :cond_1

    .line 8
    invoke-interface {p1}, Ljava/util/Map;->isEmpty()Z

    .line 11
    move-result p2

    .line 12
    if-eqz p2, :cond_0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-static {p1}, Landroidx/compose/runtime/saveable/z;->e(Ljava/util/Map;)Landroidx/collection/r2;

    .line 18
    move-result-object p1

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 21
    :goto_1
    iput-object p1, p0, Landroidx/compose/runtime/saveable/x;->b:Landroidx/collection/r2;

    .line 23
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;)Z
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/saveable/x;->a:Lkotlin/jvm/functions/Function1;

    .line 3
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ljava/lang/Boolean;

    .line 9
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public b(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/saveable/w$a;
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/jvm/functions/Function0<",
            "+",
            "Ljava/lang/Object;",
            ">;)",
            "Landroidx/compose/runtime/saveable/w$a;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/compose/runtime/saveable/z;->d(Ljava/lang/CharSequence;)Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_2

    .line 7
    iget-object v0, p0, Landroidx/compose/runtime/saveable/x;->c:Landroidx/collection/r2;

    .line 9
    if-nez v0, :cond_0

    .line 11
    invoke-static {}, Landroidx/collection/i3;->u()Landroidx/collection/r2;

    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Landroidx/compose/runtime/saveable/x;->c:Landroidx/collection/r2;

    .line 17
    :cond_0
    invoke-virtual {v0, p1}, Landroidx/collection/h3;->p(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    move-result-object v1

    .line 21
    if-nez v1, :cond_1

    .line 23
    new-instance v1, Ljava/util/ArrayList;

    .line 25
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 28
    invoke-virtual {v0, p1, v1}, Landroidx/collection/r2;->q0(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 31
    :cond_1
    check-cast v1, Ljava/util/List;

    .line 33
    invoke-interface {v1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 36
    new-instance v1, Landroidx/compose/runtime/saveable/x$a;

    .line 38
    invoke-direct {v1, v0, p1, p2}, Landroidx/compose/runtime/saveable/x$a;-><init>(Landroidx/collection/r2;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V

    .line 41
    return-object v1

    .line 42
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 44
    const-string p2, "Registered key is empty or blank"

    .line 46
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 49
    throw p1
.end method

.method public c()Ljava/util/Map;
    .locals 27
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/compose/runtime/saveable/x;->b:Landroidx/collection/r2;

    .line 5
    if-nez v1, :cond_0

    .line 7
    iget-object v2, v0, Landroidx/compose/runtime/saveable/x;->c:Landroidx/collection/r2;

    .line 9
    if-nez v2, :cond_0

    .line 11
    invoke-static {}, Lkotlin/collections/MapsKt;->z()Ljava/util/Map;

    .line 14
    move-result-object v1

    .line 15
    return-object v1

    .line 16
    :cond_0
    const/4 v2, 0x0

    .line 17
    if-eqz v1, :cond_1

    .line 19
    iget v1, v1, Landroidx/collection/h3;->e:I

    .line 21
    goto :goto_0

    .line 22
    :cond_1
    move v1, v2

    .line 23
    :goto_0
    iget-object v3, v0, Landroidx/compose/runtime/saveable/x;->c:Landroidx/collection/r2;

    .line 25
    if-eqz v3, :cond_2

    .line 27
    iget v3, v3, Landroidx/collection/h3;->e:I

    .line 29
    goto :goto_1

    .line 30
    :cond_2
    move v3, v2

    .line 31
    :goto_1
    add-int/2addr v1, v3

    .line 32
    new-instance v3, Ljava/util/HashMap;

    .line 34
    invoke-direct {v3, v1}, Ljava/util/HashMap;-><init>(I)V

    .line 37
    iget-object v1, v0, Landroidx/compose/runtime/saveable/x;->b:Landroidx/collection/r2;

    .line 39
    const/4 v8, 0x7

    .line 40
    const-wide v9, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 45
    const/16 v11, 0x8

    .line 47
    if-eqz v1, :cond_6

    .line 49
    iget-object v12, v1, Landroidx/collection/h3;->b:[Ljava/lang/Object;

    .line 51
    iget-object v13, v1, Landroidx/collection/h3;->c:[Ljava/lang/Object;

    .line 53
    iget-object v1, v1, Landroidx/collection/h3;->a:[J

    .line 55
    array-length v14, v1

    .line 56
    add-int/lit8 v14, v14, -0x2

    .line 58
    if-ltz v14, :cond_6

    .line 60
    move v15, v2

    .line 61
    const-wide/16 v16, 0x80

    .line 63
    :goto_2
    aget-wide v4, v1, v15

    .line 65
    const-wide/16 v18, 0xff

    .line 67
    not-long v6, v4

    .line 68
    shl-long/2addr v6, v8

    .line 69
    and-long/2addr v6, v4

    .line 70
    and-long/2addr v6, v9

    .line 71
    cmp-long v6, v6, v9

    .line 73
    if-eqz v6, :cond_5

    .line 75
    sub-int v6, v15, v14

    .line 77
    not-int v6, v6

    .line 78
    ushr-int/lit8 v6, v6, 0x1f

    .line 80
    rsub-int/lit8 v6, v6, 0x8

    .line 82
    move v7, v2

    .line 83
    :goto_3
    if-ge v7, v6, :cond_4

    .line 85
    and-long v20, v4, v18

    .line 87
    cmp-long v20, v20, v16

    .line 89
    if-gez v20, :cond_3

    .line 91
    shl-int/lit8 v20, v15, 0x3

    .line 93
    add-int v20, v20, v7

    .line 95
    aget-object v21, v12, v20

    .line 97
    aget-object v20, v13, v20

    .line 99
    move/from16 v22, v8

    .line 101
    move-object/from16 v8, v20

    .line 103
    check-cast v8, Ljava/util/List;

    .line 105
    move-wide/from16 v23, v9

    .line 107
    move-object/from16 v9, v21

    .line 109
    check-cast v9, Ljava/lang/String;

    .line 111
    invoke-interface {v3, v9, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 114
    goto :goto_4

    .line 115
    :cond_3
    move/from16 v22, v8

    .line 117
    move-wide/from16 v23, v9

    .line 119
    :goto_4
    shr-long/2addr v4, v11

    .line 120
    add-int/lit8 v7, v7, 0x1

    .line 122
    move/from16 v8, v22

    .line 124
    move-wide/from16 v9, v23

    .line 126
    goto :goto_3

    .line 127
    :cond_4
    move/from16 v22, v8

    .line 129
    move-wide/from16 v23, v9

    .line 131
    if-ne v6, v11, :cond_7

    .line 133
    goto :goto_5

    .line 134
    :cond_5
    move/from16 v22, v8

    .line 136
    move-wide/from16 v23, v9

    .line 138
    :goto_5
    if-eq v15, v14, :cond_7

    .line 140
    add-int/lit8 v15, v15, 0x1

    .line 142
    move/from16 v8, v22

    .line 144
    move-wide/from16 v9, v23

    .line 146
    goto :goto_2

    .line 147
    :cond_6
    move/from16 v22, v8

    .line 149
    move-wide/from16 v23, v9

    .line 151
    const-wide/16 v16, 0x80

    .line 153
    const-wide/16 v18, 0xff

    .line 155
    :cond_7
    iget-object v1, v0, Landroidx/compose/runtime/saveable/x;->c:Landroidx/collection/r2;

    .line 157
    if-eqz v1, :cond_11

    .line 159
    iget-object v4, v1, Landroidx/collection/h3;->b:[Ljava/lang/Object;

    .line 161
    iget-object v5, v1, Landroidx/collection/h3;->c:[Ljava/lang/Object;

    .line 163
    iget-object v1, v1, Landroidx/collection/h3;->a:[J

    .line 165
    array-length v6, v1

    .line 166
    add-int/lit8 v6, v6, -0x2

    .line 168
    if-ltz v6, :cond_11

    .line 170
    move v7, v2

    .line 171
    :goto_6
    aget-wide v8, v1, v7

    .line 173
    not-long v12, v8

    .line 174
    shl-long v12, v12, v22

    .line 176
    and-long/2addr v12, v8

    .line 177
    and-long v12, v12, v23

    .line 179
    cmp-long v10, v12, v23

    .line 181
    if-eqz v10, :cond_10

    .line 183
    sub-int v10, v7, v6

    .line 185
    not-int v10, v10

    .line 186
    ushr-int/lit8 v10, v10, 0x1f

    .line 188
    rsub-int/lit8 v10, v10, 0x8

    .line 190
    move v12, v2

    .line 191
    :goto_7
    if-ge v12, v10, :cond_f

    .line 193
    and-long v13, v8, v18

    .line 195
    cmp-long v13, v13, v16

    .line 197
    if-gez v13, :cond_e

    .line 199
    shl-int/lit8 v13, v7, 0x3

    .line 201
    add-int/2addr v13, v12

    .line 202
    aget-object v14, v4, v13

    .line 204
    aget-object v13, v5, v13

    .line 206
    check-cast v13, Ljava/util/List;

    .line 208
    check-cast v14, Ljava/lang/String;

    .line 210
    invoke-interface {v13}, Ljava/util/List;->size()I

    .line 213
    move-result v15

    .line 214
    move/from16 v20, v11

    .line 216
    const/4 v11, 0x1

    .line 217
    if-ne v15, v11, :cond_a

    .line 219
    invoke-interface {v13, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 222
    move-result-object v11

    .line 223
    check-cast v11, Lkotlin/jvm/functions/Function0;

    .line 225
    invoke-interface {v11}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 228
    move-result-object v11

    .line 229
    if-eqz v11, :cond_8

    .line 231
    invoke-virtual {v0, v11}, Landroidx/compose/runtime/saveable/x;->a(Ljava/lang/Object;)Z

    .line 234
    move-result v13

    .line 235
    if-eqz v13, :cond_9

    .line 237
    filled-new-array {v11}, [Ljava/lang/Object;

    .line 240
    move-result-object v11

    .line 241
    invoke-static {v11}, Lkotlin/collections/CollectionsKt;->t([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 244
    move-result-object v11

    .line 245
    invoke-interface {v3, v14, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 248
    :cond_8
    move-object/from16 v26, v1

    .line 250
    goto :goto_a

    .line 251
    :cond_9
    invoke-static {v11}, Landroidx/compose/runtime/saveable/j;->e(Ljava/lang/Object;)Ljava/lang/String;

    .line 254
    move-result-object v1

    .line 255
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 257
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 260
    move-result-object v1

    .line 261
    invoke-direct {v2, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 264
    throw v2

    .line 265
    :cond_a
    invoke-interface {v13}, Ljava/util/List;->size()I

    .line 268
    move-result v11

    .line 269
    new-instance v15, Ljava/util/ArrayList;

    .line 271
    invoke-direct {v15, v11}, Ljava/util/ArrayList;-><init>(I)V

    .line 274
    :goto_8
    if-ge v2, v11, :cond_d

    .line 276
    invoke-interface {v13, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 279
    move-result-object v25

    .line 280
    check-cast v25, Lkotlin/jvm/functions/Function0;

    .line 282
    move-object/from16 v26, v1

    .line 284
    invoke-interface/range {v25 .. v25}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 287
    move-result-object v1

    .line 288
    if-eqz v1, :cond_c

    .line 290
    invoke-virtual {v0, v1}, Landroidx/compose/runtime/saveable/x;->a(Ljava/lang/Object;)Z

    .line 293
    move-result v25

    .line 294
    if-eqz v25, :cond_b

    .line 296
    goto :goto_9

    .line 297
    :cond_b
    invoke-static {v1}, Landroidx/compose/runtime/saveable/j;->e(Ljava/lang/Object;)Ljava/lang/String;

    .line 300
    move-result-object v1

    .line 301
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 303
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 306
    move-result-object v1

    .line 307
    invoke-direct {v2, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 310
    throw v2

    .line 311
    :cond_c
    :goto_9
    invoke-virtual {v15, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 314
    add-int/lit8 v2, v2, 0x1

    .line 316
    move-object/from16 v1, v26

    .line 318
    goto :goto_8

    .line 319
    :cond_d
    move-object/from16 v26, v1

    .line 321
    invoke-interface {v3, v14, v15}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 324
    goto :goto_a

    .line 325
    :cond_e
    move-object/from16 v26, v1

    .line 327
    move/from16 v20, v11

    .line 329
    :goto_a
    shr-long v8, v8, v20

    .line 331
    add-int/lit8 v12, v12, 0x1

    .line 333
    move/from16 v11, v20

    .line 335
    move-object/from16 v1, v26

    .line 337
    const/4 v2, 0x0

    .line 338
    goto/16 :goto_7

    .line 340
    :cond_f
    move-object/from16 v26, v1

    .line 342
    move v1, v11

    .line 343
    if-ne v10, v1, :cond_11

    .line 345
    goto :goto_b

    .line 346
    :cond_10
    move-object/from16 v26, v1

    .line 348
    move v1, v11

    .line 349
    :goto_b
    if-eq v7, v6, :cond_11

    .line 351
    add-int/lit8 v7, v7, 0x1

    .line 353
    move v11, v1

    .line 354
    move-object/from16 v1, v26

    .line 356
    const/4 v2, 0x0

    .line 357
    goto/16 :goto_6

    .line 359
    :cond_11
    return-object v3
.end method

.method public f(Ljava/lang/String;)Ljava/lang/Object;
    .locals 4
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/saveable/x;->b:Landroidx/collection/r2;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    invoke-virtual {v0, p1}, Landroidx/collection/r2;->l0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Ljava/util/List;

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v0, v1

    .line 14
    :goto_0
    move-object v2, v0

    .line 15
    check-cast v2, Ljava/util/Collection;

    .line 17
    if-eqz v2, :cond_3

    .line 19
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_1

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 29
    move-result v1

    .line 30
    const/4 v2, 0x1

    .line 31
    if-le v1, v2, :cond_2

    .line 33
    iget-object v1, p0, Landroidx/compose/runtime/saveable/x;->b:Landroidx/collection/r2;

    .line 35
    if-eqz v1, :cond_2

    .line 37
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 40
    move-result v3

    .line 41
    invoke-interface {v0, v2, v3}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {v1, p1, v2}, Landroidx/collection/r2;->f0(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    move-result-object p1

    .line 49
    check-cast p1, Ljava/util/List;

    .line 51
    :cond_2
    const/4 p1, 0x0

    .line 52
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 55
    move-result-object p1

    .line 56
    return-object p1

    .line 57
    :cond_3
    :goto_1
    return-object v1
.end method

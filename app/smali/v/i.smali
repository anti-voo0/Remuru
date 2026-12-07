.class public final Lv/i;
.super Ljava/lang/Object;
.source "TransferableContent.android.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTransferableContent.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransferableContent.android.kt\nandroidx/compose/foundation/content/TransferableContent_androidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,134:1\n1#2:135\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\u001a)\u0010\u0005\u001a\u0004\u0018\u00010\u0000*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0007\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u001a\u001b\u0010\t\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0008\u001a\u00020\u0007H\u0007\u00a2\u0006\u0004\u0008\t\u0010\n\u001a\u0015\u0010\r\u001a\u0004\u0018\u00010\u000c*\u00020\u000bH\u0000\u00a2\u0006\u0004\u0008\r\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "Lv/h;",
        "Lkotlin/Function1;",
        "Landroid/content/ClipData$Item;",
        "",
        "predicate",
        "a",
        "(Lv/h;Lkotlin/jvm/functions/Function1;)Lv/h;",
        "Lv/a;",
        "mediaType",
        "b",
        "(Lv/h;Lv/a;)Z",
        "Landroidx/compose/ui/platform/f1;",
        "",
        "c",
        "(Landroidx/compose/ui/platform/f1;)Ljava/lang/String;",
        "foundation"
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
        "SMAP\nTransferableContent.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransferableContent.android.kt\nandroidx/compose/foundation/content/TransferableContent_androidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,134:1\n1#2:135\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(Lv/h;Lkotlin/jvm/functions/Function1;)Lv/h;
    .locals 12
    .param p0    # Lv/h;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/foundation/w2;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lv/h;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroid/content/ClipData$Item;",
            "Ljava/lang/Boolean;",
            ">;)",
            "Lv/h;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lv/h;->a()Landroidx/compose/ui/platform/f1;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/platform/f1;->a()Landroid/content/ClipData;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroid/content/ClipData;->getItemCount()I

    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x0

    .line 14
    const/4 v3, 0x0

    .line 15
    const/4 v4, 0x1

    .line 16
    if-ne v1, v4, :cond_1

    .line 18
    invoke-virtual {v0, v2}, Landroid/content/ClipData;->getItemAt(I)Landroid/content/ClipData$Item;

    .line 21
    move-result-object v0

    .line 22
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    move-result-object p1

    .line 26
    check-cast p1, Ljava/lang/Boolean;

    .line 28
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 31
    move-result p1

    .line 32
    if-nez p1, :cond_0

    .line 34
    goto :goto_1

    .line 35
    :cond_0
    return-object v3

    .line 36
    :cond_1
    invoke-virtual {v0}, Landroid/content/ClipData;->getItemCount()I

    .line 39
    move-result v1

    .line 40
    move-object v5, v3

    .line 41
    :goto_0
    if-ge v2, v1, :cond_4

    .line 43
    invoke-virtual {v0, v2}, Landroid/content/ClipData;->getItemAt(I)Landroid/content/ClipData$Item;

    .line 46
    move-result-object v6

    .line 47
    invoke-interface {p1, v6}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    move-result-object v7

    .line 51
    check-cast v7, Ljava/lang/Boolean;

    .line 53
    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    .line 56
    move-result v7

    .line 57
    if-nez v7, :cond_3

    .line 59
    if-nez v5, :cond_2

    .line 61
    new-instance v5, Ljava/util/ArrayList;

    .line 63
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 66
    :cond_2
    invoke-interface {v5, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 69
    :cond_3
    add-int/lit8 v2, v2, 0x1

    .line 71
    goto :goto_0

    .line 72
    :cond_4
    if-eqz v5, :cond_8

    .line 74
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    .line 77
    move-result p1

    .line 78
    if-eqz p1, :cond_5

    .line 80
    goto :goto_3

    .line 81
    :cond_5
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 84
    move-result p1

    .line 85
    invoke-virtual {v0}, Landroid/content/ClipData;->getItemCount()I

    .line 88
    move-result v0

    .line 89
    if-ne p1, v0, :cond_6

    .line 91
    :goto_1
    return-object p0

    .line 92
    :cond_6
    new-instance p1, Landroid/content/ClipDescription;

    .line 94
    invoke-virtual {p0}, Lv/h;->b()Landroidx/compose/ui/platform/g1;

    .line 97
    move-result-object v0

    .line 98
    invoke-virtual {v0}, Landroidx/compose/ui/platform/g1;->a()Landroid/content/ClipDescription;

    .line 101
    move-result-object v0

    .line 102
    invoke-direct {p1, v0}, Landroid/content/ClipDescription;-><init>(Landroid/content/ClipDescription;)V

    .line 105
    new-instance v0, Landroid/content/ClipData;

    .line 107
    invoke-static {v5}, Lkotlin/collections/CollectionsKt;->G2(Ljava/util/List;)Ljava/lang/Object;

    .line 110
    move-result-object v1

    .line 111
    check-cast v1, Landroid/content/ClipData$Item;

    .line 113
    invoke-direct {v0, p1, v1}, Landroid/content/ClipData;-><init>(Landroid/content/ClipDescription;Landroid/content/ClipData$Item;)V

    .line 116
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 119
    move-result v1

    .line 120
    :goto_2
    if-ge v4, v1, :cond_7

    .line 122
    invoke-interface {v5, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 125
    move-result-object v2

    .line 126
    check-cast v2, Landroid/content/ClipData$Item;

    .line 128
    invoke-virtual {v0, v2}, Landroid/content/ClipData;->addItem(Landroid/content/ClipData$Item;)V

    .line 131
    add-int/lit8 v4, v4, 0x1

    .line 133
    goto :goto_2

    .line 134
    :cond_7
    new-instance v6, Lv/h;

    .line 136
    new-instance v7, Landroidx/compose/ui/platform/f1;

    .line 138
    invoke-direct {v7, v0}, Landroidx/compose/ui/platform/f1;-><init>(Landroid/content/ClipData;)V

    .line 141
    new-instance v8, Landroidx/compose/ui/platform/g1;

    .line 143
    invoke-direct {v8, p1}, Landroidx/compose/ui/platform/g1;-><init>(Landroid/content/ClipDescription;)V

    .line 146
    invoke-virtual {p0}, Lv/h;->d()I

    .line 149
    move-result v9

    .line 150
    invoke-virtual {p0}, Lv/h;->c()Lv/b;

    .line 153
    move-result-object v10

    .line 154
    const/4 v11, 0x0

    .line 155
    invoke-direct/range {v6 .. v11}, Lv/h;-><init>(Landroidx/compose/ui/platform/f1;Landroidx/compose/ui/platform/g1;ILv/b;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 158
    return-object v6

    .line 159
    :cond_8
    :goto_3
    return-object v3
.end method

.method public static final b(Lv/h;Lv/a;)Z
    .locals 0
    .param p0    # Lv/h;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lv/a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/foundation/w2;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lv/h;->b()Landroidx/compose/ui/platform/g1;

    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroidx/compose/ui/platform/g1;->a()Landroid/content/ClipDescription;

    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p1}, Lv/a;->f()Ljava/lang/String;

    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p0, p1}, Landroid/content/ClipDescription;->hasMimeType(Ljava/lang/String;)Z

    .line 16
    move-result p0

    .line 17
    return p0
.end method

.method public static final c(Landroidx/compose/ui/platform/f1;)Ljava/lang/String;
    .locals 6
    .param p0    # Landroidx/compose/ui/platform/f1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/platform/f1;->a()Landroid/content/ClipData;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/ClipData;->getItemCount()I

    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    move v2, v1

    .line 11
    move v3, v2

    .line 12
    :goto_0
    const/4 v4, 0x1

    .line 13
    if-ge v2, v0, :cond_2

    .line 15
    if-nez v3, :cond_1

    .line 17
    invoke-virtual {p0}, Landroidx/compose/ui/platform/f1;->a()Landroid/content/ClipData;

    .line 20
    move-result-object v3

    .line 21
    invoke-virtual {v3, v2}, Landroid/content/ClipData;->getItemAt(I)Landroid/content/ClipData$Item;

    .line 24
    move-result-object v3

    .line 25
    invoke-virtual {v3}, Landroid/content/ClipData$Item;->getText()Ljava/lang/CharSequence;

    .line 28
    move-result-object v3

    .line 29
    if-eqz v3, :cond_0

    .line 31
    goto :goto_1

    .line 32
    :cond_0
    move v3, v1

    .line 33
    goto :goto_2

    .line 34
    :cond_1
    :goto_1
    move v3, v4

    .line 35
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 37
    goto :goto_0

    .line 38
    :cond_2
    if-eqz v3, :cond_6

    .line 40
    new-instance v0, Ljava/lang/StringBuilder;

    .line 42
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 45
    invoke-virtual {p0}, Landroidx/compose/ui/platform/f1;->a()Landroid/content/ClipData;

    .line 48
    move-result-object v2

    .line 49
    invoke-virtual {v2}, Landroid/content/ClipData;->getItemCount()I

    .line 52
    move-result v2

    .line 53
    move v3, v1

    .line 54
    :goto_3
    if-ge v1, v2, :cond_5

    .line 56
    invoke-virtual {p0}, Landroidx/compose/ui/platform/f1;->a()Landroid/content/ClipData;

    .line 59
    move-result-object v5

    .line 60
    invoke-virtual {v5, v1}, Landroid/content/ClipData;->getItemAt(I)Landroid/content/ClipData$Item;

    .line 63
    move-result-object v5

    .line 64
    invoke-virtual {v5}, Landroid/content/ClipData$Item;->getText()Ljava/lang/CharSequence;

    .line 67
    move-result-object v5

    .line 68
    if-eqz v5, :cond_4

    .line 70
    if-eqz v3, :cond_3

    .line 72
    const-string v3, "\n"

    .line 74
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    :cond_3
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 80
    move v3, v4

    .line 81
    :cond_4
    add-int/lit8 v1, v1, 0x1

    .line 83
    goto :goto_3

    .line 84
    :cond_5
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 87
    move-result-object p0

    .line 88
    return-object p0

    .line 89
    :cond_6
    const/4 p0, 0x0

    .line 90
    return-object p0
.end method

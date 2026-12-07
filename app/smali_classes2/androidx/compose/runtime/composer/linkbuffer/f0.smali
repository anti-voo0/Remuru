.class public final Landroidx/compose/runtime/composer/linkbuffer/f0;
.super Ljava/lang/Object;
.source "SlotTableReader.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSlotTableReader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTableReader.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableReaderKt\n+ 2 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddressSpace\n+ 3 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddresSpaceKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,495:1\n530#2,7:496\n537#2,5:504\n542#2:513\n952#3:503\n1395#4,4:509\n*S KotlinDebug\n*F\n+ 1 SlotTableReader.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableReaderKt\n*L\n476#1:496,7\n476#1:504,5\n476#1:513\n476#1:503\n476#1:509,4\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0000\n\u0002\u0008\u0004\u001a\u0019\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u001a+\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0007H\u0000\u00a2\u0006\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "Landroidx/compose/runtime/composer/linkbuffer/e0;",
        "",
        "Landroidx/compose/runtime/tooling/d;",
        "a",
        "(Landroidx/compose/runtime/composer/linkbuffer/e0;)Ljava/util/List;",
        "",
        "group",
        "",
        "child",
        "b",
        "(Landroidx/compose/runtime/composer/linkbuffer/e0;ILjava/lang/Object;)Ljava/util/List;",
        "runtime"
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
        "SMAP\nSlotTableReader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTableReader.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableReaderKt\n+ 2 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddressSpace\n+ 3 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddresSpaceKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,495:1\n530#2,7:496\n537#2,5:504\n542#2:513\n952#3:503\n1395#4,4:509\n*S KotlinDebug\n*F\n+ 1 SlotTableReader.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableReaderKt\n*L\n476#1:496,7\n476#1:504,5\n476#1:513\n476#1:503\n476#1:509,4\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(Landroidx/compose/runtime/composer/linkbuffer/e0;)Ljava/util/List;
    .locals 4
    .param p0    # Landroidx/compose/runtime/composer/linkbuffer/e0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/composer/linkbuffer/e0;",
            ")",
            "Ljava/util/List<",
            "Landroidx/compose/runtime/tooling/d;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/e0;->T()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/e0;->U()Z

    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 13
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/e0;->L()Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/r;->q0()Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/e0;->C()I

    .line 24
    move-result v1

    .line 25
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/e0;->K()I

    .line 28
    move-result v2

    .line 29
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 32
    move-result-object v2

    .line 33
    new-instance v3, Landroidx/compose/runtime/composer/linkbuffer/o;

    .line 35
    invoke-direct {v3, p0}, Landroidx/compose/runtime/composer/linkbuffer/o;-><init>(Landroidx/compose/runtime/composer/linkbuffer/e0;)V

    .line 38
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/runtime/composer/linkbuffer/s;->h(Landroidx/compose/runtime/composer/linkbuffer/t;ILjava/lang/Object;Landroidx/compose/runtime/tooling/b;)Ljava/util/List;

    .line 41
    move-result-object p0

    .line 42
    return-object p0

    .line 43
    :cond_0
    sget-object p0, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 45
    return-object p0
.end method

.method public static final b(Landroidx/compose/runtime/composer/linkbuffer/e0;ILjava/lang/Object;)Ljava/util/List;
    .locals 7
    .param p0    # Landroidx/compose/runtime/composer/linkbuffer/e0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/composer/linkbuffer/e0;",
            "I",
            "Ljava/lang/Object;",
            ")",
            "Ljava/util/List<",
            "Landroidx/compose/runtime/tooling/d;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/composer/linkbuffer/o;

    .line 3
    invoke-direct {v0, p0}, Landroidx/compose/runtime/composer/linkbuffer/o;-><init>(Landroidx/compose/runtime/composer/linkbuffer/e0;)V

    .line 6
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/e0;->L()Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/linkbuffer/r;->q0()Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 17
    move-result-object v2

    .line 18
    move v3, p1

    .line 19
    :goto_0
    if-lez v3, :cond_0

    .line 21
    invoke-virtual {p0, v3}, Landroidx/compose/runtime/composer/linkbuffer/e0;->N(I)I

    .line 24
    move-result v4

    .line 25
    invoke-virtual {p0, v3}, Landroidx/compose/runtime/composer/linkbuffer/e0;->P(I)Ljava/lang/Object;

    .line 28
    move-result-object v5

    .line 29
    invoke-virtual {v1, v3}, Landroidx/compose/runtime/composer/linkbuffer/t;->R(I)Landroidx/compose/runtime/composer/linkbuffer/m;

    .line 32
    move-result-object v6

    .line 33
    invoke-virtual {v0, v4, v5, v6, p2}, Landroidx/compose/runtime/tooling/b;->f(ILjava/lang/Object;Le0/d;Ljava/lang/Object;)V

    .line 36
    invoke-virtual {v1, v3}, Landroidx/compose/runtime/composer/linkbuffer/t;->e(I)Landroidx/compose/runtime/composer/linkbuffer/k;

    .line 39
    move-result-object p2

    .line 40
    add-int/lit8 v3, v3, 0x2

    .line 42
    aget v3, v2, v3

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    if-eqz v3, :cond_1

    .line 47
    const/4 p0, 0x1

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    const/4 p0, 0x0

    .line 50
    :goto_1
    if-nez p0, :cond_2

    .line 52
    const-string p0, "Traversing parent of group not in the slot table: "

    .line 54
    invoke-static {p0, p1}, Landroidx/compose/runtime/t3;->a(Ljava/lang/String;I)V

    .line 57
    :cond_2
    invoke-virtual {v0}, Landroidx/compose/runtime/tooling/b;->i()Ljava/util/List;

    .line 60
    move-result-object p0

    .line 61
    return-object p0
.end method

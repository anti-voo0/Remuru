.class public final Landroidx/compose/runtime/composer/linkbuffer/v;
.super Ljava/lang/Object;
.source "SlotTableBuilder.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSlotTableBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTableBuilder.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableBuilderKt\n+ 2 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddressSpace\n+ 3 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddresSpaceKt\n*L\n1#1,556:1\n494#2,5:557\n500#2:563\n949#3:562\n*S KotlinDebug\n*F\n+ 1 SlotTableBuilder.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableBuilderKt\n*L\n553#1:557,5\n553#1:563\n553#1:562\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001a\u001c\u0010\u0003\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0080\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u001a\u0019\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006*\u00020\u0005H\u0000\u00a2\u0006\u0004\u0008\u0008\u0010\t\u001a(\u0010\u000e\u001a\u00060\u0000j\u0002`\n2\n\u0010\u000b\u001a\u00060\u0000j\u0002`\n2\u0006\u0010\r\u001a\u00020\u000cH\u0082\u0008\u00a2\u0006\u0004\u0008\u000e\u0010\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "",
        "other",
        "",
        "b",
        "(II)Z",
        "Landroidx/compose/runtime/composer/linkbuffer/u;",
        "",
        "Landroidx/compose/runtime/tooling/d;",
        "a",
        "(Landroidx/compose/runtime/composer/linkbuffer/u;)Ljava/util/List;",
        "Landroidx/compose/runtime/composer/linkbuffer/GroupAddress;",
        "address",
        "Landroidx/compose/runtime/composer/linkbuffer/t;",
        "addressSpace",
        "c",
        "(ILandroidx/compose/runtime/composer/linkbuffer/t;)I",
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
        "SMAP\nSlotTableBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTableBuilder.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableBuilderKt\n+ 2 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddressSpace\n+ 3 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddresSpaceKt\n*L\n1#1,556:1\n494#2,5:557\n500#2:563\n949#3:562\n*S KotlinDebug\n*F\n+ 1 SlotTableBuilder.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableBuilderKt\n*L\n553#1:557,5\n553#1:563\n553#1:562\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(Landroidx/compose/runtime/composer/linkbuffer/u;)Ljava/util/List;
    .locals 4
    .param p0    # Landroidx/compose/runtime/composer/linkbuffer/u;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/composer/linkbuffer/u;",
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
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/u;->w()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/u;->x()Z

    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 13
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/u;->r()Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/r;->q0()Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/u;->m()I

    .line 24
    move-result v1

    .line 25
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/u;->q()I

    .line 28
    move-result v2

    .line 29
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 32
    move-result-object v2

    .line 33
    new-instance v3, Landroidx/compose/runtime/composer/linkbuffer/c;

    .line 35
    invoke-direct {v3, p0}, Landroidx/compose/runtime/composer/linkbuffer/c;-><init>(Landroidx/compose/runtime/composer/linkbuffer/u;)V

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

.method public static final b(II)Z
    .locals 0

    .prologue
    .line 1
    and-int/2addr p0, p1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    const/4 p0, 0x1

    .line 5
    return p0

    .line 6
    :cond_0
    const/4 p0, 0x0

    .line 7
    return p0
.end method

.method private static final c(ILandroidx/compose/runtime/composer/linkbuffer/t;)I
    .locals 2

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    if-ne p0, v0, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 8
    move-result-object p1

    .line 9
    :goto_0
    if-ltz p0, :cond_1

    .line 11
    add-int/lit8 v0, p0, 0x1

    .line 13
    aget v0, p1, v0

    .line 15
    move v1, v0

    .line 16
    move v0, p0

    .line 17
    move p0, v1

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    return v0
.end method

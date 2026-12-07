.class public abstract Lkotlinx/serialization/internal/o1;
.super Lkotlinx/serialization/internal/a;
.source "CollectionSerializers.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Key:",
        "Ljava/lang/Object;",
        "Value:",
        "Ljava/lang/Object;",
        "Collection:",
        "Ljava/lang/Object;",
        "Builder::",
        "Ljava/util/Map<",
        "TKey;TValue;>;>",
        "Lkotlinx/serialization/internal/a<",
        "Ljava/util/Map$Entry<",
        "+TKey;+TValue;>;TCollection;TBuilder;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nCollectionSerializers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollectionSerializers.kt\nkotlinx/serialization/internal/MapLikeSerializer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Encoding.kt\nkotlinx/serialization/encoding/EncodingKt\n+ 4 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n*L\n1#1,283:1\n1#2:284\n488#3,2:285\n490#3,2:289\n32#4,2:287\n*S KotlinDebug\n*F\n+ 1 CollectionSerializers.kt\nkotlinx/serialization/internal/MapLikeSerializer\n*L\n118#1:285,2\n118#1:289,2\n121#1:287,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000X\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010&\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u00087\u0018\u0000*\u0004\u0008\u0000\u0010\u0001*\u0004\u0008\u0001\u0010\u0002*\u0004\u0008\u0002\u0010\u0003*\u0014\u0008\u0003\u0010\u0005*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042 \u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0006B%\u0008\u0004\u0012\u000c\u0010\t\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0008\u0012\u000c\u0010\n\u001a\u0008\u0012\u0004\u0012\u00028\u00010\u0008\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ+\u0010\u0012\u001a\u00020\u0011*\u00028\u00032\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00028\u0001H$\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J/\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00028\u00032\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\rH\u0004\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ/\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00028\u00032\u0006\u0010\u001c\u001a\u00020\u001bH\u0004\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u001f\u0010!\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0010\u001a\u00028\u0002H\u0016\u00a2\u0006\u0004\u0008!\u0010\"R\u001d\u0010\t\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008#\u0010$\u001a\u0004\u0008%\u0010&R\u001d\u0010\n\u001a\u0008\u0012\u0004\u0012\u00028\u00010\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008!\u0010$\u001a\u0004\u0008\'\u0010&R\u0014\u0010*\u001a\u00020(8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008#\u0010)\u0082\u0001\u0002+,\u00a8\u0006-"
    }
    d2 = {
        "Lkotlinx/serialization/internal/o1;",
        "Key",
        "Value",
        "Collection",
        "",
        "Builder",
        "Lkotlinx/serialization/internal/a;",
        "",
        "Lkotlinx/serialization/j;",
        "keySerializer",
        "valueSerializer",
        "<init>",
        "(Lkotlinx/serialization/j;Lkotlinx/serialization/j;)V",
        "",
        "index",
        "key",
        "value",
        "",
        "t",
        "(Ljava/util/Map;ILjava/lang/Object;Ljava/lang/Object;)V",
        "Lkotlinx/serialization/encoding/d;",
        "decoder",
        "builder",
        "startIndex",
        "size",
        "u",
        "(Lkotlinx/serialization/encoding/d;Ljava/util/Map;II)V",
        "",
        "checkIndex",
        "v",
        "(Lkotlinx/serialization/encoding/d;ILjava/util/Map;Z)V",
        "Lkotlinx/serialization/encoding/h;",
        "encoder",
        "b",
        "(Lkotlinx/serialization/encoding/h;Ljava/lang/Object;)V",
        "a",
        "Lkotlinx/serialization/j;",
        "r",
        "()Lkotlinx/serialization/j;",
        "s",
        "Lkotlinx/serialization/descriptors/f;",
        "()Lkotlinx/serialization/descriptors/f;",
        "descriptor",
        "Lkotlinx/serialization/internal/r0;",
        "Lkotlinx/serialization/internal/e1;",
        "kotlinx-serialization-core"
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
        "SMAP\nCollectionSerializers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollectionSerializers.kt\nkotlinx/serialization/internal/MapLikeSerializer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Encoding.kt\nkotlinx/serialization/encoding/EncodingKt\n+ 4 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n*L\n1#1,283:1\n1#2:284\n488#3,2:285\n490#3,2:289\n32#4,2:287\n*S KotlinDebug\n*F\n+ 1 CollectionSerializers.kt\nkotlinx/serialization/internal/MapLikeSerializer\n*L\n118#1:285,2\n118#1:289,2\n121#1:287,2\n*E\n"
    }
.end annotation

.annotation runtime Lkotlinx/serialization/i;
.end annotation


# instance fields
.field private final a:Lkotlinx/serialization/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/serialization/j<",
            "TKey;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Lkotlinx/serialization/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/serialization/j<",
            "TValue;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method private constructor <init>(Lkotlinx/serialization/j;Lkotlinx/serialization/j;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/serialization/j<",
            "TKey;>;",
            "Lkotlinx/serialization/j<",
            "TValue;>;)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lkotlinx/serialization/internal/o1;->a:Lkotlinx/serialization/j;

    .line 4
    iput-object p2, p0, Lkotlinx/serialization/internal/o1;->b:Lkotlinx/serialization/j;

    return-void
.end method

.method public synthetic constructor <init>(Lkotlinx/serialization/j;Lkotlinx/serialization/j;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Lkotlinx/serialization/internal/o1;-><init>(Lkotlinx/serialization/j;Lkotlinx/serialization/j;)V

    return-void
.end method


# virtual methods
.method public abstract a()Lkotlinx/serialization/descriptors/f;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public b(Lkotlinx/serialization/encoding/h;Ljava/lang/Object;)V
    .locals 7
    .param p1    # Lkotlinx/serialization/encoding/h;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/serialization/encoding/h;",
            "TCollection;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "encoder"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p0, p2}, Lkotlinx/serialization/internal/a;->j(Ljava/lang/Object;)I

    .line 9
    move-result v0

    .line 10
    invoke-virtual {p0}, Lkotlinx/serialization/internal/o1;->a()Lkotlinx/serialization/descriptors/f;

    .line 13
    move-result-object v1

    .line 14
    invoke-interface {p1, v1, v0}, Lkotlinx/serialization/encoding/h;->x(Lkotlinx/serialization/descriptors/f;I)Lkotlinx/serialization/encoding/e;

    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p0, p2}, Lkotlinx/serialization/internal/a;->i(Ljava/lang/Object;)Ljava/util/Iterator;

    .line 21
    move-result-object p2

    .line 22
    const/4 v0, 0x0

    .line 23
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_0

    .line 29
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    move-result-object v2

    .line 33
    check-cast v2, Ljava/util/Map$Entry;

    .line 35
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 38
    move-result-object v3

    .line 39
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {p0}, Lkotlinx/serialization/internal/o1;->a()Lkotlinx/serialization/descriptors/f;

    .line 46
    move-result-object v4

    .line 47
    add-int/lit8 v5, v0, 0x1

    .line 49
    iget-object v6, p0, Lkotlinx/serialization/internal/o1;->a:Lkotlinx/serialization/j;

    .line 51
    check-cast v6, Lkotlinx/serialization/b0;

    .line 53
    invoke-interface {p1, v4, v0, v6, v3}, Lkotlinx/serialization/encoding/e;->E(Lkotlinx/serialization/descriptors/f;ILkotlinx/serialization/b0;Ljava/lang/Object;)V

    .line 56
    invoke-virtual {p0}, Lkotlinx/serialization/internal/o1;->a()Lkotlinx/serialization/descriptors/f;

    .line 59
    move-result-object v3

    .line 60
    add-int/lit8 v0, v0, 0x2

    .line 62
    iget-object v4, p0, Lkotlinx/serialization/internal/o1;->b:Lkotlinx/serialization/j;

    .line 64
    check-cast v4, Lkotlinx/serialization/b0;

    .line 66
    invoke-interface {p1, v3, v5, v4, v2}, Lkotlinx/serialization/encoding/e;->E(Lkotlinx/serialization/descriptors/f;ILkotlinx/serialization/b0;Ljava/lang/Object;)V

    .line 69
    goto :goto_0

    .line 70
    :cond_0
    invoke-interface {p1, v1}, Lkotlinx/serialization/encoding/e;->c(Lkotlinx/serialization/descriptors/f;)V

    .line 73
    return-void
.end method

.method public bridge synthetic l(Lkotlinx/serialization/encoding/d;Ljava/lang/Object;II)V
    .locals 0

    .prologue
    .line 1
    check-cast p2, Ljava/util/Map;

    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, Lkotlinx/serialization/internal/o1;->u(Lkotlinx/serialization/encoding/d;Ljava/util/Map;II)V

    .line 6
    return-void
.end method

.method public bridge synthetic m(Lkotlinx/serialization/encoding/d;ILjava/lang/Object;Z)V
    .locals 0

    .prologue
    .line 1
    check-cast p3, Ljava/util/Map;

    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, Lkotlinx/serialization/internal/o1;->v(Lkotlinx/serialization/encoding/d;ILjava/util/Map;Z)V

    .line 6
    return-void
.end method

.method public final r()Lkotlinx/serialization/j;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlinx/serialization/j<",
            "TKey;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lkotlinx/serialization/internal/o1;->a:Lkotlinx/serialization/j;

    .line 3
    return-object v0
.end method

.method public final s()Lkotlinx/serialization/j;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlinx/serialization/j<",
            "TValue;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lkotlinx/serialization/internal/o1;->b:Lkotlinx/serialization/j;

    .line 3
    return-object v0
.end method

.method protected abstract t(Ljava/util/Map;ILjava/lang/Object;Ljava/lang/Object;)V
    .param p1    # Ljava/util/Map;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TBuilder;ITKey;TValue;)V"
        }
    .end annotation
.end method

.method protected final u(Lkotlinx/serialization/encoding/d;Ljava/util/Map;II)V
    .locals 4
    .param p1    # Lkotlinx/serialization/encoding/d;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/util/Map;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/serialization/encoding/d;",
            "TBuilder;II)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "decoder"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "builder"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    if-ltz p4, :cond_3

    .line 13
    const/4 v0, 0x2

    .line 14
    mul-int/2addr p4, v0

    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-static {v1, p4}, Lkotlin/ranges/RangesKt;->W1(II)Lkotlin/ranges/IntRange;

    .line 19
    move-result-object p4

    .line 20
    invoke-static {p4, v0}, Lkotlin/ranges/RangesKt;->B1(Lkotlin/ranges/IntProgression;I)Lkotlin/ranges/IntProgression;

    .line 23
    move-result-object p4

    .line 24
    invoke-virtual {p4}, Lkotlin/ranges/IntProgression;->j()I

    .line 27
    move-result v0

    .line 28
    invoke-virtual {p4}, Lkotlin/ranges/IntProgression;->l()I

    .line 31
    move-result v2

    .line 32
    invoke-virtual {p4}, Lkotlin/ranges/IntProgression;->m()I

    .line 35
    move-result p4

    .line 36
    if-lez p4, :cond_0

    .line 38
    if-le v0, v2, :cond_1

    .line 40
    :cond_0
    if-gez p4, :cond_2

    .line 42
    if-gt v2, v0, :cond_2

    .line 44
    :cond_1
    :goto_0
    add-int v3, p3, v0

    .line 46
    invoke-virtual {p0, p1, v3, p2, v1}, Lkotlinx/serialization/internal/o1;->v(Lkotlinx/serialization/encoding/d;ILjava/util/Map;Z)V

    .line 49
    if-eq v0, v2, :cond_2

    .line 51
    add-int/2addr v0, p4

    .line 52
    goto :goto_0

    .line 53
    :cond_2
    return-void

    .line 54
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 56
    const-string p2, "Size must be known in advance when using READ_ALL"

    .line 58
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 61
    throw p1
.end method

.method protected final v(Lkotlinx/serialization/encoding/d;ILjava/util/Map;Z)V
    .locals 8
    .param p1    # Lkotlinx/serialization/encoding/d;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Ljava/util/Map;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/serialization/encoding/d;",
            "ITBuilder;Z)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "decoder"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "builder"

    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-virtual {p0}, Lkotlinx/serialization/internal/o1;->a()Lkotlinx/serialization/descriptors/f;

    .line 14
    move-result-object v2

    .line 15
    iget-object v0, p0, Lkotlinx/serialization/internal/o1;->a:Lkotlinx/serialization/j;

    .line 17
    move-object v4, v0

    .line 18
    check-cast v4, Lkotlinx/serialization/e;

    .line 20
    const/4 v7, 0x0

    .line 21
    const/4 v5, 0x0

    .line 22
    const/16 v6, 0x8

    .line 24
    move-object v1, p1

    .line 25
    move v3, p2

    .line 26
    invoke-static/range {v1 .. v7}, Lkotlinx/serialization/encoding/d$b;->d(Lkotlinx/serialization/encoding/d;Lkotlinx/serialization/descriptors/f;ILkotlinx/serialization/e;Ljava/lang/Object;ILjava/lang/Object;)Ljava/lang/Object;

    .line 29
    move-result-object p1

    .line 30
    move-object v0, v1

    .line 31
    if-eqz p4, :cond_1

    .line 33
    invoke-virtual {p0}, Lkotlinx/serialization/internal/o1;->a()Lkotlinx/serialization/descriptors/f;

    .line 36
    move-result-object p2

    .line 37
    invoke-interface {v0, p2}, Lkotlinx/serialization/encoding/d;->u(Lkotlinx/serialization/descriptors/f;)I

    .line 40
    move-result p2

    .line 41
    add-int/lit8 p4, v3, 0x1

    .line 43
    if-ne p2, p4, :cond_0

    .line 45
    :goto_0
    move v2, p2

    .line 46
    goto :goto_1

    .line 47
    :cond_0
    const-string p1, "Value must follow key in a map, index for key: "

    .line 49
    const-string p3, ", returned index for value: "

    .line 51
    invoke-static {p1, v3, p3, p2}, Landroidx/compose/foundation/text/input/j;->a(Ljava/lang/String;ILjava/lang/String;I)Ljava/lang/String;

    .line 54
    move-result-object p1

    .line 55
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 57
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 60
    move-result-object p1

    .line 61
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 64
    throw p2

    .line 65
    :cond_1
    add-int/lit8 p2, v3, 0x1

    .line 67
    goto :goto_0

    .line 68
    :goto_1
    invoke-interface {p3, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 71
    move-result p2

    .line 72
    if-eqz p2, :cond_2

    .line 74
    iget-object p2, p0, Lkotlinx/serialization/internal/o1;->b:Lkotlinx/serialization/j;

    .line 76
    invoke-interface {p2}, Lkotlinx/serialization/j;->a()Lkotlinx/serialization/descriptors/f;

    .line 79
    move-result-object p2

    .line 80
    invoke-interface {p2}, Lkotlinx/serialization/descriptors/f;->U()Lkotlinx/serialization/descriptors/n;

    .line 83
    move-result-object p2

    .line 84
    instance-of p2, p2, Lkotlinx/serialization/descriptors/e;

    .line 86
    if-nez p2, :cond_2

    .line 88
    invoke-virtual {p0}, Lkotlinx/serialization/internal/o1;->a()Lkotlinx/serialization/descriptors/f;

    .line 91
    move-result-object p2

    .line 92
    iget-object p4, p0, Lkotlinx/serialization/internal/o1;->b:Lkotlinx/serialization/j;

    .line 94
    check-cast p4, Lkotlinx/serialization/e;

    .line 96
    invoke-static {p3, p1}, Lkotlin/collections/MapsKt;->K(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;

    .line 99
    move-result-object v1

    .line 100
    invoke-interface {v0, p2, v2, p4, v1}, Lkotlinx/serialization/encoding/d;->o(Lkotlinx/serialization/descriptors/f;ILkotlinx/serialization/e;Ljava/lang/Object;)Ljava/lang/Object;

    .line 103
    move-result-object p2

    .line 104
    goto :goto_2

    .line 105
    :cond_2
    invoke-virtual {p0}, Lkotlinx/serialization/internal/o1;->a()Lkotlinx/serialization/descriptors/f;

    .line 108
    move-result-object v1

    .line 109
    iget-object p2, p0, Lkotlinx/serialization/internal/o1;->b:Lkotlinx/serialization/j;

    .line 111
    move-object v3, p2

    .line 112
    check-cast v3, Lkotlinx/serialization/e;

    .line 114
    const/4 v6, 0x0

    .line 115
    const/4 v4, 0x0

    .line 116
    const/16 v5, 0x8

    .line 118
    invoke-static/range {v0 .. v6}, Lkotlinx/serialization/encoding/d$b;->d(Lkotlinx/serialization/encoding/d;Lkotlinx/serialization/descriptors/f;ILkotlinx/serialization/e;Ljava/lang/Object;ILjava/lang/Object;)Ljava/lang/Object;

    .line 121
    move-result-object p2

    .line 122
    :goto_2
    invoke-interface {p3, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 125
    return-void
.end method

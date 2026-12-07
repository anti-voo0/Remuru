.class public final Landroidx/compose/foundation/text/input/internal/undo/f$a$a;
.super Ljava/lang/Object;
.source "UndoManager.kt"

# interfaces
.implements Landroidx/compose/runtime/saveable/d0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/input/internal/undo/f$a;->a(Landroidx/compose/runtime/saveable/d0;)Landroidx/compose/runtime/saveable/d0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/compose/runtime/saveable/d0<",
        "Landroidx/compose/foundation/text/input/internal/undo/f<",
        "TT;>;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nUndoManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UndoManager.kt\nandroidx/compose/foundation/text/input/internal/undo/UndoManager$Companion$createSaver$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,161:1\n35#2,3:162\n39#2:166\n35#2,5:167\n1#3:165\n*S KotlinDebug\n*F\n+ 1 UndoManager.kt\nandroidx/compose/foundation/text/input/internal/undo/UndoManager$Companion$createSaver$1\n*L\n135#1:162,3\n135#1:166\n136#1:167,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006*\u0001\u0000\u0008\n\u0018\u00002\u0014\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0004\u0012\u00020\u00030\u0001J!\u0010\u0006\u001a\u00020\u0003*\u00020\u00042\u000c\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0002H\u0016\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u001d\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\t\u00a8\u0006\n"
    }
    d2 = {
        "androidx/compose/foundation/text/input/internal/undo/f$a$a",
        "Landroidx/compose/runtime/saveable/d0;",
        "Landroidx/compose/foundation/text/input/internal/undo/f;",
        "",
        "Landroidx/compose/runtime/saveable/h0;",
        "value",
        "d",
        "(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/foundation/text/input/internal/undo/f;)Ljava/lang/Object;",
        "c",
        "(Ljava/lang/Object;)Landroidx/compose/foundation/text/input/internal/undo/f;",
        "foundation"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0xb0
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nUndoManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UndoManager.kt\nandroidx/compose/foundation/text/input/internal/undo/UndoManager$Companion$createSaver$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,161:1\n35#2,3:162\n39#2:166\n35#2,5:167\n1#3:165\n*S KotlinDebug\n*F\n+ 1 UndoManager.kt\nandroidx/compose/foundation/text/input/internal/undo/UndoManager$Companion$createSaver$1\n*L\n135#1:162,3\n135#1:166\n136#1:167,5\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/runtime/saveable/d0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/saveable/d0<",
            "TT;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/compose/runtime/saveable/d0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/saveable/d0<",
            "TT;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/undo/f$a$a;->a:Landroidx/compose/runtime/saveable/d0;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Landroidx/compose/runtime/saveable/h0;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p2, Landroidx/compose/foundation/text/input/internal/undo/f;

    .line 3
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/input/internal/undo/f$a$a;->d(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/foundation/text/input/internal/undo/f;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic b(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/undo/f$a$a;->c(Ljava/lang/Object;)Landroidx/compose/foundation/text/input/internal/undo/f;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public c(Ljava/lang/Object;)Landroidx/compose/foundation/text/input/internal/undo/f;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")",
            "Landroidx/compose/foundation/text/input/internal/undo/f<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    check-cast p1, Ljava/util/List;

    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Ljava/lang/Number;

    .line 15
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 18
    move-result v0

    .line 19
    const/4 v1, 0x1

    .line 20
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Ljava/lang/Number;

    .line 26
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 29
    move-result v1

    .line 30
    const/4 v2, 0x2

    .line 31
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 34
    move-result-object v2

    .line 35
    check-cast v2, Ljava/lang/Number;

    .line 37
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 40
    move-result v2

    .line 41
    iget-object v3, p0, Landroidx/compose/foundation/text/input/internal/undo/f$a$a;->a:Landroidx/compose/runtime/saveable/d0;

    .line 43
    invoke-static {}, Lkotlin/collections/CollectionsKt;->j()Ljava/util/List;

    .line 46
    move-result-object v4

    .line 47
    const/4 v5, 0x3

    .line 48
    move v6, v5

    .line 49
    :goto_0
    add-int/lit8 v7, v1, 0x3

    .line 51
    if-ge v6, v7, :cond_0

    .line 53
    invoke-interface {p1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 56
    move-result-object v7

    .line 57
    invoke-interface {v3, v7}, Landroidx/compose/runtime/saveable/d0;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    move-result-object v7

    .line 61
    invoke-static {v7}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 64
    move-object v8, v4

    .line 65
    check-cast v8, Lkotlin/collections/builders/ListBuilder;

    .line 67
    invoke-virtual {v8, v7}, Lkotlin/collections/builders/ListBuilder;->add(Ljava/lang/Object;)Z

    .line 70
    add-int/lit8 v6, v6, 0x1

    .line 72
    goto :goto_0

    .line 73
    :cond_0
    invoke-static {v4}, Lkotlin/collections/CollectionsKt;->b(Ljava/util/List;)Ljava/util/List;

    .line 76
    move-result-object v3

    .line 77
    iget-object v4, p0, Landroidx/compose/foundation/text/input/internal/undo/f$a$a;->a:Landroidx/compose/runtime/saveable/d0;

    .line 79
    invoke-static {}, Lkotlin/collections/CollectionsKt;->j()Ljava/util/List;

    .line 82
    move-result-object v7

    .line 83
    :goto_1
    add-int v8, v1, v2

    .line 85
    add-int/2addr v8, v5

    .line 86
    if-ge v6, v8, :cond_1

    .line 88
    invoke-interface {p1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 91
    move-result-object v8

    .line 92
    invoke-interface {v4, v8}, Landroidx/compose/runtime/saveable/d0;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 95
    move-result-object v8

    .line 96
    invoke-static {v8}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 99
    move-object v9, v7

    .line 100
    check-cast v9, Lkotlin/collections/builders/ListBuilder;

    .line 102
    invoke-virtual {v9, v8}, Lkotlin/collections/builders/ListBuilder;->add(Ljava/lang/Object;)Z

    .line 105
    add-int/lit8 v6, v6, 0x1

    .line 107
    goto :goto_1

    .line 108
    :cond_1
    invoke-static {v7}, Lkotlin/collections/CollectionsKt;->b(Ljava/util/List;)Ljava/util/List;

    .line 111
    move-result-object p1

    .line 112
    new-instance v1, Landroidx/compose/foundation/text/input/internal/undo/f;

    .line 114
    invoke-direct {v1, v3, p1, v0}, Landroidx/compose/foundation/text/input/internal/undo/f;-><init>(Ljava/util/List;Ljava/util/List;I)V

    .line 117
    return-object v1
.end method

.method public d(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/foundation/text/input/internal/undo/f;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/saveable/h0;",
            "Landroidx/compose/foundation/text/input/internal/undo/f<",
            "TT;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/undo/f$a$a;->a:Landroidx/compose/runtime/saveable/d0;

    .line 3
    invoke-static {}, Lkotlin/collections/CollectionsKt;->j()Ljava/util/List;

    .line 6
    move-result-object v1

    .line 7
    invoke-static {p2}, Landroidx/compose/foundation/text/input/internal/undo/f;->a(Landroidx/compose/foundation/text/input/internal/undo/f;)I

    .line 10
    move-result v2

    .line 11
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 14
    move-result-object v2

    .line 15
    move-object v3, v1

    .line 16
    check-cast v3, Lkotlin/collections/builders/ListBuilder;

    .line 18
    invoke-virtual {v3, v2}, Lkotlin/collections/builders/ListBuilder;->add(Ljava/lang/Object;)Z

    .line 21
    invoke-static {p2}, Landroidx/compose/foundation/text/input/internal/undo/f;->c(Landroidx/compose/foundation/text/input/internal/undo/f;)Landroidx/compose/runtime/snapshots/SnapshotStateList;

    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {v2}, Landroidx/compose/runtime/snapshots/SnapshotStateList;->m()I

    .line 28
    move-result v2

    .line 29
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {v3, v2}, Lkotlin/collections/builders/ListBuilder;->add(Ljava/lang/Object;)Z

    .line 36
    invoke-static {p2}, Landroidx/compose/foundation/text/input/internal/undo/f;->b(Landroidx/compose/foundation/text/input/internal/undo/f;)Landroidx/compose/runtime/snapshots/SnapshotStateList;

    .line 39
    move-result-object v2

    .line 40
    invoke-virtual {v2}, Landroidx/compose/runtime/snapshots/SnapshotStateList;->m()I

    .line 43
    move-result v2

    .line 44
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 47
    move-result-object v2

    .line 48
    invoke-virtual {v3, v2}, Lkotlin/collections/builders/ListBuilder;->add(Ljava/lang/Object;)Z

    .line 51
    invoke-static {p2}, Landroidx/compose/foundation/text/input/internal/undo/f;->c(Landroidx/compose/foundation/text/input/internal/undo/f;)Landroidx/compose/runtime/snapshots/SnapshotStateList;

    .line 54
    move-result-object v2

    .line 55
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 58
    move-result v4

    .line 59
    const/4 v5, 0x0

    .line 60
    move v6, v5

    .line 61
    :goto_0
    if-ge v6, v4, :cond_0

    .line 63
    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 66
    move-result-object v7

    .line 67
    invoke-interface {v0, p1, v7}, Landroidx/compose/runtime/saveable/d0;->a(Landroidx/compose/runtime/saveable/h0;Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    move-result-object v7

    .line 71
    invoke-virtual {v3, v7}, Lkotlin/collections/builders/ListBuilder;->add(Ljava/lang/Object;)Z

    .line 74
    add-int/lit8 v6, v6, 0x1

    .line 76
    goto :goto_0

    .line 77
    :cond_0
    invoke-static {p2}, Landroidx/compose/foundation/text/input/internal/undo/f;->b(Landroidx/compose/foundation/text/input/internal/undo/f;)Landroidx/compose/runtime/snapshots/SnapshotStateList;

    .line 80
    move-result-object p2

    .line 81
    invoke-interface {p2}, Ljava/util/Collection;->size()I

    .line 84
    move-result v2

    .line 85
    :goto_1
    if-ge v5, v2, :cond_1

    .line 87
    invoke-interface {p2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 90
    move-result-object v4

    .line 91
    invoke-interface {v0, p1, v4}, Landroidx/compose/runtime/saveable/d0;->a(Landroidx/compose/runtime/saveable/h0;Ljava/lang/Object;)Ljava/lang/Object;

    .line 94
    move-result-object v4

    .line 95
    invoke-virtual {v3, v4}, Lkotlin/collections/builders/ListBuilder;->add(Ljava/lang/Object;)Z

    .line 98
    add-int/lit8 v5, v5, 0x1

    .line 100
    goto :goto_1

    .line 101
    :cond_1
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->b(Ljava/util/List;)Ljava/util/List;

    .line 104
    move-result-object p1

    .line 105
    return-object p1
.end method

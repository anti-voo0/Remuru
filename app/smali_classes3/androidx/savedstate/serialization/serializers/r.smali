.class public final Landroidx/savedstate/serialization/serializers/r;
.super Ljava/lang/Object;
.source "BuiltInSerializer.android.kt"

# interfaces
.implements Lkotlinx/serialization/j;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/savedstate/serialization/serializers/r$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lkotlinx/serialization/j<",
        "Landroid/util/SparseArray<",
        "TT;>;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nBuiltInSerializer.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BuiltInSerializer.android.kt\nandroidx/savedstate/serialization/serializers/SparseArraySerializer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,421:1\n1#2:422\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u0000*\u0004\u0008\u0000\u0010\u00012\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u00030\u0002:\u0001\u0012B\u0015\u0012\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0008\u001a\u00020\u00072\u000c\u0010\t\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0003H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u001d\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010R \u0010\u0014\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u00110\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u0013R\u001a\u0010\u0019\u001a\u00020\u00158\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0016\u0010\u0017\u001a\u0004\u0008\u0012\u0010\u0018\u00a8\u0006\u001a"
    }
    d2 = {
        "Landroidx/savedstate/serialization/serializers/r;",
        "T",
        "Lkotlinx/serialization/j;",
        "Landroid/util/SparseArray;",
        "elementSerializer",
        "<init>",
        "(Lkotlinx/serialization/j;)V",
        "Lkotlinx/serialization/encoding/h;",
        "encoder",
        "value",
        "",
        "g",
        "(Lkotlinx/serialization/encoding/h;Landroid/util/SparseArray;)V",
        "Lkotlinx/serialization/encoding/f;",
        "decoder",
        "f",
        "(Lkotlinx/serialization/encoding/f;)Landroid/util/SparseArray;",
        "Landroidx/savedstate/serialization/serializers/r$a;",
        "a",
        "Lkotlinx/serialization/j;",
        "surrogateSerializer",
        "Lkotlinx/serialization/descriptors/f;",
        "b",
        "Lkotlinx/serialization/descriptors/f;",
        "()Lkotlinx/serialization/descriptors/f;",
        "descriptor",
        "savedstate_release"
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
        "SMAP\nBuiltInSerializer.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BuiltInSerializer.android.kt\nandroidx/savedstate/serialization/serializers/SparseArraySerializer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,421:1\n1#2:422\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Lkotlinx/serialization/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/serialization/j<",
            "Landroidx/savedstate/serialization/serializers/r$a<",
            "TT;>;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Lkotlinx/serialization/descriptors/f;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lkotlinx/serialization/j;)V
    .locals 1
    .param p1    # Lkotlinx/serialization/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/serialization/j<",
            "TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "elementSerializer"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    sget-object v0, Landroidx/savedstate/serialization/serializers/r$a;->Companion:Landroidx/savedstate/serialization/serializers/r$a$b;

    .line 11
    invoke-virtual {v0, p1}, Landroidx/savedstate/serialization/serializers/r$a$b;->serializer(Lkotlinx/serialization/j;)Lkotlinx/serialization/j;

    .line 14
    move-result-object p1

    .line 15
    iput-object p1, p0, Landroidx/savedstate/serialization/serializers/r;->a:Lkotlinx/serialization/j;

    .line 17
    invoke-interface {p1}, Lkotlinx/serialization/j;->a()Lkotlinx/serialization/descriptors/f;

    .line 20
    move-result-object p1

    .line 21
    iput-object p1, p0, Landroidx/savedstate/serialization/serializers/r;->b:Lkotlinx/serialization/descriptors/f;

    .line 23
    return-void
.end method


# virtual methods
.method public a()Lkotlinx/serialization/descriptors/f;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/savedstate/serialization/serializers/r;->b:Lkotlinx/serialization/descriptors/f;

    .line 3
    return-object v0
.end method

.method public bridge synthetic b(Lkotlinx/serialization/encoding/h;Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    check-cast p2, Landroid/util/SparseArray;

    .line 3
    invoke-virtual {p0, p1, p2}, Landroidx/savedstate/serialization/serializers/r;->g(Lkotlinx/serialization/encoding/h;Landroid/util/SparseArray;)V

    .line 6
    return-void
.end method

.method public bridge synthetic d(Lkotlinx/serialization/encoding/f;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/savedstate/serialization/serializers/r;->f(Lkotlinx/serialization/encoding/f;)Landroid/util/SparseArray;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public f(Lkotlinx/serialization/encoding/f;)Landroid/util/SparseArray;
    .locals 5
    .param p1    # Lkotlinx/serialization/encoding/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/serialization/encoding/f;",
            ")",
            "Landroid/util/SparseArray<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "decoder"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/savedstate/serialization/serializers/r;->a:Lkotlinx/serialization/j;

    .line 8
    check-cast v0, Lkotlinx/serialization/e;

    .line 10
    invoke-interface {p1, v0}, Lkotlinx/serialization/encoding/f;->E(Lkotlinx/serialization/e;)Ljava/lang/Object;

    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Landroidx/savedstate/serialization/serializers/r$a;

    .line 16
    invoke-virtual {p1}, Landroidx/savedstate/serialization/serializers/r$a;->d()Ljava/util/List;

    .line 19
    move-result-object v0

    .line 20
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 23
    move-result v0

    .line 24
    invoke-virtual {p1}, Landroidx/savedstate/serialization/serializers/r$a;->e()Ljava/util/List;

    .line 27
    move-result-object v1

    .line 28
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 31
    move-result v1

    .line 32
    if-ne v0, v1, :cond_1

    .line 34
    new-instance v0, Landroid/util/SparseArray;

    .line 36
    invoke-virtual {p1}, Landroidx/savedstate/serialization/serializers/r$a;->d()Ljava/util/List;

    .line 39
    move-result-object v1

    .line 40
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 43
    move-result v1

    .line 44
    invoke-direct {v0, v1}, Landroid/util/SparseArray;-><init>(I)V

    .line 47
    invoke-virtual {p1}, Landroidx/savedstate/serialization/serializers/r$a;->d()Ljava/util/List;

    .line 50
    move-result-object v1

    .line 51
    check-cast v1, Ljava/util/Collection;

    .line 53
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 56
    move-result v1

    .line 57
    const/4 v2, 0x0

    .line 58
    :goto_0
    if-ge v2, v1, :cond_0

    .line 60
    invoke-virtual {p1}, Landroidx/savedstate/serialization/serializers/r$a;->d()Ljava/util/List;

    .line 63
    move-result-object v3

    .line 64
    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 67
    move-result-object v3

    .line 68
    check-cast v3, Ljava/lang/Number;

    .line 70
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 73
    move-result v3

    .line 74
    invoke-virtual {p1}, Landroidx/savedstate/serialization/serializers/r$a;->e()Ljava/util/List;

    .line 77
    move-result-object v4

    .line 78
    invoke-interface {v4, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 81
    move-result-object v4

    .line 82
    invoke-virtual {v0, v3, v4}, Landroid/util/SparseArray;->append(ILjava/lang/Object;)V

    .line 85
    add-int/lit8 v2, v2, 0x1

    .line 87
    goto :goto_0

    .line 88
    :cond_0
    return-object v0

    .line 89
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 91
    const-string v0, "Failed requirement."

    .line 93
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 96
    throw p1
.end method

.method public g(Lkotlinx/serialization/encoding/h;Landroid/util/SparseArray;)V
    .locals 5
    .param p1    # Lkotlinx/serialization/encoding/h;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroid/util/SparseArray;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/serialization/encoding/h;",
            "Landroid/util/SparseArray<",
            "TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "encoder"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "value"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-virtual {p2}, Landroid/util/SparseArray;->size()I

    .line 14
    move-result v0

    .line 15
    new-instance v1, Ljava/util/ArrayList;

    .line 17
    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 20
    const/4 v2, 0x0

    .line 21
    move v3, v2

    .line 22
    :goto_0
    if-ge v3, v0, :cond_0

    .line 24
    invoke-virtual {p2, v3}, Landroid/util/SparseArray;->keyAt(I)I

    .line 27
    move-result v4

    .line 28
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 31
    move-result-object v4

    .line 32
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 35
    add-int/lit8 v3, v3, 0x1

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    invoke-virtual {p2}, Landroid/util/SparseArray;->size()I

    .line 41
    move-result v0

    .line 42
    new-instance v3, Ljava/util/ArrayList;

    .line 44
    invoke-direct {v3, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 47
    :goto_1
    if-ge v2, v0, :cond_1

    .line 49
    invoke-virtual {p2, v2}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 52
    move-result-object v4

    .line 53
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 56
    add-int/lit8 v2, v2, 0x1

    .line 58
    goto :goto_1

    .line 59
    :cond_1
    new-instance p2, Landroidx/savedstate/serialization/serializers/r$a;

    .line 61
    invoke-direct {p2, v1, v3}, Landroidx/savedstate/serialization/serializers/r$a;-><init>(Ljava/util/List;Ljava/util/List;)V

    .line 64
    iget-object v0, p0, Landroidx/savedstate/serialization/serializers/r;->a:Lkotlinx/serialization/j;

    .line 66
    check-cast v0, Lkotlinx/serialization/b0;

    .line 68
    invoke-interface {p1, v0, p2}, Lkotlinx/serialization/encoding/h;->d(Lkotlinx/serialization/b0;Ljava/lang/Object;)V

    .line 71
    return-void
.end method

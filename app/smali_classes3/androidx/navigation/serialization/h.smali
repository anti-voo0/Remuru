.class public final Landroidx/navigation/serialization/h;
.super Lkotlinx/serialization/encoding/a;
.source "RouteDecoder.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nRouteDecoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RouteDecoder.kt\nandroidx/navigation/serialization/RouteDecoder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,186:1\n1#2:187\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u0001\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0000\u0018\u00002\u00020\u0001B-\u0008\u0016\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0016\u0010\u0008\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00070\u0005\u00a2\u0006\u0004\u0008\t\u0010\nB)\u0008\u0016\u0012\u0006\u0010\u000c\u001a\u00020\u000b\u0012\u0016\u0010\u0008\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00070\u0005\u00a2\u0006\u0004\u0008\t\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0010J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ#\u0010#\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010 2\u000c\u0010\"\u001a\u0008\u0012\u0004\u0012\u00028\u00000!H\u0000\u00a2\u0006\u0004\u0008#\u0010$J#\u0010%\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010 2\u000c\u0010\"\u001a\u0008\u0012\u0004\u0012\u00028\u00000!H\u0016\u00a2\u0006\u0004\u0008%\u0010$R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\'\u0010(R\u0016\u0010,\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008*\u0010+R\u0016\u0010.\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010-R \u00106\u001a\u00020/8\u0016X\u0096\u0004\u00a2\u0006\u0012\n\u0004\u00080\u00101\u0012\u0004\u00084\u00105\u001a\u0004\u00082\u00103\u00a8\u00067"
    }
    d2 = {
        "Landroidx/navigation/serialization/h;",
        "Lkotlinx/serialization/encoding/a;",
        "Landroid/os/Bundle;",
        "Landroidx/savedstate/SavedState;",
        "bundle",
        "",
        "",
        "Landroidx/navigation/g3;",
        "typeMap",
        "<init>",
        "(Landroid/os/Bundle;Ljava/util/Map;)V",
        "Landroidx/lifecycle/m1;",
        "handle",
        "(Landroidx/lifecycle/m1;Ljava/util/Map;)V",
        "",
        "M",
        "()Ljava/lang/Object;",
        "Lkotlinx/serialization/descriptors/f;",
        "descriptor",
        "",
        "u",
        "(Lkotlinx/serialization/descriptors/f;)I",
        "J",
        "",
        "f",
        "()Ljava/lang/Void;",
        "",
        "B",
        "()Z",
        "Lkotlinx/serialization/encoding/f;",
        "v",
        "(Lkotlinx/serialization/descriptors/f;)Lkotlinx/serialization/encoding/f;",
        "T",
        "Lkotlinx/serialization/e;",
        "deserializer",
        "K",
        "(Lkotlinx/serialization/e;)Ljava/lang/Object;",
        "E",
        "Landroidx/navigation/serialization/a;",
        "d",
        "Landroidx/navigation/serialization/a;",
        "store",
        "e",
        "I",
        "elementIndex",
        "Ljava/lang/String;",
        "elementName",
        "Lkotlinx/serialization/modules/f;",
        "g",
        "Lkotlinx/serialization/modules/f;",
        "a",
        "()Lkotlinx/serialization/modules/f;",
        "L",
        "()V",
        "serializersModule",
        "navigation-common_release"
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
        "SMAP\nRouteDecoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RouteDecoder.kt\nandroidx/navigation/serialization/RouteDecoder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,186:1\n1#2:187\n*E\n"
    }
.end annotation


# instance fields
.field private final d:Landroidx/navigation/serialization/a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private e:I

.field private f:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final g:Lkotlinx/serialization/modules/f;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/os/Bundle;Ljava/util/Map;)V
    .locals 1
    .param p1    # Landroid/os/Bundle;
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
            "Landroid/os/Bundle;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Landroidx/navigation/g3<",
            "*>;>;)V"
        }
    .end annotation

    .prologue
    const-string v0, "bundle"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "typeMap"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 2
    iput v0, p0, Landroidx/navigation/serialization/h;->e:I

    .line 3
    const-string v0, ""

    iput-object v0, p0, Landroidx/navigation/serialization/h;->f:Ljava/lang/String;

    .line 4
    invoke-static {}, Lkotlinx/serialization/modules/k;->a()Lkotlinx/serialization/modules/f;

    move-result-object v0

    iput-object v0, p0, Landroidx/navigation/serialization/h;->g:Lkotlinx/serialization/modules/f;

    .line 5
    new-instance v0, Landroidx/navigation/serialization/q;

    invoke-direct {v0, p1, p2}, Landroidx/navigation/serialization/q;-><init>(Landroid/os/Bundle;Ljava/util/Map;)V

    iput-object v0, p0, Landroidx/navigation/serialization/h;->d:Landroidx/navigation/serialization/a;

    return-void
.end method

.method public constructor <init>(Landroidx/lifecycle/m1;Ljava/util/Map;)V
    .locals 1
    .param p1    # Landroidx/lifecycle/m1;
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
            "Landroidx/lifecycle/m1;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Landroidx/navigation/g3<",
            "*>;>;)V"
        }
    .end annotation

    .prologue
    const-string v0, "handle"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "typeMap"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 7
    iput v0, p0, Landroidx/navigation/serialization/h;->e:I

    .line 8
    const-string v0, ""

    iput-object v0, p0, Landroidx/navigation/serialization/h;->f:Ljava/lang/String;

    .line 9
    invoke-static {}, Lkotlinx/serialization/modules/k;->a()Lkotlinx/serialization/modules/f;

    move-result-object v0

    iput-object v0, p0, Landroidx/navigation/serialization/h;->g:Lkotlinx/serialization/modules/f;

    .line 10
    new-instance v0, Landroidx/navigation/serialization/r;

    invoke-direct {v0, p1, p2}, Landroidx/navigation/serialization/r;-><init>(Landroidx/lifecycle/m1;Ljava/util/Map;)V

    iput-object v0, p0, Landroidx/navigation/serialization/h;->d:Landroidx/navigation/serialization/a;

    return-void
.end method

.method public static synthetic L()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private final M()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/serialization/h;->d:Landroidx/navigation/serialization/a;

    .line 3
    iget-object v1, p0, Landroidx/navigation/serialization/h;->f:Ljava/lang/String;

    .line 5
    invoke-virtual {v0, v1}, Landroidx/navigation/serialization/a;->b(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    return-object v0

    .line 12
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 14
    const-string v1, "Unexpected null value for non-nullable argument "

    .line 16
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 19
    iget-object v1, p0, Landroidx/navigation/serialization/h;->f:Ljava/lang/String;

    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    move-result-object v0

    .line 28
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 30
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 33
    move-result-object v0

    .line 34
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 37
    throw v1
.end method


# virtual methods
.method public B()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/serialization/h;->d:Landroidx/navigation/serialization/a;

    .line 3
    iget-object v1, p0, Landroidx/navigation/serialization/h;->f:Ljava/lang/String;

    .line 5
    invoke-virtual {v0, v1}, Landroidx/navigation/serialization/a;->b(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    const/4 v0, 0x1

    .line 12
    return v0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    return v0
.end method

.method public E(Lkotlinx/serialization/e;)Ljava/lang/Object;
    .locals 1
    .param p1    # Lkotlinx/serialization/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlinx/serialization/e<",
            "+TT;>;)TT;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "deserializer"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Landroidx/navigation/serialization/h;->M()Ljava/lang/Object;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public J()Ljava/lang/Object;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/navigation/serialization/h;->M()Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final K(Lkotlinx/serialization/e;)Ljava/lang/Object;
    .locals 1
    .param p1    # Lkotlinx/serialization/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlinx/serialization/e<",
            "+TT;>;)TT;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "deserializer"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-static {p0, p1}, Lkotlinx/serialization/encoding/f$a;->b(Lkotlinx/serialization/encoding/f;Lkotlinx/serialization/e;)Ljava/lang/Object;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public a()Lkotlinx/serialization/modules/f;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/serialization/h;->g:Lkotlinx/serialization/modules/f;

    .line 3
    return-object v0
.end method

.method public f()Ljava/lang/Void;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public u(Lkotlinx/serialization/descriptors/f;)I
    .locals 3
    .param p1    # Lkotlinx/serialization/descriptors/f;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "descriptor"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget v0, p0, Landroidx/navigation/serialization/h;->e:I

    .line 8
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 10
    invoke-interface {p1}, Lkotlinx/serialization/descriptors/f;->e()I

    .line 13
    move-result v1

    .line 14
    if-lt v0, v1, :cond_1

    .line 16
    const/4 p1, -0x1

    .line 17
    return p1

    .line 18
    :cond_1
    invoke-interface {p1, v0}, Lkotlinx/serialization/descriptors/f;->f(I)Ljava/lang/String;

    .line 21
    move-result-object v1

    .line 22
    iget-object v2, p0, Landroidx/navigation/serialization/h;->d:Landroidx/navigation/serialization/a;

    .line 24
    invoke-virtual {v2, v1}, Landroidx/navigation/serialization/a;->a(Ljava/lang/String;)Z

    .line 27
    move-result v2

    .line 28
    if-eqz v2, :cond_0

    .line 30
    iput v0, p0, Landroidx/navigation/serialization/h;->e:I

    .line 32
    iput-object v1, p0, Landroidx/navigation/serialization/h;->f:Ljava/lang/String;

    .line 34
    return v0
.end method

.method public v(Lkotlinx/serialization/descriptors/f;)Lkotlinx/serialization/encoding/f;
    .locals 1
    .param p1    # Lkotlinx/serialization/descriptors/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "descriptor"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-static {p1}, Landroidx/navigation/serialization/p;->v(Lkotlinx/serialization/descriptors/f;)Z

    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-interface {p1, v0}, Lkotlinx/serialization/descriptors/f;->f(I)Ljava/lang/String;

    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, Landroidx/navigation/serialization/h;->f:Ljava/lang/String;

    .line 19
    iput v0, p0, Landroidx/navigation/serialization/h;->e:I

    .line 21
    :cond_0
    return-object p0
.end method

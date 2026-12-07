.class public final Lkotlinx/serialization/d;
.super Ljava/lang/Object;
.source "ContextualSerializer.kt"

# interfaces
.implements Lkotlinx/serialization/j;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lkotlinx/serialization/j<",
        "TT;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0011\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010 \n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0007\u0018\u0000*\u0008\u0008\u0000\u0010\u0002*\u00020\u00012\u0008\u0012\u0004\u0012\u00028\u00000\u0003B7\u0012\u000c\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003\u0012\u0010\u0010\u0008\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00030\u0007\u00a2\u0006\u0004\u0008\t\u0010\nB\u0017\u0008\u0016\u0012\u000c\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0004\u00a2\u0006\u0004\u0008\t\u0010\u000bJ\u001d\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\r\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00028\u0000H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019R\u001a\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010\u001bR\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u001cR\u001e\u0010\u0008\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00030\u001d8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010\u001fR\u001a\u0010#\u001a\u00020 8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0018\u0010!\u001a\u0004\u0008\u001a\u0010\"\u00a8\u0006$"
    }
    d2 = {
        "Lkotlinx/serialization/d;",
        "",
        "T",
        "Lkotlinx/serialization/j;",
        "Lkotlin/reflect/KClass;",
        "serializableClass",
        "fallbackSerializer",
        "",
        "typeArgumentsSerializers",
        "<init>",
        "(Lkotlin/reflect/KClass;Lkotlinx/serialization/j;[Lkotlinx/serialization/j;)V",
        "(Lkotlin/reflect/KClass;)V",
        "Lkotlinx/serialization/modules/f;",
        "serializersModule",
        "h",
        "(Lkotlinx/serialization/modules/f;)Lkotlinx/serialization/j;",
        "Lkotlinx/serialization/encoding/h;",
        "encoder",
        "value",
        "",
        "b",
        "(Lkotlinx/serialization/encoding/h;Ljava/lang/Object;)V",
        "Lkotlinx/serialization/encoding/f;",
        "decoder",
        "d",
        "(Lkotlinx/serialization/encoding/f;)Ljava/lang/Object;",
        "a",
        "Lkotlin/reflect/KClass;",
        "Lkotlinx/serialization/j;",
        "",
        "c",
        "Ljava/util/List;",
        "Lkotlinx/serialization/descriptors/f;",
        "Lkotlinx/serialization/descriptors/f;",
        "()Lkotlinx/serialization/descriptors/f;",
        "descriptor",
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

.annotation runtime Lkotlinx/serialization/g;
.end annotation


# instance fields
.field private final a:Lkotlin/reflect/KClass;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/reflect/KClass<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Lkotlinx/serialization/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/serialization/j<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private final c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lkotlinx/serialization/j<",
            "*>;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Lkotlinx/serialization/descriptors/f;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lkotlin/reflect/KClass;)V
    .locals 2
    .param p1    # Lkotlin/reflect/KClass;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/reflect/KClass<",
            "TT;>;)V"
        }
    .end annotation

    .prologue
    const-string v0, "serializableClass"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 7
    sget-object v1, Lkotlinx/serialization/internal/n2;->a:[Lkotlinx/serialization/j;

    invoke-direct {p0, p1, v0, v1}, Lkotlinx/serialization/d;-><init>(Lkotlin/reflect/KClass;Lkotlinx/serialization/j;[Lkotlinx/serialization/j;)V

    return-void
.end method

.method public constructor <init>(Lkotlin/reflect/KClass;Lkotlinx/serialization/j;[Lkotlinx/serialization/j;)V
    .locals 2
    .param p1    # Lkotlin/reflect/KClass;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlinx/serialization/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # [Lkotlinx/serialization/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/reflect/KClass<",
            "TT;>;",
            "Lkotlinx/serialization/j<",
            "TT;>;[",
            "Lkotlinx/serialization/j<",
            "*>;)V"
        }
    .end annotation

    .prologue
    const-string v0, "serializableClass"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "typeArgumentsSerializers"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lkotlinx/serialization/d;->a:Lkotlin/reflect/KClass;

    .line 3
    iput-object p2, p0, Lkotlinx/serialization/d;->b:Lkotlinx/serialization/j;

    .line 4
    invoke-static {p3}, Lkotlin/collections/ArraysKt;->t([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p2

    iput-object p2, p0, Lkotlinx/serialization/d;->c:Ljava/util/List;

    .line 5
    sget-object p2, Lkotlinx/serialization/descriptors/n$a;->a:Lkotlinx/serialization/descriptors/n$a;

    const/4 p3, 0x0

    new-array p3, p3, [Lkotlinx/serialization/descriptors/f;

    new-instance v0, Lkotlinx/serialization/c;

    invoke-direct {v0, p0}, Lkotlinx/serialization/c;-><init>(Lkotlinx/serialization/d;)V

    const-string v1, "kotlinx.serialization.ContextualSerializer"

    invoke-static {v1, p2, p3, v0}, Lkotlinx/serialization/descriptors/m;->h(Ljava/lang/String;Lkotlinx/serialization/descriptors/n;[Lkotlinx/serialization/descriptors/f;Lkotlin/jvm/functions/Function1;)Lkotlinx/serialization/descriptors/f;

    move-result-object p2

    .line 6
    invoke-static {p2, p1}, Lkotlinx/serialization/descriptors/b;->e(Lkotlinx/serialization/descriptors/f;Lkotlin/reflect/KClass;)Lkotlinx/serialization/descriptors/f;

    move-result-object p1

    iput-object p1, p0, Lkotlinx/serialization/d;->d:Lkotlinx/serialization/descriptors/f;

    return-void
.end method

.method public static synthetic f(Lkotlinx/serialization/d;Lkotlinx/serialization/descriptors/a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Lkotlinx/serialization/d;->g(Lkotlinx/serialization/d;Lkotlinx/serialization/descriptors/a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final g(Lkotlinx/serialization/d;Lkotlinx/serialization/descriptors/a;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    const-string v0, "$this$buildSerialDescriptor"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object p0, p0, Lkotlinx/serialization/d;->b:Lkotlinx/serialization/j;

    .line 8
    if-eqz p0, :cond_0

    .line 10
    invoke-interface {p0}, Lkotlinx/serialization/j;->a()Lkotlinx/serialization/descriptors/f;

    .line 13
    move-result-object p0

    .line 14
    if-eqz p0, :cond_0

    .line 16
    invoke-interface {p0}, Lkotlinx/serialization/descriptors/f;->getAnnotations()Ljava/util/List;

    .line 19
    move-result-object p0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 p0, 0x0

    .line 22
    :goto_0
    if-nez p0, :cond_1

    .line 24
    sget-object p0, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 26
    :cond_1
    invoke-virtual {p1, p0}, Lkotlinx/serialization/descriptors/a;->l(Ljava/util/List;)V

    .line 29
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    return-object p0
.end method

.method private final h(Lkotlinx/serialization/modules/f;)Lkotlinx/serialization/j;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/serialization/modules/f;",
            ")",
            "Lkotlinx/serialization/j<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lkotlinx/serialization/d;->a:Lkotlin/reflect/KClass;

    .line 3
    iget-object v1, p0, Lkotlinx/serialization/d;->c:Ljava/util/List;

    .line 5
    invoke-virtual {p1, v0, v1}, Lkotlinx/serialization/modules/f;->c(Lkotlin/reflect/KClass;Ljava/util/List;)Lkotlinx/serialization/j;

    .line 8
    move-result-object p1

    .line 9
    if-nez p1, :cond_1

    .line 11
    iget-object p1, p0, Lkotlinx/serialization/d;->b:Lkotlinx/serialization/j;

    .line 13
    if-eqz p1, :cond_0

    .line 15
    return-object p1

    .line 16
    :cond_0
    iget-object p1, p0, Lkotlinx/serialization/d;->a:Lkotlin/reflect/KClass;

    .line 18
    invoke-static {p1}, Lkotlinx/serialization/internal/f2;->j(Lkotlin/reflect/KClass;)Ljava/lang/Void;

    .line 21
    const/4 p1, 0x0

    .line 22
    throw p1

    .line 23
    :cond_1
    return-object p1
.end method


# virtual methods
.method public a()Lkotlinx/serialization/descriptors/f;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lkotlinx/serialization/d;->d:Lkotlinx/serialization/descriptors/f;

    .line 3
    return-object v0
.end method

.method public b(Lkotlinx/serialization/encoding/h;Ljava/lang/Object;)V
    .locals 1
    .param p1    # Lkotlinx/serialization/encoding/h;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/serialization/encoding/h;",
            "TT;)V"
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
    invoke-interface {p1}, Lkotlinx/serialization/encoding/h;->a()Lkotlinx/serialization/modules/f;

    .line 14
    move-result-object v0

    .line 15
    invoke-direct {p0, v0}, Lkotlinx/serialization/d;->h(Lkotlinx/serialization/modules/f;)Lkotlinx/serialization/j;

    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lkotlinx/serialization/b0;

    .line 21
    invoke-interface {p1, v0, p2}, Lkotlinx/serialization/encoding/h;->d(Lkotlinx/serialization/b0;Ljava/lang/Object;)V

    .line 24
    return-void
.end method

.method public d(Lkotlinx/serialization/encoding/f;)Ljava/lang/Object;
    .locals 1
    .param p1    # Lkotlinx/serialization/encoding/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/serialization/encoding/f;",
            ")TT;"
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
    invoke-interface {p1}, Lkotlinx/serialization/encoding/f;->a()Lkotlinx/serialization/modules/f;

    .line 9
    move-result-object v0

    .line 10
    invoke-direct {p0, v0}, Lkotlinx/serialization/d;->h(Lkotlinx/serialization/modules/f;)Lkotlinx/serialization/j;

    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Lkotlinx/serialization/e;

    .line 16
    invoke-interface {p1, v0}, Lkotlinx/serialization/encoding/f;->E(Lkotlinx/serialization/e;)Ljava/lang/Object;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

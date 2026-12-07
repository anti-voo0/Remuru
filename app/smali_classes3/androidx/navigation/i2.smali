.class public Landroidx/navigation/i2;
.super Landroidx/navigation/c2;
.source "NavGraphBuilder.android.kt"


# annotations
.annotation runtime Landroidx/navigation/d2;
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/navigation/c2<",
        "Landroidx/navigation/g2;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nNavGraphBuilder.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavGraphBuilder.android.kt\nandroidx/navigation/NavGraphBuilder\n+ 2 NavigatorProvider.android.kt\nandroidx/navigation/NavigatorProviderKt__NavigatorProvider_androidKt\n*L\n1#1,175:1\n115#2:176\n115#2:177\n115#2:178\n115#2:179\n*S KotlinDebug\n*F\n+ 1 NavGraphBuilder.android.kt\nandroidx/navigation/NavGraphBuilder\n*L\n100#1:176\n109#1:177\n119#1:178\n129#1:179\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0018\n\u0002\u0010!\n\u0002\u0008\u0004\u0008\u0017\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B%\u0008\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0008\u0008\u0001\u0010\u0006\u001a\u00020\u0005\u0012\u0008\u0008\u0001\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0008\u0010\tB#\u0008\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\n\u0012\u0008\u0010\u000b\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0004\u0008\u0008\u0010\u000cBH\u0008\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\u0010\u0007\u001a\u0006\u0012\u0002\u0008\u00030\r\u0012\u000c\u0010\u000b\u001a\u0008\u0012\u0002\u0008\u0003\u0018\u00010\r\u0012\u001b\u0010\u0012\u001a\u0017\u0012\u0004\u0012\u00020\u000f\u0012\r\u0012\u000b\u0012\u0002\u0008\u00030\u0010\u00a2\u0006\u0002\u0008\u00110\u000e\u00a2\u0006\u0004\u0008\u0008\u0010\u0013BD\u0008\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0014\u0012\u000c\u0010\u000b\u001a\u0008\u0012\u0002\u0008\u0003\u0018\u00010\r\u0012\u001b\u0010\u0012\u001a\u0017\u0012\u0004\u0012\u00020\u000f\u0012\r\u0012\u000b\u0012\u0002\u0008\u00030\u0010\u00a2\u0006\u0002\u0008\u00110\u000e\u00a2\u0006\u0004\u0008\u0008\u0010\u0015J%\u0010\u001a\u001a\u00020\u0019\"\u0008\u0008\u0000\u0010\u0017*\u00020\u00162\u000c\u0010\u0018\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0001\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0014\u0010\u001c\u001a\u00020\u0019*\u00020\u0016H\u0086\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u0016\u00a2\u0006\u0004\u0008\u001f\u0010\u001dJ\u000f\u0010 \u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008 \u0010!R\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\"\u0010#\u001a\u0004\u0008$\u0010%R\u0016\u0010(\u001a\u00020\u00058\u0002@\u0002X\u0083\u000e\u00a2\u0006\u0006\n\u0004\u0008&\u0010\'R\u0018\u0010+\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008)\u0010*R\u001c\u0010.\u001a\u0008\u0012\u0002\u0008\u0003\u0018\u00010\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008,\u0010-R\u0018\u00101\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008/\u00100R\u001a\u00105\u001a\u0008\u0012\u0004\u0012\u00020\u0016028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00083\u00104\u00a8\u00066"
    }
    d2 = {
        "Landroidx/navigation/i2;",
        "Landroidx/navigation/c2;",
        "Landroidx/navigation/g2;",
        "Landroidx/navigation/u3;",
        "provider",
        "",
        "id",
        "startDestination",
        "<init>",
        "(Landroidx/navigation/u3;II)V",
        "",
        "route",
        "(Landroidx/navigation/u3;Ljava/lang/String;Ljava/lang/String;)V",
        "Lkotlin/reflect/KClass;",
        "",
        "Lkotlin/reflect/KType;",
        "Landroidx/navigation/g3;",
        "Lkotlin/jvm/JvmSuppressWildcards;",
        "typeMap",
        "(Landroidx/navigation/u3;Lkotlin/reflect/KClass;Lkotlin/reflect/KClass;Ljava/util/Map;)V",
        "",
        "(Landroidx/navigation/u3;Ljava/lang/Object;Lkotlin/reflect/KClass;Ljava/util/Map;)V",
        "Landroidx/navigation/a2;",
        "D",
        "navDestination",
        "",
        "u",
        "(Landroidx/navigation/c2;)V",
        "w",
        "(Landroidx/navigation/a2;)V",
        "destination",
        "r",
        "s",
        "()Landroidx/navigation/g2;",
        "i",
        "Landroidx/navigation/u3;",
        "v",
        "()Landroidx/navigation/u3;",
        "j",
        "I",
        "startDestinationId",
        "k",
        "Ljava/lang/String;",
        "startDestinationRoute",
        "l",
        "Lkotlin/reflect/KClass;",
        "startDestinationClass",
        "m",
        "Ljava/lang/Object;",
        "startDestinationObject",
        "",
        "n",
        "Ljava/util/List;",
        "destinations",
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
        "SMAP\nNavGraphBuilder.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavGraphBuilder.android.kt\nandroidx/navigation/NavGraphBuilder\n+ 2 NavigatorProvider.android.kt\nandroidx/navigation/NavigatorProviderKt__NavigatorProvider_androidKt\n*L\n1#1,175:1\n115#2:176\n115#2:177\n115#2:178\n115#2:179\n*S KotlinDebug\n*F\n+ 1 NavGraphBuilder.android.kt\nandroidx/navigation/NavGraphBuilder\n*L\n100#1:176\n109#1:177\n119#1:178\n129#1:179\n*E\n"
    }
.end annotation


# instance fields
.field private final i:Landroidx/navigation/u3;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private j:I
    .annotation build Landroidx/annotation/d0;
    .end annotation
.end field

.field private k:Ljava/lang/String;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private l:Lkotlin/reflect/KClass;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/reflect/KClass<",
            "*>;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private m:Ljava/lang/Object;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final n:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/navigation/a2;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/navigation/u3;II)V
    .locals 1
    .param p1    # Landroidx/navigation/u3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Landroidx/annotation/d0;
        .end annotation
    .end param
    .param p3    # I
        .annotation build Landroidx/annotation/d0;
        .end annotation
    .end param
    .annotation runtime Lkotlin/Deprecated;
        message = "Use routes to build your NavGraph instead"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "NavGraphBuilder(provider, startDestination = startDestination.toString(), route = id.toString())"
            imports = {}
        .end subannotation
    .end annotation

    .prologue
    const-string v0, "provider"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    const-class v0, Landroidx/navigation/q2;

    .line 2
    invoke-virtual {p1, v0}, Landroidx/navigation/u3;->e(Ljava/lang/Class;)Landroidx/navigation/t3;

    move-result-object v0

    .line 3
    invoke-direct {p0, v0, p2}, Landroidx/navigation/c2;-><init>(Landroidx/navigation/t3;I)V

    .line 4
    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    iput-object p2, p0, Landroidx/navigation/i2;->n:Ljava/util/List;

    .line 5
    iput-object p1, p0, Landroidx/navigation/i2;->i:Landroidx/navigation/u3;

    .line 6
    iput p3, p0, Landroidx/navigation/i2;->j:I

    return-void
.end method

.method public constructor <init>(Landroidx/navigation/u3;Ljava/lang/Object;Lkotlin/reflect/KClass;Ljava/util/Map;)V
    .locals 1
    .param p1    # Landroidx/navigation/u3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/reflect/KClass;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Ljava/util/Map;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/navigation/u3;",
            "Ljava/lang/Object;",
            "Lkotlin/reflect/KClass<",
            "*>;",
            "Ljava/util/Map<",
            "Lkotlin/reflect/KType;",
            "Landroidx/navigation/g3<",
            "*>;>;)V"
        }
    .end annotation

    .prologue
    const-string v0, "provider"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "startDestination"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "typeMap"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    const-class v0, Landroidx/navigation/q2;

    .line 20
    invoke-virtual {p1, v0}, Landroidx/navigation/u3;->e(Ljava/lang/Class;)Landroidx/navigation/t3;

    move-result-object v0

    .line 21
    invoke-direct {p0, v0, p3, p4}, Landroidx/navigation/c2;-><init>(Landroidx/navigation/t3;Lkotlin/reflect/KClass;Ljava/util/Map;)V

    .line 22
    new-instance p3, Ljava/util/ArrayList;

    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    iput-object p3, p0, Landroidx/navigation/i2;->n:Ljava/util/List;

    .line 23
    iput-object p1, p0, Landroidx/navigation/i2;->i:Landroidx/navigation/u3;

    .line 24
    iput-object p2, p0, Landroidx/navigation/i2;->m:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroidx/navigation/u3;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1
    .param p1    # Landroidx/navigation/u3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    const-string v0, "provider"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "startDestination"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    const-class v0, Landroidx/navigation/q2;

    .line 8
    invoke-virtual {p1, v0}, Landroidx/navigation/u3;->e(Ljava/lang/Class;)Landroidx/navigation/t3;

    move-result-object v0

    .line 9
    invoke-direct {p0, v0, p3}, Landroidx/navigation/c2;-><init>(Landroidx/navigation/t3;Ljava/lang/String;)V

    .line 10
    new-instance p3, Ljava/util/ArrayList;

    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    iput-object p3, p0, Landroidx/navigation/i2;->n:Ljava/util/List;

    .line 11
    iput-object p1, p0, Landroidx/navigation/i2;->i:Landroidx/navigation/u3;

    .line 12
    iput-object p2, p0, Landroidx/navigation/i2;->k:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroidx/navigation/u3;Lkotlin/reflect/KClass;Lkotlin/reflect/KClass;Ljava/util/Map;)V
    .locals 1
    .param p1    # Landroidx/navigation/u3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/reflect/KClass;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/reflect/KClass;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Ljava/util/Map;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/navigation/u3;",
            "Lkotlin/reflect/KClass<",
            "*>;",
            "Lkotlin/reflect/KClass<",
            "*>;",
            "Ljava/util/Map<",
            "Lkotlin/reflect/KType;",
            "Landroidx/navigation/g3<",
            "*>;>;)V"
        }
    .end annotation

    .prologue
    const-string v0, "provider"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "startDestination"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "typeMap"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    const-class v0, Landroidx/navigation/q2;

    .line 14
    invoke-virtual {p1, v0}, Landroidx/navigation/u3;->e(Ljava/lang/Class;)Landroidx/navigation/t3;

    move-result-object v0

    .line 15
    invoke-direct {p0, v0, p3, p4}, Landroidx/navigation/c2;-><init>(Landroidx/navigation/t3;Lkotlin/reflect/KClass;Ljava/util/Map;)V

    .line 16
    new-instance p3, Ljava/util/ArrayList;

    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    iput-object p3, p0, Landroidx/navigation/i2;->n:Ljava/util/List;

    .line 17
    iput-object p1, p0, Landroidx/navigation/i2;->i:Landroidx/navigation/u3;

    .line 18
    iput-object p2, p0, Landroidx/navigation/i2;->l:Lkotlin/reflect/KClass;

    return-void
.end method

.method public static synthetic q(Landroidx/navigation/a2;)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/navigation/i2;->t(Landroidx/navigation/a2;)Ljava/lang/String;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final t(Landroidx/navigation/a2;)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const-string v0, "it"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p0}, Landroidx/navigation/a2;->O()Ljava/lang/String;

    .line 9
    move-result-object p0

    .line 10
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 13
    return-object p0
.end method


# virtual methods
.method public bridge synthetic d()Landroidx/navigation/a2;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/navigation/i2;->s()Landroidx/navigation/g2;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final r(Landroidx/navigation/a2;)V
    .locals 1
    .param p1    # Landroidx/navigation/a2;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "destination"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/navigation/i2;->n:Ljava/util/List;

    .line 8
    check-cast v0, Ljava/util/Collection;

    .line 10
    invoke-interface {v0, p1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 13
    return-void
.end method

.method public s()Landroidx/navigation/g2;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0}, Landroidx/navigation/c2;->d()Landroidx/navigation/a2;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroidx/navigation/g2;

    .line 7
    iget-object v1, p0, Landroidx/navigation/i2;->n:Ljava/util/List;

    .line 9
    check-cast v1, Ljava/util/Collection;

    .line 11
    invoke-virtual {v0, v1}, Landroidx/navigation/g2;->x0(Ljava/util/Collection;)V

    .line 14
    iget v1, p0, Landroidx/navigation/i2;->j:I

    .line 16
    if-nez v1, :cond_1

    .line 18
    iget-object v2, p0, Landroidx/navigation/i2;->k:Ljava/lang/String;

    .line 20
    if-nez v2, :cond_1

    .line 22
    iget-object v2, p0, Landroidx/navigation/i2;->l:Lkotlin/reflect/KClass;

    .line 24
    if-nez v2, :cond_1

    .line 26
    iget-object v2, p0, Landroidx/navigation/i2;->m:Ljava/lang/Object;

    .line 28
    if-nez v2, :cond_1

    .line 30
    invoke-virtual {p0}, Landroidx/navigation/c2;->n()Ljava/lang/String;

    .line 33
    move-result-object v0

    .line 34
    if-eqz v0, :cond_0

    .line 36
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 38
    const-string v1, "You must set a start destination route"

    .line 40
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 43
    throw v0

    .line 44
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 46
    const-string v1, "You must set a start destination id"

    .line 48
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    throw v0

    .line 52
    :cond_1
    iget-object v2, p0, Landroidx/navigation/i2;->k:Ljava/lang/String;

    .line 54
    if-eqz v2, :cond_2

    .line 56
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 59
    invoke-virtual {v0, v2}, Landroidx/navigation/g2;->c1(Ljava/lang/String;)V

    .line 62
    return-object v0

    .line 63
    :cond_2
    iget-object v2, p0, Landroidx/navigation/i2;->l:Lkotlin/reflect/KClass;

    .line 65
    if-eqz v2, :cond_3

    .line 67
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 70
    invoke-static {v2}, Lkotlinx/serialization/k0;->i(Lkotlin/reflect/KClass;)Lkotlinx/serialization/j;

    .line 73
    move-result-object v1

    .line 74
    new-instance v2, Landroidx/navigation/h2;

    .line 76
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 79
    invoke-virtual {v0, v1, v2}, Landroidx/navigation/g2;->e1(Lkotlinx/serialization/j;Lkotlin/jvm/functions/Function1;)V

    .line 82
    return-object v0

    .line 83
    :cond_3
    iget-object v2, p0, Landroidx/navigation/i2;->m:Ljava/lang/Object;

    .line 85
    if-eqz v2, :cond_4

    .line 87
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 90
    invoke-virtual {v0, v2}, Landroidx/navigation/g2;->a1(Ljava/lang/Object;)V

    .line 93
    return-object v0

    .line 94
    :cond_4
    invoke-virtual {v0, v1}, Landroidx/navigation/g2;->Z0(I)V

    .line 97
    return-object v0
.end method

.method public final u(Landroidx/navigation/c2;)V
    .locals 1
    .param p1    # Landroidx/navigation/c2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<D:",
            "Landroidx/navigation/a2;",
            ">(",
            "Landroidx/navigation/c2<",
            "+TD;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "navDestination"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/navigation/i2;->n:Ljava/util/List;

    .line 8
    check-cast v0, Ljava/util/Collection;

    .line 10
    invoke-virtual {p1}, Landroidx/navigation/c2;->d()Landroidx/navigation/a2;

    .line 13
    move-result-object p1

    .line 14
    invoke-interface {v0, p1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 17
    return-void
.end method

.method public final v()Landroidx/navigation/u3;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/i2;->i:Landroidx/navigation/u3;

    .line 3
    return-object v0
.end method

.method public final w(Landroidx/navigation/a2;)V
    .locals 1
    .param p1    # Landroidx/navigation/a2;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p0, p1}, Landroidx/navigation/i2;->r(Landroidx/navigation/a2;)V

    .line 9
    return-void
.end method

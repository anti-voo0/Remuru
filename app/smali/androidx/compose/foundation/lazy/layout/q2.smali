.class final Landroidx/compose/foundation/lazy/layout/q2;
.super Ljava/lang/Object;
.source "LazySaveableStateHolder.kt"

# interfaces
.implements Landroidx/compose/runtime/saveable/w;
.implements Landroidx/compose/runtime/saveable/n;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/lazy/layout/q2$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLazySaveableStateHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazySaveableStateHolder.kt\nandroidx/compose/foundation/lazy/layout/LazySaveableStateHolder\n+ 2 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,97:1\n231#2,3:98\n200#2,7:101\n211#2,3:109\n214#2,9:113\n234#2:122\n1399#3:108\n1270#3:112\n1047#4,6:123\n68#5,5:129\n*S KotlinDebug\n*F\n+ 1 LazySaveableStateHolder.kt\nandroidx/compose/foundation/lazy/layout/LazySaveableStateHolder\n*L\n70#1:98,3\n70#1:101,7\n70#1:109,3\n70#1:113,9\n70#1:122\n70#1:108\n70#1:112\n77#1:123,6\n79#1:129,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0002\u0018\u0000 \u00172\u00020\u00012\u00020\u0002:\u0001!B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006B9\u0008\u0016\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0001\u0012\u001c\u0010\u000c\u001a\u0018\u0012\u0004\u0012\u00020\t\u0012\u000c\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n\u0018\u00010\u0008\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\rJ#\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\u000c\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n0\u0008H\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ*\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000b2\u0011\u0010\u0014\u001a\r\u0012\u0004\u0012\u00020\u00120\u0011\u00a2\u0006\u0002\u0008\u0013H\u0017\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u001a\u0010\u0019\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\tH\u0096\u0001\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ(\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\t2\u000e\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0011H\u0096\u0001\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u0018\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u000bH\u0096\u0001\u00a2\u0006\u0004\u0008!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008!\u0010#R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010$R\u001a\u0010\'\u001a\u0008\u0012\u0004\u0012\u00020\u000b0%8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010&\u00a8\u0006("
    }
    d2 = {
        "Landroidx/compose/foundation/lazy/layout/q2;",
        "Landroidx/compose/runtime/saveable/w;",
        "Landroidx/compose/runtime/saveable/n;",
        "wrappedRegistry",
        "wrappedHolder",
        "<init>",
        "(Landroidx/compose/runtime/saveable/w;Landroidx/compose/runtime/saveable/n;)V",
        "parentRegistry",
        "",
        "",
        "",
        "",
        "restoredValues",
        "(Landroidx/compose/runtime/saveable/w;Ljava/util/Map;Landroidx/compose/runtime/saveable/n;)V",
        "c",
        "()Ljava/util/Map;",
        "key",
        "Lkotlin/Function0;",
        "",
        "Landroidx/compose/runtime/q;",
        "content",
        "e",
        "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V",
        "d",
        "(Ljava/lang/Object;)V",
        "f",
        "(Ljava/lang/String;)Ljava/lang/Object;",
        "valueProvider",
        "Landroidx/compose/runtime/saveable/w$a;",
        "b",
        "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/saveable/w$a;",
        "value",
        "",
        "a",
        "(Ljava/lang/Object;)Z",
        "Landroidx/compose/runtime/saveable/w;",
        "Landroidx/compose/runtime/saveable/n;",
        "Landroidx/collection/s2;",
        "Landroidx/collection/s2;",
        "previouslyComposedKeys",
        "foundation"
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
        "SMAP\nLazySaveableStateHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazySaveableStateHolder.kt\nandroidx/compose/foundation/lazy/layout/LazySaveableStateHolder\n+ 2 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,97:1\n231#2,3:98\n200#2,7:101\n211#2,3:109\n214#2,9:113\n234#2:122\n1399#3:108\n1270#3:112\n1047#4,6:123\n68#5,5:129\n*S KotlinDebug\n*F\n+ 1 LazySaveableStateHolder.kt\nandroidx/compose/foundation/lazy/layout/LazySaveableStateHolder\n*L\n70#1:98,3\n70#1:101,7\n70#1:109,3\n70#1:113,9\n70#1:122\n70#1:108\n70#1:112\n77#1:123,6\n79#1:129,5\n*E\n"
    }
.end annotation


# static fields
.field public static final d:Landroidx/compose/foundation/lazy/layout/q2$a;
    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final a:Landroidx/compose/runtime/saveable/w;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/runtime/saveable/n;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/collection/s2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/s2<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/lazy/layout/q2$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/foundation/lazy/layout/q2;->d:Landroidx/compose/foundation/lazy/layout/q2$a;

    .line 8
    return-void
.end method

.method public constructor <init>(Landroidx/compose/runtime/saveable/w;Landroidx/compose/runtime/saveable/n;)V
    .locals 0
    .param p1    # Landroidx/compose/runtime/saveable/w;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/saveable/n;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/q2;->a:Landroidx/compose/runtime/saveable/w;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/lazy/layout/q2;->b:Landroidx/compose/runtime/saveable/n;

    .line 4
    invoke-static {}, Landroidx/collection/k3;->b()Landroidx/collection/s2;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/q2;->c:Landroidx/collection/s2;

    return-void
.end method

.method public constructor <init>(Landroidx/compose/runtime/saveable/w;Ljava/util/Map;Landroidx/compose/runtime/saveable/n;)V
    .locals 1
    .param p1    # Landroidx/compose/runtime/saveable/w;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Ljava/util/Map;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/saveable/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/saveable/w;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/util/List<",
            "+",
            "Ljava/lang/Object;",
            ">;>;",
            "Landroidx/compose/runtime/saveable/n;",
            ")V"
        }
    .end annotation

    .prologue
    .line 5
    new-instance v0, Landroidx/compose/foundation/lazy/layout/n2;

    invoke-direct {v0, p1}, Landroidx/compose/foundation/lazy/layout/n2;-><init>(Landroidx/compose/runtime/saveable/w;)V

    invoke-static {p2, v0}, Landroidx/compose/runtime/saveable/z;->c(Ljava/util/Map;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/saveable/w;

    move-result-object p1

    .line 6
    invoke-direct {p0, p1, p3}, Landroidx/compose/foundation/lazy/layout/q2;-><init>(Landroidx/compose/runtime/saveable/w;Landroidx/compose/runtime/saveable/n;)V

    return-void
.end method

.method public static synthetic g(Landroidx/compose/runtime/saveable/w;Ljava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/lazy/layout/q2;->l(Landroidx/compose/runtime/saveable/w;Ljava/lang/Object;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic h(Landroidx/compose/foundation/lazy/layout/q2;Ljava/lang/Object;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/lazy/layout/q2;->j(Landroidx/compose/foundation/lazy/layout/q2;Ljava/lang/Object;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic i(Landroidx/compose/foundation/lazy/layout/q2;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/compose/foundation/lazy/layout/q2;->k(Landroidx/compose/foundation/lazy/layout/q2;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final j(Landroidx/compose/foundation/lazy/layout/q2;Ljava/lang/Object;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;
    .locals 0

    .prologue
    .line 1
    iget-object p2, p0, Landroidx/compose/foundation/lazy/layout/q2;->c:Landroidx/collection/s2;

    .line 3
    invoke-virtual {p2, p1}, Landroidx/collection/s2;->W(Ljava/lang/Object;)V

    .line 6
    new-instance p2, Landroidx/compose/foundation/lazy/layout/q2$b;

    .line 8
    invoke-direct {p2, p0, p1}, Landroidx/compose/foundation/lazy/layout/q2$b;-><init>(Landroidx/compose/foundation/lazy/layout/q2;Ljava/lang/Object;)V

    .line 11
    return-object p2
.end method

.method private static final k(Landroidx/compose/foundation/lazy/layout/q2;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    or-int/lit8 p3, p3, 0x1

    .line 3
    invoke-static {p3}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result p3

    .line 7
    invoke-virtual {p0, p1, p2, p4, p3}, Landroidx/compose/foundation/lazy/layout/q2;->e(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    return-object p0
.end method

.method private static final l(Landroidx/compose/runtime/saveable/w;Ljava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    if-eqz p0, :cond_0

    .line 3
    invoke-interface {p0, p1}, Landroidx/compose/runtime/saveable/w;->a(Ljava/lang/Object;)Z

    .line 6
    move-result p0

    .line 7
    return p0

    .line 8
    :cond_0
    const/4 p0, 0x1

    .line 9
    return p0
.end method

.method public static final synthetic m(Landroidx/compose/foundation/lazy/layout/q2;)Landroidx/collection/s2;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/lazy/layout/q2;->c:Landroidx/collection/s2;

    .line 3
    return-object p0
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
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/q2;->a:Landroidx/compose/runtime/saveable/w;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/saveable/w;->a(Ljava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public b(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/saveable/w$a;
    .locals 1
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
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/q2;->a:Landroidx/compose/runtime/saveable/w;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/compose/runtime/saveable/w;->b(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/saveable/w$a;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public c()Ljava/util/Map;
    .locals 14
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
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/q2;->c:Landroidx/collection/s2;

    .line 3
    iget-object v1, v0, Landroidx/collection/j3;->b:[Ljava/lang/Object;

    .line 5
    iget-object v0, v0, Landroidx/collection/j3;->a:[J

    .line 7
    array-length v2, v0

    .line 8
    add-int/lit8 v2, v2, -0x2

    .line 10
    if-ltz v2, :cond_3

    .line 12
    const/4 v3, 0x0

    .line 13
    move v4, v3

    .line 14
    :goto_0
    aget-wide v5, v0, v4

    .line 16
    not-long v7, v5

    .line 17
    const/4 v9, 0x7

    .line 18
    shl-long/2addr v7, v9

    .line 19
    and-long/2addr v7, v5

    .line 20
    const-wide v9, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 25
    and-long/2addr v7, v9

    .line 26
    cmp-long v7, v7, v9

    .line 28
    if-eqz v7, :cond_2

    .line 30
    sub-int v7, v4, v2

    .line 32
    not-int v7, v7

    .line 33
    ushr-int/lit8 v7, v7, 0x1f

    .line 35
    const/16 v8, 0x8

    .line 37
    rsub-int/lit8 v7, v7, 0x8

    .line 39
    move v9, v3

    .line 40
    :goto_1
    if-ge v9, v7, :cond_1

    .line 42
    const-wide/16 v10, 0xff

    .line 44
    and-long/2addr v10, v5

    .line 45
    const-wide/16 v12, 0x80

    .line 47
    cmp-long v10, v10, v12

    .line 49
    if-gez v10, :cond_0

    .line 51
    shl-int/lit8 v10, v4, 0x3

    .line 53
    add-int/2addr v10, v9

    .line 54
    aget-object v10, v1, v10

    .line 56
    iget-object v11, p0, Landroidx/compose/foundation/lazy/layout/q2;->b:Landroidx/compose/runtime/saveable/n;

    .line 58
    invoke-interface {v11, v10}, Landroidx/compose/runtime/saveable/n;->d(Ljava/lang/Object;)V

    .line 61
    :cond_0
    shr-long/2addr v5, v8

    .line 62
    add-int/lit8 v9, v9, 0x1

    .line 64
    goto :goto_1

    .line 65
    :cond_1
    if-ne v7, v8, :cond_3

    .line 67
    :cond_2
    if-eq v4, v2, :cond_3

    .line 69
    add-int/lit8 v4, v4, 0x1

    .line 71
    goto :goto_0

    .line 72
    :cond_3
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/q2;->a:Landroidx/compose/runtime/saveable/w;

    .line 74
    invoke-interface {v0}, Landroidx/compose/runtime/saveable/w;->c()Ljava/util/Map;

    .line 77
    move-result-object v0

    .line 78
    return-object v0
.end method

.method public d(Ljava/lang/Object;)V
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/q2;->b:Landroidx/compose/runtime/saveable/n;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/saveable/n;->d(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method public e(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V
    .locals 4
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0xd9e
        key = -0x33289084
        startOffset = 0xc8c
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "I)V"
        }
    .end annotation

    .prologue
    .line 1
    const v0, -0x33289084    # -1.1295024E8f

    .line 4
    invoke-interface {p3, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 7
    move-result-object p3

    .line 8
    and-int/lit8 v1, p4, 0x6

    .line 10
    if-nez v1, :cond_1

    .line 12
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 18
    const/4 v1, 0x4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v1, 0x2

    .line 21
    :goto_0
    or-int/2addr v1, p4

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move v1, p4

    .line 24
    :goto_1
    and-int/lit8 v2, p4, 0x30

    .line 26
    if-nez v2, :cond_3

    .line 28
    invoke-interface {p3, p2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_2

    .line 34
    const/16 v2, 0x20

    .line 36
    goto :goto_2

    .line 37
    :cond_2
    const/16 v2, 0x10

    .line 39
    :goto_2
    or-int/2addr v1, v2

    .line 40
    :cond_3
    and-int/lit16 v2, p4, 0x180

    .line 42
    if-nez v2, :cond_5

    .line 44
    invoke-interface {p3, p0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 47
    move-result v2

    .line 48
    if-eqz v2, :cond_4

    .line 50
    const/16 v2, 0x100

    .line 52
    goto :goto_3

    .line 53
    :cond_4
    const/16 v2, 0x80

    .line 55
    :goto_3
    or-int/2addr v1, v2

    .line 56
    :cond_5
    and-int/lit16 v2, v1, 0x93

    .line 58
    const/16 v3, 0x92

    .line 60
    if-eq v2, v3, :cond_6

    .line 62
    const/4 v2, 0x1

    .line 63
    goto :goto_4

    .line 64
    :cond_6
    const/4 v2, 0x0

    .line 65
    :goto_4
    and-int/lit8 v3, v1, 0x1

    .line 67
    invoke-interface {p3, v2, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 70
    move-result v2

    .line 71
    if-eqz v2, :cond_a

    .line 73
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 76
    move-result v2

    .line 77
    if-eqz v2, :cond_7

    .line 79
    const/4 v2, -0x1

    .line 80
    const-string v3, "androidx.compose.foundation.lazy.layout.LazySaveableStateHolder.SaveableStateProvider (LazySaveableStateHolder.kt:74)"

    .line 82
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 85
    :cond_7
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/q2;->b:Landroidx/compose/runtime/saveable/n;

    .line 87
    and-int/lit8 v2, v1, 0xe

    .line 89
    and-int/lit8 v1, v1, 0x7e

    .line 91
    invoke-interface {v0, p1, p2, p3, v1}, Landroidx/compose/runtime/saveable/n;->e(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 94
    invoke-interface {p3, p0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 97
    move-result v0

    .line 98
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 101
    move-result v1

    .line 102
    or-int/2addr v0, v1

    .line 103
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 106
    move-result-object v1

    .line 107
    if-nez v0, :cond_8

    .line 109
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 111
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 114
    move-result-object v0

    .line 115
    if-ne v1, v0, :cond_9

    .line 117
    :cond_8
    new-instance v1, Landroidx/compose/foundation/lazy/layout/l2;

    .line 119
    invoke-direct {v1, p0, p1}, Landroidx/compose/foundation/lazy/layout/l2;-><init>(Landroidx/compose/foundation/lazy/layout/q2;Ljava/lang/Object;)V

    .line 122
    invoke-interface {p3, v1}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 125
    :cond_9
    check-cast v1, Lkotlin/jvm/functions/Function1;

    .line 127
    invoke-static {p1, v1, p3, v2}, Landroidx/compose/runtime/y1;->d(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V

    .line 130
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 133
    move-result v0

    .line 134
    if-eqz v0, :cond_b

    .line 136
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 139
    goto :goto_5

    .line 140
    :cond_a
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->E()V

    .line 143
    :cond_b
    :goto_5
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 146
    move-result-object p3

    .line 147
    if-eqz p3, :cond_c

    .line 149
    new-instance v0, Landroidx/compose/foundation/lazy/layout/m2;

    .line 151
    invoke-direct {v0, p0, p1, p2, p4}, Landroidx/compose/foundation/lazy/layout/m2;-><init>(Landroidx/compose/foundation/lazy/layout/q2;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;I)V

    .line 154
    check-cast p3, Landroidx/compose/runtime/m6;

    .line 156
    invoke-virtual {p3, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 159
    :cond_c
    return-void
.end method

.method public f(Ljava/lang/String;)Ljava/lang/Object;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/q2;->a:Landroidx/compose/runtime/saveable/w;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/saveable/w;->f(Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.class public final Landroidx/compose/foundation/lazy/layout/q2$a;
.super Ljava/lang/Object;
.source "LazySaveableStateHolder.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/foundation/lazy/layout/q2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLazySaveableStateHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazySaveableStateHolder.kt\nandroidx/compose/foundation/lazy/layout/LazySaveableStateHolder$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,97:1\n1#2:98\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J?\u0010\r\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u000b\u0012\u000c\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000c0\n0\u00082\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\r\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "Landroidx/compose/foundation/lazy/layout/q2$a;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/runtime/saveable/w;",
        "parentRegistry",
        "Landroidx/compose/runtime/saveable/n;",
        "wrappedHolder",
        "Landroidx/compose/runtime/saveable/d0;",
        "Landroidx/compose/foundation/lazy/layout/q2;",
        "",
        "",
        "",
        "c",
        "(Landroidx/compose/runtime/saveable/w;Landroidx/compose/runtime/saveable/n;)Landroidx/compose/runtime/saveable/d0;",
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
        "SMAP\nLazySaveableStateHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazySaveableStateHolder.kt\nandroidx/compose/foundation/lazy/layout/LazySaveableStateHolder$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,97:1\n1#2:98\n*E\n"
    }
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static a(Landroidx/compose/runtime/saveable/w;Landroidx/compose/runtime/saveable/n;Ljava/util/Map;)Landroidx/compose/foundation/lazy/layout/q2;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/lazy/layout/q2;

    .line 3
    invoke-direct {v0, p0, p2, p1}, Landroidx/compose/foundation/lazy/layout/q2;-><init>(Landroidx/compose/runtime/saveable/w;Ljava/util/Map;Landroidx/compose/runtime/saveable/n;)V

    .line 6
    return-object v0
.end method

.method public static synthetic b(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/foundation/lazy/layout/q2;)Ljava/util/Map;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/lazy/layout/q2$a;->d(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/foundation/lazy/layout/q2;)Ljava/util/Map;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final d(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/foundation/lazy/layout/q2;)Ljava/util/Map;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/layout/q2;->c()Ljava/util/Map;

    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Ljava/util/Map;->isEmpty()Z

    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 11
    const/4 p0, 0x0

    .line 12
    :cond_0
    return-object p0
.end method

.method private static final e(Landroidx/compose/runtime/saveable/w;Landroidx/compose/runtime/saveable/n;Ljava/util/Map;)Landroidx/compose/foundation/lazy/layout/q2;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/lazy/layout/q2;

    .line 3
    invoke-direct {v0, p0, p2, p1}, Landroidx/compose/foundation/lazy/layout/q2;-><init>(Landroidx/compose/runtime/saveable/w;Ljava/util/Map;Landroidx/compose/runtime/saveable/n;)V

    .line 6
    return-object v0
.end method


# virtual methods
.method public final c(Landroidx/compose/runtime/saveable/w;Landroidx/compose/runtime/saveable/n;)Landroidx/compose/runtime/saveable/d0;
    .locals 2
    .param p1    # Landroidx/compose/runtime/saveable/w;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/saveable/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/saveable/w;",
            "Landroidx/compose/runtime/saveable/n;",
            ")",
            "Landroidx/compose/runtime/saveable/d0<",
            "Landroidx/compose/foundation/lazy/layout/q2;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;>;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/lazy/layout/o2;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance v1, Landroidx/compose/foundation/lazy/layout/p2;

    .line 8
    invoke-direct {v1, p1, p2}, Landroidx/compose/foundation/lazy/layout/p2;-><init>(Landroidx/compose/runtime/saveable/w;Landroidx/compose/runtime/saveable/n;)V

    .line 11
    invoke-static {v0, v1}, Landroidx/compose/runtime/saveable/g0;->e(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/saveable/d0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

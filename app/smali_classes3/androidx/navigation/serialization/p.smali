.class public final Landroidx/navigation/serialization/p;
.super Ljava/lang/Object;
.source "RouteSerializer.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nRouteSerializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RouteSerializer.kt\nandroidx/navigation/serialization/RouteSerializerKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,226:1\n1#2:227\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000`\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0010\u000b\n\u0002\u0008\u0003\u001aE\u0010\u0008\u001a\u00020\u0006\"\u0004\u0008\u0000\u0010\u0000*\u0008\u0012\u0004\u0012\u00028\u00000\u00012\u0018\u0008\u0002\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00040\u00022\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0000\u00a2\u0006\u0004\u0008\u0008\u0010\t\u001a?\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\n\"\u0004\u0008\u0000\u0010\u0000*\u0008\u0012\u0004\u0012\u00028\u00000\u00012\u0018\u0008\u0002\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00040\u0002H\u0007\u00a2\u0006\u0004\u0008\u000c\u0010\r\u001a=\u0010\u0010\u001a\u00020\u0006\"\u0008\u0008\u0000\u0010\u0000*\u00020\u000e2\u0006\u0010\u000f\u001a\u00028\u00002\u001a\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u000c\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00040\u0002H\u0007\u00a2\u0006\u0004\u0008\u0010\u0010\u0011\u001a-\u0010\u0015\u001a\u00020\u0013\"\u0004\u0008\u0000\u0010\u0000*\u0008\u0012\u0004\u0012\u00028\u00000\u00012\u000c\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020\u00130\u0012H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016\u001a5\u0010\u0018\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\u0004*\u00020\u00172\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00040\u0002H\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019\u001a\u001f\u0010\u001b\u001a\u00020\u001a\"\u0004\u0008\u0000\u0010\u0000*\u0008\u0012\u0004\u0012\u00028\u00000\u0001H\u0007\u00a2\u0006\u0004\u0008\u001b\u0010\u001c\u001a\u008e\u0001\u0010$\u001a\u00020\u0013\"\u0004\u0008\u0000\u0010\u0000*\u0008\u0012\u0004\u0012\u00028\u00000\u00012\u0018\u0008\u0002\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00040\u00022S\u0010#\u001aO\u0012\u0013\u0012\u00110\u001a\u00a2\u0006\u000c\u0008\u001e\u0012\u0008\u0008\u001f\u0012\u0004\u0008\u0008( \u0012\u0013\u0012\u00110\u0006\u00a2\u0006\u000c\u0008\u001e\u0012\u0008\u0008\u001f\u0012\u0004\u0008\u0008(!\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0004\u00a2\u0006\u000c\u0008\u001e\u0012\u0008\u0008\u001f\u0012\u0004\u0008\u0008(\"\u0012\u0004\u0012\u00020\u00130\u001dH\u0003\u00a2\u0006\u0004\u0008$\u0010%\u001a\u0090\u0001\u0010&\u001a\u00020\u0013\"\u0004\u0008\u0000\u0010\u0000*\u0008\u0012\u0004\u0012\u00028\u00000\u00012\u001a\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u000c\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00040\u00022S\u0010#\u001aO\u0012\u0013\u0012\u00110\u001a\u00a2\u0006\u000c\u0008\u001e\u0012\u0008\u0008\u001f\u0012\u0004\u0008\u0008( \u0012\u0013\u0012\u00110\u0006\u00a2\u0006\u000c\u0008\u001e\u0012\u0008\u0008\u001f\u0012\u0004\u0008\u0008(!\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0004\u00a2\u0006\u000c\u0008\u001e\u0012\u0008\u0008\u001f\u0012\u0004\u0008\u0008(\"\u0012\u0004\u0012\u00020\u00130\u001dH\u0003\u00a2\u0006\u0004\u0008&\u0010%\u001a/\u0010*\u001a\u00020\u00062\u0006\u0010\'\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008*\u0010+\u001a\u0013\u0010-\u001a\u00020,*\u00020\u0017H\u0000\u00a2\u0006\u0004\u0008-\u0010.\u00a8\u0006/"
    }
    d2 = {
        "T",
        "Lkotlinx/serialization/j;",
        "",
        "Lkotlin/reflect/KType;",
        "Landroidx/navigation/g3;",
        "typeMap",
        "",
        "path",
        "p",
        "(Lkotlinx/serialization/j;Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;",
        "",
        "Landroidx/navigation/c0;",
        "l",
        "(Lkotlinx/serialization/j;Ljava/util/Map;)Ljava/util/List;",
        "",
        "route",
        "t",
        "(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/String;",
        "Lkotlin/Function0;",
        "",
        "handler",
        "f",
        "(Lkotlinx/serialization/j;Lkotlin/jvm/functions/Function0;)V",
        "Lkotlinx/serialization/descriptors/f;",
        "g",
        "(Lkotlinx/serialization/descriptors/f;Ljava/util/Map;)Landroidx/navigation/g3;",
        "",
        "k",
        "(Lkotlinx/serialization/j;)I",
        "Lkotlin/Function3;",
        "Lkotlin/ParameterName;",
        "name",
        "index",
        "argName",
        "navType",
        "operation",
        "h",
        "(Lkotlinx/serialization/j;Ljava/util/Map;Lkotlin/jvm/functions/Function3;)V",
        "j",
        "fieldName",
        "fieldType",
        "className",
        "w",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;",
        "",
        "v",
        "(Lkotlinx/serialization/descriptors/f;)Z",
        "navigation-common_release"
    }
    k = 0x2
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nRouteSerializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RouteSerializer.kt\nandroidx/navigation/serialization/RouteSerializerKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,226:1\n1#2:227\n*E\n"
    }
.end annotation


# direct methods
.method public static synthetic a(Ljava/util/Map;Landroidx/navigation/serialization/g;ILjava/lang/String;Landroidx/navigation/g3;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/navigation/serialization/p;->u(Ljava/util/Map;Landroidx/navigation/serialization/g;ILjava/lang/String;Landroidx/navigation/g3;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Lkotlinx/serialization/j;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/navigation/serialization/p;->n(Lkotlinx/serialization/j;)Lkotlin/Unit;

    .line 4
    const/4 p0, 0x0

    .line 5
    throw p0
.end method

.method public static synthetic c(Lkotlinx/serialization/j;ILjava/util/Map;Ljava/lang/String;Landroidx/navigation/l0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/navigation/serialization/p;->o(Lkotlinx/serialization/j;ILjava/util/Map;Ljava/lang/String;Landroidx/navigation/l0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Landroidx/navigation/serialization/g;ILjava/lang/String;Landroidx/navigation/g3;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/navigation/serialization/p;->s(Landroidx/navigation/serialization/g;ILjava/lang/String;Landroidx/navigation/g3;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(Lkotlinx/serialization/j;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/navigation/serialization/p;->r(Lkotlinx/serialization/j;)Lkotlin/Unit;

    .line 4
    const/4 p0, 0x0

    .line 5
    throw p0
.end method

.method private static final f(Lkotlinx/serialization/j;Lkotlin/jvm/functions/Function0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlinx/serialization/j<",
            "TT;>;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    instance-of p0, p0, Lkotlinx/serialization/p;

    .line 3
    if-eqz p0, :cond_0

    .line 5
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 8
    :cond_0
    return-void
.end method

.method private static final g(Lkotlinx/serialization/descriptors/f;Ljava/util/Map;)Landroidx/navigation/g3;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/serialization/descriptors/f;",
            "Ljava/util/Map<",
            "Lkotlin/reflect/KType;",
            "+",
            "Landroidx/navigation/g3<",
            "*>;>;)",
            "Landroidx/navigation/g3<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ljava/lang/Iterable;

    .line 7
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 10
    move-result-object v0

    .line 11
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x0

    .line 16
    if-eqz v1, :cond_1

    .line 18
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    move-result-object v1

    .line 22
    move-object v3, v1

    .line 23
    check-cast v3, Lkotlin/reflect/KType;

    .line 25
    invoke-static {p0, v3}, Landroidx/navigation/serialization/e;->b(Lkotlinx/serialization/descriptors/f;Lkotlin/reflect/KType;)Z

    .line 28
    move-result v3

    .line 29
    if-eqz v3, :cond_0

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    move-object v1, v2

    .line 33
    :goto_0
    check-cast v1, Lkotlin/reflect/KType;

    .line 35
    if-eqz v1, :cond_2

    .line 37
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    move-result-object p1

    .line 41
    check-cast p1, Landroidx/navigation/g3;

    .line 43
    goto :goto_1

    .line 44
    :cond_2
    move-object p1, v2

    .line 45
    :goto_1
    if-eqz p1, :cond_3

    .line 47
    goto :goto_2

    .line 48
    :cond_3
    move-object p1, v2

    .line 49
    :goto_2
    if-nez p1, :cond_4

    .line 51
    invoke-static {p0}, Landroidx/navigation/serialization/e;->a(Lkotlinx/serialization/descriptors/f;)Landroidx/navigation/g3;

    .line 54
    move-result-object p1

    .line 55
    :cond_4
    sget-object p0, Landroidx/navigation/serialization/s;->t:Landroidx/navigation/serialization/s;

    .line 57
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 60
    move-result p0

    .line 61
    if-eqz p0, :cond_5

    .line 63
    return-object v2

    .line 64
    :cond_5
    const-string p0, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any?>"

    .line 66
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    return-object p1
.end method

.method private static final h(Lkotlinx/serialization/j;Ljava/util/Map;Lkotlin/jvm/functions/Function3;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlinx/serialization/j<",
            "TT;>;",
            "Ljava/util/Map<",
            "Lkotlin/reflect/KType;",
            "+",
            "Landroidx/navigation/g3<",
            "*>;>;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/lang/String;",
            "-",
            "Landroidx/navigation/g3<",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "forEachIndexedKType"
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Lkotlinx/serialization/j;->a()Lkotlinx/serialization/descriptors/f;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lkotlinx/serialization/descriptors/f;->e()I

    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    :goto_0
    if-ge v1, v0, :cond_1

    .line 12
    invoke-interface {p0}, Lkotlinx/serialization/j;->a()Lkotlinx/serialization/descriptors/f;

    .line 15
    move-result-object v2

    .line 16
    invoke-interface {v2, v1}, Lkotlinx/serialization/descriptors/f;->f(I)Ljava/lang/String;

    .line 19
    move-result-object v2

    .line 20
    invoke-interface {p0}, Lkotlinx/serialization/j;->a()Lkotlinx/serialization/descriptors/f;

    .line 23
    move-result-object v3

    .line 24
    invoke-interface {v3, v1}, Lkotlinx/serialization/descriptors/f;->d(I)Lkotlinx/serialization/descriptors/f;

    .line 27
    move-result-object v3

    .line 28
    invoke-static {v3, p1}, Landroidx/navigation/serialization/p;->g(Lkotlinx/serialization/descriptors/f;Ljava/util/Map;)Landroidx/navigation/g3;

    .line 31
    move-result-object v3

    .line 32
    if-eqz v3, :cond_0

    .line 34
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 37
    move-result-object v4

    .line 38
    invoke-interface {p2, v4, v2, v3}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    add-int/lit8 v1, v1, 0x1

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 46
    invoke-interface {p0}, Lkotlinx/serialization/j;->a()Lkotlinx/serialization/descriptors/f;

    .line 49
    move-result-object v0

    .line 50
    invoke-interface {v0, v1}, Lkotlinx/serialization/descriptors/f;->d(I)Lkotlinx/serialization/descriptors/f;

    .line 53
    move-result-object v0

    .line 54
    invoke-interface {v0}, Lkotlinx/serialization/descriptors/f;->h()Ljava/lang/String;

    .line 57
    move-result-object v0

    .line 58
    invoke-interface {p0}, Lkotlinx/serialization/j;->a()Lkotlinx/serialization/descriptors/f;

    .line 61
    move-result-object p0

    .line 62
    invoke-interface {p0}, Lkotlinx/serialization/descriptors/f;->h()Ljava/lang/String;

    .line 65
    move-result-object p0

    .line 66
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 69
    move-result-object p1

    .line 70
    invoke-static {v2, v0, p0, p1}, Landroidx/navigation/serialization/p;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 73
    move-result-object p0

    .line 74
    invoke-direct {p2, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 77
    throw p2

    .line 78
    :cond_1
    return-void
.end method

.method static synthetic i(Lkotlinx/serialization/j;Ljava/util/Map;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 3
    if-eqz p3, :cond_0

    .line 5
    invoke-static {}, Lkotlin/collections/MapsKt;->z()Ljava/util/Map;

    .line 8
    move-result-object p1

    .line 9
    :cond_0
    invoke-static {p0, p1, p2}, Landroidx/navigation/serialization/p;->h(Lkotlinx/serialization/j;Ljava/util/Map;Lkotlin/jvm/functions/Function3;)V

    .line 12
    return-void
.end method

.method private static final j(Lkotlinx/serialization/j;Ljava/util/Map;Lkotlin/jvm/functions/Function3;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlinx/serialization/j<",
            "TT;>;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Landroidx/navigation/g3<",
            "Ljava/lang/Object;",
            ">;>;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/lang/String;",
            "-",
            "Landroidx/navigation/g3<",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "forEachIndexedName"
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Lkotlinx/serialization/j;->a()Lkotlinx/serialization/descriptors/f;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lkotlinx/serialization/descriptors/f;->e()I

    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    :goto_0
    if-ge v1, v0, :cond_1

    .line 12
    invoke-interface {p0}, Lkotlinx/serialization/j;->a()Lkotlinx/serialization/descriptors/f;

    .line 15
    move-result-object v2

    .line 16
    invoke-interface {v2, v1}, Lkotlinx/serialization/descriptors/f;->f(I)Ljava/lang/String;

    .line 19
    move-result-object v2

    .line 20
    invoke-interface {p1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    move-result-object v3

    .line 24
    check-cast v3, Landroidx/navigation/g3;

    .line 26
    if-eqz v3, :cond_0

    .line 28
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 31
    move-result-object v4

    .line 32
    invoke-interface {p2, v4, v2, v3}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    add-int/lit8 v1, v1, 0x1

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const-string p0, "Cannot locate NavType for argument ["

    .line 40
    const/16 p1, 0x5d

    .line 42
    invoke-static {p0, v2, p1}, La0/c;->a(Ljava/lang/String;Ljava/lang/String;C)Ljava/lang/String;

    .line 45
    move-result-object p0

    .line 46
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 48
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 51
    move-result-object p0

    .line 52
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 55
    throw p1

    .line 56
    :cond_1
    return-void
.end method

.method public static final k(Lkotlinx/serialization/j;)I
    .locals 4
    .param p0    # Lkotlinx/serialization/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlinx/serialization/j<",
            "TT;>;)I"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-interface {p0}, Lkotlinx/serialization/j;->a()Lkotlinx/serialization/descriptors/f;

    .line 9
    move-result-object v0

    .line 10
    invoke-interface {v0}, Lkotlinx/serialization/descriptors/f;->h()Ljava/lang/String;

    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 17
    move-result v0

    .line 18
    invoke-interface {p0}, Lkotlinx/serialization/j;->a()Lkotlinx/serialization/descriptors/f;

    .line 21
    move-result-object v1

    .line 22
    invoke-interface {v1}, Lkotlinx/serialization/descriptors/f;->e()I

    .line 25
    move-result v1

    .line 26
    const/4 v2, 0x0

    .line 27
    :goto_0
    if-ge v2, v1, :cond_0

    .line 29
    mul-int/lit8 v0, v0, 0x1f

    .line 31
    invoke-interface {p0}, Lkotlinx/serialization/j;->a()Lkotlinx/serialization/descriptors/f;

    .line 34
    move-result-object v3

    .line 35
    invoke-interface {v3, v2}, Lkotlinx/serialization/descriptors/f;->f(I)Ljava/lang/String;

    .line 38
    move-result-object v3

    .line 39
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 42
    move-result v3

    .line 43
    add-int/2addr v0, v3

    .line 44
    add-int/lit8 v2, v2, 0x1

    .line 46
    goto :goto_0

    .line 47
    :cond_0
    return v0
.end method

.method public static final l(Lkotlinx/serialization/j;Ljava/util/Map;)Ljava/util/List;
    .locals 5
    .param p0    # Lkotlinx/serialization/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/util/Map;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlinx/serialization/j<",
            "TT;>;",
            "Ljava/util/Map<",
            "Lkotlin/reflect/KType;",
            "+",
            "Landroidx/navigation/g3<",
            "*>;>;)",
            "Ljava/util/List<",
            "Landroidx/navigation/c0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "typeMap"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    new-instance v0, Landroidx/navigation/serialization/n;

    .line 13
    invoke-direct {v0, p0}, Landroidx/navigation/serialization/n;-><init>(Lkotlinx/serialization/j;)V

    .line 16
    invoke-static {p0, v0}, Landroidx/navigation/serialization/p;->f(Lkotlinx/serialization/j;Lkotlin/jvm/functions/Function0;)V

    .line 19
    invoke-interface {p0}, Lkotlinx/serialization/j;->a()Lkotlinx/serialization/descriptors/f;

    .line 22
    move-result-object v0

    .line 23
    invoke-interface {v0}, Lkotlinx/serialization/descriptors/f;->e()I

    .line 26
    move-result v0

    .line 27
    new-instance v1, Ljava/util/ArrayList;

    .line 29
    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 32
    const/4 v2, 0x0

    .line 33
    :goto_0
    if-ge v2, v0, :cond_0

    .line 35
    invoke-interface {p0}, Lkotlinx/serialization/j;->a()Lkotlinx/serialization/descriptors/f;

    .line 38
    move-result-object v3

    .line 39
    invoke-interface {v3, v2}, Lkotlinx/serialization/descriptors/f;->f(I)Ljava/lang/String;

    .line 42
    move-result-object v3

    .line 43
    new-instance v4, Landroidx/navigation/serialization/o;

    .line 45
    invoke-direct {v4, p0, v2, p1, v3}, Landroidx/navigation/serialization/o;-><init>(Lkotlinx/serialization/j;ILjava/util/Map;Ljava/lang/String;)V

    .line 48
    invoke-static {v3, v4}, Landroidx/navigation/d0;->a(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Landroidx/navigation/c0;

    .line 51
    move-result-object v3

    .line 52
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 55
    add-int/lit8 v2, v2, 0x1

    .line 57
    goto :goto_0

    .line 58
    :cond_0
    return-object v1
.end method

.method public static synthetic m(Lkotlinx/serialization/j;Ljava/util/Map;ILjava/lang/Object;)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 3
    if-eqz p2, :cond_0

    .line 5
    invoke-static {}, Lkotlin/collections/MapsKt;->z()Ljava/util/Map;

    .line 8
    move-result-object p1

    .line 9
    :cond_0
    invoke-static {p0, p1}, Landroidx/navigation/serialization/p;->l(Lkotlinx/serialization/j;Ljava/util/Map;)Ljava/util/List;

    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method private static final n(Lkotlinx/serialization/j;)Lkotlin/Unit;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 5
    const-string v2, "Cannot generate NavArguments for polymorphic serializer "

    .line 7
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 13
    const-string p0, ". Arguments can only be generated from concrete classes or objects."

    .line 15
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    move-result-object p0

    .line 22
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 25
    throw v0
.end method

.method private static final o(Lkotlinx/serialization/j;ILjava/util/Map;Ljava/lang/String;Landroidx/navigation/l0;)Lkotlin/Unit;
    .locals 3

    .prologue
    .line 1
    const-string v0, "$this$navArgument"

    .line 3
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-interface {p0}, Lkotlinx/serialization/j;->a()Lkotlinx/serialization/descriptors/f;

    .line 9
    move-result-object v0

    .line 10
    invoke-interface {v0, p1}, Lkotlinx/serialization/descriptors/f;->d(I)Lkotlinx/serialization/descriptors/f;

    .line 13
    move-result-object v0

    .line 14
    invoke-interface {v0}, Lkotlinx/serialization/descriptors/f;->b()Z

    .line 17
    move-result v1

    .line 18
    invoke-static {v0, p2}, Landroidx/navigation/serialization/p;->g(Lkotlinx/serialization/descriptors/f;Ljava/util/Map;)Landroidx/navigation/g3;

    .line 21
    move-result-object v2

    .line 22
    if-eqz v2, :cond_1

    .line 24
    invoke-virtual {p4, v2}, Landroidx/navigation/l0;->h(Landroidx/navigation/g3;)V

    .line 27
    invoke-virtual {p4, v1}, Landroidx/navigation/l0;->g(Z)V

    .line 30
    invoke-interface {p0}, Lkotlinx/serialization/j;->a()Lkotlinx/serialization/descriptors/f;

    .line 33
    move-result-object p0

    .line 34
    invoke-interface {p0, p1}, Lkotlinx/serialization/descriptors/f;->i(I)Z

    .line 37
    move-result p0

    .line 38
    if-eqz p0, :cond_0

    .line 40
    const/4 p0, 0x1

    .line 41
    invoke-virtual {p4, p0}, Landroidx/navigation/l0;->i(Z)V

    .line 44
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 46
    return-object p0

    .line 47
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 49
    invoke-interface {v0}, Lkotlinx/serialization/descriptors/f;->h()Ljava/lang/String;

    .line 52
    move-result-object p4

    .line 53
    invoke-interface {p0}, Lkotlinx/serialization/j;->a()Lkotlinx/serialization/descriptors/f;

    .line 56
    move-result-object p0

    .line 57
    invoke-interface {p0}, Lkotlinx/serialization/descriptors/f;->h()Ljava/lang/String;

    .line 60
    move-result-object p0

    .line 61
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 64
    move-result-object p2

    .line 65
    invoke-static {p3, p4, p0, p2}, Landroidx/navigation/serialization/p;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 68
    move-result-object p0

    .line 69
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 72
    throw p1
.end method

.method public static final p(Lkotlinx/serialization/j;Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;
    .locals 1
    .param p0    # Lkotlinx/serialization/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/util/Map;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlinx/serialization/j<",
            "TT;>;",
            "Ljava/util/Map<",
            "Lkotlin/reflect/KType;",
            "+",
            "Landroidx/navigation/g3<",
            "*>;>;",
            "Ljava/lang/String;",
            ")",
            "Ljava/lang/String;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "typeMap"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    new-instance v0, Landroidx/navigation/serialization/k;

    .line 13
    invoke-direct {v0, p0}, Landroidx/navigation/serialization/k;-><init>(Lkotlinx/serialization/j;)V

    .line 16
    invoke-static {p0, v0}, Landroidx/navigation/serialization/p;->f(Lkotlinx/serialization/j;Lkotlin/jvm/functions/Function0;)V

    .line 19
    if-eqz p2, :cond_0

    .line 21
    new-instance v0, Landroidx/navigation/serialization/g;

    .line 23
    invoke-direct {v0, p2, p0}, Landroidx/navigation/serialization/g;-><init>(Ljava/lang/String;Lkotlinx/serialization/j;)V

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance v0, Landroidx/navigation/serialization/g;

    .line 29
    invoke-direct {v0, p0}, Landroidx/navigation/serialization/g;-><init>(Lkotlinx/serialization/j;)V

    .line 32
    :goto_0
    new-instance p2, Landroidx/navigation/serialization/l;

    .line 34
    invoke-direct {p2, v0}, Landroidx/navigation/serialization/l;-><init>(Landroidx/navigation/serialization/g;)V

    .line 37
    invoke-static {p0, p1, p2}, Landroidx/navigation/serialization/p;->h(Lkotlinx/serialization/j;Ljava/util/Map;Lkotlin/jvm/functions/Function3;)V

    .line 40
    invoke-virtual {v0}, Landroidx/navigation/serialization/g;->e()Ljava/lang/String;

    .line 43
    move-result-object p0

    .line 44
    return-object p0
.end method

.method public static synthetic q(Lkotlinx/serialization/j;Ljava/util/Map;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p4, p3, 0x1

    .line 3
    if-eqz p4, :cond_0

    .line 5
    invoke-static {}, Lkotlin/collections/MapsKt;->z()Ljava/util/Map;

    .line 8
    move-result-object p1

    .line 9
    :cond_0
    and-int/lit8 p3, p3, 0x2

    .line 11
    if-eqz p3, :cond_1

    .line 13
    const/4 p2, 0x0

    .line 14
    :cond_1
    invoke-static {p0, p1, p2}, Landroidx/navigation/serialization/p;->p(Lkotlinx/serialization/j;Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;

    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method private static final r(Lkotlinx/serialization/j;)Lkotlin/Unit;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 5
    const-string v2, "Cannot generate route pattern from polymorphic class "

    .line 7
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    invoke-interface {p0}, Lkotlinx/serialization/j;->a()Lkotlinx/serialization/descriptors/f;

    .line 13
    move-result-object p0

    .line 14
    invoke-static {p0}, Lkotlinx/serialization/descriptors/b;->a(Lkotlinx/serialization/descriptors/f;)Lkotlin/reflect/KClass;

    .line 17
    move-result-object p0

    .line 18
    if-eqz p0, :cond_0

    .line 20
    invoke-interface {p0}, Lkotlin/reflect/KClass;->V()Ljava/lang/String;

    .line 23
    move-result-object p0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 p0, 0x0

    .line 26
    :goto_0
    const-string v2, ". Routes can only be generated from concrete classes or objects."

    .line 28
    invoke-static {v1, p0, v2}, Landroid/support/v4/media/c;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 31
    move-result-object p0

    .line 32
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 35
    throw v0
.end method

.method private static final s(Landroidx/navigation/serialization/g;ILjava/lang/String;Landroidx/navigation/g3;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    const-string v0, "argName"

    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "navType"

    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-virtual {p0, p1, p2, p3}, Landroidx/navigation/serialization/g;->d(ILjava/lang/String;Landroidx/navigation/g3;)V

    .line 14
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    return-object p0
.end method

.method public static final t(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/String;
    .locals 3
    .param p0    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/util/Map;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Landroidx/navigation/g3<",
            "Ljava/lang/Object;",
            ">;>;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "route"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "typeMap"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, Lkotlin/jvm/internal/Reflection;->d(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 18
    move-result-object v0

    .line 19
    invoke-static {v0}, Lkotlinx/serialization/k0;->i(Lkotlin/reflect/KClass;)Lkotlinx/serialization/j;

    .line 22
    move-result-object v0

    .line 23
    new-instance v1, Landroidx/navigation/serialization/j;

    .line 25
    invoke-direct {v1, v0, p1}, Landroidx/navigation/serialization/j;-><init>(Lkotlinx/serialization/j;Ljava/util/Map;)V

    .line 28
    invoke-virtual {v1, p0}, Landroidx/navigation/serialization/j;->I(Ljava/lang/Object;)Ljava/util/Map;

    .line 31
    move-result-object p0

    .line 32
    new-instance v1, Landroidx/navigation/serialization/g;

    .line 34
    invoke-direct {v1, v0}, Landroidx/navigation/serialization/g;-><init>(Lkotlinx/serialization/j;)V

    .line 37
    new-instance v2, Landroidx/navigation/serialization/m;

    .line 39
    invoke-direct {v2, p0, v1}, Landroidx/navigation/serialization/m;-><init>(Ljava/util/Map;Landroidx/navigation/serialization/g;)V

    .line 42
    invoke-static {v0, p1, v2}, Landroidx/navigation/serialization/p;->j(Lkotlinx/serialization/j;Ljava/util/Map;Lkotlin/jvm/functions/Function3;)V

    .line 45
    invoke-virtual {v1}, Landroidx/navigation/serialization/g;->e()Ljava/lang/String;

    .line 48
    move-result-object p0

    .line 49
    return-object p0
.end method

.method private static final u(Ljava/util/Map;Landroidx/navigation/serialization/g;ILjava/lang/String;Landroidx/navigation/g3;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    const-string v0, "argName"

    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "navType"

    .line 8
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-interface {p0, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    move-result-object p0

    .line 15
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 18
    check-cast p0, Ljava/util/List;

    .line 20
    invoke-virtual {p1, p2, p3, p4, p0}, Landroidx/navigation/serialization/g;->c(ILjava/lang/String;Landroidx/navigation/g3;Ljava/util/List;)V

    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    return-object p0
.end method

.method public static final v(Lkotlinx/serialization/descriptors/f;)Z
    .locals 2
    .param p0    # Lkotlinx/serialization/descriptors/f;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-interface {p0}, Lkotlinx/serialization/descriptors/f;->U()Lkotlinx/serialization/descriptors/n;

    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Lkotlinx/serialization/descriptors/o$a;->a:Lkotlinx/serialization/descriptors/o$a;

    .line 12
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 18
    invoke-interface {p0}, Lkotlinx/serialization/descriptors/f;->isInline()Z

    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 24
    invoke-interface {p0}, Lkotlinx/serialization/descriptors/f;->e()I

    .line 27
    move-result p0

    .line 28
    const/4 v0, 0x1

    .line 29
    if-ne p0, v0, :cond_0

    .line 31
    return v0

    .line 32
    :cond_0
    const/4 p0, 0x0

    .line 33
    return p0
.end method

.method private static final w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    const-string v0, "Route "

    .line 3
    const-string v1, " could not find any NavType for argument "

    .line 5
    const-string v2, " of type "

    .line 7
    invoke-static {v0, p2, v1, p0, v2}, Landroidx/constraintlayout/core/parser/b;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 10
    move-result-object p0

    .line 11
    const-string p2, " - typeMap received was "

    .line 13
    invoke-static {p0, p1, p2, p3}, Landroidx/fragment/app/v0;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.class final synthetic Lkotlinx/serialization/l0;
.super Ljava/lang/Object;
.source "SerializersJvm.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSerializersJvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SerializersJvm.kt\nkotlinx/serialization/SerializersKt__SerializersJvmKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,201:1\n11165#2:202\n11500#2,3:203\n1557#3:206\n1628#3,3:207\n37#4,2:210\n1#5:212\n*S KotlinDebug\n*F\n+ 1 SerializersJvm.kt\nkotlinx/serialization/SerializersKt__SerializersJvmKt\n*L\n113#1:202\n113#1:203,3\n140#1:206\n140#1:207,3\n169#1:210,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010 \n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u001a\u001b\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u001a\u001d\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000\u00a2\u0006\u0004\u0008\u0006\u0010\u0005\u001a\u001f\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002*\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u0000\u00a2\u0006\u0004\u0008\u0008\u0010\t\u001a!\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002*\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u0000\u00a2\u0006\u0004\u0008\n\u0010\t\u001a-\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002*\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000e\u001a/\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002*\u00020\u00072\n\u0010\u0001\u001a\u0006\u0012\u0002\u0008\u00030\u000f2\u0006\u0010\u000c\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011\u001aI\u0010\u0016\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0002\"\u0008\u0008\u0000\u0010\u0012*\u00020\u0003*\u00020\u00072\u000c\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u000f2\u0014\u0010\u0015\u001a\u0010\u0012\u000c\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00020\u0014H\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0017\u001a+\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002*\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00182\u0006\u0010\u000c\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u001a\u001a\u0017\u0010\u001b\u001a\u0006\u0012\u0002\u0008\u00030\u000f*\u00020\u0000H\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001c\u00a8\u0006\u001d"
    }
    d2 = {
        "Ljava/lang/reflect/Type;",
        "type",
        "Lkotlinx/serialization/j;",
        "",
        "d",
        "(Ljava/lang/reflect/Type;)Lkotlinx/serialization/j;",
        "h",
        "Lkotlinx/serialization/modules/f;",
        "e",
        "(Lkotlinx/serialization/modules/f;Ljava/lang/reflect/Type;)Lkotlinx/serialization/j;",
        "i",
        "",
        "failOnMissingTypeArgSerializer",
        "f",
        "(Lkotlinx/serialization/modules/f;Ljava/lang/reflect/Type;Z)Lkotlinx/serialization/j;",
        "Ljava/lang/Class;",
        "j",
        "(Lkotlinx/serialization/modules/f;Ljava/lang/Class;Z)Lkotlinx/serialization/j;",
        "T",
        "jClass",
        "",
        "typeArgumentsSerializers",
        "c",
        "(Lkotlinx/serialization/modules/f;Ljava/lang/Class;Ljava/util/List;)Lkotlinx/serialization/j;",
        "Ljava/lang/reflect/GenericArrayType;",
        "a",
        "(Lkotlinx/serialization/modules/f;Ljava/lang/reflect/GenericArrayType;Z)Lkotlinx/serialization/j;",
        "b",
        "(Ljava/lang/reflect/Type;)Ljava/lang/Class;",
        "kotlinx-serialization-core"
    }
    k = 0x5
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
    xs = "kotlinx/serialization/SerializersKt"
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nSerializersJvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SerializersJvm.kt\nkotlinx/serialization/SerializersKt__SerializersJvmKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,201:1\n11165#2:202\n11500#2,3:203\n1557#3:206\n1628#3,3:207\n37#4,2:210\n1#5:212\n*S KotlinDebug\n*F\n+ 1 SerializersJvm.kt\nkotlinx/serialization/SerializersKt__SerializersJvmKt\n*L\n113#1:202\n113#1:203,3\n140#1:206\n140#1:207,3\n169#1:210,2\n*E\n"
    }
.end annotation


# direct methods
.method private static final a(Lkotlinx/serialization/modules/f;Ljava/lang/reflect/GenericArrayType;Z)Lkotlinx/serialization/j;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/serialization/modules/f;",
            "Ljava/lang/reflect/GenericArrayType;",
            "Z)",
            "Lkotlinx/serialization/j<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/lang/reflect/GenericArrayType;->getGenericComponentType()Ljava/lang/reflect/Type;

    .line 4
    move-result-object p1

    .line 5
    instance-of v0, p1, Ljava/lang/reflect/WildcardType;

    .line 7
    if-eqz v0, :cond_0

    .line 9
    check-cast p1, Ljava/lang/reflect/WildcardType;

    .line 11
    invoke-interface {p1}, Ljava/lang/reflect/WildcardType;->getUpperBounds()[Ljava/lang/reflect/Type;

    .line 14
    move-result-object p1

    .line 15
    const-string v0, "getUpperBounds(...)"

    .line 17
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    invoke-static {p1}, Lkotlin/collections/ArraysKt;->jc([Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Ljava/lang/reflect/Type;

    .line 26
    :cond_0
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 29
    if-eqz p2, :cond_1

    .line 31
    invoke-static {p0, p1}, Lkotlinx/serialization/l0;->e(Lkotlinx/serialization/modules/f;Ljava/lang/reflect/Type;)Lkotlinx/serialization/j;

    .line 34
    move-result-object p0

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    invoke-static {p0, p1}, Lkotlinx/serialization/l0;->i(Lkotlinx/serialization/modules/f;Ljava/lang/reflect/Type;)Lkotlinx/serialization/j;

    .line 39
    move-result-object p0

    .line 40
    if-nez p0, :cond_2

    .line 42
    const/4 p0, 0x0

    .line 43
    return-object p0

    .line 44
    :cond_2
    :goto_0
    instance-of p2, p1, Ljava/lang/reflect/ParameterizedType;

    .line 46
    if-eqz p2, :cond_3

    .line 48
    check-cast p1, Ljava/lang/reflect/ParameterizedType;

    .line 50
    invoke-interface {p1}, Ljava/lang/reflect/ParameterizedType;->getRawType()Ljava/lang/reflect/Type;

    .line 53
    move-result-object p1

    .line 54
    const-string p2, "null cannot be cast to non-null type java.lang.Class<*>"

    .line 56
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 59
    check-cast p1, Ljava/lang/Class;

    .line 61
    invoke-static {p1}, Lkotlin/jvm/internal/Reflection;->d(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 64
    move-result-object p1

    .line 65
    goto :goto_1

    .line 66
    :cond_3
    instance-of p2, p1, Lkotlin/reflect/KClass;

    .line 68
    if-eqz p2, :cond_4

    .line 70
    check-cast p1, Lkotlin/reflect/KClass;

    .line 72
    :goto_1
    const-string p2, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>"

    .line 74
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 77
    invoke-static {p1, p0}, Lcc/a;->a(Lkotlin/reflect/KClass;Lkotlinx/serialization/j;)Lkotlinx/serialization/j;

    .line 80
    move-result-object p0

    .line 81
    return-object p0

    .line 82
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 84
    new-instance p2, Ljava/lang/StringBuilder;

    .line 86
    const-string v0, "unsupported type in GenericArray: "

    .line 88
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 91
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 94
    move-result-object p1

    .line 95
    invoke-static {p1}, Lkotlin/jvm/internal/Reflection;->d(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 98
    move-result-object p1

    .line 99
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 102
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 105
    move-result-object p1

    .line 106
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 109
    throw p0
.end method

.method private static final b(Ljava/lang/reflect/Type;)Ljava/lang/Class;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/reflect/Type;",
            ")",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p0, Ljava/lang/Class;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p0, Ljava/lang/Class;

    .line 7
    return-object p0

    .line 8
    :cond_0
    instance-of v0, p0, Ljava/lang/reflect/ParameterizedType;

    .line 10
    if-eqz v0, :cond_1

    .line 12
    check-cast p0, Ljava/lang/reflect/ParameterizedType;

    .line 14
    invoke-interface {p0}, Ljava/lang/reflect/ParameterizedType;->getRawType()Ljava/lang/reflect/Type;

    .line 17
    move-result-object p0

    .line 18
    const-string v0, "getRawType(...)"

    .line 20
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    invoke-static {p0}, Lkotlinx/serialization/l0;->b(Ljava/lang/reflect/Type;)Ljava/lang/Class;

    .line 26
    move-result-object p0

    .line 27
    return-object p0

    .line 28
    :cond_1
    instance-of v0, p0, Ljava/lang/reflect/WildcardType;

    .line 30
    if-eqz v0, :cond_2

    .line 32
    check-cast p0, Ljava/lang/reflect/WildcardType;

    .line 34
    invoke-interface {p0}, Ljava/lang/reflect/WildcardType;->getUpperBounds()[Ljava/lang/reflect/Type;

    .line 37
    move-result-object p0

    .line 38
    const-string v0, "getUpperBounds(...)"

    .line 40
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    invoke-static {p0}, Lkotlin/collections/ArraysKt;->jc([Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    move-result-object p0

    .line 47
    const-string v0, "first(...)"

    .line 49
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    check-cast p0, Ljava/lang/reflect/Type;

    .line 54
    invoke-static {p0}, Lkotlinx/serialization/l0;->b(Ljava/lang/reflect/Type;)Ljava/lang/Class;

    .line 57
    move-result-object p0

    .line 58
    return-object p0

    .line 59
    :cond_2
    instance-of v0, p0, Ljava/lang/reflect/GenericArrayType;

    .line 61
    if-eqz v0, :cond_3

    .line 63
    check-cast p0, Ljava/lang/reflect/GenericArrayType;

    .line 65
    invoke-interface {p0}, Ljava/lang/reflect/GenericArrayType;->getGenericComponentType()Ljava/lang/reflect/Type;

    .line 68
    move-result-object p0

    .line 69
    const-string v0, "getGenericComponentType(...)"

    .line 71
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 74
    invoke-static {p0}, Lkotlinx/serialization/l0;->b(Ljava/lang/reflect/Type;)Ljava/lang/Class;

    .line 77
    move-result-object p0

    .line 78
    return-object p0

    .line 79
    :cond_3
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 81
    new-instance v1, Ljava/lang/StringBuilder;

    .line 83
    const-string v2, "type should be an instance of Class<?>, GenericArrayType, ParametrizedType or WildcardType, but actual argument "

    .line 85
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 88
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 91
    const-string v2, " has type "

    .line 93
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 99
    move-result-object p0

    .line 100
    invoke-static {p0}, Lkotlin/jvm/internal/Reflection;->d(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 103
    move-result-object p0

    .line 104
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 107
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 110
    move-result-object p0

    .line 111
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 114
    throw v0
.end method

.method private static final c(Lkotlinx/serialization/modules/f;Ljava/lang/Class;Ljava/util/List;)Lkotlinx/serialization/j;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlinx/serialization/modules/f;",
            "Ljava/lang/Class<",
            "TT;>;",
            "Ljava/util/List<",
            "+",
            "Lkotlinx/serialization/j<",
            "Ljava/lang/Object;",
            ">;>;)",
            "Lkotlinx/serialization/j<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    move-object v0, p2

    .line 2
    check-cast v0, Ljava/util/Collection;

    .line 4
    const/4 v1, 0x0

    .line 5
    new-array v1, v1, [Lkotlinx/serialization/j;

    .line 7
    invoke-interface {v0, v1}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 10
    move-result-object v0

    .line 11
    check-cast v0, [Lkotlinx/serialization/j;

    .line 13
    array-length v1, v0

    .line 14
    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 17
    move-result-object v0

    .line 18
    check-cast v0, [Lkotlinx/serialization/j;

    .line 20
    invoke-static {p1, v0}, Lkotlinx/serialization/internal/e2;->c(Ljava/lang/Class;[Lkotlinx/serialization/j;)Lkotlinx/serialization/j;

    .line 23
    move-result-object v0

    .line 24
    if-eqz v0, :cond_0

    .line 26
    return-object v0

    .line 27
    :cond_0
    invoke-static {p1}, Lkotlin/jvm/internal/Reflection;->d(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 30
    move-result-object v0

    .line 31
    invoke-static {v0}, Lkotlinx/serialization/internal/t2;->b(Lkotlin/reflect/KClass;)Lkotlinx/serialization/j;

    .line 34
    move-result-object v1

    .line 35
    if-nez v1, :cond_3

    .line 37
    invoke-virtual {p0, v0, p2}, Lkotlinx/serialization/modules/f;->c(Lkotlin/reflect/KClass;Ljava/util/List;)Lkotlinx/serialization/j;

    .line 40
    move-result-object p0

    .line 41
    if-nez p0, :cond_2

    .line 43
    invoke-virtual {p1}, Ljava/lang/Class;->isInterface()Z

    .line 46
    move-result p0

    .line 47
    if-eqz p0, :cond_1

    .line 49
    new-instance p0, Lkotlinx/serialization/p;

    .line 51
    invoke-static {p1}, Lkotlin/jvm/internal/Reflection;->d(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 54
    move-result-object p1

    .line 55
    invoke-direct {p0, p1}, Lkotlinx/serialization/p;-><init>(Lkotlin/reflect/KClass;)V

    .line 58
    return-object p0

    .line 59
    :cond_1
    const/4 p0, 0x0

    .line 60
    :cond_2
    return-object p0

    .line 61
    :cond_3
    return-object v1
.end method

.method public static final d(Ljava/lang/reflect/Type;)Lkotlinx/serialization/j;
    .locals 1
    .param p0    # Ljava/lang/reflect/Type;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/reflect/Type;",
            ")",
            "Lkotlinx/serialization/j<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "type"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-static {}, Lkotlinx/serialization/modules/k;->a()Lkotlinx/serialization/modules/f;

    .line 9
    move-result-object v0

    .line 10
    invoke-static {v0, p0}, Lkotlinx/serialization/l0;->e(Lkotlinx/serialization/modules/f;Ljava/lang/reflect/Type;)Lkotlinx/serialization/j;

    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static final e(Lkotlinx/serialization/modules/f;Ljava/lang/reflect/Type;)Lkotlinx/serialization/j;
    .locals 1
    .param p0    # Lkotlinx/serialization/modules/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/lang/reflect/Type;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/serialization/modules/f;",
            "Ljava/lang/reflect/Type;",
            ")",
            "Lkotlinx/serialization/j<",
            "Ljava/lang/Object;",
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
    const-string v0, "type"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const/4 v0, 0x1

    .line 12
    invoke-static {p0, p1, v0}, Lkotlinx/serialization/l0;->f(Lkotlinx/serialization/modules/f;Ljava/lang/reflect/Type;Z)Lkotlinx/serialization/j;

    .line 15
    move-result-object p0

    .line 16
    if-eqz p0, :cond_0

    .line 18
    return-object p0

    .line 19
    :cond_0
    invoke-static {p1}, Lkotlinx/serialization/l0;->b(Ljava/lang/reflect/Type;)Ljava/lang/Class;

    .line 22
    move-result-object p0

    .line 23
    invoke-static {p0}, Lkotlinx/serialization/internal/e2;->t(Ljava/lang/Class;)Ljava/lang/Void;

    .line 26
    const/4 p0, 0x0

    .line 27
    throw p0
.end method

.method private static final f(Lkotlinx/serialization/modules/f;Ljava/lang/reflect/Type;Z)Lkotlinx/serialization/j;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/serialization/modules/f;",
            "Ljava/lang/reflect/Type;",
            "Z)",
            "Lkotlinx/serialization/j<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Ljava/lang/reflect/GenericArrayType;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p1, Ljava/lang/reflect/GenericArrayType;

    .line 7
    invoke-static {p0, p1, p2}, Lkotlinx/serialization/l0;->a(Lkotlinx/serialization/modules/f;Ljava/lang/reflect/GenericArrayType;Z)Lkotlinx/serialization/j;

    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    instance-of v0, p1, Ljava/lang/Class;

    .line 14
    if-eqz v0, :cond_1

    .line 16
    check-cast p1, Ljava/lang/Class;

    .line 18
    invoke-static {p0, p1, p2}, Lkotlinx/serialization/l0;->j(Lkotlinx/serialization/modules/f;Ljava/lang/Class;Z)Lkotlinx/serialization/j;

    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :cond_1
    instance-of v0, p1, Ljava/lang/reflect/ParameterizedType;

    .line 25
    const/4 v1, 0x2

    .line 26
    const/4 v2, 0x0

    .line 27
    const/4 v3, 0x0

    .line 28
    if-eqz v0, :cond_d

    .line 30
    check-cast p1, Ljava/lang/reflect/ParameterizedType;

    .line 32
    invoke-interface {p1}, Ljava/lang/reflect/ParameterizedType;->getRawType()Ljava/lang/reflect/Type;

    .line 35
    move-result-object v0

    .line 36
    const-string v4, "null cannot be cast to non-null type java.lang.Class<*>"

    .line 38
    invoke-static {v0, v4}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    check-cast v0, Ljava/lang/Class;

    .line 43
    invoke-interface {p1}, Ljava/lang/reflect/ParameterizedType;->getActualTypeArguments()[Ljava/lang/reflect/Type;

    .line 46
    move-result-object p1

    .line 47
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 50
    if-eqz p2, :cond_2

    .line 52
    new-instance p2, Ljava/util/ArrayList;

    .line 54
    array-length v2, p1

    .line 55
    invoke-direct {p2, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 58
    array-length v2, p1

    .line 59
    move v4, v3

    .line 60
    :goto_0
    if-ge v4, v2, :cond_4

    .line 62
    aget-object v5, p1, v4

    .line 64
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 67
    invoke-static {p0, v5}, Lkotlinx/serialization/l0;->e(Lkotlinx/serialization/modules/f;Ljava/lang/reflect/Type;)Lkotlinx/serialization/j;

    .line 70
    move-result-object v5

    .line 71
    invoke-virtual {p2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 74
    add-int/lit8 v4, v4, 0x1

    .line 76
    goto :goto_0

    .line 77
    :cond_2
    new-instance p2, Ljava/util/ArrayList;

    .line 79
    array-length v4, p1

    .line 80
    invoke-direct {p2, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 83
    array-length v4, p1

    .line 84
    move v5, v3

    .line 85
    :goto_1
    if-ge v5, v4, :cond_4

    .line 87
    aget-object v6, p1, v5

    .line 89
    invoke-static {v6}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 92
    invoke-static {p0, v6}, Lkotlinx/serialization/l0;->i(Lkotlinx/serialization/modules/f;Ljava/lang/reflect/Type;)Lkotlinx/serialization/j;

    .line 95
    move-result-object v6

    .line 96
    if-nez v6, :cond_3

    .line 98
    return-object v2

    .line 99
    :cond_3
    invoke-virtual {p2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 102
    add-int/lit8 v5, v5, 0x1

    .line 104
    goto :goto_1

    .line 105
    :cond_4
    const-class p1, Ljava/util/Set;

    .line 107
    invoke-virtual {p1, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 110
    move-result p1

    .line 111
    if-eqz p1, :cond_5

    .line 113
    invoke-interface {p2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 116
    move-result-object p0

    .line 117
    check-cast p0, Lkotlinx/serialization/j;

    .line 119
    invoke-static {p0}, Lcc/a;->o(Lkotlinx/serialization/j;)Lkotlinx/serialization/j;

    .line 122
    move-result-object p0

    .line 123
    return-object p0

    .line 124
    :cond_5
    const-class p1, Ljava/util/List;

    .line 126
    invoke-virtual {p1, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 129
    move-result p1

    .line 130
    if-nez p1, :cond_c

    .line 132
    const-class p1, Ljava/util/Collection;

    .line 134
    invoke-virtual {p1, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 137
    move-result p1

    .line 138
    if-eqz p1, :cond_6

    .line 140
    goto/16 :goto_3

    .line 142
    :cond_6
    const-class p1, Ljava/util/Map;

    .line 144
    invoke-virtual {p1, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 147
    move-result p1

    .line 148
    const/4 v2, 0x1

    .line 149
    if-eqz p1, :cond_7

    .line 151
    invoke-interface {p2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 154
    move-result-object p0

    .line 155
    check-cast p0, Lkotlinx/serialization/j;

    .line 157
    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 160
    move-result-object p1

    .line 161
    check-cast p1, Lkotlinx/serialization/j;

    .line 163
    invoke-static {p0, p1}, Lcc/a;->l(Lkotlinx/serialization/j;Lkotlinx/serialization/j;)Lkotlinx/serialization/j;

    .line 166
    move-result-object p0

    .line 167
    return-object p0

    .line 168
    :cond_7
    const-class p1, Ljava/util/Map$Entry;

    .line 170
    invoke-virtual {p1, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 173
    move-result p1

    .line 174
    if-eqz p1, :cond_8

    .line 176
    invoke-interface {p2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 179
    move-result-object p0

    .line 180
    check-cast p0, Lkotlinx/serialization/j;

    .line 182
    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 185
    move-result-object p1

    .line 186
    check-cast p1, Lkotlinx/serialization/j;

    .line 188
    invoke-static {p0, p1}, Lcc/a;->k(Lkotlinx/serialization/j;Lkotlinx/serialization/j;)Lkotlinx/serialization/j;

    .line 191
    move-result-object p0

    .line 192
    return-object p0

    .line 193
    :cond_8
    const-class p1, Lkotlin/Pair;

    .line 195
    invoke-virtual {p1, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 198
    move-result p1

    .line 199
    if-eqz p1, :cond_9

    .line 201
    invoke-interface {p2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 204
    move-result-object p0

    .line 205
    check-cast p0, Lkotlinx/serialization/j;

    .line 207
    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 210
    move-result-object p1

    .line 211
    check-cast p1, Lkotlinx/serialization/j;

    .line 213
    invoke-static {p0, p1}, Lcc/a;->n(Lkotlinx/serialization/j;Lkotlinx/serialization/j;)Lkotlinx/serialization/j;

    .line 216
    move-result-object p0

    .line 217
    return-object p0

    .line 218
    :cond_9
    const-class p1, Lkotlin/Triple;

    .line 220
    invoke-virtual {p1, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 223
    move-result p1

    .line 224
    if-eqz p1, :cond_a

    .line 226
    invoke-interface {p2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 229
    move-result-object p0

    .line 230
    check-cast p0, Lkotlinx/serialization/j;

    .line 232
    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 235
    move-result-object p1

    .line 236
    check-cast p1, Lkotlinx/serialization/j;

    .line 238
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 241
    move-result-object p2

    .line 242
    check-cast p2, Lkotlinx/serialization/j;

    .line 244
    invoke-static {p0, p1, p2}, Lcc/a;->q(Lkotlinx/serialization/j;Lkotlinx/serialization/j;Lkotlinx/serialization/j;)Lkotlinx/serialization/j;

    .line 247
    move-result-object p0

    .line 248
    return-object p0

    .line 249
    :cond_a
    new-instance p1, Ljava/util/ArrayList;

    .line 251
    const/16 v1, 0xa

    .line 253
    invoke-static {p2, v1}, Lkotlin/collections/CollectionsKt;->d0(Ljava/lang/Iterable;I)I

    .line 256
    move-result v1

    .line 257
    invoke-direct {p1, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 260
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 263
    move-result v1

    .line 264
    :goto_2
    if-ge v3, v1, :cond_b

    .line 266
    invoke-virtual {p2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 269
    move-result-object v2

    .line 270
    add-int/lit8 v3, v3, 0x1

    .line 272
    check-cast v2, Lkotlinx/serialization/j;

    .line 274
    const-string v4, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any?>"

    .line 276
    invoke-static {v2, v4}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 279
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 282
    goto :goto_2

    .line 283
    :cond_b
    invoke-static {p0, v0, p1}, Lkotlinx/serialization/l0;->c(Lkotlinx/serialization/modules/f;Ljava/lang/Class;Ljava/util/List;)Lkotlinx/serialization/j;

    .line 286
    move-result-object p0

    .line 287
    return-object p0

    .line 288
    :cond_c
    :goto_3
    invoke-interface {p2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 291
    move-result-object p0

    .line 292
    check-cast p0, Lkotlinx/serialization/j;

    .line 294
    invoke-static {p0}, Lcc/a;->i(Lkotlinx/serialization/j;)Lkotlinx/serialization/j;

    .line 297
    move-result-object p0

    .line 298
    return-object p0

    .line 299
    :cond_d
    instance-of p2, p1, Ljava/lang/reflect/WildcardType;

    .line 301
    if-eqz p2, :cond_e

    .line 303
    check-cast p1, Ljava/lang/reflect/WildcardType;

    .line 305
    invoke-interface {p1}, Ljava/lang/reflect/WildcardType;->getUpperBounds()[Ljava/lang/reflect/Type;

    .line 308
    move-result-object p1

    .line 309
    const-string p2, "getUpperBounds(...)"

    .line 311
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 314
    invoke-static {p1}, Lkotlin/collections/ArraysKt;->jc([Ljava/lang/Object;)Ljava/lang/Object;

    .line 317
    move-result-object p1

    .line 318
    const-string p2, "first(...)"

    .line 320
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 323
    check-cast p1, Ljava/lang/reflect/Type;

    .line 325
    invoke-static {p0, p1, v3, v1, v2}, Lkotlinx/serialization/l0;->g(Lkotlinx/serialization/modules/f;Ljava/lang/reflect/Type;ZILjava/lang/Object;)Lkotlinx/serialization/j;

    .line 328
    move-result-object p0

    .line 329
    return-object p0

    .line 330
    :cond_e
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 332
    new-instance p2, Ljava/lang/StringBuilder;

    .line 334
    const-string v0, "type should be an instance of Class<?>, GenericArrayType, ParametrizedType or WildcardType, but actual argument "

    .line 336
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 339
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 342
    const-string v0, " has type "

    .line 344
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 347
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 350
    move-result-object p1

    .line 351
    invoke-static {p1}, Lkotlin/jvm/internal/Reflection;->d(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 354
    move-result-object p1

    .line 355
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 358
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 361
    move-result-object p1

    .line 362
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 365
    throw p0
.end method

.method static synthetic g(Lkotlinx/serialization/modules/f;Ljava/lang/reflect/Type;ZILjava/lang/Object;)Lkotlinx/serialization/j;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 3
    if-eqz p3, :cond_0

    .line 5
    const/4 p2, 0x1

    .line 6
    :cond_0
    invoke-static {p0, p1, p2}, Lkotlinx/serialization/l0;->f(Lkotlinx/serialization/modules/f;Ljava/lang/reflect/Type;Z)Lkotlinx/serialization/j;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static final h(Ljava/lang/reflect/Type;)Lkotlinx/serialization/j;
    .locals 1
    .param p0    # Ljava/lang/reflect/Type;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/reflect/Type;",
            ")",
            "Lkotlinx/serialization/j<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const-string v0, "type"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-static {}, Lkotlinx/serialization/modules/k;->a()Lkotlinx/serialization/modules/f;

    .line 9
    move-result-object v0

    .line 10
    invoke-static {v0, p0}, Lkotlinx/serialization/l0;->i(Lkotlinx/serialization/modules/f;Ljava/lang/reflect/Type;)Lkotlinx/serialization/j;

    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static final i(Lkotlinx/serialization/modules/f;Ljava/lang/reflect/Type;)Lkotlinx/serialization/j;
    .locals 1
    .param p0    # Lkotlinx/serialization/modules/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/lang/reflect/Type;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/serialization/modules/f;",
            "Ljava/lang/reflect/Type;",
            ")",
            "Lkotlinx/serialization/j<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "type"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-static {p0, p1, v0}, Lkotlinx/serialization/l0;->f(Lkotlinx/serialization/modules/f;Ljava/lang/reflect/Type;Z)Lkotlinx/serialization/j;

    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method private static final j(Lkotlinx/serialization/modules/f;Ljava/lang/Class;Z)Lkotlinx/serialization/j;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/serialization/modules/f;",
            "Ljava/lang/Class<",
            "*>;Z)",
            "Lkotlinx/serialization/j<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Class;->isArray()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 7
    invoke-virtual {p1}, Ljava/lang/Class;->getComponentType()Ljava/lang/Class;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Ljava/lang/Class;->isPrimitive()Z

    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_2

    .line 17
    invoke-virtual {p1}, Ljava/lang/Class;->getComponentType()Ljava/lang/Class;

    .line 20
    move-result-object p1

    .line 21
    const-string v0, "getComponentType(...)"

    .line 23
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    if-eqz p2, :cond_0

    .line 28
    invoke-static {p0, p1}, Lkotlinx/serialization/l0;->e(Lkotlinx/serialization/modules/f;Ljava/lang/reflect/Type;)Lkotlinx/serialization/j;

    .line 31
    move-result-object p0

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    invoke-static {p0, p1}, Lkotlinx/serialization/l0;->i(Lkotlinx/serialization/modules/f;Ljava/lang/reflect/Type;)Lkotlinx/serialization/j;

    .line 36
    move-result-object p0

    .line 37
    if-nez p0, :cond_1

    .line 39
    const/4 p0, 0x0

    .line 40
    return-object p0

    .line 41
    :cond_1
    :goto_0
    invoke-static {p1}, Lkotlin/jvm/internal/Reflection;->d(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 44
    move-result-object p1

    .line 45
    invoke-static {p1, p0}, Lcc/a;->a(Lkotlin/reflect/KClass;Lkotlinx/serialization/j;)Lkotlinx/serialization/j;

    .line 48
    move-result-object p0

    .line 49
    return-object p0

    .line 50
    :cond_2
    sget-object p2, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 52
    invoke-static {p0, p1, p2}, Lkotlinx/serialization/l0;->c(Lkotlinx/serialization/modules/f;Ljava/lang/Class;Ljava/util/List;)Lkotlinx/serialization/j;

    .line 55
    move-result-object p0

    .line 56
    return-object p0
.end method

.class final synthetic Lkotlinx/serialization/o0;
.super Ljava/lang/Object;
.source "Serializers.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSerializers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Serializers.kt\nkotlinx/serialization/SerializersKt__SerializersKt\n+ 2 Platform.common.kt\nkotlinx/serialization/internal/Platform_commonKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 SerializersCache.kt\nkotlinx/serialization/SerializersCacheKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,421:1\n78#2:422\n78#2:423\n78#2:430\n78#2:431\n1557#3:424\n1628#3,3:425\n1557#3:432\n1628#3,3:433\n1557#3:436\n1628#3,3:437\n78#4:428\n78#4:429\n37#5,2:440\n*S KotlinDebug\n*F\n+ 1 Serializers.kt\nkotlinx/serialization/SerializersKt__SerializersKt\n*L\n35#1:422\n54#1:423\n232#1:430\n256#1:431\n190#1:424\n190#1:425,3\n267#1:432\n267#1:433,3\n269#1:436\n269#1:437,3\n223#1:428\n230#1:429\n334#1:440,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000P\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\u000e\n\u0002\u0008\u0006\n\u0002\u0010\u0011\n\u0002\u0008\u0006\u001a\u001e\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0001\"\u0006\u0008\u0000\u0010\u0000\u0018\u0001H\u0086\u0008\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u001a\"\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0001\"\u0006\u0008\u0000\u0010\u0000\u0018\u0001*\u00020\u0004H\u0086\u0008\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u001a\u001d\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00012\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\n\u0010\u000b\u001a=\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00012\n\u0010\r\u001a\u0006\u0012\u0002\u0008\u00030\u000c2\u0010\u0010\u000f\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007\u00a2\u0006\u0004\u0008\u0012\u0010\u0013\u001a\u001f\u0010\u0014\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u00012\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0014\u0010\u000b\u001a!\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0001*\u00020\u00042\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0015\u0010\u0016\u001aA\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0001*\u00020\u00042\n\u0010\r\u001a\u0006\u0012\u0002\u0008\u00030\u000c2\u0010\u0010\u000f\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007\u00a2\u0006\u0004\u0008\u0017\u0010\u0018\u001a#\u0010\u0019\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0001*\u00020\u00042\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0019\u0010\u0016\u001a-\u0010\u001b\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0001*\u00020\u00042\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001c\u001aI\u0010\u001e\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0001*\u00020\u00042\u000c\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020\t0\u000c2\u0014\u0010\u000f\u001a\u0010\u0012\u000c\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u0018\u001a9\u0010 \u001a\u0012\u0012\u000c\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0001\u0018\u00010\u000e*\u00020\u00042\u000c\u0010\u001f\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u000e2\u0006\u0010\u001a\u001a\u00020\u0010H\u0000\u00a2\u0006\u0004\u0008 \u0010!\u001a)\u0010\"\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0001\"\u0008\u0008\u0000\u0010\u0000*\u00020\t*\u0008\u0012\u0004\u0012\u00028\u00000\u000cH\u0007\u00a2\u0006\u0004\u0008\"\u0010#\u001a+\u0010$\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0001\"\u0008\u0008\u0000\u0010\u0000*\u00020\t*\u0008\u0012\u0004\u0012\u00028\u00000\u000cH\u0007\u00a2\u0006\u0004\u0008$\u0010#\u001aI\u0010)\u001a\u000c\u0012\u0006\u0008\u0001\u0012\u00020\t\u0018\u00010\u0001*\u0008\u0012\u0004\u0012\u00020\t0\u000c2\u0014\u0010%\u001a\u0010\u0012\u000c\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00010\u000e2\u000e\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\'0&H\u0000\u00a2\u0006\u0004\u0008)\u0010*\u001a9\u0010+\u001a\u000c\u0012\u0006\u0008\u0001\u0012\u00020\t\u0018\u00010\u0001*\u0008\u0012\u0004\u0012\u00020\t0\u000c2\u0014\u0010%\u001a\u0010\u0012\u000c\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00010\u000eH\u0002\u00a2\u0006\u0004\u0008+\u0010,\u001aI\u0010-\u001a\u000c\u0012\u0006\u0008\u0001\u0012\u00020\t\u0018\u00010\u0001*\u0008\u0012\u0004\u0012\u00020\t0\u000c2\u0014\u0010%\u001a\u0010\u0012\u000c\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00010\u000e2\u000e\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\'0&H\u0002\u00a2\u0006\u0004\u0008-\u0010*\u001a3\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0001\"\u0008\u0008\u0000\u0010\u0000*\u00020\t*\u0008\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010.\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008/\u00100\u001a\u001b\u00103\u001a\u0006\u0012\u0002\u0008\u00030\u00012\u0006\u00102\u001a\u000201H\u0001\u00a2\u0006\u0004\u00083\u00104\u001a\'\u00106\u001a\u0006\u0012\u0002\u0008\u00030\u00012\u0006\u00105\u001a\u00020\u00042\n\u0010\r\u001a\u0006\u0012\u0002\u0008\u00030\u000cH\u0001\u00a2\u0006\u0004\u00086\u00107\u001a9\u0010:\u001a\u0006\u0012\u0002\u0008\u00030\u00012\u0006\u00105\u001a\u00020\u00042\n\u0010\r\u001a\u0006\u0012\u0002\u0008\u00030\u000c2\u0010\u00109\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u000108H\u0001\u00a2\u0006\u0004\u0008:\u0010;\u001a\'\u0010<\u001a\u0006\u0012\u0002\u0008\u00030\u00012\u0006\u00105\u001a\u00020\u00042\n\u0010\r\u001a\u0006\u0012\u0002\u0008\u00030\u000cH\u0001\u00a2\u0006\u0004\u0008<\u00107\u001a9\u0010=\u001a\u0006\u0012\u0002\u0008\u00030\u00012\u0006\u00105\u001a\u00020\u00042\n\u0010\r\u001a\u0006\u0012\u0002\u0008\u00030\u000c2\u0010\u00109\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u000108H\u0001\u00a2\u0006\u0004\u0008=\u0010;\u00a8\u0006>"
    }
    d2 = {
        "T",
        "Lkotlinx/serialization/j;",
        "l",
        "()Lkotlinx/serialization/j;",
        "Lkotlinx/serialization/modules/f;",
        "p",
        "(Lkotlinx/serialization/modules/f;)Lkotlinx/serialization/j;",
        "Lkotlin/reflect/KType;",
        "type",
        "",
        "o",
        "(Lkotlin/reflect/KType;)Lkotlinx/serialization/j;",
        "Lkotlin/reflect/KClass;",
        "kClass",
        "",
        "typeArgumentsSerializers",
        "",
        "isNullable",
        "n",
        "(Lkotlin/reflect/KClass;Ljava/util/List;Z)Lkotlinx/serialization/j;",
        "x",
        "r",
        "(Lkotlinx/serialization/modules/f;Lkotlin/reflect/KType;)Lkotlinx/serialization/j;",
        "q",
        "(Lkotlinx/serialization/modules/f;Lkotlin/reflect/KClass;Ljava/util/List;Z)Lkotlinx/serialization/j;",
        "y",
        "failOnMissingTypeArgSerializer",
        "u",
        "(Lkotlinx/serialization/modules/f;Lkotlin/reflect/KType;Z)Lkotlinx/serialization/j;",
        "rootClass",
        "s",
        "typeArguments",
        "z",
        "(Lkotlinx/serialization/modules/f;Ljava/util/List;Z)Ljava/util/List;",
        "m",
        "(Lkotlin/reflect/KClass;)Lkotlinx/serialization/j;",
        "w",
        "serializers",
        "Lkotlin/Function0;",
        "Lkotlin/reflect/KClassifier;",
        "elementClassifierIfArray",
        "k",
        "(Lkotlin/reflect/KClass;Ljava/util/List;Lkotlin/jvm/functions/Function0;)Lkotlinx/serialization/j;",
        "d",
        "(Lkotlin/reflect/KClass;Ljava/util/List;)Lkotlinx/serialization/j;",
        "c",
        "shouldBeNullable",
        "j",
        "(Lkotlinx/serialization/j;Z)Lkotlinx/serialization/j;",
        "",
        "forClass",
        "g",
        "(Ljava/lang/String;)Lkotlinx/serialization/j;",
        "module",
        "h",
        "(Lkotlinx/serialization/modules/f;Lkotlin/reflect/KClass;)Lkotlinx/serialization/j;",
        "",
        "argSerializers",
        "i",
        "(Lkotlinx/serialization/modules/f;Lkotlin/reflect/KClass;[Lkotlinx/serialization/j;)Lkotlinx/serialization/j;",
        "e",
        "f",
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
        "SMAP\nSerializers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Serializers.kt\nkotlinx/serialization/SerializersKt__SerializersKt\n+ 2 Platform.common.kt\nkotlinx/serialization/internal/Platform_commonKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 SerializersCache.kt\nkotlinx/serialization/SerializersCacheKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,421:1\n78#2:422\n78#2:423\n78#2:430\n78#2:431\n1557#3:424\n1628#3,3:425\n1557#3:432\n1628#3,3:433\n1557#3:436\n1628#3,3:437\n78#4:428\n78#4:429\n37#5,2:440\n*S KotlinDebug\n*F\n+ 1 Serializers.kt\nkotlinx/serialization/SerializersKt__SerializersKt\n*L\n35#1:422\n54#1:423\n232#1:430\n256#1:431\n190#1:424\n190#1:425,3\n267#1:432\n267#1:433,3\n269#1:436\n269#1:437,3\n223#1:428\n230#1:429\n334#1:440,2\n*E\n"
    }
.end annotation


# direct methods
.method public static synthetic a()Lkotlin/reflect/KClassifier;
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Lkotlinx/serialization/o0;->t()Lkotlin/reflect/KClassifier;

    .line 4
    const/4 v0, 0x0

    .line 5
    throw v0
.end method

.method public static synthetic b(Ljava/util/List;)Lkotlin/reflect/KClassifier;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lkotlinx/serialization/o0;->v(Ljava/util/List;)Lkotlin/reflect/KClassifier;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final c(Lkotlin/reflect/KClass;Ljava/util/List;Lkotlin/jvm/functions/Function0;)Lkotlinx/serialization/j;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/reflect/KClass<",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/util/List<",
            "+",
            "Lkotlinx/serialization/j<",
            "Ljava/lang/Object;",
            ">;>;",
            "Lkotlin/jvm/functions/Function0<",
            "+",
            "Lkotlin/reflect/KClassifier;",
            ">;)",
            "Lkotlinx/serialization/j<",
            "+",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const-class v0, Ljava/util/Collection;

    .line 3
    invoke-static {v0}, Lkotlin/jvm/internal/Reflection;->d(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 6
    move-result-object v0

    .line 7
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-nez v0, :cond_b

    .line 14
    const-class v0, Ljava/util/List;

    .line 16
    invoke-static {v0}, Lkotlin/jvm/internal/Reflection;->d(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 19
    move-result-object v2

    .line 20
    invoke-static {p0, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 23
    move-result v2

    .line 24
    if-nez v2, :cond_b

    .line 26
    invoke-static {v0}, Lkotlin/jvm/internal/Reflection;->d(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 29
    move-result-object v0

    .line 30
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_b

    .line 36
    const-class v0, Ljava/util/ArrayList;

    .line 38
    invoke-static {v0}, Lkotlin/jvm/internal/Reflection;->d(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 41
    move-result-object v0

    .line 42
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 45
    move-result v0

    .line 46
    if-eqz v0, :cond_0

    .line 48
    goto/16 :goto_2

    .line 50
    :cond_0
    const-class v0, Ljava/util/HashSet;

    .line 52
    invoke-static {v0}, Lkotlin/jvm/internal/Reflection;->d(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 55
    move-result-object v0

    .line 56
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 59
    move-result v0

    .line 60
    if-eqz v0, :cond_1

    .line 62
    new-instance p0, Lkotlinx/serialization/internal/t0;

    .line 64
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 67
    move-result-object p1

    .line 68
    check-cast p1, Lkotlinx/serialization/j;

    .line 70
    invoke-direct {p0, p1}, Lkotlinx/serialization/internal/t0;-><init>(Lkotlinx/serialization/j;)V

    .line 73
    return-object p0

    .line 74
    :cond_1
    const-class v0, Ljava/util/Set;

    .line 76
    invoke-static {v0}, Lkotlin/jvm/internal/Reflection;->d(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 79
    move-result-object v2

    .line 80
    invoke-static {p0, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 83
    move-result v2

    .line 84
    if-nez v2, :cond_a

    .line 86
    invoke-static {v0}, Lkotlin/jvm/internal/Reflection;->d(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 89
    move-result-object v0

    .line 90
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 93
    move-result v0

    .line 94
    if-nez v0, :cond_a

    .line 96
    const-class v0, Ljava/util/LinkedHashSet;

    .line 98
    invoke-static {v0}, Lkotlin/jvm/internal/Reflection;->d(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 101
    move-result-object v0

    .line 102
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 105
    move-result v0

    .line 106
    if-eqz v0, :cond_2

    .line 108
    goto/16 :goto_1

    .line 110
    :cond_2
    const-class v0, Ljava/util/HashMap;

    .line 112
    invoke-static {v0}, Lkotlin/jvm/internal/Reflection;->d(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 115
    move-result-object v0

    .line 116
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 119
    move-result v0

    .line 120
    const/4 v2, 0x1

    .line 121
    if-eqz v0, :cond_3

    .line 123
    new-instance p0, Lkotlinx/serialization/internal/r0;

    .line 125
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 128
    move-result-object p2

    .line 129
    check-cast p2, Lkotlinx/serialization/j;

    .line 131
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 134
    move-result-object p1

    .line 135
    check-cast p1, Lkotlinx/serialization/j;

    .line 137
    invoke-direct {p0, p2, p1}, Lkotlinx/serialization/internal/r0;-><init>(Lkotlinx/serialization/j;Lkotlinx/serialization/j;)V

    .line 140
    return-object p0

    .line 141
    :cond_3
    const-class v0, Ljava/util/Map;

    .line 143
    invoke-static {v0}, Lkotlin/jvm/internal/Reflection;->d(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 146
    move-result-object v3

    .line 147
    invoke-static {p0, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 150
    move-result v3

    .line 151
    if-nez v3, :cond_9

    .line 153
    invoke-static {v0}, Lkotlin/jvm/internal/Reflection;->d(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 156
    move-result-object v0

    .line 157
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 160
    move-result v0

    .line 161
    if-nez v0, :cond_9

    .line 163
    const-class v0, Ljava/util/LinkedHashMap;

    .line 165
    invoke-static {v0}, Lkotlin/jvm/internal/Reflection;->d(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 168
    move-result-object v0

    .line 169
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 172
    move-result v0

    .line 173
    if-eqz v0, :cond_4

    .line 175
    goto/16 :goto_0

    .line 177
    :cond_4
    const-class v0, Ljava/util/Map$Entry;

    .line 179
    invoke-static {v0}, Lkotlin/jvm/internal/Reflection;->d(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 182
    move-result-object v0

    .line 183
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 186
    move-result v0

    .line 187
    if-eqz v0, :cond_5

    .line 189
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 192
    move-result-object p0

    .line 193
    check-cast p0, Lkotlinx/serialization/j;

    .line 195
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 198
    move-result-object p1

    .line 199
    check-cast p1, Lkotlinx/serialization/j;

    .line 201
    invoke-static {p0, p1}, Lcc/a;->k(Lkotlinx/serialization/j;Lkotlinx/serialization/j;)Lkotlinx/serialization/j;

    .line 204
    move-result-object p0

    .line 205
    return-object p0

    .line 206
    :cond_5
    const-class v0, Lkotlin/Pair;

    .line 208
    invoke-static {v0}, Lkotlin/jvm/internal/Reflection;->d(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 211
    move-result-object v0

    .line 212
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 215
    move-result v0

    .line 216
    if-eqz v0, :cond_6

    .line 218
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 221
    move-result-object p0

    .line 222
    check-cast p0, Lkotlinx/serialization/j;

    .line 224
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 227
    move-result-object p1

    .line 228
    check-cast p1, Lkotlinx/serialization/j;

    .line 230
    invoke-static {p0, p1}, Lcc/a;->n(Lkotlinx/serialization/j;Lkotlinx/serialization/j;)Lkotlinx/serialization/j;

    .line 233
    move-result-object p0

    .line 234
    return-object p0

    .line 235
    :cond_6
    const-class v0, Lkotlin/Triple;

    .line 237
    invoke-static {v0}, Lkotlin/jvm/internal/Reflection;->d(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 240
    move-result-object v0

    .line 241
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 244
    move-result v0

    .line 245
    if-eqz v0, :cond_7

    .line 247
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 250
    move-result-object p0

    .line 251
    check-cast p0, Lkotlinx/serialization/j;

    .line 253
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 256
    move-result-object p2

    .line 257
    check-cast p2, Lkotlinx/serialization/j;

    .line 259
    const/4 v0, 0x2

    .line 260
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 263
    move-result-object p1

    .line 264
    check-cast p1, Lkotlinx/serialization/j;

    .line 266
    invoke-static {p0, p2, p1}, Lcc/a;->q(Lkotlinx/serialization/j;Lkotlinx/serialization/j;Lkotlinx/serialization/j;)Lkotlinx/serialization/j;

    .line 269
    move-result-object p0

    .line 270
    return-object p0

    .line 271
    :cond_7
    invoke-static {p0}, Lkotlinx/serialization/internal/e2;->q(Lkotlin/reflect/KClass;)Z

    .line 274
    move-result p0

    .line 275
    if-eqz p0, :cond_8

    .line 277
    invoke-interface {p2}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 280
    move-result-object p0

    .line 281
    const-string p2, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>"

    .line 283
    invoke-static {p0, p2}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 286
    check-cast p0, Lkotlin/reflect/KClass;

    .line 288
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 291
    move-result-object p1

    .line 292
    check-cast p1, Lkotlinx/serialization/j;

    .line 294
    invoke-static {p0, p1}, Lcc/a;->a(Lkotlin/reflect/KClass;Lkotlinx/serialization/j;)Lkotlinx/serialization/j;

    .line 297
    move-result-object p0

    .line 298
    return-object p0

    .line 299
    :cond_8
    const/4 p0, 0x0

    .line 300
    return-object p0

    .line 301
    :cond_9
    :goto_0
    new-instance p0, Lkotlinx/serialization/internal/e1;

    .line 303
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 306
    move-result-object p2

    .line 307
    check-cast p2, Lkotlinx/serialization/j;

    .line 309
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 312
    move-result-object p1

    .line 313
    check-cast p1, Lkotlinx/serialization/j;

    .line 315
    invoke-direct {p0, p2, p1}, Lkotlinx/serialization/internal/e1;-><init>(Lkotlinx/serialization/j;Lkotlinx/serialization/j;)V

    .line 318
    return-object p0

    .line 319
    :cond_a
    :goto_1
    new-instance p0, Lkotlinx/serialization/internal/g1;

    .line 321
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 324
    move-result-object p1

    .line 325
    check-cast p1, Lkotlinx/serialization/j;

    .line 327
    invoke-direct {p0, p1}, Lkotlinx/serialization/internal/g1;-><init>(Lkotlinx/serialization/j;)V

    .line 330
    return-object p0

    .line 331
    :cond_b
    :goto_2
    new-instance p0, Lkotlinx/serialization/internal/f;

    .line 333
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 336
    move-result-object p1

    .line 337
    check-cast p1, Lkotlinx/serialization/j;

    .line 339
    invoke-direct {p0, p1}, Lkotlinx/serialization/internal/f;-><init>(Lkotlinx/serialization/j;)V

    .line 342
    return-object p0
.end method

.method private static final d(Lkotlin/reflect/KClass;Ljava/util/List;)Lkotlinx/serialization/j;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/reflect/KClass<",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/util/List<",
            "+",
            "Lkotlinx/serialization/j<",
            "Ljava/lang/Object;",
            ">;>;)",
            "Lkotlinx/serialization/j<",
            "+",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Ljava/util/Collection;

    .line 3
    const/4 v0, 0x0

    .line 4
    new-array v0, v0, [Lkotlinx/serialization/j;

    .line 6
    invoke-interface {p1, v0}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 9
    move-result-object p1

    .line 10
    check-cast p1, [Lkotlinx/serialization/j;

    .line 12
    array-length v0, p1

    .line 13
    invoke-static {p1, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 16
    move-result-object p1

    .line 17
    check-cast p1, [Lkotlinx/serialization/j;

    .line 19
    invoke-static {p0, p1}, Lkotlinx/serialization/internal/e2;->d(Lkotlin/reflect/KClass;[Lkotlinx/serialization/j;)Lkotlinx/serialization/j;

    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method

.method public static final e(Lkotlinx/serialization/modules/f;Lkotlin/reflect/KClass;)Lkotlinx/serialization/j;
    .locals 2
    .param p0    # Lkotlinx/serialization/modules/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/reflect/KClass;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/serialization/modules/f;",
            "Lkotlin/reflect/KClass<",
            "*>;)",
            "Lkotlinx/serialization/j<",
            "*>;"
        }
    .end annotation

    .annotation build Lkotlin/PublishedApi;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "module"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "kClass"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const/4 v0, 0x0

    .line 12
    const/4 v1, 0x2

    .line 13
    invoke-static {p0, p1, v0, v1, v0}, Lkotlinx/serialization/modules/f;->d(Lkotlinx/serialization/modules/f;Lkotlin/reflect/KClass;Ljava/util/List;ILjava/lang/Object;)Lkotlinx/serialization/j;

    .line 16
    move-result-object p0

    .line 17
    if-nez p0, :cond_0

    .line 19
    new-instance p0, Lkotlinx/serialization/p;

    .line 21
    invoke-direct {p0, p1}, Lkotlinx/serialization/p;-><init>(Lkotlin/reflect/KClass;)V

    .line 24
    :cond_0
    return-object p0
.end method

.method public static final f(Lkotlinx/serialization/modules/f;Lkotlin/reflect/KClass;[Lkotlinx/serialization/j;)Lkotlinx/serialization/j;
    .locals 1
    .param p0    # Lkotlinx/serialization/modules/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/reflect/KClass;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # [Lkotlinx/serialization/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/serialization/modules/f;",
            "Lkotlin/reflect/KClass<",
            "*>;[",
            "Lkotlinx/serialization/j<",
            "*>;)",
            "Lkotlinx/serialization/j<",
            "*>;"
        }
    .end annotation

    .annotation build Lkotlin/PublishedApi;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "module"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "kClass"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "argSerializers"

    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    invoke-static {p2}, Lkotlin/collections/ArraysKt;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 19
    move-result-object p2

    .line 20
    invoke-virtual {p0, p1, p2}, Lkotlinx/serialization/modules/f;->c(Lkotlin/reflect/KClass;Ljava/util/List;)Lkotlinx/serialization/j;

    .line 23
    move-result-object p0

    .line 24
    if-nez p0, :cond_0

    .line 26
    new-instance p0, Lkotlinx/serialization/p;

    .line 28
    invoke-direct {p0, p1}, Lkotlinx/serialization/p;-><init>(Lkotlin/reflect/KClass;)V

    .line 31
    :cond_0
    return-object p0
.end method

.method public static final g(Ljava/lang/String;)Lkotlinx/serialization/j;
    .locals 1
    .param p0    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lkotlinx/serialization/j<",
            "*>;"
        }
    .end annotation

    .annotation build Lkotlin/PublishedApi;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "forClass"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Lkotlinx/serialization/SerializationException;

    .line 8
    invoke-static {p0}, Lkotlinx/serialization/internal/f2;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 11
    move-result-object p0

    .line 12
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 15
    throw v0
.end method

.method public static final h(Lkotlinx/serialization/modules/f;Lkotlin/reflect/KClass;)Lkotlinx/serialization/j;
    .locals 2
    .param p0    # Lkotlinx/serialization/modules/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/reflect/KClass;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/serialization/modules/f;",
            "Lkotlin/reflect/KClass<",
            "*>;)",
            "Lkotlinx/serialization/j<",
            "*>;"
        }
    .end annotation

    .annotation build Lkotlin/PublishedApi;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "module"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "kClass"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const/4 v0, 0x2

    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-static {p0, p1, v1, v0, v1}, Lkotlinx/serialization/modules/f;->d(Lkotlinx/serialization/modules/f;Lkotlin/reflect/KClass;Ljava/util/List;ILjava/lang/Object;)Lkotlinx/serialization/j;

    .line 16
    move-result-object p0

    .line 17
    if-eqz p0, :cond_0

    .line 19
    return-object p0

    .line 20
    :cond_0
    invoke-static {p1}, Lkotlinx/serialization/internal/f2;->j(Lkotlin/reflect/KClass;)Ljava/lang/Void;

    .line 23
    throw v1
.end method

.method public static final i(Lkotlinx/serialization/modules/f;Lkotlin/reflect/KClass;[Lkotlinx/serialization/j;)Lkotlinx/serialization/j;
    .locals 1
    .param p0    # Lkotlinx/serialization/modules/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/reflect/KClass;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # [Lkotlinx/serialization/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/serialization/modules/f;",
            "Lkotlin/reflect/KClass<",
            "*>;[",
            "Lkotlinx/serialization/j<",
            "*>;)",
            "Lkotlinx/serialization/j<",
            "*>;"
        }
    .end annotation

    .annotation build Lkotlin/PublishedApi;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "module"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "kClass"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "argSerializers"

    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    invoke-static {p2}, Lkotlin/collections/ArraysKt;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 19
    move-result-object p2

    .line 20
    invoke-virtual {p0, p1, p2}, Lkotlinx/serialization/modules/f;->c(Lkotlin/reflect/KClass;Ljava/util/List;)Lkotlinx/serialization/j;

    .line 23
    move-result-object p0

    .line 24
    if-eqz p0, :cond_0

    .line 26
    return-object p0

    .line 27
    :cond_0
    invoke-static {p1}, Lkotlinx/serialization/internal/f2;->j(Lkotlin/reflect/KClass;)Ljava/lang/Void;

    .line 30
    const/4 p0, 0x0

    .line 31
    throw p0
.end method

.method private static final j(Lkotlinx/serialization/j;Z)Lkotlinx/serialization/j;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlinx/serialization/j<",
            "TT;>;Z)",
            "Lkotlinx/serialization/j<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    invoke-static {p0}, Lcc/a;->v(Lkotlinx/serialization/j;)Lkotlinx/serialization/j;

    .line 6
    move-result-object p0

    .line 7
    return-object p0

    .line 8
    :cond_0
    const-string p1, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.SerializersKt__SerializersKt.nullable?>"

    .line 10
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    return-object p0
.end method

.method public static final k(Lkotlin/reflect/KClass;Ljava/util/List;Lkotlin/jvm/functions/Function0;)Lkotlinx/serialization/j;
    .locals 1
    .param p0    # Lkotlin/reflect/KClass;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/util/List;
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
            "Lkotlin/reflect/KClass<",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/util/List<",
            "+",
            "Lkotlinx/serialization/j<",
            "Ljava/lang/Object;",
            ">;>;",
            "Lkotlin/jvm/functions/Function0<",
            "+",
            "Lkotlin/reflect/KClassifier;",
            ">;)",
            "Lkotlinx/serialization/j<",
            "+",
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
    const-string v0, "serializers"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "elementClassifierIfArray"

    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    invoke-static {p0, p1, p2}, Lkotlinx/serialization/o0;->c(Lkotlin/reflect/KClass;Ljava/util/List;Lkotlin/jvm/functions/Function0;)Lkotlinx/serialization/j;

    .line 19
    move-result-object p2

    .line 20
    if-nez p2, :cond_0

    .line 22
    invoke-static {p0, p1}, Lkotlinx/serialization/o0;->d(Lkotlin/reflect/KClass;Ljava/util/List;)Lkotlinx/serialization/j;

    .line 25
    move-result-object p0

    .line 26
    return-object p0

    .line 27
    :cond_0
    return-object p2
.end method

.method public static final l()Lkotlinx/serialization/j;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">()",
            "Lkotlinx/serialization/j<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lkotlin/jvm/internal/Intrinsics;->P()V

    .line 4
    const/4 v0, 0x0

    .line 5
    throw v0
.end method

.method public static final m(Lkotlin/reflect/KClass;)Lkotlinx/serialization/j;
    .locals 1
    .param p0    # Lkotlin/reflect/KClass;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlin/reflect/KClass<",
            "TT;>;)",
            "Lkotlinx/serialization/j<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lkotlinx/serialization/i;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-static {p0}, Lkotlinx/serialization/o0;->w(Lkotlin/reflect/KClass;)Lkotlinx/serialization/j;

    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_0

    .line 12
    return-object v0

    .line 13
    :cond_0
    invoke-static {p0}, Lkotlinx/serialization/internal/f2;->j(Lkotlin/reflect/KClass;)Ljava/lang/Void;

    .line 16
    const/4 p0, 0x0

    .line 17
    throw p0
.end method

.method public static final n(Lkotlin/reflect/KClass;Ljava/util/List;Z)Lkotlinx/serialization/j;
    .locals 1
    .param p0    # Lkotlin/reflect/KClass;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/reflect/KClass<",
            "*>;",
            "Ljava/util/List<",
            "+",
            "Lkotlinx/serialization/j<",
            "*>;>;Z)",
            "Lkotlinx/serialization/j<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation runtime Lkotlinx/serialization/g;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "kClass"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "typeArgumentsSerializers"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-static {}, Lkotlinx/serialization/modules/k;->a()Lkotlinx/serialization/modules/f;

    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0, p0, p1, p2}, Lkotlinx/serialization/o0;->q(Lkotlinx/serialization/modules/f;Lkotlin/reflect/KClass;Ljava/util/List;Z)Lkotlinx/serialization/j;

    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method public static final o(Lkotlin/reflect/KType;)Lkotlinx/serialization/j;
    .locals 1
    .param p0    # Lkotlin/reflect/KType;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/reflect/KType;",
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
    invoke-static {v0, p0}, Lkotlinx/serialization/o0;->r(Lkotlinx/serialization/modules/f;Lkotlin/reflect/KType;)Lkotlinx/serialization/j;

    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static final p(Lkotlinx/serialization/modules/f;)Lkotlinx/serialization/j;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlinx/serialization/modules/f;",
            ")",
            "Lkotlinx/serialization/j<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-static {}, Lkotlin/jvm/internal/Intrinsics;->P()V

    .line 9
    const/4 p0, 0x0

    .line 10
    throw p0
.end method

.method public static final q(Lkotlinx/serialization/modules/f;Lkotlin/reflect/KClass;Ljava/util/List;Z)Lkotlinx/serialization/j;
    .locals 1
    .param p0    # Lkotlinx/serialization/modules/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/reflect/KClass;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/serialization/modules/f;",
            "Lkotlin/reflect/KClass<",
            "*>;",
            "Ljava/util/List<",
            "+",
            "Lkotlinx/serialization/j<",
            "*>;>;Z)",
            "Lkotlinx/serialization/j<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation runtime Lkotlinx/serialization/g;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "kClass"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "typeArgumentsSerializers"

    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    invoke-static {p0, p1, p2, p3}, Lkotlinx/serialization/o0;->s(Lkotlinx/serialization/modules/f;Lkotlin/reflect/KClass;Ljava/util/List;Z)Lkotlinx/serialization/j;

    .line 19
    move-result-object p0

    .line 20
    if-eqz p0, :cond_0

    .line 22
    return-object p0

    .line 23
    :cond_0
    invoke-static {p1}, Lkotlinx/serialization/internal/e2;->s(Lkotlin/reflect/KClass;)Ljava/lang/Void;

    .line 26
    const/4 p0, 0x0

    .line 27
    throw p0
.end method

.method public static final r(Lkotlinx/serialization/modules/f;Lkotlin/reflect/KType;)Lkotlinx/serialization/j;
    .locals 1
    .param p0    # Lkotlinx/serialization/modules/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/reflect/KType;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/serialization/modules/f;",
            "Lkotlin/reflect/KType;",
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
    invoke-static {p0, p1, v0}, Lkotlinx/serialization/o0;->u(Lkotlinx/serialization/modules/f;Lkotlin/reflect/KType;Z)Lkotlinx/serialization/j;

    .line 15
    move-result-object p0

    .line 16
    if-eqz p0, :cond_0

    .line 18
    return-object p0

    .line 19
    :cond_0
    invoke-static {p1}, Lkotlinx/serialization/internal/f2;->g(Lkotlin/reflect/KType;)Lkotlin/reflect/KClass;

    .line 22
    move-result-object p0

    .line 23
    invoke-static {p0}, Lkotlinx/serialization/internal/e2;->s(Lkotlin/reflect/KClass;)Ljava/lang/Void;

    .line 26
    const/4 p0, 0x0

    .line 27
    throw p0
.end method

.method private static final s(Lkotlinx/serialization/modules/f;Lkotlin/reflect/KClass;Ljava/util/List;Z)Lkotlinx/serialization/j;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/serialization/modules/f;",
            "Lkotlin/reflect/KClass<",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/util/List<",
            "+",
            "Lkotlinx/serialization/j<",
            "Ljava/lang/Object;",
            ">;>;Z)",
            "Lkotlinx/serialization/j<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 8
    invoke-static {p1}, Lkotlinx/serialization/o0;->w(Lkotlin/reflect/KClass;)Lkotlinx/serialization/j;

    .line 11
    move-result-object p2

    .line 12
    if-nez p2, :cond_2

    .line 14
    const/4 p2, 0x2

    .line 15
    invoke-static {p0, p1, v1, p2, v1}, Lkotlinx/serialization/modules/f;->d(Lkotlinx/serialization/modules/f;Lkotlin/reflect/KClass;Ljava/util/List;ILjava/lang/Object;)Lkotlinx/serialization/j;

    .line 18
    move-result-object p2

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    :try_start_0
    new-instance v0, Lkotlinx/serialization/m0;

    .line 22
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 25
    invoke-static {p1, p2, v0}, Lkotlinx/serialization/o0;->k(Lkotlin/reflect/KClass;Ljava/util/List;Lkotlin/jvm/functions/Function0;)Lkotlinx/serialization/j;

    .line 28
    move-result-object v0

    .line 29
    if-nez v0, :cond_1

    .line 31
    invoke-virtual {p0, p1, p2}, Lkotlinx/serialization/modules/f;->c(Lkotlin/reflect/KClass;Ljava/util/List;)Lkotlinx/serialization/j;

    .line 34
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    .line 35
    move-object p2, p0

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    move-object p2, v0

    .line 38
    :cond_2
    :goto_0
    if-eqz p2, :cond_3

    .line 40
    invoke-static {p2, p3}, Lkotlinx/serialization/o0;->j(Lkotlinx/serialization/j;Z)Lkotlinx/serialization/j;

    .line 43
    move-result-object p0

    .line 44
    return-object p0

    .line 45
    :cond_3
    return-object v1

    .line 46
    :catch_0
    move-exception p0

    .line 47
    new-instance p1, Lkotlinx/serialization/SerializationException;

    .line 49
    const-string p2, "Unable to retrieve a serializer, the number of passed type serializers differs from the actual number of generic parameters"

    .line 51
    invoke-direct {p1, p2, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 54
    throw p1
.end method

.method private static final t()Lkotlin/reflect/KClassifier;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lkotlinx/serialization/SerializationException;

    .line 3
    const-string v1, "It is not possible to retrieve an array serializer using KClass alone, use KType instead or ArraySerializer factory"

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 8
    throw v0
.end method

.method private static final u(Lkotlinx/serialization/modules/f;Lkotlin/reflect/KType;Z)Lkotlinx/serialization/j;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/serialization/modules/f;",
            "Lkotlin/reflect/KType;",
            "Z)",
            "Lkotlinx/serialization/j<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Lkotlinx/serialization/internal/f2;->g(Lkotlin/reflect/KType;)Lkotlin/reflect/KClass;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {p1}, Lkotlin/reflect/KType;->B()Z

    .line 8
    move-result v1

    .line 9
    invoke-interface {p1}, Lkotlin/reflect/KType;->e()Ljava/util/List;

    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Ljava/lang/Iterable;

    .line 15
    new-instance v2, Ljava/util/ArrayList;

    .line 17
    const/16 v3, 0xa

    .line 19
    invoke-static {p1, v3}, Lkotlin/collections/CollectionsKt;->d0(Ljava/lang/Iterable;I)I

    .line 22
    move-result v3

    .line 23
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 26
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 29
    move-result-object p1

    .line 30
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 33
    move-result v3

    .line 34
    if-eqz v3, :cond_0

    .line 36
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 39
    move-result-object v3

    .line 40
    check-cast v3, Lkotlin/reflect/KTypeProjection;

    .line 42
    invoke-static {v3}, Lkotlinx/serialization/internal/f2;->k(Lkotlin/reflect/KTypeProjection;)Lkotlin/reflect/KType;

    .line 45
    move-result-object v3

    .line 46
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 49
    goto :goto_0

    .line 50
    :cond_0
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 53
    move-result p1

    .line 54
    const/4 v3, 0x2

    .line 55
    const/4 v4, 0x0

    .line 56
    if-eqz p1, :cond_2

    .line 58
    invoke-static {v0}, Lkotlinx/serialization/internal/e2;->n(Lkotlin/reflect/KClass;)Z

    .line 61
    move-result p1

    .line 62
    if-eqz p1, :cond_1

    .line 64
    invoke-static {p0, v0, v4, v3, v4}, Lkotlinx/serialization/modules/f;->d(Lkotlinx/serialization/modules/f;Lkotlin/reflect/KClass;Ljava/util/List;ILjava/lang/Object;)Lkotlinx/serialization/j;

    .line 67
    move-result-object p1

    .line 68
    if-eqz p1, :cond_1

    .line 70
    :goto_1
    move-object p1, v4

    .line 71
    goto :goto_2

    .line 72
    :cond_1
    invoke-static {v0, v1}, Lkotlinx/serialization/j0;->m(Lkotlin/reflect/KClass;Z)Lkotlinx/serialization/j;

    .line 75
    move-result-object p1

    .line 76
    goto :goto_2

    .line 77
    :cond_2
    invoke-virtual {p0}, Lkotlinx/serialization/modules/f;->e()Z

    .line 80
    move-result p1

    .line 81
    if-eqz p1, :cond_3

    .line 83
    goto :goto_1

    .line 84
    :cond_3
    invoke-static {v0, v2, v1}, Lkotlinx/serialization/j0;->n(Lkotlin/reflect/KClass;Ljava/util/List;Z)Ljava/lang/Object;

    .line 87
    move-result-object p1

    .line 88
    invoke-static {p1}, Lkotlin/Result;->i(Ljava/lang/Object;)Z

    .line 91
    move-result v5

    .line 92
    if-eqz v5, :cond_4

    .line 94
    move-object p1, v4

    .line 95
    :cond_4
    check-cast p1, Lkotlinx/serialization/j;

    .line 97
    :goto_2
    if-eqz p1, :cond_5

    .line 99
    return-object p1

    .line 100
    :cond_5
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 103
    move-result p1

    .line 104
    if-eqz p1, :cond_7

    .line 106
    invoke-static {v0}, Lkotlinx/serialization/o0;->w(Lkotlin/reflect/KClass;)Lkotlinx/serialization/j;

    .line 109
    move-result-object p1

    .line 110
    if-nez p1, :cond_a

    .line 112
    invoke-static {p0, v0, v4, v3, v4}, Lkotlinx/serialization/modules/f;->d(Lkotlinx/serialization/modules/f;Lkotlin/reflect/KClass;Ljava/util/List;ILjava/lang/Object;)Lkotlinx/serialization/j;

    .line 115
    move-result-object p1

    .line 116
    if-nez p1, :cond_a

    .line 118
    invoke-static {v0}, Lkotlinx/serialization/internal/e2;->n(Lkotlin/reflect/KClass;)Z

    .line 121
    move-result p0

    .line 122
    if-eqz p0, :cond_6

    .line 124
    new-instance p0, Lkotlinx/serialization/p;

    .line 126
    invoke-direct {p0, v0}, Lkotlinx/serialization/p;-><init>(Lkotlin/reflect/KClass;)V

    .line 129
    :goto_3
    move-object p1, p0

    .line 130
    goto :goto_4

    .line 131
    :cond_6
    move-object p1, v4

    .line 132
    goto :goto_4

    .line 133
    :cond_7
    invoke-static {p0, v2, p2}, Lkotlinx/serialization/o0;->z(Lkotlinx/serialization/modules/f;Ljava/util/List;Z)Ljava/util/List;

    .line 136
    move-result-object p1

    .line 137
    if-nez p1, :cond_8

    .line 139
    goto :goto_5

    .line 140
    :cond_8
    new-instance p2, Lkotlinx/serialization/n0;

    .line 142
    invoke-direct {p2, v2}, Lkotlinx/serialization/n0;-><init>(Ljava/util/List;)V

    .line 145
    invoke-static {v0, p1, p2}, Lkotlinx/serialization/o0;->k(Lkotlin/reflect/KClass;Ljava/util/List;Lkotlin/jvm/functions/Function0;)Lkotlinx/serialization/j;

    .line 148
    move-result-object p2

    .line 149
    if-nez p2, :cond_9

    .line 151
    invoke-virtual {p0, v0, p1}, Lkotlinx/serialization/modules/f;->c(Lkotlin/reflect/KClass;Ljava/util/List;)Lkotlinx/serialization/j;

    .line 154
    move-result-object p1

    .line 155
    if-nez p1, :cond_a

    .line 157
    invoke-static {v0}, Lkotlinx/serialization/internal/e2;->n(Lkotlin/reflect/KClass;)Z

    .line 160
    move-result p0

    .line 161
    if-eqz p0, :cond_6

    .line 163
    new-instance p0, Lkotlinx/serialization/p;

    .line 165
    invoke-direct {p0, v0}, Lkotlinx/serialization/p;-><init>(Lkotlin/reflect/KClass;)V

    .line 168
    goto :goto_3

    .line 169
    :cond_9
    move-object p1, p2

    .line 170
    :cond_a
    :goto_4
    if-eqz p1, :cond_b

    .line 172
    invoke-static {p1, v1}, Lkotlinx/serialization/o0;->j(Lkotlinx/serialization/j;Z)Lkotlinx/serialization/j;

    .line 175
    move-result-object p0

    .line 176
    return-object p0

    .line 177
    :cond_b
    :goto_5
    return-object v4
.end method

.method private static final v(Ljava/util/List;)Lkotlin/reflect/KClassifier;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 5
    move-result-object p0

    .line 6
    check-cast p0, Lkotlin/reflect/KType;

    .line 8
    invoke-interface {p0}, Lkotlin/reflect/KType;->G()Lkotlin/reflect/KClassifier;

    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public static final w(Lkotlin/reflect/KClass;)Lkotlinx/serialization/j;
    .locals 1
    .param p0    # Lkotlin/reflect/KClass;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlin/reflect/KClass<",
            "TT;>;)",
            "Lkotlinx/serialization/j<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lkotlinx/serialization/i;
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-static {p0}, Lkotlinx/serialization/internal/e2;->b(Lkotlin/reflect/KClass;)Lkotlinx/serialization/j;

    .line 9
    move-result-object v0

    .line 10
    if-nez v0, :cond_0

    .line 12
    invoke-static {p0}, Lkotlinx/serialization/internal/t2;->b(Lkotlin/reflect/KClass;)Lkotlinx/serialization/j;

    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :cond_0
    return-object v0
.end method

.method public static final x(Lkotlin/reflect/KType;)Lkotlinx/serialization/j;
    .locals 1
    .param p0    # Lkotlin/reflect/KType;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/reflect/KType;",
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
    invoke-static {v0, p0}, Lkotlinx/serialization/o0;->y(Lkotlinx/serialization/modules/f;Lkotlin/reflect/KType;)Lkotlinx/serialization/j;

    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static final y(Lkotlinx/serialization/modules/f;Lkotlin/reflect/KType;)Lkotlinx/serialization/j;
    .locals 1
    .param p0    # Lkotlinx/serialization/modules/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/reflect/KType;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/serialization/modules/f;",
            "Lkotlin/reflect/KType;",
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
    invoke-static {p0, p1, v0}, Lkotlinx/serialization/o0;->u(Lkotlinx/serialization/modules/f;Lkotlin/reflect/KType;Z)Lkotlinx/serialization/j;

    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static final z(Lkotlinx/serialization/modules/f;Ljava/util/List;Z)Ljava/util/List;
    .locals 1
    .param p0    # Lkotlinx/serialization/modules/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/serialization/modules/f;",
            "Ljava/util/List<",
            "+",
            "Lkotlin/reflect/KType;",
            ">;Z)",
            "Ljava/util/List<",
            "Lkotlinx/serialization/j<",
            "Ljava/lang/Object;",
            ">;>;"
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
    const-string v0, "typeArguments"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const/16 v0, 0xa

    .line 13
    if-eqz p2, :cond_1

    .line 15
    check-cast p1, Ljava/lang/Iterable;

    .line 17
    new-instance p2, Ljava/util/ArrayList;

    .line 19
    invoke-static {p1, v0}, Lkotlin/collections/CollectionsKt;->d0(Ljava/lang/Iterable;I)I

    .line 22
    move-result v0

    .line 23
    invoke-direct {p2, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 26
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 29
    move-result-object p1

    .line 30
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_0

    .line 36
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Lkotlin/reflect/KType;

    .line 42
    invoke-static {p0, v0}, Lkotlinx/serialization/k0;->o(Lkotlinx/serialization/modules/f;Lkotlin/reflect/KType;)Lkotlinx/serialization/j;

    .line 45
    move-result-object v0

    .line 46
    invoke-interface {p2, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 49
    goto :goto_0

    .line 50
    :cond_0
    return-object p2

    .line 51
    :cond_1
    check-cast p1, Ljava/lang/Iterable;

    .line 53
    new-instance p2, Ljava/util/ArrayList;

    .line 55
    invoke-static {p1, v0}, Lkotlin/collections/CollectionsKt;->d0(Ljava/lang/Iterable;I)I

    .line 58
    move-result v0

    .line 59
    invoke-direct {p2, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 62
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 65
    move-result-object p1

    .line 66
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 69
    move-result v0

    .line 70
    if-eqz v0, :cond_3

    .line 72
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 75
    move-result-object v0

    .line 76
    check-cast v0, Lkotlin/reflect/KType;

    .line 78
    invoke-static {p0, v0}, Lkotlinx/serialization/o0;->y(Lkotlinx/serialization/modules/f;Lkotlin/reflect/KType;)Lkotlinx/serialization/j;

    .line 81
    move-result-object v0

    .line 82
    if-nez v0, :cond_2

    .line 84
    const/4 p0, 0x0

    .line 85
    return-object p0

    .line 86
    :cond_2
    invoke-interface {p2, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 89
    goto :goto_1

    .line 90
    :cond_3
    return-object p2
.end method

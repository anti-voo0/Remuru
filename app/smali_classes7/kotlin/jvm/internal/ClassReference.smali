.class public final Lkotlin/jvm/internal/ClassReference;
.super Ljava/lang/Object;
.source "ClassReference.kt"

# interfaces
.implements Lkotlin/reflect/KClass;
.implements Lkotlin/jvm/internal/ClassBasedDeclarationContainer;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lkotlin/jvm/internal/ClassReference$Companion;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/reflect/KClass<",
        "Ljava/lang/Object;",
        ">;",
        "Lkotlin/jvm/internal/ClassBasedDeclarationContainer;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nClassReference.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClassReference.kt\nkotlin/jvm/internal/ClassReference\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,290:1\n1573#2:291\n1604#2,4:292\n*S KotlinDebug\n*F\n+ 1 ClassReference.kt\nkotlin/jvm/internal/ClassReference\n*L\n107#1:291\n107#1:292,4\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0001\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008!\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u001b\n\u0002\u0008\u0008\u0018\u0000 [2\u0008\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\\B\u0013\u0012\n\u0010\u0005\u001a\u0006\u0012\u0002\u0008\u00030\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u000c2\u0008\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0017\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u000c2\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0096\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u000eJ\u000f\u0010\u0012\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\u0016R\u001e\u0010\u0005\u001a\u0006\u0012\u0002\u0008\u00030\u00048\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0017\u0010\u0018\u001a\u0004\u0008\u0019\u0010\u001aR \u0010!\u001a\u0008\u0012\u0004\u0012\u00020\u001c0\u001b8VX\u0097\u0004\u00a2\u0006\u000c\u0012\u0004\u0008\u001f\u0010 \u001a\u0004\u0008\u001d\u0010\u001eR \u0010%\u001a\u0008\u0012\u0004\u0012\u00020\"0\u001b8VX\u0097\u0004\u00a2\u0006\u000c\u0012\u0004\u0008$\u0010 \u001a\u0004\u0008#\u0010\u001eR(\u0010(\u001a\u0010\u0012\u000c\u0012\n\u0012\u0006\u0008\u0001\u0012\u00020\u00020\u00010\u001b8VX\u0097\u0004\u00a2\u0006\u000c\u0012\u0004\u0008\'\u0010 \u001a\u0004\u0008&\u0010\u001eR\u001c\u0010-\u001a\u0004\u0018\u00010)8VX\u0097\u0004\u00a2\u0006\u000c\u0012\u0004\u0008,\u0010 \u001a\u0004\u0008*\u0010+R\u001a\u0010.\u001a\u00020\u000c8VX\u0097\u0004\u00a2\u0006\u000c\u0012\u0004\u00080\u0010 \u001a\u0004\u0008.\u0010/R\u001a\u00101\u001a\u00020\u000c8VX\u0097\u0004\u00a2\u0006\u000c\u0012\u0004\u00082\u0010 \u001a\u0004\u00081\u0010/R\u001a\u00103\u001a\u00020\u000c8VX\u0097\u0004\u00a2\u0006\u000c\u0012\u0004\u00084\u0010 \u001a\u0004\u00083\u0010/R\u001a\u00107\u001a\u00020\u000c8VX\u0097\u0004\u00a2\u0006\u000c\u0012\u0004\u00086\u0010 \u001a\u0004\u00085\u0010/R\u001a\u0010:\u001a\u00020\u000c8VX\u0097\u0004\u00a2\u0006\u000c\u0012\u0004\u00089\u0010 \u001a\u0004\u00088\u0010/R\u001a\u0010=\u001a\u00020\u000c8VX\u0097\u0004\u00a2\u0006\u000c\u0012\u0004\u0008<\u0010 \u001a\u0004\u0008;\u0010/R\u001a\u0010@\u001a\u00020\u000c8VX\u0097\u0004\u00a2\u0006\u000c\u0012\u0004\u0008?\u0010 \u001a\u0004\u0008>\u0010/R\u001a\u0010C\u001a\u00020\u000c8VX\u0097\u0004\u00a2\u0006\u000c\u0012\u0004\u0008B\u0010 \u001a\u0004\u0008A\u0010/R\u001a\u0010F\u001a\u00020\u000c8VX\u0097\u0004\u00a2\u0006\u000c\u0012\u0004\u0008E\u0010 \u001a\u0004\u0008D\u0010/R\u0016\u0010H\u001a\u0004\u0018\u00010\u00148VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008G\u0010\u0016R\u0016\u0010J\u001a\u0004\u0018\u00010\u00148VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008I\u0010\u0016R\u001e\u0010O\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030L0K8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008M\u0010NR \u0010R\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00020P0K8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008Q\u0010NR\u001e\u0010T\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00010K8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008S\u0010NR\u001a\u0010W\u001a\u0008\u0012\u0004\u0012\u00020U0\u001b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008V\u0010\u001eR\u0016\u0010Z\u001a\u0004\u0018\u00010\u00028VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008X\u0010Y\u00a8\u0006]"
    }
    d2 = {
        "Lkotlin/jvm/internal/ClassReference;",
        "Lkotlin/reflect/KClass;",
        "",
        "Lkotlin/jvm/internal/ClassBasedDeclarationContainer;",
        "Ljava/lang/Class;",
        "jClass",
        "<init>",
        "(Ljava/lang/Class;)V",
        "",
        "r",
        "()Ljava/lang/Void;",
        "value",
        "",
        "M",
        "(Ljava/lang/Object;)Z",
        "other",
        "equals",
        "",
        "hashCode",
        "()I",
        "",
        "toString",
        "()Ljava/lang/String;",
        "a",
        "Ljava/lang/Class;",
        "k",
        "()Ljava/lang/Class;",
        "",
        "Lkotlin/reflect/KTypeParameter;",
        "getTypeParameters",
        "()Ljava/util/List;",
        "u",
        "()V",
        "typeParameters",
        "Lkotlin/reflect/KType;",
        "W",
        "t",
        "supertypes",
        "C",
        "s",
        "sealedSubclasses",
        "Lkotlin/reflect/KVisibility;",
        "getVisibility",
        "()Lkotlin/reflect/KVisibility;",
        "v",
        "visibility",
        "isFinal",
        "()Z",
        "J",
        "isOpen",
        "N",
        "isAbstract",
        "x",
        "F",
        "P",
        "isSealed",
        "Y",
        "I",
        "isData",
        "h",
        "L",
        "isInner",
        "E",
        "H",
        "isCompanion",
        "O",
        "K",
        "isFun",
        "S",
        "Q",
        "isValue",
        "V",
        "simpleName",
        "l",
        "qualifiedName",
        "",
        "Lkotlin/reflect/KCallable;",
        "d",
        "()Ljava/util/Collection;",
        "members",
        "Lkotlin/reflect/KFunction;",
        "A",
        "constructors",
        "z",
        "nestedClasses",
        "",
        "getAnnotations",
        "annotations",
        "D",
        "()Ljava/lang/Object;",
        "objectInstance",
        "b",
        "Companion",
        "kotlin-stdlib"
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nClassReference.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClassReference.kt\nkotlin/jvm/internal/ClassReference\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,290:1\n1573#2:291\n1604#2,4:292\n*S KotlinDebug\n*F\n+ 1 ClassReference.kt\nkotlin/jvm/internal/ClassReference\n*L\n107#1:291\n107#1:292,4\n*E\n"
    }
.end annotation


# static fields
.field public static final b:Lkotlin/jvm/internal/ClassReference$Companion;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final c:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "+",
            "Lkotlin/Function<",
            "*>;>;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final a:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 25

    .prologue
    .line 1
    new-instance v0, Lkotlin/jvm/internal/ClassReference$Companion;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lkotlin/jvm/internal/ClassReference$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 7
    sput-object v0, Lkotlin/jvm/internal/ClassReference;->b:Lkotlin/jvm/internal/ClassReference$Companion;

    .line 9
    const-class v23, Lkotlin/jvm/functions/Function21;

    .line 11
    const-class v24, Lkotlin/jvm/functions/Function22;

    .line 13
    const-class v2, Lkotlin/jvm/functions/Function0;

    .line 15
    const-class v3, Lkotlin/jvm/functions/Function1;

    .line 17
    const-class v4, Lkotlin/jvm/functions/Function2;

    .line 19
    const-class v5, Lkotlin/jvm/functions/Function3;

    .line 21
    const-class v6, Lkotlin/jvm/functions/Function4;

    .line 23
    const-class v7, Lkotlin/jvm/functions/Function5;

    .line 25
    const-class v8, Lkotlin/jvm/functions/Function6;

    .line 27
    const-class v9, Lkotlin/jvm/functions/Function7;

    .line 29
    const-class v10, Lkotlin/jvm/functions/Function8;

    .line 31
    const-class v11, Lkotlin/jvm/functions/Function9;

    .line 33
    const-class v12, Lkotlin/jvm/functions/Function10;

    .line 35
    const-class v13, Lkotlin/jvm/functions/Function11;

    .line 37
    const-class v14, Lkotlin/jvm/functions/Function12;

    .line 39
    const-class v15, Lkotlin/jvm/functions/Function13;

    .line 41
    const-class v16, Lkotlin/jvm/functions/Function14;

    .line 43
    const-class v17, Lkotlin/jvm/functions/Function15;

    .line 45
    const-class v18, Lkotlin/jvm/functions/Function16;

    .line 47
    const-class v19, Lkotlin/jvm/functions/Function17;

    .line 49
    const-class v20, Lkotlin/jvm/functions/Function18;

    .line 51
    const-class v21, Lkotlin/jvm/functions/Function19;

    .line 53
    const-class v22, Lkotlin/jvm/functions/Function20;

    .line 55
    filled-new-array/range {v2 .. v24}, [Ljava/lang/Class;

    .line 58
    move-result-object v0

    .line 59
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->Q([Ljava/lang/Object;)Ljava/util/List;

    .line 62
    move-result-object v0

    .line 63
    check-cast v0, Ljava/lang/Iterable;

    .line 65
    new-instance v2, Ljava/util/ArrayList;

    .line 67
    const/16 v3, 0xa

    .line 69
    invoke-static {v0, v3}, Lkotlin/collections/CollectionsKt;->d0(Ljava/lang/Iterable;I)I

    .line 72
    move-result v3

    .line 73
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 76
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 79
    move-result-object v0

    .line 80
    const/4 v3, 0x0

    .line 81
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 84
    move-result v4

    .line 85
    if-eqz v4, :cond_1

    .line 87
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 90
    move-result-object v4

    .line 91
    add-int/lit8 v5, v3, 0x1

    .line 93
    if-ltz v3, :cond_0

    .line 95
    check-cast v4, Ljava/lang/Class;

    .line 97
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 100
    move-result-object v3

    .line 101
    new-instance v6, Lkotlin/Pair;

    .line 103
    invoke-direct {v6, v4, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 106
    invoke-interface {v2, v6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 109
    move v3, v5

    .line 110
    goto :goto_0

    .line 111
    :cond_0
    invoke-static {}, Lkotlin/collections/CollectionsKt;->b0()V

    .line 114
    throw v1

    .line 115
    :cond_1
    invoke-static {v2}, Lkotlin/collections/MapsKt;->B0(Ljava/lang/Iterable;)Ljava/util/Map;

    .line 118
    move-result-object v0

    .line 119
    sput-object v0, Lkotlin/jvm/internal/ClassReference;->c:Ljava/util/Map;

    .line 121
    return-void
.end method

.method public constructor <init>(Ljava/lang/Class;)V
    .locals 1
    .param p1    # Ljava/lang/Class;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "jClass"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object p1, p0, Lkotlin/jvm/internal/ClassReference;->a:Ljava/lang/Class;

    .line 11
    return-void
.end method

.method public static synthetic H()V
    .locals 0
    .annotation build Lkotlin/SinceKotlin;
        version = "1.1"
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic I()V
    .locals 0
    .annotation build Lkotlin/SinceKotlin;
        version = "1.1"
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic J()V
    .locals 0
    .annotation build Lkotlin/SinceKotlin;
        version = "1.1"
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic K()V
    .locals 0
    .annotation build Lkotlin/SinceKotlin;
        version = "1.4"
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic L()V
    .locals 0
    .annotation build Lkotlin/SinceKotlin;
        version = "1.1"
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic N()V
    .locals 0
    .annotation build Lkotlin/SinceKotlin;
        version = "1.1"
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic P()V
    .locals 0
    .annotation build Lkotlin/SinceKotlin;
        version = "1.1"
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic Q()V
    .locals 0
    .annotation build Lkotlin/SinceKotlin;
        version = "1.5"
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static final synthetic m()Ljava/util/Map;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lkotlin/jvm/internal/ClassReference;->c:Ljava/util/Map;

    .line 3
    return-object v0
.end method

.method private final r()Ljava/lang/Void;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lkotlin/jvm/KotlinReflectionNotSupportedError;

    .line 3
    invoke-direct {v0}, Lkotlin/jvm/KotlinReflectionNotSupportedError;-><init>()V

    .line 6
    throw v0
.end method

.method public static synthetic s()V
    .locals 0
    .annotation build Lkotlin/SinceKotlin;
        version = "1.3"
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic t()V
    .locals 0
    .annotation build Lkotlin/SinceKotlin;
        version = "1.1"
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic u()V
    .locals 0
    .annotation build Lkotlin/SinceKotlin;
        version = "1.1"
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic v()V
    .locals 0
    .annotation build Lkotlin/SinceKotlin;
        version = "1.1"
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic x()V
    .locals 0
    .annotation build Lkotlin/SinceKotlin;
        version = "1.1"
    .end annotation

    .prologue
    .line 1
    return-void
.end method


# virtual methods
.method public A()Ljava/util/Collection;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "Lkotlin/reflect/KFunction<",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lkotlin/jvm/internal/ClassReference;->r()Ljava/lang/Void;

    .line 4
    const/4 v0, 0x0

    .line 5
    throw v0
.end method

.method public C()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lkotlin/reflect/KClass<",
            "+",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lkotlin/jvm/internal/ClassReference;->r()Ljava/lang/Void;

    .line 4
    const/4 v0, 0x0

    .line 5
    throw v0
.end method

.method public D()Ljava/lang/Object;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lkotlin/jvm/internal/ClassReference;->r()Ljava/lang/Void;

    .line 4
    const/4 v0, 0x0

    .line 5
    throw v0
.end method

.method public E()Z
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lkotlin/jvm/internal/ClassReference;->r()Ljava/lang/Void;

    .line 4
    const/4 v0, 0x0

    .line 5
    throw v0
.end method

.method public F()Z
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lkotlin/jvm/internal/ClassReference;->r()Ljava/lang/Void;

    .line 4
    const/4 v0, 0x0

    .line 5
    throw v0
.end method

.method public M(Ljava/lang/Object;)Z
    .locals 2
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lkotlin/SinceKotlin;
        version = "1.1"
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lkotlin/jvm/internal/ClassReference;->b:Lkotlin/jvm/internal/ClassReference$Companion;

    .line 3
    iget-object v1, p0, Lkotlin/jvm/internal/ClassReference;->a:Ljava/lang/Class;

    .line 5
    invoke-virtual {v0, p1, v1}, Lkotlin/jvm/internal/ClassReference$Companion;->d(Ljava/lang/Object;Ljava/lang/Class;)Z

    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public O()Z
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lkotlin/jvm/internal/ClassReference;->r()Ljava/lang/Void;

    .line 4
    const/4 v0, 0x0

    .line 5
    throw v0
.end method

.method public S()Z
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lkotlin/jvm/internal/ClassReference;->r()Ljava/lang/Void;

    .line 4
    const/4 v0, 0x0

    .line 5
    throw v0
.end method

.method public V()Ljava/lang/String;
    .locals 2
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lkotlin/jvm/internal/ClassReference;->b:Lkotlin/jvm/internal/ClassReference$Companion;

    .line 3
    iget-object v1, p0, Lkotlin/jvm/internal/ClassReference;->a:Ljava/lang/Class;

    .line 5
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/ClassReference$Companion;->c(Ljava/lang/Class;)Ljava/lang/String;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public W()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lkotlin/reflect/KType;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lkotlin/jvm/internal/ClassReference;->r()Ljava/lang/Void;

    .line 4
    const/4 v0, 0x0

    .line 5
    throw v0
.end method

.method public Y()Z
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lkotlin/jvm/internal/ClassReference;->r()Ljava/lang/Void;

    .line 4
    const/4 v0, 0x0

    .line 5
    throw v0
.end method

.method public d()Ljava/util/Collection;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "Lkotlin/reflect/KCallable<",
            "*>;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lkotlin/jvm/internal/ClassReference;->r()Ljava/lang/Void;

    .line 4
    const/4 v0, 0x0

    .line 5
    throw v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    instance-of v0, p1, Lkotlin/jvm/internal/ClassReference;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {p0}, Lkotlin/jvm/JvmClassMappingKt;->g(Lkotlin/reflect/KClass;)Ljava/lang/Class;

    .line 8
    move-result-object v0

    .line 9
    check-cast p1, Lkotlin/reflect/KClass;

    .line 11
    invoke-static {p1}, Lkotlin/jvm/JvmClassMappingKt;->g(Lkotlin/reflect/KClass;)Ljava/lang/Class;

    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_0

    .line 21
    const/4 p1, 0x1

    .line 22
    return p1

    .line 23
    :cond_0
    const/4 p1, 0x0

    .line 24
    return p1
.end method

.method public getAnnotations()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/annotation/Annotation;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lkotlin/jvm/internal/ClassReference;->r()Ljava/lang/Void;

    .line 4
    const/4 v0, 0x0

    .line 5
    throw v0
.end method

.method public getTypeParameters()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lkotlin/reflect/KTypeParameter;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lkotlin/jvm/internal/ClassReference;->r()Ljava/lang/Void;

    .line 4
    const/4 v0, 0x0

    .line 5
    throw v0
.end method

.method public getVisibility()Lkotlin/reflect/KVisibility;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lkotlin/jvm/internal/ClassReference;->r()Ljava/lang/Void;

    .line 4
    const/4 v0, 0x0

    .line 5
    throw v0
.end method

.method public h()Z
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lkotlin/jvm/internal/ClassReference;->r()Ljava/lang/Void;

    .line 4
    const/4 v0, 0x0

    .line 5
    throw v0
.end method

.method public hashCode()I
    .locals 1

    .prologue
    .line 1
    invoke-static {p0}, Lkotlin/jvm/JvmClassMappingKt;->g(Lkotlin/reflect/KClass;)Ljava/lang/Class;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public isAbstract()Z
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lkotlin/jvm/internal/ClassReference;->r()Ljava/lang/Void;

    .line 4
    const/4 v0, 0x0

    .line 5
    throw v0
.end method

.method public isFinal()Z
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lkotlin/jvm/internal/ClassReference;->r()Ljava/lang/Void;

    .line 4
    const/4 v0, 0x0

    .line 5
    throw v0
.end method

.method public isOpen()Z
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lkotlin/jvm/internal/ClassReference;->r()Ljava/lang/Void;

    .line 4
    const/4 v0, 0x0

    .line 5
    throw v0
.end method

.method public k()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lkotlin/jvm/internal/ClassReference;->a:Ljava/lang/Class;

    .line 3
    return-object v0
.end method

.method public l()Ljava/lang/String;
    .locals 2
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lkotlin/jvm/internal/ClassReference;->b:Lkotlin/jvm/internal/ClassReference$Companion;

    .line 3
    iget-object v1, p0, Lkotlin/jvm/internal/ClassReference;->a:Ljava/lang/Class;

    .line 5
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/ClassReference$Companion;->b(Ljava/lang/Class;)Ljava/lang/String;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    iget-object v1, p0, Lkotlin/jvm/internal/ClassReference;->a:Ljava/lang/Class;

    .line 8
    invoke-virtual {v1}, Ljava/lang/Class;->toString()Ljava/lang/String;

    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    const-string v1, " (Kotlin reflection is not available)"

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    move-result-object v0

    .line 24
    return-object v0
.end method

.method public z()Ljava/util/Collection;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "Lkotlin/reflect/KClass<",
            "*>;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lkotlin/jvm/internal/ClassReference;->r()Ljava/lang/Void;

    .line 4
    const/4 v0, 0x0

    .line 5
    throw v0
.end method

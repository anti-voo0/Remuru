.class public final Ll0/b;
.super Ljava/lang/Object;
.source "SafeMultiValueMap.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ll0/b$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSafeMultiValueMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeMultiValueMap.kt\nandroidx/compose/runtime/retain/impl/SafeMultiValueMap\n+ 2 ScatterMap.kt\nandroidx/collection/MutableScatterMap\n+ 3 ObjectList.kt\nandroidx/collection/ObjectListKt\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 5 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 6 ObjectList.kt\nandroidx/collection/ObjectList\n*L\n1#1,169:1\n160#1,6:175\n160#1,6:189\n160#1,6:195\n160#1,6:201\n160#1,6:238\n694#2,5:170\n701#2,8:181\n1516#3:207\n372#4,3:208\n329#4,6:211\n339#4,3:218\n342#4,9:222\n375#4:231\n372#4,3:244\n329#4,6:247\n339#4,3:254\n342#4,2:258\n345#4,6:266\n375#4:272\n1399#5:217\n1270#5:221\n1399#5:253\n1270#5:257\n287#6,6:232\n287#6,6:260\n*S KotlinDebug\n*F\n+ 1 SafeMultiValueMap.kt\nandroidx/compose/runtime/retain/impl/SafeMultiValueMap\n*L\n50#1:175,6\n75#1:189,6\n93#1:195,6\n110#1:201,6\n133#1:238,6\n42#1:170,5\n42#1:181,8\n117#1:207\n118#1:208,3\n118#1:211,6\n118#1:218,3\n118#1:222,9\n118#1:231\n139#1:244,3\n139#1:247,6\n139#1:254,3\n139#1:258,2\n139#1:266,6\n139#1:272\n118#1:217\n118#1:221\n139#1:253\n139#1:257\n131#1:232,6\n142#1:260,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0007\u0008\u0081@\u0018\u0000*\n\u0008\u0000\u0010\u0002*\u0004\u0018\u00010\u0001*\n\u0008\u0001\u0010\u0003*\u0004\u0018\u00010\u00012\u00020\u0001:\u0001\u000bB\u001d\u0012\u0014\u0008\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0008\u001a\u00028\u00002\u0006\u0010\t\u001a\u00028\u0001\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\r\u0010\r\u001a\u00020\n\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0018\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0008\u001a\u00028\u0000H\u0086\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\u0014\u0010\u0013J\u0017\u0010\u0015\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0008\u001a\u00028\u0000\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0008\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00028\u0001\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0008\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00028\u0001\u00a2\u0006\u0004\u0008\u001a\u0010\u0019J\u0013\u0010\u001c\u001a\u0008\u0012\u0004\u0012\u00028\u00010\u001b\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ;\u0010\"\u001a\u00020\n2\u0006\u0010\u0008\u001a\u00028\u00002!\u0010!\u001a\u001d\u0012\u0013\u0012\u00118\u0001\u00a2\u0006\u000c\u0008\u001f\u0012\u0008\u0008 \u0012\u0004\u0008\u0008(\t\u0012\u0004\u0012\u00020\n0\u001eH\u0086\u0008\u00a2\u0006\u0004\u0008\"\u0010#J3\u0010$\u001a\u00020\n2!\u0010!\u001a\u001d\u0012\u0013\u0012\u00118\u0001\u00a2\u0006\u000c\u0008\u001f\u0012\u0008\u0008 \u0012\u0004\u0008\u0008(\t\u0012\u0004\u0012\u00020\n0\u001eH\u0086\u0008\u00a2\u0006\u0004\u0008$\u0010%J\u0015\u0010&\u001a\u00020\u0001*\u0004\u0018\u00010\u0001H\u0000\u00a2\u0006\u0004\u0008&\u0010\u0016J\u0016\u0010\'\u001a\u00028\u0001*\u0004\u0018\u00010\u0001H\u0080\u0008\u00a2\u0006\u0004\u0008\'\u0010\u0016J\u0010\u0010)\u001a\u00020(H\u00d6\u0001\u00a2\u0006\u0004\u0008)\u0010*J\u0010\u0010,\u001a\u00020+H\u00d6\u0001\u00a2\u0006\u0004\u0008,\u0010-J\u001a\u0010/\u001a\u00020\u000f2\u0008\u0010.\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003\u00a2\u0006\u0004\u0008/\u00100R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u00101\u0088\u0001\u0005\u0092\u0001\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0004\u00a8\u00062"
    }
    d2 = {
        "Ll0/b;",
        "",
        "K",
        "V",
        "Landroidx/collection/r2;",
        "map",
        "d",
        "(Landroidx/collection/r2;)Landroidx/collection/r2;",
        "key",
        "value",
        "",
        "a",
        "(Landroidx/collection/r2;Ljava/lang/Object;Ljava/lang/Object;)V",
        "c",
        "(Landroidx/collection/r2;)V",
        "",
        "f",
        "(Landroidx/collection/r2;Ljava/lang/Object;)Z",
        "l",
        "(Landroidx/collection/r2;)Z",
        "m",
        "o",
        "(Landroidx/collection/r2;Ljava/lang/Object;)Ljava/lang/Object;",
        "defaultIfAbsent",
        "p",
        "(Landroidx/collection/r2;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;",
        "n",
        "Landroidx/collection/z2;",
        "u",
        "(Landroidx/collection/r2;)Landroidx/collection/z2;",
        "Lkotlin/Function1;",
        "Lkotlin/ParameterName;",
        "name",
        "block",
        "i",
        "(Landroidx/collection/r2;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V",
        "j",
        "(Landroidx/collection/r2;Lkotlin/jvm/functions/Function1;)V",
        "q",
        "t",
        "",
        "toString",
        "()Ljava/lang/String;",
        "",
        "hashCode",
        "()I",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "Landroidx/collection/r2;",
        "runtime-retain"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime Lkotlin/jvm/JvmInline;
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nSafeMultiValueMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeMultiValueMap.kt\nandroidx/compose/runtime/retain/impl/SafeMultiValueMap\n+ 2 ScatterMap.kt\nandroidx/collection/MutableScatterMap\n+ 3 ObjectList.kt\nandroidx/collection/ObjectListKt\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 5 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 6 ObjectList.kt\nandroidx/collection/ObjectList\n*L\n1#1,169:1\n160#1,6:175\n160#1,6:189\n160#1,6:195\n160#1,6:201\n160#1,6:238\n694#2,5:170\n701#2,8:181\n1516#3:207\n372#4,3:208\n329#4,6:211\n339#4,3:218\n342#4,9:222\n375#4:231\n372#4,3:244\n329#4,6:247\n339#4,3:254\n342#4,2:258\n345#4,6:266\n375#4:272\n1399#5:217\n1270#5:221\n1399#5:253\n1270#5:257\n287#6,6:232\n287#6,6:260\n*S KotlinDebug\n*F\n+ 1 SafeMultiValueMap.kt\nandroidx/compose/runtime/retain/impl/SafeMultiValueMap\n*L\n50#1:175,6\n75#1:189,6\n93#1:195,6\n110#1:201,6\n133#1:238,6\n42#1:170,5\n42#1:181,8\n117#1:207\n118#1:208,3\n118#1:211,6\n118#1:218,3\n118#1:222,9\n118#1:231\n139#1:244,3\n139#1:247,6\n139#1:254,3\n139#1:258,2\n139#1:266,6\n139#1:272\n118#1:217\n118#1:221\n139#1:253\n139#1:257\n131#1:232,6\n142#1:260,6\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Landroidx/collection/r2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/r2<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method private synthetic constructor <init>(Landroidx/collection/r2;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Ll0/b;->a:Landroidx/collection/r2;

    .line 6
    return-void
.end method

.method public static final a(Landroidx/collection/r2;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/r2<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;TK;TV;)V"
        }
    .end annotation

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    invoke-static {}, Ll0/c;->a()Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/collection/r2;->O(Ljava/lang/Object;)I

    .line 10
    move-result v0

    .line 11
    if-gez v0, :cond_1

    .line 13
    const/4 v1, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_1
    const/4 v1, 0x0

    .line 16
    :goto_0
    const/4 v2, 0x0

    .line 17
    if-eqz v1, :cond_2

    .line 19
    move-object v3, v2

    .line 20
    goto :goto_1

    .line 21
    :cond_2
    iget-object v3, p0, Landroidx/collection/h3;->c:[Ljava/lang/Object;

    .line 23
    aget-object v3, v3, v0

    .line 25
    :goto_1
    if-nez v3, :cond_3

    .line 27
    invoke-static {p0, p2}, Ll0/b;->q(Landroidx/collection/r2;Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    move-result-object p2

    .line 31
    goto :goto_3

    .line 32
    :cond_3
    instance-of v4, v3, Landroidx/collection/n2;

    .line 34
    if-eqz v4, :cond_4

    .line 36
    move-object v2, v3

    .line 37
    check-cast v2, Landroidx/collection/n2;

    .line 39
    invoke-virtual {v2, p2}, Landroidx/collection/n2;->a0(Ljava/lang/Object;)Z

    .line 42
    move-object p2, v2

    .line 43
    goto :goto_3

    .line 44
    :cond_4
    instance-of v4, v3, Ll0/b$a;

    .line 46
    if-eqz v4, :cond_5

    .line 48
    check-cast v3, Ll0/b$a;

    .line 50
    invoke-virtual {v3}, Ll0/b$a;->a()Ljava/lang/Object;

    .line 53
    move-result-object v2

    .line 54
    goto :goto_2

    .line 55
    :cond_5
    invoke-static {}, Ll0/c;->a()Ljava/lang/Object;

    .line 58
    move-result-object v4

    .line 59
    if-ne v3, v4, :cond_6

    .line 61
    goto :goto_2

    .line 62
    :cond_6
    move-object v2, v3

    .line 63
    :goto_2
    invoke-static {v2, p2}, Landroidx/collection/a3;->i(Ljava/lang/Object;Ljava/lang/Object;)Landroidx/collection/n2;

    .line 66
    move-result-object p2

    .line 67
    :goto_3
    if-eqz v1, :cond_7

    .line 69
    not-int v0, v0

    .line 70
    iget-object v1, p0, Landroidx/collection/h3;->b:[Ljava/lang/Object;

    .line 72
    aput-object p1, v1, v0

    .line 74
    iget-object p0, p0, Landroidx/collection/h3;->c:[Ljava/lang/Object;

    .line 76
    aput-object p2, p0, v0

    .line 78
    return-void

    .line 79
    :cond_7
    iget-object p0, p0, Landroidx/collection/h3;->c:[Ljava/lang/Object;

    .line 81
    aput-object p2, p0, v0

    .line 83
    return-void
.end method

.method public static final synthetic b(Landroidx/collection/r2;)Ll0/b;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Ll0/b;

    .line 3
    invoke-direct {v0, p0}, Ll0/b;-><init>(Landroidx/collection/r2;)V

    .line 6
    return-object v0
.end method

.method public static final c(Landroidx/collection/r2;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/r2<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/collection/r2;->K()V

    .line 4
    return-void
.end method

.method public static d(Landroidx/collection/r2;)Landroidx/collection/r2;
    .locals 0
    .param p0    # Landroidx/collection/r2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/collection/r2<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;)",
            "Landroidx/collection/r2<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    return-object p0
.end method

.method public static e(Landroidx/collection/r2;ILkotlin/jvm/internal/DefaultConstructorMarker;)Landroidx/collection/r2;
    .locals 1

    .prologue
    .line 1
    const/4 p2, 0x1

    .line 2
    and-int/2addr p1, p2

    .line 3
    if-eqz p1, :cond_0

    .line 5
    new-instance p0, Landroidx/collection/r2;

    .line 7
    const/4 p1, 0x0

    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-direct {p0, p1, p2, v0}, Landroidx/collection/r2;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 12
    :cond_0
    return-object p0
.end method

.method public static final f(Landroidx/collection/r2;Ljava/lang/Object;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/r2<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;TK;)Z"
        }
    .end annotation

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    invoke-static {}, Ll0/c;->a()Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/collection/h3;->f(Ljava/lang/Object;)Z

    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public static g(Landroidx/collection/r2;Ljava/lang/Object;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/r2<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/Object;",
            ")Z"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Ll0/b;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    check-cast p1, Ll0/b;

    .line 9
    iget-object p1, p1, Ll0/b;->a:Landroidx/collection/r2;

    .line 11
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    move-result p0

    .line 15
    if-nez p0, :cond_1

    .line 17
    return v1

    .line 18
    :cond_1
    const/4 p0, 0x1

    .line 19
    return p0
.end method

.method public static final h(Landroidx/collection/r2;Landroidx/collection/r2;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/r2<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;",
            "Landroidx/collection/r2<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final i(Landroidx/collection/r2;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V
    .locals 2
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/r2<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;TK;",
            "Lkotlin/jvm/functions/Function1<",
            "-TV;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    invoke-static {}, Ll0/c;->a()Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/collection/h3;->p(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    move-result-object p0

    .line 11
    if-eqz p0, :cond_4

    .line 13
    instance-of p1, p0, Landroidx/collection/n2;

    .line 15
    if-eqz p1, :cond_1

    .line 17
    check-cast p0, Landroidx/collection/n2;

    .line 19
    iget-object p1, p0, Landroidx/collection/z2;->a:[Ljava/lang/Object;

    .line 21
    iget p0, p0, Landroidx/collection/z2;->b:I

    .line 23
    const/4 v0, 0x0

    .line 24
    :goto_0
    if-ge v0, p0, :cond_4

    .line 26
    aget-object v1, p1, v0

    .line 28
    invoke-interface {p2, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    add-int/lit8 v0, v0, 0x1

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    instance-of p1, p0, Ll0/b$a;

    .line 36
    if-eqz p1, :cond_2

    .line 38
    check-cast p0, Ll0/b$a;

    .line 40
    invoke-virtual {p0}, Ll0/b$a;->a()Ljava/lang/Object;

    .line 43
    move-result-object p0

    .line 44
    goto :goto_1

    .line 45
    :cond_2
    invoke-static {}, Ll0/c;->a()Ljava/lang/Object;

    .line 48
    move-result-object p1

    .line 49
    if-ne p0, p1, :cond_3

    .line 51
    const/4 p0, 0x0

    .line 52
    :cond_3
    :goto_1
    invoke-interface {p2, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    :cond_4
    return-void
.end method

.method public static final j(Landroidx/collection/r2;Lkotlin/jvm/functions/Function1;)V
    .locals 13
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/r2<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-TV;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/collection/h3;->c:[Ljava/lang/Object;

    .line 3
    iget-object p0, p0, Landroidx/collection/h3;->a:[J

    .line 5
    array-length v1, p0

    .line 6
    add-int/lit8 v1, v1, -0x2

    .line 8
    if-ltz v1, :cond_4

    .line 10
    const/4 v2, 0x0

    .line 11
    move v3, v2

    .line 12
    :goto_0
    aget-wide v4, p0, v3

    .line 14
    not-long v6, v4

    .line 15
    const/4 v8, 0x7

    .line 16
    shl-long/2addr v6, v8

    .line 17
    and-long/2addr v6, v4

    .line 18
    const-wide v8, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 23
    and-long/2addr v6, v8

    .line 24
    cmp-long v6, v6, v8

    .line 26
    if-eqz v6, :cond_3

    .line 28
    sub-int v6, v3, v1

    .line 30
    not-int v6, v6

    .line 31
    ushr-int/lit8 v6, v6, 0x1f

    .line 33
    const/16 v7, 0x8

    .line 35
    rsub-int/lit8 v6, v6, 0x8

    .line 37
    move v8, v2

    .line 38
    :goto_1
    if-ge v8, v6, :cond_2

    .line 40
    const-wide/16 v9, 0xff

    .line 42
    and-long/2addr v9, v4

    .line 43
    const-wide/16 v11, 0x80

    .line 45
    cmp-long v9, v9, v11

    .line 47
    if-gez v9, :cond_1

    .line 49
    shl-int/lit8 v9, v3, 0x3

    .line 51
    add-int/2addr v9, v8

    .line 52
    aget-object v9, v0, v9

    .line 54
    instance-of v10, v9, Landroidx/collection/n2;

    .line 56
    if-eqz v10, :cond_0

    .line 58
    const-string v10, "null cannot be cast to non-null type androidx.collection.MutableObjectList<V of androidx.compose.runtime.retain.impl.SafeMultiValueMap>"

    .line 60
    invoke-static {v9, v10}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 63
    check-cast v9, Landroidx/collection/n2;

    .line 65
    iget-object v10, v9, Landroidx/collection/z2;->a:[Ljava/lang/Object;

    .line 67
    iget v9, v9, Landroidx/collection/z2;->b:I

    .line 69
    move v11, v2

    .line 70
    :goto_2
    if-ge v11, v9, :cond_1

    .line 72
    aget-object v12, v10, v11

    .line 74
    invoke-interface {p1, v12}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    add-int/lit8 v11, v11, 0x1

    .line 79
    goto :goto_2

    .line 80
    :cond_0
    invoke-interface {p1, v9}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 83
    :cond_1
    shr-long/2addr v4, v7

    .line 84
    add-int/lit8 v8, v8, 0x1

    .line 86
    goto :goto_1

    .line 87
    :cond_2
    if-ne v6, v7, :cond_4

    .line 89
    :cond_3
    if-eq v3, v1, :cond_4

    .line 91
    add-int/lit8 v3, v3, 0x1

    .line 93
    goto :goto_0

    .line 94
    :cond_4
    return-void
.end method

.method public static k(Landroidx/collection/r2;)I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/r2<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;)I"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/collection/h3;->hashCode()I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final l(Landroidx/collection/r2;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/r2<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/collection/h3;->x()Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final m(Landroidx/collection/r2;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/r2<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/collection/h3;->y()Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final n(Landroidx/collection/r2;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/r2<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;TK;TV;)TV;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    invoke-static {}, Ll0/c;->a()Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/collection/h3;->p(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_1

    .line 13
    return-object p2

    .line 14
    :cond_1
    instance-of p2, v0, Landroidx/collection/n2;

    .line 16
    if-eqz p2, :cond_4

    .line 18
    check-cast v0, Landroidx/collection/n2;

    .line 20
    const/4 p2, 0x0

    .line 21
    invoke-virtual {v0, p2}, Landroidx/collection/n2;->J0(I)Ljava/lang/Object;

    .line 24
    move-result-object p2

    .line 25
    invoke-virtual {v0}, Landroidx/collection/z2;->H()Z

    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_2

    .line 31
    invoke-virtual {p0, p1}, Landroidx/collection/r2;->l0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    :cond_2
    iget v1, v0, Landroidx/collection/z2;->b:I

    .line 36
    const/4 v2, 0x1

    .line 37
    if-ne v1, v2, :cond_3

    .line 39
    invoke-virtual {v0}, Landroidx/collection/z2;->m()Ljava/lang/Object;

    .line 42
    move-result-object v0

    .line 43
    invoke-static {p0, v0}, Ll0/b;->q(Landroidx/collection/r2;Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {p0, p1, v0}, Landroidx/collection/r2;->q0(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 50
    :cond_3
    return-object p2

    .line 51
    :cond_4
    invoke-virtual {p0, p1}, Landroidx/collection/r2;->l0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    move-result-object p0

    .line 55
    instance-of p1, p0, Ll0/b$a;

    .line 57
    if-eqz p1, :cond_5

    .line 59
    check-cast p0, Ll0/b$a;

    .line 61
    invoke-virtual {p0}, Ll0/b$a;->a()Ljava/lang/Object;

    .line 64
    move-result-object p0

    .line 65
    return-object p0

    .line 66
    :cond_5
    invoke-static {}, Ll0/c;->a()Ljava/lang/Object;

    .line 69
    move-result-object p1

    .line 70
    if-ne p0, p1, :cond_6

    .line 72
    const/4 p0, 0x0

    .line 73
    :cond_6
    return-object p0
.end method

.method public static final o(Landroidx/collection/r2;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/r2<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;TK;)TV;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    invoke-static {}, Ll0/c;->a()Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/collection/h3;->p(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    move-result-object v0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-nez v0, :cond_1

    .line 14
    return-object v1

    .line 15
    :cond_1
    instance-of v2, v0, Landroidx/collection/n2;

    .line 17
    if-eqz v2, :cond_3

    .line 19
    check-cast v0, Landroidx/collection/n2;

    .line 21
    iget v1, v0, Landroidx/collection/z2;->b:I

    .line 23
    const/4 v2, 0x1

    .line 24
    sub-int/2addr v1, v2

    .line 25
    invoke-virtual {v0, v1}, Landroidx/collection/n2;->J0(I)Ljava/lang/Object;

    .line 28
    move-result-object v1

    .line 29
    iget v3, v0, Landroidx/collection/z2;->b:I

    .line 31
    if-ne v3, v2, :cond_2

    .line 33
    invoke-virtual {v0}, Landroidx/collection/z2;->m()Ljava/lang/Object;

    .line 36
    move-result-object v0

    .line 37
    invoke-static {p0, v0}, Ll0/b;->q(Landroidx/collection/r2;Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {p0, p1, v0}, Landroidx/collection/r2;->q0(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 44
    :cond_2
    return-object v1

    .line 45
    :cond_3
    invoke-virtual {p0, p1}, Landroidx/collection/r2;->l0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    instance-of p0, v0, Ll0/b$a;

    .line 50
    if-eqz p0, :cond_4

    .line 52
    check-cast v0, Ll0/b$a;

    .line 54
    invoke-virtual {v0}, Ll0/b$a;->a()Ljava/lang/Object;

    .line 57
    move-result-object p0

    .line 58
    return-object p0

    .line 59
    :cond_4
    invoke-static {}, Ll0/c;->a()Ljava/lang/Object;

    .line 62
    move-result-object p0

    .line 63
    if-ne v0, p0, :cond_5

    .line 65
    return-object v1

    .line 66
    :cond_5
    return-object v0
.end method

.method public static final p(Landroidx/collection/r2;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/r2<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;TK;TV;)TV;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    invoke-static {}, Ll0/c;->a()Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/collection/h3;->p(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_1

    .line 13
    return-object p2

    .line 14
    :cond_1
    instance-of p2, v0, Landroidx/collection/n2;

    .line 16
    if-eqz p2, :cond_4

    .line 18
    check-cast v0, Landroidx/collection/n2;

    .line 20
    iget p2, v0, Landroidx/collection/z2;->b:I

    .line 22
    const/4 v1, 0x1

    .line 23
    sub-int/2addr p2, v1

    .line 24
    invoke-virtual {v0, p2}, Landroidx/collection/n2;->J0(I)Ljava/lang/Object;

    .line 27
    move-result-object p2

    .line 28
    invoke-virtual {v0}, Landroidx/collection/z2;->H()Z

    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_2

    .line 34
    invoke-virtual {p0, p1}, Landroidx/collection/r2;->l0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    :cond_2
    iget v2, v0, Landroidx/collection/z2;->b:I

    .line 39
    if-ne v2, v1, :cond_3

    .line 41
    invoke-virtual {v0}, Landroidx/collection/z2;->m()Ljava/lang/Object;

    .line 44
    move-result-object v0

    .line 45
    invoke-static {p0, v0}, Ll0/b;->q(Landroidx/collection/r2;Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {p0, p1, v0}, Landroidx/collection/r2;->q0(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 52
    :cond_3
    return-object p2

    .line 53
    :cond_4
    invoke-virtual {p0, p1}, Landroidx/collection/r2;->l0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    instance-of p0, v0, Ll0/b$a;

    .line 58
    if-eqz p0, :cond_5

    .line 60
    check-cast v0, Ll0/b$a;

    .line 62
    invoke-virtual {v0}, Ll0/b$a;->a()Ljava/lang/Object;

    .line 65
    move-result-object p0

    .line 66
    return-object p0

    .line 67
    :cond_5
    invoke-static {}, Ll0/c;->a()Ljava/lang/Object;

    .line 70
    move-result-object p0

    .line 71
    if-ne v0, p0, :cond_6

    .line 73
    const/4 p0, 0x0

    .line 74
    return-object p0

    .line 75
    :cond_6
    return-object v0
.end method

.method public static final q(Landroidx/collection/r2;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/r2<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/Object;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    instance-of p0, p1, Landroidx/collection/n2;

    .line 3
    if-eqz p0, :cond_0

    .line 5
    new-instance p0, Ll0/b$a;

    .line 7
    invoke-direct {p0, p1}, Ll0/b$a;-><init>(Ljava/lang/Object;)V

    .line 10
    return-object p0

    .line 11
    :cond_0
    if-nez p1, :cond_1

    .line 13
    invoke-static {}, Ll0/c;->a()Ljava/lang/Object;

    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_1
    return-object p1
.end method

.method public static r(Landroidx/collection/r2;)Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/r2<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "SafeMultiValueMap(map="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    const/16 p0, 0x29

    .line 13
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 16
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public static final t(Landroidx/collection/r2;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/r2<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/Object;",
            ")TV;"
        }
    .end annotation

    .prologue
    .line 1
    instance-of p0, p1, Ll0/b$a;

    .line 3
    if-eqz p0, :cond_0

    .line 5
    check-cast p1, Ll0/b$a;

    .line 7
    invoke-virtual {p1}, Ll0/b$a;->a()Ljava/lang/Object;

    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    invoke-static {}, Ll0/c;->a()Ljava/lang/Object;

    .line 15
    move-result-object p0

    .line 16
    if-ne p1, p0, :cond_1

    .line 18
    const/4 p0, 0x0

    .line 19
    return-object p0

    .line 20
    :cond_1
    return-object p1
.end method

.method public static final u(Landroidx/collection/r2;)Landroidx/collection/z2;
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/r2<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;)",
            "Landroidx/collection/z2<",
            "TV;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/collection/h3;->x()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-static {}, Landroidx/collection/a3;->f()Landroidx/collection/z2;

    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    new-instance v0, Landroidx/collection/n2;

    .line 14
    const/4 v1, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x1

    .line 17
    invoke-direct {v0, v2, v3, v1}, Landroidx/collection/n2;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 20
    iget-object v1, p0, Landroidx/collection/h3;->c:[Ljava/lang/Object;

    .line 22
    iget-object p0, p0, Landroidx/collection/h3;->a:[J

    .line 24
    array-length v3, p0

    .line 25
    add-int/lit8 v3, v3, -0x2

    .line 27
    if-ltz v3, :cond_5

    .line 29
    move v4, v2

    .line 30
    :goto_0
    aget-wide v5, p0, v4

    .line 32
    not-long v7, v5

    .line 33
    const/4 v9, 0x7

    .line 34
    shl-long/2addr v7, v9

    .line 35
    and-long/2addr v7, v5

    .line 36
    const-wide v9, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 41
    and-long/2addr v7, v9

    .line 42
    cmp-long v7, v7, v9

    .line 44
    if-eqz v7, :cond_4

    .line 46
    sub-int v7, v4, v3

    .line 48
    not-int v7, v7

    .line 49
    ushr-int/lit8 v7, v7, 0x1f

    .line 51
    const/16 v8, 0x8

    .line 53
    rsub-int/lit8 v7, v7, 0x8

    .line 55
    move v9, v2

    .line 56
    :goto_1
    if-ge v9, v7, :cond_3

    .line 58
    const-wide/16 v10, 0xff

    .line 60
    and-long/2addr v10, v5

    .line 61
    const-wide/16 v12, 0x80

    .line 63
    cmp-long v10, v10, v12

    .line 65
    if-gez v10, :cond_2

    .line 67
    shl-int/lit8 v10, v4, 0x3

    .line 69
    add-int/2addr v10, v9

    .line 70
    aget-object v10, v1, v10

    .line 72
    instance-of v11, v10, Landroidx/collection/n2;

    .line 74
    if-eqz v11, :cond_1

    .line 76
    const-string v11, "null cannot be cast to non-null type androidx.collection.MutableObjectList<V of androidx.compose.runtime.retain.impl.SafeMultiValueMap>"

    .line 78
    invoke-static {v10, v11}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 81
    check-cast v10, Landroidx/collection/n2;

    .line 83
    invoke-virtual {v0, v10}, Landroidx/collection/n2;->e0(Landroidx/collection/z2;)Z

    .line 86
    goto :goto_2

    .line 87
    :cond_1
    invoke-virtual {v0, v10}, Landroidx/collection/n2;->a0(Ljava/lang/Object;)Z

    .line 90
    :cond_2
    :goto_2
    shr-long/2addr v5, v8

    .line 91
    add-int/lit8 v9, v9, 0x1

    .line 93
    goto :goto_1

    .line 94
    :cond_3
    if-ne v7, v8, :cond_5

    .line 96
    :cond_4
    if-eq v4, v3, :cond_5

    .line 98
    add-int/lit8 v4, v4, 0x1

    .line 100
    goto :goto_0

    .line 101
    :cond_5
    return-object v0
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Ll0/b;->a:Landroidx/collection/r2;

    .line 3
    invoke-static {v0, p1}, Ll0/b;->g(Landroidx/collection/r2;Ljava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public hashCode()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Ll0/b;->a:Landroidx/collection/r2;

    .line 3
    invoke-virtual {v0}, Landroidx/collection/h3;->hashCode()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final synthetic s()Landroidx/collection/r2;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Ll0/b;->a:Landroidx/collection/r2;

    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Ll0/b;->a:Landroidx/collection/r2;

    .line 3
    invoke-static {v0}, Ll0/b;->r(Landroidx/collection/r2;)Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.class public final Landroidx/navigation/internal/f0;
.super Ljava/lang/Object;
.source "NavGraphImpl.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nNavGraphImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavGraphImpl.kt\nandroidx/navigation/internal/NavGraphImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 5 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,372:1\n1611#2,9:373\n1863#2:382\n1864#2:384\n1620#2:385\n1611#2,9:386\n1863#2:395\n1864#2:397\n1620#2:398\n1246#2,4:404\n1#3:383\n1#3:396\n1#3:399\n183#4,2:400\n462#5:402\n412#5:403\n*S KotlinDebug\n*F\n+ 1 NavGraphImpl.kt\nandroidx/navigation/internal/NavGraphImpl\n*L\n55#1:373,9\n55#1:382\n55#1:384\n55#1:385\n94#1:386,9\n94#1:395\n94#1:397\n94#1:398\n322#1:404,4\n55#1:383\n94#1:396\n221#1:400,2\n322#1:402\n322#1:403\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u001e\n\u0002\u0008\u0003\n\u0002\u0010\u0011\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010)\n\u0002\u0008\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0015\u0008\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J1\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\n\u001a\u00020\u00082\u0006\u0010\u000c\u001a\u00020\u000bH\u0001\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ;\u0010\u0013\u001a\u0004\u0018\u00010\r2\u0008\u0010\u0010\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\n\u001a\u00020\u00082\u0006\u0010\u000c\u001a\u00020\u000bH\u0001\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J#\u0010\u0016\u001a\u0004\u0018\u00010\r2\u0008\u0010\u0015\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u000bH\u0000\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u00192\u000e\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u001cH\u0000\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ#\u0010!\u001a\u00020\u00192\u0012\u0010\u001d\u001a\n\u0012\u0006\u0008\u0001\u0012\u00020\u000b0 \"\u00020\u000bH\u0000\u00a2\u0006\u0004\u0008!\u0010\"J\u0019\u0010%\u001a\u0004\u0018\u00010\u000b2\u0006\u0010$\u001a\u00020#H\u0000\u00a2\u0006\u0004\u0008%\u0010&J7\u0010(\u001a\u0004\u0018\u00010\u000b2\u0006\u0010$\u001a\u00020#2\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\t\u001a\u00020\u00082\n\u0008\u0002\u0010\'\u001a\u0004\u0018\u00010\u000bH\u0000\u00a2\u0006\u0004\u0008(\u0010)J\u001b\u0010*\u001a\u0004\u0018\u00010\u000b2\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0000\u00a2\u0006\u0004\u0008*\u0010+J\u001d\u0010-\u001a\u0004\u0018\u00010\u000b2\n\u0010\u0007\u001a\u0006\u0012\u0002\u0008\u00030,H\u0000\u00a2\u0006\u0004\u0008-\u0010.J!\u00100\u001a\u0004\u0018\u00010\u000b\"\u0004\u0008\u0000\u0010/2\u0008\u0010\u0007\u001a\u0004\u0018\u00018\u0000H\u0000\u00a2\u0006\u0004\u00080\u00101J!\u00103\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u00102\u001a\u00020\u0008H\u0001\u00a2\u0006\u0004\u00083\u00104J\u0015\u00106\u001a\u0008\u0012\u0004\u0012\u00020\u000b05H\u0000\u00a2\u0006\u0004\u00086\u00107J\u0017\u00109\u001a\u00020\u00192\u0006\u00108\u001a\u00020\u0002H\u0000\u00a2\u0006\u0004\u00089\u0010\u0005J\u0017\u0010:\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u000bH\u0000\u00a2\u0006\u0004\u0008:\u0010\u001bJ\u000f\u0010;\u001a\u00020\u0019H\u0000\u00a2\u0006\u0004\u0008;\u0010<J\u0017\u0010>\u001a\u00020\u00062\u0006\u0010=\u001a\u00020\u0006H\u0000\u00a2\u0006\u0004\u0008>\u0010?J\u0017\u0010A\u001a\u00020\u00192\u0006\u0010@\u001a\u00020#H\u0000\u00a2\u0006\u0004\u0008A\u0010BJ\u0017\u0010D\u001a\u00020\u00192\u0006\u0010C\u001a\u00020\u0006H\u0000\u00a2\u0006\u0004\u0008D\u0010EJ\'\u0010F\u001a\u00020\u0019\"\u0008\u0008\u0000\u0010/*\u00020\u00012\u000c\u0010C\u001a\u0008\u0012\u0004\u0012\u00028\u00000,H\u0000\u00a2\u0006\u0004\u0008F\u0010GJ!\u0010H\u001a\u00020\u0019\"\u0008\u0008\u0000\u0010/*\u00020\u00012\u0006\u0010C\u001a\u00028\u0000H\u0000\u00a2\u0006\u0004\u0008H\u0010IJ7\u0010N\u001a\u00020\u0019\"\u0004\u0008\u0000\u0010/2\u000c\u0010K\u001a\u0008\u0012\u0004\u0012\u00028\u00000J2\u0012\u0010M\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00060LH\u0000\u00a2\u0006\u0004\u0008N\u0010OR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008P\u0010Q\u001a\u0004\u0008R\u0010SR \u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020\u000b0T8AX\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008U\u0010V\u001a\u0004\u0008W\u0010XR\"\u0010@\u001a\u00020#8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u00089\u0010F\u001a\u0004\u0008Y\u0010Z\"\u0004\u0008[\u0010BR$\u0010`\u001a\u0004\u0018\u00010\u00068\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001a\u0010\\\u001a\u0004\u0008]\u0010^\"\u0004\u0008_\u0010ER.\u0010c\u001a\u0004\u0018\u00010\u00062\u0008\u0010C\u001a\u0004\u0018\u00010\u00068\u0000@@X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001e\u0010\\\u001a\u0004\u0008a\u0010^\"\u0004\u0008b\u0010ER$\u0010f\u001a\u00020#2\u0006\u0010@\u001a\u00020#8@@@X\u0080\u000e\u00a2\u0006\u000c\u001a\u0004\u0008d\u0010Z\"\u0004\u0008e\u0010BR\u0014\u0010h\u001a\u00020\u00068AX\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008g\u0010^\u00a8\u0006i"
    }
    d2 = {
        "Landroidx/navigation/internal/f0;",
        "",
        "Landroidx/navigation/g2;",
        "graph",
        "<init>",
        "(Landroidx/navigation/g2;)V",
        "",
        "route",
        "",
        "searchChildren",
        "searchParent",
        "Landroidx/navigation/a2;",
        "lastVisited",
        "Landroidx/navigation/a2$c;",
        "z",
        "(Ljava/lang/String;ZZLandroidx/navigation/a2;)Landroidx/navigation/a2$c;",
        "bestMatch",
        "Landroidx/navigation/y1;",
        "navDeepLinkRequest",
        "y",
        "(Landroidx/navigation/a2$c;Landroidx/navigation/y1;ZZLandroidx/navigation/a2;)Landroidx/navigation/a2$c;",
        "superBestMatch",
        "x",
        "(Landroidx/navigation/a2$c;Landroidx/navigation/y1;)Landroidx/navigation/a2$c;",
        "node",
        "",
        "d",
        "(Landroidx/navigation/a2;)V",
        "",
        "nodes",
        "e",
        "(Ljava/util/Collection;)V",
        "",
        "f",
        "([Landroidx/navigation/a2;)V",
        "",
        "resId",
        "h",
        "(I)Landroidx/navigation/a2;",
        "matchingDest",
        "m",
        "(ILandroidx/navigation/a2;ZLandroidx/navigation/a2;)Landroidx/navigation/a2;",
        "j",
        "(Ljava/lang/String;)Landroidx/navigation/a2;",
        "Lkotlin/reflect/KClass;",
        "l",
        "(Lkotlin/reflect/KClass;)Landroidx/navigation/a2;",
        "T",
        "i",
        "(Ljava/lang/Object;)Landroidx/navigation/a2;",
        "searchParents",
        "k",
        "(Ljava/lang/String;Z)Landroidx/navigation/a2;",
        "",
        "w",
        "()Ljava/util/Iterator;",
        "other",
        "c",
        "A",
        "g",
        "()V",
        "superName",
        "o",
        "(Ljava/lang/String;)Ljava/lang/String;",
        "startDestId",
        "F",
        "(I)V",
        "startDestRoute",
        "H",
        "(Ljava/lang/String;)V",
        "I",
        "(Lkotlin/reflect/KClass;)V",
        "G",
        "(Ljava/lang/Object;)V",
        "Lkotlinx/serialization/j;",
        "serializer",
        "Lkotlin/Function1;",
        "parseRoute",
        "J",
        "(Lkotlinx/serialization/j;Lkotlin/jvm/functions/Function1;)V",
        "a",
        "Landroidx/navigation/g2;",
        "p",
        "()Landroidx/navigation/g2;",
        "Landroidx/collection/q3;",
        "b",
        "Landroidx/collection/q3;",
        "q",
        "()Landroidx/collection/q3;",
        "s",
        "()I",
        "B",
        "Ljava/lang/String;",
        "t",
        "()Ljava/lang/String;",
        "C",
        "startDestIdName",
        "v",
        "L",
        "startDestinationRoute",
        "u",
        "K",
        "startDestinationId",
        "r",
        "startDestDisplayName",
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
        "SMAP\nNavGraphImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavGraphImpl.kt\nandroidx/navigation/internal/NavGraphImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 5 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,372:1\n1611#2,9:373\n1863#2:382\n1864#2:384\n1620#2:385\n1611#2,9:386\n1863#2:395\n1864#2:397\n1620#2:398\n1246#2,4:404\n1#3:383\n1#3:396\n1#3:399\n183#4,2:400\n462#5:402\n412#5:403\n*S KotlinDebug\n*F\n+ 1 NavGraphImpl.kt\nandroidx/navigation/internal/NavGraphImpl\n*L\n55#1:373,9\n55#1:382\n55#1:384\n55#1:385\n94#1:386,9\n94#1:395\n94#1:397\n94#1:398\n322#1:404,4\n55#1:383\n94#1:396\n221#1:400,2\n322#1:402\n322#1:403\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Landroidx/navigation/g2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/collection/q3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/q3<",
            "Landroidx/navigation/a2;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private c:I

.field private d:Ljava/lang/String;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private e:Ljava/lang/String;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/navigation/g2;)V
    .locals 3
    .param p1    # Landroidx/navigation/g2;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "graph"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object p1, p0, Landroidx/navigation/internal/f0;->a:Landroidx/navigation/g2;

    .line 11
    new-instance p1, Landroidx/collection/q3;

    .line 13
    const/4 v0, 0x1

    .line 14
    const/4 v1, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-direct {p1, v2, v0, v1}, Landroidx/collection/q3;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 19
    iput-object p1, p0, Landroidx/navigation/internal/f0;->b:Landroidx/collection/q3;

    .line 21
    return-void
.end method

.method private static final D(Landroidx/navigation/a2;)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const-string v0, "startDestination"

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

.method private static final E(Ljava/lang/Object;Landroidx/navigation/a2;)Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    const-string v0, "startDestination"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Landroidx/navigation/a2;->s()Ljava/util/Map;

    .line 9
    move-result-object p1

    .line 10
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 12
    invoke-interface {p1}, Ljava/util/Map;->size()I

    .line 15
    move-result v1

    .line 16
    invoke-static {v1}, Lkotlin/collections/MapsKt;->j(I)I

    .line 19
    move-result v1

    .line 20
    invoke-direct {v0, v1}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 23
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 26
    move-result-object p1

    .line 27
    check-cast p1, Ljava/lang/Iterable;

    .line 29
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 32
    move-result-object p1

    .line 33
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_0

    .line 39
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 42
    move-result-object v1

    .line 43
    check-cast v1, Ljava/util/Map$Entry;

    .line 45
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 48
    move-result-object v2

    .line 49
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 52
    move-result-object v1

    .line 53
    check-cast v1, Landroidx/navigation/k0;

    .line 55
    invoke-virtual {v1}, Landroidx/navigation/k0;->b()Landroidx/navigation/g3;

    .line 58
    move-result-object v1

    .line 59
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    goto :goto_0

    .line 63
    :cond_0
    invoke-static {p0, v0}, Landroidx/navigation/serialization/p;->t(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/String;

    .line 66
    move-result-object p0

    .line 67
    return-object p0
.end method

.method public static synthetic a(Landroidx/navigation/a2;)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/navigation/internal/f0;->D(Landroidx/navigation/a2;)Ljava/lang/String;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Ljava/lang/Object;Landroidx/navigation/a2;)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/navigation/internal/f0;->E(Ljava/lang/Object;Landroidx/navigation/a2;)Ljava/lang/String;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic n(Landroidx/navigation/internal/f0;ILandroidx/navigation/a2;ZLandroidx/navigation/a2;ILjava/lang/Object;)Landroidx/navigation/a2;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p5, p5, 0x8

    .line 3
    if-eqz p5, :cond_0

    .line 5
    const/4 p4, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2, p3, p4}, Landroidx/navigation/internal/f0;->m(ILandroidx/navigation/a2;ZLandroidx/navigation/a2;)Landroidx/navigation/a2;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method


# virtual methods
.method public final A(Landroidx/navigation/a2;)V
    .locals 2
    .param p1    # Landroidx/navigation/a2;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "node"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/navigation/internal/f0;->b:Landroidx/collection/q3;

    .line 8
    invoke-virtual {p1}, Landroidx/navigation/a2;->E()I

    .line 11
    move-result p1

    .line 12
    invoke-virtual {v0, p1}, Landroidx/collection/q3;->j(I)I

    .line 15
    move-result p1

    .line 16
    if-ltz p1, :cond_0

    .line 18
    iget-object v0, p0, Landroidx/navigation/internal/f0;->b:Landroidx/collection/q3;

    .line 20
    invoke-virtual {v0, p1}, Landroidx/collection/q3;->y(I)Ljava/lang/Object;

    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Landroidx/navigation/a2;

    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-virtual {v0, v1}, Landroidx/navigation/a2;->r0(Landroidx/navigation/g2;)V

    .line 30
    iget-object v0, p0, Landroidx/navigation/internal/f0;->b:Landroidx/collection/q3;

    .line 32
    invoke-virtual {v0, p1}, Landroidx/collection/q3;->s(I)V

    .line 35
    :cond_0
    return-void
.end method

.method public final B(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/navigation/internal/f0;->c:I

    .line 3
    return-void
.end method

.method public final C(Ljava/lang/String;)V
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/navigation/internal/f0;->d:Ljava/lang/String;

    .line 3
    return-void
.end method

.method public final F(I)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/navigation/internal/f0;->K(I)V

    .line 4
    return-void
.end method

.method public final G(Ljava/lang/Object;)V
    .locals 2
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "startDestRoute"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    move-result-object v0

    .line 10
    invoke-static {v0}, Lkotlin/jvm/internal/Reflection;->d(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 13
    move-result-object v0

    .line 14
    invoke-static {v0}, Lkotlinx/serialization/k0;->i(Lkotlin/reflect/KClass;)Lkotlinx/serialization/j;

    .line 17
    move-result-object v0

    .line 18
    new-instance v1, Landroidx/navigation/internal/d0;

    .line 20
    invoke-direct {v1, p1}, Landroidx/navigation/internal/d0;-><init>(Ljava/lang/Object;)V

    .line 23
    invoke-virtual {p0, v0, v1}, Landroidx/navigation/internal/f0;->J(Lkotlinx/serialization/j;Lkotlin/jvm/functions/Function1;)V

    .line 26
    return-void
.end method

.method public final H(Ljava/lang/String;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "startDestRoute"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p0, p1}, Landroidx/navigation/internal/f0;->L(Ljava/lang/String;)V

    .line 9
    return-void
.end method

.method public final I(Lkotlin/reflect/KClass;)V
    .locals 1
    .param p1    # Lkotlin/reflect/KClass;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlin/reflect/KClass<",
            "TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "startDestRoute"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-static {p1}, Lkotlinx/serialization/k0;->i(Lkotlin/reflect/KClass;)Lkotlinx/serialization/j;

    .line 9
    move-result-object p1

    .line 10
    new-instance v0, Landroidx/navigation/internal/e0;

    .line 12
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 15
    invoke-virtual {p0, p1, v0}, Landroidx/navigation/internal/f0;->J(Lkotlinx/serialization/j;Lkotlin/jvm/functions/Function1;)V

    .line 18
    return-void
.end method

.method public final J(Lkotlinx/serialization/j;Lkotlin/jvm/functions/Function1;)V
    .locals 2
    .param p1    # Lkotlinx/serialization/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlinx/serialization/j<",
            "TT;>;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/navigation/a2;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "serializer"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "parseRoute"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-static {p1}, Landroidx/navigation/serialization/p;->k(Lkotlinx/serialization/j;)I

    .line 14
    move-result v0

    .line 15
    invoke-virtual {p0, v0}, Landroidx/navigation/internal/f0;->h(I)Landroidx/navigation/a2;

    .line 18
    move-result-object v1

    .line 19
    if-eqz v1, :cond_0

    .line 21
    invoke-interface {p2, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Ljava/lang/String;

    .line 27
    invoke-virtual {p0, p1}, Landroidx/navigation/internal/f0;->L(Ljava/lang/String;)V

    .line 30
    iput v0, p0, Landroidx/navigation/internal/f0;->c:I

    .line 32
    return-void

    .line 33
    :cond_0
    new-instance p2, Ljava/lang/StringBuilder;

    .line 35
    const-string v0, "Cannot find startDestination "

    .line 37
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 40
    invoke-interface {p1}, Lkotlinx/serialization/j;->a()Lkotlinx/serialization/descriptors/f;

    .line 43
    move-result-object p1

    .line 44
    invoke-interface {p1}, Lkotlinx/serialization/descriptors/f;->h()Ljava/lang/String;

    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    const-string p1, " from NavGraph. Ensure the starting NavDestination was added with route from KClass."

    .line 53
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    move-result-object p1

    .line 60
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 62
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 65
    move-result-object p1

    .line 66
    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 69
    throw p2
.end method

.method public final K(I)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/internal/f0;->a:Landroidx/navigation/g2;

    .line 3
    invoke-virtual {v0}, Landroidx/navigation/a2;->E()I

    .line 6
    move-result v0

    .line 7
    if-eq p1, v0, :cond_1

    .line 9
    iget-object v0, p0, Landroidx/navigation/internal/f0;->e:Ljava/lang/String;

    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_0

    .line 14
    invoke-virtual {p0, v1}, Landroidx/navigation/internal/f0;->L(Ljava/lang/String;)V

    .line 17
    :cond_0
    iput p1, p0, Landroidx/navigation/internal/f0;->c:I

    .line 19
    iput-object v1, p0, Landroidx/navigation/internal/f0;->d:Ljava/lang/String;

    .line 21
    return-void

    .line 22
    :cond_1
    const-string v0, "Start destination "

    .line 24
    const-string v1, " cannot use the same id as the graph "

    .line 26
    invoke-static {v0, p1, v1}, Landroidx/camera/camera2/internal/o3;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    move-result-object p1

    .line 30
    iget-object v0, p0, Landroidx/navigation/internal/f0;->a:Landroidx/navigation/g2;

    .line 32
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 35
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    move-result-object p1

    .line 39
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 41
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 44
    move-result-object p1

    .line 45
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 48
    throw v0
.end method

.method public final L(Ljava/lang/String;)V
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    const/4 v0, 0x0

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    iget-object v0, p0, Landroidx/navigation/internal/f0;->a:Landroidx/navigation/g2;

    .line 7
    invoke-virtual {v0}, Landroidx/navigation/a2;->O()Ljava/lang/String;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_2

    .line 17
    invoke-static {p1}, Lkotlin/text/StringsKt;->O3(Ljava/lang/CharSequence;)Z

    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_1

    .line 23
    sget-object v0, Landroidx/navigation/a2;->f:Landroidx/navigation/a2$b;

    .line 25
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    const-string v0, "android-app://androidx.navigation/"

    .line 30
    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 37
    move-result v0

    .line 38
    :goto_0
    iput v0, p0, Landroidx/navigation/internal/f0;->c:I

    .line 40
    iput-object p1, p0, Landroidx/navigation/internal/f0;->e:Ljava/lang/String;

    .line 42
    return-void

    .line 43
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 45
    const-string v0, "Cannot have an empty start destination route"

    .line 47
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 50
    throw p1

    .line 51
    :cond_2
    const-string v0, "Start destination "

    .line 53
    const-string v1, " cannot use the same route as the graph "

    .line 55
    invoke-static {v0, p1, v1}, Landroidx/appcompat/view/g;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    move-result-object p1

    .line 59
    iget-object v0, p0, Landroidx/navigation/internal/f0;->a:Landroidx/navigation/g2;

    .line 61
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 64
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 67
    move-result-object p1

    .line 68
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 70
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 73
    move-result-object p1

    .line 74
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 77
    throw v0
.end method

.method public final c(Landroidx/navigation/g2;)V
    .locals 2
    .param p1    # Landroidx/navigation/g2;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "other"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Landroidx/navigation/g2;->iterator()Ljava/util/Iterator;

    .line 9
    move-result-object p1

    .line 10
    :goto_0
    move-object v0, p1

    .line 11
    check-cast v0, Landroidx/navigation/internal/f0$a;

    .line 13
    invoke-virtual {v0}, Landroidx/navigation/internal/f0$a;->hasNext()Z

    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 19
    invoke-virtual {v0}, Landroidx/navigation/internal/f0$a;->a()Landroidx/navigation/a2;

    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v0}, Landroidx/navigation/internal/f0$a;->remove()V

    .line 26
    invoke-virtual {p0, v1}, Landroidx/navigation/internal/f0;->d(Landroidx/navigation/a2;)V

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    return-void
.end method

.method public final d(Landroidx/navigation/a2;)V
    .locals 4
    .param p1    # Landroidx/navigation/a2;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "node"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Landroidx/navigation/a2;->E()I

    .line 9
    move-result v0

    .line 10
    invoke-virtual {p1}, Landroidx/navigation/a2;->O()Ljava/lang/String;

    .line 13
    move-result-object v1

    .line 14
    if-nez v0, :cond_1

    .line 16
    if-eqz v1, :cond_0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 21
    const-string v0, "Destinations must have an id or route. Call setId(), setRoute(), or include an android:id or app:route in your navigation XML."

    .line 23
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 26
    throw p1

    .line 27
    :cond_1
    :goto_0
    iget-object v2, p0, Landroidx/navigation/internal/f0;->a:Landroidx/navigation/g2;

    .line 29
    invoke-virtual {v2}, Landroidx/navigation/a2;->O()Ljava/lang/String;

    .line 32
    move-result-object v2

    .line 33
    const-string v3, "Destination "

    .line 35
    if-eqz v2, :cond_3

    .line 37
    iget-object v2, p0, Landroidx/navigation/internal/f0;->a:Landroidx/navigation/g2;

    .line 39
    invoke-virtual {v2}, Landroidx/navigation/a2;->O()Ljava/lang/String;

    .line 42
    move-result-object v2

    .line 43
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 46
    move-result v1

    .line 47
    if-nez v1, :cond_2

    .line 49
    goto :goto_1

    .line 50
    :cond_2
    new-instance v0, Ljava/lang/StringBuilder;

    .line 52
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 55
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 58
    const-string p1, " cannot have the same route as graph "

    .line 60
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    iget-object p1, p0, Landroidx/navigation/internal/f0;->a:Landroidx/navigation/g2;

    .line 65
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 68
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    move-result-object p1

    .line 72
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 74
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 77
    move-result-object p1

    .line 78
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 81
    throw v0

    .line 82
    :cond_3
    :goto_1
    iget-object v1, p0, Landroidx/navigation/internal/f0;->a:Landroidx/navigation/g2;

    .line 84
    invoke-virtual {v1}, Landroidx/navigation/a2;->E()I

    .line 87
    move-result v1

    .line 88
    if-eq v0, v1, :cond_7

    .line 90
    iget-object v1, p0, Landroidx/navigation/internal/f0;->b:Landroidx/collection/q3;

    .line 92
    invoke-virtual {v1, v0}, Landroidx/collection/q3;->g(I)Ljava/lang/Object;

    .line 95
    move-result-object v0

    .line 96
    check-cast v0, Landroidx/navigation/a2;

    .line 98
    if-ne v0, p1, :cond_4

    .line 100
    return-void

    .line 101
    :cond_4
    invoke-virtual {p1}, Landroidx/navigation/a2;->M()Landroidx/navigation/g2;

    .line 104
    move-result-object v1

    .line 105
    if-nez v1, :cond_6

    .line 107
    if-eqz v0, :cond_5

    .line 109
    const/4 v1, 0x0

    .line 110
    invoke-virtual {v0, v1}, Landroidx/navigation/a2;->r0(Landroidx/navigation/g2;)V

    .line 113
    :cond_5
    iget-object v0, p0, Landroidx/navigation/internal/f0;->a:Landroidx/navigation/g2;

    .line 115
    invoke-virtual {p1, v0}, Landroidx/navigation/a2;->r0(Landroidx/navigation/g2;)V

    .line 118
    iget-object v0, p0, Landroidx/navigation/internal/f0;->b:Landroidx/collection/q3;

    .line 120
    invoke-virtual {p1}, Landroidx/navigation/a2;->E()I

    .line 123
    move-result v1

    .line 124
    invoke-virtual {v0, v1, p1}, Landroidx/collection/q3;->n(ILjava/lang/Object;)V

    .line 127
    return-void

    .line 128
    :cond_6
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 130
    const-string v0, "Destination already has a parent set. Call NavGraph.remove() to remove the previous parent."

    .line 132
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 135
    throw p1

    .line 136
    :cond_7
    new-instance v0, Ljava/lang/StringBuilder;

    .line 138
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 141
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 144
    const-string p1, " cannot have the same id as graph "

    .line 146
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    iget-object p1, p0, Landroidx/navigation/internal/f0;->a:Landroidx/navigation/g2;

    .line 151
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 154
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 157
    move-result-object p1

    .line 158
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 160
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 163
    move-result-object p1

    .line 164
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 167
    throw v0
.end method

.method public final e(Ljava/util/Collection;)V
    .locals 1
    .param p1    # Ljava/util/Collection;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "+",
            "Landroidx/navigation/a2;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "nodes"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 9
    move-result-object p1

    .line 10
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_1

    .line 16
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Landroidx/navigation/a2;

    .line 22
    if-nez v0, :cond_0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-virtual {p0, v0}, Landroidx/navigation/internal/f0;->d(Landroidx/navigation/a2;)V

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    return-void
.end method

.method public final varargs f([Landroidx/navigation/a2;)V
    .locals 3
    .param p1    # [Landroidx/navigation/a2;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "nodes"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    array-length v0, p1

    .line 7
    const/4 v1, 0x0

    .line 8
    :goto_0
    if-ge v1, v0, :cond_0

    .line 10
    aget-object v2, p1, v1

    .line 12
    invoke-virtual {p0, v2}, Landroidx/navigation/internal/f0;->d(Landroidx/navigation/a2;)V

    .line 15
    add-int/lit8 v1, v1, 0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    return-void
.end method

.method public final g()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/navigation/internal/f0$a;

    .line 3
    invoke-direct {v0, p0}, Landroidx/navigation/internal/f0$a;-><init>(Landroidx/navigation/internal/f0;)V

    .line 6
    :goto_0
    invoke-virtual {v0}, Landroidx/navigation/internal/f0$a;->hasNext()Z

    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_0

    .line 12
    invoke-virtual {v0}, Landroidx/navigation/internal/f0$a;->next()Ljava/lang/Object;

    .line 15
    invoke-virtual {v0}, Landroidx/navigation/internal/f0$a;->remove()V

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    return-void
.end method

.method public final h(I)Landroidx/navigation/a2;
    .locals 7
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v2, p0, Landroidx/navigation/internal/f0;->a:Landroidx/navigation/g2;

    .line 3
    const/16 v5, 0x8

    .line 5
    const/4 v6, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x0

    .line 8
    move-object v0, p0

    .line 9
    move v1, p1

    .line 10
    invoke-static/range {v0 .. v6}, Landroidx/navigation/internal/f0;->n(Landroidx/navigation/internal/f0;ILandroidx/navigation/a2;ZLandroidx/navigation/a2;ILjava/lang/Object;)Landroidx/navigation/a2;

    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final i(Ljava/lang/Object;)Landroidx/navigation/a2;
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;)",
            "Landroidx/navigation/a2;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    move-result-object p1

    .line 7
    invoke-static {p1}, Lkotlin/jvm/internal/Reflection;->d(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 10
    move-result-object p1

    .line 11
    invoke-static {p1}, Lkotlinx/serialization/k0;->i(Lkotlin/reflect/KClass;)Lkotlinx/serialization/j;

    .line 14
    move-result-object p1

    .line 15
    invoke-static {p1}, Landroidx/navigation/serialization/p;->k(Lkotlinx/serialization/j;)I

    .line 18
    move-result p1

    .line 19
    invoke-virtual {p0, p1}, Landroidx/navigation/internal/f0;->h(I)Landroidx/navigation/a2;

    .line 22
    move-result-object p1

    .line 23
    return-object p1

    .line 24
    :cond_0
    const/4 p1, 0x0

    .line 25
    return-object p1
.end method

.method public final j(Ljava/lang/String;)Landroidx/navigation/a2;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    if-eqz p1, :cond_1

    .line 3
    invoke-static {p1}, Lkotlin/text/StringsKt;->O3(Ljava/lang/CharSequence;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x1

    .line 11
    invoke-virtual {p0, p1, v0}, Landroidx/navigation/internal/f0;->k(Ljava/lang/String;Z)Landroidx/navigation/a2;

    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 17
    return-object p1
.end method

.method public final k(Ljava/lang/String;Z)Landroidx/navigation/a2;
    .locals 7
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const-string v0, "route"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/navigation/internal/f0;->b:Landroidx/collection/q3;

    .line 8
    invoke-static {v0}, Landroidx/collection/s3;->k(Landroidx/collection/q3;)Ljava/util/Iterator;

    .line 11
    move-result-object v0

    .line 12
    invoke-static {v0}, Lkotlin/sequences/SequencesKt;->j(Ljava/util/Iterator;)Lkotlin/sequences/Sequence;

    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, Lkotlin/sequences/Sequence;->iterator()Ljava/util/Iterator;

    .line 19
    move-result-object v0

    .line 20
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    move-result v1

    .line 24
    const/4 v2, 0x0

    .line 25
    if-eqz v1, :cond_1

    .line 27
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    move-result-object v1

    .line 31
    move-object v3, v1

    .line 32
    check-cast v3, Landroidx/navigation/a2;

    .line 34
    invoke-virtual {v3}, Landroidx/navigation/a2;->O()Ljava/lang/String;

    .line 37
    move-result-object v4

    .line 38
    const/4 v5, 0x0

    .line 39
    const/4 v6, 0x2

    .line 40
    invoke-static {v4, p1, v5, v6, v2}, Lkotlin/text/StringsKt;->d2(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    .line 43
    move-result v4

    .line 44
    if-nez v4, :cond_2

    .line 46
    invoke-virtual {v3, p1}, Landroidx/navigation/a2;->c0(Ljava/lang/String;)Landroidx/navigation/a2$c;

    .line 49
    move-result-object v3

    .line 50
    if-eqz v3, :cond_0

    .line 52
    goto :goto_0

    .line 53
    :cond_1
    move-object v1, v2

    .line 54
    :cond_2
    :goto_0
    check-cast v1, Landroidx/navigation/a2;

    .line 56
    if-nez v1, :cond_4

    .line 58
    if-eqz p2, :cond_3

    .line 60
    iget-object p2, p0, Landroidx/navigation/internal/f0;->a:Landroidx/navigation/g2;

    .line 62
    invoke-virtual {p2}, Landroidx/navigation/a2;->M()Landroidx/navigation/g2;

    .line 65
    move-result-object p2

    .line 66
    if-eqz p2, :cond_3

    .line 68
    iget-object p2, p0, Landroidx/navigation/internal/f0;->a:Landroidx/navigation/g2;

    .line 70
    invoke-virtual {p2}, Landroidx/navigation/a2;->M()Landroidx/navigation/g2;

    .line 73
    move-result-object p2

    .line 74
    invoke-static {p2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 77
    invoke-virtual {p2, p1}, Landroidx/navigation/g2;->C0(Ljava/lang/String;)Landroidx/navigation/a2;

    .line 80
    move-result-object p1

    .line 81
    return-object p1

    .line 82
    :cond_3
    return-object v2

    .line 83
    :cond_4
    return-object v1
.end method

.method public final l(Lkotlin/reflect/KClass;)Landroidx/navigation/a2;
    .locals 1
    .param p1    # Lkotlin/reflect/KClass;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/reflect/KClass<",
            "*>;)",
            "Landroidx/navigation/a2;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const-string v0, "route"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-static {p1}, Lkotlinx/serialization/k0;->i(Lkotlin/reflect/KClass;)Lkotlinx/serialization/j;

    .line 9
    move-result-object p1

    .line 10
    invoke-static {p1}, Landroidx/navigation/serialization/p;->k(Lkotlinx/serialization/j;)I

    .line 13
    move-result p1

    .line 14
    invoke-virtual {p0, p1}, Landroidx/navigation/internal/f0;->h(I)Landroidx/navigation/a2;

    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public final m(ILandroidx/navigation/a2;ZLandroidx/navigation/a2;)Landroidx/navigation/a2;
    .locals 5
    .param p2    # Landroidx/navigation/a2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/navigation/a2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/internal/f0;->b:Landroidx/collection/q3;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/collection/q3;->g(I)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/navigation/a2;

    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz p4, :cond_1

    .line 12
    invoke-static {v0, p4}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_0

    .line 18
    invoke-virtual {v0}, Landroidx/navigation/a2;->M()Landroidx/navigation/g2;

    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {p4}, Landroidx/navigation/a2;->M()Landroidx/navigation/g2;

    .line 25
    move-result-object v3

    .line 26
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_0

    .line 32
    return-object v0

    .line 33
    :cond_0
    move-object v0, v1

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    if-eqz v0, :cond_2

    .line 37
    return-object v0

    .line 38
    :cond_2
    :goto_0
    if-eqz p3, :cond_6

    .line 40
    iget-object v0, p0, Landroidx/navigation/internal/f0;->b:Landroidx/collection/q3;

    .line 42
    invoke-static {v0}, Landroidx/collection/s3;->k(Landroidx/collection/q3;)Ljava/util/Iterator;

    .line 45
    move-result-object v0

    .line 46
    invoke-static {v0}, Lkotlin/sequences/SequencesKt;->j(Ljava/util/Iterator;)Lkotlin/sequences/Sequence;

    .line 49
    move-result-object v0

    .line 50
    invoke-interface {v0}, Lkotlin/sequences/Sequence;->iterator()Ljava/util/Iterator;

    .line 53
    move-result-object v0

    .line 54
    :cond_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 57
    move-result v2

    .line 58
    if-eqz v2, :cond_5

    .line 60
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 63
    move-result-object v2

    .line 64
    check-cast v2, Landroidx/navigation/a2;

    .line 66
    instance-of v3, v2, Landroidx/navigation/g2;

    .line 68
    if-eqz v3, :cond_4

    .line 70
    invoke-static {v2, p2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 73
    move-result v3

    .line 74
    if-nez v3, :cond_4

    .line 76
    check-cast v2, Landroidx/navigation/g2;

    .line 78
    iget-object v3, p0, Landroidx/navigation/internal/f0;->a:Landroidx/navigation/g2;

    .line 80
    const/4 v4, 0x1

    .line 81
    invoke-virtual {v2, p1, v3, v4, p4}, Landroidx/navigation/g2;->F0(ILandroidx/navigation/a2;ZLandroidx/navigation/a2;)Landroidx/navigation/a2;

    .line 84
    move-result-object v2

    .line 85
    goto :goto_1

    .line 86
    :cond_4
    move-object v2, v1

    .line 87
    :goto_1
    if-eqz v2, :cond_3

    .line 89
    move-object v0, v2

    .line 90
    goto :goto_2

    .line 91
    :cond_5
    move-object v0, v1

    .line 92
    :cond_6
    :goto_2
    if-nez v0, :cond_8

    .line 94
    iget-object v0, p0, Landroidx/navigation/internal/f0;->a:Landroidx/navigation/g2;

    .line 96
    invoke-virtual {v0}, Landroidx/navigation/a2;->M()Landroidx/navigation/g2;

    .line 99
    move-result-object v0

    .line 100
    if-eqz v0, :cond_7

    .line 102
    iget-object v0, p0, Landroidx/navigation/internal/f0;->a:Landroidx/navigation/g2;

    .line 104
    invoke-virtual {v0}, Landroidx/navigation/a2;->M()Landroidx/navigation/g2;

    .line 107
    move-result-object v0

    .line 108
    invoke-static {v0, p2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 111
    move-result p2

    .line 112
    if-nez p2, :cond_7

    .line 114
    iget-object p2, p0, Landroidx/navigation/internal/f0;->a:Landroidx/navigation/g2;

    .line 116
    invoke-virtual {p2}, Landroidx/navigation/a2;->M()Landroidx/navigation/g2;

    .line 119
    move-result-object p2

    .line 120
    invoke-static {p2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 123
    iget-object v0, p0, Landroidx/navigation/internal/f0;->a:Landroidx/navigation/g2;

    .line 125
    invoke-virtual {p2, p1, v0, p3, p4}, Landroidx/navigation/g2;->F0(ILandroidx/navigation/a2;ZLandroidx/navigation/a2;)Landroidx/navigation/a2;

    .line 128
    move-result-object p1

    .line 129
    return-object p1

    .line 130
    :cond_7
    return-object v1

    .line 131
    :cond_8
    return-object v0
.end method

.method public final o(Ljava/lang/String;)Ljava/lang/String;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "superName"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/navigation/internal/f0;->a:Landroidx/navigation/g2;

    .line 8
    invoke-virtual {v0}, Landroidx/navigation/a2;->E()I

    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 14
    return-object p1

    .line 15
    :cond_0
    const-string p1, "the root navigation"

    .line 17
    return-object p1
.end method

.method public final p()Landroidx/navigation/g2;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/internal/f0;->a:Landroidx/navigation/g2;

    .line 3
    return-object v0
.end method

.method public final q()Landroidx/collection/q3;
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/collection/q3<",
            "Landroidx/navigation/a2;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/internal/f0;->b:Landroidx/collection/q3;

    .line 3
    return-object v0
.end method

.method public final r()Ljava/lang/String;
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/internal/f0;->d:Ljava/lang/String;

    .line 3
    if-nez v0, :cond_1

    .line 5
    iget-object v0, p0, Landroidx/navigation/internal/f0;->e:Ljava/lang/String;

    .line 7
    if-nez v0, :cond_0

    .line 9
    iget v0, p0, Landroidx/navigation/internal/f0;->c:I

    .line 11
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 14
    move-result-object v0

    .line 15
    :cond_0
    iput-object v0, p0, Landroidx/navigation/internal/f0;->d:Ljava/lang/String;

    .line 17
    :cond_1
    iget-object v0, p0, Landroidx/navigation/internal/f0;->d:Ljava/lang/String;

    .line 19
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 22
    return-object v0
.end method

.method public final s()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/navigation/internal/f0;->c:I

    .line 3
    return v0
.end method

.method public final t()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/internal/f0;->d:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final u()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/navigation/internal/f0;->c:I

    .line 3
    return v0
.end method

.method public final v()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/internal/f0;->e:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final w()Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Landroidx/navigation/a2;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/navigation/internal/f0$a;

    .line 3
    invoke-direct {v0, p0}, Landroidx/navigation/internal/f0$a;-><init>(Landroidx/navigation/internal/f0;)V

    .line 6
    return-object v0
.end method

.method public final x(Landroidx/navigation/a2$c;Landroidx/navigation/y1;)Landroidx/navigation/a2$c;
    .locals 7
    .param p1    # Landroidx/navigation/a2$c;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/navigation/y1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const-string v0, "navDeepLinkRequest"

    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const/4 v5, 0x0

    .line 7
    iget-object v6, p0, Landroidx/navigation/internal/f0;->a:Landroidx/navigation/g2;

    .line 9
    const/4 v4, 0x1

    .line 10
    move-object v1, p0

    .line 11
    move-object v2, p1

    .line 12
    move-object v3, p2

    .line 13
    invoke-virtual/range {v1 .. v6}, Landroidx/navigation/internal/f0;->y(Landroidx/navigation/a2$c;Landroidx/navigation/y1;ZZLandroidx/navigation/a2;)Landroidx/navigation/a2$c;

    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public final y(Landroidx/navigation/a2$c;Landroidx/navigation/y1;ZZLandroidx/navigation/a2;)Landroidx/navigation/a2$c;
    .locals 5
    .param p1    # Landroidx/navigation/a2$c;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/navigation/y1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/navigation/a2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const-string v0, "navDeepLinkRequest"

    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "lastVisited"

    .line 8
    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const/4 v0, 0x0

    .line 12
    if-eqz p3, :cond_3

    .line 14
    iget-object v1, p0, Landroidx/navigation/internal/f0;->a:Landroidx/navigation/g2;

    .line 16
    new-instance v2, Ljava/util/ArrayList;

    .line 18
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 21
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 24
    move-result-object v1

    .line 25
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 28
    move-result v3

    .line 29
    if-eqz v3, :cond_2

    .line 31
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 34
    move-result-object v3

    .line 35
    check-cast v3, Landroidx/navigation/a2;

    .line 37
    invoke-static {v3, p5}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    move-result v4

    .line 41
    if-nez v4, :cond_1

    .line 43
    invoke-virtual {v3, p2}, Landroidx/navigation/a2;->a0(Landroidx/navigation/y1;)Landroidx/navigation/a2$c;

    .line 46
    move-result-object v3

    .line 47
    goto :goto_1

    .line 48
    :cond_1
    move-object v3, v0

    .line 49
    :goto_1
    if-eqz v3, :cond_0

    .line 51
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 54
    goto :goto_0

    .line 55
    :cond_2
    invoke-static {v2}, Lkotlin/collections/CollectionsKt;->U3(Ljava/lang/Iterable;)Ljava/lang/Comparable;

    .line 58
    move-result-object v1

    .line 59
    check-cast v1, Landroidx/navigation/a2$c;

    .line 61
    goto :goto_2

    .line 62
    :cond_3
    move-object v1, v0

    .line 63
    :goto_2
    iget-object v2, p0, Landroidx/navigation/internal/f0;->a:Landroidx/navigation/g2;

    .line 65
    invoke-virtual {v2}, Landroidx/navigation/a2;->M()Landroidx/navigation/g2;

    .line 68
    move-result-object v2

    .line 69
    if-eqz v2, :cond_4

    .line 71
    if-eqz p4, :cond_4

    .line 73
    invoke-virtual {v2, p5}, Landroidx/navigation/g2;->equals(Ljava/lang/Object;)Z

    .line 76
    move-result p4

    .line 77
    if-nez p4, :cond_4

    .line 79
    const/4 p4, 0x1

    .line 80
    iget-object p5, p0, Landroidx/navigation/internal/f0;->a:Landroidx/navigation/g2;

    .line 82
    invoke-virtual {v2, p2, p3, p4, p5}, Landroidx/navigation/g2;->U0(Landroidx/navigation/y1;ZZLandroidx/navigation/a2;)Landroidx/navigation/a2$c;

    .line 85
    move-result-object v0

    .line 86
    :cond_4
    filled-new-array {p1, v1, v0}, [Landroidx/navigation/a2$c;

    .line 89
    move-result-object p1

    .line 90
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->S([Ljava/lang/Object;)Ljava/util/List;

    .line 93
    move-result-object p1

    .line 94
    check-cast p1, Ljava/lang/Iterable;

    .line 96
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->U3(Ljava/lang/Iterable;)Ljava/lang/Comparable;

    .line 99
    move-result-object p1

    .line 100
    check-cast p1, Landroidx/navigation/a2$c;

    .line 102
    return-object p1
.end method

.method public final z(Ljava/lang/String;ZZLandroidx/navigation/a2;)Landroidx/navigation/a2$c;
    .locals 8
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/navigation/a2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const-string v0, "route"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "lastVisited"

    .line 8
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    iget-object v0, p0, Landroidx/navigation/internal/f0;->a:Landroidx/navigation/g2;

    .line 13
    invoke-virtual {v0, p1}, Landroidx/navigation/a2;->c0(Ljava/lang/String;)Landroidx/navigation/a2$c;

    .line 16
    move-result-object v0

    .line 17
    const/4 v1, 0x1

    .line 18
    const/4 v2, 0x0

    .line 19
    if-eqz p2, :cond_4

    .line 21
    iget-object v3, p0, Landroidx/navigation/internal/f0;->a:Landroidx/navigation/g2;

    .line 23
    new-instance v4, Ljava/util/ArrayList;

    .line 25
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 28
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 31
    move-result-object v3

    .line 32
    :cond_0
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 35
    move-result v5

    .line 36
    if-eqz v5, :cond_3

    .line 38
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 41
    move-result-object v5

    .line 42
    check-cast v5, Landroidx/navigation/a2;

    .line 44
    invoke-static {v5, p4}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 47
    move-result v6

    .line 48
    if-eqz v6, :cond_1

    .line 50
    move-object v5, v2

    .line 51
    goto :goto_1

    .line 52
    :cond_1
    instance-of v6, v5, Landroidx/navigation/g2;

    .line 54
    if-eqz v6, :cond_2

    .line 56
    check-cast v5, Landroidx/navigation/g2;

    .line 58
    const/4 v6, 0x0

    .line 59
    iget-object v7, p0, Landroidx/navigation/internal/f0;->a:Landroidx/navigation/g2;

    .line 61
    invoke-virtual {v5, p1, v1, v6, v7}, Landroidx/navigation/g2;->W0(Ljava/lang/String;ZZLandroidx/navigation/a2;)Landroidx/navigation/a2$c;

    .line 64
    move-result-object v5

    .line 65
    goto :goto_1

    .line 66
    :cond_2
    invoke-virtual {v5, p1}, Landroidx/navigation/a2;->c0(Ljava/lang/String;)Landroidx/navigation/a2$c;

    .line 69
    move-result-object v5

    .line 70
    :goto_1
    if-eqz v5, :cond_0

    .line 72
    invoke-interface {v4, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 75
    goto :goto_0

    .line 76
    :cond_3
    invoke-static {v4}, Lkotlin/collections/CollectionsKt;->U3(Ljava/lang/Iterable;)Ljava/lang/Comparable;

    .line 79
    move-result-object v3

    .line 80
    check-cast v3, Landroidx/navigation/a2$c;

    .line 82
    goto :goto_2

    .line 83
    :cond_4
    move-object v3, v2

    .line 84
    :goto_2
    iget-object v4, p0, Landroidx/navigation/internal/f0;->a:Landroidx/navigation/g2;

    .line 86
    invoke-virtual {v4}, Landroidx/navigation/a2;->M()Landroidx/navigation/g2;

    .line 89
    move-result-object v4

    .line 90
    if-eqz v4, :cond_5

    .line 92
    if-eqz p3, :cond_5

    .line 94
    invoke-virtual {v4, p4}, Landroidx/navigation/g2;->equals(Ljava/lang/Object;)Z

    .line 97
    move-result p3

    .line 98
    if-nez p3, :cond_5

    .line 100
    iget-object p3, p0, Landroidx/navigation/internal/f0;->a:Landroidx/navigation/g2;

    .line 102
    invoke-virtual {v4, p1, p2, v1, p3}, Landroidx/navigation/g2;->W0(Ljava/lang/String;ZZLandroidx/navigation/a2;)Landroidx/navigation/a2$c;

    .line 105
    move-result-object v2

    .line 106
    :cond_5
    filled-new-array {v0, v3, v2}, [Landroidx/navigation/a2$c;

    .line 109
    move-result-object p1

    .line 110
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->S([Ljava/lang/Object;)Ljava/util/List;

    .line 113
    move-result-object p1

    .line 114
    check-cast p1, Ljava/lang/Iterable;

    .line 116
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->U3(Ljava/lang/Iterable;)Ljava/lang/Comparable;

    .line 119
    move-result-object p1

    .line 120
    check-cast p1, Landroidx/navigation/a2$c;

    .line 122
    return-object p1
.end method

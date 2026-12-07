.class public final Landroidx/navigation/internal/c0;
.super Ljava/lang/Object;
.source "NavDestinationImpl.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nNavDestinationImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavDestinationImpl.kt\nandroidx/navigation/internal/NavDestinationImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 6 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 7 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt$savedState$1\n*L\n1#1,213:1\n1#2:214\n1#2:234\n27#3:215\n46#3:216\n32#3,4:217\n31#3,7:227\n126#4:221\n153#4,3:222\n37#5,2:225\n106#6:235\n106#6:237\n90#6:238\n46#7:236\n*S KotlinDebug\n*F\n+ 1 NavDestinationImpl.kt\nandroidx/navigation/internal/NavDestinationImpl\n*L\n193#1:234\n193#1:215\n193#1:216\n193#1:217,4\n193#1:227,7\n193#1:221\n193#1:222,3\n193#1:225,2\n193#1:235\n198#1:237\n161#1:238\n193#1:236\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0015\n\u0002\u0010!\n\u0002\u0008\u0005\n\u0002\u0010%\n\u0002\u0008\u0006\n\u0002\u0010\u0008\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J;\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0018\u00010\u0008j\u0004\u0018\u0001`\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\r0\u000bH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0006H\u0000\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0016\u001a\u00020\u000cH\u0000\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001b\u001a\u00020\u001aH\u0000\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\'\u0010 \u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u000c2\u000e\u0010\u000e\u001a\n\u0018\u00010\u001ej\u0004\u0018\u0001`\u001fH\u0000\u00a2\u0006\u0004\u0008 \u0010!J\u001f\u0010$\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\u000c2\u0006\u0010#\u001a\u00020\rH\u0000\u00a2\u0006\u0004\u0008$\u0010%J\u0017\u0010&\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\u000cH\u0000\u00a2\u0006\u0004\u0008&\u0010\'J\'\u0010)\u001a\n\u0018\u00010\u001ej\u0004\u0018\u0001`\u001f2\u000e\u0010(\u001a\n\u0018\u00010\u001ej\u0004\u0018\u0001`\u001fH\u0000\u00a2\u0006\u0004\u0008)\u0010*R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008+\u0010,\u001a\u0004\u0008-\u0010.R$\u00104\u001a\u0004\u0018\u00010\u000c8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008/\u00100\u001a\u0004\u00081\u00102\"\u0004\u00083\u0010\'R \u0010:\u001a\u0008\u0012\u0004\u0012\u00020\u0006058\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u00086\u00107\u001a\u0004\u00088\u00109R.\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\r0;8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008<\u0010=\u001a\u0004\u0008>\u0010?\"\u0004\u0008@\u0010AR*\u0010C\u001a\u00020B2\u0006\u0010C\u001a\u00020B8\u0000@@X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008D\u0010E\u001a\u0004\u0008F\u0010G\"\u0004\u0008H\u0010IR.\u0010\u0016\u001a\u0004\u0018\u00010\u000c2\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u000c8\u0000@@X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008J\u00100\u001a\u0004\u0008K\u00102\"\u0004\u0008L\u0010\'R\u001e\u0010O\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010M8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008$\u0010N\u00a8\u0006P"
    }
    d2 = {
        "Landroidx/navigation/internal/c0;",
        "",
        "Landroidx/navigation/a2;",
        "destination",
        "<init>",
        "(Landroidx/navigation/a2;)V",
        "Landroidx/navigation/q1;",
        "deepLink",
        "Landroid/net/Uri;",
        "Landroidx/navigation/NavUri;",
        "uri",
        "",
        "",
        "Landroidx/navigation/k0;",
        "arguments",
        "",
        "q",
        "(Landroidx/navigation/q1;Landroid/net/Uri;Ljava/util/Map;)Z",
        "navDeepLink",
        "",
        "i",
        "(Landroidx/navigation/q1;)V",
        "route",
        "Landroidx/navigation/a2$c;",
        "u",
        "(Ljava/lang/String;)Landroidx/navigation/a2$c;",
        "Landroidx/navigation/y1;",
        "navDeepLinkRequest",
        "t",
        "(Landroidx/navigation/y1;)Landroidx/navigation/a2$c;",
        "Landroid/os/Bundle;",
        "Landroidx/savedstate/SavedState;",
        "s",
        "(Ljava/lang/String;Landroid/os/Bundle;)Z",
        "argumentName",
        "argument",
        "g",
        "(Ljava/lang/String;Landroidx/navigation/k0;)V",
        "v",
        "(Ljava/lang/String;)V",
        "args",
        "j",
        "(Landroid/os/Bundle;)Landroid/os/Bundle;",
        "a",
        "Landroidx/navigation/a2;",
        "m",
        "()Landroidx/navigation/a2;",
        "b",
        "Ljava/lang/String;",
        "o",
        "()Ljava/lang/String;",
        "y",
        "idName",
        "",
        "c",
        "Ljava/util/List;",
        "l",
        "()Ljava/util/List;",
        "deepLinks",
        "",
        "d",
        "Ljava/util/Map;",
        "k",
        "()Ljava/util/Map;",
        "w",
        "(Ljava/util/Map;)V",
        "",
        "id",
        "e",
        "I",
        "n",
        "()I",
        "x",
        "(I)V",
        "f",
        "p",
        "z",
        "Lkotlin/Lazy;",
        "Lkotlin/Lazy;",
        "routeDeepLink",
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
        "SMAP\nNavDestinationImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavDestinationImpl.kt\nandroidx/navigation/internal/NavDestinationImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 6 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 7 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt$savedState$1\n*L\n1#1,213:1\n1#2:214\n1#2:234\n27#3:215\n46#3:216\n32#3,4:217\n31#3,7:227\n126#4:221\n153#4,3:222\n37#5,2:225\n106#6:235\n106#6:237\n90#6:238\n46#7:236\n*S KotlinDebug\n*F\n+ 1 NavDestinationImpl.kt\nandroidx/navigation/internal/NavDestinationImpl\n*L\n193#1:234\n193#1:215\n193#1:216\n193#1:217,4\n193#1:227,7\n193#1:221\n193#1:222,3\n193#1:225,2\n193#1:235\n198#1:237\n161#1:238\n193#1:236\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Landroidx/navigation/a2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:Ljava/lang/String;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/navigation/q1;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private d:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Landroidx/navigation/k0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private e:I

.field private f:Ljava/lang/String;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private g:Lkotlin/Lazy;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/Lazy<",
            "Landroidx/navigation/q1;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/navigation/a2;)V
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
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object p1, p0, Landroidx/navigation/internal/c0;->a:Landroidx/navigation/a2;

    .line 11
    new-instance p1, Ljava/util/ArrayList;

    .line 13
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 16
    iput-object p1, p0, Landroidx/navigation/internal/c0;->c:Ljava/util/List;

    .line 18
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 20
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 23
    iput-object p1, p0, Landroidx/navigation/internal/c0;->d:Ljava/util/Map;

    .line 25
    return-void
.end method

.method public static synthetic a(Landroid/os/Bundle;Ljava/lang/String;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/navigation/internal/c0;->r(Landroid/os/Bundle;Ljava/lang/String;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic b(Ljava/lang/String;)Landroidx/navigation/q1;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/navigation/internal/c0;->f(Ljava/lang/String;)Landroidx/navigation/q1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Landroidx/navigation/q1;Ljava/lang/String;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/navigation/internal/c0;->e(Landroidx/navigation/q1;Ljava/lang/String;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic d(Landroidx/navigation/q1;Ljava/lang/String;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/navigation/internal/c0;->h(Landroidx/navigation/q1;Ljava/lang/String;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final e(Landroidx/navigation/q1;Ljava/lang/String;)Z
    .locals 1

    .prologue
    .line 1
    const-string v0, "key"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p0}, Landroidx/navigation/q1;->q()Ljava/util/List;

    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Ljava/util/ArrayList;

    .line 12
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 15
    move-result p0

    .line 16
    xor-int/lit8 p0, p0, 0x1

    .line 18
    return p0
.end method

.method private static final f(Ljava/lang/String;)Landroidx/navigation/q1;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/navigation/q1$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    invoke-virtual {v0, p0}, Landroidx/navigation/q1$a;->g(Ljava/lang/String;)Landroidx/navigation/q1$a;

    .line 9
    invoke-virtual {v0}, Landroidx/navigation/q1$a;->a()Landroidx/navigation/q1;

    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method private static final h(Landroidx/navigation/q1;Ljava/lang/String;)Z
    .locals 1

    .prologue
    .line 1
    const-string v0, "key"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p0}, Landroidx/navigation/q1;->q()Ljava/util/List;

    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Ljava/util/ArrayList;

    .line 12
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 15
    move-result p0

    .line 16
    xor-int/lit8 p0, p0, 0x1

    .line 18
    return p0
.end method

.method private final q(Landroidx/navigation/q1;Landroid/net/Uri;Ljava/util/Map;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/navigation/q1;",
            "Landroid/net/Uri;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Landroidx/navigation/k0;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1, p2, p3}, Landroidx/navigation/q1;->x(Landroid/net/Uri;Ljava/util/Map;)Landroid/os/Bundle;

    .line 4
    move-result-object p1

    .line 5
    new-instance p2, Landroidx/navigation/internal/b0;

    .line 7
    invoke-direct {p2, p1}, Landroidx/navigation/internal/b0;-><init>(Landroid/os/Bundle;)V

    .line 10
    invoke-static {p3, p2}, Landroidx/navigation/m0;->a(Ljava/util/Map;Lkotlin/jvm/functions/Function1;)Ljava/util/List;

    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Ljava/util/ArrayList;

    .line 16
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 19
    move-result p1

    .line 20
    return p1
.end method

.method private static final r(Landroid/os/Bundle;Ljava/lang/String;)Z
    .locals 1

    .prologue
    .line 1
    const-string v0, "key"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "source"

    .line 8
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-virtual {p0, p1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 14
    move-result p0

    .line 15
    xor-int/lit8 p0, p0, 0x1

    .line 17
    return p0
.end method


# virtual methods
.method public final g(Ljava/lang/String;Landroidx/navigation/k0;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/navigation/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "argumentName"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "argument"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    iget-object v0, p0, Landroidx/navigation/internal/c0;->d:Ljava/util/Map;

    .line 13
    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    return-void
.end method

.method public final i(Landroidx/navigation/q1;)V
    .locals 3
    .param p1    # Landroidx/navigation/q1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "navDeepLink"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/navigation/internal/c0;->d:Ljava/util/Map;

    .line 8
    new-instance v1, Landroidx/navigation/internal/y;

    .line 10
    invoke-direct {v1, p1}, Landroidx/navigation/internal/y;-><init>(Landroidx/navigation/q1;)V

    .line 13
    invoke-static {v0, v1}, Landroidx/navigation/m0;->a(Ljava/util/Map;Lkotlin/jvm/functions/Function1;)Ljava/util/List;

    .line 16
    move-result-object v0

    .line 17
    move-object v1, v0

    .line 18
    check-cast v1, Ljava/util/ArrayList;

    .line 20
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_0

    .line 26
    iget-object v0, p0, Landroidx/navigation/internal/c0;->c:Ljava/util/List;

    .line 28
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 31
    return-void

    .line 32
    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 34
    const-string v2, "Deep link "

    .line 36
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 39
    invoke-virtual {p1}, Landroidx/navigation/q1;->G()Ljava/lang/String;

    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    const-string p1, " can\'t be used to open destination "

    .line 48
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    iget-object p1, p0, Landroidx/navigation/internal/c0;->a:Landroidx/navigation/a2;

    .line 53
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 56
    const-string p1, ".\nFollowing required arguments are missing: "

    .line 58
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 64
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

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

.method public final j(Landroid/os/Bundle;)Landroid/os/Bundle;
    .locals 4
    .param p1    # Landroid/os/Bundle;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    iget-object v0, p0, Landroidx/navigation/internal/c0;->d:Ljava/util/Map;

    .line 5
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    const/4 p1, 0x0

    .line 12
    return-object p1

    .line 13
    :cond_0
    invoke-static {}, Lkotlin/collections/MapsKt;->z()Ljava/util/Map;

    .line 16
    const/4 v0, 0x0

    .line 17
    new-array v0, v0, [Lkotlin/Pair;

    .line 19
    array-length v1, v0

    .line 20
    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 23
    move-result-object v0

    .line 24
    check-cast v0, [Lkotlin/Pair;

    .line 26
    invoke-static {v0}, Landroidx/core/os/e;->b([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 29
    move-result-object v0

    .line 30
    iget-object v1, p0, Landroidx/navigation/internal/c0;->d:Ljava/util/Map;

    .line 32
    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 35
    move-result-object v1

    .line 36
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 39
    move-result-object v1

    .line 40
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 43
    move-result v2

    .line 44
    if-eqz v2, :cond_1

    .line 46
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 49
    move-result-object v2

    .line 50
    check-cast v2, Ljava/util/Map$Entry;

    .line 52
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 55
    move-result-object v3

    .line 56
    check-cast v3, Ljava/lang/String;

    .line 58
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 61
    move-result-object v2

    .line 62
    check-cast v2, Landroidx/navigation/k0;

    .line 64
    invoke-virtual {v2, v3, v0}, Landroidx/navigation/k0;->f(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 67
    goto :goto_0

    .line 68
    :cond_1
    if-eqz p1, :cond_4

    .line 70
    invoke-virtual {v0, p1}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 73
    iget-object p1, p0, Landroidx/navigation/internal/c0;->d:Ljava/util/Map;

    .line 75
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 78
    move-result-object p1

    .line 79
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 82
    move-result-object p1

    .line 83
    :cond_2
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 86
    move-result v1

    .line 87
    if-eqz v1, :cond_4

    .line 89
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 92
    move-result-object v1

    .line 93
    check-cast v1, Ljava/util/Map$Entry;

    .line 95
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 98
    move-result-object v2

    .line 99
    check-cast v2, Ljava/lang/String;

    .line 101
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 104
    move-result-object v1

    .line 105
    check-cast v1, Landroidx/navigation/k0;

    .line 107
    invoke-virtual {v1}, Landroidx/navigation/k0;->d()Z

    .line 110
    move-result v3

    .line 111
    if-nez v3, :cond_2

    .line 113
    invoke-virtual {v1, v2, v0}, Landroidx/navigation/k0;->g(Ljava/lang/String;Landroid/os/Bundle;)Z

    .line 116
    move-result v3

    .line 117
    if-eqz v3, :cond_3

    .line 119
    goto :goto_1

    .line 120
    :cond_3
    const-string p1, "Wrong argument type for \'"

    .line 122
    const-string v0, "\' in argument savedState. "

    .line 124
    invoke-static {p1, v2, v0}, Landroidx/appcompat/view/g;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    move-result-object p1

    .line 128
    invoke-virtual {v1}, Landroidx/navigation/k0;->b()Landroidx/navigation/g3;

    .line 131
    move-result-object v0

    .line 132
    invoke-virtual {v0}, Landroidx/navigation/g3;->c()Ljava/lang/String;

    .line 135
    move-result-object v0

    .line 136
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    const-string v0, " expected."

    .line 141
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 144
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 147
    move-result-object p1

    .line 148
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 150
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 153
    move-result-object p1

    .line 154
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 157
    throw v0

    .line 158
    :cond_4
    return-object v0
.end method

.method public final k()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Landroidx/navigation/k0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/internal/c0;->d:Ljava/util/Map;

    .line 3
    return-object v0
.end method

.method public final l()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/navigation/q1;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/internal/c0;->c:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public final m()Landroidx/navigation/a2;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/internal/c0;->a:Landroidx/navigation/a2;

    .line 3
    return-object v0
.end method

.method public final n()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/navigation/internal/c0;->e:I

    .line 3
    return v0
.end method

.method public final o()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/internal/c0;->b:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final p()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/internal/c0;->f:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final s(Ljava/lang/String;Landroid/os/Bundle;)Z
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroid/os/Bundle;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "route"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/navigation/internal/c0;->f:Ljava/lang/String;

    .line 8
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 14
    const/4 p1, 0x1

    .line 15
    return p1

    .line 16
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/navigation/internal/c0;->u(Ljava/lang/String;)Landroidx/navigation/a2$c;

    .line 19
    move-result-object p1

    .line 20
    iget-object v0, p0, Landroidx/navigation/internal/c0;->a:Landroidx/navigation/a2;

    .line 22
    if-eqz p1, :cond_1

    .line 24
    invoke-virtual {p1}, Landroidx/navigation/a2$c;->b()Landroidx/navigation/a2;

    .line 27
    move-result-object v1

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 v1, 0x0

    .line 30
    :goto_0
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_2

    .line 36
    const/4 p1, 0x0

    .line 37
    return p1

    .line 38
    :cond_2
    invoke-virtual {p1, p2}, Landroidx/navigation/a2$c;->d(Landroid/os/Bundle;)Z

    .line 41
    move-result p1

    .line 42
    return p1
.end method

.method public final t(Landroidx/navigation/y1;)Landroidx/navigation/a2$c;
    .locals 13
    .param p1    # Landroidx/navigation/y1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const-string v0, "navDeepLinkRequest"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/navigation/internal/c0;->c:Ljava/util/List;

    .line 8
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    return-object v1

    .line 16
    :cond_0
    iget-object v0, p0, Landroidx/navigation/internal/c0;->c:Ljava/util/List;

    .line 18
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 21
    move-result-object v0

    .line 22
    move-object v2, v1

    .line 23
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    move-result v3

    .line 27
    if-eqz v3, :cond_8

    .line 29
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    move-result-object v3

    .line 33
    check-cast v3, Landroidx/navigation/q1;

    .line 35
    invoke-virtual {p1}, Landroidx/navigation/y1;->c()Landroid/net/Uri;

    .line 38
    move-result-object v4

    .line 39
    invoke-virtual {v3, p1}, Landroidx/navigation/q1;->O(Landroidx/navigation/y1;)Z

    .line 42
    move-result v5

    .line 43
    if-eqz v5, :cond_1

    .line 45
    if-eqz v4, :cond_2

    .line 47
    iget-object v5, p0, Landroidx/navigation/internal/c0;->d:Ljava/util/Map;

    .line 49
    invoke-virtual {v3, v4, v5}, Landroidx/navigation/q1;->v(Landroid/net/Uri;Ljava/util/Map;)Landroid/os/Bundle;

    .line 52
    move-result-object v5

    .line 53
    move-object v8, v5

    .line 54
    goto :goto_1

    .line 55
    :cond_2
    move-object v8, v1

    .line 56
    :goto_1
    invoke-virtual {v3, v4}, Landroidx/navigation/q1;->k(Landroid/net/Uri;)I

    .line 59
    move-result v10

    .line 60
    invoke-virtual {p1}, Landroidx/navigation/y1;->a()Ljava/lang/String;

    .line 63
    move-result-object v5

    .line 64
    if-eqz v5, :cond_3

    .line 66
    invoke-virtual {v3}, Landroidx/navigation/q1;->p()Ljava/lang/String;

    .line 69
    move-result-object v6

    .line 70
    invoke-virtual {v5, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 73
    move-result v5

    .line 74
    if-eqz v5, :cond_3

    .line 76
    const/4 v5, 0x1

    .line 77
    :goto_2
    move v11, v5

    .line 78
    goto :goto_3

    .line 79
    :cond_3
    const/4 v5, 0x0

    .line 80
    goto :goto_2

    .line 81
    :goto_3
    invoke-virtual {p1}, Landroidx/navigation/y1;->b()Ljava/lang/String;

    .line 84
    move-result-object v5

    .line 85
    const/4 v6, -0x1

    .line 86
    if-eqz v5, :cond_4

    .line 88
    invoke-virtual {v3, v5}, Landroidx/navigation/q1;->C(Ljava/lang/String;)I

    .line 91
    move-result v5

    .line 92
    move v12, v5

    .line 93
    goto :goto_4

    .line 94
    :cond_4
    move v12, v6

    .line 95
    :goto_4
    if-nez v8, :cond_6

    .line 97
    if-nez v11, :cond_5

    .line 99
    if-le v12, v6, :cond_1

    .line 101
    :cond_5
    iget-object v5, p0, Landroidx/navigation/internal/c0;->d:Ljava/util/Map;

    .line 103
    invoke-direct {p0, v3, v4, v5}, Landroidx/navigation/internal/c0;->q(Landroidx/navigation/q1;Landroid/net/Uri;Ljava/util/Map;)Z

    .line 106
    move-result v4

    .line 107
    if-eqz v4, :cond_1

    .line 109
    :cond_6
    new-instance v6, Landroidx/navigation/a2$c;

    .line 111
    iget-object v7, p0, Landroidx/navigation/internal/c0;->a:Landroidx/navigation/a2;

    .line 113
    invoke-virtual {v3}, Landroidx/navigation/q1;->H()Z

    .line 116
    move-result v9

    .line 117
    invoke-direct/range {v6 .. v12}, Landroidx/navigation/a2$c;-><init>(Landroidx/navigation/a2;Landroid/os/Bundle;ZIZI)V

    .line 120
    if-eqz v2, :cond_7

    .line 122
    invoke-virtual {v6, v2}, Landroidx/navigation/a2$c;->a(Landroidx/navigation/a2$c;)I

    .line 125
    move-result v3

    .line 126
    if-lez v3, :cond_1

    .line 128
    :cond_7
    move-object v2, v6

    .line 129
    goto :goto_0

    .line 130
    :cond_8
    return-object v2
.end method

.method public final u(Ljava/lang/String;)Landroidx/navigation/a2$c;
    .locals 10
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const-string v0, "route"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/navigation/internal/c0;->g:Lkotlin/Lazy;

    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_2

    .line 11
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroidx/navigation/q1;

    .line 17
    if-nez v0, :cond_0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    sget-object v2, Landroidx/navigation/a2;->f:Landroidx/navigation/a2$b;

    .line 22
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    const-string v2, "android-app://androidx.navigation/"

    .line 27
    invoke-virtual {v2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 30
    move-result-object p1

    .line 31
    invoke-static {p1}, Landroidx/navigation/i3;->a(Ljava/lang/String;)Landroid/net/Uri;

    .line 34
    move-result-object p1

    .line 35
    iget-object v2, p0, Landroidx/navigation/internal/c0;->d:Ljava/util/Map;

    .line 37
    invoke-virtual {v0, p1, v2}, Landroidx/navigation/q1;->v(Landroid/net/Uri;Ljava/util/Map;)Landroid/os/Bundle;

    .line 40
    move-result-object v5

    .line 41
    if-nez v5, :cond_1

    .line 43
    return-object v1

    .line 44
    :cond_1
    invoke-virtual {v0, p1}, Landroidx/navigation/q1;->k(Landroid/net/Uri;)I

    .line 47
    move-result v7

    .line 48
    new-instance v3, Landroidx/navigation/a2$c;

    .line 50
    iget-object v4, p0, Landroidx/navigation/internal/c0;->a:Landroidx/navigation/a2;

    .line 52
    invoke-virtual {v0}, Landroidx/navigation/q1;->H()Z

    .line 55
    move-result v6

    .line 56
    const/4 v8, 0x0

    .line 57
    const/4 v9, -0x1

    .line 58
    invoke-direct/range {v3 .. v9}, Landroidx/navigation/a2$c;-><init>(Landroidx/navigation/a2;Landroid/os/Bundle;ZIZI)V

    .line 61
    return-object v3

    .line 62
    :cond_2
    :goto_0
    return-object v1
.end method

.method public final v(Ljava/lang/String;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "argumentName"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/navigation/internal/c0;->d:Ljava/util/Map;

    .line 8
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    return-void
.end method

.method public final w(Ljava/util/Map;)V
    .locals 1
    .param p1    # Ljava/util/Map;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Landroidx/navigation/k0;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "<set-?>"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iput-object p1, p0, Landroidx/navigation/internal/c0;->d:Ljava/util/Map;

    .line 8
    return-void
.end method

.method public final x(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/navigation/internal/c0;->e:I

    .line 3
    const/4 p1, 0x0

    .line 4
    iput-object p1, p0, Landroidx/navigation/internal/c0;->b:Ljava/lang/String;

    .line 6
    return-void
.end method

.method public final y(Ljava/lang/String;)V
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/navigation/internal/c0;->b:Ljava/lang/String;

    .line 3
    return-void
.end method

.method public final z(Ljava/lang/String;)V
    .locals 4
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
    invoke-virtual {p0, v0}, Landroidx/navigation/internal/c0;->x(I)V

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-static {p1}, Lkotlin/text/StringsKt;->O3(Ljava/lang/CharSequence;)Z

    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_2

    .line 14
    sget-object v0, Landroidx/navigation/a2;->f:Landroidx/navigation/a2$b;

    .line 16
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    const-string v0, "android-app://androidx.navigation/"

    .line 21
    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 24
    move-result-object v0

    .line 25
    new-instance v1, Landroidx/navigation/q1$a;

    .line 27
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 30
    invoke-virtual {v1, v0}, Landroidx/navigation/q1$a;->g(Ljava/lang/String;)Landroidx/navigation/q1$a;

    .line 33
    invoke-virtual {v1}, Landroidx/navigation/q1$a;->a()Landroidx/navigation/q1;

    .line 36
    move-result-object v1

    .line 37
    iget-object v2, p0, Landroidx/navigation/internal/c0;->d:Ljava/util/Map;

    .line 39
    new-instance v3, Landroidx/navigation/internal/z;

    .line 41
    invoke-direct {v3, v1}, Landroidx/navigation/internal/z;-><init>(Landroidx/navigation/q1;)V

    .line 44
    invoke-static {v2, v3}, Landroidx/navigation/m0;->a(Ljava/util/Map;Lkotlin/jvm/functions/Function1;)Ljava/util/List;

    .line 47
    move-result-object v1

    .line 48
    move-object v2, v1

    .line 49
    check-cast v2, Ljava/util/ArrayList;

    .line 51
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 54
    move-result v2

    .line 55
    if-eqz v2, :cond_1

    .line 57
    new-instance v1, Landroidx/navigation/internal/a0;

    .line 59
    invoke-direct {v1, v0}, Landroidx/navigation/internal/a0;-><init>(Ljava/lang/String;)V

    .line 62
    invoke-static {v1}, Lkotlin/LazyKt;->c(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 65
    move-result-object v1

    .line 66
    iput-object v1, p0, Landroidx/navigation/internal/c0;->g:Lkotlin/Lazy;

    .line 68
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 71
    move-result v0

    .line 72
    invoke-virtual {p0, v0}, Landroidx/navigation/internal/c0;->x(I)V

    .line 75
    :goto_0
    iput-object p1, p0, Landroidx/navigation/internal/c0;->f:Ljava/lang/String;

    .line 77
    return-void

    .line 78
    :cond_1
    const-string v0, "Cannot set route \""

    .line 80
    const-string v2, "\" for destination "

    .line 82
    invoke-static {v0, p1, v2}, Landroidx/appcompat/view/g;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    move-result-object p1

    .line 86
    iget-object v0, p0, Landroidx/navigation/internal/c0;->a:Landroidx/navigation/a2;

    .line 88
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 91
    const-string v0, ". Following required arguments are missing: "

    .line 93
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 99
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 102
    move-result-object p1

    .line 103
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 105
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 108
    move-result-object p1

    .line 109
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 112
    throw v0

    .line 113
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 115
    const-string v0, "Cannot have an empty route"

    .line 117
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 120
    throw p1
.end method

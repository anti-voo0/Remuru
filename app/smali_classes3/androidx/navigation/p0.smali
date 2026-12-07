.class public final Landroidx/navigation/p0;
.super Ljava/lang/Object;
.source "NavBackStackEntry.android.kt"

# interfaces
.implements Landroidx/lifecycle/o0;
.implements Landroidx/lifecycle/o2;
.implements Landroidx/lifecycle/a0;
.implements Landroidx/savedstate/m;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/navigation/p0$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nNavBackStackEntry.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavBackStackEntry.android.kt\nandroidx/navigation/NavBackStackEntry\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,172:1\n1734#2,3:173\n1863#2,2:176\n*S KotlinDebug\n*F\n+ 1 NavBackStackEntry.android.kt\nandroidx/navigation/NavBackStackEntry\n*L\n153#1:173,3\n162#1:176,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u001f\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u0000 l2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001,B_\u0008\u0003\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0010\u0008\u0002\u0010\u000b\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\n\u0012\u0008\u0008\u0002\u0010\r\u001a\u00020\u000c\u0012\n\u0008\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u0010\u0012\u0010\u0008\u0002\u0010\u0012\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\n\u00a2\u0006\u0004\u0008\u0013\u0010\u0014B#\u0008\u0017\u0012\u0006\u0010\u0015\u001a\u00020\u0000\u0012\u0010\u0008\u0002\u0010\u0016\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\n\u00a2\u0006\u0004\u0008\u0013\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0007\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u001aH\u0007\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u001b\u0010 \u001a\u00020\u001a2\n\u0010\u001f\u001a\u00060\tj\u0002`\nH\u0007\u00a2\u0006\u0004\u0008 \u0010!J\u001a\u0010%\u001a\u00020$2\u0008\u0010#\u001a\u0004\u0018\u00010\"H\u0096\u0002\u00a2\u0006\u0004\u0008%\u0010&J\u000f\u0010(\u001a\u00020\'H\u0016\u00a2\u0006\u0004\u0008(\u0010)J\u000f\u0010*\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008*\u0010+R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008,\u0010-\u001a\u0004\u0008.\u0010/R*\u0010\u0008\u001a\u00020\u00072\u0006\u00100\u001a\u00020\u00078\u0006@GX\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00081\u00102\u001a\u0004\u00083\u00104\"\u0004\u00085\u00106R\"\u0010\u000b\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\n8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u00087\u00108\u001a\u0004\u00089\u0010:R\"\u0010\r\u001a\u00020\u000c8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008.\u0010;\u001a\u0004\u0008<\u0010=\"\u0004\u0008>\u0010?R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008@\u0010A\u001a\u0004\u0008B\u0010CR\u0017\u0010\u0011\u001a\u00020\u00108\u0006\u00a2\u0006\u000c\n\u0004\u00083\u0010D\u001a\u0004\u0008E\u0010+R\"\u0010\u0012\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\n8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008<\u00108\u001a\u0004\u0008F\u0010:R\u0014\u0010I\u001a\u00020G8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008E\u0010HR\u001b\u0010N\u001a\u00020J8GX\u0086\u0084\u0002\u00a2\u0006\u000c\n\u0004\u00089\u0010K\u001a\u0004\u0008L\u0010MR#\u0010\u0016\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\n8FX\u0086\u0084\u0002\u00a2\u0006\u000c\u001a\u0004\u00081\u0010:*\u0004\u0008O\u0010PR\u001b\u0010U\u001a\u00020Q8VX\u0096\u0084\u0002\u00a2\u0006\u000c\u001a\u0004\u0008R\u0010S*\u0004\u0008T\u0010PR$\u0010X\u001a\u00020\u000c2\u0006\u00100\u001a\u00020\u000c8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008V\u0010=\"\u0004\u0008W\u0010?R\u001b\u0010]\u001a\u00020Y8VX\u0096\u0084\u0002\u00a2\u0006\u000c\u001a\u0004\u0008Z\u0010[*\u0004\u0008\\\u0010PR\u001b\u0010b\u001a\u00020^8VX\u0096\u0084\u0002\u00a2\u0006\u000c\u001a\u0004\u0008_\u0010`*\u0004\u0008a\u0010PR\u0014\u0010f\u001a\u00020c8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008d\u0010eR\u001b\u0010k\u001a\u00020g8VX\u0096\u0084\u0002\u00a2\u0006\u000c\u001a\u0004\u0008h\u0010i*\u0004\u0008j\u0010P\u00a8\u0006m"
    }
    d2 = {
        "Landroidx/navigation/p0;",
        "Landroidx/lifecycle/o0;",
        "Landroidx/lifecycle/o2;",
        "Landroidx/lifecycle/a0;",
        "Landroidx/savedstate/m;",
        "Landroidx/navigation/internal/h;",
        "context",
        "Landroidx/navigation/a2;",
        "destination",
        "Landroid/os/Bundle;",
        "Landroidx/savedstate/SavedState;",
        "immutableArgs",
        "Landroidx/lifecycle/d0$b;",
        "hostLifecycleState",
        "Landroidx/navigation/l3;",
        "viewModelStoreProvider",
        "",
        "id",
        "savedState",
        "<init>",
        "(Landroidx/navigation/internal/h;Landroidx/navigation/a2;Landroid/os/Bundle;Landroidx/lifecycle/d0$b;Landroidx/navigation/l3;Ljava/lang/String;Landroid/os/Bundle;)V",
        "entry",
        "arguments",
        "(Landroidx/navigation/p0;Landroid/os/Bundle;)V",
        "Landroidx/lifecycle/d0$a;",
        "event",
        "",
        "q",
        "(Landroidx/lifecycle/d0$a;)V",
        "w",
        "()V",
        "outBundle",
        "r",
        "(Landroid/os/Bundle;)V",
        "",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "",
        "hashCode",
        "()I",
        "toString",
        "()Ljava/lang/String;",
        "a",
        "Landroidx/navigation/internal/h;",
        "d",
        "()Landroidx/navigation/internal/h;",
        "value",
        "b",
        "Landroidx/navigation/a2;",
        "f",
        "()Landroidx/navigation/a2;",
        "t",
        "(Landroidx/navigation/a2;)V",
        "c",
        "Landroid/os/Bundle;",
        "i",
        "()Landroid/os/Bundle;",
        "Landroidx/lifecycle/d0$b;",
        "g",
        "()Landroidx/lifecycle/d0$b;",
        "u",
        "(Landroidx/lifecycle/d0$b;)V",
        "e",
        "Landroidx/navigation/l3;",
        "p",
        "()Landroidx/navigation/l3;",
        "Ljava/lang/String;",
        "h",
        "l",
        "Landroidx/navigation/internal/f;",
        "Landroidx/navigation/internal/f;",
        "impl",
        "Landroidx/lifecycle/m1;",
        "Lkotlin/Lazy;",
        "m",
        "()Landroidx/lifecycle/m1;",
        "savedStateHandle",
        "getArguments$delegate",
        "(Landroidx/navigation/p0;)Ljava/lang/Object;",
        "Landroidx/lifecycle/d0;",
        "getLifecycle",
        "()Landroidx/lifecycle/d0;",
        "getLifecycle$delegate",
        "lifecycle",
        "k",
        "v",
        "maxLifecycle",
        "Landroidx/lifecycle/n2;",
        "getViewModelStore",
        "()Landroidx/lifecycle/n2;",
        "getViewModelStore$delegate",
        "viewModelStore",
        "Landroidx/lifecycle/k2$c;",
        "getDefaultViewModelProviderFactory",
        "()Landroidx/lifecycle/k2$c;",
        "getDefaultViewModelProviderFactory$delegate",
        "defaultViewModelProviderFactory",
        "Lx2/a;",
        "getDefaultViewModelCreationExtras",
        "()Lx2/a;",
        "defaultViewModelCreationExtras",
        "Landroidx/savedstate/j;",
        "getSavedStateRegistry",
        "()Landroidx/savedstate/j;",
        "getSavedStateRegistry$delegate",
        "savedStateRegistry",
        "j",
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
        "SMAP\nNavBackStackEntry.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavBackStackEntry.android.kt\nandroidx/navigation/NavBackStackEntry\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,172:1\n1734#2,3:173\n1863#2,2:176\n*S KotlinDebug\n*F\n+ 1 NavBackStackEntry.android.kt\nandroidx/navigation/NavBackStackEntry\n*L\n153#1:173,3\n162#1:176,2\n*E\n"
    }
.end annotation


# static fields
.field public static final j:Landroidx/navigation/p0$a;
    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final a:Landroidx/navigation/internal/h;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private b:Landroidx/navigation/a2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroid/os/Bundle;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private d:Landroidx/lifecycle/d0$b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Landroidx/navigation/l3;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final f:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final g:Landroid/os/Bundle;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final h:Landroidx/navigation/internal/f;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final i:Lkotlin/Lazy;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/navigation/p0$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/navigation/p0;->j:Landroidx/navigation/p0$a;

    .line 8
    return-void
.end method

.method private constructor <init>(Landroidx/navigation/internal/h;Landroidx/navigation/a2;Landroid/os/Bundle;Landroidx/lifecycle/d0$b;Landroidx/navigation/l3;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 0
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/navigation/p0;->a:Landroidx/navigation/internal/h;

    .line 4
    iput-object p2, p0, Landroidx/navigation/p0;->b:Landroidx/navigation/a2;

    .line 5
    iput-object p3, p0, Landroidx/navigation/p0;->c:Landroid/os/Bundle;

    .line 6
    iput-object p4, p0, Landroidx/navigation/p0;->d:Landroidx/lifecycle/d0$b;

    .line 7
    iput-object p5, p0, Landroidx/navigation/p0;->e:Landroidx/navigation/l3;

    .line 8
    iput-object p6, p0, Landroidx/navigation/p0;->f:Ljava/lang/String;

    .line 9
    iput-object p7, p0, Landroidx/navigation/p0;->g:Landroid/os/Bundle;

    .line 10
    new-instance p1, Landroidx/navigation/internal/f;

    invoke-direct {p1, p0}, Landroidx/navigation/internal/f;-><init>(Landroidx/navigation/p0;)V

    iput-object p1, p0, Landroidx/navigation/p0;->h:Landroidx/navigation/internal/f;

    .line 11
    new-instance p1, Landroidx/navigation/n0;

    invoke-direct {p1, p0}, Landroidx/navigation/n0;-><init>(Landroidx/navigation/p0;)V

    invoke-static {p1}, Lkotlin/LazyKt;->c(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, Landroidx/navigation/p0;->i:Lkotlin/Lazy;

    return-void
.end method

.method synthetic constructor <init>(Landroidx/navigation/internal/h;Landroidx/navigation/a2;Landroid/os/Bundle;Landroidx/lifecycle/d0$b;Landroidx/navigation/l3;Ljava/lang/String;Landroid/os/Bundle;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    .prologue
    and-int/lit8 p9, p8, 0x4

    const/4 v0, 0x0

    if-eqz p9, :cond_0

    move-object p3, v0

    :cond_0
    and-int/lit8 p9, p8, 0x8

    if-eqz p9, :cond_1

    .line 12
    sget-object p4, Landroidx/lifecycle/d0$b;->CREATED:Landroidx/lifecycle/d0$b;

    :cond_1
    and-int/lit8 p9, p8, 0x10

    if-eqz p9, :cond_2

    move-object p5, v0

    :cond_2
    and-int/lit8 p9, p8, 0x20

    if-eqz p9, :cond_3

    .line 13
    sget-object p6, Landroidx/navigation/p0;->j:Landroidx/navigation/p0$a;

    invoke-virtual {p6}, Landroidx/navigation/p0$a;->c()Ljava/lang/String;

    move-result-object p6

    :cond_3
    and-int/lit8 p8, p8, 0x40

    if-eqz p8, :cond_4

    move-object p8, v0

    :goto_0
    move-object p7, p6

    move-object p6, p5

    move-object p5, p4

    move-object p4, p3

    move-object p3, p2

    move-object p2, p1

    move-object p1, p0

    goto :goto_1

    :cond_4
    move-object p8, p7

    goto :goto_0

    .line 14
    :goto_1
    invoke-direct/range {p1 .. p8}, Landroidx/navigation/p0;-><init>(Landroidx/navigation/internal/h;Landroidx/navigation/a2;Landroid/os/Bundle;Landroidx/lifecycle/d0$b;Landroidx/navigation/l3;Ljava/lang/String;Landroid/os/Bundle;)V

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/navigation/internal/h;Landroidx/navigation/a2;Landroid/os/Bundle;Landroidx/lifecycle/d0$b;Landroidx/navigation/l3;Ljava/lang/String;Landroid/os/Bundle;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p7}, Landroidx/navigation/p0;-><init>(Landroidx/navigation/internal/h;Landroidx/navigation/a2;Landroid/os/Bundle;Landroidx/lifecycle/d0$b;Landroidx/navigation/l3;Ljava/lang/String;Landroid/os/Bundle;)V

    return-void
.end method

.method public constructor <init>(Landroidx/navigation/p0;Landroid/os/Bundle;)V
    .locals 9
    .param p1    # Landroidx/navigation/p0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroid/os/Bundle;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    const-string v0, "entry"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    iget-object v2, p1, Landroidx/navigation/p0;->a:Landroidx/navigation/internal/h;

    .line 16
    iget-object v3, p1, Landroidx/navigation/p0;->b:Landroidx/navigation/a2;

    .line 17
    iget-object v5, p1, Landroidx/navigation/p0;->d:Landroidx/lifecycle/d0$b;

    .line 18
    iget-object v6, p1, Landroidx/navigation/p0;->e:Landroidx/navigation/l3;

    .line 19
    iget-object v7, p1, Landroidx/navigation/p0;->f:Ljava/lang/String;

    .line 20
    iget-object v8, p1, Landroidx/navigation/p0;->g:Landroid/os/Bundle;

    move-object v1, p0

    move-object v4, p2

    .line 21
    invoke-direct/range {v1 .. v8}, Landroidx/navigation/p0;-><init>(Landroidx/navigation/internal/h;Landroidx/navigation/a2;Landroid/os/Bundle;Landroidx/lifecycle/d0$b;Landroidx/navigation/l3;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 22
    iget-object p2, v1, Landroidx/navigation/p0;->h:Landroidx/navigation/internal/f;

    iget-object v0, p1, Landroidx/navigation/p0;->d:Landroidx/lifecycle/d0$b;

    invoke-virtual {p2, v0}, Landroidx/navigation/internal/f;->D(Landroidx/lifecycle/d0$b;)V

    .line 23
    iget-object p2, v1, Landroidx/navigation/p0;->h:Landroidx/navigation/internal/f;

    .line 24
    iget-object p1, p1, Landroidx/navigation/p0;->h:Landroidx/navigation/internal/f;

    invoke-virtual {p1}, Landroidx/navigation/internal/f;->p()Landroidx/lifecycle/d0$b;

    move-result-object p1

    .line 25
    invoke-virtual {p2, p1}, Landroidx/navigation/internal/f;->E(Landroidx/lifecycle/d0$b;)V

    return-void
.end method

.method public constructor <init>(Landroidx/navigation/p0;Landroid/os/Bundle;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    .line 26
    iget-object p2, p1, Landroidx/navigation/p0;->h:Landroidx/navigation/internal/f;

    .line 27
    invoke-virtual {p2}, Landroidx/navigation/internal/f;->e()Landroid/os/Bundle;

    move-result-object p2

    .line 28
    :cond_0
    invoke-direct {p0, p1, p2}, Landroidx/navigation/p0;-><init>(Landroidx/navigation/p0;Landroid/os/Bundle;)V

    return-void
.end method

.method public static a(Landroidx/navigation/p0;)Landroidx/lifecycle/m1;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/navigation/p0;->h:Landroidx/navigation/internal/f;

    .line 3
    invoke-virtual {p0}, Landroidx/navigation/internal/f;->s()Landroidx/lifecycle/m1;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private static c(Landroidx/navigation/p0;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    new-instance v0, Lkotlin/jvm/internal/PropertyReference0Impl;

    .line 3
    iget-object v1, p0, Landroidx/navigation/p0;->h:Landroidx/navigation/internal/f;

    .line 5
    const-string v4, "getArguments$navigation_common_release()Landroid/os/Bundle;"

    .line 7
    const/4 v5, 0x0

    .line 8
    const-class v2, Landroidx/navigation/internal/f;

    .line 10
    const-string v3, "arguments"

    .line 12
    invoke-direct/range {v0 .. v5}, Lkotlin/jvm/internal/PropertyReference;-><init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 15
    invoke-static {v0}, Lkotlin/jvm/internal/Reflection;->t(Lkotlin/jvm/internal/PropertyReference0;)Lkotlin/reflect/KProperty0;

    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method private static e(Landroidx/navigation/p0;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    new-instance v0, Lkotlin/jvm/internal/PropertyReference0Impl;

    .line 3
    iget-object v1, p0, Landroidx/navigation/p0;->h:Landroidx/navigation/internal/f;

    .line 5
    const-string v4, "getDefaultViewModelProviderFactory$navigation_common_release()Landroidx/lifecycle/ViewModelProvider$Factory;"

    .line 7
    const/4 v5, 0x0

    .line 8
    const-class v2, Landroidx/navigation/internal/f;

    .line 10
    const-string v3, "defaultViewModelProviderFactory"

    .line 12
    invoke-direct/range {v0 .. v5}, Lkotlin/jvm/internal/PropertyReference;-><init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 15
    invoke-static {v0}, Lkotlin/jvm/internal/Reflection;->t(Lkotlin/jvm/internal/PropertyReference0;)Lkotlin/reflect/KProperty0;

    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method private static j(Landroidx/navigation/p0;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    new-instance v0, Lkotlin/jvm/internal/PropertyReference0Impl;

    .line 3
    iget-object v1, p0, Landroidx/navigation/p0;->h:Landroidx/navigation/internal/f;

    .line 5
    const-string v4, "getLifecycle$navigation_common_release()Landroidx/lifecycle/LifecycleRegistry;"

    .line 7
    const/4 v5, 0x0

    .line 8
    const-class v2, Landroidx/navigation/internal/f;

    .line 10
    const-string v3, "lifecycle"

    .line 12
    invoke-direct/range {v0 .. v5}, Lkotlin/jvm/internal/PropertyReference;-><init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 15
    invoke-static {v0}, Lkotlin/jvm/internal/Reflection;->t(Lkotlin/jvm/internal/PropertyReference0;)Lkotlin/reflect/KProperty0;

    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method private static n(Landroidx/navigation/p0;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    new-instance v0, Lkotlin/jvm/internal/PropertyReference0Impl;

    .line 3
    iget-object v1, p0, Landroidx/navigation/p0;->h:Landroidx/navigation/internal/f;

    .line 5
    const-string v4, "getSavedStateRegistry$navigation_common_release()Landroidx/savedstate/SavedStateRegistry;"

    .line 7
    const/4 v5, 0x0

    .line 8
    const-class v2, Landroidx/navigation/internal/f;

    .line 10
    const-string v3, "savedStateRegistry"

    .line 12
    invoke-direct/range {v0 .. v5}, Lkotlin/jvm/internal/PropertyReference;-><init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 15
    invoke-static {v0}, Lkotlin/jvm/internal/Reflection;->t(Lkotlin/jvm/internal/PropertyReference0;)Lkotlin/reflect/KProperty0;

    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method private static o(Landroidx/navigation/p0;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    new-instance v0, Lkotlin/jvm/internal/PropertyReference0Impl;

    .line 3
    iget-object v1, p0, Landroidx/navigation/p0;->h:Landroidx/navigation/internal/f;

    .line 5
    const-string v4, "getViewModelStore$navigation_common_release()Landroidx/lifecycle/ViewModelStore;"

    .line 7
    const/4 v5, 0x0

    .line 8
    const-class v2, Landroidx/navigation/internal/f;

    .line 10
    const-string v3, "viewModelStore"

    .line 12
    invoke-direct/range {v0 .. v5}, Lkotlin/jvm/internal/PropertyReference;-><init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 15
    invoke-static {v0}, Lkotlin/jvm/internal/Reflection;->t(Lkotlin/jvm/internal/PropertyReference0;)Lkotlin/reflect/KProperty0;

    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method private static final s(Landroidx/navigation/p0;)Landroidx/lifecycle/m1;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/navigation/p0;->h:Landroidx/navigation/internal/f;

    .line 3
    invoke-virtual {p0}, Landroidx/navigation/internal/f;->s()Landroidx/lifecycle/m1;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method


# virtual methods
.method public final b()Landroid/os/Bundle;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/p0;->h:Landroidx/navigation/internal/f;

    .line 3
    invoke-virtual {v0}, Landroidx/navigation/internal/f;->e()Landroid/os/Bundle;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final d()Landroidx/navigation/internal/h;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/p0;->a:Landroidx/navigation/internal/h;

    .line 3
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 5
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_5

    .line 4
    instance-of v1, p1, Landroidx/navigation/p0;

    .line 6
    if-nez v1, :cond_0

    .line 8
    goto/16 :goto_2

    .line 10
    :cond_0
    iget-object v1, p0, Landroidx/navigation/p0;->f:Ljava/lang/String;

    .line 12
    check-cast p1, Landroidx/navigation/p0;

    .line 14
    iget-object v2, p1, Landroidx/navigation/p0;->f:Ljava/lang/String;

    .line 16
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_5

    .line 22
    iget-object v1, p0, Landroidx/navigation/p0;->b:Landroidx/navigation/a2;

    .line 24
    iget-object v2, p1, Landroidx/navigation/p0;->b:Landroidx/navigation/a2;

    .line 26
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_5

    .line 32
    iget-object v1, p0, Landroidx/navigation/p0;->h:Landroidx/navigation/internal/f;

    .line 34
    invoke-virtual {v1}, Landroidx/navigation/internal/f;->o()Landroidx/lifecycle/q0;

    .line 37
    move-result-object v1

    .line 38
    iget-object v2, p1, Landroidx/navigation/p0;->h:Landroidx/navigation/internal/f;

    .line 40
    invoke-virtual {v2}, Landroidx/navigation/internal/f;->o()Landroidx/lifecycle/q0;

    .line 43
    move-result-object v2

    .line 44
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 47
    move-result v1

    .line 48
    if-eqz v1, :cond_5

    .line 50
    iget-object v1, p0, Landroidx/navigation/p0;->h:Landroidx/navigation/internal/f;

    .line 52
    invoke-virtual {v1}, Landroidx/navigation/internal/f;->t()Landroidx/savedstate/j;

    .line 55
    move-result-object v1

    .line 56
    iget-object v2, p1, Landroidx/navigation/p0;->h:Landroidx/navigation/internal/f;

    .line 58
    invoke-virtual {v2}, Landroidx/navigation/internal/f;->t()Landroidx/savedstate/j;

    .line 61
    move-result-object v2

    .line 62
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 65
    move-result v1

    .line 66
    if-eqz v1, :cond_5

    .line 68
    iget-object v1, p0, Landroidx/navigation/p0;->c:Landroid/os/Bundle;

    .line 70
    iget-object v2, p1, Landroidx/navigation/p0;->c:Landroid/os/Bundle;

    .line 72
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 75
    move-result v1

    .line 76
    if-nez v1, :cond_4

    .line 78
    iget-object v1, p0, Landroidx/navigation/p0;->c:Landroid/os/Bundle;

    .line 80
    if-eqz v1, :cond_5

    .line 82
    invoke-virtual {v1}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 85
    move-result-object v1

    .line 86
    if-eqz v1, :cond_5

    .line 88
    check-cast v1, Ljava/lang/Iterable;

    .line 90
    instance-of v2, v1, Ljava/util/Collection;

    .line 92
    if-eqz v2, :cond_1

    .line 94
    move-object v2, v1

    .line 95
    check-cast v2, Ljava/util/Collection;

    .line 97
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 100
    move-result v2

    .line 101
    if-eqz v2, :cond_1

    .line 103
    goto :goto_1

    .line 104
    :cond_1
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 107
    move-result-object v1

    .line 108
    :cond_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 111
    move-result v2

    .line 112
    if-eqz v2, :cond_4

    .line 114
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 117
    move-result-object v2

    .line 118
    check-cast v2, Ljava/lang/String;

    .line 120
    iget-object v3, p0, Landroidx/navigation/p0;->c:Landroid/os/Bundle;

    .line 122
    invoke-virtual {v3, v2}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 125
    move-result-object v3

    .line 126
    iget-object v4, p1, Landroidx/navigation/p0;->c:Landroid/os/Bundle;

    .line 128
    if-eqz v4, :cond_3

    .line 130
    invoke-virtual {v4, v2}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 133
    move-result-object v2

    .line 134
    goto :goto_0

    .line 135
    :cond_3
    const/4 v2, 0x0

    .line 136
    :goto_0
    invoke-static {v3, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 139
    move-result v2

    .line 140
    if-nez v2, :cond_2

    .line 142
    goto :goto_2

    .line 143
    :cond_4
    :goto_1
    const/4 p1, 0x1

    .line 144
    return p1

    .line 145
    :cond_5
    :goto_2
    return v0
.end method

.method public final f()Landroidx/navigation/a2;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/p0;->b:Landroidx/navigation/a2;

    .line 3
    return-object v0
.end method

.method public final g()Landroidx/lifecycle/d0$b;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/p0;->d:Landroidx/lifecycle/d0$b;

    .line 3
    return-object v0
.end method

.method public getDefaultViewModelCreationExtras()Lx2/a;
    .locals 4
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/p0;->h:Landroidx/navigation/internal/f;

    .line 3
    invoke-virtual {v0}, Landroidx/navigation/internal/f;->h()Lx2/f;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Landroidx/navigation/p0;->a:Landroidx/navigation/internal/h;

    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v1, :cond_0

    .line 12
    invoke-virtual {v1}, Landroidx/navigation/internal/h;->a()Ljava/lang/Object;

    .line 15
    move-result-object v1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move-object v1, v2

    .line 18
    :goto_0
    instance-of v3, v1, Landroid/app/Application;

    .line 20
    if-eqz v3, :cond_1

    .line 22
    move-object v2, v1

    .line 23
    check-cast v2, Landroid/app/Application;

    .line 25
    :cond_1
    if-eqz v2, :cond_2

    .line 27
    sget-object v1, Landroidx/lifecycle/k2$a;->h:Lx2/a$c;

    .line 29
    invoke-virtual {v0, v1, v2}, Lx2/f;->c(Lx2/a$c;Ljava/lang/Object;)V

    .line 32
    :cond_2
    return-object v0
.end method

.method public getDefaultViewModelProviderFactory()Landroidx/lifecycle/k2$c;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/p0;->h:Landroidx/navigation/internal/f;

    .line 3
    invoke-virtual {v0}, Landroidx/navigation/internal/f;->i()Landroidx/lifecycle/k2$c;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getLifecycle()Landroidx/lifecycle/d0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/p0;->h:Landroidx/navigation/internal/f;

    .line 3
    invoke-virtual {v0}, Landroidx/navigation/internal/f;->o()Landroidx/lifecycle/q0;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getSavedStateRegistry()Landroidx/savedstate/j;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/p0;->h:Landroidx/navigation/internal/f;

    .line 3
    invoke-virtual {v0}, Landroidx/navigation/internal/f;->t()Landroidx/savedstate/j;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getViewModelStore()Landroidx/lifecycle/n2;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/p0;->h:Landroidx/navigation/internal/f;

    .line 3
    invoke-virtual {v0}, Landroidx/navigation/internal/f;->w()Landroidx/lifecycle/n2;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final h()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/p0;->f:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public hashCode()I
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/p0;->f:Ljava/lang/String;

    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 9
    iget-object v1, p0, Landroidx/navigation/p0;->b:Landroidx/navigation/a2;

    .line 11
    invoke-virtual {v1}, Landroidx/navigation/a2;->hashCode()I

    .line 14
    move-result v1

    .line 15
    add-int/2addr v1, v0

    .line 16
    iget-object v0, p0, Landroidx/navigation/p0;->c:Landroid/os/Bundle;

    .line 18
    if-eqz v0, :cond_1

    .line 20
    invoke-virtual {v0}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 23
    move-result-object v0

    .line 24
    if-eqz v0, :cond_1

    .line 26
    check-cast v0, Ljava/lang/Iterable;

    .line 28
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 31
    move-result-object v0

    .line 32
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_1

    .line 38
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 41
    move-result-object v2

    .line 42
    check-cast v2, Ljava/lang/String;

    .line 44
    mul-int/lit8 v1, v1, 0x1f

    .line 46
    iget-object v3, p0, Landroidx/navigation/p0;->c:Landroid/os/Bundle;

    .line 48
    invoke-virtual {v3, v2}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 51
    move-result-object v2

    .line 52
    if-eqz v2, :cond_0

    .line 54
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 57
    move-result v2

    .line 58
    goto :goto_1

    .line 59
    :cond_0
    const/4 v2, 0x0

    .line 60
    :goto_1
    add-int/2addr v1, v2

    .line 61
    goto :goto_0

    .line 62
    :cond_1
    mul-int/lit8 v1, v1, 0x1f

    .line 64
    iget-object v0, p0, Landroidx/navigation/p0;->h:Landroidx/navigation/internal/f;

    .line 66
    invoke-virtual {v0}, Landroidx/navigation/internal/f;->o()Landroidx/lifecycle/q0;

    .line 69
    move-result-object v0

    .line 70
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 73
    move-result v0

    .line 74
    add-int/2addr v0, v1

    .line 75
    mul-int/lit8 v0, v0, 0x1f

    .line 77
    iget-object v1, p0, Landroidx/navigation/p0;->h:Landroidx/navigation/internal/f;

    .line 79
    invoke-virtual {v1}, Landroidx/navigation/internal/f;->t()Landroidx/savedstate/j;

    .line 82
    move-result-object v1

    .line 83
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 86
    move-result v1

    .line 87
    add-int/2addr v1, v0

    .line 88
    return v1
.end method

.method public final i()Landroid/os/Bundle;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/p0;->c:Landroid/os/Bundle;

    .line 3
    return-object v0
.end method

.method public final k()Landroidx/lifecycle/d0$b;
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
    iget-object v0, p0, Landroidx/navigation/p0;->h:Landroidx/navigation/internal/f;

    .line 3
    invoke-virtual {v0}, Landroidx/navigation/internal/f;->p()Landroidx/lifecycle/d0$b;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final l()Landroid/os/Bundle;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/p0;->g:Landroid/os/Bundle;

    .line 3
    return-object v0
.end method

.method public final m()Landroidx/lifecycle/m1;
    .locals 1
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/p0;->i:Lkotlin/Lazy;

    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/lifecycle/m1;

    .line 9
    return-object v0
.end method

.method public final p()Landroidx/navigation/l3;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/p0;->e:Landroidx/navigation/l3;

    .line 3
    return-object v0
.end method

.method public final q(Landroidx/lifecycle/d0$a;)V
    .locals 1
    .param p1    # Landroidx/lifecycle/d0$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "event"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/navigation/p0;->h:Landroidx/navigation/internal/f;

    .line 8
    invoke-virtual {v0, p1}, Landroidx/navigation/internal/f;->y(Landroidx/lifecycle/d0$a;)V

    .line 11
    return-void
.end method

.method public final r(Landroid/os/Bundle;)V
    .locals 1
    .param p1    # Landroid/os/Bundle;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "outBundle"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/navigation/p0;->h:Landroidx/navigation/internal/f;

    .line 8
    invoke-virtual {v0, p1}, Landroidx/navigation/internal/f;->B(Landroid/os/Bundle;)V

    .line 11
    return-void
.end method

.method public final t(Landroidx/navigation/a2;)V
    .locals 1
    .param p1    # Landroidx/navigation/a2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "<set-?>"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iput-object p1, p0, Landroidx/navigation/p0;->b:Landroidx/navigation/a2;

    .line 8
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/p0;->h:Landroidx/navigation/internal/f;

    .line 3
    invoke-virtual {v0}, Landroidx/navigation/internal/f;->toString()Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final u(Landroidx/lifecycle/d0$b;)V
    .locals 1
    .param p1    # Landroidx/lifecycle/d0$b;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "<set-?>"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iput-object p1, p0, Landroidx/navigation/p0;->d:Landroidx/lifecycle/d0$b;

    .line 8
    return-void
.end method

.method public final v(Landroidx/lifecycle/d0$b;)V
    .locals 1
    .param p1    # Landroidx/lifecycle/d0$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "value"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/navigation/p0;->h:Landroidx/navigation/internal/f;

    .line 8
    invoke-virtual {v0, p1}, Landroidx/navigation/internal/f;->E(Landroidx/lifecycle/d0$b;)V

    .line 11
    return-void
.end method

.method public final w()V
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/p0;->h:Landroidx/navigation/internal/f;

    .line 3
    invoke-virtual {v0}, Landroidx/navigation/internal/f;->G()V

    .line 6
    return-void
.end method

.class public final Landroidx/navigation/t1;
.super Ljava/lang/Object;
.source "NavDeepLinkBuilder.android.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/navigation/t1$a;,
        Landroidx/navigation/t1$b;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nNavDeepLinkBuilder.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavDeepLinkBuilder.android.kt\nandroidx/navigation/NavDeepLinkBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n*L\n1#1,394:1\n1#2:395\n90#3:396\n90#3:397\n*S KotlinDebug\n*F\n+ 1 NavDeepLinkBuilder.android.kt\nandroidx/navigation/NavDeepLinkBuilder\n*L\n338#1:396\n342#1:397\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u00002\u00020\u0001:\u000269B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005B\u0011\u0008\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0004\u0010\u0008J\u001b\u0010\u000c\u001a\u0004\u0018\u00010\u000b2\u0008\u0008\u0001\u0010\n\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\u00002\u0010\u0010\u0014\u001a\u000c\u0012\u0008\u0008\u0001\u0012\u0004\u0018\u00010\u00130\u0012\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0017\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00002\u0008\u0008\u0001\u0010\u001b\u001a\u00020\t\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u001e\u00a2\u0006\u0004\u0008 \u0010!J+\u0010%\u001a\u00020\u00002\u0008\u0008\u0001\u0010\n\u001a\u00020\t2\u0010\u0008\u0002\u0010$\u001a\n\u0018\u00010\"j\u0004\u0018\u0001`#H\u0007\u00a2\u0006\u0004\u0008%\u0010&J)\u0010)\u001a\u00020\u00002\u0006\u0010(\u001a\u00020\'2\u0010\u0008\u0002\u0010$\u001a\n\u0018\u00010\"j\u0004\u0018\u0001`#H\u0007\u00a2\u0006\u0004\u0008)\u0010*J+\u0010+\u001a\u00020\u00002\u0008\u0008\u0001\u0010\n\u001a\u00020\t2\u0010\u0008\u0002\u0010$\u001a\n\u0018\u00010\"j\u0004\u0018\u0001`#H\u0007\u00a2\u0006\u0004\u0008+\u0010&J)\u0010-\u001a\u00020\u00002\u0006\u0010,\u001a\u00020\'2\u0010\u0008\u0002\u0010$\u001a\n\u0018\u00010\"j\u0004\u0018\u0001`#H\u0007\u00a2\u0006\u0004\u0008-\u0010*J\u001d\u0010.\u001a\u00020\u00002\u000e\u0010$\u001a\n\u0018\u00010\"j\u0004\u0018\u0001`#\u00a2\u0006\u0004\u0008.\u0010/J\r\u00101\u001a\u000200\u00a2\u0006\u0004\u00081\u00102J\r\u00104\u001a\u000203\u00a2\u0006\u0004\u00084\u00105R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00086\u00107R\u001a\u0010=\u001a\u0002088\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u00089\u0010:\u001a\u0004\u0008;\u0010<R\u0016\u0010@\u001a\u0004\u0018\u00010\u00138\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008>\u0010?R\u0014\u0010D\u001a\u00020A8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008B\u0010CR\u0018\u0010G\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008E\u0010FR\u001a\u0010K\u001a\u0008\u0012\u0004\u0012\u00020I0H8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008+\u0010JR\u001e\u0010N\u001a\n\u0018\u00010\"j\u0004\u0018\u0001`#8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008L\u0010M\u00a8\u0006O"
    }
    d2 = {
        "Landroidx/navigation/t1;",
        "",
        "Landroid/content/Context;",
        "context",
        "<init>",
        "(Landroid/content/Context;)V",
        "Landroidx/navigation/y0;",
        "navController",
        "(Landroidx/navigation/y0;)V",
        "",
        "destId",
        "Landroidx/navigation/a2;",
        "n",
        "(I)Landroidx/navigation/a2;",
        "",
        "A",
        "()V",
        "m",
        "Ljava/lang/Class;",
        "Landroid/app/Activity;",
        "activityClass",
        "r",
        "(Ljava/lang/Class;)Landroidx/navigation/t1;",
        "Landroid/content/ComponentName;",
        "componentName",
        "q",
        "(Landroid/content/ComponentName;)Landroidx/navigation/t1;",
        "navGraphId",
        "y",
        "(I)Landroidx/navigation/t1;",
        "Landroidx/navigation/g2;",
        "navGraph",
        "z",
        "(Landroidx/navigation/g2;)Landroidx/navigation/t1;",
        "Landroid/os/Bundle;",
        "Landroidx/savedstate/SavedState;",
        "args",
        "t",
        "(ILandroid/os/Bundle;)Landroidx/navigation/t1;",
        "",
        "destRoute",
        "v",
        "(Ljava/lang/String;Landroid/os/Bundle;)Landroidx/navigation/t1;",
        "f",
        "route",
        "h",
        "p",
        "(Landroid/os/Bundle;)Landroidx/navigation/t1;",
        "Landroidx/core/app/q0;",
        "l",
        "()Landroidx/core/app/q0;",
        "Landroid/app/PendingIntent;",
        "k",
        "()Landroid/app/PendingIntent;",
        "a",
        "Landroid/content/Context;",
        "Landroidx/navigation/internal/h;",
        "b",
        "Landroidx/navigation/internal/h;",
        "o",
        "()Landroidx/navigation/internal/h;",
        "navContext",
        "c",
        "Landroid/app/Activity;",
        "activity",
        "Landroid/content/Intent;",
        "d",
        "Landroid/content/Intent;",
        "intent",
        "e",
        "Landroidx/navigation/g2;",
        "graph",
        "",
        "Landroidx/navigation/t1$a;",
        "Ljava/util/List;",
        "destinations",
        "g",
        "Landroid/os/Bundle;",
        "globalArgs",
        "navigation-runtime_release"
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
        "SMAP\nNavDeepLinkBuilder.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavDeepLinkBuilder.android.kt\nandroidx/navigation/NavDeepLinkBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n*L\n1#1,394:1\n1#2:395\n90#3:396\n90#3:397\n*S KotlinDebug\n*F\n+ 1 NavDeepLinkBuilder.android.kt\nandroidx/navigation/NavDeepLinkBuilder\n*L\n338#1:396\n342#1:397\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Landroid/content/Context;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/navigation/internal/h;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroid/app/Activity;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final d:Landroid/content/Intent;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private e:Landroidx/navigation/g2;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final f:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/navigation/t1$a;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private g:Landroid/os/Bundle;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/navigation/t1;->a:Landroid/content/Context;

    .line 2
    new-instance v0, Landroidx/navigation/internal/h;

    invoke-direct {v0, p1}, Landroidx/navigation/internal/h;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Landroidx/navigation/t1;->b:Landroidx/navigation/internal/h;

    .line 3
    new-instance v0, Landroidx/navigation/r1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1, v0}, Lkotlin/sequences/SequencesKt;->t(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;

    move-result-object v0

    new-instance v1, Landroidx/navigation/s1;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-static {v0, v1}, Lkotlin/sequences/SequencesKt;->S1(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;

    move-result-object v0

    .line 5
    invoke-static {v0}, Lkotlin/sequences/SequencesKt;->i1(Lkotlin/sequences/Sequence;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/Activity;

    iput-object v0, p0, Landroidx/navigation/t1;->c:Landroid/app/Activity;

    if-eqz v0, :cond_0

    .line 6
    new-instance v1, Landroid/content/Intent;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-direct {v1, p1, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/content/pm/PackageManager;->getLaunchIntentForPackage(Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v1

    if-nez v1, :cond_1

    .line 8
    new-instance v1, Landroid/content/Intent;

    invoke-direct {v1}, Landroid/content/Intent;-><init>()V

    :cond_1
    :goto_0
    const p1, 0x10008000

    .line 9
    invoke-virtual {v1, p1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    iput-object v1, p0, Landroidx/navigation/t1;->d:Landroid/content/Intent;

    .line 10
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Landroidx/navigation/t1;->f:Ljava/util/List;

    return-void
.end method

.method public constructor <init>(Landroidx/navigation/y0;)V
    .locals 1
    .param p1    # Landroidx/navigation/y0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    const-string v0, "navController"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-virtual {p1}, Landroidx/navigation/y0;->F()Landroid/content/Context;

    move-result-object v0

    invoke-direct {p0, v0}, Landroidx/navigation/t1;-><init>(Landroid/content/Context;)V

    .line 12
    invoke-virtual {p1}, Landroidx/navigation/y0;->M()Landroidx/navigation/g2;

    move-result-object p1

    iput-object p1, p0, Landroidx/navigation/t1;->e:Landroidx/navigation/g2;

    return-void
.end method

.method private final A()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/t1;->f:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Landroidx/navigation/t1$a;

    .line 19
    invoke-virtual {v1}, Landroidx/navigation/t1$a;->b()I

    .line 22
    move-result v1

    .line 23
    invoke-direct {p0, v1}, Landroidx/navigation/t1;->n(I)Landroidx/navigation/a2;

    .line 26
    move-result-object v2

    .line 27
    if-eqz v2, :cond_0

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    sget-object v0, Landroidx/navigation/a2;->f:Landroidx/navigation/a2$b;

    .line 32
    iget-object v2, p0, Landroidx/navigation/t1;->b:Landroidx/navigation/internal/h;

    .line 34
    invoke-virtual {v0, v2, v1}, Landroidx/navigation/a2$b;->d(Landroidx/navigation/internal/h;I)Ljava/lang/String;

    .line 37
    move-result-object v0

    .line 38
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 40
    const-string v2, "Navigation destination "

    .line 42
    const-string v3, " cannot be found in the navigation graph "

    .line 44
    invoke-static {v2, v0, v3}, Landroidx/appcompat/view/g;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    move-result-object v0

    .line 48
    iget-object v2, p0, Landroidx/navigation/t1;->e:Landroidx/navigation/g2;

    .line 50
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 53
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    move-result-object v0

    .line 57
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 60
    throw v1

    .line 61
    :cond_1
    return-void
.end method

.method public static synthetic a(Landroid/content/Context;)Landroid/app/Activity;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/navigation/t1;->d(Landroid/content/Context;)Landroid/app/Activity;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Landroid/content/Context;)Landroid/content/Context;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/navigation/t1;->c(Landroid/content/Context;)Landroid/content/Context;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final c(Landroid/content/Context;)Landroid/content/Context;
    .locals 2

    .prologue
    .line 1
    const-string v0, "it"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    instance-of v0, p0, Landroid/content/ContextWrapper;

    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    check-cast p0, Landroid/content/ContextWrapper;

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move-object p0, v1

    .line 15
    :goto_0
    if-eqz p0, :cond_1

    .line 17
    invoke-virtual {p0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :cond_1
    return-object v1
.end method

.method private static final d(Landroid/content/Context;)Landroid/app/Activity;
    .locals 1

    .prologue
    .line 1
    const-string v0, "it"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    instance-of v0, p0, Landroid/app/Activity;

    .line 8
    if-eqz v0, :cond_0

    .line 10
    check-cast p0, Landroid/app/Activity;

    .line 12
    return-object p0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    return-object p0
.end method

.method public static synthetic i(Landroidx/navigation/t1;ILandroid/os/Bundle;ILjava/lang/Object;)Landroidx/navigation/t1;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 3
    if-eqz p3, :cond_0

    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2}, Landroidx/navigation/t1;->f(ILandroid/os/Bundle;)Landroidx/navigation/t1;

    .line 9
    return-object p0
.end method

.method public static synthetic j(Landroidx/navigation/t1;Ljava/lang/String;Landroid/os/Bundle;ILjava/lang/Object;)Landroidx/navigation/t1;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 3
    if-eqz p3, :cond_0

    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2}, Landroidx/navigation/t1;->h(Ljava/lang/String;Landroid/os/Bundle;)Landroidx/navigation/t1;

    .line 9
    return-object p0
.end method

.method private final m()V
    .locals 9

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    new-instance v1, Ljava/util/ArrayList;

    .line 8
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 11
    iget-object v2, p0, Landroidx/navigation/t1;->f:Ljava/util/List;

    .line 13
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 16
    move-result-object v2

    .line 17
    const/4 v3, 0x0

    .line 18
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    move-result v4

    .line 22
    if-eqz v4, :cond_2

    .line 24
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    move-result-object v4

    .line 28
    check-cast v4, Landroidx/navigation/t1$a;

    .line 30
    invoke-virtual {v4}, Landroidx/navigation/t1$a;->b()I

    .line 33
    move-result v5

    .line 34
    invoke-virtual {v4}, Landroidx/navigation/t1$a;->a()Landroid/os/Bundle;

    .line 37
    move-result-object v4

    .line 38
    invoke-direct {p0, v5}, Landroidx/navigation/t1;->n(I)Landroidx/navigation/a2;

    .line 41
    move-result-object v6

    .line 42
    if-eqz v6, :cond_1

    .line 44
    invoke-virtual {v6, v3}, Landroidx/navigation/a2;->m(Landroidx/navigation/a2;)[I

    .line 47
    move-result-object v3

    .line 48
    array-length v5, v3

    .line 49
    const/4 v7, 0x0

    .line 50
    :goto_1
    if-ge v7, v5, :cond_0

    .line 52
    aget v8, v3, v7

    .line 54
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 57
    move-result-object v8

    .line 58
    invoke-interface {v0, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 61
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 64
    add-int/lit8 v7, v7, 0x1

    .line 66
    goto :goto_1

    .line 67
    :cond_0
    move-object v3, v6

    .line 68
    goto :goto_0

    .line 69
    :cond_1
    sget-object v0, Landroidx/navigation/a2;->f:Landroidx/navigation/a2$b;

    .line 71
    iget-object v1, p0, Landroidx/navigation/t1;->b:Landroidx/navigation/internal/h;

    .line 73
    invoke-virtual {v0, v1, v5}, Landroidx/navigation/a2$b;->d(Landroidx/navigation/internal/h;I)Ljava/lang/String;

    .line 76
    move-result-object v0

    .line 77
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 79
    const-string v2, "Navigation destination "

    .line 81
    const-string v3, " cannot be found in the navigation graph "

    .line 83
    invoke-static {v2, v0, v3}, Landroidx/appcompat/view/g;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    move-result-object v0

    .line 87
    iget-object v2, p0, Landroidx/navigation/t1;->e:Landroidx/navigation/g2;

    .line 89
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 92
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 95
    move-result-object v0

    .line 96
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 99
    throw v1

    .line 100
    :cond_2
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->Z5(Ljava/util/Collection;)[I

    .line 103
    move-result-object v0

    .line 104
    iget-object v2, p0, Landroidx/navigation/t1;->d:Landroid/content/Intent;

    .line 106
    const-string v3, "android-support-nav:controller:deepLinkIds"

    .line 108
    invoke-virtual {v2, v3, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;[I)Landroid/content/Intent;

    .line 111
    iget-object v0, p0, Landroidx/navigation/t1;->d:Landroid/content/Intent;

    .line 113
    const-string v2, "android-support-nav:controller:deepLinkArgs"

    .line 115
    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putParcelableArrayListExtra(Ljava/lang/String;Ljava/util/ArrayList;)Landroid/content/Intent;

    .line 118
    return-void
.end method

.method private final n(I)Landroidx/navigation/a2;
    .locals 4
    .param p1    # I
        .annotation build Landroidx/annotation/d0;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Lkotlin/collections/ArrayDeque;

    .line 3
    invoke-direct {v0}, Lkotlin/collections/ArrayDeque;-><init>()V

    .line 6
    iget-object v1, p0, Landroidx/navigation/t1;->e:Landroidx/navigation/g2;

    .line 8
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 11
    invoke-virtual {v0, v1}, Lkotlin/collections/ArrayDeque;->addLast(Ljava/lang/Object;)V

    .line 14
    :cond_0
    invoke-virtual {v0}, Lkotlin/collections/ArrayDeque;->isEmpty()Z

    .line 17
    move-result v1

    .line 18
    if-nez v1, :cond_2

    .line 20
    invoke-virtual {v0}, Lkotlin/collections/ArrayDeque;->removeFirst()Ljava/lang/Object;

    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Landroidx/navigation/a2;

    .line 26
    invoke-virtual {v1}, Landroidx/navigation/a2;->E()I

    .line 29
    move-result v2

    .line 30
    if-ne v2, p1, :cond_1

    .line 32
    return-object v1

    .line 33
    :cond_1
    instance-of v2, v1, Landroidx/navigation/g2;

    .line 35
    if-eqz v2, :cond_0

    .line 37
    check-cast v1, Landroidx/navigation/g2;

    .line 39
    invoke-virtual {v1}, Landroidx/navigation/g2;->iterator()Ljava/util/Iterator;

    .line 42
    move-result-object v1

    .line 43
    :goto_0
    move-object v2, v1

    .line 44
    check-cast v2, Landroidx/navigation/internal/f0$a;

    .line 46
    invoke-virtual {v2}, Landroidx/navigation/internal/f0$a;->hasNext()Z

    .line 49
    move-result v3

    .line 50
    if-eqz v3, :cond_0

    .line 52
    invoke-virtual {v2}, Landroidx/navigation/internal/f0$a;->a()Landroidx/navigation/a2;

    .line 55
    move-result-object v2

    .line 56
    invoke-virtual {v0, v2}, Lkotlin/collections/ArrayDeque;->addLast(Ljava/lang/Object;)V

    .line 59
    goto :goto_0

    .line 60
    :cond_2
    const/4 p1, 0x0

    .line 61
    return-object p1
.end method

.method public static synthetic w(Landroidx/navigation/t1;ILandroid/os/Bundle;ILjava/lang/Object;)Landroidx/navigation/t1;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 3
    if-eqz p3, :cond_0

    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2}, Landroidx/navigation/t1;->t(ILandroid/os/Bundle;)Landroidx/navigation/t1;

    .line 9
    return-object p0
.end method

.method public static synthetic x(Landroidx/navigation/t1;Ljava/lang/String;Landroid/os/Bundle;ILjava/lang/Object;)Landroidx/navigation/t1;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 3
    if-eqz p3, :cond_0

    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2}, Landroidx/navigation/t1;->v(Ljava/lang/String;Landroid/os/Bundle;)Landroidx/navigation/t1;

    .line 9
    return-object p0
.end method


# virtual methods
.method public final e(I)Landroidx/navigation/t1;
    .locals 2
    .param p1    # I
        .annotation build Landroidx/annotation/d0;
        .end annotation
    .end param
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x2

    .line 3
    invoke-static {p0, p1, v0, v1, v0}, Landroidx/navigation/t1;->i(Landroidx/navigation/t1;ILandroid/os/Bundle;ILjava/lang/Object;)Landroidx/navigation/t1;

    .line 6
    return-object p0
.end method

.method public final f(ILandroid/os/Bundle;)Landroidx/navigation/t1;
    .locals 2
    .param p1    # I
        .annotation build Landroidx/annotation/d0;
        .end annotation
    .end param
    .param p2    # Landroid/os/Bundle;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/t1;->f:Ljava/util/List;

    .line 3
    new-instance v1, Landroidx/navigation/t1$a;

    .line 5
    invoke-direct {v1, p1, p2}, Landroidx/navigation/t1$a;-><init>(ILandroid/os/Bundle;)V

    .line 8
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 11
    iget-object p1, p0, Landroidx/navigation/t1;->e:Landroidx/navigation/g2;

    .line 13
    if-eqz p1, :cond_0

    .line 15
    invoke-direct {p0}, Landroidx/navigation/t1;->A()V

    .line 18
    :cond_0
    return-object p0
.end method

.method public final g(Ljava/lang/String;)Landroidx/navigation/t1;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "route"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, p1, v0}, Landroidx/navigation/t1;->h(Ljava/lang/String;Landroid/os/Bundle;)Landroidx/navigation/t1;

    .line 10
    return-object p0
.end method

.method public final h(Ljava/lang/String;Landroid/os/Bundle;)Landroidx/navigation/t1;
    .locals 3
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroid/os/Bundle;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "route"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/navigation/t1;->f:Ljava/util/List;

    .line 8
    new-instance v1, Landroidx/navigation/t1$a;

    .line 10
    sget-object v2, Landroidx/navigation/a2;->f:Landroidx/navigation/a2$b;

    .line 12
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    const-string v2, "android-app://androidx.navigation/"

    .line 17
    invoke-virtual {v2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 24
    move-result p1

    .line 25
    invoke-direct {v1, p1, p2}, Landroidx/navigation/t1$a;-><init>(ILandroid/os/Bundle;)V

    .line 28
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 31
    iget-object p1, p0, Landroidx/navigation/t1;->e:Landroidx/navigation/g2;

    .line 33
    if-eqz p1, :cond_0

    .line 35
    invoke-direct {p0}, Landroidx/navigation/t1;->A()V

    .line 38
    :cond_0
    return-object p0
.end method

.method public final k()Landroid/app/PendingIntent;
    .locals 5
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/t1;->g:Landroid/os/Bundle;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {v0}, Landroidx/savedstate/f;->e(Landroid/os/Bundle;)I

    .line 8
    move-result v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    iget-object v1, p0, Landroidx/navigation/t1;->f:Ljava/util/List;

    .line 13
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 16
    move-result-object v1

    .line 17
    :cond_1
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    move-result v2

    .line 21
    const/4 v3, 0x0

    .line 22
    if-eqz v2, :cond_3

    .line 24
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    move-result-object v2

    .line 28
    check-cast v2, Landroidx/navigation/t1$a;

    .line 30
    invoke-virtual {v2}, Landroidx/navigation/t1$a;->b()I

    .line 33
    move-result v4

    .line 34
    mul-int/lit8 v0, v0, 0x1f

    .line 36
    add-int/2addr v0, v4

    .line 37
    invoke-virtual {v2}, Landroidx/navigation/t1$a;->a()Landroid/os/Bundle;

    .line 40
    move-result-object v2

    .line 41
    if-eqz v2, :cond_2

    .line 43
    invoke-static {v2}, Landroidx/savedstate/f;->e(Landroid/os/Bundle;)I

    .line 46
    move-result v2

    .line 47
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 50
    move-result-object v3

    .line 51
    :cond_2
    if-eqz v3, :cond_1

    .line 53
    mul-int/lit8 v0, v0, 0x1f

    .line 55
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 58
    move-result v2

    .line 59
    add-int/2addr v0, v2

    .line 60
    goto :goto_1

    .line 61
    :cond_3
    invoke-virtual {p0}, Landroidx/navigation/t1;->l()Landroidx/core/app/q0;

    .line 64
    move-result-object v1

    .line 65
    const/high16 v2, 0xc000000

    .line 67
    invoke-virtual {v1, v0, v2, v3}, Landroidx/core/app/q0;->t(IILandroid/os/Bundle;)Landroid/app/PendingIntent;

    .line 70
    move-result-object v0

    .line 71
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 74
    return-object v0
.end method

.method public final l()Landroidx/core/app/q0;
    .locals 6
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/t1;->e:Landroidx/navigation/g2;

    .line 3
    if-eqz v0, :cond_3

    .line 5
    iget-object v0, p0, Landroidx/navigation/t1;->f:Ljava/util/List;

    .line 7
    check-cast v0, Ljava/util/Collection;

    .line 9
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_2

    .line 15
    invoke-direct {p0}, Landroidx/navigation/t1;->m()V

    .line 18
    iget-object v0, p0, Landroidx/navigation/t1;->a:Landroid/content/Context;

    .line 20
    invoke-static {v0}, Landroidx/core/app/q0;->j(Landroid/content/Context;)Landroidx/core/app/q0;

    .line 23
    move-result-object v0

    .line 24
    new-instance v1, Landroid/content/Intent;

    .line 26
    iget-object v2, p0, Landroidx/navigation/t1;->d:Landroid/content/Intent;

    .line 28
    invoke-direct {v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Intent;)V

    .line 31
    invoke-virtual {v0, v1}, Landroidx/core/app/q0;->c(Landroid/content/Intent;)Landroidx/core/app/q0;

    .line 34
    invoke-virtual {v0}, Landroidx/core/app/q0;->o()I

    .line 37
    move-result v1

    .line 38
    const/4 v2, 0x0

    .line 39
    :goto_0
    if-ge v2, v1, :cond_1

    .line 41
    invoke-virtual {v0, v2}, Landroidx/core/app/q0;->l(I)Landroid/content/Intent;

    .line 44
    move-result-object v3

    .line 45
    if-eqz v3, :cond_0

    .line 47
    const-string v4, "android-support-nav:controller:deepLinkIntent"

    .line 49
    iget-object v5, p0, Landroidx/navigation/t1;->d:Landroid/content/Intent;

    .line 51
    invoke-virtual {v3, v4, v5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 54
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 56
    goto :goto_0

    .line 57
    :cond_1
    return-object v0

    .line 58
    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 60
    const-string v1, "You must call setDestination() or addDestination() before constructing the deep link"

    .line 62
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 65
    throw v0

    .line 66
    :cond_3
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 68
    const-string v1, "You must call setGraph() before constructing the deep link"

    .line 70
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 73
    throw v0
.end method

.method public final o()Landroidx/navigation/internal/h;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/t1;->b:Landroidx/navigation/internal/h;

    .line 3
    return-object v0
.end method

.method public final p(Landroid/os/Bundle;)Landroidx/navigation/t1;
    .locals 2
    .param p1    # Landroid/os/Bundle;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/navigation/t1;->g:Landroid/os/Bundle;

    .line 3
    iget-object v0, p0, Landroidx/navigation/t1;->d:Landroid/content/Intent;

    .line 5
    const-string v1, "android-support-nav:controller:deepLinkExtras"

    .line 7
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Bundle;)Landroid/content/Intent;

    .line 10
    return-object p0
.end method

.method public final q(Landroid/content/ComponentName;)Landroidx/navigation/t1;
    .locals 1
    .param p1    # Landroid/content/ComponentName;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "componentName"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/navigation/t1;->d:Landroid/content/Intent;

    .line 8
    invoke-virtual {v0, p1}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 11
    return-object p0
.end method

.method public final r(Ljava/lang/Class;)Landroidx/navigation/t1;
    .locals 2
    .param p1    # Ljava/lang/Class;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Landroid/app/Activity;",
            ">;)",
            "Landroidx/navigation/t1;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "activityClass"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Landroid/content/ComponentName;

    .line 8
    iget-object v1, p0, Landroidx/navigation/t1;->a:Landroid/content/Context;

    .line 10
    invoke-direct {v0, v1, p1}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 13
    invoke-virtual {p0, v0}, Landroidx/navigation/t1;->q(Landroid/content/ComponentName;)Landroidx/navigation/t1;

    .line 16
    return-object p0
.end method

.method public final s(I)Landroidx/navigation/t1;
    .locals 2
    .param p1    # I
        .annotation build Landroidx/annotation/d0;
        .end annotation
    .end param
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x2

    .line 3
    invoke-static {p0, p1, v0, v1, v0}, Landroidx/navigation/t1;->w(Landroidx/navigation/t1;ILandroid/os/Bundle;ILjava/lang/Object;)Landroidx/navigation/t1;

    .line 6
    return-object p0
.end method

.method public final t(ILandroid/os/Bundle;)Landroidx/navigation/t1;
    .locals 2
    .param p1    # I
        .annotation build Landroidx/annotation/d0;
        .end annotation
    .end param
    .param p2    # Landroid/os/Bundle;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/t1;->f:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 6
    iget-object v0, p0, Landroidx/navigation/t1;->f:Ljava/util/List;

    .line 8
    new-instance v1, Landroidx/navigation/t1$a;

    .line 10
    invoke-direct {v1, p1, p2}, Landroidx/navigation/t1$a;-><init>(ILandroid/os/Bundle;)V

    .line 13
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 16
    iget-object p1, p0, Landroidx/navigation/t1;->e:Landroidx/navigation/g2;

    .line 18
    if-eqz p1, :cond_0

    .line 20
    invoke-direct {p0}, Landroidx/navigation/t1;->A()V

    .line 23
    :cond_0
    return-object p0
.end method

.method public final u(Ljava/lang/String;)Landroidx/navigation/t1;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "destRoute"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, p1, v0}, Landroidx/navigation/t1;->v(Ljava/lang/String;Landroid/os/Bundle;)Landroidx/navigation/t1;

    .line 10
    return-object p0
.end method

.method public final v(Ljava/lang/String;Landroid/os/Bundle;)Landroidx/navigation/t1;
    .locals 3
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroid/os/Bundle;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "destRoute"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/navigation/t1;->f:Ljava/util/List;

    .line 8
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 11
    iget-object v0, p0, Landroidx/navigation/t1;->f:Ljava/util/List;

    .line 13
    new-instance v1, Landroidx/navigation/t1$a;

    .line 15
    sget-object v2, Landroidx/navigation/a2;->f:Landroidx/navigation/a2$b;

    .line 17
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    const-string v2, "android-app://androidx.navigation/"

    .line 22
    invoke-virtual {v2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 29
    move-result p1

    .line 30
    invoke-direct {v1, p1, p2}, Landroidx/navigation/t1$a;-><init>(ILandroid/os/Bundle;)V

    .line 33
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 36
    iget-object p1, p0, Landroidx/navigation/t1;->e:Landroidx/navigation/g2;

    .line 38
    if-eqz p1, :cond_0

    .line 40
    invoke-direct {p0}, Landroidx/navigation/t1;->A()V

    .line 43
    :cond_0
    return-object p0
.end method

.method public final y(I)Landroidx/navigation/t1;
    .locals 3
    .param p1    # I
        .annotation build Landroidx/annotation/n0;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/navigation/x2;

    .line 3
    iget-object v1, p0, Landroidx/navigation/t1;->a:Landroid/content/Context;

    .line 5
    new-instance v2, Landroidx/navigation/t1$b;

    .line 7
    invoke-direct {v2}, Landroidx/navigation/t1$b;-><init>()V

    .line 10
    invoke-direct {v0, v1, v2}, Landroidx/navigation/x2;-><init>(Landroid/content/Context;Landroidx/navigation/u3;)V

    .line 13
    invoke-virtual {v0, p1}, Landroidx/navigation/x2;->b(I)Landroidx/navigation/g2;

    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p0, p1}, Landroidx/navigation/t1;->z(Landroidx/navigation/g2;)Landroidx/navigation/t1;

    .line 20
    return-object p0
.end method

.method public final z(Landroidx/navigation/g2;)Landroidx/navigation/t1;
    .locals 1
    .param p1    # Landroidx/navigation/g2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "navGraph"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iput-object p1, p0, Landroidx/navigation/t1;->e:Landroidx/navigation/g2;

    .line 8
    invoke-direct {p0}, Landroidx/navigation/t1;->A()V

    .line 11
    return-object p0
.end method

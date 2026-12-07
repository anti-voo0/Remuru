.class public final Landroidx/navigation/internal/f;
.super Ljava/lang/Object;
.source "NavBackStackEntryImpl.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/navigation/internal/f$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nNavBackStackEntryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavBackStackEntryImpl.kt\nandroidx/navigation/internal/NavBackStackEntryImpl\n+ 2 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 7 InitializerViewModelFactory.kt\nandroidx/lifecycle/viewmodel/InitializerViewModelFactoryKt\n*L\n1#1,166:1\n27#2:167\n46#2:168\n32#2,4:169\n31#2,7:179\n126#3:173\n153#3,3:174\n37#4,2:177\n1#5:186\n1#5:188\n106#6:187\n32#7:189\n69#7,2:190\n*S KotlinDebug\n*F\n+ 1 NavBackStackEntryImpl.kt\nandroidx/navigation/internal/NavBackStackEntryImpl\n*L\n62#1:167\n62#1:168\n62#1:169,4\n62#1:179,7\n62#1:173\n62#1:174,3\n62#1:177,2\n62#1:186\n62#1:187\n161#1:189\n161#1:190,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0000\u0018\u00002\u00020\u0001:\u0001\u0015B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0000\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0008H\u0000\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u001b\u0010\u0010\u001a\u00020\u00082\n\u0010\u000f\u001a\u00060\rj\u0002`\u000eH\u0001\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0015\u0010\u0016\u001a\u0004\u0008\u0017\u0010\u0018R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u00198\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u001a\u0010\u001b\u001a\u0004\u0008\u001c\u0010\u001dR\"\u0010&\u001a\u00020\u001f8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008 \u0010!\u001a\u0004\u0008\"\u0010#\"\u0004\u0008$\u0010%R\"\u0010+\u001a\n\u0018\u00010\rj\u0004\u0018\u0001`\u000e8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\'\u0010(\u001a\u0004\u0008)\u0010*R\"\u00103\u001a\u00020,8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008-\u0010.\u001a\u0004\u0008/\u00100\"\u0004\u00081\u00102R\u001c\u00108\u001a\u0004\u0018\u0001048\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u001c\u00105\u001a\u0004\u00086\u00107R\u001a\u0010<\u001a\u00020\u00128\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u00089\u0010:\u001a\u0004\u0008;\u0010\u0014R\"\u0010?\u001a\n\u0018\u00010\rj\u0004\u0018\u0001`\u000e8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008=\u0010(\u001a\u0004\u0008>\u0010*R\u001a\u0010E\u001a\u00020@8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008A\u0010B\u001a\u0004\u0008C\u0010DR\"\u0010L\u001a\u00020F8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008\"\u0010G\u001a\u0004\u0008H\u0010I\"\u0004\u0008J\u0010KR\u001b\u0010P\u001a\u00020M8@X\u0080\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0017\u0010N\u001a\u0004\u00089\u0010OR\u001a\u0010U\u001a\u00020Q8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008/\u0010R\u001a\u0004\u0008S\u0010TR*\u0010Y\u001a\u00020,2\u0006\u0010V\u001a\u00020,8\u0000@@X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008;\u0010.\u001a\u0004\u0008W\u00100\"\u0004\u0008X\u00102R\u001a\u0010]\u001a\u00020Z8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008)\u0010[\u001a\u0004\u0008A\u0010\\R\u001b\u0010_\u001a\u00020Z8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008S\u0010N\u001a\u0004\u0008^\u0010\\R\u001c\u0010`\u001a\n\u0018\u00010\rj\u0004\u0018\u0001`\u000e8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008-\u0010*R\u0014\u0010d\u001a\u00020a8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008b\u0010cR\u0014\u0010h\u001a\u00020e8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008f\u0010gR\u0014\u0010k\u001a\u00020i8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008=\u0010jR\u0014\u0010o\u001a\u00020l8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008m\u0010n\u00a8\u0006p"
    }
    d2 = {
        "Landroidx/navigation/internal/f;",
        "",
        "Landroidx/navigation/p0;",
        "entry",
        "<init>",
        "(Landroidx/navigation/p0;)V",
        "Landroidx/lifecycle/d0$a;",
        "event",
        "",
        "y",
        "(Landroidx/lifecycle/d0$a;)V",
        "G",
        "()V",
        "Landroid/os/Bundle;",
        "Landroidx/savedstate/SavedState;",
        "outBundle",
        "B",
        "(Landroid/os/Bundle;)V",
        "",
        "toString",
        "()Ljava/lang/String;",
        "a",
        "Landroidx/navigation/p0;",
        "k",
        "()Landroidx/navigation/p0;",
        "Landroidx/navigation/internal/h;",
        "b",
        "Landroidx/navigation/internal/h;",
        "f",
        "()Landroidx/navigation/internal/h;",
        "context",
        "Landroidx/navigation/a2;",
        "c",
        "Landroidx/navigation/a2;",
        "j",
        "()Landroidx/navigation/a2;",
        "C",
        "(Landroidx/navigation/a2;)V",
        "destination",
        "d",
        "Landroid/os/Bundle;",
        "n",
        "()Landroid/os/Bundle;",
        "immutableArgs",
        "Landroidx/lifecycle/d0$b;",
        "e",
        "Landroidx/lifecycle/d0$b;",
        "l",
        "()Landroidx/lifecycle/d0$b;",
        "D",
        "(Landroidx/lifecycle/d0$b;)V",
        "hostLifecycleState",
        "Landroidx/navigation/l3;",
        "Landroidx/navigation/l3;",
        "x",
        "()Landroidx/navigation/l3;",
        "viewModelStoreProvider",
        "g",
        "Ljava/lang/String;",
        "m",
        "id",
        "h",
        "r",
        "savedState",
        "Landroidx/savedstate/l;",
        "i",
        "Landroidx/savedstate/l;",
        "v",
        "()Landroidx/savedstate/l;",
        "savedStateRegistryController",
        "",
        "Z",
        "u",
        "()Z",
        "F",
        "(Z)V",
        "savedStateRegistryAttached",
        "Landroidx/lifecycle/u1;",
        "Lkotlin/Lazy;",
        "()Landroidx/lifecycle/u1;",
        "defaultFactory",
        "Landroidx/lifecycle/q0;",
        "Landroidx/lifecycle/q0;",
        "o",
        "()Landroidx/lifecycle/q0;",
        "lifecycle",
        "maxState",
        "p",
        "E",
        "maxLifecycle",
        "Landroidx/lifecycle/k2$c;",
        "Landroidx/lifecycle/k2$c;",
        "()Landroidx/lifecycle/k2$c;",
        "defaultViewModelProviderFactory",
        "q",
        "navResultSavedStateFactory",
        "arguments",
        "Landroidx/lifecycle/m1;",
        "s",
        "()Landroidx/lifecycle/m1;",
        "savedStateHandle",
        "Landroidx/lifecycle/n2;",
        "w",
        "()Landroidx/lifecycle/n2;",
        "viewModelStore",
        "Lx2/f;",
        "()Lx2/f;",
        "defaultViewModelCreationExtras",
        "Landroidx/savedstate/j;",
        "t",
        "()Landroidx/savedstate/j;",
        "savedStateRegistry",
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
        "SMAP\nNavBackStackEntryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavBackStackEntryImpl.kt\nandroidx/navigation/internal/NavBackStackEntryImpl\n+ 2 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 7 InitializerViewModelFactory.kt\nandroidx/lifecycle/viewmodel/InitializerViewModelFactoryKt\n*L\n1#1,166:1\n27#2:167\n46#2:168\n32#2,4:169\n31#2,7:179\n126#3:173\n153#3,3:174\n37#4,2:177\n1#5:186\n1#5:188\n106#6:187\n32#7:189\n69#7,2:190\n*S KotlinDebug\n*F\n+ 1 NavBackStackEntryImpl.kt\nandroidx/navigation/internal/NavBackStackEntryImpl\n*L\n62#1:167\n62#1:168\n62#1:169,4\n62#1:179,7\n62#1:173\n62#1:174,3\n62#1:177,2\n62#1:186\n62#1:187\n161#1:189\n161#1:190,2\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Landroidx/navigation/p0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/navigation/internal/h;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private c:Landroidx/navigation/a2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroid/os/Bundle;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private e:Landroidx/lifecycle/d0$b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:Landroidx/navigation/l3;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final g:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final h:Landroid/os/Bundle;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final i:Landroidx/savedstate/l;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private j:Z

.field private final k:Lkotlin/Lazy;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final l:Landroidx/lifecycle/q0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private m:Landroidx/lifecycle/d0$b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final n:Landroidx/lifecycle/k2$c;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final o:Lkotlin/Lazy;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/navigation/p0;)V
    .locals 1
    .param p1    # Landroidx/navigation/p0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "entry"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object p1, p0, Landroidx/navigation/internal/f;->a:Landroidx/navigation/p0;

    .line 11
    invoke-virtual {p1}, Landroidx/navigation/p0;->d()Landroidx/navigation/internal/h;

    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Landroidx/navigation/internal/f;->b:Landroidx/navigation/internal/h;

    .line 17
    invoke-virtual {p1}, Landroidx/navigation/p0;->f()Landroidx/navigation/a2;

    .line 20
    move-result-object v0

    .line 21
    iput-object v0, p0, Landroidx/navigation/internal/f;->c:Landroidx/navigation/a2;

    .line 23
    invoke-virtual {p1}, Landroidx/navigation/p0;->i()Landroid/os/Bundle;

    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, Landroidx/navigation/internal/f;->d:Landroid/os/Bundle;

    .line 29
    invoke-virtual {p1}, Landroidx/navigation/p0;->g()Landroidx/lifecycle/d0$b;

    .line 32
    move-result-object v0

    .line 33
    iput-object v0, p0, Landroidx/navigation/internal/f;->e:Landroidx/lifecycle/d0$b;

    .line 35
    invoke-virtual {p1}, Landroidx/navigation/p0;->p()Landroidx/navigation/l3;

    .line 38
    move-result-object v0

    .line 39
    iput-object v0, p0, Landroidx/navigation/internal/f;->f:Landroidx/navigation/l3;

    .line 41
    invoke-virtual {p1}, Landroidx/navigation/p0;->h()Ljava/lang/String;

    .line 44
    move-result-object v0

    .line 45
    iput-object v0, p0, Landroidx/navigation/internal/f;->g:Ljava/lang/String;

    .line 47
    invoke-virtual {p1}, Landroidx/navigation/p0;->l()Landroid/os/Bundle;

    .line 50
    move-result-object v0

    .line 51
    iput-object v0, p0, Landroidx/navigation/internal/f;->h:Landroid/os/Bundle;

    .line 53
    sget-object v0, Landroidx/savedstate/l;->c:Landroidx/savedstate/l$a;

    .line 55
    invoke-virtual {v0, p1}, Landroidx/savedstate/l$a;->b(Landroidx/savedstate/m;)Landroidx/savedstate/l;

    .line 58
    move-result-object v0

    .line 59
    iput-object v0, p0, Landroidx/navigation/internal/f;->i:Landroidx/savedstate/l;

    .line 61
    new-instance v0, Landroidx/navigation/internal/d;

    .line 63
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 66
    invoke-static {v0}, Lkotlin/LazyKt;->c(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 69
    move-result-object v0

    .line 70
    iput-object v0, p0, Landroidx/navigation/internal/f;->k:Lkotlin/Lazy;

    .line 72
    new-instance v0, Landroidx/lifecycle/q0;

    .line 74
    invoke-direct {v0, p1}, Landroidx/lifecycle/q0;-><init>(Landroidx/lifecycle/o0;)V

    .line 77
    iput-object v0, p0, Landroidx/navigation/internal/f;->l:Landroidx/lifecycle/q0;

    .line 79
    sget-object p1, Landroidx/lifecycle/d0$b;->INITIALIZED:Landroidx/lifecycle/d0$b;

    .line 81
    iput-object p1, p0, Landroidx/navigation/internal/f;->m:Landroidx/lifecycle/d0$b;

    .line 83
    invoke-virtual {p0}, Landroidx/navigation/internal/f;->g()Landroidx/lifecycle/u1;

    .line 86
    move-result-object p1

    .line 87
    iput-object p1, p0, Landroidx/navigation/internal/f;->n:Landroidx/lifecycle/k2$c;

    .line 89
    new-instance p1, Landroidx/navigation/internal/e;

    .line 91
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 94
    invoke-static {p1}, Lkotlin/LazyKt;->c(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 97
    move-result-object p1

    .line 98
    iput-object p1, p0, Landroidx/navigation/internal/f;->o:Lkotlin/Lazy;

    .line 100
    return-void
.end method

.method private static final A(Lx2/a;)Landroidx/navigation/internal/f$a;
    .locals 1

    .prologue
    .line 1
    const-string v0, "$this$initializer"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Landroidx/navigation/internal/f$a;

    .line 8
    invoke-static {p0}, Landroidx/lifecycle/p1;->b(Lx2/a;)Landroidx/lifecycle/m1;

    .line 11
    move-result-object p0

    .line 12
    invoke-direct {v0, p0}, Landroidx/navigation/internal/f$a;-><init>(Landroidx/lifecycle/m1;)V

    .line 15
    return-object v0
.end method

.method public static synthetic a(Lx2/a;)Landroidx/navigation/internal/f$a;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/navigation/internal/f;->A(Lx2/a;)Landroidx/navigation/internal/f$a;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b()Landroidx/lifecycle/k2$c;
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/navigation/internal/f;->z()Landroidx/lifecycle/k2$c;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static c()Landroidx/lifecycle/u1;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/lifecycle/u1;

    .line 3
    invoke-direct {v0}, Landroidx/lifecycle/u1;-><init>()V

    .line 6
    return-object v0
.end method

.method private static final d()Landroidx/lifecycle/u1;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/lifecycle/u1;

    .line 3
    invoke-direct {v0}, Landroidx/lifecycle/u1;-><init>()V

    .line 6
    return-object v0
.end method

.method private final q()Landroidx/lifecycle/k2$c;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/internal/f;->o:Lkotlin/Lazy;

    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/lifecycle/k2$c;

    .line 9
    return-object v0
.end method

.method private static final z()Landroidx/lifecycle/k2$c;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Lx2/d;

    .line 3
    invoke-direct {v0}, Lx2/d;-><init>()V

    .line 6
    new-instance v1, Landroidx/navigation/internal/c;

    .line 8
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 11
    const-class v2, Landroidx/navigation/internal/f$a;

    .line 13
    invoke-static {v2}, Lkotlin/jvm/internal/Reflection;->d(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v0, v2, v1}, Lx2/d;->a(Lkotlin/reflect/KClass;Lkotlin/jvm/functions/Function1;)V

    .line 20
    invoke-virtual {v0}, Lx2/d;->b()Landroidx/lifecycle/k2$c;

    .line 23
    move-result-object v0

    .line 24
    return-object v0
.end method


# virtual methods
.method public final B(Landroid/os/Bundle;)V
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
    iget-object v0, p0, Landroidx/navigation/internal/f;->i:Landroidx/savedstate/l;

    .line 8
    invoke-virtual {v0, p1}, Landroidx/savedstate/l;->e(Landroid/os/Bundle;)V

    .line 11
    return-void
.end method

.method public final C(Landroidx/navigation/a2;)V
    .locals 1
    .param p1    # Landroidx/navigation/a2;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "<set-?>"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iput-object p1, p0, Landroidx/navigation/internal/f;->c:Landroidx/navigation/a2;

    .line 8
    return-void
.end method

.method public final D(Landroidx/lifecycle/d0$b;)V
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
    iput-object p1, p0, Landroidx/navigation/internal/f;->e:Landroidx/lifecycle/d0$b;

    .line 8
    return-void
.end method

.method public final E(Landroidx/lifecycle/d0$b;)V
    .locals 1
    .param p1    # Landroidx/lifecycle/d0$b;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "maxState"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iput-object p1, p0, Landroidx/navigation/internal/f;->m:Landroidx/lifecycle/d0$b;

    .line 8
    invoke-virtual {p0}, Landroidx/navigation/internal/f;->G()V

    .line 11
    return-void
.end method

.method public final F(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/navigation/internal/f;->j:Z

    .line 3
    return-void
.end method

.method public final G()V
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/navigation/internal/f;->j:Z

    .line 3
    if-nez v0, :cond_1

    .line 5
    iget-object v0, p0, Landroidx/navigation/internal/f;->i:Landroidx/savedstate/l;

    .line 7
    invoke-virtual {v0}, Landroidx/savedstate/l;->c()V

    .line 10
    const/4 v0, 0x1

    .line 11
    iput-boolean v0, p0, Landroidx/navigation/internal/f;->j:Z

    .line 13
    iget-object v0, p0, Landroidx/navigation/internal/f;->f:Landroidx/navigation/l3;

    .line 15
    if-eqz v0, :cond_0

    .line 17
    iget-object v0, p0, Landroidx/navigation/internal/f;->a:Landroidx/navigation/p0;

    .line 19
    invoke-static {v0}, Landroidx/lifecycle/p1;->c(Landroidx/savedstate/m;)V

    .line 22
    :cond_0
    iget-object v0, p0, Landroidx/navigation/internal/f;->i:Landroidx/savedstate/l;

    .line 24
    iget-object v1, p0, Landroidx/navigation/internal/f;->h:Landroid/os/Bundle;

    .line 26
    invoke-virtual {v0, v1}, Landroidx/savedstate/l;->d(Landroid/os/Bundle;)V

    .line 29
    :cond_1
    iget-object v0, p0, Landroidx/navigation/internal/f;->e:Landroidx/lifecycle/d0$b;

    .line 31
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 34
    move-result v0

    .line 35
    iget-object v1, p0, Landroidx/navigation/internal/f;->m:Landroidx/lifecycle/d0$b;

    .line 37
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 40
    move-result v1

    .line 41
    if-ge v0, v1, :cond_2

    .line 43
    iget-object v0, p0, Landroidx/navigation/internal/f;->l:Landroidx/lifecycle/q0;

    .line 45
    iget-object v1, p0, Landroidx/navigation/internal/f;->e:Landroidx/lifecycle/d0$b;

    .line 47
    invoke-virtual {v0, v1}, Landroidx/lifecycle/q0;->v(Landroidx/lifecycle/d0$b;)V

    .line 50
    return-void

    .line 51
    :cond_2
    iget-object v0, p0, Landroidx/navigation/internal/f;->l:Landroidx/lifecycle/q0;

    .line 53
    iget-object v1, p0, Landroidx/navigation/internal/f;->m:Landroidx/lifecycle/d0$b;

    .line 55
    invoke-virtual {v0, v1}, Landroidx/lifecycle/q0;->v(Landroidx/lifecycle/d0$b;)V

    .line 58
    return-void
.end method

.method public final e()Landroid/os/Bundle;
    .locals 2
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/internal/f;->d:Landroid/os/Bundle;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x0

    .line 6
    return-object v0

    .line 7
    :cond_0
    invoke-static {}, Lkotlin/collections/MapsKt;->z()Ljava/util/Map;

    .line 10
    const/4 v0, 0x0

    .line 11
    new-array v0, v0, [Lkotlin/Pair;

    .line 13
    array-length v1, v0

    .line 14
    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 17
    move-result-object v0

    .line 18
    check-cast v0, [Lkotlin/Pair;

    .line 20
    invoke-static {v0}, Landroidx/core/os/e;->b([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 23
    move-result-object v0

    .line 24
    iget-object v1, p0, Landroidx/navigation/internal/f;->d:Landroid/os/Bundle;

    .line 26
    invoke-static {v0, v1}, Landroidx/savedstate/n;->g(Landroid/os/Bundle;Landroid/os/Bundle;)V

    .line 29
    return-object v0
.end method

.method public final f()Landroidx/navigation/internal/h;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/internal/f;->b:Landroidx/navigation/internal/h;

    .line 3
    return-object v0
.end method

.method public final g()Landroidx/lifecycle/u1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/internal/f;->k:Lkotlin/Lazy;

    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/lifecycle/u1;

    .line 9
    return-object v0
.end method

.method public final h()Lx2/f;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lx2/f;

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-direct {v0, v1, v2, v1}, Lx2/f;-><init>(Lx2/a;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 8
    sget-object v1, Landroidx/lifecycle/p1;->c:Lx2/a$c;

    .line 10
    iget-object v2, p0, Landroidx/navigation/internal/f;->a:Landroidx/navigation/p0;

    .line 12
    invoke-virtual {v0, v1, v2}, Lx2/f;->c(Lx2/a$c;Ljava/lang/Object;)V

    .line 15
    sget-object v1, Landroidx/lifecycle/p1;->d:Lx2/a$c;

    .line 17
    iget-object v2, p0, Landroidx/navigation/internal/f;->a:Landroidx/navigation/p0;

    .line 19
    invoke-virtual {v0, v1, v2}, Lx2/f;->c(Lx2/a$c;Ljava/lang/Object;)V

    .line 22
    invoke-virtual {p0}, Landroidx/navigation/internal/f;->e()Landroid/os/Bundle;

    .line 25
    move-result-object v1

    .line 26
    if-eqz v1, :cond_0

    .line 28
    sget-object v2, Landroidx/lifecycle/p1;->e:Lx2/a$c;

    .line 30
    invoke-virtual {v0, v2, v1}, Lx2/f;->c(Lx2/a$c;Ljava/lang/Object;)V

    .line 33
    :cond_0
    return-object v0
.end method

.method public final i()Landroidx/lifecycle/k2$c;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/internal/f;->n:Landroidx/lifecycle/k2$c;

    .line 3
    return-object v0
.end method

.method public final j()Landroidx/navigation/a2;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/internal/f;->c:Landroidx/navigation/a2;

    .line 3
    return-object v0
.end method

.method public final k()Landroidx/navigation/p0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/internal/f;->a:Landroidx/navigation/p0;

    .line 3
    return-object v0
.end method

.method public final l()Landroidx/lifecycle/d0$b;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/internal/f;->e:Landroidx/lifecycle/d0$b;

    .line 3
    return-object v0
.end method

.method public final m()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/internal/f;->g:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final n()Landroid/os/Bundle;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/internal/f;->d:Landroid/os/Bundle;

    .line 3
    return-object v0
.end method

.method public final o()Landroidx/lifecycle/q0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/internal/f;->l:Landroidx/lifecycle/q0;

    .line 3
    return-object v0
.end method

.method public final p()Landroidx/lifecycle/d0$b;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/internal/f;->m:Landroidx/lifecycle/d0$b;

    .line 3
    return-object v0
.end method

.method public final r()Landroid/os/Bundle;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/internal/f;->h:Landroid/os/Bundle;

    .line 3
    return-object v0
.end method

.method public final s()Landroidx/lifecycle/m1;
    .locals 8
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/navigation/internal/f;->j:Z

    .line 3
    if-eqz v0, :cond_1

    .line 5
    iget-object v0, p0, Landroidx/navigation/internal/f;->l:Landroidx/lifecycle/q0;

    .line 7
    invoke-virtual {v0}, Landroidx/lifecycle/q0;->d()Landroidx/lifecycle/d0$b;

    .line 10
    move-result-object v0

    .line 11
    sget-object v1, Landroidx/lifecycle/d0$b;->DESTROYED:Landroidx/lifecycle/d0$b;

    .line 13
    if-eq v0, v1, :cond_0

    .line 15
    sget-object v2, Landroidx/lifecycle/k2;->b:Landroidx/lifecycle/k2$b;

    .line 17
    iget-object v3, p0, Landroidx/navigation/internal/f;->a:Landroidx/navigation/p0;

    .line 19
    invoke-direct {p0}, Landroidx/navigation/internal/f;->q()Landroidx/lifecycle/k2$c;

    .line 22
    move-result-object v4

    .line 23
    const/4 v7, 0x0

    .line 24
    const/4 v5, 0x0

    .line 25
    const/4 v6, 0x4

    .line 26
    invoke-static/range {v2 .. v7}, Landroidx/lifecycle/k2$b;->d(Landroidx/lifecycle/k2$b;Landroidx/lifecycle/o2;Landroidx/lifecycle/k2$c;Lx2/a;ILjava/lang/Object;)Landroidx/lifecycle/k2;

    .line 29
    move-result-object v0

    .line 30
    const-class v1, Landroidx/navigation/internal/f$a;

    .line 32
    invoke-static {v1}, Lkotlin/jvm/internal/Reflection;->d(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {v0, v1}, Landroidx/lifecycle/k2;->f(Lkotlin/reflect/KClass;)Landroidx/lifecycle/g2;

    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Landroidx/navigation/internal/f$a;

    .line 42
    invoke-virtual {v0}, Landroidx/navigation/internal/f$a;->b()Landroidx/lifecycle/m1;

    .line 45
    move-result-object v0

    .line 46
    return-object v0

    .line 47
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 49
    const-string v1, "You cannot access the NavBackStackEntry\'s SavedStateHandle after the NavBackStackEntry is destroyed."

    .line 51
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    throw v0

    .line 55
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 57
    const-string v1, "You cannot access the NavBackStackEntry\'s SavedStateHandle until it is added to the NavController\'s back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state)."

    .line 59
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 62
    throw v0
.end method

.method public final t()Landroidx/savedstate/j;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/internal/f;->i:Landroidx/savedstate/l;

    .line 3
    invoke-virtual {v0}, Landroidx/savedstate/l;->b()Landroidx/savedstate/j;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    iget-object v1, p0, Landroidx/navigation/internal/f;->a:Landroidx/navigation/p0;

    .line 8
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    move-result-object v1

    .line 12
    invoke-static {v1}, Lkotlin/jvm/internal/Reflection;->d(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lkotlin/jvm/internal/ClassReference;

    .line 18
    invoke-virtual {v1}, Lkotlin/jvm/internal/ClassReference;->V()Ljava/lang/String;

    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    new-instance v1, Ljava/lang/StringBuilder;

    .line 27
    const-string v2, "("

    .line 29
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 32
    iget-object v2, p0, Landroidx/navigation/internal/f;->g:Ljava/lang/String;

    .line 34
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    const/16 v2, 0x29

    .line 39
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 42
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    const-string v1, " destination="

    .line 51
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    iget-object v1, p0, Landroidx/navigation/internal/f;->c:Landroidx/navigation/a2;

    .line 56
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 59
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    move-result-object v0

    .line 63
    const-string v1, "toString(...)"

    .line 65
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 68
    return-object v0
.end method

.method public final u()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/navigation/internal/f;->j:Z

    .line 3
    return v0
.end method

.method public final v()Landroidx/savedstate/l;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/internal/f;->i:Landroidx/savedstate/l;

    .line 3
    return-object v0
.end method

.method public final w()Landroidx/lifecycle/n2;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/navigation/internal/f;->j:Z

    .line 3
    if-eqz v0, :cond_2

    .line 5
    iget-object v0, p0, Landroidx/navigation/internal/f;->l:Landroidx/lifecycle/q0;

    .line 7
    invoke-virtual {v0}, Landroidx/lifecycle/q0;->d()Landroidx/lifecycle/d0$b;

    .line 10
    move-result-object v0

    .line 11
    sget-object v1, Landroidx/lifecycle/d0$b;->DESTROYED:Landroidx/lifecycle/d0$b;

    .line 13
    if-eq v0, v1, :cond_1

    .line 15
    iget-object v0, p0, Landroidx/navigation/internal/f;->f:Landroidx/navigation/l3;

    .line 17
    if-eqz v0, :cond_0

    .line 19
    iget-object v1, p0, Landroidx/navigation/internal/f;->g:Ljava/lang/String;

    .line 21
    invoke-interface {v0, v1}, Landroidx/navigation/l3;->a(Ljava/lang/String;)Landroidx/lifecycle/n2;

    .line 24
    move-result-object v0

    .line 25
    return-object v0

    .line 26
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 28
    const-string v1, "You must call setViewModelStore() on your NavHostController before accessing the ViewModelStore of a navigation graph."

    .line 30
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 33
    throw v0

    .line 34
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 36
    const-string v1, "You cannot access the NavBackStackEntry\'s ViewModels after the NavBackStackEntry is destroyed."

    .line 38
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 41
    throw v0

    .line 42
    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 44
    const-string v1, "You cannot access the NavBackStackEntry\'s ViewModels until it is added to the NavController\'s back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state)."

    .line 46
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    throw v0
.end method

.method public final x()Landroidx/navigation/l3;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/internal/f;->f:Landroidx/navigation/l3;

    .line 3
    return-object v0
.end method

.method public final y(Landroidx/lifecycle/d0$a;)V
    .locals 2
    .param p1    # Landroidx/lifecycle/d0$a;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "event"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/navigation/internal/f;->a:Landroidx/navigation/p0;

    .line 8
    invoke-virtual {p1}, Landroidx/lifecycle/d0$a;->e()Landroidx/lifecycle/d0$b;

    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Landroidx/navigation/p0;->u(Landroidx/lifecycle/d0$b;)V

    .line 15
    invoke-virtual {p1}, Landroidx/lifecycle/d0$a;->e()Landroidx/lifecycle/d0$b;

    .line 18
    move-result-object p1

    .line 19
    iput-object p1, p0, Landroidx/navigation/internal/f;->e:Landroidx/lifecycle/d0$b;

    .line 21
    invoke-virtual {p0}, Landroidx/navigation/internal/f;->G()V

    .line 24
    return-void
.end method

.class public final Landroidx/navigation/internal/g;
.super Ljava/lang/Object;
.source "NavBackStackEntryStateImpl.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/navigation/internal/g$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nNavBackStackEntryStateImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavBackStackEntryStateImpl.kt\nandroidx/navigation/internal/NavBackStackEntryStateImpl\n+ 2 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 7 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt$savedState$1\n*L\n1#1,82:1\n27#2:83\n46#2:84\n32#2,4:85\n31#2,7:95\n27#2:109\n46#2:110\n32#2,4:111\n31#2,7:121\n27#2:130\n46#2:131\n32#2,4:132\n31#2,7:142\n126#3:89\n153#3,3:90\n126#3:115\n153#3,3:116\n126#3:136\n153#3,3:137\n37#4,2:93\n37#4,2:119\n37#4,2:140\n1#5:102\n1#5:128\n1#5:149\n106#6:103\n90#6:105\n90#6:106\n90#6:107\n90#6:108\n106#6:129\n106#6:150\n46#7:104\n46#7:151\n*S KotlinDebug\n*F\n+ 1 NavBackStackEntryStateImpl.kt\nandroidx/navigation/internal/NavBackStackEntryStateImpl\n*L\n37#1:83\n37#1:84\n37#1:85,4\n37#1:95,7\n49#1:109\n49#1:110\n49#1:111,4\n49#1:121,7\n52#1:130\n52#1:131\n52#1:132,4\n52#1:142,7\n37#1:89\n37#1:90,3\n49#1:115\n49#1:116,3\n52#1:136\n52#1:137,3\n37#1:93,2\n49#1:119,2\n52#1:140,2\n37#1:102\n49#1:128\n52#1:149\n37#1:103\n42#1:105\n43#1:106\n44#1:107\n45#1:108\n49#1:129\n52#1:150\n37#1:104\n52#1:151\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\r\u0008\u0000\u0018\u0000 \u00172\u00020\u0001:\u0001\u001aB\u0019\u0008\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007B\u0015\u0008\u0010\u0012\n\u0010\n\u001a\u00060\u0008j\u0002`\t\u00a2\u0006\u0004\u0008\u0006\u0010\u000bJ\u0013\u0010\u000c\u001a\u00060\u0008j\u0002`\tH\u0000\u00a2\u0006\u0004\u0008\u000c\u0010\rJ?\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u000e\u0010\u0012\u001a\n\u0018\u00010\u0008j\u0004\u0018\u0001`\t2\u0006\u0010\u0014\u001a\u00020\u00132\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u00a2\u0006\u0004\u0008\u0017\u0010\u0018R\u001a\u0010\u001e\u001a\u00020\u00198\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u001a\u0010\u001b\u001a\u0004\u0008\u001c\u0010\u001dR\u001a\u0010\"\u001a\u00020\u00048\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u001f\u0010 \u001a\u0004\u0008\u001f\u0010!R\"\u0010\u0012\u001a\n\u0018\u00010\u0008j\u0004\u0018\u0001`\t8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u001c\u0010#\u001a\u0004\u0008\u001a\u0010\rR\u001e\u0010%\u001a\u00060\u0008j\u0002`\t8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008$\u0010#\u001a\u0004\u0008$\u0010\r\u00a8\u0006&"
    }
    d2 = {
        "Landroidx/navigation/internal/g;",
        "",
        "Landroidx/navigation/p0;",
        "entry",
        "",
        "destId",
        "<init>",
        "(Landroidx/navigation/p0;I)V",
        "Landroid/os/Bundle;",
        "Landroidx/savedstate/SavedState;",
        "state",
        "(Landroid/os/Bundle;)V",
        "f",
        "()Landroid/os/Bundle;",
        "Landroidx/navigation/internal/h;",
        "context",
        "Landroidx/navigation/a2;",
        "destination",
        "args",
        "Landroidx/lifecycle/d0$b;",
        "hostLifecycleState",
        "Landroidx/navigation/e1;",
        "viewModel",
        "e",
        "(Landroidx/navigation/internal/h;Landroidx/navigation/a2;Landroid/os/Bundle;Landroidx/lifecycle/d0$b;Landroidx/navigation/e1;)Landroidx/navigation/p0;",
        "",
        "a",
        "Ljava/lang/String;",
        "c",
        "()Ljava/lang/String;",
        "id",
        "b",
        "I",
        "()I",
        "destinationId",
        "Landroid/os/Bundle;",
        "d",
        "savedState",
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
        "SMAP\nNavBackStackEntryStateImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavBackStackEntryStateImpl.kt\nandroidx/navigation/internal/NavBackStackEntryStateImpl\n+ 2 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 7 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt$savedState$1\n*L\n1#1,82:1\n27#2:83\n46#2:84\n32#2,4:85\n31#2,7:95\n27#2:109\n46#2:110\n32#2,4:111\n31#2,7:121\n27#2:130\n46#2:131\n32#2,4:132\n31#2,7:142\n126#3:89\n153#3,3:90\n126#3:115\n153#3,3:116\n126#3:136\n153#3,3:137\n37#4,2:93\n37#4,2:119\n37#4,2:140\n1#5:102\n1#5:128\n1#5:149\n106#6:103\n90#6:105\n90#6:106\n90#6:107\n90#6:108\n106#6:129\n106#6:150\n46#7:104\n46#7:151\n*S KotlinDebug\n*F\n+ 1 NavBackStackEntryStateImpl.kt\nandroidx/navigation/internal/NavBackStackEntryStateImpl\n*L\n37#1:83\n37#1:84\n37#1:85,4\n37#1:95,7\n49#1:109\n49#1:110\n49#1:111,4\n49#1:121,7\n52#1:130\n52#1:131\n52#1:132,4\n52#1:142,7\n37#1:89\n37#1:90,3\n49#1:115\n49#1:116,3\n52#1:136\n52#1:137,3\n37#1:93,2\n49#1:119,2\n52#1:140,2\n37#1:102\n49#1:128\n52#1:149\n37#1:103\n42#1:105\n43#1:106\n44#1:107\n45#1:108\n49#1:129\n52#1:150\n37#1:104\n52#1:151\n*E\n"
    }
.end annotation


# static fields
.field public static final e:Landroidx/navigation/internal/g$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final f:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final g:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final h:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final i:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final a:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:I

.field private final c:Landroid/os/Bundle;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final d:Landroid/os/Bundle;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "nav-entry-state:id"

    sput-object v0, Landroidx/navigation/internal/g;->f:Ljava/lang/String;

    const-string v0, "nav-entry-state:destination-id"

    sput-object v0, Landroidx/navigation/internal/g;->g:Ljava/lang/String;

    const-string v0, "nav-entry-state:args"

    sput-object v0, Landroidx/navigation/internal/g;->h:Ljava/lang/String;

    const-string v0, "nav-entry-state:saved-state"

    sput-object v0, Landroidx/navigation/internal/g;->i:Ljava/lang/String;

    .line 1
    new-instance v0, Landroidx/navigation/internal/g$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/navigation/internal/g;->e:Landroidx/navigation/internal/g$a;

    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/os/Bundle;)V
    .locals 1
    .param p1    # Landroid/os/Bundle;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    const-string v0, "state"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 11
    const-string v0, "nav-entry-state:id"

    invoke-static {p1, v0}, Landroidx/savedstate/f;->u0(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Landroidx/navigation/internal/g;->a:Ljava/lang/String;

    .line 12
    const-string v0, "nav-entry-state:destination-id"

    invoke-static {p1, v0}, Landroidx/savedstate/f;->G(Landroid/os/Bundle;Ljava/lang/String;)I

    move-result v0

    iput v0, p0, Landroidx/navigation/internal/g;->b:I

    .line 13
    const-string v0, "nav-entry-state:args"

    invoke-static {p1, v0}, Landroidx/savedstate/f;->g0(Landroid/os/Bundle;Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    iput-object v0, p0, Landroidx/navigation/internal/g;->c:Landroid/os/Bundle;

    .line 14
    const-string v0, "nav-entry-state:saved-state"

    invoke-static {p1, v0}, Landroidx/savedstate/f;->g0(Landroid/os/Bundle;Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object p1

    iput-object p1, p0, Landroidx/navigation/internal/g;->d:Landroid/os/Bundle;

    return-void
.end method

.method public constructor <init>(Landroidx/navigation/p0;I)V
    .locals 1
    .param p1    # Landroidx/navigation/p0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    const-string v0, "entry"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    invoke-virtual {p1}, Landroidx/navigation/p0;->h()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Landroidx/navigation/internal/g;->a:Ljava/lang/String;

    .line 3
    iput p2, p0, Landroidx/navigation/internal/g;->b:I

    .line 4
    invoke-virtual {p1}, Landroidx/navigation/p0;->b()Landroid/os/Bundle;

    move-result-object p2

    iput-object p2, p0, Landroidx/navigation/internal/g;->c:Landroid/os/Bundle;

    .line 5
    invoke-static {}, Lkotlin/collections/MapsKt;->z()Ljava/util/Map;

    const/4 p2, 0x0

    .line 6
    new-array p2, p2, [Lkotlin/Pair;

    .line 7
    array-length v0, p2

    invoke-static {p2, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p2

    check-cast p2, [Lkotlin/Pair;

    invoke-static {p2}, Landroidx/core/os/e;->b([Lkotlin/Pair;)Landroid/os/Bundle;

    move-result-object p2

    .line 8
    iput-object p2, p0, Landroidx/navigation/internal/g;->d:Landroid/os/Bundle;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/navigation/p0;->r(Landroid/os/Bundle;)V

    return-void
.end method


# virtual methods
.method public final a()Landroid/os/Bundle;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/internal/g;->c:Landroid/os/Bundle;

    .line 3
    return-object v0
.end method

.method public final b()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/navigation/internal/g;->b:I

    .line 3
    return v0
.end method

.method public final c()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/internal/g;->a:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final d()Landroid/os/Bundle;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/internal/g;->d:Landroid/os/Bundle;

    .line 3
    return-object v0
.end method

.method public final e(Landroidx/navigation/internal/h;Landroidx/navigation/a2;Landroid/os/Bundle;Landroidx/lifecycle/d0$b;Landroidx/navigation/e1;)Landroidx/navigation/p0;
    .locals 9
    .param p1    # Landroidx/navigation/internal/h;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/navigation/a2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroid/os/Bundle;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/lifecycle/d0$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/navigation/e1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "context"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "destination"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "hostLifecycleState"

    .line 13
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    sget-object v1, Landroidx/navigation/p0;->j:Landroidx/navigation/p0$a;

    .line 18
    iget-object v7, p0, Landroidx/navigation/internal/g;->a:Ljava/lang/String;

    .line 20
    iget-object v8, p0, Landroidx/navigation/internal/g;->d:Landroid/os/Bundle;

    .line 22
    move-object v2, p1

    .line 23
    move-object v3, p2

    .line 24
    move-object v4, p3

    .line 25
    move-object v5, p4

    .line 26
    move-object v6, p5

    .line 27
    invoke-virtual/range {v1 .. v8}, Landroidx/navigation/p0$a;->a(Landroidx/navigation/internal/h;Landroidx/navigation/a2;Landroid/os/Bundle;Landroidx/lifecycle/d0$b;Landroidx/navigation/l3;Ljava/lang/String;Landroid/os/Bundle;)Landroidx/navigation/p0;

    .line 30
    move-result-object p1

    .line 31
    return-object p1
.end method

.method public final f()Landroid/os/Bundle;
    .locals 4
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lkotlin/collections/MapsKt;->z()Ljava/util/Map;

    .line 4
    const/4 v0, 0x0

    .line 5
    new-array v1, v0, [Lkotlin/Pair;

    .line 7
    array-length v2, v1

    .line 8
    invoke-static {v1, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 11
    move-result-object v1

    .line 12
    check-cast v1, [Lkotlin/Pair;

    .line 14
    invoke-static {v1}, Landroidx/core/os/e;->b([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 17
    move-result-object v1

    .line 18
    const-string v2, "nav-entry-state:id"

    .line 20
    iget-object v3, p0, Landroidx/navigation/internal/g;->a:Ljava/lang/String;

    .line 22
    invoke-static {v1, v2, v3}, Landroidx/savedstate/n;->J(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;)V

    .line 25
    iget v2, p0, Landroidx/navigation/internal/g;->b:I

    .line 27
    const-string v3, "nav-entry-state:destination-id"

    .line 29
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 32
    iget-object v2, p0, Landroidx/navigation/internal/g;->c:Landroid/os/Bundle;

    .line 34
    if-nez v2, :cond_0

    .line 36
    invoke-static {}, Lkotlin/collections/MapsKt;->z()Ljava/util/Map;

    .line 39
    new-array v0, v0, [Lkotlin/Pair;

    .line 41
    array-length v2, v0

    .line 42
    invoke-static {v0, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 45
    move-result-object v0

    .line 46
    check-cast v0, [Lkotlin/Pair;

    .line 48
    invoke-static {v0}, Landroidx/core/os/e;->b([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 51
    move-result-object v2

    .line 52
    :cond_0
    const-string v0, "nav-entry-state:args"

    .line 54
    invoke-static {v1, v0, v2}, Landroidx/savedstate/n;->D(Landroid/os/Bundle;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 57
    const-string v0, "nav-entry-state:saved-state"

    .line 59
    iget-object v2, p0, Landroidx/navigation/internal/g;->d:Landroid/os/Bundle;

    .line 61
    invoke-static {v1, v0, v2}, Landroidx/savedstate/n;->D(Landroid/os/Bundle;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 64
    return-object v1
.end method

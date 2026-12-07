.class public final Landroidx/navigation/g1;
.super Ljava/lang/Object;
.source "NavControllerViewModel.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nNavControllerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavControllerViewModel.kt\nandroidx/navigation/NavControllerViewModelKt\n+ 2 InitializerViewModelFactory.kt\nandroidx/lifecycle/viewmodel/InitializerViewModelFactoryKt\n*L\n1#1,81:1\n32#2:82\n69#2,2:83\n*S KotlinDebug\n*F\n+ 1 NavControllerViewModel.kt\nandroidx/navigation/NavControllerViewModelKt\n*L\n78#1:82\n79#1:83,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0004\"\u0014\u0010\u0003\u001a\u00020\u00008\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0001\u0010\u0002\u00a8\u0006\u0004"
    }
    d2 = {
        "Landroidx/lifecycle/k2$c;",
        "a",
        "Landroidx/lifecycle/k2$c;",
        "FACTORY",
        "navigation-runtime_release"
    }
    k = 0x2
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nNavControllerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavControllerViewModel.kt\nandroidx/navigation/NavControllerViewModelKt\n+ 2 InitializerViewModelFactory.kt\nandroidx/lifecycle/viewmodel/InitializerViewModelFactoryKt\n*L\n1#1,81:1\n32#2:82\n69#2,2:83\n*S KotlinDebug\n*F\n+ 1 NavControllerViewModel.kt\nandroidx/navigation/NavControllerViewModelKt\n*L\n78#1:82\n79#1:83,2\n*E\n"
    }
.end annotation


# static fields
.field private static final a:Landroidx/lifecycle/k2$c;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Lx2/d;

    .line 3
    invoke-direct {v0}, Lx2/d;-><init>()V

    .line 6
    new-instance v1, Landroidx/navigation/f1;

    .line 8
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 11
    const-class v2, Landroidx/navigation/e1;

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
    sput-object v0, Landroidx/navigation/g1;->a:Landroidx/lifecycle/k2$c;

    .line 26
    return-void
.end method

.method public static synthetic a(Lx2/a;)Landroidx/navigation/e1;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/navigation/g1;->b(Lx2/a;)Landroidx/navigation/e1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final b(Lx2/a;)Landroidx/navigation/e1;
    .locals 1

    .prologue
    .line 1
    const-string v0, "$this$initializer"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance p0, Landroidx/navigation/e1;

    .line 8
    invoke-direct {p0}, Landroidx/navigation/e1;-><init>()V

    .line 11
    return-object p0
.end method

.method public static final synthetic c()Landroidx/lifecycle/k2$c;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/navigation/g1;->a:Landroidx/lifecycle/k2$c;

    .line 3
    return-object v0
.end method

.class public final Landroidx/savedstate/serialization/i;
.super Ljava/lang/Object;
.source "SavedStateConfiguration.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSavedStateConfiguration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedStateConfiguration.kt\nandroidx/savedstate/serialization/SavedStateConfigurationKt\n+ 2 SerializersModuleBuilders.kt\nkotlinx/serialization/modules/SerializersModuleBuildersKt\n*L\n1#1,138:1\n31#2,2:139\n243#2:141\n33#2:142\n*S KotlinDebug\n*F\n+ 1 SavedStateConfiguration.kt\nandroidx/savedstate/serialization/SavedStateConfigurationKt\n*L\n137#1:139,2\n137#1:141\n137#1:142\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a2\u0010\u0007\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u00a2\u0006\u0002\u0008\u0005H\u0007\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\"\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010\n\u00a8\u0006\u000c"
    }
    d2 = {
        "Landroidx/savedstate/serialization/h;",
        "from",
        "Lkotlin/Function1;",
        "Landroidx/savedstate/serialization/h$a;",
        "",
        "Lkotlin/ExtensionFunctionType;",
        "builderAction",
        "a",
        "(Landroidx/savedstate/serialization/h;Lkotlin/jvm/functions/Function1;)Landroidx/savedstate/serialization/h;",
        "Lkotlinx/serialization/modules/f;",
        "Lkotlinx/serialization/modules/f;",
        "DEFAULT_SERIALIZERS_MODULE",
        "savedstate_release"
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
        "SMAP\nSavedStateConfiguration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedStateConfiguration.kt\nandroidx/savedstate/serialization/SavedStateConfigurationKt\n+ 2 SerializersModuleBuilders.kt\nkotlinx/serialization/modules/SerializersModuleBuildersKt\n*L\n1#1,138:1\n31#2,2:139\n243#2:141\n33#2:142\n*S KotlinDebug\n*F\n+ 1 SavedStateConfiguration.kt\nandroidx/savedstate/serialization/SavedStateConfigurationKt\n*L\n137#1:139,2\n137#1:141\n137#1:142\n*E\n"
    }
.end annotation


# static fields
.field private static final a:Lkotlinx/serialization/modules/f;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Lkotlinx/serialization/modules/g;

    .line 3
    invoke-direct {v0}, Lkotlinx/serialization/modules/g;-><init>()V

    .line 6
    sget-object v1, Landroidx/savedstate/serialization/serializers/n;->a:Landroidx/savedstate/serialization/serializers/n;

    .line 8
    const-class v2, Landroid/os/Bundle;

    .line 10
    invoke-static {v2}, Lkotlin/jvm/internal/Reflection;->d(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 13
    move-result-object v2

    .line 14
    invoke-virtual {v0, v2, v1}, Lkotlinx/serialization/modules/g;->d(Lkotlin/reflect/KClass;Lkotlinx/serialization/j;)V

    .line 17
    invoke-virtual {v0}, Lkotlinx/serialization/modules/g;->g()Lkotlinx/serialization/modules/f;

    .line 20
    move-result-object v0

    .line 21
    invoke-static {}, Landroidx/savedstate/serialization/g;->b()Lkotlinx/serialization/modules/f;

    .line 24
    move-result-object v1

    .line 25
    invoke-static {v0, v1}, Lkotlinx/serialization/modules/k;->d(Lkotlinx/serialization/modules/f;Lkotlinx/serialization/modules/f;)Lkotlinx/serialization/modules/f;

    .line 28
    move-result-object v0

    .line 29
    sput-object v0, Landroidx/savedstate/serialization/i;->a:Lkotlinx/serialization/modules/f;

    .line 31
    return-void
.end method

.method public static final a(Landroidx/savedstate/serialization/h;Lkotlin/jvm/functions/Function1;)Landroidx/savedstate/serialization/h;
    .locals 1
    .param p0    # Landroidx/savedstate/serialization/h;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/savedstate/serialization/h;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/savedstate/serialization/h$a;",
            "Lkotlin/Unit;",
            ">;)",
            "Landroidx/savedstate/serialization/h;"
        }
    .end annotation

    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "from"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "builderAction"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    new-instance v0, Landroidx/savedstate/serialization/h$a;

    .line 13
    invoke-direct {v0, p0}, Landroidx/savedstate/serialization/h$a;-><init>(Landroidx/savedstate/serialization/h;)V

    .line 16
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    invoke-virtual {v0}, Landroidx/savedstate/serialization/h$a;->a()Landroidx/savedstate/serialization/h;

    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method

.method public static final b(Lkotlin/jvm/functions/Function1;)Landroidx/savedstate/serialization/h;
    .locals 2
    .param p0    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/savedstate/serialization/h$a;",
            "Lkotlin/Unit;",
            ">;)",
            "Landroidx/savedstate/serialization/h;"
        }
    .end annotation

    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "builderAction"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const/4 v0, 0x0

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-static {v0, p0, v1, v0}, Landroidx/savedstate/serialization/i;->c(Landroidx/savedstate/serialization/h;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/savedstate/serialization/h;

    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public static synthetic c(Landroidx/savedstate/serialization/h;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/savedstate/serialization/h;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 3
    if-eqz p2, :cond_0

    .line 5
    sget-object p0, Landroidx/savedstate/serialization/h;->e:Landroidx/savedstate/serialization/h;

    .line 7
    :cond_0
    invoke-static {p0, p1}, Landroidx/savedstate/serialization/i;->a(Landroidx/savedstate/serialization/h;Lkotlin/jvm/functions/Function1;)Landroidx/savedstate/serialization/h;

    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static final synthetic d()Lkotlinx/serialization/modules/f;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/savedstate/serialization/i;->a:Lkotlinx/serialization/modules/f;

    .line 3
    return-object v0
.end method

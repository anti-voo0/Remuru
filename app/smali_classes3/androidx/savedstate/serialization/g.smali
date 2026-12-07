.class public final Landroidx/savedstate/serialization/g;
.super Ljava/lang/Object;
.source "SavedStateConfig.android.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSavedStateConfig.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedStateConfig.android.kt\nandroidx/savedstate/serialization/SavedStateConfig_androidKt\n+ 2 SerializersModuleBuilders.kt\nkotlinx/serialization/modules/SerializersModuleBuildersKt\n*L\n1#1,33:1\n31#2,2:34\n243#2:36\n243#2:37\n33#2:38\n*S KotlinDebug\n*F\n+ 1 SavedStateConfig.android.kt\nandroidx/savedstate/serialization/SavedStateConfig_androidKt\n*L\n26#1:34,2\n27#1:36\n28#1:37\n26#1:38\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0001\u0010\u0002\u00a8\u0006\u0003"
    }
    d2 = {
        "Lkotlinx/serialization/modules/f;",
        "b",
        "()Lkotlinx/serialization/modules/f;",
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
        "SMAP\nSavedStateConfig.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedStateConfig.android.kt\nandroidx/savedstate/serialization/SavedStateConfig_androidKt\n+ 2 SerializersModuleBuilders.kt\nkotlinx/serialization/modules/SerializersModuleBuildersKt\n*L\n1#1,33:1\n31#2,2:34\n243#2:36\n243#2:37\n33#2:38\n*S KotlinDebug\n*F\n+ 1 SavedStateConfig.android.kt\nandroidx/savedstate/serialization/SavedStateConfig_androidKt\n*L\n26#1:34,2\n27#1:36\n28#1:37\n26#1:38\n*E\n"
    }
.end annotation


# direct methods
.method public static synthetic a(Ljava/util/List;)Lkotlinx/serialization/j;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/savedstate/serialization/g;->c(Ljava/util/List;)Lkotlinx/serialization/j;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final b()Lkotlinx/serialization/modules/f;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lkotlinx/serialization/modules/g;

    .line 3
    invoke-direct {v0}, Lkotlinx/serialization/modules/g;-><init>()V

    .line 6
    sget-object v1, Landroidx/savedstate/serialization/serializers/p;->a:Landroidx/savedstate/serialization/serializers/p;

    .line 8
    const-class v2, Landroid/util/Size;

    .line 10
    invoke-static {v2}, Lkotlin/jvm/internal/Reflection;->d(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 13
    move-result-object v2

    .line 14
    invoke-virtual {v0, v2, v1}, Lkotlinx/serialization/modules/g;->d(Lkotlin/reflect/KClass;Lkotlinx/serialization/j;)V

    .line 17
    sget-object v1, Landroidx/savedstate/serialization/serializers/o;->a:Landroidx/savedstate/serialization/serializers/o;

    .line 19
    const-class v2, Landroid/util/SizeF;

    .line 21
    invoke-static {v2}, Lkotlin/jvm/internal/Reflection;->d(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {v0, v2, v1}, Lkotlinx/serialization/modules/g;->d(Lkotlin/reflect/KClass;Lkotlinx/serialization/j;)V

    .line 28
    const-class v1, Landroid/util/SparseArray;

    .line 30
    invoke-static {v1}, Lkotlin/jvm/internal/Reflection;->d(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 33
    move-result-object v1

    .line 34
    new-instance v2, Landroidx/savedstate/serialization/f;

    .line 36
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 39
    invoke-virtual {v0, v1, v2}, Lkotlinx/serialization/modules/g;->f(Lkotlin/reflect/KClass;Lkotlin/jvm/functions/Function1;)V

    .line 42
    invoke-virtual {v0}, Lkotlinx/serialization/modules/g;->g()Lkotlinx/serialization/modules/f;

    .line 45
    move-result-object v0

    .line 46
    return-object v0
.end method

.method private static final c(Ljava/util/List;)Lkotlinx/serialization/j;
    .locals 1

    .prologue
    .line 1
    const-string v0, "argSerializers"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Landroidx/savedstate/serialization/serializers/r;

    .line 8
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->G2(Ljava/util/List;)Ljava/lang/Object;

    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Lkotlinx/serialization/j;

    .line 14
    invoke-direct {v0, p0}, Landroidx/savedstate/serialization/serializers/r;-><init>(Lkotlinx/serialization/j;)V

    .line 17
    return-object v0
.end method

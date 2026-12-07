.class public final Lkotlinx/serialization/internal/o;
.super Ljava/lang/Object;
.source "Caching.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\u001a;\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\u0008\u0000\u0010\u00002\u001e\u0010\u0004\u001a\u001a\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u0002\u0012\u000c\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00030\u0001H\u0000\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u001aI\u0010\r\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u000c\"\u0004\u0008\u0000\u0010\u00002,\u0010\u0004\u001a(\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u0002\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000b0\n\u0012\u000c\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00030\u0008H\u0000\u00a2\u0006\u0004\u0008\r\u0010\u000e\"\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010\u0010\u00a8\u0006\u0012"
    }
    d2 = {
        "T",
        "Lkotlin/Function1;",
        "Lkotlin/reflect/KClass;",
        "Lkotlinx/serialization/j;",
        "factory",
        "Lkotlinx/serialization/internal/x2;",
        "a",
        "(Lkotlin/jvm/functions/Function1;)Lkotlinx/serialization/internal/x2;",
        "Lkotlin/Function2;",
        "",
        "",
        "Lkotlin/reflect/KType;",
        "Lkotlinx/serialization/internal/d2;",
        "b",
        "(Lkotlin/jvm/functions/Function2;)Lkotlinx/serialization/internal/d2;",
        "",
        "Z",
        "useClassValue",
        "kotlinx-serialization-core"
    }
    k = 0x2
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final a:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    :try_start_0
    const-string v0, "java.lang.ClassValue"

    .line 3
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :catchall_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    sput-boolean v0, Lkotlinx/serialization/internal/o;->a:Z

    .line 11
    return-void
.end method

.method public static final a(Lkotlin/jvm/functions/Function1;)Lkotlinx/serialization/internal/x2;
    .locals 1
    .param p0    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lkotlin/reflect/KClass<",
            "*>;+",
            "Lkotlinx/serialization/j<",
            "TT;>;>;)",
            "Lkotlinx/serialization/internal/x2<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "factory"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    sget-boolean v0, Lkotlinx/serialization/internal/o;->a:Z

    .line 8
    if-eqz v0, :cond_0

    .line 10
    new-instance v0, Lkotlinx/serialization/internal/t;

    .line 12
    invoke-direct {v0, p0}, Lkotlinx/serialization/internal/t;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 15
    return-object v0

    .line 16
    :cond_0
    new-instance v0, Lkotlinx/serialization/internal/z;

    .line 18
    invoke-direct {v0, p0}, Lkotlinx/serialization/internal/z;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 21
    return-object v0
.end method

.method public static final b(Lkotlin/jvm/functions/Function2;)Lkotlinx/serialization/internal/d2;
    .locals 1
    .param p0    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Lkotlin/reflect/KClass<",
            "Ljava/lang/Object;",
            ">;-",
            "Ljava/util/List<",
            "+",
            "Lkotlin/reflect/KType;",
            ">;+",
            "Lkotlinx/serialization/j<",
            "TT;>;>;)",
            "Lkotlinx/serialization/internal/d2<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "factory"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    sget-boolean v0, Lkotlinx/serialization/internal/o;->a:Z

    .line 8
    if-eqz v0, :cond_0

    .line 10
    new-instance v0, Lkotlinx/serialization/internal/u;

    .line 12
    invoke-direct {v0, p0}, Lkotlinx/serialization/internal/u;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 15
    return-object v0

    .line 16
    :cond_0
    new-instance v0, Lkotlinx/serialization/internal/a0;

    .line 18
    invoke-direct {v0, p0}, Lkotlinx/serialization/internal/a0;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 21
    return-object v0
.end method

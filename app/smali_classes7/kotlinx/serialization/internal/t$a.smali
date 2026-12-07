.class public final Lkotlinx/serialization/internal/t$a;
.super Ljava/lang/Object;
.source "Caching.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lkotlinx/serialization/internal/t;->a(Lkotlin/reflect/KClass;)Lkotlinx/serialization/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function0<",
        "TT;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nCaching.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Caching.kt\nkotlinx/serialization/internal/ClassValueReferences$getOrSet$2\n+ 2 Caching.kt\nkotlinx/serialization/internal/ClassValueCache\n*L\n1#1,89:1\n52#2:90\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nCaching.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Caching.kt\nkotlinx/serialization/internal/ClassValueReferences$getOrSet$2\n+ 2 Caching.kt\nkotlinx/serialization/internal/ClassValueCache\n*L\n1#1,89:1\n52#2:90\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Lkotlinx/serialization/internal/t;

.field final synthetic b:Lkotlin/reflect/KClass;


# direct methods
.method public constructor <init>(Lkotlinx/serialization/internal/t;Lkotlin/reflect/KClass;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lkotlinx/serialization/internal/t$a;->a:Lkotlinx/serialization/internal/t;

    .line 3
    iput-object p2, p0, Lkotlinx/serialization/internal/t$a;->b:Lkotlin/reflect/KClass;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lkotlinx/serialization/internal/m;

    .line 3
    iget-object v1, p0, Lkotlinx/serialization/internal/t$a;->a:Lkotlinx/serialization/internal/t;

    .line 5
    invoke-virtual {v1}, Lkotlinx/serialization/internal/t;->c()Lkotlin/jvm/functions/Function1;

    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, Lkotlinx/serialization/internal/t$a;->b:Lkotlin/reflect/KClass;

    .line 11
    invoke-interface {v1, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    move-result-object v1

    .line 15
    check-cast v1, Lkotlinx/serialization/j;

    .line 17
    invoke-direct {v0, v1}, Lkotlinx/serialization/internal/m;-><init>(Lkotlinx/serialization/j;)V

    .line 20
    return-object v0
.end method

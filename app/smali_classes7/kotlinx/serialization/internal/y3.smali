.class public final Lkotlinx/serialization/internal/y3;
.super Ljava/lang/Object;
.source "BuiltInSerializers.kt"

# interfaces
.implements Lkotlinx/serialization/j;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlinx/serialization/j<",
        "Lkotlin/uuid/Uuid;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u00c1\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00082\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u001a\u0010\u0014\u001a\u00020\u000f8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0010\u0010\u0011\u001a\u0004\u0008\u0012\u0010\u0013\u00a8\u0006\u0015"
    }
    d2 = {
        "Lkotlinx/serialization/internal/y3;",
        "Lkotlinx/serialization/j;",
        "Lkotlin/uuid/Uuid;",
        "<init>",
        "()V",
        "Lkotlinx/serialization/encoding/h;",
        "encoder",
        "value",
        "",
        "g",
        "(Lkotlinx/serialization/encoding/h;Lkotlin/uuid/Uuid;)V",
        "Lkotlinx/serialization/encoding/f;",
        "decoder",
        "f",
        "(Lkotlinx/serialization/encoding/f;)Lkotlin/uuid/Uuid;",
        "Lkotlinx/serialization/descriptors/f;",
        "b",
        "Lkotlinx/serialization/descriptors/f;",
        "a",
        "()Lkotlinx/serialization/descriptors/f;",
        "descriptor",
        "kotlinx-serialization-core"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/PublishedApi;
.end annotation

.annotation build Lkotlin/uuid/ExperimentalUuidApi;
.end annotation


# static fields
.field public static final a:Lkotlinx/serialization/internal/y3;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:Lkotlinx/serialization/descriptors/f;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Lkotlinx/serialization/internal/y3;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Lkotlinx/serialization/internal/y3;->a:Lkotlinx/serialization/internal/y3;

    .line 8
    new-instance v0, Lkotlinx/serialization/internal/s2;

    .line 10
    const-string v1, "kotlin.uuid.Uuid"

    .line 12
    sget-object v2, Lkotlinx/serialization/descriptors/e$i;->a:Lkotlinx/serialization/descriptors/e$i;

    .line 14
    invoke-direct {v0, v1, v2}, Lkotlinx/serialization/internal/s2;-><init>(Ljava/lang/String;Lkotlinx/serialization/descriptors/e;)V

    .line 17
    sput-object v0, Lkotlinx/serialization/internal/y3;->b:Lkotlinx/serialization/descriptors/f;

    .line 19
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public a()Lkotlinx/serialization/descriptors/f;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lkotlinx/serialization/internal/y3;->b:Lkotlinx/serialization/descriptors/f;

    .line 3
    return-object v0
.end method

.method public bridge synthetic b(Lkotlinx/serialization/encoding/h;Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    check-cast p2, Lkotlin/uuid/Uuid;

    .line 3
    invoke-virtual {p0, p1, p2}, Lkotlinx/serialization/internal/y3;->g(Lkotlinx/serialization/encoding/h;Lkotlin/uuid/Uuid;)V

    .line 6
    return-void
.end method

.method public bridge synthetic d(Lkotlinx/serialization/encoding/f;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lkotlinx/serialization/internal/y3;->f(Lkotlinx/serialization/encoding/f;)Lkotlin/uuid/Uuid;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public f(Lkotlinx/serialization/encoding/f;)Lkotlin/uuid/Uuid;
    .locals 1
    .param p1    # Lkotlinx/serialization/encoding/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "decoder"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    sget-object v0, Lkotlin/uuid/Uuid;->c:Lkotlin/uuid/Uuid$Companion;

    .line 8
    invoke-interface {p1}, Lkotlinx/serialization/encoding/f;->p()Ljava/lang/String;

    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {v0, p1}, Lkotlin/uuid/Uuid$Companion;->h(Ljava/lang/String;)Lkotlin/uuid/Uuid;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public g(Lkotlinx/serialization/encoding/h;Lkotlin/uuid/Uuid;)V
    .locals 1
    .param p1    # Lkotlinx/serialization/encoding/h;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/uuid/Uuid;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "encoder"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "value"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-virtual {p2}, Lkotlin/uuid/Uuid;->i()Ljava/lang/String;

    .line 14
    move-result-object p2

    .line 15
    invoke-interface {p1, p2}, Lkotlinx/serialization/encoding/h;->t(Ljava/lang/String;)V

    .line 18
    return-void
.end method

.class public final Lkotlinx/serialization/internal/x3;
.super Ljava/lang/Object;
.source "Primitives.kt"

# interfaces
.implements Lkotlinx/serialization/j;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlinx/serialization/j<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u00c1\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J \u0010\u0008\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0096\u0001\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0018\u0010\u000c\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0096\u0001\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0016X\u0096\u0005\u00a2\u0006\u0006\u001a\u0004\u0008\u000f\u0010\u0010\u00a8\u0006\u0012"
    }
    d2 = {
        "Lkotlinx/serialization/internal/x3;",
        "Lkotlinx/serialization/j;",
        "",
        "<init>",
        "()V",
        "Lkotlinx/serialization/encoding/h;",
        "encoder",
        "value",
        "g",
        "(Lkotlinx/serialization/encoding/h;Lkotlin/Unit;)V",
        "Lkotlinx/serialization/encoding/f;",
        "decoder",
        "f",
        "(Lkotlinx/serialization/encoding/f;)V",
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


# static fields
.field public static final b:Lkotlinx/serialization/internal/x3;
    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final synthetic a:Lkotlinx/serialization/internal/z1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/serialization/internal/z1<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lkotlinx/serialization/internal/x3;

    .line 3
    invoke-direct {v0}, Lkotlinx/serialization/internal/x3;-><init>()V

    .line 6
    sput-object v0, Lkotlinx/serialization/internal/x3;->b:Lkotlinx/serialization/internal/x3;

    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Lkotlinx/serialization/internal/z1;

    .line 6
    const-string v1, "kotlin.Unit"

    .line 8
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    invoke-direct {v0, v1, v2}, Lkotlinx/serialization/internal/z1;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    .line 13
    iput-object v0, p0, Lkotlinx/serialization/internal/x3;->a:Lkotlinx/serialization/internal/z1;

    .line 15
    return-void
.end method


# virtual methods
.method public a()Lkotlinx/serialization/descriptors/f;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lkotlinx/serialization/internal/x3;->a:Lkotlinx/serialization/internal/z1;

    .line 3
    invoke-virtual {v0}, Lkotlinx/serialization/internal/z1;->a()Lkotlinx/serialization/descriptors/f;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public bridge synthetic b(Lkotlinx/serialization/encoding/h;Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    check-cast p2, Lkotlin/Unit;

    .line 3
    invoke-virtual {p0, p1, p2}, Lkotlinx/serialization/internal/x3;->g(Lkotlinx/serialization/encoding/h;Lkotlin/Unit;)V

    .line 6
    return-void
.end method

.method public bridge synthetic d(Lkotlinx/serialization/encoding/f;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lkotlinx/serialization/internal/x3;->f(Lkotlinx/serialization/encoding/f;)V

    .line 4
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p1
.end method

.method public f(Lkotlinx/serialization/encoding/f;)V
    .locals 1
    .param p1    # Lkotlinx/serialization/encoding/f;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "decoder"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Lkotlinx/serialization/internal/x3;->a:Lkotlinx/serialization/internal/z1;

    .line 8
    invoke-virtual {v0, p1}, Lkotlinx/serialization/internal/z1;->d(Lkotlinx/serialization/encoding/f;)Ljava/lang/Object;

    .line 11
    return-void
.end method

.method public g(Lkotlinx/serialization/encoding/h;Lkotlin/Unit;)V
    .locals 1
    .param p1    # Lkotlinx/serialization/encoding/h;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/Unit;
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
    iget-object v0, p0, Lkotlinx/serialization/internal/x3;->a:Lkotlinx/serialization/internal/z1;

    .line 13
    invoke-virtual {v0, p1, p2}, Lkotlinx/serialization/internal/z1;->b(Lkotlinx/serialization/encoding/h;Ljava/lang/Object;)V

    .line 16
    return-void
.end method

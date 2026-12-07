.class public final Landroidx/paging/g1$d;
.super Landroidx/paging/r2$f;
.source "LegacyPageFetcher.jvmAndAndroid.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/paging/g1;-><init>(Lkotlinx/coroutines/r0;Landroidx/paging/r2$e;Landroidx/paging/w3;Lkotlinx/coroutines/m0;Lkotlinx/coroutines/m0;Landroidx/paging/g1$b;Landroidx/paging/g1$a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "androidx/paging/g1$d",
        "Landroidx/paging/r2$f;",
        "Landroidx/paging/r1;",
        "type",
        "Landroidx/paging/o1;",
        "state",
        "",
        "e",
        "(Landroidx/paging/r1;Landroidx/paging/o1;)V",
        "paging-common"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic d:Landroidx/paging/g1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/g1<",
            "TK;TV;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/paging/g1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/g1<",
            "TK;TV;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/paging/g1$d;->d:Landroidx/paging/g1;

    .line 3
    invoke-direct {p0}, Landroidx/paging/r2$f;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public e(Landroidx/paging/r1;Landroidx/paging/o1;)V
    .locals 1

    .prologue
    .line 1
    const-string v0, "type"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "state"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    iget-object v0, p0, Landroidx/paging/g1$d;->d:Landroidx/paging/g1;

    .line 13
    invoke-virtual {v0}, Landroidx/paging/g1;->i()Landroidx/paging/g1$b;

    .line 16
    move-result-object v0

    .line 17
    invoke-interface {v0, p1, p2}, Landroidx/paging/g1$b;->f(Landroidx/paging/r1;Landroidx/paging/o1;)V

    .line 20
    return-void
.end method

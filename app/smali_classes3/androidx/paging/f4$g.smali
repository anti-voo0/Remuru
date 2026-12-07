.class public final Landroidx/paging/f4$g;
.super Landroidx/paging/f4$d;
.source "PositionalDataSource.jvmAndAndroid.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/paging/f4;->I(Landroidx/paging/f4$e;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/paging/f4$d<",
        "TT;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u0008\u0012\u0004\u0012\u00028\u00000\u0001J\u001d\u0010\u0005\u001a\u00020\u00042\u000c\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "androidx/paging/f4$g",
        "Landroidx/paging/f4$d;",
        "",
        "data",
        "",
        "a",
        "(Ljava/util/List;)V",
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
.field final synthetic a:Landroidx/paging/f4$e;

.field final synthetic b:Landroidx/paging/f4;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/f4<",
            "TT;>;"
        }
    .end annotation
.end field

.field final synthetic c:Lkotlinx/coroutines/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/n<",
            "Landroidx/paging/d0$a<",
            "TT;>;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/paging/f4$e;Landroidx/paging/f4;Lkotlinx/coroutines/n;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/f4$e;",
            "Landroidx/paging/f4<",
            "TT;>;",
            "Lkotlinx/coroutines/n<",
            "-",
            "Landroidx/paging/d0$a<",
            "TT;>;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/paging/f4$g;->a:Landroidx/paging/f4$e;

    .line 3
    iput-object p2, p0, Landroidx/paging/f4$g;->b:Landroidx/paging/f4;

    .line 5
    iput-object p3, p0, Landroidx/paging/f4$g;->c:Lkotlinx/coroutines/n;

    .line 7
    invoke-direct {p0}, Landroidx/paging/f4$d;-><init>()V

    .line 10
    return-void
.end method


# virtual methods
.method public a(Ljava/util/List;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "data"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/paging/f4$g;->a:Landroidx/paging/f4$e;

    .line 8
    iget v0, v0, Landroidx/paging/f4$e;->a:I

    .line 10
    if-nez v0, :cond_0

    .line 12
    const/4 v0, 0x0

    .line 13
    :goto_0
    move-object v3, v0

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 18
    move-result-object v0

    .line 19
    goto :goto_0

    .line 20
    :goto_1
    iget-object v0, p0, Landroidx/paging/f4$g;->b:Landroidx/paging/f4;

    .line 22
    invoke-virtual {v0}, Landroidx/paging/d0;->o()Z

    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_1

    .line 28
    iget-object p1, p0, Landroidx/paging/f4$g;->c:Lkotlinx/coroutines/n;

    .line 30
    sget-object v0, Lkotlin/Result;->b:Lkotlin/Result$Companion;

    .line 32
    sget-object v0, Landroidx/paging/d0$a;->f:Landroidx/paging/d0$a$a;

    .line 34
    invoke-virtual {v0}, Landroidx/paging/d0$a$a;->b()Landroidx/paging/d0$a;

    .line 37
    move-result-object v0

    .line 38
    invoke-interface {p1, v0}, Lkotlin/coroutines/Continuation;->resumeWith(Ljava/lang/Object;)V

    .line 41
    return-void

    .line 42
    :cond_1
    iget-object v0, p0, Landroidx/paging/f4$g;->c:Lkotlinx/coroutines/n;

    .line 44
    sget-object v1, Lkotlin/Result;->b:Lkotlin/Result$Companion;

    .line 46
    new-instance v1, Landroidx/paging/d0$a;

    .line 48
    iget-object v2, p0, Landroidx/paging/f4$g;->a:Landroidx/paging/f4$e;

    .line 50
    iget v2, v2, Landroidx/paging/f4$e;->a:I

    .line 52
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 55
    move-result v4

    .line 56
    add-int/2addr v4, v2

    .line 57
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 60
    move-result-object v4

    .line 61
    const/16 v7, 0x18

    .line 63
    const/4 v8, 0x0

    .line 64
    const/4 v5, 0x0

    .line 65
    const/4 v6, 0x0

    .line 66
    move-object v2, p1

    .line 67
    invoke-direct/range {v1 .. v8}, Landroidx/paging/d0$a;-><init>(Ljava/util/List;Ljava/lang/Object;Ljava/lang/Object;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 70
    invoke-interface {v0, v1}, Lkotlin/coroutines/Continuation;->resumeWith(Ljava/lang/Object;)V

    .line 73
    return-void
.end method

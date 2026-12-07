.class public final Landroidx/paging/m5$b;
.super Landroidx/paging/b1$a;
.source "WrapperItemKeyedDataSource.jvmAndAndroid.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/paging/m5;->I(Landroidx/paging/b1$d;Landroidx/paging/b1$a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/paging/b1$a<",
        "TA;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u0008\u0012\u0004\u0012\u00028\u00000\u0001J\u001d\u0010\u0005\u001a\u00020\u00042\u000c\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "androidx/paging/m5$b",
        "Landroidx/paging/b1$a;",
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
.field final synthetic a:Landroidx/paging/b1$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/b1$a<",
            "TB;>;"
        }
    .end annotation
.end field

.field final synthetic b:Landroidx/paging/m5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/m5<",
            "TK;TA;TB;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/paging/b1$a;Landroidx/paging/m5;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/b1$a<",
            "TB;>;",
            "Landroidx/paging/m5<",
            "TK;TA;TB;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/paging/m5$b;->a:Landroidx/paging/b1$a;

    .line 3
    iput-object p2, p0, Landroidx/paging/m5$b;->b:Landroidx/paging/m5;

    .line 5
    invoke-direct {p0}, Landroidx/paging/b1$a;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public a(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+TA;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "data"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/paging/m5$b;->a:Landroidx/paging/b1$a;

    .line 8
    iget-object v1, p0, Landroidx/paging/m5$b;->b:Landroidx/paging/m5;

    .line 10
    invoke-virtual {v1, p1}, Landroidx/paging/m5;->R(Ljava/util/List;)Ljava/util/List;

    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {v0, p1}, Landroidx/paging/b1$a;->a(Ljava/util/List;)V

    .line 17
    return-void
.end method

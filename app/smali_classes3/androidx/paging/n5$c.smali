.class public final Landroidx/paging/n5$c;
.super Landroidx/paging/k2$b;
.source "WrapperPageKeyedDataSource.jvmAndAndroid.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/paging/n5;->M(Landroidx/paging/k2$c;Landroidx/paging/k2$b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/paging/k2$b<",
        "TK;TA;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u0005*\u0001\u0000\u0008\n\u0018\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0001JA\u0010\n\u001a\u00020\t2\u000c\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0008\u0010\u0007\u001a\u0004\u0018\u00018\u00002\u0008\u0010\u0008\u001a\u0004\u0018\u00018\u0000H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ1\u0010\u000c\u001a\u00020\t2\u000c\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00028\u00010\u00022\u0008\u0010\u0007\u001a\u0004\u0018\u00018\u00002\u0008\u0010\u0008\u001a\u0004\u0018\u00018\u0000H\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\r\u00a8\u0006\u000e"
    }
    d2 = {
        "androidx/paging/n5$c",
        "Landroidx/paging/k2$b;",
        "",
        "data",
        "",
        "position",
        "totalCount",
        "previousPageKey",
        "nextPageKey",
        "",
        "a",
        "(Ljava/util/List;IILjava/lang/Object;Ljava/lang/Object;)V",
        "b",
        "(Ljava/util/List;Ljava/lang/Object;Ljava/lang/Object;)V",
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
.field final synthetic a:Landroidx/paging/n5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/n5<",
            "TK;TA;TB;>;"
        }
    .end annotation
.end field

.field final synthetic b:Landroidx/paging/k2$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/k2$b<",
            "TK;TB;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/paging/n5;Landroidx/paging/k2$b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/n5<",
            "TK;TA;TB;>;",
            "Landroidx/paging/k2$b<",
            "TK;TB;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/paging/n5$c;->a:Landroidx/paging/n5;

    .line 3
    iput-object p2, p0, Landroidx/paging/n5$c;->b:Landroidx/paging/k2$b;

    .line 5
    invoke-direct {p0}, Landroidx/paging/k2$b;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public a(Ljava/util/List;IILjava/lang/Object;Ljava/lang/Object;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+TA;>;IITK;TK;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "data"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    sget-object v0, Landroidx/paging/d0;->e:Landroidx/paging/d0$b;

    .line 8
    iget-object v1, p0, Landroidx/paging/n5$c;->a:Landroidx/paging/n5;

    .line 10
    invoke-static {v1}, Landroidx/paging/n5;->S(Landroidx/paging/n5;)Li/a;

    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1, p1}, Landroidx/paging/d0$b;->a(Li/a;Ljava/util/List;)Ljava/util/List;

    .line 17
    move-result-object v3

    .line 18
    iget-object v2, p0, Landroidx/paging/n5$c;->b:Landroidx/paging/k2$b;

    .line 20
    move v4, p2

    .line 21
    move v5, p3

    .line 22
    move-object v6, p4

    .line 23
    move-object v7, p5

    .line 24
    invoke-virtual/range {v2 .. v7}, Landroidx/paging/k2$b;->a(Ljava/util/List;IILjava/lang/Object;Ljava/lang/Object;)V

    .line 27
    return-void
.end method

.method public b(Ljava/util/List;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+TA;>;TK;TK;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "data"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    sget-object v0, Landroidx/paging/d0;->e:Landroidx/paging/d0$b;

    .line 8
    iget-object v1, p0, Landroidx/paging/n5$c;->a:Landroidx/paging/n5;

    .line 10
    invoke-static {v1}, Landroidx/paging/n5;->S(Landroidx/paging/n5;)Li/a;

    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1, p1}, Landroidx/paging/d0$b;->a(Li/a;Ljava/util/List;)Ljava/util/List;

    .line 17
    move-result-object p1

    .line 18
    iget-object v0, p0, Landroidx/paging/n5$c;->b:Landroidx/paging/k2$b;

    .line 20
    invoke-virtual {v0, p1, p2, p3}, Landroidx/paging/k2$b;->b(Ljava/util/List;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 23
    return-void
.end method

.class public final Landroidx/paging/o5$a;
.super Landroidx/paging/f4$b;
.source "WrapperPositionalDataSource.jvmAndAndroid.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/paging/o5;->G(Landroidx/paging/f4$c;Landroidx/paging/f4$b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/paging/f4$b<",
        "TA;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0005*\u0001\u0000\u0008\n\u0018\u00002\u0008\u0012\u0004\u0012\u00028\u00000\u0001J-\u0010\u0008\u001a\u00020\u00072\u000c\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\tJ%\u0010\n\u001a\u00020\u00072\u000c\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "androidx/paging/o5$a",
        "Landroidx/paging/f4$b;",
        "",
        "data",
        "",
        "position",
        "totalCount",
        "",
        "b",
        "(Ljava/util/List;II)V",
        "a",
        "(Ljava/util/List;I)V",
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
.field final synthetic a:Landroidx/paging/f4$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/f4$b<",
            "TB;>;"
        }
    .end annotation
.end field

.field final synthetic b:Landroidx/paging/o5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/o5<",
            "TA;TB;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/paging/f4$b;Landroidx/paging/o5;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/f4$b<",
            "TB;>;",
            "Landroidx/paging/o5<",
            "TA;TB;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/paging/o5$a;->a:Landroidx/paging/f4$b;

    .line 3
    iput-object p2, p0, Landroidx/paging/o5$a;->b:Landroidx/paging/o5;

    .line 5
    invoke-direct {p0}, Landroidx/paging/f4$b;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public a(Ljava/util/List;I)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+TA;>;I)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "data"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/paging/o5$a;->a:Landroidx/paging/f4$b;

    .line 8
    sget-object v1, Landroidx/paging/d0;->e:Landroidx/paging/d0$b;

    .line 10
    iget-object v2, p0, Landroidx/paging/o5$a;->b:Landroidx/paging/o5;

    .line 12
    invoke-virtual {v2}, Landroidx/paging/o5;->P()Li/a;

    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v1, v2, p1}, Landroidx/paging/d0$b;->a(Li/a;Ljava/util/List;)Ljava/util/List;

    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {v0, p1, p2}, Landroidx/paging/f4$b;->a(Ljava/util/List;I)V

    .line 23
    return-void
.end method

.method public b(Ljava/util/List;II)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+TA;>;II)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "data"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/paging/o5$a;->a:Landroidx/paging/f4$b;

    .line 8
    sget-object v1, Landroidx/paging/d0;->e:Landroidx/paging/d0$b;

    .line 10
    iget-object v2, p0, Landroidx/paging/o5$a;->b:Landroidx/paging/o5;

    .line 12
    invoke-virtual {v2}, Landroidx/paging/o5;->P()Li/a;

    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v1, v2, p1}, Landroidx/paging/d0$b;->a(Li/a;Ljava/util/List;)Ljava/util/List;

    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {v0, p1, p2, p3}, Landroidx/paging/f4$b;->b(Ljava/util/List;II)V

    .line 23
    return-void
.end method

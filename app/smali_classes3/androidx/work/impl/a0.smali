.class public interface abstract Landroidx/work/impl/a0;
.super Ljava/lang/Object;
.source "StartStopToken.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/work/impl/a0$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008f\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008\u0007\u0010\u0006J\u001d\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\u00040\n2\u0006\u0010\t\u001a\u00020\u0008H&\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0013\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\u0008!0\u0001\u00a8\u0006\u0015\u00c0\u0006\u0001"
    }
    d2 = {
        "Landroidx/work/impl/a0;",
        "",
        "Landroidx/work/impl/model/p;",
        "id",
        "Landroidx/work/impl/z;",
        "e",
        "(Landroidx/work/impl/model/p;)Landroidx/work/impl/z;",
        "c",
        "",
        "workSpecId",
        "",
        "remove",
        "(Ljava/lang/String;)Ljava/util/List;",
        "",
        "b",
        "(Landroidx/work/impl/model/p;)Z",
        "Landroidx/work/impl/model/x;",
        "spec",
        "d",
        "(Landroidx/work/impl/model/x;)Landroidx/work/impl/z;",
        "a",
        "work-runtime_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final a:Landroidx/work/impl/a0$a;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/work/impl/a0$a;->a:Landroidx/work/impl/a0$a;

    .line 3
    sput-object v0, Landroidx/work/impl/a0;->a:Landroidx/work/impl/a0$a;

    .line 5
    return-void
.end method

.method public static create()Landroidx/work/impl/a0;
    .locals 1
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/work/impl/a0;->a:Landroidx/work/impl/a0$a;

    .line 3
    invoke-virtual {v0}, Landroidx/work/impl/a0$a;->a()Landroidx/work/impl/a0;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public static f(Z)Landroidx/work/impl/a0;
    .locals 1
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/work/impl/a0;->a:Landroidx/work/impl/a0$a;

    .line 3
    invoke-virtual {v0, p0}, Landroidx/work/impl/a0$a;->b(Z)Landroidx/work/impl/a0;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method


# virtual methods
.method public a(Landroidx/work/impl/model/x;)Landroidx/work/impl/z;
    .locals 1
    .param p1    # Landroidx/work/impl/model/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const-string v0, "spec"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-static {p1}, Landroidx/work/impl/model/d0;->a(Landroidx/work/impl/model/x;)Landroidx/work/impl/model/p;

    .line 9
    move-result-object p1

    .line 10
    invoke-interface {p0, p1}, Landroidx/work/impl/a0;->c(Landroidx/work/impl/model/p;)Landroidx/work/impl/z;

    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public abstract b(Landroidx/work/impl/model/p;)Z
    .param p1    # Landroidx/work/impl/model/p;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract c(Landroidx/work/impl/model/p;)Landroidx/work/impl/z;
    .param p1    # Landroidx/work/impl/model/p;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation
.end method

.method public d(Landroidx/work/impl/model/x;)Landroidx/work/impl/z;
    .locals 1
    .param p1    # Landroidx/work/impl/model/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "spec"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-static {p1}, Landroidx/work/impl/model/d0;->a(Landroidx/work/impl/model/x;)Landroidx/work/impl/model/p;

    .line 9
    move-result-object p1

    .line 10
    invoke-interface {p0, p1}, Landroidx/work/impl/a0;->e(Landroidx/work/impl/model/p;)Landroidx/work/impl/z;

    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public abstract e(Landroidx/work/impl/model/p;)Landroidx/work/impl/z;
    .param p1    # Landroidx/work/impl/model/p;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract remove(Ljava/lang/String;)Ljava/util/List;
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Landroidx/work/impl/z;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end method

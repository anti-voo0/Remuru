.class public final Landroidx/work/b1;
.super Ljava/lang/Object;
.source "WorkQuery.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/work/b1$a;,
        Landroidx/work/b1$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000f\u0018\u0000 \u00162\u00020\u0001:\u0002\u000c\u0010BI\u0008\u0000\u0012\u000e\u0008\u0002\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\u0008\u0002\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u000e\u0008\u0002\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u000e\u0008\u0002\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bR\u001d\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\r\u001a\u0004\u0008\u000e\u0010\u000fR\u001d\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0010\u0010\r\u001a\u0004\u0008\u0011\u0010\u000fR\u001d\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010\r\u001a\u0004\u0008\u0013\u0010\u000fR\u001d\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\r\u001a\u0004\u0008\u0015\u0010\u000f\u00a8\u0006\u0017"
    }
    d2 = {
        "Landroidx/work/b1;",
        "",
        "",
        "Ljava/util/UUID;",
        "ids",
        "",
        "uniqueWorkNames",
        "tags",
        "Landroidx/work/z0$c;",
        "states",
        "<init>",
        "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V",
        "a",
        "Ljava/util/List;",
        "i",
        "()Ljava/util/List;",
        "b",
        "l",
        "c",
        "k",
        "d",
        "j",
        "e",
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
.field public static final e:Landroidx/work/b1$b;
    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/util/UUID;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/work/z0$c;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/work/b1$b;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/work/b1;->e:Landroidx/work/b1$b;

    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 7

    .prologue
    .line 1
    const/16 v5, 0xf

    const/4 v6, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v6}, Landroidx/work/b1;-><init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V
    .locals 1
    .param p1    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/util/UUID;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "+",
            "Landroidx/work/z0$c;",
            ">;)V"
        }
    .end annotation

    .prologue
    const-string v0, "ids"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "uniqueWorkNames"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "tags"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "states"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/work/b1;->a:Ljava/util/List;

    .line 4
    iput-object p2, p0, Landroidx/work/b1;->b:Ljava/util/List;

    .line 5
    iput-object p3, p0, Landroidx/work/b1;->c:Ljava/util/List;

    .line 6
    iput-object p4, p0, Landroidx/work/b1;->d:Ljava/util/List;

    return-void
.end method

.method public constructor <init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p6, p5, 0x1

    if-eqz p6, :cond_0

    .line 7
    sget-object p1, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    :cond_0
    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_1

    .line 8
    sget-object p2, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    :cond_1
    and-int/lit8 p6, p5, 0x4

    if-eqz p6, :cond_2

    .line 9
    sget-object p3, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    :cond_2
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_3

    .line 10
    sget-object p4, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 11
    :cond_3
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/work/b1;-><init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V

    return-void
.end method

.method public static final a(Ljava/util/List;)Landroidx/work/b1;
    .locals 1
    .param p0    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/util/UUID;",
            ">;)",
            "Landroidx/work/b1;"
        }
    .end annotation

    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/work/b1;->e:Landroidx/work/b1$b;

    .line 3
    invoke-virtual {v0, p0}, Landroidx/work/b1$b;->a(Ljava/util/List;)Landroidx/work/b1;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final varargs b([Ljava/util/UUID;)Landroidx/work/b1;
    .locals 1
    .param p0    # [Ljava/util/UUID;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/work/b1;->e:Landroidx/work/b1$b;

    .line 3
    invoke-virtual {v0, p0}, Landroidx/work/b1$b;->b([Ljava/util/UUID;)Landroidx/work/b1;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final c(Ljava/util/List;)Landroidx/work/b1;
    .locals 1
    .param p0    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Landroidx/work/z0$c;",
            ">;)",
            "Landroidx/work/b1;"
        }
    .end annotation

    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/work/b1;->e:Landroidx/work/b1$b;

    .line 3
    invoke-virtual {v0, p0}, Landroidx/work/b1$b;->c(Ljava/util/List;)Landroidx/work/b1;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final varargs d([Landroidx/work/z0$c;)Landroidx/work/b1;
    .locals 1
    .param p0    # [Landroidx/work/z0$c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/work/b1;->e:Landroidx/work/b1$b;

    .line 3
    invoke-virtual {v0, p0}, Landroidx/work/b1$b;->d([Landroidx/work/z0$c;)Landroidx/work/b1;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final e(Ljava/util/List;)Landroidx/work/b1;
    .locals 1
    .param p0    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Landroidx/work/b1;"
        }
    .end annotation

    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/work/b1;->e:Landroidx/work/b1$b;

    .line 3
    invoke-virtual {v0, p0}, Landroidx/work/b1$b;->e(Ljava/util/List;)Landroidx/work/b1;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final varargs f([Ljava/lang/String;)Landroidx/work/b1;
    .locals 1
    .param p0    # [Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/work/b1;->e:Landroidx/work/b1$b;

    .line 3
    invoke-virtual {v0, p0}, Landroidx/work/b1$b;->f([Ljava/lang/String;)Landroidx/work/b1;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final g(Ljava/util/List;)Landroidx/work/b1;
    .locals 1
    .param p0    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Landroidx/work/b1;"
        }
    .end annotation

    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/work/b1;->e:Landroidx/work/b1$b;

    .line 3
    invoke-virtual {v0, p0}, Landroidx/work/b1$b;->g(Ljava/util/List;)Landroidx/work/b1;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final varargs h([Ljava/lang/String;)Landroidx/work/b1;
    .locals 1
    .param p0    # [Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/work/b1;->e:Landroidx/work/b1$b;

    .line 3
    invoke-virtual {v0, p0}, Landroidx/work/b1$b;->h([Ljava/lang/String;)Landroidx/work/b1;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method


# virtual methods
.method public final i()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/util/UUID;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/b1;->a:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public final j()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/work/z0$c;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/b1;->d:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public final k()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/b1;->c:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public final l()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/b1;->b:Ljava/util/List;

    .line 3
    return-object v0
.end method

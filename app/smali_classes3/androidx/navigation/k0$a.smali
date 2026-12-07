.class public final Landroidx/navigation/k0$a;
.super Ljava/lang/Object;
.source "NavArgument.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/navigation/k0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J!\u0010\u0007\u001a\u00020\u0000\"\u0004\u0008\u0000\u0010\u00042\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0017\u0010\u000e\u001a\u00020\u00002\u0008\u0010\r\u001a\u0004\u0018\u00010\u0001\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\tH\u0000\u00a2\u0006\u0004\u0008\u0011\u0010\u000cJ\r\u0010\u0013\u001a\u00020\u0012\u00a2\u0006\u0004\u0008\u0013\u0010\u0014R \u0010\u0006\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0015R\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u0016R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u0017R\u0016\u0010\u0018\u001a\u00020\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010\u0016R\u0016\u0010\u0010\u001a\u00020\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0016\u00a8\u0006\u0019"
    }
    d2 = {
        "Landroidx/navigation/k0$a;",
        "",
        "<init>",
        "()V",
        "T",
        "Landroidx/navigation/g3;",
        "type",
        "d",
        "(Landroidx/navigation/g3;)Landroidx/navigation/k0$a;",
        "",
        "isNullable",
        "c",
        "(Z)Landroidx/navigation/k0$a;",
        "defaultValue",
        "b",
        "(Ljava/lang/Object;)Landroidx/navigation/k0$a;",
        "unknownDefaultValuePresent",
        "e",
        "Landroidx/navigation/k0;",
        "a",
        "()Landroidx/navigation/k0;",
        "Landroidx/navigation/g3;",
        "Z",
        "Ljava/lang/Object;",
        "defaultValuePresent",
        "navigation-common_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private a:Landroidx/navigation/g3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/navigation/g3<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private b:Z

.field private c:Ljava/lang/Object;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private d:Z

.field private e:Z


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public final a()Landroidx/navigation/k0;
    .locals 7
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/k0$a;->a:Landroidx/navigation/g3;

    .line 3
    if-nez v0, :cond_0

    .line 5
    sget-object v0, Landroidx/navigation/g3;->c:Landroidx/navigation/g3$b;

    .line 7
    iget-object v1, p0, Landroidx/navigation/k0$a;->c:Ljava/lang/Object;

    .line 9
    invoke-virtual {v0, v1}, Landroidx/navigation/g3$b;->c(Ljava/lang/Object;)Landroidx/navigation/g3;

    .line 12
    move-result-object v0

    .line 13
    :cond_0
    move-object v2, v0

    .line 14
    new-instance v1, Landroidx/navigation/k0;

    .line 16
    iget-boolean v3, p0, Landroidx/navigation/k0$a;->b:Z

    .line 18
    iget-object v4, p0, Landroidx/navigation/k0$a;->c:Ljava/lang/Object;

    .line 20
    iget-boolean v5, p0, Landroidx/navigation/k0$a;->d:Z

    .line 22
    iget-boolean v6, p0, Landroidx/navigation/k0$a;->e:Z

    .line 24
    invoke-direct/range {v1 .. v6}, Landroidx/navigation/k0;-><init>(Landroidx/navigation/g3;ZLjava/lang/Object;ZZ)V

    .line 27
    return-object v1
.end method

.method public final b(Ljava/lang/Object;)Landroidx/navigation/k0$a;
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/navigation/k0$a;->c:Ljava/lang/Object;

    .line 3
    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, Landroidx/navigation/k0$a;->d:Z

    .line 6
    return-object p0
.end method

.method public final c(Z)Landroidx/navigation/k0$a;
    .locals 0
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/navigation/k0$a;->b:Z

    .line 3
    return-object p0
.end method

.method public final d(Landroidx/navigation/g3;)Landroidx/navigation/k0$a;
    .locals 1
    .param p1    # Landroidx/navigation/g3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/navigation/g3<",
            "TT;>;)",
            "Landroidx/navigation/k0$a;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "type"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iput-object p1, p0, Landroidx/navigation/k0$a;->a:Landroidx/navigation/g3;

    .line 8
    return-object p0
.end method

.method public final e(Z)Landroidx/navigation/k0$a;
    .locals 0
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/navigation/k0$a;->e:Z

    .line 3
    return-object p0
.end method

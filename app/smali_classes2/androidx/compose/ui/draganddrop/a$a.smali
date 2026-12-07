.class public final Landroidx/compose/ui/draganddrop/a$a;
.super Landroidx/compose/ui/node/g1;
.source "AndroidDragAndDropManager.android.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/draganddrop/a;-><init>(Lkotlin/jvm/functions/Function3;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/compose/ui/node/g1<",
        "Landroidx/compose/ui/draganddrop/f;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0013\u0010\n\u001a\u00020\u0006*\u00020\tH\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013\u00a8\u0006\u0014"
    }
    d2 = {
        "androidx/compose/ui/draganddrop/a$a",
        "Landroidx/compose/ui/node/g1;",
        "Landroidx/compose/ui/draganddrop/f;",
        "e",
        "()Landroidx/compose/ui/draganddrop/f;",
        "node",
        "",
        "f",
        "(Landroidx/compose/ui/draganddrop/f;)V",
        "Landroidx/compose/ui/platform/n2;",
        "c",
        "(Landroidx/compose/ui/platform/n2;)V",
        "",
        "hashCode",
        "()I",
        "",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "ui"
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
.field final synthetic c:Landroidx/compose/ui/draganddrop/a;


# direct methods
.method constructor <init>(Landroidx/compose/ui/draganddrop/a;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/draganddrop/a$a;->c:Landroidx/compose/ui/draganddrop/a;

    .line 3
    invoke-direct {p0}, Landroidx/compose/ui/node/g1;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public a()Landroidx/compose/ui/g0$d;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/draganddrop/a$a;->c:Landroidx/compose/ui/draganddrop/a;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/draganddrop/a;->a(Landroidx/compose/ui/draganddrop/a;)Landroidx/compose/ui/draganddrop/f;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public c(Landroidx/compose/ui/platform/n2;)V
    .locals 1

    .prologue
    .line 1
    const-string v0, "RootDragAndDropNode"

    .line 3
    invoke-virtual {p1, v0}, Landroidx/compose/ui/platform/n2;->d(Ljava/lang/String;)V

    .line 6
    return-void
.end method

.method public bridge synthetic d(Landroidx/compose/ui/g0$d;)V
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/draganddrop/f;

    .line 3
    return-void
.end method

.method public e()Landroidx/compose/ui/draganddrop/f;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/draganddrop/a$a;->c:Landroidx/compose/ui/draganddrop/a;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/draganddrop/a;->a(Landroidx/compose/ui/draganddrop/a;)Landroidx/compose/ui/draganddrop/f;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    if-ne p1, p0, :cond_0

    .line 3
    const/4 p1, 0x1

    .line 4
    return p1

    .line 5
    :cond_0
    const/4 p1, 0x0

    .line 6
    return p1
.end method

.method public f(Landroidx/compose/ui/draganddrop/f;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public hashCode()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/draganddrop/a$a;->c:Landroidx/compose/ui/draganddrop/a;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/draganddrop/a;->a(Landroidx/compose/ui/draganddrop/a;)Landroidx/compose/ui/draganddrop/f;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 10
    move-result v0

    .line 11
    return v0
.end method

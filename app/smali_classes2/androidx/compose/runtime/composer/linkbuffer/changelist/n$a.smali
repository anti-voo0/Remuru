.class public final Landroidx/compose/runtime/composer/linkbuffer/changelist/n$a;
.super Ljava/lang/Object;
.source "Operations.kt"

# interfaces
.implements Landroidx/compose/runtime/composer/linkbuffer/changelist/i;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/runtime/composer/linkbuffer/changelist/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u001b\u0010\n\u001a\u00020\u00072\n\u0010\t\u001a\u00060\u0007j\u0002`\u0008H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ#\u0010\u000e\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010\u000c2\u000c\u0010\t\u001a\u0008\u0012\u0004\u0012\u00028\u00000\rH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u0016\u0010\u0014\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u0013R\u0016\u0010\u0015\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0013R\u0011\u0010\u001a\u001a\u00020\u00188F\u00a2\u0006\u0006\u001a\u0004\u0008\u0016\u0010\u0019\u00a8\u0006\u001b"
    }
    d2 = {
        "Landroidx/compose/runtime/composer/linkbuffer/changelist/n$a;",
        "Landroidx/compose/runtime/composer/linkbuffer/changelist/i;",
        "<init>",
        "(Landroidx/compose/runtime/composer/linkbuffer/changelist/n;)V",
        "",
        "d",
        "()Z",
        "",
        "Landroidx/compose/runtime/composer/linkbuffer/changelist/IntParameter;",
        "parameter",
        "getInt",
        "(I)I",
        "T",
        "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$s;",
        "a",
        "(I)Ljava/lang/Object;",
        "",
        "b",
        "()Ljava/lang/String;",
        "I",
        "opIdx",
        "intIdx",
        "c",
        "objIdx",
        "Landroidx/compose/runtime/composer/linkbuffer/changelist/f;",
        "()Landroidx/compose/runtime/composer/linkbuffer/changelist/f;",
        "operation",
        "runtime"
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
.field private a:I

.field private b:I

.field private c:I

.field final synthetic d:Landroidx/compose/runtime/composer/linkbuffer/changelist/n;


# direct methods
.method public constructor <init>(Landroidx/compose/runtime/composer/linkbuffer/changelist/n;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n$a;->d:Landroidx/compose/runtime/composer/linkbuffer/changelist/n;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public a(I)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(I)TT;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n$a;->d:Landroidx/compose/runtime/composer/linkbuffer/changelist/n;

    .line 3
    iget-object v0, v0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->g:[Ljava/lang/Object;

    .line 5
    iget v1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n$a;->c:I

    .line 7
    add-int/2addr v1, p1

    .line 8
    aget-object p1, v0, v1

    .line 10
    return-object p1
.end method

.method public final b()Ljava/lang/String;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n$a;->d:Landroidx/compose/runtime/composer/linkbuffer/changelist/n;

    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 5
    const-string v2, "operation["

    .line 7
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    iget v2, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n$a;->a:I

    .line 12
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 15
    const-string v2, "] = "

    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    const-string v2, ""

    .line 22
    invoke-static {v0, p0, v2}, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->d(Landroidx/compose/runtime/composer/linkbuffer/changelist/n;Landroidx/compose/runtime/composer/linkbuffer/changelist/n$a;Ljava/lang/String;)Ljava/lang/String;

    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    move-result-object v0

    .line 33
    return-object v0
.end method

.method public final c()Landroidx/compose/runtime/composer/linkbuffer/changelist/f;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n$a;->d:Landroidx/compose/runtime/composer/linkbuffer/changelist/n;

    .line 3
    iget-object v0, v0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->c:[Landroidx/compose/runtime/composer/linkbuffer/changelist/f;

    .line 5
    iget v1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n$a;->a:I

    .line 7
    aget-object v0, v0, v1

    .line 9
    return-object v0
.end method

.method public final d()Z
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n$a;->a:I

    .line 3
    iget-object v1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n$a;->d:Landroidx/compose/runtime/composer/linkbuffer/changelist/n;

    .line 5
    iget v1, v1, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->d:I

    .line 7
    const/4 v2, 0x0

    .line 8
    if-lt v0, v1, :cond_0

    .line 10
    return v2

    .line 11
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/n$a;->c()Landroidx/compose/runtime/composer/linkbuffer/changelist/f;

    .line 14
    move-result-object v0

    .line 15
    iget v1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n$a;->b:I

    .line 17
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/f;->d()I

    .line 20
    move-result v3

    .line 21
    add-int/2addr v3, v1

    .line 22
    iput v3, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n$a;->b:I

    .line 24
    iget v1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n$a;->c:I

    .line 26
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/changelist/f;->f()I

    .line 29
    move-result v0

    .line 30
    add-int/2addr v0, v1

    .line 31
    iput v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n$a;->c:I

    .line 33
    iget v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n$a;->a:I

    .line 35
    const/4 v1, 0x1

    .line 36
    add-int/2addr v0, v1

    .line 37
    iput v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n$a;->a:I

    .line 39
    iget-object v3, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n$a;->d:Landroidx/compose/runtime/composer/linkbuffer/changelist/n;

    .line 41
    iget v3, v3, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->d:I

    .line 43
    if-ge v0, v3, :cond_1

    .line 45
    return v1

    .line 46
    :cond_1
    return v2
.end method

.method public getInt(I)I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n$a;->d:Landroidx/compose/runtime/composer/linkbuffer/changelist/n;

    .line 3
    iget-object v0, v0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n;->e:[I

    .line 5
    iget v1, p0, Landroidx/compose/runtime/composer/linkbuffer/changelist/n$a;->b:I

    .line 7
    add-int/2addr v1, p1

    .line 8
    aget p1, v0, v1

    .line 10
    return p1
.end method

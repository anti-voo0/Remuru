.class public final Lg0/j;
.super Lg0/a;
.source "PersistentVectorIterator.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lg0/a<",
        "TT;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0001\u0018\u0000*\u0006\u0008\u0000\u0010\u0001 \u00012\u0008\u0012\u0004\u0012\u00028\u00000\u0002B=\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0010\u0010\r\u001a\u00028\u0000H\u0096\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00028\u0000H\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u000eR\u001a\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0011R\u001a\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00128\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0014\u00a8\u0006\u0016"
    }
    d2 = {
        "Lg0/j;",
        "T",
        "Lg0/a;",
        "",
        "",
        "root",
        "tail",
        "",
        "index",
        "size",
        "trieHeight",
        "<init>",
        "([Ljava/lang/Object;[Ljava/lang/Object;III)V",
        "next",
        "()Ljava/lang/Object;",
        "previous",
        "d",
        "[Ljava/lang/Object;",
        "Lg0/n;",
        "e",
        "Lg0/n;",
        "trieIterator",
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


# static fields
.field public static final f:I = 0x8


# instance fields
.field private final d:[Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[TT;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Lg0/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lg0/n<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>([Ljava/lang/Object;[Ljava/lang/Object;III)V
    .locals 0
    .param p1    # [Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # [Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/Object;",
            "[TT;III)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p3, p4}, Lg0/a;-><init>(II)V

    .line 4
    iput-object p2, p0, Lg0/j;->d:[Ljava/lang/Object;

    .line 6
    invoke-static {p4}, Lg0/o;->d(I)I

    .line 9
    move-result p2

    .line 10
    if-le p3, p2, :cond_0

    .line 12
    move p3, p2

    .line 13
    :cond_0
    new-instance p4, Lg0/n;

    .line 15
    invoke-direct {p4, p1, p3, p2, p5}, Lg0/n;-><init>([Ljava/lang/Object;III)V

    .line 18
    iput-object p4, p0, Lg0/j;->e:Lg0/n;

    .line 20
    return-void
.end method


# virtual methods
.method public next()Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lg0/a;->a()V

    .line 4
    iget-object v0, p0, Lg0/j;->e:Lg0/n;

    .line 6
    invoke-virtual {v0}, Lg0/a;->hasNext()Z

    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 12
    invoke-virtual {p0}, Lg0/a;->c()I

    .line 15
    move-result v0

    .line 16
    add-int/lit8 v0, v0, 0x1

    .line 18
    invoke-virtual {p0, v0}, Lg0/a;->e(I)V

    .line 21
    iget-object v0, p0, Lg0/j;->e:Lg0/n;

    .line 23
    invoke-virtual {v0}, Lg0/n;->next()Ljava/lang/Object;

    .line 26
    move-result-object v0

    .line 27
    return-object v0

    .line 28
    :cond_0
    iget-object v0, p0, Lg0/j;->d:[Ljava/lang/Object;

    .line 30
    invoke-virtual {p0}, Lg0/a;->c()I

    .line 33
    move-result v1

    .line 34
    add-int/lit8 v2, v1, 0x1

    .line 36
    invoke-virtual {p0, v2}, Lg0/a;->e(I)V

    .line 39
    iget-object v2, p0, Lg0/j;->e:Lg0/n;

    .line 41
    invoke-virtual {v2}, Lg0/a;->d()I

    .line 44
    move-result v2

    .line 45
    sub-int/2addr v1, v2

    .line 46
    aget-object v0, v0, v1

    .line 48
    return-object v0
.end method

.method public previous()Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lg0/a;->b()V

    .line 4
    invoke-virtual {p0}, Lg0/a;->c()I

    .line 7
    move-result v0

    .line 8
    iget-object v1, p0, Lg0/j;->e:Lg0/n;

    .line 10
    invoke-virtual {v1}, Lg0/a;->d()I

    .line 13
    move-result v1

    .line 14
    if-le v0, v1, :cond_0

    .line 16
    iget-object v0, p0, Lg0/j;->d:[Ljava/lang/Object;

    .line 18
    invoke-virtual {p0}, Lg0/a;->c()I

    .line 21
    move-result v1

    .line 22
    add-int/lit8 v1, v1, -0x1

    .line 24
    invoke-virtual {p0, v1}, Lg0/a;->e(I)V

    .line 27
    invoke-virtual {p0}, Lg0/a;->c()I

    .line 30
    move-result v1

    .line 31
    iget-object v2, p0, Lg0/j;->e:Lg0/n;

    .line 33
    invoke-virtual {v2}, Lg0/a;->d()I

    .line 36
    move-result v2

    .line 37
    sub-int/2addr v1, v2

    .line 38
    aget-object v0, v0, v1

    .line 40
    return-object v0

    .line 41
    :cond_0
    invoke-virtual {p0}, Lg0/a;->c()I

    .line 44
    move-result v0

    .line 45
    add-int/lit8 v0, v0, -0x1

    .line 47
    invoke-virtual {p0, v0}, Lg0/a;->e(I)V

    .line 50
    iget-object v0, p0, Lg0/j;->e:Lg0/n;

    .line 52
    invoke-virtual {v0}, Lg0/n;->previous()Ljava/lang/Object;

    .line 55
    move-result-object v0

    .line 56
    return-object v0
.end method

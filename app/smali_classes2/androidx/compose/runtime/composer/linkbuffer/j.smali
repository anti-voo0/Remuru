.class public final Landroidx/compose/runtime/composer/linkbuffer/j;
.super Ljava/lang/Object;
.source "KeyInfo.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0008\u0015\u0008\u0001\u0018\u00002\u00020\u0001B7\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0001\u0012\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006\u0012\u0006\u0010\u0008\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\r\u001a\u0004\u0008\u000e\u0010\u000fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00018\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0010\u0010\u0011\u001a\u0004\u0008\u0012\u0010\u0013R\u001b\u0010\u0007\u001a\u00060\u0005j\u0002`\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0015\u001a\u0004\u0008\u0010\u0010\u0016R\u0017\u0010\u0008\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0017\u0010\r\u001a\u0004\u0008\u0018\u0010\u000fR\u0017\u0010\t\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010\r\u001a\u0004\u0008\u0014\u0010\u000fR\u0012\u0010\u0019\u001a\u00020\u00028\u00c6\u0002\u00a2\u0006\u0006\u001a\u0004\u0008\u000c\u0010\u000fR\u0011\u0010\u001a\u001a\u00020\u00018F\u00a2\u0006\u0006\u001a\u0004\u0008\u0017\u0010\u0013\u00a8\u0006\u001b"
    }
    d2 = {
        "Landroidx/compose/runtime/composer/linkbuffer/j;",
        "",
        "",
        "key",
        "objectKey",
        "",
        "Landroidx/compose/runtime/composer/linkbuffer/GroupHandle;",
        "handle",
        "nodes",
        "index",
        "<init>",
        "(ILjava/lang/Object;JII)V",
        "a",
        "I",
        "e",
        "()I",
        "b",
        "Ljava/lang/Object;",
        "g",
        "()Ljava/lang/Object;",
        "c",
        "J",
        "()J",
        "d",
        "f",
        "address",
        "joinedKey",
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
.field private final a:I

.field private final b:Ljava/lang/Object;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final c:J

.field private final d:I

.field private final e:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(ILjava/lang/Object;JII)V
    .locals 0
    .param p2    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/runtime/composer/linkbuffer/j;->a:I

    .line 6
    iput-object p2, p0, Landroidx/compose/runtime/composer/linkbuffer/j;->b:Ljava/lang/Object;

    .line 8
    iput-wide p3, p0, Landroidx/compose/runtime/composer/linkbuffer/j;->c:J

    .line 10
    iput p5, p0, Landroidx/compose/runtime/composer/linkbuffer/j;->d:I

    .line 12
    iput p6, p0, Landroidx/compose/runtime/composer/linkbuffer/j;->e:I

    .line 14
    return-void
.end method


# virtual methods
.method public final a()I
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/runtime/composer/linkbuffer/j;->c:J

    .line 3
    long-to-int v0, v0

    .line 4
    return v0
.end method

.method public final b()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/runtime/composer/linkbuffer/j;->c:J

    .line 3
    return-wide v0
.end method

.method public final c()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/linkbuffer/j;->e:I

    .line 3
    return v0
.end method

.method public final d()Ljava/lang/Object;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/j;->b:Ljava/lang/Object;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    new-instance v0, Landroidx/compose/runtime/h3;

    .line 7
    iget v1, p0, Landroidx/compose/runtime/composer/linkbuffer/j;->a:I

    .line 9
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    move-result-object v1

    .line 13
    iget-object v2, p0, Landroidx/compose/runtime/composer/linkbuffer/j;->b:Ljava/lang/Object;

    .line 15
    invoke-direct {v0, v1, v2}, Landroidx/compose/runtime/h3;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 18
    return-object v0

    .line 19
    :cond_0
    iget v0, p0, Landroidx/compose/runtime/composer/linkbuffer/j;->a:I

    .line 21
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 24
    move-result-object v0

    .line 25
    return-object v0
.end method

.method public final e()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/linkbuffer/j;->a:I

    .line 3
    return v0
.end method

.method public final f()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/linkbuffer/j;->d:I

    .line 3
    return v0
.end method

.method public final g()Ljava/lang/Object;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/j;->b:Ljava/lang/Object;

    .line 3
    return-object v0
.end method

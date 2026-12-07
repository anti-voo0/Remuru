.class public final Landroidx/compose/runtime/a3;
.super Ljava/lang/Object;
.source "Stack.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u0015\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u000c\n\u0002\u0010\u000b\n\u0002\u0008\u000c\u0008\u0001\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\r\u0010\u000c\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0011\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0012\u0010\rJ\r\u0010\u0013\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0013\u0010\rJ\u0015\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0015\u0010\u0010J\u0010\u0010\u0017\u001a\u00020\u0016H\u0086\u0008\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0016H\u0086\u0008\u00a2\u0006\u0004\u0008\u0019\u0010\u0018J\r\u0010\u001a\u001a\u00020\t\u00a2\u0006\u0004\u0008\u001a\u0010\u0003J\u0015\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u001b\u0010\u0010R\u0016\u0010\u001d\u001a\u00020\u00048\u0000@\u0000X\u0081\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010\u001cR\u0016\u0010 \u001a\u00020\u00078\u0000@\u0000X\u0081\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010\u001fR\u0012\u0010!\u001a\u00020\u00078\u00c6\u0002\u00a2\u0006\u0006\u001a\u0004\u0008\u001e\u0010\r\u00a8\u0006\""
    }
    d2 = {
        "Landroidx/compose/runtime/a3;",
        "",
        "<init>",
        "()V",
        "",
        "m",
        "()[I",
        "",
        "value",
        "",
        "l",
        "(I)V",
        "j",
        "()I",
        "default",
        "k",
        "(I)I",
        "i",
        "f",
        "h",
        "index",
        "g",
        "",
        "d",
        "()Z",
        "e",
        "a",
        "c",
        "[I",
        "slots",
        "b",
        "I",
        "tos",
        "size",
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
.field public static final c:I = 0x8


# instance fields
.field public a:[I
    .annotation build Lkotlin/jvm/JvmField;
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field public b:I
    .annotation build Lkotlin/jvm/JvmField;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/16 v0, 0xa

    .line 6
    new-array v0, v0, [I

    .line 8
    iput-object v0, p0, Landroidx/compose/runtime/a3;->a:[I

    .line 10
    return-void
.end method

.method private final m()[I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/a3;->a:[I

    .line 3
    array-length v1, v0

    .line 4
    mul-int/lit8 v1, v1, 0x2

    .line 6
    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([II)[I

    .line 9
    move-result-object v0

    .line 10
    const-string v1, "copyOf(...)"

    .line 12
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    iput-object v0, p0, Landroidx/compose/runtime/a3;->a:[I

    .line 17
    return-object v0
.end method


# virtual methods
.method public final a()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Landroidx/compose/runtime/a3;->b:I

    .line 4
    return-void
.end method

.method public final b()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/a3;->b:I

    .line 3
    return v0
.end method

.method public final c(I)I
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/a3;->a:[I

    .line 3
    array-length v1, v0

    .line 4
    iget v2, p0, Landroidx/compose/runtime/a3;->b:I

    .line 6
    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x0

    .line 11
    :goto_0
    if-ge v2, v1, :cond_1

    .line 13
    aget v3, v0, v2

    .line 15
    if-ne v3, p1, :cond_0

    .line 17
    return v2

    .line 18
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    const/4 p1, -0x1

    .line 22
    return p1
.end method

.method public final d()Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/a3;->b:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public final e()Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/a3;->b:I

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public final f()I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/a3;->a:[I

    .line 3
    iget v1, p0, Landroidx/compose/runtime/a3;->b:I

    .line 5
    add-int/lit8 v1, v1, -0x1

    .line 7
    aget v0, v0, v1

    .line 9
    return v0
.end method

.method public final g(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/a3;->a:[I

    .line 3
    aget p1, v0, p1

    .line 5
    return p1
.end method

.method public final h()I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/a3;->a:[I

    .line 3
    iget v1, p0, Landroidx/compose/runtime/a3;->b:I

    .line 5
    add-int/lit8 v1, v1, -0x2

    .line 7
    aget v0, v0, v1

    .line 9
    return v0
.end method

.method public final i(I)I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/a3;->b:I

    .line 3
    add-int/lit8 v0, v0, -0x1

    .line 5
    if-ltz v0, :cond_0

    .line 7
    iget-object p1, p0, Landroidx/compose/runtime/a3;->a:[I

    .line 9
    aget p1, p1, v0

    .line 11
    :cond_0
    return p1
.end method

.method public final j()I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/a3;->a:[I

    .line 3
    iget v1, p0, Landroidx/compose/runtime/a3;->b:I

    .line 5
    add-int/lit8 v1, v1, -0x1

    .line 7
    iput v1, p0, Landroidx/compose/runtime/a3;->b:I

    .line 9
    aget v0, v0, v1

    .line 11
    return v0
.end method

.method public final k(I)I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/a3;->b:I

    .line 3
    if-lez v0, :cond_0

    .line 5
    iget-object p1, p0, Landroidx/compose/runtime/a3;->a:[I

    .line 7
    add-int/lit8 v0, v0, -0x1

    .line 9
    iput v0, p0, Landroidx/compose/runtime/a3;->b:I

    .line 11
    aget p1, p1, v0

    .line 13
    :cond_0
    return p1
.end method

.method public final l(I)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/a3;->a:[I

    .line 3
    iget v1, p0, Landroidx/compose/runtime/a3;->b:I

    .line 5
    array-length v2, v0

    .line 6
    if-lt v1, v2, :cond_0

    .line 8
    invoke-direct {p0}, Landroidx/compose/runtime/a3;->m()[I

    .line 11
    move-result-object v0

    .line 12
    :cond_0
    iget v1, p0, Landroidx/compose/runtime/a3;->b:I

    .line 14
    add-int/lit8 v2, v1, 0x1

    .line 16
    iput v2, p0, Landroidx/compose/runtime/a3;->b:I

    .line 18
    aput p1, v0, v1

    .line 20
    return-void
.end method

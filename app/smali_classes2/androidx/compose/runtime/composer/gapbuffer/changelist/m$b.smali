.class public final Landroidx/compose/runtime/composer/gapbuffer/changelist/m$b;
.super Ljava/lang/Object;
.source "Operations.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/runtime/composer/gapbuffer/changelist/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nOperations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operations.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operations$WriteScope\n+ 2 Operations.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operations\n*L\n1#1,644:1\n357#2:645\n360#2:646\n357#2:647\n357#2:648\n357#2:649\n363#2:650\n357#2:651\n357#2:652\n357#2:653\n357#2:654\n*S KotlinDebug\n*F\n+ 1 Operations.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operations$WriteScope\n*L\n368#1:645\n379#1:646\n379#1:647\n397#1:648\n421#1:649\n437#1:650\n437#1:651\n455#1:652\n482#1:653\n514#1:654\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J$\u0010\u000b\u001a\u00020\n2\n\u0010\u0008\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010\t\u001a\u00020\u0006H\u0086\u0008\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ8\u0010\u0011\u001a\u00020\n2\n\u0010\r\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010\u000e\u001a\u00020\u00062\n\u0010\u000f\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010\u0010\u001a\u00020\u0006H\u0086\u0008\u00a2\u0006\u0004\u0008\u0011\u0010\u0012JL\u0010\u0015\u001a\u00020\n2\n\u0010\r\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010\u000e\u001a\u00020\u00062\n\u0010\u000f\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010\u0010\u001a\u00020\u00062\n\u0010\u0013\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010\u0014\u001a\u00020\u0006H\u0086\u0008\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J)\u0010\u0019\u001a\u00020\n\"\u0004\u0008\u0000\u0010\u00172\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00182\u0006\u0010\t\u001a\u00028\u0000\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJE\u0010\u001c\u001a\u00020\n\"\u0004\u0008\u0000\u0010\u0017\"\u0004\u0008\u0001\u0010\u001b2\u000c\u0010\r\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00182\u0006\u0010\u000e\u001a\u00028\u00002\u000c\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00028\u00010\u00182\u0006\u0010\u0010\u001a\u00028\u0001\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJa\u0010\u001f\u001a\u00020\n\"\u0004\u0008\u0000\u0010\u0017\"\u0004\u0008\u0001\u0010\u001b\"\u0004\u0008\u0002\u0010\u001e2\u000c\u0010\r\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00182\u0006\u0010\u000e\u001a\u00028\u00002\u000c\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00028\u00010\u00182\u0006\u0010\u0010\u001a\u00028\u00012\u000c\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00028\u00020\u00182\u0006\u0010\u0014\u001a\u00028\u0002\u00a2\u0006\u0004\u0008\u001f\u0010 J}\u0010$\u001a\u00020\n\"\u0004\u0008\u0000\u0010\u0017\"\u0004\u0008\u0001\u0010\u001b\"\u0004\u0008\u0002\u0010\u001e\"\u0004\u0008\u0003\u0010!2\u000c\u0010\r\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00182\u0006\u0010\u000e\u001a\u00028\u00002\u000c\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00028\u00010\u00182\u0006\u0010\u0010\u001a\u00028\u00012\u000c\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00028\u00020\u00182\u0006\u0010\u0014\u001a\u00028\u00022\u000c\u0010\"\u001a\u0008\u0012\u0004\u0012\u00028\u00030\u00182\u0006\u0010#\u001a\u00028\u0003\u00a2\u0006\u0004\u0008$\u0010%J\u0010\u0010\'\u001a\u00020&H\u00d6\u0001\u00a2\u0006\u0004\u0008\'\u0010(J\u0010\u0010)\u001a\u00020\u0006H\u00d6\u0001\u00a2\u0006\u0004\u0008)\u0010*J\u001a\u0010-\u001a\u00020,2\u0008\u0010+\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003\u00a2\u0006\u0004\u0008-\u0010.R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008/\u00100R\u0011\u00104\u001a\u0002018F\u00a2\u0006\u0006\u001a\u0004\u00082\u00103\u0088\u0001\u0003\u0092\u0001\u00020\u0002\u00a8\u00065"
    }
    d2 = {
        "Landroidx/compose/runtime/composer/gapbuffer/changelist/m$b;",
        "",
        "Landroidx/compose/runtime/composer/gapbuffer/changelist/m;",
        "stack",
        "b",
        "(Landroidx/compose/runtime/composer/gapbuffer/changelist/m;)Landroidx/compose/runtime/composer/gapbuffer/changelist/m;",
        "",
        "Landroidx/compose/runtime/composer/gapbuffer/changelist/IntParameter;",
        "parameter",
        "value",
        "",
        "g",
        "(Landroidx/compose/runtime/composer/gapbuffer/changelist/m;II)V",
        "parameter1",
        "value1",
        "parameter2",
        "value2",
        "h",
        "(Landroidx/compose/runtime/composer/gapbuffer/changelist/m;IIII)V",
        "parameter3",
        "value3",
        "i",
        "(Landroidx/compose/runtime/composer/gapbuffer/changelist/m;IIIIII)V",
        "T",
        "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$t;",
        "j",
        "(Landroidx/compose/runtime/composer/gapbuffer/changelist/m;ILjava/lang/Object;)V",
        "U",
        "k",
        "(Landroidx/compose/runtime/composer/gapbuffer/changelist/m;ILjava/lang/Object;ILjava/lang/Object;)V",
        "V",
        "l",
        "(Landroidx/compose/runtime/composer/gapbuffer/changelist/m;ILjava/lang/Object;ILjava/lang/Object;ILjava/lang/Object;)V",
        "W",
        "parameter4",
        "value4",
        "m",
        "(Landroidx/compose/runtime/composer/gapbuffer/changelist/m;ILjava/lang/Object;ILjava/lang/Object;ILjava/lang/Object;ILjava/lang/Object;)V",
        "",
        "toString",
        "()Ljava/lang/String;",
        "hashCode",
        "()I",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "a",
        "Landroidx/compose/runtime/composer/gapbuffer/changelist/m;",
        "Landroidx/compose/runtime/composer/gapbuffer/changelist/e;",
        "e",
        "(Landroidx/compose/runtime/composer/gapbuffer/changelist/m;)Landroidx/compose/runtime/composer/gapbuffer/changelist/e;",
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

.annotation runtime Lkotlin/jvm/JvmInline;
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nOperations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operations.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operations$WriteScope\n+ 2 Operations.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operations\n*L\n1#1,644:1\n357#2:645\n360#2:646\n357#2:647\n357#2:648\n357#2:649\n363#2:650\n357#2:651\n357#2:652\n357#2:653\n357#2:654\n*S KotlinDebug\n*F\n+ 1 Operations.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operations$WriteScope\n*L\n368#1:645\n379#1:646\n379#1:647\n397#1:648\n421#1:649\n437#1:650\n437#1:651\n455#1:652\n482#1:653\n514#1:654\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Landroidx/compose/runtime/composer/gapbuffer/changelist/m;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method private synthetic constructor <init>(Landroidx/compose/runtime/composer/gapbuffer/changelist/m;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/m$b;->a:Landroidx/compose/runtime/composer/gapbuffer/changelist/m;

    .line 6
    return-void
.end method

.method public static final synthetic a(Landroidx/compose/runtime/composer/gapbuffer/changelist/m;)Landroidx/compose/runtime/composer/gapbuffer/changelist/m$b;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/composer/gapbuffer/changelist/m$b;

    .line 3
    invoke-direct {v0, p0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/m$b;-><init>(Landroidx/compose/runtime/composer/gapbuffer/changelist/m;)V

    .line 6
    return-object v0
.end method

.method public static b(Landroidx/compose/runtime/composer/gapbuffer/changelist/m;)Landroidx/compose/runtime/composer/gapbuffer/changelist/m;
    .locals 0
    .param p0    # Landroidx/compose/runtime/composer/gapbuffer/changelist/m;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    return-object p0
.end method

.method public static c(Landroidx/compose/runtime/composer/gapbuffer/changelist/m;Ljava/lang/Object;)Z
    .locals 2

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/compose/runtime/composer/gapbuffer/changelist/m$b;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    check-cast p1, Landroidx/compose/runtime/composer/gapbuffer/changelist/m$b;

    .line 9
    iget-object p1, p1, Landroidx/compose/runtime/composer/gapbuffer/changelist/m$b;->a:Landroidx/compose/runtime/composer/gapbuffer/changelist/m;

    .line 11
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    move-result p0

    .line 15
    if-nez p0, :cond_1

    .line 17
    return v1

    .line 18
    :cond_1
    const/4 p0, 0x1

    .line 19
    return p0
.end method

.method public static final d(Landroidx/compose/runtime/composer/gapbuffer/changelist/m;Landroidx/compose/runtime/composer/gapbuffer/changelist/m;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final e(Landroidx/compose/runtime/composer/gapbuffer/changelist/m;)Landroidx/compose/runtime/composer/gapbuffer/changelist/e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->b:[Landroidx/compose/runtime/composer/gapbuffer/changelist/e;

    .line 3
    iget p0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->c:I

    .line 5
    add-int/lit8 p0, p0, -0x1

    .line 7
    aget-object p0, v0, p0

    .line 9
    return-object p0
.end method

.method public static f(Landroidx/compose/runtime/composer/gapbuffer/changelist/m;)I
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final g(Landroidx/compose/runtime/composer/gapbuffer/changelist/m;II)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->d:[I

    .line 3
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->e:I

    .line 5
    iget-object v2, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->b:[Landroidx/compose/runtime/composer/gapbuffer/changelist/e;

    .line 7
    iget p0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->c:I

    .line 9
    add-int/lit8 p0, p0, -0x1

    .line 11
    aget-object p0, v2, p0

    .line 13
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/e;->d()I

    .line 16
    move-result p0

    .line 17
    sub-int/2addr v1, p0

    .line 18
    add-int/2addr v1, p1

    .line 19
    aput p2, v0, v1

    .line 21
    return-void
.end method

.method public static final h(Landroidx/compose/runtime/composer/gapbuffer/changelist/m;IIII)V
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->e:I

    .line 3
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->b:[Landroidx/compose/runtime/composer/gapbuffer/changelist/e;

    .line 5
    iget v2, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->c:I

    .line 7
    add-int/lit8 v2, v2, -0x1

    .line 9
    aget-object v1, v1, v2

    .line 11
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/gapbuffer/changelist/e;->d()I

    .line 14
    move-result v1

    .line 15
    sub-int/2addr v0, v1

    .line 16
    iget-object p0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->d:[I

    .line 18
    add-int/2addr p1, v0

    .line 19
    aput p2, p0, p1

    .line 21
    add-int/2addr v0, p3

    .line 22
    aput p4, p0, v0

    .line 24
    return-void
.end method

.method public static final i(Landroidx/compose/runtime/composer/gapbuffer/changelist/m;IIIIII)V
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->e:I

    .line 3
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->b:[Landroidx/compose/runtime/composer/gapbuffer/changelist/e;

    .line 5
    iget v2, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->c:I

    .line 7
    add-int/lit8 v2, v2, -0x1

    .line 9
    aget-object v1, v1, v2

    .line 11
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/gapbuffer/changelist/e;->d()I

    .line 14
    move-result v1

    .line 15
    sub-int/2addr v0, v1

    .line 16
    iget-object p0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->d:[I

    .line 18
    add-int/2addr p1, v0

    .line 19
    aput p2, p0, p1

    .line 21
    add-int/2addr p3, v0

    .line 22
    aput p4, p0, p3

    .line 24
    add-int/2addr v0, p5

    .line 25
    aput p6, p0, v0

    .line 27
    return-void
.end method

.method public static final j(Landroidx/compose/runtime/composer/gapbuffer/changelist/m;ILjava/lang/Object;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/compose/runtime/composer/gapbuffer/changelist/m;",
            "ITT;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->f:[Ljava/lang/Object;

    .line 3
    iget v1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->g:I

    .line 5
    iget-object v2, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->b:[Landroidx/compose/runtime/composer/gapbuffer/changelist/e;

    .line 7
    iget p0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->c:I

    .line 9
    add-int/lit8 p0, p0, -0x1

    .line 11
    aget-object p0, v2, p0

    .line 13
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/e;->f()I

    .line 16
    move-result p0

    .line 17
    sub-int/2addr v1, p0

    .line 18
    add-int/2addr v1, p1

    .line 19
    aput-object p2, v0, v1

    .line 21
    return-void
.end method

.method public static final k(Landroidx/compose/runtime/composer/gapbuffer/changelist/m;ILjava/lang/Object;ILjava/lang/Object;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "U:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/compose/runtime/composer/gapbuffer/changelist/m;",
            "ITT;ITU;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->g:I

    .line 3
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->b:[Landroidx/compose/runtime/composer/gapbuffer/changelist/e;

    .line 5
    iget v2, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->c:I

    .line 7
    add-int/lit8 v2, v2, -0x1

    .line 9
    aget-object v1, v1, v2

    .line 11
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/gapbuffer/changelist/e;->f()I

    .line 14
    move-result v1

    .line 15
    sub-int/2addr v0, v1

    .line 16
    iget-object p0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->f:[Ljava/lang/Object;

    .line 18
    add-int/2addr p1, v0

    .line 19
    aput-object p2, p0, p1

    .line 21
    add-int/2addr v0, p3

    .line 22
    aput-object p4, p0, v0

    .line 24
    return-void
.end method

.method public static final l(Landroidx/compose/runtime/composer/gapbuffer/changelist/m;ILjava/lang/Object;ILjava/lang/Object;ILjava/lang/Object;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "U:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/compose/runtime/composer/gapbuffer/changelist/m;",
            "ITT;ITU;ITV;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->g:I

    .line 3
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->b:[Landroidx/compose/runtime/composer/gapbuffer/changelist/e;

    .line 5
    iget v2, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->c:I

    .line 7
    add-int/lit8 v2, v2, -0x1

    .line 9
    aget-object v1, v1, v2

    .line 11
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/gapbuffer/changelist/e;->f()I

    .line 14
    move-result v1

    .line 15
    sub-int/2addr v0, v1

    .line 16
    iget-object p0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->f:[Ljava/lang/Object;

    .line 18
    add-int/2addr p1, v0

    .line 19
    aput-object p2, p0, p1

    .line 21
    add-int/2addr p3, v0

    .line 22
    aput-object p4, p0, p3

    .line 24
    add-int/2addr v0, p5

    .line 25
    aput-object p6, p0, v0

    .line 27
    return-void
.end method

.method public static final m(Landroidx/compose/runtime/composer/gapbuffer/changelist/m;ILjava/lang/Object;ILjava/lang/Object;ILjava/lang/Object;ILjava/lang/Object;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "U:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            "W:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/compose/runtime/composer/gapbuffer/changelist/m;",
            "ITT;ITU;ITV;ITW;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->g:I

    .line 3
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->b:[Landroidx/compose/runtime/composer/gapbuffer/changelist/e;

    .line 5
    iget v2, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->c:I

    .line 7
    add-int/lit8 v2, v2, -0x1

    .line 9
    aget-object v1, v1, v2

    .line 11
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/gapbuffer/changelist/e;->f()I

    .line 14
    move-result v1

    .line 15
    sub-int/2addr v0, v1

    .line 16
    iget-object p0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->f:[Ljava/lang/Object;

    .line 18
    add-int/2addr p1, v0

    .line 19
    aput-object p2, p0, p1

    .line 21
    add-int/2addr p3, v0

    .line 22
    aput-object p4, p0, p3

    .line 24
    add-int/2addr p5, v0

    .line 25
    aput-object p6, p0, p5

    .line 27
    add-int/2addr v0, p7

    .line 28
    aput-object p8, p0, v0

    .line 30
    return-void
.end method

.method public static n(Landroidx/compose/runtime/composer/gapbuffer/changelist/m;)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "WriteScope(stack="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    const/16 p0, 0x29

    .line 13
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 16
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/m$b;->a:Landroidx/compose/runtime/composer/gapbuffer/changelist/m;

    .line 3
    invoke-static {v0, p1}, Landroidx/compose/runtime/composer/gapbuffer/changelist/m$b;->c(Landroidx/compose/runtime/composer/gapbuffer/changelist/m;Ljava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public hashCode()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/m$b;->a:Landroidx/compose/runtime/composer/gapbuffer/changelist/m;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final synthetic o()Landroidx/compose/runtime/composer/gapbuffer/changelist/m;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/m$b;->a:Landroidx/compose/runtime/composer/gapbuffer/changelist/m;

    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/m$b;->a:Landroidx/compose/runtime/composer/gapbuffer/changelist/m;

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/m$b;->n(Landroidx/compose/runtime/composer/gapbuffer/changelist/m;)Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

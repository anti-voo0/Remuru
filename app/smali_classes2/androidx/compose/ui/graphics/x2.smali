.class public final Landroidx/compose/ui/graphics/x2;
.super Landroidx/compose/ui/graphics/f5;
.source "Brush.kt"


# annotations
.annotation build Landroidx/compose/runtime/z2;
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\n\u0008\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u001b\u0010\u000c\u001a\u00060\nj\u0002`\u000b2\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018R\u0017\u0010\u0002\u001a\u00020\u00018\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0019\u0010\u001a\u001a\u0004\u0008\u0019\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00018\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001c\u0010\u001a\u001a\u0004\u0008\u001c\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001d\u0010\u001e\u001a\u0004\u0008\u001f\u0010\u0015\u00a8\u0006 "
    }
    d2 = {
        "Landroidx/compose/ui/graphics/x2;",
        "Landroidx/compose/ui/graphics/f5;",
        "dstBrush",
        "srcBrush",
        "Landroidx/compose/ui/graphics/n1;",
        "blendMode",
        "<init>",
        "(Landroidx/compose/ui/graphics/f5;Landroidx/compose/ui/graphics/f5;ILkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "Lo0/n;",
        "size",
        "Landroid/graphics/Shader;",
        "Landroidx/compose/ui/graphics/Shader;",
        "d",
        "(J)Landroid/graphics/Shader;",
        "",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "",
        "hashCode",
        "()I",
        "",
        "toString",
        "()Ljava/lang/String;",
        "i",
        "Landroidx/compose/ui/graphics/f5;",
        "()Landroidx/compose/ui/graphics/f5;",
        "j",
        "k",
        "I",
        "h",
        "ui-graphics"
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
.field public static final l:I


# instance fields
.field private final i:Landroidx/compose/ui/graphics/f5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final j:Landroidx/compose/ui/graphics/f5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final k:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private constructor <init>(Landroidx/compose/ui/graphics/f5;Landroidx/compose/ui/graphics/f5;I)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Landroidx/compose/ui/graphics/f5;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/compose/ui/graphics/x2;->i:Landroidx/compose/ui/graphics/f5;

    .line 4
    iput-object p2, p0, Landroidx/compose/ui/graphics/x2;->j:Landroidx/compose/ui/graphics/f5;

    .line 5
    iput p3, p0, Landroidx/compose/ui/graphics/x2;->k:I

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/ui/graphics/f5;Landroidx/compose/ui/graphics/f5;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/ui/graphics/x2;-><init>(Landroidx/compose/ui/graphics/f5;Landroidx/compose/ui/graphics/f5;I)V

    return-void
.end method


# virtual methods
.method public d(J)Landroid/graphics/Shader;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/x2;->i:Landroidx/compose/ui/graphics/f5;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/compose/ui/graphics/f5;->d(J)Landroid/graphics/Shader;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Landroidx/compose/ui/graphics/x2;->j:Landroidx/compose/ui/graphics/f5;

    .line 9
    invoke-virtual {v1, p1, p2}, Landroidx/compose/ui/graphics/f5;->d(J)Landroid/graphics/Shader;

    .line 12
    move-result-object p1

    .line 13
    iget p2, p0, Landroidx/compose/ui/graphics/x2;->k:I

    .line 15
    invoke-static {v0, p1, p2}, Landroidx/compose/ui/graphics/h1;->a(Landroid/graphics/Shader;Landroid/graphics/Shader;I)Landroid/graphics/Shader;

    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Landroidx/compose/ui/graphics/x2;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    iget-object v1, p0, Landroidx/compose/ui/graphics/x2;->i:Landroidx/compose/ui/graphics/f5;

    .line 13
    check-cast p1, Landroidx/compose/ui/graphics/x2;

    .line 15
    iget-object v3, p1, Landroidx/compose/ui/graphics/x2;->i:Landroidx/compose/ui/graphics/f5;

    .line 17
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_2

    .line 23
    return v2

    .line 24
    :cond_2
    iget-object v1, p0, Landroidx/compose/ui/graphics/x2;->j:Landroidx/compose/ui/graphics/f5;

    .line 26
    iget-object v3, p1, Landroidx/compose/ui/graphics/x2;->j:Landroidx/compose/ui/graphics/f5;

    .line 28
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_3

    .line 34
    return v2

    .line 35
    :cond_3
    iget v1, p0, Landroidx/compose/ui/graphics/x2;->k:I

    .line 37
    iget p1, p1, Landroidx/compose/ui/graphics/x2;->k:I

    .line 39
    if-ne v1, p1, :cond_4

    .line 41
    return v0

    .line 42
    :cond_4
    return v2
.end method

.method public final h()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/graphics/x2;->k:I

    .line 3
    return v0
.end method

.method public hashCode()I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/x2;->i:Landroidx/compose/ui/graphics/f5;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 9
    iget-object v1, p0, Landroidx/compose/ui/graphics/x2;->j:Landroidx/compose/ui/graphics/f5;

    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 14
    move-result v1

    .line 15
    add-int/2addr v1, v0

    .line 16
    mul-int/lit8 v1, v1, 0x1f

    .line 18
    iget v0, p0, Landroidx/compose/ui/graphics/x2;->k:I

    .line 20
    invoke-static {v0}, Ljava/lang/Integer;->hashCode(I)I

    .line 23
    move-result v0

    .line 24
    add-int/2addr v0, v1

    .line 25
    return v0
.end method

.method public final i()Landroidx/compose/ui/graphics/f5;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/x2;->i:Landroidx/compose/ui/graphics/f5;

    .line 3
    return-object v0
.end method

.method public final j()Landroidx/compose/ui/graphics/f5;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/x2;->j:Landroidx/compose/ui/graphics/f5;

    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "CompositeShaderBrush(dstBrush="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/compose/ui/graphics/x2;->i:Landroidx/compose/ui/graphics/f5;

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 13
    const-string v1, ", srcBrush="

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    iget-object v1, p0, Landroidx/compose/ui/graphics/x2;->j:Landroidx/compose/ui/graphics/f5;

    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 23
    const-string v1, ", blendMode="

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    iget v1, p0, Landroidx/compose/ui/graphics/x2;->k:I

    .line 30
    invoke-static {v1}, Landroidx/compose/ui/graphics/n1;->I(I)Ljava/lang/String;

    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 37
    const/16 v1, 0x29

    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 42
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    move-result-object v0

    .line 46
    return-object v0
.end method

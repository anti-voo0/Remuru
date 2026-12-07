.class public abstract Landroidx/window/h;
.super Ljava/lang/Object;
.source "WindowSdkExtensions.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/window/h$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008&\u0018\u0000 \u00122\u00020\u0001:\u0001\rB\t\u0008\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0001\u0010\u0005\u001a\u00020\u0004H\u0000\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0000\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR\u001a\u0010\u0011\u001a\u00020\u00048WX\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\r\u0010\u000e\u001a\u0004\u0008\u000f\u0010\u0010\u00a8\u0006\u0013"
    }
    d2 = {
        "Landroidx/window/h;",
        "",
        "<init>",
        "()V",
        "",
        "version",
        "",
        "e",
        "(I)V",
        "Lkotlin/ranges/IntRange;",
        "range",
        "f",
        "(Lkotlin/ranges/IntRange;)V",
        "a",
        "I",
        "c",
        "()I",
        "extensionVersion",
        "b",
        "window_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final b:Landroidx/window/h$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static c:Landroidx/window/i;
    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/window/h$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/window/h;->b:Landroidx/window/h$a;

    .line 8
    sget-object v0, Landroidx/window/a;->a:Landroidx/window/a;

    .line 10
    sput-object v0, Landroidx/window/h;->c:Landroidx/window/i;

    .line 12
    return-void
.end method

.method public constructor <init>()V
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    sget-object v0, Landroidx/window/core/h;->a:Landroidx/window/core/h;

    .line 6
    invoke-virtual {v0}, Landroidx/window/core/h;->a()I

    .line 9
    move-result v0

    .line 10
    iput v0, p0, Landroidx/window/h;->a:I

    .line 12
    return-void
.end method

.method public static final synthetic a()Landroidx/window/i;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/window/h;->c:Landroidx/window/i;

    .line 3
    return-object v0
.end method

.method public static final synthetic b(Landroidx/window/i;)V
    .locals 0

    .prologue
    .line 1
    sput-object p0, Landroidx/window/h;->c:Landroidx/window/i;

    .line 3
    return-void
.end method

.method public static final d()Landroidx/window/h;
    .locals 1
    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/window/h;->b:Landroidx/window/h$a;

    .line 3
    invoke-virtual {v0}, Landroidx/window/h$a;->a()Landroidx/window/h;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method


# virtual methods
.method public c()I
    .locals 1
    .annotation build Landroidx/annotation/g0;
        from = 0x0L
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/window/h;->a:I

    .line 3
    return v0
.end method

.method public final e(I)V
    .locals 3
    .param p1    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x1L
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/window/h;->c()I

    .line 4
    move-result v0

    .line 5
    if-lt v0, p1, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 10
    const-string v1, "This API requires extension version "

    .line 12
    const-string v2, ", but the device is on "

    .line 14
    invoke-static {v1, p1, v2}, Landroidx/camera/camera2/internal/o3;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p0}, Landroidx/window/h;->c()I

    .line 21
    move-result v1

    .line 22
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 25
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    move-result-object p1

    .line 29
    invoke-direct {v0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 32
    throw v0
.end method

.method public final f(Lkotlin/ranges/IntRange;)V
    .locals 3
    .param p1    # Lkotlin/ranges/IntRange;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "range"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Lkotlin/ranges/IntProgression;->j()I

    .line 9
    move-result v0

    .line 10
    invoke-virtual {p1}, Lkotlin/ranges/IntProgression;->l()I

    .line 13
    move-result v1

    .line 14
    invoke-virtual {p0}, Landroidx/window/h;->c()I

    .line 17
    move-result v2

    .line 18
    if-gt v0, v2, :cond_0

    .line 20
    if-gt v2, v1, :cond_0

    .line 22
    return-void

    .line 23
    :cond_0
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 25
    new-instance v1, Ljava/lang/StringBuilder;

    .line 27
    const-string v2, "This API requires extension version "

    .line 29
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 32
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 35
    const-string p1, ", but the device is on "

    .line 37
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    invoke-virtual {p0}, Landroidx/window/h;->c()I

    .line 43
    move-result p1

    .line 44
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 47
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    move-result-object p1

    .line 51
    invoke-direct {v0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 54
    throw v0
.end method

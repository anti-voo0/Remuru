.class public final Landroidx/compose/ui/platform/b$c;
.super Landroidx/compose/ui/platform/b$a;
.source "AccessibilityIterators.android.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/ui/platform/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/platform/b$c$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0015\n\u0002\u0008\u0007\u0008\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0013B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001f\u0010\u0008\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\u0014R\u0016\u0010\r\u001a\u00020\u000c8\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u0019"
    }
    d2 = {
        "Landroidx/compose/ui/platform/b$c;",
        "Landroidx/compose/ui/platform/b$a;",
        "<init>",
        "()V",
        "",
        "lineNumber",
        "Landroidx/compose/ui/text/style/k;",
        "direction",
        "i",
        "(ILandroidx/compose/ui/text/style/k;)I",
        "",
        "text",
        "Landroidx/compose/ui/text/m4;",
        "layoutResult",
        "",
        "j",
        "(Ljava/lang/String;Landroidx/compose/ui/text/m4;)V",
        "current",
        "",
        "a",
        "(I)[I",
        "b",
        "d",
        "Landroidx/compose/ui/text/m4;",
        "e",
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


# static fields
.field public static final e:Landroidx/compose/ui/platform/b$c$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final f:I = 0x8

.field private static g:Landroidx/compose/ui/platform/b$c;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private static final h:Landroidx/compose/ui/text/style/k;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final i:Landroidx/compose/ui/text/style/k;
    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private d:Landroidx/compose/ui/text/m4;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/platform/b$c$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/ui/platform/b$c;->e:Landroidx/compose/ui/platform/b$c$a;

    .line 8
    sget-object v0, Landroidx/compose/ui/text/style/k;->Rtl:Landroidx/compose/ui/text/style/k;

    .line 10
    sput-object v0, Landroidx/compose/ui/platform/b$c;->h:Landroidx/compose/ui/text/style/k;

    .line 12
    sget-object v0, Landroidx/compose/ui/text/style/k;->Ltr:Landroidx/compose/ui/text/style/k;

    .line 14
    sput-object v0, Landroidx/compose/ui/platform/b$c;->i:Landroidx/compose/ui/text/style/k;

    .line 16
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Landroidx/compose/ui/platform/b$a;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/platform/b$c;-><init>()V

    return-void
.end method

.method public static final synthetic g()Landroidx/compose/ui/platform/b$c;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/platform/b$c;->g:Landroidx/compose/ui/platform/b$c;

    .line 3
    return-object v0
.end method

.method public static final synthetic h(Landroidx/compose/ui/platform/b$c;)V
    .locals 0

    .prologue
    .line 1
    sput-object p0, Landroidx/compose/ui/platform/b$c;->g:Landroidx/compose/ui/platform/b$c;

    .line 3
    return-void
.end method

.method private final i(ILandroidx/compose/ui/text/style/k;)I
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/b$c;->d:Landroidx/compose/ui/text/m4;

    .line 3
    const-string v1, "layoutResult"

    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v0, :cond_4

    .line 8
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/m4;->v(I)I

    .line 11
    move-result v0

    .line 12
    iget-object v3, p0, Landroidx/compose/ui/platform/b$c;->d:Landroidx/compose/ui/text/m4;

    .line 14
    if-eqz v3, :cond_3

    .line 16
    invoke-virtual {v3, v0}, Landroidx/compose/ui/text/m4;->z(I)Landroidx/compose/ui/text/style/k;

    .line 19
    move-result-object v0

    .line 20
    if-eq p2, v0, :cond_1

    .line 22
    iget-object p2, p0, Landroidx/compose/ui/platform/b$c;->d:Landroidx/compose/ui/text/m4;

    .line 24
    if-eqz p2, :cond_0

    .line 26
    invoke-virtual {p2, p1}, Landroidx/compose/ui/text/m4;->v(I)I

    .line 29
    move-result p1

    .line 30
    return p1

    .line 31
    :cond_0
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 34
    throw v2

    .line 35
    :cond_1
    iget-object p2, p0, Landroidx/compose/ui/platform/b$c;->d:Landroidx/compose/ui/text/m4;

    .line 37
    if-eqz p2, :cond_2

    .line 39
    const/4 v0, 0x0

    .line 40
    const/4 v1, 0x2

    .line 41
    invoke-static {p2, p1, v0, v1, v2}, Landroidx/compose/ui/text/m4;->q(Landroidx/compose/ui/text/m4;IZILjava/lang/Object;)I

    .line 44
    move-result p1

    .line 45
    add-int/lit8 p1, p1, -0x1

    .line 47
    return p1

    .line 48
    :cond_2
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 51
    throw v2

    .line 52
    :cond_3
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 55
    throw v2

    .line 56
    :cond_4
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 59
    throw v2
.end method


# virtual methods
.method public a(I)[I
    .locals 4
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/platform/b$a;->d()Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-gtz v0, :cond_0

    .line 12
    return-object v1

    .line 13
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/platform/b$a;->d()Ljava/lang/String;

    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 20
    move-result v0

    .line 21
    if-lt p1, v0, :cond_1

    .line 23
    return-object v1

    .line 24
    :cond_1
    const-string v0, "layoutResult"

    .line 26
    if-gez p1, :cond_3

    .line 28
    iget-object p1, p0, Landroidx/compose/ui/platform/b$c;->d:Landroidx/compose/ui/text/m4;

    .line 30
    if-eqz p1, :cond_2

    .line 32
    const/4 v2, 0x0

    .line 33
    invoke-virtual {p1, v2}, Landroidx/compose/ui/text/m4;->r(I)I

    .line 36
    move-result p1

    .line 37
    goto :goto_0

    .line 38
    :cond_2
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 41
    throw v1

    .line 42
    :cond_3
    iget-object v2, p0, Landroidx/compose/ui/platform/b$c;->d:Landroidx/compose/ui/text/m4;

    .line 44
    if-eqz v2, :cond_7

    .line 46
    invoke-virtual {v2, p1}, Landroidx/compose/ui/text/m4;->r(I)I

    .line 49
    move-result v2

    .line 50
    sget-object v3, Landroidx/compose/ui/platform/b$c;->h:Landroidx/compose/ui/text/style/k;

    .line 52
    invoke-direct {p0, v2, v3}, Landroidx/compose/ui/platform/b$c;->i(ILandroidx/compose/ui/text/style/k;)I

    .line 55
    move-result v3

    .line 56
    if-ne v3, p1, :cond_4

    .line 58
    move p1, v2

    .line 59
    goto :goto_0

    .line 60
    :cond_4
    add-int/lit8 p1, v2, 0x1

    .line 62
    :goto_0
    iget-object v2, p0, Landroidx/compose/ui/platform/b$c;->d:Landroidx/compose/ui/text/m4;

    .line 64
    if-eqz v2, :cond_6

    .line 66
    invoke-virtual {v2}, Landroidx/compose/ui/text/m4;->o()I

    .line 69
    move-result v0

    .line 70
    if-lt p1, v0, :cond_5

    .line 72
    return-object v1

    .line 73
    :cond_5
    sget-object v0, Landroidx/compose/ui/platform/b$c;->h:Landroidx/compose/ui/text/style/k;

    .line 75
    invoke-direct {p0, p1, v0}, Landroidx/compose/ui/platform/b$c;->i(ILandroidx/compose/ui/text/style/k;)I

    .line 78
    move-result v0

    .line 79
    sget-object v1, Landroidx/compose/ui/platform/b$c;->i:Landroidx/compose/ui/text/style/k;

    .line 81
    invoke-direct {p0, p1, v1}, Landroidx/compose/ui/platform/b$c;->i(ILandroidx/compose/ui/text/style/k;)I

    .line 84
    move-result p1

    .line 85
    add-int/lit8 p1, p1, 0x1

    .line 87
    invoke-virtual {p0, v0, p1}, Landroidx/compose/ui/platform/b$a;->c(II)[I

    .line 90
    move-result-object p1

    .line 91
    return-object p1

    .line 92
    :cond_6
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 95
    throw v1

    .line 96
    :cond_7
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 99
    throw v1
.end method

.method public b(I)[I
    .locals 3
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/platform/b$a;->d()Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-gtz v0, :cond_0

    .line 12
    return-object v1

    .line 13
    :cond_0
    if-gtz p1, :cond_1

    .line 15
    return-object v1

    .line 16
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/ui/platform/b$a;->d()Ljava/lang/String;

    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 23
    move-result v0

    .line 24
    const-string v2, "layoutResult"

    .line 26
    if-le p1, v0, :cond_3

    .line 28
    iget-object p1, p0, Landroidx/compose/ui/platform/b$c;->d:Landroidx/compose/ui/text/m4;

    .line 30
    if-eqz p1, :cond_2

    .line 32
    invoke-virtual {p0}, Landroidx/compose/ui/platform/b$a;->d()Ljava/lang/String;

    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 39
    move-result v0

    .line 40
    invoke-virtual {p1, v0}, Landroidx/compose/ui/text/m4;->r(I)I

    .line 43
    move-result p1

    .line 44
    goto :goto_0

    .line 45
    :cond_2
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 48
    throw v1

    .line 49
    :cond_3
    iget-object v0, p0, Landroidx/compose/ui/platform/b$c;->d:Landroidx/compose/ui/text/m4;

    .line 51
    if-eqz v0, :cond_6

    .line 53
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/m4;->r(I)I

    .line 56
    move-result v0

    .line 57
    sget-object v2, Landroidx/compose/ui/platform/b$c;->i:Landroidx/compose/ui/text/style/k;

    .line 59
    invoke-direct {p0, v0, v2}, Landroidx/compose/ui/platform/b$c;->i(ILandroidx/compose/ui/text/style/k;)I

    .line 62
    move-result v2

    .line 63
    add-int/lit8 v2, v2, 0x1

    .line 65
    if-ne v2, p1, :cond_4

    .line 67
    move p1, v0

    .line 68
    goto :goto_0

    .line 69
    :cond_4
    add-int/lit8 p1, v0, -0x1

    .line 71
    :goto_0
    if-gez p1, :cond_5

    .line 73
    return-object v1

    .line 74
    :cond_5
    sget-object v0, Landroidx/compose/ui/platform/b$c;->h:Landroidx/compose/ui/text/style/k;

    .line 76
    invoke-direct {p0, p1, v0}, Landroidx/compose/ui/platform/b$c;->i(ILandroidx/compose/ui/text/style/k;)I

    .line 79
    move-result v0

    .line 80
    sget-object v1, Landroidx/compose/ui/platform/b$c;->i:Landroidx/compose/ui/text/style/k;

    .line 82
    invoke-direct {p0, p1, v1}, Landroidx/compose/ui/platform/b$c;->i(ILandroidx/compose/ui/text/style/k;)I

    .line 85
    move-result p1

    .line 86
    add-int/lit8 p1, p1, 0x1

    .line 88
    invoke-virtual {p0, v0, p1}, Landroidx/compose/ui/platform/b$a;->c(II)[I

    .line 91
    move-result-object p1

    .line 92
    return-object p1

    .line 93
    :cond_6
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 96
    throw v1
.end method

.method public final j(Ljava/lang/String;Landroidx/compose/ui/text/m4;)V
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/text/m4;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/platform/b$a;->a:Ljava/lang/String;

    .line 3
    iput-object p2, p0, Landroidx/compose/ui/platform/b$c;->d:Landroidx/compose/ui/text/m4;

    .line 5
    return-void
.end method

.class public final Landroidx/activity/j0;
.super Ljava/lang/Object;
.source "EdgeToEdge.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nEdgeToEdge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EdgeToEdge.kt\nandroidx/activity/EdgeToEdge\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,366:1\n1#2:367\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\'\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0001H\u0007\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\" \u0010\u000e\u001a\u00020\u00078\u0000X\u0081\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0008\u0010\t\u0012\u0004\u0008\u000c\u0010\r\u001a\u0004\u0008\n\u0010\u000b\" \u0010\u0012\u001a\u00020\u00078\u0000X\u0081\u0004\u00a2\u0006\u0012\n\u0004\u0008\u000f\u0010\t\u0012\u0004\u0008\u0011\u0010\r\u001a\u0004\u0008\u0010\u0010\u000b\"\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u0014\u00a8\u0006\u0016"
    }
    d2 = {
        "Landroidx/activity/ComponentActivity;",
        "Landroidx/activity/u1;",
        "statusBarStyle",
        "navigationBarStyle",
        "",
        "c",
        "(Landroidx/activity/ComponentActivity;Landroidx/activity/u1;Landroidx/activity/u1;)V",
        "",
        "a",
        "I",
        "g",
        "()I",
        "h",
        "()V",
        "DefaultLightScrim",
        "b",
        "e",
        "f",
        "DefaultDarkScrim",
        "Landroidx/activity/u0;",
        "Landroidx/activity/u0;",
        "Impl",
        "activity"
    }
    k = 0x2
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/JvmName;
    name = "EdgeToEdge"
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nEdgeToEdge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EdgeToEdge.kt\nandroidx/activity/EdgeToEdge\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,366:1\n1#2:367\n*E\n"
    }
.end annotation


# static fields
.field private static final a:I

.field private static final b:I

.field private static c:Landroidx/activity/u0;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    const/16 v0, 0xe6

    .line 3
    const/16 v1, 0xff

    .line 5
    invoke-static {v0, v1, v1, v1}, Landroid/graphics/Color;->argb(IIII)I

    .line 8
    move-result v0

    .line 9
    sput v0, Landroidx/activity/j0;->a:I

    .line 11
    const/16 v0, 0x80

    .line 13
    const/16 v1, 0x1b

    .line 15
    invoke-static {v0, v1, v1, v1}, Landroid/graphics/Color;->argb(IIII)I

    .line 18
    move-result v0

    .line 19
    sput v0, Landroidx/activity/j0;->b:I

    .line 21
    return-void
.end method

.method public static final a(Landroidx/activity/ComponentActivity;)V
    .locals 2
    .param p0    # Landroidx/activity/ComponentActivity;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lkotlin/jvm/JvmName;
        name = "enable"
    .end annotation

    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const/4 v0, 0x0

    .line 7
    const/4 v1, 0x3

    .line 8
    invoke-static {p0, v0, v0, v1, v0}, Landroidx/activity/j0;->d(Landroidx/activity/ComponentActivity;Landroidx/activity/u1;Landroidx/activity/u1;ILjava/lang/Object;)V

    .line 11
    return-void
.end method

.method public static final b(Landroidx/activity/ComponentActivity;Landroidx/activity/u1;)V
    .locals 2
    .param p0    # Landroidx/activity/ComponentActivity;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/activity/u1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lkotlin/jvm/JvmName;
        name = "enable"
    .end annotation

    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "statusBarStyle"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const/4 v0, 0x0

    .line 12
    const/4 v1, 0x2

    .line 13
    invoke-static {p0, p1, v0, v1, v0}, Landroidx/activity/j0;->d(Landroidx/activity/ComponentActivity;Landroidx/activity/u1;Landroidx/activity/u1;ILjava/lang/Object;)V

    .line 16
    return-void
.end method

.method public static final c(Landroidx/activity/ComponentActivity;Landroidx/activity/u1;Landroidx/activity/u1;)V
    .locals 8
    .param p0    # Landroidx/activity/ComponentActivity;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/activity/u1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/activity/u1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lkotlin/jvm/JvmName;
        name = "enable"
    .end annotation

    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "statusBarStyle"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "navigationBarStyle"

    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 23
    move-result-object v5

    .line 24
    const-string v0, "getDecorView(...)"

    .line 26
    invoke-static {v5, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    invoke-virtual {p1}, Landroidx/activity/u1;->e()Lkotlin/jvm/functions/Function1;

    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v5}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 36
    move-result-object v1

    .line 37
    const-string v2, "getResources(...)"

    .line 39
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    move-result-object v0

    .line 46
    check-cast v0, Ljava/lang/Boolean;

    .line 48
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 51
    move-result v6

    .line 52
    invoke-virtual {p2}, Landroidx/activity/u1;->e()Lkotlin/jvm/functions/Function1;

    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {v5}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 59
    move-result-object v1

    .line 60
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 63
    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 66
    move-result-object v0

    .line 67
    check-cast v0, Ljava/lang/Boolean;

    .line 69
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 72
    move-result v7

    .line 73
    sget-object v0, Landroidx/activity/j0;->c:Landroidx/activity/u0;

    .line 75
    if-nez v0, :cond_4

    .line 77
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 79
    const/16 v1, 0x23

    .line 81
    if-lt v0, v1, :cond_0

    .line 83
    new-instance v0, Landroidx/activity/s0;

    .line 85
    invoke-direct {v0}, Landroidx/activity/t0;-><init>()V

    .line 88
    goto :goto_0

    .line 89
    :cond_0
    const/16 v1, 0x1e

    .line 91
    if-lt v0, v1, :cond_1

    .line 93
    new-instance v0, Landroidx/activity/r0;

    .line 95
    invoke-direct {v0}, Landroidx/activity/t0;-><init>()V

    .line 98
    goto :goto_0

    .line 99
    :cond_1
    const/16 v1, 0x1d

    .line 101
    if-lt v0, v1, :cond_2

    .line 103
    new-instance v0, Landroidx/activity/q0;

    .line 105
    invoke-direct {v0}, Landroidx/activity/t0;-><init>()V

    .line 108
    goto :goto_0

    .line 109
    :cond_2
    const/16 v1, 0x1c

    .line 111
    if-lt v0, v1, :cond_3

    .line 113
    new-instance v0, Landroidx/activity/n0;

    .line 115
    invoke-direct {v0}, Landroidx/activity/t0;-><init>()V

    .line 118
    goto :goto_0

    .line 119
    :cond_3
    new-instance v0, Landroidx/activity/l0;

    .line 121
    invoke-direct {v0}, Landroidx/activity/t0;-><init>()V

    .line 124
    :goto_0
    sput-object v0, Landroidx/activity/j0;->c:Landroidx/activity/u0;

    .line 126
    :cond_4
    move-object v1, v0

    .line 127
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 130
    move-result-object v4

    .line 131
    const-string v0, "getWindow(...)"

    .line 133
    invoke-static {v4, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 136
    move-object v2, p1

    .line 137
    move-object v3, p2

    .line 138
    invoke-interface/range {v1 .. v7}, Landroidx/activity/u0;->b(Landroidx/activity/u1;Landroidx/activity/u1;Landroid/view/Window;Landroid/view/View;ZZ)V

    .line 141
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 144
    move-result-object p0

    .line 145
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 148
    invoke-interface {v1, p0}, Landroidx/activity/u0;->a(Landroid/view/Window;)V

    .line 151
    return-void
.end method

.method public static synthetic d(Landroidx/activity/ComponentActivity;Landroidx/activity/u1;Landroidx/activity/u1;ILjava/lang/Object;)V
    .locals 6

    .prologue
    .line 1
    and-int/lit8 p4, p3, 0x1

    .line 3
    if-eqz p4, :cond_0

    .line 5
    sget-object v0, Landroidx/activity/u1;->e:Landroidx/activity/u1$a;

    .line 7
    const/4 v4, 0x4

    .line 8
    const/4 v5, 0x0

    .line 9
    const/4 v1, 0x0

    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-static/range {v0 .. v5}, Landroidx/activity/u1$a;->f(Landroidx/activity/u1$a;IILkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/activity/u1;

    .line 15
    move-result-object p1

    .line 16
    :cond_0
    and-int/lit8 p3, p3, 0x2

    .line 18
    if-eqz p3, :cond_1

    .line 20
    sget-object v0, Landroidx/activity/u1;->e:Landroidx/activity/u1$a;

    .line 22
    sget v1, Landroidx/activity/j0;->a:I

    .line 24
    sget v2, Landroidx/activity/j0;->b:I

    .line 26
    const/4 v4, 0x4

    .line 27
    const/4 v5, 0x0

    .line 28
    const/4 v3, 0x0

    .line 29
    invoke-static/range {v0 .. v5}, Landroidx/activity/u1$a;->f(Landroidx/activity/u1$a;IILkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/activity/u1;

    .line 32
    move-result-object p2

    .line 33
    :cond_1
    invoke-static {p0, p1, p2}, Landroidx/activity/j0;->c(Landroidx/activity/ComponentActivity;Landroidx/activity/u1;Landroidx/activity/u1;)V

    .line 36
    return-void
.end method

.method public static final e()I
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/activity/j0;->b:I

    .line 3
    return v0
.end method

.method public static synthetic f()V
    .locals 0
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static final g()I
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/activity/j0;->a:I

    .line 3
    return v0
.end method

.method public static synthetic h()V
    .locals 0
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

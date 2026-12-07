.class public final Landroidx/window/layout/z$a;
.super Ljava/lang/Object;
.source "WindowMetricsCalculator.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/window/layout/z;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0008\u001a\u00020\u0007H\u0007\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u000f\u0010\u000c\u001a\u00020\tH\u0007\u00a2\u0006\u0004\u0008\u000c\u0010\u0003J\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0000\u00a2\u0006\u0004\u0008\u0016\u0010\u0017R\"\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00188\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010\u001e\u00a8\u0006 "
    }
    d2 = {
        "Landroidx/window/layout/z$a;",
        "",
        "<init>",
        "()V",
        "Landroidx/window/layout/z;",
        "e",
        "()Landroidx/window/layout/z;",
        "Landroidx/window/layout/b0;",
        "overridingDecorator",
        "",
        "f",
        "(Landroidx/window/layout/b0;)V",
        "g",
        "Landroid/view/WindowMetrics;",
        "windowMetrics",
        "",
        "density",
        "Landroidx/window/layout/w;",
        "i",
        "(Landroid/view/WindowMetrics;F)Landroidx/window/layout/w;",
        "Landroid/util/DisplayMetrics;",
        "displayMetrics",
        "d",
        "(Landroid/util/DisplayMetrics;)Landroidx/window/layout/w;",
        "Lkotlin/Function1;",
        "b",
        "Lkotlin/jvm/functions/Function1;",
        "decorator",
        "Landroidx/window/layout/a0;",
        "c",
        "Landroidx/window/layout/a0;",
        "windowMetricsCalculatorCompat",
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
.field static final synthetic a:Landroidx/window/layout/z$a;

.field private static b:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/window/layout/z;",
            "+",
            "Landroidx/window/layout/z;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final c:Landroidx/window/layout/a0;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/window/layout/z$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/window/layout/z$a;->a:Landroidx/window/layout/z$a;

    .line 8
    new-instance v0, Landroidx/window/layout/y;

    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 13
    sput-object v0, Landroidx/window/layout/z$a;->b:Lkotlin/jvm/functions/Function1;

    .line 15
    new-instance v0, Landroidx/window/layout/a0;

    .line 17
    const/4 v1, 0x1

    .line 18
    const/4 v2, 0x0

    .line 19
    invoke-direct {v0, v2, v1, v2}, Landroidx/window/layout/a0;-><init>(Landroidx/window/layout/util/l;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 22
    sput-object v0, Landroidx/window/layout/z$a;->c:Landroidx/window/layout/a0;

    .line 24
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static a(Landroidx/window/layout/z;)Landroidx/window/layout/z;
    .locals 1

    .prologue
    .line 1
    const-string v0, "it"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    return-object p0
.end method

.method public static b(Landroidx/window/layout/z;)Landroidx/window/layout/z;
    .locals 1

    .prologue
    .line 1
    const-string v0, "it"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    return-object p0
.end method

.method private static final c(Landroidx/window/layout/z;)Landroidx/window/layout/z;
    .locals 1

    .prologue
    .line 1
    const-string v0, "it"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    return-object p0
.end method

.method private static final h(Landroidx/window/layout/z;)Landroidx/window/layout/z;
    .locals 1

    .prologue
    .line 1
    const-string v0, "it"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    return-object p0
.end method


# virtual methods
.method public final d(Landroid/util/DisplayMetrics;)Landroidx/window/layout/w;
    .locals 5
    .param p1    # Landroid/util/DisplayMetrics;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "displayMetrics"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Landroidx/window/layout/w;

    .line 8
    new-instance v1, Landroidx/window/core/c;

    .line 10
    iget v2, p1, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 12
    iget v3, p1, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 14
    const/4 v4, 0x0

    .line 15
    invoke-direct {v1, v4, v4, v2, v3}, Landroidx/window/core/c;-><init>(IIII)V

    .line 18
    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    .line 20
    invoke-direct {v0, v1, p1}, Landroidx/window/layout/w;-><init>(Landroidx/window/core/c;F)V

    .line 23
    return-object v0
.end method

.method public final e()Landroidx/window/layout/z;
    .locals 2
    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/window/layout/z$a;->b:Lkotlin/jvm/functions/Function1;

    .line 3
    sget-object v1, Landroidx/window/layout/z$a;->c:Landroidx/window/layout/a0;

    .line 5
    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Landroidx/window/layout/z;

    .line 11
    return-object v0
.end method

.method public final f(Landroidx/window/layout/b0;)V
    .locals 1
    .param p1    # Landroidx/window/layout/b0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .prologue
    .line 1
    const-string v0, "overridingDecorator"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Landroidx/window/layout/z$a$a;

    .line 8
    invoke-direct {v0, p1}, Landroidx/window/layout/z$a$a;-><init>(Ljava/lang/Object;)V

    .line 11
    sput-object v0, Landroidx/window/layout/z$a;->b:Lkotlin/jvm/functions/Function1;

    .line 13
    return-void
.end method

.method public final g()V
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/window/layout/x;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/window/layout/z$a;->b:Lkotlin/jvm/functions/Function1;

    .line 8
    return-void
.end method

.method public final i(Landroid/view/WindowMetrics;F)Landroidx/window/layout/w;
    .locals 1
    .param p1    # Landroid/view/WindowMetrics;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x1e
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "windowMetrics"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    sget-object v0, Landroidx/window/layout/util/u;->a:Landroidx/window/layout/util/u$a;

    .line 8
    invoke-virtual {v0}, Landroidx/window/layout/util/u$a;->a()Landroidx/window/layout/util/u;

    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0, p1, p2}, Landroidx/window/layout/util/u;->a(Landroid/view/WindowMetrics;F)Landroidx/window/layout/w;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

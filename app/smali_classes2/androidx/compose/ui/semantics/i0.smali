.class public final Landroidx/compose/ui/semantics/i0;
.super Ljava/lang/Object;
.source "SemanticsProperties.android.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u000f\u001aI\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0006\"\u0004\u0008\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u001e\u0008\u0002\u0010\u0005\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\"/\u0010\u0012\u001a\u00020\n*\u00020\t2\u0006\u0010\u000b\u001a\u00020\n8F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\u001a\u0004\u0008\u000c\u0010\r\"\u0004\u0008\u000e\u0010\u000f*\u0004\u0008\u0010\u0010\u0011\"/\u0010\u0018\u001a\u00020\u0001*\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00018F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\u001a\u0004\u0008\u0013\u0010\u0014\"\u0004\u0008\u0015\u0010\u0016*\u0004\u0008\u0017\u0010\u0011\u00a8\u0006\u0019"
    }
    d2 = {
        "T",
        "",
        "name",
        "accessibilityExtraKey",
        "Lkotlin/Function2;",
        "mergePolicy",
        "Landroidx/compose/ui/semantics/j0;",
        "a",
        "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/semantics/j0;",
        "Landroidx/compose/ui/semantics/k0;",
        "",
        "<set-?>",
        "e",
        "(Landroidx/compose/ui/semantics/k0;)Z",
        "h",
        "(Landroidx/compose/ui/semantics/k0;Z)V",
        "getTestTagsAsResourceId$delegate",
        "(Landroidx/compose/ui/semantics/k0;)Ljava/lang/Object;",
        "testTagsAsResourceId",
        "c",
        "(Landroidx/compose/ui/semantics/k0;)Ljava/lang/String;",
        "g",
        "(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;)V",
        "getAccessibilityClassName$delegate",
        "accessibilityClassName",
        "ui"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field static final synthetic a:[Lkotlin/reflect/KProperty;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lkotlin/reflect/KProperty<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .prologue
    .line 1
    new-instance v0, Lkotlin/jvm/internal/MutablePropertyReference1Impl;

    .line 3
    const-class v1, Landroidx/compose/ui/semantics/i0;

    .line 5
    const-string v2, "testTagsAsResourceId"

    .line 7
    const-string v3, "getTestTagsAsResourceId(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z"

    .line 9
    const/4 v4, 0x1

    .line 10
    invoke-direct {v0, v1, v2, v3, v4}, Lkotlin/jvm/internal/MutablePropertyReference1Impl;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 13
    new-instance v2, Lkotlin/jvm/internal/MutablePropertyReference1Impl;

    .line 15
    const-string v3, "accessibilityClassName"

    .line 17
    const-string v5, "getAccessibilityClassName(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;"

    .line 19
    invoke-direct {v2, v1, v3, v5, v4}, Lkotlin/jvm/internal/MutablePropertyReference1Impl;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 22
    const/4 v1, 0x2

    .line 23
    new-array v1, v1, [Lkotlin/reflect/KProperty;

    .line 25
    const/4 v3, 0x0

    .line 26
    aput-object v0, v1, v3

    .line 28
    aput-object v2, v1, v4

    .line 30
    sput-object v1, Landroidx/compose/ui/semantics/i0;->a:[Lkotlin/reflect/KProperty;

    .line 32
    sget-object v0, Landroidx/compose/ui/semantics/g0;->a:Landroidx/compose/ui/semantics/g0;

    .line 34
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    return-void
.end method

.method public static final a(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/semantics/j0;
    .locals 2
    .param p0    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lkotlin/jvm/functions/Function2<",
            "-TT;-TT;+TT;>;)",
            "Landroidx/compose/ui/semantics/j0<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/semantics/j0;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1, p2, p1}, Landroidx/compose/ui/semantics/j0;-><init>(Ljava/lang/String;ZLkotlin/jvm/functions/Function2;Ljava/lang/String;)V

    .line 7
    return-object v0
.end method

.method public static synthetic b(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Landroidx/compose/ui/semantics/j0;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x4

    .line 3
    if-eqz p3, :cond_0

    .line 5
    sget-object p2, Landroidx/compose/ui/semantics/i0$a;->b:Landroidx/compose/ui/semantics/i0$a;

    .line 7
    :cond_0
    invoke-static {p0, p1, p2}, Landroidx/compose/ui/semantics/i0;->a(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/semantics/j0;

    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static final c(Landroidx/compose/ui/semantics/k0;)Ljava/lang/String;
    .locals 2
    .param p0    # Landroidx/compose/ui/semantics/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object p0, Landroidx/compose/ui/semantics/g0;->a:Landroidx/compose/ui/semantics/g0;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/g0;->a()Landroidx/compose/ui/semantics/j0;

    .line 6
    move-result-object p0

    .line 7
    sget-object v0, Landroidx/compose/ui/semantics/i0;->a:[Lkotlin/reflect/KProperty;

    .line 9
    const/4 v1, 0x1

    .line 10
    aget-object v0, v0, v1

    .line 12
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    invoke-static {}, Landroidx/compose/ui/semantics/h0;->d()Ljava/lang/Object;

    .line 18
    const/4 p0, 0x0

    .line 19
    throw p0
.end method

.method private static d(Landroidx/compose/ui/semantics/k0;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Landroidx/compose/ui/semantics/g0;->a:Landroidx/compose/ui/semantics/g0;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/g0;->a()Landroidx/compose/ui/semantics/j0;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final e(Landroidx/compose/ui/semantics/k0;)Z
    .locals 2
    .param p0    # Landroidx/compose/ui/semantics/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    sget-object p0, Landroidx/compose/ui/semantics/g0;->a:Landroidx/compose/ui/semantics/g0;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/g0;->b()Landroidx/compose/ui/semantics/j0;

    .line 6
    move-result-object p0

    .line 7
    sget-object v0, Landroidx/compose/ui/semantics/i0;->a:[Lkotlin/reflect/KProperty;

    .line 9
    const/4 v1, 0x0

    .line 10
    aget-object v0, v0, v1

    .line 12
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    invoke-static {}, Landroidx/compose/ui/semantics/h0;->d()Ljava/lang/Object;

    .line 18
    const/4 p0, 0x0

    .line 19
    throw p0
.end method

.method private static f(Landroidx/compose/ui/semantics/k0;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Landroidx/compose/ui/semantics/g0;->a:Landroidx/compose/ui/semantics/g0;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/g0;->b()Landroidx/compose/ui/semantics/j0;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final g(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;)V
    .locals 3
    .param p0    # Landroidx/compose/ui/semantics/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/semantics/g0;->a:Landroidx/compose/ui/semantics/g0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/g0;->a()Landroidx/compose/ui/semantics/j0;

    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Landroidx/compose/ui/semantics/i0;->a:[Lkotlin/reflect/KProperty;

    .line 9
    const/4 v2, 0x1

    .line 10
    aget-object v1, v1, v2

    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    invoke-interface {p0, v0, p1}, Landroidx/compose/ui/semantics/k0;->b(Landroidx/compose/ui/semantics/j0;Ljava/lang/Object;)V

    .line 18
    return-void
.end method

.method public static final h(Landroidx/compose/ui/semantics/k0;Z)V
    .locals 3
    .param p0    # Landroidx/compose/ui/semantics/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/semantics/g0;->a:Landroidx/compose/ui/semantics/g0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/g0;->b()Landroidx/compose/ui/semantics/j0;

    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Landroidx/compose/ui/semantics/i0;->a:[Lkotlin/reflect/KProperty;

    .line 9
    const/4 v2, 0x0

    .line 10
    aget-object v1, v1, v2

    .line 12
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    invoke-interface {p0, v0, p1}, Landroidx/compose/ui/semantics/k0;->b(Landroidx/compose/ui/semantics/j0;Ljava/lang/Object;)V

    .line 22
    return-void
.end method
